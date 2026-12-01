package com.baidu.p055ar;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.ar.nc */
/* JADX INFO: loaded from: classes.dex */
public class C3348nc {

    /* JADX INFO: renamed from: He */
    private static Map<String, String> f15787He = new HashMap();

    /* JADX INFO: renamed from: Hf */
    private static long f15788Hf;

    /* JADX INFO: renamed from: iF */
    public static void m14763iF() {
        f15788Hf = System.currentTimeMillis();
        f15787He.clear();
    }

    /* JADX INFO: renamed from: iG */
    public static void m14764iG() {
        f15787He.put("time1", String.valueOf(Math.abs(System.currentTimeMillis() - f15788Hf) / 1000.0d));
    }

    /* JADX INFO: renamed from: iH */
    public static void m14765iH() {
        f15787He.put("time2", String.valueOf(Math.abs(System.currentTimeMillis() - f15788Hf) / 1000.0d));
    }

    /* JADX INFO: renamed from: iI */
    public static void m14766iI() {
        f15787He.put("time3", String.valueOf(Math.abs(System.currentTimeMillis() - f15788Hf) / 1000.0d));
    }

    /* JADX INFO: renamed from: iJ */
    public static void m14767iJ() {
        f15787He.put("time4", String.valueOf(Math.abs(System.currentTimeMillis() - f15788Hf) / 1000.0d));
    }

    /* JADX INFO: renamed from: iK */
    public static void m14768iK() {
        f15787He.put("time5", String.valueOf(Math.abs(System.currentTimeMillis() - f15788Hf) / 1000.0d));
    }

    /* JADX INFO: renamed from: iL */
    public static Map<String, String> m14769iL() {
        return f15787He;
    }
}
