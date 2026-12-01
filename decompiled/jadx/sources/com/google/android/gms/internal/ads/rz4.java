package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class rz4 extends d25 {

    /* JADX INFO: renamed from: a */
    public final yz4 f55914a;

    /* JADX INFO: renamed from: b */
    public final c65 f55915b;

    public rz4(yz4 yz4Var, c65 c65Var) {
        this.f55914a = yz4Var;
        this.f55915b = c65Var;
    }

    /* JADX INFO: renamed from: d */
    public static rz4 m55352d(yz4 yz4Var, c65 c65Var) throws GeneralSecurityException {
        if (c65Var.m47661d() == 32) {
            if (Arrays.equals(yz4Var.m58445e().m46049c(), kp4.m51874a(kp4.m51875b(c65Var.m47660c(eh4.m48731a()))))) {
                return new rz4(yz4Var, c65Var);
            }
            C3558d.m15416a("Ed25519 keys mismatch");
            return null;
        }
        int iM47661d = c65Var.m47661d();
        StringBuilder sb2 = new StringBuilder(String.valueOf(iM47661d).length() + 65);
        sb2.append("Ed25519 key must be constructed with key of length 32 bytes, not ");
        sb2.append(iM47661d);
        throw new GeneralSecurityException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yh4 mo46286a() {
        return this.f55914a.m58446f();
    }

    @Override // com.google.android.gms.internal.ads.d25
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ e25 mo48020c() {
        return this.f55914a;
    }

    /* JADX INFO: renamed from: e */
    public final qz4 m55353e() {
        return this.f55914a.m58446f();
    }

    /* JADX INFO: renamed from: f */
    public final yz4 m55354f() {
        return this.f55914a;
    }

    /* JADX INFO: renamed from: g */
    public final c65 m55355g() {
        return this.f55915b;
    }
}
