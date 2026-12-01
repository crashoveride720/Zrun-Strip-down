package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$layout;
import androidx.appcompat.widget.C0624l0;
import p424k.AbstractC15119d;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.k */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC0542k extends AbstractC15119d implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, InterfaceC0540i, View.OnKeyListener {

    /* JADX INFO: renamed from: v */
    public static final int f2169v = R$layout.abc_popup_menu_item_layout;

    /* JADX INFO: renamed from: b */
    public final Context f2170b;

    /* JADX INFO: renamed from: c */
    public final C0536e f2171c;

    /* JADX INFO: renamed from: d */
    public final C0535d f2172d;

    /* JADX INFO: renamed from: e */
    public final boolean f2173e;

    /* JADX INFO: renamed from: f */
    public final int f2174f;

    /* JADX INFO: renamed from: g */
    public final int f2175g;

    /* JADX INFO: renamed from: h */
    public final int f2176h;

    /* JADX INFO: renamed from: i */
    public final C0624l0 f2177i;

    /* JADX INFO: renamed from: l */
    public PopupWindow.OnDismissListener f2180l;

    /* JADX INFO: renamed from: m */
    public View f2181m;

    /* JADX INFO: renamed from: n */
    public View f2182n;

    /* JADX INFO: renamed from: o */
    public InterfaceC0540i.a f2183o;

    /* JADX INFO: renamed from: p */
    public ViewTreeObserver f2184p;

    /* JADX INFO: renamed from: q */
    public boolean f2185q;

    /* JADX INFO: renamed from: r */
    public boolean f2186r;

    /* JADX INFO: renamed from: s */
    public int f2187s;

    /* JADX INFO: renamed from: u */
    public boolean f2189u;

    /* JADX INFO: renamed from: j */
    public final ViewTreeObserver.OnGlobalLayoutListener f2178j = new a();

    /* JADX INFO: renamed from: k */
    public final View.OnAttachStateChangeListener f2179k = new b();

    /* JADX INFO: renamed from: t */
    public int f2188t = 0;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.k$a */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC0542k.this.mo2113a() || ViewOnKeyListenerC0542k.this.f2177i.m2613B()) {
                return;
            }
            View view = ViewOnKeyListenerC0542k.this.f2182n;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC0542k.this.dismiss();
            } else {
                ViewOnKeyListenerC0542k.this.f2177i.mo2114c();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.k$b */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC0542k.this.f2184p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC0542k.this.f2184p = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC0542k viewOnKeyListenerC0542k = ViewOnKeyListenerC0542k.this;
                viewOnKeyListenerC0542k.f2184p.removeGlobalOnLayoutListener(viewOnKeyListenerC0542k.f2178j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public ViewOnKeyListenerC0542k(Context context, C0536e c0536e, View view, int i10, int i11, boolean z10) {
        this.f2170b = context;
        this.f2171c = c0536e;
        this.f2173e = z10;
        this.f2172d = new C0535d(c0536e, LayoutInflater.from(context), z10, f2169v);
        this.f2175g = i10;
        this.f2176h = i11;
        Resources resources = context.getResources();
        this.f2174f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.f2181m = view;
        this.f2177i = new C0624l0(context, null, i10, i11);
        c0536e.m2172c(this, context);
    }

    /* JADX INFO: renamed from: B */
    public final boolean m2246B() {
        View view;
        if (mo2113a()) {
            return true;
        }
        if (this.f2185q || (view = this.f2181m) == null) {
            return false;
        }
        this.f2182n = view;
        this.f2177i.m2622K(this);
        this.f2177i.m2623L(this);
        this.f2177i.m2621J(true);
        View view2 = this.f2182n;
        boolean z10 = this.f2184p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f2184p = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f2178j);
        }
        view2.addOnAttachStateChangeListener(this.f2179k);
        this.f2177i.m2615D(view2);
        this.f2177i.m2618G(this.f2188t);
        if (!this.f2186r) {
            this.f2187s = AbstractC15119d.m78194q(this.f2172d, null, this.f2170b, this.f2174f);
            this.f2186r = true;
        }
        this.f2177i.m2617F(this.f2187s);
        this.f2177i.m2620I(2);
        this.f2177i.m2619H(m78196o());
        this.f2177i.mo2114c();
        ListView listViewMo2120p = this.f2177i.mo2120p();
        listViewMo2120p.setOnKeyListener(this);
        if (this.f2189u && this.f2171c.m2201z() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f2170b).inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewMo2120p, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f2171c.m2201z());
            }
            frameLayout.setEnabled(false);
            listViewMo2120p.addHeaderView(frameLayout, null, false);
        }
        this.f2177i.mo2342n(this.f2172d);
        this.f2177i.mo2114c();
        return true;
    }

    @Override // p424k.InterfaceC15121f
    /* JADX INFO: renamed from: a */
    public boolean mo2113a() {
        return !this.f2185q && this.f2177i.mo2113a();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: b */
    public void mo2091b(C0536e c0536e, boolean z10) {
        if (c0536e != this.f2171c) {
            return;
        }
        dismiss();
        InterfaceC0540i.a aVar = this.f2183o;
        if (aVar != null) {
            aVar.mo1896b(c0536e, z10);
        }
    }

    @Override // p424k.InterfaceC15121f
    /* JADX INFO: renamed from: c */
    public void mo2114c() {
        if (m2246B()) {
            return;
        }
        C18248r0.m88772a("StandardMenuPopup cannot be used without an anchor");
    }

    @Override // p424k.InterfaceC15121f
    public void dismiss() {
        if (mo2113a()) {
            this.f2177i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: e */
    public void mo2094e(InterfaceC0540i.a aVar) {
        this.f2183o = aVar;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: f */
    public void mo2115f(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: g */
    public boolean mo2095g(SubMenuC0543l subMenuC0543l) {
        if (subMenuC0543l.hasVisibleItems()) {
            C0539h c0539h = new C0539h(this.f2170b, subMenuC0543l, this.f2182n, this.f2173e, this.f2175g, this.f2176h);
            c0539h.m2241j(this.f2183o);
            c0539h.m2238g(AbstractC15119d.m78195z(subMenuC0543l));
            c0539h.m2240i(this.f2180l);
            this.f2180l = null;
            this.f2171c.m2176e(false);
            int iM2631d = this.f2177i.m2631d();
            int iM2635m = this.f2177i.m2635m();
            if ((Gravity.getAbsoluteGravity(this.f2188t, this.f2181m.getLayoutDirection()) & 7) == 5) {
                iM2631d += this.f2181m.getWidth();
            }
            if (c0539h.m2245n(iM2631d, iM2635m)) {
                InterfaceC0540i.a aVar = this.f2183o;
                if (aVar == null) {
                    return true;
                }
                aVar.mo1897c(subMenuC0543l);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: h */
    public Parcelable mo2116h() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: i */
    public void mo2096i(boolean z10) {
        this.f2186r = false;
        C0535d c0535d = this.f2172d;
        if (c0535d != null) {
            c0535d.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: j */
    public boolean mo2117j() {
        return false;
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: m */
    public void mo2118m(C0536e c0536e) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f2185q = true;
        this.f2171c.close();
        ViewTreeObserver viewTreeObserver = this.f2184p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f2184p = this.f2182n.getViewTreeObserver();
            }
            this.f2184p.removeGlobalOnLayoutListener(this.f2178j);
            this.f2184p = null;
        }
        this.f2182n.removeOnAttachStateChangeListener(this.f2179k);
        PopupWindow.OnDismissListener onDismissListener = this.f2180l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p424k.InterfaceC15121f
    /* JADX INFO: renamed from: p */
    public ListView mo2120p() {
        return this.f2177i.mo2120p();
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: r */
    public void mo2121r(View view) {
        this.f2181m = view;
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: t */
    public void mo2122t(boolean z10) {
        this.f2172d.m2140d(z10);
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: u */
    public void mo2123u(int i10) {
        this.f2188t = i10;
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: v */
    public void mo2124v(int i10) {
        this.f2177i.m2632f(i10);
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: w */
    public void mo2125w(PopupWindow.OnDismissListener onDismissListener) {
        this.f2180l = onDismissListener;
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: x */
    public void mo2126x(boolean z10) {
        this.f2189u = z10;
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: y */
    public void mo2127y(int i10) {
        this.f2177i.m2634j(i10);
    }
}
