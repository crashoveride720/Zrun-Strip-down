package com.baidu.navisdk.module.routeresultbase.view.template.selector;

import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.template.selector.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5334a {

    /* JADX INFO: renamed from: a */
    private static List<String> f26110a;

    /* JADX INFO: renamed from: b */
    private static List<String> f26111b;

    /* JADX INFO: renamed from: a */
    public static void m25455a() {
        List<String> list = f26110a;
        if (list != null) {
            list.clear();
            f26110a = null;
        }
        List<String> list2 = f26111b;
        if (list2 != null) {
            list2.clear();
            f26111b = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static List<String> m25457b() {
        return f26110a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m25456a(String str) {
        List<String> list = f26110a;
        if (list == null) {
            return false;
        }
        return list.contains(str);
    }
}
