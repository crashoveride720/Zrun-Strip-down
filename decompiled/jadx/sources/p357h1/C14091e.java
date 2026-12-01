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
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p342g1.AbstractC13810d;

/* JADX INFO: renamed from: h1.e */
/* JADX INFO: loaded from: classes.dex */
public class C14091e extends AbstractC14090d {

    /* JADX INFO: renamed from: g */
    public String f77704g;

    /* JADX INFO: renamed from: h */
    public int f77705h = -1;

    /* JADX INFO: renamed from: i */
    public boolean f77706i = false;

    /* JADX INFO: renamed from: j */
    public float f77707j = Float.NaN;

    /* JADX INFO: renamed from: k */
    public float f77708k = Float.NaN;

    /* JADX INFO: renamed from: l */
    public float f77709l = Float.NaN;

    /* JADX INFO: renamed from: m */
    public float f77710m = Float.NaN;

    /* JADX INFO: renamed from: n */
    public float f77711n = Float.NaN;

    /* JADX INFO: renamed from: o */
    public float f77712o = Float.NaN;

    /* JADX INFO: renamed from: p */
    public float f77713p = Float.NaN;

    /* JADX INFO: renamed from: q */
    public float f77714q = Float.NaN;

    /* JADX INFO: renamed from: r */
    public float f77715r = Float.NaN;

    /* JADX INFO: renamed from: s */
    public float f77716s = Float.NaN;

    /* JADX INFO: renamed from: t */
    public float f77717t = Float.NaN;

    /* JADX INFO: renamed from: u */
    public float f77718u = Float.NaN;

    /* JADX INFO: renamed from: v */
    public float f77719v = Float.NaN;

    /* JADX INFO: renamed from: w */
    public float f77720w = Float.NaN;

