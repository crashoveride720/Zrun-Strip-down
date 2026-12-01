package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.AbstractC0722b;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.C0723c;
import androidx.constraintlayout.widget.C0724d;
import androidx.constraintlayout.widget.C0725e;
import androidx.constraintlayout.widget.C0729i;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
import androidx.core.view.InterfaceC0783h0;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p039c1.C2087d;
import p294e1.C13241a;
import p294e1.C13245e;
import p294e1.C13246f;
import p294e1.C13247g;
import p294e1.C13248h;
import p294e1.C13250j;
import p294e1.C13252l;
import p294e1.C13253m;
import p294e1.InterfaceC13249i;
import p342g1.C13808b;
import p342g1.C13811e;
import p357h1.AbstractInterpolatorC14101o;
import p357h1.C14087a;
import p357h1.C14088b;
import p357h1.C14099m;
import p357h1.C14100n;

/* JADX INFO: loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements InterfaceC0783h0 {

    /* JADX INFO: renamed from: Z0 */
    public static boolean f3035Z0;

    /* JADX INFO: renamed from: A */
    public int f3036A;

    /* JADX INFO: renamed from: A0 */
    public int f3037A0;

    /* JADX INFO: renamed from: B */
    public int f3038B;

    /* JADX INFO: renamed from: B0 */
    public int f3039B0;

    /* JADX INFO: renamed from: C */
    public int f3040C;

    /* JADX INFO: renamed from: C0 */
    public int f3041C0;

    /* JADX INFO: renamed from: D */
    public int f3042D;

    /* JADX INFO: renamed from: D0 */
    public float f3043D0;

    /* JADX INFO: renamed from: E */
    public boolean f3044E;

    /* JADX INFO: renamed from: E0 */
    public C2087d f3045E0;

    /* JADX INFO: renamed from: F */
    public HashMap<View, C14099m> f3046F;

    /* JADX INFO: renamed from: F0 */
    public boolean f3047F0;

    /* JADX INFO: renamed from: G */
    public long f3048G;

    /* JADX INFO: renamed from: G0 */
    public C0707i f3049G0;

    /* JADX INFO: renamed from: H */
    public float f3050H;

    /* JADX INFO: renamed from: H0 */
    public Runnable f3051H0;

    /* JADX INFO: renamed from: I */
    public float f3052I;

    /* JADX INFO: renamed from: I0 */
    public int[] f3053I0;

    /* JADX INFO: renamed from: J */
    public float f3054J;

    /* JADX INFO: renamed from: J0 */
    public int f3055J0;

    /* JADX INFO: renamed from: K */
    public long f3056K;

    /* JADX INFO: renamed from: K0 */
    public boolean f3057K0;

    /* JADX INFO: renamed from: L */
    public float f3058L;

    /* JADX INFO: renamed from: L0 */
    public int f3059L0;

    /* JADX INFO: renamed from: M */
    public boolean f3060M;

    /* JADX INFO: renamed from: M0 */
    public HashMap<View, C13811e> f3061M0;

    /* JADX INFO: renamed from: N */
    public boolean f3062N;

    /* JADX INFO: renamed from: N0 */
    public int f3063N0;

    /* JADX INFO: renamed from: O */
    public boolean f3064O;

    /* JADX INFO: renamed from: O0 */
    public int f3065O0;

    /* JADX INFO: renamed from: P */
    public InterfaceC0708j f3066P;

    /* JADX INFO: renamed from: P0 */
    public int f3067P0;

    /* JADX INFO: renamed from: Q */
    public float f3068Q;

    /* JADX INFO: renamed from: Q0 */
    public Rect f3069Q0;

    /* JADX INFO: renamed from: R */
    public float f3070R;

    /* JADX INFO: renamed from: R0 */
    public boolean f3071R0;

    /* JADX INFO: renamed from: S */
    public int f3072S;

    /* JADX INFO: renamed from: S0 */
    public EnumC0709k f3073S0;

    /* JADX INFO: renamed from: T */
    public C0703e f3074T;

    /* JADX INFO: renamed from: T0 */
    public C0704f f3075T0;

    /* JADX INFO: renamed from: U */
    public boolean f3076U;

    /* JADX INFO: renamed from: U0 */
    public boolean f3077U0;

    /* JADX INFO: renamed from: V */
    public C13808b f3078V;

    /* JADX INFO: renamed from: V0 */
    public RectF f3079V0;

    /* JADX INFO: renamed from: W */
    public C0702d f3080W;

    /* JADX INFO: renamed from: W0 */
    public View f3081W0;

    /* JADX INFO: renamed from: X0 */
    public Matrix f3082X0;

    /* JADX INFO: renamed from: Y0 */
    public ArrayList<Integer> f3083Y0;

    /* JADX INFO: renamed from: a0 */
    public C14088b f3084a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f3085b0;

    /* JADX INFO: renamed from: c0 */
    public int f3086c0;

    /* JADX INFO: renamed from: d0 */
    public int f3087d0;

    /* JADX INFO: renamed from: e0 */
    public int f3088e0;

    /* JADX INFO: renamed from: f0 */
    public int f3089f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f3090g0;

    /* JADX INFO: renamed from: h0 */
    public float f3091h0;

    /* JADX INFO: renamed from: i0 */
    public float f3092i0;

    /* JADX INFO: renamed from: j0 */
    public long f3093j0;

    /* JADX INFO: renamed from: k0 */
    public float f3094k0;

    /* JADX INFO: renamed from: l0 */
    public boolean f3095l0;

    /* JADX INFO: renamed from: m0 */
    public ArrayList<C14100n> f3096m0;

    /* JADX INFO: renamed from: n0 */
    public ArrayList<C14100n> f3097n0;

    /* JADX INFO: renamed from: o0 */
    public ArrayList<C14100n> f3098o0;

    /* JADX INFO: renamed from: p0 */
    public CopyOnWriteArrayList<InterfaceC0708j> f3099p0;

    /* JADX INFO: renamed from: q0 */
    public int f3100q0;

    /* JADX INFO: renamed from: r0 */
    public long f3101r0;

    /* JADX INFO: renamed from: s0 */
    public float f3102s0;

    /* JADX INFO: renamed from: t0 */
    public int f3103t0;

    /* JADX INFO: renamed from: u0 */
    public float f3104u0;

    /* JADX INFO: renamed from: v */
    public C0710a f3105v;

    /* JADX INFO: renamed from: v0 */
    public boolean f3106v0;

    /* JADX INFO: renamed from: w */
    public Interpolator f3107w;

    /* JADX INFO: renamed from: w0 */
    public boolean f3108w0;

    /* JADX INFO: renamed from: x */
    public Interpolator f3109x;

    /* JADX INFO: renamed from: x0 */
    public int f3110x0;

    /* JADX INFO: renamed from: y */
    public float f3111y;

    /* JADX INFO: renamed from: y0 */
    public int f3112y0;

    /* JADX INFO: renamed from: z */
    public int f3113z;

    /* JADX INFO: renamed from: z0 */
    public int f3114z0;

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$a */
    public class RunnableC0699a implements Runnable {
        public RunnableC0699a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.f3049G0.m3361a();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$b */
    public class RunnableC0700b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f3116a;

        public RunnableC0700b(View view) {
            this.f3116a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3116a.setNestedScrollingEnabled(true);
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$c */
    public class RunnableC0701c implements Runnable {
        public RunnableC0701c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.f3049G0.m3361a();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$d */
    public class C0702d extends AbstractInterpolatorC14101o {

        /* JADX INFO: renamed from: a */
        public float f3119a = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: b */
        public float f3120b = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: c */
        public float f3121c;

        public C0702d() {
        }

        @Override // p357h1.AbstractInterpolatorC14101o
        /* JADX INFO: renamed from: a */
        public float mo3331a() {
            return MotionLayout.this.f3111y;
        }

        /* JADX INFO: renamed from: b */
        public void m3332b(float f10, float f11, float f12) {
            this.f3119a = f10;
            this.f3120b = f11;
            this.f3121c = f12;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11;
            float f12;
            float f13 = this.f3119a;
            float f14 = this.f3121c;
            if (f13 > LlmConfig.TEMPERATURE_MIN) {
                if (f13 / f14 < f10) {
                    f10 = f13 / f14;
                }
                MotionLayout.this.f3111y = f13 - (f14 * f10);
                f11 = (f13 * f10) - (((f14 * f10) * f10) / 2.0f);
                f12 = this.f3120b;
            } else {
                if ((-f13) / f14 < f10) {
                    f10 = (-f13) / f14;
                }
                MotionLayout.this.f3111y = (f14 * f10) + f13;
                f11 = (f13 * f10) + (((f14 * f10) * f10) / 2.0f);
                f12 = this.f3120b;
            }
            return f11 + f12;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$e */
    public class C0703e {

        /* JADX INFO: renamed from: a */
        public float[] f3123a;

        /* JADX INFO: renamed from: b */
        public int[] f3124b;

        /* JADX INFO: renamed from: c */
        public float[] f3125c;

        /* JADX INFO: renamed from: d */
        public Path f3126d;

        /* JADX INFO: renamed from: e */
        public Paint f3127e;

        /* JADX INFO: renamed from: f */
        public Paint f3128f;

        /* JADX INFO: renamed from: g */
        public Paint f3129g;

        /* JADX INFO: renamed from: h */
        public Paint f3130h;

        /* JADX INFO: renamed from: i */
        public Paint f3131i;

        /* JADX INFO: renamed from: j */
        public float[] f3132j;

        /* JADX INFO: renamed from: p */
        public DashPathEffect f3138p;

        /* JADX INFO: renamed from: q */
        public int f3139q;

        /* JADX INFO: renamed from: t */
        public int f3142t;

        /* JADX INFO: renamed from: k */
        public final int f3133k = -21965;

        /* JADX INFO: renamed from: l */
        public final int f3134l = -2067046;

        /* JADX INFO: renamed from: m */
        public final int f3135m = -13391360;

        /* JADX INFO: renamed from: n */
        public final int f3136n = 1996488704;

        /* JADX INFO: renamed from: o */
        public final int f3137o = 10;

        /* JADX INFO: renamed from: r */
        public Rect f3140r = new Rect();

        /* JADX INFO: renamed from: s */
        public boolean f3141s = false;

        public C0703e() {
            this.f3142t = 1;
            Paint paint = new Paint();
            this.f3127e = paint;
            paint.setAntiAlias(true);
            this.f3127e.setColor(-21965);
            this.f3127e.setStrokeWidth(2.0f);
            Paint paint2 = this.f3127e;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f3128f = paint3;
            paint3.setAntiAlias(true);
            this.f3128f.setColor(-2067046);
            this.f3128f.setStrokeWidth(2.0f);
            this.f3128f.setStyle(style);
            Paint paint4 = new Paint();
            this.f3129g = paint4;
            paint4.setAntiAlias(true);
            this.f3129g.setColor(-13391360);
            this.f3129g.setStrokeWidth(2.0f);
            this.f3129g.setStyle(style);
            Paint paint5 = new Paint();
            this.f3130h = paint5;
            paint5.setAntiAlias(true);
            this.f3130h.setColor(-13391360);
            this.f3130h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f3132j = new float[8];
            Paint paint6 = new Paint();
            this.f3131i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, LlmConfig.TEMPERATURE_MIN);
            this.f3138p = dashPathEffect;
            this.f3129g.setPathEffect(dashPathEffect);
            this.f3125c = new float[100];
            this.f3124b = new int[50];
            if (this.f3141s) {
                this.f3127e.setStrokeWidth(8.0f);
                this.f3131i.setStrokeWidth(8.0f);
                this.f3128f.setStrokeWidth(8.0f);
                this.f3142t = 4;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m3333a(Canvas canvas, HashMap<View, C14099m> map, int i10, int i11) {
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i11 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.f3038B) + SystemInfoUtil.COLON + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.f3130h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.f3127e);
            }
            for (C14099m c14099m : map.values()) {
                int iM74253m = c14099m.m74253m();
                if (i11 > 0 && iM74253m == 0) {
                    iM74253m = 1;
                }
                if (iM74253m != 0) {
                    this.f3139q = c14099m.m74243c(this.f3125c, this.f3124b);
                    if (iM74253m >= 1) {
                        int i12 = i10 / 16;
                        float[] fArr = this.f3123a;
                        if (fArr == null || fArr.length != i12 * 2) {
                            this.f3123a = new float[i12 * 2];
                            this.f3126d = new Path();
                        }
                        int i13 = this.f3142t;
                        canvas.translate(i13, i13);
                        this.f3127e.setColor(1996488704);
                        this.f3131i.setColor(1996488704);
                        this.f3128f.setColor(1996488704);
                        this.f3129g.setColor(1996488704);
                        c14099m.m74244d(this.f3123a, i12);
                        m3334b(canvas, iM74253m, this.f3139q, c14099m);
                        this.f3127e.setColor(-21965);
                        this.f3128f.setColor(-2067046);
                        this.f3131i.setColor(-2067046);
                        this.f3129g.setColor(-13391360);
                        int i14 = this.f3142t;
                        canvas.translate(-i14, -i14);
                        m3334b(canvas, iM74253m, this.f3139q, c14099m);
                        if (iM74253m == 5) {
                            m3342j(canvas, c14099m);
                        }
                    }
                }
            }
            canvas.restore();
        }

        /* JADX INFO: renamed from: b */
        public void m3334b(Canvas canvas, int i10, int i11, C14099m c14099m) {
            if (i10 == 4) {
                m3336d(canvas);
            }
            if (i10 == 2) {
                m3339g(canvas);
            }
            if (i10 == 3) {
                m3337e(canvas);
            }
            m3335c(canvas);
            m3343k(canvas, i10, i11, c14099m);
        }

        /* JADX INFO: renamed from: c */
        public final void m3335c(Canvas canvas) {
            canvas.drawLines(this.f3123a, this.f3127e);
        }

        /* JADX INFO: renamed from: d */
        public final void m3336d(Canvas canvas) {
            boolean z10 = false;
            boolean z11 = false;
            for (int i10 = 0; i10 < this.f3139q; i10++) {
                int i11 = this.f3124b[i10];
                if (i11 == 1) {
                    z10 = true;
                }
                if (i11 == 0) {
                    z11 = true;
                }
            }
            if (z10) {
                m3339g(canvas);
            }
            if (z11) {
                m3337e(canvas);
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m3337e(Canvas canvas) {
            float[] fArr = this.f3123a;
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[fArr.length - 2];
            float f13 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f10, f12), Math.max(f11, f13), Math.max(f10, f12), Math.max(f11, f13), this.f3129g);
            canvas.drawLine(Math.min(f10, f12), Math.min(f11, f13), Math.min(f10, f12), Math.max(f11, f13), this.f3129g);
        }

        /* JADX INFO: renamed from: f */
        public final void m3338f(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f3123a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fMin = Math.min(f12, f14);
            float fMax = Math.max(f13, f15);
            float fMin2 = f10 - Math.min(f12, f14);
            float fMax2 = Math.max(f13, f15) - f11;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f14 - f12))) + 0.5d)) / 100.0f);
            m3344l(str, this.f3130h);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.f3140r.width() / 2)) + fMin, f11 - 20.0f, this.f3130h);
            canvas.drawLine(f10, f11, Math.min(f12, f14), f11, this.f3129g);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f15 - f13))) + 0.5d)) / 100.0f);
            m3344l(str2, this.f3130h);
            canvas.drawText(str2, f10 + 5.0f, fMax - ((fMax2 / 2.0f) - (this.f3140r.height() / 2)), this.f3130h);
            canvas.drawLine(f10, f11, f10, Math.max(f13, f15), this.f3129g);
        }

        /* JADX INFO: renamed from: g */
        public final void m3339g(Canvas canvas) {
            float[] fArr = this.f3123a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f3129g);
        }

        /* JADX INFO: renamed from: h */
        public final void m3340h(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f3123a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f12 - f14, f13 - f15);
            float f16 = f14 - f12;
            float f17 = f15 - f13;
            float f18 = (((f10 - f12) * f16) + ((f11 - f13) * f17)) / (fHypot * fHypot);
            float f19 = f12 + (f16 * f18);
            float f20 = f13 + (f18 * f17);
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f19, f20);
            float fHypot2 = (float) Math.hypot(f19 - f10, f20 - f11);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            m3344l(str, this.f3130h);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f3140r.width() / 2), -20.0f, this.f3130h);
            canvas.drawLine(f10, f11, f19, f20, this.f3129g);
        }

        /* JADX INFO: renamed from: i */
        public final void m3341i(Canvas canvas, float f10, float f11, int i10, int i11) {
            String str = "" + (((int) (((double) (((f10 - (i10 / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i10))) + 0.5d)) / 100.0f);
            m3344l(str, this.f3130h);
            canvas.drawText(str, ((f10 / 2.0f) - (this.f3140r.width() / 2)) + LlmConfig.TEMPERATURE_MIN, f11 - 20.0f, this.f3130h);
            canvas.drawLine(f10, f11, Math.min(LlmConfig.TEMPERATURE_MIN, 1.0f), f11, this.f3129g);
            String str2 = "" + (((int) (((double) (((f11 - (i11 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i11))) + 0.5d)) / 100.0f);
            m3344l(str2, this.f3130h);
            canvas.drawText(str2, 5.0f + f10, LlmConfig.TEMPERATURE_MIN - ((f11 / 2.0f) - (this.f3140r.height() / 2)), this.f3130h);
            canvas.drawLine(f10, f11, f10, Math.max(LlmConfig.TEMPERATURE_MIN, 1.0f), this.f3129g);
        }

        /* JADX INFO: renamed from: j */
        public final void m3342j(Canvas canvas, C14099m c14099m) {
            this.f3126d.reset();
            for (int i10 = 0; i10 <= 50; i10++) {
                c14099m.m74245e(i10 / 50, this.f3132j, 0);
                Path path = this.f3126d;
                float[] fArr = this.f3132j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f3126d;
                float[] fArr2 = this.f3132j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f3126d;
                float[] fArr3 = this.f3132j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f3126d;
                float[] fArr4 = this.f3132j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f3126d.close();
            }
            this.f3127e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f3126d, this.f3127e);
            canvas.translate(-2.0f, -2.0f);
            this.f3127e.setColor(-65536);
            canvas.drawPath(this.f3126d, this.f3127e);
        }

        /* JADX INFO: renamed from: k */
        public final void m3343k(Canvas canvas, int i10, int i11, C14099m c14099m) {
            int width;
            int height;
            View view = c14099m.f77843b;
            if (view != null) {
                width = view.getWidth();
                height = c14099m.f77843b.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i12 = 1; i12 < i11 - 1; i12++) {
                if (i10 != 4 || this.f3124b[i12 - 1] != 0) {
                    float[] fArr = this.f3125c;
                    int i13 = i12 * 2;
                    float f10 = fArr[i13];
                    float f11 = fArr[i13 + 1];
                    this.f3126d.reset();
                    this.f3126d.moveTo(f10, f11 + 10.0f);
                    this.f3126d.lineTo(f10 + 10.0f, f11);
                    this.f3126d.lineTo(f10, f11 - 10.0f);
                    this.f3126d.lineTo(f10 - 10.0f, f11);
                    this.f3126d.close();
                    int i14 = i12 - 1;
                    c14099m.m74256q(i14);
                    if (i10 == 4) {
                        int i15 = this.f3124b[i14];
                        if (i15 == 1) {
                            m3340h(canvas, f10 - LlmConfig.TEMPERATURE_MIN, f11 - LlmConfig.TEMPERATURE_MIN);
                        } else if (i15 == 0) {
                            m3338f(canvas, f10 - LlmConfig.TEMPERATURE_MIN, f11 - LlmConfig.TEMPERATURE_MIN);
                        } else if (i15 == 2) {
                            m3341i(canvas, f10 - LlmConfig.TEMPERATURE_MIN, f11 - LlmConfig.TEMPERATURE_MIN, width, height);
                        }
                        canvas.drawPath(this.f3126d, this.f3131i);
                    }
                    if (i10 == 2) {
                        m3340h(canvas, f10 - LlmConfig.TEMPERATURE_MIN, f11 - LlmConfig.TEMPERATURE_MIN);
                    }
                    if (i10 == 3) {
                        m3338f(canvas, f10 - LlmConfig.TEMPERATURE_MIN, f11 - LlmConfig.TEMPERATURE_MIN);
                    }
                    if (i10 == 6) {
                        m3341i(canvas, f10 - LlmConfig.TEMPERATURE_MIN, f11 - LlmConfig.TEMPERATURE_MIN, width, height);
                    }
                    canvas.drawPath(this.f3126d, this.f3131i);
                }
            }
            float[] fArr2 = this.f3123a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f3128f);
                float[] fArr3 = this.f3123a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f3128f);
            }
        }

        /* JADX INFO: renamed from: l */
        public void m3344l(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f3140r);
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$f */
    public class C0704f {

        /* JADX INFO: renamed from: a */
        public C13246f f3144a = new C13246f();

        /* JADX INFO: renamed from: b */
        public C13246f f3145b = new C13246f();

        /* JADX INFO: renamed from: c */
        public C0724d f3146c = null;

        /* JADX INFO: renamed from: d */
        public C0724d f3147d = null;

        /* JADX INFO: renamed from: e */
        public int f3148e;

        /* JADX INFO: renamed from: f */
        public int f3149f;

        public C0704f() {
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:26:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:27:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:29:0x0101  */
        /* JADX WARN: Code duplicated, block: B:40:0x012f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:42:0x012f A[SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:29:0x0101, please report this as an issue */
        /* JADX INFO: renamed from: a */
        public void m3345a() {
            String str;
            C13245e c13245eM3348d;
            MotionLayout motionLayout;
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.f3046F.clear();
            SparseArray sparseArray = new SparseArray();
            int[] iArr = new int[childCount];
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = MotionLayout.this.getChildAt(i10);
                C14099m c14099m = new C14099m(childAt);
                int id2 = childAt.getId();
                iArr[i10] = id2;
                sparseArray.put(id2, c14099m);
                MotionLayout.this.f3046F.put(childAt, c14099m);
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt2 = MotionLayout.this.getChildAt(i11);
                C14099m c14099m2 = MotionLayout.this.f3046F.get(childAt2);
                if (c14099m2 != null) {
                    if (this.f3146c != null) {
                        C13245e c13245eM3348d2 = m3348d(this.f3144a, childAt2);
                        MotionLayout motionLayout2 = MotionLayout.this;
                        if (c13245eM3348d2 != null) {
                            c14099m2.m74236C(motionLayout2.m3318X(c13245eM3348d2), this.f3146c, MotionLayout.this.getWidth(), MotionLayout.this.getHeight());
                        } else if (motionLayout2.f3072S != 0) {
                            Log.e("MotionLayout", C14087a.m74075b() + "no widget for  " + C14087a.m74077d(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    } else {
                        if (MotionLayout.this.f3057K0) {
                            C13811e c13811e = MotionLayout.this.f3061M0.get(childAt2);
                            MotionLayout motionLayout3 = MotionLayout.this;
                            str = "MotionLayout";
                            c14099m2.m74237D(c13811e, childAt2, motionLayout3.f3059L0, motionLayout3.f3063N0, MotionLayout.this.f3065O0);
                        }
                        if (this.f3147d != null) {
                            c13245eM3348d = m3348d(this.f3145b, childAt2);
                            motionLayout = MotionLayout.this;
                            if (c13245eM3348d != null) {
                                c14099m2.m74265z(motionLayout.m3318X(c13245eM3348d), this.f3147d, MotionLayout.this.getWidth(), MotionLayout.this.getHeight());
                            } else if (motionLayout.f3072S != 0) {
                                Log.e(str, C14087a.m74075b() + "no widget for  " + C14087a.m74077d(childAt2) + " (" + childAt2.getClass().getName() + ")");
                            }
                        }
                    }
                    str = "MotionLayout";
                    if (this.f3147d != null) {
                        c13245eM3348d = m3348d(this.f3145b, childAt2);
                        motionLayout = MotionLayout.this;
                        if (c13245eM3348d != null) {
                            c14099m2.m74265z(motionLayout.m3318X(c13245eM3348d), this.f3147d, MotionLayout.this.getWidth(), MotionLayout.this.getHeight());
                        } else if (motionLayout.f3072S != 0) {
                            Log.e(str, C14087a.m74075b() + "no widget for  " + C14087a.m74077d(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                }
            }
            for (int i12 = 0; i12 < childCount; i12++) {
                C14099m c14099m3 = (C14099m) sparseArray.get(iArr[i12]);
                int iM74248h = c14099m3.m74248h();
                if (iM74248h != -1) {
                    c14099m3.m74240G((C14099m) sparseArray.get(iM74248h));
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m3346b(int i10, int i11) {
            int optimizationLevel = MotionLayout.this.getOptimizationLevel();
            MotionLayout motionLayout = MotionLayout.this;
            if (motionLayout.f3036A == motionLayout.getStartState()) {
                MotionLayout motionLayout2 = MotionLayout.this;
                C13246f c13246f = this.f3145b;
                C0724d c0724d = this.f3147d;
                motionLayout2.resolveSystem(c13246f, optimizationLevel, (c0724d == null || c0724d.f3461e == 0) ? i10 : i11, (c0724d == null || c0724d.f3461e == 0) ? i11 : i10);
                C0724d c0724d2 = this.f3146c;
                if (c0724d2 != null) {
                    MotionLayout motionLayout3 = MotionLayout.this;
                    C13246f c13246f2 = this.f3144a;
                    int i12 = c0724d2.f3461e;
                    int i13 = i12 == 0 ? i10 : i11;
                    if (i12 == 0) {
                        i10 = i11;
                    }
                    motionLayout3.resolveSystem(c13246f2, optimizationLevel, i13, i10);
                    return;
                }
                return;
            }
            C0724d c0724d3 = this.f3146c;
            if (c0724d3 != null) {
                MotionLayout motionLayout4 = MotionLayout.this;
                C13246f c13246f3 = this.f3144a;
                int i14 = c0724d3.f3461e;
                motionLayout4.resolveSystem(c13246f3, optimizationLevel, i14 == 0 ? i10 : i11, i14 == 0 ? i11 : i10);
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            C13246f c13246f4 = this.f3145b;
            C0724d c0724d4 = this.f3147d;
            int i15 = (c0724d4 == null || c0724d4.f3461e == 0) ? i10 : i11;
            if (c0724d4 == null || c0724d4.f3461e == 0) {
                i10 = i11;
            }
            motionLayout5.resolveSystem(c13246f4, optimizationLevel, i15, i10);
        }

        /* JADX INFO: renamed from: c */
        public void m3347c(C13246f c13246f, C13246f c13246f2) {
            C13245e c13250j;
            ArrayList<C13245e> arrayListM71317w1 = c13246f.m71317w1();
            HashMap<C13245e, C13245e> map = new HashMap<>();
            map.put(c13246f, c13246f2);
            c13246f2.m71317w1().clear();
            c13246f2.mo71036n(c13246f, map);
            for (C13245e c13245e : arrayListM71317w1) {
                if (c13245e instanceof C13241a) {
                    c13250j = new C13241a();
                } else if (c13245e instanceof C13248h) {
                    c13250j = new C13248h();
                } else if (c13245e instanceof C13247g) {
                    c13250j = new C13247g();
                } else if (c13245e instanceof C13252l) {
                    c13250j = new C13252l();
                } else {
                    c13250j = c13245e instanceof InterfaceC13249i ? new C13250j() : new C13245e();
                }
                c13246f2.m71316a(c13250j);
                map.put(c13245e, c13250j);
            }
            for (C13245e c13245e2 : arrayListM71317w1) {
                map.get(c13245e2).mo71036n(c13245e2, map);
            }
        }

        /* JADX INFO: renamed from: d */
        public C13245e m3348d(C13246f c13246f, View view) {
            if (c13246f.m71172u() == view) {
                return c13246f;
            }
            ArrayList<C13245e> arrayListM71317w1 = c13246f.m71317w1();
            int size = arrayListM71317w1.size();
            for (int i10 = 0; i10 < size; i10++) {
                C13245e c13245e = arrayListM71317w1.get(i10);
                if (c13245e.m71172u() == view) {
                    return c13245e;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public void m3349e(C13246f c13246f, C0724d c0724d, C0724d c0724d2) {
            this.f3146c = c0724d;
            this.f3147d = c0724d2;
            this.f3144a = new C13246f();
            this.f3145b = new C13246f();
            this.f3144a.m71214b2(((ConstraintLayout) MotionLayout.this).mLayoutWidget.m71202O1());
            this.f3145b.m71214b2(((ConstraintLayout) MotionLayout.this).mLayoutWidget.m71202O1());
            this.f3144a.m71319z1();
            this.f3145b.m71319z1();
            m3347c(((ConstraintLayout) MotionLayout.this).mLayoutWidget, this.f3144a);
            m3347c(((ConstraintLayout) MotionLayout.this).mLayoutWidget, this.f3145b);
            if (MotionLayout.this.f3054J > 0.5d) {
                if (c0724d != null) {
                    m3354j(this.f3144a, c0724d);
                }
                m3354j(this.f3145b, c0724d2);
            } else {
                m3354j(this.f3145b, c0724d2);
                if (c0724d != null) {
                    m3354j(this.f3144a, c0724d);
                }
            }
            this.f3144a.m71217e2(MotionLayout.this.isRtl());
            this.f3144a.m71219g2();
            this.f3145b.m71217e2(MotionLayout.this.isRtl());
            this.f3145b.m71219g2();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    C13246f c13246f2 = this.f3144a;
                    C13245e.b bVar = C13245e.b.WRAP_CONTENT;
                    c13246f2.m71109U0(bVar);
                    this.f3145b.m71109U0(bVar);
                }
                if (layoutParams.height == -2) {
                    C13246f c13246f3 = this.f3144a;
                    C13245e.b bVar2 = C13245e.b.WRAP_CONTENT;
                    c13246f3.m71150l1(bVar2);
                    this.f3145b.m71150l1(bVar2);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public boolean m3350f(int i10, int i11) {
            return (i10 == this.f3148e && i11 == this.f3149f) ? false : true;
        }

        /* JADX INFO: renamed from: g */
        public void m3351g(int i10, int i11) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.f3039B0 = mode;
            motionLayout.f3041C0 = mode2;
            m3346b(i10, i11);
            if (!(MotionLayout.this.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                m3346b(i10, i11);
                MotionLayout.this.f3110x0 = this.f3144a.m71116Y();
                MotionLayout.this.f3112y0 = this.f3144a.m71184z();
                MotionLayout.this.f3114z0 = this.f3145b.m71116Y();
                MotionLayout.this.f3037A0 = this.f3145b.m71184z();
                MotionLayout motionLayout2 = MotionLayout.this;
                motionLayout2.f3108w0 = (motionLayout2.f3110x0 == motionLayout2.f3114z0 && motionLayout2.f3112y0 == motionLayout2.f3037A0) ? false : true;
            }
            MotionLayout motionLayout3 = MotionLayout.this;
            int i12 = motionLayout3.f3110x0;
            int i13 = motionLayout3.f3112y0;
            int i14 = motionLayout3.f3039B0;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                i12 = (int) (i12 + (motionLayout3.f3043D0 * (motionLayout3.f3114z0 - i12)));
            }
            int i15 = i12;
            int i16 = motionLayout3.f3041C0;
            if (i16 == Integer.MIN_VALUE || i16 == 0) {
                i13 = (int) (i13 + (motionLayout3.f3043D0 * (motionLayout3.f3037A0 - i13)));
            }
            MotionLayout.this.resolveMeasuredDimension(i10, i11, i15, i13, this.f3144a.m71210W1() || this.f3145b.m71210W1(), this.f3144a.m71208U1() || this.f3145b.m71208U1());
        }

        /* JADX INFO: renamed from: h */
        public void m3352h() {
            m3351g(MotionLayout.this.f3040C, MotionLayout.this.f3042D);
            MotionLayout.this.m3317W();
        }

        /* JADX INFO: renamed from: i */
        public void m3353i(int i10, int i11) {
            this.f3148e = i10;
            this.f3149f = i11;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: j */
        public final void m3354j(C13246f c13246f, C0724d c0724d) {
            SparseArray<C13245e> sparseArray = new SparseArray<>();
            C0725e.a aVar = new C0725e.a(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, c13246f);
            sparseArray.put(MotionLayout.this.getId(), c13246f);
            if (c0724d != null && c0724d.f3461e != 0) {
                MotionLayout motionLayout = MotionLayout.this;
                motionLayout.resolveSystem(this.f3145b, motionLayout.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getHeight(), MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getWidth(), MemoryConstants.f12967GB));
            }
            for (C13245e c13245e : c13246f.m71317w1()) {
                c13245e.m71077E0(true);
                sparseArray.put(((View) c13245e.m71172u()).getId(), c13245e);
            }
            for (C13245e c13245e2 : c13246f.m71317w1()) {
                View view = (View) c13245e2.m71172u();
                c0724d.m3607l(view.getId(), aVar);
                c13245e2.m71160p1(c0724d.m3589D(view.getId()));
                c13245e2.m71101Q0(c0724d.m3618x(view.getId()));
                if (view instanceof AbstractC0722b) {
                    c0724d.m3605j((AbstractC0722b) view, c13245e2, aVar, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).m3562w();
                    }
                }
                aVar.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.applyConstraintsFromLayoutParams(false, view, c13245e2, aVar, sparseArray);
                if (c0724d.m3588C(view.getId()) == 1) {
                    c13245e2.m71158o1(view.getVisibility());
                } else {
                    c13245e2.m71158o1(c0724d.m3587B(view.getId()));
                }
            }
            for (C13245e c13245e3 : c13246f.m71317w1()) {
                if (c13245e3 instanceof C13253m) {
                    AbstractC0722b abstractC0722b = (AbstractC0722b) c13245e3.m71172u();
                    InterfaceC13249i interfaceC13249i = (InterfaceC13249i) c13245e3;
                    abstractC0722b.m3561v(c13246f, interfaceC13249i, sparseArray);
                    ((C13253m) interfaceC13249i).m71315z1();
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$g */
    public interface InterfaceC0705g {
        /* JADX INFO: renamed from: a */
        void mo3355a();

        /* JADX INFO: renamed from: b */
        void mo3356b(MotionEvent motionEvent);

        /* JADX INFO: renamed from: c */
        float mo3357c();

        /* JADX INFO: renamed from: d */
        float mo3358d();

        /* JADX INFO: renamed from: e */
        void mo3359e(int i10);
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$h */
    public static class C0706h implements InterfaceC0705g {

        /* JADX INFO: renamed from: b */
        public static C0706h f3151b = new C0706h();

        /* JADX INFO: renamed from: a */
        public VelocityTracker f3152a;

        /* JADX INFO: renamed from: f */
        public static C0706h m3360f() {
            f3151b.f3152a = VelocityTracker.obtain();
            return f3151b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0705g
        /* JADX INFO: renamed from: a */
        public void mo3355a() {
            VelocityTracker velocityTracker = this.f3152a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f3152a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0705g
        /* JADX INFO: renamed from: b */
        public void mo3356b(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f3152a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0705g
        /* JADX INFO: renamed from: c */
        public float mo3357c() {
            VelocityTracker velocityTracker = this.f3152a;
            return velocityTracker != null ? velocityTracker.getYVelocity() : LlmConfig.TEMPERATURE_MIN;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0705g
        /* JADX INFO: renamed from: d */
        public float mo3358d() {
            VelocityTracker velocityTracker = this.f3152a;
            return velocityTracker != null ? velocityTracker.getXVelocity() : LlmConfig.TEMPERATURE_MIN;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0705g
        /* JADX INFO: renamed from: e */
        public void mo3359e(int i10) {
            VelocityTracker velocityTracker = this.f3152a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i10);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$i */
    public class C0707i {

        /* JADX INFO: renamed from: a */
        public float f3153a = Float.NaN;

        /* JADX INFO: renamed from: b */
        public float f3154b = Float.NaN;

        /* JADX INFO: renamed from: c */
        public int f3155c = -1;

        /* JADX INFO: renamed from: d */
        public int f3156d = -1;

        /* JADX INFO: renamed from: e */
        public final String f3157e = "motion.progress";

        /* JADX INFO: renamed from: f */
        public final String f3158f = "motion.velocity";

        /* JADX INFO: renamed from: g */
        public final String f3159g = "motion.StartState";

        /* JADX INFO: renamed from: h */
        public final String f3160h = "motion.EndState";

        public C0707i() {
        }

        /* JADX INFO: renamed from: a */
        public void m3361a() {
            int i10 = this.f3155c;
            if (i10 != -1 || this.f3156d != -1) {
                if (i10 == -1) {
                    MotionLayout.this.m3323c0(this.f3156d);
                } else {
                    int i11 = this.f3156d;
                    MotionLayout motionLayout = MotionLayout.this;
                    if (i11 == -1) {
                        motionLayout.setState(i10, -1, -1);
                    } else {
                        motionLayout.m3316V(i10, i11);
                    }
                }
                MotionLayout.this.setState(EnumC0709k.SETUP);
            }
            if (Float.isNaN(this.f3154b)) {
                if (Float.isNaN(this.f3153a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.f3153a);
            } else {
                MotionLayout.this.m3315U(this.f3153a, this.f3154b);
                this.f3153a = Float.NaN;
                this.f3154b = Float.NaN;
                this.f3155c = -1;
                this.f3156d = -1;
            }
        }

        /* JADX INFO: renamed from: b */
        public Bundle m3362b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f3153a);
            bundle.putFloat("motion.velocity", this.f3154b);
            bundle.putInt("motion.StartState", this.f3155c);
            bundle.putInt("motion.EndState", this.f3156d);
            return bundle;
        }

        /* JADX INFO: renamed from: c */
        public void m3363c() {
            this.f3156d = MotionLayout.this.f3038B;
            this.f3155c = MotionLayout.this.f3113z;
            this.f3154b = MotionLayout.this.getVelocity();
            this.f3153a = MotionLayout.this.getProgress();
        }

        /* JADX INFO: renamed from: d */
        public void m3364d(int i10) {
            this.f3156d = i10;
        }

        /* JADX INFO: renamed from: e */
        public void m3365e(float f10) {
            this.f3153a = f10;
        }

        /* JADX INFO: renamed from: f */
        public void m3366f(int i10) {
            this.f3155c = i10;
        }

        /* JADX INFO: renamed from: g */
        public void m3367g(Bundle bundle) {
            this.f3153a = bundle.getFloat("motion.progress");
            this.f3154b = bundle.getFloat("motion.velocity");
            this.f3155c = bundle.getInt("motion.StartState");
            this.f3156d = bundle.getInt("motion.EndState");
        }

        /* JADX INFO: renamed from: h */
        public void m3368h(float f10) {
            this.f3154b = f10;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$j */
    public interface InterfaceC0708j {
        /* JADX INFO: renamed from: a */
        void mo3369a(MotionLayout motionLayout, int i10, int i11, float f10);

        /* JADX INFO: renamed from: b */
        void mo3370b(MotionLayout motionLayout, int i10);

        /* JADX INFO: renamed from: c */
        void mo3371c(MotionLayout motionLayout, int i10, int i11);

        /* JADX INFO: renamed from: d */
        void mo3372d(MotionLayout motionLayout, int i10, boolean z10, float f10);
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$k */
    public enum EnumC0709k {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public MotionLayout(Context context) {
        super(context);
        this.f3109x = null;
        this.f3111y = LlmConfig.TEMPERATURE_MIN;
        this.f3113z = -1;
        this.f3036A = -1;
        this.f3038B = -1;
        this.f3040C = 0;
        this.f3042D = 0;
        this.f3044E = true;
        this.f3046F = new HashMap<>();
        this.f3048G = 0L;
        this.f3050H = 1.0f;
        this.f3052I = LlmConfig.TEMPERATURE_MIN;
        this.f3054J = LlmConfig.TEMPERATURE_MIN;
        this.f3058L = LlmConfig.TEMPERATURE_MIN;
        this.f3062N = false;
        this.f3064O = false;
        this.f3072S = 0;
        this.f3076U = false;
        this.f3078V = new C13808b();
        this.f3080W = new C0702d();
        this.f3085b0 = true;
        this.f3090g0 = false;
        this.f3095l0 = false;
        this.f3096m0 = null;
        this.f3097n0 = null;
        this.f3098o0 = null;
        this.f3099p0 = null;
        this.f3100q0 = 0;
        this.f3101r0 = -1L;
        this.f3102s0 = LlmConfig.TEMPERATURE_MIN;
        this.f3103t0 = 0;
        this.f3104u0 = LlmConfig.TEMPERATURE_MIN;
        this.f3106v0 = false;
        this.f3108w0 = false;
        this.f3045E0 = new C2087d();
        this.f3047F0 = false;
        this.f3051H0 = null;
        this.f3053I0 = null;
        this.f3055J0 = 0;
        this.f3057K0 = false;
        this.f3059L0 = 0;
        this.f3061M0 = new HashMap<>();
        this.f3069Q0 = new Rect();
        this.f3071R0 = false;
        this.f3073S0 = EnumC0709k.UNDEFINED;
        this.f3075T0 = new C0704f();
        this.f3077U0 = false;
        this.f3079V0 = new RectF();
        this.f3081W0 = null;
        this.f3082X0 = null;
        this.f3083Y0 = new ArrayList<>();
        m3309O(null);
    }

    /* JADX INFO: renamed from: i0 */
    public static boolean m3279i0(float f10, float f11, float f12) {
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            float f13 = f10 / f12;
            return f11 + ((f10 * f13) - (((f12 * f13) * f13) / 2.0f)) > 1.0f;
        }
        float f14 = (-f10) / f12;
        return f11 + ((f10 * f14) + (((f12 * f14) * f14) / 2.0f)) < LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: A */
    public final void m3295A() {
        C0710a c0710a = this.f3105v;
        if (c0710a == null) {
            Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int iM3385F = c0710a.m3385F();
        C0710a c0710a2 = this.f3105v;
        m3296B(iM3385F, c0710a2.m3413k(c0710a2.m3385F()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        for (C0710a.b bVar : this.f3105v.m3416n()) {
            if (bVar == this.f3105v.f3169c) {
                Log.v("MotionLayout", "CHECK: CURRENT");
            }
            m3297C(bVar);
            int iM3448A = bVar.m3448A();
            int iM3460y = bVar.m3460y();
            String strM74076c = C14087a.m74076c(getContext(), iM3448A);
            String strM74076c2 = C14087a.m74076c(getContext(), iM3460y);
            if (sparseIntArray.get(iM3448A) == iM3460y) {
                Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + strM74076c + "->" + strM74076c2);
            }
            if (sparseIntArray2.get(iM3460y) == iM3448A) {
                Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + strM74076c + "->" + strM74076c2);
            }
            sparseIntArray.put(iM3448A, iM3460y);
            sparseIntArray2.put(iM3460y, iM3448A);
            if (this.f3105v.m3413k(iM3448A) == null) {
                Log.e("MotionLayout", " no such constraintSetStart " + strM74076c);
            }
            if (this.f3105v.m3413k(iM3460y) == null) {
                Log.e("MotionLayout", " no such constraintSetEnd " + strM74076c);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m3296B(int i10, C0724d c0724d) {
        String strM74076c = C14087a.m74076c(getContext(), i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            int id2 = childAt.getId();
            if (id2 == -1) {
                Log.w("MotionLayout", "CHECK: " + strM74076c + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
            }
            if (c0724d.m3617w(id2) == null) {
                Log.w("MotionLayout", "CHECK: " + strM74076c + " NO CONSTRAINTS for " + C14087a.m74077d(childAt));
            }
        }
        int[] iArrM3619y = c0724d.m3619y();
        for (int i12 = 0; i12 < iArrM3619y.length; i12++) {
            int i13 = iArrM3619y[i12];
            String strM74076c2 = C14087a.m74076c(getContext(), i13);
            if (findViewById(iArrM3619y[i12]) == null) {
                Log.w("MotionLayout", "CHECK: " + strM74076c + " NO View matches id " + strM74076c2);
            }
            if (c0724d.m3618x(i13) == -1) {
                Log.w("MotionLayout", "CHECK: " + strM74076c + "(" + strM74076c2 + ") no LAYOUT_HEIGHT");
            }
            if (c0724d.m3589D(i13) == -1) {
                Log.w("MotionLayout", "CHECK: " + strM74076c + "(" + strM74076c2 + ") no LAYOUT_HEIGHT");
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m3297C(C0710a.b bVar) {
        if (bVar.m3448A() == bVar.m3460y()) {
            Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m3298D() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            C14099m c14099m = this.f3046F.get(childAt);
            if (c14099m != null) {
                c14099m.m74235B(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public void m3299E(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            C14099m c14099m = this.f3046F.get(getChildAt(i10));
            if (c14099m != null) {
                c14099m.m74246f(z10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:129:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:143:0x0219  */
    /* JADX WARN: Code duplicated, block: B:180:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2 A[PHI: r3
      0x00e2: PHI (r3v50 float) = (r3v49 float), (r3v51 float), (r3v51 float) binds: [B:47:0x00ae, B:58:0x00d6, B:60:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0118  */
    /* JADX WARN: Code duplicated, block: B:86:0x0136  */
    /* JADX WARN: Code duplicated, block: B:89:0x014d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0150  */
    /* JADX WARN: Code duplicated, block: B:93:0x015a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0171  */
    /* JADX WARN: Code duplicated, block: B:98:0x0180  */
    /* JADX INFO: renamed from: F */
    public void m3300F(boolean z10) {
        boolean z11;
        char c10;
        int childCount;
        long nanoTime;
        Interpolator interpolator;
        float interpolation;
        Interpolator interpolator2;
        int i10;
        int i11;
        int i12;
        int i13;
        View childAt;
        C14099m c14099m;
        boolean z12;
        if (this.f3056K == -1) {
            this.f3056K = getNanoTime();
        }
        float f10 = this.f3054J;
        if (f10 > LlmConfig.TEMPERATURE_MIN && f10 < 1.0f) {
            this.f3036A = -1;
        }
        boolean z13 = false;
        if (this.f3095l0 || (this.f3062N && (z10 || this.f3058L != f10))) {
            float fSignum = Math.signum(this.f3058L - f10);
            long nanoTime2 = getNanoTime();
            Interpolator interpolator3 = this.f3107w;
            float f11 = !(interpolator3 instanceof AbstractInterpolatorC14101o) ? (((nanoTime2 - this.f3056K) * fSignum) * 1.0E-9f) / this.f3050H : 0.0f;
            float f12 = this.f3054J + f11;
            if (this.f3060M) {
                f12 = this.f3058L;
            }
            if ((fSignum <= LlmConfig.TEMPERATURE_MIN || f12 < this.f3058L) && (fSignum > LlmConfig.TEMPERATURE_MIN || f12 > this.f3058L)) {
                z11 = false;
            } else {
                f12 = this.f3058L;
                this.f3062N = false;
                z11 = true;
            }
            this.f3054J = f12;
            this.f3052I = f12;
            this.f3056K = nanoTime2;
            if (interpolator3 == null || z11) {
                this.f3111y = f11;
            } else {
                if (this.f3076U) {
                    float interpolation2 = interpolator3.getInterpolation((nanoTime2 - this.f3048G) * 1.0E-9f);
                    Interpolator interpolator4 = this.f3107w;
                    C13808b c13808b = this.f3078V;
                    c10 = interpolator4 == c13808b ? c13808b.m73274c() ? (char) 2 : (char) 1 : (char) 0;
                    this.f3054J = interpolation2;
                    this.f3056K = nanoTime2;
                    Interpolator interpolator5 = this.f3107w;
                    if (interpolator5 instanceof AbstractInterpolatorC14101o) {
                        float fMo3331a = ((AbstractInterpolatorC14101o) interpolator5).mo3331a();
                        this.f3111y = fMo3331a;
                        if (Math.abs(fMo3331a) * this.f3050H <= 1.0E-5f && c10 == 2) {
                            this.f3062N = false;
                        }
                        if (fMo3331a > LlmConfig.TEMPERATURE_MIN && interpolation2 >= 1.0f) {
                            this.f3054J = 1.0f;
                            this.f3062N = false;
                            interpolation2 = 1.0f;
                        }
                        if (fMo3331a >= LlmConfig.TEMPERATURE_MIN || interpolation2 > LlmConfig.TEMPERATURE_MIN) {
                            f12 = interpolation2;
                        } else {
                            this.f3054J = LlmConfig.TEMPERATURE_MIN;
                            this.f3062N = false;
                            f12 = 0.0f;
                        }
                    } else {
                        f12 = interpolation2;
                    }
                } else {
                    float interpolation3 = interpolator3.getInterpolation(f12);
                    Interpolator interpolator6 = this.f3107w;
                    if (interpolator6 instanceof AbstractInterpolatorC14101o) {
                        this.f3111y = ((AbstractInterpolatorC14101o) interpolator6).mo3331a();
                    } else {
                        this.f3111y = ((interpolator6.getInterpolation(f12 + f11) - interpolation3) * fSignum) / f11;
                    }
                    f12 = interpolation3;
                }
                if (Math.abs(this.f3111y) > 1.0E-5f) {
                    setState(EnumC0709k.MOVING);
                }
                if (c10 != 1) {
                    if ((fSignum <= LlmConfig.TEMPERATURE_MIN && f12 >= this.f3058L) || (fSignum <= LlmConfig.TEMPERATURE_MIN && f12 <= this.f3058L)) {
                        f12 = this.f3058L;
                        this.f3062N = false;
                    }
                    if (f12 < 1.0f || f12 <= LlmConfig.TEMPERATURE_MIN) {
                        this.f3062N = false;
                        setState(EnumC0709k.FINISHED);
                    }
                }
                childCount = getChildCount();
                this.f3095l0 = false;
                nanoTime = getNanoTime();
                this.f3043D0 = f12;
                interpolator = this.f3109x;
                if (interpolator == null) {
                    interpolation = f12;
                } else {
                    interpolation = interpolator.getInterpolation(f12);
                }
                interpolator2 = this.f3109x;
                if (interpolator2 != null) {
                    float interpolation4 = interpolator2.getInterpolation((fSignum / this.f3050H) + f12);
                    this.f3111y = interpolation4;
                    this.f3111y = interpolation4 - this.f3109x.getInterpolation(f12);
                }
                for (i10 = 0; i10 < childCount; i10++) {
                    childAt = getChildAt(i10);
                    c14099m = this.f3046F.get(childAt);
                    if (c14099m != null) {
                        this.f3095l0 |= c14099m.m74260u(childAt, interpolation, nanoTime, this.f3045E0);
                    }
                }
                boolean z14 = (fSignum <= LlmConfig.TEMPERATURE_MIN && f12 >= this.f3058L) || (fSignum <= LlmConfig.TEMPERATURE_MIN && f12 <= this.f3058L);
                if (!this.f3095l0 && !this.f3062N && z14) {
                    setState(EnumC0709k.FINISHED);
                }
                if (this.f3108w0) {
                    requestLayout();
                }
                this.f3095l0 = (!z14) | this.f3095l0;
                if (f12 <= LlmConfig.TEMPERATURE_MIN && (i13 = this.f3113z) != -1 && this.f3036A != i13) {
                    this.f3036A = i13;
                    this.f3105v.m3413k(i13).m3602g(this);
                    setState(EnumC0709k.FINISHED);
                    z13 = true;
                }
                if (f12 >= 1.0d) {
                    i11 = this.f3036A;
                    i12 = this.f3038B;
                    if (i11 != i12) {
                        this.f3036A = i12;
                        this.f3105v.m3413k(i12).m3602g(this);
                        setState(EnumC0709k.FINISHED);
                        z13 = true;
                    }
                }
                if (!this.f3095l0 || this.f3062N) {
                    invalidate();
                } else if ((fSignum > LlmConfig.TEMPERATURE_MIN && f12 == 1.0f) || (fSignum < LlmConfig.TEMPERATURE_MIN && f12 == LlmConfig.TEMPERATURE_MIN)) {
                    setState(EnumC0709k.FINISHED);
                }
                if (!this.f3095l0 && !this.f3062N && ((fSignum > LlmConfig.TEMPERATURE_MIN && f12 == 1.0f) || (fSignum < LlmConfig.TEMPERATURE_MIN && f12 == LlmConfig.TEMPERATURE_MIN))) {
                    m3312R();
                }
            }
            c10 = 0;
            if (Math.abs(this.f3111y) > 1.0E-5f) {
                setState(EnumC0709k.MOVING);
            }
            if (c10 != 1) {
                if (fSignum <= LlmConfig.TEMPERATURE_MIN) {
                    f12 = this.f3058L;
                    this.f3062N = false;
                } else {
                    f12 = this.f3058L;
                    this.f3062N = false;
                }
                if (f12 < 1.0f) {
                    this.f3062N = false;
                    setState(EnumC0709k.FINISHED);
                } else {
                    this.f3062N = false;
                    setState(EnumC0709k.FINISHED);
                }
            }
            childCount = getChildCount();
            this.f3095l0 = false;
            nanoTime = getNanoTime();
            this.f3043D0 = f12;
            interpolator = this.f3109x;
            if (interpolator == null) {
                interpolation = f12;
            } else {
                interpolation = interpolator.getInterpolation(f12);
            }
            interpolator2 = this.f3109x;
            if (interpolator2 != null) {
                float interpolation5 = interpolator2.getInterpolation((fSignum / this.f3050H) + f12);
                this.f3111y = interpolation5;
                this.f3111y = interpolation5 - this.f3109x.getInterpolation(f12);
            }
            while (i10 < childCount) {
                childAt = getChildAt(i10);
                c14099m = this.f3046F.get(childAt);
                if (c14099m != null) {
                    this.f3095l0 |= c14099m.m74260u(childAt, interpolation, nanoTime, this.f3045E0);
                }
            }
            if (fSignum <= LlmConfig.TEMPERATURE_MIN) {
            }
            if (!this.f3095l0) {
                setState(EnumC0709k.FINISHED);
            }
            if (this.f3108w0) {
                requestLayout();
            }
            this.f3095l0 = (!z14) | this.f3095l0;
            if (f12 <= LlmConfig.TEMPERATURE_MIN) {
                this.f3036A = i13;
                this.f3105v.m3413k(i13).m3602g(this);
                setState(EnumC0709k.FINISHED);
                z13 = true;
            }
            if (f12 >= 1.0d) {
                i11 = this.f3036A;
                i12 = this.f3038B;
                if (i11 != i12) {
                    this.f3036A = i12;
                    this.f3105v.m3413k(i12).m3602g(this);
                    setState(EnumC0709k.FINISHED);
                    z13 = true;
                }
            }
            if (this.f3095l0) {
                invalidate();
            } else {
                invalidate();
            }
            if (!this.f3095l0) {
                m3312R();
            }
        }
        float f13 = this.f3054J;
        if (f13 < 1.0f) {
            if (f13 <= LlmConfig.TEMPERATURE_MIN) {
                int i14 = this.f3036A;
                int i15 = this.f3113z;
                z12 = i14 == i15 ? z13 : true;
                this.f3036A = i15;
            }
            this.f3077U0 |= z13;
            if (z13 && !this.f3047F0) {
                requestLayout();
            }
            this.f3052I = this.f3054J;
        }
        int i16 = this.f3036A;
        int i17 = this.f3038B;
        z12 = i16 == i17 ? z13 : true;
        this.f3036A = i17;
        z13 = z12;
        this.f3077U0 |= z13;
        if (z13) {
            requestLayout();
        }
        this.f3052I = this.f3054J;
    }

    /* JADX INFO: renamed from: G */
    public final void m3301G() {
        boolean z10;
        float fSignum = Math.signum(this.f3058L - this.f3054J);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.f3107w;
        float interpolation = this.f3054J + (!(interpolator instanceof C13808b) ? (((nanoTime - this.f3056K) * fSignum) * 1.0E-9f) / this.f3050H : 0.0f);
        if (this.f3060M) {
            interpolation = this.f3058L;
        }
        if ((fSignum <= LlmConfig.TEMPERATURE_MIN || interpolation < this.f3058L) && (fSignum > LlmConfig.TEMPERATURE_MIN || interpolation > this.f3058L)) {
            z10 = false;
        } else {
            interpolation = this.f3058L;
            z10 = true;
        }
        if (interpolator != null && !z10) {
            interpolation = this.f3076U ? interpolator.getInterpolation((nanoTime - this.f3048G) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > LlmConfig.TEMPERATURE_MIN && interpolation >= this.f3058L) || (fSignum <= LlmConfig.TEMPERATURE_MIN && interpolation <= this.f3058L)) {
            interpolation = this.f3058L;
        }
        this.f3043D0 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.f3109x;
        if (interpolator2 != null) {
            interpolation = interpolator2.getInterpolation(interpolation);
        }
        float f10 = interpolation;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            C14099m c14099m = this.f3046F.get(childAt);
            if (c14099m != null) {
                c14099m.m74260u(childAt, f10, nanoTime2, this.f3045E0);
            }
        }
        if (this.f3108w0) {
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m3302H() {
        CopyOnWriteArrayList<InterfaceC0708j> copyOnWriteArrayList;
        if ((this.f3066P == null && ((copyOnWriteArrayList = this.f3099p0) == null || copyOnWriteArrayList.isEmpty())) || this.f3104u0 == this.f3052I) {
            return;
        }
        if (this.f3103t0 != -1) {
            m3304J();
            this.f3106v0 = true;
        }
        this.f3103t0 = -1;
        float f10 = this.f3052I;
        this.f3104u0 = f10;
        InterfaceC0708j interfaceC0708j = this.f3066P;
        if (interfaceC0708j != null) {
            interfaceC0708j.mo3369a(this, this.f3113z, this.f3038B, f10);
        }
        CopyOnWriteArrayList<InterfaceC0708j> copyOnWriteArrayList2 = this.f3099p0;
        if (copyOnWriteArrayList2 != null) {
            Iterator<InterfaceC0708j> it = copyOnWriteArrayList2.iterator();
            while (it.hasNext()) {
                it.next().mo3369a(this, this.f3113z, this.f3038B, this.f3052I);
            }
        }
        this.f3106v0 = true;
    }

    /* JADX INFO: renamed from: I */
    public void m3303I() {
        int iIntValue;
        CopyOnWriteArrayList<InterfaceC0708j> copyOnWriteArrayList;
        if ((this.f3066P != null || ((copyOnWriteArrayList = this.f3099p0) != null && !copyOnWriteArrayList.isEmpty())) && this.f3103t0 == -1) {
            this.f3103t0 = this.f3036A;
            if (this.f3083Y0.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList<Integer> arrayList = this.f3083Y0;
                iIntValue = arrayList.get(arrayList.size() - 1).intValue();
            }
            int i10 = this.f3036A;
            if (iIntValue != i10 && i10 != -1) {
                this.f3083Y0.add(Integer.valueOf(i10));
            }
        }
        m3313S();
        Runnable runnable = this.f3051H0;
        if (runnable != null) {
            runnable.run();
            this.f3051H0 = null;
        }
        int[] iArr = this.f3053I0;
        if (iArr == null || this.f3055J0 <= 0) {
            return;
        }
        m3323c0(iArr[0]);
        int[] iArr2 = this.f3053I0;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.f3055J0--;
    }

    /* JADX INFO: renamed from: J */
    public final void m3304J() {
        InterfaceC0708j interfaceC0708j = this.f3066P;
        if (interfaceC0708j != null) {
            interfaceC0708j.mo3371c(this, this.f3113z, this.f3038B);
        }
        CopyOnWriteArrayList<InterfaceC0708j> copyOnWriteArrayList = this.f3099p0;
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC0708j> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().mo3371c(this, this.f3113z, this.f3038B);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public void m3305K(int i10, boolean z10, float f10) {
        InterfaceC0708j interfaceC0708j = this.f3066P;
        if (interfaceC0708j != null) {
            interfaceC0708j.mo3372d(this, i10, z10, f10);
        }
        CopyOnWriteArrayList<InterfaceC0708j> copyOnWriteArrayList = this.f3099p0;
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC0708j> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().mo3372d(this, i10, z10, f10);
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public void m3306L(int i10, float f10, float f11, float f12, float[] fArr) {
        String resourceName;
        HashMap<View, C14099m> map = this.f3046F;
        View viewById = getViewById(i10);
        C14099m c14099m = map.get(viewById);
        if (c14099m != null) {
            c14099m.m74252l(f10, f11, f12, fArr);
            float y10 = viewById.getY();
            this.f3068Q = f10;
            this.f3070R = y10;
            return;
        }
        if (viewById == null) {
            resourceName = "" + i10;
        } else {
            resourceName = viewById.getContext().getResources().getResourceName(i10);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + resourceName);
    }

    /* JADX INFO: renamed from: M */
    public C14099m m3307M(int i10) {
        return this.f3046F.get(findViewById(i10));
    }

    /* JADX INFO: renamed from: N */
    public final boolean m3308N(float f10, float f11, View view, MotionEvent motionEvent) {
        boolean z10;
        if (!(view instanceof ViewGroup)) {
            z10 = false;
            break;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                z10 = false;
                break;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (m3308N((childAt.getLeft() + f10) - view.getScrollX(), (childAt.getTop() + f11) - view.getScrollY(), childAt, motionEvent)) {
                z10 = true;
                break;
            }
            childCount--;
        }
        if (!z10) {
            this.f3079V0.set(f10, f11, (view.getRight() + f10) - view.getLeft(), (view.getBottom() + f11) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.f3079V0.contains(motionEvent.getX(), motionEvent.getY())) && m3330z(view, motionEvent, -f10, -f11)) {
                return true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: O */
    public final void m3309O(AttributeSet attributeSet) {
        C0710a c0710a;
        f3035Z0 = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionLayout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z10 = true;
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.MotionLayout_layoutDescription) {
                    this.f3105v = new C0710a(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == R$styleable.MotionLayout_currentState) {
                    this.f3036A = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == R$styleable.MotionLayout_motionProgress) {
                    this.f3058L = typedArrayObtainStyledAttributes.getFloat(index, LlmConfig.TEMPERATURE_MIN);
                    this.f3062N = true;
                } else if (index == R$styleable.MotionLayout_applyMotionScene) {
                    z10 = typedArrayObtainStyledAttributes.getBoolean(index, z10);
                } else if (index == R$styleable.MotionLayout_showPaths) {
                    if (this.f3072S == 0) {
                        this.f3072S = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == R$styleable.MotionLayout_motionDebug) {
                    this.f3072S = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.f3105v == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z10) {
                this.f3105v = null;
            }
        }
        if (this.f3072S != 0) {
            m3295A();
        }
        if (this.f3036A != -1 || (c0710a = this.f3105v) == null) {
            return;
        }
        this.f3036A = c0710a.m3385F();
        this.f3113z = this.f3105v.m3385F();
        this.f3038B = this.f3105v.m3418p();
    }

    /* JADX INFO: renamed from: P */
    public boolean m3310P() {
        return this.f3044E;
    }

    /* JADX INFO: renamed from: Q */
    public InterfaceC0705g m3311Q() {
        return C0706h.m3360f();
    }

    /* JADX INFO: renamed from: R */
    public void m3312R() {
        C0710a c0710a = this.f3105v;
        if (c0710a == null) {
            return;
        }
        if (c0710a.m3409g(this, this.f3036A)) {
            requestLayout();
            return;
        }
        int i10 = this.f3036A;
        if (i10 != -1) {
            this.f3105v.m3408f(this, i10);
        }
        if (this.f3105v.m3406b0()) {
            this.f3105v.m3405Z();
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m3313S() {
        CopyOnWriteArrayList<InterfaceC0708j> copyOnWriteArrayList;
        if (this.f3066P == null && ((copyOnWriteArrayList = this.f3099p0) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.f3106v0 = false;
        for (Integer num : this.f3083Y0) {
            InterfaceC0708j interfaceC0708j = this.f3066P;
            if (interfaceC0708j != null) {
                interfaceC0708j.mo3370b(this, num.intValue());
            }
            CopyOnWriteArrayList<InterfaceC0708j> copyOnWriteArrayList2 = this.f3099p0;
            if (copyOnWriteArrayList2 != null) {
                Iterator<InterfaceC0708j> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().mo3370b(this, num.intValue());
                }
            }
        }
        this.f3083Y0.clear();
    }

    /* JADX INFO: renamed from: T */
    public void m3314T() {
        this.f3075T0.m3352h();
        invalidate();
    }

    /* JADX INFO: renamed from: U */
    public void m3315U(float f10, float f11) {
        if (!isAttachedToWindow()) {
            if (this.f3049G0 == null) {
                this.f3049G0 = new C0707i();
            }
            this.f3049G0.m3365e(f10);
            this.f3049G0.m3368h(f11);
            return;
        }
        setProgress(f10);
        setState(EnumC0709k.MOVING);
        this.f3111y = f11;
        float f12 = LlmConfig.TEMPERATURE_MIN;
        if (f11 != LlmConfig.TEMPERATURE_MIN) {
            if (f11 > LlmConfig.TEMPERATURE_MIN) {
                f12 = 1.0f;
            }
            m3329y(f12);
        } else {
            if (f10 == LlmConfig.TEMPERATURE_MIN || f10 == 1.0f) {
                return;
            }
            if (f10 > 0.5f) {
                f12 = 1.0f;
            }
            m3329y(f12);
        }
    }

    /* JADX INFO: renamed from: V */
    public void m3316V(int i10, int i11) {
        if (!isAttachedToWindow()) {
            if (this.f3049G0 == null) {
                this.f3049G0 = new C0707i();
            }
            this.f3049G0.m3366f(i10);
            this.f3049G0.m3364d(i11);
            return;
        }
        C0710a c0710a = this.f3105v;
        if (c0710a != null) {
            this.f3113z = i10;
            this.f3038B = i11;
            c0710a.m3403X(i10, i11);
            this.f3075T0.m3349e(this.mLayoutWidget, this.f3105v.m3413k(i10), this.f3105v.m3413k(i11));
            m3314T();
            this.f3054J = LlmConfig.TEMPERATURE_MIN;
            m3322b0();
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m3317W() {
        int childCount = getChildCount();
        this.f3075T0.m3345a();
        this.f3062N = true;
        SparseArray sparseArray = new SparseArray();
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            sparseArray.put(childAt.getId(), this.f3046F.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int iM3411i = this.f3105v.m3411i();
        if (iM3411i != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                C14099m c14099m = this.f3046F.get(getChildAt(i12));
                if (c14099m != null) {
                    c14099m.m74234A(iM3411i);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.f3046F.size()];
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            C14099m c14099m2 = this.f3046F.get(getChildAt(i14));
            if (c14099m2.m74248h() != -1) {
                sparseBooleanArray.put(c14099m2.m74248h(), true);
                iArr[i13] = c14099m2.m74248h();
                i13++;
            }
        }
        if (this.f3098o0 != null) {
            for (int i15 = 0; i15 < i13; i15++) {
                C14099m c14099m3 = this.f3046F.get(findViewById(iArr[i15]));
                if (c14099m3 != null) {
                    this.f3105v.m3421s(c14099m3);
                }
            }
            Iterator<C14100n> it = this.f3098o0.iterator();
            while (it.hasNext()) {
                it.next().m74269D(this, this.f3046F);
            }
            for (int i16 = 0; i16 < i13; i16++) {
                C14099m c14099m4 = this.f3046F.get(findViewById(iArr[i16]));
                if (c14099m4 != null) {
                    c14099m4.m74239F(width, height, this.f3050H, getNanoTime());
                }
            }
        } else {
            for (int i17 = 0; i17 < i13; i17++) {
                C14099m c14099m5 = this.f3046F.get(findViewById(iArr[i17]));
                if (c14099m5 != null) {
                    this.f3105v.m3421s(c14099m5);
                    c14099m5.m74239F(width, height, this.f3050H, getNanoTime());
                }
            }
        }
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            C14099m c14099m6 = this.f3046F.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && c14099m6 != null) {
                this.f3105v.m3421s(c14099m6);
                c14099m6.m74239F(width, height, this.f3050H, getNanoTime());
            }
        }
        float fM3384E = this.f3105v.m3384E();
        if (fM3384E != LlmConfig.TEMPERATURE_MIN) {
            boolean z10 = ((double) fM3384E) < 0.0d;
            float fAbs = Math.abs(fM3384E);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i19 = 0; i19 < childCount; i19++) {
                C14099m c14099m7 = this.f3046F.get(getChildAt(i19));
                if (!Float.isNaN(c14099m7.f77854m)) {
                    for (int i20 = 0; i20 < childCount; i20++) {
                        C14099m c14099m8 = this.f3046F.get(getChildAt(i20));
                        if (!Float.isNaN(c14099m8.f77854m)) {
                            fMin = Math.min(fMin, c14099m8.f77854m);
                            fMax = Math.max(fMax, c14099m8.f77854m);
                        }
                    }
                    while (i10 < childCount) {
                        C14099m c14099m9 = this.f3046F.get(getChildAt(i10));
                        if (!Float.isNaN(c14099m9.f77854m)) {
                            c14099m9.f77856o = 1.0f / (1.0f - fAbs);
                            float f10 = c14099m9.f77854m;
                            if (z10) {
                                c14099m9.f77855n = fAbs - (((fMax - f10) / (fMax - fMin)) * fAbs);
                            } else {
                                c14099m9.f77855n = fAbs - (((f10 - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i10++;
                    }
                    return;
                }
                float fM74254n = c14099m7.m74254n();
                float fM74255o = c14099m7.m74255o();
                float f11 = z10 ? fM74255o - fM74254n : fM74255o + fM74254n;
                fMin2 = Math.min(fMin2, f11);
                fMax2 = Math.max(fMax2, f11);
            }
            while (i10 < childCount) {
                C14099m c14099m10 = this.f3046F.get(getChildAt(i10));
                float fM74254n2 = c14099m10.m74254n();
                float fM74255o2 = c14099m10.m74255o();
                float f12 = z10 ? fM74255o2 - fM74254n2 : fM74255o2 + fM74254n2;
                c14099m10.f77856o = 1.0f / (1.0f - fAbs);
                c14099m10.f77855n = fAbs - (((f12 - fMin2) * fAbs) / (fMax2 - fMin2));
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public final Rect m3318X(C13245e c13245e) {
        this.f3069Q0.top = c13245e.m71120a0();
        this.f3069Q0.left = c13245e.m71118Z();
        Rect rect = this.f3069Q0;
        int iM71116Y = c13245e.m71116Y();
        Rect rect2 = this.f3069Q0;
        rect.right = iM71116Y + rect2.left;
        int iM71184z = c13245e.m71184z();
        Rect rect3 = this.f3069Q0;
        rect2.bottom = iM71184z + rect3.top;
        return rect3;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6  */
    /* JADX INFO: renamed from: Y */
    public void m3319Y(int i10, float f10, float f11) {
        float f12;
        int iM3412j;
        C13808b c13808b;
        if (this.f3105v == null || this.f3054J == f10) {
            return;
        }
        this.f3076U = true;
        this.f3048G = getNanoTime();
        this.f3050H = this.f3105v.m3417o() / 1000.0f;
        this.f3058L = f10;
        this.f3062N = true;
        if (i10 == 0 || i10 == 1 || i10 == 2) {
            if (i10 != 1 || i10 == 7) {
                f12 = 0.0f;
            } else {
                if (i10 == 2 || i10 == 6) {
                    f10 = 1.0f;
                }
                f12 = f10;
            }
            iM3412j = this.f3105v.m3412j();
            c13808b = this.f3078V;
            if (iM3412j == 0) {
                c13808b.m73273b(this.f3054J, f12, f11, this.f3050H, this.f3105v.m3423u(), this.f3105v.m3424v());
            } else {
                c13808b.m73275d(this.f3054J, f12, f11, this.f3105v.m3381B(), this.f3105v.m3382C(), this.f3105v.m3380A(), this.f3105v.m3383D(), this.f3105v.m3428z());
            }
            int i11 = this.f3036A;
            this.f3058L = f12;
            this.f3036A = i11;
            this.f3107w = this.f3078V;
        } else if (i10 == 4) {
            this.f3080W.m3332b(f11, this.f3054J, this.f3105v.m3423u());
            this.f3107w = this.f3080W;
        } else if (i10 != 5) {
            if (i10 == 6 || i10 == 7) {
                if (i10 != 1) {
                    f12 = 0.0f;
                } else {
                    f12 = 0.0f;
                }
                iM3412j = this.f3105v.m3412j();
                c13808b = this.f3078V;
                if (iM3412j == 0) {
                    c13808b.m73273b(this.f3054J, f12, f11, this.f3050H, this.f3105v.m3423u(), this.f3105v.m3424v());
                } else {
                    c13808b.m73275d(this.f3054J, f12, f11, this.f3105v.m3381B(), this.f3105v.m3382C(), this.f3105v.m3380A(), this.f3105v.m3383D(), this.f3105v.m3428z());
                }
                int i12 = this.f3036A;
                this.f3058L = f12;
                this.f3036A = i12;
                this.f3107w = this.f3078V;
            }
        } else if (m3279i0(f11, this.f3054J, this.f3105v.m3423u())) {
            this.f3080W.m3332b(f11, this.f3054J, this.f3105v.m3423u());
            this.f3107w = this.f3080W;
        } else {
            this.f3078V.m73273b(this.f3054J, f10, f11, this.f3050H, this.f3105v.m3423u(), this.f3105v.m3424v());
            this.f3111y = LlmConfig.TEMPERATURE_MIN;
            int i13 = this.f3036A;
            this.f3058L = f10;
            this.f3036A = i13;
            this.f3107w = this.f3078V;
        }
        this.f3060M = false;
        this.f3048G = getNanoTime();
        invalidate();
    }

    /* JADX INFO: renamed from: Z */
    public void m3320Z() {
        m3329y(1.0f);
        this.f3051H0 = null;
    }

    /* JADX INFO: renamed from: a0 */
    public void m3321a0(Runnable runnable) {
        m3329y(1.0f);
        this.f3051H0 = runnable;
    }

    /* JADX INFO: renamed from: b0 */
    public void m3322b0() {
        m3329y(LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: c0 */
    public void m3323c0(int i10) {
        if (isAttachedToWindow()) {
            m3324d0(i10, -1, -1);
            return;
        }
        if (this.f3049G0 == null) {
            this.f3049G0 = new C0707i();
        }
        this.f3049G0.m3364d(i10);
    }

    /* JADX INFO: renamed from: d0 */
    public void m3324d0(int i10, int i11, int i12) {
        m3325e0(i10, i11, i12, -1);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C0713d c0713d;
        ArrayList<C14100n> arrayList = this.f3098o0;
        if (arrayList != null) {
            Iterator<C14100n> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().m74268C(canvas);
            }
        }
        m3300F(false);
        C0710a c0710a = this.f3105v;
        if (c0710a != null && (c0713d = c0710a.f3184r) != null) {
            c0713d.m3512c();
        }
        super.dispatchDraw(canvas);
        if (this.f3105v == null) {
            return;
        }
        if ((this.f3072S & 1) == 1 && !isInEditMode()) {
            this.f3100q0++;
            long nanoTime = getNanoTime();
            long j10 = this.f3101r0;
            if (j10 != -1) {
                long j11 = nanoTime - j10;
                if (j11 > 200000000) {
                    this.f3102s0 = ((int) ((this.f3100q0 / (j11 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.f3100q0 = 0;
                    this.f3101r0 = nanoTime;
                }
            } else {
                this.f3101r0 = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            String str = this.f3102s0 + " fps " + C14087a.m74078e(this, this.f3113z) + " -> ";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(C14087a.m74078e(this, this.f3038B));
            sb2.append(" (progress: ");
            sb2.append(progress);
            sb2.append(" ) state=");
            int i10 = this.f3036A;
            sb2.append(i10 == -1 ? "undefined" : C14087a.m74078e(this, i10));
            String string = sb2.toString();
            paint.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.f3072S > 1) {
            if (this.f3074T == null) {
                this.f3074T = new C0703e();
            }
            this.f3074T.m3333a(canvas, this.f3046F, this.f3105v.m3417o(), this.f3072S);
        }
        ArrayList<C14100n> arrayList2 = this.f3098o0;
        if (arrayList2 != null) {
            Iterator<C14100n> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().m74267B(canvas);
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    public void m3325e0(int i10, int i11, int i12, int i13) {
        C0729i c0729i;
        int iM3648a;
        C0710a c0710a = this.f3105v;
        if (c0710a != null && (c0729i = c0710a.f3168b) != null && (iM3648a = c0729i.m3648a(this.f3036A, i10, i11, i12)) != -1) {
            i10 = iM3648a;
        }
        int i14 = this.f3036A;
        if (i14 == i10) {
            return;
        }
        if (this.f3113z == i10) {
            m3329y(LlmConfig.TEMPERATURE_MIN);
            if (i13 > 0) {
                this.f3050H = i13 / 1000.0f;
                return;
            }
            return;
        }
        if (this.f3038B == i10) {
            m3329y(1.0f);
            if (i13 > 0) {
                this.f3050H = i13 / 1000.0f;
                return;
            }
            return;
        }
        this.f3038B = i10;
        if (i14 != -1) {
            m3316V(i14, i10);
            m3329y(1.0f);
            this.f3054J = LlmConfig.TEMPERATURE_MIN;
            m3320Z();
            if (i13 > 0) {
                this.f3050H = i13 / 1000.0f;
                return;
            }
            return;
        }
        this.f3076U = false;
        this.f3058L = 1.0f;
        this.f3052I = LlmConfig.TEMPERATURE_MIN;
        this.f3054J = LlmConfig.TEMPERATURE_MIN;
        this.f3056K = getNanoTime();
        this.f3048G = getNanoTime();
        this.f3060M = false;
        this.f3107w = null;
        if (i13 == -1) {
            this.f3050H = this.f3105v.m3417o() / 1000.0f;
        }
        this.f3113z = -1;
        this.f3105v.m3403X(-1, this.f3038B);
        SparseArray sparseArray = new SparseArray();
        if (i13 == 0) {
            this.f3050H = this.f3105v.m3417o() / 1000.0f;
        } else if (i13 > 0) {
            this.f3050H = i13 / 1000.0f;
        }
        int childCount = getChildCount();
        this.f3046F.clear();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            this.f3046F.put(childAt, new C14099m(childAt));
            sparseArray.put(childAt.getId(), this.f3046F.get(childAt));
        }
        this.f3062N = true;
        this.f3075T0.m3349e(this.mLayoutWidget, null, this.f3105v.m3413k(i10));
        m3314T();
        this.f3075T0.m3345a();
        m3298D();
        int width = getWidth();
        int height = getHeight();
        if (this.f3098o0 != null) {
            for (int i16 = 0; i16 < childCount; i16++) {
                C14099m c14099m = this.f3046F.get(getChildAt(i16));
                if (c14099m != null) {
                    this.f3105v.m3421s(c14099m);
                }
            }
            Iterator<C14100n> it = this.f3098o0.iterator();
            while (it.hasNext()) {
                it.next().m74269D(this, this.f3046F);
            }
            for (int i17 = 0; i17 < childCount; i17++) {
                C14099m c14099m2 = this.f3046F.get(getChildAt(i17));
                if (c14099m2 != null) {
                    c14099m2.m74239F(width, height, this.f3050H, getNanoTime());
                }
            }
        } else {
            for (int i18 = 0; i18 < childCount; i18++) {
                C14099m c14099m3 = this.f3046F.get(getChildAt(i18));
                if (c14099m3 != null) {
                    this.f3105v.m3421s(c14099m3);
                    c14099m3.m74239F(width, height, this.f3050H, getNanoTime());
                }
            }
        }
        float fM3384E = this.f3105v.m3384E();
        if (fM3384E != LlmConfig.TEMPERATURE_MIN) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i19 = 0; i19 < childCount; i19++) {
                C14099m c14099m4 = this.f3046F.get(getChildAt(i19));
                float fM74255o = c14099m4.m74255o() + c14099m4.m74254n();
                fMin = Math.min(fMin, fM74255o);
                fMax = Math.max(fMax, fM74255o);
            }
            for (int i20 = 0; i20 < childCount; i20++) {
                C14099m c14099m5 = this.f3046F.get(getChildAt(i20));
                float fM74254n = c14099m5.m74254n();
                float fM74255o2 = c14099m5.m74255o();
                c14099m5.f77856o = 1.0f / (1.0f - fM3384E);
                c14099m5.f77855n = fM3384E - ((((fM74254n + fM74255o2) - fMin) * fM3384E) / (fMax - fMin));
            }
        }
        this.f3052I = LlmConfig.TEMPERATURE_MIN;
        this.f3054J = LlmConfig.TEMPERATURE_MIN;
        this.f3062N = true;
        invalidate();
    }

    /* JADX INFO: renamed from: f0 */
    public void m3326f0() {
        this.f3075T0.m3349e(this.mLayoutWidget, this.f3105v.m3413k(this.f3113z), this.f3105v.m3413k(this.f3038B));
        m3314T();
    }

    /* JADX INFO: renamed from: g0 */
    public void m3327g0(int i10, C0724d c0724d) {
        C0710a c0710a = this.f3105v;
        if (c0710a != null) {
            c0710a.m3400U(i10, c0724d);
        }
        m3326f0();
        if (this.f3036A == i10) {
            c0724d.m3604i(this);
        }
    }

    public C0724d getConstraintSet(int i10) {
        C0710a c0710a = this.f3105v;
        if (c0710a == null) {
            return null;
        }
        return c0710a.m3413k(i10);
    }

    public int[] getConstraintSetIds() {
        C0710a c0710a = this.f3105v;
        if (c0710a == null) {
            return null;
        }
        return c0710a.m3415m();
    }

    public int getCurrentState() {
        return this.f3036A;
    }

    public ArrayList<C0710a.b> getDefinedTransitions() {
        C0710a c0710a = this.f3105v;
        if (c0710a == null) {
            return null;
        }
        return c0710a.m3416n();
    }

    public C14088b getDesignTool() {
        if (this.f3084a0 == null) {
            this.f3084a0 = new C14088b(this);
        }
        return this.f3084a0;
    }

    public int getEndState() {
        return this.f3038B;
    }

    public int[] getMatchingConstraintSetIds(String... strArr) {
        C0710a c0710a = this.f3105v;
        if (c0710a == null) {
            return null;
        }
        return c0710a.m3422t(strArr);
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f3054J;
    }

    public C0710a getScene() {
        return this.f3105v;
    }

    public int getStartState() {
        return this.f3113z;
    }

    public float getTargetPosition() {
        return this.f3058L;
    }

    public C0710a.b getTransition(int i10) {
        return this.f3105v.m3386G(i10);
    }

    public Bundle getTransitionState() {
        if (this.f3049G0 == null) {
            this.f3049G0 = new C0707i();
        }
        this.f3049G0.m3363c();
        return this.f3049G0.m3362b();
    }

    public long getTransitionTimeMs() {
        C0710a c0710a = this.f3105v;
        if (c0710a != null) {
            this.f3050H = c0710a.m3417o() / 1000.0f;
        }
        return (long) (this.f3050H * 1000.0f);
    }

    public float getVelocity() {
        return this.f3111y;
    }

    /* JADX INFO: renamed from: h0 */
    public void m3328h0(int i10, View... viewArr) {
        C0710a c0710a = this.f3105v;
        if (c0710a != null) {
            c0710a.m3407c0(i10, viewArr);
        } else {
            Log.e("MotionLayout", " no motionScene");
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int i10) {
        C0710a.b bVar;
        if (i10 == 0) {
            this.f3105v = null;
            return;
        }
        try {
            C0710a c0710a = new C0710a(getContext(), this, i10);
            this.f3105v = c0710a;
            if (this.f3036A == -1) {
                this.f3036A = c0710a.m3385F();
                this.f3113z = this.f3105v.m3385F();
                this.f3038B = this.f3105v.m3418p();
            }
            if (!isAttachedToWindow()) {
                this.f3105v = null;
                return;
            }
            try {
                Display display = getDisplay();
                this.f3067P0 = display == null ? 0 : display.getRotation();
                C0710a c0710a2 = this.f3105v;
                if (c0710a2 != null) {
                    C0724d c0724dM3413k = c0710a2.m3413k(this.f3036A);
                    this.f3105v.m3399T(this);
                    ArrayList<C14100n> arrayList = this.f3098o0;
                    if (arrayList != null) {
                        Iterator<C14100n> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().m74266A(this);
                        }
                    }
                    if (c0724dM3413k != null) {
                        c0724dM3413k.m3604i(this);
                    }
                    this.f3113z = this.f3036A;
                }
                m3312R();
                C0707i c0707i = this.f3049G0;
                if (c0707i != null) {
                    if (this.f3071R0) {
                        post(new RunnableC0699a());
                        return;
                    } else {
                        c0707i.m3361a();
                        return;
                    }
                }
                C0710a c0710a3 = this.f3105v;
                if (c0710a3 == null || (bVar = c0710a3.f3169c) == null || bVar.m3459x() != 4) {
                    return;
                }
                m3320Z();
                setState(EnumC0709k.SETUP);
                setState(EnumC0709k.MOVING);
            } catch (Exception e10) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e10);
            }
        } catch (Exception e11) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        C0710a.b bVar;
        int i10;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.f3067P0 = display.getRotation();
        }
        C0710a c0710a = this.f3105v;
        if (c0710a != null && (i10 = this.f3036A) != -1) {
            C0724d c0724dM3413k = c0710a.m3413k(i10);
            this.f3105v.m3399T(this);
            ArrayList<C14100n> arrayList = this.f3098o0;
            if (arrayList != null) {
                Iterator<C14100n> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().m74266A(this);
                }
            }
            if (c0724dM3413k != null) {
                c0724dM3413k.m3604i(this);
            }
            this.f3113z = this.f3036A;
        }
        m3312R();
        C0707i c0707i = this.f3049G0;
        if (c0707i != null) {
            if (this.f3071R0) {
                post(new RunnableC0701c());
                return;
            } else {
                c0707i.m3361a();
                return;
            }
        }
        C0710a c0710a2 = this.f3105v;
        if (c0710a2 == null || (bVar = c0710a2.f3169c) == null || bVar.m3459x() != 4) {
            return;
        }
        m3320Z();
        setState(EnumC0709k.SETUP);
        setState(EnumC0709k.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C0711b c0711bM3449B;
        int iM3481q;
        RectF rectFM3480p;
        C0710a c0710a = this.f3105v;
        if (c0710a != null && this.f3044E) {
            C0713d c0713d = c0710a.f3184r;
            if (c0713d != null) {
                c0713d.m3516g(motionEvent);
            }
            C0710a.b bVar = this.f3105v.f3169c;
            if (bVar != null && bVar.m3450C() && (c0711bM3449B = bVar.m3449B()) != null && ((motionEvent.getAction() != 0 || (rectFM3480p = c0711bM3449B.m3480p(this, new RectF())) == null || rectFM3480p.contains(motionEvent.getX(), motionEvent.getY())) && (iM3481q = c0711bM3449B.m3481q()) != -1)) {
                View view = this.f3081W0;
                if (view == null || view.getId() != iM3481q) {
                    this.f3081W0 = findViewById(iM3481q);
                }
                View view2 = this.f3081W0;
                if (view2 != null) {
                    this.f3079V0.set(view2.getLeft(), this.f3081W0.getTop(), this.f3081W0.getRight(), this.f3081W0.getBottom());
                    if (this.f3079V0.contains(motionEvent.getX(), motionEvent.getY()) && !m3308N(this.f3081W0.getLeft(), this.f3081W0.getTop(), this.f3081W0, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) throws Throwable {
        MotionLayout motionLayout;
        this.f3047F0 = true;
        try {
            if (this.f3105v == null) {
                super.onLayout(z10, i10, i11, i12, i13);
                this.f3047F0 = false;
                return;
            }
            motionLayout = this;
            int i14 = i12 - i10;
            int i15 = i13 - i11;
            try {
                if (motionLayout.f3088e0 != i14 || motionLayout.f3089f0 != i15) {
                    m3314T();
                    m3300F(true);
                }
                motionLayout.f3088e0 = i14;
                motionLayout.f3089f0 = i15;
                motionLayout.f3086c0 = i14;
                motionLayout.f3087d0 = i15;
                motionLayout.f3047F0 = false;
                return;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            motionLayout = this;
        }
        Throwable th4 = th;
        motionLayout.f3047F0 = false;
        throw th4;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.f3105v == null) {
            super.onMeasure(i10, i11);
            return;
        }
        boolean z10 = false;
        boolean z11 = (this.f3040C == i10 && this.f3042D == i11) ? false : true;
        if (this.f3077U0) {
            this.f3077U0 = false;
            m3312R();
            m3313S();
            z11 = true;
        }
        if (this.mDirtyHierarchy) {
            z11 = true;
        }
        this.f3040C = i10;
        this.f3042D = i11;
        int iM3385F = this.f3105v.m3385F();
        int iM3418p = this.f3105v.m3418p();
        if ((z11 || this.f3075T0.m3350f(iM3385F, iM3418p)) && this.f3113z != -1) {
            super.onMeasure(i10, i11);
            this.f3075T0.m3349e(this.mLayoutWidget, this.f3105v.m3413k(iM3385F), this.f3105v.m3413k(iM3418p));
            this.f3075T0.m3352h();
            this.f3075T0.m3353i(iM3385F, iM3418p);
        } else {
            if (z11) {
                super.onMeasure(i10, i11);
            }
            z10 = true;
        }
        if (this.f3108w0 || z10) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int iM71116Y = this.mLayoutWidget.m71116Y() + getPaddingLeft() + getPaddingRight();
            int iM71184z = this.mLayoutWidget.m71184z() + paddingTop;
            int i12 = this.f3039B0;
            if (i12 == Integer.MIN_VALUE || i12 == 0) {
                int i13 = this.f3110x0;
                iM71116Y = (int) (i13 + (this.f3043D0 * (this.f3114z0 - i13)));
                requestLayout();
            }
            int i14 = this.f3041C0;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                int i15 = this.f3112y0;
                iM71184z = (int) (i15 + (this.f3043D0 * (this.f3037A0 - i15)));
                requestLayout();
            }
            setMeasuredDimension(iM71116Y, iM71184z);
        }
        m3301G();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        C0710a.b bVar;
        C0711b c0711bM3449B;
        int iM3481q;
        C0710a c0710a = this.f3105v;
        if (c0710a == null || (bVar = c0710a.f3169c) == null || !bVar.m3450C()) {
            return;
        }
        int i13 = -1;
        if (!bVar.m3450C() || (c0711bM3449B = bVar.m3449B()) == null || (iM3481q = c0711bM3449B.m3481q()) == -1 || view.getId() == iM3481q) {
            if (c0710a.m3425w()) {
                C0711b c0711bM3449B2 = bVar.m3449B();
                if (c0711bM3449B2 != null && (c0711bM3449B2.m3469e() & 4) != 0) {
                    i13 = i11;
                }
                float f10 = this.f3052I;
                if ((f10 == 1.0f || f10 == LlmConfig.TEMPERATURE_MIN) && view.canScrollVertically(i13)) {
                    return;
                }
            }
            if (bVar.m3449B() != null && (bVar.m3449B().m3469e() & 1) != 0) {
                float fM3426x = c0710a.m3426x(i10, i11);
                float f11 = this.f3054J;
                if ((f11 <= LlmConfig.TEMPERATURE_MIN && fM3426x < LlmConfig.TEMPERATURE_MIN) || (f11 >= 1.0f && fM3426x > LlmConfig.TEMPERATURE_MIN)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new RunnableC0700b(view));
                    return;
                }
            }
            float f12 = this.f3052I;
            long nanoTime = getNanoTime();
            float f13 = i10;
            this.f3091h0 = f13;
            float f14 = i11;
            this.f3092i0 = f14;
            this.f3094k0 = (float) ((nanoTime - this.f3093j0) * 1.0E-9d);
            this.f3093j0 = nanoTime;
            c0710a.m3395P(f13, f14);
            if (f12 != this.f3052I) {
                iArr[0] = i10;
                iArr[1] = i11;
            }
            m3300F(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.f3090g0 = true;
        }
    }

    @Override // androidx.core.view.InterfaceC0783h0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (this.f3090g0 || i10 != 0 || i11 != 0) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
        this.f3090g0 = false;
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        this.f3093j0 = getNanoTime();
        this.f3094k0 = LlmConfig.TEMPERATURE_MIN;
        this.f3091h0 = LlmConfig.TEMPERATURE_MIN;
        this.f3092i0 = LlmConfig.TEMPERATURE_MIN;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        C0710a c0710a = this.f3105v;
        if (c0710a != null) {
            c0710a.m3402W(isRtl());
        }
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        C0710a.b bVar;
        C0710a c0710a = this.f3105v;
        return (c0710a == null || (bVar = c0710a.f3169c) == null || bVar.m3449B() == null || (this.f3105v.f3169c.m3449B().m3469e() & 2) != 0) ? false : true;
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public void onStopNestedScroll(View view, int i10) {
        C0710a c0710a = this.f3105v;
        if (c0710a != null) {
            float f10 = this.f3094k0;
            if (f10 == LlmConfig.TEMPERATURE_MIN) {
                return;
            }
            c0710a.m3396Q(this.f3091h0 / f10, this.f3092i0 / f10);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C0710a c0710a = this.f3105v;
        if (c0710a == null || !this.f3044E || !c0710a.m3406b0()) {
            return super.onTouchEvent(motionEvent);
        }
        C0710a.b bVar = this.f3105v.f3169c;
        if (bVar != null && !bVar.m3450C()) {
            return super.onTouchEvent(motionEvent);
        }
        this.f3105v.m3397R(motionEvent, getCurrentState(), this);
        if (this.f3105v.f3169c.m3451D(4)) {
            return this.f3105v.f3169c.m3449B().m3482r();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof C14100n) {
            C14100n c14100n = (C14100n) view;
            if (this.f3099p0 == null) {
                this.f3099p0 = new CopyOnWriteArrayList<>();
            }
            this.f3099p0.add(c14100n);
            if (c14100n.m74273z()) {
                if (this.f3096m0 == null) {
                    this.f3096m0 = new ArrayList<>();
                }
                this.f3096m0.add(c14100n);
            }
            if (c14100n.m74272y()) {
                if (this.f3097n0 == null) {
                    this.f3097n0 = new ArrayList<>();
                }
                this.f3097n0.add(c14100n);
            }
            if (c14100n.m74271x()) {
                if (this.f3098o0 == null) {
                    this.f3098o0 = new ArrayList<>();
                }
                this.f3098o0.add(c14100n);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<C14100n> arrayList = this.f3096m0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<C14100n> arrayList2 = this.f3097n0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void parseLayoutDescription(int i10) {
        this.mConstraintLayoutSpec = null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        C0710a c0710a;
        C0710a.b bVar;
        if (!this.f3108w0 && this.f3036A == -1 && (c0710a = this.f3105v) != null && (bVar = c0710a.f3169c) != null) {
            int iM3461z = bVar.m3461z();
            if (iM3461z == 0) {
                return;
            }
            if (iM3461z == 2) {
                int childCount = getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    this.f3046F.get(getChildAt(i10)).m74262w();
                }
                return;
            }
        }
        super.requestLayout();
    }

    public void setDebugMode(int i10) {
        this.f3072S = i10;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z10) {
        this.f3071R0 = z10;
    }

    public void setInteractionEnabled(boolean z10) {
        this.f3044E = z10;
    }

    public void setInterpolatedProgress(float f10) {
        if (this.f3105v != null) {
            setState(EnumC0709k.MOVING);
            Interpolator interpolatorM3420r = this.f3105v.m3420r();
            if (interpolatorM3420r != null) {
                setProgress(interpolatorM3420r.getInterpolation(f10));
                return;
            }
        }
        setProgress(f10);
    }

    public void setOnHide(float f10) {
        ArrayList<C14100n> arrayList = this.f3097n0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f3097n0.get(i10).setProgress(f10);
            }
        }
    }

    public void setOnShow(float f10) {
        ArrayList<C14100n> arrayList = this.f3096m0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f3096m0.get(i10).setProgress(f10);
            }
        }
    }

    public void setProgress(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN || f10 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.f3049G0 == null) {
                this.f3049G0 = new C0707i();
            }
            this.f3049G0.m3365e(f10);
            return;
        }
        if (f10 <= LlmConfig.TEMPERATURE_MIN) {
            if (this.f3054J == 1.0f && this.f3036A == this.f3038B) {
                setState(EnumC0709k.MOVING);
            }
            this.f3036A = this.f3113z;
            if (this.f3054J == LlmConfig.TEMPERATURE_MIN) {
                setState(EnumC0709k.FINISHED);
            }
        } else if (f10 >= 1.0f) {
            if (this.f3054J == LlmConfig.TEMPERATURE_MIN && this.f3036A == this.f3113z) {
                setState(EnumC0709k.MOVING);
            }
            this.f3036A = this.f3038B;
            if (this.f3054J == 1.0f) {
                setState(EnumC0709k.FINISHED);
            }
        } else {
            this.f3036A = -1;
            setState(EnumC0709k.MOVING);
        }
        if (this.f3105v == null) {
            return;
        }
        this.f3060M = true;
        this.f3058L = f10;
        this.f3052I = f10;
        this.f3056K = -1L;
        this.f3048G = -1L;
        this.f3107w = null;
        this.f3062N = true;
        invalidate();
    }

    public void setScene(C0710a c0710a) {
        this.f3105v = c0710a;
        c0710a.m3402W(isRtl());
        m3314T();
    }

    public void setStartState(int i10) {
        if (isAttachedToWindow()) {
            this.f3036A = i10;
            return;
        }
        if (this.f3049G0 == null) {
            this.f3049G0 = new C0707i();
        }
        this.f3049G0.m3366f(i10);
        this.f3049G0.m3364d(i10);
    }

    public void setState(EnumC0709k enumC0709k) {
        EnumC0709k enumC0709k2 = EnumC0709k.FINISHED;
        if (enumC0709k == enumC0709k2 && this.f3036A == -1) {
            return;
        }
        EnumC0709k enumC0709k3 = this.f3073S0;
        this.f3073S0 = enumC0709k;
        EnumC0709k enumC0709k4 = EnumC0709k.MOVING;
        if (enumC0709k3 == enumC0709k4 && enumC0709k == enumC0709k4) {
            m3302H();
        }
        int iOrdinal = enumC0709k3.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 && enumC0709k == enumC0709k2) {
                m3303I();
                return;
            }
            return;
        }
        if (enumC0709k == enumC0709k4) {
            m3302H();
        }
        if (enumC0709k == enumC0709k2) {
            m3303I();
        }
    }

    public void setTransition(int i10) {
        float f10;
        if (this.f3105v != null) {
            C0710a.b transition = getTransition(i10);
            this.f3113z = transition.m3448A();
            this.f3038B = transition.m3460y();
            if (!isAttachedToWindow()) {
                if (this.f3049G0 == null) {
                    this.f3049G0 = new C0707i();
                }
                this.f3049G0.m3366f(this.f3113z);
                this.f3049G0.m3364d(this.f3038B);
                return;
            }
            int i11 = this.f3036A;
            int i12 = this.f3113z;
            float f11 = LlmConfig.TEMPERATURE_MIN;
            if (i11 == i12) {
                f10 = 0.0f;
            } else {
                f10 = i11 == this.f3038B ? 1.0f : Float.NaN;
            }
            this.f3105v.m3404Y(transition);
            this.f3075T0.m3349e(this.mLayoutWidget, this.f3105v.m3413k(this.f3113z), this.f3105v.m3413k(this.f3038B));
            m3314T();
            if (this.f3054J != f10) {
                if (f10 == LlmConfig.TEMPERATURE_MIN) {
                    m3299E(true);
                    this.f3105v.m3413k(this.f3113z).m3604i(this);
                } else if (f10 == 1.0f) {
                    m3299E(false);
                    this.f3105v.m3413k(this.f3038B).m3604i(this);
                }
            }
            if (!Float.isNaN(f10)) {
                f11 = f10;
            }
            this.f3054J = f11;
            if (!Float.isNaN(f10)) {
                setProgress(f10);
                return;
            }
            Log.v("MotionLayout", C14087a.m74075b() + " transitionToStart ");
            m3322b0();
        }
    }

    public void setTransitionDuration(int i10) {
        C0710a c0710a = this.f3105v;
        if (c0710a == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            c0710a.m3401V(i10);
        }
    }

    public void setTransitionListener(InterfaceC0708j interfaceC0708j) {
        this.f3066P = interfaceC0708j;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f3049G0 == null) {
            this.f3049G0 = new C0707i();
        }
        this.f3049G0.m3367g(bundle);
        if (isAttachedToWindow()) {
            this.f3049G0.m3361a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return C14087a.m74076c(context, this.f3113z) + "->" + C14087a.m74076c(context, this.f3038B) + " (pos:" + this.f3054J + " Dpos/Dt:" + this.f3111y;
    }

    /* JADX INFO: renamed from: y */
    public void m3329y(float f10) {
        C0710a c0710a = this.f3105v;
        if (c0710a == null) {
            return;
        }
        float f11 = this.f3054J;
        float f12 = this.f3052I;
        if (f11 != f12 && this.f3060M) {
            this.f3054J = f12;
        }
        float f13 = this.f3054J;
        if (f13 == f10) {
            return;
        }
        this.f3076U = false;
        this.f3058L = f10;
        this.f3050H = c0710a.m3417o() / 1000.0f;
        setProgress(this.f3058L);
        this.f3107w = null;
        this.f3109x = this.f3105v.m3420r();
        this.f3060M = false;
        this.f3048G = getNanoTime();
        this.f3062N = true;
        this.f3052I = f13;
        this.f3054J = f13;
        invalidate();
    }

    /* JADX INFO: renamed from: z */
    public final boolean m3330z(View view, MotionEvent motionEvent, float f10, float f11) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f10, f11);
            boolean zOnTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f10, -f11);
            return zOnTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(f10, f11);
        if (this.f3082X0 == null) {
            this.f3082X0 = new Matrix();
        }
        matrix.invert(this.f3082X0);
        motionEventObtain.transform(this.f3082X0);
        boolean zOnTouchEvent2 = view.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zOnTouchEvent2;
    }

    @Override // androidx.core.view.InterfaceC0779g0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i10, int i11, int i12) {
        setState(EnumC0709k.SETUP);
        this.f3036A = i10;
        this.f3113z = -1;
        this.f3038B = -1;
        C0723c c0723c = this.mConstraintLayoutSpec;
        if (c0723c != null) {
            c0723c.m3566d(i10, i11, i12);
            return;
        }
        C0710a c0710a = this.f3105v;
        if (c0710a != null) {
            c0710a.m3413k(i10).m3604i(this);
        }
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3109x = null;
        this.f3111y = LlmConfig.TEMPERATURE_MIN;
        this.f3113z = -1;
        this.f3036A = -1;
        this.f3038B = -1;
        this.f3040C = 0;
        this.f3042D = 0;
        this.f3044E = true;
        this.f3046F = new HashMap<>();
        this.f3048G = 0L;
        this.f3050H = 1.0f;
        this.f3052I = LlmConfig.TEMPERATURE_MIN;
        this.f3054J = LlmConfig.TEMPERATURE_MIN;
        this.f3058L = LlmConfig.TEMPERATURE_MIN;
        this.f3062N = false;
        this.f3064O = false;
        this.f3072S = 0;
        this.f3076U = false;
        this.f3078V = new C13808b();
        this.f3080W = new C0702d();
        this.f3085b0 = true;
        this.f3090g0 = false;
        this.f3095l0 = false;
        this.f3096m0 = null;
        this.f3097n0 = null;
        this.f3098o0 = null;
        this.f3099p0 = null;
        this.f3100q0 = 0;
        this.f3101r0 = -1L;
        this.f3102s0 = LlmConfig.TEMPERATURE_MIN;
        this.f3103t0 = 0;
        this.f3104u0 = LlmConfig.TEMPERATURE_MIN;
        this.f3106v0 = false;
        this.f3108w0 = false;
        this.f3045E0 = new C2087d();
        this.f3047F0 = false;
        this.f3051H0 = null;
        this.f3053I0 = null;
        this.f3055J0 = 0;
        this.f3057K0 = false;
        this.f3059L0 = 0;
        this.f3061M0 = new HashMap<>();
        this.f3069Q0 = new Rect();
        this.f3071R0 = false;
        this.f3073S0 = EnumC0709k.UNDEFINED;
        this.f3075T0 = new C0704f();
        this.f3077U0 = false;
        this.f3079V0 = new RectF();
        this.f3081W0 = null;
        this.f3082X0 = null;
        this.f3083Y0 = new ArrayList<>();
        m3309O(attributeSet);
    }

    public void setTransition(C0710a.b bVar) {
        this.f3105v.m3404Y(bVar);
        setState(EnumC0709k.SETUP);
        if (this.f3036A == this.f3105v.m3418p()) {
            this.f3054J = 1.0f;
            this.f3052I = 1.0f;
            this.f3058L = 1.0f;
        } else {
            this.f3054J = LlmConfig.TEMPERATURE_MIN;
            this.f3052I = LlmConfig.TEMPERATURE_MIN;
            this.f3058L = LlmConfig.TEMPERATURE_MIN;
        }
        this.f3056K = bVar.m3451D(1) ? -1L : getNanoTime();
        int iM3385F = this.f3105v.m3385F();
        int iM3418p = this.f3105v.m3418p();
        if (iM3385F == this.f3113z && iM3418p == this.f3038B) {
            return;
        }
        this.f3113z = iM3385F;
        this.f3038B = iM3418p;
        this.f3105v.m3403X(iM3385F, iM3418p);
        this.f3075T0.m3349e(this.mLayoutWidget, this.f3105v.m3413k(this.f3113z), this.f3105v.m3413k(this.f3038B));
        this.f3075T0.m3353i(this.f3113z, this.f3038B);
        this.f3075T0.m3352h();
        m3314T();
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3109x = null;
        this.f3111y = LlmConfig.TEMPERATURE_MIN;
        this.f3113z = -1;
        this.f3036A = -1;
        this.f3038B = -1;
        this.f3040C = 0;
        this.f3042D = 0;
        this.f3044E = true;
        this.f3046F = new HashMap<>();
        this.f3048G = 0L;
        this.f3050H = 1.0f;
        this.f3052I = LlmConfig.TEMPERATURE_MIN;
        this.f3054J = LlmConfig.TEMPERATURE_MIN;
        this.f3058L = LlmConfig.TEMPERATURE_MIN;
        this.f3062N = false;
        this.f3064O = false;
        this.f3072S = 0;
        this.f3076U = false;
        this.f3078V = new C13808b();
        this.f3080W = new C0702d();
        this.f3085b0 = true;
        this.f3090g0 = false;
        this.f3095l0 = false;
        this.f3096m0 = null;
        this.f3097n0 = null;
        this.f3098o0 = null;
        this.f3099p0 = null;
        this.f3100q0 = 0;
        this.f3101r0 = -1L;
        this.f3102s0 = LlmConfig.TEMPERATURE_MIN;
        this.f3103t0 = 0;
        this.f3104u0 = LlmConfig.TEMPERATURE_MIN;
        this.f3106v0 = false;
        this.f3108w0 = false;
        this.f3045E0 = new C2087d();
        this.f3047F0 = false;
        this.f3051H0 = null;
        this.f3053I0 = null;
        this.f3055J0 = 0;
        this.f3057K0 = false;
        this.f3059L0 = 0;
        this.f3061M0 = new HashMap<>();
        this.f3069Q0 = new Rect();
        this.f3071R0 = false;
        this.f3073S0 = EnumC0709k.UNDEFINED;
        this.f3075T0 = new C0704f();
        this.f3077U0 = false;
        this.f3079V0 = new RectF();
        this.f3081W0 = null;
        this.f3082X0 = null;
        this.f3083Y0 = new ArrayList<>();
        m3309O(attributeSet);
    }
}
