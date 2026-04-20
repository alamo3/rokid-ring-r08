package com.hjq.permissions;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class AndroidManifestInfo {
    public String a;
    public UsesSdkInfo b;
    public ApplicationInfo d;
    public final List c = new ArrayList();
    public final List e = new ArrayList();
    public final List f = new ArrayList();

    public static final class ActivityInfo {
        public String a;
        public boolean b;
    }

    public static final class ApplicationInfo {
        public String a;
        public boolean b;
    }

    public static final class PermissionInfo {
        public String a;
        public int b;
        public int c;

        public boolean neverForLocation() {
            return (this.c & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0;
        }
    }

    public static final class ServiceInfo {
        public String a;
        public String b;
    }

    public static final class UsesSdkInfo {
        public int a;
    }
}
