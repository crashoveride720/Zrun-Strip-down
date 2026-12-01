package com.iflytek.sparkchain.core;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class Auth {

    /* JADX INFO: renamed from: h */
    private static String f64117h;

    /* JADX INFO: renamed from: a */
    private final String f64118a;

    /* JADX INFO: renamed from: b */
    private int f64119b;

    /* JADX INFO: renamed from: c */
    private int f64120c;

    /* JADX INFO: renamed from: d */
    private Context f64121d;

    /* JADX INFO: renamed from: e */
    private CoreListener f64122e;

    /* JADX INFO: renamed from: f */
    private AuthListener f64123f;

    /* JADX INFO: renamed from: g */
    public boolean f64124g;

    /* JADX INFO: renamed from: com.iflytek.sparkchain.core.Auth$b */
    public static class C10765b {

        /* JADX INFO: renamed from: a */
        private static Auth f64125a = new Auth();
    }

    static {
        try {
            System.loadLibrary("SparkChain");
        } catch (Exception e10) {
            Log.e("AEE", "loadLibrary:" + e10.toString());
        }
        f64117h = "1.0.0";
    }

    private Auth() {
        this.f64118a = getClass().getSimpleName();
        this.f64119b = -1;
        this.f64120c = -1;
        this.f64122e = null;
        this.f64123f = null;
        this.f64124g = false;
    }

    /* JADX INFO: renamed from: c */
    public static Auth m61735c() {
        return C10765b.f64125a;
    }

    /* JADX INFO: renamed from: a */
    public void m61739a(Context context, BaseLibrary.Params params) {
        this.f64120c = -1;
        int iInitAndCheck = initAndCheck(context, params.getAppId(), params.getApiKey(), params.getApiSecret(), params.getAuthType(), params.getLicenseFile(), params.getWorkDir(), params.isLogOpen(), params.isiLogOpen(), params.getiLogMaxCount(), params.getiLogMaxSize(), params.isRecordOpen(), params.getCustomDeviceId(), params.getAuthInterval(), params.getResDir(), params.getBatchID(), params.getCfgFile(), params.getAbility(), params.getApiType());
        Log.i(this.f64118a, "auth init ret:" + iInitAndCheck);
        m61737a(ErrType.AUTH.getValue(), iInitAndCheck);
        this.f64124g = true;
    }

    /* JADX INFO: renamed from: b */
    public void m61743b(Context context, BaseLibrary.Params params) {
        Log.i(this.f64118a, "require oaid");
        m61739a(context, params);
    }

    public native String getDeviceId(Context context);

    public native int getOaIdWeightValue();

    public native int getState();

    public native int initAndCheck(Context context, String str, String str2, String str3, int i10, String str4, String str5, boolean z10, boolean z11, int i11, long j10, boolean z12, String str6, int i12, String str7, String str8, String str9, String str10, int i13);

    public native int release();

    public native void reset(Context context);

    /* JADX INFO: renamed from: b */
    public String m61742b() {
        return getDeviceId(this.f64121d);
    }

    /* JADX INFO: renamed from: a */
    public void m61737a(int i10, int i11) {
        this.f64119b = i10;
        this.f64120c = i11;
        AuthListener authListener = this.f64123f;
        if (authListener == null && (authListener = this.f64122e) == null) {
            return;
        }
        authListener.onAuthStateChange(ErrType.valueOf(i10), i11);
    }

    /* JADX INFO: renamed from: a */
    public void m61738a(Context context) {
        this.f64121d = context;
        if (context == null) {
            this.f64119b = -1;
            this.f64120c = -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public Context m61736a() {
        return this.f64121d;
    }

    /* JADX INFO: renamed from: a */
    public void m61740a(AuthListener authListener) {
        this.f64123f = authListener;
    }

    /* JADX INFO: renamed from: a */
    public void m61741a(CoreListener coreListener) {
        this.f64122e = coreListener;
    }
}
