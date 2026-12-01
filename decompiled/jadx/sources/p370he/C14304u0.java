package p370he;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.j60;
import com.google.android.gms.internal.ads.kq0;
import com.google.android.gms.internal.ads.p22;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import ke.AbstractC15331b;
import ke.C15330a;
import p515od.C16754g;
import p515od.EnumC16748c;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: renamed from: he.u0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14304u0 {

    /* JADX INFO: renamed from: a */
    public final Map f78935a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Map f78936b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Context f78937c;

    /* JADX INFO: renamed from: d */
    public final p22 f78938d;

    /* JADX INFO: renamed from: e */
    public final ExecutorService f78939e;

    public C14304u0(Context context, p22 p22Var, ExecutorService executorService) {
        this.f78937c = context;
        this.f78938d = p22Var;
        this.f78939e = executorService;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m75054a() {
        m75061h(true);
        m75061h(false);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m75055b(final Object obj, AbstractC15331b abstractC15331b) {
        final Pair pair = new Pair(abstractC15331b, Long.valueOf(C19070s.m92449o().mo89628b()));
        kq0.f51522f.execute(new Runnable() { // from class: he.t0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f78931a.m75057d(obj, pair);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m75056c(final boolean z10, C14308w0 c14308w0) {
        try {
            Map map = this.f78935a;
            Boolean boolValueOf = Boolean.valueOf(z10);
            C14308w0 c14308w1 = (C14308w0) map.get(boolValueOf);
            if (c14308w1 == null || c14308w1.m75072c() || c14308w1.m75070a() == null || c14308w0.m75070a() != null) {
                map.put(boolValueOf, c14308w0);
            }
            long jLongValue = (c14308w0.m75070a() != null ? (Long) j60.f50655f.m53280e() : (Long) j60.f50656g.m53280e()).longValue();
            final boolean z11 = c14308w0.m75070a() == null;
            kq0.f51520d.schedule(new Runnable() { // from class: he.q0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() throws Throwable {
                    this.f78874a.m75058e(z10, z11);
                }
            }, jLongValue, TimeUnit.SECONDS);
            Map map2 = this.f78936b;
            List list = (List) map2.get(boolValueOf);
            map2.put(boolValueOf, new ArrayList());
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    m75063j(c14308w0, (Pair) it.next(), false);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m75057d(Object obj, Pair pair) {
        boolean zAcceptThirdPartyCookies = false;
        if (obj instanceof WebView) {
            CookieManager cookieManagerMo98860a = C19070s.m92444j().mo98860a(this.f78937c);
            if (cookieManagerMo98860a != null) {
                zAcceptThirdPartyCookies = cookieManagerMo98860a.acceptThirdPartyCookies((WebView) obj);
            }
        }
        Map map = this.f78935a;
        Boolean boolValueOf = Boolean.valueOf(zAcceptThirdPartyCookies);
        C14308w0 c14308w0 = (C14308w0) map.get(boolValueOf);
        if (c14308w0 != null && !c14308w0.m75072c()) {
            m75063j(c14308w0, pair, true);
            return;
        }
        Map map2 = this.f78936b;
        List arrayList = (List) map2.get(boolValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map2.put(boolValueOf, arrayList);
        }
        arrayList.add(pair);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m75059f(boolean z10) throws Throwable {
        m75058e(z10, false);
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object m75060g(C16754g c16754g, C14306v0 c14306v0) {
        C15330a.m79277a(this.f78937c, EnumC16748c.BANNER, c16754g, c14306v0);
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: h */
    public final void m75061h(final boolean z10) {
        Map map = this.f78936b;
        Boolean boolValueOf = Boolean.valueOf(z10);
        if (map.containsKey(boolValueOf)) {
            return;
        }
        map.put(boolValueOf, new ArrayList());
        this.f78939e.submit(new Runnable() { // from class: he.r0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws Throwable {
                this.f78913a.m75059f(z10);
            }
        });
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final synchronized void m75058e(boolean z10, boolean z11) throws Throwable {
        Throwable th2;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("query_info_type", "requester_type_6");
                bundle.putBoolean("accept_3p_cookie", z10);
                Map map = this.f78935a;
                Boolean boolValueOf = Boolean.valueOf(z10);
                C14308w0 c14308w0 = (C14308w0) map.get(boolValueOf);
                int iM75073d = 0;
                if (z11 && c14308w0 != null) {
                    try {
                        iM75073d = c14308w0.m75073d() + 1;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                C14308w0 c14308w1 = (C14308w0) map.get(boolValueOf);
                final C14306v0 c14306v0 = new C14306v0(this, z10, iM75073d, c14308w1 == null ? null : Boolean.valueOf(c14308w1.m75074e()), this.f78938d);
                final C16754g c16754gM83885k = new C16754g.a().m83858c(AdMobAdapter.class, bundle).m83885k();
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43703Uc)).booleanValue()) {
                    this.f78939e.submit(new Callable() { // from class: he.s0
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            return this.f78927a.m75060g(c16754gM83885k, c14306v0);
                        }
                    });
                } else {
                    C15330a.m79277a(this.f78937c, EnumC16748c.BANNER, c16754gM83885k, c14306v0);
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m75063j(C14308w0 c14308w0, Pair pair, boolean z10) {
        c14308w0.m75075f();
        C15330a c15330aM75070a = c14308w0.m75070a();
        if (c15330aM75070a != null) {
            ((AbstractC15331b) pair.first).mo49057b(c15330aM75070a);
        } else {
            ((AbstractC15331b) pair.first).mo49056a(c14308w0.m75071b());
        }
        C14272g1.m75000e(this.f78938d, null, "sgpcr", new Pair("se", "query_g"), new Pair("ad_format", EnumC16748c.BANNER.name()), new Pair("rtype", Integer.toString(6)), new Pair("scar", SpeechSynthesizer.PARAM_OPEN_UPLOG), new Pair("lat_ms", Long.toString(C19070s.m92449o().mo89628b() - ((Long) pair.second).longValue())), new Pair("sgpc_h", Boolean.toString(z10)), new Pair("sgpc_rs", Boolean.toString(c14308w0.m75070a() != null)));
    }
}
