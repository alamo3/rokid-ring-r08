package com.qcwireless.smart.ui.mine.chat.bean;

import com.stfalcon.chatkit.commons.models.IUser;

/* JADX INFO: loaded from: classes4.dex */
public class User implements IUser {
    public String a;
    public String b;
    public String c;
    public boolean d;

    public User(String str, String str2, String str3, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
    }

    @Override // com.stfalcon.chatkit.commons.models.IUser
    public String getAvatar() {
        return this.c;
    }

    @Override // com.stfalcon.chatkit.commons.models.IUser
    public String getId() {
        return this.a;
    }

    @Override // com.stfalcon.chatkit.commons.models.IUser
    public String getName() {
        return this.b;
    }

    public boolean isOnline() {
        return this.d;
    }
}
