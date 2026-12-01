package com.google.android.material.chip;

import ag.C0214h;
import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10406q;
import com.google.android.material.internal.C10409t;
import com.google.android.material.internal.C10412w;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p333ff.C13677h;
import p355h.C14083a;
import p371hf.C14315a;
import p447l1.C15608c;
import p470m1.C15846a;
import p517of.C16836a;
import p579qf.C17664d;
import p617s1.C18320a;
import p731xf.C20156c;
import p731xf.C20157d;
import p757yf.C20665b;

/* JADX INFO: renamed from: com.google.android.material.chip.a */
/* JADX INFO: loaded from: classes4.dex */
public class C10336a extends C0214h implements Drawable.Callback, C10406q.b {

    /* JADX INFO: renamed from: J0 */
    public static final int[] f62690J0 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: K0 */
    public static final ShapeDrawable f62691K0 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A */
    public ColorStateList f62692A;

    /* JADX INFO: renamed from: A0 */
    public PorterDuff.Mode f62693A0;

    /* JADX INFO: renamed from: B */
    public float f62694B;

    /* JADX INFO: renamed from: B0 */
    public int[] f62695B0;

    /* JADX INFO: renamed from: C */
    public float f62696C;

    /* JADX INFO: renamed from: C0 */
    public boolean f62697C0;

    /* JADX INFO: renamed from: D */
    public ColorStateList f62698D;

    /* JADX INFO: renamed from: D0 */
    public ColorStateList f62699D0;

    /* JADX INFO: renamed from: E */
    public float f62700E;

    /* JADX INFO: renamed from: E0 */
    public WeakReference<a> f62701E0;

    /* JADX INFO: renamed from: F */
    public ColorStateList f62702F;

    /* JADX INFO: renamed from: F0 */
    public TextUtils.TruncateAt f62703F0;

    /* JADX INFO: renamed from: G */
    public CharSequence f62704G;

    /* JADX INFO: renamed from: G0 */
    public boolean f62705G0;

    /* JADX INFO: renamed from: H */
    public boolean f62706H;

    /* JADX INFO: renamed from: H0 */
    public int f62707H0;

    /* JADX INFO: renamed from: I */
    public Drawable f62708I;

    /* JADX INFO: renamed from: I0 */
    public boolean f62709I0;

    /* JADX INFO: renamed from: J */
    public ColorStateList f62710J;

    /* JADX INFO: renamed from: K */
    public float f62711K;

    /* JADX INFO: renamed from: L */
    public boolean f62712L;

    /* JADX INFO: renamed from: M */
    public boolean f62713M;

    /* JADX INFO: renamed from: N */
    public Drawable f62714N;

    /* JADX INFO: renamed from: O */
    public Drawable f62715O;

    /* JADX INFO: renamed from: P */
    public ColorStateList f62716P;

    /* JADX INFO: renamed from: Q */
    public float f62717Q;

    /* JADX INFO: renamed from: R */
    public CharSequence f62718R;

    /* JADX INFO: renamed from: S */
    public boolean f62719S;

    /* JADX INFO: renamed from: T */
    public boolean f62720T;

    /* JADX INFO: renamed from: U */
    public Drawable f62721U;

    /* JADX INFO: renamed from: V */
    public ColorStateList f62722V;

    /* JADX INFO: renamed from: W */
    public C13677h f62723W;

    /* JADX INFO: renamed from: X */
    public C13677h f62724X;

    /* JADX INFO: renamed from: Y */
    public float f62725Y;

    /* JADX INFO: renamed from: Z */
    public float f62726Z;

    /* JADX INFO: renamed from: a0 */
    public float f62727a0;

    /* JADX INFO: renamed from: b0 */
    public float f62728b0;

    /* JADX INFO: renamed from: c0 */
    public float f62729c0;

    /* JADX INFO: renamed from: d0 */
    public float f62730d0;

    /* JADX INFO: renamed from: e0 */
    public float f62731e0;

    /* JADX INFO: renamed from: f0 */
    public float f62732f0;

    /* JADX INFO: renamed from: g0 */
    public final Context f62733g0;

    /* JADX INFO: renamed from: h0 */
    public final Paint f62734h0;

    /* JADX INFO: renamed from: i0 */
    public final Paint f62735i0;

    /* JADX INFO: renamed from: j0 */
    public final Paint.FontMetrics f62736j0;

    /* JADX INFO: renamed from: k0 */
    public final RectF f62737k0;

    /* JADX INFO: renamed from: l0 */
    public final PointF f62738l0;

    /* JADX INFO: renamed from: m0 */
    public final Path f62739m0;

    /* JADX INFO: renamed from: n0 */
    public final C10406q f62740n0;

    /* JADX INFO: renamed from: o0 */
    public int f62741o0;

    /* JADX INFO: renamed from: p0 */
    public int f62742p0;

    /* JADX INFO: renamed from: q0 */
    public int f62743q0;

    /* JADX INFO: renamed from: r0 */
    public int f62744r0;

    /* JADX INFO: renamed from: s0 */
    public int f62745s0;

    /* JADX INFO: renamed from: t0 */
    public int f62746t0;

    /* JADX INFO: renamed from: u0 */
    public boolean f62747u0;

    /* JADX INFO: renamed from: v0 */
    public int f62748v0;

    /* JADX INFO: renamed from: w0 */
    public int f62749w0;

    /* JADX INFO: renamed from: x0 */
    public ColorFilter f62750x0;

    /* JADX INFO: renamed from: y0 */
    public PorterDuffColorFilter f62751y0;

    /* JADX INFO: renamed from: z */
    public ColorStateList f62752z;

