package com.baidu.platform.comapi.wnplatform.p216j;

import android.text.TextUtils;
import com.baidu.entity.p068pb.WalkPlan;
import com.baidu.mapapi.bikenavi.controllers.BNavigatorWrapper;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.walknavi.adapter.IWRoutePlanListener;
import com.baidu.mapapi.walknavi.adapter.IWTTSPlayer;
import com.baidu.mapapi.walknavi.controllers.WNavigatorWrapper;
import com.baidu.mapapi.walknavi.model.WalkRoutePlanError;
import com.baidu.mapapi.walknavi.params.WalkNaviLaunchParam;
import com.baidu.mapapi.walknavi.params.WalkRouteNodeInfo;
import com.baidu.navisdk.tts.BNTTS;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c;
import com.baidu.platform.comapi.wnplatform.model.C7837e;
import com.baidu.platform.comapi.wnplatform.model.datastruct.WLocData;
import com.baidu.platform.comapi.wnplatform.option.EngineOptions;
import com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7796b;
import com.baidu.platform.comapi.wnplatform.tts.BaseTTSPlayer;
import com.baidu.platform.comapi.wnplatform.tts.InterfaceC7874b;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.j.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7823g {

    /* JADX INFO: renamed from: a */
    private static C7823g f38112a;

    /* JADX INFO: renamed from: b */
    private static IWTTSPlayer f38113b;

    /* JADX INFO: renamed from: c */
    private static InterfaceC7874b f38114c = new c();

    /* JADX INFO: renamed from: d */
    private InterfaceC7821e f38115d;

    /* JADX INFO: renamed from: e */
    private InterfaceC7822f f38116e;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.j.g$a */
    public class a implements InterfaceC7796b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WalkNaviLaunchParam f38117a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ IWRoutePlanListener f38118b;

        public a(WalkNaviLaunchParam walkNaviLaunchParam, IWRoutePlanListener iWRoutePlanListener) {
            this.f38117a = walkNaviLaunchParam;
            this.f38118b = iWRoutePlanListener;
        }

        @Override // com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7796b
        /* JADX INFO: renamed from: a */
        public void mo41981a(WLocData wLocData) {
            LatLng latLngM41999a = C7699b.m41013m().m41114p().m41999a(wLocData);
            if (latLngM41999a == null) {
                return;
            }
            C7699b.m41013m().m41114p().m42006b(this);
            WalkRouteNodeInfo walkRouteNodeInfo = new WalkRouteNodeInfo();
            walkRouteNodeInfo.setLocation(latLngM41999a);
            this.f38117a.startNodeInfo(walkRouteNodeInfo);
            C7823g.this.m42110a(this.f38117a, this.f38118b, true);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m42103b(InterfaceC7752c interfaceC7752c) {
        if (interfaceC7752c.mo41471b("end_x") == null) {
            return false;
        }
        int length = interfaceC7752c.mo41471b("end_x").length;
        int i10 = length + 1;
        int[] iArr = new int[i10];
        int[] iArr2 = new int[i10];
        int[] iArr3 = new int[i10];
        int[] iArr4 = new int[i10];
        String[] strArr = new String[i10];
        String[] strArr2 = new String[i10];
        String[] strArr3 = new String[i10];
        iArr[0] = interfaceC7752c.mo41461a("start_x", 0);
        iArr2[0] = interfaceC7752c.mo41461a("start_y", 0);
        iArr3[0] = interfaceC7752c.mo41461a("start_cityid", 0);
        strArr[0] = interfaceC7752c.mo41462a("start_floor", "");
        strArr2[0] = interfaceC7752c.mo41462a("start_building", "");
        iArr4[0] = -1;
        strArr3[0] = interfaceC7752c.mo41462a("start_uid", "");
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            iArr[i12] = interfaceC7752c.mo41471b("end_x")[i11];
            i11 = i12;
        }
        int i13 = 0;
        while (i13 < length) {
            int i14 = i13 + 1;
            iArr2[i14] = interfaceC7752c.mo41471b("end_y")[i13];
            i13 = i14;
        }
        int i15 = 0;
        while (i15 < length) {
            int i16 = i15 + 1;
            iArr3[i16] = interfaceC7752c.mo41471b("end_cityid")[i15];
            i15 = i16;
        }
        int i17 = 0;
        while (i17 < length) {
            i17++;
            iArr4[i17] = -2;
        }
        int i18 = 0;
        while (i18 < length) {
            i18++;
            strArr[i18] = "";
        }
        int i19 = 0;
        while (i19 < length) {
            i19++;
            strArr2[i19] = "";
        }
        if (interfaceC7752c.mo41469a("end_uid") != null) {
            for (int i20 = 0; i20 < length; i20++) {
                if (interfaceC7752c.mo41469a("end_uid")[i20] == null) {
                    strArr3[i20 + 1] = "";
                } else {
                    strArr3[i20 + 1] = interfaceC7752c.mo41469a("end_uid")[i20];
                }
            }
        } else {
            strArr3[1] = "";
        }
        String[] strArrMo41469a = interfaceC7752c.mo41469a("end_floor");
        String[] strArrMo41469a2 = interfaceC7752c.mo41469a("end_building");
        if (strArrMo41469a != null && length == strArrMo41469a.length) {
            for (int i21 = 0; i21 < length; i21++) {
                if (TextUtils.isEmpty(strArrMo41469a[i21])) {
                    strArr[i21 + 1] = "";
                } else {
                    strArr[i21 + 1] = strArrMo41469a[i21];
                }
            }
        }
        if (strArrMo41469a2 != null && length == strArrMo41469a2.length) {
            for (int i22 = 0; i22 < length; i22++) {
                if (TextUtils.isEmpty(strArrMo41469a2[i22])) {
                    strArr2[i22 + 1] = "";
                } else {
                    strArr2[i22 + 1] = strArrMo41469a2[i22];
                }
            }
        }
        return WNavigatorWrapper.getWNavigator().m41014A().m42134a(iArr, iArr2, iArr3, iArr4, strArr, strArr2, strArr3);
    }

    /* JADX INFO: renamed from: c */
    public static C7823g m42104c() {
        if (f38112a == null) {
            synchronized (C7823g.class) {
                try {
                    if (f38112a == null) {
                        f38112a = new C7823g();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38112a;
    }

    /* JADX INFO: renamed from: d */
    public static void m42105d() {
        if (WNavigatorWrapper.getWNavigator().m41030R()) {
            WNavigatorWrapper.getWNavigator().m41111k0();
        }
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7752c m42106a(WalkPlan walkPlan, WalkNaviLaunchParam walkNaviLaunchParam) {
        InterfaceC7752c interfaceC7752cCreate = WalkNaviLaunchParam.create();
        interfaceC7752cCreate.mo41463a(1);
        interfaceC7752cCreate.mo41474d(walkNaviLaunchParam.getExtraNaviMode());
        interfaceC7752cCreate.mo41472c(0);
        interfaceC7752cCreate.mo41465a(walkPlan.getOption().getStart().getSpt(0), walkPlan.getOption().getStart().getSpt(1), walkPlan.getOption().getStartCity().getCode(), walkPlan.getOption().getStart().getFloor(), walkPlan.getOption().getStart().getBuilding(), "");
        int size = walkPlan.getOption().getEndList().size();
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        for (int i10 = 0; i10 < walkPlan.getOption().getEndList().size(); i10++) {
            iArr[i10] = walkPlan.getOption().getEnd(i10).getSpt(0);
            iArr2[i10] = walkPlan.getOption().getEnd(i10).getSpt(1);
            iArr3[i10] = walkPlan.getOption().getEndCity(0).getCode();
            strArr[i10] = walkPlan.getOption().getEnd(i10).getFloor();
            strArr2[i10] = walkPlan.getOption().getEnd(i10).getBuilding();
        }
        interfaceC7752cCreate.mo41468a(iArr, iArr2, iArr3, strArr, strArr2, (String[]) null);
        interfaceC7752cCreate.mo41470b(2);
        interfaceC7752cCreate.mo41466a(walkPlan.toByteArray());
        return interfaceC7752cCreate;
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.j.g$c */
    public static class c implements InterfaceC7874b {
        @Override // com.baidu.platform.comapi.wnplatform.tts.InterfaceC7874b
        /* JADX INFO: renamed from: a */
        public int mo42097a(String str, boolean z10) {
            if (!BaseTTSPlayer.f38315a) {
                EngineOptions engineOptionsM41106i = WNavigatorWrapper.getWNavigator().m41106i();
                if (engineOptionsM41106i != null && engineOptionsM41106i.getLanguageType() == MapLanguage.ENGLISH) {
                    return 0;
                }
                try {
                    return BaseTTSPlayer.m42403a(str, z10);
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
            if (C7823g.f38113b != null) {
                return C7823g.f38113b.playTTSText(str, z10);
            }
            return 0;
        }

        @Override // com.baidu.platform.comapi.wnplatform.tts.InterfaceC7874b
        /* JADX INFO: renamed from: b */
        public void mo42098b() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.tts.InterfaceC7874b
        public void release() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.tts.InterfaceC7874b
        /* JADX INFO: renamed from: a */
        public int mo42096a() {
            if (BaseTTSPlayer.f38315a) {
                return 1;
            }
            try {
                return BNTTS.getTTSState();
            } catch (Throwable th2) {
                th2.getMessage();
                return 1;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.j.g$b */
    public class b implements InterfaceC7822f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IWRoutePlanListener f38120a;

        public b(IWRoutePlanListener iWRoutePlanListener) {
            this.f38120a = iWRoutePlanListener;
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        /* JADX INFO: renamed from: a */
        public void mo16550a(int i10) {
            switch (i10) {
                case -2147483641:
                    this.f38120a.onRoutePlanFail(WalkRoutePlanError.DISTANCE_TOO_CLOSE);
                    break;
                case -2147483640:
                    this.f38120a.onRoutePlanFail(WalkRoutePlanError.DISTANCE_MORE_THAN);
                    break;
                case 16777214:
                    this.f38120a.onRoutePlanFail(WalkRoutePlanError.FORWARD_AK_ERROR);
                    break;
                case Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE /* 16777216 */:
                    this.f38120a.onRoutePlanFail(WalkRoutePlanError.SERVER_UNUSUAL);
                    break;
                case 805306368:
                    this.f38120a.onRoutePlanFail(WalkRoutePlanError.NET_ERR);
                    break;
                default:
                    this.f38120a.onRoutePlanFail(WalkRoutePlanError.PARSE_FAIL);
                    break;
            }
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        public void onRoutePlanStart() {
            this.f38120a.onRoutePlanStart();
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        public void onRoutePlanSuccess() {
            this.f38120a.onRoutePlanSuccess();
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        /* JADX INFO: renamed from: a */
        public void mo16549a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42108a(IWTTSPlayer iWTTSPlayer) {
        f38113b = iWTTSPlayer;
    }

    /* JADX INFO: renamed from: a */
    public void m42110a(WalkNaviLaunchParam walkNaviLaunchParam, IWRoutePlanListener iWRoutePlanListener, boolean z10) {
        LatLng startPt;
        LatLng endPt;
        if (z10) {
            startPt = walkNaviLaunchParam.getStartNodeInfo().getLocation();
            endPt = walkNaviLaunchParam.getEndNodeInfo().getLocation();
        } else {
            startPt = walkNaviLaunchParam.getStartPt();
            endPt = walkNaviLaunchParam.getEndPt();
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(startPt);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(endPt);
        InterfaceC7752c interfaceC7752cCreate = WalkNaviLaunchParam.create();
        interfaceC7752cCreate.mo41463a(1);
        interfaceC7752cCreate.mo41474d(1);
        interfaceC7752cCreate.mo41472c(0);
        WNavigatorWrapper.getWNavigator().m41097f(1);
        WNavigatorWrapper.getWNavigator().m41090d(walkNaviLaunchParam.getExtraNaviMode());
        C7699b.m41013m().m41078b(startPt);
        C7699b.m41013m().m41057a(endPt);
        String uid = walkNaviLaunchParam.getStartNodeInfo() != null ? walkNaviLaunchParam.getStartNodeInfo().getUid() : null;
        String uid2 = walkNaviLaunchParam.getEndNodeInfo() != null ? walkNaviLaunchParam.getEndNodeInfo().getUid() : null;
        interfaceC7752cCreate.mo41464a((int) geoPointLl2mc.getLongitudeE6(), (int) geoPointLl2mc.getLatitudeE6(), 131, uid);
        interfaceC7752cCreate.mo41470b(0);
        interfaceC7752cCreate.mo41467a(new int[]{(int) geoPointLl2mc2.getLongitudeE6()}, new int[]{(int) geoPointLl2mc2.getLatitudeE6()}, new int[]{131}, new String[]{uid2});
        m42102a(interfaceC7752cCreate, iWRoutePlanListener);
    }

    /* JADX INFO: renamed from: a */
    public void m42109a(WalkNaviLaunchParam walkNaviLaunchParam, IWRoutePlanListener iWRoutePlanListener) {
        C7699b.m41013m().m41114p().m42002a(new a(walkNaviLaunchParam, iWRoutePlanListener));
    }

    /* JADX INFO: renamed from: a */
    public void m42107a(WalkPlan walkPlan) {
        LatLng latLngMc2ll = CoordUtil.mc2ll(new GeoPoint(walkPlan.getOption().getStart().getSpt(1), walkPlan.getOption().getStart().getSpt(0)));
        C7699b.m41013m().m41078b(latLngMc2ll);
        int size = walkPlan.getOption().getEndList().size() - 1;
        C7699b.m41013m().m41057a(CoordUtil.mc2ll(new GeoPoint(walkPlan.getOption().getEnd(size).getSpt(1), walkPlan.getOption().getEnd(size).getSpt(0))));
        String floor = walkPlan.getOption().getStart().getFloor();
        String building = walkPlan.getOption().getStart().getBuilding();
        C7837e c7837e = new C7837e();
        c7837e.m42203a(latLngMc2ll);
        c7837e.m42204a(building);
        c7837e.m42206b(floor);
        C7699b.m41013m().m41067a(c7837e);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngMc2ll);
        C7699b.m41013m().m41116r().m41921a((int) geoPointLl2mc.getLongitudeE6(), (int) geoPointLl2mc.getLatitudeE6(), 0, building, floor);
    }

    /* JADX INFO: renamed from: a */
    public boolean m42111a(InterfaceC7752c interfaceC7752c) {
        if (!m42103b(interfaceC7752c)) {
            return false;
        }
        WNavigatorWrapper.getWNavigator().m41068a(f38114c);
        m42105d();
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m42102a(InterfaceC7752c interfaceC7752c, IWRoutePlanListener iWRoutePlanListener) {
        WNavigatorWrapper.getWNavigator().m41043a(0, 0);
        if (!m42103b(interfaceC7752c)) {
            iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.PARSE_FAIL);
        }
        WNavigatorWrapper.getWNavigator().m41068a(f38114c);
        if (this.f38116e == null) {
            this.f38116e = new b(iWRoutePlanListener);
        }
        WNavigatorWrapper.getWNavigator().m41014A().m42132a(this.f38116e);
        m42105d();
        MapLanguage languageType = MapLanguage.CHINESE;
        EngineOptions engineOptionsM41106i = BNavigatorWrapper.getWNavigator().m41106i();
        if (engineOptionsM41106i != null) {
            languageType = engineOptionsM41106i.getLanguageType();
        }
        WNavigatorWrapper.getWNavigator().m41014A().m42127a(13, interfaceC7752c.mo41461a("route_data_mode", 0), 0, interfaceC7752c.mo41461a("vehicle", 0), interfaceC7752c.mo41473c("route_buff"), languageType, interfaceC7752c.mo41462a("road_prefer", "0"));
    }

    /* JADX INFO: renamed from: b */
    public void m42112b() {
        if (f38113b != null) {
            f38113b = null;
        }
        if (this.f38115d != null) {
            C7699b.m41013m().m41080b(this.f38115d);
            this.f38115d = null;
        }
        if (this.f38116e != null) {
            WNavigatorWrapper.getWNavigator().m41014A().m42138b(this.f38116e);
            this.f38116e = null;
        }
    }
}
