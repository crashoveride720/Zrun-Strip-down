package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.C0646w0;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import com.artillery.ctc.uitls.MemoryConstants;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10409t;
import com.google.android.material.internal.C10412w;
import com.google.android.material.navigation.AbstractC10429e;
import com.google.android.material.navigation.NavigationBarView;
import gf.C13946b;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes4.dex */
public class BottomNavigationView extends NavigationBarView {

    /* JADX INFO: renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$a */
    public class C10299a implements C10412w.c {
        public C10299a() {
        }

        @Override // com.google.android.material.internal.C10412w.c
        /* JADX INFO: renamed from: a */
        public C0758b2 mo59804a(View view, C0758b2 c0758b2, C10412w.d dVar) {
            dVar.f63233d += c0758b2.m3869i();
            boolean z10 = C0762c1.m3952A(view) == 1;
            int iM3870j = c0758b2.m3870j();
            int iM3871k = c0758b2.m3871k();
            dVar.f63230a += z10 ? iM3871k : iM3870j;
            int i10 = dVar.f63232c;
            if (!z10) {
                iM3870j = iM3871k;
            }
            dVar.f63232c = i10 + iM3870j;
            dVar.m60794a(view);
            return c0758b2;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$b */
    @Deprecated
    public interface InterfaceC10300b extends NavigationBarView.InterfaceC10418b {
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$c */
    @Deprecated
    public interface InterfaceC10301c extends NavigationBarView.InterfaceC10419c {
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Context context2 = getContext();
        C0646w0 c0646w0M60773j = C10409t.m60773j(context2, attributeSet, R$styleable.BottomNavigationView, i10, i11, new int[0]);
        setItemHorizontalTranslationEnabled(c0646w0M60773j.m2776a(R$styleable.BottomNavigationView_itemHorizontalTranslationEnabled, true));
        if (c0646w0M60773j.m2794s(R$styleable.BottomNavigationView_android_minHeight)) {
            setMinimumHeight(c0646w0M60773j.m2781f(R$styleable.BottomNavigationView_android_minHeight, 0));
        }
        if (c0646w0M60773j.m2776a(R$styleable.BottomNavigationView_compatShadowEnabled, true) && m59803h()) {
            m59800e(context2);
        }
        c0646w0M60773j.m2796x();
        m59801f();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    /* JADX INFO: renamed from: c */
    public AbstractC10429e mo59799c(Context context) {
        return new C13946b(context);
    }

    /* JADX INFO: renamed from: e */
    public final void m59800e(Context context) {
        View view = new View(context);
        view.setBackgroundColor(C14715a.m76421b(context, R$color.design_bottom_navigation_shadow_color));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R$dimen.design_bottom_navigation_shadow_height)));
        addView(view);
    }

    /* JADX INFO: renamed from: f */
    public final void m59801f() {
        C10412w.m60783b(this, new C10299a());
    }

    /* JADX INFO: renamed from: g */
    public final int m59802g(int i10) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i10) == 1073741824 || suggestedMinimumHeight <= 0) {
            return i10;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), suggestedMinimumHeight + getPaddingTop() + getPaddingBottom()), MemoryConstants.f12967GB);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 5;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m59803h() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, m59802g(i11));
    }

    public void setItemHorizontalTranslationEnabled(boolean z10) {
        C13946b c13946b = (C13946b) getMenuView();
        if (c13946b.m73777n() != z10) {
            c13946b.setItemHorizontalTranslationEnabled(z10);
            getPresenter().mo2096i(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(InterfaceC10300b interfaceC10300b) {
        setOnItemReselectedListener(interfaceC10300b);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(InterfaceC10301c interfaceC10301c) {
        setOnItemSelectedListener(interfaceC10301c);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, R$style.Widget_Design_BottomNavigationView);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.bottomNavigationStyle);
    }
}
