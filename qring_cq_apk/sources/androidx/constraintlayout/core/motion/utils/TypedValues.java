package androidx.constraintlayout.core.motion.utils;

import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;

/* JADX INFO: loaded from: classes.dex */
public interface TypedValues {

    public interface AttributesType {
        public static final String[] a = {"curveFit", "visibility", "alpha", "translationX", "translationY", "translationZ", "elevation", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "pivotX", "pivotY", "progress", "pathRotate", "easing", "CUSTOM", "frame", "target", "pivotTarget"};

        static int getId(String str) {
            str.hashCode();
            switch (str) {
                case "easing":
                    return 317;
                case "rotationX":
                    return 308;
                case "rotationY":
                    return 309;
                case "rotationZ":
                    return 310;
                case "translationX":
                    return 304;
                case "translationY":
                    return 305;
                case "translationZ":
                    return 306;
                case "progress":
                    return 315;
                case "pivotX":
                    return 313;
                case "pivotY":
                    return 314;
                case "scaleX":
                    return 311;
                case "scaleY":
                    return 312;
                case "target":
                    return LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH;
                case "elevation":
                    return 307;
                case "alpha":
                    return 303;
                case "frame":
                    return 100;
                case "curveFit":
                    return 301;
                case "pathRotate":
                    return 316;
                case "pivotTarget":
                    return 318;
                case "visibility":
                    return 302;
                default:
                    return -1;
            }
        }

        static int getType(int i) {
            if (i == 100) {
                return 2;
            }
            if (i == 101) {
                return 8;
            }
            switch (i) {
                case 301:
                case 302:
                    return 2;
                case 303:
                case 304:
                case 305:
                case 306:
                case 307:
                case 308:
                case 309:
                case 310:
                case 311:
                case 312:
                case 313:
                case 314:
                case 315:
                case 316:
                    return 4;
                case 317:
                case 318:
                    return 8;
                default:
                    return -1;
            }
        }
    }

    public interface Custom {
        public static final String[] a = {"float", "color", "string", "boolean", "dimension", "refrence"};

        static int getId(String str) {
            str.hashCode();
            switch (str) {
                case "dimension":
                    return 905;
                case "string":
                    return 903;
                case "refrence":
                    return 906;
                case "boolean":
                    return 904;
                case "color":
                    return 902;
                case "float":
                    return 901;
                case "integer":
                    return 900;
                default:
                    return -1;
            }
        }
    }

    public interface CycleType {
        public static final String[] a = {"curveFit", "visibility", "alpha", "translationX", "translationY", "translationZ", "elevation", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "pivotX", "pivotY", "progress", "pathRotate", "easing", "waveShape", "customWave", "period", "offset", "phase"};

        static int getId(String str) {
            str.hashCode();
            switch (str) {
                case "easing":
                    return 420;
                case "rotationX":
                    return 308;
                case "rotationY":
                    return 309;
                case "rotationZ":
                    return 310;
                case "translationX":
                    return 304;
                case "translationY":
                    return 305;
                case "translationZ":
                    return 306;
                case "progress":
                    return 315;
                case "pivotX":
                    return 313;
                case "pivotY":
                    return 314;
                case "scaleX":
                    return 311;
                case "scaleY":
                    return 312;
                case "alpha":
                    return 403;
                case "curveFit":
                    return 401;
                case "pathRotate":
                    return 416;
                case "visibility":
                    return 402;
                default:
                    return -1;
            }
        }

        static int getType(int i) {
            if (i == 100) {
                return 2;
            }
            if (i == 101) {
                return 8;
            }
            if (i == 416) {
                return 4;
            }
            if (i == 420 || i == 421) {
                return 8;
            }
            switch (i) {
                case 304:
                case 305:
                case 306:
                case 307:
                case 308:
                case 309:
                case 310:
                case 311:
                case 312:
                case 313:
                case 314:
                case 315:
                    return 4;
                default:
                    switch (i) {
                        case 401:
                        case 402:
                            return 2;
                        case 403:
                            return 4;
                        default:
                            switch (i) {
                                case 423:
                                case 424:
                                case 425:
                                    return 4;
                                default:
                                    return -1;
                            }
                    }
            }
        }
    }

    public interface MotionScene {
        public static final String[] a = {"defaultDuration", "layoutDuringTransition"};

        static int getId(String str) {
            str.hashCode();
            if (str.equals("defaultDuration")) {
                return 600;
            }
            if (str.equals("layoutDuringTransition")) {
                return BDLocation.TYPE_HD_LOCATION;
            }
            return -1;
        }

        static int getType(int i) {
            if (i != 600) {
                return i != 601 ? -1 : 1;
            }
            return 2;
        }
    }

