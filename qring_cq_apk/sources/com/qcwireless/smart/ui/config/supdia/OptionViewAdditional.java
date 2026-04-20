package com.qcwireless.smart.ui.config.supdia;

import android.R;
import android.util.Log;
import android.view.View;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public class OptionViewAdditional {
    public int a;
    public int b;
    public int c;
    public String d;
    public String e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public float m;
    public float n;
    public int o;
    public int p;
    public View.OnClickListener q;
    public View.OnClickListener r;
    public View.OnClickListener s;
    public View.OnClickListener t;
    public View.OnClickListener u;
    public View.OnClickListener v;

    public static class Builder {
        public int a;
        public int b;
        public int c;
        public String d;
        public String e;
        public boolean f = false;
        public boolean g = false;
        public boolean h = false;
        public boolean i = false;
        public boolean j = false;
        public int k;
        public int l;
        public float m;
        public float n;
        public View.OnClickListener o;
        public View.OnClickListener p;
        public View.OnClickListener q;
        public View.OnClickListener r;
        public View.OnClickListener s;
        public View.OnClickListener t;
        public int u;
        public int v;

        public OptionViewAdditional build() {
            return new OptionViewAdditional(this);
        }

        public Builder iconButton(@DrawableRes int... iArr) {
            if (iArr.length > 3) {
                Log.e("TextColorButton", "Impossible to set Icon Button value more than 3! Please Check it");
                throw new IllegalArgumentException("Impossible to set Icon Button value more than 3! Please Check it");
            }
            if (iArr.length > 0) {
                int i = iArr[0];
                if (i == 0) {
                    Log.e("Icon", "Impossible to set Icon to 0! Please Check it");
                } else {
                    this.a = i;
                    this.f = true;
                }
            }
            if (iArr.length > 1) {
                int i2 = iArr[1];
                if (i2 == 0) {
                    Log.e("Icon", "Impossible to set Icon to 0! Please Check it");
                } else {
                    this.b = i2;
                    this.g = true;
                }
            }
            if (iArr.length > 2) {
                int i3 = iArr[2];
                if (i3 == 0) {
                    Log.e("Icon", "Impossible to set Icon to 0! Please Check it");
                } else {
                    this.c = i3;
                    this.h = true;
                }
            }
            return this;
        }

        public Builder setOnClickListenerFab(@NotNull View.OnClickListener onClickListener) {
            this.t = onClickListener;
            return this;
        }

        public Builder setOnClickListenerIconButton(@NotNull View.OnClickListener... onClickListenerArr) {
            if (onClickListenerArr.length > 3) {
                Log.e("ListenerIconButton", "Impossible to set Listener Button value more than 3! Please Check it");
                throw new IllegalArgumentException("Impossible to set Listener Icon Button value more than 2! Please Check it");
            }
            if (onClickListenerArr.length > 0) {
                View.OnClickListener onClickListener = onClickListenerArr[0];
                if (onClickListener == null) {
                    Log.e("ListenerIconButton", "Impossible to set Listener Icon Button to null! Please Check it");
                } else {
                    this.o = onClickListener;
                }
            }
            if (onClickListenerArr.length > 1) {
                View.OnClickListener onClickListener2 = onClickListenerArr[1];
                if (onClickListener2 == null) {
                    Log.e("ListenerIconButton", "Impossible to set Listener Icon Button to null! Please Check it");
                } else {
                    this.p = onClickListener2;
                }
            }
            if (onClickListenerArr.length > 2) {
                if (onClickListenerArr[2] == null) {
                    Log.e("ListenerIconButton", "Impossible to set Listener Icon Button to null! Please Check it");
                } else {
                    this.q = onClickListenerArr[1];
                }
            }
            return this;
        }

        public Builder setOnClickListenerTextButton(@NotNull View.OnClickListener... onClickListenerArr) {
            if (onClickListenerArr.length > 2) {
                Log.e("ListenerTextButton", "Impossible to set Listener Button value more than 2! Please Check it");
                throw new IllegalArgumentException("Impossible to set Listener Icon Button value more than 2! Please Check it");
            }
            if (onClickListenerArr.length > 0) {
                View.OnClickListener onClickListener = onClickListenerArr[0];
                if (onClickListener == null) {
                    Log.e("ListenerTextButton", "Impossible to set Listener Text Button to null! Please Check it");
                } else {
                    this.r = onClickListener;
                }
            }
            if (onClickListenerArr.length > 1) {
                View.OnClickListener onClickListener2 = onClickListenerArr[1];
                if (onClickListener2 == null) {
                    Log.e("ListenerTextButton", "Impossible to set Listener Text Button to null! Please Check it");
                } else {
                    this.s = onClickListener2;
                }
            }
            return this;
        }

        public Builder textButton(@NotNull String... strArr) {
            if (strArr.length > 2) {
                Log.e("TextColorButton", "Impossible to set Text Button value more than 2! Please Check it");
                throw new IllegalArgumentException("Impossible to set Text Button value more than 2! Please Check it");
            }
            if (strArr.length > 0) {
                String str = strArr[0];
                if (str == null) {
                    Log.e("TextButton", "Impossible to set Text to null! Please Check it");
                } else {
                    this.d = str;
                    this.i = true;
                }
            }
            if (strArr.length > 1) {
                String str2 = strArr[1];
                if (str2 == null) {
                    Log.e("TextButton", "Impossible to set Text to null! Please Check it");
                } else {
                    this.e = str2;
                    this.j = true;
                }
            }
            return this;
        }

        public Builder textColorButton(@ColorRes int... iArr) {
            if (iArr.length > 2) {
                Log.e("TextColorButton", "Impossible to set Text Color Button value more than 2! Please Check it");
                throw new IllegalArgumentException("Impossible to set Text Color Button value more than 2! Please Check it");
            }
            if (iArr.length > 0) {
                int i = iArr[0];
                if (i == 0) {
                    Log.e("TextColorButton", "Impossible to set Text Color Button to 0, default value black is set! Please Check it");
                    this.k = R.color.black;
                } else {
                    this.k = i;
                }
            }
            if (iArr.length > 1) {
                int i2 = iArr[1];
                if (i2 == 0) {
                    Log.e("TextColorButton", "Impossible to set Text Color Button to 0, default value black is set! Please Check it");
                    this.l = R.color.black;
                } else {
                    this.l = i2;
                }
            }
            return this;
        }

        public Builder textSize(float... fArr) {
            if (fArr.length > 2) {
                Log.e("TextSizeButton", "Impossible to set Text Size value more than 2! Please Check it");
                throw new IllegalArgumentException("Impossible to set Text Size value more than 2! Please Check it");
            }
            if (fArr.length > 0) {
                float f = fArr[0];
                if (f == 0.0f) {
                    Log.e("TextSizeButton", "Impossible to set Text Size to 0, default value 15sp is set! Please Check it");
                    this.m = 15.0f;
                } else {
                    this.m = f;
                }
            }
            if (fArr.length > 1) {
                float f2 = fArr[1];
                if (f2 == 0.0f) {
                    Log.e("TextSizeButton", "Impossible to set Text Size to 0, default value 15sp is set! Please Check it");
                    this.n = 15.0f;
                } else {
                    this.n = f2;
                }
            }
            return this;
        }
    }

    public OptionViewAdditional(@NotNull Builder builder) {
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = false;
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
        this.d = builder.d;
        this.e = builder.e;
        this.i = builder.i;
        this.j = builder.j;
        this.f = builder.f;
        this.g = builder.g;
        this.h = builder.h;
        this.o = builder.u;
        this.p = builder.v;
        if (builder.t == null) {
            Log.w("ListenerFab", "Listener is not set!");
        } else {
            this.v = builder.t;
        }
        if (builder.o == null) {
            Log.w("ListenerIconButton1", "Listener is not set!");
        } else {
            this.q = builder.o;
        }
        if (builder.p == null) {
            Log.w("ListenerIconButton2", "Listener is not set!");
        } else {
            this.r = builder.p;
        }
        if (builder.q == null) {
            Log.w("ListenerIconButton3", "Listener is not set!");
        } else {
            this.s = builder.q;
        }
        if (builder.r == null) {
            Log.w("ListenerTextButton1", "Listener is not set!");
        } else {
            this.t = builder.r;
        }
        if (builder.s == null) {
            Log.w("ListenerTextButton2", "Listener is not set!");
        } else {
            this.u = builder.s;
        }
        if (builder.m == 0.0f) {
            Log.e("TextSizeButton1", "Impossible to set Text Size to 0, default value 15sp is set! Please Check it");
            this.m = 15.0f;
        } else {
            this.m = builder.m;
        }
        if (builder.n == 0.0f) {
            Log.e("TextSizeButton2", "Impossible to set Text Size to 0, default value 15sp is set! Please Check it");
            this.n = 15.0f;
        } else {
            this.n = builder.n;
        }
        if (builder.k == 0) {
            Log.e("TextColorButton1", "Impossible to set Text Color Button to 0, default value black is set! Please Check it");
            this.k = R.color.black;
        } else {
            this.k = builder.k;
        }
        if (builder.l != 0) {
            this.l = builder.l;
        } else {
            Log.e("TextColorButton2", "Impossible to set Text Color Button to 0, default value black is set! Please Check it");
            this.l = R.color.black;
        }
    }

    public int getFabBackgroundColor() {
        return this.o;
    }

    public int getFabIcon() {
        return this.p;
    }

    public int getIconBtn1() {
        return this.a;
    }

    public int getIconBtn2() {
        return this.b;
    }

    public int getIconBtn3() {
        return this.c;
    }

    @NotNull
    public View.OnClickListener getOnClickListenerFab() {
        return this.v;
    }

    @NotNull
    public View.OnClickListener getOnClickListenerIconBtn1() {
        return this.q;
    }

    @NotNull
    public View.OnClickListener getOnClickListenerIconBtn2() {
        return this.r;
    }

    @NotNull
    public View.OnClickListener getOnClickListenerIconBtn3() {
        return this.s;
    }

    @NotNull
    public View.OnClickListener getOnClickListenerTextBtn1() {
        return this.t;
    }

    @NotNull
    public View.OnClickListener getOnClickListenerTextBtn2() {
        return this.u;
    }

    public String getTextBtn1() {
        return this.d;
    }

    public String getTextBtn2() {
        return this.e;
    }

    public int getTextColorBtn1() {
        return this.k;
    }

    public int getTextColorBtn2() {
        return this.l;
    }

    public float getTextSizeBtn1() {
        return this.m;
    }

    public float getTextSizeBtn2() {
        return this.n;
    }

    public boolean isIconBtn1() {
        return this.f;
    }

    public boolean isIconBtn2() {
        return this.g;
    }

    public boolean isIconBtn3() {
        return this.h;
    }

    public boolean isTextBtn1() {
        return this.i;
    }

    public boolean isTextBtn2() {
        return this.j;
    }
}
