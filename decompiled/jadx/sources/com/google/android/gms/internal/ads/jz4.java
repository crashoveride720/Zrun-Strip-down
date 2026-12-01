package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class jz4 {

    /* JADX INFO: renamed from: a */
    public gz4 f51048a = null;

    /* JADX INFO: renamed from: b */
    public ECPoint f51049b = null;

    /* JADX INFO: renamed from: c */
    public Integer f51050c = null;

    public /* synthetic */ jz4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final jz4 m51553a(gz4 gz4Var) {
        this.f51048a = gz4Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final jz4 m51554b(ECPoint eCPoint) {
        this.f51049b = eCPoint;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final jz4 m51555c(Integer num) {
        this.f51050c = num;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final kz4 m51556d() throws GeneralSecurityException {
        a65 a65VarM47903a;
        gz4 gz4Var = this.f51048a;
        if (gz4Var == null) {
            C3558d.m15416a("Cannot build without parameters");
            return null;
        }
        ECPoint eCPoint = this.f51049b;
        if (eCPoint == null) {
            C3558d.m15416a("Cannot build without public point");
            return null;
        }
        pp4.m54353a(eCPoint, gz4Var.m50118d().m47993a().getCurve());
        if (this.f51048a.mo46318a() && this.f51050c == null) {
            C3558d.m15416a("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.f51048a.mo46318a() && this.f51050c != null) {
            C3558d.m15416a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.f51048a.m50120f() == fz4.f47803e) {
            a65VarM47903a = cr4.f45469a;
        } else if (this.f51048a.m50120f() == fz4.f47802d || this.f51048a.m50120f() == fz4.f47801c) {
            a65VarM47903a = cr4.m47903a(this.f51050c.intValue());
        } else {
            if (this.f51048a.m50120f() != fz4.f47800b) {
                C18248r0.m88772a("Unknown EcdsaParameters.Variant: ".concat(this.f51048a.m50120f().toString()));
                return null;
            }
            a65VarM47903a = cr4.m47904b(this.f51050c.intValue());
        }
        return new kz4(this.f51048a, this.f51049b, a65VarM47903a, this.f51050c, null);
    }
}
