package com.baidu.navisdk.pbprocess;

import com.baidu.entity.p068pb.Cars;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.platform.comjni.tools.ProtobufUtils;
import com.google.protobuf.micro.MessageMicro;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.pbprocess.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5408a {

    /* JADX INFO: renamed from: a */
    private static final String f26389a = "a";

    /* JADX INFO: renamed from: a */
    public static List<Cars.Content.Steps> m25979a(int i10, Cars cars) {
        ArrayList arrayList = new ArrayList();
        if (cars != null && cars.getContent() != null && i10 < cars.getContent().getRoutesCount()) {
            Iterator<Cars.Content.Routes.Legs> it = cars.getContent().getRoutes(i10).getLegsList().iterator();
            while (it.hasNext()) {
                for (Cars.Content.Routes.Legs.Stepis stepis : it.next().getStepisList()) {
                    for (int s10 = stepis.getS(); s10 < stepis.getS() + stepis.getN(); s10++) {
                        if (s10 < cars.getContent().getStepsList().size()) {
                            arrayList.add(cars.getContent().getStepsList().get(s10));
                        }
                    }
                }
            }
            LogUtil.m37974e("CarRouteUtils", "getListDataWithCarResultByNavi " + arrayList.size());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static int m25980b(Cars cars, int i10) {
        int duration = 0;
        if (i10 >= 0 && cars != null && cars.hasContent() && cars.getContent().getRoutesCount() > 0 && cars.getContent().getRoutesCount() > i10 && cars.getContent().getRoutes(i10) != null) {
            int i11 = 0;
            for (Cars.Content.Routes.Legs legs : cars.getContent().getRoutes(i10).getLegsList()) {
                duration += legs.getDuration();
                LogUtil.m37974e(f26389a, "getCarDuration --> legs[" + i11 + "].getDuration() = " + legs.getDuration());
                i11++;
            }
            LogUtil.m37974e(f26389a, "getCarDuration --> duration = " + duration);
        }
        return duration;
    }

    /* JADX INFO: renamed from: c */
    public static String[] m25985c(Cars cars) {
        Cars.Content.Routes routes;
        String[] strArr = new String[3];
        if (cars != null) {
            for (int i10 = 0; i10 < 3; i10++) {
                if (cars.hasContent() && cars.getContent().getRoutesCount() > i10 && (routes = cars.getContent().getRoutes(i10)) != null && routes.hasRouteMd5()) {
                    strArr[i10] = routes.getRouteMd5();
                }
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f26389a, "getRouteMd5 --> routeMd5Array = " + Arrays.toString(strArr));
        }
        return strArr;
    }

    /* JADX INFO: renamed from: d */
    public static List<Cars.Content.Steps> m25987d(Cars cars, int i10) {
        ArrayList arrayList = new ArrayList();
        if (cars != null && cars.getContent() != null && i10 < cars.getContent().getRoutesCount()) {
            Iterator<Cars.Content.Routes.Legs> it = cars.getContent().getRoutes(i10).getLegsList().iterator();
            while (it.hasNext()) {
                for (Cars.Content.Routes.Legs.Stepis stepis : it.next().getStepisList()) {
                    for (int s10 = stepis.getS(); s10 < stepis.getS() + stepis.getN(); s10++) {
                        if (s10 < cars.getContent().getStepsList().size()) {
                            arrayList.add(cars.getContent().getStepsList().get(s10));
                        }
                    }
                }
            }
            LogUtil.m37974e("CarRouteUtils", "getListDataWithCarResultByNavi " + arrayList.size());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static String m25988e(Cars cars, int i10) {
        String routeLabelName;
        return (cars == null || cars.getContent() == null || cars.getContent().getRoutesList().isEmpty() || cars.getContent().getRoutes(i10) == null || (routeLabelName = cars.getContent().getRoutes(i10).getRouteLabelName()) == null) ? "" : routeLabelName;
    }

    /* JADX INFO: renamed from: f */
    public static int m25989f(Cars cars, int i10) {
        int toll;
        if (cars == null || cars.getContent() == null || cars.getContent().getRoutesList().isEmpty() || cars.getContent().getRoutes(i10) == null || (toll = cars.getContent().getRoutes(i10).getToll()) <= 0) {
            return 0;
        }
        return toll;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m25990g(Cars cars, int i10) {
        return cars == null || cars.getContent() == null || i10 >= cars.getContent().getRoutesCount();
    }

    /* JADX INFO: renamed from: c */
    public static int m25984c(Cars cars, int i10) {
        int lightNum;
        if (cars == null || cars.getContent() == null || cars.getContent().getRoutesList().isEmpty() || cars.getContent().getRoutes(i10) == null || (lightNum = cars.getContent().getRoutes(i10).getLightNum()) <= 0) {
            return 0;
        }
        return lightNum;
    }

    /* JADX INFO: renamed from: c */
    public static int m25983c() {
        return m25986d(m25975a());
    }

    /* JADX INFO: renamed from: b */
    public static String m25981b(Cars cars) {
        String startName = (cars != null && cars.hasOption() && cars.getOption().hasStartName()) ? cars.getOption().getStartName() : "";
        return startName == null ? "" : startName;
    }

    /* JADX INFO: renamed from: b */
    public static String[] m25982b() {
        return m25985c(m25975a());
    }

    /* JADX INFO: renamed from: a */
    public static int m25974a(Cars cars, int i10) {
        int distance = 0;
        if (i10 >= 0 && cars != null && cars.hasContent() && cars.getContent().getRoutesCount() > 0 && cars.getContent().getRoutesCount() > i10 && cars.getContent().getRoutes(i10) != null) {
            int i11 = 0;
            for (Cars.Content.Routes.Legs legs : cars.getContent().getRoutes(i10).getLegsList()) {
                distance += legs.getDistance();
                LogUtil.m37974e(f26389a, "getCarDistance --> legs[" + i11 + "].getDistance() = " + legs.getDistance());
                i11++;
            }
            LogUtil.m37974e(f26389a, "getCarDistance --> distance = " + distance);
        }
        return distance;
    }

    /* JADX INFO: renamed from: d */
    public static int m25986d(Cars cars) {
        if (cars == null || !cars.hasContent()) {
            return 0;
        }
        return cars.getContent().getRoutesCount();
    }

    /* JADX INFO: renamed from: a */
    public static String m25977a(Cars cars) {
        String endName = (cars != null && cars.hasOption() && cars.getOption().hasEndName()) ? cars.getOption().getEndName() : "";
        return endName == null ? "" : endName;
    }

    /* JADX INFO: renamed from: a */
    public static List<Cars.Content.Steps> m25978a(int i10) {
        LogUtil.m37974e("CarRouteUtils", "tryToRepairData " + i10);
        Cars carsM25976a = m25976a(BNRoutePlaner.getInstance().m20361m(1));
        new ArrayList();
        return m25979a(i10, carsM25976a);
    }

    /* JADX INFO: renamed from: a */
    public static Cars m25975a() {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f != null) {
            return c4927f.m22499d();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static Cars m25976a(byte[] bArr) {
        try {
            List<MessageMicro> messageLiteList = ProtobufUtils.getMessageLiteList(bArr);
            if (messageLiteList == null) {
                return null;
            }
            for (MessageMicro messageMicro : messageLiteList) {
                if (messageMicro instanceof Cars) {
                    return (Cars) messageMicro;
                }
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }
}
