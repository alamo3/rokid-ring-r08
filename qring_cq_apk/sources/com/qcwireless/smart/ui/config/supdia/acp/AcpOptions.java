package com.qcwireless.smart.ui.config.supdia.acp;

/* JADX INFO: loaded from: classes4.dex */
public final class AcpOptions {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String[] f;
    public boolean g;
    public boolean h;

    public static class Builder {
        public String[] f;
        public String a = "此功能需要您授权，否则将不能正常使用";
        public String b = "您拒绝权限申请，此功能将不能正常使用，您可以去设置页面重新授权";
        public String c = "关闭";
        public String d = "设置权限";
        public String e = "我知道了";
        public boolean g = false;
        public boolean h = false;

        public AcpOptions build() {
            String[] strArr = this.f;
            if (strArr == null || strArr.length == 0) {
                throw new IllegalArgumentException("mPermissions no found...");
            }
            return new AcpOptions(this);
        }

        public Builder setDeniedCloseBtn(String str) {
            this.c = str;
            return this;
        }

        public Builder setDeniedMessage(String str) {
            this.b = str;
            return this;
        }

        public Builder setDeniedSettingBtn(String str) {
            this.d = str;
            return this;
        }

        public Builder setDialogCancelable(boolean z) {
            this.g = z;
            return this;
        }

        public Builder setDialogCanceledOnTouchOutside(boolean z) {
            this.h = z;
            return this;
        }

        public Builder setPermissions(String... strArr) {
            this.f = strArr;
            return this;
        }

        public Builder setRationalBtn(String str) {
            this.e = str;
            return this;
        }

        public Builder setRationalMessage(String str) {
            this.a = str;
            return this;
        }
    }

    public String getDeniedCloseBtn() {
        return this.c;
    }

    public String getDeniedMessage() {
        return this.b;
    }

    public String getDeniedSettingBtn() {
        return this.d;
    }

    public String[] getPermissions() {
        return this.f;
    }

    public String getRationalBtnText() {
        return this.e;
    }

    public String getRationalMessage() {
        return this.a;
    }

    public boolean isDialogCancelable() {
        return this.g;
    }

    public boolean isDialogCanceledOnTouchOutside() {
        return this.h;
    }

    private AcpOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
        this.d = builder.d;
        this.e = builder.e;
        this.f = builder.f;
        this.g = builder.g;
        this.h = builder.h;
    }
}
