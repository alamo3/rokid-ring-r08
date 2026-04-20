package com.qcwireless.smart.ui.mine.chat.bean;

import com.stfalcon.chatkit.commons.models.IMessage;
import com.stfalcon.chatkit.commons.models.MessageContentType;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class Message implements IMessage, MessageContentType.Image, MessageContentType, MessageContentType.LocalMessage {
    public String a;
    public String b;
    public Date c;
    public User d;
    public Image e;
    public Voice f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public LocalMessage l;

    public static class Image {
        public String a;

        public Image(String str) {
            this.a = str;
        }
    }

    public static class LocalMessage {
        public int a;

        public LocalMessage(int i) {
            this.a = i;
        }
    }

    public static class Voice {
        public String a;
        public int b;

        public Voice(String str, int i) {
            this.a = str;
            this.b = i;
        }

        public int getDuration() {
            return this.b;
        }

        public String getUrl() {
            return this.a;
        }
    }

    public Message(String str, User user, String str2) {
        this(str, user, str2, new Date());
    }

    @Override // com.stfalcon.chatkit.commons.models.IMessage, com.stfalcon.chatkit.commons.models.MessageContentType.Image, com.stfalcon.chatkit.commons.models.MessageContentType, com.stfalcon.chatkit.commons.models.MessageContentType.LocalMessage
    public Date getCreatedAt() {
        return this.c;
    }

    @Override // com.stfalcon.chatkit.commons.models.IMessage, com.stfalcon.chatkit.commons.models.MessageContentType.Image, com.stfalcon.chatkit.commons.models.MessageContentType, com.stfalcon.chatkit.commons.models.MessageContentType.LocalMessage
    public String getCs() {
        return this.k;
    }

    @Override // com.stfalcon.chatkit.commons.models.IMessage, com.stfalcon.chatkit.commons.models.MessageContentType.Image, com.stfalcon.chatkit.commons.models.MessageContentType, com.stfalcon.chatkit.commons.models.MessageContentType.LocalMessage
    public String getId() {
        return this.a;
    }

    @Override // com.stfalcon.chatkit.commons.models.MessageContentType.Image
    public String getImageUrl() {
        Image image = this.e;
        if (image == null) {
            return null;
        }
        return image.a;
    }

    public LocalMessage getLocalMessage() {
        return this.l;
    }

    @Override // com.stfalcon.chatkit.commons.models.IMessage, com.stfalcon.chatkit.commons.models.MessageContentType.Image, com.stfalcon.chatkit.commons.models.MessageContentType, com.stfalcon.chatkit.commons.models.MessageContentType.LocalMessage
    public String getQ1() {
        return this.g;
    }

    @Override // com.stfalcon.chatkit.commons.models.IMessage, com.stfalcon.chatkit.commons.models.MessageContentType.Image, com.stfalcon.chatkit.commons.models.MessageContentType, com.stfalcon.chatkit.commons.models.MessageContentType.LocalMessage
    public String getQ2() {
        return this.h;
    }

    @Override // com.stfalcon.chatkit.commons.models.IMessage, com.stfalcon.chatkit.commons.models.MessageContentType.Image, com.stfalcon.chatkit.commons.models.MessageContentType, com.stfalcon.chatkit.commons.models.MessageContentType.LocalMessage
    public String getQ3() {
        return this.i;
    }

    @Override // com.stfalcon.chatkit.commons.models.IMessage, com.stfalcon.chatkit.commons.models.MessageContentType.Image, com.stfalcon.chatkit.commons.models.MessageContentType, com.stfalcon.chatkit.commons.models.MessageContentType.LocalMessage
    public String getQ4() {
        return this.j;
    }

    public String getStatus() {
        return "Sent";
    }

    @Override // com.stfalcon.chatkit.commons.models.IMessage, com.stfalcon.chatkit.commons.models.MessageContentType.Image, com.stfalcon.chatkit.commons.models.MessageContentType, com.stfalcon.chatkit.commons.models.MessageContentType.LocalMessage
    public String getText() {
        return this.b;
    }

    public Voice getVoice() {
        return this.f;
    }

    @Override // com.stfalcon.chatkit.commons.models.MessageContentType.LocalMessage
    public int localMessage() {
        LocalMessage localMessage = this.l;
        if (localMessage == null) {
            return 0;
        }
        return localMessage.a;
    }

    public void setCreatedAt(Date date) {
        this.c = date;
    }

    public void setCs(String str) {
        this.k = str;
    }

    public void setImage(Image image) {
        this.e = image;
    }

    public void setLocalMessage(LocalMessage localMessage) {
        this.l = localMessage;
    }

    public void setQ1(String str) {
        this.g = str;
    }

    public void setQ2(String str) {
        this.h = str;
    }

    public void setQ3(String str) {
        this.i = str;
    }

    public void setQ4(String str) {
        this.j = str;
    }

    public void setText(String str) {
        this.b = str;
    }

    public void setVoice(Voice voice) {
        this.f = voice;
    }

    public Message(String str, User user, String str2, Date date) {
        this.a = str;
        this.b = str2;
        this.d = user;
        this.c = date;
    }

    @Override // com.stfalcon.chatkit.commons.models.IMessage, com.stfalcon.chatkit.commons.models.MessageContentType.Image, com.stfalcon.chatkit.commons.models.MessageContentType, com.stfalcon.chatkit.commons.models.MessageContentType.LocalMessage
    public User getUser() {
        return this.d;
    }

    public Message(String str, User user, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.a = str;
        this.d = user;
        this.b = str2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = str6;
        this.k = str7;
        this.c = new Date();
    }

    public Message(String str, User user, String str2, String str3, String str4) {
        this.a = str;
        this.d = user;
        this.b = str2;
        this.g = str3;
        this.k = str4;
        this.c = new Date();
    }

    public Message(String str, User user, String str2, String str3, String str4, String str5, String str6) {
        this.a = str;
        this.d = user;
        this.b = str2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.k = str6;
        this.c = new Date();
    }
}
