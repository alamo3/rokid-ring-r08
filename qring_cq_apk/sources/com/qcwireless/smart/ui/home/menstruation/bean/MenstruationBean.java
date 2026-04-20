package com.qcwireless.smart.ui.home.menstruation.bean;

import com.oudmon.qc_utils.date.DateUtil;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J`\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0012J\u001a\u0010!\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010'R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0012\"\u0004\b+\u0010,R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010)\u001a\u0004\b.\u0010\u0012\"\u0004\b/\u0010,R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u00104R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010$\u001a\u0004\b6\u0010\u0010\"\u0004\b7\u0010'R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010)\u001a\u0004\b9\u0010\u0012\"\u0004\b:\u0010,R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010)\u001a\u0004\b<\u0010\u0012\"\u0004\b=\u0010,R\"\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010)\u001a\u0004\b?\u0010\u0012\"\u0004\b@\u0010,¨\u0006A"}, d2 = {"Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;", "", "", "menstruationSwitch", "", "during", "cycle", "", "lastTime", "menstruationAlarm", "alarm1", "alarm2", "alarmMin", "<init>", "(ZIIJZIII)V", "component1", "()Z", "component2", "()I", "component3", "component4", "()J", "component5", "component6", "component7", "component8", "copy", "(ZIIJZIII)Lcom/qcwireless/smart/ui/home/menstruation/bean/MenstruationBean;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getMenstruationSwitch", "setMenstruationSwitch", "(Z)V", "b", "I", "getDuring", "setDuring", "(I)V", "c", "getCycle", "setCycle", "d", "J", "getLastTime", "setLastTime", "(J)V", "e", "getMenstruationAlarm", "setMenstruationAlarm", "f", "getAlarm1", "setAlarm1", "g", "getAlarm2", "setAlarm2", "h", "getAlarmMin", "setAlarmMin", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class MenstruationBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public boolean menstruationSwitch;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int during;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public int cycle;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public long lastTime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public boolean menstruationAlarm;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public int alarm1;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public int alarm2;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public int alarmMin;

    public MenstruationBean() {
        this(false, 0, 0, 0L, false, 0, 0, 0, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getMenstruationSwitch() {
        return this.menstruationSwitch;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDuring() {
        return this.during;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCycle() {
        return this.cycle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getLastTime() {
        return this.lastTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getMenstruationAlarm() {
        return this.menstruationAlarm;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAlarm1() {
        return this.alarm1;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getAlarm2() {
        return this.alarm2;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getAlarmMin() {
        return this.alarmMin;
    }

    @NotNull
    public final MenstruationBean copy(boolean menstruationSwitch, int during, int cycle, long lastTime, boolean menstruationAlarm, int alarm1, int alarm2, int alarmMin) {
        return new MenstruationBean(menstruationSwitch, during, cycle, lastTime, menstruationAlarm, alarm1, alarm2, alarmMin);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenstruationBean)) {
            return false;
        }
        MenstruationBean menstruationBean = (MenstruationBean) other;
        return this.menstruationSwitch == menstruationBean.menstruationSwitch && this.during == menstruationBean.during && this.cycle == menstruationBean.cycle && this.lastTime == menstruationBean.lastTime && this.menstruationAlarm == menstruationBean.menstruationAlarm && this.alarm1 == menstruationBean.alarm1 && this.alarm2 == menstruationBean.alarm2 && this.alarmMin == menstruationBean.alarmMin;
    }

    public final int getAlarm1() {
        return this.alarm1;
    }

    public final int getAlarm2() {
        return this.alarm2;
    }

    public final int getAlarmMin() {
        return this.alarmMin;
    }

    public final int getCycle() {
        return this.cycle;
    }

    public final int getDuring() {
        return this.during;
    }

    public final long getLastTime() {
        return this.lastTime;
    }

    public final boolean getMenstruationAlarm() {
        return this.menstruationAlarm;
    }

    public final boolean getMenstruationSwitch() {
        return this.menstruationSwitch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        boolean z = this.menstruationSwitch;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode = ((((((r0 * 31) + Integer.hashCode(this.during)) * 31) + Integer.hashCode(this.cycle)) * 31) + Long.hashCode(this.lastTime)) * 31;
        boolean z2 = this.menstruationAlarm;
        return ((((((iHashCode + (z2 ? 1 : z2)) * 31) + Integer.hashCode(this.alarm1)) * 31) + Integer.hashCode(this.alarm2)) * 31) + Integer.hashCode(this.alarmMin);
    }

    public final void setAlarm1(int i) {
        this.alarm1 = i;
    }

    public final void setAlarm2(int i) {
        this.alarm2 = i;
    }

    public final void setAlarmMin(int i) {
        this.alarmMin = i;
    }

    public final void setCycle(int i) {
        this.cycle = i;
    }

    public final void setDuring(int i) {
        this.during = i;
    }

    public final void setLastTime(long j) {
        this.lastTime = j;
    }

    public final void setMenstruationAlarm(boolean z) {
        this.menstruationAlarm = z;
    }

    public final void setMenstruationSwitch(boolean z) {
        this.menstruationSwitch = z;
    }

    @NotNull
    public String toString() {
        return "MenstruationBean(menstruationSwitch=" + this.menstruationSwitch + ", during=" + this.during + ", cycle=" + this.cycle + ", lastTime=" + this.lastTime + ", menstruationAlarm=" + this.menstruationAlarm + ", alarm1=" + this.alarm1 + ", alarm2=" + this.alarm2 + ", alarmMin=" + this.alarmMin + ")";
    }

    public MenstruationBean(boolean z, int i, int i2, long j, boolean z2, int i3, int i4, int i5) {
        this.menstruationSwitch = z;
        this.during = i;
        this.cycle = i2;
        this.lastTime = j;
        this.menstruationAlarm = z2;
        this.alarm1 = i3;
        this.alarm2 = i4;
        this.alarmMin = i5;
    }

    public /* synthetic */ MenstruationBean(boolean z, int i, int i2, long j, boolean z2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? false : z, (i6 & 2) != 0 ? 6 : i, (i6 & 4) != 0 ? 28 : i2, (i6 & 8) != 0 ? new DateUtil().getUnixTimestamp() : j, (i6 & 16) == 0 ? z2 : false, (i6 & 32) != 0 ? 2 : i3, (i6 & 64) == 0 ? i4 : 2, (i6 & 128) != 0 ? 995 : i5);
    }
}
