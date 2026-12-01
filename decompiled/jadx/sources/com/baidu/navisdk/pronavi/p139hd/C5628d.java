package com.baidu.navisdk.pronavi.p139hd;

import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.util.C6380c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.hd.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5628d {

    /* JADX INFO: renamed from: a */
    public static final C5628d f27281a = new C5628d();

    private C5628d() {
    }

    /* JADX INFO: renamed from: a */
    public final void m27466a(View view, int i10, int i11) {
        boolean z10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDAnimatorUtil", "setLandViewMarginLeftRight: " + i10 + ':' + i11 + "-->" + view);
        }
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        boolean z11 = true;
        if (marginLayoutParams.leftMargin != i10) {
            marginLayoutParams.leftMargin = i10;
            z10 = true;
        } else {
            z10 = false;
        }
        if (marginLayoutParams.rightMargin != i11) {
            marginLayoutParams.rightMargin = i11;
        } else {
            z11 = z10;
        }
        if (z11) {
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27467a(View view, boolean z10, int i10, int i11) {
        if (view == null) {
            return;
        }
        C6380c.f29443a.m31121a(view, (z10 ? C7050b.m37584b(true) : 0) + i10 + i11);
    }

    /* JADX INFO: renamed from: a */
    public final void m27465a(View view, int i10) {
        C6380c.f29443a.m31121a(view, i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m27468a(View view, boolean z10, int i10, int i11, boolean z11) {
        if (i10 != 0 || z11) {
            if (z10) {
                if (i10 == 2) {
                    C6380c.f29443a.m31121a(view, i11);
                    return;
                } else if (i10 != 3) {
                    C6380c.f29443a.m31121a(view, 0);
                    return;
                } else {
                    C6380c.f29443a.m31121a(view, 0);
                    return;
                }
            }
            if (i10 == 2) {
                m27466a(view, C7050b.m37607o(), i11);
            } else if (i10 != 3) {
                m27466a(view, C7050b.m37596e(), 0);
            } else {
                int iM37598f = C7050b.m37598f();
                m27466a(view, C7050b.m37607o() + iM37598f, iM37598f);
            }
        }
    }
}
