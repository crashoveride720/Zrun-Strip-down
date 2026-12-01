package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class cu5 {

    /* JADX INFO: renamed from: a */
    public final Context f45544a;

    /* JADX INFO: renamed from: b */
    public final qq5 f45545b = qq5.f55109g;

    /* JADX INFO: renamed from: c */
    public boolean f45546c;

    /* JADX INFO: renamed from: d */
    public bu5 f45547d;

    /* JADX INFO: renamed from: e */
    public sr5 f45548e;

    /* JADX INFO: renamed from: f */
    public eu5 f45549f;

    /* JADX INFO: renamed from: g */
    public zt5 f45550g;

    public cu5(Context context) {
        this.f45544a = context;
    }

    /* JADX INFO: renamed from: a */
    public final ku5 m47950a() {
        g64.m49637h(!this.f45546c);
        this.f45546c = true;
        if (this.f45549f == null) {
            this.f45549f = new eu5(new xy0[0]);
        }
        sr5 sr5Var = this.f45548e;
        zt5 zt5Var = this.f45550g;
        if (sr5Var == null) {
            if (zt5Var == null) {
                this.f45550g = new zt5(this.f45544a);
            }
            if (this.f45547d == null) {
                this.f45547d = bu5.f44739a;
            }
            Context context = this.f45544a;
            st5 st5Var = new st5(context);
            st5Var.m55839b(context != null ? null : this.f45545b);
            st5Var.m55843f(this.f45550g);
            st5Var.m55838a(this.f45547d);
            this.f45548e = st5Var.m55840c();
        } else {
            g64.m49637h(zt5Var == null);
            g64.m49637h(this.f45547d == null);
        }
        return new ku5(this, null);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context m47951b() {
        return this.f45544a;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ sr5 m47952c() {
        return this.f45548e;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ eu5 m47953d() {
        return this.f45549f;
    }
}
