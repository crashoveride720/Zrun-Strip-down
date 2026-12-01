package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.R$styleable;
import androidx.core.widget.NestedScrollView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.zijun.voicelib.llm.LlmConfig;
import org.xmlpull.v1.XmlPullParser;
import p357h1.C14087a;

/* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.b */
/* JADX INFO: loaded from: classes.dex */
public class C0711b {

    /* JADX INFO: renamed from: G */
    public static final float[][] f3210G = {new float[]{0.5f, LlmConfig.TEMPERATURE_MIN}, new float[]{LlmConfig.TEMPERATURE_MIN, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{LlmConfig.TEMPERATURE_MIN, 0.5f}, new float[]{1.0f, 0.5f}};

    /* JADX INFO: renamed from: H */
    public static final float[][] f3211H = {new float[]{LlmConfig.TEMPERATURE_MIN, -1.0f}, new float[]{LlmConfig.TEMPERATURE_MIN, 1.0f}, new float[]{-1.0f, LlmConfig.TEMPERATURE_MIN}, new float[]{1.0f, LlmConfig.TEMPERATURE_MIN}, new float[]{-1.0f, LlmConfig.TEMPERATURE_MIN}, new float[]{1.0f, LlmConfig.TEMPERATURE_MIN}};

    /* JADX INFO: renamed from: r */
    public float f3235r;

    /* JADX INFO: renamed from: s */
    public float f3236s;

    /* JADX INFO: renamed from: t */
    public final MotionLayout f3237t;

    /* JADX INFO: renamed from: a */
    public int f3218a = 0;

    /* JADX INFO: renamed from: b */
    public int f3219b = 0;

    /* JADX INFO: renamed from: c */
    public int f3220c = 0;

    /* JADX INFO: renamed from: d */
    public int f3221d = -1;

    /* JADX INFO: renamed from: e */
    public int f3222e = -1;

    /* JADX INFO: renamed from: f */
    public int f3223f = -1;

    /* JADX INFO: renamed from: g */
    public float f3224g = 0.5f;

    /* JADX INFO: renamed from: h */
    public float f3225h = 0.5f;

    /* JADX INFO: renamed from: i */
    public float f3226i = 0.5f;

    /* JADX INFO: renamed from: j */
    public float f3227j = 0.5f;

    /* JADX INFO: renamed from: k */
    public int f3228k = -1;

    /* JADX INFO: renamed from: l */
    public boolean f3229l = false;

    /* JADX INFO: renamed from: m */
    public float f3230m = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: n */
    public float f3231n = 1.0f;

    /* JADX INFO: renamed from: o */
    public boolean f3232o = false;

    /* JADX INFO: renamed from: p */
    public float[] f3233p = new float[2];

    /* JADX INFO: renamed from: q */
    public int[] f3234q = new int[2];

    /* JADX INFO: renamed from: u */
    public float f3238u = 4.0f;

    /* JADX INFO: renamed from: v */
    public float f3239v = 1.2f;

    /* JADX INFO: renamed from: w */
    public boolean f3240w = true;

    /* JADX INFO: renamed from: x */
    public float f3241x = 1.0f;

    /* JADX INFO: renamed from: y */
    public int f3242y = 0;

    /* JADX INFO: renamed from: z */
    public float f3243z = 10.0f;

    /* JADX INFO: renamed from: A */
    public float f3212A = 10.0f;

    /* JADX INFO: renamed from: B */
    public float f3213B = 1.0f;

    /* JADX INFO: renamed from: C */
    public float f3214C = Float.NaN;

    /* JADX INFO: renamed from: D */
    public float f3215D = Float.NaN;

    /* JADX INFO: renamed from: E */
    public int f3216E = 0;

    /* JADX INFO: renamed from: F */
    public int f3217F = 0;

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.b$a */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.b$b */
    public class b implements NestedScrollView.InterfaceC0863e {
        public b() {
        }

        @Override // androidx.core.widget.NestedScrollView.InterfaceC0863e
        /* JADX INFO: renamed from: a */
        public void mo3491a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
        }
    }

