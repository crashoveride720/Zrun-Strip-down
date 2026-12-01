package com.jieli.component;

/* JADX INFO: loaded from: classes4.dex */
public class Logcat {
    public static final int DEBUG = 1;
    public static final int ERROR = 4;
    public static final int INFO = 2;
    public static final int VERBOSE = 0;
    public static final int WARRING = 3;
    private static boolean isLog = false;
    private static int level = 4;
    private static AbsLogcat mAbsLogcat = new DefaultLogcat();

    public interface AbsLogcat {
        /* JADX INFO: renamed from: d */
        void mo61895d(String str, String str2);

        /* JADX INFO: renamed from: e */
        void mo61896e(String str, String str2);

        /* JADX INFO: renamed from: i */
        void mo61897i(String str, String str2);

        /* JADX INFO: renamed from: v */
        void mo61898v(String str, String str2);

        /* JADX INFO: renamed from: w */
        void mo61899w(String str, String str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m61900d(String str, String str2) {
        if (!isLog || level < 1) {
            return;
        }
        mAbsLogcat.mo61895d(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m61901e(String str, String str2) {
        if (!isLog || level < 4) {
            return;
        }
        mAbsLogcat.mo61896e(str, str2);
    }

    /* JADX INFO: renamed from: i */
    public static void m61902i(String str, String str2) {
        if (!isLog || level < 2) {
            return;
        }
        mAbsLogcat.mo61897i(str, str2);
    }

    public static void setIsLog(boolean z10) {
        isLog = z10;
    }

    public static void setLevel(int i10) {
        level = i10;
    }

    public static void setLogcatImpl(AbsLogcat absLogcat) {
        mAbsLogcat = absLogcat;
    }

    /* JADX INFO: renamed from: v */
    public static void m61903v(String str, String str2) {
        if (!isLog || level < 0) {
            return;
        }
        mAbsLogcat.mo61898v(str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m61904w(String str, String str2) {
        if (!isLog || level < 3) {
            return;
        }
        mAbsLogcat.mo61899w(str, str2);
    }
}
