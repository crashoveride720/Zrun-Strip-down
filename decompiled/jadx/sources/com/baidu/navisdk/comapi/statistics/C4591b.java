package com.baidu.navisdk.comapi.statistics;

import android.content.Context;
import android.os.Message;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4692h;
import com.baidu.navisdk.jni.nativeif.JNIStatisticsControl;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7282p;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.C7385a;
import com.baidu.navisdk.util.statistic.InterfaceC7395h;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.statistics.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4591b extends AbstractC4593d {

    /* JADX INFO: renamed from: h */
    private static InterfaceC7395h f21933h;

    /* JADX INFO: renamed from: i */
    private static C4591b f21934i;

    /* JADX INFO: renamed from: a */
    private final C4592c f21935a;

    /* JADX INFO: renamed from: b */
    JNIStatisticsControl f21936b;

    /* JADX INFO: renamed from: c */
    private final C4594e f21937c;

    /* JADX INFO: renamed from: d */
    private final C4594e f21938d;

    /* JADX INFO: renamed from: e */
    private final C4590a f21939e;

    /* JADX INFO: renamed from: f */
    private final C7385a f21940f;

    /* JADX INFO: renamed from: g */
    private final C7282p.b f21941g;

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.statistics.b$b */
    public class b extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f21943a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f21944b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C4591b c4591b, String str, String str2, String str3, String str4) {
            super(str, str2);
            this.f21943a = str3;
            this.f21944b = str4;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C7294v.m38314b(this.f21943a, this.f21944b);
            return null;
        }
    }

    private C4591b() {
        new HashMap();
        this.f21937c = new C4594e();
        this.f21938d = new C4594e();
        this.f21939e = new C4590a();
        this.f21940f = new C7385a();
        this.f21941g = new a();
        this.f21936b = JNIStatisticsControl.sInstance;
        this.f21935a = new C4592c();
    }

    /* JADX INFO: renamed from: f */
    public static C4591b m20535f() {
        if (f21934i == null) {
            f21934i = new C4591b();
        }
        return f21934i;
    }

    /* JADX INFO: renamed from: g */
    private void m20536g() {
        C7282p.m38198d().m38201a(this.f21941g);
        C7282p.m38198d().m38202a(11, -1, -1, null, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m20537h() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics_BNStatisticsManager", "pushSessionInBatches->mBatchesSessiton.size=" + this.f21938d.m20584d());
        }
        C4594e c4594eM20582b = this.f21938d.m20582b();
        this.f21938d.m20579a();
        this.f21935a.m20568a(c4594eM20582b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m20538i() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics_BNStatisticsManager", "pushSessionWithNaviFinish->session.size=" + this.f21937c.m20584d() + ", mBatchesSessiton.size=" + this.f21938d.m20584d());
        }
        C4594e c4594e = new C4594e();
        c4594e.m20581a(this.f21937c.m20583c());
        c4594e.m20581a(this.f21938d.m20583c());
        this.f21937c.m20579a();
        this.f21938d.m20579a();
        this.f21935a.m20568a(c4594e);
    }

    /* JADX INFO: renamed from: a */
    public void m20546a(JSONObject jSONObject) {
        int iOptInt;
        if (jSONObject != null) {
            try {
                int iOptInt2 = jSONObject.optInt("max_content_size", 0);
                if (iOptInt2 > 0) {
                    this.f21939e.m20520b(iOptInt2);
                }
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException("Statistics_BNStatisticsManager", e10);
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("upload_config");
            if (jSONObjectOptJSONObject != null) {
                try {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("real_time_upload");
                    if (jSONObjectOptJSONObject2 != null) {
                        this.f21939e.m20526d(jSONObjectOptJSONObject2.optString("ids", ""));
                    }
                } catch (Exception e11) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.printException("Statistics_BNStatisticsManager", e11);
                    }
                }
                try {
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("batch_upload");
                    if (jSONObjectOptJSONObject3 != null) {
                        this.f21939e.m20518a(jSONObjectOptJSONObject3.optString("ids", ""));
                        int iOptInt3 = jSONObjectOptJSONObject3.optInt("batch_max_count", 0);
                        if (iOptInt3 > 0) {
                            this.f21939e.m20517a(iOptInt3);
                        }
                    }
                } catch (Exception e12) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.printException("Statistics_BNStatisticsManager", e12);
                    }
                }
                try {
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("navi_finish_upload");
                    if (jSONObjectOptJSONObject4 != null) {
                        this.f21939e.m20524c(jSONObjectOptJSONObject4.optString("ids", ""));
                    }
                } catch (Exception e13) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.printException("Statistics_BNStatisticsManager", e13);
                    }
                }
            }
            try {
                JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("userOp_config");
                if (jSONObjectOptJSONObject5 != null && (iOptInt = jSONObjectOptJSONObject5.optInt("userOp_max_content_size", 0)) > 0) {
                    this.f21939e.m20523c(iOptInt);
                }
            } catch (Exception e14) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException("Statistics_BNStatisticsManager", e14);
                }
            }
            try {
                this.f21939e.m20521b(jSONObject.optString("ignored", ""));
            } catch (Exception e15) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException("Statistics_BNStatisticsManager", e15);
                }
            }
        }
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4593d
    /* JADX INFO: renamed from: b */
    public boolean mo20549b(String str) {
        List<String> listM20522c = mo20539a().m20522c();
        return listM20522c != null && listM20522c.contains(str);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4593d
    /* JADX INFO: renamed from: c */
    public void mo20551c(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics_BNStatisticsManager", "uploadHistoryStatistics-> historyFolderPath=" + str);
        }
        if (C7283p0.m38228d(str)) {
            return;
        }
        this.f21935a.m20576c(str);
    }

    /* JADX INFO: renamed from: d */
    public void m20552d() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics_BNStatisticsManager", "init->");
        }
        m20536g();
        this.f21940f.m38933a();
        this.f21936b.init(C7261e0.m38052d(), C7261e0.m38054e());
    }

    /* JADX INFO: renamed from: e */
    public void m20554e() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics_BNStatisticsManager", "upLoadStatistics->");
        }
        if (C7257c0.m38017d(C4665a.m20958c().m20959a())) {
            C7282p.m38198d().m38202a(13, -1, -1, null, 0L);
            C7282p.m38198d().m38200a(1);
            C7282p.m38198d().m38202a(1, 0, 0, null, 0L);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    private void m20532b(String str, String str2) {
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4593d
    /* JADX INFO: renamed from: b */
    public String mo20547b() {
        return this.f21935a.m20566a();
    }

    /* JADX INFO: renamed from: b */
    public void m20548b(C4596g c4596g) {
        if (c4596g != null) {
            this.f21937c.m20580a(c4596g);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public void m20553d(String str) {
        m20532b(str, "1");
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4593d
    /* JADX INFO: renamed from: c */
    public int mo20550c() {
        InterfaceC4692h interfaceC4692hM21153c = C4678c.m21147p().m21153c();
        if (interfaceC4692hM21153c != null) {
            return interfaceC4692hM21153c.mo21183c();
        }
        return 1;
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public void m20541a(int i10) {
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4593d
    /* JADX INFO: renamed from: a */
    public C4590a mo20539a() {
        return this.f21939e;
    }

    /* JADX INFO: renamed from: a */
    public void m20542a(Context context, String str, String str2) {
        InterfaceC7395h interfaceC7395h = f21933h;
        if (interfaceC7395h == null || context == null) {
            return;
        }
        interfaceC7395h.m38986a(context, str, str2);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4593d
    /* JADX INFO: renamed from: a */
    public void mo20543a(C4596g c4596g) {
        if (c4596g != null) {
            C7282p.m38198d().m38202a(12, 0, 0, c4596g, 0L);
        }
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4593d
    /* JADX INFO: renamed from: a */
    public void mo20545a(String str, String str2, boolean z10) {
        if (z10) {
            C7418c.m39119a().mo39126c(new b(this, "Statistics_BNStatisticsManager-flush", null, str, str2), new C7420e(202, 0));
        } else {
            C7294v.m38314b(str, str2);
        }
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4593d
    /* JADX INFO: renamed from: a */
    public File mo20540a(String str) {
        File file = null;
        try {
            File file2 = new File(str);
            try {
                if (!file2.exists()) {
                    if (!file2.getParentFile().exists()) {
                        file2.getParentFile().mkdirs();
                    }
                    if (!file2.createNewFile()) {
                        return null;
                    }
                }
                return file2;
            } catch (IOException e10) {
                e = e10;
                file = file2;
                EnumC7268i enumC7268i = EnumC7268i.STATISTICS;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38115c("createCacheFile cause=" + e.getCause() + "detail:" + e);
                }
                return file;
            }
        } catch (IOException e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20544a(String str, String str2) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics_BNStatisticsManager", "pushStatistics->cacheFilePath=" + str2);
        }
        if (!C7283p0.m38228d(str2) && C7257c0.m38017d(C4665a.m20958c().m20959a())) {
            if (this.f21935a.m20574b(str2) && str != null) {
                File file = new File(str);
                boolean zDelete = file.exists() ? file.delete() : false;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Statistics_BNStatisticsManager", "pushStatistics->上报成功，删除缓存文件, delFile=" + zDelete);
                    return;
                }
                return;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Statistics_BNStatisticsManager", "pushStatistics->上报失败，缓存统计文件, file=" + str);
            }
            C7294v.m38314b(str, str2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.statistics.b$a */
    public class a extends C7282p.b {
        public a() {
        }

        @Override // com.baidu.navisdk.util.common.C7282p.b
        /* JADX INFO: renamed from: a */
        public void mo20556a(Message message) {
            switch (message.what) {
                case 11:
                    C4591b.this.f21935a.m20572b();
                    C4591b.this.m20554e();
                    break;
                case 12:
                    Object obj = message.obj;
                    if (obj != null && (obj instanceof C4596g)) {
                        C4596g c4596g = (C4596g) obj;
                        int iM20626e = c4596g.m20626e();
                        if (iM20626e == 1) {
                            C4591b.this.mo20545a(c4596g.m20617a(), c4596g.m20623c(), false);
                            C4591b.this.m20548b(c4596g);
                            int iM20620b = c4596g.m20620b();
                            if (50003 == c4596g.m20620b()) {
                                if (LogUtil.LOGGABLE) {
                                    LogUtil.m37974e("Statistics_BNStatisticsManager", "ONEVEN->导航结束，上传所有统计!");
                                }
                                C4591b.this.m20538i();
                            } else if (LogUtil.LOGGABLE) {
                                LogUtil.m37974e("Statistics_BNStatisticsManager", "ONEVEN->" + iM20620b + "添加到缓存集合，导航结束时一并上传!");
                            }
                        } else if (iM20626e != 3) {
                            if (LogUtil.LOGGABLE) {
                                LogUtil.m37974e("Statistics_BNStatisticsManager", "ONEVEN->实时上报!");
                            }
                            C4591b.this.m20544a(c4596g.m20617a(), c4596g.m20623c());
                        } else {
                            C4591b.this.mo20545a(c4596g.m20617a(), c4596g.m20623c(), false);
                            int iM20584d = C4591b.this.f21938d.m20584d();
                            int iM20516a = C4591b.this.mo20539a().m20516a();
                            if (iM20584d < iM20516a) {
                                C4591b.this.f21938d.m20580a(c4596g);
                                iM20584d++;
                                if (LogUtil.LOGGABLE) {
                                    LogUtil.m37974e("Statistics_BNStatisticsManager", "ONEVEN->分批上传，size=" + iM20584d);
                                }
                            }
                            if (iM20584d >= iM20516a) {
                                C4591b.this.m20537h();
                            }
                        }
                        break;
                    }
                    break;
                case 13:
                    if (C7257c0.m38017d(C4665a.m20958c().m20959a())) {
                        C4591b c4591b = C4591b.this;
                        c4591b.mo20551c(c4591b.mo20547b());
                    }
                    break;
            }
        }

        @Override // com.baidu.navisdk.util.common.C7282p.b
        /* JADX INFO: renamed from: a */
        public void mo20555a() {
            m38206a(12);
            m38206a(13);
            m38206a(11);
        }
    }
}
