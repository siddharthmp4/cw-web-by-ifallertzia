package androidx.constraintlayout.core.motion.utils;

import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes.dex */
public interface TypedValues {
    public static final int BOOLEAN_MASK = 1;
    public static final int FLOAT_MASK = 4;
    public static final int INT_MASK = 2;
    public static final int STRING_MASK = 8;
    public static final String S_CUSTOM = "CUSTOM";
    public static final int TYPE_FRAME_POSITION = 100;
    public static final int TYPE_TARGET = 101;

    public interface OnSwipe {
        public static final String AUTOCOMPLETE_MODE = "autocompletemode";
        public static final String DRAG_DIRECTION = "dragdirection";
        public static final String DRAG_SCALE = "dragscale";
        public static final String DRAG_THRESHOLD = "dragthreshold";
        public static final String LIMIT_BOUNDS_TO = "limitboundsto";
        public static final String MAX_ACCELERATION = "maxacceleration";
        public static final String MAX_VELOCITY = "maxvelocity";
        public static final String MOVE_WHEN_SCROLLAT_TOP = "movewhenscrollattop";
        public static final String NESTED_SCROLL_FLAGS = "nestedscrollflags";
        public static final String ON_TOUCH_UP = "ontouchup";
        public static final String ROTATION_CENTER_ID = "rotationcenterid";
        public static final String SPRINGS_TOP_THRESHOLD = "springstopthreshold";
        public static final String SPRING_BOUNDARY = "springboundary";
        public static final String SPRING_DAMPING = "springdamping";
        public static final String SPRING_MASS = "springmass";
        public static final String SPRING_STIFFNESS = "springstiffness";
        public static final String TOUCH_ANCHOR_ID = "touchanchorid";
        public static final String TOUCH_ANCHOR_SIDE = "touchanchorside";
        public static final String TOUCH_REGION_ID = "touchregionid";
        public static final String[] ON_TOUCH_UP_ENUM = {"autoComplete", "autoCompleteToStart", "autoCompleteToEnd", "stop", "decelerate", "decelerateAndComplete", "neverCompleteToStart", "neverCompleteToEnd"};
        public static final String[] SPRING_BOUNDARY_ENUM = {"overshoot", "bounceStart", "bounceEnd", "bounceBoth"};
        public static final String[] AUTOCOMPLETE_MODE_ENUM = {"continuousVelocity", "spring"};
        public static final String[] NESTED_SCROLL_FLAGS_ENUM = {"none", "disablePostScroll", "disableScroll", "supportScrollUp"};
    }

    int getId(String str);

    boolean setValue(int i, float f);

    boolean setValue(int i, int i2);

    boolean setValue(int i, String str);

    boolean setValue(int i, boolean z);

    public interface Attributes {
        public static final String NAME = "KeyAttributes";
        public static final String S_ALPHA = "alpha";
        public static final String S_CURVE_FIT = "curveFit";
        public static final String S_CUSTOM = "CUSTOM";
        public static final String S_EASING = "easing";
        public static final String S_ELEVATION = "elevation";
        public static final String S_PATH_ROTATE = "pathRotate";
        public static final String S_PIVOT_X = "pivotX";
        public static final String S_PIVOT_Y = "pivotY";
        public static final String S_PROGRESS = "progress";
        public static final String S_ROTATION_X = "rotationX";
        public static final String S_ROTATION_Y = "rotationY";
        public static final String S_ROTATION_Z = "rotationZ";
        public static final String S_SCALE_X = "scaleX";
        public static final String S_SCALE_Y = "scaleY";
        public static final String S_TRANSLATION_X = "translationX";
        public static final String S_TRANSLATION_Y = "translationY";
        public static final String S_TRANSLATION_Z = "translationZ";
        public static final String S_VISIBILITY = "visibility";
        public static final int TYPE_ALPHA = 303;
        public static final int TYPE_CURVE_FIT = 301;
        public static final int TYPE_EASING = 317;
        public static final int TYPE_ELEVATION = 307;
        public static final int TYPE_PATH_ROTATE = 316;
        public static final int TYPE_PIVOT_TARGET = 318;
        public static final int TYPE_PIVOT_X = 313;
        public static final int TYPE_PIVOT_Y = 314;
        public static final int TYPE_PROGRESS = 315;
        public static final int TYPE_ROTATION_X = 308;
        public static final int TYPE_ROTATION_Y = 309;
        public static final int TYPE_ROTATION_Z = 310;
        public static final int TYPE_SCALE_X = 311;
        public static final int TYPE_SCALE_Y = 312;
        public static final int TYPE_TRANSLATION_X = 304;
        public static final int TYPE_TRANSLATION_Y = 305;
        public static final int TYPE_TRANSLATION_Z = 306;
        public static final int TYPE_VISIBILITY = 302;
        public static final String S_FRAME = "frame";
        public static final String S_TARGET = "target";
        public static final String S_PIVOT_TARGET = "pivotTarget";
        public static final String[] KEY_WORDS = {"curveFit", "visibility", "alpha", "translationX", "translationY", "translationZ", "elevation", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "pivotX", "pivotY", "progress", "pathRotate", "easing", "CUSTOM", S_FRAME, S_TARGET, S_PIVOT_TARGET};

