package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$drawable;
import androidx.appcompat.R$id;
import androidx.appcompat.R$string;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.InterfaceC0540i;
import androidx.core.view.C0762c1;
import androidx.core.view.C0792j1;
import androidx.core.view.C0800l1;
import com.zijun.voicelib.llm.LlmConfig;
import p355h.C14083a;
import p424k.C15116a;

/* JADX INFO: renamed from: androidx.appcompat.widget.a1 */
/* JADX INFO: loaded from: classes.dex */
public class C0598a1 implements InterfaceC0609e0 {

    /* JADX INFO: renamed from: a */
    public Toolbar f2490a;

    /* JADX INFO: renamed from: b */
    public int f2491b;

    /* JADX INFO: renamed from: c */
    public View f2492c;

    /* JADX INFO: renamed from: d */
    public View f2493d;

    /* JADX INFO: renamed from: e */
    public Drawable f2494e;

    /* JADX INFO: renamed from: f */
    public Drawable f2495f;

    /* JADX INFO: renamed from: g */
    public Drawable f2496g;

    /* JADX INFO: renamed from: h */
    public boolean f2497h;

    /* JADX INFO: renamed from: i */
    public CharSequence f2498i;

    /* JADX INFO: renamed from: j */
    public CharSequence f2499j;

    /* JADX INFO: renamed from: k */
    public CharSequence f2500k;

    /* JADX INFO: renamed from: l */
    public Window.Callback f2501l;

    /* JADX INFO: renamed from: m */
    public boolean f2502m;

    /* JADX INFO: renamed from: n */
    public ActionMenuPresenter f2503n;

    /* JADX INFO: renamed from: o */
    public int f2504o;

    /* JADX INFO: renamed from: p */
    public int f2505p;

    /* JADX INFO: renamed from: q */
    public Drawable f2506q;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a1$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final C15116a f2507a;

