package com.google.android.material.badge;

import ag.C0214h;
import ag.C0218l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.C0762c1;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.internal.C10406q;
import com.google.android.material.internal.C10409t;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import p333ff.C13670a;
import p731xf.C20156c;
import p731xf.C20157d;

/* JADX INFO: renamed from: com.google.android.material.badge.a */
/* JADX INFO: loaded from: classes4.dex */
public class C10280a extends Drawable implements C10406q.b {

    /* JADX INFO: renamed from: n */
    public static final int f62328n = R$style.Widget_MaterialComponents_Badge;

    /* JADX INFO: renamed from: o */
    public static final int f62329o = R$attr.badgeStyle;

    /* JADX INFO: renamed from: a */
    public final WeakReference<Context> f62330a;

    /* JADX INFO: renamed from: b */
    public final C0214h f62331b;

    /* JADX INFO: renamed from: c */
    public final C10406q f62332c;

    /* JADX INFO: renamed from: d */
    public final Rect f62333d;

    /* JADX INFO: renamed from: e */
    public final BadgeState f62334e;

    /* JADX INFO: renamed from: f */
    public float f62335f;

    /* JADX INFO: renamed from: g */
    public float f62336g;

    /* JADX INFO: renamed from: h */
    public int f62337h;

    /* JADX INFO: renamed from: i */
    public float f62338i;

    /* JADX INFO: renamed from: j */
    public float f62339j;

    /* JADX INFO: renamed from: k */
    public float f62340k;

    /* JADX INFO: renamed from: l */
    public WeakReference<View> f62341l;

    /* JADX INFO: renamed from: m */
    public WeakReference<FrameLayout> f62342m;

