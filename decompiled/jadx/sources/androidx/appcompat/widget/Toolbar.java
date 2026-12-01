package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;
import androidx.appcompat.app.AbstractC0506a;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.C0538g;
import androidx.appcompat.view.menu.InterfaceC0540i;
import androidx.appcompat.view.menu.SubMenuC0543l;
import androidx.core.view.C0751a0;
import androidx.core.view.C0762c1;
import androidx.core.view.C0830t;
import androidx.core.view.InterfaceC0761c0;
import androidx.core.view.InterfaceC0846x;
import androidx.customview.view.AbsSavedState;
import com.artillery.ctc.uitls.MemoryConstants;
import com.p259uc.crashsdk.export.CrashStatKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p355h.C14083a;
import p400j.C14707g;
import p400j.InterfaceC14703c;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC0846x {

    /* JADX INFO: renamed from: A */
    public ColorStateList f2421A;

    /* JADX INFO: renamed from: B */
    public boolean f2422B;

    /* JADX INFO: renamed from: C */
    public boolean f2423C;

    /* JADX INFO: renamed from: D */
    public final ArrayList<View> f2424D;

    /* JADX INFO: renamed from: E */
    public final ArrayList<View> f2425E;

    /* JADX INFO: renamed from: F */
    public final int[] f2426F;

    /* JADX INFO: renamed from: G */
    public final C0751a0 f2427G;

    /* JADX INFO: renamed from: H */
    public ArrayList<MenuItem> f2428H;

    /* JADX INFO: renamed from: I */
    public InterfaceC0594h f2429I;

    /* JADX INFO: renamed from: J */
    public final ActionMenuView.InterfaceC0563e f2430J;

    /* JADX INFO: renamed from: K */
    public C0598a1 f2431K;

    /* JADX INFO: renamed from: L */
    public ActionMenuPresenter f2432L;

    /* JADX INFO: renamed from: M */
    public C0592f f2433M;

    /* JADX INFO: renamed from: N */
    public InterfaceC0540i.a f2434N;

    /* JADX INFO: renamed from: O */
    public C0536e.a f2435O;

    /* JADX INFO: renamed from: P */
    public boolean f2436P;

    /* JADX INFO: renamed from: Q */
    public OnBackInvokedCallback f2437Q;

    /* JADX INFO: renamed from: R */
    public OnBackInvokedDispatcher f2438R;

    /* JADX INFO: renamed from: S */
    public boolean f2439S;

    /* JADX INFO: renamed from: T */
    public final Runnable f2440T;

    /* JADX INFO: renamed from: a */
    public ActionMenuView f2441a;

    /* JADX INFO: renamed from: b */
    public TextView f2442b;

    /* JADX INFO: renamed from: c */
    public TextView f2443c;

    /* JADX INFO: renamed from: d */
    public ImageButton f2444d;

    /* JADX INFO: renamed from: e */
    public ImageView f2445e;

    /* JADX INFO: renamed from: f */
    public Drawable f2446f;

    /* JADX INFO: renamed from: g */
    public CharSequence f2447g;

    /* JADX INFO: renamed from: h */
    public ImageButton f2448h;

    /* JADX INFO: renamed from: i */
    public View f2449i;

    /* JADX INFO: renamed from: j */
    public Context f2450j;

    /* JADX INFO: renamed from: k */
    public int f2451k;

    /* JADX INFO: renamed from: l */
    public int f2452l;

    /* JADX INFO: renamed from: m */
    public int f2453m;

    /* JADX INFO: renamed from: n */
    public int f2454n;

    /* JADX INFO: renamed from: o */
    public int f2455o;

    /* JADX INFO: renamed from: p */
    public int f2456p;

    /* JADX INFO: renamed from: q */
    public int f2457q;

    /* JADX INFO: renamed from: r */
    public int f2458r;

    /* JADX INFO: renamed from: s */
    public int f2459s;

    /* JADX INFO: renamed from: t */
    public C0630o0 f2460t;

    /* JADX INFO: renamed from: u */
    public int f2461u;

    /* JADX INFO: renamed from: v */
    public int f2462v;

    /* JADX INFO: renamed from: w */
    public int f2463w;

    /* JADX INFO: renamed from: x */
    public CharSequence f2464x;

    /* JADX INFO: renamed from: y */
    public CharSequence f2465y;

    /* JADX INFO: renamed from: z */
    public ColorStateList f2466z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$a */
    public class C0587a implements ActionMenuView.InterfaceC0563e {
        public C0587a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0563e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f2427G.m3823h(menuItem)) {
                return true;
            }
            InterfaceC0594h interfaceC0594h = Toolbar.this.f2429I;
            if (interfaceC0594h != null) {
                return interfaceC0594h.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$b */
    public class RunnableC0588b implements Runnable {
        public RunnableC0588b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.m2433Q();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$c */
    public class C0589c implements C0536e.a {
        public C0589c() {
        }

        @Override // androidx.appcompat.view.menu.C0536e.a
        /* JADX INFO: renamed from: a */
        public boolean mo1835a(C0536e c0536e, MenuItem menuItem) {
            C0536e.a aVar = Toolbar.this.f2435O;
            return aVar != null && aVar.mo1835a(c0536e, menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0536e.a
        /* JADX INFO: renamed from: b */
        public void mo1838b(C0536e c0536e) {
            if (!Toolbar.this.f2441a.m2312H()) {
                Toolbar.this.f2427G.m3824i(c0536e);
            }
            C0536e.a aVar = Toolbar.this.f2435O;
            if (aVar != null) {
                aVar.mo1838b(c0536e);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$d */
    public class ViewOnClickListenerC0590d implements View.OnClickListener {
        public ViewOnClickListenerC0590d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.m2439e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$e */
    public static class C0591e {
        /* JADX INFO: renamed from: a */
        public static OnBackInvokedDispatcher m2464a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        /* JADX INFO: renamed from: b */
        public static OnBackInvokedCallback m2465b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.z0
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        /* JADX INFO: renamed from: c */
        public static void m2466c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(CrashStatKey.STATS_REPORT_FINISHED, (OnBackInvokedCallback) obj2);
        }

        /* JADX INFO: renamed from: d */
        public static void m2467d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$f */
    public class C0592f implements InterfaceC0540i {

        /* JADX INFO: renamed from: a */
        public C0536e f2471a;

        /* JADX INFO: renamed from: b */
        public C0538g f2472b;

        public C0592f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i
        /* JADX INFO: renamed from: b */
        public void mo2091b(C0536e c0536e, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i
        /* JADX INFO: renamed from: d */
        public boolean mo2093d(C0536e c0536e, C0538g c0538g) {
            Toolbar.this.m2441g();
            ViewParent parent = Toolbar.this.f2448h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f2448h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f2448h);
            }
            Toolbar.this.f2449i = c0538g.getActionView();
            this.f2472b = c0538g;
            ViewParent parent2 = Toolbar.this.f2449i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f2449i);
                }
                C0593g c0593gGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                c0593gGenerateDefaultLayoutParams.f1892a = (toolbar4.f2454n & 112) | 8388611;
                c0593gGenerateDefaultLayoutParams.f2474b = 2;
                toolbar4.f2449i.setLayoutParams(c0593gGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f2449i);
            }
            Toolbar.this.m2425I();
            Toolbar.this.requestLayout();
            c0538g.m2223r(true);
            KeyEvent.Callback callback = Toolbar.this.f2449i;
            if (callback instanceof InterfaceC14703c) {
                ((InterfaceC14703c) callback).onActionViewExpanded();
            }
            Toolbar.this.m2434R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i
        /* JADX INFO: renamed from: f */
        public void mo2115f(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i
        /* JADX INFO: renamed from: g */
        public boolean mo2095g(SubMenuC0543l subMenuC0543l) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i
        /* JADX INFO: renamed from: h */
        public Parcelable mo2116h() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i
        /* JADX INFO: renamed from: i */
        public void mo2096i(boolean z10) {
            if (this.f2472b != null) {
                C0536e c0536e = this.f2471a;
                if (c0536e != null) {
                    int size = c0536e.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f2471a.getItem(i10) == this.f2472b) {
                            return;
                        }
                    }
                }
                mo2097k(this.f2471a, this.f2472b);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i
        /* JADX INFO: renamed from: j */
        public boolean mo2117j() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i
        /* JADX INFO: renamed from: k */
        public boolean mo2097k(C0536e c0536e, C0538g c0538g) {
            KeyEvent.Callback callback = Toolbar.this.f2449i;
            if (callback instanceof InterfaceC14703c) {
                ((InterfaceC14703c) callback).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f2449i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f2448h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f2449i = null;
            toolbar3.m2435a();
            this.f2472b = null;
            Toolbar.this.requestLayout();
            c0538g.m2223r(false);
            Toolbar.this.m2434R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i
        /* JADX INFO: renamed from: l */
        public void mo2098l(Context context, C0536e c0536e) {
            C0538g c0538g;
            C0536e c0536e2 = this.f2471a;
            if (c0536e2 != null && (c0538g = this.f2472b) != null) {
                c0536e2.mo2178f(c0538g);
            }
            this.f2471a = c0536e;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$h */
    public interface InterfaceC0594h {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2463w = 8388627;
        this.f2424D = new ArrayList<>();
        this.f2425E = new ArrayList<>();
        this.f2426F = new int[2];
        this.f2427G = new C0751a0(new Runnable() { // from class: androidx.appcompat.widget.y0
            @Override // java.lang.Runnable
            public final void run() {
                this.f2785a.m2459y();
            }
        });
        this.f2428H = new ArrayList<>();
        this.f2430J = new C0587a();
        this.f2440T = new RunnableC0588b();
        C0646w0 c0646w0M2775v = C0646w0.m2775v(getContext(), attributeSet, R$styleable.Toolbar, i10, 0);
        C0762c1.m4015m0(this, context, R$styleable.Toolbar, attributeSet, c0646w0M2775v.m2793r(), i10, 0);
        this.f2452l = c0646w0M2775v.m2789n(R$styleable.Toolbar_titleTextAppearance, 0);
        this.f2453m = c0646w0M2775v.m2789n(R$styleable.Toolbar_subtitleTextAppearance, 0);
        this.f2463w = c0646w0M2775v.m2787l(R$styleable.Toolbar_android_gravity, this.f2463w);
        this.f2454n = c0646w0M2775v.m2787l(R$styleable.Toolbar_buttonGravity, 48);
        int iM2780e = c0646w0M2775v.m2780e(R$styleable.Toolbar_titleMargin, 0);
        iM2780e = c0646w0M2775v.m2794s(R$styleable.Toolbar_titleMargins) ? c0646w0M2775v.m2780e(R$styleable.Toolbar_titleMargins, iM2780e) : iM2780e;
        this.f2459s = iM2780e;
        this.f2458r = iM2780e;
        this.f2457q = iM2780e;
        this.f2456p = iM2780e;
        int iM2780e2 = c0646w0M2775v.m2780e(R$styleable.Toolbar_titleMarginStart, -1);
        if (iM2780e2 >= 0) {
            this.f2456p = iM2780e2;
        }
        int iM2780e3 = c0646w0M2775v.m2780e(R$styleable.Toolbar_titleMarginEnd, -1);
        if (iM2780e3 >= 0) {
            this.f2457q = iM2780e3;
        }
        int iM2780e4 = c0646w0M2775v.m2780e(R$styleable.Toolbar_titleMarginTop, -1);
        if (iM2780e4 >= 0) {
            this.f2458r = iM2780e4;
        }
        int iM2780e5 = c0646w0M2775v.m2780e(R$styleable.Toolbar_titleMarginBottom, -1);
        if (iM2780e5 >= 0) {
            this.f2459s = iM2780e5;
        }
        this.f2455o = c0646w0M2775v.m2781f(R$styleable.Toolbar_maxButtonHeight, -1);
        int iM2780e6 = c0646w0M2775v.m2780e(R$styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int iM2780e7 = c0646w0M2775v.m2780e(R$styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int iM2781f = c0646w0M2775v.m2781f(R$styleable.Toolbar_contentInsetLeft, 0);
        int iM2781f2 = c0646w0M2775v.m2781f(R$styleable.Toolbar_contentInsetRight, 0);
        m2442h();
        this.f2460t.m2711e(iM2781f, iM2781f2);
        if (iM2780e6 != Integer.MIN_VALUE || iM2780e7 != Integer.MIN_VALUE) {
            this.f2460t.m2713g(iM2780e6, iM2780e7);
        }
        this.f2461u = c0646w0M2775v.m2780e(R$styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.f2462v = c0646w0M2775v.m2780e(R$styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.f2446f = c0646w0M2775v.m2782g(R$styleable.Toolbar_collapseIcon);
        this.f2447g = c0646w0M2775v.m2791p(R$styleable.Toolbar_collapseContentDescription);
        CharSequence charSequenceM2791p = c0646w0M2775v.m2791p(R$styleable.Toolbar_title);
        if (!TextUtils.isEmpty(charSequenceM2791p)) {
            setTitle(charSequenceM2791p);
        }
        CharSequence charSequenceM2791p2 = c0646w0M2775v.m2791p(R$styleable.Toolbar_subtitle);
        if (!TextUtils.isEmpty(charSequenceM2791p2)) {
            setSubtitle(charSequenceM2791p2);
        }
        this.f2450j = getContext();
        setPopupTheme(c0646w0M2775v.m2789n(R$styleable.Toolbar_popupTheme, 0));
        Drawable drawableM2782g = c0646w0M2775v.m2782g(R$styleable.Toolbar_navigationIcon);
        if (drawableM2782g != null) {
            setNavigationIcon(drawableM2782g);
        }
        CharSequence charSequenceM2791p3 = c0646w0M2775v.m2791p(R$styleable.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(charSequenceM2791p3)) {
            setNavigationContentDescription(charSequenceM2791p3);
        }
        Drawable drawableM2782g2 = c0646w0M2775v.m2782g(R$styleable.Toolbar_logo);
        if (drawableM2782g2 != null) {
            setLogo(drawableM2782g2);
        }
        CharSequence charSequenceM2791p4 = c0646w0M2775v.m2791p(R$styleable.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(charSequenceM2791p4)) {
            setLogoDescription(charSequenceM2791p4);
        }
        if (c0646w0M2775v.m2794s(R$styleable.Toolbar_titleTextColor)) {
            setTitleTextColor(c0646w0M2775v.m2778c(R$styleable.Toolbar_titleTextColor));
        }
        if (c0646w0M2775v.m2794s(R$styleable.Toolbar_subtitleTextColor)) {
            setSubtitleTextColor(c0646w0M2775v.m2778c(R$styleable.Toolbar_subtitleTextColor));
        }
        if (c0646w0M2775v.m2794s(R$styleable.Toolbar_menu)) {
            mo2458x(c0646w0M2775v.m2789n(R$styleable.Toolbar_menu, 0));
        }
        c0646w0M2775v.m2796x();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i10 = 0; i10 < menu.size(); i10++) {
            arrayList.add(menu.getItem(i10));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C14707g(getContext());
    }

    /* JADX INFO: renamed from: A */
    public boolean m2417A() {
        ActionMenuView actionMenuView = this.f2441a;
        return actionMenuView != null && actionMenuView.m2311G();
    }

    /* JADX INFO: renamed from: B */
    public boolean m2418B() {
        ActionMenuView actionMenuView = this.f2441a;
        return actionMenuView != null && actionMenuView.m2312H();
    }

    /* JADX INFO: renamed from: C */
    public final int m2419C(View view, int i10, int[] iArr, int i11) {
        C0593g c0593g = (C0593g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) c0593g).leftMargin - iArr[0];
        int iMax = i10 + Math.max(0, i12);
        iArr[0] = Math.max(0, -i12);
        int iM2451q = m2451q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM2451q, iMax + measuredWidth, view.getMeasuredHeight() + iM2451q);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) c0593g).rightMargin;
    }

    /* JADX INFO: renamed from: D */
    public final int m2420D(View view, int i10, int[] iArr, int i11) {
        C0593g c0593g = (C0593g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) c0593g).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int iM2451q = m2451q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM2451q, iMax, view.getMeasuredHeight() + iM2451q);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) c0593g).leftMargin);
    }

    /* JADX INFO: renamed from: E */
    public final int m2421E(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i14) + Math.max(0, i15);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + iMax + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    /* JADX INFO: renamed from: F */
    public final void m2422F(View view, int i10, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i14 >= 0) {
            if (mode != 0) {
                i14 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i14);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, MemoryConstants.f12967GB);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* JADX INFO: renamed from: G */
    public final void m2423G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f2427G.m3821f(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f2428H = currentMenuItems2;
    }

    /* JADX INFO: renamed from: H */
    public final void m2424H() {
        removeCallbacks(this.f2440T);
        post(this.f2440T);
    }

    /* JADX INFO: renamed from: I */
    public void m2425I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((C0593g) childAt.getLayoutParams()).f2474b != 2 && childAt != this.f2441a) {
                removeViewAt(childCount);
                this.f2425E.add(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public void m2426J(int i10, int i11) {
        m2442h();
        this.f2460t.m2713g(i10, i11);
    }

    /* JADX INFO: renamed from: K */
    public void m2427K(C0536e c0536e, ActionMenuPresenter actionMenuPresenter) {
        if (c0536e == null && this.f2441a == null) {
            return;
        }
        m2445k();
        C0536e c0536eM2315L = this.f2441a.m2315L();
        if (c0536eM2315L == c0536e) {
            return;
        }
        if (c0536eM2315L != null) {
            c0536eM2315L.m2159R(this.f2432L);
            c0536eM2315L.m2159R(this.f2433M);
        }
        if (this.f2433M == null) {
            this.f2433M = new C0592f();
        }
        actionMenuPresenter.m2296I(true);
        Context context = this.f2450j;
        if (c0536e != null) {
            c0536e.m2172c(actionMenuPresenter, context);
            c0536e.m2172c(this.f2433M, this.f2450j);
        } else {
            actionMenuPresenter.mo2098l(context, null);
            this.f2433M.mo2098l(this.f2450j, null);
            actionMenuPresenter.mo2096i(true);
            this.f2433M.mo2096i(true);
        }
        this.f2441a.setPopupTheme(this.f2451k);
        this.f2441a.setPresenter(actionMenuPresenter);
        this.f2432L = actionMenuPresenter;
        m2434R();
    }

    /* JADX INFO: renamed from: L */
    public void m2428L(InterfaceC0540i.a aVar, C0536e.a aVar2) {
        this.f2434N = aVar;
        this.f2435O = aVar2;
        ActionMenuView actionMenuView = this.f2441a;
        if (actionMenuView != null) {
            actionMenuView.m2316M(aVar, aVar2);
        }
    }

    /* JADX INFO: renamed from: M */
    public void m2429M(Context context, int i10) {
        this.f2453m = i10;
        TextView textView = this.f2443c;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m2430N(Context context, int i10) {
        this.f2452l = i10;
        TextView textView = this.f2442b;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    /* JADX INFO: renamed from: O */
    public final boolean m2431O() {
        if (!this.f2436P) {
            return false;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (m2432P(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m2432P(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m2433Q() {
        ActionMenuView actionMenuView = this.f2441a;
        return actionMenuView != null && actionMenuView.m2317N();
    }

    /* JADX INFO: renamed from: R */
    public void m2434R() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherM2464a = C0591e.m2464a(this);
            boolean z10 = m2456v() && onBackInvokedDispatcherM2464a != null && isAttachedToWindow() && this.f2439S;
            if (z10 && this.f2438R == null) {
                if (this.f2437Q == null) {
                    this.f2437Q = C0591e.m2465b(new Runnable() { // from class: androidx.appcompat.widget.x0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f2763a.m2439e();
                        }
                    });
                }
                C0591e.m2466c(onBackInvokedDispatcherM2464a, this.f2437Q);
                this.f2438R = onBackInvokedDispatcherM2464a;
                return;
            }
            if (z10 || (onBackInvokedDispatcher = this.f2438R) == null) {
                return;
            }
            C0591e.m2467d(onBackInvokedDispatcher, this.f2437Q);
            this.f2438R = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m2435a() {
        int size = this.f2425E.size();
        while (true) {
            size--;
            ArrayList<View> arrayList = this.f2425E;
            if (size < 0) {
                arrayList.clear();
                return;
            }
            addView(arrayList.get(size));
        }
    }

    @Override // androidx.core.view.InterfaceC0846x
    public void addMenuProvider(InterfaceC0761c0 interfaceC0761c0) {
        this.f2427G.m3818c(interfaceC0761c0);
    }

    /* JADX INFO: renamed from: b */
    public final void m2436b(List<View> list, int i10) {
        boolean z10 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int iM4300b = C0830t.m4300b(i10, getLayoutDirection());
        list.clear();
        if (!z10) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                C0593g c0593g = (C0593g) childAt.getLayoutParams();
                if (c0593g.f2474b == 0 && m2432P(childAt) && m2450p(c0593g.f1892a) == iM4300b) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            View childAt2 = getChildAt(i12);
            C0593g c0593g2 = (C0593g) childAt2.getLayoutParams();
            if (c0593g2.f2474b == 0 && m2432P(childAt2) && m2450p(c0593g2.f1892a) == iM4300b) {
                list.add(childAt2);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2437c(View view, boolean z10) {
        C0593g c0593gGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            c0593gGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            c0593gGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (C0593g) layoutParams;
        }
        c0593gGenerateLayoutParams.f2474b = 1;
        if (!z10 || this.f2449i == null) {
            addView(view, c0593gGenerateLayoutParams);
        } else {
            view.setLayoutParams(c0593gGenerateLayoutParams);
            this.f2425E.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C0593g);
    }

    /* JADX INFO: renamed from: d */
    public boolean m2438d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f2441a) != null && actionMenuView.m2313I();
    }

    /* JADX INFO: renamed from: e */
    public void m2439e() {
        C0592f c0592f = this.f2433M;
        C0538g c0538g = c0592f == null ? null : c0592f.f2472b;
        if (c0538g != null) {
            c0538g.collapseActionView();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m2440f() {
        ActionMenuView actionMenuView = this.f2441a;
        if (actionMenuView != null) {
            actionMenuView.m2321z();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m2441g() {
        if (this.f2448h == null) {
            C0627n c0627n = new C0627n(getContext(), null, R$attr.toolbarNavigationButtonStyle);
            this.f2448h = c0627n;
            c0627n.setImageDrawable(this.f2446f);
            this.f2448h.setContentDescription(this.f2447g);
            C0593g c0593gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0593gGenerateDefaultLayoutParams.f1892a = (this.f2454n & 112) | 8388611;
            c0593gGenerateDefaultLayoutParams.f2474b = 2;
            this.f2448h.setLayoutParams(c0593gGenerateDefaultLayoutParams);
            this.f2448h.setOnClickListener(new ViewOnClickListenerC0590d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f2448h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f2448h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C0630o0 c0630o0 = this.f2460t;
        if (c0630o0 != null) {
            return c0630o0.m2707a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f2462v;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C0630o0 c0630o0 = this.f2460t;
        if (c0630o0 != null) {
            return c0630o0.m2708b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        C0630o0 c0630o0 = this.f2460t;
        if (c0630o0 != null) {
            return c0630o0.m2709c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        C0630o0 c0630o0 = this.f2460t;
        if (c0630o0 != null) {
            return c0630o0.m2710d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f2461u;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        C0536e c0536eM2315L;
        ActionMenuView actionMenuView = this.f2441a;
        return (actionMenuView == null || (c0536eM2315L = actionMenuView.m2315L()) == null || !c0536eM2315L.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f2462v, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f2461u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f2445e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f2445e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m2444j();
        return this.f2441a.getMenu();
    }

    public View getNavButtonView() {
        return this.f2444d;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f2444d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f2444d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.f2432L;
    }

    public Drawable getOverflowIcon() {
        m2444j();
        return this.f2441a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f2450j;
    }

    public int getPopupTheme() {
        return this.f2451k;
    }

    public CharSequence getSubtitle() {
        return this.f2465y;
    }

    public final TextView getSubtitleTextView() {
        return this.f2443c;
    }

    public CharSequence getTitle() {
        return this.f2464x;
    }

    public int getTitleMarginBottom() {
        return this.f2459s;
    }

    public int getTitleMarginEnd() {
        return this.f2457q;
    }

    public int getTitleMarginStart() {
        return this.f2456p;
    }

    public int getTitleMarginTop() {
        return this.f2458r;
    }

    public final TextView getTitleTextView() {
        return this.f2442b;
    }

    public InterfaceC0609e0 getWrapper() {
        if (this.f2431K == null) {
            this.f2431K = new C0598a1(this, true);
        }
        return this.f2431K;
    }

    /* JADX INFO: renamed from: h */
    public final void m2442h() {
        if (this.f2460t == null) {
            this.f2460t = new C0630o0();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m2443i() {
        if (this.f2445e == null) {
            this.f2445e = new AppCompatImageView(getContext());
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m2444j() {
        m2445k();
        if (this.f2441a.m2315L() == null) {
            C0536e c0536e = (C0536e) this.f2441a.getMenu();
            if (this.f2433M == null) {
                this.f2433M = new C0592f();
            }
            this.f2441a.setExpandedActionViewsExclusive(true);
            c0536e.m2172c(this.f2433M, this.f2450j);
            m2434R();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m2445k() {
        if (this.f2441a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f2441a = actionMenuView;
            actionMenuView.setPopupTheme(this.f2451k);
            this.f2441a.setOnMenuItemClickListener(this.f2430J);
            this.f2441a.m2316M(this.f2434N, new C0589c());
            C0593g c0593gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0593gGenerateDefaultLayoutParams.f1892a = (this.f2454n & 112) | 8388613;
            this.f2441a.setLayoutParams(c0593gGenerateDefaultLayoutParams);
            m2437c(this.f2441a, false);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m2446l() {
        if (this.f2444d == null) {
            this.f2444d = new C0627n(getContext(), null, R$attr.toolbarNavigationButtonStyle);
            C0593g c0593gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0593gGenerateDefaultLayoutParams.f1892a = (this.f2454n & 112) | 8388611;
            this.f2444d.setLayoutParams(c0593gGenerateDefaultLayoutParams);
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C0593g generateDefaultLayoutParams() {
        return new C0593g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C0593g generateLayoutParams(AttributeSet attributeSet) {
        return new C0593g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public C0593g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0593g) {
            return new C0593g((C0593g) layoutParams);
        }
        if (layoutParams instanceof AbstractC0506a.a) {
            return new C0593g((AbstractC0506a.a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0593g((ViewGroup.MarginLayoutParams) layoutParams) : new C0593g(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2434R();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f2440T);
        m2434R();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2423C = false;
        }
        if (!this.f2423C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f2423C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2423C = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0251  */
    /* JADX WARN: Code duplicated, block: B:104:0x0254  */
    /* JADX WARN: Code duplicated, block: B:105:0x0276  */
    /* JADX WARN: Code duplicated, block: B:107:0x0279  */
    /* JADX WARN: Code duplicated, block: B:111:0x028f A[LOOP:0: B:109:0x028b->B:111:0x028f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x02ab A[LOOP:1: B:113:0x02a7->B:115:0x02ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x02cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:125:0x02e0 A[LOOP:2: B:123:0x02dc->B:125:0x02e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x029c A[EDGE_INSN: B:128:0x029c->B:112:0x029c BREAK  A[LOOP:0: B:109:0x028b->B:111:0x028f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x02b8 A[EDGE_INSN: B:129:0x02b8->B:116:0x02b8 BREAK  A[LOOP:1: B:113:0x02a7->B:115:0x02ab], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x0113  */
    /* JADX WARN: Code duplicated, block: B:53:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x011f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0122  */
    /* JADX WARN: Code duplicated, block: B:57:0x0126  */
    /* JADX WARN: Code duplicated, block: B:58:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:0x013b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0143 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x015c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0160  */
    /* JADX WARN: Code duplicated, block: B:74:0x0173  */
    /* JADX WARN: Code duplicated, block: B:75:0x0176  */
    /* JADX WARN: Code duplicated, block: B:77:0x0182  */
    /* JADX WARN: Code duplicated, block: B:79:0x018e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0198  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:87:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:91:0x0208  */
    /* JADX WARN: Code duplicated, block: B:93:0x020b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0214 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0216  */
    /* JADX WARN: Code duplicated, block: B:98:0x021a  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iM2419C;
        int iM2420D;
        int iMax;
        int iMin;
        boolean zM2432P;
        boolean zM2432P2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        C0593g c0593g;
        C0593g c0593g2;
        int i14;
        boolean z11;
        int i15;
        int i16;
        int paddingTop;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int iMax2;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int size;
        int iM2419C2;
        int i29;
        ArrayList<View> arrayList;
        int size2;
        int i30;
        ArrayList<View> arrayList2;
        int i31;
        int i32;
        int size3;
        ArrayList<View> arrayList3;
        View view;
        View view2;
        View view3;
        View view4;
        boolean z12 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i33 = width - paddingRight;
        int[] iArr = this.f2426F;
        iArr[1] = 0;
        iArr[0] = 0;
        int iM3954B = C0762c1.m3954B(this);
        int iMin2 = iM3954B >= 0 ? Math.min(iM3954B, i13 - i11) : 0;
        if (m2432P(this.f2444d)) {
            View view5 = this.f2444d;
            if (z12) {
                iM2420D = m2420D(view5, i33, iArr, iMin2);
                iM2419C = paddingLeft;
            } else {
                iM2419C = m2419C(view5, paddingLeft, iArr, iMin2);
            }
            if (m2432P(this.f2448h)) {
                view4 = this.f2448h;
                if (z12) {
                    iM2420D = m2420D(view4, iM2420D, iArr, iMin2);
                } else {
                    iM2419C = m2419C(view4, iM2419C, iArr, iMin2);
                }
            }
            if (m2432P(this.f2441a)) {
                view3 = this.f2441a;
                if (z12) {
                    iM2419C = m2419C(view3, iM2419C, iArr, iMin2);
                } else {
                    iM2420D = m2420D(view3, iM2420D, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iM2419C);
            iArr[1] = Math.max(0, currentContentInsetRight - (i33 - iM2420D));
            iMax = Math.max(iM2419C, currentContentInsetLeft);
            iMin = Math.min(iM2420D, i33 - currentContentInsetRight);
            if (m2432P(this.f2449i)) {
                view2 = this.f2449i;
                if (z12) {
                    iMin = m2420D(view2, iMin, iArr, iMin2);
                } else {
                    iMax = m2419C(view2, iMax, iArr, iMin2);
                }
            }
            if (m2432P(this.f2445e)) {
                view = this.f2445e;
                if (z12) {
                    iMin = m2420D(view, iMin, iArr, iMin2);
                } else {
                    iMax = m2419C(view, iMax, iArr, iMin2);
                }
            }
            zM2432P = m2432P(this.f2442b);
            zM2432P2 = m2432P(this.f2443c);
            if (zM2432P) {
                C0593g c0593g3 = (C0593g) this.f2442b.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) c0593g3).bottomMargin + ((ViewGroup.MarginLayoutParams) c0593g3).topMargin + this.f2442b.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            if (zM2432P2) {
                C0593g c0593g4 = (C0593g) this.f2443c.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) c0593g4).topMargin + this.f2443c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0593g4).bottomMargin;
            }
            if (!zM2432P || zM2432P2) {
                if (zM2432P) {
                    textView = this.f2442b;
                } else {
                    textView = this.f2443c;
                }
                if (zM2432P2) {
                    textView2 = this.f2443c;
                } else {
                    textView2 = this.f2442b;
                }
                c0593g = (C0593g) textView.getLayoutParams();
                c0593g2 = (C0593g) textView2.getLayoutParams();
                i14 = measuredHeight;
                z11 = (!zM2432P && this.f2442b.getMeasuredWidth() > 0) || (zM2432P2 && this.f2443c.getMeasuredWidth() > 0);
                i15 = this.f2463w & 112;
                i16 = iMax;
                if (i15 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0593g).topMargin + this.f2458r;
                } else if (i15 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                    i24 = ((ViewGroup.MarginLayoutParams) c0593g).topMargin;
                    i25 = this.f2458r;
                    if (iMax2 < i24 + i25) {
                        iMax2 = i24 + i25;
                    } else {
                        i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                        i27 = ((ViewGroup.MarginLayoutParams) c0593g).bottomMargin;
                        i28 = this.f2459s;
                        if (i26 < i27 + i28) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c0593g2).bottomMargin + i28) - i26));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c0593g2).bottomMargin) - this.f2459s) - i14;
                }
                if (z12) {
                    if (z11) {
                        i21 = this.f2456p;
                    } else {
                        i21 = 0;
                    }
                    int i34 = i21 - iArr[1];
                    iMin -= Math.max(0, i34);
                    iArr[1] = Math.max(0, -i34);
                    if (zM2432P) {
                        C0593g c0593g5 = (C0593g) this.f2442b.getLayoutParams();
                        int measuredWidth = iMin - this.f2442b.getMeasuredWidth();
                        int measuredHeight2 = this.f2442b.getMeasuredHeight() + paddingTop;
                        this.f2442b.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i22 = measuredWidth - this.f2457q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c0593g5).bottomMargin;
                    } else {
                        i22 = iMin;
                    }
                    if (zM2432P2) {
                        int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0593g) this.f2443c.getLayoutParams())).topMargin;
                        this.f2443c.layout(iMin - this.f2443c.getMeasuredWidth(), i35, iMin, this.f2443c.getMeasuredHeight() + i35);
                        i23 = iMin - this.f2457q;
                    } else {
                        i23 = iMin;
                    }
                    if (z11) {
                        iMin = Math.min(i22, i23);
                    }
                    iMax = i16;
                    i18 = 0;
                } else {
                    if (z11) {
                        i17 = this.f2456p;
                    } else {
                        i17 = 0;
                    }
                    i18 = 0;
                    int i36 = i17 - iArr[0];
                    iMax = i16 + Math.max(0, i36);
                    iArr[0] = Math.max(0, -i36);
                    if (zM2432P) {
                        C0593g c0593g6 = (C0593g) this.f2442b.getLayoutParams();
                        int measuredWidth2 = this.f2442b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f2442b.getMeasuredHeight() + paddingTop;
                        this.f2442b.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i19 = measuredWidth2 + this.f2457q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) c0593g6).bottomMargin;
                    } else {
                        i19 = iMax;
                    }
                    if (zM2432P2) {
                        int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0593g) this.f2443c.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.f2443c.getMeasuredWidth() + iMax;
                        this.f2443c.layout(iMax, i37, measuredWidth3, this.f2443c.getMeasuredHeight() + i37);
                        i20 = measuredWidth3 + this.f2457q;
                    } else {
                        i20 = iMax;
                    }
                    if (z11) {
                        iMax = Math.max(i19, i20);
                    }
                }
            } else {
                i18 = 0;
            }
            m2436b(this.f2424D, 3);
            size = this.f2424D.size();
            iM2419C2 = iMax;
            i29 = i18;
            while (true) {
                arrayList = this.f2424D;
                if (i29 < size) {
                    break;
                }
                iM2419C2 = m2419C(arrayList.get(i29), iM2419C2, iArr, iMin2);
                i29++;
            }
            m2436b(arrayList, 5);
            size2 = this.f2424D.size();
            i30 = i18;
            while (true) {
                arrayList2 = this.f2424D;
                if (i30 < size2) {
                    break;
                }
                iMin = m2420D(arrayList2.get(i30), iMin, iArr, iMin2);
                i30++;
            }
            m2436b(arrayList2, 1);
            int iM2455u = m2455u(this.f2424D, iArr);
            i31 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iM2455u / 2);
            i32 = iM2455u + i31;
            if (i31 >= iM2419C2) {
                if (i32 > iMin) {
                    iM2419C2 = i31 - (i32 - iMin);
                } else {
                    iM2419C2 = i31;
                }
            }
            size3 = this.f2424D.size();
            while (true) {
                arrayList3 = this.f2424D;
                if (i18 < size3) {
                    arrayList3.clear();
                    return;
                } else {
                    iM2419C2 = m2419C(arrayList3.get(i18), iM2419C2, iArr, iMin2);
                    i18++;
                }
            }
        } else {
            iM2419C = paddingLeft;
        }
        iM2420D = i33;
        if (m2432P(this.f2448h)) {
            view4 = this.f2448h;
            if (z12) {
                iM2420D = m2420D(view4, iM2420D, iArr, iMin2);
            } else {
                iM2419C = m2419C(view4, iM2419C, iArr, iMin2);
            }
        }
        if (m2432P(this.f2441a)) {
            view3 = this.f2441a;
            if (z12) {
                iM2419C = m2419C(view3, iM2419C, iArr, iMin2);
            } else {
                iM2420D = m2420D(view3, iM2420D, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iM2419C);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i33 - iM2420D));
        iMax = Math.max(iM2419C, currentContentInsetLeft2);
        iMin = Math.min(iM2420D, i33 - currentContentInsetRight2);
        if (m2432P(this.f2449i)) {
            view2 = this.f2449i;
            if (z12) {
                iMin = m2420D(view2, iMin, iArr, iMin2);
            } else {
                iMax = m2419C(view2, iMax, iArr, iMin2);
            }
        }
        if (m2432P(this.f2445e)) {
            view = this.f2445e;
            if (z12) {
                iMin = m2420D(view, iMin, iArr, iMin2);
            } else {
                iMax = m2419C(view, iMax, iArr, iMin2);
            }
        }
        zM2432P = m2432P(this.f2442b);
        zM2432P2 = m2432P(this.f2443c);
        if (zM2432P) {
            C0593g c0593g7 = (C0593g) this.f2442b.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) c0593g7).bottomMargin + ((ViewGroup.MarginLayoutParams) c0593g7).topMargin + this.f2442b.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        if (zM2432P2) {
            C0593g c0593g8 = (C0593g) this.f2443c.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) c0593g8).topMargin + this.f2443c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0593g8).bottomMargin;
        }
        if (zM2432P) {
            if (zM2432P) {
                textView = this.f2442b;
            } else {
                textView = this.f2443c;
            }
            if (zM2432P2) {
                textView2 = this.f2443c;
            } else {
                textView2 = this.f2442b;
            }
            c0593g = (C0593g) textView.getLayoutParams();
            c0593g2 = (C0593g) textView2.getLayoutParams();
            i14 = measuredHeight;
            if (zM2432P) {
            }
            i15 = this.f2463w & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0593g).topMargin + this.f2458r;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i24 = ((ViewGroup.MarginLayoutParams) c0593g).topMargin;
                i25 = this.f2458r;
                if (iMax2 < i24 + i25) {
                    iMax2 = i24 + i25;
                } else {
                    i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) c0593g).bottomMargin;
                    i28 = this.f2459s;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c0593g2).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c0593g2).bottomMargin) - this.f2459s) - i14;
            }
            if (z12) {
                if (z11) {
                    i21 = this.f2456p;
                } else {
                    i21 = 0;
                }
                int i38 = i21 - iArr[1];
                iMin -= Math.max(0, i38);
                iArr[1] = Math.max(0, -i38);
                if (zM2432P) {
                    C0593g c0593g9 = (C0593g) this.f2442b.getLayoutParams();
                    int measuredWidth4 = iMin - this.f2442b.getMeasuredWidth();
                    int measuredHeight4 = this.f2442b.getMeasuredHeight() + paddingTop;
                    this.f2442b.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i22 = measuredWidth4 - this.f2457q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) c0593g9).bottomMargin;
                } else {
                    i22 = iMin;
                }
                if (zM2432P2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0593g) this.f2443c.getLayoutParams())).topMargin;
                    this.f2443c.layout(iMin - this.f2443c.getMeasuredWidth(), i39, iMin, this.f2443c.getMeasuredHeight() + i39);
                    i23 = iMin - this.f2457q;
                } else {
                    i23 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i22, i23);
                }
                iMax = i16;
                i18 = 0;
            } else {
                if (z11) {
                    i17 = this.f2456p;
                } else {
                    i17 = 0;
                }
                i18 = 0;
                int i310 = i17 - iArr[0];
                iMax = i16 + Math.max(0, i310);
                iArr[0] = Math.max(0, -i310);
                if (zM2432P) {
                    C0593g c0593g10 = (C0593g) this.f2442b.getLayoutParams();
                    int measuredWidth5 = this.f2442b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f2442b.getMeasuredHeight() + paddingTop;
                    this.f2442b.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i19 = measuredWidth5 + this.f2457q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) c0593g10).bottomMargin;
                } else {
                    i19 = iMax;
                }
                if (zM2432P2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0593g) this.f2443c.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.f2443c.getMeasuredWidth() + iMax;
                    this.f2443c.layout(iMax, i311, measuredWidth6, this.f2443c.getMeasuredHeight() + i311);
                    i20 = measuredWidth6 + this.f2457q;
                } else {
                    i20 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i19, i20);
                }
            }
        } else {
            if (zM2432P) {
                textView = this.f2442b;
            } else {
                textView = this.f2443c;
            }
            if (zM2432P2) {
                textView2 = this.f2443c;
            } else {
                textView2 = this.f2442b;
            }
            c0593g = (C0593g) textView.getLayoutParams();
            c0593g2 = (C0593g) textView2.getLayoutParams();
            i14 = measuredHeight;
            if (zM2432P) {
            }
            i15 = this.f2463w & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0593g).topMargin + this.f2458r;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i24 = ((ViewGroup.MarginLayoutParams) c0593g).topMargin;
                i25 = this.f2458r;
                if (iMax2 < i24 + i25) {
                    iMax2 = i24 + i25;
                } else {
                    i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) c0593g).bottomMargin;
                    i28 = this.f2459s;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c0593g2).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c0593g2).bottomMargin) - this.f2459s) - i14;
            }
            if (z12) {
                if (z11) {
                    i21 = this.f2456p;
                } else {
                    i21 = 0;
                }
                int i312 = i21 - iArr[1];
                iMin -= Math.max(0, i312);
                iArr[1] = Math.max(0, -i312);
                if (zM2432P) {
                    C0593g c0593g11 = (C0593g) this.f2442b.getLayoutParams();
                    int measuredWidth7 = iMin - this.f2442b.getMeasuredWidth();
                    int measuredHeight6 = this.f2442b.getMeasuredHeight() + paddingTop;
                    this.f2442b.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i22 = measuredWidth7 - this.f2457q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) c0593g11).bottomMargin;
                } else {
                    i22 = iMin;
                }
                if (zM2432P2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0593g) this.f2443c.getLayoutParams())).topMargin;
                    this.f2443c.layout(iMin - this.f2443c.getMeasuredWidth(), i313, iMin, this.f2443c.getMeasuredHeight() + i313);
                    i23 = iMin - this.f2457q;
                } else {
                    i23 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i22, i23);
                }
                iMax = i16;
                i18 = 0;
            } else {
                if (z11) {
                    i17 = this.f2456p;
                } else {
                    i17 = 0;
                }
                i18 = 0;
                int i314 = i17 - iArr[0];
                iMax = i16 + Math.max(0, i314);
                iArr[0] = Math.max(0, -i314);
                if (zM2432P) {
                    C0593g c0593g12 = (C0593g) this.f2442b.getLayoutParams();
                    int measuredWidth8 = this.f2442b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f2442b.getMeasuredHeight() + paddingTop;
                    this.f2442b.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i19 = measuredWidth8 + this.f2457q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) c0593g12).bottomMargin;
                } else {
                    i19 = iMax;
                }
                if (zM2432P2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0593g) this.f2443c.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.f2443c.getMeasuredWidth() + iMax;
                    this.f2443c.layout(iMax, i315, measuredWidth9, this.f2443c.getMeasuredHeight() + i315);
                    i20 = measuredWidth9 + this.f2457q;
                } else {
                    i20 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i19, i20);
                }
            }
        }
        m2436b(this.f2424D, 3);
        size = this.f2424D.size();
        iM2419C2 = iMax;
        i29 = i18;
        while (true) {
            arrayList = this.f2424D;
            if (i29 < size) {
                break;
                break;
            } else {
                iM2419C2 = m2419C(arrayList.get(i29), iM2419C2, iArr, iMin2);
                i29++;
            }
        }
        m2436b(arrayList, 5);
        size2 = this.f2424D.size();
        i30 = i18;
        while (true) {
            arrayList2 = this.f2424D;
            if (i30 < size2) {
                break;
                break;
            } else {
                iMin = m2420D(arrayList2.get(i30), iMin, iArr, iMin2);
                i30++;
            }
        }
        m2436b(arrayList2, 1);
        int iM2455u2 = m2455u(this.f2424D, iArr);
        i31 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iM2455u2 / 2);
        i32 = iM2455u2 + i31;
        if (i31 >= iM2419C2) {
            if (i32 > iMin) {
                iM2419C2 = i31 - (i32 - iMin);
            } else {
                iM2419C2 = i31;
            }
        }
        size3 = this.f2424D.size();
        while (true) {
            arrayList3 = this.f2424D;
            if (i18 < size3) {
                arrayList3.clear();
                return;
            } else {
                iM2419C2 = m2419C(arrayList3.get(i18), iM2419C2, iArr, iMin2);
                i18++;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iMax2;
        int iCombineMeasuredStates2;
        int measuredHeight;
        int[] iArr2 = this.f2426F;
        boolean zM2533b = C0607d1.m2533b(this);
        int i12 = !zM2533b ? 1 : 0;
        if (m2432P(this.f2444d)) {
            m2422F(this.f2444d, i10, 0, i11, 0, this.f2455o);
            measuredWidth = this.f2444d.getMeasuredWidth() + m2453s(this.f2444d);
            iMax = Math.max(0, this.f2444d.getMeasuredHeight() + m2454t(this.f2444d));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f2444d.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m2432P(this.f2448h)) {
            m2422F(this.f2448h, i10, 0, i11, 0, this.f2455o);
            measuredWidth = this.f2448h.getMeasuredWidth() + m2453s(this.f2448h);
            iMax = Math.max(iMax, this.f2448h.getMeasuredHeight() + m2454t(this.f2448h));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2448h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zM2533b ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (m2432P(this.f2441a)) {
            m2422F(this.f2441a, i10, iMax3, i11, 0, this.f2455o);
            measuredWidth2 = this.f2441a.getMeasuredWidth() + m2453s(this.f2441a);
            iMax = Math.max(iMax, this.f2441a.getMeasuredHeight() + m2454t(this.f2441a));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2441a.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i12] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (m2432P(this.f2449i)) {
            iArr = iArr2;
            iMax4 += m2421E(this.f2449i, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f2449i.getMeasuredHeight() + m2454t(this.f2449i));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2449i.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (m2432P(this.f2445e)) {
            iMax4 += m2421E(this.f2445e, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f2445e.getMeasuredHeight() + m2454t(this.f2445e));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2445e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((C0593g) childAt.getLayoutParams()).f2474b == 0 && m2432P(childAt)) {
                iMax4 += m2421E(childAt, i10, iMax4, i11, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + m2454t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i14 = iMax4;
        int i15 = this.f2458r + this.f2459s;
        int i16 = this.f2456p + this.f2457q;
        if (m2432P(this.f2442b)) {
            m2421E(this.f2442b, i10, i14 + i16, i11, i15, iArr);
            int measuredWidth3 = this.f2442b.getMeasuredWidth() + m2453s(this.f2442b);
            int measuredHeight2 = this.f2442b.getMeasuredHeight() + m2454t(this.f2442b);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f2442b.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            measuredHeight = 0;
        }
        if (m2432P(this.f2443c)) {
            iMax2 = Math.max(iMax2, m2421E(this.f2443c, i10, i14 + i16, i11, i15 + measuredHeight, iArr));
            measuredHeight += this.f2443c.getMeasuredHeight() + m2454t(this.f2443c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f2443c.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i14 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, (-16777216) & iCombineMeasuredStates2), m2431O() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        ActionMenuView actionMenuView = this.f2441a;
        C0536e c0536eM2315L = actionMenuView != null ? actionMenuView.m2315L() : null;
        int i10 = savedState.expandedMenuItemId;
        if (i10 != 0 && this.f2433M != null && c0536eM2315L != null && (menuItemFindItem = c0536eM2315L.findItem(i10)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.isOverflowOpen) {
            m2424H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        m2442h();
        this.f2460t.m2712f(i10 == 1);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0538g c0538g;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        C0592f c0592f = this.f2433M;
        if (c0592f != null && (c0538g = c0592f.f2472b) != null) {
            savedState.expandedMenuItemId = c0538g.getItemId();
        }
        savedState.isOverflowOpen = m2418B();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2422B = false;
        }
        if (!this.f2422B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f2422B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2422B = false;
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final int m2450p(int i10) {
        int layoutDirection = getLayoutDirection();
        int iM4300b = C0830t.m4300b(i10, layoutDirection) & 7;
        if (iM4300b == 1 || iM4300b == 3 || iM4300b == 5) {
            return iM4300b;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    /* JADX INFO: renamed from: q */
    public final int m2451q(View view, int i10) {
        C0593g c0593g = (C0593g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int iM2452r = m2452r(c0593g.f1892a);
        if (iM2452r == 48) {
            return getPaddingTop() - i11;
        }
        if (iM2452r == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0593g).bottomMargin) - i11;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((ViewGroup.MarginLayoutParams) c0593g).topMargin;
        if (iMax < i12) {
            iMax = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i14 = ((ViewGroup.MarginLayoutParams) c0593g).bottomMargin;
            if (i13 < i14) {
                iMax = Math.max(0, iMax - (i14 - i13));
            }
        }
        return paddingTop + iMax;
    }

    /* JADX INFO: renamed from: r */
    public final int m2452r(int i10) {
        int i11 = i10 & 112;
        return (i11 == 16 || i11 == 48 || i11 == 80) ? i11 : this.f2463w & 112;
    }

    @Override // androidx.core.view.InterfaceC0846x
    public void removeMenuProvider(InterfaceC0761c0 interfaceC0761c0) {
        this.f2427G.m3825j(interfaceC0761c0);
    }

    /* JADX INFO: renamed from: s */
    public final int m2453s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.f2439S != z10) {
            this.f2439S = z10;
            m2434R();
        }
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m2441g();
        }
        ImageButton imageButton = this.f2448h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m2441g();
            this.f2448h.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f2448h;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f2446f);
            }
        }
    }

    public void setCollapsible(boolean z10) {
        this.f2436P = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f2462v) {
            this.f2462v = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f2461u) {
            this.f2461u = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            m2443i();
            if (!m2460z(this.f2445e)) {
                m2437c(this.f2445e, true);
            }
        } else {
            ImageView imageView = this.f2445e;
            if (imageView != null && m2460z(imageView)) {
                removeView(this.f2445e);
                this.f2425E.remove(this.f2445e);
            }
        }
        ImageView imageView2 = this.f2445e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m2443i();
        }
        ImageView imageView = this.f2445e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m2446l();
        }
        ImageButton imageButton = this.f2444d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            C0601b1.m2515a(this.f2444d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m2446l();
            if (!m2460z(this.f2444d)) {
                m2437c(this.f2444d, true);
            }
        } else {
            ImageButton imageButton = this.f2444d;
            if (imageButton != null && m2460z(imageButton)) {
                removeView(this.f2444d);
                this.f2425E.remove(this.f2444d);
            }
        }
        ImageButton imageButton2 = this.f2444d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m2446l();
        this.f2444d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC0594h interfaceC0594h) {
        this.f2429I = interfaceC0594h;
    }

    public void setOverflowIcon(Drawable drawable) {
        m2444j();
        this.f2441a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f2451k != i10) {
            this.f2451k = i10;
            if (i10 == 0) {
                this.f2450j = getContext();
            } else {
                this.f2450j = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.f2443c;
        if (!zIsEmpty) {
            if (textView == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f2443c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f2443c.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f2453m;
                if (i10 != 0) {
                    this.f2443c.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f2421A;
                if (colorStateList != null) {
                    this.f2443c.setTextColor(colorStateList);
                }
            }
            if (!m2460z(this.f2443c)) {
                m2437c(this.f2443c, true);
            }
        } else if (textView != null && m2460z(textView)) {
            removeView(this.f2443c);
            this.f2425E.remove(this.f2443c);
        }
        TextView textView2 = this.f2443c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f2465y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f2421A = colorStateList;
        TextView textView = this.f2443c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.f2442b;
        if (!zIsEmpty) {
            if (textView == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f2442b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f2442b.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f2452l;
                if (i10 != 0) {
                    this.f2442b.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f2466z;
                if (colorStateList != null) {
                    this.f2442b.setTextColor(colorStateList);
                }
            }
            if (!m2460z(this.f2442b)) {
                m2437c(this.f2442b, true);
            }
        } else if (textView != null && m2460z(textView)) {
            removeView(this.f2442b);
            this.f2425E.remove(this.f2442b);
        }
        TextView textView2 = this.f2442b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f2464x = charSequence;
    }

    public void setTitleMarginBottom(int i10) {
        this.f2459s = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f2457q = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f2456p = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f2458r = i10;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f2466z = colorStateList;
        TextView textView = this.f2442b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: t */
    public final int m2454t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: u */
    public final int m2455u(List<View> list, int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int size = list.size();
        int i12 = 0;
        int measuredWidth = 0;
        while (i12 < size) {
            View view = list.get(i12);
            C0593g c0593g = (C0593g) view.getLayoutParams();
            int i13 = ((ViewGroup.MarginLayoutParams) c0593g).leftMargin - i10;
            int i14 = ((ViewGroup.MarginLayoutParams) c0593g).rightMargin - i11;
            int iMax = Math.max(0, i13);
            int iMax2 = Math.max(0, i14);
            int iMax3 = Math.max(0, -i13);
            int iMax4 = Math.max(0, -i14);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i12++;
            i11 = iMax4;
            i10 = iMax3;
        }
        return measuredWidth;
    }

    /* JADX INFO: renamed from: v */
    public boolean m2456v() {
        C0592f c0592f = this.f2433M;
        return (c0592f == null || c0592f.f2472b == null) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public boolean m2457w() {
        ActionMenuView actionMenuView = this.f2441a;
        return actionMenuView != null && actionMenuView.m2310F();
    }

    /* JADX INFO: renamed from: x */
    public void mo2458x(int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    /* JADX INFO: renamed from: y */
    public void m2459y() {
        Iterator<MenuItem> it = this.f2428H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        m2423G();
    }

    /* JADX INFO: renamed from: z */
    public final boolean m2460z(View view) {
        return view.getParent() == this || this.f2425E.contains(view);
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$g */
    public static class C0593g extends AbstractC0506a.a {

        /* JADX INFO: renamed from: b */
        public int f2474b;

        public C0593g(int i10, int i11) {
            super(i10, i11);
            this.f2474b = 0;
            this.f1892a = 8388627;
        }

        /* JADX INFO: renamed from: a */
        public void m2468a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public C0593g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2474b = 0;
        }

        public C0593g(C0593g c0593g) {
            super((AbstractC0506a.a) c0593g);
            this.f2474b = 0;
            this.f2474b = c0593g.f2474b;
        }

        public C0593g(AbstractC0506a.a aVar) {
            super(aVar);
            this.f2474b = 0;
        }

        public C0593g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2474b = 0;
            m2468a(marginLayoutParams);
        }

        public C0593g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2474b = 0;
        }
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0586a();
        int expandedMenuItemId;
        boolean isOverflowOpen;

        /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$SavedState$a */
        public class C0586a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.expandedMenuItemId = parcel.readInt();
            this.isOverflowOpen = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.expandedMenuItemId);
            parcel.writeInt(this.isOverflowOpen ? 1 : 0);
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(C14083a.m74069b(getContext(), i10));
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setLogo(int i10) {
        setLogo(C14083a.m74069b(getContext(), i10));
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(C14083a.m74069b(getContext(), i10));
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.toolbarStyle);
    }
}
