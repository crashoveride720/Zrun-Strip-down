package com.baidu.platform.comapi.util;

import com.baidu.p233vi.VIContext;
import com.baidu.platform.comapi.util.p181a.C7687a;
import com.baidu.platform.comapi.util.p181a.C7688b;

/* JADX INFO: loaded from: classes3.dex */
public class SysOSUtil {

    /* JADX INFO: renamed from: a */
    private static SysOSUtil f37239a = new SysOSUtil();

    /* JADX INFO: renamed from: b */
    private C7688b f37240b = null;

    /* JADX INFO: renamed from: c */
    private C7687a f37241c = null;

    /* JADX INFO: renamed from: d */
    private boolean f37242d = false;

    /* JADX INFO: renamed from: e */
    private String f37243e = "";

    /* JADX INFO: renamed from: f */
    private String f37244f = "";

    /* JADX INFO: renamed from: g */
    private String f37245g = "";

    private SysOSUtil() {
    }

    public static SysOSUtil getInstance() {
        return f37239a;
    }

    public String getCompatibleSdcardPath() {
        C7688b c7688b = this.f37240b;
        return c7688b != null ? c7688b.m40973a() : "";
    }

    public float getDensity() {
        C7687a c7687a = this.f37241c;
        if (c7687a != null) {
            return c7687a.m40968a();
        }
        return 1.0f;
    }

    public int getDensityDPI() {
        C7687a c7687a = this.f37241c;
        if (c7687a != null) {
            return c7687a.m40970b();
        }
        return 1;
    }

    public String getExternalFilesDir() {
        C7688b c7688b = this.f37240b;
        return c7688b != null ? c7688b.m40975b() : "";
    }

    public String getGLRenderer() {
        return this.f37245g;
    }

    public String getGLVersion() {
        return this.f37244f;
    }

    public String getNetType() {
        return this.f37243e;
    }

    public String getOutputCache() {
        C7688b c7688b = this.f37240b;
        return c7688b != null ? c7688b.m40976c() : "";
    }

    public String getOutputDirPath() {
        C7688b c7688b = this.f37240b;
        return c7688b != null ? c7688b.m40977d() : "";
    }

    public int getScreenHeight() {
        C7687a c7687a = this.f37241c;
        if (c7687a != null) {
            return c7687a.m40971c();
        }
        return 0;
    }

    public int getScreenWidth() {
        C7687a c7687a = this.f37241c;
        if (c7687a != null) {
            return c7687a.m40972d();
        }
        return 0;
    }

    public String getSdcardPath() {
        C7688b c7688b = this.f37240b;
        return c7688b != null ? c7688b.m40978e() : "";
    }

    public void init(C7688b c7688b, C7687a c7687a) {
        if (this.f37242d) {
            return;
        }
        this.f37240b = c7688b;
        this.f37241c = c7687a;
        if (c7688b == null) {
            this.f37240b = new C7688b();
        }
        if (this.f37241c == null) {
            this.f37241c = new C7687a();
        }
        this.f37240b.m40974a(VIContext.getContext());
        this.f37241c.m40969a(VIContext.getContext());
        try {
            NetworkUtil.registerNetwork(VIContext.getContext());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f37242d = true;
    }

    public void setGLInfo(String str, String str2) {
        if (this.f37245g.equals(str2) && this.f37244f.equals(str)) {
            return;
        }
        this.f37244f = str;
        this.f37245g = str2;
    }

    public void updateNetType(String str) {
        this.f37243e = str;
    }
}
