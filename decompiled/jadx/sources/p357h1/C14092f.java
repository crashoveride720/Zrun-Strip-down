package p357h1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0721a;
import androidx.constraintlayout.widget.R$styleable;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p342g1.AbstractC13809c;
import p342g1.AbstractC13810d;

/* JADX INFO: renamed from: h1.f */
/* JADX INFO: loaded from: classes.dex */
public class C14092f extends AbstractC14090d {

    /* JADX INFO: renamed from: g */
    public String f77722g = null;

    /* JADX INFO: renamed from: h */
    public int f77723h = 0;

    /* JADX INFO: renamed from: i */
    public int f77724i = -1;

    /* JADX INFO: renamed from: j */
    public String f77725j = null;

    /* JADX INFO: renamed from: k */
    public float f77726k = Float.NaN;

    /* JADX INFO: renamed from: l */
    public float f77727l = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: m */
    public float f77728m = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: n */
    public float f77729n = Float.NaN;

    /* JADX INFO: renamed from: o */
    public int f77730o = -1;

    /* JADX INFO: renamed from: p */
    public float f77731p = Float.NaN;

    /* JADX INFO: renamed from: q */
    public float f77732q = Float.NaN;

    /* JADX INFO: renamed from: r */
    public float f77733r = Float.NaN;

    /* JADX INFO: renamed from: s */
    public float f77734s = Float.NaN;

    /* JADX INFO: renamed from: t */
    public float f77735t = Float.NaN;

    /* JADX INFO: renamed from: u */
    public float f77736u = Float.NaN;

    /* JADX INFO: renamed from: v */
    public float f77737v = Float.NaN;

    /* JADX INFO: renamed from: w */
    public float f77738w = Float.NaN;

    /* JADX INFO: renamed from: x */
    public float f77739x = Float.NaN;

    /* JADX INFO: renamed from: y */
    public float f77740y = Float.NaN;

    /* JADX INFO: renamed from: z */
    public float f77741z = Float.NaN;