    /* JADX INFO: renamed from: h1.e$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static SparseIntArray f77721a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f77721a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyAttribute_android_alpha, 1);
            f77721a.append(R$styleable.KeyAttribute_android_elevation, 2);
            f77721a.append(R$styleable.KeyAttribute_android_rotation, 4);
            f77721a.append(R$styleable.KeyAttribute_android_rotationX, 5);
            f77721a.append(R$styleable.KeyAttribute_android_rotationY, 6);
            f77721a.append(R$styleable.KeyAttribute_android_transformPivotX, 19);
            f77721a.append(R$styleable.KeyAttribute_android_transformPivotY, 20);
            f77721a.append(R$styleable.KeyAttribute_android_scaleX, 7);
            f77721a.append(R$styleable.KeyAttribute_transitionPathRotate, 8);
            f77721a.append(R$styleable.KeyAttribute_transitionEasing, 9);
            f77721a.append(R$styleable.KeyAttribute_motionTarget, 10);
            f77721a.append(R$styleable.KeyAttribute_framePosition, 12);
            f77721a.append(R$styleable.KeyAttribute_curveFit, 13);
            f77721a.append(R$styleable.KeyAttribute_android_scaleY, 14);
            f77721a.append(R$styleable.KeyAttribute_android_translationX, 15);
            f77721a.append(R$styleable.KeyAttribute_android_translationY, 16);
            f77721a.append(R$styleable.KeyAttribute_android_translationZ, 17);
            f77721a.append(R$styleable.KeyAttribute_motionProgress, 18);
        }

        /* JADX INFO: renamed from: a */
        public static void m74121a(C14091e c14091e, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f77721a.get(index)) {
                    case 1:
                        c14091e.f77707j = typedArray.getFloat(index, c14091e.f77707j);
                        break;
                    case 2:
                        c14091e.f77708k = typedArray.getDimension(index, c14091e.f77708k);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + f77721a.get(index));
                        break;
                    case 4:
                        c14091e.f77709l = typedArray.getFloat(index, c14091e.f77709l);
                        break;
                    case 5:
                        c14091e.f77710m = typedArray.getFloat(index, c14091e.f77710m);
                        break;
                    case 6:
                        c14091e.f77711n = typedArray.getFloat(index, c14091e.f77711n);
                        break;
                    case 7:
                        c14091e.f77715r = typedArray.getFloat(index, c14091e.f77715r);
                        break;
                    case 8:
                        c14091e.f77714q = typedArray.getFloat(index, c14091e.f77714q);
                        break;
                    case 9:
                        c14091e.f77704g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.f3035Z0) {
                            int resourceId = typedArray.getResourceId(index, c14091e.f77700b);
                            c14091e.f77700b = resourceId;
                            if (resourceId == -1) {
                                c14091e.f77701c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            c14091e.f77701c = typedArray.getString(index);
                        } else {
                            c14091e.f77700b = typedArray.getResourceId(index, c14091e.f77700b);
                        }
                        break;
                    case 12:
                        c14091e.f77699a = typedArray.getInt(index, c14091e.f77699a);
                        break;
                    case 13:
                        c14091e.f77705h = typedArray.getInteger(index, c14091e.f77705h);
                        break;
                    case 14:
                        c14091e.f77716s = typedArray.getFloat(index, c14091e.f77716s);
                        break;
                    case 15:
                        c14091e.f77717t = typedArray.getDimension(index, c14091e.f77717t);
                        break;
                    case 16:
                        c14091e.f77718u = typedArray.getDimension(index, c14091e.f77718u);
                        break;
                    case 17:
                        c14091e.f77719v = typedArray.getDimension(index, c14091e.f77719v);
                        break;
                    case 18:
                        c14091e.f77720w = typedArray.getFloat(index, c14091e.f77720w);
                        break;
                    case 19:
                        c14091e.f77712o = typedArray.getDimension(index, c14091e.f77712o);
                        break;
                    case 20:
                        c14091e.f77713p = typedArray.getDimension(index, c14091e.f77713p);
                        break;
                }
            }
        }
    }

    public C14091e() {
        this.f77702d = 1;
        this.f77703e = new HashMap<>();
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: a */
    public void mo74082a(HashMap<String, AbstractC13810d> map) {
        for (String str : map.keySet()) {
            AbstractC13810d abstractC13810d = map.get(str);
            if (abstractC13810d != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f77710m)) {
                                break;
                            } else {
                                abstractC13810d.mo9008b(this.f77699a, this.f77710m);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f77711n)) {
                                break;
                            } else {
                                abstractC13810d.mo9008b(this.f77699a, this.f77711n);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f77717t)) {
                                break;
                            } else {
                                abstractC13810d.mo9008b(this.f77699a, this.f77717t);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f77718u)) {
                                break;
                            } else {
                                abstractC13810d.mo9008b(this.f77699a, this.f77718u);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f77719v)) {
                                break;
                            } else {
                                abstractC13810d.mo9008b(this.f77699a, this.f77719v);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f77720w)) {
                                break;
                            } else {
                                abstractC13810d.mo9008b(this.f77699a, this.f77720w);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f77715r)) {
                                break;
                            } else {
                                abstractC13810d.mo9008b(this.f77699a, this.f77715r);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f77716s)) {
                                break;
                            } else {
                                abstractC13810d.mo9008b(this.f77699a, this.f77716s);
                                break;
                            }
                            break;
                        case "transformPivotX":
                            if (Float.isNaN(this.f77710m)) {
                                break;
                            } else {
                                abstractC13810d.mo9008b(this.f77699a, this.f77712o);
                                break;
                            }
                            break;
                        case "transformPivotY":
                            if (Float.isNaN(this.f77711n)) {
                                break;
                            } else {
                                abstractC13810d.mo9008b(this.f77699a, this.f77713p);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f77709l)) {
                                break;
                            } else {
                                abstractC13810d.mo9008b(this.f77699a, this.f77709l);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f77708k)) {
                                break;
                            } else {
                                abstractC13810d.mo9008b(this.f77699a, this.f77708k);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f77714q)) {
                                break;
                            } else {
                                abstractC13810d.mo9008b(this.f77699a, this.f77714q);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f77707j)) {
                                break;
                            } else {
                                abstractC13810d.mo9008b(this.f77699a, this.f77707j);
                                break;
                            }
                            break;
                    }
                } else {
                    C0721a c0721a = this.f77703e.get(str.substring(7));
                    if (c0721a != null) {
                        ((AbstractC13810d.b) abstractC13810d).m73282h(this.f77699a, c0721a);
                    }
                }
            }
        }
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: b */
    public AbstractC14090d clone() {
        return new C14091e().mo74084c(this);
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: c */
    public AbstractC14090d mo74084c(AbstractC14090d abstractC14090d) {
        super.mo74084c(abstractC14090d);
        C14091e c14091e = (C14091e) abstractC14090d;
        this.f77705h = c14091e.f77705h;
        this.f77706i = c14091e.f77706i;
        this.f77707j = c14091e.f77707j;
        this.f77708k = c14091e.f77708k;
        this.f77709l = c14091e.f77709l;
        this.f77710m = c14091e.f77710m;
        this.f77711n = c14091e.f77711n;
        this.f77712o = c14091e.f77712o;
        this.f77713p = c14091e.f77713p;
        this.f77714q = c14091e.f77714q;
        this.f77715r = c14091e.f77715r;
        this.f77716s = c14091e.f77716s;
        this.f77717t = c14091e.f77717t;
        this.f77718u = c14091e.f77718u;
        this.f77719v = c14091e.f77719v;
        this.f77720w = c14091e.f77720w;
        this.f77704g = c14091e.f77704g;
        return this;
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: d */
    public void mo74085d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f77707j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f77708k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f77709l)) {
            hashSet.add(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
        }
        if (!Float.isNaN(this.f77710m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f77711n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f77712o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f77713p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f77717t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f77718u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f77719v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f77714q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f77715r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f77716s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f77720w)) {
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
        a.m74121a(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyAttribute));
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: g */
    public void mo74088g(HashMap<String, Integer> map) {
        if (this.f77705h == -1) {
            return;
        }
        if (!Float.isNaN(this.f77707j)) {
            map.put("alpha", Integer.valueOf(this.f77705h));
        }
        if (!Float.isNaN(this.f77708k)) {
            map.put("elevation", Integer.valueOf(this.f77705h));
        }
        if (!Float.isNaN(this.f77709l)) {
            map.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, Integer.valueOf(this.f77705h));
        }
        if (!Float.isNaN(this.f77710m)) {
            map.put("rotationX", Integer.valueOf(this.f77705h));
        }
        if (!Float.isNaN(this.f77711n)) {
            map.put("rotationY", Integer.valueOf(this.f77705h));
        }
        if (!Float.isNaN(this.f77712o)) {
            map.put("transformPivotX", Integer.valueOf(this.f77705h));
        }
        if (!Float.isNaN(this.f77713p)) {
            map.put("transformPivotY", Integer.valueOf(this.f77705h));
        }
        if (!Float.isNaN(this.f77717t)) {
            map.put("translationX", Integer.valueOf(this.f77705h));
        }
        if (!Float.isNaN(this.f77718u)) {
            map.put("translationY", Integer.valueOf(this.f77705h));
        }
        if (!Float.isNaN(this.f77719v)) {
            map.put("translationZ", Integer.valueOf(this.f77705h));
        }
        if (!Float.isNaN(this.f77714q)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f77705h));
        }
        if (!Float.isNaN(this.f77715r)) {
            map.put("scaleX", Integer.valueOf(this.f77705h));
        }
        if (!Float.isNaN(this.f77716s)) {
            map.put("scaleY", Integer.valueOf(this.f77705h));
        }
        if (!Float.isNaN(this.f77720w)) {
            map.put("progress", Integer.valueOf(this.f77705h));
        }
        if (this.f77703e.size() > 0) {
            Iterator<String> it = this.f77703e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + it.next(), Integer.valueOf(this.f77705h));
            }
        }
    }
}
