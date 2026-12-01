package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.C0538g;

/* JADX INFO: renamed from: com.google.android.material.navigation.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C10428d extends C0536e {

    /* JADX INFO: renamed from: B */
    public final Class<?> f63313B;

    /* JADX INFO: renamed from: C */
    public final int f63314C;

    public C10428d(Context context, Class<?> cls, int i10) {
        super(context);
        this.f63313B = cls;
        this.f63314C = i10;
    }

    @Override // androidx.appcompat.view.menu.C0536e
    /* JADX INFO: renamed from: a */
    public MenuItem mo2168a(int i10, int i11, int i12, CharSequence charSequence) {
        if (size() + 1 <= this.f63314C) {
            m2185i0();
            MenuItem menuItemMo2168a = super.mo2168a(i10, i11, i12, charSequence);
            if (menuItemMo2168a instanceof C0538g) {
                ((C0538g) menuItemMo2168a).m2225t(true);
            }
            m2183h0();
            return menuItemMo2168a;
        }
        String simpleName = this.f63313B.getSimpleName();
        throw new IllegalArgumentException("Maximum number of items supported by " + simpleName + " is " + this.f63314C + ". Limit can be checked with " + simpleName + "#getMaxItemCount()");
    }

    @Override // androidx.appcompat.view.menu.C0536e, android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f63313B.getSimpleName().concat(" does not support submenus"));
    }
}
