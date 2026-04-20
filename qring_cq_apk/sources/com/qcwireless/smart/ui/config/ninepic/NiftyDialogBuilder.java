package com.qcwireless.smart.ui.config.ninepic;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.config.ninepic.effects.BaseEffects;

/* JADX INFO: loaded from: classes4.dex */
public class NiftyDialogBuilder extends Dialog implements DialogInterface {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public Effectstype e;
    public LinearLayout f;
    public RelativeLayout g;
    public LinearLayout h;
    public LinearLayout i;
    public FrameLayout j;
    public View k;
    public View l;
    public TextView m;
    public TextView n;
    public ImageView o;
    public Button p;
    public Button q;
    public int r;
    public boolean s;

    public NiftyDialogBuilder(Context context) {
        super(context);
        this.a = "#FFFFFFFF";
        this.b = "#11000000";
        this.c = "#FFFFFFFF";
        this.d = "#FFE74C3C";
        this.e = null;
        this.r = -1;
        this.s = true;
        init(context);
    }

    public static NiftyDialogBuilder getInstance(Context context) {
        return new NiftyDialogBuilder(context, R.style.Customer_Dialog);
    }

    private void init(Context context) {
        setContentView(this.k);
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.qcwireless.smart.ui.config.ninepic.NiftyDialogBuilder.1
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                NiftyDialogBuilder.this.f.setVisibility(0);
                if (NiftyDialogBuilder.this.e == null) {
                    NiftyDialogBuilder.this.e = Effectstype.Slidetop;
                }
                NiftyDialogBuilder niftyDialogBuilder = NiftyDialogBuilder.this;
                niftyDialogBuilder.start(niftyDialogBuilder.e);
            }
        });
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.config.ninepic.NiftyDialogBuilder.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (NiftyDialogBuilder.this.s) {
                    NiftyDialogBuilder.this.dismiss();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void start(Effectstype effectstype) {
        BaseEffects animator = effectstype.getAnimator();
        if (this.r != -1) {
            animator.setDuration(Math.abs(r0));
        }
        animator.start(this.g);
    }

    private void toggleView(View view, Object obj) {
        if (obj == null) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.p.setVisibility(8);
        this.q.setVisibility(8);
    }

    public NiftyDialogBuilder isCancelable(boolean z) {
        this.s = z;
        setCancelable(z);
        return this;
    }

    public NiftyDialogBuilder isCancelableOnTouchOutside(boolean z) {
        this.s = z;
        setCanceledOnTouchOutside(z);
        return this;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        getWindow().setAttributes(attributes);
    }

    public NiftyDialogBuilder setButton1Click(View.OnClickListener onClickListener) {
        this.p.setOnClickListener(onClickListener);
        return this;
    }

    public NiftyDialogBuilder setButton2Click(View.OnClickListener onClickListener) {
        this.q.setOnClickListener(onClickListener);
        return this;
    }

    public NiftyDialogBuilder setCustomView(int i, Context context) {
        View viewInflate = View.inflate(context, i, null);
        if (this.j.getChildCount() > 0) {
            this.j.removeAllViews();
        }
        this.j.addView(viewInflate);
        this.j.setVisibility(0);
        return this;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }

    public void toDefault() {
        this.m.setTextColor(Color.parseColor("#FFFFFFFF"));
        this.l.setBackgroundColor(Color.parseColor("#11000000"));
        this.n.setTextColor(Color.parseColor("#FFFFFFFF"));
        this.f.setBackgroundColor(Color.parseColor("#FFE74C3C"));
    }

    public NiftyDialogBuilder withButton1Text(CharSequence charSequence) {
        this.p.setVisibility(0);
        this.p.setText(charSequence);
        return this;
    }

    public NiftyDialogBuilder withButton2Text(CharSequence charSequence) {
        this.q.setVisibility(0);
        this.q.setText(charSequence);
        return this;
    }

    public NiftyDialogBuilder withButtonDrawable(int i) {
        this.p.setBackgroundResource(i);
        this.q.setBackgroundResource(i);
        return this;
    }

    public NiftyDialogBuilder withDialogColor(String str) {
        this.f.getBackground().setColorFilter(ColorUtils.getColorFilter(Color.parseColor(str)));
        return this;
    }

    public NiftyDialogBuilder withDividerColor(String str) {
        this.l.setBackgroundColor(Color.parseColor(str));
        return this;
    }

    public NiftyDialogBuilder withDuration(int i) {
        this.r = i;
        return this;
    }

    public NiftyDialogBuilder withEffect(Effectstype effectstype) {
        this.e = effectstype;
        return this;
    }

    public NiftyDialogBuilder withIcon(int i) {
        this.o.setImageResource(i);
        return this;
    }

    public NiftyDialogBuilder withMessage(int i) {
        toggleView(this.h, Integer.valueOf(i));
        this.n.setText(i);
        return this;
    }

    public NiftyDialogBuilder withMessageColor(String str) {
        this.n.setTextColor(Color.parseColor(str));
        return this;
    }

    public NiftyDialogBuilder withTitle(CharSequence charSequence) {
        toggleView(this.i, charSequence);
        this.m.setText(charSequence);
        return this;
    }

    public NiftyDialogBuilder withTitleColor(String str) {
        this.m.setTextColor(Color.parseColor(str));
        return this;
    }

    public NiftyDialogBuilder withDividerColor(int i) {
        this.l.setBackgroundColor(i);
        return this;
    }

    public NiftyDialogBuilder withIcon(Drawable drawable) {
        this.o.setImageDrawable(drawable);
        return this;
    }

    public NiftyDialogBuilder withMessageColor(int i) {
        this.n.setTextColor(i);
        return this;
    }

    public NiftyDialogBuilder withTitleColor(int i) {
        this.m.setTextColor(i);
        return this;
    }

    public NiftyDialogBuilder withMessage(CharSequence charSequence) {
        toggleView(this.h, charSequence);
        this.n.setText(charSequence);
        return this;
    }

    public NiftyDialogBuilder withDialogColor(int i) {
        this.f.getBackground().setColorFilter(ColorUtils.getColorFilter(i));
        return this;
    }

    public NiftyDialogBuilder setCustomView(View view, Context context) {
        if (this.j.getChildCount() > 0) {
            this.j.removeAllViews();
        }
        this.j.addView(view);
        this.j.setVisibility(0);
        return this;
    }

    public NiftyDialogBuilder(Context context, int i) {
        super(context, i);
        this.a = "#FFFFFFFF";
        this.b = "#11000000";
        this.c = "#FFFFFFFF";
        this.d = "#FFE74C3C";
        this.e = null;
        this.r = -1;
        this.s = true;
        init(context);
    }
}
