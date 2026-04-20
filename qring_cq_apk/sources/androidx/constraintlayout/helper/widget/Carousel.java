package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class Carousel extends MotionHelper {
    public int A;
    public int B;
    public float C;
    public int D;
    public int E;
    public int F;
    public Runnable G;
    public Adapter n;
    public final ArrayList o;
    public int p;
    public int q;
    public MotionLayout r;
    public int s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public int x;
    public float y;
    public int z;

    public interface Adapter {
        int count();

        void onNewItem(int i);

        void populate(View view, int i);
    }

    public Carousel(Context context) {
        super(context);
        this.n = null;
        this.o = new ArrayList();
        this.p = 0;
        this.q = 0;
        this.s = -1;
        this.t = false;
        this.u = -1;
        this.v = -1;
        this.w = -1;
        this.x = -1;
        this.y = 0.9f;
        this.z = 0;
        this.A = 4;
        this.B = 1;
        this.C = 2.0f;
        this.D = -1;
        this.E = 200;
        this.F = -1;
        this.G = new Runnable() { // from class: androidx.constraintlayout.helper.widget.Carousel.1
            @Override // java.lang.Runnable
            public void run() {
                Carousel.this.r.setProgress(0.0f);
                Carousel.this.updateItems();
                Carousel.this.n.onNewItem(Carousel.this.q);
                float velocity = Carousel.this.r.getVelocity();
                if (Carousel.this.B != 2 || velocity <= Carousel.this.C || Carousel.this.q >= Carousel.this.n.count() - 1) {
                    return;
                }
                final float f = velocity * Carousel.this.y;
                if (Carousel.this.q != 0 || Carousel.this.p <= Carousel.this.q) {
                    if (Carousel.this.q != Carousel.this.n.count() - 1 || Carousel.this.p >= Carousel.this.q) {
                        Carousel.this.r.post(new Runnable() { // from class: androidx.constraintlayout.helper.widget.Carousel.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Carousel.this.r.touchAnimateTo(5, 1.0f, f);
                            }
                        });
                    }
                }
            }
        };
    }

    private void enableAllTransitions(boolean z) {
        Iterator<MotionScene.Transition> it = this.r.getDefinedTransitions().iterator();
        while (it.hasNext()) {
            it.next().setEnabled(z);
        }
    }

    private boolean enableTransition(int i, boolean z) {
        MotionLayout motionLayout;
        MotionScene.Transition transition;
        if (i == -1 || (motionLayout = this.r) == null || (transition = motionLayout.getTransition(i)) == null || z == transition.isEnabled()) {
            return false;
        }
        transition.setEnabled(z);
        return true;
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Carousel);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.Carousel_carousel_firstView) {
                    this.s = typedArrayObtainStyledAttributes.getResourceId(index, this.s);
                } else if (index == R.styleable.Carousel_carousel_backwardTransition) {
                    this.u = typedArrayObtainStyledAttributes.getResourceId(index, this.u);
                } else if (index == R.styleable.Carousel_carousel_forwardTransition) {
                    this.v = typedArrayObtainStyledAttributes.getResourceId(index, this.v);
                } else if (index == R.styleable.Carousel_carousel_emptyViewsBehavior) {
                    this.A = typedArrayObtainStyledAttributes.getInt(index, this.A);
                } else if (index == R.styleable.Carousel_carousel_previousState) {
                    this.w = typedArrayObtainStyledAttributes.getResourceId(index, this.w);
                } else if (index == R.styleable.Carousel_carousel_nextState) {
                    this.x = typedArrayObtainStyledAttributes.getResourceId(index, this.x);
                } else if (index == R.styleable.Carousel_carousel_touchUp_dampeningFactor) {
                    this.y = typedArrayObtainStyledAttributes.getFloat(index, this.y);
                } else if (index == R.styleable.Carousel_carousel_touchUpMode) {
                    this.B = typedArrayObtainStyledAttributes.getInt(index, this.B);
                } else if (index == R.styleable.Carousel_carousel_touchUp_velocityThreshold) {
                    this.C = typedArrayObtainStyledAttributes.getFloat(index, this.C);
                } else if (index == R.styleable.Carousel_carousel_infinite) {
                    this.t = typedArrayObtainStyledAttributes.getBoolean(index, this.t);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateItems$0() {
        this.r.setTransitionDuration(this.E);
        if (this.D < this.q) {
            this.r.transitionToState(this.w, this.E);
        } else {
            this.r.transitionToState(this.x, this.E);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateItems() {
        Adapter adapter = this.n;
        if (adapter == null || this.r == null || adapter.count() == 0) {
            return;
        }
        int size = this.o.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.o.get(i);
            int iCount = (this.q + i) - this.z;
            if (this.t) {
                if (iCount < 0) {
                    int i2 = this.A;
                    if (i2 != 4) {
                        updateViewVisibility(view, i2);
                    } else {
                        updateViewVisibility(view, 0);
                    }
                    if (iCount % this.n.count() == 0) {
                        this.n.populate(view, 0);
                    } else {
                        Adapter adapter2 = this.n;
                        adapter2.populate(view, adapter2.count() + (iCount % this.n.count()));
                    }
                } else if (iCount >= this.n.count()) {
                    if (iCount == this.n.count()) {
                        iCount = 0;
                    } else if (iCount > this.n.count()) {
                        iCount %= this.n.count();
                    }
                    int i3 = this.A;
                    if (i3 != 4) {
                        updateViewVisibility(view, i3);
                    } else {
                        updateViewVisibility(view, 0);
                    }
                    this.n.populate(view, iCount);
                } else {
                    updateViewVisibility(view, 0);
                    this.n.populate(view, iCount);
                }
            } else if (iCount < 0) {
                updateViewVisibility(view, this.A);
            } else if (iCount >= this.n.count()) {
                updateViewVisibility(view, this.A);
            } else {
                updateViewVisibility(view, 0);
                this.n.populate(view, iCount);
            }
        }
        int i4 = this.D;
        if (i4 != -1 && i4 != this.q) {
            this.r.post(new Runnable() { // from class: com.realsil.sdk.bbpro.t0.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$updateItems$0();
                }
            });
        } else if (i4 == this.q) {
            this.D = -1;
        }
        if (this.u == -1 || this.v == -1) {
            Log.w("Carousel", "No backward or forward transitions defined for Carousel!");
            return;
        }
        if (this.t) {
            return;
        }
        int iCount2 = this.n.count();
        if (this.q == 0) {
            enableTransition(this.u, false);
        } else {
            enableTransition(this.u, true);
            this.r.setTransition(this.u);
        }
        if (this.q == iCount2 - 1) {
            enableTransition(this.v, false);
        } else {
            enableTransition(this.v, true);
            this.r.setTransition(this.v);
        }
    }

    private boolean updateViewVisibility(View view, int i) {
        MotionLayout motionLayout = this.r;
        if (motionLayout == null) {
            return false;
        }
        boolean zUpdateViewVisibility = false;
        for (int i2 : motionLayout.getConstraintSetIds()) {
            zUpdateViewVisibility |= updateViewVisibility(i2, view, i);
        }
        return zUpdateViewVisibility;
    }

    public int getCount() {
        Adapter adapter = this.n;
        if (adapter != null) {
            return adapter.count();
        }
        return 0;
    }

    public int getCurrentIndex() {
        return this.q;
    }

    public void jumpToIndex(int i) {
        this.q = Math.max(0, Math.min(getCount() - 1, i));
        refresh();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @RequiresApi(api = 17)
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() instanceof MotionLayout) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            for (int i = 0; i < this.b; i++) {
                int i2 = this.a[i];
                View viewById = motionLayout.getViewById(i2);
                if (this.s == i2) {
                    this.z = i;
                }
                this.o.add(viewById);
            }
            this.r = motionLayout;
            if (this.B == 2) {
                MotionScene.Transition transition = motionLayout.getTransition(this.v);
                if (transition != null) {
                    transition.setOnTouchUp(5);
                }
                MotionScene.Transition transition2 = this.r.getTransition(this.u);
                if (transition2 != null) {
                    transition2.setOnTouchUp(5);
                }
            }
            updateItems();
        }
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionHelperInterface, androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    public void onTransitionChange(MotionLayout motionLayout, int i, int i2, float f) {
        this.F = i;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionHelperInterface, androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    public void onTransitionCompleted(MotionLayout motionLayout, int i) {
        int i2 = this.q;
        this.p = i2;
        if (i == this.x) {
            this.q = i2 + 1;
        } else if (i == this.w) {
            this.q = i2 - 1;
        }
        if (this.t) {
            if (this.q >= this.n.count()) {
                this.q = 0;
            }
            if (this.q < 0) {
                this.q = this.n.count() - 1;
            }
        } else {
            if (this.q >= this.n.count()) {
                this.q = this.n.count() - 1;
            }
            if (this.q < 0) {
                this.q = 0;
            }
        }
        if (this.p != this.q) {
            this.r.post(this.G);
        }
    }

    public void refresh() {
        int size = this.o.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.o.get(i);
            if (this.n.count() == 0) {
                updateViewVisibility(view, this.A);
            } else {
                updateViewVisibility(view, 0);
            }
        }
        this.r.rebuildScene();
        updateItems();
    }

    public void setAdapter(Adapter adapter) {
        this.n = adapter;
    }

    public void transitionToIndex(int i, int i2) {
        this.D = Math.max(0, Math.min(getCount() - 1, i));
        int iMax = Math.max(0, i2);
        this.E = iMax;
        this.r.setTransitionDuration(iMax);
        if (i < this.q) {
            this.r.transitionToState(this.w, this.E);
        } else {
            this.r.transitionToState(this.x, this.E);
        }
    }

    private boolean updateViewVisibility(int i, View view, int i2) {
        ConstraintSet.Constraint constraint;
        ConstraintSet constraintSet = this.r.getConstraintSet(i);
        if (constraintSet == null || (constraint = constraintSet.getConstraint(view.getId())) == null) {
            return false;
        }
        constraint.c.c = 1;
        view.setVisibility(i2);
        return true;
    }

    public Carousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = null;
        this.o = new ArrayList();
        this.p = 0;
        this.q = 0;
        this.s = -1;
        this.t = false;
        this.u = -1;
        this.v = -1;
        this.w = -1;
        this.x = -1;
        this.y = 0.9f;
        this.z = 0;
        this.A = 4;
        this.B = 1;
        this.C = 2.0f;
        this.D = -1;
        this.E = 200;
        this.F = -1;
        this.G = new Runnable() { // from class: androidx.constraintlayout.helper.widget.Carousel.1
            @Override // java.lang.Runnable
            public void run() {
                Carousel.this.r.setProgress(0.0f);
                Carousel.this.updateItems();
                Carousel.this.n.onNewItem(Carousel.this.q);
                float velocity = Carousel.this.r.getVelocity();
                if (Carousel.this.B != 2 || velocity <= Carousel.this.C || Carousel.this.q >= Carousel.this.n.count() - 1) {
                    return;
                }
                final float f = velocity * Carousel.this.y;
                if (Carousel.this.q != 0 || Carousel.this.p <= Carousel.this.q) {
                    if (Carousel.this.q != Carousel.this.n.count() - 1 || Carousel.this.p >= Carousel.this.q) {
                        Carousel.this.r.post(new Runnable() { // from class: androidx.constraintlayout.helper.widget.Carousel.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Carousel.this.r.touchAnimateTo(5, 1.0f, f);
                            }
                        });
                    }
                }
            }
        };
        init(context, attributeSet);
    }

    public Carousel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = null;
        this.o = new ArrayList();
        this.p = 0;
        this.q = 0;
        this.s = -1;
        this.t = false;
        this.u = -1;
        this.v = -1;
        this.w = -1;
        this.x = -1;
        this.y = 0.9f;
        this.z = 0;
        this.A = 4;
        this.B = 1;
        this.C = 2.0f;
        this.D = -1;
        this.E = 200;
        this.F = -1;
        this.G = new Runnable() { // from class: androidx.constraintlayout.helper.widget.Carousel.1
            @Override // java.lang.Runnable
            public void run() {
                Carousel.this.r.setProgress(0.0f);
                Carousel.this.updateItems();
                Carousel.this.n.onNewItem(Carousel.this.q);
                float velocity = Carousel.this.r.getVelocity();
                if (Carousel.this.B != 2 || velocity <= Carousel.this.C || Carousel.this.q >= Carousel.this.n.count() - 1) {
                    return;
                }
                final float f = velocity * Carousel.this.y;
                if (Carousel.this.q != 0 || Carousel.this.p <= Carousel.this.q) {
                    if (Carousel.this.q != Carousel.this.n.count() - 1 || Carousel.this.p >= Carousel.this.q) {
                        Carousel.this.r.post(new Runnable() { // from class: androidx.constraintlayout.helper.widget.Carousel.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Carousel.this.r.touchAnimateTo(5, 1.0f, f);
                            }
                        });
                    }
                }
            }
        };
        init(context, attributeSet);
    }
}