    /* JADX INFO: renamed from: z0 */
    public ColorStateList f62753z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo60124a();
    }

    public C10336a(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f62696C = -1.0f;
        this.f62734h0 = new Paint(1);
        this.f62736j0 = new Paint.FontMetrics();
        this.f62737k0 = new RectF();
        this.f62738l0 = new PointF();
        this.f62739m0 = new Path();
        this.f62749w0 = 255;
        this.f62693A0 = PorterDuff.Mode.SRC_IN;
        this.f62701E0 = new WeakReference<>(null);
        m956Q(context);
        this.f62733g0 = context;
        C10406q c10406q = new C10406q(this);
        this.f62740n0 = c10406q;
        this.f62704G = "";
        c10406q.m60752g().density = context.getResources().getDisplayMetrics().density;
        this.f62735i0 = null;
        int[] iArr = f62690J0;
        setState(iArr);
        m60263p2(iArr);
        this.f62705G0 = true;
        if (C20665b.f101536a) {
            f62691K0.setTint(-1);
        }
    }

    /* JADX INFO: renamed from: r1 */
    public static boolean m60150r1(int[] iArr, int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: v1 */
    public static boolean m60151v1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: w1 */
    public static boolean m60152w1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* JADX INFO: renamed from: x1 */
    public static boolean m60153x1(C20157d c20157d) {
        return (c20157d == null || c20157d.m95380i() == null || !c20157d.m95380i().isStateful()) ? false : true;
    }

    /* JADX INFO: renamed from: z0 */
    public static C10336a m60154z0(Context context, AttributeSet attributeSet, int i10, int i11) {
        C10336a c10336a = new C10336a(context, attributeSet, i10, i11);
        c10336a.m60285y1(attributeSet, i10, i11);
        return c10336a;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m60155A0(Canvas canvas, Rect rect) {
        if (m60208R2()) {
            m60261p0(rect, this.f62737k0);
            RectF rectF = this.f62737k0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f62721U.setBounds(0, 0, (int) this.f62737k0.width(), (int) this.f62737k0.height());
            this.f62721U.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    /* JADX INFO: renamed from: A1 */
    public final boolean m60156A1(int[] iArr, int[] iArr2) {
        boolean z10;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f62752z;
        int iM982l = m982l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f62741o0) : 0);
        boolean state = true;
        if (this.f62741o0 != iM982l) {
            this.f62741o0 = iM982l;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f62692A;
        int iM982l2 = m982l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f62742p0) : 0);
        if (this.f62742p0 != iM982l2) {
            this.f62742p0 = iM982l2;
            zOnStateChange = true;
        }
        int iM84146i = C16836a.m84146i(iM982l, iM982l2);
        if ((this.f62743q0 != iM84146i) | (m996x() == null)) {
            this.f62743q0 = iM84146i;
            m966b0(ColorStateList.valueOf(iM84146i));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f62698D;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f62744r0) : 0;
        if (this.f62744r0 != colorForState) {
            this.f62744r0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f62699D0 == null || !C20665b.m97270e(iArr)) ? 0 : this.f62699D0.getColorForState(iArr, this.f62745s0);
        if (this.f62745s0 != colorForState2) {
            this.f62745s0 = colorForState2;
            if (this.f62697C0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f62740n0.m60750e() == null || this.f62740n0.m60750e().m95380i() == null) ? 0 : this.f62740n0.m60750e().m95380i().getColorForState(iArr, this.f62746t0);
        if (this.f62746t0 != colorForState3) {
            this.f62746t0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z11 = m60150r1(getState(), R.attr.state_checked) && this.f62719S;
        if (this.f62747u0 == z11 || this.f62721U == null) {
            z10 = false;
        } else {
            float fM60264q0 = m60264q0();
            this.f62747u0 = z11;
            if (fM60264q0 != m60264q0()) {
                zOnStateChange = true;
                z10 = true;
            } else {
                z10 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.f62753z0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f62748v0) : 0;
        if (this.f62748v0 != colorForState4) {
            this.f62748v0 = colorForState4;
            this.f62751y0 = C17664d.m86219l(this, this.f62753z0, this.f62693A0);
        } else {
            state = zOnStateChange;
        }
        if (m60152w1(this.f62708I)) {
            state |= this.f62708I.setState(iArr);
        }
        if (m60152w1(this.f62721U)) {
            state |= this.f62721U.setState(iArr);
        }
        if (m60152w1(this.f62714N)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f62714N.setState(iArr3);
        }
        if (C20665b.f101536a && m60152w1(this.f62715O)) {
            state |= this.f62715O.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z10) {
            m60287z1();
        }
        return state;
    }

    /* JADX INFO: renamed from: A2 */
    public void m60157A2(int i10) {
        m60288z2(this.f62733g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: B0 */
    public final void m60158B0(Canvas canvas, Rect rect) {
        if (this.f62709I0) {
            return;
        }
        this.f62734h0.setColor(this.f62742p0);
        this.f62734h0.setStyle(Paint.Style.FILL);
        this.f62734h0.setColorFilter(m60262p1());
        this.f62737k0.set(rect);
        canvas.drawRoundRect(this.f62737k0, m60191M0(), m60191M0(), this.f62734h0);
    }

    /* JADX INFO: renamed from: B1 */
    public void m60159B1(boolean z10) {
        if (this.f62719S != z10) {
            this.f62719S = z10;
            float fM60264q0 = m60264q0();
            if (!z10 && this.f62747u0) {
                this.f62747u0 = false;
            }
            float fM60264q1 = m60264q0();
            invalidateSelf();
            if (fM60264q0 != fM60264q1) {
                m60287z1();
            }
        }
    }

    /* JADX INFO: renamed from: B2 */
    public void m60160B2(int i10) {
        this.f62707H0 = i10;
    }

    /* JADX INFO: renamed from: C0 */
    public final void m60161C0(Canvas canvas, Rect rect) {
        if (m60211S2()) {
            m60261p0(rect, this.f62737k0);
            RectF rectF = this.f62737k0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f62708I.setBounds(0, 0, (int) this.f62737k0.width(), (int) this.f62737k0.height());
            this.f62708I.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    /* JADX INFO: renamed from: C1 */
    public void m60162C1(int i10) {
        m60159B1(this.f62733g0.getResources().getBoolean(i10));
    }

    /* JADX INFO: renamed from: C2 */
    public void m60163C2(ColorStateList colorStateList) {
        if (this.f62702F != colorStateList) {
            this.f62702F = colorStateList;
            m60220V2();
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m60164D0(Canvas canvas, Rect rect) {
        if (this.f62700E <= LlmConfig.TEMPERATURE_MIN || this.f62709I0) {
            return;
        }
        this.f62734h0.setColor(this.f62744r0);
        this.f62734h0.setStyle(Paint.Style.STROKE);
        if (!this.f62709I0) {
            this.f62734h0.setColorFilter(m60262p1());
        }
        RectF rectF = this.f62737k0;
        float f10 = rect.left;
        float f11 = this.f62700E;
        rectF.set(f10 + (f11 / 2.0f), rect.top + (f11 / 2.0f), rect.right - (f11 / 2.0f), rect.bottom - (f11 / 2.0f));
        float f12 = this.f62696C - (this.f62700E / 2.0f);
        canvas.drawRoundRect(this.f62737k0, f12, f12, this.f62734h0);
    }

    /* JADX INFO: renamed from: D1 */
    public void m60165D1(Drawable drawable) {
        if (this.f62721U != drawable) {
            float fM60264q0 = m60264q0();
            this.f62721U = drawable;
            float fM60264q1 = m60264q0();
            m60217U2(this.f62721U);
            m60258o0(this.f62721U);
            invalidateSelf();
            if (fM60264q0 != fM60264q1) {
                m60287z1();
            }
        }
    }

    /* JADX INFO: renamed from: D2 */
    public void m60166D2(int i10) {
        m60163C2(C14083a.m74068a(this.f62733g0, i10));
    }

    /* JADX INFO: renamed from: E0 */
    public final void m60167E0(Canvas canvas, Rect rect) {
        if (this.f62709I0) {
            return;
        }
        this.f62734h0.setColor(this.f62741o0);
        this.f62734h0.setStyle(Paint.Style.FILL);
        this.f62737k0.set(rect);
        canvas.drawRoundRect(this.f62737k0, m60191M0(), m60191M0(), this.f62734h0);
    }

    /* JADX INFO: renamed from: E1 */
    public void m60168E1(int i10) {
        m60165D1(C14083a.m74069b(this.f62733g0, i10));
    }

    /* JADX INFO: renamed from: E2 */
    public void m60169E2(boolean z10) {
        this.f62705G0 = z10;
    }

    /* JADX INFO: renamed from: F0 */
    public final void m60170F0(Canvas canvas, Rect rect) {
        if (m60214T2()) {
            m60269s0(rect, this.f62737k0);
            RectF rectF = this.f62737k0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f62714N.setBounds(0, 0, (int) this.f62737k0.width(), (int) this.f62737k0.height());
            if (C20665b.f101536a) {
                this.f62715O.setBounds(this.f62714N.getBounds());
                this.f62715O.jumpToCurrentState();
                this.f62715O.draw(canvas);
            } else {
                this.f62714N.draw(canvas);
            }
            canvas.translate(-f10, -f11);
        }
    }

    /* JADX INFO: renamed from: F1 */
    public void m60171F1(ColorStateList colorStateList) {
        if (this.f62722V != colorStateList) {
            this.f62722V = colorStateList;
            if (m60284y0()) {
                C15846a.m81059o(this.f62721U, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: F2 */
    public void m60172F2(C13677h c13677h) {
        this.f62723W = c13677h;
    }

    /* JADX INFO: renamed from: G0 */
    public final void m60173G0(Canvas canvas, Rect rect) {
        this.f62734h0.setColor(this.f62745s0);
        this.f62734h0.setStyle(Paint.Style.FILL);
        this.f62737k0.set(rect);
        if (!this.f62709I0) {
            canvas.drawRoundRect(this.f62737k0, m60191M0(), m60191M0(), this.f62734h0);
        } else {
            m974h(new RectF(rect), this.f62739m0);
            super.m989q(canvas, this.f62734h0, this.f62739m0, m993u());
        }
    }

    /* JADX INFO: renamed from: G1 */
    public void m60174G1(int i10) {
        m60171F1(C14083a.m74068a(this.f62733g0, i10));
    }

    /* JADX INFO: renamed from: G2 */
    public void m60175G2(int i10) {
        m60172F2(C13677h.m73000c(this.f62733g0, i10));
    }

    /* JADX INFO: renamed from: H0 */
    public final void m60176H0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.f62735i0;
        if (paint != null) {
            paint.setColor(C15608c.m80130k(-16777216, 127));
            canvas.drawRect(rect, this.f62735i0);
            if (m60211S2() || m60208R2()) {
                m60261p0(rect, this.f62737k0);
                canvas.drawRect(this.f62737k0, this.f62735i0);
            }
            if (this.f62704G != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f62735i0);
            } else {
                canvas2 = canvas;
            }
            if (m60214T2()) {
                m60269s0(rect, this.f62737k0);
                canvas2.drawRect(this.f62737k0, this.f62735i0);
            }
            this.f62735i0.setColor(C15608c.m80130k(-65536, 127));
            m60267r0(rect, this.f62737k0);
            canvas2.drawRect(this.f62737k0, this.f62735i0);
            this.f62735i0.setColor(C15608c.m80130k(-16711936, 127));
            m60272t0(rect, this.f62737k0);
            canvas2.drawRect(this.f62737k0, this.f62735i0);
        }
    }

    /* JADX INFO: renamed from: H1 */
    public void m60177H1(int i10) {
        m60180I1(this.f62733g0.getResources().getBoolean(i10));
    }

    /* JADX INFO: renamed from: H2 */
    public void m60178H2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f62704G, charSequence)) {
            return;
        }
        this.f62704G = charSequence;
        this.f62740n0.m60758m(true);
        invalidateSelf();
        m60287z1();
    }

    /* JADX INFO: renamed from: I0 */
    public final void m60179I0(Canvas canvas, Rect rect) {
        if (this.f62704G != null) {
            Paint.Align alignM60282x0 = m60282x0(rect, this.f62738l0);
            m60278v0(rect, this.f62737k0);
            if (this.f62740n0.m60750e() != null) {
                this.f62740n0.m60752g().drawableState = getState();
                this.f62740n0.m60759n(this.f62733g0);
            }
            this.f62740n0.m60752g().setTextAlign(alignM60282x0);
            int iSave = 0;
            boolean z10 = Math.round(this.f62740n0.m60753h(m60252l1().toString())) > Math.round(this.f62737k0.width());
            if (z10) {
                iSave = canvas.save();
                canvas.clipRect(this.f62737k0);
            }
            CharSequence charSequenceEllipsize = this.f62704G;
            if (z10 && this.f62703F0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f62740n0.m60752g(), this.f62737k0.width(), this.f62703F0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f62738l0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f62740n0.m60752g());
            if (z10) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: I1 */
    public void m60180I1(boolean z10) {
        if (this.f62720T != z10) {
            boolean zM60208R2 = m60208R2();
            this.f62720T = z10;
            boolean zM60208R3 = m60208R2();
            if (zM60208R2 != zM60208R3) {
                Drawable drawable = this.f62721U;
                if (zM60208R3) {
                    m60258o0(drawable);
                } else {
                    m60217U2(drawable);
                }
                invalidateSelf();
                m60287z1();
            }
        }
    }

    /* JADX INFO: renamed from: I2 */
    public void m60181I2(C20157d c20157d) {
        this.f62740n0.m60756k(c20157d, this.f62733g0);
    }

    /* JADX INFO: renamed from: J0 */
    public Drawable m60182J0() {
        return this.f62721U;
    }

    /* JADX INFO: renamed from: J1 */
    public void m60183J1(ColorStateList colorStateList) {
        if (this.f62692A != colorStateList) {
            this.f62692A = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: J2 */
    public void m60184J2(int i10) {
        m60181I2(new C20157d(this.f62733g0, i10));
    }

    /* JADX INFO: renamed from: K0 */
    public ColorStateList m60185K0() {
        return this.f62722V;
    }

    /* JADX INFO: renamed from: K1 */
    public void m60186K1(int i10) {
        m60183J1(C14083a.m74068a(this.f62733g0, i10));
    }

    /* JADX INFO: renamed from: K2 */
    public void m60187K2(float f10) {
        if (this.f62729c0 != f10) {
            this.f62729c0 = f10;
            invalidateSelf();
            m60287z1();
        }
    }

    /* JADX INFO: renamed from: L0 */
    public ColorStateList m60188L0() {
        return this.f62692A;
    }

    @Deprecated
    /* JADX INFO: renamed from: L1 */
    public void m60189L1(float f10) {
        if (this.f62696C != f10) {
            this.f62696C = f10;
            setShapeAppearanceModel(m944E().m1031w(f10));
        }
    }

    /* JADX INFO: renamed from: L2 */
    public void m60190L2(int i10) {
        m60187K2(this.f62733g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: M0 */
    public float m60191M0() {
        return this.f62709I0 ? m949J() : this.f62696C;
    }

    @Deprecated
    /* JADX INFO: renamed from: M1 */
    public void m60192M1(int i10) {
        m60189L1(this.f62733g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: M2 */
    public void m60193M2(float f10) {
        C20157d c20157dM60254m1 = m60254m1();
        if (c20157dM60254m1 != null) {
            c20157dM60254m1.m95383l(f10);
            this.f62740n0.m60752g().setTextSize(f10);
            mo59677a();
        }
    }

    /* JADX INFO: renamed from: N0 */
    public float m60194N0() {
        return this.f62732f0;
    }

    /* JADX INFO: renamed from: N1 */
    public void m60195N1(float f10) {
        if (this.f62732f0 != f10) {
            this.f62732f0 = f10;
            invalidateSelf();
            m60287z1();
        }
    }

    /* JADX INFO: renamed from: N2 */
    public void m60196N2(float f10) {
        if (this.f62728b0 != f10) {
            this.f62728b0 = f10;
            invalidateSelf();
            m60287z1();
        }
    }

    /* JADX INFO: renamed from: O0 */
    public Drawable m60197O0() {
        Drawable drawable = this.f62708I;
        if (drawable != null) {
            return C15846a.m81061q(drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: O1 */
    public void m60198O1(int i10) {
        m60195N1(this.f62733g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: O2 */
    public void m60199O2(int i10) {
        m60196N2(this.f62733g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: P0 */
    public float m60200P0() {
        return this.f62711K;
    }

    /* JADX INFO: renamed from: P1 */
    public void m60201P1(Drawable drawable) {
        Drawable drawableM60197O0 = m60197O0();
        if (drawableM60197O0 != drawable) {
            float fM60264q0 = m60264q0();
            this.f62708I = drawable != null ? C15846a.m81062r(drawable).mutate() : null;
            float fM60264q1 = m60264q0();
            m60217U2(drawableM60197O0);
            if (m60211S2()) {
                m60258o0(this.f62708I);
            }
            invalidateSelf();
            if (fM60264q0 != fM60264q1) {
                m60287z1();
            }
        }
    }

    /* JADX INFO: renamed from: P2 */
    public void m60202P2(boolean z10) {
        if (this.f62697C0 != z10) {
            this.f62697C0 = z10;
            m60220V2();
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public ColorStateList m60203Q0() {
        return this.f62710J;
    }

    /* JADX INFO: renamed from: Q1 */
    public void m60204Q1(int i10) {
        m60201P1(C14083a.m74069b(this.f62733g0, i10));
    }

    /* JADX INFO: renamed from: Q2 */
    public boolean m60205Q2() {
        return this.f62705G0;
    }

    /* JADX INFO: renamed from: R0 */
    public float m60206R0() {
        return this.f62694B;
    }

    /* JADX INFO: renamed from: R1 */
    public void m60207R1(float f10) {
        if (this.f62711K != f10) {
            float fM60264q0 = m60264q0();
            this.f62711K = f10;
            float fM60264q1 = m60264q0();
            invalidateSelf();
            if (fM60264q0 != fM60264q1) {
                m60287z1();
            }
        }
    }

    /* JADX INFO: renamed from: R2 */
    public final boolean m60208R2() {
        return this.f62720T && this.f62721U != null && this.f62747u0;
    }

    /* JADX INFO: renamed from: S0 */
    public float m60209S0() {
        return this.f62725Y;
    }

    /* JADX INFO: renamed from: S1 */
    public void m60210S1(int i10) {
        m60207R1(this.f62733g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: S2 */
    public final boolean m60211S2() {
        return this.f62706H && this.f62708I != null;
    }

    /* JADX INFO: renamed from: T0 */
    public ColorStateList m60212T0() {
        return this.f62698D;
    }

    /* JADX INFO: renamed from: T1 */
    public void m60213T1(ColorStateList colorStateList) {
        this.f62712L = true;
        if (this.f62710J != colorStateList) {
            this.f62710J = colorStateList;
            if (m60211S2()) {
                C15846a.m81059o(this.f62708I, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: T2 */
    public final boolean m60214T2() {
        return this.f62713M && this.f62714N != null;
    }

    /* JADX INFO: renamed from: U0 */
    public float m60215U0() {
        return this.f62700E;
    }

    /* JADX INFO: renamed from: U1 */
    public void m60216U1(int i10) {
        m60213T1(C14083a.m74068a(this.f62733g0, i10));
    }

    /* JADX INFO: renamed from: U2 */
    public final void m60217U2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* JADX INFO: renamed from: V0 */
    public Drawable m60218V0() {
        Drawable drawable = this.f62714N;
        if (drawable != null) {
            return C15846a.m81061q(drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: V1 */
    public void m60219V1(int i10) {
        m60222W1(this.f62733g0.getResources().getBoolean(i10));
    }

    /* JADX INFO: renamed from: V2 */
    public final void m60220V2() {
        this.f62699D0 = this.f62697C0 ? C20665b.m97269d(this.f62702F) : null;
    }

    /* JADX INFO: renamed from: W0 */
    public CharSequence m60221W0() {
        return this.f62718R;
    }

    /* JADX INFO: renamed from: W1 */
    public void m60222W1(boolean z10) {
        if (this.f62706H != z10) {
            boolean zM60211S2 = m60211S2();
            this.f62706H = z10;
            boolean zM60211S3 = m60211S2();
            if (zM60211S2 != zM60211S3) {
                Drawable drawable = this.f62708I;
                if (zM60211S3) {
                    m60258o0(drawable);
                } else {
                    m60217U2(drawable);
                }
                invalidateSelf();
                m60287z1();
            }
        }
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: W2 */
    public final void m60223W2() {
        this.f62715O = new RippleDrawable(C20665b.m97269d(m60248j1()), this.f62714N, f62691K0);
    }

    /* JADX INFO: renamed from: X0 */
    public float m60224X0() {
        return this.f62731e0;
    }

    /* JADX INFO: renamed from: X1 */
    public void m60225X1(float f10) {
        if (this.f62694B != f10) {
            this.f62694B = f10;
            invalidateSelf();
            m60287z1();
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public float m60226Y0() {
        return this.f62717Q;
    }

    /* JADX INFO: renamed from: Y1 */
    public void m60227Y1(int i10) {
        m60225X1(this.f62733g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: Z0 */
    public float m60228Z0() {
        return this.f62730d0;
    }

    /* JADX INFO: renamed from: Z1 */
    public void m60229Z1(float f10) {
        if (this.f62725Y != f10) {
            this.f62725Y = f10;
            invalidateSelf();
            m60287z1();
        }
    }

    @Override // com.google.android.material.internal.C10406q.b
    /* JADX INFO: renamed from: a */
    public void mo59677a() {
        m60287z1();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: a1 */
    public int[] m60230a1() {
        return this.f62695B0;
    }

    /* JADX INFO: renamed from: a2 */
    public void m60231a2(int i10) {
        m60229Z1(this.f62733g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: b1 */
    public ColorStateList m60232b1() {
        return this.f62716P;
    }

    /* JADX INFO: renamed from: b2 */
    public void m60233b2(ColorStateList colorStateList) {
        if (this.f62698D != colorStateList) {
            this.f62698D = colorStateList;
            if (this.f62709I0) {
                m979j0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: c1 */
    public void m60234c1(RectF rectF) {
        m60272t0(getBounds(), rectF);
    }

    /* JADX INFO: renamed from: c2 */
    public void m60235c2(int i10) {
        m60233b2(C14083a.m74068a(this.f62733g0, i10));
    }

    /* JADX INFO: renamed from: d1 */
    public final float m60236d1() {
        Drawable drawable = this.f62747u0 ? this.f62721U : this.f62708I;
        float fCeil = this.f62711K;
        if (fCeil <= LlmConfig.TEMPERATURE_MIN && drawable != null) {
            fCeil = (float) Math.ceil(C10412w.m60784c(this.f62733g0, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    /* JADX INFO: renamed from: d2 */
    public void m60237d2(float f10) {
        if (this.f62700E != f10) {
            this.f62700E = f10;
            this.f62734h0.setStrokeWidth(f10);
            if (this.f62709I0) {
                super.m981k0(f10);
            }
            invalidateSelf();
        }
    }

    @Override // ag.C0214h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int iM75080a;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i10 = this.f62749w0;
        if (i10 < 255) {
            canvas2 = canvas;
            iM75080a = C14315a.m75080a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
        } else {
            canvas2 = canvas;
            iM75080a = 0;
        }
        m60167E0(canvas2, bounds);
        m60158B0(canvas2, bounds);
        if (this.f62709I0) {
            super.draw(canvas2);
        }
        m60164D0(canvas2, bounds);
        m60173G0(canvas2, bounds);
        m60161C0(canvas2, bounds);
        m60155A0(canvas2, bounds);
        if (this.f62705G0) {
            m60179I0(canvas2, bounds);
        }
        m60170F0(canvas2, bounds);
        m60176H0(canvas2, bounds);
        if (this.f62749w0 < 255) {
            canvas2.restoreToCount(iM75080a);
        }
    }

    /* JADX INFO: renamed from: e1 */
    public final float m60238e1() {
        Drawable drawable = this.f62747u0 ? this.f62721U : this.f62708I;
        float f10 = this.f62711K;
        return (f10 > LlmConfig.TEMPERATURE_MIN || drawable == null) ? f10 : drawable.getIntrinsicWidth();
    }

    /* JADX INFO: renamed from: e2 */
    public void m60239e2(int i10) {
        m60237d2(this.f62733g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: f1 */
    public TextUtils.TruncateAt m60240f1() {
        return this.f62703F0;
    }

    /* JADX INFO: renamed from: f2 */
    public final void m60241f2(ColorStateList colorStateList) {
        if (this.f62752z != colorStateList) {
            this.f62752z = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: g1 */
    public C13677h m60242g1() {
        return this.f62724X;
    }

    /* JADX INFO: renamed from: g2 */
    public void m60243g2(Drawable drawable) {
        Drawable drawableM60218V0 = m60218V0();
        if (drawableM60218V0 != drawable) {
            float fM60275u0 = m60275u0();
            this.f62714N = drawable != null ? C15846a.m81062r(drawable).mutate() : null;
            if (C20665b.f101536a) {
                m60223W2();
            }
            float fM60275u1 = m60275u0();
            m60217U2(drawableM60218V0);
            if (m60214T2()) {
                m60258o0(this.f62714N);
            }
            invalidateSelf();
            if (fM60275u0 != fM60275u1) {
                m60287z1();
            }
        }
    }

    @Override // ag.C0214h, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f62749w0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f62750x0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f62694B;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f62725Y + m60264q0() + this.f62728b0 + this.f62740n0.m60753h(m60252l1().toString()) + this.f62729c0 + m60275u0() + this.f62732f0), this.f62707H0);
    }

    @Override // ag.C0214h, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // ag.C0214h, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.f62709I0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f62696C);
        } else {
            outline.setRoundRect(bounds, this.f62696C);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    /* JADX INFO: renamed from: h1 */
    public float m60244h1() {
        return this.f62727a0;
    }

    /* JADX INFO: renamed from: h2 */
    public void m60245h2(CharSequence charSequence) {
        if (this.f62718R != charSequence) {
            this.f62718R = C18320a.m88949c().m88954h(charSequence);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: i1 */
    public float m60246i1() {
        return this.f62726Z;
    }

    /* JADX INFO: renamed from: i2 */
    public void m60247i2(float f10) {
        if (this.f62731e0 != f10) {
            this.f62731e0 = f10;
            invalidateSelf();
            if (m60214T2()) {
                m60287z1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // ag.C0214h, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (m60151v1(this.f62752z) || m60151v1(this.f62692A) || m60151v1(this.f62698D)) {
            return true;
        }
        return (this.f62697C0 && m60151v1(this.f62699D0)) || m60153x1(this.f62740n0.m60750e()) || m60284y0() || m60152w1(this.f62708I) || m60152w1(this.f62721U) || m60151v1(this.f62753z0);
    }

    /* JADX INFO: renamed from: j1 */
    public ColorStateList m60248j1() {
        return this.f62702F;
    }

    /* JADX INFO: renamed from: j2 */
    public void m60249j2(int i10) {
        m60247i2(this.f62733g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: k1 */
    public C13677h m60250k1() {
        return this.f62723W;
    }

    /* JADX INFO: renamed from: k2 */
    public void m60251k2(int i10) {
        m60243g2(C14083a.m74069b(this.f62733g0, i10));
    }

    /* JADX INFO: renamed from: l1 */
    public CharSequence m60252l1() {
        return this.f62704G;
    }

    /* JADX INFO: renamed from: l2 */
    public void m60253l2(float f10) {
        if (this.f62717Q != f10) {
            this.f62717Q = f10;
            invalidateSelf();
            if (m60214T2()) {
                m60287z1();
            }
        }
    }

    /* JADX INFO: renamed from: m1 */
    public C20157d m60254m1() {
        return this.f62740n0.m60750e();
    }

    /* JADX INFO: renamed from: m2 */
    public void m60255m2(int i10) {
        m60253l2(this.f62733g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: n1 */
    public float m60256n1() {
        return this.f62729c0;
    }

    /* JADX INFO: renamed from: n2 */
    public void m60257n2(float f10) {
        if (this.f62730d0 != f10) {
            this.f62730d0 = f10;
            invalidateSelf();
            if (m60214T2()) {
                m60287z1();
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m60258o0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        C15846a.m81057m(drawable, C15846a.m81050f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f62714N) {
            if (drawable.isStateful()) {
                drawable.setState(m60230a1());
            }
            C15846a.m81059o(drawable, this.f62716P);
            return;
        }
        Drawable drawable2 = this.f62708I;
        if (drawable == drawable2 && this.f62712L) {
            C15846a.m81059o(drawable2, this.f62710J);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* JADX INFO: renamed from: o1 */
    public float m60259o1() {
        return this.f62728b0;
    }

    /* JADX INFO: renamed from: o2 */
    public void m60260o2(int i10) {
        m60257n2(this.f62733g0.getResources().getDimension(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (m60211S2()) {
            zOnLayoutDirectionChanged |= C15846a.m81057m(this.f62708I, i10);
        }
        if (m60208R2()) {
            zOnLayoutDirectionChanged |= C15846a.m81057m(this.f62721U, i10);
        }
        if (m60214T2()) {
            zOnLayoutDirectionChanged |= C15846a.m81057m(this.f62714N, i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (m60211S2()) {
            zOnLevelChange |= this.f62708I.setLevel(i10);
        }
        if (m60208R2()) {
            zOnLevelChange |= this.f62721U.setLevel(i10);
        }
        if (m60214T2()) {
            zOnLevelChange |= this.f62714N.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // ag.C0214h, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        if (this.f62709I0) {
            super.onStateChange(iArr);
        }
        return m60156A1(iArr, m60230a1());
    }

    /* JADX INFO: renamed from: p0 */
    public final void m60261p0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m60211S2() || m60208R2()) {
            float f10 = this.f62725Y + this.f62726Z;
            float fM60238e1 = m60238e1();
            if (C15846a.m81050f(this) == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + fM60238e1;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - fM60238e1;
            }
            float fM60236d1 = m60236d1();
            float fExactCenterY = rect.exactCenterY() - (fM60236d1 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fM60236d1;
        }
    }

    /* JADX INFO: renamed from: p1 */
    public final ColorFilter m60262p1() {
        ColorFilter colorFilter = this.f62750x0;
        return colorFilter != null ? colorFilter : this.f62751y0;
    }

    /* JADX INFO: renamed from: p2 */
    public boolean m60263p2(int[] iArr) {
        if (Arrays.equals(this.f62695B0, iArr)) {
            return false;
        }
        this.f62695B0 = iArr;
        if (m60214T2()) {
            return m60156A1(getState(), iArr);
        }
        return false;
    }

    /* JADX INFO: renamed from: q0 */
    public float m60264q0() {
        return (m60211S2() || m60208R2()) ? this.f62726Z + m60238e1() + this.f62727a0 : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: q1 */
    public boolean m60265q1() {
        return this.f62697C0;
    }

    /* JADX INFO: renamed from: q2 */
    public void m60266q2(ColorStateList colorStateList) {
        if (this.f62716P != colorStateList) {
            this.f62716P = colorStateList;
            if (m60214T2()) {
                C15846a.m81059o(this.f62714N, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m60267r0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (m60214T2()) {
            float f10 = this.f62732f0 + this.f62731e0 + this.f62717Q + this.f62730d0 + this.f62729c0;
            if (C15846a.m81050f(this) == 0) {
                rectF.right = rect.right - f10;
            } else {
                rectF.left = rect.left + f10;
            }
        }
    }

    /* JADX INFO: renamed from: r2 */
    public void m60268r2(int i10) {
        m60266q2(C14083a.m74068a(this.f62733g0, i10));
    }

    /* JADX INFO: renamed from: s0 */
    public final void m60269s0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m60214T2()) {
            float f10 = this.f62732f0 + this.f62731e0;
            if (C15846a.m81050f(this) == 0) {
                float f11 = rect.right - f10;
                rectF.right = f11;
                rectF.left = f11 - this.f62717Q;
            } else {
                float f12 = rect.left + f10;
                rectF.left = f12;
                rectF.right = f12 + this.f62717Q;
            }
            float fExactCenterY = rect.exactCenterY();
            float f13 = this.f62717Q;
            float f14 = fExactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    /* JADX INFO: renamed from: s1 */
    public boolean m60270s1() {
        return this.f62719S;
    }

    /* JADX INFO: renamed from: s2 */
    public void m60271s2(boolean z10) {
        if (this.f62713M != z10) {
            boolean zM60214T2 = m60214T2();
            this.f62713M = z10;
            boolean zM60214T3 = m60214T2();
            if (zM60214T2 != zM60214T3) {
                Drawable drawable = this.f62714N;
                if (zM60214T3) {
                    m60258o0(drawable);
                } else {
                    m60217U2(drawable);
                }
                invalidateSelf();
                m60287z1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // ag.C0214h, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f62749w0 != i10) {
            this.f62749w0 = i10;
            invalidateSelf();
        }
    }

    @Override // ag.C0214h, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f62750x0 != colorFilter) {
            this.f62750x0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // ag.C0214h, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f62753z0 != colorStateList) {
            this.f62753z0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // ag.C0214h, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f62693A0 != mode) {
            this.f62693A0 = mode;
            this.f62751y0 = C17664d.m86219l(this, this.f62753z0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (m60211S2()) {
            visible |= this.f62708I.setVisible(z10, z11);
        }
        if (m60208R2()) {
            visible |= this.f62721U.setVisible(z10, z11);
        }
        if (m60214T2()) {
            visible |= this.f62714N.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m60272t0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m60214T2()) {
            float f10 = this.f62732f0 + this.f62731e0 + this.f62717Q + this.f62730d0 + this.f62729c0;
            if (C15846a.m81050f(this) == 0) {
                float f11 = rect.right;
                rectF.right = f11;
                rectF.left = f11 - f10;
            } else {
                int i10 = rect.left;
                rectF.left = i10;
                rectF.right = i10 + f10;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* JADX INFO: renamed from: t1 */
    public boolean m60273t1() {
        return m60152w1(this.f62714N);
    }

    /* JADX INFO: renamed from: t2 */
    public void m60274t2(a aVar) {
        this.f62701E0 = new WeakReference<>(aVar);
    }

    /* JADX INFO: renamed from: u0 */
    public float m60275u0() {
        return m60214T2() ? this.f62730d0 + this.f62717Q + this.f62731e0 : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: u1 */
    public boolean m60276u1() {
        return this.f62713M;
    }

    /* JADX INFO: renamed from: u2 */
    public void m60277u2(TextUtils.TruncateAt truncateAt) {
        this.f62703F0 = truncateAt;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m60278v0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f62704G != null) {
            float fM60264q0 = this.f62725Y + m60264q0() + this.f62728b0;
            float fM60275u0 = this.f62732f0 + m60275u0() + this.f62729c0;
            if (C15846a.m81050f(this) == 0) {
                rectF.left = rect.left + fM60264q0;
                rectF.right = rect.right - fM60275u0;
            } else {
                rectF.left = rect.left + fM60275u0;
                rectF.right = rect.right - fM60264q0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* JADX INFO: renamed from: v2 */
    public void m60279v2(C13677h c13677h) {
        this.f62724X = c13677h;
    }

    /* JADX INFO: renamed from: w0 */
    public final float m60280w0() {
        this.f62740n0.m60752g().getFontMetrics(this.f62736j0);
        Paint.FontMetrics fontMetrics = this.f62736j0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* JADX INFO: renamed from: w2 */
    public void m60281w2(int i10) {
        m60279v2(C13677h.m73000c(this.f62733g0, i10));
    }

    /* JADX INFO: renamed from: x0 */
    public Paint.Align m60282x0(Rect rect, PointF pointF) {
        pointF.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f62704G != null) {
            float fM60264q0 = this.f62725Y + m60264q0() + this.f62728b0;
            if (C15846a.m81050f(this) == 0) {
                pointF.x = rect.left + fM60264q0;
            } else {
                pointF.x = rect.right - fM60264q0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m60280w0();
        }
        return align;
    }

    /* JADX INFO: renamed from: x2 */
    public void m60283x2(float f10) {
        if (this.f62727a0 != f10) {
            float fM60264q0 = m60264q0();
            this.f62727a0 = f10;
            float fM60264q1 = m60264q0();
            invalidateSelf();
            if (fM60264q0 != fM60264q1) {
                m60287z1();
            }
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final boolean m60284y0() {
        return this.f62720T && this.f62721U != null && this.f62719S;
    }

    /* JADX INFO: renamed from: y1 */
    public final void m60285y1(AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayM60772i = C10409t.m60772i(this.f62733g0, attributeSet, R$styleable.Chip, i10, i11, new int[0]);
        this.f62709I0 = typedArrayM60772i.hasValue(R$styleable.Chip_shapeAppearance);
        m60241f2(C20156c.m95361a(this.f62733g0, typedArrayM60772i, R$styleable.Chip_chipSurfaceColor));
        m60183J1(C20156c.m95361a(this.f62733g0, typedArrayM60772i, R$styleable.Chip_chipBackgroundColor));
        m60225X1(typedArrayM60772i.getDimension(R$styleable.Chip_chipMinHeight, LlmConfig.TEMPERATURE_MIN));
        if (typedArrayM60772i.hasValue(R$styleable.Chip_chipCornerRadius)) {
            m60189L1(typedArrayM60772i.getDimension(R$styleable.Chip_chipCornerRadius, LlmConfig.TEMPERATURE_MIN));
        }
        m60233b2(C20156c.m95361a(this.f62733g0, typedArrayM60772i, R$styleable.Chip_chipStrokeColor));
        m60237d2(typedArrayM60772i.getDimension(R$styleable.Chip_chipStrokeWidth, LlmConfig.TEMPERATURE_MIN));
        m60163C2(C20156c.m95361a(this.f62733g0, typedArrayM60772i, R$styleable.Chip_rippleColor));
        m60178H2(typedArrayM60772i.getText(R$styleable.Chip_android_text));
        C20157d c20157dM95368h = C20156c.m95368h(this.f62733g0, typedArrayM60772i, R$styleable.Chip_android_textAppearance);
        c20157dM95368h.m95383l(typedArrayM60772i.getDimension(R$styleable.Chip_android_textSize, c20157dM95368h.m95381j()));
        m60181I2(c20157dM95368h);
        int i12 = typedArrayM60772i.getInt(R$styleable.Chip_android_ellipsize, 0);
        if (i12 == 1) {
            m60277u2(TextUtils.TruncateAt.START);
        } else if (i12 == 2) {
            m60277u2(TextUtils.TruncateAt.MIDDLE);
        } else if (i12 == 3) {
            m60277u2(TextUtils.TruncateAt.END);
        }
        m60222W1(typedArrayM60772i.getBoolean(R$styleable.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            m60222W1(typedArrayM60772i.getBoolean(R$styleable.Chip_chipIconEnabled, false));
        }
        m60201P1(C20156c.m95365e(this.f62733g0, typedArrayM60772i, R$styleable.Chip_chipIcon));
        if (typedArrayM60772i.hasValue(R$styleable.Chip_chipIconTint)) {
            m60213T1(C20156c.m95361a(this.f62733g0, typedArrayM60772i, R$styleable.Chip_chipIconTint));
        }
        m60207R1(typedArrayM60772i.getDimension(R$styleable.Chip_chipIconSize, -1.0f));
        m60271s2(typedArrayM60772i.getBoolean(R$styleable.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            m60271s2(typedArrayM60772i.getBoolean(R$styleable.Chip_closeIconEnabled, false));
        }
        m60243g2(C20156c.m95365e(this.f62733g0, typedArrayM60772i, R$styleable.Chip_closeIcon));
        m60266q2(C20156c.m95361a(this.f62733g0, typedArrayM60772i, R$styleable.Chip_closeIconTint));
        m60253l2(typedArrayM60772i.getDimension(R$styleable.Chip_closeIconSize, LlmConfig.TEMPERATURE_MIN));
        m60159B1(typedArrayM60772i.getBoolean(R$styleable.Chip_android_checkable, false));
        m60180I1(typedArrayM60772i.getBoolean(R$styleable.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            m60180I1(typedArrayM60772i.getBoolean(R$styleable.Chip_checkedIconEnabled, false));
        }
        m60165D1(C20156c.m95365e(this.f62733g0, typedArrayM60772i, R$styleable.Chip_checkedIcon));
        if (typedArrayM60772i.hasValue(R$styleable.Chip_checkedIconTint)) {
            m60171F1(C20156c.m95361a(this.f62733g0, typedArrayM60772i, R$styleable.Chip_checkedIconTint));
        }
        m60172F2(C13677h.m72999b(this.f62733g0, typedArrayM60772i, R$styleable.Chip_showMotionSpec));
        m60279v2(C13677h.m72999b(this.f62733g0, typedArrayM60772i, R$styleable.Chip_hideMotionSpec));
        m60229Z1(typedArrayM60772i.getDimension(R$styleable.Chip_chipStartPadding, LlmConfig.TEMPERATURE_MIN));
        m60288z2(typedArrayM60772i.getDimension(R$styleable.Chip_iconStartPadding, LlmConfig.TEMPERATURE_MIN));
        m60283x2(typedArrayM60772i.getDimension(R$styleable.Chip_iconEndPadding, LlmConfig.TEMPERATURE_MIN));
        m60196N2(typedArrayM60772i.getDimension(R$styleable.Chip_textStartPadding, LlmConfig.TEMPERATURE_MIN));
        m60187K2(typedArrayM60772i.getDimension(R$styleable.Chip_textEndPadding, LlmConfig.TEMPERATURE_MIN));
        m60257n2(typedArrayM60772i.getDimension(R$styleable.Chip_closeIconStartPadding, LlmConfig.TEMPERATURE_MIN));
        m60247i2(typedArrayM60772i.getDimension(R$styleable.Chip_closeIconEndPadding, LlmConfig.TEMPERATURE_MIN));
        m60195N1(typedArrayM60772i.getDimension(R$styleable.Chip_chipEndPadding, LlmConfig.TEMPERATURE_MIN));
        m60160B2(typedArrayM60772i.getDimensionPixelSize(R$styleable.Chip_android_maxWidth, Integer.MAX_VALUE));
        typedArrayM60772i.recycle();
    }

    /* JADX INFO: renamed from: y2 */
    public void m60286y2(int i10) {
        m60283x2(this.f62733g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: z1 */
    public void m60287z1() {
        a aVar = this.f62701E0.get();
        if (aVar != null) {
            aVar.mo60124a();
        }
    }

    /* JADX INFO: renamed from: z2 */
    public void m60288z2(float f10) {
        if (this.f62726Z != f10) {
            float fM60264q0 = m60264q0();
            this.f62726Z = f10;
            float fM60264q1 = m60264q0();
            invalidateSelf();
            if (fM60264q0 != fM60264q1) {
                m60287z1();
            }
        }
    }
}
