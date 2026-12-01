package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.C0762c1;
import androidx.core.view.C0830t;
import com.zijun.voicelib.llm.LlmConfig;
import p333ff.C13670a;
import p503o1.C16638a;
import p517of.C16836a;
import p617s1.C18337r;
import p630t1.C18595i;
import p731xf.C20154a;
import p731xf.C20157d;
import p731xf.C20163j;

/* JADX INFO: renamed from: com.google.android.material.internal.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C10390a {

    /* JADX INFO: renamed from: t0 */
    public static final boolean f63056t0 = false;

    /* JADX INFO: renamed from: A */
    public Typeface f63057A;

    /* JADX INFO: renamed from: B */
    public Typeface f63058B;

    /* JADX INFO: renamed from: C */
    public Typeface f63059C;

    /* JADX INFO: renamed from: D */
    public C20154a f63060D;

    /* JADX INFO: renamed from: E */
    public C20154a f63061E;

    /* JADX INFO: renamed from: G */
    public CharSequence f63063G;

    /* JADX INFO: renamed from: H */
    public CharSequence f63064H;

    /* JADX INFO: renamed from: I */
    public boolean f63065I;

    /* JADX INFO: renamed from: K */
    public boolean f63067K;

    /* JADX INFO: renamed from: L */
    public Bitmap f63068L;

    /* JADX INFO: renamed from: M */
    public Paint f63069M;

    /* JADX INFO: renamed from: N */
    public float f63070N;

    /* JADX INFO: renamed from: O */
    public float f63071O;

    /* JADX INFO: renamed from: P */
    public float f63072P;

    /* JADX INFO: renamed from: Q */
    public float f63073Q;

    /* JADX INFO: renamed from: R */
    public float f63074R;

    /* JADX INFO: renamed from: S */
    public int f63075S;

    /* JADX INFO: renamed from: T */
    public int[] f63076T;

    /* JADX INFO: renamed from: U */
    public boolean f63077U;

    /* JADX INFO: renamed from: V */
    public final TextPaint f63078V;

    /* JADX INFO: renamed from: W */
    public final TextPaint f63079W;

    /* JADX INFO: renamed from: X */
    public TimeInterpolator f63080X;

    /* JADX INFO: renamed from: Y */
    public TimeInterpolator f63081Y;

    /* JADX INFO: renamed from: Z */
    public float f63082Z;

    /* JADX INFO: renamed from: a */
    public final View f63083a;

    /* JADX INFO: renamed from: a0 */
    public float f63084a0;

    /* JADX INFO: renamed from: b */
    public float f63085b;

    /* JADX INFO: renamed from: b0 */
    public float f63086b0;

    /* JADX INFO: renamed from: c */
    public boolean f63087c;

    /* JADX INFO: renamed from: c0 */
    public ColorStateList f63088c0;

    /* JADX INFO: renamed from: d */
    public float f63089d;

    /* JADX INFO: renamed from: d0 */
    public float f63090d0;

    /* JADX INFO: renamed from: e */
    public float f63091e;

    /* JADX INFO: renamed from: e0 */
    public float f63092e0;

    /* JADX INFO: renamed from: f */
    public int f63093f;

    /* JADX INFO: renamed from: f0 */
    public float f63094f0;

    /* JADX INFO: renamed from: g */
    public final Rect f63095g;

    /* JADX INFO: renamed from: g0 */
    public ColorStateList f63096g0;

    /* JADX INFO: renamed from: h */
    public final Rect f63097h;

    /* JADX INFO: renamed from: h0 */
    public float f63098h0;

    /* JADX INFO: renamed from: i */
    public final RectF f63099i;

    /* JADX INFO: renamed from: i0 */
    public float f63100i0;

    /* JADX INFO: renamed from: j0 */
    public float f63102j0;

    /* JADX INFO: renamed from: k0 */
    public StaticLayout f63104k0;

    /* JADX INFO: renamed from: l0 */
    public float f63106l0;

    /* JADX INFO: renamed from: m0 */
    public float f63108m0;

    /* JADX INFO: renamed from: n */
    public ColorStateList f63109n;

    /* JADX INFO: renamed from: n0 */
    public float f63110n0;

    /* JADX INFO: renamed from: o */
    public ColorStateList f63111o;

    /* JADX INFO: renamed from: o0 */
    public CharSequence f63112o0;

    /* JADX INFO: renamed from: p */
    public int f63113p;

    /* JADX INFO: renamed from: q */
    public float f63115q;

    /* JADX INFO: renamed from: r */
    public float f63117r;

    /* JADX INFO: renamed from: s */
    public float f63119s;

    /* JADX INFO: renamed from: t */
    public float f63121t;

    /* JADX INFO: renamed from: u */
    public float f63122u;

    /* JADX INFO: renamed from: v */
    public float f63123v;

    /* JADX INFO: renamed from: w */
    public Typeface f63124w;

    /* JADX INFO: renamed from: x */
    public Typeface f63125x;

    /* JADX INFO: renamed from: y */
    public Typeface f63126y;

    /* JADX INFO: renamed from: z */
    public Typeface f63127z;

    /* JADX INFO: renamed from: j */
    public int f63101j = 16;

    /* JADX INFO: renamed from: k */
    public int f63103k = 16;

    /* JADX INFO: renamed from: l */
    public float f63105l = 15.0f;

    /* JADX INFO: renamed from: m */
    public float f63107m = 15.0f;

    /* JADX INFO: renamed from: F */
    public TextUtils.TruncateAt f63062F = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: J */
    public boolean f63066J = true;

    /* JADX INFO: renamed from: p0 */
    public int f63114p0 = 1;

    /* JADX INFO: renamed from: q0 */
    public float f63116q0 = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: r0 */
    public float f63118r0 = 1.0f;

    /* JADX INFO: renamed from: s0 */
    public int f63120s0 = C10404o.f63199n;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a */
    public class a implements C20154a.a {
        public a() {
        }

        @Override // p731xf.C20154a.a
        /* JADX INFO: renamed from: a */
        public void mo60653a(Typeface typeface) {
            C10390a.this.m60611T(typeface);
        }
    }

    public C10390a(View view) {
        this.f63083a = view;
        TextPaint textPaint = new TextPaint(129);
        this.f63078V = textPaint;
        this.f63079W = new TextPaint(textPaint);
        this.f63097h = new Rect();
        this.f63095g = new Rect();
        this.f63099i = new RectF();
        this.f63091e = m60625e();
        m60600H(view.getContext().getResources().getConfiguration());
    }

    /* JADX INFO: renamed from: C */
    public static boolean m60591C(float f10, float f11) {
        return Math.abs(f10 - f11) < 1.0E-5f;
    }

    /* JADX INFO: renamed from: G */
    public static float m60592G(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return C13670a.m72986a(f10, f11, f12);
    }

    /* JADX INFO: renamed from: L */
    public static boolean m60593L(Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    /* JADX INFO: renamed from: a */
    public static int m60594a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), Math.round((Color.red(i10) * f11) + (Color.red(i11) * f10)), Math.round((Color.green(i10) * f11) + (Color.green(i11) * f10)), Math.round((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    /* JADX INFO: renamed from: A */
    public final void m60595A(TextPaint textPaint) {
        textPaint.setTextSize(this.f63105l);
        textPaint.setTypeface(this.f63127z);
        textPaint.setLetterSpacing(this.f63100i0);
    }

    /* JADX INFO: renamed from: B */
    public final void m60596B(float f10) {
        boolean z10 = this.f63087c;
        RectF rectF = this.f63099i;
        if (z10) {
            rectF.set(f10 < this.f63091e ? this.f63095g : this.f63097h);
            return;
        }
        rectF.left = m60592G(this.f63095g.left, this.f63097h.left, f10, this.f63080X);
        this.f63099i.top = m60592G(this.f63115q, this.f63117r, f10, this.f63080X);
        this.f63099i.right = m60592G(this.f63095g.right, this.f63097h.right, f10, this.f63080X);
        this.f63099i.bottom = m60592G(this.f63095g.bottom, this.f63097h.bottom, f10, this.f63080X);
    }

    /* JADX INFO: renamed from: D */
    public final boolean m60597D() {
        return C0762c1.m3952A(this.f63083a) == 1;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m60598E() {
        ColorStateList colorStateList = this.f63111o;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f63109n;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    /* JADX INFO: renamed from: F */
    public final boolean m60599F(CharSequence charSequence, boolean z10) {
        return (z10 ? C18337r.f93584d : C18337r.f93583c).isRtl(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: H */
    public void m60600H(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f63126y;
            if (typeface != null) {
                this.f63125x = C20163j.m95393b(configuration, typeface);
            }
            Typeface typeface2 = this.f63058B;
            if (typeface2 != null) {
                this.f63057A = C20163j.m95393b(configuration, typeface2);
            }
            Typeface typeface3 = this.f63125x;
            if (typeface3 == null) {
                typeface3 = this.f63126y;
            }
            this.f63124w = typeface3;
            Typeface typeface4 = this.f63057A;
            if (typeface4 == null) {
                typeface4 = this.f63058B;
            }
            this.f63127z = typeface4;
            m60603K(true);
        }
    }

    /* JADX INFO: renamed from: I */
    public final float m60601I(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: J */
    public void m60602J() {
        m60603K(false);
    }

    /* JADX INFO: renamed from: K */
    public void m60603K(boolean z10) {
        if ((this.f63083a.getHeight() <= 0 || this.f63083a.getWidth() <= 0) && !z10) {
            return;
        }
        m60619b(z10);
        m60621c();
    }

    /* JADX INFO: renamed from: M */
    public void m60604M(ColorStateList colorStateList) {
        if (this.f63111o == colorStateList && this.f63109n == colorStateList) {
            return;
        }
        this.f63111o = colorStateList;
        this.f63109n = colorStateList;
        m60602J();
    }

    /* JADX INFO: renamed from: N */
    public void m60605N(int i10, int i11, int i12, int i13) {
        if (m60593L(this.f63097h, i10, i11, i12, i13)) {
            return;
        }
        this.f63097h.set(i10, i11, i12, i13);
        this.f63077U = true;
    }

    /* JADX INFO: renamed from: O */
    public void m60606O(Rect rect) {
        m60605N(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: P */
    public void m60607P(int i10) {
        C20157d c20157d = new C20157d(this.f63083a.getContext(), i10);
        if (c20157d.m95380i() != null) {
            this.f63111o = c20157d.m95380i();
        }
        if (c20157d.m95381j() != LlmConfig.TEMPERATURE_MIN) {
            this.f63107m = c20157d.m95381j();
        }
        ColorStateList colorStateList = c20157d.f99778c;
        if (colorStateList != null) {
            this.f63088c0 = colorStateList;
        }
        this.f63084a0 = c20157d.f99783h;
        this.f63086b0 = c20157d.f99784i;
        this.f63082Z = c20157d.f99785j;
        this.f63098h0 = c20157d.f99787l;
        C20154a c20154a = this.f63061E;
        if (c20154a != null) {
            c20154a.m95353c();
        }
        this.f63061E = new C20154a(new a(), c20157d.m95376e());
        c20157d.m95379h(this.f63083a.getContext(), this.f63061E);
        m60602J();
    }

    /* JADX INFO: renamed from: Q */
    public final void m60608Q(float f10) {
        this.f63108m0 = f10;
        C0762c1.m4001f0(this.f63083a);
    }

    /* JADX INFO: renamed from: R */
    public void m60609R(ColorStateList colorStateList) {
        if (this.f63111o != colorStateList) {
            this.f63111o = colorStateList;
            m60602J();
        }
    }

    /* JADX INFO: renamed from: S */
    public void m60610S(int i10) {
        if (this.f63103k != i10) {
            this.f63103k = i10;
            m60602J();
        }
    }

    /* JADX INFO: renamed from: T */
    public void m60611T(Typeface typeface) {
        if (m60612U(typeface)) {
            m60602J();
        }
    }

    /* JADX INFO: renamed from: U */
    public final boolean m60612U(Typeface typeface) {
        C20154a c20154a = this.f63061E;
        if (c20154a != null) {
            c20154a.m95353c();
        }
        if (this.f63126y == typeface) {
            return false;
        }
        this.f63126y = typeface;
        Typeface typefaceM95393b = C20163j.m95393b(this.f63083a.getContext().getResources().getConfiguration(), typeface);
        this.f63125x = typefaceM95393b;
        if (typefaceM95393b == null) {
            typefaceM95393b = this.f63126y;
        }
        this.f63124w = typefaceM95393b;
        return true;
    }

    /* JADX INFO: renamed from: V */
    public void m60613V(int i10, int i11, int i12, int i13) {
        if (m60593L(this.f63095g, i10, i11, i12, i13)) {
            return;
        }
        this.f63095g.set(i10, i11, i12, i13);
        this.f63077U = true;
    }

    /* JADX INFO: renamed from: W */
    public void m60614W(Rect rect) {
        m60613V(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: X */
    public void m60615X(float f10) {
        if (this.f63100i0 != f10) {
            this.f63100i0 = f10;
            m60602J();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m60616Y(float f10) {
        this.f63110n0 = f10;
        C0762c1.m4001f0(this.f63083a);
    }

    /* JADX INFO: renamed from: Z */
    public void m60617Z(int i10) {
        if (this.f63101j != i10) {
            this.f63101j = i10;
            m60602J();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m60618a0(float f10) {
        if (this.f63105l != f10) {
            this.f63105l = f10;
            m60602J();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m60619b(boolean z10) {
        StaticLayout staticLayout;
        m60633i(1.0f, z10);
        CharSequence charSequence = this.f63064H;
        if (charSequence != null && (staticLayout = this.f63104k0) != null) {
            this.f63112o0 = TextUtils.ellipsize(charSequence, this.f63078V, staticLayout.getWidth(), this.f63062F);
        }
        CharSequence charSequence2 = this.f63112o0;
        float fM60601I = LlmConfig.TEMPERATURE_MIN;
        if (charSequence2 != null) {
            this.f63106l0 = m60601I(this.f63078V, charSequence2);
        } else {
            this.f63106l0 = LlmConfig.TEMPERATURE_MIN;
        }
        int iM4300b = C0830t.m4300b(this.f63103k, this.f63065I ? 1 : 0);
        int i10 = iM4300b & 112;
        if (i10 == 48) {
            this.f63117r = this.f63097h.top;
        } else if (i10 != 80) {
            this.f63117r = this.f63097h.centerY() - ((this.f63078V.descent() - this.f63078V.ascent()) / 2.0f);
        } else {
            this.f63117r = this.f63097h.bottom + this.f63078V.ascent();
        }
        int i11 = iM4300b & 8388615;
        if (i11 != 1) {
            Rect rect = this.f63097h;
            if (i11 != 5) {
                this.f63121t = rect.left;
            } else {
                this.f63121t = rect.right - this.f63106l0;
            }
        } else {
            this.f63121t = this.f63097h.centerX() - (this.f63106l0 / 2.0f);
        }
        m60633i(LlmConfig.TEMPERATURE_MIN, z10);
        StaticLayout staticLayout2 = this.f63104k0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.f63104k0;
        if (staticLayout3 == null || this.f63114p0 <= 1) {
            CharSequence charSequence3 = this.f63064H;
            if (charSequence3 != null) {
                fM60601I = m60601I(this.f63078V, charSequence3);
            }
        } else {
            fM60601I = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.f63104k0;
        this.f63113p = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int iM4300b2 = C0830t.m4300b(this.f63101j, this.f63065I ? 1 : 0);
        int i12 = iM4300b2 & 112;
        if (i12 != 48) {
            Rect rect2 = this.f63095g;
            if (i12 != 80) {
                this.f63115q = rect2.centerY() - (height / 2.0f);
            } else {
                this.f63115q = (rect2.bottom - height) + this.f63078V.descent();
            }
        } else {
            this.f63115q = this.f63095g.top;
        }
        int i13 = iM4300b2 & 8388615;
        if (i13 != 1) {
            Rect rect3 = this.f63095g;
            if (i13 != 5) {
                this.f63119s = rect3.left;
            } else {
                this.f63119s = rect3.right - fM60601I;
            }
        } else {
            this.f63119s = this.f63095g.centerX() - (fM60601I / 2.0f);
        }
        m60635j();
        m60624d0(this.f63085b);
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m60620b0(Typeface typeface) {
        C20154a c20154a = this.f63060D;
        if (c20154a != null) {
            c20154a.m95353c();
        }
        if (this.f63058B == typeface) {
            return false;
        }
        this.f63058B = typeface;
        Typeface typefaceM95393b = C20163j.m95393b(this.f63083a.getContext().getResources().getConfiguration(), typeface);
        this.f63057A = typefaceM95393b;
        if (typefaceM95393b == null) {
            typefaceM95393b = this.f63058B;
        }
        this.f63127z = typefaceM95393b;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m60621c() {
        m60629g(this.f63085b);
    }

    /* JADX INFO: renamed from: c0 */
    public void m60622c0(float f10) {
        float fM83413a = C16638a.m83413a(f10, LlmConfig.TEMPERATURE_MIN, 1.0f);
        if (fM83413a != this.f63085b) {
            this.f63085b = fM83413a;
            m60621c();
        }
    }

    /* JADX INFO: renamed from: d */
    public final float m60623d(float f10) {
        float f11 = this.f63091e;
        return f10 <= f11 ? C13670a.m72987b(1.0f, LlmConfig.TEMPERATURE_MIN, this.f63089d, f11, f10) : C13670a.m72987b(LlmConfig.TEMPERATURE_MIN, 1.0f, f11, 1.0f, f10);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m60624d0(float f10) {
        m60631h(f10);
        boolean z10 = f63056t0 && this.f63070N != 1.0f;
        this.f63067K = z10;
        if (z10) {
            m60640n();
        }
        C0762c1.m4001f0(this.f63083a);
    }

    /* JADX INFO: renamed from: e */
    public final float m60625e() {
        float f10 = this.f63089d;
        return f10 + ((1.0f - f10) * 0.5f);
    }

    /* JADX INFO: renamed from: e0 */
    public void m60626e0(TimeInterpolator timeInterpolator) {
        this.f63080X = timeInterpolator;
        m60602J();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m60627f(CharSequence charSequence) {
        boolean zM60597D = m60597D();
        return this.f63066J ? m60599F(charSequence, zM60597D) : zM60597D;
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m60628f0(int[] iArr) {
        this.f63076T = iArr;
        if (!m60598E()) {
            return false;
        }
        m60602J();
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m60629g(float f10) {
        float f11;
        m60596B(f10);
        if (!this.f63087c) {
            this.f63122u = m60592G(this.f63119s, this.f63121t, f10, this.f63080X);
            this.f63123v = m60592G(this.f63115q, this.f63117r, f10, this.f63080X);
            m60624d0(f10);
            f11 = f10;
        } else if (f10 < this.f63091e) {
            this.f63122u = this.f63119s;
            this.f63123v = this.f63115q;
            m60624d0(LlmConfig.TEMPERATURE_MIN);
            f11 = 0.0f;
        } else {
            this.f63122u = this.f63121t;
            this.f63123v = this.f63117r - Math.max(0, this.f63093f);
            m60624d0(1.0f);
            f11 = 1.0f;
        }
        TimeInterpolator timeInterpolator = C13670a.f76474b;
        m60608Q(1.0f - m60592G(LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f - f10, timeInterpolator));
        m60616Y(m60592G(1.0f, LlmConfig.TEMPERATURE_MIN, f10, timeInterpolator));
        ColorStateList colorStateList = this.f63111o;
        ColorStateList colorStateList2 = this.f63109n;
        TextPaint textPaint = this.f63078V;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(m60594a(m60648v(), m60646t(), f11));
        } else {
            textPaint.setColor(m60646t());
        }
        float f12 = this.f63098h0;
        float f13 = this.f63100i0;
        TextPaint textPaint2 = this.f63078V;
        if (f12 != f13) {
            textPaint2.setLetterSpacing(m60592G(f13, f12, f10, timeInterpolator));
        } else {
            textPaint2.setLetterSpacing(f12);
        }
        this.f63072P = m60592G(this.f63090d0, this.f63082Z, f10, null);
        this.f63073Q = m60592G(this.f63092e0, this.f63084a0, f10, null);
        this.f63074R = m60592G(this.f63094f0, this.f63086b0, f10, null);
        int iM60594a = m60594a(m60647u(this.f63096g0), m60647u(this.f63088c0), f10);
        this.f63075S = iM60594a;
        this.f63078V.setShadowLayer(this.f63072P, this.f63073Q, this.f63074R, iM60594a);
        if (this.f63087c) {
            this.f63078V.setAlpha((int) (m60623d(f10) * this.f63078V.getAlpha()));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint3 = this.f63078V;
                textPaint3.setShadowLayer(this.f63072P, this.f63073Q, this.f63074R, C16836a.m84138a(this.f63075S, textPaint3.getAlpha()));
            }
        }
        C0762c1.m4001f0(this.f63083a);
    }

    /* JADX INFO: renamed from: g0 */
    public void m60630g0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f63063G, charSequence)) {
            this.f63063G = charSequence;
            this.f63064H = null;
            m60635j();
            m60602J();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m60631h(float f10) {
        m60633i(f10, false);
    }

    /* JADX INFO: renamed from: h0 */
    public void m60632h0(TimeInterpolator timeInterpolator) {
        this.f63081Y = timeInterpolator;
        m60602J();
    }

    /* JADX INFO: renamed from: i */
    public final void m60633i(float f10, boolean z10) {
        float f11;
        float f12;
        Typeface typeface;
        if (this.f63063G == null) {
            return;
        }
        float fWidth = this.f63097h.width();
        float fWidth2 = this.f63095g.width();
        if (m60591C(f10, 1.0f)) {
            f11 = this.f63107m;
            f12 = this.f63098h0;
            this.f63070N = 1.0f;
            typeface = this.f63124w;
        } else {
            float f13 = this.f63105l;
            float f14 = this.f63100i0;
            Typeface typeface2 = this.f63127z;
            if (m60591C(f10, LlmConfig.TEMPERATURE_MIN)) {
                this.f63070N = 1.0f;
            } else {
                this.f63070N = m60592G(this.f63105l, this.f63107m, f10, this.f63081Y) / this.f63105l;
            }
            float f15 = this.f63107m / this.f63105l;
            fWidth = (z10 || this.f63087c || fWidth2 * f15 <= fWidth) ? fWidth2 : Math.min(fWidth / f15, fWidth2);
            f11 = f13;
            f12 = f14;
            typeface = typeface2;
        }
        boolean z11 = false;
        if (fWidth > LlmConfig.TEMPERATURE_MIN) {
            boolean z12 = this.f63071O != f11;
            boolean z13 = this.f63102j0 != f12;
            boolean z14 = this.f63059C != typeface;
            StaticLayout staticLayout = this.f63104k0;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || this.f63077U;
            this.f63071O = f11;
            this.f63102j0 = f12;
            this.f63059C = typeface;
            this.f63077U = false;
            this.f63078V.setLinearText(this.f63070N != 1.0f);
            z11 = z15;
        }
        if (this.f63064H == null || z11) {
            this.f63078V.setTextSize(this.f63071O);
            this.f63078V.setTypeface(this.f63059C);
            this.f63078V.setLetterSpacing(this.f63102j0);
            this.f63065I = m60627f(this.f63063G);
            StaticLayout staticLayoutM60637k = m60637k(m60636j0() ? this.f63114p0 : 1, fWidth, this.f63065I);
            this.f63104k0 = staticLayoutM60637k;
            this.f63064H = staticLayoutM60637k.getText();
        }
    }

    /* JADX INFO: renamed from: i0 */
    public void m60634i0(Typeface typeface) {
        boolean zM60612U = m60612U(typeface);
        boolean zM60620b0 = m60620b0(typeface);
        if (zM60612U || zM60620b0) {
            m60602J();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m60635j() {
        Bitmap bitmap = this.f63068L;
        if (bitmap != null) {
            bitmap.recycle();
            this.f63068L = null;
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m60636j0() {
        if (this.f63114p0 > 1) {
            return (!this.f63065I || this.f63087c) && !this.f63067K;
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final StaticLayout m60637k(int i10, float f10, boolean z10) {
        return (StaticLayout) C18595i.m90007g(C10404o.m60736b(this.f63063G, this.f63078V, (int) f10).m60739d(this.f63062F).m60742g(z10).m60738c(i10 == 1 ? Layout.Alignment.ALIGN_NORMAL : m60651y()).m60741f(false).m60744i(i10).m60743h(this.f63116q0, this.f63118r0).m60740e(this.f63120s0).m60745j(null).m60737a());
    }

    /* JADX INFO: renamed from: l */
    public void m60638l(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f63064H == null || this.f63099i.width() <= LlmConfig.TEMPERATURE_MIN || this.f63099i.height() <= LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        this.f63078V.setTextSize(this.f63071O);
        float f10 = this.f63122u;
        float f11 = this.f63123v;
        boolean z10 = this.f63067K && this.f63068L != null;
        float f12 = this.f63070N;
        if (f12 != 1.0f && !this.f63087c) {
            canvas.scale(f12, f12, f10, f11);
        }
        if (z10) {
            canvas.drawBitmap(this.f63068L, f10, f11, this.f63069M);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!m60636j0() || (this.f63087c && this.f63085b <= this.f63091e)) {
            canvas.translate(f10, f11);
            this.f63104k0.draw(canvas);
        } else {
            m60639m(canvas, this.f63122u - this.f63104k0.getLineStart(0), f11);
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: m */
    public final void m60639m(Canvas canvas, float f10, float f11) {
        int alpha = this.f63078V.getAlpha();
        canvas.translate(f10, f11);
        if (!this.f63087c) {
            this.f63078V.setAlpha((int) (this.f63110n0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f63078V;
                textPaint.setShadowLayer(this.f63072P, this.f63073Q, this.f63074R, C16836a.m84138a(this.f63075S, textPaint.getAlpha()));
            }
            this.f63104k0.draw(canvas);
        }
        if (!this.f63087c) {
            this.f63078V.setAlpha((int) (this.f63108m0 * alpha));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            TextPaint textPaint2 = this.f63078V;
            textPaint2.setShadowLayer(this.f63072P, this.f63073Q, this.f63074R, C16836a.m84138a(this.f63075S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f63104k0.getLineBaseline(0);
        CharSequence charSequence = this.f63112o0;
        float f12 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), LlmConfig.TEMPERATURE_MIN, f12, this.f63078V);
        if (i10 >= 31) {
            this.f63078V.setShadowLayer(this.f63072P, this.f63073Q, this.f63074R, this.f63075S);
        }
        if (this.f63087c) {
            return;
        }
        String strTrim = this.f63112o0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.f63078V.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f63104k0.getLineEnd(0), str.length()), LlmConfig.TEMPERATURE_MIN, f12, (Paint) this.f63078V);
    }

    /* JADX INFO: renamed from: n */
    public final void m60640n() {
        if (this.f63068L != null || this.f63095g.isEmpty() || TextUtils.isEmpty(this.f63064H)) {
            return;
        }
        m60629g(LlmConfig.TEMPERATURE_MIN);
        int width = this.f63104k0.getWidth();
        int height = this.f63104k0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f63068L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f63104k0.draw(new Canvas(this.f63068L));
        if (this.f63069M == null) {
            this.f63069M = new Paint(3);
        }
    }

    /* JADX INFO: renamed from: o */
    public void m60641o(RectF rectF, int i10, int i11) {
        this.f63065I = m60627f(this.f63063G);
        rectF.left = Math.max(m60644r(i10, i11), this.f63097h.left);
        rectF.top = this.f63097h.top;
        rectF.right = Math.min(m60645s(rectF, i10, i11), this.f63097h.right);
        rectF.bottom = this.f63097h.top + m60643q();
    }

    /* JADX INFO: renamed from: p */
    public ColorStateList m60642p() {
        return this.f63111o;
    }

    /* JADX INFO: renamed from: q */
    public float m60643q() {
        m60652z(this.f63079W);
        return -this.f63079W.ascent();
    }

    /* JADX INFO: renamed from: r */
    public final float m60644r(int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) - (this.f63106l0 / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            boolean z10 = this.f63065I;
            Rect rect = this.f63097h;
            return z10 ? rect.left : rect.right - this.f63106l0;
        }
        boolean z11 = this.f63065I;
        Rect rect2 = this.f63097h;
        return z11 ? rect2.right - this.f63106l0 : rect2.left;
    }

    /* JADX INFO: renamed from: s */
    public final float m60645s(RectF rectF, int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) + (this.f63106l0 / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.f63065I ? rectF.left + this.f63106l0 : this.f63097h.right;
        }
        return this.f63065I ? this.f63097h.right : rectF.left + this.f63106l0;
    }

    /* JADX INFO: renamed from: t */
    public int m60646t() {
        return m60647u(this.f63111o);
    }

    /* JADX INFO: renamed from: u */
    public final int m60647u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f63076T;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* JADX INFO: renamed from: v */
    public final int m60648v() {
        return m60647u(this.f63109n);
    }

    /* JADX INFO: renamed from: w */
    public float m60649w() {
        m60595A(this.f63079W);
        return -this.f63079W.ascent();
    }

    /* JADX INFO: renamed from: x */
    public float m60650x() {
        return this.f63085b;
    }

    /* JADX INFO: renamed from: y */
    public final Layout.Alignment m60651y() {
        int iM4300b = C0830t.m4300b(this.f63101j, this.f63065I ? 1 : 0) & 7;
        if (iM4300b == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        boolean z10 = this.f63065I;
        if (iM4300b != 5) {
            return z10 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return z10 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    /* JADX INFO: renamed from: z */
    public final void m60652z(TextPaint textPaint) {
        textPaint.setTextSize(this.f63107m);
        textPaint.setTypeface(this.f63124w);
        textPaint.setLetterSpacing(this.f63098h0);
    }
}
