package com.zijun.baidu.base;

import android.view.View;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.view.InterfaceC0795k0;
import com.zijun.baidu.base.NavBarInsetKt;

/* JADX INFO: loaded from: classes5.dex */
public final class NavBarInsetKt {
    /* JADX INFO: renamed from: a */
    public static C0758b2 m66756a(int i10, View view, C0758b2 c0758b2) {
        view.getClass();
        c0758b2.getClass();
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10 + c0758b2.m3866f(C0758b2.l.m3926e()).f83547d);
        return c0758b2;
    }

    public static final void applyNavBarInset(View view) {
        view.getClass();
        final int paddingBottom = view.getPaddingBottom();
        C0762c1.m3955B0(view, new InterfaceC0795k0() { // from class: kk.a
            @Override // androidx.core.view.InterfaceC0795k0
            public final C0758b2 onApplyWindowInsets(View view2, C0758b2 c0758b2) {
                return NavBarInsetKt.m66756a(paddingBottom, view2, c0758b2);
            }
        });
    }
}