        /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$Attributes$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            static {
                String str = Attributes.NAME;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:65:0x00e8  */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public static int getId(String name) {
                byte b;
                switch (name.hashCode()) {
                    case -1310311125:
                        if (!name.equals("easing")) {
                            b = -1;
                        } else {
                            b = Ascii.DLE;
                        }
                        break;
                    case -1249320806:
                        if (!name.equals("rotationX")) {
                            b = -1;
                        } else {
                            b = 7;
                        }
                        break;
                    case -1249320805:
                        if (!name.equals("rotationY")) {
                            b = -1;
                        } else {
                            b = 8;
                        }
                        break;
                    case -1249320804:
                        if (!name.equals("rotationZ")) {
                            b = -1;
                        } else {
                            b = 9;
                        }
                        break;
                    case -1225497657:
                        if (!name.equals("translationX")) {
                            b = -1;
                        } else {
                            b = 3;
                        }
                        break;
                    case -1225497656:
                        if (!name.equals("translationY")) {
                            b = -1;
                        } else {
                            b = 4;
                        }
                        break;
                    case -1225497655:
                        if (!name.equals("translationZ")) {
                            b = -1;
                        } else {
                            b = 5;
                        }
                        break;
                    case -1001078227:
                        if (!name.equals("progress")) {
                            b = -1;
                        } else {
                            b = Ascii.SO;
                        }
                        break;
                    case -987906986:
                        if (!name.equals("pivotX")) {
                            b = -1;
                        } else {
                            b = Ascii.FF;
                        }
                        break;
                    case -987906985:
                        if (!name.equals("pivotY")) {
                            b = -1;
                        } else {
                            b = Ascii.CR;
                        }
                        break;
                    case -908189618:
                        if (!name.equals("scaleX")) {
                            b = -1;
                        } else {
                            b = 10;
                        }
                        break;
                    case -908189617:
                        if (!name.equals("scaleY")) {
                            b = -1;
                        } else {
                            b = Ascii.VT;
                        }
                        break;
                    case -880905839:
                        if (!name.equals(Attributes.S_TARGET)) {
                            b = -1;
                        } else {
                            b = Ascii.DC2;
                        }
                        break;
                    case -4379043:
                        if (!name.equals("elevation")) {
                            b = -1;
                        } else {
                            b = 6;
                        }
                        break;
                    case 92909918:
                        if (!name.equals("alpha")) {
                            b = -1;
                        } else {
                            b = 2;
                        }
                        break;
                    case 97692013:
                        if (!name.equals(Attributes.S_FRAME)) {
                            b = -1;
                        } else {
                            b = 17;
                        }
                        break;
                    case 579057826:
                        if (!name.equals("curveFit")) {
                            b = -1;
                        } else {
                            b = 0;
                        }
                        break;
                    case 803192288:
                        if (!name.equals("pathRotate")) {
                            b = -1;
                        } else {
                            b = Ascii.SI;
                        }
                        break;
                    case 1167159411:
                        if (!name.equals(Attributes.S_PIVOT_TARGET)) {
                            b = -1;
                        } else {
                            b = 19;
                        }
                        break;
                    case 1941332754:
                        if (!name.equals("visibility")) {
                            b = -1;
                        } else {
                            b = 1;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        return 301;
                    case 1:
                        return 302;
                    case 2:
                        return 303;
                    case 3:
                        return 304;
                    case 4:
                        return 305;
                    case 5:
                        return 306;
                    case 6:
                        return 307;
                    case 7:
                        return 308;
                    case 8:
                        return 309;
                    case 9:
                        return 310;
                    case 10:
                        return 311;
                    case 11:
                        return 312;
                    case 12:
                        return 313;
                    case 13:
                        return 314;
                    case 14:
                        return 315;
                    case 15:
                        return Attributes.TYPE_PATH_ROTATE;
                    case 16:
                        return Attributes.TYPE_EASING;
                    case 17:
                        return 100;
                    case 18:
                        return 101;
                    case 19:
                        return Attributes.TYPE_PIVOT_TARGET;
                    default:
                        return -1;
                }
            }

            public static int getType(int name) {
                switch (name) {
                    case 100:
                    case 301:
                    case 302:
                        return 2;
                    case 101:
                    case Attributes.TYPE_EASING /* 317 */:
                    case Attributes.TYPE_PIVOT_TARGET /* 318 */:
                        return 8;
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
                    case Attributes.TYPE_PATH_ROTATE /* 316 */:
                        return 4;
                    default:
                        return -1;
                }
            }
        }
    }

