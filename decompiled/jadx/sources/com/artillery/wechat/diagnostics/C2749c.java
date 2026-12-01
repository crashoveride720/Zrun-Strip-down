package com.artillery.wechat.diagnostics;

import com.efs.sdk.base.core.util.NetworkUtil;
import com.p259uc.crashsdk.export.CrashStatKey;
import java.io.IOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.channels.UnresolvedAddressException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.SSLException;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15521p;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import np.AbstractC16597j;
import np.C16583c;
import np.C16584c0;
import np.C16590f0;
import np.C16592g0;
import np.C16599k;
import np.C16601l;
import okhttp3.Request;
import p687vo.C19614g0;
import p687vo.C19618i0;
import p739xn.C20221e0;
import p739xn.C20238t;
import p765yn.C20771a0;
import p765yn.C20786i;
import p765yn.C20795m0;
import p766yo.C20831d3;

/* JADX INFO: renamed from: com.artillery.wechat.diagnostics.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2749c {

    /* JADX INFO: renamed from: a */
    public final String f13063a;

    /* JADX INFO: renamed from: b */
    public final boolean f13064b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16567l f13065c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC16556a f13066d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC16556a f13067e;

    /* JADX INFO: renamed from: f */
    public final String f13068f;

    /* JADX INFO: renamed from: g */
    public final long f13069g;

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean f13070h;

    /* JADX INFO: renamed from: i */
    public String f13071i;

    /* JADX INFO: renamed from: j */
    public String f13072j;

    /* JADX INFO: renamed from: k */
    public Integer f13073k;

    /* JADX INFO: renamed from: l */
    public Integer f13074l;

    /* JADX INFO: renamed from: m */
    public String f13075m;

    /* JADX INFO: renamed from: n */
    public C16590f0 f13076n;

    /* JADX INFO: renamed from: o */
    public C16590f0 f13077o;

    /* JADX INFO: renamed from: p */
    public int f13078p;

    /* JADX INFO: renamed from: q */
    public String f13079q;

    /* JADX INFO: renamed from: r */
    public String f13080r;

    /* JADX INFO: renamed from: s */
    public boolean f13081s;

    /* JADX INFO: renamed from: t */
    public C2748b f13082t;

    /* JADX INFO: renamed from: u */
    public C2750d f13083u;

    /* JADX INFO: renamed from: v */
    public final C20786i f13084v;

    /* JADX INFO: renamed from: com.artillery.wechat.diagnostics.c$a */
    public /* synthetic */ class a extends C15521p implements InterfaceC16556a {

        /* JADX INFO: renamed from: a */
        public static final a f13085a = new a();

        public a() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.diagnostics.c$b */
    public static final class b implements InterfaceC16556a {

        /* JADX INFO: renamed from: a */
        public static final b f13086a = new b();

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    public C2749c(String str, boolean z10, InterfaceC16567l interfaceC16567l, InterfaceC16556a interfaceC16556a, InterfaceC16556a interfaceC16556a2) {
        str.getClass();
        interfaceC16567l.getClass();
        interfaceC16556a.getClass();
        interfaceC16556a2.getClass();
        this.f13063a = str;
        this.f13064b = z10;
        this.f13065c = interfaceC16567l;
        this.f13066d = interfaceC16556a;
        this.f13067e = interfaceC16556a2;
        String string = UUID.randomUUID().toString();
        string.getClass();
        this.f13068f = string;
        this.f13069g = System.nanoTime();
        this.f13070h = new AtomicBoolean();
        this.f13071i = "prepare";
        this.f13072j = "UNKNOWN";
        this.f13080r = NetworkUtil.NETWORK_CLASS_UNKNOWN;
        this.f13082t = C2748b.f13060c.m11870a(null, null);
        this.f13083u = C2750d.f13087c.m11895a(null, null);
        this.f13084v = new C20786i();
    }

    /* JADX INFO: renamed from: a */
    public final void m11884a(Throwable th2, String str) {
        Object next;
        Boolean bool;
        String str2;
        Object objM83228a;
        Throwable th3;
        th2.getClass();
        str.getClass();
        try {
            synchronized (this) {
                try {
                    if (!this.f13070h.get()) {
                        if ((th2 instanceof CancellationException) && !(th2 instanceof C20831d3)) {
                            this.f13070h.set(true);
                        } else if (this.f13076n == null) {
                            ArrayList arrayList = new ArrayList();
                            loop0: for (Throwable cause = th2; cause != null && arrayList.size() < 8; cause = cause.getCause()) {
                                if (!arrayList.isEmpty()) {
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        if (((Throwable) it.next()) == cause) {
                                            break loop0;
                                        }
                                    }
                                }
                                arrayList.add(cause);
                            }
                            Iterator it2 = arrayList.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                                th3 = (Throwable) next;
                                if (th3 instanceof IOException) {
                                    break;
                                }
                            } while (!(th3 instanceof UnresolvedAddressException));
                            Throwable th4 = (Throwable) next;
                            if (th4 != null) {
                                try {
                                    bool = (Boolean) this.f13067e.invoke();
                                } catch (Throwable unused) {
                                    bool = null;
                                }
                            } else {
                                bool = null;
                            }
                            if (th4 != null && C15526s.m79938b(bool, Boolean.FALSE)) {
                                str2 = "NO_NETWORK";
                            } else if ((th4 instanceof UnknownHostException) || (th4 instanceof UnresolvedAddressException)) {
                                str2 = "DNS";
                            } else if (th4 instanceof SSLException) {
                                str2 = "TLS";
                            } else if (th4 instanceof SocketTimeoutException) {
                                String message = ((SocketTimeoutException) th4).getMessage();
                                if (message == null) {
                                    message = "";
                                }
                                str2 = C19614g0.m93891Y(C19618i0.m93942u1(message, 128), "connect", true) ? "CONNECT_TIMEOUT" : "READ_TIMEOUT";
                            } else if ((th4 instanceof ConnectException) || (th4 instanceof NoRouteToHostException)) {
                                str2 = "CONNECT_FAILED";
                            } else {
                                str2 = th4 instanceof IOException ? "NETWORK_IO" : str;
                            }
                            if (th4 != null) {
                                str = "NETWORK";
                            }
                            m11881a(str, str2, (th4 == null ? th2 : th4).getMessage(), null);
                            if (th4 != null) {
                                Map mapM97642h = this.f13076n;
                                if (mapM97642h == null) {
                                    mapM97642h = C20795m0.m97642h();
                                }
                                if (bool == null || (objM83228a = C16601l.m83228a(bool)) == null) {
                                    objM83228a = C16584c0.INSTANCE;
                                }
                                this.f13076n = new C16590f0(C20795m0.m97650p(mapM97642h, C20238t.m95628a("networkAvailable", objM83228a)));
                            }
                            this.f13077o = C2753g.f13091a.m11905a(th2);
                            m11888b(this.f13071i, "failed");
                        }
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11888b(String str, String str2) {
        if (this.f13084v.size() >= 16) {
            this.f13084v.removeFirst();
        }
        C20786i c20786i = this.f13084v;
        C16592g0 c16592g0 = new C16592g0();
        C16599k.m83225d(c16592g0, "stage", C19618i0.m93942u1(str, 64));
        C16599k.m83225d(c16592g0, "result", C19618i0.m93942u1(str2, 32));
        C16599k.m83224c(c16592g0, "elapsedMs", Long.valueOf((System.nanoTime() - this.f13069g) / ((long) CrashStatKey.STATS_REPORT_FINISHED)));
        c20786i.addLast(c16592g0.m83197a());
    }

    /* JADX INFO: renamed from: c */
    public final void m11890c(String str, String str2) {
        try {
            synchronized (this) {
                try {
                    if (!this.f13070h.get()) {
                        this.f13083u = C2750d.f13087c.m11895a(str, str2);
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11889c() {
        try {
            this.f13070h.set(true);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11887b(String str) {
        try {
            synchronized (this) {
                try {
                    if (!this.f13070h.get() && str != null && !C19614g0.m93923o0(str)) {
                        this.f13082t = C2748b.f13060c.m11870a(this.f13082t.m11869b(), str);
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11885b() {
        try {
            synchronized (this) {
                try {
                    if (!this.f13070h.get()) {
                        this.f13081s = true;
                        m11888b("scan", "success");
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11886b(int i10) {
        try {
            synchronized (this) {
                try {
                    if (!this.f13070h.get()) {
                        this.f13073k = Integer.valueOf(i10);
                        if (200 > i10 || i10 >= 300) {
                            m11881a("HTTP", "HTTP", "HTTP " + i10, null);
                        }
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public /* synthetic */ C2749c(String str, boolean z10, InterfaceC16567l interfaceC16567l, InterfaceC16556a interfaceC16556a, InterfaceC16556a interfaceC16556a2, int i10, C15509j c15509j) {
        this(str, z10, interfaceC16567l, (i10 & 8) != 0 ? a.f13085a : interfaceC16556a, (i10 & 16) != 0 ? b.f13086a : interfaceC16556a2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11876a(int i10) {
        boolean z10;
        try {
            synchronized (this) {
                z10 = this.f13081s || this.f13076n != null;
            }
            if (z10) {
                m11878a(Integer.valueOf(i10), "扫码后未完成登录", "QR_TIMEOUT");
            } else {
                m11875a();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11874a(C2749c c2749c, Throwable th2, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "LOCAL";
        }
        c2749c.m11884a(th2, str);
    }

    /* JADX INFO: renamed from: a */
    public final void m11881a(String str, String str2, String str3, String str4) {
        AbstractC16597j abstractC16597jM83230c;
        this.f13072j = C19618i0.m93942u1(str2, 64);
        C16592g0 c16592g0 = new C16592g0();
        C16599k.m83225d(c16592g0, "type", C19618i0.m93942u1(str, 64));
        C2753g c2753g = C2753g.f13091a;
        C16599k.m83225d(c16592g0, "message", C2753g.m11901a(c2753g, str3, 0, 2, null));
        if (str4 == null || (abstractC16597jM83230c = C16601l.m83230c(C2753g.m11901a(c2753g, str4, 0, 2, null))) == null) {
            abstractC16597jM83230c = C16584c0.INSTANCE;
        }
        c16592g0.m83198b("serverMessage", abstractC16597jM83230c);
        this.f13076n = c16592g0.m83197a();
    }

    /* JADX INFO: renamed from: a */
    public final void m11875a() {
        m11889c();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11872a(C2749c c2749c, Integer num, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "LOCAL";
        }
        c2749c.m11878a(num, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m11878a(Integer num, String str, String str2) {
        AbstractC16597j abstractC16597jM83229b;
        AbstractC16597j abstractC16597jM83229b2;
        AbstractC16597j abstractC16597jM83229b3;
        AbstractC16597j abstractC16597jM83230c;
        str.getClass();
        str2.getClass();
        try {
            synchronized (this) {
                try {
                    if (this.f13070h.compareAndSet(false, true)) {
                        if (this.f13076n == null) {
                            m11881a(str2, str2, str, null);
                        }
                        m11888b(this.f13071i, "failed");
                        long jLongValue = ((Number) this.f13066d.invoke()).longValue();
                        C16592g0 c16592g0 = new C16592g0();
                        C16599k.m83224c(c16592g0, "schemaVersion", 1);
                        C16599k.m83225d(c16592g0, "eventId", UUID.randomUUID().toString());
                        C16599k.m83225d(c16592g0, "attemptId", this.f13068f);
                        C16599k.m83224c(c16592g0, "occurredAt", Long.valueOf(jLongValue));
                        C16599k.m83225d(c16592g0, "operation", C19618i0.m93942u1(this.f13063a, 64));
                        C16599k.m83225d(c16592g0, "stage", this.f13071i);
                        C16599k.m83225d(c16592g0, "category", this.f13072j);
                        if (num == null || (abstractC16597jM83229b = C16601l.m83229b(num)) == null) {
                            abstractC16597jM83229b = C16584c0.INSTANCE;
                        }
                        c16592g0.m83198b("sdkErrorCode", abstractC16597jM83229b);
                        Integer num2 = this.f13073k;
                        if (num2 == null || (abstractC16597jM83229b2 = C16601l.m83229b(num2)) == null) {
                            abstractC16597jM83229b2 = C16584c0.INSTANCE;
                        }
                        c16592g0.m83198b("httpStatus", abstractC16597jM83229b2);
                        Integer num3 = this.f13074l;
                        if (num3 == null || (abstractC16597jM83229b3 = C16601l.m83229b(num3)) == null) {
                            abstractC16597jM83229b3 = C16584c0.INSTANCE;
                        }
                        c16592g0.m83198b("businessCode", abstractC16597jM83229b3);
                        C16599k.m83224c(c16592g0, "durationMs", Long.valueOf((System.nanoTime() - this.f13069g) / ((long) CrashStatKey.STATS_REPORT_FINISHED)));
                        C16599k.m83224c(c16592g0, "retryCount", Integer.valueOf(this.f13078p));
                        C16599k.m83225d(c16592g0, "configSource", this.f13080r);
                        AbstractC16597j abstractC16597j = this.f13076n;
                        if (abstractC16597j == null) {
                            abstractC16597j = C16584c0.INSTANCE;
                        }
                        c16592g0.m83198b("originalCause", abstractC16597j);
                        AbstractC16597j abstractC16597j2 = this.f13077o;
                        if (abstractC16597j2 == null) {
                            abstractC16597j2 = C16584c0.INSTANCE;
                        }
                        c16592g0.m83198b("exception", abstractC16597j2);
                        String str3 = this.f13075m;
                        if (str3 == null || (abstractC16597jM83230c = C16601l.m83230c(str3)) == null) {
                            abstractC16597jM83230c = C16584c0.INSTANCE;
                        }
                        c16592g0.m83198b("requestCurl", abstractC16597jM83230c);
                        c16592g0.m83198b("breadcrumbs", new C16583c(C20771a0.m97515D0(this.f13084v)));
                        this.f13065c.invoke(new C2754h(this.f13064b, jLongValue, c16592g0.m83197a(), this.f13082t, this.f13083u));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11882a(String str, String str2, boolean z10) {
        str.getClass();
        str2.getClass();
        try {
            synchronized (this) {
                try {
                    if (!this.f13070h.get()) {
                        String strM93942u1 = C19618i0.m93942u1(str, 64);
                        this.f13071i = strM93942u1;
                        if (z10) {
                            this.f13075m = null;
                            this.f13073k = null;
                            this.f13074l = null;
                            this.f13076n = null;
                            this.f13077o = null;
                        }
                        m11888b(strM93942u1, str2);
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11879a(String str) {
        str.getClass();
        try {
            synchronized (this) {
                try {
                    if (!this.f13070h.get()) {
                        this.f13080r = C19618i0.m93942u1(str, 32);
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11880a(String str, String str2) {
        try {
            synchronized (this) {
                try {
                    if (!this.f13070h.get()) {
                        this.f13082t = C2748b.f13060c.m11870a(str, str2);
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11883a(String str, Request request, List list) {
        str.getClass();
        request.getClass();
        list.getClass();
        try {
            synchronized (this) {
                try {
                    if (!this.f13070h.get()) {
                        String strM93942u1 = C19618i0.m93942u1(str, 64);
                        this.f13071i = strM93942u1;
                        if (C15526s.m79938b(this.f13079q, strM93942u1) && this.f13076n != null) {
                            this.f13078p++;
                        }
                        this.f13079q = this.f13071i;
                        this.f13075m = C2753g.f13091a.m11904a(request, list);
                        this.f13073k = null;
                        this.f13074l = null;
                        this.f13076n = null;
                        this.f13077o = null;
                        this.f13072j = "UNKNOWN";
                        m11888b(this.f13071i, "request");
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11877a(Integer num, String str) {
        try {
            synchronized (this) {
                try {
                    if (!this.f13070h.get()) {
                        this.f13074l = num;
                        if (this.f13076n == null) {
                            m11881a("BUSINESS", "BUSINESS", str, str);
                        }
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11873a(C2749c c2749c, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "started";
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        c2749c.m11882a(str, str2, z10);
    }
}
