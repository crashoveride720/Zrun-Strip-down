package com.baidu.navisdk.pronavi.util;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.util.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6380c {

    /* JADX INFO: renamed from: a */
    public static final C6380c f29443a = new C6380c();

    private C6380c() {
    }

    /* JADX INFO: renamed from: a */
    private final void m31119a(int i10, int i11, View view) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGViewUtils", "setViewMargin: " + i10 + ", " + i11 + ", " + view);
        }
        if (view == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGViewUtils", "setViewMargin: view == null");
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            if (i11 == 1) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams.leftMargin != i10) {
                    marginLayoutParams.leftMargin = i10;
                    view.requestLayout();
                    return;
                }
                return;
            }
            if (i11 == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams2.topMargin != i10) {
                    marginLayoutParams2.topMargin = i10;
                    view.requestLayout();
                    return;
                }
                return;
            }
            if (i11 == 3) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams3.rightMargin != i10) {
                    marginLayoutParams3.rightMargin = i10;
                    view.requestLayout();
                    return;
                }
                return;
            }
            if (i11 != 4) {
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams4.bottomMargin != i10) {
                marginLayoutParams4.bottomMargin = i10;
                view.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m31122b(View view, int i10) {
        m31119a(i10, 2, view);
    }

    /* JADX INFO: renamed from: a */
    public final void m31121a(View view, int i10) {
        m31119a(i10, 4, view);
    }

    /* JADX INFO: renamed from: a */
    public final Rect m31120a(View view) {
        Rect rect = new Rect();
        if (view != null) {
            view.getGlobalVisibleRect(rect);
        }
        return rect;
    }
}
