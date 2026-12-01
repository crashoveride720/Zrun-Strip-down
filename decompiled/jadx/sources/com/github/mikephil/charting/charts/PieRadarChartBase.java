package com.github.mikephil.charting.charts;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import com.github.mikephil.charting.data.Entry;
import com.zijun.voicelib.llm.LlmConfig;
import p412jb.C14810e;
import p412jb.C14813h;
import p436kb.AbstractC15278f;
import p513ob.InterfaceC16736d;
import p557pb.AbstractViewOnTouchListenerC17445b;
import p557pb.C17449f;
import sb.AbstractC18453i;
import sb.C18449e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PieRadarChartBase<T extends AbstractC15278f<? extends InterfaceC16736d<? extends Entry>>> extends Chart<T> {

    /* JADX INFO: renamed from: D */
    public float f41738D;

    /* JADX INFO: renamed from: E */
    public float f41739E;

    /* JADX INFO: renamed from: F */
    public boolean f41740F;

    /* JADX INFO: renamed from: G */
    public float f41741G;

    /* JADX INFO: renamed from: com.github.mikephil.charting.charts.PieRadarChartBase$a */
    public static /* synthetic */ class C8526a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41742a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f41743b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f41744c;

        static {
            int[] iArr = new int[C14810e.e.values().length];
            f41744c = iArr;
            try {
                iArr[C14810e.e.VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41744c[C14810e.e.HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[C14810e.d.values().length];
            f41743b = iArr2;
            try {
                iArr2[C14810e.d.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41743b[C14810e.d.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41743b[C14810e.d.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr3 = new int[C14810e.f.values().length];
            f41742a = iArr3;
            try {
                iArr3[C14810e.f.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f41742a[C14810e.f.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public PieRadarChartBase(Context context) {
        super(context);
        this.f41738D = 270.0f;
        this.f41739E = 270.0f;
        this.f41740F = true;
        this.f41741G = LlmConfig.TEMPERATURE_MIN;
    }

    @Override // android.view.View
    public void computeScroll() {
        AbstractViewOnTouchListenerC17445b abstractViewOnTouchListenerC17445b = this.f41707m;
        if (abstractViewOnTouchListenerC17445b instanceof C17449f) {
            ((C17449f) abstractViewOnTouchListenerC17445b).m85327g();
        }
    }

    @Override // com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: f */
    public void mo45024f() {
        float requiredBaseOffset;
        float requiredBaseOffset2;
        float requiredBaseOffset3;
        float fM89520e;
        float f10;
        float f11;
        float fMin;
        C14810e c14810e = this.f41706l;
        float requiredBaseOffset4 = LlmConfig.TEMPERATURE_MIN;
        if (c14810e == null || !c14810e.m76789f() || this.f41706l.m76798D()) {
            requiredBaseOffset = 0.0f;
            requiredBaseOffset2 = 0.0f;
            requiredBaseOffset3 = 0.0f;
        } else {
            float fMin2 = Math.min(this.f41706l.f80645x, this.f41712r.m89572m() * this.f41706l.m76815v());
            int i10 = C8526a.f41744c[this.f41706l.m76818y().ordinal()];
            if (i10 != 1) {
                if (i10 == 2 && (this.f41706l.m76795A() == C14810e.f.TOP || this.f41706l.m76795A() == C14810e.f.BOTTOM)) {
                    fMin = Math.min(this.f41706l.f80646y + getRequiredLegendOffset(), this.f41712r.m89571l() * this.f41706l.m76815v());
                    int i11 = C8526a.f41742a[this.f41706l.m76795A().ordinal()];
                    if (i11 == 1) {
                        f11 = fMin;
                        fM89520e = 0.0f;
                        f10 = 0.0f;
                    } else if (i11 == 2) {
                        f10 = fMin;
                        fM89520e = 0.0f;
                        f11 = 0.0f;
                    }
                }
                fM89520e = 0.0f;
                f10 = 0.0f;
                f11 = f10;
            } else {
                if (this.f41706l.m76814u() != C14810e.d.LEFT && this.f41706l.m76814u() != C14810e.d.RIGHT) {
                    fM89520e = 0.0f;
                } else if (this.f41706l.m76795A() == C14810e.f.CENTER) {
                    fM89520e = fMin2 + AbstractC18453i.m89520e(13.0f);
                } else {
                    fM89520e = fMin2 + AbstractC18453i.m89520e(8.0f);
                    C14810e c14810e2 = this.f41706l;
                    float f12 = c14810e2.f80646y + c14810e2.f80647z;
                    C18449e center = getCenter();
                    float width = this.f41706l.m76814u() == C14810e.d.RIGHT ? (getWidth() - fM89520e) + 15.0f : fM89520e - 15.0f;
                    float f13 = f12 + 15.0f;
                    float fM45053v = m45053v(width, f13);
                    C18449e c18449eM45055x = m45055x(center, getRadius(), m45054w(width, f13));
                    float fM45053v2 = m45053v(c18449eM45055x.f94078c, c18449eM45055x.f94079d);
                    float fM89520e2 = AbstractC18453i.m89520e(5.0f);
                    if (f13 < center.f94079d || getHeight() - fM89520e <= getWidth()) {
                        fM89520e = fM45053v < fM45053v2 ? fM89520e2 + (fM45053v2 - fM45053v) : 0.0f;
                    }
                    C18449e.m89492f(center);
                    C18449e.m89492f(c18449eM45055x);
                }
                int i12 = C8526a.f41743b[this.f41706l.m76814u().ordinal()];
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 == 3) {
                            int i13 = C8526a.f41742a[this.f41706l.m76795A().ordinal()];
                            if (i13 == 1) {
                                fMin = Math.min(this.f41706l.f80646y, this.f41712r.m89571l() * this.f41706l.m76815v());
                                f11 = fMin;
                                fM89520e = 0.0f;
                                f10 = 0.0f;
                            } else if (i13 == 2) {
                                fMin = Math.min(this.f41706l.f80646y, this.f41712r.m89571l() * this.f41706l.m76815v());
                                f10 = fMin;
                                fM89520e = 0.0f;
                                f11 = 0.0f;
                            }
                        }
                        fM89520e = 0.0f;
                        f10 = 0.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    f11 = f10;
                } else {
                    f10 = 0.0f;
                    f11 = 0.0f;
                    requiredBaseOffset4 = fM89520e;
                    fM89520e = 0.0f;
                }
            }
            requiredBaseOffset4 += getRequiredBaseOffset();
            requiredBaseOffset = fM89520e + getRequiredBaseOffset();
            requiredBaseOffset3 = f11 + getRequiredBaseOffset();
            requiredBaseOffset2 = f10 + getRequiredBaseOffset();
        }
        float fM89520e3 = AbstractC18453i.m89520e(this.f41741G);
        if (this instanceof RadarChart) {
            C14813h xAxis = getXAxis();
            if (xAxis.m76789f() && xAxis.m76783z()) {
                fM89520e3 = Math.max(fM89520e3, xAxis.f80690L);
            }
        }
        float extraTopOffset = requiredBaseOffset3 + getExtraTopOffset();
        float extraRightOffset = requiredBaseOffset + getExtraRightOffset();
        float extraBottomOffset = requiredBaseOffset2 + getExtraBottomOffset();
        float fMax = Math.max(fM89520e3, requiredBaseOffset4 + getExtraLeftOffset());
        float fMax2 = Math.max(fM89520e3, extraTopOffset);
        float fMax3 = Math.max(fM89520e3, extraRightOffset);
        float fMax4 = Math.max(fM89520e3, Math.max(getRequiredBaseOffset(), extraBottomOffset));
        this.f41712r.m89551J(fMax, fMax2, fMax3, fMax4);
        if (this.f41695a) {
            Log.i("MPAndroidChart", "offsetLeft: " + fMax + ", offsetTop: " + fMax2 + ", offsetRight: " + fMax3 + ", offsetBottom: " + fMax4);
        }
    }

    public float getDiameter() {
        RectF rectFM89574o = this.f41712r.m89574o();
        rectFM89574o.left += getExtraLeftOffset();
        rectFM89574o.top += getExtraTopOffset();
        rectFM89574o.right -= getExtraRightOffset();
        rectFM89574o.bottom -= getExtraBottomOffset();
        return Math.min(rectFM89574o.width(), rectFM89574o.height());
    }

    public abstract int getIndexForAngle(float f10);

    @Override // com.github.mikephil.charting.charts.Chart, p494nb.InterfaceC16447c
    public int getMaxVisibleCount() {
        return this.f41696b.m79073i();
    }

    public float getMinOffset() {
        return this.f41741G;
    }

    public abstract float getRadius();

    public float getRawRotationAngle() {
        return this.f41739E;
    }

    public abstract float getRequiredBaseOffset();

    public abstract float getRequiredLegendOffset();

    public float getRotationAngle() {
        return this.f41738D;
    }

    @Override // com.github.mikephil.charting.charts.Chart, p494nb.InterfaceC16447c
    public float getYChartMax() {
        return LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.github.mikephil.charting.charts.Chart, p494nb.InterfaceC16447c
    public float getYChartMin() {
        return LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: m */
    public void mo45007m() {
        super.mo45007m();
        this.f41707m = new C17449f(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC17445b abstractViewOnTouchListenerC17445b;
        return (!this.f41704j || (abstractViewOnTouchListenerC17445b = this.f41707m) == null) ? super.onTouchEvent(motionEvent) : abstractViewOnTouchListenerC17445b.onTouch(this, motionEvent);
    }

    @Override // com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: q */
    public void mo45025q() {
        if (this.f41696b == null) {
            return;
        }
        mo45052u();
        if (this.f41706l != null) {
            this.f41709o.m87923a(this.f41696b);
        }
        mo45024f();
    }

    public void setMinOffset(float f10) {
        this.f41741G = f10;
    }

    public void setRotationAngle(float f10) {
        this.f41739E = f10;
        this.f41738D = AbstractC18453i.m89532q(f10);
    }

    public void setRotationEnabled(boolean z10) {
        this.f41740F = z10;
    }

    /* JADX INFO: renamed from: u */
    public void mo45052u() {
    }

    /* JADX INFO: renamed from: v */
    public float m45053v(float f10, float f11) {
        C18449e centerOffsets = getCenterOffsets();
        float f12 = centerOffsets.f94078c;
        float f13 = f10 > f12 ? f10 - f12 : f12 - f10;
        float f14 = centerOffsets.f94079d;
        float fSqrt = (float) Math.sqrt(Math.pow(f13, 2.0d) + Math.pow(f11 > f14 ? f11 - f14 : f14 - f11, 2.0d));
        C18449e.m89492f(centerOffsets);
        return fSqrt;
    }

    /* JADX INFO: renamed from: w */
    public float m45054w(float f10, float f11) {
        C18449e centerOffsets = getCenterOffsets();
        double d10 = f10 - centerOffsets.f94078c;
        double d11 = f11 - centerOffsets.f94079d;
        float degrees = (float) Math.toDegrees(Math.acos(d11 / Math.sqrt((d10 * d10) + (d11 * d11))));
        if (f10 > centerOffsets.f94078c) {
            degrees = 360.0f - degrees;
        }
        float f12 = degrees + 90.0f;
        if (f12 > 360.0f) {
            f12 -= 360.0f;
        }
        C18449e.m89492f(centerOffsets);
        return f12;
    }

    /* JADX INFO: renamed from: x */
    public C18449e m45055x(C18449e c18449e, float f10, float f11) {
        C18449e c18449eM89490c = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        m45056y(c18449e, f10, f11, c18449eM89490c);
        return c18449eM89490c;
    }

    /* JADX INFO: renamed from: y */
    public void m45056y(C18449e c18449e, float f10, float f11, C18449e c18449e2) {
        double d10 = f10;
        double d11 = f11;
        c18449e2.f94078c = (float) (((double) c18449e.f94078c) + (Math.cos(Math.toRadians(d11)) * d10));
        c18449e2.f94079d = (float) (((double) c18449e.f94079d) + (d10 * Math.sin(Math.toRadians(d11))));
    }

    /* JADX INFO: renamed from: z */
    public boolean m45057z() {
        return this.f41740F;
    }

    public PieRadarChartBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41738D = 270.0f;
        this.f41739E = 270.0f;
        this.f41740F = true;
        this.f41741G = LlmConfig.TEMPERATURE_MIN;
    }

    public PieRadarChartBase(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41738D = 270.0f;
        this.f41739E = 270.0f;
        this.f41740F = true;
        this.f41741G = LlmConfig.TEMPERATURE_MIN;
    }
}
