package com.qcwireless.smart.ui.friends.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/friends/bean/InviteResult;", "", "agree", "", "code", "", "(ZI)V", "getAgree", "()Z", "setAgree", "(Z)V", "getCode", "()I", "setCode", "(I)V", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class InviteResult {
    private boolean agree;
    private int code;

    public InviteResult() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    public static /* synthetic */ InviteResult copy$default(InviteResult inviteResult, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = inviteResult.agree;
        }
        if ((i2 & 2) != 0) {
            i = inviteResult.code;
        }
        return inviteResult.copy(z, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAgree() {
        return this.agree;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final InviteResult copy(boolean agree, int code) {
        return new InviteResult(agree, code);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InviteResult)) {
            return false;
        }
        InviteResult inviteResult = (InviteResult) other;
        return this.agree == inviteResult.agree && this.code == inviteResult.code;
    }

    public final boolean getAgree() {
        return this.agree;
    }

    public final int getCode() {
        return this.code;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.agree;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + Integer.hashCode(this.code);
    }

    public final void setAgree(boolean z) {
        this.agree = z;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    @NotNull
    public String toString() {
        return "InviteResult(agree=" + this.agree + ", code=" + this.code + ")";
    }

    public InviteResult(boolean z, int i) {
        this.agree = z;
        this.code = i;
    }

    public /* synthetic */ InviteResult(boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z, (i2 & 2) != 0 ? 0 : i);
    }
}
