package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicInteger;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class xq0 {

    /* JADX INFO: renamed from: a */
    public final qq0 f59840a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f59841b;

    public xq0() {
        qq0 qq0Var = new qq0();
        this.f59840a = qq0Var;
        this.f59841b = new AtomicInteger(0);
        jf4.m51336s(qq0Var, new vq0(this), kq0.f51524h);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public final void m57934a(uq0 uq0Var, sq0 sq0Var) {
        jf4.m51336s(this.f59840a, new wq0(this, uq0Var, sq0Var), kq0.f51524h);
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public final void m57935b(Object obj) {
        this.f59840a.m54791c(obj);
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public final void m57936c() {
        this.f59840a.m54792d(new Exception());
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public final void m57937d(Throwable th2, String str) {
        this.f59840a.m54792d(th2);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43665S8)).booleanValue()) {
            C19070s.m92446l().m57512m(th2, str);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: e */
    public final int m57938e() {
        return this.f59841b.get();
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AtomicInteger m57939f() {
        return this.f59841b;
    }
}