    public interface Cycle {
        public static final String NAME = "KeyCycle";
        public static final String S_ALPHA = "alpha";
        public static final String S_CURVE_FIT = "curveFit";
        public static final String S_EASING = "easing";
        public static final String S_ELEVATION = "elevation";
        public static final String S_PATH_ROTATE = "pathRotate";
        public static final String S_PIVOT_X = "pivotX";
        public static final String S_PIVOT_Y = "pivotY";
        public static final String S_PROGRESS = "progress";
        public static final String S_ROTATION_X = "rotationX";
        public static final String S_ROTATION_Y = "rotationY";
        public static final String S_ROTATION_Z = "rotationZ";
        public static final String S_SCALE_X = "scaleX";
        public static final String S_SCALE_Y = "scaleY";
        public static final String S_TRANSLATION_X = "translationX";
        public static final String S_TRANSLATION_Y = "translationY";
        public static final String S_TRANSLATION_Z = "translationZ";
        public static final String S_VISIBILITY = "visibility";
        public static final String S_WAVE_SHAPE = "waveShape";
        public static final int TYPE_ALPHA = 403;
        public static final int TYPE_CURVE_FIT = 401;
        public static final int TYPE_CUSTOM_WAVE_SHAPE = 422;
        public static final int TYPE_EASING = 420;
        public static final int TYPE_ELEVATION = 307;
        public static final int TYPE_PATH_ROTATE = 416;
        public static final int TYPE_PIVOT_X = 313;
        public static final int TYPE_PIVOT_Y = 314;
        public static final int TYPE_PROGRESS = 315;
        public static final int TYPE_ROTATION_X = 308;
        public static final int TYPE_ROTATION_Y = 309;
        public static final int TYPE_ROTATION_Z = 310;
        public static final int TYPE_SCALE_X = 311;
        public static final int TYPE_SCALE_Y = 312;
        public static final int TYPE_TRANSLATION_X = 304;
        public static final int TYPE_TRANSLATION_Y = 305;
        public static final int TYPE_TRANSLATION_Z = 306;
        public static final int TYPE_VISIBILITY = 402;
        public static final int TYPE_WAVE_OFFSET = 424;
        public static final int TYPE_WAVE_PERIOD = 423;
        public static final int TYPE_WAVE_PHASE = 425;
        public static final int TYPE_WAVE_SHAPE = 421;
        public static final String S_CUSTOM_WAVE_SHAPE = "customWave";
        public static final String S_WAVE_PERIOD = "period";
        public static final String S_WAVE_OFFSET = "offset";
        public static final String S_WAVE_PHASE = "phase";
        public static final String[] KEY_WORDS = {"curveFit", "visibility", "alpha", "translationX", "translationY", "translationZ", "elevation", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "pivotX", "pivotY", "progress", "pathRotate", "easing", "waveShape", S_CUSTOM_WAVE_SHAPE, S_WAVE_PERIOD, S_WAVE_OFFSET, S_WAVE_PHASE};

