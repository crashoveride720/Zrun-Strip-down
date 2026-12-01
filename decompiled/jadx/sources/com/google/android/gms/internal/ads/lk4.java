package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class lk4 extends vi4 {

    /* JADX INFO: renamed from: a */
    public final qk4 f52059a;

    /* JADX INFO: renamed from: b */
    public final c65 f52060b;

    /* JADX INFO: renamed from: c */
    public final a65 f52061c;

    /* JADX INFO: renamed from: d */
    public final Integer f52062d;

    public lk4(qk4 qk4Var, c65 c65Var, a65 a65Var, Integer num) {
        this.f52059a = qk4Var;
        this.f52060b = c65Var;
        this.f52061c = a65Var;
        this.f52062d = num;
    }

    /* JADX INFO: renamed from: d */
    public static lk4 m52342d(pk4 pk4Var, c65 c65Var, Integer num) throws GeneralSecurityException {
        a65 a65VarM47904b;
        pk4 pk4Var2 = pk4.f54548d;
        if (pk4Var != pk4Var2 && num == null) {
            String string = pk4Var.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 62);
            sb2.append("For given Variant ");
            sb2.append(string);
            sb2.append(" the value of idRequirement must be non-null");
            throw new GeneralSecurityException(sb2.toString());
        }
        if (pk4Var == pk4Var2 && num != null) {
            C3558d.m15416a("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (c65Var.m47661d() != 32) {
            int iM47661d = c65Var.m47661d();
            StringBuilder sb3 = new StringBuilder(String.valueOf(iM47661d).length() + 74);
            sb3.append("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not ");
            sb3.append(iM47661d);
            throw new GeneralSecurityException(sb3.toString());
        }
        qk4 qk4VarM54726b = qk4.m54726b(pk4Var);
        if (qk4VarM54726b.m54727c() == pk4Var2) {
            a65VarM47904b = cr4.f45469a;
        } else if (qk4VarM54726b.m54727c() == pk4.f54547c) {
            a65VarM47904b = cr4.m47903a(num.intValue());
        } else {
            if (qk4VarM54726b.m54727c() != pk4.f54546b) {
                C18248r0.m88772a("Unknown Variant: ".concat(qk4VarM54726b.m54727c().toString()));
                return null;
            }
            a65VarM47904b = cr4.m47904b(num.intValue());
        }
        return new lk4(qk4VarM54726b, c65Var, a65VarM47904b, num);
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yh4 mo46286a() {
        return this.f52059a;
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: b */
    public final Integer mo46287b() {
        return this.f52062d;
    }

    @Override // com.google.android.gms.internal.ads.vi4
    /* JADX INFO: renamed from: c */
    public final a65 mo46288c() {
        return this.f52061c;
    }

    /* JADX INFO: renamed from: e */
    public final c65 m52343e() {
        return this.f52060b;
    }

    /* JADX INFO: renamed from: f */
    public final qk4 m52344f() {
        return this.f52059a;
    }
}
