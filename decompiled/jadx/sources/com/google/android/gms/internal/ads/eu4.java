package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class eu4 {

    /* JADX INFO: renamed from: a */
    public static final rp4 f47137a;

    /* JADX INFO: renamed from: b */
    public static final ir4 f47138b;

    /* JADX INFO: renamed from: c */
    public static final fr4 f47139c;

    /* JADX INFO: renamed from: d */
    public static final dq4 f47140d;

    /* JADX INFO: renamed from: e */
    public static final aq4 f47141e;

    static {
        qp4 qp4VarM55220a = rp4.m55220a();
        qp4VarM55220a.m54784a(rw4.SHA1, at4.f43017b);
        qp4VarM55220a.m54784a(rw4.SHA224, at4.f43018c);
        qp4VarM55220a.m54784a(rw4.SHA256, at4.f43019d);
        qp4VarM55220a.m54784a(rw4.SHA384, at4.f43020e);
        qp4VarM55220a.m54784a(rw4.SHA512, at4.f43021f);
        f47137a = qp4VarM55220a.m54785b();
        f47138b = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.du4
            @Override // com.google.android.gms.internal.ads.hr4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
                return eu4.m48864a((ct4) yh4Var);
            }
        }, ct4.class);
        f47139c = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.au4
            @Override // com.google.android.gms.internal.ads.er4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
                return eu4.m48866c(ei4Var);
            }
        }, "type.googleapis.com/google.crypto.tink.HmacKey");
        f47140d = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.bu4
            @Override // com.google.android.gms.internal.ads.cq4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
                return eu4.m48865b((ts4) gh4Var, mi4Var);
            }
        }, ts4.class);
        f47141e = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.cu4
            @Override // com.google.android.gms.internal.ads.zp4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
                return eu4.m48867d(ci4Var, mi4Var);
            }
        }, "type.googleapis.com/google.crypto.tink.HmacKey");
    }

    /* JADX INFO: renamed from: a */
    public static ei4 m48864a(ct4 ct4Var) throws GeneralSecurityException {
        bi4 bi4VarM48869f = m48869f(ct4Var.m47939f());
        vw4 vw4VarM57618j0 = ww4.m57618j0();
        vw4VarM57618j0.m57181A(m48871h(ct4Var));
        vw4VarM57618j0.m57182B(ct4Var.m47936c());
        return ei4.m48738a("type.googleapis.com/google.crypto.tink.HmacKey", bi4VarM48869f, ((ww4) vw4VarM57618j0.m48133v()).mo51686d());
    }

    /* JADX INFO: renamed from: b */
    public static ci4 m48865b(ts4 ts4Var, mi4 mi4Var) throws GeneralSecurityException {
        sw4 sw4VarM56742j0 = uw4.m56742j0();
        sw4VarM56742j0.m55893A(m48871h(ts4Var.m56331f()));
        byte[] bArrM47660c = ts4Var.m56330e().m47660c(mi4Var);
        sw4VarM56742j0.m55894B(c85.m47680F(bArrM47660c, 0, bArrM47660c.length));
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.HmacKey", ((uw4) sw4VarM56742j0.m48133v()).mo51686d(), ai4.f42779c, m48869f(ts4Var.m56331f().m47939f()), ts4Var.mo46287b());
    }

    /* JADX INFO: renamed from: c */
    public static ct4 m48866c(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            C16412h0.m82600a("Wrong type URL in call to HmacProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            ww4 ww4VarM57617i0 = ww4.m57617i0(ei4Var.m48741d(), t85.m56047b());
            if (ww4VarM57617i0.m57623h0() != 0) {
                int iM57623h0 = ww4VarM57617i0.m57623h0();
                StringBuilder sb2 = new StringBuilder(String.valueOf(iM57623h0).length() + 47);
                sb2.append("Parsing HmacParameters failed: unknown Version ");
                sb2.append(iM57623h0);
                throw new GeneralSecurityException(sb2.toString());
            }
            zs4 zs4VarM47935b = ct4.m47935b();
            zs4VarM47935b.m58792a(ww4VarM57617i0.m57622g0());
            zs4VarM47935b.m58793b(ww4VarM57617i0.m57621f0().m58422g0());
            zs4VarM47935b.m58795d((at4) f47137a.m55222c(ww4VarM57617i0.m57621f0().m58421f0()));
            zs4VarM47935b.m58794c(m48870g(ei4Var.m48739b()));
            return zs4VarM47935b.m58796e();
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing HmacParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static ts4 m48867d(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            C16412h0.m82600a("Wrong type URL in call to HmacProtoSerialization.parseKey");
            return null;
        }
        try {
            uw4 uw4VarM56741i0 = uw4.m56741i0(ci4Var.m47806c(), t85.m56047b());
            if (uw4VarM56741i0.m56745f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zs4 zs4VarM47935b = ct4.m47935b();
            zs4VarM47935b.m58792a(uw4VarM56741i0.m56747h0().mo46096o());
            zs4VarM47935b.m58793b(uw4VarM56741i0.m56746g0().m58422g0());
            zs4VarM47935b.m58795d((at4) f47137a.m55222c(uw4VarM56741i0.m56746g0().m58421f0()));
            zs4VarM47935b.m58794c(m48870g(ci4Var.m47808e()));
            ct4 ct4VarM58796e = zs4VarM47935b.m58796e();
            ss4 ss4VarM56329d = ts4.m56329d();
            ss4VarM56329d.m55813a(ct4VarM58796e);
            ss4VarM56329d.m55814b(c65.m47658a(uw4VarM56741i0.m56747h0().m47695e(), mi4Var));
            ss4VarM56329d.m55815c(ci4Var.m47809f());
            return ss4VarM56329d.m55816d();
        } catch (ca5 | IllegalArgumentException unused) {
            C3558d.m15416a("Parsing HmacKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m48868e(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f47138b);
        br4Var.m47233e(f47139c);
        br4Var.m47230b(f47140d);
        br4Var.m47231c(f47141e);
    }

    /* JADX INFO: renamed from: f */
    public static bi4 m48869f(bt4 bt4Var) throws GeneralSecurityException {
        if (bt4Var == bt4.f44725e) {
            return bi4.f44493e;
        }
        if (bt4Var == bt4.f44722b) {
            return bi4.f44491c;
        }
        if (bt4Var == bt4.f44724d) {
            return bi4.f44492d;
        }
        if (bt4Var == bt4.f44723c) {
            return bi4.f44494f;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(bt4Var)));
    }

    /* JADX INFO: renamed from: g */
    public static bt4 m48870g(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var == bi4.f44493e) {
            return bt4.f44725e;
        }
        if (bi4Var == bi4.f44491c) {
            return bt4.f44722b;
        }
        if (bi4Var == bi4.f44492d) {
            return bt4.f44724d;
        }
        if (bi4Var == bi4.f44494f) {
            return bt4.f44723c;
        }
        throw new GeneralSecurityException("unknown OutputPrefixType: ".concat(bi4Var.toString()));
    }

    /* JADX INFO: renamed from: h */
    public static yw4 m48871h(ct4 ct4Var) throws GeneralSecurityException {
        xw4 xw4VarM58418h0 = yw4.m58418h0();
        xw4VarM58418h0.m58014B(ct4Var.m47937d());
        xw4VarM58418h0.m58013A((rw4) f47137a.m55221b(ct4Var.m47940g()));
        return (yw4) xw4VarM58418h0.m48133v();
    }
}
