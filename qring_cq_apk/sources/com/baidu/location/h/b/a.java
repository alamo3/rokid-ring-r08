package com.baidu.location.h.b;

import com.baidu.location.h.s;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: com.baidu.location.h.b.a$a, reason: collision with other inner class name */
    public static class C0027a {
        public static final String a;
        public static final String b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append(s.g());
            String str = File.separator;
            sb.append(str);
            sb.append("locModel");
            sb.append(str);
            sb.append("gps_checker");
            sb.append(str);
            sb.append("GPS_Checker_Model.m");
            a = sb.toString();
            b = s.g() + str + "locModel" + str + "gps_checker" + str;
        }
    }

    public static class b {
        public static final String a;
        private static final String b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append("indoor");
            String str = File.separator;
            sb.append(str);
            sb.append("poiData");
            String string = sb.toString();
            b = string;
            a = s.g() + str + "locModel" + str + string + str;
        }
    }

    public static class c {
        public static final String a;
        public static final String b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append(s.g());
            String str = File.separator;
            sb.append(str);
            sb.append("locModel");
            sb.append(str);
            sb.append("vdrModel");
            sb.append(str);
            sb.append("mobilenet_opt.nb");
            a = sb.toString();
            b = s.g() + str + "locModel" + str + "vdrModel" + str;
        }
    }

    public static class d {
        public static final String a;
        private static final String b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append("outdoor");
            String str = File.separator;
            sb.append(str);
            sb.append("poiData");
            String string = sb.toString();
            b = string;
            a = s.g() + str + "locModel" + str + string + str;
        }
    }

    public static class e {
        public static final String a;
        public static final String b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append(s.g());
            String str = File.separator;
            sb.append(str);
            sb.append("locModel");
            sb.append(str);
            sb.append("subway");
            sb.append(str);
            sb.append("State_Recognition_Model_Static.m");
            a = sb.toString();
            b = s.g() + str + "locModel" + str + "subway" + str;
        }
    }

    public static class f {
        public static final String a;
        public static final String b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append(s.g());
            String str = File.separator;
            sb.append(str);
            sb.append("locModel");
            sb.append(str);
            sb.append("traffic");
            sb.append(str);
            sb.append("Traffic_Recognition_Model.m");
            a = sb.toString();
            b = s.g() + str + "locModel" + str + "traffic" + str;
        }
    }
}
