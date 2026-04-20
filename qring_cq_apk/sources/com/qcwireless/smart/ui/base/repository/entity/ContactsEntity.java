package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"mac", "phone_number", "contact_name"}, tableName = "contact_entity")
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000b\"\u0004\b\r\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/ContactsEntity;", "", "mac", "", "phoneNumber", "contactName", "status", "", "firstName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getContactName", "()Ljava/lang/String;", "getFirstName", "setFirstName", "(Ljava/lang/String;)V", "getMac", "getPhoneNumber", "getStatus", "()I", "setStatus", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ContactsEntity {

    @ColumnInfo(name = "contact_name")
    @NotNull
    private final String contactName;

    @ColumnInfo(name = "first_name")
    @NotNull
    private String firstName;

    @ColumnInfo(name = "mac")
    @NotNull
    private final String mac;

    @ColumnInfo(name = "phone_number")
    @NotNull
    private final String phoneNumber;

    @ColumnInfo(name = "status")
    private int status;

    public ContactsEntity(@NotNull String mac, @NotNull String phoneNumber, @NotNull String contactName, int i, @NotNull String firstName) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(contactName, "contactName");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        this.mac = mac;
        this.phoneNumber = phoneNumber;
        this.contactName = contactName;
        this.status = i;
        this.firstName = firstName;
    }

    public static /* synthetic */ ContactsEntity copy$default(ContactsEntity contactsEntity, String str, String str2, String str3, int i, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = contactsEntity.mac;
        }
        if ((i2 & 2) != 0) {
            str2 = contactsEntity.phoneNumber;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = contactsEntity.contactName;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            i = contactsEntity.status;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str4 = contactsEntity.firstName;
        }
        return contactsEntity.copy(str, str5, str6, i3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContactName() {
        return this.contactName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final ContactsEntity copy(@NotNull String mac, @NotNull String phoneNumber, @NotNull String contactName, int status, @NotNull String firstName) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(contactName, "contactName");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        return new ContactsEntity(mac, phoneNumber, contactName, status, firstName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactsEntity)) {
            return false;
        }
        ContactsEntity contactsEntity = (ContactsEntity) other;
        return Intrinsics.areEqual(this.mac, contactsEntity.mac) && Intrinsics.areEqual(this.phoneNumber, contactsEntity.phoneNumber) && Intrinsics.areEqual(this.contactName, contactsEntity.contactName) && this.status == contactsEntity.status && Intrinsics.areEqual(this.firstName, contactsEntity.firstName);
    }

    @NotNull
    public final String getContactName() {
        return this.contactName;
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    @NotNull
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((((this.mac.hashCode() * 31) + this.phoneNumber.hashCode()) * 31) + this.contactName.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + this.firstName.hashCode();
    }

    public final void setFirstName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstName = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    @NotNull
    public String toString() {
        return "ContactsEntity(mac=" + this.mac + ", phoneNumber=" + this.phoneNumber + ", contactName=" + this.contactName + ", status=" + this.status + ", firstName=" + this.firstName + ")";
    }
}
