package com.qcwireless.smart.ui.base.bean.device;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bZ\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B×\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003¢\u0006\u0002\u0010\u0018J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003JÛ\u0001\u0010Z\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0003HÆ\u0001J\u0013\u0010[\u001a\u00020\u00032\b\u0010\\\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010]\u001a\u00020^HÖ\u0001J\t\u0010_\u001a\u00020`HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001cR\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010\u001cR\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001cR\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u0010\u001cR\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010\u001cR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001a\"\u0004\b8\u0010\u001cR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001a\"\u0004\b:\u0010\u001cR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001a\"\u0004\b<\u0010\u001cR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001a\"\u0004\b>\u0010\u001cR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u001a\"\u0004\b@\u0010\u001cR\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u001a\"\u0004\bB\u0010\u001cR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u001a\"\u0004\bD\u0010\u001c¨\u0006a"}, d2 = {"Lcom/qcwireless/smart/ui/base/bean/device/DeviceFunctionSupport;", "", "supportTouch", "", "supportMoslin", "supportAPPRevision", "supportBlePair", "supportGesture", "supportRingMusic", "supportRingVideo", "supportRingEbook", "supportCamera", "supportRingCall", "supportRingGame", "supportHeartMeasure", "supportLongSit", "supportDrink", "supportSkinTemperature", "supportNoSingleTemperature", "supportNotification", "supportCallReminder", "supportRealTimeHr", "supportRealTimeHrRemind", "supportLoverInteract", "(ZZZZZZZZZZZZZZZZZZZZZ)V", "getSupportAPPRevision", "()Z", "setSupportAPPRevision", "(Z)V", "getSupportBlePair", "setSupportBlePair", "getSupportCallReminder", "setSupportCallReminder", "getSupportCamera", "setSupportCamera", "getSupportDrink", "setSupportDrink", "getSupportGesture", "setSupportGesture", "getSupportHeartMeasure", "setSupportHeartMeasure", "getSupportLongSit", "setSupportLongSit", "getSupportLoverInteract", "setSupportLoverInteract", "getSupportMoslin", "setSupportMoslin", "getSupportNoSingleTemperature", "setSupportNoSingleTemperature", "getSupportNotification", "setSupportNotification", "getSupportRealTimeHr", "setSupportRealTimeHr", "getSupportRealTimeHrRemind", "setSupportRealTimeHrRemind", "getSupportRingCall", "setSupportRingCall", "getSupportRingEbook", "setSupportRingEbook", "getSupportRingGame", "setSupportRingGame", "getSupportRingMusic", "setSupportRingMusic", "getSupportRingVideo", "setSupportRingVideo", "getSupportSkinTemperature", "setSupportSkinTemperature", "getSupportTouch", "setSupportTouch", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DeviceFunctionSupport {
    private boolean supportAPPRevision;
    private boolean supportBlePair;
    private boolean supportCallReminder;
    private boolean supportCamera;
    private boolean supportDrink;
    private boolean supportGesture;
    private boolean supportHeartMeasure;
    private boolean supportLongSit;
    private boolean supportLoverInteract;
    private boolean supportMoslin;
    private boolean supportNoSingleTemperature;
    private boolean supportNotification;
    private boolean supportRealTimeHr;
    private boolean supportRealTimeHrRemind;
    private boolean supportRingCall;
    private boolean supportRingEbook;
    private boolean supportRingGame;
    private boolean supportRingMusic;
    private boolean supportRingVideo;
    private boolean supportSkinTemperature;
    private boolean supportTouch;

    public DeviceFunctionSupport() {
        this(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, 2097151, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSupportTouch() {
        return this.supportTouch;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getSupportRingCall() {
        return this.supportRingCall;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getSupportRingGame() {
        return this.supportRingGame;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getSupportHeartMeasure() {
        return this.supportHeartMeasure;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getSupportLongSit() {
        return this.supportLongSit;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getSupportDrink() {
        return this.supportDrink;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getSupportSkinTemperature() {
        return this.supportSkinTemperature;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getSupportNoSingleTemperature() {
        return this.supportNoSingleTemperature;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getSupportNotification() {
        return this.supportNotification;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getSupportCallReminder() {
        return this.supportCallReminder;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getSupportRealTimeHr() {
        return this.supportRealTimeHr;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSupportMoslin() {
        return this.supportMoslin;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getSupportRealTimeHrRemind() {
        return this.supportRealTimeHrRemind;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getSupportLoverInteract() {
        return this.supportLoverInteract;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSupportAPPRevision() {
        return this.supportAPPRevision;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSupportBlePair() {
        return this.supportBlePair;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSupportGesture() {
        return this.supportGesture;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSupportRingMusic() {
        return this.supportRingMusic;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSupportRingVideo() {
        return this.supportRingVideo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getSupportRingEbook() {
        return this.supportRingEbook;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getSupportCamera() {
        return this.supportCamera;
    }

    @NotNull
    public final DeviceFunctionSupport copy(boolean supportTouch, boolean supportMoslin, boolean supportAPPRevision, boolean supportBlePair, boolean supportGesture, boolean supportRingMusic, boolean supportRingVideo, boolean supportRingEbook, boolean supportCamera, boolean supportRingCall, boolean supportRingGame, boolean supportHeartMeasure, boolean supportLongSit, boolean supportDrink, boolean supportSkinTemperature, boolean supportNoSingleTemperature, boolean supportNotification, boolean supportCallReminder, boolean supportRealTimeHr, boolean supportRealTimeHrRemind, boolean supportLoverInteract) {
        return new DeviceFunctionSupport(supportTouch, supportMoslin, supportAPPRevision, supportBlePair, supportGesture, supportRingMusic, supportRingVideo, supportRingEbook, supportCamera, supportRingCall, supportRingGame, supportHeartMeasure, supportLongSit, supportDrink, supportSkinTemperature, supportNoSingleTemperature, supportNotification, supportCallReminder, supportRealTimeHr, supportRealTimeHrRemind, supportLoverInteract);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceFunctionSupport)) {
            return false;
        }
        DeviceFunctionSupport deviceFunctionSupport = (DeviceFunctionSupport) other;
        return this.supportTouch == deviceFunctionSupport.supportTouch && this.supportMoslin == deviceFunctionSupport.supportMoslin && this.supportAPPRevision == deviceFunctionSupport.supportAPPRevision && this.supportBlePair == deviceFunctionSupport.supportBlePair && this.supportGesture == deviceFunctionSupport.supportGesture && this.supportRingMusic == deviceFunctionSupport.supportRingMusic && this.supportRingVideo == deviceFunctionSupport.supportRingVideo && this.supportRingEbook == deviceFunctionSupport.supportRingEbook && this.supportCamera == deviceFunctionSupport.supportCamera && this.supportRingCall == deviceFunctionSupport.supportRingCall && this.supportRingGame == deviceFunctionSupport.supportRingGame && this.supportHeartMeasure == deviceFunctionSupport.supportHeartMeasure && this.supportLongSit == deviceFunctionSupport.supportLongSit && this.supportDrink == deviceFunctionSupport.supportDrink && this.supportSkinTemperature == deviceFunctionSupport.supportSkinTemperature && this.supportNoSingleTemperature == deviceFunctionSupport.supportNoSingleTemperature && this.supportNotification == deviceFunctionSupport.supportNotification && this.supportCallReminder == deviceFunctionSupport.supportCallReminder && this.supportRealTimeHr == deviceFunctionSupport.supportRealTimeHr && this.supportRealTimeHrRemind == deviceFunctionSupport.supportRealTimeHrRemind && this.supportLoverInteract == deviceFunctionSupport.supportLoverInteract;
    }

    public final boolean getSupportAPPRevision() {
        return this.supportAPPRevision;
    }

    public final boolean getSupportBlePair() {
        return this.supportBlePair;
    }

    public final boolean getSupportCallReminder() {
        return this.supportCallReminder;
    }

    public final boolean getSupportCamera() {
        return this.supportCamera;
    }

    public final boolean getSupportDrink() {
        return this.supportDrink;
    }

    public final boolean getSupportGesture() {
        return this.supportGesture;
    }

    public final boolean getSupportHeartMeasure() {
        return this.supportHeartMeasure;
    }

    public final boolean getSupportLongSit() {
        return this.supportLongSit;
    }

    public final boolean getSupportLoverInteract() {
        return this.supportLoverInteract;
    }

    public final boolean getSupportMoslin() {
        return this.supportMoslin;
    }

    public final boolean getSupportNoSingleTemperature() {
        return this.supportNoSingleTemperature;
    }

    public final boolean getSupportNotification() {
        return this.supportNotification;
    }

    public final boolean getSupportRealTimeHr() {
        return this.supportRealTimeHr;
    }

    public final boolean getSupportRealTimeHrRemind() {
        return this.supportRealTimeHrRemind;
    }

    public final boolean getSupportRingCall() {
        return this.supportRingCall;
    }

    public final boolean getSupportRingEbook() {
        return this.supportRingEbook;
    }

    public final boolean getSupportRingGame() {
        return this.supportRingGame;
    }

    public final boolean getSupportRingMusic() {
        return this.supportRingMusic;
    }

    public final boolean getSupportRingVideo() {
        return this.supportRingVideo;
    }

    public final boolean getSupportSkinTemperature() {
        return this.supportSkinTemperature;
    }

    public final boolean getSupportTouch() {
        return this.supportTouch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19, types: [int] */
    /* JADX WARN: Type inference failed for: r2v21, types: [int] */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    /* JADX WARN: Type inference failed for: r2v25, types: [int] */
    /* JADX WARN: Type inference failed for: r2v27, types: [int] */
    /* JADX WARN: Type inference failed for: r2v29, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v31, types: [int] */
    /* JADX WARN: Type inference failed for: r2v33, types: [int] */
    /* JADX WARN: Type inference failed for: r2v35, types: [int] */
    /* JADX WARN: Type inference failed for: r2v37, types: [int] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v72 */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    public int hashCode() {
        boolean z = this.supportTouch;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.supportMoslin;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z3 = this.supportAPPRevision;
        ?? r22 = z3;
        if (z3) {
            r22 = 1;
        }
        int i3 = (i2 + r22) * 31;
        boolean z4 = this.supportBlePair;
        ?? r23 = z4;
        if (z4) {
            r23 = 1;
        }
        int i4 = (i3 + r23) * 31;
        boolean z5 = this.supportGesture;
        ?? r24 = z5;
        if (z5) {
            r24 = 1;
        }
        int i5 = (i4 + r24) * 31;
        boolean z6 = this.supportRingMusic;
        ?? r25 = z6;
        if (z6) {
            r25 = 1;
        }
        int i6 = (i5 + r25) * 31;
        boolean z7 = this.supportRingVideo;
        ?? r26 = z7;
        if (z7) {
            r26 = 1;
        }
        int i7 = (i6 + r26) * 31;
        boolean z8 = this.supportRingEbook;
        ?? r27 = z8;
        if (z8) {
            r27 = 1;
        }
        int i8 = (i7 + r27) * 31;
        boolean z9 = this.supportCamera;
        ?? r28 = z9;
        if (z9) {
            r28 = 1;
        }
        int i9 = (i8 + r28) * 31;
        boolean z10 = this.supportRingCall;
        ?? r29 = z10;
        if (z10) {
            r29 = 1;
        }
        int i10 = (i9 + r29) * 31;
        boolean z11 = this.supportRingGame;
        ?? r210 = z11;
        if (z11) {
            r210 = 1;
        }
        int i11 = (i10 + r210) * 31;
        boolean z12 = this.supportHeartMeasure;
        ?? r211 = z12;
        if (z12) {
            r211 = 1;
        }
        int i12 = (i11 + r211) * 31;
        boolean z13 = this.supportLongSit;
        ?? r212 = z13;
        if (z13) {
            r212 = 1;
        }
        int i13 = (i12 + r212) * 31;
        boolean z14 = this.supportDrink;
        ?? r213 = z14;
        if (z14) {
            r213 = 1;
        }
        int i14 = (i13 + r213) * 31;
        boolean z15 = this.supportSkinTemperature;
        ?? r214 = z15;
        if (z15) {
            r214 = 1;
        }
        int i15 = (i14 + r214) * 31;
        boolean z16 = this.supportNoSingleTemperature;
        ?? r215 = z16;
        if (z16) {
            r215 = 1;
        }
        int i16 = (i15 + r215) * 31;
        boolean z17 = this.supportNotification;
        ?? r216 = z17;
        if (z17) {
            r216 = 1;
        }
        int i17 = (i16 + r216) * 31;
        boolean z18 = this.supportCallReminder;
        ?? r217 = z18;
        if (z18) {
            r217 = 1;
        }
        int i18 = (i17 + r217) * 31;
        boolean z19 = this.supportRealTimeHr;
        ?? r218 = z19;
        if (z19) {
            r218 = 1;
        }
        int i19 = (i18 + r218) * 31;
        boolean z20 = this.supportRealTimeHrRemind;
        ?? r219 = z20;
        if (z20) {
            r219 = 1;
        }
        int i20 = (i19 + r219) * 31;
        boolean z21 = this.supportLoverInteract;
        return i20 + (z21 ? 1 : z21);
    }

    public final void setSupportAPPRevision(boolean z) {
        this.supportAPPRevision = z;
    }

    public final void setSupportBlePair(boolean z) {
        this.supportBlePair = z;
    }

    public final void setSupportCallReminder(boolean z) {
        this.supportCallReminder = z;
    }

    public final void setSupportCamera(boolean z) {
        this.supportCamera = z;
    }

    public final void setSupportDrink(boolean z) {
        this.supportDrink = z;
    }

    public final void setSupportGesture(boolean z) {
        this.supportGesture = z;
    }

    public final void setSupportHeartMeasure(boolean z) {
        this.supportHeartMeasure = z;
    }

    public final void setSupportLongSit(boolean z) {
        this.supportLongSit = z;
    }

    public final void setSupportLoverInteract(boolean z) {
        this.supportLoverInteract = z;
    }

    public final void setSupportMoslin(boolean z) {
        this.supportMoslin = z;
    }

    public final void setSupportNoSingleTemperature(boolean z) {
        this.supportNoSingleTemperature = z;
    }

    public final void setSupportNotification(boolean z) {
        this.supportNotification = z;
    }

    public final void setSupportRealTimeHr(boolean z) {
        this.supportRealTimeHr = z;
    }

    public final void setSupportRealTimeHrRemind(boolean z) {
        this.supportRealTimeHrRemind = z;
    }

    public final void setSupportRingCall(boolean z) {
        this.supportRingCall = z;
    }

    public final void setSupportRingEbook(boolean z) {
        this.supportRingEbook = z;
    }

    public final void setSupportRingGame(boolean z) {
        this.supportRingGame = z;
    }

    public final void setSupportRingMusic(boolean z) {
        this.supportRingMusic = z;
    }

    public final void setSupportRingVideo(boolean z) {
        this.supportRingVideo = z;
    }

    public final void setSupportSkinTemperature(boolean z) {
        this.supportSkinTemperature = z;
    }

    public final void setSupportTouch(boolean z) {
        this.supportTouch = z;
    }

    @NotNull
    public String toString() {
        return "DeviceFunctionSupport(supportTouch=" + this.supportTouch + ", supportMoslin=" + this.supportMoslin + ", supportAPPRevision=" + this.supportAPPRevision + ", supportBlePair=" + this.supportBlePair + ", supportGesture=" + this.supportGesture + ", supportRingMusic=" + this.supportRingMusic + ", supportRingVideo=" + this.supportRingVideo + ", supportRingEbook=" + this.supportRingEbook + ", supportCamera=" + this.supportCamera + ", supportRingCall=" + this.supportRingCall + ", supportRingGame=" + this.supportRingGame + ", supportHeartMeasure=" + this.supportHeartMeasure + ", supportLongSit=" + this.supportLongSit + ", supportDrink=" + this.supportDrink + ", supportSkinTemperature=" + this.supportSkinTemperature + ", supportNoSingleTemperature=" + this.supportNoSingleTemperature + ", supportNotification=" + this.supportNotification + ", supportCallReminder=" + this.supportCallReminder + ", supportRealTimeHr=" + this.supportRealTimeHr + ", supportRealTimeHrRemind=" + this.supportRealTimeHrRemind + ", supportLoverInteract=" + this.supportLoverInteract + ")";
    }

    public DeviceFunctionSupport(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21) {
        this.supportTouch = z;
        this.supportMoslin = z2;
        this.supportAPPRevision = z3;
        this.supportBlePair = z4;
        this.supportGesture = z5;
        this.supportRingMusic = z6;
        this.supportRingVideo = z7;
        this.supportRingEbook = z8;
        this.supportCamera = z9;
        this.supportRingCall = z10;
        this.supportRingGame = z11;
        this.supportHeartMeasure = z12;
        this.supportLongSit = z13;
        this.supportDrink = z14;
        this.supportSkinTemperature = z15;
        this.supportNoSingleTemperature = z16;
        this.supportNotification = z17;
        this.supportCallReminder = z18;
        this.supportRealTimeHr = z19;
        this.supportRealTimeHrRemind = z20;
        this.supportLoverInteract = z21;
    }

    public /* synthetic */ DeviceFunctionSupport(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? false : z5, (i & 32) != 0 ? false : z6, (i & 64) != 0 ? false : z7, (i & 128) != 0 ? false : z8, (i & 256) != 0 ? false : z9, (i & 512) != 0 ? false : z10, (i & EqConstants.CodeIndex.REALTIME_EQ_2) != 0 ? false : z11, (i & EqConstants.CodeIndex.GAMING_MODE_EQ) != 0 ? false : z12, (i & 4096) != 0 ? false : z13, (i & 8192) != 0 ? false : z14, (i & 16384) != 0 ? false : z15, (i & 32768) != 0 ? false : z16, (i & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0 ? false : z17, (i & 131072) != 0 ? false : z18, (i & 262144) != 0 ? false : z19, (i & 524288) != 0 ? false : z20, (i & 1048576) != 0 ? false : z21);
    }
}