    /* JADX INFO: renamed from: com.google.android.material.badge.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f62343a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FrameLayout f62344b;

        public a(View view, FrameLayout frameLayout) {
            this.f62343a = view;
            this.f62344b = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            C10280a.this.m59674Q(this.f62343a, this.f62344b);
        }
    }

    public C10280a(Context context, int i10, int i11, int i12, BadgeState.State state) {
        this.f62330a = new WeakReference<>(context);
        C10409t.m60766c(context);
        this.f62333d = new Rect();
        C10406q c10406q = new C10406q(this);
        this.f62332c = c10406q;
        c10406q.m60752g().setTextAlign(Paint.Align.CENTER);
        BadgeState badgeState = new BadgeState(context, i10, i11, i12, state);
        this.f62334e = badgeState;
        this.f62331b = new C0214h(C0218l.m1010b(context, m59659A() ? badgeState.m59640m() : badgeState.m59636i(), m59659A() ? badgeState.m59639l() : badgeState.m59635h()).m1053m());
        m59672N();
    }

    /* JADX INFO: renamed from: P */
    public static void m59656P(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    /* JADX INFO: renamed from: d */
    public static C10280a m59657d(Context context) {
        return new C10280a(context, 0, f62329o, f62328n, null);
    }

    /* JADX INFO: renamed from: e */
    public static C10280a m59658e(Context context, BadgeState.State state) {
        return new C10280a(context, 0, f62329o, f62328n, state);
    }

    /* JADX INFO: renamed from: A */
    public final boolean m59659A() {
        return m59661C() || m59660B();
    }

    /* JADX INFO: renamed from: B */
    public boolean m59660B() {
        return !this.f62334e.m59624E() && this.f62334e.m59623D();
    }

    /* JADX INFO: renamed from: C */
    public boolean m59661C() {
        return this.f62334e.m59624E();
    }

    /* JADX INFO: renamed from: D */
    public final boolean m59662D() {
        FrameLayout frameLayoutM59684j = m59684j();
        return frameLayoutM59684j != null && frameLayoutM59684j.getId() == R$id.mtrl_anchor_parent;
    }

    /* JADX INFO: renamed from: E */
    public final void m59663E() {
        this.f62332c.m60752g().setAlpha(getAlpha());
        invalidateSelf();
    }

    /* JADX INFO: renamed from: F */
    public final void m59664F() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.f62334e.m59632e());
        if (this.f62331b.m996x() != colorStateListValueOf) {
            this.f62331b.m966b0(colorStateListValueOf);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m59665G() {
        this.f62332c.m60757l(true);
        m59667I();
        m59675R();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: H */
    public final void m59666H() {
        WeakReference<View> weakReference = this.f62341l;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = this.f62341l.get();
        WeakReference<FrameLayout> weakReference2 = this.f62342m;
        m59674Q(view, weakReference2 != null ? weakReference2.get() : null);
    }

    /* JADX INFO: renamed from: I */
    public final void m59667I() {
        Context context = this.f62330a.get();
        if (context == null) {
            return;
        }
        C0214h c0214h = this.f62331b;
        boolean zM59659A = m59659A();
        BadgeState badgeState = this.f62334e;
        int iM59640m = zM59659A ? badgeState.m59640m() : badgeState.m59636i();
        boolean zM59659A2 = m59659A();
        BadgeState badgeState2 = this.f62334e;
        c0214h.setShapeAppearanceModel(C0218l.m1010b(context, iM59640m, zM59659A2 ? badgeState2.m59639l() : badgeState2.m59635h()).m1053m());
        invalidateSelf();
    }

    /* JADX INFO: renamed from: J */
    public final void m59668J() {
        C20157d c20157d;
        Context context = this.f62330a.get();
        if (context == null || this.f62332c.m60750e() == (c20157d = new C20157d(context, this.f62334e.m59620A()))) {
            return;
        }
        this.f62332c.m60756k(c20157d, context);
        m59669K();
        m59675R();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: K */
    public final void m59669K() {
        this.f62332c.m60752g().setColor(this.f62334e.m59637j());
        invalidateSelf();
    }

    /* JADX INFO: renamed from: L */
    public final void m59670L() {
        m59676S();
        this.f62332c.m60757l(true);
        m59675R();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: M */
    public final void m59671M() {
        boolean zM59626G = this.f62334e.m59626G();
        setVisible(zM59626G, false);
        if (!C10281b.f62346a || m59684j() == null || zM59626G) {
            return;
        }
        ((ViewGroup) m59684j().getParent()).invalidate();
    }

    /* JADX INFO: renamed from: N */
    public final void m59672N() {
        m59667I();
        m59668J();
        m59670L();
        m59665G();
        m59663E();
        m59664F();
        m59669K();
        m59666H();
        m59675R();
        m59671M();
    }

    /* JADX INFO: renamed from: O */
    public final void m59673O(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != R$id.mtrl_anchor_parent) {
            WeakReference<FrameLayout> weakReference = this.f62342m;
            if (weakReference == null || weakReference.get() != viewGroup) {
                m59656P(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(R$id.mtrl_anchor_parent);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(iIndexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, iIndexOfChild);
                this.f62342m = new WeakReference<>(frameLayout);
                frameLayout.post(new a(view, frameLayout));
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m59674Q(View view, FrameLayout frameLayout) {
        this.f62341l = new WeakReference<>(view);
        boolean z10 = C10281b.f62346a;
        if (z10 && frameLayout == null) {
            m59673O(view);
        } else {
            this.f62342m = new WeakReference<>(frameLayout);
        }
        if (!z10) {
            m59656P(view);
        }
        m59675R();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: R */
    public final void m59675R() {
        Context context = this.f62330a.get();
        WeakReference<View> weakReference = this.f62341l;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f62333d);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.f62342m;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null || C10281b.f62346a) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        m59679c(rect2, view);
        C10281b.m59706f(this.f62333d, this.f62335f, this.f62336g, this.f62339j, this.f62340k);
        float f10 = this.f62338i;
        if (f10 != -1.0f) {
            this.f62331b.m963Y(f10);
        }
        if (rect.equals(this.f62333d)) {
            return;
        }
        this.f62331b.setBounds(this.f62333d);
    }

    /* JADX INFO: renamed from: S */
    public final void m59676S() {
        if (m59688n() != -2) {
            this.f62337h = ((int) Math.pow(10.0d, ((double) m59688n()) - 1.0d)) - 1;
        } else {
            this.f62337h = m59689o();
        }
    }

    @Override // com.google.android.material.internal.C10406q.b
    /* JADX INFO: renamed from: a */
    public void mo59677a() {
        invalidateSelf();
    }

    /* JADX INFO: renamed from: b */
    public final void m59678b(View view) {
        float y10;
        float x10;
        View viewM59684j = m59684j();
        if (viewM59684j == null) {
            if (!(view.getParent() instanceof View)) {
                return;
            }
            float y11 = view.getY();
            x10 = view.getX();
            viewM59684j = (View) view.getParent();
            y10 = y11;
        } else if (!m59662D()) {
            y10 = 0.0f;
            x10 = 0.0f;
        } else {
            if (!(viewM59684j.getParent() instanceof View)) {
                return;
            }
            y10 = viewM59684j.getY();
            x10 = viewM59684j.getX();
            viewM59684j = (View) viewM59684j.getParent();
        }
        float fM59698x = m59698x(viewM59684j, y10);
        float fM59687m = m59687m(viewM59684j, x10);
        float fM59682h = m59682h(viewM59684j, y10);
        float fM59693s = m59693s(viewM59684j, x10);
        if (fM59698x < LlmConfig.TEMPERATURE_MIN) {
            this.f62336g += Math.abs(fM59698x);
        }
        if (fM59687m < LlmConfig.TEMPERATURE_MIN) {
            this.f62335f += Math.abs(fM59687m);
        }
        if (fM59682h > LlmConfig.TEMPERATURE_MIN) {
            this.f62336g -= Math.abs(fM59682h);
        }
        if (fM59693s > LlmConfig.TEMPERATURE_MIN) {
            this.f62335f -= Math.abs(fM59693s);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m59679c(Rect rect, View view) {
        boolean zM59659A = m59659A();
        BadgeState badgeState = this.f62334e;
        float f10 = zM59659A ? badgeState.f62320d : badgeState.f62319c;
        this.f62338i = f10;
        if (f10 != -1.0f) {
            this.f62339j = f10;
            this.f62340k = f10;
        } else {
            boolean zM59659A2 = m59659A();
            BadgeState badgeState2 = this.f62334e;
            this.f62339j = Math.round((zM59659A2 ? badgeState2.f62323g : badgeState2.f62321e) / 2.0f);
            boolean zM59659A3 = m59659A();
            BadgeState badgeState3 = this.f62334e;
            this.f62340k = Math.round((zM59659A3 ? badgeState3.f62324h : badgeState3.f62322f) / 2.0f);
        }
        if (m59659A()) {
            String strM59681g = m59681g();
            this.f62339j = Math.max(this.f62339j, (this.f62332c.m60753h(strM59681g) / 2.0f) + this.f62334e.m59634g());
            float fMax = Math.max(this.f62340k, (this.f62332c.m60751f(strM59681g) / 2.0f) + this.f62334e.m59638k());
            this.f62340k = fMax;
            this.f62339j = Math.max(this.f62339j, fMax);
        }
        int iM59700z = m59700z();
        int iM59633f = this.f62334e.m59633f();
        if (iM59633f == 8388691 || iM59633f == 8388693) {
            this.f62336g = rect.bottom - iM59700z;
        } else {
            this.f62336g = rect.top + iM59700z;
        }
        int iM59699y = m59699y();
        int iM59633f2 = this.f62334e.m59633f();
        if (iM59633f2 == 8388659 || iM59633f2 == 8388691) {
            this.f62335f = C0762c1.m3952A(view) == 0 ? (rect.left - this.f62339j) + iM59699y : (rect.right + this.f62339j) - iM59699y;
        } else {
            this.f62335f = C0762c1.m3952A(view) == 0 ? (rect.right + this.f62339j) - iM59699y : (rect.left - this.f62339j) + iM59699y;
        }
        if (this.f62334e.m59625F()) {
            m59678b(view);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f62331b.draw(canvas);
        if (m59659A()) {
            m59680f(canvas);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m59680f(Canvas canvas) {
        String strM59681g = m59681g();
        if (strM59681g != null) {
            Rect rect = new Rect();
            this.f62332c.m60752g().getTextBounds(strM59681g, 0, strM59681g.length(), rect);
            float fExactCenterY = this.f62336g - rect.exactCenterY();
            canvas.drawText(strM59681g, this.f62335f, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), this.f62332c.m60752g());
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m59681g() {
        if (m59661C()) {
            return m59696v();
        }
        if (m59660B()) {
            return m59691q();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f62334e.m59631d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f62333d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f62333d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: h */
    public final float m59682h(View view, float f10) {
        if (!(view.getParent() instanceof View)) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        return ((this.f62336g + this.f62340k) - (((View) view.getParent()).getHeight() - view.getY())) + f10;
    }

    /* JADX INFO: renamed from: i */
    public CharSequence m59683i() {
        if (!isVisible()) {
            return null;
        }
        if (m59661C()) {
            return m59697w();
        }
        return m59660B() ? m59692r() : m59685k();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public FrameLayout m59684j() {
        WeakReference<FrameLayout> weakReference = this.f62342m;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final CharSequence m59685k() {
        return this.f62334e.m59643p();
    }

    /* JADX INFO: renamed from: l */
    public int m59686l() {
        return this.f62334e.m59646s();
    }

    /* JADX INFO: renamed from: m */
    public final float m59687m(View view, float f10) {
        return (this.f62335f - this.f62339j) + view.getX() + f10;
    }

    /* JADX INFO: renamed from: n */
    public int m59688n() {
        return this.f62334e.m59648u();
    }

    /* JADX INFO: renamed from: o */
    public int m59689o() {
        return this.f62334e.m59649v();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C10406q.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    /* JADX INFO: renamed from: p */
    public int m59690p() {
        if (this.f62334e.m59623D()) {
            return this.f62334e.m59650w();
        }
        return 0;
    }

    /* JADX INFO: renamed from: q */
    public final String m59691q() {
        if (this.f62337h == -2 || m59690p() <= this.f62337h) {
            return NumberFormat.getInstance(this.f62334e.m59651x()).format(m59690p());
        }
        Context context = this.f62330a.get();
        return context == null ? "" : String.format(this.f62334e.m59651x(), context.getString(R$string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f62337h), "+");
    }

    /* JADX INFO: renamed from: r */
    public final String m59692r() {
        Context context;
        if (this.f62334e.m59644q() == 0 || (context = this.f62330a.get()) == null) {
            return null;
        }
        return (this.f62337h == -2 || m59690p() <= this.f62337h) ? context.getResources().getQuantityString(this.f62334e.m59644q(), m59690p(), Integer.valueOf(m59690p())) : context.getString(this.f62334e.m59641n(), Integer.valueOf(this.f62337h));
    }

    /* JADX INFO: renamed from: s */
    public final float m59693s(View view, float f10) {
        if (!(view.getParent() instanceof View)) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        return ((this.f62335f + this.f62339j) - (((View) view.getParent()).getWidth() - view.getX())) + f10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f62334e.m59627I(i10);
        m59663E();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    /* JADX INFO: renamed from: t */
    public BadgeState.State m59694t() {
        return this.f62334e.m59652y();
    }

    /* JADX INFO: renamed from: u */
    public String m59695u() {
        return this.f62334e.m59653z();
    }

    /* JADX INFO: renamed from: v */
    public final String m59696v() {
        String strM59695u = m59695u();
        int iM59688n = m59688n();
        if (iM59688n == -2 || strM59695u == null || strM59695u.length() <= iM59688n) {
            return strM59695u;
        }
        Context context = this.f62330a.get();
        if (context == null) {
            return "";
        }
        return String.format(context.getString(R$string.m3_exceed_max_badge_text_suffix), strM59695u.substring(0, iM59688n - 1), "…");
    }

    /* JADX INFO: renamed from: w */
    public final CharSequence m59697w() {
        CharSequence charSequenceM59642o = this.f62334e.m59642o();
        return charSequenceM59642o != null ? charSequenceM59642o : m59695u();
    }

    /* JADX INFO: renamed from: x */
    public final float m59698x(View view, float f10) {
        return (this.f62336g - this.f62340k) + view.getY() + f10;
    }

    /* JADX INFO: renamed from: y */
    public final int m59699y() {
        boolean zM59659A = m59659A();
        BadgeState badgeState = this.f62334e;
        int iM59645r = zM59659A ? badgeState.m59645r() : badgeState.m59646s();
        if (this.f62334e.f62327k == 1) {
            boolean zM59659A2 = m59659A();
            BadgeState badgeState2 = this.f62334e;
            iM59645r += zM59659A2 ? badgeState2.f62326j : badgeState2.f62325i;
        }
        return iM59645r + this.f62334e.m59629b();
    }

    /* JADX INFO: renamed from: z */
    public final int m59700z() {
        int iM59622C = this.f62334e.m59622C();
        if (m59659A()) {
            iM59622C = this.f62334e.m59621B();
            Context context = this.f62330a.get();
            if (context != null) {
                iM59622C = C13670a.m72988c(iM59622C, iM59622C - this.f62334e.m59647t(), C13670a.m72987b(LlmConfig.TEMPERATURE_MIN, 1.0f, 0.3f, 1.0f, C20156c.m95366f(context) - 1.0f));
            }
        }
        if (this.f62334e.f62327k == 0) {
            iM59622C -= Math.round(this.f62340k);
        }
        return iM59622C + this.f62334e.m59630c();
    }
}
