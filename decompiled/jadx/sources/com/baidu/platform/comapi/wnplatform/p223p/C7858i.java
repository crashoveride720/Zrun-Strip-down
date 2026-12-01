package com.baidu.platform.comapi.wnplatform.p223p;

import android.text.TextUtils;
import com.baidu.entity.p068pb.WalkPlan;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.p055ar.marker.model.SegmentTypeCons;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.basestruct.Point;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.i */
/* JADX INFO: loaded from: classes3.dex */
public class C7858i {

    /* JADX INFO: renamed from: a */
    private static ArrayList<a> f38261a = null;

    /* JADX INFO: renamed from: b */
    private static boolean f38262b = false;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.i$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public Point f38263a;

        /* JADX INFO: renamed from: b */
        public String f38264b;

        /* JADX INFO: renamed from: c */
        public int f38265c;

        /* JADX INFO: renamed from: d */
        public int f38266d;

        /* JADX INFO: renamed from: e */
        public String f38267e;
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.i$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public String f38268a;

        /* JADX INFO: renamed from: b */
        public String f38269b;

        /* JADX INFO: renamed from: c */
        public int f38270c;

        /* JADX INFO: renamed from: d */
        public String f38271d;

        /* JADX INFO: renamed from: e */
        public ArrayList<Point> f38272e;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<b> m42341a(WalkPlan walkPlan, int i10, MapLanguage mapLanguage) {
        boolean z10;
        WalkPlan.Routes routes;
        ArrayList<b> arrayList = new ArrayList<>();
        m42343a(walkPlan, i10);
        int i11 = 0;
        f38262b = false;
        if (walkPlan != null && i10 < walkPlan.getRoutesCount()) {
            List<WalkPlan.ARGuide> arGuideList = walkPlan.getArGuideList();
            int i12 = 0;
            int i13 = 0;
            boolean z11 = false;
            while (i12 < arGuideList.size()) {
                WalkPlan.ARGuide aRGuide = arGuideList.get(i12);
                int legIdx = aRGuide.getLegIdx();
                if (i10 == aRGuide.getRouteIdx()) {
                    List<WalkPlan.ARGuide.GuideV1.BaseInfo> baseInfoList = aRGuide.getGuideV1().getBaseInfoList();
                    for (int i14 = i11; i14 < baseInfoList.size(); i14++) {
                        WalkPlan.ARGuide.GuideV1.BaseInfo baseInfo = baseInfoList.get(i14);
                        int stepIdx = baseInfo.getStepIdx();
                        int spIdx = baseInfo.getSpIdx();
                        int modelType = baseInfo.getModelType();
                        if (modelType == 14) {
                            if (i10 < walkPlan.getRoutesCount() && (routes = walkPlan.getRoutes(i10)) != null && legIdx < routes.getLegsCount()) {
                                WalkPlan.Routes.Legs legs = routes.getLegs(legIdx);
                                for (int i15 = i13; i15 <= stepIdx; i15++) {
                                    if (i15 < legs.getStepsCount() && legs.getSteps(i15).getDistance() > 100) {
                                        f38262b = true;
                                    }
                                }
                            }
                            z10 = true;
                            z11 = false;
                        } else {
                            z10 = true;
                        }
                        if (z11) {
                            modelType = 0;
                        }
                        if (modelType == 4) {
                            i13 = stepIdx;
                            z11 = z10;
                        }
                        if (modelType > 0 && modelType <= 14 && stepIdx >= 0 && spIdx >= 0) {
                            m42345a(m42339a(legIdx, stepIdx, spIdx), modelType);
                        }
                    }
                }
                i12++;
                i11 = 0;
            }
            int i16 = 0;
            for (int i17 = 0; i17 < f38261a.size(); i17++) {
                a aVar = f38261a.get(i17);
                if (aVar.f38265c > 0) {
                    b bVar = new b();
                    m42344a(bVar, aVar.f38265c);
                    if (SegmentTypeCons.SEGMENT_KAKE_TURN.equals(bVar.f38269b)) {
                        int i18 = i17 + 1;
                        String str = i18 < f38261a.size() ? f38261a.get(i18).f38267e : "";
                        if (TextUtils.isEmpty(str)) {
                            bVar.f38268a = "无名路";
                            if (MapLanguage.ENGLISH == mapLanguage) {
                                bVar.f38268a = "Nameless Road";
                            }
                        } else {
                            bVar.f38268a = str;
                        }
                    }
                    bVar.f38272e = m42342a(f38261a.subList(i16, i17 + 1));
                    if (arGuideList.isEmpty()) {
                        bVar.f38270c = aVar.f38266d;
                    } else {
                        bVar.f38270c = m42338a(bVar.f38272e);
                    }
                    arrayList.add(bVar);
                    i16 = i17;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static void m42343a(WalkPlan walkPlan, int i10) {
        if (walkPlan == null || i10 >= walkPlan.getRoutesCount()) {
            return;
        }
        boolean zIsEmpty = walkPlan.getArGuideList().isEmpty();
        WalkPlan.Routes routes = walkPlan.getRoutes(i10);
        f38261a = new ArrayList<>();
        for (int i11 = 0; i11 < routes.getLegsCount(); i11++) {
            WalkPlan.Routes.Legs legs = routes.getLegs(i11);
            for (int i12 = 0; i12 < legs.getStepsCount(); i12++) {
                WalkPlan.Routes.Legs.Steps steps = legs.getSteps(i12);
                ArrayList<Point> arrayList = ComplexPt.createComplexPt(steps.getSpathList()).mGeoPt.get(0);
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    a aVar = new a();
                    aVar.f38263a = arrayList.get(i13);
                    aVar.f38264b = m42339a(i11, i12, i13);
                    aVar.f38267e = steps.getName();
                    if (zIsEmpty && i13 == arrayList.size() - 1) {
                        aVar.f38265c = 2;
                        aVar.f38266d = steps.getDistance();
                    }
                    f38261a.add(aVar);
                }
            }
        }
        int size = f38261a.size();
        if (size > 0) {
            if (TextUtils.isEmpty(m42340a(walkPlan))) {
                f38261a.get(size - 1).f38265c = 101;
            } else {
                f38261a.get(size - 1).f38265c = 102;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m42339a(int i10, int i11, int i12) {
        return i10 + "-" + i11 + "-" + i12;
    }

    /* JADX INFO: renamed from: a */
    public static String m42340a(WalkPlan walkPlan) {
        return (walkPlan == null || !walkPlan.hasOption() || walkPlan.getOption().getEndCount() <= 0 || walkPlan.getOption().getEnd(walkPlan.getOption().getEndCount() + (-1)) == null) ? "" : walkPlan.getOption().getEnd(walkPlan.getOption().getEndCount() - 1).getFloor();
    }

    /* JADX INFO: renamed from: a */
    private static int m42338a(ArrayList<Point> arrayList) {
        int i10 = 0;
        int distance = 0;
        while (i10 < arrayList.size() && i10 != arrayList.size() - 1) {
            Point point = arrayList.get(i10);
            i10++;
            distance += (int) CoordUtil.getDistance(point, arrayList.get(i10));
        }
        return distance;
    }

    /* JADX INFO: renamed from: a */
    private static ArrayList<Point> m42342a(List<a> list) {
        ArrayList<Point> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(list.get(i10).f38263a);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static void m42344a(b bVar, int i10) {
        if (i10 == 1 || i10 == 2 || i10 == 7) {
            bVar.f38269b = SegmentTypeCons.SEGMENT_KAKE_TURN;
            return;
        }
        if (i10 == 3) {
            bVar.f38269b = SegmentTypeCons.SEGMENT_ENTER_FOOT_BRIDGE;
            return;
        }
        if (i10 == 4) {
            bVar.f38269b = SegmentTypeCons.SEGMENT_ENTER_TUNNEL;
            return;
        }
        if (i10 == 14) {
            bVar.f38269b = SegmentTypeCons.SEGMENT_OUT_TUNNEL;
            return;
        }
        if (i10 != 5 && i10 != 6 && i10 != 8 && i10 != 9 && i10 != 10 && i10 != 11 && i10 != 12 && i10 != 13) {
            if (i10 == 101) {
                bVar.f38269b = SegmentTypeCons.SEGMENT_TERMINAL;
                return;
            } else {
                if (i10 == 102) {
                    bVar.f38269b = SegmentTypeCons.SEGMENT_TERMINAL_GUIDE;
                    return;
                }
                return;
            }
        }
        bVar.f38269b = SegmentTypeCons.SEGMENT_GO_CROSS;
        if (i10 == 8) {
            bVar.f38271d = SegmentTypeCons.SEGMENT_DIRECTIONTYPE_TURN_LEFT;
            return;
        }
        if (i10 == 9) {
            bVar.f38271d = SegmentTypeCons.SEGMENT_DIRECTIONTYPE_TURN_RIGHT;
            return;
        }
        if (i10 == 10) {
            bVar.f38271d = SegmentTypeCons.SEGMENT_DIRECTIONTYPE_TURN_LEFT_FRONT;
            return;
        }
        if (i10 == 11) {
            bVar.f38271d = SegmentTypeCons.SEGMENT_DIRECTIONTYPE_TURN_LEFT_BACK;
            return;
        }
        if (i10 == 12) {
            bVar.f38271d = SegmentTypeCons.SEGMENT_DIRECTIONTYPE_TURN_RIGHT_FRONT;
        } else if (i10 == 13) {
            bVar.f38271d = SegmentTypeCons.SEGMENT_DIRECTIONTYPE_TURN_RIGHT_BACK;
        } else {
            bVar.f38271d = "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m42345a(String str, int i10) {
        for (int i11 = 0; i11 < f38261a.size(); i11++) {
            if (str.equals(f38261a.get(i11).f38264b)) {
                f38261a.get(i11).f38265c = i10;
                return;
            }
        }
    }
}
