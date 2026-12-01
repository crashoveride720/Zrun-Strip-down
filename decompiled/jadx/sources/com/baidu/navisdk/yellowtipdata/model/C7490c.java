package com.baidu.navisdk.yellowtipdata.model;

import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.C11869f;
import com.umeng.ccg.C11902a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7490c {

    /* JADX INFO: renamed from: m */
    private static final C7490c f35900m = new C7490c();

    /* JADX INFO: renamed from: i */
    private d[] f35909i;

    /* JADX INFO: renamed from: a */
    public int f35901a = 20;

    /* JADX INFO: renamed from: b */
    public String[] f35902b = null;

    /* JADX INFO: renamed from: c */
    public b[] f35903c = null;

    /* JADX INFO: renamed from: d */
    public a[] f35904d = null;

    /* JADX INFO: renamed from: e */
    public c[] f35905e = null;

    /* JADX INFO: renamed from: f */
    public boolean f35906f = false;

    /* JADX INFO: renamed from: g */
    public CopyOnWriteArrayList<g> f35907g = null;

    /* JADX INFO: renamed from: h */
    private String[] f35908h = null;

    /* JADX INFO: renamed from: j */
    private SparseArray<g> f35910j = null;

    /* JADX INFO: renamed from: k */
    private f f35911k = null;

    /* JADX INFO: renamed from: l */
    private ArrayList<e> f35912l = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.c$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public void m39561a(int i10) {
        }

        /* JADX INFO: renamed from: a */
        public void m39562a(String str) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.c$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public void m39563a(String str) {
        }

        /* JADX INFO: renamed from: b */
        public void m39564b(String str) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.c$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public int f35917a = -1;

        /* JADX INFO: renamed from: b */
        public String f35918b;

        /* JADX INFO: renamed from: c */
        public int f35919c;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (this.f35917a != eVar.f35917a || this.f35919c != eVar.f35919c) {
                    return false;
                }
                String str = this.f35918b;
                String str2 = eVar.f35918b;
                if (str != null) {
                    return str.equals(str2);
                }
                if (str2 == null) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f35917a * 31;
            String str = this.f35918b;
            return ((i10 + (str != null ? str.hashCode() : 0)) * 31) + this.f35919c;
        }

        public String toString() {
            return "GroupInfo{id=" + this.f35917a + ", name='" + this.f35918b + "', size=" + this.f35919c + '}';
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.c$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        public String f35920a;

        /* JADX INFO: renamed from: b */
        public int f35921b;

        /* JADX INFO: renamed from: c */
        public String f35922c;

        /* JADX INFO: renamed from: d */
        public int f35923d;

        /* JADX INFO: renamed from: e */
        public int f35924e;

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("url:" + this.f35920a + ";");
            stringBuffer.append("icon:" + this.f35921b + ";");
            stringBuffer.append("title:" + this.f35922c + ";");
            stringBuffer.append("bgColor:" + this.f35923d + ";");
            stringBuffer.append("show:" + this.f35924e + ";");
            return stringBuffer.toString();
        }
    }

    private C7490c() {
    }

    /* JADX INFO: renamed from: b */
    private d[] m39541b(JSONObject jSONObject) {
        if (jSONObject.opt("routeExplainIcons") == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (jSONObject.opt("routeExplainIcons") instanceof JSONArray) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("routeExplainIcons");
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                if (jSONArrayOptJSONArray.opt(i10) instanceof JSONObject) {
                    LogUtil.m37974e("parseJson", "obj:" + jSONArrayOptJSONArray.opt(i10));
                    arrayList.add(d.m39580a(((JSONObject) jSONArrayOptJSONArray.opt(i10)).optString("url"), ((JSONObject) jSONArrayOptJSONArray.opt(i10)).optInt("unique_style", 0) == 1));
                } else {
                    arrayList.add(d.m39579a(jSONArrayOptJSONArray.optString(i10)));
                }
            }
        } else {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("routeExplainIcons");
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObjectOptJSONObject.opt(next) instanceof JSONObject) {
                    arrayList.add(d.m39580a(((JSONObject) jSONObjectOptJSONObject.opt(next)).optString("url"), ((JSONObject) jSONObjectOptJSONObject.opt(next)).optInt("unique_style", 0) == 1));
                } else {
                    arrayList.add(d.m39579a(jSONObjectOptJSONObject.optString(next)));
                }
            }
        }
        return (d[]) arrayList.toArray(new d[arrayList.size()]);
    }

    /* JADX INFO: renamed from: c */
    private a[] m39543c(JSONObject jSONObject) {
        if (jSONObject.opt("actions") == null) {
            return new a[0];
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("actions");
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            LogUtil.m37974e("parseJson", "obj:" + jSONArrayOptJSONArray.opt(i10));
            a aVar = new a();
            aVar.m39561a(((JSONObject) jSONArrayOptJSONArray.opt(i10)).optInt("key"));
            aVar.m39562a(((JSONObject) jSONArrayOptJSONArray.opt(i10)).optString("value"));
            arrayList.add(aVar);
        }
        return (a[]) arrayList.toArray(new a[arrayList.size()]);
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m39544d() {
        this.f35901a = 10;
        this.f35902b = new String[]{"#FFFFFF", "#FFFFFF", "#F75B5B"};
        CopyOnWriteArrayList<g> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.f35907g = copyOnWriteArrayList;
        copyOnWriteArrayList.add(new g(0, "在转离", 0, null, 0).m39605h(0));
        this.f35907g.add(new g(1, "离转在", 0, null, 0).m39605h(0));
        this.f35907g.add(new g(2, "网络连接中断", 0, null, 0, true).m39605h(0));
        this.f35907g.add(new g(3, "本地化车牌设置提示", 31, null, 0, true).m39609l(3).m39605h(2));
        this.f35907g.add(new g(4, "本地化可以/无法避开提示", 20, null, 0, true).m39605h(0).m39609l(3));
        this.f35907g.add(new g(5, "非官方云端干预信息", 20, null, 0).m39605h(0).m39609l(25));
        this.f35907g.add(new g(6, "官方云端干预信息", 7, null, 0).m39605h(0));
        this.f35907g.add(new g(7, "躲避拥堵", 105, null, 0, true).m39605h(1).m39609l(25));
        this.f35907g.add(new g(8, "路线雷达进入提示", 0, null, 0).m39605h(1));
        this.f35907g.add(new g(9, "轨迹路线提示", 10, null, 0));
        this.f35907g.add(new g(10, "官方事故提醒", 115, null, 0, true).m39605h(1).m39609l(25));
        this.f35907g.add(new g(11, "恶劣天气", 0, null, 0).m39605h(1).m39609l(5));
        this.f35907g.add(new g(12, "长途服务区", 0, null, 0).m39605h(1));
        this.f35907g.add(new g(13, "终点纠错", 2, null, 0));
        this.f35907g.add(new g(14, "轮渡提示", 61, null, 0).m39605h(1).m39609l(5));
        this.f35907g.add(new g(15, "路线排序", 0, null, 0).m39605h(0).m39609l(5));
        this.f35907g.add(new g(16, "离线优先", 0, null, 0).m39605h(0));
        this.f35907g.add(new g(17, "途径路小黄条", 0, null, 0).m39605h(0));
        this.f35907g.add(new g(18, "WIFI提示", 9, null, 0));
        this.f35907g.add(new g(19, "离线数据实效小黄条", 0, null, 0).m39605h(0));
        this.f35907g.add(new g(20, "拥堵度提示", 101, null, 0).m39605h(1).m39609l(5));
        this.f35907g.add(new g(21, "终点推荐", 51, null, 0).m39605h(0));
        this.f35907g.add(new g(22, "事故展示", 111, null, 0).m39605h(1).m39609l(25));
        this.f35907g.add(new g(23, "运营小黄条", 18, null, 0).m39605h(0).m39609l(3));
        this.f35907g.add(new g(24, "营业时间危险", 41, null, 0).m39605h(1).m39609l(5));
        this.f35907g.add(new g(25, "营业时间关闭", 11, null, 0).m39605h(0).m39609l(5));
        this.f35907g.add(new g(26, "灰度库提示", 71, null, 0).m39605h(1).m39609l(5));
        this.f35907g.add(new g(27, "高速优先-无高速路线", 42, null, 0, true).m39605h(2).m39609l(5));
        this.f35907g.add(new g(28, "高速优先-首条绕路", 42, null, 0, true).m39605h(1).m39609l(5));
        this.f35907g.add(new g(29, "灰不走高速-都走高速", 42, null, 0, true).m39605h(1).m39609l(5));
        this.f35907g.add(new g(30, "不走高速-起点在高速", 42, null, 0, true).m39605h(1).m39609l(5));
        this.f35907g.add(new g(31, "非官方云端干预信息——已避开", 95, null, 1).m39605h(1).m39609l(25));
        this.f35907g.add(new g(32, "ugc消息提醒", 0, null, 0).m39605h(1).m39609l(5));
        this.f35907g.add(new g(33, "openapi小黄条", 21, null, 1).m39605h(1).m39609l(5));
        this.f35907g.add(new g(34, "空载驶入小黄条", 55, null, 1).m39605h(0).m39609l(5));
        this.f35907g.add(new g(35, "未来出行通用小黄条", 108, null, 0).m39605h(0));
        this.f35907g.add(new g(36, "深圳服务端运营小黄条", 141, null, 0).m39605h(1).m39609l(3));
        this.f35907g.add(new g(37, "深国际化算路提示", 25, null, 0).m39605h(1).m39609l(5));
        this.f35907g.add(new g(38, "停车难度预测", 138, null, 0).m39605h(1));
        this.f35907g.add(new g(39, "终点智能替换", 15, null, 1, 2, 2, true).m39591a("取消").m39595b("换回").m39609l(3).m39605h(0));
        this.f35907g.add(new g(40, "高速费限时免费", 35, null, 0));
        this.f35907g.add(new g(41, "终点 PGC 调度（不可点击）", 20, null, 1).m39605h(0).m39609l(5));
        this.f35907g.add(new g(42, "驾车页收藏-路线排入top3", 35, null, 0).m39605h(1).m39609l(3));
        this.f35907g.add(new g(43, "驾车页收藏-路线未排入top3", 36, null, 0).m39605h(1).m39609l(3));
        this.f35907g.add(new g(44, "收藏夹-本地化可点击", 22, null, 0).m39605h(0).m39609l(3));
        this.f35907g.add(new g(45, "收藏夹-收藏路线变化", 22, null, 0).m39605h(1).m39609l(5));
        this.f35907g.add(new g(46, "极端路面状况预测", 33, null, 1).m39605h(1).m39609l(3));
        this.f35907g.add(new g(47, "节假日高速免费提示小黄条", 108, null, 0, true).m39605h(1).m39609l(5));
        this.f35907g.add(new g(48, "非车牌限行直跳提示", 15, null, 1, 2, 2, "取消", "可通行", false).m39605h(0).m39609l(3));
        this.f35907g.add(new g(49, "购物中心子点引导", 51, null, 1, 2, 2, "取消", "商铺门前", false).m39605h(1));
        this.f35907g.add(new g(50, "路况预测", 101, null, 0).m39605h(1).m39609l(3));
        this.f35907g.add(new g(51, "预上线已避开", 94, null, 1).m39605h(1).m39609l(25));
        this.f35907g.add(new g(52, "预上线未避开", 20, null, 1).m39605h(0).m39609l(25));
        this.f35907g.add(new g(53, "小路", 100, null, 1).m39605h(1).m39609l(25));
        this.f35907g.add(new g(54, "路线全局解释", 102, null, 1));
        this.f35907g.add(new g(55, "工商商业化项目", 300, null, 0).m39605h(1).m39609l(5));
        this.f35907g.add(new g(56, "部分路线需要轮渡/步行，请合理安排出行", 103, null, 1, true).m39605h(1));
        this.f35907g.add(new g(57, "货车硬限已规避", 90, null, 1).m39605h(1));
        this.f35907g.add(new g(58, "货车硬限无法规避", 18, null, 1).m39605h(0));
        this.f35907g.add(new g(59, "货车软限已规避", 101, null, 1).m39605h(1));
        this.f35907g.add(new g(60, "货车软限无法规避", 50, null, 1).m39605h(0));
        this.f35907g.add(new g(61, "途径高架桥梁路段，请注意行车安全", 25, null, 0).m39605h(1).m39609l(25));
        this.f35907g.add(new g(62, "外埠车辆需办理进京证，请提前办理", 350, null, 0, true).m39605h(1).m39609l(3));
        this.f35907g.add(new g(63, "xx路（路面颠簸）/（路面未铺设）/（无路灯），已为您避开", 100, null, 1).m39605h(1).m39609l(25));
        this.f35907g.add(new g(64, "导航保障运营黄条", 70, null, 0, true).m39609l(3));
        this.f35907g.add(new g(68, "无法规避通行证限行", 15, null, 0, 1, 0, false).m39595b("去添加").m39609l(3).m39605h(0));
        this.f35907g.add(new g(69, "已规避通行证限行", 22, null, 0, 1, 0, false).m39595b("去添加").m39609l(3).m39605h(1));
        this.f35907g.add(new g(70, "POI人流量提示", 71, null, 0, 0, 0, false).m39609l(5).m39605h(1));
        this.f35907g.add(new g(71, "通行费预估提示", 65, null, 0, 0, 0, false).m39609l(5).m39605h(1));
        this.f35907g.add(new g(72, "分时段交规/普通交规/紧急大门无法避开提示", 20, null, 0, 4, 0, false).m39609l(25).m39605h(0));
        this.f35907g.add(new g(73, "非机动车道无法避开提示", 20, null, 0, 4, 0, false).m39609l(25).m39605h(0));
        this.f35907g.add(new g(74, "窄路无法避开提示", 20, null, 0, 4, 0, false).m39609l(25).m39605h(0));
        this.f35907g.add(new g(75, "颠簸无法避开提示", 20, null, 0, 4, 0, false).m39609l(25).m39605h(0));
        this.f35907g.add(new g(76, "非机动车道避开提示", 32, null, 0, 4, 0, false).m39609l(25).m39605h(1));
        this.f35907g.add(new g(77, "窄路避开提示", 32, null, 0, 4, 0, false).m39609l(25).m39605h(1));
        this.f35907g.add(new g(78, "颠簸避开提示", 32, null, 0, 4, 0, false).m39609l(25).m39605h(1));
        this.f35907g.add(new g(79, "跨多车道避开提示", 32, null, 0, 4, 0, false).m39609l(25).m39605h(1));
        this.f35907g.add(new g(80, "避开个人熟路拥堵", 32, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(81, "避开常规路线拥堵", 32, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(82, "避开最短路线拥堵", 32, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(83, "避开紧急大门/分时段/普通交规", 32, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(84, "终点接驳步导", 32, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(85, "疑似阻断已避开", 32, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(86, "疑似阻断避不开", 32, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(97, "新手途经高速提示-新手运营位", 20, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(127, "ACE黄条-小度条", 70, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(133, "智慧高速-小黄条", 50, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(134, "新手模式非第一次展示-小黄条", 1, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(135, "自驾游-小黄条", 10, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(136, "新能源-小黄条", 30, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(137, "新手模式第一次展示-小黄条", 40, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(138, "智能停车", 60, null, 0, 4, 0, false).m39609l(25));
        this.f35907g.add(new g(139, "终点展示", 16, null, 1, 4, 5));
        this.f35907g.add(new g(140, "终点展示", 16, null, 1, 4, 5));
        this.f35907g.add(new g(141, "终点展示", 16, null, 1, 4, 5));
        this.f35907g.add(new g(155, "手车互联-实时联动-小度条", 77, null, 0, 0, 12, 0, 0));
        this.f35907g.add(new g(156, "手车互联-去公司-小度条", 77, null, 0, 0, 13, 0, 0));
        this.f35907g.add(new g(157, "手车互联-回家-小度条", 77, null, 0, 0, 14, 0, 0));
        this.f35907g.add(new g(158, "手车互联-智能预测-小度条", 77, null, 0, 0, 15, 0, 0));
        this.f35910j = new SparseArray<>();
        for (g gVar : this.f35907g) {
            this.f35910j.append(gVar.f35925a, gVar);
        }
    }

    /* JADX INFO: renamed from: e */
    private c[] m39547e(JSONObject jSONObject) {
        if (jSONObject.opt("duIcons") == null) {
            return new c[0];
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("duIcons");
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            LogUtil.m37974e("parseJson", "obj:" + jSONArrayOptJSONArray.opt(i10));
            c cVar = new c();
            cVar.m39576f(((JSONObject) jSONArrayOptJSONArray.opt(i10)).optInt("type"));
            cVar.m39573c(((JSONObject) jSONArrayOptJSONArray.opt(i10)).optString("url"));
            cVar.m39567a(((JSONObject) jSONArrayOptJSONArray.opt(i10)).optString("ne_url"));
            if (cVar.m39565a() == 4) {
                cVar.m39571b(((JSONObject) jSONArrayOptJSONArray.opt(i10)).optString(TextBundle.TEXT_ENTRY));
            } else {
                if (cVar.m39569b() == null) {
                }
            }
            String[] strArrM39540a = m39540a(((JSONObject) jSONArrayOptJSONArray.opt(i10)).optString(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE));
            if (strArrM39540a != null && strArrM39540a.length == 2) {
                cVar.m39578h(Integer.parseInt(strArrM39540a[0].trim()));
                cVar.m39566a(Integer.parseInt(strArrM39540a[1].trim()));
            }
            String[] strArrM39540a2 = m39540a(((JSONObject) jSONArrayOptJSONArray.opt(i10)).optString("insets"));
            if (strArrM39540a2 == null || strArrM39540a2.length != 4) {
                cVar.m39568a(false);
            } else {
                cVar.m39568a(true);
                cVar.m39575e(Integer.parseInt(strArrM39540a2[0].trim()));
                cVar.m39572c(Integer.parseInt(strArrM39540a2[1].trim()));
                cVar.m39570b(Integer.parseInt(strArrM39540a2[2].trim()));
                cVar.m39574d(Integer.parseInt(strArrM39540a2[3].trim()));
            }
            cVar.m39577g(((JSONObject) jSONArrayOptJSONArray.opt(i10)).optInt("vAxis"));
            arrayList.add(cVar);
        }
        return (c[]) arrayList.toArray(new c[arrayList.size()]);
    }

    /* JADX INFO: renamed from: g */
    private void m39549g() {
        try {
            ArrayList arrayList = new ArrayList(this.f35907g);
            int size = arrayList.size();
            int[] iArr = new int[size];
            int[] iArr2 = new int[size];
            int[] iArr3 = new int[size];
            for (int i10 = 0; i10 < size; i10++) {
                g gVar = (g) arrayList.get(i10);
                if (gVar != null) {
                    iArr[i10] = gVar.f35925a;
                    iArr2[i10] = gVar.f35927c;
                    iArr3[i10] = gVar.f35929e;
                } else {
                    LogUtil.m37974e("BNYellowBannerTipsModel", "setYBarTypeAndPriorityArray --> copyTipsType.get(" + i10 + ") is null!");
                }
            }
            JNIGuidanceControl.getInstance().setYBarTypeAndPriorityArray(1, iArr, iArr2, iArr3);
            JNIGuidanceControl.getInstance().setYBarTypeAndPriorityArray(2, iArr, iArr2, iArr3);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m39551a(JSONObject jSONObject) {
        try {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("yellow_tips");
                this.f35901a = jSONObject2.getInt("expire_time");
                this.f35908h = m39540a(jSONObject2.getString("icons"));
                this.f35909i = m39541b(jSONObject2);
                this.f35902b = m39540a(jSONObject2.getString("bgcolors"));
                this.f35904d = m39543c(jSONObject2);
                this.f35903c = m39545d(jSONObject2);
                this.f35905e = m39547e(jSONObject2);
                if (this.f35907g == null) {
                    this.f35907g = new CopyOnWriteArrayList<>();
                }
                if (this.f35910j == null) {
                    this.f35910j = new SparseArray<>();
                }
                JSONArray jSONArray = jSONObject2.getJSONArray("types");
                int i10 = 0;
                int i11 = 0;
                while (i11 < jSONArray.length()) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i11);
                    String string = jSONObject3.getString("priority");
                    String strOptString = jSONObject3.optString("innavi");
                    int iOptInt = jSONObject3.optInt("in_speedy");
                    int iOptInt2 = jSONObject3.optInt("clickAction");
                    int iOptInt3 = jSONObject3.optInt("group_id", -1);
                    int iOptInt4 = jSONObject3.optInt("previewClickAction", i10);
                    int iOptInt5 = jSONObject3.optInt("naviClickAction");
                    String strOptString2 = jSONObject3.optString("cancelText");
                    String strOptString3 = jSONObject3.optString("confirmText");
                    if (TextUtils.isEmpty(string)) {
                        string = "0";
                    }
                    if (TextUtils.isEmpty(strOptString)) {
                        strOptString = "0";
                    }
                    int iOptInt6 = jSONObject3.optInt("type");
                    JSONArray jSONArray2 = jSONArray;
                    String strOptString4 = jSONObject3.optString("name");
                    int i12 = i11;
                    String strOptString5 = jSONObject3.optString(TextBundle.TEXT_ENTRY);
                    String str = string;
                    if (iOptInt6 == 46) {
                        strOptString = "1";
                    }
                    String str2 = strOptString;
                    int iOptInt7 = jSONObject3.optInt(C11902a.f67838w, -1);
                    JSONObject jSONObject4 = jSONObject2;
                    int iOptInt8 = jSONObject3.optInt("leftIcon", -1);
                    int iOptInt9 = jSONObject3.optInt("rightIcon", -1);
                    int iOptInt10 = jSONObject3.optInt("bgImage", -1);
                    int iOptInt11 = jSONObject3.optInt("tab", 63);
                    int iOptInt12 = jSONObject3.optInt("text_color", -1);
                    int iOptInt13 = jSONObject3.optInt("isCompare");
                    g gVar = new g();
                    gVar.m39611n(iOptInt6).m39599c(strOptString4).m39610m(Integer.parseInt(str)).m39601d(strOptString5).m39606i(Integer.parseInt(str2)).m39592a(iOptInt == 1).m39590a(iOptInt2).m39608k(iOptInt5).m39595b(strOptString3).m39605h(iOptInt3).m39609l(iOptInt4).m39591a(strOptString2).m39594b(iOptInt7).m39600d(iOptInt8).m39602e(iOptInt9).m39598c(iOptInt10).m39603f(iOptInt11).m39604g(iOptInt12).m39607j(iOptInt13);
                    this.f35907g.add(gVar);
                    this.f35910j.append(iOptInt6, gVar);
                    i11 = i12 + 1;
                    jSONObject2 = jSONObject4;
                    jSONArray = jSONArray2;
                    i10 = 0;
                }
                JSONObject jSONObject5 = jSONObject2;
                if (jSONObject.optJSONObject("yellow_tips_h5") != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("yellow_tips_h5");
                    f fVar = new f();
                    this.f35911k = fVar;
                    fVar.f35920a = jSONObjectOptJSONObject.optString("url");
                    this.f35911k.f35921b = jSONObjectOptJSONObject.optInt("icon");
                    this.f35911k.f35923d = jSONObjectOptJSONObject.optInt("bg_color");
                    this.f35911k.f35922c = jSONObjectOptJSONObject.optString(MessageBundle.TITLE_ENTRY);
                    this.f35911k.f35924e = jSONObjectOptJSONObject.optInt("show");
                }
                if (this.f35912l == null) {
                    this.f35912l = new ArrayList<>();
                }
                if (jSONObject5.optJSONArray(C11869f.f67384K) != null) {
                    JSONArray jSONArrayOptJSONArray = jSONObject5.optJSONArray(C11869f.f67384K);
                    if (jSONArrayOptJSONArray.length() > 0) {
                        for (int i13 = 0; i13 < jSONArrayOptJSONArray.length(); i13++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i13);
                            if (jSONObjectOptJSONObject2 != null) {
                                e eVar = new e();
                                eVar.f35917a = jSONObjectOptJSONObject2.optInt("index");
                                eVar.f35918b = jSONObjectOptJSONObject2.optString("name");
                                this.f35912l.add(eVar);
                            }
                        }
                    }
                }
                this.f35906f = true;
            } catch (Exception e10) {
                m39548f();
                e10.printStackTrace();
            }
            m39546e();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public int m39558f(int i10) {
        if (this.f35910j == null) {
            m39544d();
        }
        g gVar = this.f35910j.get(i10);
        if (gVar != null) {
            return gVar.f35927c;
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: h */
    public boolean m39560h(int i10) {
        if (this.f35910j == null) {
            m39544d();
        }
        g gVar = this.f35910j.get(i10);
        if (gVar != null) {
            return gVar.f35930f;
        }
        return false;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append("expireTime:" + this.f35901a + ";");
            int i10 = 0;
            int i11 = 0;
            while (true) {
                String[] strArr = this.f35908h;
                if (strArr == null || i11 >= strArr.length) {
                    break;
                }
                stringBuffer.append("icons" + i11 + SystemInfoUtil.COLON + this.f35908h[i11] + ";");
                i11++;
            }
            int i12 = 0;
            while (true) {
                String[] strArr2 = this.f35902b;
                if (strArr2 == null || i12 >= strArr2.length) {
                    break;
                }
                stringBuffer.append("bgcolors" + i12 + SystemInfoUtil.COLON + this.f35902b[i12] + ";");
                i12++;
            }
            int i13 = 0;
            while (true) {
                b[] bVarArr = this.f35903c;
                if (bVarArr == null || i13 >= bVarArr.length) {
                    break;
                }
                stringBuffer.append("bgImages" + i13 + SystemInfoUtil.COLON + this.f35903c[i13] + ";");
                i13++;
            }
            int i14 = 0;
            while (true) {
                a[] aVarArr = this.f35904d;
                if (aVarArr == null || i14 >= aVarArr.length) {
                    break;
                }
                stringBuffer.append("actions" + i14 + SystemInfoUtil.COLON + this.f35904d[i14] + ";");
                i14++;
            }
            int i15 = 0;
            while (true) {
                c[] cVarArr = this.f35905e;
                if (cVarArr == null || i15 >= cVarArr.length) {
                    break;
                }
                stringBuffer.append("duIcons" + i15 + SystemInfoUtil.COLON + this.f35905e[i15] + ";");
                i15++;
            }
            while (true) {
                CopyOnWriteArrayList<g> copyOnWriteArrayList = this.f35907g;
                if (copyOnWriteArrayList == null || i10 >= copyOnWriteArrayList.size()) {
                    break;
                }
                stringBuffer.append("TipsTypeList" + i10 + SystemInfoUtil.COLON + this.f35907g.get(i10).toString() + ";");
                i10++;
            }
        } catch (Exception unused) {
            LogUtil.m37974e("Navi", "toString Exception");
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.c$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public int f35913a = 1;

        /* JADX INFO: renamed from: b */
        public String f35914b = null;

        /* JADX INFO: renamed from: a */
        public int m39565a() {
            return this.f35913a;
        }

        /* JADX INFO: renamed from: b */
        public String m39569b() {
            return this.f35914b;
        }

        /* JADX INFO: renamed from: c */
        public void m39573c(String str) {
            this.f35914b = str;
        }

        /* JADX INFO: renamed from: d */
        public void m39574d(int i10) {
        }

        /* JADX INFO: renamed from: e */
        public void m39575e(int i10) {
        }

        /* JADX INFO: renamed from: f */
        public void m39576f(int i10) {
            this.f35913a = i10;
        }

        /* JADX INFO: renamed from: g */
        public void m39577g(int i10) {
        }

        /* JADX INFO: renamed from: h */
        public void m39578h(int i10) {
        }

        /* JADX INFO: renamed from: a */
        public void m39567a(String str) {
        }

        /* JADX INFO: renamed from: b */
        public void m39571b(String str) {
        }

        /* JADX INFO: renamed from: c */
        public void m39572c(int i10) {
        }

        /* JADX INFO: renamed from: a */
        public void m39568a(boolean z10) {
        }

        /* JADX INFO: renamed from: b */
        public void m39570b(int i10) {
        }

        /* JADX INFO: renamed from: a */
        public void m39566a(int i10) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.c$g */
    public static class g {

        /* JADX INFO: renamed from: a */
        private int f35925a;

        /* JADX INFO: renamed from: b */
        private String f35926b;

        /* JADX INFO: renamed from: c */
        private int f35927c;

        /* JADX INFO: renamed from: d */
        private String f35928d;

        /* JADX INFO: renamed from: e */
        private int f35929e;

        /* JADX INFO: renamed from: f */
        private boolean f35930f;

        /* JADX INFO: renamed from: g */
        private int f35931g;

        /* JADX INFO: renamed from: h */
        private int f35932h;

        /* JADX INFO: renamed from: i */
        private String f35933i;

        /* JADX INFO: renamed from: j */
        private String f35934j;

        /* JADX INFO: renamed from: k */
        private int f35935k;

        /* JADX INFO: renamed from: l */
        private int f35936l;

        /* JADX INFO: renamed from: m */
        private int f35937m;

        /* JADX INFO: renamed from: n */
        private int f35938n;

        /* JADX INFO: renamed from: o */
        private int f35939o;

        /* JADX INFO: renamed from: p */
        private int f35940p;

        /* JADX INFO: renamed from: q */
        private int f35941q;

        /* JADX INFO: renamed from: r */
        private int f35942r;

        public g(int i10, String str, int i11, String str2, int i12, int i13, int i14, String str3, String str4, boolean z10) {
            this(i10, str, i11, str2, i12, i13, i14, z10);
            this.f35934j = str3;
            this.f35933i = str4;
        }

        /* JADX INFO: renamed from: a */
        public g m39591a(String str) {
            this.f35934j = str;
            if (this.f35925a == 39 && TextUtils.isEmpty(str)) {
                this.f35934j = "取消";
            }
            return this;
        }

        /* JADX INFO: renamed from: b */
        public g m39595b(String str) {
            this.f35933i = str;
            if (this.f35925a == 39 && TextUtils.isEmpty(str)) {
                this.f35933i = "换回";
            }
            return this;
        }

        /* JADX INFO: renamed from: j */
        public g m39607j(int i10) {
            return this;
        }

        /* JADX INFO: renamed from: k */
        public g m39608k(int i10) {
            this.f35932h = i10;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public g m39609l(int i10) {
            this.f35936l = i10;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public g m39610m(int i10) {
            this.f35927c = i10;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public g m39611n(int i10) {
            this.f35925a = i10;
            return this;
        }

        public String toString() {
            return "TipsType{type=" + this.f35925a + ", name='" + this.f35926b + "', priority=" + this.f35927c + ", text='" + this.f35928d + "', innavi=" + this.f35929e + ", isSpeedy=" + this.f35930f + ", clickAction=" + this.f35931g + ", navClickAction=" + this.f35932h + ", confirmText='" + this.f35933i + "', cancelText='" + this.f35934j + "', groupId=" + this.f35935k + ", previewClickType=" + this.f35936l + ", duDynamicAction=" + this.f35937m + ", duDynamicLeftIcon=" + this.f35938n + ", duDynamicRightIcon=" + this.f35939o + ", duDynamicBgImage=" + this.f35940p + ", duDynamicShowTab=" + this.f35941q + ", duDynamicTextColor=" + this.f35942r + '}';
        }

        /* JADX INFO: renamed from: c */
        public g m39599c(String str) {
            this.f35926b = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public g m39601d(String str) {
            this.f35928d = str;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public g m39602e(int i10) {
            this.f35939o = i10;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public g m39603f(int i10) {
            this.f35941q = i10;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public g m39604g(int i10) {
            this.f35942r = i10;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public g m39605h(int i10) {
            this.f35935k = i10;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public g m39606i(int i10) {
            this.f35929e = i10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public int m39597c() {
            return this.f35932h;
        }

        /* JADX INFO: renamed from: d */
        public g m39600d(int i10) {
            this.f35938n = i10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public g m39598c(int i10) {
            this.f35940p = i10;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public g m39592a(boolean z10) {
            this.f35930f = z10;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public String m39596b() {
            return this.f35933i;
        }

        /* JADX INFO: renamed from: a */
        public g m39590a(int i10) {
            this.f35931g = i10;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public String m39593a() {
            return this.f35934j;
        }

        /* JADX INFO: renamed from: b */
        public g m39594b(int i10) {
            this.f35937m = i10;
            return this;
        }

        public g(int i10, String str, int i11, String str2, int i12) {
            this.f35935k = -1;
            this.f35936l = 0;
            this.f35925a = i10;
            this.f35926b = str;
            this.f35927c = i11;
            this.f35928d = str2;
            this.f35929e = i12;
        }

        public g(int i10, String str, int i11, String str2, int i12, boolean z10) {
            this(i10, str, i11, str2, i12);
            this.f35930f = z10;
        }

        public g(int i10, String str, int i11, String str2, int i12, int i13, int i14, boolean z10) {
            this(i10, str, i11, str2, i12, z10);
            this.f35931g = i13;
            this.f35932h = i14;
        }

        public g() {
            this.f35935k = -1;
            this.f35936l = 0;
        }

        public g(int i10, String str, int i11, String str2, int i12, int i13, int i14, int i15, int i16) {
            this(i10, str, i11, str2, i12);
            this.f35937m = i13;
            this.f35938n = i14;
            this.f35939o = i15;
            this.f35940p = i16;
        }

        public g(int i10, String str, int i11, String str2, int i12, int i13, int i14) {
            this(i10, str, i11, str2, i12);
            this.f35931g = i13;
            this.f35936l = i14;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m39548f() {
        this.f35901a = 10;
        this.f35908h = null;
        this.f35902b = null;
        this.f35907g = null;
        this.f35910j = null;
        this.f35912l = null;
        this.f35909i = null;
        this.f35911k = null;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.c$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        private String f35915a;

        /* JADX INFO: renamed from: b */
        private boolean f35916b;

        /* JADX INFO: renamed from: a */
        public static d m39580a(String str, boolean z10) {
            d dVar = new d();
            if (!TextUtils.isEmpty(str)) {
                str = str.replace("\"", "").replace("\\", "");
            }
            dVar.f35915a = str;
            dVar.f35916b = z10;
            return dVar;
        }

        public String toString() {
            return "ExplainIcon{url='" + this.f35915a + "', uniqueStyle=" + this.f35916b + '}';
        }

        /* JADX INFO: renamed from: a */
        public static d m39579a(String str) {
            d dVar = new d();
            if (!TextUtils.isEmpty(str)) {
                str = str.replace("\"", "").replace("\\", "");
            }
            dVar.f35915a = str;
            return dVar;
        }
    }

    /* JADX INFO: renamed from: g */
    public final g m39559g(int i10) {
        if (this.f35910j == null) {
            m39544d();
        }
        return this.f35910j.get(i10);
    }

    /* JADX INFO: renamed from: c */
    public static C7490c m39542c() {
        return f35900m;
    }

    /* JADX INFO: renamed from: c */
    public String m39555c(int i10) {
        if (this.f35910j == null) {
            m39544d();
        }
        g gVar = this.f35910j.get(i10);
        return gVar != null ? gVar.f35933i : "确认";
    }

    /* JADX INFO: renamed from: b */
    public void m39554b() {
        if (this.f35908h == null || this.f35902b == null || this.f35907g == null) {
            m39544d();
        }
        m39549g();
        LogUtil.m37974e("BNYellowBannerTipsModel:", toString());
    }

    /* JADX INFO: renamed from: b */
    public int m39553b(int i10) {
        if (this.f35910j == null) {
            m39544d();
        }
        g gVar = this.f35910j.get(i10);
        if (gVar != null) {
            return gVar.f35931g;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    private void m39546e() {
        if (LogUtil.LOGGABLE) {
            SparseArray<g> sparseArray = this.f35910j;
            if (sparseArray == null) {
                LogUtil.m37974e("BNYellowBannerTipsModel", "printYBannerCloudConfig,mTipsTypeMap is null");
            } else if (sparseArray.size() < 1) {
                LogUtil.m37974e("BNYellowBannerTipsModel", "printYBannerCloudConfig,mTipsTypeMap is empty");
            } else {
                LogUtil.m37974e("BNYellowBannerTipsModel", "printYBannerCloudConfig,mTipsTypeMap:" + this.f35910j.toString());
            }
            ArrayList<e> arrayList = this.f35912l;
            if (arrayList == null) {
                LogUtil.m37974e("BNYellowBannerTipsModel", "printYBannerCloudConfig,mGroupInfoList is null");
            } else if (arrayList.size() < 1) {
                LogUtil.m37974e("BNYellowBannerTipsModel", "printYBannerCloudConfig,mGroupInfoList is empty");
            } else {
                LogUtil.m37974e("BNYellowBannerTipsModel", "printYBannerCloudConfig,mGroupInfoList:" + Arrays.toString(this.f35912l.toArray()));
            }
            d[] dVarArr = this.f35909i;
            if (dVarArr == null) {
                LogUtil.m37974e("BNYellowBannerTipsModel", "printYBannerCloudConfig,mExplainIcons is null");
            } else {
                if (dVarArr.length < 1) {
                    LogUtil.m37974e("BNYellowBannerTipsModel", "printYBannerCloudConfig,mExplainIcons is empty");
                    return;
                }
                LogUtil.m37974e("BNYellowBannerTipsModel", "printYBannerCloudConfig,mExplainIcons:" + Arrays.toString(this.f35909i));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public int m39557e(int i10) {
        if (this.f35910j == null) {
            m39544d();
        }
        g gVar = this.f35910j.get(i10);
        if (gVar != null) {
            return gVar.f35936l;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private String[] m39540a(String str) {
        try {
            if (str.startsWith("[") || str.startsWith("{")) {
                str = str.substring(1);
            }
            if (str.endsWith("]") || str.endsWith("}")) {
                str = str.substring(0, str.length() - 1);
            }
            String[] strArrSplit = str.split(SystemInfoUtil.COMMA);
            for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                String strReplace = strArrSplit[i10].replace("\"", "");
                strArrSplit[i10] = strReplace;
                strArrSplit[i10] = strReplace.replace("\\", "");
            }
            return strArrSplit;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String[] m39552a() {
        return this.f35908h;
    }

    /* JADX INFO: renamed from: a */
    public String m39550a(int i10) {
        if (this.f35910j == null) {
            m39544d();
        }
        g gVar = this.f35910j.get(i10);
        return gVar != null ? gVar.f35934j : "取消";
    }

    /* JADX INFO: renamed from: d */
    private b[] m39545d(JSONObject jSONObject) {
        if (jSONObject.opt("bgImages") != null) {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("bgImages");
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                LogUtil.m37974e("parseJson", "obj:" + jSONArrayOptJSONArray.opt(i10));
                b bVar = new b();
                bVar.m39564b(((JSONObject) jSONArrayOptJSONArray.opt(i10)).optString("url"));
                bVar.m39563a(((JSONObject) jSONArrayOptJSONArray.opt(i10)).optString("ne_url"));
                arrayList.add(bVar);
            }
            return (b[]) arrayList.toArray(new b[arrayList.size()]);
        }
        return new b[0];
    }

    /* JADX INFO: renamed from: d */
    public int m39556d(int i10) {
        if (this.f35910j == null) {
            m39544d();
        }
        g gVar = this.f35910j.get(i10);
        if (gVar != null) {
            return gVar.f35935k;
        }
        return -1;
    }
}
