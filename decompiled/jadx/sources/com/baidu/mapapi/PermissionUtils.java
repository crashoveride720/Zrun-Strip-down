package com.baidu.mapapi;

import com.baidu.mapsdkplatform.comapi.util.C4116c;

/* JADX INFO: loaded from: classes2.dex */
public class PermissionUtils {

    /* JADX INFO: renamed from: com.baidu.mapapi.PermissionUtils$b */
    public static class C3751b {

        /* JADX INFO: renamed from: a */
        private static final PermissionUtils f17926a = new PermissionUtils();
    }

    public static PermissionUtils getInstance() {
        return C3751b.f17926a;
    }

    public boolean isBWNaviInfoAuthorized() {
        return C4116c.m17852a().m17858b();
    }

    public boolean isBWNaviMultiMapAuthorized() {
        return C4116c.m17852a().m17860c();
    }

    public boolean isBWNaviTrafficLightAuthorized() {
        return C4116c.m17852a().m17862d();
    }

    public boolean isEnglishMapAuthorized() {
        return C4116c.m17852a().m17863e();
    }

    public boolean isEnglishWalkBikeNaviAuthorized() {
        return C4116c.m17852a().m17864f();
    }

    public boolean isIndoorNaviAuthorized() {
        return C4116c.m17852a().m17865g();
    }

    public boolean isIntegralRoutePlanAuthorized() {
        return C4116c.m17852a().m17866h();
    }

    public boolean isWalkARNaviAuthorized() {
        return C4116c.m17852a().m17867i();
    }

    private PermissionUtils() {
    }
}
