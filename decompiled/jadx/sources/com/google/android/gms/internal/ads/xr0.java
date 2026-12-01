package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.C8690k;

/* JADX INFO: loaded from: classes4.dex */
public final class xr0 {

    /* JADX INFO: renamed from: a */
    public final Context f59854a;

    /* JADX INFO: renamed from: b */
    public final is0 f59855b;

    /* JADX INFO: renamed from: c */
    public final ViewGroup f59856c;

    /* JADX INFO: renamed from: d */
    public final j22 f59857d;

    /* JADX INFO: renamed from: e */
    public wr0 f59858e;

    public xr0(Context context, ViewGroup viewGroup, sv0 sv0Var, j22 j22Var) {
        this.f59854a = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f59856c = viewGroup;
        this.f59855b = sv0Var;
        this.f59858e = null;
        this.f59857d = j22Var;
    }

    /* JADX INFO: renamed from: a */
    public final Integer m57951a() {
        wr0 wr0Var = this.f59858e;
        if (wr0Var != null) {
            return wr0Var.m57570t();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m57952b(int i10, int i11, int i12, int i13) {
        C8690k.m45793e("The underlay may only be modified from the UI thread.");
        wr0 wr0Var = this.f59858e;
        if (wr0Var != null) {
            wr0Var.m57572v(i10, i11, i12, i13);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m57953c(int i10, int i11, int i12, int i13, int i14, boolean z10, hs0 hs0Var) {
        if (this.f59858e != null) {
            return;
        }
        is0 is0Var = this.f59855b;
        i40.m50581a(is0Var.mo50854N0().m54106c(), is0Var.mo50852L0(), "vpr2");
        wr0 wr0Var = new wr0(this.f59854a, is0Var, i14, z10, is0Var.mo50854N0().m54106c(), hs0Var, this.f59857d);
        this.f59858e = wr0Var;
        this.f59856c.addView(wr0Var, 0, new ViewGroup.LayoutParams(-1, -1));
        this.f59858e.m57572v(i10, i11, i12, i13);
        is0Var.mo50846D0(false);
    }

    /* JADX INFO: renamed from: d */
    public final wr0 m57954d() {
        return this.f59858e;
    }

    /* JADX INFO: renamed from: e */
    public final void m57955e() {
        C8690k.m45793e("onPause must be called from the UI thread.");
        wr0 wr0Var = this.f59858e;
        if (wr0Var != null) {
            wr0Var.m57576z();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m57956f() {
        C8690k.m45793e("onDestroy must be called from the UI thread.");
        wr0 wr0Var = this.f59858e;
        if (wr0Var != null) {
            wr0Var.m57562h();
            this.f59856c.removeView(this.f59858e);
            this.f59858e = null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m57957g(int i10) {
        wr0 wr0Var = this.f59858e;
        if (wr0Var != null) {
            wr0Var.m57571u(i10);
        }
    }
}
