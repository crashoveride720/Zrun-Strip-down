package p357h1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R$styleable;
import java.util.HashMap;
import p039c1.C2086c;
import p342g1.AbstractC13810d;

/* JADX INFO: renamed from: h1.h */
/* JADX INFO: loaded from: classes.dex */
public class C14094h extends AbstractC14095i {

    /* JADX INFO: renamed from: h */
    public String f77745h = null;

    /* JADX INFO: renamed from: i */
    public int f77746i = AbstractC14090d.f77698f;

    /* JADX INFO: renamed from: j */
    public int f77747j = 0;

    /* JADX INFO: renamed from: k */
    public float f77748k = Float.NaN;

    /* JADX INFO: renamed from: l */
    public float f77749l = Float.NaN;

    /* JADX INFO: renamed from: m */
    public float f77750m = Float.NaN;

    /* JADX INFO: renamed from: n */
    public float f77751n = Float.NaN;

    /* JADX INFO: renamed from: o */
    public float f77752o = Float.NaN;

    /* JADX INFO: renamed from: p */
    public float f77753p = Float.NaN;

    /* JADX INFO: renamed from: q */
    public int f77754q = 0;

    /* JADX INFO: renamed from: r */
    public float f77755r = Float.NaN;

    /* JADX INFO: renamed from: s */
    public float f77756s = Float.NaN;

    /* JADX INFO: renamed from: h1.h$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static SparseIntArray f77757a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f77757a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyPosition_motionTarget, 1);
            f77757a.append(R$styleable.KeyPosition_framePosition, 2);
            f77757a.append(R$styleable.KeyPosition_transitionEasing, 3);
            f77757a.append(R$styleable.KeyPosition_curveFit, 4);
            f77757a.append(R$styleable.KeyPosition_drawPath, 5);
            f77757a.append(R$styleable.KeyPosition_percentX, 6);
            f77757a.append(R$styleable.KeyPosition_percentY, 7);
            f77757a.append(R$styleable.KeyPosition_keyPositionType, 9);
            f77757a.append(R$styleable.KeyPosition_sizePercent, 8);
            f77757a.append(R$styleable.KeyPosition_percentWidth, 11);
            f77757a.append(R$styleable.KeyPosition_percentHeight, 12);
            f77757a.append(R$styleable.KeyPosition_pathMotionArc, 10);
        }

        /* JADX INFO: renamed from: b */
        public static void m74169b(C14094h c14094h, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f77757a.get(index)) {
                    case 1:
                        if (MotionLayout.f3035Z0) {
                            int resourceId = typedArray.getResourceId(index, c14094h.f77700b);
                            c14094h.f77700b = resourceId;
                            if (resourceId == -1) {
                                c14094h.f77701c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            c14094h.f77701c = typedArray.getString(index);
                        } else {
                            c14094h.f77700b = typedArray.getResourceId(index, c14094h.f77700b);
                        }
                        break;
                    case 2:
                        c14094h.f77699a = typedArray.getInt(index, c14094h.f77699a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            c14094h.f77745h = typedArray.getString(index);
                        } else {
                            c14094h.f77745h = C2086c.f9582c[typedArray.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        c14094h.f77758g = typedArray.getInteger(index, c14094h.f77758g);
                        break;
                    case 5:
                        c14094h.f77747j = typedArray.getInt(index, c14094h.f77747j);
                        break;
                    case 6:
                        c14094h.f77750m = typedArray.getFloat(index, c14094h.f77750m);
                        break;
                    case 7:
                        c14094h.f77751n = typedArray.getFloat(index, c14094h.f77751n);
                        break;
                    case 8:
                        float f10 = typedArray.getFloat(index, c14094h.f77749l);
                        c14094h.f77748k = f10;
                        c14094h.f77749l = f10;
                        break;
                    case 9:
                        c14094h.f77754q = typedArray.getInt(index, c14094h.f77754q);
                        break;
                    case 10:
                        c14094h.f77746i = typedArray.getInt(index, c14094h.f77746i);
                        break;
                    case 11:
                        c14094h.f77748k = typedArray.getFloat(index, c14094h.f77748k);
                        break;
                    case 12:
                        c14094h.f77749l = typedArray.getFloat(index, c14094h.f77749l);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + f77757a.get(index));
                        break;
                }
            }
            if (c14094h.f77699a == -1) {
                Log.e("KeyPosition", "no frame position");
            }
        }
    }

    public C14094h() {
        this.f77702d = 2;
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: a */
    public void mo74082a(HashMap<String, AbstractC13810d> map) {
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: b */
    public AbstractC14090d clone() {
        return new C14094h().mo74084c(this);
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: c */
    public AbstractC14090d mo74084c(AbstractC14090d abstractC14090d) {
        super.mo74084c(abstractC14090d);
        C14094h c14094h = (C14094h) abstractC14090d;
        this.f77745h = c14094h.f77745h;
        this.f77746i = c14094h.f77746i;
        this.f77747j = c14094h.f77747j;
        this.f77748k = c14094h.f77748k;
        this.f77749l = Float.NaN;
        this.f77750m = c14094h.f77750m;
        this.f77751n = c14094h.f77751n;
        this.f77752o = c14094h.f77752o;
        this.f77753p = c14094h.f77753p;
        this.f77755r = c14094h.f77755r;
        this.f77756s = c14094h.f77756s;
        return this;
    }

    @Override // p357h1.AbstractC14090d
    /* JADX INFO: renamed from: e */
    public void mo74086e(Context context, AttributeSet attributeSet) {
        a.m74169b(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyPosition));
    }
}
