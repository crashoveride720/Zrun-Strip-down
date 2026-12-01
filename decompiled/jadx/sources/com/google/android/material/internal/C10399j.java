package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.C0538g;

/* JADX INFO: renamed from: com.google.android.material.internal.j */
/* JADX INFO: loaded from: classes4.dex */
public class C10399j extends C0536e {
    public C10399j(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.C0536e, android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        C0538g c0538g = (C0538g) mo2168a(i10, i11, i12, charSequence);
        C10401l c10401l = new C10401l(m2198w(), this, c0538g);
        c0538g.m2229x(c10401l);
        return c10401l;
    }
}
