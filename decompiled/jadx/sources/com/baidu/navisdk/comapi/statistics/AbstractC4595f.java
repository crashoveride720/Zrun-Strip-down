package com.baidu.navisdk.comapi.statistics;

import android.os.Handler;
import android.os.Message;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.module.statistics.AbstractC5336a;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.ccg.C11902a;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.statistics.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4595f extends AbstractC5336a {

    /* JADX INFO: renamed from: a */
    private AbstractC4593d f21954a;

    /* JADX INFO: renamed from: b */
    private File f21955b;

    /* JADX INFO: renamed from: e */
    private String f21958e;

    /* JADX INFO: renamed from: f */
    private String f21959f;

    /* JADX INFO: renamed from: g */
    private long f21960g;

    /* JADX INFO: renamed from: h */
    private long f21961h;

    /* JADX INFO: renamed from: c */
    private Map<String, String> f21956c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    private Map<String, String> f21957d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i */
    private Handler f21962i = new a(mo20611h());

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.statistics.f$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (message.what != 100) {
                return;
            }
            AbstractC4595f.this.m20589a((String) message.obj, true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.statistics.f$b */
    public class b extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f21964a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, String str3) {
            super(str, str2);
            this.f21964a = str3;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            AbstractC4595f.this.m20590b(this.f21964a);
            return null;
        }
    }

    public AbstractC4595f(AbstractC4593d abstractC4593d) {
        this.f21954a = abstractC4593d;
    }

    @Deprecated
    /* JADX INFO: renamed from: n */
    private void m20591n() {
        if (this.f21956c.containsKey("tm_ms")) {
            return;
        }
        m20605c("tm_ms", this.f21961h + "");
    }

    /* JADX INFO: renamed from: o */
    private void m20592o() {
        Handler handler = this.f21962i;
        if (handler != null) {
            handler.removeMessages(100);
        }
    }

    /* JADX INFO: renamed from: p */
    private long m20593p() {
        if (this.f21960g == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f21961h = jCurrentTimeMillis;
            this.f21960g = jCurrentTimeMillis / 1000;
        }
        return this.f21960g;
    }

    /* JADX INFO: renamed from: a */
    public String m20596a(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(mo20611h(), "flush->isForce=" + z10);
        }
        if (m20613j()) {
            if (!LogUtil.LOGGABLE) {
                return "";
            }
            LogUtil.m37974e(mo20611h(), "flush->isIgnored = true, return !");
            return "";
        }
        m20593p();
        m20591n();
        String strM20616m = m20616m();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(mo20611h(), "flush->isForce=" + z10 + " tmpStatStr = " + strM20616m);
        }
        Handler handler = this.f21962i;
        if (handler != null) {
            if (z10) {
                handler.removeMessages(100);
                m20589a(strM20616m, true);
            } else if (!handler.hasMessages(100)) {
                Message messageObtainMessage = this.f21962i.obtainMessage();
                messageObtainMessage.what = 100;
                messageObtainMessage.obj = strM20616m;
                this.f21962i.sendMessageDelayed(messageObtainMessage, 5000L);
                return strM20616m;
            }
        }
        return strM20616m;
    }

    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(mo20611h(), "onEvent->Id=" + mo20606d() + ",isIgnored:" + m20613j() + ", uploadScene:" + i10);
            if (this.f21956c.containsKey("refer")) {
                LogUtil.m37974e(mo20611h(), mo20606d() + "-onEvent refer: " + this.f21956c.get("refer"));
            } else {
                LogUtil.m37974e(mo20611h(), mo20606d() + "-onEvent refer is not contains");
            }
        }
        m20592o();
        if (this.f21954a != null && !m20613j()) {
            m20591n();
            this.f21954a.mo20543a(m20594a(i10));
        }
        mo20615l();
    }

    /* JADX INFO: renamed from: c */
    public void m20605c(String str, String str2) {
        if (C7283p0.m38228d(str)) {
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        this.f21956c.put(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public abstract String mo20606d();

    /* JADX INFO: renamed from: d */
    public JSONObject m20607d(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            return m20586a(new JSONObject(str), !C7283p0.m38228d(str2) ? new JSONObject(str2) : null);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException(mo20611h(), e10);
            }
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: e */
    public int mo20608e() {
        return 1;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC4593d m20609f() {
        return this.f21954a;
    }

    /* JADX INFO: renamed from: g */
    public Map<String, String> m20610g() {
        return this.f21956c;
    }

    /* JADX INFO: renamed from: h */
    public abstract String mo20611h();

    /* JADX INFO: renamed from: i */
    public int mo20612i() {
        String strMo20606d = mo20606d();
        C4590a c4590aM20599b = m20599b();
        List<String> listM20528f = c4590aM20599b.m20528f();
        if (listM20528f != null && listM20528f.contains(strMo20606d)) {
            return 0;
        }
        List<String> listM20519b = c4590aM20599b.m20519b();
        if (listM20519b != null && listM20519b.contains(strMo20606d)) {
            return 3;
        }
        List<String> listM20527e = c4590aM20599b.m20527e();
        return (listM20527e == null || !listM20527e.contains(strMo20606d)) ? 0 : 1;
    }

    /* JADX INFO: renamed from: j */
    public boolean m20613j() {
        AbstractC4593d abstractC4593d = this.f21954a;
        return abstractC4593d != null && abstractC4593d.mo20549b(mo20606d());
    }

    /* JADX INFO: renamed from: k */
    public final void m20614k() {
        mo20600b(0);
    }

    /* JADX INFO: renamed from: l */
    public void mo20615l() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(mo20611h(), "reset-> ");
        }
        this.f21956c.clear();
        this.f21957d.clear();
        this.f21955b = null;
        this.f21960g = 0L;
        this.f21961h = 0L;
        this.f21958e = null;
        this.f21959f = null;
    }

    /* JADX INFO: renamed from: m */
    public String m20616m() {
        JSONObject jSONObjectM20597a;
        if (C7283p0.m38228d(this.f21958e)) {
            if (!this.f21956c.containsKey("refer")) {
                this.f21956c.put("refer", this.f21954a.mo20550c() + "");
            }
            jSONObjectM20597a = m20597a(this.f21956c, this.f21957d);
        } else {
            jSONObjectM20597a = m20607d(this.f21958e, this.f21959f);
        }
        return jSONObjectM20597a.toString();
    }

    /* JADX INFO: renamed from: c */
    public void m20604c(int i10) {
        m20605c(C11902a.f67825j, String.valueOf(i10));
        m20596a(false);
    }

    /* JADX INFO: renamed from: c */
    public String mo20603c() {
        return mo20606d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m20589a(String str, boolean z10) {
        if (m20613j()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(mo20611h(), "writeToFile->isIgnored=true,return !");
            }
        } else {
            if (z10) {
                C7418c.m39119a().mo39126c(new b(mo20611h() + "-writeToFile", null, str), new C7420e(202, 0));
                return;
            }
            m20590b(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m20595a() {
        if (this.f21954a == null) {
            return null;
        }
        m20593p();
        return this.f21954a.mo20547b() + WatchConstant.FAT_FS_ROOT + mo20603c() + JNISearchConst.LAYER_ID_DIVIDER + this.f21960g + ".txt";
    }

    /* JADX INFO: renamed from: a */
    public void m20598a(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(mo20611h(), "addCompleStatStr-> statStr:" + str);
        }
        this.f21958e = str;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m20585a(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            HashMap map2 = new HashMap(map);
            try {
                for (String str : map2.keySet()) {
                    String str2 = (String) map2.get(str);
                    jSONObject.put(str, str2 != null ? str2.trim() : "");
                }
            } catch (JSONException e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException(mo20611h() + "_getParam", e10);
                    e10.printStackTrace();
                }
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public C4596g m20594a(int i10) {
        C4596g c4596g = new C4596g();
        File file = this.f21955b;
        String absolutePath = file != null ? file.getAbsolutePath() : m20595a();
        c4596g.m20624c(C7261e0.m38065k() + C4666b.m21053f());
        c4596g.m20619a(absolutePath);
        c4596g.m20618a(Integer.parseInt(mo20606d()));
        c4596g.m20622b(m20616m());
        c4596g.m20621b(i10 != 1 ? mo20612i() : 1);
        return c4596g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m20590b(String str) {
        if (this.f21954a == null || C7283p0.m38228d(str)) {
            return;
        }
        File file = this.f21955b;
        if (file == null || !file.exists()) {
            this.f21955b = this.f21954a.mo20540a(m20595a());
            if (LogUtil.LOGGABLE) {
                String strMo20611h = mo20611h();
                StringBuilder sb2 = new StringBuilder("createCacheFile-> mCacheFile:");
                File file2 = this.f21955b;
                sb2.append(file2 == null ? null : file2.getAbsolutePath());
                LogUtil.m37974e(strMo20611h, sb2.toString());
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(mo20611h(), "writeToFile->mTmpStatStr=" + str);
        }
        File file3 = this.f21955b;
        if (file3 == null || !file3.exists()) {
            return;
        }
        this.f21954a.mo20545a(file3.getAbsolutePath(), str, false);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m20597a(Map<String, String> map, Map<String, String> map2) {
        return m20586a(m20585a(map), m20585a(map2));
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m20586a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("compare_sv", C7261e0.m38065k() + C4666b.m21053f());
            jSONObject3.put("lt", mo20608e());
            jSONObject3.put("tm", this.f21960g);
            jSONObject3.put("act", mo20606d() + "");
            jSONObject3.put("ActParam", jSONObject);
            if (jSONObject2 != null && jSONObject2.length() > 0) {
                jSONObject3.put("bu", jSONObject2);
                return jSONObject3;
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException(mo20611h(), e10);
            }
        }
        return jSONObject3;
    }

    /* JADX INFO: renamed from: b */
    public void m20601b(String str, String str2) {
        if (C7283p0.m38228d(str)) {
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        this.f21957d.put(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public void m20602b(boolean z10) {
        m20605c("car_system", String.valueOf(z10));
        m20596a(false);
    }

    /* JADX INFO: renamed from: b */
    public C4590a m20599b() {
        return this.f21954a.mo20539a();
    }
}
