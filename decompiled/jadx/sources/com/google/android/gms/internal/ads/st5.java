package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class st5 {

    /* JADX INFO: renamed from: a */
    public final Context f56595a;

    /* JADX INFO: renamed from: b */
    public bu5 f56596b;

    /* JADX INFO: renamed from: c */
    public qq5 f56597c;

    /* JADX INFO: renamed from: d */
    public zt5 f56598d;

    public st5(Context context) {
        this.f56595a = context != null ? context.getApplicationContext() : null;
        this.f56596b = bu5.f44739a;
        if (context == null) {
            this.f56597c = qq5.f55109g;
        }
    }

    /* JADX INFO: renamed from: a */
    public final st5 m55838a(bu5 bu5Var) {
        this.f56596b = bu5Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final st5 m55839b(qq5 qq5Var) {
        if (this.f56595a == null) {
            this.f56597c = qq5Var;
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final ut5 m55840c() {
        if (this.f56598d == null) {
            this.f56598d = new zt5(this.f56595a);
        }
        return new ut5(this, null);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context m55841d() {
        return this.f56595a;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ qq5 m55842e() {
        return this.f56597c;
    }

    /* JADX INFO: renamed from: f */
    public final st5 m55843f(zt5 zt5Var) {
        this.f56598d = zt5Var;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ zt5 m55844g() {
        return this.f56598d;
    }
}