    public C0711b(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.f3237t = motionLayout;
        m3467c(context, Xml.asAttributeSet(xmlPullParser));
    }

    /* JADX INFO: renamed from: a */
    public float m3465a(float f10, float f11) {
        return (f10 * this.f3230m) + (f11 * this.f3231n);
    }

    /* JADX INFO: renamed from: b */
    public final void m3466b(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index == R$styleable.OnSwipe_touchAnchorId) {
                this.f3221d = typedArray.getResourceId(index, this.f3221d);
            } else if (index == R$styleable.OnSwipe_touchAnchorSide) {
                int i11 = typedArray.getInt(index, this.f3218a);
                this.f3218a = i11;
                float[] fArr = f3210G[i11];
                this.f3225h = fArr[0];
                this.f3224g = fArr[1];
            } else if (index == R$styleable.OnSwipe_dragDirection) {
                int i12 = typedArray.getInt(index, this.f3219b);
                this.f3219b = i12;
                float[][] fArr2 = f3211H;
                if (i12 < fArr2.length) {
                    float[] fArr3 = fArr2[i12];
                    this.f3230m = fArr3[0];
                    this.f3231n = fArr3[1];
                } else {
                    this.f3231n = Float.NaN;
                    this.f3230m = Float.NaN;
                    this.f3229l = true;
                }
            } else if (index == R$styleable.OnSwipe_maxVelocity) {
                this.f3238u = typedArray.getFloat(index, this.f3238u);
            } else if (index == R$styleable.OnSwipe_maxAcceleration) {
                this.f3239v = typedArray.getFloat(index, this.f3239v);
            } else if (index == R$styleable.OnSwipe_moveWhenScrollAtTop) {
                this.f3240w = typedArray.getBoolean(index, this.f3240w);
            } else if (index == R$styleable.OnSwipe_dragScale) {
                this.f3241x = typedArray.getFloat(index, this.f3241x);
            } else if (index == R$styleable.OnSwipe_dragThreshold) {
                this.f3243z = typedArray.getFloat(index, this.f3243z);
            } else if (index == R$styleable.OnSwipe_touchRegionId) {
                this.f3222e = typedArray.getResourceId(index, this.f3222e);
            } else if (index == R$styleable.OnSwipe_onTouchUp) {
                this.f3220c = typedArray.getInt(index, this.f3220c);
            } else if (index == R$styleable.OnSwipe_nestedScrollFlags) {
                this.f3242y = typedArray.getInteger(index, 0);
            } else if (index == R$styleable.OnSwipe_limitBoundsTo) {
                this.f3223f = typedArray.getResourceId(index, 0);
            } else if (index == R$styleable.OnSwipe_rotationCenterId) {
                this.f3228k = typedArray.getResourceId(index, this.f3228k);
            } else if (index == R$styleable.OnSwipe_springDamping) {
                this.f3212A = typedArray.getFloat(index, this.f3212A);
            } else if (index == R$styleable.OnSwipe_springMass) {
                this.f3213B = typedArray.getFloat(index, this.f3213B);
            } else if (index == R$styleable.OnSwipe_springStiffness) {
                this.f3214C = typedArray.getFloat(index, this.f3214C);
            } else if (index == R$styleable.OnSwipe_springStopThreshold) {
                this.f3215D = typedArray.getFloat(index, this.f3215D);
            } else if (index == R$styleable.OnSwipe_springBoundary) {
                this.f3216E = typedArray.getInt(index, this.f3216E);
            } else if (index == R$styleable.OnSwipe_autoCompleteMode) {
                this.f3217F = typedArray.getInt(index, this.f3217F);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3467c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.OnSwipe);
        m3466b(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: d */
    public int m3468d() {
        return this.f3217F;
    }

    /* JADX INFO: renamed from: e */
    public int m3469e() {
        return this.f3242y;
    }

    /* JADX INFO: renamed from: f */
    public RectF m3470f(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i10 = this.f3223f;
        if (i10 == -1 || (viewFindViewById = viewGroup.findViewById(i10)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    /* JADX INFO: renamed from: g */
    public float m3471g() {
        return this.f3239v;
    }

    /* JADX INFO: renamed from: h */
    public float m3472h() {
        return this.f3238u;
    }

    /* JADX INFO: renamed from: i */
    public boolean m3473i() {
        return this.f3240w;
    }

    /* JADX INFO: renamed from: j */
    public float m3474j(float f10, float f11) {
        this.f3237t.m3306L(this.f3221d, this.f3237t.getProgress(), this.f3225h, this.f3224g, this.f3233p);
        float f12 = this.f3230m;
        float[] fArr = this.f3233p;
        if (f12 != LlmConfig.TEMPERATURE_MIN) {
            if (fArr[0] == LlmConfig.TEMPERATURE_MIN) {
                fArr[0] = 1.0E-7f;
            }
            return (f10 * f12) / fArr[0];
        }
        if (fArr[1] == LlmConfig.TEMPERATURE_MIN) {
            fArr[1] = 1.0E-7f;
        }
        return (f11 * this.f3231n) / fArr[1];
    }

    /* JADX INFO: renamed from: k */
    public int m3475k() {
        return this.f3216E;
    }

    /* JADX INFO: renamed from: l */
    public float m3476l() {
        return this.f3212A;
    }

    /* JADX INFO: renamed from: m */
    public float m3477m() {
        return this.f3213B;
    }

    /* JADX INFO: renamed from: n */
    public float m3478n() {
        return this.f3214C;
    }

    /* JADX INFO: renamed from: o */
    public float m3479o() {
        return this.f3215D;
    }

    /* JADX INFO: renamed from: p */
    public RectF m3480p(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i10 = this.f3222e;
        if (i10 == -1 || (viewFindViewById = viewGroup.findViewById(i10)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    /* JADX INFO: renamed from: q */
    public int m3481q() {
        return this.f3222e;
    }

    /* JADX INFO: renamed from: r */
    public boolean m3482r() {
        return this.f3232o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: s */
    public void m3483s(MotionEvent motionEvent, MotionLayout.InterfaceC0705g interfaceC0705g, int i10, C0710a c0710a) {
        char c10;
        int i11;
        char c11;
        float f10;
        char c12;
        if (this.f3229l) {
            m3484t(motionEvent, interfaceC0705g, i10, c0710a);
            return;
        }
        interfaceC0705g.mo3356b(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f3235r = motionEvent.getRawX();
            this.f3236s = motionEvent.getRawY();
            this.f3232o = false;
            return;
        }
        if (action == 1) {
            this.f3232o = false;
            interfaceC0705g.mo3359e(1000);
            float fMo3358d = interfaceC0705g.mo3358d();
            float fMo3357c = interfaceC0705g.mo3357c();
            float progress = this.f3237t.getProgress();
            int i12 = this.f3221d;
            MotionLayout motionLayout = this.f3237t;
            if (i12 != -1) {
                motionLayout.m3306L(i12, progress, this.f3225h, this.f3224g, this.f3233p);
                c10 = 0;
            } else {
                float fMin = Math.min(motionLayout.getWidth(), this.f3237t.getHeight());
                float[] fArr = this.f3233p;
                fArr[1] = this.f3231n * fMin;
                c10 = 0;
                fArr[0] = fMin * this.f3230m;
            }
            float f11 = this.f3230m;
            float[] fArr2 = this.f3233p;
            float fAbs = f11 != LlmConfig.TEMPERATURE_MIN ? fMo3358d / fArr2[c10] : fMo3357c / fArr2[1];
            float f12 = !Float.isNaN(fAbs) ? (fAbs / 3.0f) + progress : progress;
            if (f12 == LlmConfig.TEMPERATURE_MIN || f12 == 1.0f || (i11 = this.f3220c) == 3) {
                if (LlmConfig.TEMPERATURE_MIN >= f12 || 1.0f <= f12) {
                    this.f3237t.setState(MotionLayout.EnumC0709k.FINISHED);
                    return;
                }
                return;
            }
            float f13 = ((double) f12) < 0.5d ? 0.0f : 1.0f;
            if (i11 == 6) {
                if (progress + fAbs < LlmConfig.TEMPERATURE_MIN) {
                    fAbs = Math.abs(fAbs);
                }
                f13 = 1.0f;
            }
            if (this.f3220c == 7) {
                if (progress + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f13 = 0.0f;
            }
            this.f3237t.m3319Y(this.f3220c, f13, fAbs);
            if (LlmConfig.TEMPERATURE_MIN >= progress || 1.0f <= progress) {
                this.f3237t.setState(MotionLayout.EnumC0709k.FINISHED);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.f3236s;
        float rawX = motionEvent.getRawX() - this.f3235r;
        if (Math.abs((this.f3230m * rawX) + (this.f3231n * rawY)) > this.f3243z || this.f3232o) {
            float progress2 = this.f3237t.getProgress();
            if (!this.f3232o) {
                this.f3232o = true;
                this.f3237t.setProgress(progress2);
            }
            int i13 = this.f3221d;
            MotionLayout motionLayout2 = this.f3237t;
            if (i13 != -1) {
                c11 = 1;
                c12 = 0;
                f10 = progress2;
                motionLayout2.m3306L(i13, f10, this.f3225h, this.f3224g, this.f3233p);
            } else {
                c11 = 1;
                f10 = progress2;
                c12 = 0;
                float fMin2 = Math.min(motionLayout2.getWidth(), this.f3237t.getHeight());
                float[] fArr3 = this.f3233p;
                fArr3[1] = this.f3231n * fMin2;
                fArr3[0] = fMin2 * this.f3230m;
            }
            float f14 = this.f3230m;
            float[] fArr4 = this.f3233p;
            if (Math.abs(((f14 * fArr4[c12]) + (this.f3231n * fArr4[c11])) * this.f3241x) < 0.01d) {
                float[] fArr5 = this.f3233p;
                fArr5[c12] = 0.01f;
                fArr5[c11] = 0.01f;
            }
            float f15 = this.f3230m;
            float[] fArr6 = this.f3233p;
            float fMax = Math.max(Math.min(f10 + (f15 != LlmConfig.TEMPERATURE_MIN ? rawX / fArr6[c12] : rawY / fArr6[c11]), 1.0f), LlmConfig.TEMPERATURE_MIN);
            if (this.f3220c == 6) {
                fMax = Math.max(fMax, 0.01f);
            }
            if (this.f3220c == 7) {
                fMax = Math.min(fMax, 0.99f);
            }
            float progress3 = this.f3237t.getProgress();
            if (fMax != progress3) {
                if (progress3 == LlmConfig.TEMPERATURE_MIN || progress3 == 1.0f) {
                    this.f3237t.m3299E(progress3 == LlmConfig.TEMPERATURE_MIN ? c11 : c12);
                }
                this.f3237t.setProgress(fMax);
                interfaceC0705g.mo3359e(1000);
                float fMo3358d2 = interfaceC0705g.mo3358d();
                float fMo3357c2 = interfaceC0705g.mo3357c();
                float f16 = this.f3230m;
                float[] fArr7 = this.f3233p;
                this.f3237t.f3111y = f16 != LlmConfig.TEMPERATURE_MIN ? fMo3358d2 / fArr7[c12] : fMo3357c2 / fArr7[c11];
            } else {
                this.f3237t.f3111y = LlmConfig.TEMPERATURE_MIN;
            }
            this.f3235r = motionEvent.getRawX();
            this.f3236s = motionEvent.getRawY();
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0276  */
    /* JADX WARN: Code duplicated, block: B:60:0x0290  */
    /* JADX WARN: Code duplicated, block: B:63:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x02bb  */
    /* JADX INFO: renamed from: t */
    public void m3484t(MotionEvent motionEvent, MotionLayout.InterfaceC0705g interfaceC0705g, int i10, C0710a c0710a) {
        float left;
        float f10;
        int top;
        int bottom;
        int i11;
        float degrees;
        float f11;
        int i12;
        float f12;
        interfaceC0705g.mo3356b(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f3235r = motionEvent.getRawX();
            this.f3236s = motionEvent.getRawY();
            this.f3232o = false;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            motionEvent.getRawY();
            motionEvent.getRawX();
            float width = this.f3237t.getWidth() / 2.0f;
            float height = this.f3237t.getHeight() / 2.0f;
            int i13 = this.f3228k;
            if (i13 != -1) {
                View viewFindViewById = this.f3237t.findViewById(i13);
                this.f3237t.getLocationOnScreen(this.f3234q);
                float left2 = this.f3234q[0] + ((viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f);
                height = ((viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f) + this.f3234q[1];
                width = left2;
            } else {
                int i14 = this.f3221d;
                if (i14 != -1) {
                    View viewFindViewById2 = this.f3237t.findViewById(this.f3237t.m3307M(i14).m74248h());
                    if (viewFindViewById2 == null) {
                        Log.e("TouchResponse", "could not find view to animate to");
                    } else {
                        this.f3237t.getLocationOnScreen(this.f3234q);
                        width = this.f3234q[0] + ((viewFindViewById2.getLeft() + viewFindViewById2.getRight()) / 2.0f);
                        height = this.f3234q[1] + ((viewFindViewById2.getTop() + viewFindViewById2.getBottom()) / 2.0f);
                    }
                }
            }
            float rawX = motionEvent.getRawX() - width;
            float rawY = motionEvent.getRawY() - height;
            double dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
            float fAtan2 = (float) (((dAtan2 - Math.atan2(this.f3236s - height, this.f3235r - width)) * 180.0d) / 3.141592653589793d);
            if (fAtan2 > 330.0f) {
                fAtan2 -= 360.0f;
            } else if (fAtan2 < -330.0f) {
                fAtan2 += 360.0f;
            }
            if (Math.abs(fAtan2) > 0.01d || this.f3232o) {
                float progress = this.f3237t.getProgress();
                if (!this.f3232o) {
                    this.f3232o = true;
                    this.f3237t.setProgress(progress);
                }
                int i15 = this.f3221d;
                if (i15 != -1) {
                    f12 = progress;
                    this.f3237t.m3306L(i15, f12, this.f3225h, this.f3224g, this.f3233p);
                    float[] fArr = this.f3233p;
                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                } else {
                    f12 = progress;
                    this.f3233p[1] = 360.0f;
                }
                float fMax = Math.max(Math.min(f12 + ((fAtan2 * this.f3241x) / this.f3233p[1]), 1.0f), LlmConfig.TEMPERATURE_MIN);
                float progress2 = this.f3237t.getProgress();
                if (fMax != progress2) {
                    if (progress2 == LlmConfig.TEMPERATURE_MIN || progress2 == 1.0f) {
                        this.f3237t.m3299E(progress2 == LlmConfig.TEMPERATURE_MIN);
                    }
                    this.f3237t.setProgress(fMax);
                    interfaceC0705g.mo3359e(1000);
                    float fMo3358d = interfaceC0705g.mo3358d();
                    double dMo3357c = interfaceC0705g.mo3357c();
                    double d10 = fMo3358d;
                    this.f3237t.f3111y = (float) Math.toDegrees((float) ((Math.hypot(dMo3357c, d10) * Math.sin(Math.atan2(dMo3357c, d10) - dAtan2)) / Math.hypot(rawX, rawY)));
                } else {
                    this.f3237t.f3111y = LlmConfig.TEMPERATURE_MIN;
                }
                this.f3235r = motionEvent.getRawX();
                this.f3236s = motionEvent.getRawY();
                return;
            }
            return;
        }
        this.f3232o = false;
        interfaceC0705g.mo3359e(16);
        float fMo3358d2 = interfaceC0705g.mo3358d();
        float fMo3357c = interfaceC0705g.mo3357c();
        float progress3 = this.f3237t.getProgress();
        float width2 = this.f3237t.getWidth() / 2.0f;
        float height2 = this.f3237t.getHeight() / 2.0f;
        int i16 = this.f3228k;
        if (i16 == -1) {
            int i17 = this.f3221d;
            if (i17 != -1) {
                View viewFindViewById3 = this.f3237t.findViewById(this.f3237t.m3307M(i17).m74248h());
                this.f3237t.getLocationOnScreen(this.f3234q);
                left = this.f3234q[0] + ((viewFindViewById3.getLeft() + viewFindViewById3.getRight()) / 2.0f);
                f10 = this.f3234q[1];
                top = viewFindViewById3.getTop();
                bottom = viewFindViewById3.getBottom();
            }
            float rawX2 = motionEvent.getRawX() - width2;
            float rawY2 = motionEvent.getRawY() - height2;
            double degrees2 = Math.toDegrees(Math.atan2(rawY2, rawX2));
            i11 = this.f3221d;
            if (i11 != -1) {
                this.f3237t.m3306L(i11, progress3, this.f3225h, this.f3224g, this.f3233p);
                float[] fArr2 = this.f3233p;
                fArr2[1] = (float) Math.toDegrees(fArr2[1]);
            } else {
                this.f3233p[1] = 360.0f;
            }
            degrees = ((float) (Math.toDegrees(Math.atan2(fMo3357c + rawY2, fMo3358d2 + rawX2)) - degrees2)) * 62.5f;
            if (Float.isNaN(degrees)) {
                f11 = progress3;
            } else {
                f11 = (((degrees * 3.0f) * this.f3241x) / this.f3233p[1]) + progress3;
            }
            if (f11 != LlmConfig.TEMPERATURE_MIN || f11 == 1.0f || (i12 = this.f3220c) == 3) {
                if (LlmConfig.TEMPERATURE_MIN < f11 || 1.0f <= f11) {
                    this.f3237t.setState(MotionLayout.EnumC0709k.FINISHED);
                }
                return;
            }
            float fAbs = (degrees * this.f3241x) / this.f3233p[1];
            float f13 = ((double) f11) < 0.5d ? LlmConfig.TEMPERATURE_MIN : 1.0f;
            if (i12 == 6) {
                if (progress3 + fAbs < LlmConfig.TEMPERATURE_MIN) {
                    fAbs = Math.abs(fAbs);
                }
                f13 = 1.0f;
            }
            if (this.f3220c == 7) {
                if (progress3 + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f13 = LlmConfig.TEMPERATURE_MIN;
            }
            this.f3237t.m3319Y(this.f3220c, f13, fAbs * 3.0f);
            if (LlmConfig.TEMPERATURE_MIN >= progress3 || 1.0f <= progress3) {
                this.f3237t.setState(MotionLayout.EnumC0709k.FINISHED);
                return;
            }
            return;
        }
        View viewFindViewById4 = this.f3237t.findViewById(i16);
        this.f3237t.getLocationOnScreen(this.f3234q);
        left = this.f3234q[0] + ((viewFindViewById4.getLeft() + viewFindViewById4.getRight()) / 2.0f);
        f10 = this.f3234q[1];
        top = viewFindViewById4.getTop();
        bottom = viewFindViewById4.getBottom();
        float f14 = left;
        height2 = ((top + bottom) / 2.0f) + f10;
        width2 = f14;
        float rawX3 = motionEvent.getRawX() - width2;
        float rawY3 = motionEvent.getRawY() - height2;
        double degrees3 = Math.toDegrees(Math.atan2(rawY3, rawX3));
        i11 = this.f3221d;
        if (i11 != -1) {
            this.f3237t.m3306L(i11, progress3, this.f3225h, this.f3224g, this.f3233p);
            float[] fArr3 = this.f3233p;
            fArr3[1] = (float) Math.toDegrees(fArr3[1]);
        } else {
            this.f3233p[1] = 360.0f;
        }
        degrees = ((float) (Math.toDegrees(Math.atan2(fMo3357c + rawY3, fMo3358d2 + rawX3)) - degrees3)) * 62.5f;
        if (Float.isNaN(degrees)) {
            f11 = (((degrees * 3.0f) * this.f3241x) / this.f3233p[1]) + progress3;
        } else {
            f11 = progress3;
        }
        if (f11 != LlmConfig.TEMPERATURE_MIN) {
        }
        if (LlmConfig.TEMPERATURE_MIN < f11) {
        }
        this.f3237t.setState(MotionLayout.EnumC0709k.FINISHED);
    }

    public String toString() {
        if (Float.isNaN(this.f3230m)) {
            return MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION;
        }
        return this.f3230m + " , " + this.f3231n;
    }

    /* JADX INFO: renamed from: u */
    public void m3485u(float f10, float f11) {
        float progress = this.f3237t.getProgress();
        if (!this.f3232o) {
            this.f3232o = true;
            this.f3237t.setProgress(progress);
        }
        this.f3237t.m3306L(this.f3221d, progress, this.f3225h, this.f3224g, this.f3233p);
        float f12 = this.f3230m;
        float[] fArr = this.f3233p;
        if (Math.abs((f12 * fArr[0]) + (this.f3231n * fArr[1])) < 0.01d) {
            float[] fArr2 = this.f3233p;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f13 = this.f3230m;
        float fMax = Math.max(Math.min(progress + (f13 != LlmConfig.TEMPERATURE_MIN ? (f10 * f13) / this.f3233p[0] : (f11 * this.f3231n) / this.f3233p[1]), 1.0f), LlmConfig.TEMPERATURE_MIN);
        if (fMax != this.f3237t.getProgress()) {
            this.f3237t.setProgress(fMax);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m3486v(float f10, float f11) {
        int i10;
        this.f3232o = false;
        float progress = this.f3237t.getProgress();
        this.f3237t.m3306L(this.f3221d, progress, this.f3225h, this.f3224g, this.f3233p);
        float f12 = this.f3230m;
        float[] fArr = this.f3233p;
        float f13 = fArr[0];
        float f14 = this.f3231n;
        float f15 = fArr[1];
        float f16 = LlmConfig.TEMPERATURE_MIN;
        float f17 = f12 != LlmConfig.TEMPERATURE_MIN ? (f10 * f12) / f13 : (f11 * f14) / f15;
        if (!Float.isNaN(f17)) {
            progress += f17 / 3.0f;
        }
        if (progress == LlmConfig.TEMPERATURE_MIN || progress == 1.0f || (i10 = this.f3220c) == 3) {
            return;
        }
        MotionLayout motionLayout = this.f3237t;
        if (progress >= 0.5d) {
            f16 = 1.0f;
        }
        motionLayout.m3319Y(i10, f16, f17);
    }

    /* JADX INFO: renamed from: w */
    public void m3487w(float f10, float f11) {
        this.f3235r = f10;
        this.f3236s = f11;
    }

    /* JADX INFO: renamed from: x */
    public void m3488x(boolean z10) {
        if (z10) {
            float[][] fArr = f3211H;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = f3210G;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = f3211H;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = f3210G;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = f3210G[this.f3218a];
        this.f3225h = fArr5[0];
        this.f3224g = fArr5[1];
        int i10 = this.f3219b;
        float[][] fArr6 = f3211H;
        if (i10 >= fArr6.length) {
            return;
        }
        float[] fArr7 = fArr6[i10];
        this.f3230m = fArr7[0];
        this.f3231n = fArr7[1];
    }

    /* JADX INFO: renamed from: y */
    public void m3489y(float f10, float f11) {
        this.f3235r = f10;
        this.f3236s = f11;
        this.f3232o = false;
    }

    /* JADX INFO: renamed from: z */
    public void m3490z() {
        View viewFindViewById;
        int i10 = this.f3221d;
        if (i10 != -1) {
            viewFindViewById = this.f3237t.findViewById(i10);
            if (viewFindViewById == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + C14087a.m74076c(this.f3237t.getContext(), this.f3221d));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new a());
            nestedScrollView.setOnScrollChangeListener(new b());
        }
    }
}
