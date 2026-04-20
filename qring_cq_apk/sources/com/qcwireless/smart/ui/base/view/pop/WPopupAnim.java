package com.qcwireless.smart.ui.base.view.pop;

import com.qcwireless.smart.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/pop/WPopupAnim;", "", "<init>", "()V", "", "b", "I", "getANIM_FRIEND_CIRCLE", "()I", "ANIM_FRIEND_CIRCLE", "c", "getANIM_ALPHA", "ANIM_ALPHA", "d", "getANIM_SCALE_Y", "ANIM_SCALE_Y", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WPopupAnim {
    public static final WPopupAnim a = new WPopupAnim();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final int ANIM_FRIEND_CIRCLE = R.style.animFriendCircle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final int ANIM_ALPHA = R.style.animAlpha;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final int ANIM_SCALE_Y = R.style.animScaleY;

    private WPopupAnim() {
    }

    public final int getANIM_ALPHA() {
        return ANIM_ALPHA;
    }

    public final int getANIM_FRIEND_CIRCLE() {
        return ANIM_FRIEND_CIRCLE;
    }

    public final int getANIM_SCALE_Y() {
        return ANIM_SCALE_Y;
    }
}
