package com.baidu.navisdk.adapter.impl.longdistance;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.baidunavis.maplayer.C3587d;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.baidunavis.maplayer.InterfaceC3592i;
import com.baidu.navisdk.adapter.impl.BNRouteResultManager;
import com.baidu.navisdk.b4nav.func.resolver.C4441a;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4908n;
import com.baidu.navisdk.model.datastruct.C4909o;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.routeresultbase.logic.calcroute.model.C5281c;
import com.baidu.navisdk.module.routeresultbase.logic.calcroute.model.C5282d;
import com.baidu.navisdk.module.routeresultbase.logic.calcroute.model.C5283e;
import com.baidu.navisdk.module.routeresultbase.logic.calcroute.model.C5284f;
import com.baidu.navisdk.module.routeresultbase.logic.calcroute.model.C5285g;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5289c;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5294d;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.checkpoint.C5290a;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.city.C5292a;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.route.C5295a;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.service.C5297a;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.C5306d;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.C5307e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6818n;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pbprocess.C5408a;
import com.baidu.navisdk.poisearch.C5411b;
import com.baidu.navisdk.poisearch.view.controller.C5417a;
import com.baidu.navisdk.poisearch.view.model.C5419a;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.yellowbannerui.controller.C7475b;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.longdistance.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4310a implements InterfaceC3592i, C5294d.d {

    /* JADX INFO: renamed from: a */
    private Context f21219a = BNRouteResultManager.m18796f().m18801a();

    /* JADX INFO: renamed from: b */
    private C5294d f21220b;

    /* JADX INFO: renamed from: c */
    private C7475b f21221c;

    /* JADX INFO: renamed from: d */
    private C5417a f21222d;

    /* JADX INFO: renamed from: e */
    private final C4927f f21223e;

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.longdistance.a$a */
    public class a implements C5306d.d {
        public a() {
        }

        @Override // com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.C5306d.d
        /* JADX INFO: renamed from: a */
        public void mo19119a(C5306d.f fVar) {
            if (LogUtil.LOGGABLE) {
                LogUtil.out("BNRouteResultManager", "onGetData --> weatherData = " + fVar);
            }
            if (fVar == null) {
                return;
            }
            int i10 = fVar.f25917a;
            C4310a c4310a = C4310a.this;
            if (i10 != 0) {
                TipTool.onCreateToastDialog(c4310a.f21219a, C4662R.string.nsdk_route_result_long_distance_weather_error_toast);
                return;
            }
            c4310a.f21220b.m25212l().m25245a(fVar, C4310a.this.f21220b.m25204d().f25816b, C4310a.this.f21220b.m25204d().f25817c);
            boolean zM25254c = C4310a.this.f21220b.m25212l().m25254c(C4310a.this.f21220b.m25204d().f25816b);
            C4310a c4310a2 = C4310a.this;
            if (!zM25254c) {
                TipTool.onCreateToastDialog(c4310a2.f21219a, C4662R.string.nsdk_route_result_long_distance_weather_no_result_toast);
                return;
            }
            c4310a2.f21220b.f25833l = false;
            C4310a.this.f21220b.m25194a(C4310a.this.f21219a, (C7505c) null);
            C4310a.this.m19092c(4);
        }
    }

    public C4310a() {
        C5294d c5294d = new C5294d();
        this.f21220b = c5294d;
        c5294d.m25195a((InterfaceC3592i) this);
        this.f21220b.m25196a((C5294d.d) this);
        this.f21222d = new C5417a();
        this.f21221c = BNRouteResultManager.m18796f().m18806c();
        this.f21223e = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19089a(C5419a c5419a) {
        RGRoutePlanFunc rGRoutePlanFunc;
        if (c5419a == null) {
            return;
        }
        LogUtil.out("BNRouteResultManager", "addThroughNode: poiNode --> " + c5419a);
        if (c5419a.m26111b() != null) {
            Bundle bundleM38261b = C7286r.m38261b(c5419a.m26111b().m39801c(), c5419a.m26111b().m39802d());
            GeoPoint geoPoint = new GeoPoint();
            geoPoint.setLongitudeE6(bundleM38261b.getInt("LLx"));
            geoPoint.setLatitudeE6(bundleM38261b.getInt("LLy"));
            if (EnumC5120b.INSTANCE.m23669b(new C5119a(c5419a.m26108a(), c5419a.m26113c(), geoPoint)) != -1) {
                BNRoutePlaner.getInstance().f21837v = 25;
                C6818n.m34704f().m34708a(geoPoint, 25);
            } else {
                if (!m19093f()) {
                    TipTool.onCreateToastDialog(this.f21219a, C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_exceeded));
                    return;
                }
                BNRoutePlaner.getInstance().f21837v = 25;
                String strM26108a = c5419a.m26108a();
                if (TextUtils.equals("正在获取地址...", strM26108a)) {
                    strM26108a = "地图上的点";
                }
                RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
                if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                    rGRoutePlanFunc.m28238a(geoPoint, strM26108a, 25, c5419a.m26113c());
                }
            }
            this.f21222d.m26106e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m19092c(int i10) {
        String strM25220a;
        if (i10 == 2) {
            strM25220a = this.f21220b.m25208h().m25220a();
        } else if (i10 == 3) {
            strM25220a = this.f21220b.m25210j().m25228a();
        } else if (i10 != 4) {
            strM25220a = "";
        } else {
            boolean zM25299c = C5307e.m25299c();
            C5294d c5294d = this.f21220b;
            strM25220a = zM25299c ? c5294d.m25207g() : c5294d.m25212l().m25240a(this.f21220b.m25204d().f25816b);
        }
        if (TextUtils.isEmpty(strM25220a)) {
            m19094g();
        } else {
            m19086a(i10, strM25220a);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m19096h(boolean z10) {
        if (this.f21220b.m25210j().m25234c()) {
            m19092c(3);
            C5294d c5294d = this.f21220b;
            c5294d.f25839r = true;
            c5294d.m25189a(3, this.f21219a);
            LogUtil.out("LongDistanceNaviModel", "ACTION_SERVICE select");
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.out("BNRouteResultManager", "handleLongDisNoService: " + z10);
        }
        TipTool.onCreateToastDialog(this.f21219a, "沿途没有服务区，试试其他分类");
    }

    /* JADX INFO: renamed from: i */
    private void m19097i() {
        if (!this.f21220b.m25204d().m25168c()) {
            TipTool.onCreateToastDialog(this.f21219a, "沿途没有大中型城市");
            return;
        }
        C5294d c5294d = this.f21220b;
        c5294d.f25839r = true;
        c5294d.m25189a(1, this.f21219a);
    }

    /* JADX INFO: renamed from: j */
    private void m19098j() {
        if (!this.f21220b.m25208h().m25224c()) {
            TipTool.onCreateToastDialog(this.f21219a, "沿途没有高速");
            return;
        }
        m19092c(2);
        C5294d c5294d = this.f21220b;
        c5294d.f25839r = true;
        c5294d.m25189a(2, this.f21219a);
    }

    /* JADX INFO: renamed from: k */
    private void m19099k() {
        if (!this.f21220b.m25204d().m25168c()) {
            TipTool.onCreateToastDialog(this.f21219a, "沿途没有大中型城市");
            return;
        }
        C5294d c5294d = this.f21220b;
        c5294d.f25839r = true;
        c5294d.m25189a(4, this.f21219a);
        C5294d c5294d2 = this.f21220b;
        if (!c5294d2.f25833l) {
            m19092c(4);
            return;
        }
        Bundle bundleM25163a = c5294d2.m25204d().m25163a();
        if (bundleM25163a == null) {
            return;
        }
        String string = bundleM25163a.getString("cityId");
        String string2 = bundleM25163a.getString("cityEta");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        C5306d.m25278a().m25283a(string, string2, new a());
    }

    /* JADX INFO: renamed from: l */
    private void m19100l() {
        C5294d c5294d = this.f21220b;
        c5294d.f25839r = true;
        c5294d.m25189a(4, this.f21219a);
    }

    /* JADX INFO: renamed from: m */
    private void m19101m() {
        C5294d c5294d = this.f21220b;
        c5294d.f25843v = 0;
        c5294d.f25839r = false;
        c5294d.m25213m();
        this.f21220b.f25829h = 0;
    }

    /* JADX INFO: renamed from: n */
    private void m19102n() {
        if (C5307e.m25299c()) {
            C5294d c5294d = this.f21220b;
            if (c5294d.f25830i) {
                c5294d.f25843v = 0;
                c5294d.f25835n = "";
                C7505c c7505cM25209i = c5294d.m25209i();
                this.f21220b.m25198a(c7505cM25209i);
                this.f21220b.m25194a(this.f21219a, c7505cM25209i);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m19110b(boolean z10) {
        C5294d c5294d = this.f21220b;
        if (!z10) {
            c5294d.f25844w = 0;
            m19101m();
            m19102n();
            LogUtil.out("LongDistanceNaviModel", "ACTION_CHECKPOINT Checkpoint close");
            return;
        }
        if (c5294d.m25214n()) {
            m19095h();
        } else {
            m19101m();
            LogUtil.out("LongDistanceNaviModel", "ACTION_SERVICE not ready");
        }
    }

    /* JADX INFO: renamed from: d */
    public void m19113d() {
        LogUtil.out("BNRouteResultManager", "parseWeatherData");
        if (this.f21220b != null) {
            C4908n c4908nM19672a = C4441a.m19672a();
            this.f21220b.m25212l().f25878c.clear();
            this.f21220b.m25212l().f25880e.clear();
            this.f21220b.m25212l().f25879d.clear();
            this.f21220b.m25212l().f25881f.clear();
            if (c4908nM19672a == null) {
                return;
            }
            ArrayList<C4909o> arrayListM22402b = c4908nM19672a.m22402b();
            for (int i10 = 0; i10 < arrayListM22402b.size(); i10++) {
                C4909o c4909o = arrayListM22402b.get(i10);
                if (c4909o != null) {
                    this.f21220b.m25212l().f25878c.put(i10, c4909o.m22408a());
                    this.f21220b.m25212l().f25880e.put(i10, c4909o.m22414d());
                }
            }
            this.f21220b.m25215o();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m19116e(boolean z10) {
        C5294d c5294d = this.f21220b;
        if (!z10) {
            c5294d.f25844w = 0;
            m19101m();
            m19102n();
        } else if (c5294d.m25214n()) {
            m19096h(true);
        } else {
            m19101m();
            LogUtil.out("LongDistanceNaviModel", "ACTION_SERVICE not ready");
        }
    }

    /* JADX INFO: renamed from: f */
    public void m19117f(boolean z10) {
        C5294d c5294d = this.f21220b;
        if (!z10) {
            c5294d.f25844w = 0;
            m19102n();
            m19101m();
            LogUtil.out("LongDistanceNaviModel", "ACTION_WEATHER close");
            return;
        }
        if (!c5294d.m25202b()) {
            m19101m();
            LogUtil.out("LongDistanceNaviModel", "ACTION_WEATHER not ready");
        } else {
            if (C5307e.m25299c()) {
                m19100l();
            } else {
                m19099k();
            }
            LogUtil.out("LongDistanceNaviModel", "ACTION_WEATHER select");
        }
    }

    /* JADX INFO: renamed from: g */
    public void m19118g(boolean z10) {
        C5294d c5294d;
        C5281c.a aVarM22356a;
        C5285g.a aVarM22356a2;
        C5284f.a aVarM22356a3;
        C5282d.a aVarM22356a4;
        LogUtil.out("BNRouteResultManager", "load long distance data");
        C5294d c5294d2 = this.f21220b;
        if (c5294d2 == null) {
            return;
        }
        c5294d2.f25830i = this.f21223e.m22529u();
        C5294d c5294d3 = this.f21220b;
        c5294d3.f25845x = true;
        c5294d3.f25838q = JNIGuidanceControl.getInstance().getSelectRouteIdx();
        this.f21220b.f25837p = C4441a.m19679b(C5408a.m25975a());
        int i10 = 0;
        int i11 = 0;
        while (true) {
            c5294d = this.f21220b;
            if (i11 >= c5294d.f25837p) {
                break;
            }
            c5294d.f25840s[i11] = m19108b(i11);
            i11++;
        }
        if (!c5294d.f25830i) {
            return;
        }
        C5283e c5283eM19674a = C4441a.m19674a(C5408a.m25975a());
        SparseArray<ArrayList<C5292a>> sparseArray = this.f21220b.m25204d().f25816b;
        SparseArray<ArrayList<C5295a>> sparseArray2 = this.f21220b.m25208h().f25864b;
        SparseArray<ArrayList<C5297a>> sparseArray3 = this.f21220b.m25210j().f25875b;
        SparseArray<ArrayList<C5290a>> sparseArray4 = this.f21220b.m25203c().f25803b;
        if (sparseArray == null || sparseArray2 == null || sparseArray3 == null || c5283eM19674a == null) {
            return;
        }
        sparseArray.clear();
        sparseArray2.clear();
        sparseArray3.clear();
        sparseArray4.clear();
        while (true) {
            C5294d c5294d4 = this.f21220b;
            if (i10 >= c5294d4.f25837p) {
                c5294d4.m25199a(z10);
                return;
            }
            C5282d c5282dM25128b = c5283eM19674a.m25128b();
            if (c5282dM25128b != null && (aVarM22356a4 = c5282dM25128b.m22356a(i10)) != null) {
                sparseArray.append(i10, new ArrayList<>(aVarM22356a4.m22357a()));
            }
            C5284f c5284fM25129c = c5283eM19674a.m25129c();
            if (c5284fM25129c != null && (aVarM22356a3 = c5284fM25129c.m22356a(i10)) != null) {
                sparseArray2.append(i10, new ArrayList<>(aVarM22356a3.m22357a()));
            }
            C5285g c5285gM25130d = c5283eM19674a.m25130d();
            if (c5285gM25130d != null && (aVarM22356a2 = c5285gM25130d.m22356a(i10)) != null) {
                sparseArray3.append(i10, new ArrayList<>(aVarM22356a2.m22357a()));
            }
            C5281c c5281cM25123a = c5283eM19674a.m25123a();
            if (c5281cM25123a != null && (aVarM22356a = c5281cM25123a.m22356a(i10)) != null) {
                sparseArray4.append(i10, new ArrayList<>(aVarM22356a.m22357a()));
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.longdistance.a$b */
    public class b implements InterfaceC3592i {
        public b() {
        }

        @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
        /* JADX INFO: renamed from: a */
        public boolean mo15576a(int i10, int i11, C7505c c7505c) {
            if (i11 != 1) {
                return false;
            }
            C5419a c5419aM26104c = C4310a.this.f21222d.m26104c();
            if (c5419aM26104c == null) {
                c5419aM26104c = C4310a.this.f21222d.m26097a();
            }
            C4310a.this.m19089a(c5419aM26104c);
            return false;
        }

        @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
        /* JADX INFO: renamed from: a */
        public boolean mo15577a(C7505c c7505c) {
            return false;
        }

        @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
        /* JADX INFO: renamed from: a */
        public boolean mo15575a(int i10) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m19115e() {
        C5294d c5294d = this.f21220b;
        if (c5294d != null) {
            c5294d.m25213m();
        }
        C5417a c5417a = this.f21222d;
        if (c5417a != null) {
            c5417a.m26106e();
        }
        m19094g();
    }

    /* JADX INFO: renamed from: b */
    public int m19108b(int i10) {
        int[] iArrM19682c = C4441a.m19682c(C5408a.m25975a());
        if (iArrM19682c.length <= 0 || i10 >= iArrM19682c.length) {
            return 0;
        }
        return iArrM19682c[i10];
    }

    /* JADX INFO: renamed from: b */
    public C5294d m19109b() {
        return this.f21220b;
    }

    /* JADX INFO: renamed from: f */
    private boolean m19093f() {
        return EnumC5120b.INSTANCE.m23671b().size() < 3;
    }

    /* JADX INFO: renamed from: h */
    private void m19095h() {
        if (this.f21220b.m25203c().m25159b()) {
            C5294d c5294d = this.f21220b;
            c5294d.f25839r = true;
            c5294d.m25189a(5, this.f21219a);
            LogUtil.out("LongDistanceNaviModel", "ACTION_CHECKPOINT select");
            return;
        }
        TipTool.onCreateToastDialog(this.f21219a, "沿途没有检查站，试试其他分类");
        LogUtil.out("LongDistanceNaviModel", "ACTION_CHECKPOINT 0 Checkpoint");
    }

    /* JADX INFO: renamed from: c */
    public void m19112c(boolean z10) {
        C5294d c5294d = this.f21220b;
        if (z10) {
            if (!c5294d.m25214n()) {
                m19101m();
                LogUtil.out("LongDistanceNaviModel", "ACTION_CITIES not ready");
                return;
            } else {
                m19097i();
                LogUtil.out("LongDistanceNaviModel", "ACTION_CITIES select");
                return;
            }
        }
        c5294d.f25844w = 0;
        m19101m();
        m19102n();
    }

    /* JADX INFO: renamed from: c */
    public C5294d m19111c() {
        return this.f21220b;
    }

    /* JADX INFO: renamed from: d */
    public void m19114d(boolean z10) {
        C5294d c5294d = this.f21220b;
        if (z10) {
            if (!c5294d.m25214n()) {
                m19101m();
                LogUtil.out("LongDistanceNaviModel", "ACTION_ROUTE not ready");
                return;
            } else {
                m19098j();
                LogUtil.out("LongDistanceNaviModel", "ACTION_ROUTE select");
                return;
            }
        }
        c5294d.f25844w = 0;
        m19101m();
        m19102n();
    }

    @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
    /* JADX INFO: renamed from: a */
    public boolean mo15575a(int i10) {
        if (EnumC7268i.f34756h0) {
            EnumC7268i.OPEN_SDK.m38126f("BNRouteResultManager", "onTap: " + i10);
        }
        int i11 = this.f21220b.f25843v;
        if (i11 == 3) {
            C3587d c3587dM15547a = C3588e.m15545k().m15547a(i10);
            if (LogUtil.LOGGABLE) {
                LogUtil.out("BNRouteResultManager", "onTap --> item = " + c3587dM15547a);
            }
            if (c3587dM15547a != null && !TextUtils.isEmpty(c3587dM15547a.m15535a())) {
                this.f21220b.m25193a(this.f21219a, c3587dM15547a);
            }
        } else if (i11 == 5) {
            C3587d c3587dM15547a2 = C3588e.m15545k().m15547a(i10);
            if (LogUtil.LOGGABLE) {
                LogUtil.out("BNRouteResultManager", "onTap PASS_CHECKPOINT--> item = " + c3587dM15547a2);
            }
            if (c3587dM15547a2 == null) {
                return false;
            }
            this.f21220b.m25193a(this.f21219a, c3587dM15547a2);
        }
        return false;
    }

    @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
    /* JADX INFO: renamed from: a */
    public boolean mo15576a(int i10, int i11, C7505c c7505c) {
        C7505c c7505cM25139a;
        C7505c c7505cM25139a2;
        if (EnumC7268i.f34756h0) {
            EnumC7268i.OPEN_SDK.m38126f("BNRouteResultManager", "onTap: " + i10 + ", " + c7505c);
        }
        C3587d c3587dM15547a = C3588e.m15545k().m15547a(i10);
        int i12 = this.f21220b.f25843v;
        if (i12 == 3) {
            if (c3587dM15547a == null) {
                return false;
            }
            if (TextUtils.isEmpty(c3587dM15547a.m15535a()) && i11 == 1 && (c7505cM25139a2 = C5289c.m25139a(c3587dM15547a)) != null) {
                C5297a c5297aM25206f = this.f21220b.m25206f();
                C5419a c5419a = new C5419a();
                c5419a.m26110a("地图上的点");
                if (c5297aM25206f != null && !TextUtils.isEmpty(c5297aM25206f.f25868a)) {
                    c5419a.m26110a(c5297aM25206f.f25868a);
                }
                c5419a.m26109a(c7505cM25139a2);
                m19089a(c5419a);
                BNRouteResultManager.m18796f().handleServiceClick(true);
                return true;
            }
        } else if (i12 == 5 && i11 == 1 && (c7505cM25139a = C5289c.m25139a(c3587dM15547a)) != null) {
            C5290a c5290aM25205e = this.f21220b.m25205e();
            C5419a c5419a2 = new C5419a();
            c5419a2.m26110a("地图上的点");
            if (c5290aM25205e != null && !TextUtils.isEmpty(c5290aM25205e.f25798a)) {
                c5419a2.m26110a(c5290aM25205e.f25798a);
            }
            c5419a2.m26109a(c7505cM25139a);
            m19089a(c5419a2);
            BNRouteResultManager.m18796f().handleCheckpointClick(true);
            return true;
        }
        this.f21220b.m25193a(this.f21219a, c3587dM15547a);
        return false;
    }

    @Override // com.baidu.baidunavis.maplayer.InterfaceC3592i
    /* JADX INFO: renamed from: a */
    public boolean mo15577a(C7505c c7505c) {
        return false;
    }

    @Override // com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5294d.d
    /* JADX INFO: renamed from: a */
    public void mo19104a(int i10, boolean z10, boolean z11) {
        LogUtil.out("LongDistanceNaviModel", "mLongDisCallback type is " + i10 + SystemInfoUtil.COMMA + z10);
        if (z10) {
            if (i10 == 1) {
                m19097i();
                return;
            }
            if (i10 == 3) {
                m19096h(z11);
                return;
            }
            if (i10 == 2) {
                m19098j();
            } else {
                if (i10 != 4 || C5307e.m25299c()) {
                    return;
                }
                m19099k();
            }
        }
    }

    @Override // com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5294d.d
    /* JADX INFO: renamed from: a */
    public void mo19107a(boolean z10) {
        boolean zM25202b = this.f21220b.m25202b();
        if (LogUtil.LOGGABLE) {
            LogUtil.out("LongDistanceNaviModel", "onMeteorDataReady --> isFromMeteorArrive = " + z10 + ", canMeteorLayer = " + zM25202b);
        }
        if (zM25202b) {
            if (LogUtil.LOGGABLE) {
                LogUtil.out("BNRouteResultManager", "onMeteorDataReady --> mCachedPassType = " + this.f21220b.f25844w + ", mBrightTitle = " + this.f21220b.f25835n);
            }
            if (C5307e.m25299c()) {
                if (this.f21220b.f25844w == 4) {
                    m19100l();
                    return;
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.out("BNRouteResultManager", "onMeteorDataReady --> mPassSeriousMeteorArr = " + this.f21220b.m25212l().f25880e);
                }
                C7505c c7505cM25145b = C5289c.m25145b(this.f21220b.f25835n);
                if (this.f21220b.m25212l().m25248b(c7505cM25145b) == null) {
                    c7505cM25145b = this.f21220b.m25209i();
                }
                this.f21220b.m25198a(c7505cM25145b);
                this.f21220b.m25194a(this.f21219a, c7505cM25145b);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19105a(Context context, int i10) {
        this.f21220b.m25192a(context, i10);
        m19092c(this.f21220b.f25843v);
    }

    /* JADX INFO: renamed from: a */
    private void m19086a(int i10, String str) {
        if (i10 == -1 || TextUtils.isEmpty(str) || !this.f21220b.f25830i) {
            return;
        }
        m19094g();
        if (i10 == 2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f21221c.m39426a(17, str, BNRouteResultManager.m18796f().m18807d());
        } else if (i10 == 3) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f21221c.m39426a(12, str, BNRouteResultManager.m18796f().m18807d());
        } else {
            if (i10 != 4 || TextUtils.isEmpty(str)) {
                return;
            }
            this.f21221c.m39426a(11, str, BNRouteResultManager.m18796f().m18807d());
        }
    }

    /* JADX INFO: renamed from: g */
    private void m19094g() {
        this.f21221c.m39434b(11);
        this.f21221c.m39434b(12);
        this.f21221c.m39434b(17);
    }

    /* JADX INFO: renamed from: a */
    public void m19106a(Bundle bundle) {
        if (bundle == null || bundle.getSerializable("item") == null) {
            return;
        }
        MapItem mapItem = (MapItem) bundle.getSerializable("item");
        C5417a c5417a = this.f21222d;
        if (c5417a == null || mapItem == null) {
            return;
        }
        c5417a.m26102a((C3587d) null);
        this.f21222d.m26106e();
        C5419a c5419aM26097a = this.f21222d.m26097a();
        c5419aM26097a.m26109a(new C7505c(mapItem.mLongitudeMc, mapItem.mLatitudeMc));
        C5119a c5119a = EnumC5120b.INSTANCE.m23679e().get(mapItem.mItemID - 1);
        String name = c5119a.getName();
        if (TextUtils.isEmpty(name)) {
            name = "地图上的点";
        }
        c5419aM26097a.m26110a(name);
        c5419aM26097a.m26112b(c5119a.getUID());
        C5411b.m26006a();
        this.f21222d.m26100a(this.f21219a, c5419aM26097a, false, new b(), 1, true);
    }

    /* JADX INFO: renamed from: a */
    public void m19103a() {
        C5294d c5294d = this.f21220b;
        if (c5294d != null) {
            c5294d.m25213m();
            this.f21220b = null;
        }
        C5417a c5417a = this.f21222d;
        if (c5417a != null) {
            c5417a.m26106e();
            this.f21222d = null;
        }
        this.f21219a = null;
        this.f21221c = null;
    }
}
