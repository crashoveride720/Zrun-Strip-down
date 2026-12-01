package com.google.android.gms.internal.ads;

import com.umeng.ccg.C11902a;
import java.util.Map;
import java.util.concurrent.Executor;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class j22 {

    /* JADX INFO: renamed from: a */
    public final p22 f50595a;

    /* JADX INFO: renamed from: b */
    public final Executor f50596b;

    /* JADX INFO: renamed from: c */
    public final Map f50597c;

    public j22(p22 p22Var, Executor executor) {
        this.f50595a = p22Var;
        this.f50597c = p22Var.m54080h();
        this.f50596b = executor;
    }

    /* JADX INFO: renamed from: a */
    public final i22 m51083a() {
        i22 i22Var = new i22(this);
        i22Var.m50577j();
        return i22Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m51084b() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44237yd)).booleanValue()) {
            i22 i22VarM51083a = m51083a();
            i22VarM51083a.m50570c(C11902a.f67838w, "pecr");
            i22VarM51083a.m50571d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ p22 m51085c() {
        return this.f50595a;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Executor m51086d() {
        return this.f50596b;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Map m51087e() {
        return this.f50597c;
    }
}
