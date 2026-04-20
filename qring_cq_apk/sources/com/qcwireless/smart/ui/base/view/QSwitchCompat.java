package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
public class QSwitchCompat extends SwitchCompat implements SkinCompatSupportable {
    public int T;
    public int U;
    public Context V;

    public QSwitchCompat(@NonNull Context context) {
        super(context);
        this.V = context;
        initView(context, null);
    }

    private void initView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SwitchCompat);
        this.T = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SwitchCompat_android_thumb, 0);
        this.U = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SwitchCompat_track, 0);
        typedArrayObtainStyledAttributes.recycle();
        switchSkin();
    }

    private void switchSkin() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.T);
        if (iCheckResourceId != 0) {
            setThumbDrawable(SkinCompatResources.getDrawable(this.V, iCheckResourceId));
        }
        int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.U);
        if (iCheckResourceId2 != 0) {
            setTrackDrawable(SkinCompatResources.getDrawable(this.V, iCheckResourceId2));
        }
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        switchSkin();
    }

    public QSwitchCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.V = context;
        initView(context, attributeSet);
    }

    public QSwitchCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.V = context;
        initView(context, attributeSet);
    }
}