        /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$Cycle$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            static {
                String str = Cycle.NAME;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:53:0x00b8  */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public static int getId(String name) {
                byte b;
                switch (name.hashCode()) {
                    case -1310311125:
                        if (!name.equals("easing")) {
                            b = -1;
                        } else {
                            b = Ascii.SI;
                        }
                        break;
                    case -1249320806:
                        if (!name.equals("rotationX")) {
                            b = -1;
                        } else {
                            b = 6;
                        }
                        break;
                    case -1249320805:
                        if (!name.equals("rotationY")) {
                            b = -1;
                        } else {
                            b = 7;
                        }
                        break;
                    case -1249320804:
                        if (!name.equals("rotationZ")) {
                            b = -1;
                        } else {
                            b = 8;
                        }
                        break;
                    case -1225497657:
                        if (!name.equals("translationX")) {
                            b = -1;
                        } else {
                            b = 3;
                        }
                        break;
                    case -1225497656:
                        if (!name.equals("translationY")) {
                            b = -1;
                        } else {
                            b = 4;
                        }
                        break;
                    case -1225497655:
                        if (!name.equals("translationZ")) {
                            b = -1;
                        } else {
                            b = 5;
                        }
                        break;
                    case -1001078227:
                        if (!name.equals("progress")) {
                            b = -1;
                        } else {
                            b = Ascii.CR;
                        }
                        break;
                    case -987906986:
                        if (!name.equals("pivotX")) {
                            b = -1;
                        } else {
                            b = Ascii.VT;
                        }
                        break;
                    case -987906985:
                        if (!name.equals("pivotY")) {
                            b = -1;
                        } else {
                            b = Ascii.FF;
                        }
                        break;
                    case -908189618:
                        if (!name.equals("scaleX")) {
                            b = -1;
                        } else {
                            b = 9;
                        }
                        break;
                    case -908189617:
                        if (!name.equals("scaleY")) {
                            b = -1;
                        } else {
                            b = 10;
                        }
                        break;
                    case 92909918:
                        if (!name.equals("alpha")) {
                            b = -1;
                        } else {
                            b = 2;
                        }
                        break;
                    case 579057826:
                        if (!name.equals("curveFit")) {
                            b = -1;
                        } else {
                            b = 0;
                        }
                        break;
                    case 803192288:
                        if (!name.equals("pathRotate")) {
                            b = -1;
                        } else {
                            b = Ascii.SO;
                        }
                        break;
                    case 1941332754:
                        if (!name.equals("visibility")) {
                            b = -1;
                        } else {
                            b = 1;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        return 401;
                    case 1:
                        return 402;
                    case 2:
                        return 403;
                    case 3:
                        return 304;
                    case 4:
                        return 305;
                    case 5:
                        return 306;
                    case 6:
                        return 308;
                    case 7:
                        return 309;
                    case 8:
                        return 310;
                    case 9:
                        return 311;
                    case 10:
                        return 312;
                    case 11:
                        return 313;
                    case 12:
                        return 314;
                    case 13:
                        return 315;
                    case 14:
                        return 416;
                    case 15:
                        return 420;
                    default:
                        return -1;
                }
            }

            public static int getType(int name) {
                switch (name) {
                    case 100:
                    case 401:
                    case 402:
                        return 2;
                    case 101:
                    case 420:
                    case Cycle.TYPE_WAVE_SHAPE /* 421 */:
                        return 8;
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
                    case 403:
                    case 416:
                    case 423:
                    case 424:
                    case Cycle.TYPE_WAVE_PHASE /* 425 */:
                        return 4;
                    default:
                        return -1;
                }
            }
        }
    }

