package com.baidu.navisdk.util.http;

import android.text.TextUtils;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.umeng.analytics.pro.C11807bt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.util.http.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7325a {
    /* JADX INFO: renamed from: a */
    public static void m38526a(List<InterfaceC7339m> list) {
        if (list == null) {
            return;
        }
        if (!m38527a(list, "cuid")) {
            String strM38054e = C7261e0.m38054e();
            if (!TextUtils.isEmpty(strM38054e)) {
                list.add(new C7336j("cuid", strM38054e));
            }
        }
        if (!m38527a(list, "osv") && !TextUtils.isEmpty(C7261e0.f34692b)) {
            list.add(new C7336j("osv", C7261e0.f34692b));
        }
        if (!m38527a(list, "sv")) {
            String strM38065k = C7261e0.m38065k();
            if (!TextUtils.isEmpty(strM38065k)) {
                list.add(new C7336j("sv", strM38065k));
            }
        }
        if (m38527a(list, C11807bt.f67054al)) {
            return;
        }
        String strM20974L = C4666b.m20974L();
        if (TextUtils.isEmpty(strM20974L)) {
            return;
        }
        list.add(new C7336j(C11807bt.f67054al, strM20974L));
    }

    /* JADX INFO: renamed from: a */
    public static void m38525a(HashMap<String, String> map) {
        if (map == null) {
            return;
        }
        if (!map.containsKey("cuid")) {
            String strM38054e = C7261e0.m38054e();
            if (!TextUtils.isEmpty(strM38054e)) {
                map.put("cuid", strM38054e);
            }
        }
        if (!map.containsKey("osv") && !TextUtils.isEmpty(C7261e0.f34692b)) {
            map.put("osv", C7261e0.f34692b);
        }
        if (!map.containsKey("sv")) {
            String strM38065k = C7261e0.m38065k();
            if (!TextUtils.isEmpty(strM38065k)) {
                map.put("sv", strM38065k);
            }
        }
        if (map.containsKey(C11807bt.f67054al)) {
            return;
        }
        String strM20974L = C4666b.m20974L();
        if (TextUtils.isEmpty(strM20974L)) {
            return;
        }
        map.put(C11807bt.f67054al, strM20974L);
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> m38524a() {
        HashMap<String, String> map = new HashMap<>();
        map.put("cuid", C7261e0.m38054e());
        map.put(C11807bt.f67116x, "0");
        map.put("sv", C7261e0.m38065k());
        map.put("osv", C7261e0.f34692b);
        return map;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m38527a(List<InterfaceC7339m> list, String str) {
        if (list == null || list.isEmpty() || TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<InterfaceC7339m> it = list.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().mo38582a())) {
                return true;
            }
        }
        return false;
    }
}