        public a() {
            this.f2507a = new C15116a(C0598a1.this.f2490a.getContext(), 0, R.id.home, 0, 0, C0598a1.this.f2498i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0598a1 c0598a1 = C0598a1.this;
            Window.Callback callback = c0598a1.f2501l;
            if (callback == null || !c0598a1.f2502m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f2507a);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.a1$b */
    public class b extends C0800l1 {

        /* JADX INFO: renamed from: a */
        public boolean f2509a = false;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f2510b;

        public b(int i10) {
            this.f2510b = i10;
        }

        @Override // androidx.core.view.C0800l1, androidx.core.view.InterfaceC0796k1
        /* JADX INFO: renamed from: a */
        public void mo2475a(View view) {
            this.f2509a = true;
        }

        @Override // androidx.core.view.InterfaceC0796k1
        /* JADX INFO: renamed from: b */
        public void mo1893b(View view) {
            if (this.f2509a) {
                return;
            }
            C0598a1.this.f2490a.setVisibility(this.f2510b);
        }

        @Override // androidx.core.view.C0800l1, androidx.core.view.InterfaceC0796k1
        /* JADX INFO: renamed from: c */
        public void mo1894c(View view) {
            C0598a1.this.f2490a.setVisibility(0);
        }
    }

    public C0598a1(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f2504o = 0;
        this.f2505p = 0;
        this.f2490a = toolbar;
        this.f2498i = toolbar.getTitle();
        this.f2499j = toolbar.getSubtitle();
        this.f2497h = this.f2498i != null;
        this.f2496g = toolbar.getNavigationIcon();
        C0646w0 c0646w0M2775v = C0646w0.m2775v(toolbar.getContext(), null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        this.f2506q = c0646w0M2775v.m2782g(R$styleable.ActionBar_homeAsUpIndicator);
        if (z10) {
            CharSequence charSequenceM2791p = c0646w0M2775v.m2791p(R$styleable.ActionBar_title);
            if (!TextUtils.isEmpty(charSequenceM2791p)) {
                setTitle(charSequenceM2791p);
            }
            CharSequence charSequenceM2791p2 = c0646w0M2775v.m2791p(R$styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(charSequenceM2791p2)) {
                m2482E(charSequenceM2791p2);
            }
            Drawable drawableM2782g = c0646w0M2775v.m2782g(R$styleable.ActionBar_logo);
            if (drawableM2782g != null) {
                m2478A(drawableM2782g);
            }
            Drawable drawableM2782g2 = c0646w0M2775v.m2782g(R$styleable.ActionBar_icon);
            if (drawableM2782g2 != null) {
                setIcon(drawableM2782g2);
            }
            if (this.f2496g == null && (drawable = this.f2506q) != null) {
                m2481D(drawable);
            }
            mo2495i(c0646w0M2775v.m2786k(R$styleable.ActionBar_displayOptions, 0));
            int iM2789n = c0646w0M2775v.m2789n(R$styleable.ActionBar_customNavigationLayout, 0);
            if (iM2789n != 0) {
                m2511y(LayoutInflater.from(this.f2490a.getContext()).inflate(iM2789n, (ViewGroup) this.f2490a, false));
                mo2495i(this.f2491b | 16);
            }
            int iM2788m = c0646w0M2775v.m2788m(R$styleable.ActionBar_height, 0);
            if (iM2788m > 0) {
                ViewGroup.LayoutParams layoutParams = this.f2490a.getLayoutParams();
                layoutParams.height = iM2788m;
                this.f2490a.setLayoutParams(layoutParams);
            }
            int iM2780e = c0646w0M2775v.m2780e(R$styleable.ActionBar_contentInsetStart, -1);
            int iM2780e2 = c0646w0M2775v.m2780e(R$styleable.ActionBar_contentInsetEnd, -1);
            if (iM2780e >= 0 || iM2780e2 >= 0) {
                this.f2490a.m2426J(Math.max(iM2780e, 0), Math.max(iM2780e2, 0));
            }
            int iM2789n2 = c0646w0M2775v.m2789n(R$styleable.ActionBar_titleTextStyle, 0);
            if (iM2789n2 != 0) {
                Toolbar toolbar2 = this.f2490a;
                toolbar2.m2430N(toolbar2.getContext(), iM2789n2);
            }
            int iM2789n3 = c0646w0M2775v.m2789n(R$styleable.ActionBar_subtitleTextStyle, 0);
            if (iM2789n3 != 0) {
                Toolbar toolbar3 = this.f2490a;
                toolbar3.m2429M(toolbar3.getContext(), iM2789n3);
            }
            int iM2789n4 = c0646w0M2775v.m2789n(R$styleable.ActionBar_popupTheme, 0);
            if (iM2789n4 != 0) {
                this.f2490a.setPopupTheme(iM2789n4);
            }
        } else {
            this.f2491b = m2510x();
        }
        c0646w0M2775v.m2796x();
        m2512z(i10);
        this.f2500k = this.f2490a.getNavigationContentDescription();
        this.f2490a.setNavigationOnClickListener(new a());
    }

    /* JADX INFO: renamed from: A */
    public void m2478A(Drawable drawable) {
        this.f2495f = drawable;
        m2486I();
    }

    /* JADX INFO: renamed from: B */
    public void m2479B(int i10) {
        m2480C(i10 == 0 ? null : getContext().getString(i10));
    }

    /* JADX INFO: renamed from: C */
    public void m2480C(CharSequence charSequence) {
        this.f2500k = charSequence;
        m2484G();
    }

    /* JADX INFO: renamed from: D */
    public void m2481D(Drawable drawable) {
        this.f2496g = drawable;
        m2485H();
    }

    /* JADX INFO: renamed from: E */
    public void m2482E(CharSequence charSequence) {
        this.f2499j = charSequence;
        if ((this.f2491b & 8) != 0) {
            this.f2490a.setSubtitle(charSequence);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m2483F(CharSequence charSequence) {
        this.f2498i = charSequence;
        if ((this.f2491b & 8) != 0) {
            this.f2490a.setTitle(charSequence);
            if (this.f2497h) {
                C0762c1.m4025r0(this.f2490a.getRootView(), charSequence);
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m2484G() {
        if ((this.f2491b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f2500k);
            Toolbar toolbar = this.f2490a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f2505p);
            } else {
                toolbar.setNavigationContentDescription(this.f2500k);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m2485H() {
        int i10 = this.f2491b & 4;
        Toolbar toolbar = this.f2490a;
        if (i10 == 0) {
            toolbar.setNavigationIcon((Drawable) null);
            return;
        }
        Drawable drawable = this.f2496g;
        if (drawable == null) {
            drawable = this.f2506q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    /* JADX INFO: renamed from: I */
    public final void m2486I() {
        Drawable drawable;
        int i10 = this.f2491b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f2495f) == null) {
            drawable = this.f2494e;
        }
        this.f2490a.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: a */
    public boolean mo2487a() {
        return this.f2490a.m2438d();
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: b */
    public boolean mo2488b() {
        return this.f2490a.m2457w();
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: c */
    public boolean mo2489c() {
        return this.f2490a.m2433Q();
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    public void collapseActionView() {
        this.f2490a.m2439e();
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: d */
    public void mo2490d(Menu menu, InterfaceC0540i.a aVar) {
        if (this.f2503n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f2490a.getContext());
            this.f2503n = actionMenuPresenter;
            actionMenuPresenter.m2104r(R$id.action_menu_presenter);
        }
        this.f2503n.mo2094e(aVar);
        this.f2490a.m2427K((C0536e) menu, this.f2503n);
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: e */
    public boolean mo2491e() {
        return this.f2490a.m2418B();
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: f */
    public void mo2492f() {
        this.f2502m = true;
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: g */
    public boolean mo2493g() {
        return this.f2490a.m2417A();
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    public Context getContext() {
        return this.f2490a.getContext();
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    public CharSequence getTitle() {
        return this.f2490a.getTitle();
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: h */
    public boolean mo2494h() {
        return this.f2490a.m2456v();
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: i */
    public void mo2495i(int i10) {
        View view;
        int i11 = this.f2491b ^ i10;
        this.f2491b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    m2484G();
                }
                m2485H();
            }
            if ((i11 & 3) != 0) {
                m2486I();
            }
            if ((i11 & 8) != 0) {
                int i12 = i10 & 8;
                Toolbar toolbar = this.f2490a;
                if (i12 != 0) {
                    toolbar.setTitle(this.f2498i);
                    this.f2490a.setSubtitle(this.f2499j);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    this.f2490a.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f2493d) == null) {
                return;
            }
            int i13 = i10 & 16;
            Toolbar toolbar2 = this.f2490a;
            if (i13 != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: j */
    public Menu mo2496j() {
        return this.f2490a.getMenu();
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: k */
    public int mo2497k() {
        return this.f2504o;
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: l */
    public C0792j1 mo2498l(int i10, long j10) {
        return C0762c1.m3998e(this.f2490a).m4200b(i10 == 0 ? 1.0f : LlmConfig.TEMPERATURE_MIN).m4203e(j10).m4205g(new b(i10));
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: m */
    public ViewGroup mo2499m() {
        return this.f2490a;
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: n */
    public void mo2500n(boolean z10) {
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: o */
    public void mo2501o() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: p */
    public void mo2502p(boolean z10) {
        this.f2490a.setCollapsible(z10);
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: q */
    public void mo2503q() {
        this.f2490a.m2440f();
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: r */
    public void mo2504r(C0632p0 c0632p0) {
        View view = this.f2492c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f2490a;
            if (parent == toolbar) {
                toolbar.removeView(this.f2492c);
            }
        }
        this.f2492c = c0632p0;
        if (c0632p0 == null || this.f2504o != 2) {
            return;
        }
        this.f2490a.addView(c0632p0, 0);
        Toolbar.C0593g c0593g = (Toolbar.C0593g) this.f2492c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) c0593g).width = -2;
        ((ViewGroup.MarginLayoutParams) c0593g).height = -2;
        c0593g.f1892a = 8388691;
        c0632p0.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: s */
    public void mo2505s(int i10) {
        m2478A(i10 != 0 ? C14083a.m74069b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? C14083a.m74069b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    public void setTitle(CharSequence charSequence) {
        this.f2497h = true;
        m2483F(charSequence);
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    public void setWindowCallback(Window.Callback callback) {
        this.f2501l = callback;
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f2497h) {
            return;
        }
        m2483F(charSequence);
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: t */
    public void mo2506t(InterfaceC0540i.a aVar, C0536e.a aVar2) {
        this.f2490a.m2428L(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: u */
    public void mo2507u(int i10) {
        this.f2490a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: v */
    public int mo2508v() {
        return this.f2491b;
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    /* JADX INFO: renamed from: w */
    public void mo2509w() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    /* JADX INFO: renamed from: x */
    public final int m2510x() {
        if (this.f2490a.getNavigationIcon() == null) {
            return 11;
        }
        this.f2506q = this.f2490a.getNavigationIcon();
        return 15;
    }

    /* JADX INFO: renamed from: y */
    public void m2511y(View view) {
        View view2 = this.f2493d;
        if (view2 != null && (this.f2491b & 16) != 0) {
            this.f2490a.removeView(view2);
        }
        this.f2493d = view;
        if (view == null || (this.f2491b & 16) == 0) {
            return;
        }
        this.f2490a.addView(view);
    }

    /* JADX INFO: renamed from: z */
    public void m2512z(int i10) {
        if (i10 == this.f2505p) {
            return;
        }
        this.f2505p = i10;
        if (TextUtils.isEmpty(this.f2490a.getNavigationContentDescription())) {
            m2479B(this.f2505p);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0609e0
    public void setIcon(Drawable drawable) {
        this.f2494e = drawable;
        m2486I();
    }

    public C0598a1(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, R$string.abc_action_bar_up_description, R$drawable.abc_ic_ab_back_material);
    }
}
