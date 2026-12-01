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
import p342g1.AbstractC13810d;
import p342g1.AbstractC13812f;

/* JADX INFO: renamed from: h1.j */
/* JADX INFO: loaded from: classes.dex */
public class C14096j extends AbstractC14090d {

    /* JADX INFO: renamed from: g */
    public String f77759g;

    /* JADX INFO: renamed from: h */
    public int f77760h = -1;

    /* JADX INFO: renamed from: i */
    public float f77761i = Float.NaN;

    /* JADX INFO: renamed from: j */
    public float f77762j = Float.NaN;

    /* JADX INFO: renamed from: k */
    public float f77763k = Float.NaN;

    /* JADX INFO: renamed from: l */
    public float f77764l = Float.NaN;

    /* JADX INFO: renamed from: m */
    public float f77765m = Float.NaN;

    /* JADX INFO: renamed from: n */
    public float f77766n = Float.NaN;

    /* JADX INFO: renamed from: o */
    public float f77767o = Float.NaN;

    /* JADX INFO: renamed from: p */
    public float f77768p = Float.NaN;

    /* JADX INFO: renamed from: q */
    public float f77769q = Float.NaN;

    /* JADX INFO: renamed from: r */
    public float f77770r = Float.NaN;

    /* JADX INFO: renamed from: s */
    public float f77771s = Float.NaN;

    /* JADX INFO: renamed from: t */
    public float f77772t = Float.NaN;

    /* JADX INFO: renamed from: u */
    public int f77773u = 0;

    /* JADX INFO: renamed from: v */
    public String f77774v = null;

    /* JADX INFO: renamed from: w */
    public float f77775w = Float.NaN;

