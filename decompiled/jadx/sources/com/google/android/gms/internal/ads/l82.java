package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.regex.Matcher;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class l82 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ o82 f51886a;

    public l82(o82 o82Var) {
        Objects.requireNonNull(o82Var);
        this.f51886a = o82Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44159u7)).booleanValue()) {
            Matcher matcher = o82.f53719h.matcher(th2.getMessage());
            if (matcher.matches()) {
                String strGroup = matcher.group(1);
                o82 o82Var = this.f51886a;
                o82Var.m53757c().m52769c(Integer.parseInt(strGroup));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        l53 l53Var = (l53) obj;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44159u7)).booleanValue()) {
            o82 o82Var = this.f51886a;
            c53 c53Var = l53Var.f51866b.f51171b;
            o82Var.m53757c().m52769c(c53Var.f45121f);
            o82Var.m53757c().m52771e(c53Var.f45122g);
        }
    }
}
