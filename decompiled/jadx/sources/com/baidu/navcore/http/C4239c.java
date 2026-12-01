package com.baidu.navcore.http;

import com.baidu.navcore.C4235a;
import com.baidu.navcore.http.client.C4241b;
import com.baidu.navcore.http.client.C4242c;
import com.baidu.navcore.http.handler.AbstractC4246a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.center.C7334h;
import com.baidu.platform.comjni.engine.NAEngine;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.io.FileNotFoundException;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navcore.http.c */
/* JADX INFO: loaded from: classes2.dex */
class C4239c {

    /* JADX INFO: renamed from: a */
    private final byte[] f20946a = new byte[0];

    /* JADX INFO: renamed from: b */
    private C4242c f20947b;

    /* JADX INFO: renamed from: c */
    private C4241b f20948c;

    /* JADX INFO: renamed from: com.baidu.navcore.http.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private static final C4239c f20949a = new C4239c();
    }

    /* JADX INFO: renamed from: a */
    private void m18702a(String str) {
        String ip2;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NavHttpManager", "getCS() u=" + str + ", s=" + C4235a.m18680d().m18681a());
        }
        if (C4235a.m18680d().m18681a() == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("NavHttpManager", "getCS() return null");
                return;
            }
            return;
        }
        CookieManager cookieManager = new CookieManager();
        CookieHandler.setDefault(cookieManager);
        CookieStore cookieStore = cookieManager.getCookieStore();
        HttpCookie httpCookie = new HttpCookie("BDUSS", C4235a.m18680d().m18681a());
        httpCookie.setDomain(".baidu.com");
        httpCookie.setPath(WatchConstant.FAT_FS_ROOT);
        httpCookie.setVersion(0);
        cookieStore.add(null, httpCookie);
        if (str == null || str.length() <= 0 || (ip2 = NAEngine.getIP(URI.create(str).getHost())) == null || ip2.length() <= 0) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NavHttpManager", "getCS() i=".concat(ip2));
        }
        HttpCookie httpCookie2 = new HttpCookie("BDUSS", C4235a.m18680d().m18681a());
        httpCookie2.setDomain(ip2);
        httpCookie2.setPath(WatchConstant.FAT_FS_ROOT);
        httpCookie2.setVersion(0);
        cookieStore.add(null, httpCookie2);
    }

    /* JADX INFO: renamed from: b */
    private void m18703b() {
        synchronized (this.f20946a) {
            try {
                if (C7334h.m38580b()) {
                    if (this.f20948c == null) {
                        this.f20948c = new C4241b();
                    }
                } else if (this.f20947b == null) {
                    this.f20947b = new C4242c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18705a(boolean z10, String str, HashMap<String, String> map, boolean z11, AbstractC4246a abstractC4246a) {
        if (z10) {
            C7334h.m38578a();
        }
        m18703b();
        m18702a(str);
        if (!C7334h.m38580b()) {
            this.f20947b.m18715a(str, new C4243d(map, z11), abstractC4246a);
        } else {
            this.f20948c.m18711a(str, new C4243d(map, z11), abstractC4246a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18706a(boolean z10, String str, HashMap<String, String> map, boolean z11, HashMap<String, File> map2, AbstractC4246a abstractC4246a) {
        C4243d c4243d = new C4243d(map, z11);
        if (map2 != null && !map2.isEmpty()) {
            for (Map.Entry<String, File> entry : map2.entrySet()) {
                try {
                    c4243d.m18720a(entry.getKey(), entry.getValue());
                } catch (FileNotFoundException e10) {
                    e10.printStackTrace();
                }
            }
        }
        m18704a(z10, str, c4243d, abstractC4246a);
    }

    /* JADX INFO: renamed from: a */
    public void m18704a(boolean z10, String str, C4243d c4243d, AbstractC4246a abstractC4246a) {
        if (z10) {
            C7334h.m38578a();
        }
        m18703b();
        m18702a(str);
        if (!C7334h.m38580b()) {
            this.f20947b.m18717b(str, c4243d, abstractC4246a);
        } else {
            this.f20948c.m18713b(str, c4243d, abstractC4246a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4239c m18701a() {
        return a.f20949a;
    }
}
