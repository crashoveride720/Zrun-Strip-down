package com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance;

import android.text.TextUtils;
import android.widget.ImageView;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.C4907m;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.navimageloader.C7376b;
import com.baidu.navisdk.util.navimageloader.C7377c;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.internal.p524ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5307e {

    /* JADX INFO: renamed from: a */
    private static boolean f25921a = false;

    /* JADX INFO: renamed from: b */
    private static ConcurrentHashMap<String, Integer> f25922b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    private static ConcurrentHashMap<String, Integer> f25923c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d */
    private static ConcurrentHashMap<String, C4907m.c> f25924d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e */
    private static ConcurrentHashMap<String, HashSet<String>> f25925e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f */
    private static ConcurrentHashMap<Integer, Integer> f25926f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.e$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        int f25927a = 99;

        /* JADX INFO: renamed from: b */
        int f25928b;

        /* JADX INFO: renamed from: c */
        int f25929c;
    }

    static {
        f25922b.put("晴", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_sunny));
        f25922b.put("阴", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_overcast));
        f25922b.put("多云", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_cloudy));
        f25922b.put("小雨", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_light_rain));
        f25922b.put("中雨", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_moderate_rain));
        f25922b.put("大雨", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_heavy_rain));
        f25922b.put("暴雨", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_storm_rain));
        f25922b.put("阵雨", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_shower));
        f25922b.put("雷阵雨", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_thunder_shower));
        f25922b.put("雾", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_foggy));
        f25922b.put("霾", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_haze));
        f25922b.put("雨夹雪", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_sleet));
        f25922b.put("小雪", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_light_snow));
        f25922b.put("中雪", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_moderate_snow));
        f25922b.put("大雪", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_heavy_snow));
        f25922b.put("冰雹", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_hail));
        f25922b.put("浮尘", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_float_dust));
        f25922b.put("扬沙", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_sand_storm));
        f25923c.put("晴", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_sunny_dark));
        f25923c.put("多云", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_cloudy_dark));
        f25923c.put("阵雨", Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_weather_shower_dark));
        f25926f.put(123, Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_pavement_wet));
        f25926f.put(124, Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_pavement_snow));
        f25926f.put(125, Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_pavement_freeze));
        f25926f.put(Integer.valueOf(WebSocketProtocol.PAYLOAD_SHORT), Integer.valueOf(C4662R.drawable.nsdk_drawable_route_result_pavement_snow));
        f25924d.put("晴", new C4907m.c(3, "路面干燥", "能见度高"));
        f25924d.put("阴", new C4907m.c(3, "路面干燥", "能见度较低"));
        f25924d.put("多云", new C4907m.c(3, "路面干燥", "能见度较低"));
        f25924d.put("小雨", new C4907m.c(3, "路面潮湿", "能见度较低"));
        f25924d.put("中雨", new C4907m.c(3, "路面潮湿", "能见度较低"));
        f25924d.put("大雨", new C4907m.c(3, "路面潮湿", "能见度较低"));
        f25924d.put("暴雨", new C4907m.c(3, "路面潮湿", "能见度较低"));
        f25924d.put("阵雨", new C4907m.c(3, "路面潮湿", "能见度较低"));
        f25924d.put("雷阵雨", new C4907m.c(3, "路面潮湿", "能见度较低"));
        f25924d.put("冰雹", new C4907m.c(3, "路面潮湿", "能见度较低"));
        f25924d.put("雾", new C4907m.c(3, "路面干燥", "能见度较低"));
        f25924d.put("霾", new C4907m.c(3, "路面干燥", "能见度较低"));
        f25924d.put("浮尘", new C4907m.c(3, "路面干燥", "能见度较低"));
        f25924d.put("扬沙", new C4907m.c(3, "路面干燥", "能见度较低"));
        f25924d.put("雨夹雪", new C4907m.c(3, "路面有雪水", "能见度较低"));
        f25924d.put("小雪", new C4907m.c(3, "路面有雪水", "能见度较低"));
        f25924d.put("中雪", new C4907m.c(3, "路面有雪水", "能见度较低"));
        f25924d.put("大雪", new C4907m.c(3, "路面有雪水", "能见度较低"));
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("能见度极低");
        f25925e.put("晴", hashSet);
        HashSet<String> hashSet2 = new HashSet<>();
        hashSet2.add("能见度极低");
        f25925e.put("阴", hashSet2);
        HashSet<String> hashSet3 = new HashSet<>();
        hashSet3.add("能见度极低");
        f25925e.put("多云", hashSet3);
        HashSet<String> hashSet4 = new HashSet<>();
        hashSet4.add("路面干燥");
        f25925e.put("中雨", hashSet4);
        HashSet<String> hashSet5 = new HashSet<>();
        hashSet5.add("能见度高");
        hashSet5.add("路面干燥");
        f25925e.put("大雨", hashSet5);
        HashSet<String> hashSet6 = new HashSet<>();
        hashSet6.add("能见度高");
        hashSet6.add("路面干燥");
        f25925e.put("暴雨", hashSet6);
        HashSet<String> hashSet7 = new HashSet<>();
        hashSet7.add("能见度高");
        f25925e.put("雾", hashSet7);
        HashSet<String> hashSet8 = new HashSet<>();
        hashSet8.add("能见度高");
        f25925e.put("霾", hashSet8);
        HashSet<String> hashSet9 = new HashSet<>();
        hashSet9.add("能见度高");
        f25925e.put("冰雹", hashSet9);
        HashSet<String> hashSet10 = new HashSet<>();
        hashSet10.add("能见度高");
        f25925e.put("浮尘", hashSet10);
        HashSet<String> hashSet11 = new HashSet<>();
        hashSet11.add("能见度高");
        f25925e.put("扬沙", hashSet11);
        HashSet<String> hashSet12 = new HashSet<>();
        hashSet12.add("路面干燥");
        f25925e.put("中雪", hashSet12);
        HashSet<String> hashSet13 = new HashSet<>();
        hashSet13.add("能见度高");
        hashSet13.add("路面干燥");
        f25925e.put("大雪", hashSet13);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0129  */
    /* JADX WARN: Code duplicated, block: B:75:0x0143 A[EDGE_INSN: B:75:0x0143->B:48:0x0143 BREAK  A[LOOP:0: B:18:0x0086->B:47:0x013d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x013d A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x0129, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static ArrayList<C4907m> m25288a(ArrayList<C4907m> arrayList, int i10, double d10) {
        int i11;
        int iM25286a;
        int i12;
        if (LogUtil.LOGGABLE) {
            LogUtil.printList("MeteorUtils", "updateDataByLevel", "meteorInfoList", arrayList);
            LogUtil.m37974e("MeteorUtils", "updateDataByLevel --> level = " + i10);
        }
        double dM15562d = C3588e.m15545k().m15562d();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MeteorUtils", "updateDataByLevel --> units = " + dM15562d);
        }
        if (dM15562d == 0.0d || arrayList == null || arrayList.isEmpty()) {
            return new ArrayList<>();
        }
        int iRint = (int) Math.rint(d10 / 1.3d);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MeteorUtils", "updateDataByLevel --> showSize = " + iRint);
        }
        ArrayList<C4907m> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList(arrayList);
        int size = arrayList3.size();
        a aVar = new a();
        int i13 = 0;
        int i14 = 0;
        int i15 = -1;
        while (true) {
            i11 = size - 1;
            if (i13 >= i11 || size < 1) {
                break;
            }
            C4907m c4907m = (C4907m) arrayList3.get(i13);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("MeteorUtils", "updateDataByLevel --> i = " + i13 + ", meteorInfo = " + c4907m);
            }
            if (c4907m == null) {
                iM25286a = i15;
                i12 = i14;
            } else {
                int i16 = i14;
                iM25286a = m25286a(c4907m.f23379d.f23385d, 1.3d);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("MeteorUtils", "updateDataByLevel --> segment = " + iM25286a);
                }
                if (i15 == iM25286a || i13 == 0) {
                    LogUtil.m37974e("MeteorUtils", "updateDataByLevel --> meteorInfo.locationInfo.priority = " + c4907m.f23378c.f23391f + SystemInfoUtil.COMMA + aVar.f25927a);
                    if (c4907m.f23378c.f23391f < aVar.f25927a) {
                        m25290a(c4907m, i13, aVar, iM25286a);
                    }
                } else {
                    if (i15 != -1 || i13 == size - 2) {
                        arrayList2.add(((C4907m) arrayList3.get(aVar.f25928b)).m99644clone());
                        m25290a(c4907m, i13, aVar, iM25286a);
                        i12 = i16 + 1;
                    }
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("MeteorUtils", "updateDataByLevel --> tempSegment is " + iM25286a);
                    }
                    if (i12 >= iRint) {
                        break;
                    }
                }
                i12 = i16;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("MeteorUtils", "updateDataByLevel --> tempSegment is " + iM25286a);
                }
                if (i12 >= iRint) {
                    break;
                    break;
                }
            }
            i13++;
            i14 = i12;
            i15 = iM25286a;
        }
        C4907m c4907m2 = (arrayList3.size() <= i11 || i11 < 0) ? null : (C4907m) arrayList3.get(i11);
        int i17 = aVar.f25928b;
        if (i17 == size - 2 && c4907m2 != null) {
            C4907m c4907mM99644clone = ((C4907m) arrayList3.get(i17)).m99644clone();
            int iM25286a2 = m25286a(c4907mM99644clone.f23379d.f23385d, 1.3d);
            int iM25286a3 = m25286a(c4907m2.f23379d.f23385d, 1.3d);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("MeteorUtils", "updateDataByLevel --> latestSegment = " + iM25286a2 + ", lastSegment = " + iM25286a3);
            }
            if (!arrayList2.contains(c4907mM99644clone) && iM25286a2 != iM25286a3) {
                arrayList2.add(c4907mM99644clone);
            }
        }
        if (c4907m2 != null && !arrayList2.contains(c4907m2)) {
            arrayList2.add(c4907m2);
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.printList("MeteorUtils", "updateDataByLevel", "levelMeteorList", arrayList2);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList<C4907m> m25296b(ArrayList<C4907m> arrayList, int i10, double d10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.printList("MeteorUtils", "updatePavementDataByLevel", "meteorInfoList", arrayList);
            LogUtil.m37974e("MeteorUtils", "updatePavementDataByLevel --> level = " + i10);
        }
        double dM15562d = C3588e.m15545k().m15562d();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MeteorUtils", "updatePavementDataByLevel --> units = " + dM15562d);
        }
        if (dM15562d == 0.0d || arrayList == null || arrayList.isEmpty()) {
            return new ArrayList<>();
        }
        int iRint = (int) Math.rint(d10 / 1.3d);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MeteorUtils", "updatePavementDataByLevel --> showSize = " + iRint);
        }
        ArrayList<C4907m> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList(arrayList);
        int size = arrayList3.size();
        a aVar = new a();
        int i11 = 0;
        int i12 = -1;
        for (int i13 = 0; i13 < size; i13++) {
            C4907m c4907m = (C4907m) arrayList3.get(i13);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("MeteorUtils", "updatePavementDataByLevel --> i = " + i13 + ", meteorInfo = " + c4907m);
            }
            if (c4907m != null) {
                int iM25286a = m25286a(c4907m.f23379d.f23385d, 1.3d);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("MeteorUtils", "updatePavementDataByLevel --> segment = " + iM25286a);
                }
                if (i12 == iM25286a || i13 == 0) {
                    LogUtil.m37974e("MeteorUtils", "updatePavementDataByLevel --> meteorInfo.locationInfo.priority = " + c4907m.f23378c.f23391f + SystemInfoUtil.COMMA + aVar.f25927a);
                    if (c4907m.f23378c.f23391f < aVar.f25927a) {
                        m25290a(c4907m, i13, aVar, iM25286a);
                    }
                } else if (i12 != -1) {
                    arrayList2.add(((C4907m) arrayList3.get(aVar.f25928b)).m99644clone());
                    m25290a(c4907m, i13, aVar, iM25286a);
                    i11++;
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("MeteorUtils", "updatePavementDataByLevel --> tempSegment is " + iM25286a);
                }
                if (i11 >= iRint) {
                    break;
                }
                i12 = iM25286a;
            }
        }
        arrayList2.add(((C4907m) arrayList3.get(aVar.f25928b)).m99644clone());
        return arrayList2;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m25299c() {
        return !m25297b() && m25291a();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m25298b(C4907m c4907m) {
        C4907m.d dVar;
        if (c4907m == null || (dVar = c4907m.f23381f) == null) {
            return false;
        }
        return m25294a(dVar.f23400a);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m25297b() {
        return f25921a;
    }

    /* JADX INFO: renamed from: a */
    public static int m25285a(int i10) {
        Integer num;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MeteorUtils", "getPavementDrawableId --> pavementType = " + i10);
        }
        if (f25926f.containsKey(Integer.valueOf(i10)) && (num = f25926f.get(Integer.valueOf(i10))) != null) {
            return num.intValue();
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m25295a(String str, String str2, String str3) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MeteorUtils", "isMismatchPavement --> climate = " + str + ", describe = " + str2 + ", visDescribe = " + str3);
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if ((TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) || !f25925e.containsKey(str)) {
            return false;
        }
        HashSet<String> hashSet = f25925e.get(str);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MeteorUtils", "isMismatchPavement --> climateSet = " + hashSet);
        }
        if (hashSet == null) {
            return false;
        }
        return hashSet.contains(str2) || hashSet.contains(str3);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m25294a(String str) {
        return !TextUtils.isEmpty(str) && f25922b.containsKey(str);
    }

    /* JADX INFO: renamed from: a */
    public static int m25287a(String str, boolean z10) {
        Integer num;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MeteorUtils", "getWeatherDrawableId --> climate = " + str);
        }
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        Integer num2 = (z10 || (num = f25923c.get(str)) == null) ? f25922b.get(str) : num;
        if (num2 == null) {
            return -1;
        }
        return num2.intValue();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m25293a(C4907m c4907m) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MeteorUtils", "isShouldDeleteStartCityData --> meteorInfo = " + c4907m);
        }
        if (c4907m == null) {
            return true;
        }
        C4907m.b bVar = c4907m.f23378c;
        boolean z10 = m25292a(bVar.f23387b, bVar.f23386a) || c4907m.f23379d.f23382a == 0;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MeteorUtils", "isShouldDeleteStartCityData --> isInStartCity = " + z10);
        }
        return c4907m.f23376a == 0 && z10;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m25292a(int i10, String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MeteorUtils", "isInStartCity --> cityId = " + i10 + " cityName = " + str);
        }
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f == null || c4927f.m22523o() == null) {
            return false;
        }
        RoutePlanNode routePlanNodeM22523o = c4927f.m22523o();
        int districtID = routePlanNodeM22523o.getDistrictID();
        String cityName = routePlanNodeM22523o.getCityName();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MeteorUtils", "isInStartCity --> cityId = " + i10 + " cityName = " + str + " startNode = " + routePlanNodeM22523o + " startCityId = " + districtID);
        }
        return districtID == i10 || TextUtils.equals(str, cityName);
    }

    /* JADX INFO: renamed from: a */
    private static int m25286a(long j10, double d10) {
        double dM15562d = d10 * C3588e.m15545k().m15562d();
        if (dM15562d != 0.0d) {
            return (int) (j10 / dM15562d);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m25291a() {
        if (C4820j.m21710e()) {
            return C5044f.t.m23245b();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static void m25290a(C4907m c4907m, int i10, a aVar, int i11) {
        aVar.f25927a = c4907m.f23378c.f23391f;
        aVar.f25928b = i10;
        aVar.f25929c = i11;
    }

    /* JADX INFO: renamed from: a */
    public static void m25289a(ImageView imageView, C4907m c4907m, boolean z10) {
        if (c4907m == null || imageView == null) {
            return;
        }
        C4907m.c cVar = c4907m.f23380e;
        if (cVar.f23399g && m25285a(cVar.f23398f) != -1) {
            imageView.setImageDrawable(C7080b.m37806f(m25285a(c4907m.f23380e.f23398f)));
            return;
        }
        C7376b c7376bM38831a = new C7376b.b().m38830a(m25287a(c4907m.f23381f.f23400a, z10)).m38832b(m25287a(c4907m.f23381f.f23400a, z10)).m38831a();
        C7377c c7377cM38836d = C7377c.m38836d();
        C4907m.d dVar = c4907m.f23381f;
        c7377cM38836d.m38840a(z10 ? dVar.f23402c : dVar.f23403d, imageView, c7376bM38831a);
    }
}
