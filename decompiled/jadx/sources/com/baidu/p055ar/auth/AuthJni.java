package com.baidu.p055ar.auth;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.C3135fn;
import com.baidu.p055ar.C3280kv;
import com.baidu.p055ar.libloader.ILibLoader;
import com.baidu.p055ar.statistic.StatisticApi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AuthJni {

    /* JADX INFO: renamed from: kZ */
    private static volatile AuthJni f14123kZ;
    private final List<Runnable> mReadyTasks = new ArrayList();

    /* JADX INFO: renamed from: la */
    private boolean f14124la = false;

    private AuthJni() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cj */
    public void m13031cj() {
        Iterator<Runnable> it = this.mReadyTasks.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.mReadyTasks.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static void m13033d(String str, String str2) {
        String name = Thread.currentThread().getName();
        HashMap map = new HashMap();
        map.put("event_param", name + JNISearchConst.LAYER_ID_DIVIDER + str + JNISearchConst.LAYER_ID_DIVIDER + str2);
        map.put("feature_code", str);
        StatisticApi.onEvent("event_authjni_error", map);
    }

    public static void init() {
        f14123kZ = new AuthJni();
        C3135fn.require("dumixar");
        C3135fn.setLibReadyListener("dumixar", new ILibLoader.InterfaceC3297c() { // from class: com.baidu.ar.auth.AuthJni.1
            @Override // com.baidu.p055ar.libloader.ILibLoader.InterfaceC3297c
            public void onError() {
            }

            @Override // com.baidu.p055ar.libloader.ILibLoader.InterfaceC3297c
            public void onReady() {
                C3280kv.runOnUiThread(new Runnable() { // from class: com.baidu.ar.auth.AuthJni.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AuthJni.f14123kZ != null) {
                            try {
                                AuthJni.f14123kZ.nativeInit();
                                AuthJni.f14123kZ.f14124la = true;
                                AuthJni.f14123kZ.m13031cj();
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                                AuthJni.m13033d(AuthJni.f14123kZ.getVersionStr(), th2.getMessage());
                            }
                        }
                    }
                });
            }
        });
    }

    public static void release() {
        if (f14123kZ != null) {
            f14123kZ.mReadyTasks.clear();
            C3280kv.runOnUiThread(new Runnable() { // from class: com.baidu.ar.auth.AuthJni.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AuthJni.f14123kZ.nativeDestroy();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    AuthJni unused = AuthJni.f14123kZ = null;
                }
            });
        }
    }

    public static void setGrantedFeatures(final int[] iArr) {
        if (f14123kZ == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.baidu.ar.auth.AuthJni.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (AuthJni.f14123kZ != null) {
                        AuthJni.f14123kZ.nativeSetGrantedFeatures(iArr);
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                try {
                    if (AuthJni.f14123kZ != null) {
                        AuthJni.f14123kZ.nativePutGrantedFeatures(iArr);
                    }
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            }
        };
        if (f14123kZ.f14124la) {
            C3280kv.runOnUiThread(runnable);
        } else {
            f14123kZ.mReadyTasks.add(runnable);
        }
    }

    public String getVersionStr() {
        try {
            return "ver-" + nativeGetVersion();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "EXCEPTION-UNKNOWN";
        }
    }

    public native void nativeDestroy();

    public native int nativeGetVersion();

    public native void nativeInit();

    public native void nativePutGrantedFeatures(int[] iArr);

    public native void nativeSetGrantedFeatures(int[] iArr);

    public void sendAuthFailMessageFromNative(int i10) {
        ARAuth.m13027n(i10);
    }
}
