package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public final class ae1 {

    /* JADX INFO: renamed from: a */
    public final Context f42712a;

    /* JADX INFO: renamed from: b */
    public final t53 f42713b;

    /* JADX INFO: renamed from: c */
    public final Bundle f42714c;

    /* JADX INFO: renamed from: d */
    public final m53 f42715d;

    /* JADX INFO: renamed from: e */
    public final td1 f42716e;

    /* JADX INFO: renamed from: f */
    public final jf2 f42717f;

    public /* synthetic */ ae1(zd1 zd1Var, byte[] bArr) {
        this.f42712a = zd1Var.m58627h();
        this.f42713b = zd1Var.m58628i();
        this.f42714c = zd1Var.m58629j();
        this.f42715d = zd1Var.m58630k();
        this.f42716e = zd1Var.m58631l();
        this.f42717f = zd1Var.m58632m();
    }

    /* JADX INFO: renamed from: a */
    public final zd1 m46204a() {
        zd1 zd1Var = new zd1();
        zd1Var.m58620a(this.f42712a);
        zd1Var.m58621b(this.f42713b);
        zd1Var.m58622c(this.f42714c);
        zd1Var.m58623d(this.f42716e);
        zd1Var.m58626g(this.f42717f);
        return zd1Var;
    }

    /* JADX INFO: renamed from: b */
    public final t53 m46205b() {
        return this.f42713b;
    }

    /* JADX INFO: renamed from: c */
    public final m53 m46206c() {
        return this.f42715d;
    }

    /* JADX INFO: renamed from: d */
    public final Bundle m46207d() {
        return this.f42714c;
    }

    /* JADX INFO: renamed from: e */
    public final td1 m46208e() {
        return this.f42716e;
    }

    /* JADX INFO: renamed from: f */
    public final Context m46209f(Context context) {
        return this.f42712a;
    }

    /* JADX INFO: renamed from: g */
    public final jf2 m46210g(String str) {
        jf2 jf2Var = this.f42717f;
        return jf2Var != null ? jf2Var : new jf2(str);
    }
}
