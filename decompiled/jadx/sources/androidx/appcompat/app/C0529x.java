package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.C0632p0;
import androidx.appcompat.widget.InterfaceC0609e0;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.C0762c1;
import androidx.core.view.C0792j1;
import androidx.core.view.C0800l1;
import androidx.core.view.InterfaceC0796k1;
import androidx.core.view.InterfaceC0804m1;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p400j.AbstractC14702b;
import p400j.C14701a;
import p400j.C14707g;
import p400j.C14708h;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.appcompat.app.x */
/* JADX INFO: loaded from: classes.dex */
public class C0529x extends AbstractC0506a implements ActionBarOverlayLayout.InterfaceC0549d {

    /* JADX INFO: renamed from: E */
    public static final Interpolator f1956E = new AccelerateInterpolator();

    /* JADX INFO: renamed from: F */
    public static final Interpolator f1957F = new DecelerateInterpolator();

    /* JADX INFO: renamed from: A */
    public boolean f1958A;

    /* JADX INFO: renamed from: a */
    public Context f1962a;

    /* JADX INFO: renamed from: b */
    public Context f1963b;

    /* JADX INFO: renamed from: c */
    public Activity f1964c;

    /* JADX INFO: renamed from: d */
    public ActionBarOverlayLayout f1965d;

    /* JADX INFO: renamed from: e */
    public ActionBarContainer f1966e;

    /* JADX INFO: renamed from: f */
    public InterfaceC0609e0 f1967f;

    /* JADX INFO: renamed from: g */
    public ActionBarContextView f1968g;

    /* JADX INFO: renamed from: h */
    public View f1969h;

    /* JADX INFO: renamed from: i */
    public C0632p0 f1970i;

    /* JADX INFO: renamed from: l */
    public boolean f1973l;

    /* JADX INFO: renamed from: m */
    public d f1974m;

    /* JADX INFO: renamed from: n */
    public AbstractC14702b f1975n;

    /* JADX INFO: renamed from: o */
    public AbstractC14702b.a f1976o;

    /* JADX INFO: renamed from: p */
    public boolean f1977p;

    /* JADX INFO: renamed from: r */
    public boolean f1979r;

    /* JADX INFO: renamed from: u */
    public boolean f1982u;

    /* JADX INFO: renamed from: v */
    public boolean f1983v;

    /* JADX INFO: renamed from: w */
    public boolean f1984w;

    /* JADX INFO: renamed from: y */
    public C14708h f1986y;

    /* JADX INFO: renamed from: z */
    public boolean f1987z;

    /* JADX INFO: renamed from: j */
    public ArrayList<Object> f1971j = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    public int f1972k = -1;

    /* JADX INFO: renamed from: q */
    public ArrayList<AbstractC0506a.b> f1978q = new ArrayList<>();

    /* JADX INFO: renamed from: s */
    public int f1980s = 0;

    /* JADX INFO: renamed from: t */
    public boolean f1981t = true;

    /* JADX INFO: renamed from: x */
    public boolean f1985x = true;

    /* JADX INFO: renamed from: B */
    public final InterfaceC0796k1 f1959B = new a();

    /* JADX INFO: renamed from: C */
    public final InterfaceC0796k1 f1960C = new b();

    /* JADX INFO: renamed from: D */
    public final InterfaceC0804m1 f1961D = new c();

    /* JADX INFO: renamed from: androidx.appcompat.app.x$a */
    public class a extends C0800l1 {
        public a() {
        }

