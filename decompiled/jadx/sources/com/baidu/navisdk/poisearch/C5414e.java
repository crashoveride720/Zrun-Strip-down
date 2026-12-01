package com.baidu.navisdk.poisearch;

import android.text.TextUtils;
import com.artillery.wechat.model.ResultKt;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.poisearch.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5414e {

    /* JADX INFO: renamed from: a */
    private static final HashMap<String, ArrayList<String>> f26400a;

    /* JADX INFO: renamed from: b */
    private static final HashMap<String, String> f26401b;

    /* JADX INFO: renamed from: c */
    private static final HashMap<String, String> f26402c;

    /* JADX INFO: renamed from: d */
    private static final HashMap<String, String> f26403d;

    /* JADX INFO: renamed from: e */
    private static int f26404e;

    /* JADX INFO: renamed from: f */
    private static int f26405f;

    /* JADX INFO: renamed from: g */
    private static int f26406g;

    static {
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        f26400a = map;
        HashMap<String, String> map2 = new HashMap<>();
        f26401b = map2;
        HashMap<String, String> map3 = new HashMap<>();
        f26402c = map3;
        HashMap<String, String> map4 = new HashMap<>();
        f26403d = map4;
        f26404e = 1;
        f26405f = 1;
        f26406g = 1;
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("特斯拉");
        arrayList.add("国家电网");
        arrayList.add("特来电");
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add("中国石油");
        arrayList2.add("中国石化");
        ArrayList<String> arrayList3 = new ArrayList<>();
        arrayList3.add("工商银行");
        arrayList3.add("建设银行");
        arrayList3.add("农业银行");
        arrayList3.add("中国银行");
        map.put(IBNRouteResultManager.NearbySearchKeyword.Charging_Station, arrayList);
        map.put(IBNRouteResultManager.NearbySearchKeyword.Gas_Station, arrayList2);
        map.put(IBNRouteResultManager.NearbySearchKeyword.Bank, arrayList3);
        map2.put("特斯拉", "特斯拉");
        map2.put("国家电网", "国家电网");
        map2.put("特来电", "特来电");
        map2.put("中石油", "中国石油");
        map2.put("中石化", "中国石化");
        map2.put("工商银行", "工商银行");
        map2.put("建设银行", "建设银行");
        map2.put("农业银行", "农业银行");
        map2.put("中国银行", "中国银行");
        map4.put("1317", "1802");
        map4.put("2213", "1803");
        map4.put("1100", "1804");
        map4.put("1511", "1805");
        map4.put("2302", "1806");
        map4.put("2209", "1807");
        map4.put("10", "1817");
        map4.put(String.valueOf(470), "572");
        map4.put(String.valueOf(460), "571");
        map4.put(String.valueOf(480), "560");
        map4.put(String.valueOf(492), "563");
        map4.put(String.valueOf(534), "562");
        map4.put(String.valueOf(649), "559");
        map3.put("1511", "1808");
        map3.put("1100", "1809");
        map3.put("2302", "1810");
        map3.put("1317", "1811");
        map3.put("2213", "1812");
        map3.put("2209", "1813");
        map3.put("10", "1718");
        map3.put("12", "1766");
        map3.put("16", "1767");
        map3.put("17", "1769");
        map3.put("1403", "1770");
        map3.put("default", "1780");
    }

    /* JADX INFO: renamed from: a */
    public static void m26032a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("alongroute_search");
        if (jSONObjectOptJSONObject != null) {
            f26404e = jSONObjectOptJSONObject.optInt("gas_station", 1);
            f26405f = jSONObjectOptJSONObject.optInt("charge_station", 1);
            f26406g = jSONObjectOptJSONObject.optInt(C11869f.f67430ap, 1);
            LogUtil.m37974e("PoiSearchModel", "cloud_control: gas_station = " + f26404e + ", charge_station = " + f26405f + ", atm = " + f26406g);
        }
        if (C4665a.m20958c().m20959a() == null) {
            return;
        }
        if (f26404e == 0) {
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38143b(IBNRouteResultManager.NearbySearchKeyword.Gas_Station, "");
        }
        if (f26405f == 0) {
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38143b(IBNRouteResultManager.NearbySearchKeyword.Charging_Station, "");
        }
        if (f26406g == 0) {
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38143b(IBNRouteResultManager.NearbySearchKeyword.Bank, "");
        }
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList<String> m26033b(String str) {
        HashMap<String, ArrayList<String>> map = f26400a;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m26035c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.equals(IBNRouteResultManager.NearbySearchKeyword.Gas_Station)) {
            return "1";
        }
        if (str.equals(IBNRouteResultManager.NearbySearchKeyword.Park)) {
            return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        }
        if (str.equals(IBNRouteResultManager.NearbySearchKeyword.Toilet)) {
            return "3";
        }
        if (str.equals(IBNRouteResultManager.NearbySearchKeyword.Restaurant) || str.equals("餐饮美食")) {
            return "4";
        }
        if (str.equals(IBNRouteResultManager.NearbySearchKeyword.Bank)) {
            return "6";
        }
        if (str.equals(IBNRouteResultManager.NearbySearchKeyword.Hotel) || str.equals("酒店住宿")) {
            return "5";
        }
        if (str.equals(IBNRouteResultManager.NearbySearchKeyword.Charging_Station)) {
            return "7";
        }
        if (str.equals(IBNRouteResultManager.NearbySearchKeyword.Spots) || str.equals("旅游景点")) {
            return ResultKt.QUERY_DEVICE_TYPE;
        }
        return str.equals("其它") ? "0" : "";
    }

    /* JADX INFO: renamed from: d */
    public static int m26036d(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (str.equalsIgnoreCase("中国石化")) {
            return 460;
        }
        if (str.equalsIgnoreCase("中国石油")) {
            return 470;
        }
        if (str.equalsIgnoreCase("建设银行")) {
            return 480;
        }
        if (str.equalsIgnoreCase("中国银行")) {
            return 492;
        }
        if (str.equalsIgnoreCase("农业银行")) {
            return 534;
        }
        return str.equalsIgnoreCase("工商银行") ? 649 : 0;
    }

    /* JADX INFO: renamed from: e */
    public static int m26037e(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (str.equalsIgnoreCase(IBNRouteResultManager.NearbySearchKeyword.Spots)) {
            return 4;
        }
        if (str.equalsIgnoreCase(IBNRouteResultManager.NearbySearchKeyword.Hotel)) {
            return 5;
        }
        if (str.equalsIgnoreCase(IBNRouteResultManager.NearbySearchKeyword.Gas_Station)) {
            return 0;
        }
        if (str.equalsIgnoreCase(IBNRouteResultManager.NearbySearchKeyword.Restaurant)) {
            return 6;
        }
        if (str.equalsIgnoreCase(IBNRouteResultManager.NearbySearchKeyword.Bank)) {
            return 7;
        }
        if (str.equalsIgnoreCase(IBNRouteResultManager.NearbySearchKeyword.Charging_Station)) {
            return 8;
        }
        if (str.equalsIgnoreCase(IBNRouteResultManager.NearbySearchKeyword.Toilet)) {
            return 1;
        }
        if (str.equalsIgnoreCase(IBNRouteResultManager.NearbySearchKeyword.Service)) {
            return 3;
        }
        return str.equalsIgnoreCase(IBNRouteResultManager.NearbySearchKeyword.Park) ? 2 : -1;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m26038f(String str) {
        return f26400a.containsKey(str);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m26039g(String str) {
        if (str.equals(IBNRouteResultManager.NearbySearchKeyword.Bank) && f26406g == 1) {
            return true;
        }
        if (str.equals(IBNRouteResultManager.NearbySearchKeyword.Charging_Station) && f26405f == 1) {
            return true;
        }
        return str.equals(IBNRouteResultManager.NearbySearchKeyword.Gas_Station) && f26404e == 1;
    }

    /* JADX INFO: renamed from: h */
    public static String m26040h(String str) {
        HashMap<String, String> map = f26401b;
        return map.containsKey(str) ? map.get(str) : str;
    }

    /* JADX INFO: renamed from: b */
    public static HashMap<String, String> m26034b() {
        return f26403d;
    }

    /* JADX INFO: renamed from: a */
    public static String m26030a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.equals("中国石油")) {
            return "10";
        }
        if (str.equals("中国石化")) {
            return "11";
        }
        if (str.equals("特斯拉")) {
            return "20";
        }
        if (str.equals("国家电网")) {
            return "21";
        }
        if (str.equals("特来电")) {
            return "22";
        }
        if (str.equals("工商银行")) {
            return "30";
        }
        if (str.equals("建设银行")) {
            return "31";
        }
        if (str.equals("农业银行")) {
            return "32";
        }
        return str.equals("中国银行") ? "33" : "";
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> m26031a() {
        return f26402c;
    }
}
