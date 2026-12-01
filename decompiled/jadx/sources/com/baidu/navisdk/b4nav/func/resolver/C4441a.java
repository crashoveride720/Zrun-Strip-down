package com.baidu.navisdk.b4nav.func.resolver;

import com.baidu.entity.p068pb.Cars;
import com.baidu.navisdk.model.datastruct.C4908n;
import com.baidu.navisdk.model.service.C4928a;
import com.baidu.navisdk.module.routeresultbase.logic.calcroute.model.C5281c;
import com.baidu.navisdk.module.routeresultbase.logic.calcroute.model.C5282d;
import com.baidu.navisdk.module.routeresultbase.logic.calcroute.model.C5283e;
import com.baidu.navisdk.module.routeresultbase.logic.calcroute.model.C5284f;
import com.baidu.navisdk.module.routeresultbase.logic.calcroute.model.C5285g;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.checkpoint.C5290a;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.city.C5292a;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.route.C5295a;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.service.C5297a;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.C5304b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4441a {
    /* JADX INFO: renamed from: a */
    public static C5283e m19674a(Cars cars) {
        C5283e c5283e;
        C5283e c5283e2 = new C5283e();
        if (cars != null && cars.hasContent() && cars.getContent().getLongDistanceInfoCount() > 0) {
            ArrayList arrayList = new ArrayList(cars.getContent().getLongDistanceInfoList());
            C5285g c5285g = new C5285g();
            C5284f c5284f = new C5284f();
            C5282d c5282d = new C5282d();
            C5281c c5281c = new C5281c();
            c5283e2.m25125a(c5282d);
            c5283e2.m25126a(c5284f);
            c5283e2.m25127a(c5285g);
            c5283e2.m25124a(c5281c);
            int size = arrayList.size();
            int i10 = 0;
            for (int iM19679b = m19679b(cars); i10 < iM19679b; iM19679b = iM19679b) {
                if (size <= i10) {
                    c5285g.m22358a(new C5285g.a());
                    c5284f.m22358a(new C5284f.a());
                    c5282d.m22358a(new C5282d.a());
                    c5281c.m22358a(new C5281c.a());
                    return c5283e2;
                }
                try {
                    Cars.Content.LongDistanceInfo longDistanceInfo = (Cars.Content.LongDistanceInfo) arrayList.get(i10);
                    if (longDistanceInfo == null) {
                        c5285g.m22358a(new C5285g.a());
                        c5284f.m22358a(new C5284f.a());
                        c5282d.m22358a(new C5282d.a());
                        c5281c.m22358a(new C5281c.a());
                    } else {
                        C5282d.a aVarM19680b = m19680b(longDistanceInfo.getViaCityInfoList());
                        c5282d.m22358a(aVarM19680b);
                        C5284f.a aVarM19681c = m19681c(longDistanceInfo.getViaMainRoadList());
                        c5284f.m22358a(aVarM19681c);
                        C5285g.a aVarM19683d = m19683d(longDistanceInfo.getViaServiceList());
                        c5285g.m22358a(aVarM19683d);
                        C5281c.a aVarM19673a = m19673a(longDistanceInfo.getViaCheckserList());
                        c5281c.m22358a(aVarM19673a);
                        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
                        if (enumC7268i.m38120d()) {
                            c5283e = c5283e2;
                            try {
                                enumC7268i.m38106a("CarsHelper", "解析第" + i10 + "条路线途径市数据", "singleRouteCityData", aVarM19680b.m22357a());
                                enumC7268i.m38106a("CarsHelper", "解析第" + i10 + "条路线途径路数据", "singleRouteRoadData", aVarM19681c.m22357a());
                                enumC7268i.m38106a("CarsHelper", "解析第" + i10 + "条路线服务器数据", "singleRouteServiceData", aVarM19683d.m22357a());
                                enumC7268i.m38106a("CarsHelper", "解析第" + i10 + "条路线检查站数据", "singleRouteCheckpointData", aVarM19673a.m22357a());
                            } catch (IndexOutOfBoundsException e10) {
                                e = e10;
                            }
                        }
                        i10++;
                        c5283e2 = c5283e;
                    }
                    c5283e = c5283e2;
                    i10++;
                    c5283e2 = c5283e;
                } catch (IndexOutOfBoundsException e11) {
                    e = e11;
                    c5283e = c5283e2;
                }
                e = e11;
                c5283e = c5283e2;
                EnumC7268i enumC7268i2 = EnumC7268i.B4NAV;
                if (!enumC7268i2.m38117c()) {
                    return c5283e;
                }
                enumC7268i2.m38108a("parseLongDistanceData IndexOutOfBoundsException!", e);
                return c5283e;
            }
        }
        return c5283e2;
    }

    /* JADX INFO: renamed from: b */
    private static C5282d.a m19680b(List<Cars.Content.LongDistanceInfo.ViaCityInfo> list) {
        C5282d.a aVar = new C5282d.a();
        if (list != null && list.size() > 0) {
            if (list.size() <= 2) {
                for (Cars.Content.LongDistanceInfo.ViaCityInfo viaCityInfo : list) {
                    if (viaCityInfo != null) {
                        aVar.m22358a(m19676a(viaCityInfo));
                    }
                }
            } else {
                HashSet hashSet = new HashSet();
                Cars.Content.LongDistanceInfo.ViaCityInfo viaCityInfo2 = list.get(0);
                Cars.Content.LongDistanceInfo.ViaCityInfo viaCityInfo3 = list.get(list.size() - 1);
                if (viaCityInfo2 != null) {
                    aVar.m22358a(m19676a(viaCityInfo2));
                    hashSet.add(viaCityInfo2.hasCityName() ? viaCityInfo2.getCityName() : "");
                }
                if (viaCityInfo3 != null) {
                    hashSet.add(viaCityInfo3.hasCityName() ? viaCityInfo3.getCityName() : "");
                }
                for (int i10 = 1; i10 < list.size() - 1; i10++) {
                    Cars.Content.LongDistanceInfo.ViaCityInfo viaCityInfo4 = list.get(i10);
                    if (viaCityInfo4 != null) {
                        String cityName = viaCityInfo4.hasCityName() ? viaCityInfo4.getCityName() : "";
                        if (!hashSet.contains(cityName)) {
                            hashSet.add(cityName);
                            aVar.m22358a(m19676a(viaCityInfo4));
                        }
                    }
                }
                if (viaCityInfo3 != null) {
                    aVar.m22358a(m19676a(viaCityInfo3));
                }
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: c */
    public static int[] m19682c(Cars cars) {
        int iM19679b = m19679b(cars);
        int[] iArr = new int[iM19679b];
        for (int i10 = 0; i10 < iM19679b; i10++) {
            if (cars != null && cars.hasContent() && cars.getContent().getRoutesCount() > 0 && cars.getContent().getRoutesCount() > i10 && cars.getContent().getRoutes(i10) != null) {
                Iterator<Cars.Content.Routes.Legs> it = cars.getContent().getRoutes(i10).getLegsList().iterator();
                int distance = 0;
                while (it.hasNext()) {
                    distance += it.next().getDistance();
                    EnumC7268i enumC7268i = EnumC7268i.B4NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("CarsHelper", "parseRouteDistanceArray --> routeCount = " + iM19679b);
                    }
                }
                EnumC7268i enumC7268i2 = EnumC7268i.B4NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("CarsHelper", "parseRouteDistanceArray --> i = " + i10 + " distance = " + distance);
                }
                iArr[i10] = distance;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: d */
    private static C5285g.a m19683d(List<Cars.Content.LongDistanceInfo.ViaService> list) {
        C5285g.a aVar = new C5285g.a();
        if (list != null && list.size() > 0) {
            for (Cars.Content.LongDistanceInfo.ViaService viaService : list) {
                if (viaService != null) {
                    aVar.m22358a(m19678a(viaService));
                }
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: c */
    private static C5284f.a m19681c(List<Cars.Content.LongDistanceInfo.ViaMainRoad> list) {
        C5284f.a aVar = new C5284f.a();
        if (list != null && list.size() > 0) {
            int i10 = 0;
            for (Cars.Content.LongDistanceInfo.ViaMainRoad viaMainRoad : list) {
                if (viaMainRoad != null) {
                    aVar.m22358a(m19677a(viaMainRoad, i10));
                    i10++;
                }
            }
            Collections.sort(aVar.m22357a());
        }
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public static int m19679b(Cars cars) {
        if (cars == null || !cars.hasContent()) {
            return 0;
        }
        int routesCount = cars.getContent().getRoutesCount();
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CarsHelper", "onLongDistanceRouteUpdate --> routeCount = " + routesCount);
        }
        return routesCount;
    }

    /* JADX INFO: renamed from: a */
    private static C5281c.a m19673a(List<Cars.Content.LongDistanceInfo.ViaCheckSer> list) {
        C5281c.a aVar = new C5281c.a();
        if (list != null && list.size() > 0) {
            for (Cars.Content.LongDistanceInfo.ViaCheckSer viaCheckSer : list) {
                if (viaCheckSer != null) {
                    aVar.m22358a(m19675a(viaCheckSer));
                }
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    private static C5292a m19676a(Cars.Content.LongDistanceInfo.ViaCityInfo viaCityInfo) {
        C5292a c5292a = new C5292a();
        c5292a.f25805a = viaCityInfo.hasCityName() ? viaCityInfo.getCityName() : "";
        c5292a.f25806b = viaCityInfo.hasCityId() ? viaCityInfo.getCityId() : -1;
        c5292a.f25807c = viaCityInfo.hasCityDistanceFromStart() ? viaCityInfo.getCityDistanceFromStart() : 0;
        c5292a.f25810f = viaCityInfo.hasPriority() ? viaCityInfo.getPriority() : 99;
        Cars.Content.LongDistanceInfo.Point point = viaCityInfo.hasPoint() ? viaCityInfo.getPoint() : null;
        if (point != null) {
            c5292a.f25809e = new C7505c(point.getX(), point.getY());
        }
        c5292a.f25808d = viaCityInfo.hasDuration() ? viaCityInfo.getDuration() : 0;
        return c5292a;
    }

    /* JADX INFO: renamed from: a */
    private static C5295a m19677a(Cars.Content.LongDistanceInfo.ViaMainRoad viaMainRoad, int i10) {
        C5295a c5295a = new C5295a();
        c5295a.f25858e = (viaMainRoad.hasMainRoadType() ? viaMainRoad.getMainRoadType() : 0) != 1;
        c5295a.f25857d = viaMainRoad.hasDistance() ? viaMainRoad.getDistance() : 0;
        c5295a.f25854a = viaMainRoad.hasMainRoadName() ? viaMainRoad.getMainRoadName() : "";
        c5295a.f25855b = viaMainRoad.hasLaneCount() ? viaMainRoad.getLaneCount() : "";
        c5295a.f25856c = viaMainRoad.hasSpeedLimit() ? viaMainRoad.getSpeedLimit() : "";
        c5295a.f25862i = i10;
        Cars.Content.LongDistanceInfo.Point labelPoint = viaMainRoad.hasLabelPoint() ? viaMainRoad.getLabelPoint() : null;
        if (labelPoint != null) {
            c5295a.f25859f = new C7505c(labelPoint.getX(), labelPoint.getY());
        }
        return c5295a;
    }

    /* JADX INFO: renamed from: a */
    private static C5297a m19678a(Cars.Content.LongDistanceInfo.ViaService viaService) {
        C5297a c5297a = new C5297a();
        c5297a.f25868a = viaService.hasServiceName() ? viaService.getServiceName() : "";
        c5297a.f25869b = viaService.hasServiceDistanceFromStart() ? viaService.getServiceDistanceFromStart() : 0;
        c5297a.f25870c = viaService.hasDuration() ? viaService.getDuration() : 0;
        c5297a.f25872e = (viaService.hasCanBeViaNode() ? viaService.getCanBeViaNode() : 0) != 0;
        Cars.Content.LongDistanceInfo.Point labelPoint = viaService.hasLabelPoint() ? viaService.getLabelPoint() : null;
        if (labelPoint != null) {
            c5297a.f25871d = new C7505c((int) labelPoint.getX(), (int) labelPoint.getY());
        }
        if (viaService.hasServiceSupport()) {
            c5297a.f25874g = viaService.getServiceSupport();
        }
        Cars.Content.LongDistanceInfo.ServiceGasInfo serviceGasInfo = viaService.hasServiceGasInfo() ? viaService.getServiceGasInfo() : null;
        if (serviceGasInfo != null) {
            c5297a.f25873f = new C4928a();
            if (serviceGasInfo.hasStationStatus()) {
                c5297a.f25873f.m22538f(serviceGasInfo.getStationStatus());
            }
            if (serviceGasInfo.hasBrand()) {
                c5297a.f25873f.m22535c(serviceGasInfo.getBrand());
            }
            if (serviceGasInfo.hasLabel()) {
                c5297a.f25873f.m22537e(serviceGasInfo.getLabel());
            }
            if (serviceGasInfo.hasGasType()) {
                c5297a.f25873f.m22536d(serviceGasInfo.getGasType());
            }
        }
        return c5297a;
    }

    /* JADX INFO: renamed from: a */
    private static C5290a m19675a(Cars.Content.LongDistanceInfo.ViaCheckSer viaCheckSer) {
        C5290a c5290a = new C5290a();
        c5290a.f25798a = viaCheckSer.hasCheckserName() ? viaCheckSer.getCheckserName() : "";
        c5290a.f25799b = viaCheckSer.hasCheckserNameDistanceFromStart() ? viaCheckSer.getCheckserNameDistanceFromStart() : 0;
        c5290a.f25800c = viaCheckSer.hasDuration() ? viaCheckSer.getDuration() : 0;
        c5290a.f25802e = (viaCheckSer.hasCanBeViaNode() ? viaCheckSer.getCanBeViaNode() : 0) != 0;
        Cars.Content.LongDistanceInfo.Point labelPoint = viaCheckSer.hasLabelPoint() ? viaCheckSer.getLabelPoint() : null;
        if (labelPoint != null) {
            c5290a.f25801d = new C7505c(labelPoint.getX(), labelPoint.getY());
        }
        return c5290a;
    }

    /* JADX INFO: renamed from: a */
    public static C4908n m19672a() {
        return C5304b.m25271b();
    }
}
