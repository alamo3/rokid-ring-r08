package com.qcwireless.smart.ui.base.view.pullrefresh;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.scwang.smart.refresh.layout.util.SmartUtil;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceClassicsHeader extends ClassicsAbstract<DeviceClassicsHeader> implements RefreshHeader {
    public static final int H = R.id.srl_classics_update;
    public static String I = null;
    public static String J = null;
    public static String K = null;
    public static String L = null;
    public static String M = null;
    public static String N = null;
    public static String O = null;
    public static String P = null;
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public Context G;
    public String t;
    public Date u;
    public TextView v;
    public SharedPreferences w;
    public boolean x;
    public String y;
    public String z;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.view.pullrefresh.DeviceClassicsHeader$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RefreshState.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RefreshState.RefreshReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RefreshState.ReleaseToRefresh.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RefreshState.ReleaseToTwoLevel.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RefreshState.Loading.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public DeviceClassicsHeader(Context context) {
        this(context, null);
        this.G = context;
    }

    public long getLastUpdateTime() {
        SharedPreferences sharedPreferences = this.G.getSharedPreferences("DeviceClassicsHeader", 0);
        this.w = sharedPreferences;
        return sharedPreferences.getLong(this.t, 0L);
    }

    @Override // com.qcwireless.smart.ui.base.view.pullrefresh.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        if (z) {
            this.d.setText(this.C);
            if (this.u != null) {
                setLastUpdateTime(new Date());
            }
        } else {
            this.d.setText(this.D);
        }
        return super.onFinish(refreshLayout, z);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent, com.scwang.smart.refresh.layout.listener.OnStateChangedListener, com.scwang.smart.refresh.layout.api.RefreshHeader
    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.e;
        TextView textView = this.v;
        switch (AnonymousClass1.a[refreshState2.ordinal()]) {
            case 1:
                textView.setVisibility(this.x ? 0 : 8);
                break;
            case 2:
                break;
            case 3:
            case 4:
                this.d.setText(this.z);
                imageView.setVisibility(8);
                return;
            case 5:
                this.d.setText(this.B);
                imageView.animate().rotation(180.0f);
                return;
            case 6:
                this.d.setText(this.F);
                imageView.animate().rotation(0.0f);
                return;
            case 7:
                imageView.setVisibility(8);
                textView.setVisibility(this.x ? 4 : 8);
                this.d.setText(this.A);
                return;
            default:
                return;
        }
        this.d.setText(this.y);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }

    public DeviceClassicsHeader setEnableLastTime(boolean z) {
        TextView textView = this.v;
        this.x = z;
        textView.setVisibility(z ? 0 : 8);
        RefreshKernel refreshKernel = this.g;
        if (refreshKernel != null) {
            refreshKernel.requestRemeasureHeightFor(this);
        }
        return this;
    }

    public DeviceClassicsHeader setLastUpdateText(CharSequence charSequence) {
        this.u = null;
        this.v.setText(charSequence);
        return this;
    }

    @SuppressLint({"StringFormatInvalid"})
    public DeviceClassicsHeader setLastUpdateTime(Date date) {
        this.u = date;
        this.v.setText(this.G.getString(R.string.srl_header_update, new DateUtil(date).getMMdd_HHmmDate()));
        if (this.w != null && !isInEditMode()) {
            this.w.edit().putLong(this.t, date.getTime()).apply();
        }
        return this;
    }

    public DeviceClassicsHeader setTextSizeTime(float f) {
        this.v.setTextSize(f);
        RefreshKernel refreshKernel = this.g;
        if (refreshKernel != null) {
            refreshKernel.requestRemeasureHeightFor(this);
        }
        return this;
    }

    public DeviceClassicsHeader setTextTimeMarginTop(float f) {
        TextView textView = this.v;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        marginLayoutParams.topMargin = SmartUtil.dp2px(f);
        textView.setLayoutParams(marginLayoutParams);
        return this;
    }

    public DeviceClassicsHeader setTextTimeMarginTopPx(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.v.getLayoutParams();
        marginLayoutParams.topMargin = i;
        this.v.setLayoutParams(marginLayoutParams);
        return this;
    }

    @Override // com.qcwireless.smart.ui.base.view.pullrefresh.ClassicsAbstract
    public DeviceClassicsHeader setAccentColor(@ColorInt int i) {
        this.v.setTextColor((16777215 & i) | (-872415232));
        return (DeviceClassicsHeader) super.setAccentColor(i);
    }

    public DeviceClassicsHeader(Context context, AttributeSet attributeSet) {
        FragmentManager supportFragmentManager;
        super(context, attributeSet, 0);
        this.t = "LAST_UPDATE_TIME";
        this.x = false;
        this.G = context;
        View.inflate(context, R.layout.srl_classics_header, this);
        ImageView imageView = (ImageView) findViewById(R.id.srl_classics_arrow);
        this.e = imageView;
        TextView textView = (TextView) findViewById(R.id.srl_classics_update);
        this.v = textView;
        ImageView imageView2 = (ImageView) findViewById(R.id.srl_classics_progress);
        this.f = imageView2;
        this.d = (TextView) findViewById(R.id.srl_classics_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ClassicsHeader);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) imageView.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) imageView2.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) new ConstraintLayout.LayoutParams(-2, -2)).topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ClassicsHeader_srlTextTimeMarginTop, SmartUtil.dp2px(0.0f));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ClassicsHeader_srlDrawableMarginRight, SmartUtil.dp2px(20.0f));
        ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = dimensionPixelSize;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = dimensionPixelSize;
        ((ViewGroup.MarginLayoutParams) layoutParams).width = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableArrowSize, ((ViewGroup.MarginLayoutParams) layoutParams).width);
        ((ViewGroup.MarginLayoutParams) layoutParams).height = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableArrowSize, ((ViewGroup.MarginLayoutParams) layoutParams).height);
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableProgressSize, ((ViewGroup.MarginLayoutParams) layoutParams2).width);
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableProgressSize, ((ViewGroup.MarginLayoutParams) layoutParams2).height);
        ((ViewGroup.MarginLayoutParams) layoutParams).width = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableSize, ((ViewGroup.MarginLayoutParams) layoutParams).width);
        ((ViewGroup.MarginLayoutParams) layoutParams).height = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableSize, ((ViewGroup.MarginLayoutParams) layoutParams).height);
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableSize, ((ViewGroup.MarginLayoutParams) layoutParams2).width);
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableSize, ((ViewGroup.MarginLayoutParams) layoutParams2).height);
        this.m = typedArrayObtainStyledAttributes.getInt(R.styleable.ClassicsHeader_srlFinishDuration, this.m);
        this.x = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ClassicsHeader_srlEnableLastTime, this.x);
        this.b = SpinnerStyle.i[typedArrayObtainStyledAttributes.getInt(R.styleable.ClassicsHeader_srlClassicsSpinnerStyle, this.b.a)];
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsHeader_srlDrawableArrow)) {
            this.e.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ClassicsHeader_srlDrawableArrow));
        } else if (this.e.getDrawable() == null) {
            ArrowDrawable arrowDrawable = new ArrowDrawable();
            this.h = arrowDrawable;
            arrowDrawable.setColor(-10066330);
            this.e.setImageDrawable(this.h);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsHeader_srlDrawableProgress)) {
            this.f.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ClassicsHeader_srlDrawableProgress));
        } else if (this.f.getDrawable() == null) {
            ProgressDrawable progressDrawable = new ProgressDrawable();
            this.i = progressDrawable;
            progressDrawable.setColor(-10066330);
            this.f.setImageDrawable(this.i);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsHeader_srlTextSizeTitle)) {
            this.d.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ClassicsHeader_srlTextSizeTitle, SmartUtil.dp2px(16.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsHeader_srlTextSizeTime)) {
            this.v.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ClassicsHeader_srlTextSizeTime, SmartUtil.dp2px(12.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsHeader_srlPrimaryColor)) {
            super.setPrimaryColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ClassicsHeader_srlPrimaryColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsHeader_srlAccentColor)) {
            setAccentColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ClassicsHeader_srlAccentColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsHeader_srlTextPulling)) {
            this.y = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsHeader_srlTextPulling);
        } else {
            String str = I;
            if (str != null) {
                this.y = str;
            } else {
                this.y = context.getString(R.string.srl_header_pulling);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsHeader_srlTextLoading)) {
            this.A = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsHeader_srlTextLoading);
        } else {
            String str2 = K;
            if (str2 != null) {
                this.A = str2;
            } else {
                this.A = context.getString(R.string.srl_header_loading);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsHeader_srlTextRelease)) {
            this.B = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsHeader_srlTextRelease);
        } else {
            String str3 = L;
            if (str3 != null) {
                this.B = str3;
            } else {
                this.B = context.getString(R.string.srl_header_release);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsHeader_srlTextFinish)) {
            this.C = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsHeader_srlTextFinish);
        } else {
            String str4 = M;
            if (str4 != null) {
                this.C = str4;
            } else {
                this.C = context.getString(R.string.srl_header_finish);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsHeader_srlTextFailed)) {
            this.D = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsHeader_srlTextFailed);
        } else {
            String str5 = N;
            if (str5 != null) {
                this.D = str5;
            } else {
                this.D = context.getString(R.string.srl_header_failed);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsHeader_srlTextSecondary)) {
            this.F = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsHeader_srlTextSecondary);
        } else {
            String str6 = P;
            if (str6 != null) {
                this.F = str6;
            } else {
                this.F = context.getString(R.string.srl_header_secondary);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsHeader_srlTextRefreshing)) {
            this.z = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsHeader_srlTextRefreshing);
        } else {
            String str7 = J;
            if (str7 != null) {
                this.z = str7;
            } else {
                this.z = context.getString(R.string.srl_header_refreshing);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.ClassicsHeader_srlTextUpdate)) {
            this.E = typedArrayObtainStyledAttributes.getString(R.styleable.ClassicsHeader_srlTextUpdate);
        } else {
            String str8 = O;
            if (str8 != null) {
                this.E = str8;
            } else {
                this.E = context.getString(R.string.srl_header_update);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        textView.setVisibility(this.x ? 0 : 8);
        this.d.setText(isInEditMode() ? this.z : this.y);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
        try {
            if ((context instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager()) != null && supportFragmentManager.getFragments().size() > 0) {
                setLastUpdateTime(new Date());
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.t += context.getClass().getName();
        this.w = context.getSharedPreferences("DeviceClassicsHeader", 0);
        setLastUpdateTime(new Date(this.w.getLong(this.t, System.currentTimeMillis())));
    }

    public DeviceClassicsHeader setTextSizeTime(int i, float f) {
        this.v.setTextSize(i, f);
        RefreshKernel refreshKernel = this.g;
        if (refreshKernel != null) {
            refreshKernel.requestRemeasureHeightFor(this);
        }
        return this;
    }
}
