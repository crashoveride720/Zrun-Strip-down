package com.baidu.platform.comapi.util;

import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.comjni.base.sdkauth.EnumC7881a;
import com.baidu.platform.comjni.base.sdkauth.NASDKAuth;

/* JADX INFO: renamed from: com.baidu.platform.comapi.util.h */
/* JADX INFO: loaded from: classes3.dex */
public class C7695h {

    /* JADX INFO: renamed from: a */
    private static volatile C7695h f37272a;

    /* JADX INFO: renamed from: b */
    private NASDKAuth f37273b = new NASDKAuth();

    private C7695h() {
    }

    /* JADX INFO: renamed from: b */
    public static C7695h m40993b() {
        if (f37272a == null) {
            synchronized (C7695h.class) {
                try {
                    if (f37272a == null) {
                        f37272a = new C7695h();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f37272a;
    }

    /* JADX INFO: renamed from: c */
    private void m40994c() {
        this.f37273b.dispose();
    }

    /* JADX INFO: renamed from: a */
    public boolean m40995a(String str, int i10) {
        if (str == null) {
            return false;
        }
        EnumC7881a enumC7881a = EnumC7881a.ParkingSpace;
        if ((enumC7881a.m42469a() & i10) != 0) {
            this.f37273b.m42468a(str, enumC7881a.m42469a());
        }
        EnumC7881a enumC7881a2 = EnumC7881a.WaterMark;
        if ((i10 & enumC7881a2.m42469a()) == 0) {
            return true;
        }
        String str2 = "token=" + AppMD5.encodeUrlParamsValue(str);
        this.f37273b.m42468a("https://api.map.baidu.com/sdkproxy/lbs_androidsdk/api_watermark/sdk_get_auth?".concat(str2 + "&sign=" + AppMD5.getSignMD5String(str2)), enumC7881a2.m42469a());
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m40992a() {
        if (f37272a != null) {
            synchronized (C7695h.class) {
                try {
                    if (f37272a != null) {
                        f37272a.m40994c();
                        f37272a = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
