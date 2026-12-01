package com.google.android.gms.internal.ads;

import ae.C0186f;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.tts.client.SpeechSynthesizer;
import ge.C13943a;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p370he.C14272g1;
import p657ud.C19070s;
import p657ud.RunnableC19062k;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class e22 {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f46693a;

    /* JADX INFO: renamed from: b */
    public final bq0 f46694b;

    /* JADX INFO: renamed from: c */
    public final t53 f46695c;

    /* JADX INFO: renamed from: d */
    public final String f46696d;

    /* JADX INFO: renamed from: e */
    public final String f46697e;

    /* JADX INFO: renamed from: f */
    public final C9017gs f46698f;

    /* JADX INFO: renamed from: g */
    public final C13943a f46699g;

    /* JADX INFO: renamed from: h */
    public final Bundle f46700h = new Bundle();

    /* JADX INFO: renamed from: i */
    public final Context f46701i;

    public e22(Context context, p22 p22Var, bq0 bq0Var, t53 t53Var, String str, String str2, C9017gs c9017gs, C13943a c13943a) {
        ActivityManager.MemoryInfo memoryInfoM859p;
        ConcurrentHashMap concurrentHashMapM55951d = p22Var.m55951d();
        this.f46693a = concurrentHashMapM55951d;
        this.f46694b = bq0Var;
        this.f46695c = t53Var;
        this.f46696d = str;
        this.f46697e = str2;
        this.f46698f = c9017gs;
        this.f46699g = c13943a;
        this.f46701i = context;
        concurrentHashMapM55951d.put("ad_format", str2.toUpperCase(Locale.ROOT));
        m48505i();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue()) {
            Runtime runtime = Runtime.getRuntime();
            m48500d("rt_f", String.valueOf(runtime.freeMemory()));
            m48500d("rt_m", String.valueOf(runtime.maxMemory()));
            m48500d("rt_t", String.valueOf(runtime.totalMemory()));
            m48500d("wv_c", String.valueOf(C19070s.m92446l().m57516q()));
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43868e3)).booleanValue() && (memoryInfoM859p = C0186f.m859p(context)) != null) {
                m48500d("mem_avl", String.valueOf(memoryInfoM859p.availMem));
                m48500d("mem_tt", String.valueOf(memoryInfoM859p.totalMem));
                m48500d("low_m", true != memoryInfoM859p.lowMemory ? "0" : "1");
            }
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43993l3)).booleanValue()) {
            m48500d("ad_unit_id", t53Var.f56830g);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43886f3)).booleanValue()) {
            m48500d("mem_tier", c13943a.m73766a().name());
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43904g3)).booleanValue()) {
            m48500d("proc_tier", c13943a.m73767b().name());
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43909g8)).booleanValue()) {
            int iM75002g = C14272g1.m75002g(t53Var) - 1;
            if (iM75002g == 0) {
                concurrentHashMapM55951d.put("request_id", str);
                concurrentHashMapM55951d.put("scar", SpeechSynthesizer.PARAM_CLOSE_UPLOG);
                return;
            }
            if (iM75002g == 1) {
                concurrentHashMapM55951d.put("request_id", str);
                concurrentHashMapM55951d.put("se", "query_g");
            } else if (iM75002g == 2) {
                concurrentHashMapM55951d.put("se", "r_adinfo");
            } else if (iM75002g != 3) {
                concurrentHashMapM55951d.put("se", "r_both");
            } else {
                concurrentHashMapM55951d.put("se", "r_adstring");
            }
            concurrentHashMapM55951d.put("scar", SpeechSynthesizer.PARAM_OPEN_UPLOG);
            m48500d("ragent", t53Var.f56827d.zzp);
            m48500d("rtype", C14272g1.m74997b(C14272g1.m74998c(t53Var.f56827d)));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m48497a(l53 l53Var) {
        k53 k53Var = l53Var.f51866b;
        List list = k53Var.f51170a;
        if (!list.isEmpty()) {
            int i10 = ((z43) list.get(0)).f60743b;
            m48500d("ad_format", z43.m58511a(i10));
            if (i10 == 6) {
                this.f46693a.put("as", true != this.f46694b.m47210k() ? "0" : "1");
            }
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43744X2)).booleanValue()) {
            m48500d("mwl", Integer.toString(list.size()));
        }
        m48500d("gqi", k53Var.f51171b.f45117b);
    }

    /* JADX INFO: renamed from: b */
    public final void m48498b(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.containsKey("cnt")) {
            m48500d("network_coarse", Integer.toString(bundle.getInt("cnt")));
        }
        if (bundle.containsKey("gnt")) {
            m48500d("network_fine", Integer.toString(bundle.getInt("gnt")));
        }
    }

    /* JADX INFO: renamed from: c */
    public final Map m48499c() {
        return this.f46693a;
    }

    /* JADX INFO: renamed from: d */
    public final void m48500d(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f46693a.put(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized Bundle m48501e() {
        return this.f46700h;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m48502f(String str, long j10) {
        this.f46700h.putLong(str, j10);
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m48503g(Bundle bundle) {
        this.f46700h.putAll(bundle);
    }

    /* JADX INFO: renamed from: h */
    public final void m48504h() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44113rf)).booleanValue()) {
            m48500d("brr", true != this.f46695c.f56840q ? "0" : "1");
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m48505i() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43983kb)).booleanValue()) {
            InterfaceC8831bs interfaceC8831bsM49852b = this.f46698f.m49852b();
            if (interfaceC8831bsM49852b instanceof RunnableC19062k) {
                this.f46693a.put("asv", ((RunnableC19062k) interfaceC8831bsM49852b).m92411l());
                return;
            }
            boolean z10 = interfaceC8831bsM49852b instanceof ky0;
            ConcurrentHashMap concurrentHashMap = this.f46693a;
            if (z10) {
                concurrentHashMap.put("asv", ((ky0) interfaceC8831bsM49852b).m52071j());
            } else {
                concurrentHashMap.put("asv", "NA");
            }
        }
    }
}
