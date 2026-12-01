package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.C0762c1;

/* JADX INFO: renamed from: com.google.android.material.appbar.d */
/* JADX INFO: loaded from: classes4.dex */
public class C10277d {

    /* JADX INFO: renamed from: a */
    public final View f62309a;

    /* JADX INFO: renamed from: b */
    public int f62310b;

    /* JADX INFO: renamed from: c */
    public int f62311c;

    /* JADX INFO: renamed from: d */
    public int f62312d;

    /* JADX INFO: renamed from: e */
    public int f62313e;

    /* JADX INFO: renamed from: f */
    public boolean f62314f = true;

    /* JADX INFO: renamed from: g */
    public boolean f62315g = true;

    public C10277d(View view) {
        this.f62309a = view;
    }

    /* JADX INFO: renamed from: a */
    public void m59613a() {
        View view = this.f62309a;
        C0762c1.m3989Z(view, this.f62312d - (view.getTop() - this.f62310b));
        View view2 = this.f62309a;
        C0762c1.m3988Y(view2, this.f62313e - (view2.getLeft() - this.f62311c));
    }

    /* JADX INFO: renamed from: b */
    public int m59614b() {
        return this.f62312d;
    }

    /* JADX INFO: renamed from: c */
    public void m59615c() {
        this.f62310b = this.f62309a.getTop();
        this.f62311c = this.f62309a.getLeft();
    }

    /* JADX INFO: renamed from: d */
    public boolean m59616d(int i10) {
        if (!this.f62315g || this.f62313e == i10) {
            return false;
        }
        this.f62313e = i10;
        m59613a();
        return true;
    }

    /* JADX INFO: renamed from: e */
    public boolean m59617e(int i10) {
        if (!this.f62314f || this.f62312d == i10) {
            return false;
        }
        this.f62312d = i10;
        m59613a();
        return true;
    }
}
