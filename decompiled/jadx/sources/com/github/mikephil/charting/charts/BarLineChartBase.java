package com.github.mikephil.charting.charts;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import com.github.mikephil.charting.data.Entry;
import com.zijun.voicelib.llm.LlmConfig;
import p412jb.C14810e;
import p412jb.C14813h;
import p412jb.C14814i;
import p436kb.AbstractC15274b;
import p479mb.C15942b;
import p479mb.C15943c;
import p494nb.InterfaceC16446b;
import p513ob.InterfaceC16734b;
import p557pb.AbstractViewOnTouchListenerC17445b;
import p557pb.C17444a;
import p557pb.InterfaceC17448e;
import p602rb.AbstractC18033d;
import p602rb.C18042m;
import p602rb.C18045p;
import sb.AbstractC18453i;
import sb.C18448d;
import sb.C18451g;
import sb.C18454j;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"RtlHardcoded"})
public abstract class BarLineChartBase<T extends AbstractC15274b<? extends InterfaceC16734b<? extends Entry>>> extends Chart<T> implements InterfaceC16446b {

    /* JADX INFO: renamed from: D */
    public int f41656D;

    /* JADX INFO: renamed from: E */
    public boolean f41657E;

    /* JADX INFO: renamed from: F */
    public boolean f41658F;

    /* JADX INFO: renamed from: G */
    public boolean f41659G;

    /* JADX INFO: renamed from: H */
    public boolean f41660H;

    /* JADX INFO: renamed from: I */
    public boolean f41661I;

    /* JADX INFO: renamed from: J */
    public boolean f41662J;

    /* JADX INFO: renamed from: K */
    public boolean f41663K;

    /* JADX INFO: renamed from: L */
    public boolean f41664L;

    /* JADX INFO: renamed from: M */
    public Paint f41665M;

    /* JADX INFO: renamed from: N */
    public Paint f41666N;

    /* JADX INFO: renamed from: O */
    public boolean f41667O;

    /* JADX INFO: renamed from: P */
    public boolean f41668P;

    /* JADX INFO: renamed from: Q */
    public boolean f41669Q;

    /* JADX INFO: renamed from: R */
    public float f41670R;

    /* JADX INFO: renamed from: S */
    public boolean f41671S;

    /* JADX INFO: renamed from: T */
    public C14814i f41672T;

    /* JADX INFO: renamed from: U */
    public C14814i f41673U;

    /* JADX INFO: renamed from: V */
    public C18045p f41674V;

    /* JADX INFO: renamed from: W */
    public C18045p f41675W;

    /* JADX INFO: renamed from: a0 */
    public C18451g f41676a0;

    /* JADX INFO: renamed from: b0 */
    public C18451g f41677b0;

    /* JADX INFO: renamed from: c0 */
    public C18042m f41678c0;

    /* JADX INFO: renamed from: d0 */
    public long f41679d0;

    /* JADX INFO: renamed from: e0 */
    public long f41680e0;

    /* JADX INFO: renamed from: f0 */
    public RectF f41681f0;

    /* JADX INFO: renamed from: g0 */
    public Matrix f41682g0;

    /* JADX INFO: renamed from: h0 */
    public Matrix f41683h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f41684i0;

    /* JADX INFO: renamed from: j0 */
    public float[] f41685j0;

    /* JADX INFO: renamed from: k0 */
    public C18448d f41686k0;

    /* JADX INFO: renamed from: l0 */
    public C18448d f41687l0;

    /* JADX INFO: renamed from: m0 */
    public float[] f41688m0;

    /* JADX INFO: renamed from: com.github.mikephil.charting.charts.BarLineChartBase$a */
    public static /* synthetic */ class C8524a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41689a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f41690b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f41691c;

