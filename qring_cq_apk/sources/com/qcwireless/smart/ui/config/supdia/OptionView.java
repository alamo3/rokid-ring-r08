package com.qcwireless.smart.ui.config.supdia;

import android.R;
import android.util.Log;
import android.widget.Toolbar;
import androidx.annotation.AnyRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public class OptionView {
    public static OptionView N;
    public int[] A;
    public List B;
    public List C;
    public int D;
    public float E;
    public boolean F;
    public int G;
    public String H;
    public String I;
    public String J;
    public String K;
    public boolean L;
    public AppCompatActivity M;
    public int a;
    public int b;
    public String c;
    public String d;
    public String e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public Toolbar.OnMenuItemClickListener m;
    public long n;
    public float o;
    public OptionViewAdditional p;
    public double q;
    public double r;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public String[] z;

    public static class Builder {
        public CreditCard creditCard() {
            return new CreditCard();
        }

        public MapsCard mapsCard() {
            return new MapsCard();
        }

        public NormalCard normalCard() {
            return new NormalCard();
        }
    }

    public static class CreditCard implements Card {
        public int a;
        public int b;
        public String c;
        public String d;
        public int e;
        public Toolbar.OnMenuItemClickListener i;
        public OptionViewAdditional m;
        public int n;
        public String o;
        public String p;
        public String q;
        public String r;
        public AppCompatActivity s;
        public boolean f = false;
        public boolean g = false;
        public boolean h = false;
        public long j = 500;
        public float k = 4.0f;
        public boolean l = true;
        public boolean t = false;

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public OptionView build() {
            return new OptionView(this);
        }

        public CreditCard setCVV(int i) {
            this.n = i;
            return this;
        }

        public CreditCard setCardCreation(AppCompatActivity appCompatActivity) {
            this.s = appCompatActivity;
            this.t = true;
            return this;
        }

        public CreditCard setCardExpiry(@Nullable String str) {
            this.p = str;
            return this;
        }

        public CreditCard setCardHolderName(@Nullable String str) {
            this.q = str;
            return this;
        }

        public CreditCard setCardNumber(@Nullable String str) {
            this.r = str;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public CreditCard colorTitle(@ColorRes int i) {
            this.a = i;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public CreditCard menuItem(@AnyRes int i) {
            if (i == 0) {
                Log.e("MenuItem", "Impossible to set Menu Item to 0! Please Check it");
            } else {
                this.b = i;
                this.f = true;
            }
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public CreditCard setAdditionalItem(@NotNull OptionViewAdditional optionViewAdditional) {
            this.m = optionViewAdditional;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public CreditCard setAutoAnimation(boolean z) {
            this.l = z;
            return this;
        }

        public CreditCard setCVV(String str) {
            this.o = str;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public CreditCard setCardRadius(float f) {
            if (f <= 0.0f) {
                Log.e("CardRadius", "Impossible to set Card Radius lower than 0! Please Check it");
            } else {
                this.k = f;
            }
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public CreditCard setDuration(long j) {
            if (j <= 0) {
                Log.e("Duration", "Impossible to set Duration lower than 0! Please Check it");
            } else {
                this.j = j;
            }
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public CreditCard setSwipeToDismiss(boolean z) {
            this.h = z;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public CreditCard subTitle(@NotNull String str) {
            this.d = str;
            this.g = true;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public CreditCard title(@NotNull String str) {
            this.c = str;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public CreditCard toolbarColor(@ColorRes int i) {
            if (i == 0) {
                Log.e("ToolbarColor", "Impossible to set Toolbar Color to 0, default value transparent is set! Please Check it");
                this.e = R.color.transparent;
            } else {
                this.e = i;
            }
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public CreditCard toolbarListener(@NotNull Toolbar.OnMenuItemClickListener onMenuItemClickListener) {
            this.i = onMenuItemClickListener;
            return this;
        }
    }

    public static class MapsCard implements Card {
        public int a;
        public int b;
        public String c;
        public String d;
        public String e;
        public int f;
        public int g;
        public Toolbar.OnMenuItemClickListener m;
        public OptionViewAdditional p;
        public double s;
        public double t;
        public String u;
        public int v;
        public String[] y;
        public int[] z;
        public boolean h = false;
        public boolean i = false;
        public boolean j = true;
        public boolean k = false;
        public boolean l = false;
        public long n = 500;
        public float o = 4.0f;
        public float q = 0.0f;
        public boolean r = true;
        public boolean w = true;
        public boolean x = false;
        public List A = new ArrayList();
        public List B = new ArrayList();
        public boolean C = false;

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public OptionView build() {
            return new OptionView(this);
        }

        public MapsCard setLocation() {
            return this;
        }

        public MapsCard setZoom(float f) {
            this.q = f;
            return this;
        }

        public MapsCard withStreetName(boolean z) {
            this.w = z;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public MapsCard colorTitle(@ColorRes int i) {
            this.a = i;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public MapsCard menuItem(@AnyRes int i) {
            if (i == 0) {
                Log.e("MenuItem", "Impossible to set Menu Item to 0! Please Check it");
            } else {
                this.b = i;
                this.h = true;
            }
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public MapsCard setAdditionalItem(@NotNull OptionViewAdditional optionViewAdditional) {
            this.p = optionViewAdditional;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public MapsCard setAutoAnimation(boolean z) {
            this.r = z;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public MapsCard setCardRadius(float f) {
            if (f <= 0.0f) {
                Log.e("CardRadius", "Impossible to set Card Radius lower than 0! Please Check it");
            } else {
                this.o = f;
            }
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public MapsCard setDuration(long j) {
            if (j <= 0) {
                Log.e("Duration", "Impossible to set Duration lower than 0! Please Check it");
            } else {
                this.n = j;
            }
            return this;
        }

        public MapsCard setLocation(double d, double d2) {
            this.x = true;
            this.C = false;
            this.s = d;
            this.t = d2;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public MapsCard setSwipeToDismiss(boolean z) {
            this.l = z;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public MapsCard subTitle(@NotNull String str) {
            this.e = str;
            this.k = true;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public MapsCard title(@NotNull String str) {
            this.c = str;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public MapsCard toolbarColor(@ColorRes int i) {
            if (i == 0) {
                Log.e("ToolbarColor", "Impossible to set Toolbar Color to 0, default value transparent is set! Please Check it");
                this.g = R.color.transparent;
            } else {
                this.g = i;
            }
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public MapsCard toolbarListener(@NotNull Toolbar.OnMenuItemClickListener onMenuItemClickListener) {
            this.m = onMenuItemClickListener;
            return this;
        }

        public MapsCard setLocation(double d, double d2, @NotNull String str) {
            this.x = true;
            this.C = false;
            this.s = d;
            this.t = d2;
            this.u = str;
            return this;
        }

        public MapsCard setLocation(double d, double d2, @NotNull String str, @DrawableRes int i) {
            this.x = true;
            this.C = false;
            this.s = d;
            this.t = d2;
            this.u = str;
            this.v = i;
            return this;
        }
    }

    public static class NormalCard implements Card {
        public int a;
        public int b;
        public String c;
        public String d;
        public String e;
        public int f;
        public int g;
        public Toolbar.OnMenuItemClickListener m;
        public OptionViewAdditional q;
        public boolean h = false;
        public boolean i = false;
        public boolean j = true;
        public boolean k = false;
        public boolean l = false;
        public long n = 500;
        public float o = 4.0f;
        public boolean p = true;

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public OptionView build() {
            return new OptionView(this);
        }

        public NormalCard image(@DrawableRes int i) {
            this.f = i;
            this.i = true;
            this.j = false;
            return this;
        }

        public NormalCard text(@NotNull String str) {
            this.d = str;
            this.i = false;
            this.j = true;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public NormalCard colorTitle(@ColorRes int i) {
            this.a = i;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public NormalCard menuItem(@AnyRes int i) {
            if (i == 0) {
                Log.e("MenuItem", "Impossible to set Menu Item to 0! Please Check it");
            } else {
                this.b = i;
                this.h = true;
            }
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public NormalCard setAdditionalItem(@NotNull OptionViewAdditional optionViewAdditional) {
            this.q = optionViewAdditional;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public NormalCard setAutoAnimation(boolean z) {
            this.p = z;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public NormalCard setCardRadius(float f) {
            if (f <= 0.0f) {
                Log.e("CardRadius", "Impossible to set Card Radius lower than 0! Please Check it");
            } else {
                this.o = f;
            }
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public NormalCard setDuration(long j) {
            if (j <= 0) {
                Log.e("Duration", "Impossible to set Duration lower than 0! Please Check it");
            } else {
                this.n = j;
            }
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public NormalCard setSwipeToDismiss(boolean z) {
            this.l = z;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public NormalCard subTitle(@NotNull String str) {
            this.e = str;
            this.k = true;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public NormalCard title(@NotNull String str) {
            this.c = str;
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public NormalCard toolbarColor(@ColorRes int i) {
            if (i == 0) {
                Log.e("ToolbarColor", "Impossible to set Toolbar Color to 0, default value transparent is set! Please Check it");
                this.g = R.color.transparent;
            } else {
                this.g = i;
            }
            return this;
        }

        @Override // com.qcwireless.smart.ui.config.supdia.Card
        public NormalCard toolbarListener(@NotNull Toolbar.OnMenuItemClickListener onMenuItemClickListener) {
            this.m = onMenuItemClickListener;
            return this;
        }
    }

    public OptionView(CreditCard creditCard) {
        this.h = false;
        this.i = false;
        this.j = true;
        this.k = false;
        this.l = false;
        this.n = 500L;
        this.o = 4.0f;
        this.p = null;
        this.t = true;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.E = 0.0f;
        this.F = true;
        this.L = false;
        if (creditCard.a == 0) {
            Log.e("ColorTitle", "Impossible to set Color Title to 0, default value BLACK is set! Please Check it");
            this.a = R.color.black;
        } else {
            this.a = creditCard.a;
        }
        if (creditCard.c == null) {
            Log.e("Title", "Impossible to set Title to null, default value empty string is set! Please Check it");
            this.c = "";
        } else {
            this.c = creditCard.c;
        }
        if (creditCard.e == 0) {
            Log.e("ToolbarColor", "Impossible to set Toolbar Color to 0, default value transparent is set! Please Check it");
            this.g = R.color.transparent;
        } else {
            this.g = creditCard.e;
        }
        this.b = creditCard.b;
        this.e = creditCard.d;
        this.m = creditCard.i;
        this.h = creditCard.f;
        this.k = creditCard.g;
        this.l = creditCard.h;
        this.n = creditCard.j;
        this.p = creditCard.m;
        this.o = creditCard.k;
        this.F = creditCard.l;
        this.G = creditCard.n;
        this.H = creditCard.o;
        this.I = creditCard.p;
        this.J = creditCard.q;
        this.K = creditCard.r;
        this.M = creditCard.s;
        this.L = creditCard.t;
        this.w = true;
        this.v = false;
        this.u = false;
    }

    @NotNull
    public static OptionView getOptionView() {
        return N;
    }

    public static void setOptionView(@NotNull OptionView optionView) {
        N = optionView;
    }

    public AppCompatActivity getActivity() {
        return this.M;
    }

    public String getCardHolderName() {
        return this.J;
    }

    public float getCardRadius() {
        return this.o;
    }

    public int getColorTitle() {
        return this.a;
    }

    public int getColorToolbar() {
        return this.g;
    }

    public String getCvv() {
        return this.H;
    }

    public String getDateYear() {
        return this.I;
    }

    public long getDuration() {
        return this.n;
    }

    public int getImage() {
        return this.f;
    }

    public int getIntCvv() {
        return this.G;
    }

    public double getLatitude() {
        return this.q;
    }

    public double getLongitude() {
        return this.r;
    }

    public float getMapsZoom() {
        return this.E;
    }

    public int getMarkerIcon() {
        return this.D;
    }

    public int[] getMarkerIconArray() {
        return this.A;
    }

    public List<Integer> getMarkerIconList() {
        return this.C;
    }

    public String getMarkerTitle() {
        return this.s;
    }

    public String[] getMarkerTitleArray() {
        return this.z;
    }

    public List<String> getMarkerTitleList() {
        return this.B;
    }

    public int getMenuItem() {
        return this.b;
    }

    @NotNull
    public OptionViewAdditional getOptionViewAdditional() {
        return this.p;
    }

    public String getRawCardNumber() {
        return this.K;
    }

    public String getSubTitle() {
        return this.e;
    }

    public String getText() {
        return this.d;
    }

    public String getTitle() {
        return this.c;
    }

    public Toolbar.OnMenuItemClickListener getToolbarListener() {
        return this.m;
    }

    public boolean isAutoAnimation() {
        return this.F;
    }

    public boolean isCreateCreditCard() {
        return this.L;
    }

    public boolean isImage() {
        return this.i;
    }

    public boolean isMenuItem() {
        return this.h;
    }

    public boolean isMultipleMarker() {
        return this.x;
    }

    public boolean isSingleMarker() {
        return this.y;
    }

    public boolean isStreetName() {
        return this.t;
    }

    public boolean isSubTitle() {
        return this.k;
    }

    public boolean isSwipeToDismiss() {
        return this.l;
    }

    public boolean isText() {
        return this.j;
    }

    public boolean isTypeCardCredit() {
        return this.w;
    }

    public boolean isTypeCardMaps() {
        return this.v;
    }

    public boolean isTypeCardNormal() {
        return this.u;
    }

    public OptionView(MapsCard mapsCard) {
        this.h = false;
        this.i = false;
        this.j = true;
        this.k = false;
        this.l = false;
        this.n = 500L;
        this.o = 4.0f;
        this.p = null;
        this.t = true;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.E = 0.0f;
        this.F = true;
        this.L = false;
        if (mapsCard.a == 0) {
            Log.e("ColorTitle", "Impossible to set Color Title to 0, default value BLACK is set! Please Check it");
            this.a = R.color.black;
        } else {
            this.a = mapsCard.a;
        }
        if (mapsCard.c == null) {
            Log.e("Title", "Impossible to set Title to null, default value empty string is set! Please Check it");
            this.c = "";
        } else {
            this.c = mapsCard.c;
        }
        if (mapsCard.g == 0) {
            Log.e("ToolbarColor", "Impossible to set Toolbar Color to 0, default value transparent is set! Please Check it");
            this.g = R.color.transparent;
        } else {
            this.g = mapsCard.g;
        }
        this.b = mapsCard.b;
        this.d = mapsCard.d;
        this.e = mapsCard.e;
        this.f = mapsCard.f;
        this.m = mapsCard.m;
        this.j = mapsCard.j;
        this.i = mapsCard.i;
        this.h = mapsCard.h;
        this.k = mapsCard.k;
        this.l = mapsCard.l;
        this.n = mapsCard.n;
        this.p = mapsCard.p;
        this.o = mapsCard.o;
        this.q = mapsCard.s;
        this.r = mapsCard.t;
        this.z = mapsCard.y;
        this.B = new ArrayList(mapsCard.A);
        this.s = mapsCard.u;
        this.t = mapsCard.w;
        this.y = mapsCard.x;
        this.x = mapsCard.C;
        this.D = mapsCard.v;
        this.A = mapsCard.z;
        this.C = mapsCard.B;
        this.E = mapsCard.q;
        this.F = mapsCard.r;
        this.v = true;
        this.u = false;
        this.w = false;
    }

    public OptionView(NormalCard normalCard) {
        this.h = false;
        this.i = false;
        this.j = true;
        this.k = false;
        this.l = false;
        this.n = 500L;
        this.o = 4.0f;
        this.p = null;
        this.t = true;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.E = 0.0f;
        this.F = true;
        this.L = false;
        if (normalCard.a == 0) {
            Log.e("ColorTitle", "Impossible to set Color Title to 0, default value BLACK is set! Please Check it");
            this.a = R.color.black;
        } else {
            this.a = normalCard.a;
        }
        if (normalCard.c == null) {
            Log.e("Title", "Impossible to set Title to null, default value empty string is set! Please Check it");
            this.c = "";
        } else {
            this.c = normalCard.c;
        }
        if (normalCard.g == 0) {
            Log.e("ToolbarColor", "Impossible to set Toolbar Color to 0, default value transparent is set! Please Check it");
            this.g = R.color.transparent;
        } else {
            this.g = normalCard.g;
        }
        this.b = normalCard.b;
        this.d = normalCard.d;
        this.e = normalCard.e;
        this.f = normalCard.f;
        this.m = normalCard.m;
        this.j = normalCard.j;
        this.i = normalCard.i;
        this.h = normalCard.h;
        this.k = normalCard.k;
        this.l = normalCard.l;
        this.n = normalCard.n;
        this.p = normalCard.q;
        this.o = normalCard.o;
        this.F = normalCard.p;
        this.u = true;
        this.v = false;
        this.w = false;
    }
}
