package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class hl4 {

    /* JADX INFO: renamed from: a */
    public kl4 f49339a;

    /* JADX INFO: renamed from: b */
    public String f49340b;

    /* JADX INFO: renamed from: c */
    public jl4 f49341c;

    /* JADX INFO: renamed from: d */
    public wi4 f49342d;

    public /* synthetic */ hl4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final hl4 m50383a(kl4 kl4Var) {
        this.f49339a = kl4Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final hl4 m50384b(String str) {
        this.f49340b = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final hl4 m50385c(jl4 jl4Var) {
        this.f49341c = jl4Var;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final hl4 m50386d(wi4 wi4Var) {
        this.f49342d = wi4Var;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final ll4 m50387e() throws GeneralSecurityException {
        if (this.f49339a == null) {
            this.f49339a = kl4.f51476c;
        }
        if (this.f49340b == null) {
            C3558d.m15416a("kekUri must be set");
            return null;
        }
        jl4 jl4Var = this.f49341c;
        if (jl4Var == null) {
            C3558d.m15416a("dekParsingStrategy must be set");
            return null;
        }
        wi4 wi4Var = this.f49342d;
        if (wi4Var == null) {
            C3558d.m15416a("dekParametersForNewKeys must be set");
            return null;
        }
        if (wi4Var.mo46318a()) {
            C3558d.m15416a("dekParametersForNewKeys must not have ID Requirements");
            return null;
        }
        if ((jl4Var.equals(jl4.f50889b) && (wi4Var instanceof ak4)) || ((jl4Var.equals(jl4.f50891d) && (wi4Var instanceof qk4)) || ((jl4Var.equals(jl4.f50890c) && (wi4Var instanceof om4)) || ((jl4Var.equals(jl4.f50892e) && (wi4Var instanceof jj4)) || ((jl4Var.equals(jl4.f50893f) && (wi4Var instanceof rj4)) || (jl4Var.equals(jl4.f50894g) && (wi4Var instanceof kk4))))))) {
            return new ll4(this.f49339a, this.f49340b, this.f49341c, this.f49342d, null);
        }
        String string = this.f49341c.toString();
        String strValueOf = String.valueOf(this.f49342d);
        StringBuilder sb2 = new StringBuilder(string.length() + 67 + strValueOf.length() + 1);
        sb2.append("Cannot use parsing strategy ");
        sb2.append(string);
        sb2.append(" when new keys are picked according to ");
        sb2.append(strValueOf);
        sb2.append(".");
        throw new GeneralSecurityException(sb2.toString());
    }
}
