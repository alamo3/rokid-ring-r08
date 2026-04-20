package com.qcwireless.smart.ui.home.temperature.bean;

import com.baidu.location.LocationConst;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/qcwireless/smart/ui/home/temperature/bean/AppTemperatureDetailBean;", "", "", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "", "value", "<init>", "(JF)V", "component1", "()J", "component2", "()F", "copy", "(JF)Lcom/qcwireless/smart/ui/home/temperature/bean/AppTemperatureDetailBean;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getTimestamp", "setTimestamp", "(J)V", "b", "F", "getValue", "setValue", "(F)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AppTemperatureDetailBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public long timestamp;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public float value;

    public AppTemperatureDetailBean(long j, float f) {
        this.timestamp = j;
        this.value = f;
    }

    public static /* synthetic */ AppTemperatureDetailBean copy$default(AppTemperatureDetailBean appTemperatureDetailBean, long j, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            j = appTemperatureDetailBean.timestamp;
        }
        if ((i & 2) != 0) {
            f = appTemperatureDetailBean.value;
        }
        return appTemperatureDetailBean.copy(j, f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getValue() {
        return this.value;
    }

    @NotNull
    public final AppTemperatureDetailBean copy(long timestamp, float value) {
        return new AppTemperatureDetailBean(timestamp, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppTemperatureDetailBean)) {
            return false;
        }
        AppTemperatureDetailBean appTemperatureDetailBean = (AppTemperatureDetailBean) other;
        return this.timestamp == appTemperatureDetailBean.timestamp && Float.compare(this.value, appTemperatureDetailBean.value) == 0;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final float getValue() {
        return this.value;
    }

    public int hashCode() {
        return (Long.hashCode(this.timestamp) * 31) + Float.hashCode(this.value);
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setValue(float f) {
        this.value = f;
    }

    @NotNull
    public String toString() {
        return "AppTemperatureDetailBean(timestamp=" + this.timestamp + ", value=" + this.value + ")";
    }
}
