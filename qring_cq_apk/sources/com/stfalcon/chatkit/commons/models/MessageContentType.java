package com.stfalcon.chatkit.commons.models;

import androidx.annotation.Nullable;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public interface MessageContentType extends IMessage {

    public interface Image extends IMessage {
        /* synthetic */ Date getCreatedAt();

        /* synthetic */ String getCs();

        /* synthetic */ String getId();

        @Nullable
        String getImageUrl();

        /* synthetic */ String getQ1();

        /* synthetic */ String getQ2();

        /* synthetic */ String getQ3();

        /* synthetic */ String getQ4();

        /* synthetic */ String getText();

        /* synthetic */ IUser getUser();
    }

    public interface LocalMessage extends IMessage {
        /* synthetic */ Date getCreatedAt();

        /* synthetic */ String getCs();

        /* synthetic */ String getId();

        /* synthetic */ String getQ1();

        /* synthetic */ String getQ2();

        /* synthetic */ String getQ3();

        /* synthetic */ String getQ4();

        /* synthetic */ String getText();

        /* synthetic */ IUser getUser();

        int localMessage();
    }

    /* synthetic */ Date getCreatedAt();

    /* synthetic */ String getCs();

    /* synthetic */ String getId();

    /* synthetic */ String getQ1();

    /* synthetic */ String getQ2();

    /* synthetic */ String getQ3();

    /* synthetic */ String getQ4();

    /* synthetic */ String getText();

    /* synthetic */ IUser getUser();
}
