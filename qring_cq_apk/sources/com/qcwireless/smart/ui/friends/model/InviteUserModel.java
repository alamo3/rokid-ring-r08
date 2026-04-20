package com.qcwireless.smart.ui.friends.model;

import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/qcwireless/smart/ui/friends/model/InviteUserModel;", "", Scopes.EMAIL, "", "friendUid", "loverId", "status", "", "inviteMe", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "getEmail", "()Ljava/lang/String;", "getFriendUid", "getInviteMe", "()Z", "setInviteMe", "(Z)V", "getLoverId", "getStatus", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class InviteUserModel {

    @NotNull
    private final String email;

    @NotNull
    private final String friendUid;
    private boolean inviteMe;

    @NotNull
    private final String loverId;
    private final int status;

    public InviteUserModel(@NotNull String email, @NotNull String friendUid, @NotNull String loverId, int i, boolean z) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(friendUid, "friendUid");
        Intrinsics.checkNotNullParameter(loverId, "loverId");
        this.email = email;
        this.friendUid = friendUid;
        this.loverId = loverId;
        this.status = i;
        this.inviteMe = z;
    }

    public static /* synthetic */ InviteUserModel copy$default(InviteUserModel inviteUserModel, String str, String str2, String str3, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = inviteUserModel.email;
        }
        if ((i2 & 2) != 0) {
            str2 = inviteUserModel.friendUid;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            str3 = inviteUserModel.loverId;
        }
        String str5 = str3;
        if ((i2 & 8) != 0) {
            i = inviteUserModel.status;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            z = inviteUserModel.inviteMe;
        }
        return inviteUserModel.copy(str, str4, str5, i3, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFriendUid() {
        return this.friendUid;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLoverId() {
        return this.loverId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getInviteMe() {
        return this.inviteMe;
    }

    @NotNull
    public final InviteUserModel copy(@NotNull String email, @NotNull String friendUid, @NotNull String loverId, int status, boolean inviteMe) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(friendUid, "friendUid");
        Intrinsics.checkNotNullParameter(loverId, "loverId");
        return new InviteUserModel(email, friendUid, loverId, status, inviteMe);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InviteUserModel)) {
            return false;
        }
        InviteUserModel inviteUserModel = (InviteUserModel) other;
        return Intrinsics.areEqual(this.email, inviteUserModel.email) && Intrinsics.areEqual(this.friendUid, inviteUserModel.friendUid) && Intrinsics.areEqual(this.loverId, inviteUserModel.loverId) && this.status == inviteUserModel.status && this.inviteMe == inviteUserModel.inviteMe;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getFriendUid() {
        return this.friendUid;
    }

    public final boolean getInviteMe() {
        return this.inviteMe;
    }

    @NotNull
    public final String getLoverId() {
        return this.loverId;
    }

    public final int getStatus() {
        return this.status;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iHashCode = ((((((this.email.hashCode() * 31) + this.friendUid.hashCode()) * 31) + this.loverId.hashCode()) * 31) + Integer.hashCode(this.status)) * 31;
        boolean z = this.inviteMe;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public final void setInviteMe(boolean z) {
        this.inviteMe = z;
    }

    @NotNull
    public String toString() {
        return "InviteUserModel(email=" + this.email + ", friendUid=" + this.friendUid + ", loverId=" + this.loverId + ", status=" + this.status + ", inviteMe=" + this.inviteMe + ")";
    }

    public /* synthetic */ InviteUserModel(String str, String str2, String str3, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i, (i2 & 16) != 0 ? false : z);
    }
}
