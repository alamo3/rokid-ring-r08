package com.liulishuo.okdownload.core.download;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadListener;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.connection.DownloadConnection;
import com.liulishuo.okdownload.core.exception.DownloadSecurityException;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class ConnectTrial {
    public static final Pattern h = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");
    public static final Pattern i = Pattern.compile("attachment;\\s*filename\\s*=\\s*(.*)");
    public final DownloadTask a;
    public final BreakpointInfo b;
    public boolean c;
    public long d;
    public String e;
    public String f;
    public int g;

    public ConnectTrial(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
        this.a = downloadTask;
        this.b = breakpointInfo;
    }

    @Nullable
    private static String findEtag(DownloadConnection.Connected connected) {
        return connected.getResponseHeaderField("Etag");
    }

    @Nullable
    private static String findFilename(DownloadConnection.Connected connected) throws IOException {
        return parseContentDisposition(connected.getResponseHeaderField("Content-Disposition"));
    }

    private static long findInstanceLength(DownloadConnection.Connected connected) {
        long contentRangeFoInstanceLength = parseContentRangeFoInstanceLength(connected.getResponseHeaderField("Content-Range"));
        if (contentRangeFoInstanceLength != -1) {
            return contentRangeFoInstanceLength;
        }
        if (!parseTransferEncoding(connected.getResponseHeaderField("Transfer-Encoding"))) {
            Util.w("ConnectTrial", "Transfer-Encoding isn't chunked but there is no valid instance length found either!");
        }
        return -1L;
    }

    @Nullable
    private static String parseContentDisposition(String str) throws IOException {
        String strGroup;
        if (str == null) {
            return null;
        }
        try {
            Matcher matcher = h.matcher(str);
            if (matcher.find()) {
                strGroup = matcher.group(1);
            } else {
                Matcher matcher2 = i.matcher(str);
                strGroup = matcher2.find() ? matcher2.group(1) : null;
            }
            if (strGroup != null && strGroup.contains("../")) {
                throw new DownloadSecurityException("The filename [" + strGroup + "] from the response is not allowable, because it contains '../', which can raise the directory traversal vulnerability");
            }
            return strGroup;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    private static long parseContentRangeFoInstanceLength(@Nullable String str) {
        if (str == null) {
            return -1L;
        }
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length >= 2) {
            try {
                return Long.parseLong(strArrSplit[1]);
            } catch (NumberFormatException unused) {
                Util.w("ConnectTrial", "parse instance length failed with " + str);
            }
        }
        return -1L;
    }

    private static boolean parseTransferEncoding(@Nullable String str) {
        return str != null && str.equals("chunked");
    }

    public void executeTrial() throws IOException {
        OkDownload.with().downloadStrategy().inspectNetworkOnWifi(this.a);
        OkDownload.with().downloadStrategy().inspectNetworkAvailable();
        DownloadConnection downloadConnectionCreate = OkDownload.with().connectionFactory().create(this.a.getUrl());
        try {
            if (!Util.isEmpty(this.b.getEtag())) {
                downloadConnectionCreate.addHeader("If-Match", this.b.getEtag());
            }
            downloadConnectionCreate.addHeader("Range", "bytes=0-0");
            Map<String, List<String>> headerMapFields = this.a.getHeaderMapFields();
            if (headerMapFields != null) {
                Util.addUserRequestHeaderField(headerMapFields, downloadConnectionCreate);
            }
            DownloadListener downloadListenerDispatch = OkDownload.with().callbackDispatcher().dispatch();
            downloadListenerDispatch.connectTrialStart(this.a, downloadConnectionCreate.getRequestProperties());
            DownloadConnection.Connected connectedExecute = downloadConnectionCreate.execute();
            this.a.setRedirectLocation(connectedExecute.getRedirectLocation());
            Util.d("ConnectTrial", "task[" + this.a.getId() + "] redirect location: " + this.a.getRedirectLocation());
            this.g = connectedExecute.getResponseCode();
            this.c = isAcceptRange(connectedExecute);
            this.d = findInstanceLength(connectedExecute);
            this.e = findEtag(connectedExecute);
            this.f = findFilename(connectedExecute);
            Map<String, List<String>> responseHeaderFields = connectedExecute.getResponseHeaderFields();
            if (responseHeaderFields == null) {
                responseHeaderFields = new HashMap<>();
            }
            downloadListenerDispatch.connectTrialEnd(this.a, this.g, responseHeaderFields);
            boolean zIsNeedTrialHeadMethodForInstanceLength = isNeedTrialHeadMethodForInstanceLength(this.d, connectedExecute);
            downloadConnectionCreate.release();
            if (zIsNeedTrialHeadMethodForInstanceLength) {
                trialHeadMethodForInstanceLength();
            }
        } catch (Throwable th) {
            downloadConnectionCreate.release();
            throw th;
        }
    }

    public long getInstanceLength() {
        return this.d;
    }

    public int getResponseCode() {
        return this.g;
    }

    @Nullable
    public String getResponseEtag() {
        return this.e;
    }

    @Nullable
    public String getResponseFilename() {
        return this.f;
    }

    public boolean isAcceptRange() {
        return this.c;
    }

    public boolean isChunked() {
        return this.d == -1;
    }

    public boolean isEtagOverdue() {
        return (this.b.getEtag() == null || this.b.getEtag().equals(this.e)) ? false : true;
    }

    public boolean isNeedTrialHeadMethodForInstanceLength(long j, @NonNull DownloadConnection.Connected connected) {
        String responseHeaderField;
        if (j != -1) {
            return false;
        }
        String responseHeaderField2 = connected.getResponseHeaderField("Content-Range");
        return (responseHeaderField2 == null || responseHeaderField2.length() <= 0) && !parseTransferEncoding(connected.getResponseHeaderField("Transfer-Encoding")) && (responseHeaderField = connected.getResponseHeaderField("Content-Length")) != null && responseHeaderField.length() > 0;
    }

    public void trialHeadMethodForInstanceLength() throws IOException {
        DownloadConnection downloadConnectionCreate = OkDownload.with().connectionFactory().create(this.a.getUrl());
        DownloadListener downloadListenerDispatch = OkDownload.with().callbackDispatcher().dispatch();
        try {
            downloadConnectionCreate.setRequestMethod("HEAD");
            Map<String, List<String>> headerMapFields = this.a.getHeaderMapFields();
            if (headerMapFields != null) {
                Util.addUserRequestHeaderField(headerMapFields, downloadConnectionCreate);
            }
            downloadListenerDispatch.connectTrialStart(this.a, downloadConnectionCreate.getRequestProperties());
            DownloadConnection.Connected connectedExecute = downloadConnectionCreate.execute();
            downloadListenerDispatch.connectTrialEnd(this.a, connectedExecute.getResponseCode(), connectedExecute.getResponseHeaderFields());
            this.d = Util.parseContentLength(connectedExecute.getResponseHeaderField("Content-Length"));
            downloadConnectionCreate.release();
        } catch (Throwable th) {
            downloadConnectionCreate.release();
            throw th;
        }
    }

    private static boolean isAcceptRange(@NonNull DownloadConnection.Connected connected) throws IOException {
        if (connected.getResponseCode() == 206) {
            return true;
        }
        return "bytes".equals(connected.getResponseHeaderField("Accept-Ranges"));
    }
}
