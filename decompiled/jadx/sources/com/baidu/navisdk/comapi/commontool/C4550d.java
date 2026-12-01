package com.baidu.navisdk.comapi.commontool;

import android.content.Context;
import android.os.Bundle;
import com.baidu.navisdk.adapter.BNaviCommonParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.p167db.C7304b;
import com.baidu.navisdk.util.p167db.model.C7306b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4550d {

    /* JADX INFO: renamed from: c */
    public static int f21790c = 1;

    /* JADX INFO: renamed from: d */
    public static int f21791d = 2;

    /* JADX INFO: renamed from: e */
    public static int f21792e = 3;

    /* JADX INFO: renamed from: a */
    private boolean f21793a = false;

    /* JADX INFO: renamed from: b */
    private b f21794b;

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.d$a */
    public class a implements C4549c.b {
        public a() {
        }

        @Override // com.baidu.navisdk.comapi.commontool.C4549c.b
        /* JADX INFO: renamed from: a */
        public void mo20142a() {
            ArrayList<RoutePlanNode> arrayListM38365b = C7306b.m38361d().m38365b();
            if (LogUtil.LOGGABLE && arrayListM38365b != null) {
                for (int i10 = 0; i10 < arrayListM38365b.size(); i10++) {
                    LogUtil.m37974e("RecoverNaviHelper", "onQuerySuccess node:" + arrayListM38365b.get(i10));
                }
            }
            if (arrayListM38365b != null && arrayListM38365b.size() > 0) {
                GeoPoint geoPointM38708c = C7365g.m38703j().m38708c();
                RoutePlanNode routePlanNode = geoPointM38708c != null ? new RoutePlanNode(geoPointM38708c, 3, "我的位置", null) : null;
                if (routePlanNode != null) {
                    arrayListM38365b.add(0, routePlanNode);
                    if (C4550d.this.f21794b != null) {
                        C4550d.this.f21794b.m20154a(arrayListM38365b, C4550d.this.m20146a());
                        return;
                    }
                }
            }
            if (C4550d.this.f21794b != null) {
                C4550d.this.f21794b.m20154a(null, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.d$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void m20154a(ArrayList<RoutePlanNode> arrayList, Bundle bundle);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.d$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private static C4550d f21796a = new C4550d();
    }

    public C4550d() {
        new a();
        this.f21794b = null;
    }

    /* JADX INFO: renamed from: a */
    public void m20150a(ArrayList<RoutePlanNode> arrayList, int i10, int i11, int i12, int i13) {
        if (!this.f21793a) {
            m20151b();
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RecoverNaviHelper", "addLastNaviPointsToDB vehicle:" + i10 + ", " + i11 + ",prefer:" + i12 + SystemInfoUtil.COMMA + i13);
        }
        if (i13 == 4) {
            if (arrayList != null) {
                for (int i14 = 0; i14 < arrayList.size(); i14++) {
                    LogUtil.m37974e("RecoverNaviHelper", "addLastNaviPointsToDB node:" + arrayList.get(i14));
                }
            }
            i13 = 2;
        }
        C4549c.m20141a(arrayList);
        C7269i0.m38129a(C4665a.m20958c().m20959a()).m38141b("pref_navi_vehicle_type", i10);
        C7269i0.m38129a(C4665a.m20958c().m20959a()).m38141b("pref_navi_recover_sub_vehicle", i11);
        C7269i0.m38129a(C4665a.m20958c().m20959a()).m38141b("pref_navi_recover_prefer", i12);
        C7269i0.m38129a(C4665a.m20958c().m20959a()).m38141b("navi_recover_navi_mode", i13);
        Bundle bundle = new Bundle();
        BNRoutePlaner.getInstance().m20357d(bundle);
        C7269i0.m38129a(C4665a.m20958c().m20959a()).m38143b("pref_navi_recover_session_id", bundle.getString(C11869f.f67403aC));
        C7269i0.m38129a(C4665a.m20958c().m20959a()).m38143b("pref_navi_recover_mrsl", bundle.getString("mrsl"));
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m20151b() {
        try {
            if (!this.f21793a) {
                try {
                    C7304b.m38355a(C4665a.m20958c().m20959a());
                    C4549c.m20139a();
                    this.f21793a = true;
                    LogUtil.m37974e("RecoverNaviHelper", "onCreateView db");
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m20153c(Context context) {
        C7269i0.m38129a(context).m38144b("navi_bg_flag", false);
    }

    /* JADX INFO: renamed from: c */
    public static C4550d m20144c() {
        return c.f21796a;
    }

    /* JADX INFO: renamed from: b */
    public void m20152b(Context context) {
        C7269i0.m38129a(context).m38144b("navi_bg_flag", true);
    }

    /* JADX INFO: renamed from: a */
    public void m20149a(RoutePlanNode routePlanNode) {
        if (!this.f21793a) {
            m20151b();
        }
        C4549c.m20140a(routePlanNode);
    }

    /* JADX INFO: renamed from: a */
    public void m20147a(Context context, int i10) {
        if (context == null) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NaviRecoveryManager", "setNaviFlag:" + i10);
        }
        if ((i10 == f21791d || i10 == f21792e) && m20145a(context) != f21790c) {
            return;
        }
        if (i10 == f21791d && m20145a(context) == f21792e) {
            return;
        }
        C7269i0.m38129a(context).m38141b("pref_navi_flag_new", i10);
    }

    /* JADX INFO: renamed from: a */
    public int m20145a(Context context) {
        if (context == null) {
            return 0;
        }
        return C7269i0.m38129a(context).m38131a("pref_navi_flag_new", 0);
    }

    /* JADX INFO: renamed from: a */
    public void m20148a(Context context, long j10) {
        if (context == null) {
            LogUtil.m37974e("RecoverNaviHelper", "setKilledTime --> context is null!!!");
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NaviRecoveryManager", "setKilledTime --> time is " + j10);
        }
        C7269i0.m38129a(context).m38142b("navi_kill_time_pref", j10);
    }

    /* JADX INFO: renamed from: a */
    public Bundle m20146a() {
        C7269i0 c7269i0M38129a = C7269i0.m38129a(C4665a.m20958c().m20959a());
        Bundle bundle = new Bundle();
        bundle.putInt("vehicle", c7269i0M38129a.m38131a("pref_navi_vehicle_type", 1));
        bundle.putInt(BNaviCommonParams.RoutePlanKey.SUB_VEHICLE, c7269i0M38129a.m38131a("pref_navi_recover_sub_vehicle", 0));
        bundle.putInt("pro_navi_model", c7269i0M38129a.m38131a("navi_recover_navi_mode", 2));
        bundle.putString("calc_session", c7269i0M38129a.m38134a("pref_navi_recover_session_id", ""));
        bundle.putString("calc_mrsl", c7269i0M38129a.m38134a("pref_navi_recover_mrsl", ""));
        if (c7269i0M38129a.m38136a("pref_navi_recover_prefer")) {
            bundle.putInt("prefer_value", c7269i0M38129a.m38131a("pref_navi_recover_prefer", 1));
        }
        return bundle;
    }
}