    public interface Trigger {
        public static final String CROSS = "CROSS";
        public static final String[] KEY_WORDS = {"viewTransitionOnCross", "viewTransitionOnPositiveCross", "viewTransitionOnNegativeCross", "postLayout", "triggerSlack", "triggerCollisionView", "triggerCollisionId", "triggerID", "positiveCross", "negativeCross", "triggerReceiver", "CROSS"};
        public static final String NAME = "KeyTrigger";
        public static final String NEGATIVE_CROSS = "negativeCross";
        public static final String POSITIVE_CROSS = "positiveCross";
        public static final String POST_LAYOUT = "postLayout";
        public static final String TRIGGER_COLLISION_ID = "triggerCollisionId";
        public static final String TRIGGER_COLLISION_VIEW = "triggerCollisionView";
        public static final String TRIGGER_ID = "triggerID";
        public static final String TRIGGER_RECEIVER = "triggerReceiver";
        public static final String TRIGGER_SLACK = "triggerSlack";
        public static final int TYPE_CROSS = 312;
        public static final int TYPE_NEGATIVE_CROSS = 310;
        public static final int TYPE_POSITIVE_CROSS = 309;
        public static final int TYPE_POST_LAYOUT = 304;
        public static final int TYPE_TRIGGER_COLLISION_ID = 307;
        public static final int TYPE_TRIGGER_COLLISION_VIEW = 306;
        public static final int TYPE_TRIGGER_ID = 308;
        public static final int TYPE_TRIGGER_RECEIVER = 311;
        public static final int TYPE_TRIGGER_SLACK = 305;
        public static final int TYPE_VIEW_TRANSITION_ON_CROSS = 301;
        public static final int TYPE_VIEW_TRANSITION_ON_NEGATIVE_CROSS = 303;
        public static final int TYPE_VIEW_TRANSITION_ON_POSITIVE_CROSS = 302;
        public static final String VIEW_TRANSITION_ON_CROSS = "viewTransitionOnCross";
        public static final String VIEW_TRANSITION_ON_NEGATIVE_CROSS = "viewTransitionOnNegativeCross";
        public static final String VIEW_TRANSITION_ON_POSITIVE_CROSS = "viewTransitionOnPositiveCross";

        /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$Trigger$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            static {
                String str = Trigger.NAME;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:41:0x0088  */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public static int getId(String name) {
                byte b;
                switch (name.hashCode()) {
                    case -1594793529:
                        if (!name.equals("positiveCross")) {
                            b = -1;
                        } else {
                            b = 8;
                        }
                        break;
                    case -966421266:
                        if (!name.equals("viewTransitionOnPositiveCross")) {
                            b = -1;
                        } else {
                            b = 1;
                        }
                        break;
                    case -786670827:
                        if (!name.equals("triggerCollisionId")) {
                            b = -1;
                        } else {
                            b = 6;
                        }
                        break;
                    case -648752941:
                        if (!name.equals("triggerID")) {
                            b = -1;
                        } else {
                            b = 7;
                        }
                        break;
                    case -638126837:
                        if (!name.equals("negativeCross")) {
                            b = -1;
                        } else {
                            b = 9;
                        }
                        break;
                    case -76025313:
                        if (!name.equals("triggerCollisionView")) {
                            b = -1;
                        } else {
                            b = 5;
                        }
                        break;
                    case -9754574:
                        if (!name.equals("viewTransitionOnNegativeCross")) {
                            b = -1;
                        } else {
                            b = 2;
                        }
                        break;
                    case 64397344:
                        if (!name.equals("CROSS")) {
                            b = -1;
                        } else {
                            b = Ascii.VT;
                        }
                        break;
                    case 364489912:
                        if (!name.equals("triggerSlack")) {
                            b = -1;
                        } else {
                            b = 4;
                        }
                        break;
                    case 1301930599:
                        if (!name.equals("viewTransitionOnCross")) {
                            b = -1;
                        } else {
                            b = 0;
                        }
                        break;
                    case 1401391082:
                        if (!name.equals("postLayout")) {
                            b = -1;
                        } else {
                            b = 3;
                        }
                        break;
                    case 1535404999:
                        if (!name.equals("triggerReceiver")) {
                            b = -1;
                        } else {
                            b = 10;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        return 301;
                    case 1:
                        return 302;
                    case 2:
                        return 303;
                    case 3:
                        return 304;
                    case 4:
                        return 305;
                    case 5:
                        return 306;
                    case 6:
                        return 307;
                    case 7:
                        return 308;
                    case 8:
                        return 309;
                    case 9:
                        return 310;
                    case 10:
                        return 311;
                    case 11:
                        return 312;
                    default:
                        return -1;
                }
            }
        }
    }

    public interface Position {
        public static final String[] KEY_WORDS = {"transitionEasing", "drawPath", "percentWidth", "percentHeight", "sizePercent", "percentX", "percentY"};
        public static final String NAME = "KeyPosition";
        public static final String S_DRAWPATH = "drawPath";
        public static final String S_PERCENT_HEIGHT = "percentHeight";
        public static final String S_PERCENT_WIDTH = "percentWidth";
        public static final String S_PERCENT_X = "percentX";
        public static final String S_PERCENT_Y = "percentY";
        public static final String S_SIZE_PERCENT = "sizePercent";
        public static final String S_TRANSITION_EASING = "transitionEasing";
        public static final int TYPE_CURVE_FIT = 508;
        public static final int TYPE_DRAWPATH = 502;
        public static final int TYPE_PATH_MOTION_ARC = 509;
        public static final int TYPE_PERCENT_HEIGHT = 504;
        public static final int TYPE_PERCENT_WIDTH = 503;
        public static final int TYPE_PERCENT_X = 506;
        public static final int TYPE_PERCENT_Y = 507;
        public static final int TYPE_POSITION_TYPE = 510;
        public static final int TYPE_SIZE_PERCENT = 505;
        public static final int TYPE_TRANSITION_EASING = 501;

