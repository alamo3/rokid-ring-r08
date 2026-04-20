package androidx.transition;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"InlinedApi"})
class Styleable {
    public static final int[] a = {android.R.attr.targetClass, android.R.attr.targetId, android.R.attr.excludeId, android.R.attr.excludeClass, android.R.attr.targetName, android.R.attr.excludeName};
    public static final int[] b = {android.R.attr.fromScene, android.R.attr.toScene, android.R.attr.transition};
    public static final int[] c = {android.R.attr.interpolator, android.R.attr.duration, android.R.attr.startDelay, android.R.attr.matchOrder};
    public static final int[] d = {android.R.attr.resizeClip};
    public static final int[] e = {android.R.attr.transitionVisibilityMode};
    public static final int[] f = {android.R.attr.fadingMode};
    public static final int[] g = {android.R.attr.reparent, android.R.attr.reparentWithOverlay};
    public static final int[] h = {android.R.attr.slideEdge};
    public static final int[] i = {android.R.attr.transitionOrdering};
    public static final int[] j = {android.R.attr.minimumHorizontalAngle, android.R.attr.minimumVerticalAngle, android.R.attr.maximumAngle};
    public static final int[] k = {android.R.attr.patternPathData};

    public interface ArcMotion {
    }

    public interface ChangeBounds {
    }

    public interface ChangeTransform {
    }

    public interface Fade {
    }

    public interface PatternPathMotion {
    }

    public interface Slide {
    }

    public interface Transition {
    }

    public interface TransitionManager {
    }

    public interface TransitionSet {
    }

    public interface TransitionTarget {
    }

    public interface VisibilityTransition {
    }

    private Styleable() {
    }
}
