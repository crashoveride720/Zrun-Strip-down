package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$layout;
import androidx.appcompat.widget.C0624l0;
import androidx.appcompat.widget.InterfaceC0622k0;
import androidx.core.view.C0830t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p424k.AbstractC15119d;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.b */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC0533b extends AbstractC15119d implements InterfaceC0540i, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: B */
    public static final int f2038B = R$layout.abc_cascading_menu_item_layout;

    /* JADX INFO: renamed from: A */
    public boolean f2039A;

    /* JADX INFO: renamed from: b */
    public final Context f2040b;

    /* JADX INFO: renamed from: c */
    public final int f2041c;

    /* JADX INFO: renamed from: d */
    public final int f2042d;

    /* JADX INFO: renamed from: e */
    public final int f2043e;

    /* JADX INFO: renamed from: f */
    public final boolean f2044f;

    /* JADX INFO: renamed from: g */
    public final Handler f2045g;

    /* JADX INFO: renamed from: o */
    public View f2053o;

    /* JADX INFO: renamed from: p */
    public View f2054p;

    /* JADX INFO: renamed from: r */
    public boolean f2056r;

    /* JADX INFO: renamed from: s */
    public boolean f2057s;

    /* JADX INFO: renamed from: t */
    public int f2058t;

    /* JADX INFO: renamed from: u */
    public int f2059u;

    /* JADX INFO: renamed from: w */
    public boolean f2061w;

    /* JADX INFO: renamed from: x */
    public InterfaceC0540i.a f2062x;

    /* JADX INFO: renamed from: y */
    public ViewTreeObserver f2063y;

    /* JADX INFO: renamed from: z */
    public PopupWindow.OnDismissListener f2064z;

    /* JADX INFO: renamed from: h */
    public final List<C0536e> f2046h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public final List<d> f2047i = new ArrayList();

    /* JADX INFO: renamed from: j */
    public final ViewTreeObserver.OnGlobalLayoutListener f2048j = new a();

    /* JADX INFO: renamed from: k */
    public final View.OnAttachStateChangeListener f2049k = new b();

    /* JADX INFO: renamed from: l */
    public final InterfaceC0622k0 f2050l = new c();

    /* JADX INFO: renamed from: m */
    public int f2051m = 0;

    /* JADX INFO: renamed from: n */
    public int f2052n = 0;

    /* JADX INFO: renamed from: v */
    public boolean f2060v = false;

    /* JADX INFO: renamed from: q */
    public int f2055q = m2110F();

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$a */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC0533b.this.mo2113a() || ViewOnKeyListenerC0533b.this.f2047i.size() <= 0 || ViewOnKeyListenerC0533b.this.f2047i.get(0).f2072a.m2613B()) {
                return;
            }
            View view = ViewOnKeyListenerC0533b.this.f2054p;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC0533b.this.dismiss();
                return;
            }
            Iterator<d> it = ViewOnKeyListenerC0533b.this.f2047i.iterator();
            while (it.hasNext()) {
                it.next().f2072a.mo2114c();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC0533b.this.f2063y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC0533b.this.f2063y = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC0533b viewOnKeyListenerC0533b = ViewOnKeyListenerC0533b.this;
                viewOnKeyListenerC0533b.f2063y.removeGlobalOnLayoutListener(viewOnKeyListenerC0533b.f2048j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$c */
    public class c implements InterfaceC0622k0 {

        /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$c$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ d f2068a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ MenuItem f2069b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C0536e f2070c;

            public a(d dVar, MenuItem menuItem, C0536e c0536e) {
                this.f2068a = dVar;
                this.f2069b = menuItem;
                this.f2070c = c0536e;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f2068a;
                if (dVar != null) {
                    ViewOnKeyListenerC0533b.this.f2039A = true;
                    dVar.f2073b.m2176e(false);
                    ViewOnKeyListenerC0533b.this.f2039A = false;
                }
                if (this.f2069b.isEnabled() && this.f2069b.hasSubMenu()) {
                    this.f2070c.m2156O(this.f2069b, 4);
                }
            }
        }

        public c() {
        }

        @Override // androidx.appcompat.widget.InterfaceC0622k0
        /* JADX INFO: renamed from: e */
        public void mo2128e(C0536e c0536e, MenuItem menuItem) {
            ViewOnKeyListenerC0533b.this.f2045g.removeCallbacksAndMessages(null);
            int size = ViewOnKeyListenerC0533b.this.f2047i.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (c0536e == ViewOnKeyListenerC0533b.this.f2047i.get(i10).f2073b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            ViewOnKeyListenerC0533b.this.f2045g.postAtTime(new a(i11 < ViewOnKeyListenerC0533b.this.f2047i.size() ? ViewOnKeyListenerC0533b.this.f2047i.get(i11) : null, menuItem, c0536e), c0536e, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.InterfaceC0622k0
        /* JADX INFO: renamed from: o */
        public void mo2129o(C0536e c0536e, MenuItem menuItem) {
            ViewOnKeyListenerC0533b.this.f2045g.removeCallbacksAndMessages(c0536e);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final C0624l0 f2072a;

        /* JADX INFO: renamed from: b */
        public final C0536e f2073b;

        /* JADX INFO: renamed from: c */
        public final int f2074c;

        public d(C0624l0 c0624l0, C0536e c0536e, int i10) {
            this.f2072a = c0624l0;
            this.f2073b = c0536e;
            this.f2074c = i10;
        }

        /* JADX INFO: renamed from: a */
        public ListView m2130a() {
            return this.f2072a.mo2120p();
        }
    }

    public ViewOnKeyListenerC0533b(Context context, View view, int i10, int i11, boolean z10) {
        this.f2040b = context;
        this.f2053o = view;
        this.f2042d = i10;
        this.f2043e = i11;
        this.f2044f = z10;
        Resources resources = context.getResources();
        this.f2041c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.f2045g = new Handler();
    }

    /* JADX INFO: renamed from: B */
    public final C0624l0 m2106B() {
        C0624l0 c0624l0 = new C0624l0(this.f2040b, null, this.f2042d, this.f2043e);
        c0624l0.m2661U(this.f2050l);
        c0624l0.m2623L(this);
        c0624l0.m2622K(this);
        c0624l0.m2615D(this.f2053o);
        c0624l0.m2618G(this.f2052n);
        c0624l0.m2621J(true);
        c0624l0.m2620I(2);
        return c0624l0;
    }

    /* JADX INFO: renamed from: C */
    public final int m2107C(C0536e c0536e) {
        int size = this.f2047i.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (c0536e == this.f2047i.get(i10).f2073b) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: D */
    public final MenuItem m2108D(C0536e c0536e, C0536e c0536e2) {
        int size = c0536e.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = c0536e.getItem(i10);
            if (item.hasSubMenu() && c0536e2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public final View m2109E(d dVar, C0536e c0536e) {
        C0535d c0535d;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemM2108D = m2108D(dVar.f2073b, c0536e);
        if (menuItemM2108D == null) {
            return null;
        }
        ListView listViewM2130a = dVar.m2130a();
        ListAdapter adapter = listViewM2130a.getAdapter();
        int i10 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            c0535d = (C0535d) headerViewListAdapter.getWrappedAdapter();
        } else {
            c0535d = (C0535d) adapter;
            headersCount = 0;
        }
        int count = c0535d.getCount();
        while (true) {
            if (i10 >= count) {
                i10 = -1;
                break;
            }
            if (menuItemM2108D == c0535d.getItem(i10)) {
                break;
            }
            i10++;
        }
        if (i10 != -1 && (firstVisiblePosition = (i10 + headersCount) - listViewM2130a.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewM2130a.getChildCount()) {
            return listViewM2130a.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    public final int m2110F() {
        return this.f2053o.getLayoutDirection() == 1 ? 0 : 1;
    }

    /* JADX INFO: renamed from: G */
    public final int m2111G(int i10) {
        List<d> list = this.f2047i;
        ListView listViewM2130a = list.get(list.size() - 1).m2130a();
        int[] iArr = new int[2];
        listViewM2130a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f2054p.getWindowVisibleDisplayFrame(rect);
        if (this.f2055q == 1) {
            return (iArr[0] + listViewM2130a.getWidth()) + i10 > rect.right ? 0 : 1;
        }
        return iArr[0] - i10 < 0 ? 1 : 0;
    }

    /* JADX INFO: renamed from: H */
    public final void m2112H(C0536e c0536e) {
        d dVar;
        View viewM2109E;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f2040b);
        C0535d c0535d = new C0535d(c0536e, layoutInflaterFrom, this.f2044f, f2038B);
        if (!mo2113a() && this.f2060v) {
            c0535d.m2140d(true);
        } else if (mo2113a()) {
            c0535d.m2140d(AbstractC15119d.m78195z(c0536e));
        }
        int iM78194q = AbstractC15119d.m78194q(c0535d, null, this.f2040b, this.f2041c);
        C0624l0 c0624l0M2106B = m2106B();
        c0624l0M2106B.mo2342n(c0535d);
        c0624l0M2106B.m2617F(iM78194q);
        c0624l0M2106B.m2618G(this.f2052n);
        if (this.f2047i.size() > 0) {
            List<d> list = this.f2047i;
            dVar = list.get(list.size() - 1);
            viewM2109E = m2109E(dVar, c0536e);
        } else {
            dVar = null;
            viewM2109E = null;
        }
        if (viewM2109E != null) {
            c0624l0M2106B.m2662V(false);
            c0624l0M2106B.m2659S(null);
            int iM2111G = m2111G(iM78194q);
            boolean z10 = iM2111G == 1;
            this.f2055q = iM2111G;
            c0624l0M2106B.m2615D(viewM2109E);
            if ((this.f2052n & 5) != 5) {
                iM78194q = z10 ? viewM2109E.getWidth() : 0 - iM78194q;
            } else if (!z10) {
                iM78194q = 0 - viewM2109E.getWidth();
            }
            c0624l0M2106B.m2632f(iM78194q);
            c0624l0M2106B.m2625N(true);
            c0624l0M2106B.m2634j(0);
        } else {
            if (this.f2056r) {
                c0624l0M2106B.m2632f(this.f2058t);
            }
            if (this.f2057s) {
                c0624l0M2106B.m2634j(this.f2059u);
            }
            c0624l0M2106B.m2619H(m78196o());
        }
        this.f2047i.add(new d(c0624l0M2106B, c0536e, this.f2055q));
        c0624l0M2106B.mo2114c();
        ListView listViewMo2120p = c0624l0M2106B.mo2120p();
        listViewMo2120p.setOnKeyListener(this);
        if (dVar == null && this.f2061w && c0536e.m2201z() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewMo2120p, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(c0536e.m2201z());
            listViewMo2120p.addHeaderView(frameLayout, null, false);
            c0624l0M2106B.mo2114c();
        }
    }

    @Override // p424k.InterfaceC15121f
    /* JADX INFO: renamed from: a */
    public boolean mo2113a() {
        return this.f2047i.size() > 0 && this.f2047i.get(0).f2072a.mo2113a();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: b */
    public void mo2091b(C0536e c0536e, boolean z10) {
        int iM2107C = m2107C(c0536e);
        if (iM2107C < 0) {
            return;
        }
        int i10 = iM2107C + 1;
        if (i10 < this.f2047i.size()) {
            this.f2047i.get(i10).f2073b.m2176e(false);
        }
        d dVarRemove = this.f2047i.remove(iM2107C);
        dVarRemove.f2073b.m2159R(this);
        if (this.f2039A) {
            dVarRemove.f2072a.m2660T(null);
            dVarRemove.f2072a.m2616E(0);
        }
        dVarRemove.f2072a.dismiss();
        int size = this.f2047i.size();
        if (size > 0) {
            this.f2055q = this.f2047i.get(size - 1).f2074c;
        } else {
            this.f2055q = m2110F();
        }
        if (size != 0) {
            if (z10) {
                this.f2047i.get(0).f2073b.m2176e(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC0540i.a aVar = this.f2062x;
        if (aVar != null) {
            aVar.mo1896b(c0536e, true);
        }
        ViewTreeObserver viewTreeObserver = this.f2063y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f2063y.removeGlobalOnLayoutListener(this.f2048j);
            }
            this.f2063y = null;
        }
        this.f2054p.removeOnAttachStateChangeListener(this.f2049k);
        this.f2064z.onDismiss();
    }

    @Override // p424k.InterfaceC15121f
    /* JADX INFO: renamed from: c */
    public void mo2114c() {
        if (mo2113a()) {
            return;
        }
        Iterator<C0536e> it = this.f2046h.iterator();
        while (it.hasNext()) {
            m2112H(it.next());
        }
        this.f2046h.clear();
        View view = this.f2053o;
        this.f2054p = view;
        if (view != null) {
            boolean z10 = this.f2063y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f2063y = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f2048j);
            }
            this.f2054p.addOnAttachStateChangeListener(this.f2049k);
        }
    }

    @Override // p424k.InterfaceC15121f
    public void dismiss() {
        int size = this.f2047i.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f2047i.toArray(new d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                d dVar = dVarArr[i10];
                if (dVar.f2072a.mo2113a()) {
                    dVar.f2072a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: e */
    public void mo2094e(InterfaceC0540i.a aVar) {
        this.f2062x = aVar;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: f */
    public void mo2115f(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: g */
    public boolean mo2095g(SubMenuC0543l subMenuC0543l) {
        for (d dVar : this.f2047i) {
            if (subMenuC0543l == dVar.f2073b) {
                dVar.m2130a().requestFocus();
                return true;
            }
        }
        if (!subMenuC0543l.hasVisibleItems()) {
            return false;
        }
        mo2118m(subMenuC0543l);
        InterfaceC0540i.a aVar = this.f2062x;
        if (aVar != null) {
            aVar.mo1897c(subMenuC0543l);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: h */
    public Parcelable mo2116h() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: i */
    public void mo2096i(boolean z10) {
        Iterator<d> it = this.f2047i.iterator();
        while (it.hasNext()) {
            AbstractC15119d.m78193A(it.next().m2130a().getAdapter()).notifyDataSetChanged();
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
        c0536e.m2172c(this, this.f2040b);
        if (mo2113a()) {
            m2112H(c0536e);
        } else {
            this.f2046h.add(c0536e);
        }
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: n */
    public boolean mo2119n() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f2047i.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f2047i.get(i10);
            if (!dVar.f2072a.mo2113a()) {
                break;
            } else {
                i10++;
            }
        }
        if (dVar != null) {
            dVar.f2073b.m2176e(false);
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
        if (this.f2047i.isEmpty()) {
            return null;
        }
        List<d> list = this.f2047i;
        return list.get(list.size() - 1).m2130a();
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: r */
    public void mo2121r(View view) {
        if (this.f2053o != view) {
            this.f2053o = view;
            this.f2052n = C0830t.m4300b(this.f2051m, view.getLayoutDirection());
        }
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: t */
    public void mo2122t(boolean z10) {
        this.f2060v = z10;
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: u */
    public void mo2123u(int i10) {
        if (this.f2051m != i10) {
            this.f2051m = i10;
            this.f2052n = C0830t.m4300b(i10, this.f2053o.getLayoutDirection());
        }
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: v */
    public void mo2124v(int i10) {
        this.f2056r = true;
        this.f2058t = i10;
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: w */
    public void mo2125w(PopupWindow.OnDismissListener onDismissListener) {
        this.f2064z = onDismissListener;
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: x */
    public void mo2126x(boolean z10) {
        this.f2061w = z10;
    }

    @Override // p424k.AbstractC15119d
    /* JADX INFO: renamed from: y */
    public void mo2127y(int i10) {
        this.f2057s = true;
        this.f2059u = i10;
    }
}
