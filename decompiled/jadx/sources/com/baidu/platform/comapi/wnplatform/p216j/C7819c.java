package com.baidu.platform.comapi.wnplatform.p216j;

import com.baidu.entity.p068pb.WalkPlan;
import com.baidu.mapapi.bikenavi.adapter.IBRoutePlanListener;
import com.baidu.mapapi.bikenavi.adapter.IBTTSPlayer;
import com.baidu.mapapi.bikenavi.controllers.BNavigatorWrapper;
import com.baidu.mapapi.bikenavi.model.BikeRoutePlanError;
import com.baidu.mapapi.bikenavi.params.BikeNaviLaunchParam;
import com.baidu.mapapi.bikenavi.params.BikeRouteNodeInfo;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.navisdk.tts.BNTTS;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p196h.C7751b;
import com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a;
import com.baidu.platform.comapi.wnplatform.model.C7837e;
import com.baidu.platform.comapi.wnplatform.model.datastruct.WLocData;
import com.baidu.platform.comapi.wnplatform.option.EngineOptions;
import com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7796b;
import com.baidu.platform.comapi.wnplatform.tts.BaseTTSPlayer;
import com.baidu.platform.comapi.wnplatform.tts.InterfaceC7874b;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.j.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7819c {

    /* JADX INFO: renamed from: a */
    private static C7819c f38103a;

    /* JADX INFO: renamed from: b */
    private static IBTTSPlayer f38104b;

    /* JADX INFO: renamed from: c */
    private static InterfaceC7874b f38105c = new c();

    /* JADX INFO: renamed from: d */
    private InterfaceC7822f f38106d;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.j.c$a */
    public class a implements InterfaceC7796b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BikeNaviLaunchParam f38107a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ IBRoutePlanListener f38108b;

        public a(BikeNaviLaunchParam bikeNaviLaunchParam, IBRoutePlanListener iBRoutePlanListener) {
            this.f38107a = bikeNaviLaunchParam;
            this.f38108b = iBRoutePlanListener;
        }

        @Override // com.baidu.platform.comapi.wnplatform.p208c.InterfaceC7796b
        /* JADX INFO: renamed from: a */
        public void mo41981a(WLocData wLocData) {
            LatLng latLngM41999a = C7699b.m41013m().m41114p().m41999a(wLocData);
            if (latLngM41999a == null) {
                return;
            }
            C7699b.m41013m().m41114p().m42006b(this);
            BikeRouteNodeInfo bikeRouteNodeInfo = new BikeRouteNodeInfo();
            bikeRouteNodeInfo.setLocation(latLngM41999a);
            this.f38107a.startNodeInfo(bikeRouteNodeInfo);
            C7819c.this.m42091a(this.f38107a, this.f38108b);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m42085b(InterfaceC7750a interfaceC7750a) {
        int iMo41445a = interfaceC7750a.mo41445a("vehicle", 0);
        if (iMo41445a == 0) {
            BNavigatorWrapper.getWNavigator().m41043a(1, 1);
        } else if (iMo41445a == 1) {
            BNavigatorWrapper.getWNavigator().m41043a(2, 1);
        }
        if (interfaceC7750a.mo41452b("end_x") == null) {
            return false;
        }
        int length = interfaceC7750a.mo41452b("end_x").length;
        int i10 = length + 1;
        int[] iArr = new int[i10];
        int[] iArr2 = new int[i10];
        int[] iArr3 = new int[i10];
        int[] iArr4 = new int[i10];
        String[] strArr = new String[i10];
        iArr[0] = interfaceC7750a.mo41445a("start_x", 0);
        iArr2[0] = interfaceC7750a.mo41445a("start_y", 0);
        iArr3[0] = interfaceC7750a.mo41445a("start_cityid", 0);
        iArr4[0] = -1;
        strArr[0] = interfaceC7750a.mo41446a("start_uid", "");
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            iArr[i12] = interfaceC7750a.mo41452b("end_x")[i11];
            i11 = i12;
        }
        int i13 = 0;
        while (i13 < length) {
            int i14 = i13 + 1;
            iArr2[i14] = interfaceC7750a.mo41452b("end_y")[i13];
            i13 = i14;
        }
        int i15 = 0;
        while (i15 < length) {
            int i16 = i15 + 1;
            iArr3[i16] = interfaceC7750a.mo41452b("end_cityid")[i15];
            i15 = i16;
        }
        int i17 = 0;
        while (i17 < length) {
            i17++;
            iArr4[i17] = i17;
        }
        String[] strArrMo41450a = interfaceC7750a.mo41450a("end_uid");
        if (strArrMo41450a != null) {
            int i18 = 0;
            while (i18 < length) {
                int i19 = i18 + 1;
                strArr[i19] = strArrMo41450a[i18];
                i18 = i19;
            }
        }
        return BNavigatorWrapper.getWNavigator().m41014A().m42133a(iArr, iArr2, iArr3, iArr4, strArr);
    }

    /* JADX INFO: renamed from: c */
    public static C7819c m42086c() {
        if (f38103a == null) {
            synchronized (C7819c.class) {
                try {
                    if (f38103a == null) {
                        f38103a = new C7819c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38103a;
    }

    /* JADX INFO: renamed from: d */
    public static void m42087d() {
        if (BNavigatorWrapper.getWNavigator().m41030R()) {
            BNavigatorWrapper.getWNavigator().m41111k0();
        }
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7750a m42088a(WalkPlan walkPlan, BikeNaviLaunchParam bikeNaviLaunchParam) {
        C7751b c7751bCreate = BikeRouteNodeInfo.create();
        c7751bCreate.mo41447a(1);
        c7751bCreate.m41460e(bikeNaviLaunchParam.getExtraNaviMode());
        c7751bCreate.m41459d(1);
        c7751bCreate.mo41453c(bikeNaviLaunchParam.getVehicle());
        c7751bCreate.m41456a(walkPlan.getOption().getStart().getSpt(0), walkPlan.getOption().getStart().getSpt(1), walkPlan.getOption().getStartCity().getCode(), walkPlan.getOption().getStart().getFloor(), walkPlan.getOption().getStart().getBuilding(), "");
        int size = walkPlan.getOption().getEndList().size();
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        String[] strArr3 = new String[size];
        for (int i10 = 0; i10 < walkPlan.getOption().getEndList().size(); i10++) {
            iArr[i10] = walkPlan.getOption().getEnd(i10).getSpt(0);
            iArr2[i10] = walkPlan.getOption().getEnd(i10).getSpt(1);
            iArr3[i10] = walkPlan.getOption().getEndCity(0).getCode();
            strArr[i10] = walkPlan.getOption().getEnd(i10).getFloor();
            strArr2[i10] = walkPlan.getOption().getEnd(i10).getBuilding();
            strArr3[i10] = walkPlan.getOption().getEnd(i10).getUid();
        }
        c7751bCreate.m41458a(iArr, iArr2, iArr3, strArr, strArr2, strArr3);
        c7751bCreate.mo41451b(2);
        c7751bCreate.m41457a(walkPlan.toByteArray());
        return c7751bCreate;
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.j.c$c */
    public static class c implements InterfaceC7874b {
        @Override // com.baidu.platform.comapi.wnplatform.tts.InterfaceC7874b
        /* JADX INFO: renamed from: a */
        public int mo42097a(String str, boolean z10) {
            if (!BaseTTSPlayer.f38315a) {
                EngineOptions engineOptionsM41106i = C7699b.m41013m().m41106i();
                if (engineOptionsM41106i != null && engineOptionsM41106i.getLanguageType() == MapLanguage.ENGLISH) {
                    return 0;
                }
                try {
                    return BaseTTSPlayer.m42403a(str, z10);
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
            if (C7819c.f38104b != null) {
                return C7819c.f38104b.playTTSText(str, z10);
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

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.j.c$b */
    public class b implements InterfaceC7822f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IBRoutePlanListener f38110a;

        public b(IBRoutePlanListener iBRoutePlanListener) {
            this.f38110a = iBRoutePlanListener;
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        /* JADX INFO: renamed from: a */
        public void mo16550a(int i10) {
            switch (i10) {
                case -2147483641:
                    this.f38110a.onRoutePlanFail(BikeRoutePlanError.DISTANCE_TOO_CLOSE);
                    break;
                case -2147483640:
                    this.f38110a.onRoutePlanFail(BikeRoutePlanError.DISTANCE_MORE_THAN);
                    break;
                case 16777214:
                    this.f38110a.onRoutePlanFail(BikeRoutePlanError.FORWARD_AK_ERROR);
                    break;
                case Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE /* 16777216 */:
                    this.f38110a.onRoutePlanFail(BikeRoutePlanError.SERVER_UNUSUAL);
                    break;
                case 805306368:
                    this.f38110a.onRoutePlanFail(BikeRoutePlanError.NET_ERR);
                    break;
                default:
                    this.f38110a.onRoutePlanFail(BikeRoutePlanError.PARSE_FAIL);
                    break;
            }
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        public void onRoutePlanStart() {
            this.f38110a.onRoutePlanStart();
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        public void onRoutePlanSuccess() {
            this.f38110a.onRoutePlanSuccess();
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7822f
        /* JADX INFO: renamed from: a */
        public void mo16549a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m42094b(BikeNaviLaunchParam bikeNaviLaunchParam, IBRoutePlanListener iBRoutePlanListener) {
        C7699b.m41013m().m41114p().m42002a(new a(bikeNaviLaunchParam, iBRoutePlanListener));
    }

    /* JADX INFO: renamed from: b */
    public void m42095b(InterfaceC7750a interfaceC7750a, IBRoutePlanListener iBRoutePlanListener) {
        m42084a(interfaceC7750a, iBRoutePlanListener);
    }

    /* JADX INFO: renamed from: b */
    public void m42093b() {
        if (f38104b != null) {
            f38104b = null;
        }
        if (this.f38106d != null) {
            BNavigatorWrapper.getWNavigator().m41014A().m42138b(this.f38106d);
            this.f38106d = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42090a(IBTTSPlayer iBTTSPlayer) {
        f38104b = iBTTSPlayer;
    }

    /* JADX INFO: renamed from: a */
    public void m42091a(BikeNaviLaunchParam bikeNaviLaunchParam, IBRoutePlanListener iBRoutePlanListener) {
        C7837e c7837e = new C7837e();
        c7837e.m42203a(bikeNaviLaunchParam.getStartNodeInfo().getLocation());
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(bikeNaviLaunchParam.getStartNodeInfo().getLocation());
        C7699b.m41013m().m41078b(bikeNaviLaunchParam.getStartNodeInfo().getLocation());
        C7699b.m41013m().m41067a(c7837e);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(bikeNaviLaunchParam.getEndNodeInfo().getLocation());
        InterfaceC7750a interfaceC7750aCreate = BikeNaviLaunchParam.create();
        if (bikeNaviLaunchParam.getVehicle() == 1) {
            interfaceC7750aCreate.mo41453c(bikeNaviLaunchParam.getVehicle());
        }
        interfaceC7750aCreate.mo41447a(1);
        BNavigatorWrapper.getWNavigator().m41097f(1);
        BNavigatorWrapper.getWNavigator().m41090d(bikeNaviLaunchParam.getExtraNaviMode());
        C7699b.m41013m().m41057a(bikeNaviLaunchParam.getEndNodeInfo().getLocation());
        interfaceC7750aCreate.mo41448a((int) geoPointLl2mc.getLongitudeE6(), (int) geoPointLl2mc.getLatitudeE6(), 131, bikeNaviLaunchParam.getStartNodeInfo().getUid());
        interfaceC7750aCreate.mo41451b(0);
        interfaceC7750aCreate.mo41449a(new int[]{(int) geoPointLl2mc2.getLongitudeE6()}, new int[]{(int) geoPointLl2mc2.getLatitudeE6()}, new int[]{131}, new String[]{bikeNaviLaunchParam.getEndNodeInfo().getUid()});
        interfaceC7750aCreate.mo41455d(bikeNaviLaunchParam.mRoadPrefer);
        m42095b(interfaceC7750aCreate, iBRoutePlanListener);
    }

    /* JADX INFO: renamed from: a */
    private void m42084a(InterfaceC7750a interfaceC7750a, IBRoutePlanListener iBRoutePlanListener) {
        if (interfaceC7750a == null) {
            return;
        }
        m42085b(interfaceC7750a);
        BNavigatorWrapper.getWNavigator().m41068a(f38105c);
        if (this.f38106d == null) {
            this.f38106d = new b(iBRoutePlanListener);
        }
        BNavigatorWrapper.getWNavigator().m41014A().m42132a(this.f38106d);
        m42087d();
        MapLanguage languageType = MapLanguage.CHINESE;
        EngineOptions engineOptionsM41106i = BNavigatorWrapper.getWNavigator().m41106i();
        if (engineOptionsM41106i != null) {
            languageType = engineOptionsM41106i.getLanguageType();
        }
        BNavigatorWrapper.getWNavigator().m41014A().m42127a(14, interfaceC7750a.mo41445a("route_data_mode", 0), 0, interfaceC7750a.mo41445a("vehicle", 0), interfaceC7750a.mo41454c("route_buff"), languageType, interfaceC7750a.mo41446a("road_prefer", "0"));
    }

    /* JADX INFO: renamed from: a */
    public boolean m42092a(InterfaceC7750a interfaceC7750a) {
        if (!m42085b(interfaceC7750a)) {
            return false;
        }
        BNavigatorWrapper.getWNavigator().m41068a(f38105c);
        m42087d();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m42089a(WalkPlan walkPlan) {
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
}
