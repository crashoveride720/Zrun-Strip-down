package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: com.google.android.material.appbar.c */
/* JADX INFO: loaded from: classes4.dex */
public class C10276c<V extends View> extends CoordinatorLayout.AbstractC0734c<V> {

    /* JADX INFO: renamed from: a */
    public C10277d f62306a;

    /* JADX INFO: renamed from: b */
    public int f62307b;

    /* JADX INFO: renamed from: c */
    public int f62308c;

    public C10276c() {
        this.f62307b = 0;
        this.f62308c = 0;
    }

    /* JADX INFO: renamed from: I */
    public int mo59577I() {
        C10277d c10277d = this.f62306a;
        if (c10277d != null) {
            return c10277d.m59614b();
        }
        return 0;
    }

    /* JADX INFO: renamed from: J */
    public void mo59607J(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        coordinatorLayout.m3664C(v10, i10);
    }

    /* JADX INFO: renamed from: K */
    public boolean mo59578K(int i10) {
        C10277d c10277d = this.f62306a;
        if (c10277d != null) {
            return c10277d.m59617e(i10);
        }
        this.f62307b = i10;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: p */
    public boolean mo3722p(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        mo59607J(coordinatorLayout, v10, i10);
        if (this.f62306a == null) {
            this.f62306a = new C10277d(v10);
        }
        this.f62306a.m59615c();
        this.f62306a.m59613a();
        int i11 = this.f62307b;
        if (i11 != 0) {
            this.f62306a.m59617e(i11);
            this.f62307b = 0;
        }
        int i12 = this.f62308c;
        if (i12 == 0) {
            return true;
        }
        this.f62306a.m59616d(i12);
        this.f62308c = 0;
        return true;
    }

    public C10276c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62307b = 0;
        this.f62308c = 0;
    }
}