        /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$Position$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            static {
                String str = Position.NAME;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:26:0x004f  */
            public static int getId(String name) {
                switch (name) {
                    case "transitionEasing":
                        return 501;
                    case "drawPath":
                        return 502;
                    case "percentWidth":
                        return 503;
                    case "percentHeight":
                        return 504;
                    case "sizePercent":
                        return 505;
                    case "percentX":
                        return Position.TYPE_PERCENT_X;
                    case "percentY":
                        return 507;
                    default:
                        return -1;
                }
            }

            public static int getType(int name) {
                switch (name) {
                    case 100:
                    case Position.TYPE_CURVE_FIT /* 508 */:
                        return 2;
                    case 101:
                    case 501:
                    case 502:
                        return 8;
                    case 503:
                    case 504:
                    case 505:
                    case Position.TYPE_PERCENT_X /* 506 */:
                    case 507:
                        return 4;
                    default:
                        return -1;
                }
            }
        }
    }

    public interface Motion {
        public static final String NAME = "Motion";
        public static final int TYPE_ANIMATE_CIRCLEANGLE_TO = 606;
        public static final int TYPE_ANIMATE_RELATIVE_TO = 605;
        public static final int TYPE_DRAW_PATH = 608;
        public static final int TYPE_EASING = 603;
        public static final int TYPE_PATHMOTION_ARC = 607;
        public static final int TYPE_PATH_ROTATE = 601;
        public static final int TYPE_POLAR_RELATIVETO = 609;
        public static final int TYPE_QUANTIZE_INTERPOLATOR = 604;
        public static final int TYPE_QUANTIZE_INTERPOLATOR_ID = 612;
        public static final int TYPE_QUANTIZE_INTERPOLATOR_TYPE = 611;
        public static final int TYPE_QUANTIZE_MOTIONSTEPS = 610;
        public static final int TYPE_QUANTIZE_MOTION_PHASE = 602;
        public static final int TYPE_STAGGER = 600;
        public static final String S_STAGGER = "Stagger";
        public static final String S_PATH_ROTATE = "PathRotate";
        public static final String S_QUANTIZE_MOTION_PHASE = "QuantizeMotionPhase";
        public static final String S_EASING = "TransitionEasing";
        public static final String S_QUANTIZE_INTERPOLATOR = "QuantizeInterpolator";
        public static final String S_ANIMATE_RELATIVE_TO = "AnimateRelativeTo";
        public static final String S_ANIMATE_CIRCLEANGLE_TO = "AnimateCircleAngleTo";
        public static final String S_PATHMOTION_ARC = "PathMotionArc";
        public static final String S_DRAW_PATH = "DrawPath";
        public static final String S_POLAR_RELATIVETO = "PolarRelativeTo";
        public static final String S_QUANTIZE_MOTIONSTEPS = "QuantizeMotionSteps";
        public static final String S_QUANTIZE_INTERPOLATOR_TYPE = "QuantizeInterpolatorType";
        public static final String S_QUANTIZE_INTERPOLATOR_ID = "QuantizeInterpolatorID";
        public static final String[] KEY_WORDS = {S_STAGGER, S_PATH_ROTATE, S_QUANTIZE_MOTION_PHASE, S_EASING, S_QUANTIZE_INTERPOLATOR, S_ANIMATE_RELATIVE_TO, S_ANIMATE_CIRCLEANGLE_TO, S_PATHMOTION_ARC, S_DRAW_PATH, S_POLAR_RELATIVETO, S_QUANTIZE_MOTIONSTEPS, S_QUANTIZE_INTERPOLATOR_TYPE, S_QUANTIZE_INTERPOLATOR_ID};

