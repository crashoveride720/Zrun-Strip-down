package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.Map;
import java.util.Objects;
import p781zd.C21183m1;
import p781zd.C21213w0;

/* JADX INFO: loaded from: classes4.dex */
public final class he0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ vd0 f49224a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21213w0 f49225b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ bf0 f49226c;

    public he0(bf0 bf0Var, C9017gs c9017gs, vd0 vd0Var, C21213w0 c21213w0) {
        this.f49224a = vd0Var;
        this.f49225b = c21213w0;
        Objects.requireNonNull(bf0Var);
        this.f49226c = bf0Var;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        C21183m1.m98902k("loadJavascriptEngine > /requestReload handler: Trying to acquire lock");
        bf0 bf0Var = this.f49226c;
        synchronized (bf0Var.m46946g()) {
            try {
                C21183m1.m98902k("loadJavascriptEngine > /requestReload handler: Lock acquired");
                C0195o.m906e("JS Engine is requesting an update");
                if (bf0Var.m46950k() == 0) {
                    C0195o.m906e("Starting reload.");
                    bf0Var.m46951l(2);
                    bf0Var.m46940a(null);
                }
                this.f49224a.mo47771k("/requestReload", (eb0) this.f49225b.m99009a());
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C21183m1.m98902k("loadJavascriptEngine > /requestReload handler: Lock released");
    }
}