        @Override // androidx.core.view.InterfaceC0796k1
        /* JADX INFO: renamed from: b */
        public void mo1893b(View view) {
            View view2;
            C0529x c0529x = C0529x.this;
            if (c0529x.f1981t && (view2 = c0529x.f1969h) != null) {
                view2.setTranslationY(LlmConfig.TEMPERATURE_MIN);
                C0529x.this.f1966e.setTranslationY(LlmConfig.TEMPERATURE_MIN);
            }
            C0529x.this.f1966e.setVisibility(8);
            C0529x.this.f1966e.setTransitioning(false);
            C0529x c0529x2 = C0529x.this;
            c0529x2.f1986y = null;
            c0529x2.m2035A();
            ActionBarOverlayLayout actionBarOverlayLayout = C0529x.this.f1965d;
            if (actionBarOverlayLayout != null) {
                C0762c1.m4013l0(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.x$b */
    public class b extends C0800l1 {
        public b() {
        }

        @Override // androidx.core.view.InterfaceC0796k1
        /* JADX INFO: renamed from: b */
        public void mo1893b(View view) {
            C0529x c0529x = C0529x.this;
            c0529x.f1986y = null;
            c0529x.f1966e.requestLayout();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.x$c */
    public class c implements InterfaceC0804m1 {
        public c() {
        }

        @Override // androidx.core.view.InterfaceC0804m1
        /* JADX INFO: renamed from: a */
        public void mo2056a(View view) {
            ((View) C0529x.this.f1966e.getParent()).invalidate();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.x$d */
    public class d extends AbstractC14702b implements C0536e.a {

        /* JADX INFO: renamed from: c */
        public final Context f1991c;

        /* JADX INFO: renamed from: d */
        public final C0536e f1992d;

        /* JADX INFO: renamed from: e */
        public AbstractC14702b.a f1993e;

        /* JADX INFO: renamed from: f */
        public WeakReference<View> f1994f;

        public d(Context context, AbstractC14702b.a aVar) {
            this.f1991c = context;
            this.f1993e = aVar;
            C0536e c0536eM2165X = new C0536e(context).m2165X(1);
            this.f1992d = c0536eM2165X;
            c0536eM2165X.mo2164W(this);
        }

        @Override // androidx.appcompat.view.menu.C0536e.a
        /* JADX INFO: renamed from: a */
        public boolean mo1835a(C0536e c0536e, MenuItem menuItem) {
            AbstractC14702b.a aVar = this.f1993e;
            if (aVar != null) {
                return aVar.mo1900c(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0536e.a
        /* JADX INFO: renamed from: b */
        public void mo1838b(C0536e c0536e) {
            if (this.f1993e == null) {
                return;
            }
            mo2063k();
            C0529x.this.f1968g.m2257l();
        }

        @Override // p400j.AbstractC14702b
        /* JADX INFO: renamed from: c */
        public void mo2057c() {
            C0529x c0529x = C0529x.this;
            if (c0529x.f1974m != this) {
                return;
            }
            if (C0529x.m2034z(c0529x.f1982u, c0529x.f1983v, false)) {
                this.f1993e.mo1899b(this);
            } else {
                C0529x c0529x2 = C0529x.this;
                c0529x2.f1975n = this;
                c0529x2.f1976o = this.f1993e;
            }
            this.f1993e = null;
            C0529x.this.m2055y(false);
            C0529x.this.f1968g.m2252g();
            C0529x c0529x3 = C0529x.this;
            c0529x3.f1965d.setHideOnContentScrollEnabled(c0529x3.f1958A);
            C0529x.this.f1974m = null;
        }

        @Override // p400j.AbstractC14702b
        /* JADX INFO: renamed from: d */
        public View mo2058d() {
            WeakReference<View> weakReference = this.f1994f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // p400j.AbstractC14702b
        /* JADX INFO: renamed from: e */
        public Menu mo2059e() {
            return this.f1992d;
        }

        @Override // p400j.AbstractC14702b
        /* JADX INFO: renamed from: f */
        public MenuInflater mo2060f() {
            return new C14707g(this.f1991c);
        }

        @Override // p400j.AbstractC14702b
        /* JADX INFO: renamed from: g */
        public CharSequence mo2061g() {
            return C0529x.this.f1968g.getSubtitle();
        }

        @Override // p400j.AbstractC14702b
        /* JADX INFO: renamed from: i */
        public CharSequence mo2062i() {
            return C0529x.this.f1968g.getTitle();
        }

        @Override // p400j.AbstractC14702b
        /* JADX INFO: renamed from: k */
        public void mo2063k() {
            if (C0529x.this.f1974m != this) {
                return;
            }
            this.f1992d.m2185i0();
            try {
                this.f1993e.mo1901d(this, this.f1992d);
            } finally {
                this.f1992d.m2183h0();
            }
        }

        @Override // p400j.AbstractC14702b
        /* JADX INFO: renamed from: l */
        public boolean mo2064l() {
            return C0529x.this.f1968g.m2255j();
        }

        @Override // p400j.AbstractC14702b
        /* JADX INFO: renamed from: m */
        public void mo2065m(View view) {
            C0529x.this.f1968g.setCustomView(view);
            this.f1994f = new WeakReference<>(view);
        }

        @Override // p400j.AbstractC14702b
        /* JADX INFO: renamed from: n */
        public void mo2066n(int i10) {
            mo2067o(C0529x.this.f1962a.getResources().getString(i10));
        }

        @Override // p400j.AbstractC14702b
        /* JADX INFO: renamed from: o */
        public void mo2067o(CharSequence charSequence) {
            C0529x.this.f1968g.setSubtitle(charSequence);
        }

        @Override // p400j.AbstractC14702b
        /* JADX INFO: renamed from: q */
        public void mo2068q(int i10) {
            mo2069r(C0529x.this.f1962a.getResources().getString(i10));
        }

        @Override // p400j.AbstractC14702b
        /* JADX INFO: renamed from: r */
        public void mo2069r(CharSequence charSequence) {
            C0529x.this.f1968g.setTitle(charSequence);
        }

        @Override // p400j.AbstractC14702b
        /* JADX INFO: renamed from: s */
        public void mo2070s(boolean z10) {
            super.mo2070s(z10);
            C0529x.this.f1968g.setTitleOptional(z10);
        }

        /* JADX INFO: renamed from: t */
        public boolean m2071t() {
            this.f1992d.m2185i0();
            try {
                return this.f1993e.mo1898a(this, this.f1992d);
            } finally {
                this.f1992d.m2183h0();
            }
        }
    }

    public C0529x(Activity activity, boolean z10) {
        this.f1964c = activity;
        View decorView = activity.getWindow().getDecorView();
        m2041G(decorView);
        if (z10) {
            return;
        }
        this.f1969h = decorView.findViewById(R.id.content);
    }

    /* JADX INFO: renamed from: z */
    public static boolean m2034z(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return (z10 || z11) ? false : true;
    }

    /* JADX INFO: renamed from: A */
    public void m2035A() {
        AbstractC14702b.a aVar = this.f1976o;
        if (aVar != null) {
            aVar.mo1899b(this.f1975n);
            this.f1975n = null;
            this.f1976o = null;
        }
    }

    /* JADX INFO: renamed from: B */
    public void m2036B(boolean z10) {
        View view;
        C14708h c14708h = this.f1986y;
        if (c14708h != null) {
            c14708h.m76382a();
        }
        if (this.f1980s != 0 || (!this.f1987z && !z10)) {
            this.f1959B.mo1893b(null);
            return;
        }
        this.f1966e.setAlpha(1.0f);
        this.f1966e.setTransitioning(true);
        C14708h c14708h2 = new C14708h();
        float f10 = -this.f1966e.getHeight();
        if (z10) {
            int[] iArr = {0, 0};
            this.f1966e.getLocationInWindow(iArr);
            f10 -= iArr[1];
        }
        C0792j1 c0792j1M4210l = C0762c1.m3998e(this.f1966e).m4210l(f10);
        c0792j1M4210l.m4208j(this.f1961D);
        c14708h2.m76384c(c0792j1M4210l);
        if (this.f1981t && (view = this.f1969h) != null) {
            c14708h2.m76384c(C0762c1.m3998e(view).m4210l(f10));
        }
        c14708h2.m76387f(f1956E);
        c14708h2.m76386e(250L);
        c14708h2.m76388g(this.f1959B);
        this.f1986y = c14708h2;
        c14708h2.m76389h();
    }

    /* JADX INFO: renamed from: C */
    public void m2037C(boolean z10) {
        View view;
        View view2;
        C14708h c14708h = this.f1986y;
        if (c14708h != null) {
            c14708h.m76382a();
        }
        this.f1966e.setVisibility(0);
        if (this.f1980s == 0 && (this.f1987z || z10)) {
            this.f1966e.setTranslationY(LlmConfig.TEMPERATURE_MIN);
            float f10 = -this.f1966e.getHeight();
            if (z10) {
                int[] iArr = {0, 0};
                this.f1966e.getLocationInWindow(iArr);
                f10 -= iArr[1];
            }
            this.f1966e.setTranslationY(f10);
            C14708h c14708h2 = new C14708h();
            C0792j1 c0792j1M4210l = C0762c1.m3998e(this.f1966e).m4210l(LlmConfig.TEMPERATURE_MIN);
            c0792j1M4210l.m4208j(this.f1961D);
            c14708h2.m76384c(c0792j1M4210l);
            if (this.f1981t && (view2 = this.f1969h) != null) {
                view2.setTranslationY(f10);
                c14708h2.m76384c(C0762c1.m3998e(this.f1969h).m4210l(LlmConfig.TEMPERATURE_MIN));
            }
            c14708h2.m76387f(f1957F);
            c14708h2.m76386e(250L);
            c14708h2.m76388g(this.f1960C);
            this.f1986y = c14708h2;
            c14708h2.m76389h();
        } else {
            this.f1966e.setAlpha(1.0f);
            this.f1966e.setTranslationY(LlmConfig.TEMPERATURE_MIN);
            if (this.f1981t && (view = this.f1969h) != null) {
                view.setTranslationY(LlmConfig.TEMPERATURE_MIN);
            }
            this.f1960C.mo1893b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1965d;
        if (actionBarOverlayLayout != null) {
            C0762c1.m4013l0(actionBarOverlayLayout);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D */
    public final InterfaceC0609e0 m2038D(View view) {
        if (view instanceof InterfaceC0609e0) {
            return (InterfaceC0609e0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of ".concat(view != 0 ? view.getClass().getSimpleName() : "null"));
    }

    /* JADX INFO: renamed from: E */
    public int m2039E() {
        return this.f1967f.mo2497k();
    }

    /* JADX INFO: renamed from: F */
    public final void m2040F() {
        if (this.f1984w) {
            this.f1984w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f1965d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m2049O(false);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m2041G(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R$id.decor_content_parent);
        this.f1965d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f1967f = m2038D(view.findViewById(R$id.action_bar));
        this.f1968g = (ActionBarContextView) view.findViewById(R$id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R$id.action_bar_container);
        this.f1966e = actionBarContainer;
        InterfaceC0609e0 interfaceC0609e0 = this.f1967f;
        if (interfaceC0609e0 == null || this.f1968g == null || actionBarContainer == null) {
            C18248r0.m88772a(getClass().getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        this.f1962a = interfaceC0609e0.getContext();
        boolean z10 = (this.f1967f.mo2508v() & 4) != 0;
        if (z10) {
            this.f1973l = true;
        }
        C14701a c14701aM76351b = C14701a.m76351b(this.f1962a);
        m2046L(c14701aM76351b.m76352a() || z10);
        m2044J(c14701aM76351b.m76357g());
        TypedArray typedArrayObtainStyledAttributes = this.f1962a.obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.ActionBar_hideOnContentScroll, false)) {
            m2045K(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            m2043I(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: H */
    public void m2042H(int i10, int i11) {
        int iMo2508v = this.f1967f.mo2508v();
        if ((i11 & 4) != 0) {
            this.f1973l = true;
        }
        this.f1967f.mo2495i((i10 & i11) | ((~i11) & iMo2508v));
    }

    /* JADX INFO: renamed from: I */
    public void m2043I(float f10) {
        C0762c1.m4035w0(this.f1966e, f10);
    }

    /* JADX INFO: renamed from: J */
    public final void m2044J(boolean z10) {
        this.f1979r = z10;
        if (z10) {
            this.f1966e.setTabContainer(null);
            this.f1967f.mo2504r(this.f1970i);
        } else {
            this.f1967f.mo2504r(null);
            this.f1966e.setTabContainer(this.f1970i);
        }
        boolean z11 = m2039E() == 2;
        C0632p0 c0632p0 = this.f1970i;
        if (c0632p0 != null) {
            if (z11) {
                c0632p0.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f1965d;
                if (actionBarOverlayLayout != null) {
                    C0762c1.m4013l0(actionBarOverlayLayout);
                }
            } else {
                c0632p0.setVisibility(8);
            }
        }
        this.f1967f.mo2502p(!this.f1979r && z11);
        this.f1965d.setHasNonEmbeddedTabs(!this.f1979r && z11);
    }

    /* JADX INFO: renamed from: K */
    public void m2045K(boolean z10) {
        if (z10 && !this.f1965d.m2275r()) {
            C18248r0.m88772a("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        } else {
            this.f1958A = z10;
            this.f1965d.setHideOnContentScrollEnabled(z10);
        }
    }

    /* JADX INFO: renamed from: L */
    public void m2046L(boolean z10) {
        this.f1967f.mo2500n(z10);
    }

    /* JADX INFO: renamed from: M */
    public final boolean m2047M() {
        return this.f1966e.isLaidOut();
    }

    /* JADX INFO: renamed from: N */
    public final void m2048N() {
        if (this.f1984w) {
            return;
        }
        this.f1984w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1965d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        m2049O(false);
    }

    /* JADX INFO: renamed from: O */
    public final void m2049O(boolean z10) {
        boolean zM2034z = m2034z(this.f1982u, this.f1983v, this.f1984w);
        boolean z11 = this.f1985x;
        if (zM2034z) {
            if (z11) {
                return;
            }
            this.f1985x = true;
            m2037C(z10);
            return;
        }
        if (z11) {
            this.f1985x = false;
            m2036B(z10);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0549d
    /* JADX INFO: renamed from: a */
    public void mo2050a() {
        if (this.f1983v) {
            this.f1983v = false;
            m2049O(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0549d
    /* JADX INFO: renamed from: b */
    public void mo2051b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0549d
    /* JADX INFO: renamed from: c */
    public void mo2052c(boolean z10) {
        this.f1981t = z10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0549d
    /* JADX INFO: renamed from: d */
    public void mo2053d() {
        if (this.f1983v) {
            return;
        }
        this.f1983v = true;
        m2049O(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0549d
    /* JADX INFO: renamed from: e */
    public void mo2054e() {
        C14708h c14708h = this.f1986y;
        if (c14708h != null) {
            c14708h.m76382a();
            this.f1986y = null;
        }
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: g */
    public boolean mo1924g() {
        InterfaceC0609e0 interfaceC0609e0 = this.f1967f;
        if (interfaceC0609e0 == null || !interfaceC0609e0.mo2494h()) {
            return false;
        }
        this.f1967f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: h */
    public void mo1925h(boolean z10) {
        if (z10 == this.f1977p) {
            return;
        }
        this.f1977p = z10;
        int size = this.f1978q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f1978q.get(i10).onMenuVisibilityChanged(z10);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: i */
    public int mo1926i() {
        return this.f1967f.mo2508v();
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: j */
    public Context mo1927j() {
        if (this.f1963b == null) {
            TypedValue typedValue = new TypedValue();
            this.f1962a.getTheme().resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f1963b = new ContextThemeWrapper(this.f1962a, i10);
            } else {
                this.f1963b = this.f1962a;
            }
        }
        return this.f1963b;
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: l */
    public void mo1929l(Configuration configuration) {
        m2044J(C14701a.m76351b(this.f1962a).m76357g());
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: n */
    public boolean mo1931n(int i10, KeyEvent keyEvent) {
        Menu menuMo2059e;
        d dVar = this.f1974m;
        if (dVar == null || (menuMo2059e = dVar.mo2059e()) == null) {
            return false;
        }
        menuMo2059e.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuMo2059e.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0549d
    public void onWindowVisibilityChanged(int i10) {
        this.f1980s = i10;
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: q */
    public void mo1934q(boolean z10) {
        if (this.f1973l) {
            return;
        }
        mo1935r(z10);
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: r */
    public void mo1935r(boolean z10) {
        m2042H(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: s */
    public void mo1936s(boolean z10) {
        m2042H(z10 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: t */
    public void mo1937t(boolean z10) {
        m2042H(z10 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: u */
    public void mo1938u(boolean z10) {
        C14708h c14708h;
        this.f1987z = z10;
        if (z10 || (c14708h = this.f1986y) == null) {
            return;
        }
        c14708h.m76382a();
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: v */
    public void mo1939v(CharSequence charSequence) {
        this.f1967f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: w */
    public void mo1940w(CharSequence charSequence) {
        this.f1967f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: x */
    public AbstractC14702b mo1941x(AbstractC14702b.a aVar) {
        d dVar = this.f1974m;
        if (dVar != null) {
            dVar.mo2057c();
        }
        this.f1965d.setHideOnContentScrollEnabled(false);
        this.f1968g.m2256k();
        d dVar2 = new d(this.f1968g.getContext(), aVar);
        if (!dVar2.m2071t()) {
            return null;
        }
        this.f1974m = dVar2;
        dVar2.mo2063k();
        this.f1968g.m2253h(dVar2);
        m2055y(true);
        return dVar2;
    }

    /* JADX INFO: renamed from: y */
    public void m2055y(boolean z10) {
        C0792j1 c0792j1Mo2498l;
        C0792j1 c0792j1Mo2251f;
        if (z10) {
            m2048N();
        } else {
            m2040F();
        }
        if (!m2047M()) {
            InterfaceC0609e0 interfaceC0609e0 = this.f1967f;
            if (z10) {
                interfaceC0609e0.mo2507u(4);
                this.f1968g.setVisibility(0);
                return;
            } else {
                interfaceC0609e0.mo2507u(0);
                this.f1968g.setVisibility(8);
                return;
            }
        }
        InterfaceC0609e0 interfaceC0609e1 = this.f1967f;
        if (z10) {
            c0792j1Mo2251f = interfaceC0609e1.mo2498l(4, 100L);
            c0792j1Mo2498l = this.f1968g.mo2251f(0, 200L);
        } else {
            c0792j1Mo2498l = interfaceC0609e1.mo2498l(0, 200L);
            c0792j1Mo2251f = this.f1968g.mo2251f(8, 100L);
        }
        C14708h c14708h = new C14708h();
        c14708h.m76385d(c0792j1Mo2251f, c0792j1Mo2498l);
        c14708h.m76389h();
    }

    public C0529x(Dialog dialog) {
        m2041G(dialog.getWindow().getDecorView());
    }
}
