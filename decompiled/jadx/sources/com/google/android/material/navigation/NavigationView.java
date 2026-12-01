package com.google.android.material.navigation;

import ag.AbstractC0222p;
import ag.C0214h;
import ag.C0215i;
import ag.C0218l;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.R$attr;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.C0538g;
import androidx.appcompat.widget.C0646w0;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.view.C0830t;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.artillery.ctc.uitls.MemoryConstants;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10391b;
import com.google.android.material.internal.C10399j;
import com.google.android.material.internal.C10400k;
import com.google.android.material.internal.C10402m;
import com.google.android.material.internal.C10409t;
import com.google.android.material.internal.C10414y;
import com.zijun.voicelib.llm.LlmConfig;
import eg.C13368a;
import java.util.Objects;
import p269d.C12910b;
import p333ff.C13670a;
import p355h.C14083a;
import p371hf.C14315a;
import p400j.C14707g;
import p402j1.C14715a;
import p490n6.C16412h0;
import p579qf.C17664d;
import p614rp.C18248r0;
import p681vf.C19495c;
import p681vf.C19500h;
import p681vf.InterfaceC19494b;
import p731xf.C20156c;
import p757yf.C20665b;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationView extends C10402m implements InterfaceC19494b {

    /* JADX INFO: renamed from: w */
    public static final int[] f63248w = {R.attr.state_checked};

    /* JADX INFO: renamed from: x */
    public static final int[] f63249x = {-16842910};

    /* JADX INFO: renamed from: y */
    public static final int f63250y = R$style.Widget_Design_NavigationView;

    /* JADX INFO: renamed from: h */
    public final C10399j f63251h;

    /* JADX INFO: renamed from: i */
    public final C10400k f63252i;

    /* JADX INFO: renamed from: j */
    public final int f63253j;

    /* JADX INFO: renamed from: k */
    public final int[] f63254k;

    /* JADX INFO: renamed from: l */
    public MenuInflater f63255l;

    /* JADX INFO: renamed from: m */
    public ViewTreeObserver.OnGlobalLayoutListener f63256m;

    /* JADX INFO: renamed from: n */
    public boolean f63257n;

    /* JADX INFO: renamed from: o */
    public boolean f63258o;

    /* JADX INFO: renamed from: p */
    public int f63259p;

    /* JADX INFO: renamed from: q */
    public final boolean f63260q;

    /* JADX INFO: renamed from: r */
    public final int f63261r;

    /* JADX INFO: renamed from: s */
    public final AbstractC0222p f63262s;

    /* JADX INFO: renamed from: t */
    public final C19500h f63263t;

    /* JADX INFO: renamed from: u */
    public final C19495c f63264u;

    /* JADX INFO: renamed from: v */
    public final DrawerLayout.InterfaceC0908e f63265v;

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$a */
    public class C10421a extends DrawerLayout.AbstractC0910g {
        public C10421a() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC0908e
        /* JADX INFO: renamed from: a */
        public void mo4628a(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                final C19495c c19495c = navigationView.f63264u;
                Objects.requireNonNull(c19495c);
                view.post(new Runnable() { // from class: com.google.android.material.navigation.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        c19495c.m93657e();
                    }
                });
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.InterfaceC0908e
        /* JADX INFO: renamed from: b */
        public void mo4629b(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                navigationView.f63264u.m93658f();
                NavigationView.this.m60824s();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$b */
    public class C10422b implements C0536e.a {
        public C10422b() {
        }

        @Override // androidx.appcompat.view.menu.C0536e.a
        /* JADX INFO: renamed from: a */
        public boolean mo1835a(C0536e c0536e, MenuItem menuItem) {
            NavigationView.this.getClass();
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0536e.a
        /* JADX INFO: renamed from: b */
        public void mo1838b(C0536e c0536e) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$c */
    public class ViewTreeObserverOnGlobalLayoutListenerC10423c implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC10423c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.f63254k);
            boolean z10 = true;
            boolean z11 = NavigationView.this.f63254k[1] == 0;
            NavigationView.this.f63252i.m60678E(z11);
            NavigationView navigationView2 = NavigationView.this;
            navigationView2.setDrawTopInsetForeground(z11 && navigationView2.m60823r());
            NavigationView.this.setDrawLeftInsetForeground(NavigationView.this.f63254k[0] == 0 || NavigationView.this.f63254k[0] + NavigationView.this.getWidth() == 0);
            Activity activityM60654a = C10391b.m60654a(NavigationView.this.getContext());
            if (activityM60654a != null) {
                Rect rectM60796a = C10414y.m60796a(activityM60654a);
                boolean z12 = rectM60796a.height() - NavigationView.this.getHeight() == NavigationView.this.f63254k[1];
                boolean z13 = Color.alpha(activityM60654a.getWindow().getNavigationBarColor()) != 0;
                NavigationView navigationView3 = NavigationView.this;
                navigationView3.setDrawBottomInsetForeground(z12 && z13 && navigationView3.m60822q());
                if (rectM60796a.width() != NavigationView.this.f63254k[0] && rectM60796a.width() - NavigationView.this.getWidth() != NavigationView.this.f63254k[0]) {
                    z10 = false;
                }
                NavigationView.this.setDrawRightInsetForeground(z10);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$d */
    public interface InterfaceC10424d {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationView(Context context, AttributeSet attributeSet, int i10) {
        int i11;
        int i12;
        int i13 = f63250y;
        super(C13368a.m71801c(context, attributeSet, i10, i13), attributeSet, i10);
        C10400k c10400k = new C10400k();
        this.f63252i = c10400k;
        this.f63254k = new int[2];
        this.f63257n = true;
        this.f63258o = true;
        this.f63259p = 0;
        this.f63262s = AbstractC0222p.m1129a(this);
        this.f63263t = new C19500h(this);
        this.f63264u = new C19495c(this);
        this.f63265v = new C10421a();
        Context context2 = getContext();
        C10399j c10399j = new C10399j(context2);
        this.f63251h = c10399j;
        C0646w0 c0646w0M60773j = C10409t.m60773j(context2, attributeSet, R$styleable.NavigationView, i10, i13, new int[0]);
        if (c0646w0M60773j.m2794s(R$styleable.NavigationView_android_background)) {
            C0762c1.m4027s0(this, c0646w0M60773j.m2782g(R$styleable.NavigationView_android_background));
        }
        int iM2781f = c0646w0M60773j.m2781f(R$styleable.NavigationView_drawerLayoutCornerSize, 0);
        this.f63259p = iM2781f;
        this.f63260q = iM2781f == 0;
        this.f63261r = getResources().getDimensionPixelSize(R$dimen.m3_navigation_drawer_layout_corner_size);
        Drawable background = getBackground();
        ColorStateList colorStateListM86213f = C17664d.m86213f(background);
        if (background == null || colorStateListM86213f != null) {
            C0214h c0214h = new C0214h(C0218l.m1013e(context2, attributeSet, i10, i13).m1053m());
            if (colorStateListM86213f != null) {
                c0214h.m966b0(colorStateListM86213f);
            }
            c0214h.m956Q(context2);
            C0762c1.m4027s0(this, c0214h);
        }
        if (c0646w0M60773j.m2794s(R$styleable.NavigationView_elevation)) {
            setElevation(c0646w0M60773j.m2781f(R$styleable.NavigationView_elevation, 0));
        }
        setFitsSystemWindows(c0646w0M60773j.m2776a(R$styleable.NavigationView_android_fitsSystemWindows, false));
        this.f63253j = c0646w0M60773j.m2781f(R$styleable.NavigationView_android_maxWidth, 0);
        ColorStateList colorStateListM2778c = c0646w0M60773j.m2794s(R$styleable.NavigationView_subheaderColor) ? c0646w0M60773j.m2778c(R$styleable.NavigationView_subheaderColor) : null;
        int iM2789n = c0646w0M60773j.m2794s(R$styleable.NavigationView_subheaderTextAppearance) ? c0646w0M60773j.m2789n(R$styleable.NavigationView_subheaderTextAppearance, 0) : 0;
        if (iM2789n == 0 && colorStateListM2778c == null) {
            colorStateListM2778c = m60816k(R.attr.textColorSecondary);
        }
        ColorStateList colorStateListM2778c2 = c0646w0M60773j.m2794s(R$styleable.NavigationView_itemIconTint) ? c0646w0M60773j.m2778c(R$styleable.NavigationView_itemIconTint) : m60816k(R.attr.textColorSecondary);
        int iM2789n2 = c0646w0M60773j.m2794s(R$styleable.NavigationView_itemTextAppearance) ? c0646w0M60773j.m2789n(R$styleable.NavigationView_itemTextAppearance, 0) : 0;
        boolean zM2776a = c0646w0M60773j.m2776a(R$styleable.NavigationView_itemTextAppearanceActiveBoldEnabled, true);
        if (c0646w0M60773j.m2794s(R$styleable.NavigationView_itemIconSize)) {
            setItemIconSize(c0646w0M60773j.m2781f(R$styleable.NavigationView_itemIconSize, 0));
        }
        ColorStateList colorStateListM2778c3 = c0646w0M60773j.m2794s(R$styleable.NavigationView_itemTextColor) ? c0646w0M60773j.m2778c(R$styleable.NavigationView_itemTextColor) : null;
        if (iM2789n2 == 0 && colorStateListM2778c3 == null) {
            colorStateListM2778c3 = m60816k(R.attr.textColorPrimary);
        }
        Drawable drawableM2782g = c0646w0M60773j.m2782g(R$styleable.NavigationView_itemBackground);
        if (drawableM2782g == null && m60819n(c0646w0M60773j)) {
            drawableM2782g = m60817l(c0646w0M60773j);
            ColorStateList colorStateListM95362b = C20156c.m95362b(context2, c0646w0M60773j, R$styleable.NavigationView_itemRippleColor);
            if (colorStateListM95362b != null) {
                c10400k.m60684K(new RippleDrawable(C20665b.m97269d(colorStateListM95362b), null, m60818m(c0646w0M60773j, null)));
            }
        }
        if (c0646w0M60773j.m2794s(R$styleable.NavigationView_itemHorizontalPadding)) {
            i11 = 0;
            setItemHorizontalPadding(c0646w0M60773j.m2781f(R$styleable.NavigationView_itemHorizontalPadding, 0));
        } else {
            i11 = 0;
        }
        if (c0646w0M60773j.m2794s(R$styleable.NavigationView_itemVerticalPadding)) {
            setItemVerticalPadding(c0646w0M60773j.m2781f(R$styleable.NavigationView_itemVerticalPadding, i11));
        }
        setDividerInsetStart(c0646w0M60773j.m2781f(R$styleable.NavigationView_dividerInsetStart, i11));
        setDividerInsetEnd(c0646w0M60773j.m2781f(R$styleable.NavigationView_dividerInsetEnd, i11));
        setSubheaderInsetStart(c0646w0M60773j.m2781f(R$styleable.NavigationView_subheaderInsetStart, i11));
        setSubheaderInsetEnd(c0646w0M60773j.m2781f(R$styleable.NavigationView_subheaderInsetEnd, i11));
        setTopInsetScrimEnabled(c0646w0M60773j.m2776a(R$styleable.NavigationView_topInsetScrimEnabled, this.f63257n));
        setBottomInsetScrimEnabled(c0646w0M60773j.m2776a(R$styleable.NavigationView_bottomInsetScrimEnabled, this.f63258o));
        int iM2781f2 = c0646w0M60773j.m2781f(R$styleable.NavigationView_itemIconPadding, i11);
        setItemMaxLines(c0646w0M60773j.m2786k(R$styleable.NavigationView_itemMaxLines, 1));
        c10399j.mo2164W(new C10422b());
        c10400k.m60682I(1);
        c10400k.mo2098l(context2, c10399j);
        if (iM2789n != 0) {
            c10400k.m60698Y(iM2789n);
        }
        c10400k.m60695V(colorStateListM2778c);
        c10400k.m60688O(colorStateListM2778c2);
        c10400k.m60694U(getOverScrollMode());
        if (iM2789n2 != 0) {
            c10400k.m60690Q(iM2789n2);
        }
        c10400k.m60691R(zM2776a);
        c10400k.m60692S(colorStateListM2778c3);
        c10400k.m60683J(drawableM2782g);
        c10400k.m60686M(iM2781f2);
        c10399j.m2170b(c10400k);
        addView((View) c10400k.m60715z(this));
        if (c0646w0M60773j.m2794s(R$styleable.NavigationView_menu)) {
            i12 = 0;
            m60821p(c0646w0M60773j.m2789n(R$styleable.NavigationView_menu, 0));
        } else {
            i12 = 0;
        }
        if (c0646w0M60773j.m2794s(R$styleable.NavigationView_headerLayout)) {
            m60820o(c0646w0M60773j.m2789n(R$styleable.NavigationView_headerLayout, i12));
        }
        c0646w0M60773j.m2796x();
        m60827v();
    }

    private MenuInflater getMenuInflater() {
        if (this.f63255l == null) {
            this.f63255l = new C14707g(getContext());
        }
        return this.f63255l;
    }

    /* JADX INFO: renamed from: k */
    private ColorStateList m60816k(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListM74068a = C14083a.m74068a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(R$attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.data;
        int defaultColor = colorStateListM74068a.getDefaultColor();
        int[] iArr = f63249x;
        return new ColorStateList(new int[][]{iArr, f63248w, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateListM74068a.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: a */
    public void mo59850a(C12910b c12910b) {
        this.f63263t.m93677l(c12910b, ((DrawerLayout.C0909f) m60826u().second).f3999a);
        if (this.f63260q) {
            this.f63259p = C13670a.m72988c(0, this.f63261r, this.f63263t.m93648a(c12910b.m69753a()));
            m60825t(getWidth(), getHeight());
        }
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: b */
    public void mo59852b() {
        m60826u();
        this.f63263t.m93671f();
        m60824s();
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: c */
    public void mo59855c() {
        Pair<DrawerLayout, DrawerLayout.C0909f> pairM60826u = m60826u();
        DrawerLayout drawerLayout = (DrawerLayout) pairM60826u.first;
        C12910b c12910bM93650c = this.f63263t.m93650c();
        if (c12910bM93650c == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.m4602d(this);
            return;
        }
        this.f63263t.m93673h(c12910bM93650c, ((DrawerLayout.C0909f) pairM60826u.second).f3999a, C10426b.m60832b(drawerLayout, this), C10426b.m60833c(drawerLayout));
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: d */
    public void mo59858d(C12910b c12910b) {
        m60826u();
        this.f63263t.m93675j(c12910b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.f63262s.m1133e(canvas, new C14315a.a() { // from class: com.google.android.material.navigation.f
            @Override // p371hf.C14315a.a
            /* JADX INFO: renamed from: a */
            public final void mo60874a(Canvas canvas2) {
                super/*android.view.View*/.dispatchDraw(canvas2);
            }
        });
    }

    @Override // com.google.android.material.internal.C10402m
    /* JADX INFO: renamed from: e */
    public void mo60734e(C0758b2 c0758b2) {
        this.f63252i.m60702m(c0758b2);
    }

    public C19500h getBackHelper() {
        return this.f63263t;
    }

    public MenuItem getCheckedItem() {
        return this.f63252i.m60703n();
    }

    public int getDividerInsetEnd() {
        return this.f63252i.m60704o();
    }

    public int getDividerInsetStart() {
        return this.f63252i.m60705p();
    }

    public int getHeaderCount() {
        return this.f63252i.m60706q();
    }

    public View getHeaderView(int i10) {
        return this.f63252i.m60707r(i10);
    }

    public Drawable getItemBackground() {
        return this.f63252i.m60708s();
    }

    public int getItemHorizontalPadding() {
        return this.f63252i.m60709t();
    }

    public int getItemIconPadding() {
        return this.f63252i.m60710u();
    }

    public ColorStateList getItemIconTintList() {
        return this.f63252i.m60713x();
    }

    public int getItemMaxLines() {
        return this.f63252i.m60711v();
    }

    public ColorStateList getItemTextColor() {
        return this.f63252i.m60712w();
    }

    public int getItemVerticalPadding() {
        return this.f63252i.m60714y();
    }

    public Menu getMenu() {
        return this.f63251h;
    }

    public int getSubheaderInsetEnd() {
        return this.f63252i.m60674A();
    }

    public int getSubheaderInsetStart() {
        return this.f63252i.m60675B();
    }

    /* JADX INFO: renamed from: l */
    public final Drawable m60817l(C0646w0 c0646w0) {
        return m60818m(c0646w0, C20156c.m95362b(getContext(), c0646w0, R$styleable.NavigationView_itemShapeFillColor));
    }

    /* JADX INFO: renamed from: m */
    public final Drawable m60818m(C0646w0 c0646w0, ColorStateList colorStateList) {
        C0214h c0214h = new C0214h(C0218l.m1010b(getContext(), c0646w0.m2789n(R$styleable.NavigationView_itemShapeAppearance, 0), c0646w0.m2789n(R$styleable.NavigationView_itemShapeAppearanceOverlay, 0)).m1053m());
        c0214h.m966b0(colorStateList);
        return new InsetDrawable((Drawable) c0214h, c0646w0.m2781f(R$styleable.NavigationView_itemShapeInsetStart, 0), c0646w0.m2781f(R$styleable.NavigationView_itemShapeInsetTop, 0), c0646w0.m2781f(R$styleable.NavigationView_itemShapeInsetEnd, 0), c0646w0.m2781f(R$styleable.NavigationView_itemShapeInsetBottom, 0));
    }

    /* JADX INFO: renamed from: n */
    public final boolean m60819n(C0646w0 c0646w0) {
        return c0646w0.m2794s(R$styleable.NavigationView_itemShapeAppearance) || c0646w0.m2794s(R$styleable.NavigationView_itemShapeAppearanceOverlay);
    }

    /* JADX INFO: renamed from: o */
    public View m60820o(int i10) {
        return this.f63252i.m60677D(i10);
    }

    @Override // com.google.android.material.internal.C10402m, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0215i.m1006e(this);
        ViewParent parent = getParent();
        if ((parent instanceof DrawerLayout) && this.f63264u.m93654b()) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            drawerLayout.m4589F(this.f63265v);
            drawerLayout.m4599a(this.f63265v);
            if (drawerLayout.m4619x(this)) {
                this.f63264u.m93657e();
            }
        }
    }

    @Override // com.google.android.material.internal.C10402m, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f63256m);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            ((DrawerLayout) parent).m4589F(this.f63265v);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), this.f63253j), MemoryConstants.f12967GB);
        } else if (mode == 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(this.f63253j, MemoryConstants.f12967GB);
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f63251h.m2161T(savedState.menuState);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.menuState = bundle;
        this.f63251h.m2163V(bundle);
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        m60825t(i10, i11);
    }

    /* JADX INFO: renamed from: p */
    public void m60821p(int i10) {
        this.f63252i.m60699Z(true);
        getMenuInflater().inflate(i10, this.f63251h);
        this.f63252i.m60699Z(false);
        this.f63252i.mo2096i(false);
    }

    /* JADX INFO: renamed from: q */
    public boolean m60822q() {
        return this.f63258o;
    }

    /* JADX INFO: renamed from: r */
    public boolean m60823r() {
        return this.f63257n;
    }

    /* JADX INFO: renamed from: s */
    public final void m60824s() {
        if (!this.f63260q || this.f63259p == 0) {
            return;
        }
        this.f63259p = 0;
        m60825t(getWidth(), getHeight());
    }

    public void setBottomInsetScrimEnabled(boolean z10) {
        this.f63258o = z10;
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f63251h.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.f63252i.m60679F((C0538g) menuItemFindItem);
        } else {
            C16412h0.m82600a("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
        }
    }

    public void setDividerInsetEnd(int i10) {
        this.f63252i.m60680G(i10);
    }

    public void setDividerInsetStart(int i10) {
        this.f63252i.m60681H(i10);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C0215i.m1005d(this, f10);
    }

    public void setForceCompatClippingEnabled(boolean z10) {
        this.f63262s.m1136h(this, z10);
    }

    public void setItemBackground(Drawable drawable) {
        this.f63252i.m60683J(drawable);
    }

    public void setItemBackgroundResource(int i10) {
        setItemBackground(C14715a.m76423d(getContext(), i10));
    }

    public void setItemHorizontalPadding(int i10) {
        this.f63252i.m60685L(i10);
    }

    public void setItemHorizontalPaddingResource(int i10) {
        this.f63252i.m60685L(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconPadding(int i10) {
        this.f63252i.m60686M(i10);
    }

    public void setItemIconPaddingResource(int i10) {
        this.f63252i.m60686M(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconSize(int i10) {
        this.f63252i.m60687N(i10);
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f63252i.m60688O(colorStateList);
    }

    public void setItemMaxLines(int i10) {
        this.f63252i.m60689P(i10);
    }

    public void setItemTextAppearance(int i10) {
        this.f63252i.m60690Q(i10);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.f63252i.m60691R(z10);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f63252i.m60692S(colorStateList);
    }

    public void setItemVerticalPadding(int i10) {
        this.f63252i.m60693T(i10);
    }

    public void setItemVerticalPaddingResource(int i10) {
        this.f63252i.m60693T(getResources().getDimensionPixelSize(i10));
    }

    public void setNavigationItemSelectedListener(InterfaceC10424d interfaceC10424d) {
    }

    @Override // android.view.View
    public void setOverScrollMode(int i10) {
        super.setOverScrollMode(i10);
        C10400k c10400k = this.f63252i;
        if (c10400k != null) {
            c10400k.m60694U(i10);
        }
    }

    public void setSubheaderInsetEnd(int i10) {
        this.f63252i.m60696W(i10);
    }

    public void setSubheaderInsetStart(int i10) {
        this.f63252i.m60697X(i10);
    }

    public void setTopInsetScrimEnabled(boolean z10) {
        this.f63257n = z10;
    }

    /* JADX INFO: renamed from: t */
    public final void m60825t(int i10, int i11) {
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof DrawerLayout.C0909f)) {
            if ((this.f63259p > 0 || this.f63260q) && (getBackground() instanceof C0214h)) {
                boolean z10 = C0830t.m4300b(((DrawerLayout.C0909f) getLayoutParams()).f3999a, C0762c1.m3952A(this)) == 3;
                C0214h c0214h = (C0214h) getBackground();
                C0218l.b bVarM1054o = c0214h.m944E().m1030v().m1054o(this.f63259p);
                if (z10) {
                    bVarM1054o.m1047A(LlmConfig.TEMPERATURE_MIN);
                    bVarM1054o.m1058s(LlmConfig.TEMPERATURE_MIN);
                } else {
                    bVarM1054o.m1051E(LlmConfig.TEMPERATURE_MIN);
                    bVarM1054o.m1062w(LlmConfig.TEMPERATURE_MIN);
                }
                C0218l c0218lM1053m = bVarM1054o.m1053m();
                c0214h.setShapeAppearanceModel(c0218lM1053m);
                this.f63262s.m1135g(this, c0218lM1053m);
                this.f63262s.m1134f(this, new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, i10, i11));
                this.f63262s.m1137i(this, true);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final Pair<DrawerLayout, DrawerLayout.C0909f> m60826u() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof DrawerLayout.C0909f)) {
            return new Pair<>((DrawerLayout) parent, (DrawerLayout.C0909f) layoutParams);
        }
        C18248r0.m88772a("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final void m60827v() {
        this.f63256m = new ViewTreeObserverOnGlobalLayoutListenerC10423c();
        getViewTreeObserver().addOnGlobalLayoutListener(this.f63256m);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10420a();
        public Bundle menuState;

        /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$SavedState$a */
        public class C10420a implements Parcelable.ClassLoaderCreator<SavedState> {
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
            this.menuState = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.menuState);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public void setCheckedItem(int i10) {
        MenuItem menuItemFindItem = this.f63251h.findItem(i10);
        if (menuItemFindItem != null) {
            this.f63252i.m60679F((C0538g) menuItemFindItem);
        }
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.R$attr.navigationViewStyle);
    }

    public NavigationView(Context context) {
        this(context, null);
    }
}