        /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$Motion$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            static {
                String str = Motion.NAME;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:44:0x0094  */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public static int getId(String name) {
                byte b;
                switch (name.hashCode()) {
                    case -2033446275:
                        if (!name.equals(Motion.S_ANIMATE_CIRCLEANGLE_TO)) {
                            b = -1;
                        } else {
                            b = 6;
                        }
                        break;
                    case -1532277420:
                        if (!name.equals(Motion.S_QUANTIZE_MOTION_PHASE)) {
                            b = -1;
                        } else {
                            b = 2;
                        }
                        break;
                    case -1529145600:
                        if (!name.equals(Motion.S_QUANTIZE_MOTIONSTEPS)) {
                            b = -1;
                        } else {
                            b = 10;
                        }
                        break;
                    case -1498310144:
                        if (!name.equals(Motion.S_PATH_ROTATE)) {
                            b = -1;
                        } else {
                            b = 1;
                        }
                        break;
                    case -1030753096:
                        if (!name.equals(Motion.S_QUANTIZE_INTERPOLATOR)) {
                            b = -1;
                        } else {
                            b = 4;
                        }
                        break;
                    case -762370135:
                        if (!name.equals(Motion.S_DRAW_PATH)) {
                            b = -1;
                        } else {
                            b = 8;
                        }
                        break;
                    case -232872051:
                        if (!name.equals(Motion.S_STAGGER)) {
                            b = -1;
                        } else {
                            b = 0;
                        }
                        break;
                    case 1138491429:
                        if (!name.equals(Motion.S_POLAR_RELATIVETO)) {
                            b = -1;
                        } else {
                            b = 9;
                        }
                        break;
                    case 1539234834:
                        if (!name.equals(Motion.S_QUANTIZE_INTERPOLATOR_TYPE)) {
                            b = -1;
                        } else {
                            b = Ascii.VT;
                        }
                        break;
                    case 1583722451:
                        if (!name.equals(Motion.S_QUANTIZE_INTERPOLATOR_ID)) {
                            b = -1;
                        } else {
                            b = Ascii.FF;
                        }
                        break;
                    case 1639368448:
                        if (!name.equals(Motion.S_EASING)) {
                            b = -1;
                        } else {
                            b = 3;
                        }
                        break;
                    case 1900899336:
                        if (!name.equals(Motion.S_ANIMATE_RELATIVE_TO)) {
                            b = -1;
                        } else {
                            b = 5;
                        }
                        break;
                    case 2109694967:
                        if (!name.equals(Motion.S_PATHMOTION_ARC)) {
                            b = -1;
                        } else {
                            b = 7;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        return 600;
                    case 1:
                        return 601;
                    case 2:
                        return Motion.TYPE_QUANTIZE_MOTION_PHASE;
                    case 3:
                        return Motion.TYPE_EASING;
                    case 4:
                        return Motion.TYPE_QUANTIZE_INTERPOLATOR;
                    case 5:
                        return Motion.TYPE_ANIMATE_RELATIVE_TO;
                    case 6:
                        return Motion.TYPE_ANIMATE_CIRCLEANGLE_TO;
                    case 7:
                        return Motion.TYPE_PATHMOTION_ARC;
                    case 8:
                        return Motion.TYPE_DRAW_PATH;
                    case 9:
                        return Motion.TYPE_POLAR_RELATIVETO;
                    case 10:
                        return Motion.TYPE_QUANTIZE_MOTIONSTEPS;
                    case 11:
                        return Motion.TYPE_QUANTIZE_INTERPOLATOR_TYPE;
                    case 12:
                        return Motion.TYPE_QUANTIZE_INTERPOLATOR_ID;
                    default:
                        return -1;
                }
            }
        }
    }

    public interface Custom {
        public static final String NAME = "Custom";
        public static final String S_COLOR = "color";
        public static final String S_INT = "integer";
        public static final int TYPE_BOOLEAN = 904;
        public static final int TYPE_COLOR = 902;
        public static final int TYPE_DIMENSION = 905;
        public static final int TYPE_FLOAT = 901;
        public static final int TYPE_INT = 900;
        public static final int TYPE_REFERENCE = 906;
        public static final int TYPE_STRING = 903;
        public static final String S_FLOAT = "float";
        public static final String S_STRING = "string";
        public static final String S_BOOLEAN = "boolean";
        public static final String S_DIMENSION = "dimension";
        public static final String S_REFERENCE = "refrence";
        public static final String[] KEY_WORDS = {S_FLOAT, "color", S_STRING, S_BOOLEAN, S_DIMENSION, S_REFERENCE};

