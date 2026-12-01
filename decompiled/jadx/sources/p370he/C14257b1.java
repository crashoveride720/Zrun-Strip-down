package p370he;

import android.text.TextUtils;
import android.util.Pair;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.e22;
import com.google.android.gms.internal.ads.kq0;
import com.google.android.gms.internal.ads.p22;
import com.umeng.ccg.C11902a;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: renamed from: he.b1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14257b1 {

    /* JADX INFO: renamed from: h */
    public final p22 f78794h;

    /* JADX INFO: renamed from: i */
    public Map f78795i;

    /* JADX INFO: renamed from: f */
    public final ArrayDeque f78792f = new ArrayDeque();

    /* JADX INFO: renamed from: g */
    public final ArrayDeque f78793g = new ArrayDeque();

    /* JADX INFO: renamed from: a */
    public final int f78787a = ((Integer) C19327a0.m93451c().m58502d(b40.f43873e8)).intValue();

    /* JADX INFO: renamed from: b */
    public final long f78788b = ((Long) C19327a0.m93451c().m58502d(b40.f43891f8)).longValue();

    /* JADX INFO: renamed from: c */
    public final boolean f78789c = ((Boolean) C19327a0.m93451c().m58502d(b40.f43962j8)).booleanValue();

    /* JADX INFO: renamed from: d */
    public final boolean f78790d = ((Boolean) C19327a0.m93451c().m58502d(b40.f43945i8)).booleanValue();

    /* JADX INFO: renamed from: e */
    public final Map f78791e = Collections.synchronizedMap(new C14312y0(this));

    public C14257b1(p22 p22Var) {
        this.f78794h = p22Var;
    }

    /* JADX INFO: renamed from: l */
    public static final void m74979l(Map map, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m74980a(String str, String str2, e22 e22Var) {
        this.f78791e.put(str, new C14314z0(Long.valueOf(C19070s.m92449o().mo89628b()), str2, new HashSet()));
        m74988i();
        m74989j(e22Var);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized String m74981b(String str, e22 e22Var) {
        C14314z0 c14314z0 = (C14314z0) this.f78791e.get(str);
        e22Var.m48499c().put("request_id", str);
        if (c14314z0 == null) {
            e22Var.m48499c().put("mhit", SpeechSynthesizer.PARAM_CLOSE_UPLOG);
            return null;
        }
        e22Var.m48499c().put("mhit", SpeechSynthesizer.PARAM_OPEN_UPLOG);
        return c14314z0.f78960b;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m74982c(String str) {
        this.f78791e.remove(str);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m74983d(String str, String str2) {
        C14314z0 c14314z0 = (C14314z0) this.f78791e.get(str);
        return c14314z0 != null && c14314z0.f78961c.contains(str2);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m74984e(String str, String str2, int i10) {
        C14314z0 c14314z0 = (C14314z0) this.f78791e.get(str);
        if (c14314z0 == null) {
            return false;
        }
        Set set = c14314z0.f78961c;
        set.add(str2);
        return set.size() < i10;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m74985f(e22 e22Var, ArrayDeque arrayDeque, ArrayDeque arrayDeque2) {
        m74990k(e22Var, arrayDeque, "to");
        m74990k(e22Var, arrayDeque2, MapBundleKey.MapObjKey.OBJ_OFFSET);
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int m74986g() {
        return this.f78787a;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ ArrayDeque m74987h() {
        return this.f78792f;
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m74988i() {
        long jMo89628b = C19070s.m92449o().mo89628b();
        try {
            Iterator it = this.f78791e.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (jMo89628b - ((C14314z0) entry.getValue()).f78959a.longValue() <= this.f78788b) {
                    break;
                }
                this.f78793g.add(new Pair((String) entry.getKey(), ((C14314z0) entry.getValue()).f78960b));
                it.remove();
                throw th;
            }
        } catch (ConcurrentModificationException e10) {
            C19070s.m92446l().m57511l(e10, "QueryJsonMap.removeExpiredEntries");
        }
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m74989j(final e22 e22Var) {
        if (this.f78789c) {
            ArrayDeque arrayDeque = this.f78793g;
            final ArrayDeque arrayDequeClone = arrayDeque.clone();
            arrayDeque.clear();
            ArrayDeque arrayDeque2 = this.f78792f;
            final ArrayDeque arrayDequeClone2 = arrayDeque2.clone();
            arrayDeque2.clear();
            kq0.f51517a.execute(new Runnable() { // from class: he.a1
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f78776a.m74985f(e22Var, arrayDequeClone, arrayDequeClone2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m74990k(e22 e22Var, ArrayDeque arrayDeque, String str) {
        Pair pair;
        while (!arrayDeque.isEmpty()) {
            Pair pair2 = (Pair) arrayDeque.poll();
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(e22Var.m48499c());
            this.f78795i = concurrentHashMap;
            concurrentHashMap.put(C11902a.f67838w, "ev");
            this.f78795i.put("e_r", str);
            this.f78795i.put("e_id", (String) pair2.first);
            if (this.f78790d) {
                try {
                    JSONObject jSONObject = new JSONObject((String) pair2.second);
                    pair = new Pair(C14272g1.m74997b(jSONObject.getJSONObject("extras").getString("query_info_type")), jSONObject.getString("request_agent"));
                } catch (JSONException unused) {
                    pair = new Pair("", "");
                }
                m74979l(this.f78795i, "e_type", (String) pair.first);
                m74979l(this.f78795i, "e_agent", (String) pair.second);
            }
            this.f78794h.m55949b(this.f78795i);
        }
    }
}
