package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.motion.utils.Utils;
import com.google.common.base.Ascii;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class MotionKeyCycle extends MotionKey {
    public static final int KEY_TYPE = 4;
    static final String NAME = "KeyCycle";
    public static final int SHAPE_BOUNCE = 6;
    public static final int SHAPE_COS_WAVE = 5;
    public static final int SHAPE_REVERSE_SAW_WAVE = 4;
    public static final int SHAPE_SAW_WAVE = 3;
    public static final int SHAPE_SIN_WAVE = 0;
    public static final int SHAPE_SQUARE_WAVE = 1;
    public static final int SHAPE_TRIANGLE_WAVE = 2;
    private static final String TAG = "KeyCycle";
    public static final String WAVE_OFFSET = "waveOffset";
    public static final String WAVE_PERIOD = "wavePeriod";
    public static final String WAVE_PHASE = "wavePhase";
    public static final String WAVE_SHAPE = "waveShape";
    private String mTransitionEasing = null;
    private int mCurveFit = 0;
    private int mWaveShape = -1;
    private String mCustomWaveShape = null;
    private float mWavePeriod = Float.NaN;
    private float mWaveOffset = 0.0f;
    private float mWavePhase = 0.0f;
    private float mProgress = Float.NaN;
    private float mAlpha = Float.NaN;
    private float mElevation = Float.NaN;
    private float mRotation = Float.NaN;
    private float mTransitionPathRotate = Float.NaN;
    private float mRotationX = Float.NaN;
    private float mRotationY = Float.NaN;
    private float mScaleX = Float.NaN;
    private float mScaleY = Float.NaN;
    private float mTranslationX = Float.NaN;
    private float mTranslationY = Float.NaN;
    private float mTranslationZ = Float.NaN;

    public MotionKeyCycle() {
        this.mType = 4;
        this.mCustom = new HashMap<>();
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    public void getAttributeNames(HashSet<String> attributes) {
        if (!Float.isNaN(this.mAlpha)) {
            attributes.add("alpha");
        }
        if (!Float.isNaN(this.mElevation)) {
            attributes.add("elevation");
        }
        if (!Float.isNaN(this.mRotation)) {
            attributes.add("rotationZ");
        }
        if (!Float.isNaN(this.mRotationX)) {
            attributes.add("rotationX");
        }
        if (!Float.isNaN(this.mRotationY)) {
            attributes.add("rotationY");
        }
        if (!Float.isNaN(this.mScaleX)) {
            attributes.add("scaleX");
        }
        if (!Float.isNaN(this.mScaleY)) {
            attributes.add("scaleY");
        }
        if (!Float.isNaN(this.mTransitionPathRotate)) {
            attributes.add("pathRotate");
        }
        if (!Float.isNaN(this.mTranslationX)) {
            attributes.add("translationX");
        }
        if (!Float.isNaN(this.mTranslationY)) {
            attributes.add("translationY");
        }
        if (!Float.isNaN(this.mTranslationZ)) {
            attributes.add("translationZ");
        }
        if (this.mCustom.size() > 0) {
            for (String s : this.mCustom.keySet()) {
                attributes.add("CUSTOM," + s);
            }
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    public void addValues(HashMap<String, SplineSet> splines) {
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int type, int value) {
        switch (type) {
            case 401:
                this.mCurveFit = value;
                return true;
            case TypedValues.Cycle.TYPE_WAVE_SHAPE /* 421 */:
                this.mWaveShape = value;
                return true;
            default:
                boolean ret = setValue(type, value);
                if (ret) {
                    return true;
                }
                return super.setValue(type, value);
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int type, String value) {
        switch (type) {
            case 420:
                this.mTransitionEasing = value;
                return true;
            case TypedValues.Cycle.TYPE_WAVE_SHAPE /* 421 */:
            default:
                return super.setValue(type, value);
            case 422:
                this.mCustomWaveShape = value;
                return true;
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int type, float value) {
        switch (type) {
            case 304:
                this.mTranslationX = value;
                return true;
            case 305:
                this.mTranslationY = value;
                return true;
            case 306:
                this.mTranslationZ = value;
                return true;
            case 307:
                this.mElevation = value;
                return true;
            case 308:
                this.mRotationX = value;
                return true;
            case 309:
                this.mRotationY = value;
                return true;
            case 310:
                this.mRotation = value;
                return true;
            case 311:
                this.mScaleX = value;
                return true;
            case 312:
                this.mScaleY = value;
                return true;
            case 315:
                this.mProgress = value;
                return true;
            case 403:
                this.mAlpha = value;
                return true;
            case 416:
                this.mTransitionPathRotate = value;
                return true;
            case 423:
                this.mWavePeriod = value;
                return true;
            case 424:
                this.mWaveOffset = value;
                return true;
            case TypedValues.Cycle.TYPE_WAVE_PHASE /* 425 */:
                this.mWavePhase = value;
                return true;
            default:
                return super.setValue(type, value);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:47:0x009f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public float getValue(String key) {
        byte b;
        switch (key.hashCode()) {
            case -1249320806:
                if (!key.equals("rotationX")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case -1249320805:
                if (!key.equals("rotationY")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case -1249320804:
                if (!key.equals("rotationZ")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -1225497657:
                if (!key.equals("translationX")) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case -1225497656:
                if (!key.equals("translationY")) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case -1225497655:
                if (!key.equals("translationZ")) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case -1019779949:
                if (!key.equals(TypedValues.Cycle.S_WAVE_OFFSET)) {
                    b = -1;
                } else {
                    b = Ascii.VT;
                }
                break;
            case -1001078227:
                if (!key.equals("progress")) {
                    b = -1;
                } else {
                    b = Ascii.CR;
                }
                break;
            case -908189618:
                if (!key.equals("scaleX")) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case -908189617:
                if (!key.equals("scaleY")) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case -4379043:
                if (!key.equals("elevation")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 92909918:
                if (!key.equals("alpha")) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case 106629499:
                if (!key.equals(TypedValues.Cycle.S_WAVE_PHASE)) {
                    b = -1;
                } else {
                    b = Ascii.FF;
                }
                break;
            case 803192288:
                if (!key.equals("pathRotate")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return this.mAlpha;
            case 1:
                return this.mElevation;
            case 2:
                return this.mRotation;
            case 3:
                return this.mRotationX;
            case 4:
                return this.mRotationY;
            case 5:
                return this.mTransitionPathRotate;
            case 6:
                return this.mScaleX;
            case 7:
                return this.mScaleY;
            case 8:
                return this.mTranslationX;
            case 9:
                return this.mTranslationY;
            case 10:
                return this.mTranslationZ;
            case 11:
                return this.mWaveOffset;
            case 12:
                return this.mWavePhase;
            case 13:
                return this.mProgress;
            default:
                return Float.NaN;
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: clone */
    public MotionKey mo2clone() {
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:68:0x00f4  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public int getId(String name) {
        byte b;
        switch (name.hashCode()) {
            case -1581616630:
                if (!name.equals(TypedValues.Cycle.S_CUSTOM_WAVE_SHAPE)) {
                    b = -1;
                } else {
                    b = Ascii.DC4;
                }
                break;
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
            case -1019779949:
                if (!name.equals(TypedValues.Cycle.S_WAVE_OFFSET)) {
                    b = -1;
                } else {
                    b = 19;
                }
                break;
            case -1001078227:
                if (!name.equals("progress")) {
                    b = -1;
                } else {
                    b = Ascii.CR;
                }
                break;
            case -991726143:
                if (!name.equals(TypedValues.Cycle.S_WAVE_PERIOD)) {
                    b = -1;
                } else {
                    b = Ascii.DLE;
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
            case 106629499:
                if (!name.equals(TypedValues.Cycle.S_WAVE_PHASE)) {
                    b = -1;
                } else {
                    b = Ascii.DC2;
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
            case 1532805160:
                if (!name.equals("waveShape")) {
                    b = -1;
                } else {
                    b = 17;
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
            case 16:
                return 423;
            case 17:
                return TypedValues.Cycle.TYPE_WAVE_SHAPE;
            case 18:
                return TypedValues.Cycle.TYPE_WAVE_PHASE;
            case 19:
                return 424;
            case 20:
                return 422;
            default:
                return -1;
        }
    }

    public void addCycleValues(HashMap<String, KeyCycleOscillator> oscSet) {
        KeyCycleOscillator osc;
        KeyCycleOscillator osc2;
        for (String key : oscSet.keySet()) {
            if (key.startsWith("CUSTOM")) {
                String customKey = key.substring("CUSTOM".length() + 1);
                CustomVariable cValue = this.mCustom.get(customKey);
                if (cValue != null && cValue.getType() == 901 && (osc = oscSet.get(key)) != null) {
                    osc.setPoint(this.mFramePosition, this.mWaveShape, this.mCustomWaveShape, -1, this.mWavePeriod, this.mWaveOffset, this.mWavePhase, cValue.getValueToInterpolate(), cValue);
                }
            } else {
                float value = getValue(key);
                if (!Float.isNaN(value) && (osc2 = oscSet.get(key)) != null) {
                    osc2.setPoint(this.mFramePosition, this.mWaveShape, this.mCustomWaveShape, -1, this.mWavePeriod, this.mWaveOffset, this.mWavePhase, value);
                }
            }
        }
    }

    public void dump() {
        System.out.println("MotionKeyCycle{mWaveShape=" + this.mWaveShape + ", mWavePeriod=" + this.mWavePeriod + ", mWaveOffset=" + this.mWaveOffset + ", mWavePhase=" + this.mWavePhase + ", mRotation=" + this.mRotation + '}');
    }

    public void printAttributes() {
        HashSet<String> nameSet = new HashSet<>();
        getAttributeNames(nameSet);
        Utils.log(" ------------- " + this.mFramePosition + " -------------");
        Utils.log("MotionKeyCycle{Shape=" + this.mWaveShape + ", Period=" + this.mWavePeriod + ", Offset=" + this.mWaveOffset + ", Phase=" + this.mWavePhase + '}');
        String[] names = (String[]) nameSet.toArray(new String[0]);
        for (int i = 0; i < names.length; i++) {
            TypedValues.Attributes.CC.getId(names[i]);
            Utils.log(names[i] + ":" + getValue(names[i]));
        }
    }
}
