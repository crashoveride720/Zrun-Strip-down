package com.artillery.wechat.diagnostics;

import com.artillery.wechat.diagnostics.C2753g;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import no.InterfaceC16567l;
import np.AbstractC16597j;
import np.C16583c;
import np.C16590f0;
import np.C16592g0;
import np.C16599k;
import np.C16601l;
import okhttp3.HttpUrl;
import okhttp3.Request;
import p687vo.C19606c0;
import p687vo.C19618i0;
import p687vo.C19626o;
import p739xn.C20238t;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20796n;
import to.C18912h;

/* JADX INFO: renamed from: com.artillery.wechat.diagnostics.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2753g {

    /* JADX INFO: renamed from: a */
    public static final C2753g f13091a = new C2753g();

    /* JADX INFO: renamed from: a */
    public final String m11904a(Request request, List list) {
        request.getClass();
        list.getClass();
        HttpUrl httpUrlUrl = request.url();
        String strM93942u1 = C19618i0.m93942u1(httpUrlUrl.encodedPath(), 256);
        String str = httpUrlUrl.scheme() + "://" + httpUrlUrl.host() + SystemInfoUtil.COLON + httpUrlUrl.port() + strM93942u1 + (httpUrlUrl.querySize() > 0 ? "?parameters=REDACTED" : "");
        C16592g0 c16592g0 = new C16592g0();
        Iterator it = C20771a0.m97557w0(list, 16).iterator();
        while (it.hasNext()) {
            C16599k.m83225d(c16592g0, C19618i0.m93942u1((String) it.next(), 64), "<REDACTED>");
        }
        C16590f0 c16590f0M83197a = c16592g0.m83197a();
        StringBuilder sb2 = new StringBuilder("curl --request ");
        C2753g c2753g = f13091a;
        sb2.append(c2753g.m11902a(request.method()));
        sb2.append(' ');
        sb2.append(c2753g.m11902a(str));
        sb2.append(" --header 'Content-Type: application/json'");
        if (request.header("Authorization") != null) {
            sb2.append(" --header 'Authorization: <REDACTED>'");
        }
        if (request.header("Cookie") != null) {
            sb2.append(" --header 'Cookie: <REDACTED>'");
        }
        if (request.body() != null) {
            sb2.append(" --data-raw ");
            sb2.append(c2753g.m11902a(c16590f0M83197a.toString()));
        }
        return C19618i0.m93942u1(sb2.toString(), 4096);
    }

    /* JADX INFO: renamed from: a */
    public final String m11903a(String str, int i10) {
        if (str == null) {
            str = "";
        }
        return C19618i0.m93942u1(new C19626o("[A-Za-z0-9_+/=-]{40,}").m93976h(new C19626o("(?i)Bearer\\s+[^\\s,;]+").m93976h(new C19626o("(?i)(authorization|cookie|token|password|passwd|secret|api[_-]?key|ak|mac|chann?el|channle|wxid|appId|uuid)\\s*[\"']?\\s*[:=]\\s*(?:\"[^\"]*\"|'[^']*'|[^\\s,;}]+)").m93976h(new C19626o("(?i)https?://[^\\s\"<>]+").m93976h(C19618i0.m93942u1(str, C18912h.m91896h(i10, 8192)), "<URL_REDACTED>"), "$1=<REDACTED>"), "Bearer <REDACTED>"), "<LONG_VALUE_REDACTED>"), i10);
    }

    /* JADX INFO: renamed from: a */
    public final String m11902a(String str) {
        return "'" + C19606c0.m93824Q(str, "'", "'\"'\"'", false, 4, null) + "'";
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m11901a(C2753g c2753g, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1024;
        }
        return c2753g.m11903a(str, i10);
    }

    /* JADX INFO: renamed from: a */
    public final C16590f0 m11905a(Throwable th2) {
        C16590f0 c16590f0M83197a;
        th2.getClass();
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        ArrayList arrayList = new ArrayList();
        while (th2 != null && arrayList.size() < 4 && setNewSetFromMap.add(th2)) {
            C16592g0 c16592g0 = new C16592g0();
            C16599k.m83225d(c16592g0, "type", C19618i0.m93942u1(th2.getClass().getSimpleName(), 128));
            C16599k.m83225d(c16592g0, "message", m11901a(f13091a, th2.getMessage(), 0, 2, null));
            StackTraceElement[] stackTrace = th2.getStackTrace();
            stackTrace.getClass();
            C16599k.m83225d(c16592g0, "stack", C20771a0.m97542h0(C20796n.m97693i0(stackTrace, 16), "\n", null, null, 0, null, new InterfaceC16567l() { // from class: g8.a
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C2753g.m11900a((StackTraceElement) obj);
                }
            }, 30, null));
            arrayList.add(c16592g0.m83197a());
            th2 = th2.getCause();
        }
        AbstractC16597j abstractC16597j = (AbstractC16597j) C20771a0.m97534Z(arrayList);
        if (abstractC16597j == null || (c16590f0M83197a = C16601l.m83239l(abstractC16597j)) == null) {
            c16590f0M83197a = new C16592g0().m83197a();
        }
        return new C16590f0(C20795m0.m97650p(c16590f0M83197a, C20238t.m95628a("causes", new C16583c(C20771a0.m97527S(arrayList, 1)))));
    }

    /* JADX INFO: renamed from: a */
    public static final CharSequence m11900a(StackTraceElement stackTraceElement) {
        return f13091a.m11903a(stackTraceElement.toString(), 256);
    }
}