        /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$Custom$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            static {
                String str = Custom.NAME;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:26:0x004f  */
            public static int getId(String name) {
                switch (name) {
                    case "integer":
                        return Custom.TYPE_INT;
                    case "float":
                        return Custom.TYPE_FLOAT;
                    case "color":
                        return Custom.TYPE_COLOR;
                    case "string":
                        return Custom.TYPE_STRING;
                    case "boolean":
                        return Custom.TYPE_BOOLEAN;
                    case "dimension":
                        return Custom.TYPE_DIMENSION;
                    case "refrence":
                        return Custom.TYPE_REFERENCE;
                    default:
                        return -1;
                }
            }
        }
    }

    public interface MotionScene {
        public static final String NAME = "MotionScene";
        public static final int TYPE_DEFAULT_DURATION = 600;
        public static final int TYPE_LAYOUT_DURING_TRANSITION = 601;
        public static final String S_DEFAULT_DURATION = "defaultDuration";
        public static final String S_LAYOUT_DURING_TRANSITION = "layoutDuringTransition";
        public static final String[] KEY_WORDS = {S_DEFAULT_DURATION, S_LAYOUT_DURING_TRANSITION};

        /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$MotionScene$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            static {
                String str = MotionScene.NAME;
            }

            public static int getType(int name) {
                switch (name) {
                    case 600:
                        return 2;
                    case 601:
                        return 1;
                    default:
                        return -1;
                }
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:11:0x001d  */
            public static int getId(String name) {
                switch (name) {
                    case "defaultDuration":
                        return 600;
                    case "layoutDuringTransition":
                        return 601;
                    default:
                        return -1;
                }
            }
        }
    }

    public interface Transition {
        public static final String NAME = "Transitions";
        public static final int TYPE_AUTO_TRANSITION = 704;
        public static final int TYPE_DURATION = 700;
        public static final int TYPE_FROM = 701;
        public static final int TYPE_INTERPOLATOR = 705;
        public static final int TYPE_PATH_MOTION_ARC = 509;
        public static final int TYPE_STAGGERED = 706;
        public static final int TYPE_TO = 702;
        public static final int TYPE_TRANSITION_FLAGS = 707;
        public static final String S_DURATION = "duration";
        public static final String S_FROM = "from";
        public static final String S_TO = "to";
        public static final String S_PATH_MOTION_ARC = "pathMotionArc";
        public static final String S_AUTO_TRANSITION = "autoTransition";
        public static final String S_INTERPOLATOR = "motionInterpolator";
        public static final String S_STAGGERED = "staggered";
        public static final String S_TRANSITION_FLAGS = "transitionFlags";
        public static final String[] KEY_WORDS = {S_DURATION, S_FROM, S_TO, S_PATH_MOTION_ARC, S_AUTO_TRANSITION, S_INTERPOLATOR, S_STAGGERED, S_FROM, S_TRANSITION_FLAGS};

        /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.TypedValues$Transition$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            static {
                String str = Transition.NAME;
            }

            public static int getType(int name) {
                switch (name) {
                    case 509:
                    case Transition.TYPE_DURATION /* 700 */:
                        return 2;
                    case Transition.TYPE_FROM /* 701 */:
                    case Transition.TYPE_TO /* 702 */:
                    case Transition.TYPE_INTERPOLATOR /* 705 */:
                    case Transition.TYPE_TRANSITION_FLAGS /* 707 */:
                        return 8;
                    case Transition.TYPE_STAGGERED /* 706 */:
                        return 4;
                    default:
                        return -1;
                }
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:29:0x0059  */
            public static int getId(String name) {
                switch (name) {
                    case "duration":
                        return Transition.TYPE_DURATION;
                    case "from":
                        return Transition.TYPE_FROM;
                    case "to":
                        return Transition.TYPE_TO;
                    case "pathMotionArc":
                        return 509;
                    case "autoTransition":
                        return Transition.TYPE_AUTO_TRANSITION;
                    case "motionInterpolator":
                        return Transition.TYPE_INTERPOLATOR;
                    case "staggered":
                        return Transition.TYPE_STAGGERED;
                    case "transitionFlags":
                        return Transition.TYPE_TRANSITION_FLAGS;
                    default:
                        return -1;
                }
            }
        }
    }
}
