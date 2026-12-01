package com.baidu.navisdk.model.modelfactory;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.model.modelfactory.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4924c {

    /* JADX INFO: renamed from: a */
    private static Map<String, AbstractC4922a> f23617a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static volatile C4924c f23618b = null;

    public C4924c() {
        f23617a.clear();
    }

    /* JADX INFO: renamed from: c */
    private void m22464c(String str) {
        f23617a.put(str, m22465d(str));
    }

    /* JADX INFO: renamed from: d */
    private AbstractC4922a m22465d(String str) {
        if ("OfflineDataModel".equals(str)) {
            return new C4925d();
        }
        if ("PoiSearchModel".equals(str)) {
            return new C4926e();
        }
        if ("RoutePlanModel".equals(str)) {
            return new C4927f();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC4922a m22466a(String str) {
        if (f23617a == null) {
            f23617a = new HashMap();
        }
        AbstractC4922a abstractC4922a = f23617a.get(str);
        if (abstractC4922a != null) {
            return abstractC4922a;
        }
        m22464c(str);
        return f23617a.get(str);
    }

    /* JADX INFO: renamed from: b */
    public void m22467b(String str) {
        Map<String, AbstractC4922a> map = f23617a;
        if (map == null || map.get(str) == null) {
            return;
        }
        f23617a.remove(str);
    }

    /* JADX INFO: renamed from: a */
    public static C4924c m22463a() {
        if (f23618b == null) {
            synchronized (C4924c.class) {
                try {
                    if (f23618b == null) {
                        f23618b = new C4924c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f23618b;
    }
}
