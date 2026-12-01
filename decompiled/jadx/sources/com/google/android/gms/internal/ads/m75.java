package com.google.android.gms.internal.ads;

import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m75 implements ya5 {
    static {
        t85 t85Var = t85.f56896b;
        int i10 = o75.f53717a;
    }

    @Override // com.google.android.gms.internal.ads.ya5
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo52673a(InputStream inputStream, t85 t85Var) throws ca5 {
        sb5 sb5VarM51691m;
        i85 i85VarM50646f = i85.m50646f(inputStream, 4096);
        ra5 ra5Var = (ra5) mo48640b(i85VarM50646f, t85Var);
        i85VarM50646f.mo48611l(0);
        if (ra5Var == null || ra5Var.mo48126b()) {
            return ra5Var;
        }
        if (ra5Var instanceof k75) {
            sb5VarM51691m = ((k75) ra5Var).m51691m();
        } else {
            if (ra5Var instanceof l75) {
                throw null;
            }
            sb5VarM51691m = new sb5(ra5Var);
        }
        throw sb5VarM51691m.m55614a();
    }
}
