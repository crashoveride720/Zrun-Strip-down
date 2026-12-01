package com.efs.sdk.memleaksdk.monitor.internal;

import com.umeng.ccg.C11902a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.aa */
/* JADX INFO: loaded from: classes3.dex */
public class C8348aa {

    /* JADX INFO: renamed from: a */
    public c f40327a = new c();

    /* JADX INFO: renamed from: b */
    public List<b> f40328b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public List<a> f40329c = new ArrayList();

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.aa$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f40330a;

        /* JADX INFO: renamed from: b */
        public String f40331b;

        /* JADX INFO: renamed from: c */
        public String f40332c;

        /* JADX INFO: renamed from: a */
        public JSONObject m44118a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("className", this.f40330a);
                jSONObject.put("instanceCount", this.f40331b);
                jSONObject.put("leakInstanceCount", this.f40332c);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.aa$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public Integer f40333a;

        /* JADX INFO: renamed from: b */
        public String f40334b;

        /* JADX INFO: renamed from: c */
        public String f40335c;

        /* JADX INFO: renamed from: d */
        public String f40336d;

        /* JADX INFO: renamed from: e */
        public String f40337e;

        /* JADX INFO: renamed from: f */
        public String f40338f;

        /* JADX INFO: renamed from: g */
        public List<a> f40339g = new ArrayList();

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.aa$b$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public String f40340a;
        }

        /* JADX INFO: renamed from: a */
        public JSONObject m44119a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("instanceCount", this.f40333a);
                jSONObject.put("leakReason", this.f40334b);
                jSONObject.put("retainedSize", this.f40338f);
                jSONObject.put("gcRoot", this.f40335c);
                jSONObject.put("className", this.f40336d);
                jSONObject.put(C11902a.f67839x, this.f40337e);
                JSONArray jSONArray = new JSONArray();
                for (int size = this.f40339g.size() - 1; size > -1; size--) {
                    jSONArray.put(this.f40339g.get(size).f40340a);
                }
                jSONObject.put("referenceChain", jSONArray);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.aa$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public String f40341a;

        /* JADX INFO: renamed from: b */
        public String f40342b;

        /* JADX INFO: renamed from: c */
        public List<String> f40343c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public List<String> f40344d = new ArrayList();

        /* JADX INFO: renamed from: e */
        public String f40345e;

        /* JADX INFO: renamed from: f */
        public String f40346f;

        /* JADX INFO: renamed from: g */
        public String f40347g;

        /* JADX INFO: renamed from: h */
        public String f40348h;

        /* JADX INFO: renamed from: i */
        public String f40349i;

        /* JADX INFO: renamed from: j */
        public String f40350j;

        /* JADX INFO: renamed from: k */
        public String f40351k;

        /* JADX INFO: renamed from: l */
        public String f40352l;

        /* JADX INFO: renamed from: m */
        public String f40353m;

        /* JADX INFO: renamed from: n */
        public String f40354n;

        /* JADX INFO: renamed from: o */
        public String f40355o;

        /* JADX INFO: renamed from: p */
        public String f40356p;

        /* JADX INFO: renamed from: a */
        public JSONObject m44120a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("threadCount", this.f40341a);
                jSONObject.put("fdCount", this.f40342b);
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = this.f40343c.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("threadList", jSONArray);
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it2 = this.f40344d.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next());
                }
                jSONObject.put("fdList", jSONArray2);
                jSONObject.put("sdkInt", this.f40345e);
                jSONObject.put("manufacture", this.f40346f);
                jSONObject.put("buildModel", this.f40347g);
                jSONObject.put("appVersion", this.f40348h);
                jSONObject.put("currentPage", this.f40349i);
                jSONObject.put("usageSeconds", this.f40350j);
                jSONObject.put("nowTime", this.f40351k);
                jSONObject.put("dumpReason", this.f40352l);
                jSONObject.put("analysisReason", this.f40353m);
                jSONObject.put("sdkVersion", this.f40354n);
                jSONObject.put("filterInstanceTime", this.f40355o);
                jSONObject.put("findGCPathTime", this.f40356p);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m44116a() {
        return !this.f40328b.isEmpty();
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m44117b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("runningInfo", this.f40327a.m44120a());
            JSONArray jSONArray = new JSONArray();
            Iterator<b> it = this.f40328b.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m44119a());
            }
            jSONObject.put("gcPaths", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator<a> it2 = this.f40329c.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next().m44118a());
            }
            jSONObject.put("classInfos", jSONArray2);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
