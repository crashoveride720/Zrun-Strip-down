package com.baidu.platform.comapi.wnplatform.p223p;

import android.text.TextUtils;
import com.baidu.entity.p068pb.IndoorNavi;
import com.baidu.entity.p068pb.WalkPlan;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.p216j.p217j.C7826a;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7856g {

    /* JADX INFO: renamed from: a */
    public static final String[] f38250a = {"m", "km", "米", "公里"};

    /* JADX INFO: renamed from: b */
    public static final String[] f38251b = {"min", C11807bt.f67029aM, "分钟", "小时"};

    /* JADX INFO: renamed from: c */
    public static final String[] f38252c = {"min", C11807bt.f67029aM, "day", "分钟", "小时", "天"};

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.g$a */
    public enum a {
        EN(0),
        ZH(1);


        /* JADX INFO: renamed from: d */
        private int f38256d;

        a(int i10) {
            this.f38256d = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m42331a() {
            return this.f38256d;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7826a m42318a(WalkPlan walkPlan, int i10) {
        List<WalkPlan.Routes.Legs> legsList;
        WalkPlan.Routes routesM42325b = m42325b(walkPlan, i10);
        if (routesM42325b == null || (legsList = routesM42325b.getLegsList()) == null) {
            return null;
        }
        WalkPlan.Routes.OtherInfo otherinfo = routesM42325b.getOtherinfo();
        int lightNum = (otherinfo == null || !otherinfo.hasLightNum()) ? 0 : otherinfo.getLightNum();
        ArrayList arrayList = new ArrayList();
        LatLng latLngM41016C = C7699b.m41013m().m41016C();
        if (latLngM41016C != null) {
            arrayList.add(latLngM41016C);
        }
        Iterator<WalkPlan.Routes.Legs> it = legsList.iterator();
        int duration = 0;
        int distance = 0;
        while (it.hasNext()) {
            WalkPlan.Routes.Legs next = it.next();
            if (next.hasDuration()) {
                duration += next.getDuration();
            }
            if (next.hasDistance()) {
                distance += next.getDistance();
            }
            List<WalkPlan.Routes.Legs.Steps> stepsList = next.getStepsList();
            if (stepsList != null) {
                for (WalkPlan.Routes.Legs.Steps steps : stepsList) {
                    int spathCount = (steps.getSpathCount() - 5) >> 1;
                    double spath = 0.0d;
                    double spath2 = 0.0d;
                    int i11 = 0;
                    while (i11 < spathCount) {
                        int i12 = i11 << 1;
                        spath2 += (double) steps.getSpath(i12 + 5);
                        spath += (double) steps.getSpath(i12 + 6);
                        arrayList.add(CoordUtil.mc2ll(new GeoPoint(spath, spath2)));
                        i11++;
                        it = it;
                    }
                }
            }
            it = it;
        }
        LatLng latLngM41100g = C7699b.m41013m().m41100g();
        if (latLngM41100g != null) {
            arrayList.add(latLngM41100g);
        }
        C7826a c7826a = new C7826a();
        c7826a.m42156a(distance);
        c7826a.m42159b(duration);
        c7826a.m42163d(i10);
        c7826a.m42157a(arrayList);
        c7826a.m42161c(lightNum);
        return c7826a;
    }

    /* JADX INFO: renamed from: b */
    public static int m42324b() {
        if (!m42328c()) {
            return 0;
        }
        WalkPlan walkPlanM41026M = C7699b.m41013m().m41026M();
        int iM42317a = m42317a(walkPlanM41026M);
        if (walkPlanM41026M != null && walkPlanM41026M.hasOption() && walkPlanM41026M.getOption().hasStart()) {
            String floor = walkPlanM41026M.getOption().getStart().getFloor();
            String building = walkPlanM41026M.getOption().getStart().getBuilding();
            if (!TextUtils.isEmpty(floor) && !TextUtils.isEmpty(building) && (iM42317a == 2 || iM42317a == 3)) {
                return 1;
            }
        }
        return 2;
    }

    /* JADX INFO: renamed from: c */
    public static String m42327c(WalkPlan walkPlan) {
        return (walkPlan == null || !walkPlan.hasOption() || walkPlan.getOption().getEndCount() <= 0 || walkPlan.getOption().getEnd(walkPlan.getOption().getEndCount() + (-1)) == null || !walkPlan.getOption().getEnd(walkPlan.getOption().getEndCount() + (-1)).hasFloor()) ? new String("") : walkPlan.getOption().getEnd(walkPlan.getOption().getEndCount() - 1).getFloor();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m42329d() {
        WalkPlan walkPlanM41026M = C7699b.m41013m().m41026M();
        return (walkPlanM41026M == null || walkPlanM41026M.getRoutesCount() != 0 || walkPlanM41026M.getIndoorNavisCount() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m42330e() {
        int iM42316a = m42316a();
        return iM42316a == 1 || iM42316a == 2 || iM42316a == 3;
    }

    /* JADX INFO: renamed from: b */
    public static List<C7826a> m42326b(WalkPlan walkPlan) {
        if (walkPlan == null) {
            return null;
        }
        int routesCount = walkPlan.getRoutesCount();
        ArrayList arrayList = new ArrayList(routesCount);
        for (int i10 = 0; i10 < routesCount; i10++) {
            C7826a c7826aM42318a = m42318a(walkPlan, i10);
            if (c7826aM42318a != null) {
                arrayList.add(c7826aM42318a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static WalkPlan.Routes m42325b(WalkPlan walkPlan, int i10) {
        if (walkPlan == null) {
            return null;
        }
        int routesCount = walkPlan.getRoutesCount();
        if (i10 < 0 || i10 >= routesCount) {
            return null;
        }
        return walkPlan.getRoutes(i10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m42328c() {
        WalkPlan walkPlanM41026M = C7699b.m41013m().m41026M();
        return (walkPlanM41026M == null || walkPlanM41026M.getIndoorNavisCount() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static void m42323a(int i10, a aVar, StringBuffer stringBuffer) {
        int iM42331a = aVar.m42331a();
        if (iM42331a != 0) {
            iM42331a++;
        }
        if (i10 < 1000) {
            if (stringBuffer != null) {
                stringBuffer.append(String.format("%d%s", Integer.valueOf(i10), f38250a[iM42331a]));
                return;
            }
            return;
        }
        String str = i10 % 1000 == 0 ? "%.0f%s" : "%.1f%s";
        if (stringBuffer != null) {
            int i11 = i10 / 1000;
            if (i11 >= 100) {
                stringBuffer.append(String.format("%d%s", Integer.valueOf(i11), f38250a[iM42331a + 1]));
            } else {
                stringBuffer.append(String.format(str, Double.valueOf(((double) i10) / 1000.0d), f38250a[iM42331a + 1]));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42321a(int i10, int i11, StringBuffer stringBuffer) {
        if (stringBuffer != null) {
            if (i10 < 60) {
                stringBuffer.append(i11 == 2 ? "少于1分钟" : "less than 1 minute");
                return;
            }
            int i12 = (i10 / 3600) % 24;
            int i13 = (i10 / 60) % 60;
            if (i10 < 3600) {
                stringBuffer.append(i13);
                stringBuffer.append(f38252c[i11 + 1]);
                return;
            }
            if (i10 < 86400) {
                stringBuffer.append(i12);
                stringBuffer.append(f38252c[i11 + 2]);
                if (i13 > 0) {
                    stringBuffer.append(i13);
                    stringBuffer.append(i11 == 2 ? "分" : "min");
                    return;
                }
                return;
            }
            stringBuffer.append(i10 / 86400);
            String[] strArr = f38252c;
            stringBuffer.append(strArr[i11 + 3]);
            if (i12 > 0) {
                stringBuffer.append(i12);
                stringBuffer.append(strArr[i11 + 2]);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m42320a(int i10, MapLanguage mapLanguage) {
        return m42319a(i10, mapLanguage == MapLanguage.CHINESE ? 2 : -1);
    }

    /* JADX INFO: renamed from: a */
    public static String m42319a(int i10, int i11) {
        StringBuffer stringBuffer = new StringBuffer();
        m42321a(i10, i11, stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x006c A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static int m42317a(WalkPlan walkPlan) {
        char c10;
        char c11;
        if (m42329d()) {
            if (walkPlan.getIndoorNavisCount() != 0) {
                return 3;
            }
        } else {
            int iM41124z = C7699b.m41013m().m41124z();
            WalkPlan.Routes routes = (walkPlan == null || walkPlan.getRoutesCount() <= 0 || iM41124z >= walkPlan.getRoutesCount()) ? null : walkPlan.getRoutes(iM41124z);
            if (routes != null) {
                c10 = 0;
                c11 = 0;
                for (int i10 = 0; i10 < routes.getLegsCount(); i10++) {
                    WalkPlan.Routes.Legs.LegLinked legLinked = routes.getLegs(i10).getLegLinked();
                    if (legLinked != null && legLinked.hasPrev()) {
                        if (c10 == 0) {
                            c10 = 1;
                        } else {
                            c11 = 1;
                        }
                    }
                    if (legLinked != null && legLinked.hasNext()) {
                        if (c10 == 0) {
                            c10 = 2;
                        } else {
                            c11 = 2;
                        }
                    }
                }
            }
            if (c10 == 2) {
                if (c11 == 1) {
                    return 4;
                }
                return 1;
            }
            if (c10 == 1) {
                return 0;
            }
            if (c11 == 2) {
                return 3;
            }
            return 2;
        }
        c10 = 0;
        c11 = 0;
        if (c10 == 2) {
            if (c11 == 1) {
                return 4;
            }
            return 1;
        }
        if (c10 == 1) {
            return 0;
        }
        if (c11 == 2) {
            return 3;
        }
        return 2;
    }

    /* JADX INFO: renamed from: a */
    public static void m42322a(int i10, MapLanguage mapLanguage, StringBuffer stringBuffer) {
        m42323a(i10, mapLanguage == MapLanguage.CHINESE ? a.ZH : a.EN, stringBuffer);
    }

    /* JADX INFO: renamed from: a */
    public static int m42316a() {
        WalkPlan walkPlanM41026M = C7699b.m41013m().m41026M();
        int i10 = -1;
        if (walkPlanM41026M != null && walkPlanM41026M.getIndoorNavisCount() != 0) {
            List<IndoorNavi> indoorNavisList = walkPlanM41026M.getIndoorNavisList();
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < indoorNavisList.size(); i14++) {
                IndoorNavi indoorNavi = indoorNavisList.get(i14);
                if (indoorNavi.getRoutesCount() != 0) {
                    int locLevel = indoorNavi.getRoutes(0).getLocLevel();
                    if (locLevel == 1) {
                        i11++;
                    } else if (locLevel == 2) {
                        i12++;
                    } else if (locLevel == 3) {
                        i13++;
                    }
                }
            }
            i10 = i11 == indoorNavisList.size() ? 1 : -1;
            if (i12 + i13 == indoorNavisList.size()) {
                return i13 == indoorNavisList.size() ? 3 : 2;
            }
        }
        return i10;
    }
}
