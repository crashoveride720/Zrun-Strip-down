package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class gl4 extends vi4 {

    /* JADX INFO: renamed from: a */
    public final ll4 f48407a;

    /* JADX INFO: renamed from: b */
    public final a65 f48408b;

    /* JADX INFO: renamed from: c */
    public final Integer f48409c;

    public gl4(ll4 ll4Var, a65 a65Var, Integer num) {
        this.f48407a = ll4Var;
        this.f48408b = a65Var;
        this.f48409c = num;
    }

    /* JADX INFO: renamed from: d */
    public static gl4 m49774d(ll4 ll4Var, Integer num) throws GeneralSecurityException {
        a65 a65VarM47904b;
        if (ll4Var.m52352c() == kl4.f51476c) {
            if (num != null) {
                C3558d.m15416a("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            a65VarM47904b = cr4.f45469a;
        } else {
            if (ll4Var.m52352c() != kl4.f51475b) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(ll4Var.m52352c())));
            }
            if (num == null) {
                C3558d.m15416a("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            a65VarM47904b = cr4.m47904b(num.intValue());
        }
        return new gl4(ll4Var, a65VarM47904b, num);
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yh4 mo46286a() {
        return this.f48407a;
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: b */
    public final Integer mo46287b() {
        return this.f48409c;
    }

    @Override // com.google.android.gms.internal.ads.vi4
    /* JADX INFO: renamed from: c */
    public final a65 mo46288c() {
        return this.f48408b;
    }

    /* JADX INFO: renamed from: e */
    public final ll4 m49775e() {
        return this.f48407a;
    }
}
