package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class fn4 {

    /* JADX INFO: renamed from: a */
    public static final ir4 f47664a = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.en4
        @Override // com.google.android.gms.internal.ads.hr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
            return fn4.m49399a((ak4) yh4Var);
        }
    }, ak4.class);

    /* JADX INFO: renamed from: b */
    public static final fr4 f47665b = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.bn4
        @Override // com.google.android.gms.internal.ads.er4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
            return fn4.m49401c(ei4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.AesGcmKey");

    /* JADX INFO: renamed from: c */
    public static final dq4 f47666c = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.cn4
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return fn4.m49400b((tj4) gh4Var, mi4Var);
        }
    }, tj4.class);

    /* JADX INFO: renamed from: d */
    public static final aq4 f47667d = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.dn4
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return fn4.m49402d(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.AesGcmKey");

    /* JADX INFO: renamed from: a */
    public static ei4 m49399a(ak4 ak4Var) throws GeneralSecurityException {
        bi4 bi4VarM49404f = m49404f(ak4Var.m46320d());
        tv4 tv4VarM56732i0 = uv4.m56732i0();
        tv4VarM56732i0.m56343A(ak4Var.m46319c());
        return ei4.m48738a("type.googleapis.com/google.crypto.tink.AesGcmKey", bi4VarM49404f, ((uv4) tv4VarM56732i0.m48133v()).mo51686d());
    }

    /* JADX INFO: renamed from: b */
    public static ci4 m49400b(tj4 tj4Var, mi4 mi4Var) throws GeneralSecurityException {
        qv4 qv4VarM55307i0 = rv4.m55307i0();
        byte[] bArrM47660c = tj4Var.m56162e().m47660c(mi4Var);
        qv4VarM55307i0.m54864A(c85.m47680F(bArrM47660c, 0, bArrM47660c.length));
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.AesGcmKey", ((rv4) qv4VarM55307i0.m48133v()).mo51686d(), ai4.f42779c, m49404f(tj4Var.m56163f().m46320d()), tj4Var.mo46287b());
    }

    /* JADX INFO: renamed from: c */
    public static ak4 m49401c(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            C16412h0.m82600a("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            uv4 uv4VarM56731h0 = uv4.m56731h0(ei4Var.m48741d(), t85.m56047b());
            if (uv4VarM56731h0.m56735g0() != 0) {
                C3558d.m15416a("Only version 0 parameters are accepted");
                return null;
            }
            yj4 yj4VarM46317b = ak4.m46317b();
            yj4VarM46317b.m58261a(uv4VarM56731h0.m56734f0());
            yj4VarM46317b.m58262b(12);
            yj4VarM46317b.m58263c(16);
            yj4VarM46317b.m58264d(m49405g(ei4Var.m48739b()));
            return yj4VarM46317b.m58265e();
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static tj4 m49402d(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            C16412h0.m82600a("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
            return null;
        }
        try {
            rv4 rv4VarM55306h0 = rv4.m55306h0(ci4Var.m47806c(), t85.m56047b());
            if (rv4VarM55306h0.m55309f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            yj4 yj4VarM46317b = ak4.m46317b();
            yj4VarM46317b.m58261a(rv4VarM55306h0.m55310g0().mo46096o());
            yj4VarM46317b.m58262b(12);
            yj4VarM46317b.m58263c(16);
            yj4VarM46317b.m58264d(m49405g(ci4Var.m47808e()));
            ak4 ak4VarM58265e = yj4VarM46317b.m58265e();
            sj4 sj4VarM56161d = tj4.m56161d();
            sj4VarM56161d.m55729a(ak4VarM58265e);
            sj4VarM56161d.m55730b(c65.m47658a(rv4VarM55306h0.m55310g0().m47695e(), mi4Var));
            sj4VarM56161d.m55731c(ci4Var.m47809f());
            return sj4VarM56161d.m55732d();
        } catch (ca5 unused) {
            C3558d.m15416a("Parsing AesGcmKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m49403e(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f47664a);
        br4Var.m47233e(f47665b);
        br4Var.m47230b(f47666c);
        br4Var.m47231c(f47667d);
    }

    /* JADX INFO: renamed from: f */
    public static bi4 m49404f(zj4 zj4Var) throws GeneralSecurityException {
        if (zj4Var.equals(zj4.f61114b)) {
            return bi4.f44491c;
        }
        if (zj4Var.equals(zj4.f61115c)) {
            return bi4.f44494f;
        }
        if (zj4Var.equals(zj4.f61116d)) {
            return bi4.f44493e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zj4Var)));
    }

    /* JADX INFO: renamed from: g */
    public static zj4 m49405g(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var == bi4.f44491c) {
            return zj4.f61114b;
        }
        if (bi4Var == bi4.f44494f || bi4Var == bi4.f44492d) {
            return zj4.f61115c;
        }
        if (bi4Var == bi4.f44493e) {
            return zj4.f61116d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4Var.toString()));
    }
}