    /* JADX INFO: renamed from: h1.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static SparseIntArray f77742a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f77742a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyCycle_motionTarget, 1);
            f77742a.append(R$styleable.KeyCycle_framePosition, 2);
            f77742a.append(R$styleable.KeyCycle_transitionEasing, 3);
            f77742a.append(R$styleable.KeyCycle_curveFit, 4);
            f77742a.append(R$styleable.KeyCycle_waveShape, 5);
            f77742a.append(R$styleable.KeyCycle_wavePeriod, 6);
            f77742a.append(R$styleable.KeyCycle_waveOffset, 7);
            f77742a.append(R$styleable.KeyCycle_waveVariesBy, 8);
            f77742a.append(R$styleable.KeyCycle_android_alpha, 9);
            f77742a.append(R$styleable.KeyCycle_android_elevation, 10);
            f77742a.append(R$styleable.KeyCycle_android_rotation, 11);
            f77742a.append(R$styleable.KeyCycle_android_rotationX, 12);
            f77742a.append(R$styleable.KeyCycle_android_rotationY, 13);
            f77742a.append(R$styleable.KeyCycle_transitionPathRotate, 14);
            f77742a.append(R$styleable.KeyCycle_android_scaleX, 15);
            f77742a.append(R$styleable.KeyCycle_android_scaleY, 16);
            f77742a.append(R$styleable.KeyCycle_android_translationX, 17);
            f77742a.append(R$styleable.KeyCycle_android_translationY, 18);
            f77742a.append(R$styleable.KeyCycle_android_translationZ, 19);
            f77742a.append(R$styleable.KeyCycle_motionProgress, 20);
            f77742a.append(R$styleable.KeyCycle_wavePhase, 21);
        }

        /* JADX INFO: renamed from: b */
        public static void m74163b(C14092f c14092f, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f77742a.get(index)) {
                    case 1:
                        if (MotionLayout.f3035Z0) {
                            int resourceId = typedArray.getResourceId(index, c14092f.f77700b);
                            c14092f.f77700b = resourceId;
                            if (resourceId == -1) {
                                c14092f.f77701c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            c14092f.f77701c = typedArray.getString(index);
                        } else {
                            c14092f.f77700b = typedArray.getResourceId(index, c14092f.f77700b);
                        }
                        break;
                    case 2:
                        c14092f.f77699a = typedArray.getInt(index, c14092f.f77699a);
                        break;
                    case 3:
                        c14092f.f77722g = typedArray.getString(index);
                        break;
                    case 4:
                        c14092f.f77723h = typedArray.getInteger(index, c14092f.f77723h);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            c14092f.f77725j = typedArray.getString(index);
                            c14092f.f77724i = 7;
                        } else {
                            c14092f.f77724i = typedArray.getInt(index, c14092f.f77724i);
                        }
                        break;
                    case 6:
                        c14092f.f77726k = typedArray.getFloat(index, c14092f.f77726k);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            c14092f.f77727l = typedArray.getDimension(index, c14092f.f77727l);
                        } else {
                            c14092f.f77727l = typedArray.getFloat(index, c14092f.f77727l);
                        }
                        break;
                    case 8:
                        c14092f.f77730o = typedArray.getInt(index, c14092f.f77730o);
                        break;
                    case 9:
                        c14092f.f77731p = typedArray.getFloat(index, c14092f.f77731p);
                        break;
                    case 10:
                        c14092f.f77732q = typedArray.getDimension(index, c14092f.f77732q);
                        break;
                    case 11:
                        c14092f.f77733r = typedArray.getFloat(index, c14092f.f77733r);
                        break;
                    case 12:
                        c14092f.f77735t = typedArray.getFloat(index, c14092f.f77735t);
                        break;
                    case 13:
                        c14092f.f77736u = typedArray.getFloat(index, c14092f.f77736u);
                        break;
                    case 14:
                        c14092f.f77734s = typedArray.getFloat(index, c14092f.f77734s);
                        break;
                    case 15:
                        c14092f.f77737v = typedArray.getFloat(index, c14092f.f77737v);
                        break;
                    case 16:
                        c14092f.f77738w = typedArray.getFloat(index, c14092f.f77738w);
                        break;
                    case 17:
                        c14092f.f77739x = typedArray.getDimension(index, c14092f.f77739x);
                        break;
                    case 18:
                        c14092f.f77740y = typedArray.getDimension(index, c14092f.f77740y);
                        break;
                    case 19:
                        c14092f.f77741z = typedArray.getDimension(index, c14092f.f77741z);
                        break;
                    case 20:
                        c14092f.f77729n = typedArray.getFloat(index, c14092f.f77729n);
                        break;
                    case 21:
                        c14092f.f77728m = typedArray.getFloat(index, c14092f.f77728m) / 360.0f;
                        break;
                    default:
                        Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f77742a.get(index));
                        break;
                }
            }
        }
    }

    public C14092f() {
        this.f77702d = 4;
        this.f77703e = new HashMap<>();
    }

    /* JADX INFO: renamed from: U */
    public void m74160U(HashMap<String, AbstractC13809c> map) {
        AbstractC13809c abstractC13809c;
        AbstractC13809c abstractC13809c2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                C0721a c0721a = this.f77703e.get(str.substring(7));
                if (c0721a != null && c0721a.m3542d() == C0721a.a.FLOAT_TYPE && (abstractC13809c = map.get(str)) != null) {
                    abstractC13809c.m8986d(this.f77699a, this.f77724i, this.f77725j, this.f77730o, this.f77726k, this.f77727l, this.f77728m, c0721a.m3543e(), c0721a);
                }
            } else {
                float fM74161V = m74161V(str);
                if (!Float.isNaN(fM74161V) && (abstractC13809c2 = map.get(str)) != null) {
                    abstractC13809c2.m8985c(this.f77699a, this.f77724i, this.f77725j, this.f77730o, this.f77726k, this.f77727l, this.f77728m, fM74161V);
                }
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public float m74161V(String str) {
        str.getClass();
        switch (str) {
            case "rotationX":
                return this.f77735t;
            case "rotationY":
                return this.f77736u;
            case "translationX":
                return this.f77739x;
            case "translationY":
                return this.f77740y;
            case "translationZ":
                return this.f77741z;
            case "progress":
                return this.f77729n;
            case "scaleX":
                return this.f77737v;
            case "scaleY":
                return this.f77738w;
            case "rotation":
                return this.f77733r;
            case "elevation":
                return this.f77732q;
            case "transitionPathRotate":
                return this.f77734s;
            case "alpha":
                return this.f77731p;
            case "waveOffset":
                return this.f77727l;
            case "wavePhase":
                return this.f77728m;
            default:
                if (str.startsWith("CUSTOM")) {
                    return Float.NaN;
                }
                Log.v("WARNING! KeyCycle", "  UNKNOWN  ".concat(str));
                return Float.NaN;
        }
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: a */
    public void mo74082a(HashMap<String, AbstractC13810d> map) {
        C14087a.m74080g("KeyCycle", "add " + map.size() + " values", 2);
        for (String str : map.keySet()) {
            AbstractC13810d abstractC13810d = map.get(str);
            if (abstractC13810d != null) {
                str.getClass();
                switch (str) {
                    case "rotationX":
                        abstractC13810d.mo9008b(this.f77699a, this.f77735t);
                        break;
                    case "rotationY":
                        abstractC13810d.mo9008b(this.f77699a, this.f77736u);
                        break;
                    case "translationX":
                        abstractC13810d.mo9008b(this.f77699a, this.f77739x);
                        break;
                    case "translationY":
                        abstractC13810d.mo9008b(this.f77699a, this.f77740y);
                        break;
                    case "translationZ":
                        abstractC13810d.mo9008b(this.f77699a, this.f77741z);
                        break;
                    case "progress":
                        abstractC13810d.mo9008b(this.f77699a, this.f77729n);
                        break;
                    case "scaleX":
                        abstractC13810d.mo9008b(this.f77699a, this.f77737v);
                        break;
                    case "scaleY":
                        abstractC13810d.mo9008b(this.f77699a, this.f77738w);
                        break;
                    case "rotation":
                        abstractC13810d.mo9008b(this.f77699a, this.f77733r);
                        break;
                    case "elevation":
                        abstractC13810d.mo9008b(this.f77699a, this.f77732q);
                        break;
                    case "transitionPathRotate":
                        abstractC13810d.mo9008b(this.f77699a, this.f77734s);
                        break;
                    case "alpha":
                        abstractC13810d.mo9008b(this.f77699a, this.f77731p);
                        break;
                    case "waveOffset":
                        abstractC13810d.mo9008b(this.f77699a, this.f77727l);
                        break;
                    case "wavePhase":
                        abstractC13810d.mo9008b(this.f77699a, this.f77728m);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            break;
                        } else {
                            Log.v("WARNING KeyCycle", "  UNKNOWN  ".concat(str));
                            break;
                        }
                        break;
                }
            }
        }
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: b */
    public AbstractC14090d clone() {
        return new C14092f().mo74084c(this);
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: c */
    public AbstractC14090d mo74084c(AbstractC14090d abstractC14090d) {
        super.mo74084c(abstractC14090d);
        C14092f c14092f = (C14092f) abstractC14090d;
        this.f77722g = c14092f.f77722g;
        this.f77723h = c14092f.f77723h;
        this.f77724i = c14092f.f77724i;
        this.f77725j = c14092f.f77725j;
        this.f77726k = c14092f.f77726k;
        this.f77727l = c14092f.f77727l;
        this.f77728m = c14092f.f77728m;
        this.f77729n = c14092f.f77729n;
        this.f77730o = c14092f.f77730o;
        this.f77731p = c14092f.f77731p;
        this.f77732q = c14092f.f77732q;
        this.f77733r = c14092f.f77733r;
        this.f77734s = c14092f.f77734s;
        this.f77735t = c14092f.f77735t;
        this.f77736u = c14092f.f77736u;
        this.f77737v = c14092f.f77737v;
        this.f77738w = c14092f.f77738w;
        this.f77739x = c14092f.f77739x;
        this.f77740y = c14092f.f77740y;
        this.f77741z = c14092f.f77741z;
        return this;
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: d */
    public void mo74085d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f77731p)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f77732q)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f77733r)) {
            hashSet.add(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
        }
        if (!Float.isNaN(this.f77735t)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f77736u)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f77737v)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f77738w)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f77734s)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f77739x)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f77740y)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f77741z)) {
            hashSet.add("translationZ");
        }
        if (this.f77703e.size() > 0) {
            Iterator<String> it = this.f77703e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: e */
    public void mo74086e(Context context, AttributeSet attributeSet) {
        a.m74163b(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyCycle));
    }
}
