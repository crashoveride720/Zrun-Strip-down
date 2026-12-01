package p744y1;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.C0750a;
import androidx.core.view.C0762c1;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p490n6.C16412h0;
import p646u1.C18939t;
import p646u1.C18940u;
import p646u1.C18941v;
import p743y0.C20375m;

/* JADX INFO: renamed from: y1.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20377a extends C0750a {

    /* JADX INFO: renamed from: n */
    public static final Rect f100408n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o */
    public static final C20378b.a<C18939t> f100409o = new a();

    /* JADX INFO: renamed from: p */
    public static final C20378b.b<C20375m<C18939t>, C18939t> f100410p = new b();

    /* JADX INFO: renamed from: h */
    public final AccessibilityManager f100415h;

    /* JADX INFO: renamed from: i */
    public final View f100416i;

    /* JADX INFO: renamed from: j */
    public c f100417j;

    /* JADX INFO: renamed from: d */
    public final Rect f100411d = new Rect();

    /* JADX INFO: renamed from: e */
    public final Rect f100412e = new Rect();

    /* JADX INFO: renamed from: f */
    public final Rect f100413f = new Rect();

    /* JADX INFO: renamed from: g */
    public final int[] f100414g = new int[2];

    /* JADX INFO: renamed from: k */
    public int f100418k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l */
    public int f100419l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m */
    public int f100420m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: y1.a$a */
    public class a implements C20378b.a<C18939t> {
        @Override // p744y1.C20378b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo96090a(C18939t c18939t, Rect rect) {
            c18939t.m91992k(rect);
        }
    }

    /* JADX INFO: renamed from: y1.a$b */
    public class b implements C20378b.b<C20375m<C18939t>, C18939t> {
        @Override // p744y1.C20378b.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C18939t mo96092a(C20375m<C18939t> c20375m, int i10) {
            return c20375m.m96056j(i10);
        }

        @Override // p744y1.C20378b.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int mo96093b(C20375m<C18939t> c20375m) {
            return c20375m.m96055i();
        }
    }

    /* JADX INFO: renamed from: y1.a$c */
    public class c extends C18940u {
        public c() {
        }

        @Override // p646u1.C18940u
        /* JADX INFO: renamed from: b */
        public C18939t mo92039b(int i10) {
            return C18939t.m91938W(AbstractC20377a.this.m96066H(i10));
        }

        @Override // p646u1.C18940u
        /* JADX INFO: renamed from: d */
        public C18939t mo92041d(int i10) {
            AbstractC20377a abstractC20377a = AbstractC20377a.this;
            int i11 = i10 == 2 ? abstractC20377a.f100418k : abstractC20377a.f100419l;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return mo92039b(i11);
        }

        @Override // p646u1.C18940u
        /* JADX INFO: renamed from: f */
        public boolean mo92043f(int i10, int i11, Bundle bundle) {
            return AbstractC20377a.this.m96070P(i10, i11, bundle);
        }
    }

    public AbstractC20377a(View view) {
        if (view == null) {
            C16412h0.m82600a("View may not be null");
            throw null;
        }
        this.f100416i = view;
        this.f100415h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (C0762c1.m4038y(view) == 0) {
            C0762c1.m4037x0(view, 1);
        }
    }

    /* JADX INFO: renamed from: D */
    public static Rect m96061D(View view, int i10, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i10 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i10 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i10 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i10 == 130) {
            rect.set(0, -1, width, -1);
            return rect;
        }
        C16412h0.m82600a("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        return null;
    }

    /* JADX INFO: renamed from: F */
    public static int m96062F(int i10) {
        if (i10 == 19) {
            return 33;
        }
        if (i10 != 21) {
            return i10 != 22 ? 130 : 66;
        }
        return 17;
    }

    /* JADX INFO: renamed from: A */
    public final int m96063A() {
        return this.f100419l;
    }

    /* JADX INFO: renamed from: B */
    public abstract int mo60144B(float f10, float f11);

    /* JADX INFO: renamed from: C */
    public abstract void mo60145C(List<Integer> list);

    /* JADX INFO: renamed from: E */
    public final boolean m96064E(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f100416i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f100416i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= LlmConfig.TEMPERATURE_MIN || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m96065G(int i10, Rect rect) {
        C18939t c18939t;
        C20375m<C18939t> c20375mM96088y = m96088y();
        int i11 = this.f100419l;
        C18939t c18939tM96051d = i11 == Integer.MIN_VALUE ? null : c20375mM96088y.m96051d(i11);
        if (i10 == 1 || i10 == 2) {
            c18939t = (C18939t) C20378b.m96099d(c20375mM96088y, f100410p, f100409o, c18939tM96051d, i10, C0762c1.m3952A(this.f100416i) == 1, false);
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                C16412h0.m82600a("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            Rect rect2 = new Rect();
            int i12 = this.f100419l;
            if (i12 != Integer.MIN_VALUE) {
                m96089z(i12, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m96061D(this.f100416i, i10, rect2);
            }
            c18939t = (C18939t) C20378b.m96098c(c20375mM96088y, f100410p, f100409o, c18939tM96051d, rect2, i10);
        }
        return m96074T(c18939t != null ? c20375mM96088y.m96053g(c20375mM96088y.m96052f(c18939t)) : Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: H */
    public C18939t m96066H(int i10) {
        return i10 == -1 ? m96084u() : m96083t(i10);
    }

    /* JADX INFO: renamed from: I */
    public final void m96067I(boolean z10, int i10, Rect rect) {
        int i11 = this.f100419l;
        if (i11 != Integer.MIN_VALUE) {
            m96078o(i11);
        }
        if (z10) {
            m96065G(i10, rect);
        }
    }

    /* JADX INFO: renamed from: J */
    public abstract boolean mo60146J(int i10, int i11, Bundle bundle);

    /* JADX INFO: renamed from: K */
    public void m96068K(AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: L */
    public void m96069L(int i10, AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: M */
    public abstract void mo60147M(C18939t c18939t);

    /* JADX INFO: renamed from: N */
    public abstract void mo60148N(int i10, C18939t c18939t);

    /* JADX INFO: renamed from: O */
    public abstract void mo60149O(int i10, boolean z10);

    /* JADX INFO: renamed from: P */
    public boolean m96070P(int i10, int i11, Bundle bundle) {
        return i10 != -1 ? m96071Q(i10, i11, bundle) : m96072R(i11, bundle);
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m96071Q(int i10, int i11, Bundle bundle) {
        if (i11 == 1) {
            return m96074T(i10);
        }
        if (i11 == 2) {
            return m96078o(i10);
        }
        if (i11 != 64) {
            return i11 != 128 ? mo60146J(i10, i11, bundle) : m96077n(i10);
        }
        return m96073S(i10);
    }

    /* JADX INFO: renamed from: R */
    public final boolean m96072R(int i10, Bundle bundle) {
        return C0762c1.m3997d0(this.f100416i, i10, bundle);
    }

    /* JADX INFO: renamed from: S */
    public final boolean m96073S(int i10) {
        int i11;
        if (!this.f100415h.isEnabled() || !this.f100415h.isTouchExplorationEnabled() || (i11 = this.f100418k) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            m96077n(i11);
        }
        this.f100418k = i10;
        this.f100416i.invalidate();
        m96075U(i10, 32768);
        return true;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m96074T(int i10) {
        int i11;
        if ((!this.f100416i.isFocused() && !this.f100416i.requestFocus()) || (i11 = this.f100419l) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            m96078o(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f100419l = i10;
        mo60149O(i10, true);
        m96075U(i10, 8);
        return true;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m96075U(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f100415h.isEnabled() || (parent = this.f100416i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f100416i, m96080q(i10, i11));
    }

    /* JADX INFO: renamed from: V */
    public final void m96076V(int i10) {
        int i11 = this.f100420m;
        if (i11 == i10) {
            return;
        }
        this.f100420m = i10;
        m96075U(i10, 128);
        m96075U(i11, 256);
    }

    @Override // androidx.core.view.C0750a
    /* JADX INFO: renamed from: b */
    public C18940u mo3805b(View view) {
        if (this.f100417j == null) {
            this.f100417j = new c();
        }
        return this.f100417j;
    }

    @Override // androidx.core.view.C0750a
    /* JADX INFO: renamed from: f */
    public void mo3808f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo3808f(view, accessibilityEvent);
        m96068K(accessibilityEvent);
    }

    @Override // androidx.core.view.C0750a
    /* JADX INFO: renamed from: g */
    public void mo3809g(View view, C18939t c18939t) {
        super.mo3809g(view, c18939t);
        mo60147M(c18939t);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m96077n(int i10) {
        if (this.f100418k != i10) {
            return false;
        }
        this.f100418k = Integer.MIN_VALUE;
        this.f100416i.invalidate();
        m96075U(i10, 65536);
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m96078o(int i10) {
        if (this.f100419l != i10) {
            return false;
        }
        this.f100419l = Integer.MIN_VALUE;
        mo60149O(i10, false);
        m96075U(i10, 8);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m96079p() {
        int i10 = this.f100419l;
        return i10 != Integer.MIN_VALUE && mo60146J(i10, 16, null);
    }

    /* JADX INFO: renamed from: q */
    public final AccessibilityEvent m96080q(int i10, int i11) {
        return i10 != -1 ? m96081r(i10, i11) : m96082s(i11);
    }

    /* JADX INFO: renamed from: r */
    public final AccessibilityEvent m96081r(int i10, int i11) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        C18939t c18939tM96066H = m96066H(i10);
        accessibilityEventObtain.getText().add(c18939tM96066H.m92017x());
        accessibilityEventObtain.setContentDescription(c18939tM96066H.m92005r());
        accessibilityEventObtain.setScrollable(c18939tM96066H.m91965P());
        accessibilityEventObtain.setPassword(c18939tM96066H.m91964O());
        accessibilityEventObtain.setEnabled(c18939tM96066H.m91957I());
        accessibilityEventObtain.setChecked(c18939tM96066H.m91951F());
        m96069L(i10, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            C3552j.m15396a("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            return null;
        }
        accessibilityEventObtain.setClassName(c18939tM96066H.m92000o());
        C18941v.m92046c(accessibilityEventObtain, this.f100416i, i10);
        accessibilityEventObtain.setPackageName(this.f100416i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: s */
    public final AccessibilityEvent m96082s(int i10) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
        this.f100416i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: t */
    public final C18939t m96083t(int i10) {
        C18939t c18939tM91936U = C18939t.m91936U();
        c18939tM91936U.m91995l0(true);
        c18939tM91936U.m91999n0(true);
        c18939tM91936U.m91986g0("android.view.View");
        Rect rect = f100408n;
        c18939tM91936U.m91978c0(rect);
        c18939tM91936U.m91980d0(rect);
        c18939tM91936U.m92014v0(this.f100416i);
        mo60148N(i10, c18939tM91936U);
        if (c18939tM91936U.m92017x() == null && c18939tM91936U.m92005r() == null) {
            C3552j.m15396a("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
            return null;
        }
        c18939tM91936U.m91992k(this.f100412e);
        if (this.f100412e.equals(rect)) {
            C3552j.m15396a("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
            return null;
        }
        int iM91988i = c18939tM91936U.m91988i();
        if ((iM91988i & 64) != 0) {
            C3552j.m15396a("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            return null;
        }
        if ((iM91988i & 128) != 0) {
            C3552j.m15396a("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            return null;
        }
        c18939tM91936U.m92010t0(this.f100416i.getContext().getPackageName());
        c18939tM91936U.m91948D0(this.f100416i, i10);
        if (this.f100418k == i10) {
            c18939tM91936U.m91974a0(true);
            c18939tM91936U.m91973a(128);
        } else {
            c18939tM91936U.m91974a0(false);
            c18939tM91936U.m91973a(64);
        }
        boolean z10 = this.f100419l == i10;
        if (z10) {
            c18939tM91936U.m91973a(2);
        } else if (c18939tM91936U.m91959J()) {
            c18939tM91936U.m91973a(1);
        }
        c18939tM91936U.m92001o0(z10);
        this.f100416i.getLocationOnScreen(this.f100414g);
        c18939tM91936U.m91994l(this.f100411d);
        if (this.f100411d.equals(rect)) {
            c18939tM91936U.m91992k(this.f100411d);
            if (c18939tM91936U.f96149b != -1) {
                C18939t c18939tM91936U2 = C18939t.m91936U();
                for (int i11 = c18939tM91936U.f96149b; i11 != -1; i11 = c18939tM91936U2.f96149b) {
                    c18939tM91936U2.m92016w0(this.f100416i, -1);
                    c18939tM91936U2.m91978c0(f100408n);
                    mo60148N(i11, c18939tM91936U2);
                    c18939tM91936U2.m91992k(this.f100412e);
                    Rect rect2 = this.f100411d;
                    Rect rect3 = this.f100412e;
                    rect2.offset(rect3.left, rect3.top);
                }
                c18939tM91936U2.m91971Y();
            }
            this.f100411d.offset(this.f100414g[0] - this.f100416i.getScrollX(), this.f100414g[1] - this.f100416i.getScrollY());
        }
        if (this.f100416i.getLocalVisibleRect(this.f100413f)) {
            this.f100413f.offset(this.f100414g[0] - this.f100416i.getScrollX(), this.f100414g[1] - this.f100416i.getScrollY());
            if (this.f100411d.intersect(this.f100413f)) {
                c18939tM91936U.m91980d0(this.f100411d);
                if (m96064E(this.f100411d)) {
                    c18939tM91936U.m91956H0(true);
                }
            }
        }
        return c18939tM91936U;
    }

    /* JADX INFO: renamed from: u */
    public final C18939t m96084u() {
        C18939t c18939tM91937V = C18939t.m91937V(this.f100416i);
        C0762c1.m3993b0(this.f100416i, c18939tM91937V);
        ArrayList arrayList = new ArrayList();
        mo60145C(arrayList);
        if (c18939tM91937V.m91998n() > 0 && arrayList.size() > 0) {
            C3552j.m15396a("Views cannot have both real and virtual children");
            return null;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            c18939tM91937V.m91979d(this.f100416i, ((Integer) arrayList.get(i10)).intValue());
        }
        return c18939tM91937V;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m96085v(MotionEvent motionEvent) {
        if (this.f100415h.isEnabled() && this.f100415h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f100420m == Integer.MIN_VALUE) {
                    return false;
                }
                m96076V(Integer.MIN_VALUE);
                return true;
            }
            int iMo60144B = mo60144B(motionEvent.getX(), motionEvent.getY());
            m96076V(iMo60144B);
            if (iMo60144B != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX INFO: renamed from: w */
    public final boolean m96086w(KeyEvent keyEvent) {
        int i10 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                int iM96062F = m96062F(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i10 < repeatCount && m96065G(iM96062F, null)) {
                                    i10++;
                                    z10 = true;
                                }
                                return z10;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                m96079p();
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    m96079p();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return m96065G(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return m96065G(1, null);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public final int m96087x() {
        return this.f100418k;
    }

    /* JADX INFO: renamed from: y */
    public final C20375m<C18939t> m96088y() {
        ArrayList arrayList = new ArrayList();
        mo60145C(arrayList);
        C20375m<C18939t> c20375m = new C20375m<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            c20375m.m96054h(arrayList.get(i10).intValue(), m96083t(arrayList.get(i10).intValue()));
        }
        return c20375m;
    }

    /* JADX INFO: renamed from: z */
    public final void m96089z(int i10, Rect rect) {
        m96066H(i10).m91992k(rect);
    }
}
