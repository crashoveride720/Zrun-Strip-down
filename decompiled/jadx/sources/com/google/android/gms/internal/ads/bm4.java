package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class bm4 extends vi4 {

    /* JADX INFO: renamed from: a */
    public final gm4 f44535a;

    /* JADX INFO: renamed from: b */
    public final c65 f44536b;

    /* JADX INFO: renamed from: c */
    public final a65 f44537c;

    /* JADX INFO: renamed from: d */
    public final Integer f44538d;

    public bm4(gm4 gm4Var, c65 c65Var, a65 a65Var, Integer num) {
        this.f44535a = gm4Var;
        this.f44536b = c65Var;
        this.f44537c = a65Var;
        this.f44538d = num;
    }

    /* JADX INFO: renamed from: d */
    public static bm4 m47069d(gm4 gm4Var, c65 c65Var, Integer num) throws GeneralSecurityException {
        a65 a65VarM47904b;
        fm4 fm4VarM49786c = gm4Var.m49786c();
        fm4 fm4Var = fm4.f47659c;
        if (fm4VarM49786c != fm4Var && num == null) {
            String string = gm4Var.m49786c().toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 62);
            sb2.append("For given Variant ");
            sb2.append(string);
            sb2.append(" the value of idRequirement must be non-null");
            throw new GeneralSecurityException(sb2.toString());
        }
        if (gm4Var.m49786c() == fm4Var && num != null) {
            C3558d.m15416a("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (c65Var.m47661d() != 32) {
            int iM47661d = c65Var.m47661d();
            StringBuilder sb3 = new StringBuilder(String.valueOf(iM47661d).length() + 68);
            sb3.append("XAesGcmKey key must be constructed with key of length 32 bytes, not ");
            sb3.append(iM47661d);
            throw new GeneralSecurityException(sb3.toString());
        }
        if (gm4Var.m49786c() == fm4Var) {
            a65VarM47904b = cr4.f45469a;
        } else {
            if (gm4Var.m49786c() != fm4.f47658b) {
                C18248r0.m88772a("Unknown Variant: ".concat(gm4Var.m49786c().toString()));
                return null;
            }
            a65VarM47904b = cr4.m47904b(num.intValue());
        }
        return new bm4(gm4Var, c65Var, a65VarM47904b, num);
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yh4 mo46286a() {
        return this.f44535a;
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: b */
    public final Integer mo46287b() {
        return this.f44538d;
    }

    @Override // com.google.android.gms.internal.ads.vi4
    /* JADX INFO: renamed from: c */
    public final a65 mo46288c() {
        return this.f44537c;
    }

    /* JADX INFO: renamed from: e */
    public final c65 m47070e() {
        return this.f44536b;
    }

    /* JADX INFO: renamed from: f */
    public final gm4 m47071f() {
        return this.f44535a;
    }
}
