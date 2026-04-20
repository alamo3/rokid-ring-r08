package com.realsil.sdk.core;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class RtkConfigure {
    public boolean a = true;
    public boolean b = true;
    public boolean c = true;
    public boolean d = false;
    public String e = "Realtek";
    public int f = 1;

    public static class Builder {
        public final RtkConfigure a = new RtkConfigure();

        public RtkConfigure build() {
            return this.a;
        }

        public Builder debugEnabled(boolean z) {
            this.a.setDebugEnabled(z);
            return this;
        }

        public Builder devModeEnabled(boolean z) {
            this.a.setDevModeEnabled(z);
            return this;
        }

        public Builder dumpData(boolean z) {
            this.a.setDumpData(z);
            return this;
        }

        public Builder globalLogLevel(int i) {
            this.a.setGlobalLogLevel(i);
            return this;
        }

        public Builder logTag(@NonNull String str) {
            this.a.setLogTag(str);
            return this;
        }

        public Builder printLog(boolean z) {
            this.a.setPrintLog(z);
            return this;
        }
    }

    public int getGlobalLogLevel() {
        return this.f;
    }

    public String getLogTag() {
        return this.e;
    }

    public boolean isDebugEnabled() {
        return this.b;
    }

    public boolean isDevModeEnabled() {
        return this.a;
    }

    public boolean isDumpDataEnabled() {
        return this.d;
    }

    public boolean isPrintLog() {
        return this.c;
    }

    public void setDebugEnabled(boolean z) {
        this.b = z;
    }

    public void setDevModeEnabled(boolean z) {
        this.a = z;
    }

    public void setDumpData(boolean z) {
        this.d = z;
    }

    public void setGlobalLogLevel(int i) {
        this.f = i;
    }

    public void setLogTag(String str) {
        this.e = str;
    }

    public void setPrintLog(boolean z) {
        this.c = z;
    }

    public String toString() {
        return "RtkConfigure{" + String.format("\n\tdebugEnabled=%b, printLog=%b, logTag=%s, globalLogLevel=0x%02X", Boolean.valueOf(this.b), Boolean.valueOf(this.c), this.e, Integer.valueOf(this.f)) + "\n}";
    }
}
