package com.qcwireless.smart.ui.base.view.healthy;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import android.widget.ViewFlipper;
import com.qcwireless.smart.R;
import java.util.ArrayList;
import java.util.List;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
public class MarqueeView extends ViewFlipper implements SkinCompatSupportable {
    public Context a;
    public List b;
    public boolean c;
    public OnItemClickListener d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public int k;

    public interface OnItemClickListener {
        void onItemClick(int i, TextView textView);
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = false;
        this.e = 2000;
        this.f = 500;
        this.g = 14;
        this.h = -1;
        this.j = false;
        this.k = 19;
        init(context, attributeSet, 0);
    }

    private TextView createTextView(CharSequence charSequence, int i) {
        TextView textView = new TextView(this.a);
        textView.setMaxWidth((int) dp2px(this.a, 250.0f));
        textView.setMinWidth((int) dp2px(this.a, 220.0f));
        textView.setGravity(this.k);
        textView.setText(charSequence);
        textView.setTextColor(this.h);
        textView.setTextSize(this.g);
        textView.setSingleLine(this.j);
        textView.setTag(Integer.valueOf(i));
        return textView;
    }

    public static float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        this.a = context;
        if (this.b == null) {
            this.b = new ArrayList();
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.MarqueeViewStyle, i, 0);
        this.e = typedArrayObtainStyledAttributes.getInteger(R.styleable.MarqueeViewStyle_mvInterval, this.e);
        this.c = typedArrayObtainStyledAttributes.hasValue(R.styleable.MarqueeViewStyle_mvAnimDuration);
        this.j = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MarqueeViewStyle_mvSingleLine, false);
        this.f = typedArrayObtainStyledAttributes.getInteger(R.styleable.MarqueeViewStyle_mvAnimDuration, this.f);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.MarqueeViewStyle_mvTextSize)) {
            int dimension = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MarqueeViewStyle_mvTextSize, this.g);
            this.g = dimension;
            this.g = px2sp(this.a, dimension);
        }
        this.h = typedArrayObtainStyledAttributes.getColor(R.styleable.MarqueeViewStyle_mvTextColor, this.h);
        this.i = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MarqueeViewStyle_mvTextColor, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.MarqueeViewStyle_mvGravity, 0);
        if (i2 == 1) {
            this.k = 17;
        } else if (i2 == 2) {
            this.k = 21;
        }
        typedArrayObtainStyledAttributes.recycle();
        setFlipInterval(this.e);
        switchSkin();
    }

    private void resetAnimation() {
        clearAnimation();
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.a, R.anim.anim_marquee_in);
        if (this.c) {
            animationLoadAnimation.setDuration(this.f);
        }
        setInAnimation(animationLoadAnimation);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.a, R.anim.anim_marquee_out);
        if (this.c) {
            animationLoadAnimation2.setDuration(this.f);
        }
        setOutAnimation(animationLoadAnimation2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startWithFixedWidth(String str, int i) {
        int length = str.length();
        int iPx2dip = px2dip(this.a, i);
        int i2 = iPx2dip / this.g;
        if (iPx2dip == 0) {
            throw new RuntimeException("Please set MarqueeView width !");
        }
        ArrayList arrayList = new ArrayList();
        if (length <= i2) {
            arrayList.add(str);
        } else {
            int i3 = 0;
            int i4 = (length / i2) + (length % i2 != 0 ? 1 : 0);
            while (i3 < i4) {
                int i5 = i3 * i2;
                i3++;
                int i6 = i3 * i2;
                if (i6 >= length) {
                    i6 = length;
                }
                arrayList.add(str.substring(i5, i6));
            }
        }
        this.b.addAll(arrayList);
        start();
    }

    private void switchSkin() {
        try {
            int iCheckResourceId = SkinCompatHelper.checkResourceId(this.i);
            if (iCheckResourceId != 0) {
                this.h = SkinCompatResources.getColor(getContext(), iCheckResourceId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        switchSkin();
    }

    public List<? extends CharSequence> getNotices() {
        return this.b;
    }

    public int getPosition() {
        return ((Integer) getCurrentView().getTag()).intValue();
    }

    public int px2dip(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public int px2sp(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public void setNotices(List<? extends CharSequence> list) {
        this.b = list;
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.d = onItemClickListener;
    }

    public boolean start() {
        List list = this.b;
        boolean z = false;
        z = false;
        if (list != null && list.size() != 0) {
            removeAllViews();
            resetAnimation();
            for (final int i = 0; i < this.b.size(); i++) {
                final TextView textViewCreateTextView = createTextView((CharSequence) this.b.get(i), i);
                textViewCreateTextView.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.base.view.healthy.MarqueeView.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (MarqueeView.this.d != null) {
                            MarqueeView.this.d.onItemClick(i, textViewCreateTextView);
                        }
                    }
                });
                addView(textViewCreateTextView);
            }
            z = true;
            z = true;
            if (this.b.size() > 1) {
                startFlipping();
            } else {
                stopFlipping();
            }
        }
        return z;
    }

    public void startWithList(List<? extends CharSequence> list) {
        setNotices(list);
        start();
    }

    public void startWithText(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.qcwireless.smart.ui.base.view.healthy.MarqueeView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                MarqueeView.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                MarqueeView marqueeView = MarqueeView.this;
                marqueeView.startWithFixedWidth(str, marqueeView.getWidth());
            }
        });
    }
}
