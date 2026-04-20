package com.baidu.location.h;

import com.baidu.location.h.h;
import com.bumptech.glide.load.Key;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes2.dex */
class i extends Thread {
    final /* synthetic */ boolean a;
    final /* synthetic */ h b;

    public i(h hVar, boolean z) {
        this.b = hVar;
        this.a = z;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        boolean z;
        InputStream inputStream2;
        h hVar = this.b;
        hVar.eh = e.e;
        hVar.b();
        int i = this.b.ei;
        InputStream inputStream3 = null;
        HttpsURLConnection httpsURLConnection = null;
        while (i > 0) {
            try {
                HttpsURLConnection.setDefaultSSLSocketFactory(s.k());
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) new URL(this.b.eh).openConnection();
                try {
                    httpsURLConnection2.setRequestMethod("GET");
                    httpsURLConnection2.setDoInput(true);
                    httpsURLConnection2.setDoOutput(true);
                    httpsURLConnection2.setUseCaches(false);
                    httpsURLConnection2.setConnectTimeout(a.a);
                    httpsURLConnection2.setReadTimeout(a.a);
                    httpsURLConnection2.setHostnameVerifier(new h.a(httpsURLConnection2));
                    httpsURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                    httpsURLConnection2.setRequestProperty("Accept-Charset", Key.STRING_CHARSET_NAME);
                    if (this.a) {
                        httpsURLConnection2.setRequestProperty("en", "1");
                    }
                    String str = s.aw;
                    if (str != null) {
                        httpsURLConnection2.setRequestProperty("bd-loc-android", str);
                    }
                    if (httpsURLConnection2.getResponseCode() == 200) {
                        inputStream2 = httpsURLConnection2.getInputStream();
                        try {
                            String contentEncoding = httpsURLConnection2.getContentEncoding();
                            if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                inputStream2 = new GZIPInputStream(new BufferedInputStream(inputStream2));
                            }
                            Map<String, List<String>> headerFields = httpsURLConnection2.getHeaderFields();
                            if (headerFields != null && headerFields.containsKey("en")) {
                                this.b.eq = true;
                            }
                            byteArrayOutputStream = new ByteArrayOutputStream();
                        } catch (Exception unused) {
                            byteArrayOutputStream = null;
                        } catch (Throwable th) {
                            th = th;
                            byteArrayOutputStream = null;
                        }
                        try {
                            byte[] bArr = new byte[EqConstants.CodeIndex.REALTIME_EQ_2];
                            while (true) {
                                int i2 = inputStream2.read(bArr);
                                if (i2 == -1) {
                                    break;
                                } else {
                                    byteArrayOutputStream.write(bArr, 0, i2);
                                }
                            }
                            inputStream2.close();
                            byteArrayOutputStream.close();
                            this.b.ej = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                            this.b.a(true);
                            httpsURLConnection2.disconnect();
                            z = true;
                        } catch (Exception unused2) {
                            inputStream = inputStream2;
                            httpsURLConnection = httpsURLConnection2;
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                            z = false;
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream3 = inputStream2;
                            httpsURLConnection = httpsURLConnection2;
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                            if (inputStream3 != null) {
                                try {
                                    inputStream3.close();
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                            if (byteArrayOutputStream == null) {
                                throw th;
                            }
                            try {
                                byteArrayOutputStream.close();
                                throw th;
                            } catch (Exception e4) {
                                e4.printStackTrace();
                                throw th;
                            }
                        }
                    } else {
                        httpsURLConnection2.disconnect();
                        inputStream2 = null;
                        byteArrayOutputStream = null;
                        z = false;
                    }
                    httpsURLConnection2.disconnect();
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception e6) {
                            e6.printStackTrace();
                        }
                    }
                    httpsURLConnection = httpsURLConnection2;
                } catch (Exception unused3) {
                    byteArrayOutputStream = null;
                    httpsURLConnection = httpsURLConnection2;
                    inputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                }
            } catch (Exception unused4) {
                inputStream = null;
                byteArrayOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream = null;
            }
            if (z) {
                break;
            } else {
                i--;
            }
        }
        if (i > 0) {
            h.et = 0;
            return;
        }
        h.et++;
        h hVar2 = this.b;
        hVar2.ej = null;
        hVar2.a(false);
    }
}
