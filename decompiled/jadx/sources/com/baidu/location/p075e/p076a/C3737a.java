package com.baidu.location.p075e.p076a;

import android.os.Handler;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.location.e.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3737a {

    /* JADX INFO: renamed from: a */
    private final Map<Integer, Object> f17685a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    private Handler f17686b;

    /* JADX INFO: renamed from: com.baidu.location.e.a.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static C3737a f17687a = new C3737a();
    }

    /* JADX INFO: renamed from: a */
    public static C3737a m16427a() {
        return a.f17687a;
    }

    /* JADX INFO: renamed from: b */
    public void m16428b() {
        this.f17686b = new Handler();
    }
}