    /* JADX INFO: renamed from: x */
    public float f77776x = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: h1.j$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static SparseIntArray f77777a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f77777a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyTimeCycle_android_alpha, 1);
            f77777a.append(R$styleable.KeyTimeCycle_android_elevation, 2);
            f77777a.append(R$styleable.KeyTimeCycle_android_rotation, 4);
            f77777a.append(R$styleable.KeyTimeCycle_android_rotationX, 5);
            f77777a.append(R$styleable.KeyTimeCycle_android_rotationY, 6);
            f77777a.append(R$styleable.KeyTimeCycle_android_scaleX, 7);
            f77777a.append(R$styleable.KeyTimeCycle_transitionPathRotate, 8);
            f77777a.append(R$styleable.KeyTimeCycle_transitionEasing, 9);
            f77777a.append(R$styleable.KeyTimeCycle_motionTarget, 10);
            f77777a.append(R$styleable.KeyTimeCycle_framePosition, 12);
            f77777a.append(R$styleable.KeyTimeCycle_curveFit, 13);
            f77777a.append(R$styleable.KeyTimeCycle_android_scaleY, 14);
            f77777a.append(R$styleable.KeyTimeCycle_android_translationX, 15);
            f77777a.append(R$styleable.KeyTimeCycle_android_translationY, 16);
            f77777a.append(R$styleable.KeyTimeCycle_android_translationZ, 17);
            f77777a.append(R$styleable.KeyTimeCycle_motionProgress, 18);
            f77777a.append(R$styleable.KeyTimeCycle_wavePeriod, 20);
            f77777a.append(R$styleable.KeyTimeCycle_waveOffset, 21);
            f77777a.append(R$styleable.KeyTimeCycle_waveShape, 19);
        }

        /* JADX INFO: renamed from: a */
        public static void m74205a(C14096j c14096j, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f77777a.get(index)) {
                    case 1:
                        c14096j.f77761i = typedArray.getFloat(index, c14096j.f77761i);
                        break;
                    case 2:
                        c14096j.f77762j = typedArray.getDimension(index, c14096j.f77762j);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f77777a.get(index));
                        break;
                    case 4:
                        c14096j.f77763k = typedArray.getFloat(index, c14096j.f77763k);
                        break;
                    case 5:
                        c14096j.f77764l = typedArray.getFloat(index, c14096j.f77764l);
                        break;
                    case 6:
                        c14096j.f77765m = typedArray.getFloat(index, c14096j.f77765m);
                        break;
                    case 7:
                        c14096j.f77767o = typedArray.getFloat(index, c14096j.f77767o);
                        break;
                    case 8:
                        c14096j.f77766n = typedArray.getFloat(index, c14096j.f77766n);
                        break;
                    case 9:
                        c14096j.f77759g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.f3035Z0) {
                            int resourceId = typedArray.getResourceId(index, c14096j.f77700b);
                            c14096j.f77700b = resourceId;
                            if (resourceId == -1) {
                                c14096j.f77701c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            c14096j.f77701c = typedArray.getString(index);
                        } else {
                            c14096j.f77700b = typedArray.getResourceId(index, c14096j.f77700b);
                        }
                        break;
                    case 12:
                        c14096j.f77699a = typedArray.getInt(index, c14096j.f77699a);
                        break;
                    case 13:
                        c14096j.f77760h = typedArray.getInteger(index, c14096j.f77760h);
                        break;
                    case 14:
                        c14096j.f77768p = typedArray.getFloat(index, c14096j.f77768p);
                        break;
                    case 15:
                        c14096j.f77769q = typedArray.getDimension(index, c14096j.f77769q);
                        break;
                    case 16:
                        c14096j.f77770r = typedArray.getDimension(index, c14096j.f77770r);
                        break;
                    case 17:
                        c14096j.f77771s = typedArray.getDimension(index, c14096j.f77771s);
                        break;
                    case 18:
                        c14096j.f77772t = typedArray.getFloat(index, c14096j.f77772t);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            c14096j.f77774v = typedArray.getString(index);
                            c14096j.f77773u = 7;
                        } else {
                            c14096j.f77773u = typedArray.getInt(index, c14096j.f77773u);
                        }
                        break;
                    case 20:
                        c14096j.f77775w = typedArray.getFloat(index, c14096j.f77775w);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            c14096j.f77776x = typedArray.getDimension(index, c14096j.f77776x);
                        } else {
                            c14096j.f77776x = typedArray.getFloat(index, c14096j.f77776x);
                        }
                        break;
                }
            }
        }
    }

    public C14096j() {
        this.f77702d = 3;
        this.f77703e = new HashMap<>();
    }

    /* JADX INFO: renamed from: Q */
    public void m74204Q(HashMap<String, AbstractC13812f> map) {
        for (String str : map.keySet()) {
            AbstractC13812f abstractC13812f = map.get(str);
            if (abstractC13812f != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f77764l)) {
                                break;
                            } else {
                                abstractC13812f.mo9024b(this.f77699a, this.f77764l, this.f77775w, this.f77773u, this.f77776x);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f77765m)) {
                                break;
                            } else {
                                abstractC13812f.mo9024b(this.f77699a, this.f77765m, this.f77775w, this.f77773u, this.f77776x);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f77769q)) {
                                break;
                            } else {
                                abstractC13812f.mo9024b(this.f77699a, this.f77769q, this.f77775w, this.f77773u, this.f77776x);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f77770r)) {
                                break;
                            } else {
                                abstractC13812f.mo9024b(this.f77699a, this.f77770r, this.f77775w, this.f77773u, this.f77776x);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f77771s)) {
                                break;
                            } else {
                                abstractC13812f.mo9024b(this.f77699a, this.f77771s, this.f77775w, this.f77773u, this.f77776x);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f77772t)) {
                                break;
                            } else {
                                abstractC13812f.mo9024b(this.f77699a, this.f77772t, this.f77775w, this.f77773u, this.f77776x);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f77767o)) {
                                break;
                            } else {
                                abstractC13812f.mo9024b(this.f77699a, this.f77767o, this.f77775w, this.f77773u, this.f77776x);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f77768p)) {
                                break;
                            } else {
                                abstractC13812f.mo9024b(this.f77699a, this.f77768p, this.f77775w, this.f77773u, this.f77776x);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f77763k)) {
                                break;
                            } else {
                                abstractC13812f.mo9024b(this.f77699a, this.f77763k, this.f77775w, this.f77773u, this.f77776x);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f77762j)) {
                                break;
                            } else {
                                abstractC13812f.mo9024b(this.f77699a, this.f77762j, this.f77775w, this.f77773u, this.f77776x);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f77766n)) {
                                break;
                            } else {
                                abstractC13812f.mo9024b(this.f77699a, this.f77766n, this.f77775w, this.f77773u, this.f77776x);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f77761i)) {
                                break;
                            } else {
                                abstractC13812f.mo9024b(this.f77699a, this.f77761i, this.f77775w, this.f77773u, this.f77776x);
                                break;
                            }
                            break;
                        default:
                            Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + str + "\"");
                            break;
                    }
                } else {
                    C0721a c0721a = this.f77703e.get(str.substring(7));
                    if (c0721a != null) {
                        ((AbstractC13812f.b) abstractC13812f).m73290j(this.f77699a, c0721a, this.f77775w, this.f77773u, this.f77776x);
                    }
                }
            }
        }
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: a */
    public void mo74082a(HashMap<String, AbstractC13810d> map) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: b */
    public AbstractC14090d clone() {
        return new C14096j().mo74084c(this);
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: c */
    public AbstractC14090d mo74084c(AbstractC14090d abstractC14090d) {
        super.mo74084c(abstractC14090d);
        C14096j c14096j = (C14096j) abstractC14090d;
        this.f77759g = c14096j.f77759g;
        this.f77760h = c14096j.f77760h;
        this.f77773u = c14096j.f77773u;
        this.f77775w = c14096j.f77775w;
        this.f77776x = c14096j.f77776x;
        this.f77772t = c14096j.f77772t;
        this.f77761i = c14096j.f77761i;
        this.f77762j = c14096j.f77762j;
        this.f77763k = c14096j.f77763k;
        this.f77766n = c14096j.f77766n;
        this.f77764l = c14096j.f77764l;
        this.f77765m = c14096j.f77765m;
        this.f77767o = c14096j.f77767o;
        this.f77768p = c14096j.f77768p;
        this.f77769q = c14096j.f77769q;
        this.f77770r = c14096j.f77770r;
        this.f77771s = c14096j.f77771s;
        this.f77774v = c14096j.f77774v;
        return this;
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: d */
    public void mo74085d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f77761i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f77762j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f77763k)) {
            hashSet.add(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
        }
        if (!Float.isNaN(this.f77764l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f77765m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f77769q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f77770r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f77771s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f77766n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f77767o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f77768p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f77772t)) {
            hashSet.add("progress");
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
        a.m74205a(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyTimeCycle));
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: g */
    public void mo74088g(HashMap<String, Integer> map) {
        if (this.f77760h == -1) {
            return;
        }
        if (!Float.isNaN(this.f77761i)) {
            map.put("alpha", Integer.valueOf(this.f77760h));
        }
        if (!Float.isNaN(this.f77762j)) {
            map.put("elevation", Integer.valueOf(this.f77760h));
        }
        if (!Float.isNaN(this.f77763k)) {
            map.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, Integer.valueOf(this.f77760h));
        }
        if (!Float.isNaN(this.f77764l)) {
            map.put("rotationX", Integer.valueOf(this.f77760h));
        }
        if (!Float.isNaN(this.f77765m)) {
            map.put("rotationY", Integer.valueOf(this.f77760h));
        }
        if (!Float.isNaN(this.f77769q)) {
            map.put("translationX", Integer.valueOf(this.f77760h));
        }
        if (!Float.isNaN(this.f77770r)) {
            map.put("translationY", Integer.valueOf(this.f77760h));
        }
        if (!Float.isNaN(this.f77771s)) {
            map.put("translationZ", Integer.valueOf(this.f77760h));
        }
        if (!Float.isNaN(this.f77766n)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f77760h));
        }
        if (!Float.isNaN(this.f77767o)) {
            map.put("scaleX", Integer.valueOf(this.f77760h));
        }
        if (!Float.isNaN(this.f77767o)) {
            map.put("scaleY", Integer.valueOf(this.f77760h));
        }
        if (!Float.isNaN(this.f77772t)) {
            map.put("progress", Integer.valueOf(this.f77760h));
        }
        if (this.f77703e.size() > 0) {
            Iterator<String> it = this.f77703e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.f77760h));
            }
        }
    }
}
