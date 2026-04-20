package com.qcwireless.smart.ui.base.bean.request.healthy;

import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/qcwireless/smart/ui/base/bean/request/healthy/TemperatureRequest;", "", "()V", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "Lcom/qcwireless/smart/ui/base/bean/request/healthy/TemperatureRequest$TemperatureDetail;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "deviceAddress", "", "getDeviceAddress", "()Ljava/lang/String;", "setDeviceAddress", "(Ljava/lang/String;)V", "deviceName", "getDeviceName", "setDeviceName", "uid", "", "getUid", "()J", "setUid", "(J)V", "TemperatureDetail", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TemperatureRequest {

    @Nullable
    private List<TemperatureDetail> data;

    @Nullable
    private String deviceAddress;

    @Nullable
    private String deviceName;
    private long uid;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/qcwireless/smart/ui/base/bean/request/healthy/TemperatureRequest$TemperatureDetail;", "", "()V", "content", "", "", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "dateStr", "", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class TemperatureDetail {

        @Nullable
        private List<Float> content;

        @Nullable
        private String dateStr;

        @Nullable
        public final List<Float> getContent() {
            return this.content;
        }

        @Nullable
        public final String getDateStr() {
            return this.dateStr;
        }

        public final void setContent(@Nullable List<Float> list) {
            this.content = list;
        }

        public final void setDateStr(@Nullable String str) {
            this.dateStr = str;
        }
    }

    @Nullable
    public final List<TemperatureDetail> getData() {
        return this.data;
    }

    @Nullable
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    @Nullable
    public final String getDeviceName() {
        return this.deviceName;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setData(@Nullable List<TemperatureDetail> list) {
        this.data = list;
    }

    public final void setDeviceAddress(@Nullable String str) {
        this.deviceAddress = str;
    }

    public final void setDeviceName(@Nullable String str) {
        this.deviceName = str;
    }

    public final void setUid(long j) {
        this.uid = j;
    }
}
