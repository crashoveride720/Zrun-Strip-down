package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Objects;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class mo4 {

    /* JADX INFO: renamed from: a */
    public static final ir4 f52774a = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.ko4
        @Override // com.google.android.gms.internal.ads.hr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
            return mo4.m53051a((gm4) yh4Var);
        }
    }, gm4.class);

    /* JADX INFO: renamed from: b */
    public static final fr4 f52775b = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.ho4
        @Override // com.google.android.gms.internal.ads.er4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
            return mo4.m53053c(ei4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.XAesGcmKey");

    /* JADX INFO: renamed from: c */
    public static final dq4 f52776c = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.io4
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return mo4.m53052b((bm4) gh4Var, mi4Var);
        }
    }, bm4.class);

    /* JADX INFO: renamed from: d */
    public static final aq4 f52777d = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.jo4
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return mo4.m53054d(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.XAesGcmKey");

    /* JADX INFO: renamed from: a */
    public static ei4 m53051a(gm4 gm4Var) throws GeneralSecurityException {
        bi4 bi4VarM53056f = m53056f(gm4Var.m49786c());
        sy4 sy4VarM56360i0 = ty4.m56360i0();
        uy4 uy4VarM57642g0 = wy4.m57642g0();
        uy4VarM57642g0.m56802A(gm4Var.m49787d());
        sy4VarM56360i0.m55930A((wy4) uy4VarM57642g0.m48133v());
        return ei4.m48738a("type.googleapis.com/google.crypto.tink.XAesGcmKey", bi4VarM53056f, ((ty4) sy4VarM56360i0.m48133v()).mo51686d());
    }

    /* JADX INFO: renamed from: b */
    public static ci4 m53052b(bm4 bm4Var, mi4 mi4Var) throws GeneralSecurityException {
        qy4 qy4VarM55344j0 = ry4.m55344j0();
        byte[] bArrM47660c = bm4Var.m47070e().m47660c(mi4Var);
        qy4VarM55344j0.m54889B(c85.m47680F(bArrM47660c, 0, bArrM47660c.length));
        uy4 uy4VarM57642g0 = wy4.m57642g0();
        uy4VarM57642g0.m56802A(bm4Var.m47071f().m49787d());
        qy4VarM55344j0.m54888A((wy4) uy4VarM57642g0.m48133v());
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.XAesGcmKey", ((ry4) qy4VarM55344j0.m48133v()).mo51686d(), ai4.f42779c, m53056f(bm4Var.m47071f().m49786c()), bm4Var.mo46287b());
    }

    /* JADX INFO: renamed from: c */
    public static gm4 m53053c(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            C16412h0.m82600a("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            ty4 ty4VarM56359h0 = ty4.m56359h0(ei4Var.m48741d(), t85.m56047b());
            if (ty4VarM56359h0.m56362f0() == 0) {
                return gm4.m49785b(m53057g(ei4Var.m48739b()), ty4VarM56359h0.m56363g0().m57645f0());
            }
            C3558d.m15416a("Only version 0 parameters are accepted");
            return null;
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static bm4 m53054d(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            C16412h0.m82600a("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
            return null;
        }
        try {
            ry4 ry4VarM55343i0 = ry4.m55343i0(ci4Var.m47806c(), t85.m56047b());
            if (ry4VarM55343i0.m55346f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (ry4VarM55343i0.m55348h0().mo46096o() == 32) {
                return bm4.m47069d(gm4.m49785b(m53057g(ci4Var.m47808e()), ry4VarM55343i0.m55347g0().m57645f0()), c65.m47658a(ry4VarM55343i0.m55348h0().m47695e(), mi4Var), ci4Var.m47809f());
            }
            throw new GeneralSecurityException("Only 32 byte key size is accepted");
        } catch (ca5 unused) {
            C3558d.m15416a("Parsing XAesGcmKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m53055e(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f52774a);
        br4Var.m47233e(f52775b);
        br4Var.m47230b(f52776c);
        br4Var.m47231c(f52777d);
    }

    /* JADX INFO: renamed from: f */
    public static bi4 m53056f(fm4 fm4Var) throws GeneralSecurityException {
        if (Objects.equals(fm4Var, fm4.f47658b)) {
            return bi4.f44491c;
        }
        if (Objects.equals(fm4Var, fm4.f47659c)) {
            return bi4.f44493e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(fm4Var.toString()));
    }

    /* JADX INFO: renamed from: g */
    public static fm4 m53057g(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var == bi4.f44491c) {
            return fm4.f47658b;
        }
        if (bi4Var == bi4.f44493e) {
            return fm4.f47659c;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4Var.toString()));
    }
}
