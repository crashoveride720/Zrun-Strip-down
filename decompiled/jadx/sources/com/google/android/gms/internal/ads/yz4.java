package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class yz4 extends e25 {

    /* JADX INFO: renamed from: a */
    public final qz4 f60626a;

    /* JADX INFO: renamed from: b */
    public final a65 f60627b;

    /* JADX INFO: renamed from: c */
    public final a65 f60628c;

    /* JADX INFO: renamed from: d */
    public final Integer f60629d;

    public yz4(qz4 qz4Var, a65 a65Var, a65 a65Var2, Integer num) {
        this.f60626a = qz4Var;
        this.f60627b = a65Var;
        this.f60628c = a65Var2;
        this.f60629d = num;
    }

    /* JADX INFO: renamed from: d */
    public static yz4 m58444d(pz4 pz4Var, a65 a65Var, Integer num) throws GeneralSecurityException {
        a65 a65VarM47903a;
        qz4 qz4VarM54899b = qz4.m54899b(pz4Var);
        pz4 pz4Var2 = pz4.f54719e;
        if (!pz4Var.equals(pz4Var2) && num == null) {
            String string = pz4Var.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 62);
            sb2.append("For given Variant ");
            sb2.append(string);
            sb2.append(" the value of idRequirement must be non-null");
            throw new GeneralSecurityException(sb2.toString());
        }
        if (pz4Var.equals(pz4Var2) && num != null) {
            C3558d.m15416a("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (a65Var.m46050d() != 32) {
            int iM46050d = a65Var.m46050d();
            StringBuilder sb3 = new StringBuilder(String.valueOf(iM46050d).length() + 65);
            sb3.append("Ed25519 key must be constructed with key of length 32 bytes, not ");
            sb3.append(iM46050d);
            throw new GeneralSecurityException(sb3.toString());
        }
        if (qz4VarM54899b.m54900c() == pz4Var2) {
            a65VarM47903a = cr4.f45469a;
        } else if (qz4VarM54899b.m54900c() == pz4.f54717c || qz4VarM54899b.m54900c() == pz4.f54718d) {
            a65VarM47903a = cr4.m47903a(num.intValue());
        } else {
            if (qz4VarM54899b.m54900c() != pz4.f54716b) {
                C18248r0.m88772a("Unknown Variant: ".concat(qz4VarM54899b.m54900c().toString()));
                return null;
            }
            a65VarM47903a = cr4.m47904b(num.intValue());
        }
        return new yz4(qz4VarM54899b, a65Var, a65VarM47903a, num);
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yh4 mo46286a() {
        return this.f60626a;
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: b */
    public final Integer mo46287b() {
        return this.f60629d;
    }

    @Override // com.google.android.gms.internal.ads.e25
    /* JADX INFO: renamed from: c */
    public final a65 mo48508c() {
        return this.f60628c;
    }

    /* JADX INFO: renamed from: e */
    public final a65 m58445e() {
        return this.f60627b;
    }

    /* JADX INFO: renamed from: f */
    public final qz4 m58446f() {
        return this.f60626a;
    }
}
