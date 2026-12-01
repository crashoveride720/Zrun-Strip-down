package com.artillery.wechat.diagnostics;

import com.efs.sdk.base.core.util.NetworkUtil;
import com.umeng.analytics.pro.C11869f;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.jvm.internal.C15510j0;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import np.C16583c;
import np.C16584c0;
import np.C16590f0;
import np.C16592g0;
import np.C16599k;
import np.C16601l;
import org.bouncycastle.i18n.ErrorBundle;
import p490n6.C16412h0;
import p687vo.C19605c;
import p739xn.C20232n;
import p739xn.C20238t;
import p765yn.C20795m0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.artillery.wechat.diagnostics.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2752f {

    /* JADX INFO: renamed from: a */
    public static final C2752f f13090a = new C2752f();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, np.f0] */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, np.f0] */
    /* JADX INFO: renamed from: a */
    public final String m11899a(C2754h c2754h, C16590f0 c16590f0) {
        Object objM83230c;
        Object objM83230c2;
        Object objM83230c3;
        Object objM83230c4;
        AbstractC16596i0 abstractC16596i0M83240m;
        AbstractC16596i0 abstractC16596i0M83240m2;
        AbstractC16596i0 abstractC16596i0M83240m3;
        AbstractC16596i0 abstractC16596i0M83240m4;
        c2754h.getClass();
        c16590f0.getClass();
        String strM11869b = c2754h.m11906a().m11869b();
        if (strM11869b == null || (objM83230c = C16601l.m83230c(strM11869b)) == null) {
            objM83230c = C16584c0.INSTANCE;
        }
        C20232n c20232nM95628a = C20238t.m95628a("wxid", objM83230c);
        String strM11868a = c2754h.m11906a().m11868a();
        if (strM11868a == null || (objM83230c2 = C16601l.m83230c(strM11868a)) == null) {
            objM83230c2 = C16584c0.INSTANCE;
        }
        C20232n c20232nM95628a2 = C20238t.m95628a("appId", objM83230c2);
        String strM11894b = c2754h.m11907b().m11894b();
        if (strM11894b == null || (objM83230c3 = C16601l.m83230c(strM11894b)) == null) {
            objM83230c3 = C16584c0.INSTANCE;
        }
        C20232n c20232nM95628a3 = C20238t.m95628a("mac", objM83230c3);
        String strM11893a = c2754h.m11907b().m11893a();
        if (strM11893a == null || (objM83230c4 = C16601l.m83230c(strM11893a)) == null) {
            objM83230c4 = C16584c0.INSTANCE;
        }
        C16590f0 c16590f1 = new C16590f0(C20795m0.m97649o(c16590f0, C20795m0.m97645k(c20232nM95628a, c20232nM95628a2, c20232nM95628a3, C20238t.m95628a("channel", objM83230c4))));
        C15510j0 c15510j0 = new C15510j0();
        ?? c16590f2 = new C16590f0(C20795m0.m97650p(C20795m0.m97646l(c2754h.m11910e(), "configSource"), C20238t.m95628a(C11869f.f67397X, c16590f1)));
        c15510j0.f83335a = c16590f2;
        C2753g c2753g = C2753g.f13091a;
        AbstractC16597j abstractC16597j = (AbstractC16597j) c16590f2.get("operation");
        String strMo83174e = null;
        String strMo83174e2 = (abstractC16597j == null || (abstractC16596i0M83240m4 = C16601l.m83240m(abstractC16597j)) == null) ? null : abstractC16596i0M83240m4.mo83174e();
        AbstractC16597j abstractC16597j2 = (AbstractC16597j) ((C16590f0) c15510j0.f83335a).get("stage");
        String strMo83174e3 = (abstractC16597j2 == null || (abstractC16596i0M83240m3 = C16601l.m83240m(abstractC16597j2)) == null) ? null : abstractC16596i0M83240m3.mo83174e();
        AbstractC16597j abstractC16597j3 = (AbstractC16597j) ((C16590f0) c15510j0.f83335a).get("category");
        String strM11903a = c2753g.m11903a("[微信SDK][" + strMo83174e2 + "][" + strMo83174e3 + "] " + ((abstractC16597j3 == null || (abstractC16596i0M83240m2 = C16601l.m83240m(abstractC16597j3)) == null) ? null : abstractC16596i0M83240m2.mo83174e()), 512);
        AbstractC16597j abstractC16597j4 = (AbstractC16597j) ((C16590f0) c15510j0.f83335a).get("eventId");
        if (abstractC16597j4 != null && (abstractC16596i0M83240m = C16601l.m83240m(abstractC16597j4)) != null) {
            strMo83174e = abstractC16596i0M83240m.mo83174e();
        }
        String strM11903a2 = c2753g.m11903a(strMo83174e, 64);
        String strM11894b2 = c2754h.m11907b().m11894b();
        String str = NetworkUtil.NETWORK_CLASS_UNKNOWN;
        if (strM11894b2 == null) {
            strM11894b2 = NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
        String strM11893a2 = c2754h.m11907b().m11893a();
        if (strM11893a2 != null) {
            str = strM11893a2;
        }
        String str2 = strM11903a + " event=" + strM11903a2 + " mac=" + strM11894b2 + " channel=" + str;
        String strM11898a = m11898a(str2, c15510j0);
        Charset charset = C19605c.f98122b;
        byte[] bytes = strM11898a.getBytes(charset);
        bytes.getClass();
        if (bytes.length > 32768) {
            Map map = (Map) c15510j0.f83335a;
            C16584c0 c16584c0 = C16584c0.INSTANCE;
            c15510j0.f83335a = new C16590f0(C20795m0.m97649o(map, C20795m0.m97645k(C20238t.m95628a("exception", c16584c0), C20238t.m95628a("requestCurl", c16584c0), C20238t.m95628a("breadcrumbs", new C16583c(C20803r.m97725l())), C20238t.m95628a("truncated", C16601l.m83228a(Boolean.TRUE)))));
            strM11898a = m11898a(str2, c15510j0);
        }
        byte[] bytes2 = strM11898a.getBytes(charset);
        bytes2.getClass();
        if (bytes2.length <= 32768) {
            return strM11898a;
        }
        C16412h0.m82600a("诊断报告超过预算");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final String m11898a(String str, C15510j0 c15510j0) {
        C16592g0 c16592g0 = new C16592g0();
        C16599k.m83225d(c16592g0, ErrorBundle.SUMMARY_ENTRY, str);
        C16599k.m83225d(c16592g0, "detail", ((C16590f0) c15510j0.f83335a).toString());
        return c16592g0.m83197a().toString();
    }
}
