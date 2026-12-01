package com.baidu.mapapi;

import com.baidu.mapsdkplatform.comjni.tools.C4120a;

/* JADX INFO: loaded from: classes2.dex */
public class OpenLogUtil {

    /* JADX INFO: renamed from: a */
    private static ModuleName f17922a = null;

    /* JADX INFO: renamed from: b */
    private static boolean f17923b = true;

    /* JADX INFO: renamed from: c */
    private static boolean f17924c = false;

    /* JADX INFO: renamed from: d */
    private static String f17925d;

    public static String getMapLogFilePath() {
        return f17925d;
    }

    public static boolean isMapLogEnable() {
        return f17924c;
    }

    public static boolean isNativeLogAnalysisEnable() {
        return f17923b;
    }

    public static void setMapLogEnable(boolean z10) {
        f17924c = z10;
    }

    public static void setMapLogFilePath(String str) {
        f17925d = str;
    }

    public static void setModuleLogEnable(ModuleName moduleName, boolean z10) {
        f17922a = moduleName;
        C4120a.m17913a(z10, moduleName.ordinal());
    }

    public static void setNativeLogAnalysisEnable(boolean z10) {
        f17923b = z10;
    }
}
