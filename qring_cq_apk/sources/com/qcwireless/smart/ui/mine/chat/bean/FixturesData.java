package com.qcwireless.smart.ui.mine.chat.bean;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
abstract class FixturesData {
    public static SecureRandom a = new SecureRandom();
    public static ArrayList b = new ArrayList<String>() { // from class: com.qcwireless.smart.ui.mine.chat.bean.FixturesData.1
        {
            add("http://i.imgur.com/pv1tBmT.png");
        }
    };
    public static final ArrayList c = new ArrayList<String>() { // from class: com.qcwireless.smart.ui.mine.chat.bean.FixturesData.2
        {
            add("http://i.imgur.com/hRShCT3.png");
        }
    };
    public static final ArrayList d = new ArrayList<String>() { // from class: com.qcwireless.smart.ui.mine.chat.bean.FixturesData.3
        {
            add("ChatGPT");
        }
    };
    public static final ArrayList e = new ArrayList<String>() { // from class: com.qcwireless.smart.ui.mine.chat.bean.FixturesData.4
        {
            add("ChatGPT AI");
        }
    };
    public static final ArrayList f = new ArrayList<String>() { // from class: com.qcwireless.smart.ui.mine.chat.bean.FixturesData.5
        {
            add("Hello!");
        }
    };
    public static final ArrayList g = new ArrayList<String>() { // from class: com.qcwireless.smart.ui.mine.chat.bean.FixturesData.6
        {
            add("https://habrastorage.org/getpro/habr/post_images/e4b/067/b17/e4b067b17a3e414083f7420351db272b.jpg");
            add("https://cdn.pixabay.com/photo/2017/12/25/17/48/waters-3038803_1280.jpg");
        }
    };

    public static String getRandomAvatar() {
        ArrayList arrayList = b;
        return (String) arrayList.get(a.nextInt(arrayList.size()));
    }

    public static boolean getRandomBoolean() {
        return a.nextBoolean();
    }

    public static String getRandomGroupChatImage() {
        ArrayList arrayList = c;
        return (String) arrayList.get(a.nextInt(arrayList.size()));
    }

    public static String getRandomGroupChatTitle() {
        ArrayList arrayList = d;
        return (String) arrayList.get(a.nextInt(arrayList.size()));
    }

    public static String getRandomId() {
        return Long.toString(UUID.randomUUID().getLeastSignificantBits());
    }

    public static String getRandomImage() {
        ArrayList arrayList = g;
        return (String) arrayList.get(a.nextInt(arrayList.size()));
    }

    public static String getRandomMessage() {
        return (String) f.get(0);
    }

    public static String getRandomName() {
        ArrayList arrayList = e;
        return (String) arrayList.get(a.nextInt(arrayList.size()));
    }
}
