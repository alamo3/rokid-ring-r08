package androidx.constraintlayout.motion.widget;

import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class DesignTool implements ProxyInterface {
    public static final HashMap g;
    public static final HashMap h;
    public final MotionLayout a;
    public MotionScene b;
    public String c = null;
    public String d = null;
    public int e = -1;
    public int f = -1;

    static {
        HashMap map = new HashMap();
        g = map;
        HashMap map2 = new HashMap();
        h = map2;
        map.put(Pair.create(4, 4), "layout_constraintBottom_toBottomOf");
        map.put(Pair.create(4, 3), "layout_constraintBottom_toTopOf");
        map.put(Pair.create(3, 4), "layout_constraintTop_toBottomOf");
        map.put(Pair.create(3, 3), "layout_constraintTop_toTopOf");
        map.put(Pair.create(6, 6), "layout_constraintStart_toStartOf");
        map.put(Pair.create(6, 7), "layout_constraintStart_toEndOf");
        map.put(Pair.create(7, 6), "layout_constraintEnd_toStartOf");
        map.put(Pair.create(7, 7), "layout_constraintEnd_toEndOf");
        map.put(Pair.create(1, 1), "layout_constraintLeft_toLeftOf");
        map.put(Pair.create(1, 2), "layout_constraintLeft_toRightOf");
        map.put(Pair.create(2, 2), "layout_constraintRight_toRightOf");
        map.put(Pair.create(2, 1), "layout_constraintRight_toLeftOf");
        map.put(Pair.create(5, 5), "layout_constraintBaseline_toBaselineOf");
        map2.put("layout_constraintBottom_toBottomOf", "layout_marginBottom");
        map2.put("layout_constraintBottom_toTopOf", "layout_marginBottom");
        map2.put("layout_constraintTop_toBottomOf", "layout_marginTop");
        map2.put("layout_constraintTop_toTopOf", "layout_marginTop");
        map2.put("layout_constraintStart_toStartOf", "layout_marginStart");
        map2.put("layout_constraintStart_toEndOf", "layout_marginStart");
        map2.put("layout_constraintEnd_toStartOf", "layout_marginEnd");
        map2.put("layout_constraintEnd_toEndOf", "layout_marginEnd");
        map2.put("layout_constraintLeft_toLeftOf", "layout_marginLeft");
        map2.put("layout_constraintLeft_toRightOf", "layout_marginLeft");
        map2.put("layout_constraintRight_toRightOf", "layout_marginRight");
        map2.put("layout_constraintRight_toLeftOf", "layout_marginRight");
    }

    public DesignTool(MotionLayout motionLayout) {
        this.a = motionLayout;
    }

    private static void Connect(int i, ConstraintSet constraintSet, View view, HashMap<String, String> map, int i2, int i3) {
        String str = (String) g.get(Pair.create(Integer.valueOf(i2), Integer.valueOf(i3)));
        String str2 = map.get(str);
        if (str2 != null) {
            String str3 = (String) h.get(str);
            constraintSet.connect(view.getId(), i2, Integer.parseInt(str2), i3, str3 != null ? GetPxFromDp(i, map.get(str3)) : 0);
        }
    }

    private static int GetPxFromDp(int i, String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(100)) == -1) {
            return 0;
        }
        return (int) ((Integer.valueOf(str.substring(0, iIndexOf)).intValue() * i) / 160.0f);
    }

    private static void SetAbsolutePositions(int i, ConstraintSet constraintSet, View view, HashMap<String, String> map) {
        String str = map.get("layout_editor_absoluteX");
        if (str != null) {
            constraintSet.setEditorAbsoluteX(view.getId(), GetPxFromDp(i, str));
        }
        String str2 = map.get("layout_editor_absoluteY");
        if (str2 != null) {
            constraintSet.setEditorAbsoluteY(view.getId(), GetPxFromDp(i, str2));
        }
    }

    private static void SetBias(ConstraintSet constraintSet, View view, HashMap<String, String> map, int i) {
        String str = map.get(i == 1 ? "layout_constraintVertical_bias" : "layout_constraintHorizontal_bias");
        if (str != null) {
            if (i == 0) {
                constraintSet.setHorizontalBias(view.getId(), Float.parseFloat(str));
            } else if (i == 1) {
                constraintSet.setVerticalBias(view.getId(), Float.parseFloat(str));
            }
        }
    }

    private static void SetDimensions(int i, ConstraintSet constraintSet, View view, HashMap<String, String> map, int i2) {
        String str = map.get(i2 == 1 ? "layout_height" : "layout_width");
        if (str != null) {
            int iGetPxFromDp = !str.equalsIgnoreCase("wrap_content") ? GetPxFromDp(i, str) : -2;
            if (i2 == 0) {
                constraintSet.constrainWidth(view.getId(), iGetPxFromDp);
            } else {
                constraintSet.constrainHeight(view.getId(), iGetPxFromDp);
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public int designAccess(int i, String str, Object obj, float[] fArr, int i2, float[] fArr2, int i3) {
        MotionController motionController;
        View view = (View) obj;
        if (i != 0) {
            MotionLayout motionLayout = this.a;
            if (motionLayout.A == null || view == null || (motionController = (MotionController) motionLayout.K.get(view)) == null) {
                return -1;
            }
        } else {
            motionController = null;
        }
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            int duration = this.a.A.getDuration() / 16;
            motionController.buildPath(fArr2, duration);
            return duration;
        }
        if (i == 2) {
            int duration2 = this.a.A.getDuration() / 16;
            motionController.buildKeyFrames(fArr2, null);
            return duration2;
        }
        if (i != 3) {
            return -1;
        }
        this.a.A.getDuration();
        return motionController.getAttributeValues(str, fArr2, i3);
    }

    public void disableAutoTransition(boolean z) {
        this.a.disableAutoTransition(z);
    }

    public void dumpConstraintSet(String str) {
        MotionLayout motionLayout = this.a;
        if (motionLayout.A == null) {
            motionLayout.A = this.b;
        }
        int iLookUpConstraintId = motionLayout.lookUpConstraintId(str);
        System.out.println(" dumping  " + str + " (" + iLookUpConstraintId + ")");
        try {
            this.a.A.getConstraintSet(iLookUpConstraintId).dump(this.a.A, new int[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getAnimationKeyFrames(Object obj, float[] fArr) {
        MotionScene motionScene = this.a.A;
        if (motionScene == null) {
            return -1;
        }
        int duration = motionScene.getDuration() / 16;
        MotionController motionController = (MotionController) this.a.K.get(obj);
        if (motionController == null) {
            return 0;
        }
        motionController.buildKeyFrames(fArr, null);
        return duration;
    }

    public int getAnimationPath(Object obj, float[] fArr, int i) {
        MotionLayout motionLayout = this.a;
        if (motionLayout.A == null) {
            return -1;
        }
        MotionController motionController = (MotionController) motionLayout.K.get(obj);
        if (motionController == null) {
            return 0;
        }
        motionController.buildPath(fArr, i);
        return i;
    }

    public void getAnimationRectangles(Object obj, float[] fArr) {
        MotionScene motionScene = this.a.A;
        if (motionScene == null) {
            return;
        }
        int duration = motionScene.getDuration() / 16;
        MotionController motionController = (MotionController) this.a.K.get(obj);
        if (motionController == null) {
            return;
        }
        motionController.buildRectangles(fArr, duration);
    }

    public String getEndState() {
        int endState = this.a.getEndState();
        if (this.f == endState) {
            return this.d;
        }
        String constraintSetNames = this.a.getConstraintSetNames(endState);
        if (constraintSetNames != null) {
            this.d = constraintSetNames;
            this.f = endState;
        }
        return constraintSetNames;
    }

    public int getKeyFrameInfo(Object obj, int i, int[] iArr) {
        MotionController motionController = (MotionController) this.a.K.get((View) obj);
        if (motionController == null) {
            return 0;
        }
        return motionController.getKeyFrameInfo(i, iArr);
    }

    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public float getKeyFramePosition(Object obj, int i, float f, float f2) {
        MotionController motionController;
        if ((obj instanceof View) && (motionController = (MotionController) this.a.K.get((View) obj)) != null) {
            return motionController.getKeyFrameParameter(i, f, f2);
        }
        return 0.0f;
    }

    public int getKeyFramePositions(Object obj, int[] iArr, float[] fArr) {
        MotionController motionController = (MotionController) this.a.K.get((View) obj);
        if (motionController == null) {
            return 0;
        }
        return motionController.getKeyFramePositions(iArr, fArr);
    }

    public Object getKeyframe(int i, int i2, int i3) {
        MotionLayout motionLayout = this.a;
        MotionScene motionScene = motionLayout.A;
        if (motionScene == null) {
            return null;
        }
        return motionScene.getKeyFrame(motionLayout.getContext(), i, i2, i3);
    }

    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public Object getKeyframeAtLocation(Object obj, float f, float f2) {
        MotionController motionController;
        View view = (View) obj;
        MotionLayout motionLayout = this.a;
        if (motionLayout.A == null) {
            return -1;
        }
        if (view == null || (motionController = (MotionController) motionLayout.K.get(view)) == null) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        return motionController.getPositionKeyframe(viewGroup.getWidth(), viewGroup.getHeight(), f, f2);
    }

    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public Boolean getPositionKeyframe(Object obj, Object obj2, float f, float f2, String[] strArr, float[] fArr) {
        if (!(obj instanceof KeyPositionBase)) {
            return Boolean.FALSE;
        }
        View view = (View) obj2;
        ((MotionController) this.a.K.get(view)).positionKeyframe(view, (KeyPositionBase) obj, f, f2, strArr, fArr);
        this.a.rebuildScene();
        this.a.S = true;
        return Boolean.TRUE;
    }

    public float getProgress() {
        return this.a.getProgress();
    }

    public String getStartState() {
        int startState = this.a.getStartState();
        if (this.e == startState) {
            return this.c;
        }
        String constraintSetNames = this.a.getConstraintSetNames(startState);
        if (constraintSetNames != null) {
            this.c = constraintSetNames;
            this.e = startState;
        }
        return this.a.getConstraintSetNames(startState);
    }

    public String getState() {
        if (this.c != null && this.d != null) {
            float progress = getProgress();
            if (progress <= 0.01f) {
                return this.c;
            }
            if (progress >= 0.99f) {
                return this.d;
            }
        }
        return this.c;
    }

    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public long getTransitionTimeMs() {
        return this.a.getTransitionTimeMs();
    }

    public boolean isInTransition() {
        return (this.c == null || this.d == null) ? false : true;
    }

    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public void setAttributes(int i, String str, Object obj, Object obj2) {
        View view = (View) obj;
        HashMap map = (HashMap) obj2;
        int iLookUpConstraintId = this.a.lookUpConstraintId(str);
        ConstraintSet constraintSet = this.a.A.getConstraintSet(iLookUpConstraintId);
        if (constraintSet == null) {
            return;
        }
        constraintSet.clear(view.getId());
        SetDimensions(i, constraintSet, view, map, 0);
        SetDimensions(i, constraintSet, view, map, 1);
        Connect(i, constraintSet, view, map, 6, 6);
        Connect(i, constraintSet, view, map, 6, 7);
        Connect(i, constraintSet, view, map, 7, 7);
        Connect(i, constraintSet, view, map, 7, 6);
        Connect(i, constraintSet, view, map, 1, 1);
        Connect(i, constraintSet, view, map, 1, 2);
        Connect(i, constraintSet, view, map, 2, 2);
        Connect(i, constraintSet, view, map, 2, 1);
        Connect(i, constraintSet, view, map, 3, 3);
        Connect(i, constraintSet, view, map, 3, 4);
        Connect(i, constraintSet, view, map, 4, 3);
        Connect(i, constraintSet, view, map, 4, 4);
        Connect(i, constraintSet, view, map, 5, 5);
        SetBias(constraintSet, view, map, 0);
        SetBias(constraintSet, view, map, 1);
        SetAbsolutePositions(i, constraintSet, view, map);
        this.a.updateState(iLookUpConstraintId, constraintSet);
        this.a.requestLayout();
    }

    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public void setKeyFrame(Object obj, int i, String str, Object obj2) {
        MotionScene motionScene = this.a.A;
        if (motionScene != null) {
            motionScene.setKeyframe((View) obj, i, str, obj2);
            MotionLayout motionLayout = this.a;
            motionLayout.Q = i / 100.0f;
            motionLayout.O = 0.0f;
            motionLayout.rebuildScene();
            this.a.evaluate(true);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public boolean setKeyFramePosition(Object obj, int i, int i2, float f, float f2) {
        if (!(obj instanceof View)) {
            return false;
        }
        MotionLayout motionLayout = this.a;
        if (motionLayout.A != null) {
            MotionController motionController = (MotionController) motionLayout.K.get(obj);
            MotionLayout motionLayout2 = this.a;
            int i3 = (int) (motionLayout2.N * 100.0f);
            if (motionController != null) {
                View view = (View) obj;
                if (motionLayout2.A.hasKeyFramePosition(view, i3)) {
                    float keyFrameParameter = motionController.getKeyFrameParameter(2, f, f2);
                    float keyFrameParameter2 = motionController.getKeyFrameParameter(5, f, f2);
                    this.a.A.setKeyframe(view, i3, "motion:percentX", Float.valueOf(keyFrameParameter));
                    this.a.A.setKeyframe(view, i3, "motion:percentY", Float.valueOf(keyFrameParameter2));
                    this.a.rebuildScene();
                    this.a.evaluate(true);
                    this.a.invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    public void setKeyframe(Object obj, String str, Object obj2) {
        if (obj instanceof Key) {
            ((Key) obj).setValue(str, obj2);
            this.a.rebuildScene();
            this.a.S = true;
        }
    }

    public void setState(String str) {
        if (str == null) {
            str = "motion_base";
        }
        if (this.c == str) {
            return;
        }
        this.c = str;
        this.d = null;
        MotionLayout motionLayout = this.a;
        if (motionLayout.A == null) {
            motionLayout.A = this.b;
        }
        int iLookUpConstraintId = motionLayout.lookUpConstraintId(str);
        this.e = iLookUpConstraintId;
        if (iLookUpConstraintId != 0) {
            if (iLookUpConstraintId == this.a.getStartState()) {
                this.a.setProgress(0.0f);
            } else if (iLookUpConstraintId == this.a.getEndState()) {
                this.a.setProgress(1.0f);
            } else {
                this.a.transitionToState(iLookUpConstraintId);
                this.a.setProgress(1.0f);
            }
        }
        this.a.requestLayout();
    }

    @Override // androidx.constraintlayout.motion.widget.ProxyInterface
    public void setToolPosition(float f) {
        MotionLayout motionLayout = this.a;
        if (motionLayout.A == null) {
            motionLayout.A = this.b;
        }
        motionLayout.setProgress(f);
        this.a.evaluate(true);
        this.a.requestLayout();
        this.a.invalidate();
    }

    public void setTransition(String str, String str2) {
        MotionLayout motionLayout = this.a;
        if (motionLayout.A == null) {
            motionLayout.A = this.b;
        }
        int iLookUpConstraintId = motionLayout.lookUpConstraintId(str);
        int iLookUpConstraintId2 = this.a.lookUpConstraintId(str2);
        this.a.setTransition(iLookUpConstraintId, iLookUpConstraintId2);
        this.e = iLookUpConstraintId;
        this.f = iLookUpConstraintId2;
        this.c = str;
        this.d = str2;
    }

    public void setViewDebug(Object obj, int i) {
        MotionController motionController;
        if ((obj instanceof View) && (motionController = (MotionController) this.a.K.get(obj)) != null) {
            motionController.setDrawPath(i);
            this.a.invalidate();
        }
    }

    public Object getKeyframe(Object obj, int i, int i2) {
        if (this.a.A == null) {
            return null;
        }
        int id = ((View) obj).getId();
        MotionLayout motionLayout = this.a;
        return motionLayout.A.getKeyFrame(motionLayout.getContext(), i, id, i2);
    }
}
