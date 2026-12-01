package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class hm4 extends vi4 {

    /* JADX INFO: renamed from: a */
    public final om4 f49349a;

    /* JADX INFO: renamed from: b */
    public final c65 f49350b;

    /* JADX INFO: renamed from: c */
    public final a65 f49351c;

    /* JADX INFO: renamed from: d */
    public final Integer f49352d;

    public hm4(om4 om4Var, c65 c65Var, a65 a65Var, Integer num) {
        this.f49349a = om4Var;
        this.f49350b = c65Var;
        this.f49351c = a65Var;
        this.f49352d = num;
    }

    /* JADX INFO: renamed from: d */
    public static hm4 m50392d(nm4 nm4Var, c65 c65Var, Integer num) throws GeneralSecurityException {
        a65 a65VarM47904b;
        nm4 nm4Var2 = nm4.f53424d;
        if (nm4Var != nm4Var2 && num == null) {
            String string = nm4Var.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 62);
            sb2.append("For given Variant ");
            sb2.append(string);
            sb2.append(" the value of idRequirement must be non-null");
            throw new GeneralSecurityException(sb2.toString());
        }
        if (nm4Var == nm4Var2 && num != null) {
            C3558d.m15416a("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (c65Var.m47661d() != 32) {
            int iM47661d = c65Var.m47661d();
            StringBuilder sb3 = new StringBuilder(String.valueOf(iM47661d).length() + 75);
            sb3.append("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not ");
            sb3.append(iM47661d);
            throw new GeneralSecurityException(sb3.toString());
        }
        om4 om4VarM53944b = om4.m53944b(nm4Var);
        if (om4VarM53944b.m53945c() == nm4Var2) {
            a65VarM47904b = cr4.f45469a;
        } else if (om4VarM53944b.m53945c() == nm4.f53423c) {
            a65VarM47904b = cr4.m47903a(num.intValue());
        } else {
            if (om4VarM53944b.m53945c() != nm4.f53422b) {
                C18248r0.m88772a("Unknown Variant: ".concat(om4VarM53944b.m53945c().toString()));
                return null;
            }
            a65VarM47904b = cr4.m47904b(num.intValue());
        }
        return new hm4(om4VarM53944b, c65Var, a65VarM47904b, num);
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yh4 mo46286a() {
        return this.f49349a;
    }

    @Override // com.google.android.gms.internal.ads.gh4
    /* JADX INFO: renamed from: b */
    public final Integer mo46287b() {
        return this.f49352d;
    }

    @Override // com.google.android.gms.internal.ads.vi4
    /* JADX INFO: renamed from: c */
    public final a65 mo46288c() {
        return this.f49351c;
    }

    /* JADX INFO: renamed from: e */
    public final c65 m50393e() {
        return this.f49350b;
    }

    /* JADX INFO: renamed from: f */
    public final om4 m50394f() {
        return this.f49349a;
    }
}
