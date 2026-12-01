package com.google.android.gms.internal.ads;

import com.umeng.ccg.C11902a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class v22 {

    /* JADX INFO: renamed from: e */
    public final String f58302e;

    /* JADX INFO: renamed from: f */
    public final p22 f58303f;

    /* JADX INFO: renamed from: b */
    public final List f58299b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public boolean f58300c = false;

    /* JADX INFO: renamed from: d */
    public boolean f58301d = false;

    /* JADX INFO: renamed from: a */
    public final InterfaceC21190o1 f58298a = C19070s.m92446l().m57519t();

    public v22(String str, p22 p22Var) {
        this.f58302e = str;
        this.f58303f = p22Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m56823a(String str) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43659S2)).booleanValue()) {
            Map mapM56829g = m56829g();
            mapM56829g.put(C11902a.f67838w, "adapter_init_started");
            mapM56829g.put("ancn", str);
            this.f58299b.add(mapM56829g);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m56824b(String str) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43659S2)).booleanValue()) {
            Map mapM56829g = m56829g();
            mapM56829g.put(C11902a.f67838w, "adapter_init_finished");
            mapM56829g.put("ancn", str);
            this.f58299b.add(mapM56829g);
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m56825c(String str, String str2) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43659S2)).booleanValue()) {
            Map mapM56829g = m56829g();
            mapM56829g.put(C11902a.f67838w, "adapter_init_finished");
            mapM56829g.put("ancn", str);
            mapM56829g.put("rqe", str2);
            this.f58299b.add(mapM56829g);
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m56826d(String str) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43659S2)).booleanValue()) {
            Map mapM56829g = m56829g();
            mapM56829g.put(C11902a.f67838w, "aaia");
            mapM56829g.put("aair", "MalformedJson");
            this.f58299b.add(mapM56829g);
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m56827e() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43659S2)).booleanValue() && !this.f58300c) {
            Map mapM56829g = m56829g();
            mapM56829g.put(C11902a.f67838w, "init_started");
            this.f58299b.add(mapM56829g);
            this.f58300c = true;
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m56828f() {
        try {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43659S2)).booleanValue() && !this.f58301d) {
                Map mapM56829g = m56829g();
                mapM56829g.put(C11902a.f67838w, "init_finished");
                List list = this.f58299b;
                list.add(mapM56829g);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    this.f58303f.m55949b((Map) it.next());
                }
                this.f58301d = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final Map m56829g() {
        Map mapM54080h = this.f58303f.m54080h();
        mapM54080h.put("tms", Long.toString(C19070s.m92449o().mo89627a(), 10));
        mapM54080h.put("tid", this.f58298a.mo98918R0() ? "" : this.f58302e);
        return mapM54080h;
    }
}
