package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class k51 {

    /* JADX INFO: renamed from: a */
    public final String f51161a;

    /* JADX INFO: renamed from: b */
    public final zf0 f51162b;

    /* JADX INFO: renamed from: c */
    public final Executor f51163c;

    /* JADX INFO: renamed from: d */
    public p51 f51164d;

    /* JADX INFO: renamed from: e */
    public final eb0 f51165e = new h51(this);

    /* JADX INFO: renamed from: f */
    public final eb0 f51166f = new j51(this);

    public k51(String str, zf0 zf0Var, Executor executor) {
        this.f51161a = str;
        this.f51162b = zf0Var;
        this.f51163c = executor;
    }

    /* JADX INFO: renamed from: a */
    public final void m51654a(p51 p51Var) {
        zf0 zf0Var = this.f51162b;
        zf0Var.m58688b("/updateActiveView", this.f51165e);
        zf0Var.m58688b("/untrackActiveViewUnit", this.f51166f);
        this.f51164d = p51Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m51655b(sv0 sv0Var) {
        sv0Var.mo54429h1("/updateActiveView", this.f51165e);
        sv0Var.mo54429h1("/untrackActiveViewUnit", this.f51166f);
    }

    /* JADX INFO: renamed from: c */
    public final void m51656c(sv0 sv0Var) {
        sv0Var.mo54425e1("/updateActiveView", this.f51165e);
        sv0Var.mo54425e1("/untrackActiveViewUnit", this.f51166f);
    }

    /* JADX INFO: renamed from: d */
    public final void m51657d() {
        zf0 zf0Var = this.f51162b;
        zf0Var.m58689c("/updateActiveView", this.f51165e);
        zf0Var.m58689c("/untrackActiveViewUnit", this.f51166f);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean m51658e(Map map) {
        if (map == null) {
            return false;
        }
        String str = (String) map.get("hashCode");
        return !TextUtils.isEmpty(str) && str.equals(this.f51161a);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Executor m51659f() {
        return this.f51163c;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ p51 m51660g() {
        return this.f51164d;
    }
}