        static {
            int[] iArr = new int[C14810e.e.values().length];
            f41691c = iArr;
            try {
                iArr[C14810e.e.VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41691c[C14810e.e.HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[C14810e.d.values().length];
            f41690b = iArr2;
            try {
                iArr2[C14810e.d.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41690b[C14810e.d.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41690b[C14810e.d.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr3 = new int[C14810e.f.values().length];
            f41689a = iArr3;
            try {
                iArr3[C14810e.f.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f41689a[C14810e.f.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public BarLineChartBase(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41656D = 100;
        this.f41657E = false;
        this.f41658F = false;
        this.f41659G = true;
        this.f41660H = true;
        this.f41661I = true;
        this.f41662J = true;
        this.f41663K = true;
        this.f41664L = true;
        this.f41667O = false;
        this.f41668P = false;
        this.f41669Q = false;
        this.f41670R = 15.0f;
        this.f41671S = false;
        this.f41679d0 = 0L;
        this.f41680e0 = 0L;
        this.f41681f0 = new RectF();
        this.f41682g0 = new Matrix();
        this.f41683h0 = new Matrix();
        this.f41684i0 = false;
        this.f41685j0 = new float[2];
        this.f41686k0 = C18448d.m89487b(0.0d, 0.0d);
        this.f41687l0 = C18448d.m89487b(0.0d, 0.0d);
        this.f41688m0 = new float[2];
    }

    /* JADX INFO: renamed from: A */
    public boolean m45009A() {
        return this.f41672T.m76844a0() || this.f41673U.m76844a0();
    }

    /* JADX INFO: renamed from: B */
    public boolean m45010B() {
        return this.f41669Q;
    }

    /* JADX INFO: renamed from: C */
    public boolean m45011C() {
        return this.f41659G;
    }

    /* JADX INFO: renamed from: D */
    public boolean m45012D() {
        return this.f41661I || this.f41662J;
    }

    /* JADX INFO: renamed from: E */
    public boolean m45013E() {
        return this.f41661I;
    }

    /* JADX INFO: renamed from: F */
    public boolean m45014F() {
        return this.f41662J;
    }

    /* JADX INFO: renamed from: G */
    public boolean m45015G() {
        return this.f41712r.m89580u();
    }

    /* JADX INFO: renamed from: H */
    public boolean m45016H() {
        return this.f41660H;
    }

    /* JADX INFO: renamed from: I */
    public boolean m45017I() {
        return this.f41658F;
    }

    /* JADX INFO: renamed from: J */
    public boolean m45018J() {
        return this.f41663K;
    }

    /* JADX INFO: renamed from: K */
    public boolean m45019K() {
        return this.f41664L;
    }

    /* JADX INFO: renamed from: L */
    public void m45020L() {
        this.f41677b0.mo89511i(this.f41673U.m76844a0());
        this.f41676a0.mo89511i(this.f41672T.m76844a0());
    }

    /* JADX INFO: renamed from: M */
    public void mo45021M() {
        if (this.f41695a) {
            Log.i("MPAndroidChart", "Preparing Value-Px Matrix, xmin: " + this.f41703i.f80592H + ", xmax: " + this.f41703i.f80591G + ", xdelta: " + this.f41703i.f80593I);
        }
        C18451g c18451g = this.f41677b0;
        C14813h c14813h = this.f41703i;
        float f10 = c14813h.f80592H;
        float f11 = c14813h.f80593I;
        C14814i c14814i = this.f41673U;
        c18451g.m89512j(f10, f11, c14814i.f80593I, c14814i.f80592H);
        C18451g c18451g2 = this.f41676a0;
        C14813h c14813h2 = this.f41703i;
        float f12 = c14813h2.f80592H;
        float f13 = c14813h2.f80593I;
        C14814i c14814i2 = this.f41672T;
        c18451g2.m89512j(f12, f13, c14814i2.f80593I, c14814i2.f80592H);
    }

    /* JADX INFO: renamed from: N */
    public void m45022N(float f10, float f11, float f12, float f13) {
        this.f41712r.m89559R(f10, f11, f12, -f13, this.f41682g0);
        this.f41712r.m89550I(this.f41682g0, this, false);
        mo45024f();
        postInvalidate();
    }

    @Override // p494nb.InterfaceC16446b
    /* JADX INFO: renamed from: c */
    public boolean mo45023c(C14814i.a aVar) {
        return getAxis(aVar).m76844a0();
    }

    @Override // android.view.View
    public void computeScroll() {
        AbstractViewOnTouchListenerC17445b abstractViewOnTouchListenerC17445b = this.f41707m;
        if (abstractViewOnTouchListenerC17445b instanceof C17444a) {
            ((C17444a) abstractViewOnTouchListenerC17445b).m85313f();
        }
    }

    @Override // com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: f */
    public void mo45024f() {
        if (!this.f41684i0) {
            m45027w(this.f41681f0);
            RectF rectF = this.f41681f0;
            float fM76836S = rectF.left + LlmConfig.TEMPERATURE_MIN;
            float f10 = rectF.top + LlmConfig.TEMPERATURE_MIN;
            float fM76836S2 = rectF.right + LlmConfig.TEMPERATURE_MIN;
            float f11 = rectF.bottom + LlmConfig.TEMPERATURE_MIN;
            if (this.f41672T.m76845b0()) {
                fM76836S += this.f41672T.m76836S(this.f41674V.m87908c());
            }
            if (this.f41673U.m76845b0()) {
                fM76836S2 += this.f41673U.m76836S(this.f41675W.m87908c());
            }
            if (this.f41703i.m76789f() && this.f41703i.m76783z()) {
                C14813h c14813h = this.f41703i;
                float fM76788e = c14813h.f80691M + c14813h.m76788e();
                if (this.f41703i.m76828O() == C14813h.a.BOTTOM) {
                    f11 += fM76788e;
                } else if (this.f41703i.m76828O() == C14813h.a.TOP) {
                    f10 += fM76788e;
                } else if (this.f41703i.m76828O() == C14813h.a.BOTH_SIDED) {
                    f11 += fM76788e;
                    f10 += fM76788e;
                }
            }
            float extraTopOffset = f10 + getExtraTopOffset();
            float extraRightOffset = fM76836S2 + getExtraRightOffset();
            float extraBottomOffset = f11 + getExtraBottomOffset();
            float extraLeftOffset = fM76836S + getExtraLeftOffset();
            float fM89520e = AbstractC18453i.m89520e(this.f41670R);
            this.f41712r.m89551J(Math.max(fM89520e, extraLeftOffset), Math.max(fM89520e, extraTopOffset), Math.max(fM89520e, extraRightOffset), Math.max(fM89520e, extraBottomOffset));
            if (this.f41695a) {
                Log.i("MPAndroidChart", "offsetLeft: " + extraLeftOffset + ", offsetTop: " + extraTopOffset + ", offsetRight: " + extraRightOffset + ", offsetBottom: " + extraBottomOffset);
                StringBuilder sb2 = new StringBuilder("Content: ");
                sb2.append(this.f41712r.m89574o().toString());
                Log.i("MPAndroidChart", sb2.toString());
            }
        }
        m45020L();
        mo45021M();
    }

    public C14814i getAxis(C14814i.a aVar) {
        return aVar == C14814i.a.LEFT ? this.f41672T : this.f41673U;
    }

    public C14814i getAxisLeft() {
        return this.f41672T;
    }

    public C14814i getAxisRight() {
        return this.f41673U;
    }

    @Override // com.github.mikephil.charting.charts.Chart, p494nb.InterfaceC16447c, p494nb.InterfaceC16446b
    public /* bridge */ /* synthetic */ AbstractC15274b getData() {
        return (AbstractC15274b) super.getData();
    }

    public InterfaceC17448e getDrawListener() {
        return null;
    }

    @Override // p494nb.InterfaceC16446b
    public float getHighestVisibleX() {
        getTransformer(C14814i.a.LEFT).m89507e(this.f41712r.m89568i(), this.f41712r.m89565f(), this.f41687l0);
        return (float) Math.min(this.f41703i.f80591G, this.f41687l0.f94074c);
    }

    @Override // p494nb.InterfaceC16446b
    public float getLowestVisibleX() {
        getTransformer(C14814i.a.LEFT).m89507e(this.f41712r.m89567h(), this.f41712r.m89565f(), this.f41686k0);
        return (float) Math.max(this.f41703i.f80592H, this.f41686k0.f94074c);
    }

    @Override // com.github.mikephil.charting.charts.Chart, p494nb.InterfaceC16447c
    public int getMaxVisibleCount() {
        return this.f41656D;
    }

    public float getMinOffset() {
        return this.f41670R;
    }

    @Override // com.github.mikephil.charting.charts.Chart
    public Paint getPaint(int i10) {
        Paint paint = super.getPaint(i10);
        if (paint != null) {
            return paint;
        }
        if (i10 != 4) {
            return null;
        }
        return this.f41665M;
    }

    public C18045p getRendererLeftYAxis() {
        return this.f41674V;
    }

    public C18045p getRendererRightYAxis() {
        return this.f41675W;
    }

    public C18042m getRendererXAxis() {
        return this.f41678c0;
    }

    @Override // android.view.View
    public float getScaleX() {
        C18454j c18454j = this.f41712r;
        if (c18454j == null) {
            return 1.0f;
        }
        return c18454j.m89576q();
    }

    @Override // android.view.View
    public float getScaleY() {
        C18454j c18454j = this.f41712r;
        if (c18454j == null) {
            return 1.0f;
        }
        return c18454j.m89577r();
    }

    @Override // p494nb.InterfaceC16446b
    public C18451g getTransformer(C14814i.a aVar) {
        return aVar == C14814i.a.LEFT ? this.f41676a0 : this.f41677b0;
    }

    public float getVisibleXRange() {
        return Math.abs(getHighestVisibleX() - getLowestVisibleX());
    }

    @Override // com.github.mikephil.charting.charts.Chart, p494nb.InterfaceC16447c
    public float getYChartMax() {
        return Math.max(this.f41672T.f80591G, this.f41673U.f80591G);
    }

    @Override // com.github.mikephil.charting.charts.Chart, p494nb.InterfaceC16447c
    public float getYChartMin() {
        return Math.min(this.f41672T.f80592H, this.f41673U.f80592H);
    }

    @Override // com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: m */
    public void mo45007m() {
        super.mo45007m();
        this.f41672T = new C14814i(C14814i.a.LEFT);
        this.f41673U = new C14814i(C14814i.a.RIGHT);
        this.f41676a0 = new C18451g(this.f41712r);
        this.f41677b0 = new C18451g(this.f41712r);
        this.f41674V = new C18045p(this.f41712r, this.f41672T, this.f41676a0);
        this.f41675W = new C18045p(this.f41712r, this.f41673U, this.f41677b0);
        this.f41678c0 = new C18042m(this.f41712r, this.f41703i, this.f41676a0);
        setHighlighter(new C15942b(this));
        this.f41707m = new C17444a(this, this.f41712r.m89575p(), 3.0f);
        Paint paint = new Paint();
        this.f41665M = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f41665M.setColor(Color.rgb(240, 240, 240));
        Paint paint2 = new Paint();
        this.f41666N = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f41666N.setColor(-16777216);
        this.f41666N.setStrokeWidth(AbstractC18453i.m89520e(1.0f));
    }

    @Override // com.github.mikephil.charting.charts.Chart, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f41696b == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m45028x(canvas);
        if (this.f41657E) {
            m45026u();
        }
        if (this.f41672T.m76789f()) {
            C18045p c18045p = this.f41674V;
            C14814i c14814i = this.f41672T;
            c18045p.mo87906a(c14814i.f80592H, c14814i.f80591G, c14814i.m76844a0());
        }
        if (this.f41673U.m76789f()) {
            C18045p c18045p2 = this.f41675W;
            C14814i c14814i2 = this.f41673U;
            c18045p2.mo87906a(c14814i2.f80592H, c14814i2.f80591G, c14814i2.m76844a0());
        }
        if (this.f41703i.m76789f()) {
            C18042m c18042m = this.f41678c0;
            C14813h c14813h = this.f41703i;
            c18042m.mo87906a(c14813h.f80592H, c14813h.f80591G, false);
        }
        this.f41678c0.mo87967j(canvas);
        this.f41674V.mo87979j(canvas);
        this.f41675W.mo87979j(canvas);
        if (this.f41703i.m76781x()) {
            this.f41678c0.m87968k(canvas);
        }
        if (this.f41672T.m76781x()) {
            this.f41674V.m87980k(canvas);
        }
        if (this.f41673U.m76781x()) {
            this.f41675W.m87980k(canvas);
        }
        if (this.f41703i.m76789f() && this.f41703i.m76753A()) {
            this.f41678c0.mo87971n(canvas);
        }
        if (this.f41672T.m76789f() && this.f41672T.m76753A()) {
            this.f41674V.mo87981l(canvas);
        }
        if (this.f41673U.m76789f() && this.f41673U.m76753A()) {
            this.f41675W.mo87981l(canvas);
        }
        int iSave = canvas.save();
        canvas.clipRect(this.f41712r.m89574o());
        this.f41710p.mo87909b(canvas);
        if (!this.f41703i.m76781x()) {
            this.f41678c0.m87968k(canvas);
        }
        if (!this.f41672T.m76781x()) {
            this.f41674V.m87980k(canvas);
        }
        if (!this.f41673U.m76781x()) {
            this.f41675W.m87980k(canvas);
        }
        if (m45042t()) {
            this.f41710p.mo87911d(canvas, this.f41719y);
        }
        canvas.restoreToCount(iSave);
        this.f41710p.mo87910c(canvas);
        if (this.f41703i.m76789f() && !this.f41703i.m76753A()) {
            this.f41678c0.mo87971n(canvas);
        }
        if (this.f41672T.m76789f() && !this.f41672T.m76753A()) {
            this.f41674V.mo87981l(canvas);
        }
        if (this.f41673U.m76789f() && !this.f41673U.m76753A()) {
            this.f41675W.mo87981l(canvas);
        }
        this.f41678c0.mo87966i(canvas);
        this.f41674V.mo87978i(canvas);
        this.f41675W.mo87978i(canvas);
        if (m45010B()) {
            int iSave2 = canvas.save();
            canvas.clipRect(this.f41712r.m89574o());
            this.f41710p.mo87912e(canvas);
            canvas.restoreToCount(iSave2);
        } else {
            this.f41710p.mo87912e(canvas);
        }
        this.f41709o.m87927e(canvas);
        m45033h(canvas);
        m45034i(canvas);
        if (this.f41695a) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            long j10 = this.f41679d0 + jCurrentTimeMillis2;
            this.f41679d0 = j10;
            long j11 = this.f41680e0 + 1;
            this.f41680e0 = j11;
            Log.i("MPAndroidChart", "Drawtime: " + jCurrentTimeMillis2 + " ms, average: " + (j10 / j11) + " ms, cycles: " + this.f41680e0);
        }
    }

    @Override // com.github.mikephil.charting.charts.Chart, android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        float[] fArr = this.f41688m0;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        if (this.f41671S) {
            fArr[0] = this.f41712r.m89567h();
            this.f41688m0[1] = this.f41712r.m89569j();
            getTransformer(C14814i.a.LEFT).m89509g(this.f41688m0);
        }
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f41671S) {
            getTransformer(C14814i.a.LEFT).m89510h(this.f41688m0);
            this.f41712r.m89564e(this.f41688m0, this);
        } else {
            C18454j c18454j = this.f41712r;
            c18454j.m89550I(c18454j.m89575p(), this, true);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        AbstractViewOnTouchListenerC17445b abstractViewOnTouchListenerC17445b = this.f41707m;
        if (abstractViewOnTouchListenerC17445b == null || this.f41696b == 0 || !this.f41704j) {
            return false;
        }
        return abstractViewOnTouchListenerC17445b.onTouch(this, motionEvent);
    }

    @Override // com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: q */
    public void mo45025q() {
        T t10 = this.f41696b;
        boolean z10 = this.f41695a;
        if (t10 == 0) {
            if (z10) {
                Log.i("MPAndroidChart", "Preparing... DATA NOT SET.");
                return;
            }
            return;
        }
        if (z10) {
            Log.i("MPAndroidChart", "Preparing...");
        }
        AbstractC18033d abstractC18033d = this.f41710p;
        if (abstractC18033d != null) {
            abstractC18033d.mo87913f();
        }
        mo45008v();
        C18045p c18045p = this.f41674V;
        C14814i c14814i = this.f41672T;
        c18045p.mo87906a(c14814i.f80592H, c14814i.f80591G, c14814i.m76844a0());
        C18045p c18045p2 = this.f41675W;
        C14814i c14814i2 = this.f41673U;
        c18045p2.mo87906a(c14814i2.f80592H, c14814i2.f80591G, c14814i2.m76844a0());
        C18042m c18042m = this.f41678c0;
        C14813h c14813h = this.f41703i;
        c18042m.mo87906a(c14813h.f80592H, c14813h.f80591G, false);
        if (this.f41706l != null) {
            this.f41709o.m87923a(this.f41696b);
        }
        mo45024f();
    }

    public void setAutoScaleMinMaxEnabled(boolean z10) {
        this.f41657E = z10;
    }

    public void setBorderColor(int i10) {
        this.f41666N.setColor(i10);
    }

    public void setBorderWidth(float f10) {
        this.f41666N.setStrokeWidth(AbstractC18453i.m89520e(f10));
    }

    public void setClipValuesToContent(boolean z10) {
        this.f41669Q = z10;
    }

    public void setDoubleTapToZoomEnabled(boolean z10) {
        this.f41659G = z10;
    }

    public void setDragEnabled(boolean z10) {
        this.f41661I = z10;
        this.f41662J = z10;
    }

    public void setDragOffsetX(float f10) {
        this.f41712r.m89553L(f10);
    }

    public void setDragOffsetY(float f10) {
        this.f41712r.m89554M(f10);
    }

    public void setDragXEnabled(boolean z10) {
        this.f41661I = z10;
    }

    public void setDragYEnabled(boolean z10) {
        this.f41662J = z10;
    }

    public void setDrawBorders(boolean z10) {
        this.f41668P = z10;
    }

    public void setDrawGridBackground(boolean z10) {
        this.f41667O = z10;
    }

    public void setGridBackgroundColor(int i10) {
        this.f41665M.setColor(i10);
    }

    public void setHighlightPerDragEnabled(boolean z10) {
        this.f41660H = z10;
    }

    public void setKeepPositionOnRotation(boolean z10) {
        this.f41671S = z10;
    }

    public void setMaxVisibleValueCount(int i10) {
        this.f41656D = i10;
    }

    public void setMinOffset(float f10) {
        this.f41670R = f10;
    }

    public void setOnDrawListener(InterfaceC17448e interfaceC17448e) {
    }

    public void setPinchZoom(boolean z10) {
        this.f41658F = z10;
    }

    public void setRendererLeftYAxis(C18045p c18045p) {
        this.f41674V = c18045p;
    }

    public void setRendererRightYAxis(C18045p c18045p) {
        this.f41675W = c18045p;
    }

    public void setScaleEnabled(boolean z10) {
        this.f41663K = z10;
        this.f41664L = z10;
    }

    public void setScaleXEnabled(boolean z10) {
        this.f41663K = z10;
    }

    public void setScaleYEnabled(boolean z10) {
        this.f41664L = z10;
    }

    public void setVisibleXRangeMaximum(float f10) {
        this.f41712r.m89557P(this.f41703i.f80593I / f10);
    }

    public void setVisibleXRangeMinimum(float f10) {
        this.f41712r.m89555N(this.f41703i.f80593I / f10);
    }

    public void setXAxisRenderer(C18042m c18042m) {
        this.f41678c0 = c18042m;
    }

    /* JADX INFO: renamed from: u */
    public void m45026u() {
        ((AbstractC15274b) this.f41696b).m79068d(getLowestVisibleX(), getHighestVisibleX());
        this.f41703i.mo76766i(((AbstractC15274b) this.f41696b).m79079o(), ((AbstractC15274b) this.f41696b).m79078n());
        if (this.f41672T.m76789f()) {
            C14814i c14814i = this.f41672T;
            AbstractC15274b abstractC15274b = (AbstractC15274b) this.f41696b;
            C14814i.a aVar = C14814i.a.LEFT;
            c14814i.mo76766i(abstractC15274b.m79083s(aVar), ((AbstractC15274b) this.f41696b).m79081q(aVar));
        }
        if (this.f41673U.m76789f()) {
            C14814i c14814i2 = this.f41673U;
            AbstractC15274b abstractC15274b2 = (AbstractC15274b) this.f41696b;
            C14814i.a aVar2 = C14814i.a.RIGHT;
            c14814i2.mo76766i(abstractC15274b2.m79083s(aVar2), ((AbstractC15274b) this.f41696b).m79081q(aVar2));
        }
        mo45024f();
    }

    /* JADX INFO: renamed from: v */
    public void mo45008v() {
        this.f41703i.mo76766i(((AbstractC15274b) this.f41696b).m79079o(), ((AbstractC15274b) this.f41696b).m79078n());
        C14814i c14814i = this.f41672T;
        AbstractC15274b abstractC15274b = (AbstractC15274b) this.f41696b;
        C14814i.a aVar = C14814i.a.LEFT;
        c14814i.mo76766i(abstractC15274b.m79083s(aVar), ((AbstractC15274b) this.f41696b).m79081q(aVar));
        C14814i c14814i2 = this.f41673U;
        AbstractC15274b abstractC15274b2 = (AbstractC15274b) this.f41696b;
        C14814i.a aVar2 = C14814i.a.RIGHT;
        c14814i2.mo76766i(abstractC15274b2.m79083s(aVar2), ((AbstractC15274b) this.f41696b).m79081q(aVar2));
    }

    /* JADX INFO: renamed from: w */
    public void m45027w(RectF rectF) {
        rectF.left = LlmConfig.TEMPERATURE_MIN;
        rectF.right = LlmConfig.TEMPERATURE_MIN;
        rectF.top = LlmConfig.TEMPERATURE_MIN;
        rectF.bottom = LlmConfig.TEMPERATURE_MIN;
        C14810e c14810e = this.f41706l;
        if (c14810e == null || !c14810e.m76789f() || this.f41706l.m76798D()) {
            return;
        }
        int i10 = C8524a.f41691c[this.f41706l.m76818y().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            int i11 = C8524a.f41689a[this.f41706l.m76795A().ordinal()];
            if (i11 == 1) {
                rectF.top += Math.min(this.f41706l.f80646y, this.f41712r.m89571l() * this.f41706l.m76815v()) + this.f41706l.m76788e();
                return;
            } else {
                if (i11 != 2) {
                    return;
                }
                rectF.bottom += Math.min(this.f41706l.f80646y, this.f41712r.m89571l() * this.f41706l.m76815v()) + this.f41706l.m76788e();
                return;
            }
        }
        int i12 = C8524a.f41690b[this.f41706l.m76814u().ordinal()];
        if (i12 == 1) {
            rectF.left += Math.min(this.f41706l.f80645x, this.f41712r.m89572m() * this.f41706l.m76815v()) + this.f41706l.m76787d();
            return;
        }
        if (i12 == 2) {
            rectF.right += Math.min(this.f41706l.f80645x, this.f41712r.m89572m() * this.f41706l.m76815v()) + this.f41706l.m76787d();
            return;
        }
        if (i12 != 3) {
            return;
        }
        int i13 = C8524a.f41689a[this.f41706l.m76795A().ordinal()];
        if (i13 == 1) {
            rectF.top += Math.min(this.f41706l.f80646y, this.f41712r.m89571l() * this.f41706l.m76815v()) + this.f41706l.m76788e();
        } else {
            if (i13 != 2) {
                return;
            }
            rectF.bottom += Math.min(this.f41706l.f80646y, this.f41712r.m89571l() * this.f41706l.m76815v()) + this.f41706l.m76788e();
        }
    }

    /* JADX INFO: renamed from: x */
    public void m45028x(Canvas canvas) {
        if (this.f41667O) {
            canvas.drawRect(this.f41712r.m89574o(), this.f41665M);
        }
        if (this.f41668P) {
            canvas.drawRect(this.f41712r.m89574o(), this.f41666N);
        }
    }

    /* JADX INFO: renamed from: y */
    public InterfaceC16734b m45029y(float f10, float f11) {
        C15943c c15943cMo45006k = mo45006k(f10, f11);
        if (c15943cMo45006k != null) {
            return (InterfaceC16734b) ((AbstractC15274b) this.f41696b).mo79069e(c15943cMo45006k.m81450c());
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public boolean m45030z() {
        return this.f41712r.m89579t();
    }

    public BarLineChartBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41656D = 100;
        this.f41657E = false;
        this.f41658F = false;
        this.f41659G = true;
        this.f41660H = true;
        this.f41661I = true;
        this.f41662J = true;
        this.f41663K = true;
        this.f41664L = true;
        this.f41667O = false;
        this.f41668P = false;
        this.f41669Q = false;
        this.f41670R = 15.0f;
        this.f41671S = false;
        this.f41679d0 = 0L;
        this.f41680e0 = 0L;
        this.f41681f0 = new RectF();
        this.f41682g0 = new Matrix();
        this.f41683h0 = new Matrix();
        this.f41684i0 = false;
        this.f41685j0 = new float[2];
        this.f41686k0 = C18448d.m89487b(0.0d, 0.0d);
        this.f41687l0 = C18448d.m89487b(0.0d, 0.0d);
        this.f41688m0 = new float[2];
    }

    public BarLineChartBase(Context context) {
        super(context);
        this.f41656D = 100;
        this.f41657E = false;
        this.f41658F = false;
        this.f41659G = true;
        this.f41660H = true;
        this.f41661I = true;
        this.f41662J = true;
        this.f41663K = true;
        this.f41664L = true;
        this.f41667O = false;
        this.f41668P = false;
        this.f41669Q = false;
        this.f41670R = 15.0f;
        this.f41671S = false;
        this.f41679d0 = 0L;
        this.f41680e0 = 0L;
        this.f41681f0 = new RectF();
        this.f41682g0 = new Matrix();
        this.f41683h0 = new Matrix();
        this.f41684i0 = false;
        this.f41685j0 = new float[2];
        this.f41686k0 = C18448d.m89487b(0.0d, 0.0d);
        this.f41687l0 = C18448d.m89487b(0.0d, 0.0d);
        this.f41688m0 = new float[2];
    }
}
