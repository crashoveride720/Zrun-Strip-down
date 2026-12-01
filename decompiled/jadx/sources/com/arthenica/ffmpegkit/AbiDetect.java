package com.arthenica.ffmpegkit;

import p009a8.C0157k;

/* JADX INFO: loaded from: classes.dex */
public class AbiDetect {

    /* JADX INFO: renamed from: a */
    public static boolean f12134a = false;

    static {
        C0157k.m772g();
    }

    /* JADX INFO: renamed from: a */
    public static String m10929a() {
        return f12134a ? "arm-v7a-neon" : getNativeAbi();
    }

    /* JADX INFO: renamed from: b */
    public static void m10930b() {
        f12134a = true;
    }

    public static native String getNativeAbi();

    public static native String getNativeBuildConf();

    public static native String getNativeCpuAbi();

    public static native boolean isNativeLTSBuild();
}