    public interface MotionType {
        public static final String[] a = {"Stagger", "PathRotate", "QuantizeMotionPhase", "TransitionEasing", "QuantizeInterpolator", "AnimateRelativeTo", "AnimateCircleAngleTo", "PathMotionArc", "DrawPath", "PolarRelativeTo", "QuantizeMotionSteps", "QuantizeInterpolatorType", "QuantizeInterpolatorID"};

        static int getId(String str) {
            str.hashCode();
            switch (str) {
                case "AnimateCircleAngleTo":
                    return 606;
                case "QuantizeMotionPhase":
                    return BDLocation.TYPE_BMS_HD_LOCATION;
                case "QuantizeMotionSteps":
                    return 610;
                case "PathRotate":
                    return BDLocation.TYPE_HD_LOCATION;
                case "QuantizeInterpolator":
                    return 604;
                case "DrawPath":
                    return 608;
                case "Stagger":
                    return 600;
                case "PolarRelativeTo":
                    return 609;
                case "QuantizeInterpolatorType":
                    return 611;
                case "QuantizeInterpolatorID":
                    return 612;
                case "TransitionEasing":
                    return BDLocation.TYPE_LANE_HD_LOCATION;
                case "AnimateRelativeTo":
                    return 605;
                case "PathMotionArc":
                    return 607;
                default:
                    return -1;
            }
        }
    }

    public interface OnSwipe {
    }

    public interface PositionType {
        public static final String[] a = {"transitionEasing", "drawPath", "percentWidth", "percentHeight", "sizePercent", "percentX", "percentY"};

        static int getId(String str) {
            str.hashCode();
            switch (str) {
                case "transitionEasing":
                    return 501;
                case "percentWidth":
                    return 503;
                case "percentHeight":
                    return 504;
                case "drawPath":
                    return 502;
                case "sizePercent":
                    return BDLocation.TypeServerCheckKeyError;
                case "percentX":
                    return BDLocation.TypeServerCheckFlowError;
                case "percentY":
                    return 507;
                default:
                    return -1;
            }
        }

        static int getType(int i) {
            if (i == 100) {
                return 2;
            }
            if (i == 101) {
                return 8;
            }
            switch (i) {
                case 501:
                case 502:
                    return 8;
                case 503:
                case 504:
                case BDLocation.TypeServerCheckKeyError /* 505 */:
                case BDLocation.TypeServerCheckFlowError /* 506 */:
                case 507:
                    return 4;
                case 508:
                    return 2;
                default:
                    return -1;
            }
        }
    }

    public interface TransitionType {
        public static final String[] a = {"duration", "from", "to", "pathMotionArc", "autoTransition", "motionInterpolator", "staggered", "from", "transitionFlags"};

        static int getId(String str) {
            str.hashCode();
            switch (str) {
                case "transitionFlags":
                    return 707;
                case "duration":
                    return 700;
                case "motionInterpolator":
                    return 705;
                case "autoTransition":
                    return 704;
                case "to":
                    return 702;
                case "from":
                    return 701;
                case "pathMotionArc":
                    return 509;
                case "staggered":
                    return 706;
                default:
                    return -1;
            }
        }

        static int getType(int i) {
            if (i == 509) {
                return 2;
            }
            switch (i) {
                case 700:
                    return 2;
                case 701:
                case 702:
                    return 8;
                default:
                    switch (i) {
                        case 705:
                        case 707:
                            return 8;
                        case 706:
                            return 4;
                        default:
                            return -1;
                    }
            }
        }
    }

    public interface TriggerType {
        public static final String[] a = {"viewTransitionOnCross", "viewTransitionOnPositiveCross", "viewTransitionOnNegativeCross", "postLayout", "triggerSlack", "triggerCollisionView", "triggerCollisionId", "triggerID", "positiveCross", "negativeCross", "triggerReceiver", "CROSS"};

        static int getId(String str) {
            str.hashCode();
            switch (str) {
                case "positiveCross":
                    return 309;
                case "viewTransitionOnPositiveCross":
                    return 302;
                case "triggerCollisionId":
                    return 307;
                case "triggerID":
                    return 308;
                case "negativeCross":
                    return 310;
                case "triggerCollisionView":
                    return 306;
                case "viewTransitionOnNegativeCross":
                    return 303;
                case "CROSS":
                    return 312;
                case "triggerSlack":
                    return 305;
                case "viewTransitionOnCross":
                    return 301;
                case "postLayout":
                    return 304;
                case "triggerReceiver":
                    return 311;
                default:
                    return -1;
            }
        }
    }

    int getId(String str);

    boolean setValue(int i, float f);

    boolean setValue(int i, int i2);

    boolean setValue(int i, String str);

    boolean setValue(int i, boolean z);
}
