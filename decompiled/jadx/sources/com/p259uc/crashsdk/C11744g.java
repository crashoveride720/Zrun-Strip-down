package com.p259uc.crashsdk;

import android.os.Build;
import android.os.Bundle;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p057b.p058a.C3531m;
import com.p259uc.crashsdk.export.CustomInfo;
import com.p259uc.crashsdk.export.VersionInfo;
import com.p259uc.crashsdk.p260a.C11730a;
import com.p259uc.crashsdk.p260a.C11733d;
import com.p259uc.crashsdk.p260a.C11736g;
import com.p259uc.crashsdk.p260a.C11737h;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.io.File;
import java.lang.reflect.Field;
import java.util.zip.ZipFile;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.uc.crashsdk.g */
/* JADX INFO: loaded from: classes3.dex */
public class C11744g {

    /* JADX INFO: renamed from: a */
    public static RuntimeException f66684a = null;

    /* JADX INFO: renamed from: b */
    public static RuntimeException f66685b = null;

    /* JADX INFO: renamed from: c */
    static final /* synthetic */ boolean f66686c = true;

    /* JADX INFO: renamed from: d */
    private static CustomInfo f66687d;

    /* JADX INFO: renamed from: e */
    private static VersionInfo f66688e;

    /* JADX INFO: renamed from: g */
    private static String f66690g;

    /* JADX INFO: renamed from: h */
    private static String f66691h;

    /* JADX INFO: renamed from: i */
    private static String f66692i;

    /* JADX INFO: renamed from: j */
    private static String f66693j;

    /* JADX INFO: renamed from: f */
    private static final Object f66689f = new Object();

    /* JADX INFO: renamed from: k */
    private static final Object f66694k = new Object();

    /* JADX INFO: renamed from: A */
    public static String m64354A() {
        return f66687d.mCrashRateUploadUrl;
    }

    /* JADX INFO: renamed from: B */
    public static int m64355B() {
        return f66687d.mLogMaxBytesLimit;
    }

    /* JADX INFO: renamed from: C */
    public static int m64356C() {
        return f66687d.mLogMaxUploadBytesLimit;
    }

    /* JADX INFO: renamed from: D */
    public static long m64357D() {
        return f66687d.mMaxUploadBytesPerDay;
    }

    /* JADX INFO: renamed from: E */
    public static int m64358E() {
        return f66687d.mMaxUploadBuiltinLogCountPerDay;
    }

    /* JADX INFO: renamed from: F */
    public static int m64359F() {
        return f66687d.mMaxUploadCustomLogCountPerDay;
    }

    /* JADX INFO: renamed from: G */
    public static int m64360G() {
        return f66687d.mMaxCustomLogCountPerTypePerDay;
    }

    /* JADX INFO: renamed from: H */
    public static int m64361H() {
        return f66687d.mInfoUpdateInterval;
    }

    /* JADX INFO: renamed from: I */
    public static int m64362I() {
        return f66687d.mInfoSaveFrequency;
    }

    /* JADX INFO: renamed from: J */
    public static int m64363J() {
        return f66687d.mReservedJavaFileHandleCount;
    }

    /* JADX INFO: renamed from: K */
    public static int m64364K() {
        return f66687d.mFdDumpMinLimit;
    }

    /* JADX INFO: renamed from: L */
    public static int m64365L() {
        return f66687d.mThreadsDumpMinLimit;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m64366M() {
        return f66687d.mAutoDetectLifeCycle;
    }

    /* JADX INFO: renamed from: N */
    public static boolean m64367N() {
        return f66687d.mMonitorBattery;
    }

    /* JADX INFO: renamed from: O */
    public static int m64368O() {
        return f66687d.mAnrTraceStrategy;
    }

    /* JADX INFO: renamed from: P */
    public static boolean m64369P() {
        CustomInfo customInfo = f66687d;
        return customInfo == null || customInfo.mDebug;
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m64370Q() {
        CustomInfo customInfo = f66687d;
        return customInfo == null || customInfo.mPrintStackInfos;
    }

    /* JADX INFO: renamed from: R */
    public static boolean m64371R() {
        return f66687d.mEnableStatReport;
    }

    /* JADX INFO: renamed from: S */
    public static boolean m64372S() {
        return f66687d.mIsInternational;
    }

    /* JADX INFO: renamed from: T */
    public static boolean m64373T() {
        return f66687d.mAddPvForNewDay;
    }

    /* JADX INFO: renamed from: U */
    public static String m64374U() {
        return C11736g.m64023a(f66688e.mVersion) ? C11729a.m63933a() : m64382a(f66688e.mVersion);
    }

    /* JADX INFO: renamed from: V */
    public static String m64375V() {
        return C11736g.m64023a(f66688e.mSubVersion) ? "release" : f66688e.mSubVersion;
    }

    /* JADX INFO: renamed from: W */
    public static String m64376W() {
        return C11736g.m64023a(f66688e.mBuildId) ? m64392ae() : m64382a(f66688e.mBuildId);
    }

    /* JADX INFO: renamed from: X */
    public static String m64377X() {
        if (f66691h == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C11736g.m64025b());
            char c10 = File.separatorChar;
            sb2.append(c10);
            sb2.append(f66687d.mTagFilesFolderName);
            sb2.append(c10);
            f66691h = sb2.toString();
        }
        return f66691h;
    }

    /* JADX INFO: renamed from: Y */
    public static String m64378Y() {
        if (f66692i == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C11736g.m64025b());
            char c10 = File.separatorChar;
            sb2.append(c10);
            sb2.append(f66687d.mCrashLogsFolderName);
            sb2.append(c10);
            f66692i = sb2.toString();
        }
        return f66692i;
    }

    /* JADX INFO: renamed from: Z */
    public static String m64379Z() {
        if (f66693j == null) {
            if (C11736g.m64023a(f66687d.mLogsBackupPathName)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C11736g.m64025b());
                char c10 = File.separatorChar;
                sb2.append(c10);
                sb2.append("msdb");
                sb2.append(c10);
                f66693j = sb2.toString() + c10 + f66687d.mCrashLogsFolderName + c10;
            } else {
                String strTrim = f66687d.mLogsBackupPathName.trim();
                String str = File.separator;
                if (!strTrim.endsWith(str)) {
                    strTrim = strTrim + str;
                }
                f66693j = strTrim;
            }
        }
        return f66693j;
    }

    /* JADX INFO: renamed from: a */
    public static CustomInfo m64380a(CustomInfo customInfo, Bundle bundle) {
        if (customInfo == null) {
            CustomInfo customInfo2 = f66687d;
            customInfo = customInfo2 == null ? new CustomInfo() : new CustomInfo(customInfo2);
        }
        Field[] fields = customInfo.getClass().getFields();
        for (String str : bundle.keySet()) {
            for (Field field : fields) {
                if (field.getName().equals(str)) {
                    Object obj = bundle.get(str);
                    try {
                        field.set(customInfo, obj);
                    } catch (Exception e10) {
                        C11736g.m64018a(e10);
                        StringBuilder sb2 = new StringBuilder("Field ");
                        sb2.append(str);
                        sb2.append(" must be a ");
                        sb2.append(field.getType().getName());
                        sb2.append(", but give a ");
                        sb2.append(obj != null ? obj.getClass().getName() : "(null)");
                        throw new IllegalArgumentException(sb2.toString());
                    }
                }
            }
        }
        return customInfo;
    }

    /* JADX INFO: renamed from: aa */
    public static boolean m64388aa() {
        return f66687d.mEnableCrpStat;
    }

    /* JADX INFO: renamed from: ab */
    public static boolean m64389ab() {
        return f66687d.mEnableStatToWPKDirect;
    }

    /* JADX INFO: renamed from: ac */
    public static String m64390ac() {
        return f66687d.mUserId;
    }

    /* JADX INFO: renamed from: ad */
    public static String m64391ad() {
        return f66687d.mChannel;
    }

    /* JADX INFO: renamed from: ae */
    private static String m64392ae() {
        ZipFile zipFile;
        Throwable th2;
        String str = f66690g;
        if (str != null) {
            return str;
        }
        try {
            zipFile = new ZipFile(C11736g.m64030c());
            try {
                f66690g = Long.toHexString(zipFile.getEntry("classes.dex").getCrc());
                C11730a.m63966a("crashsdk", "version unique build id: " + f66690g);
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    f66690g = "";
                    C11736g.m64018a(th2);
                    return f66690g;
                } finally {
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            zipFile = null;
            th2 = th4;
        }
        return f66690g;
    }

    /* JADX INFO: renamed from: af */
    private static void m64393af() {
        if (C11739b.f66572d) {
            JNIBridge.nativeSet(24, 1L, C11729a.f66453b, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m64394b(CustomInfo customInfo) {
        int i10;
        int i11;
        boolean z10;
        synchronized (f66694k) {
            i10 = 0;
            if (customInfo != null) {
                try {
                    m64397c(customInfo);
                    if (f66687d == null) {
                        f66687d = new CustomInfo();
                    }
                    CustomInfo customInfo2 = f66687d;
                    boolean z11 = true;
                    if (m64387a(customInfo.mAppId, customInfo2.mAppId)) {
                        i11 = 0;
                    } else {
                        String str = customInfo.mAppId;
                        customInfo2.mAppId = str;
                        if (C11739b.f66572d) {
                            JNIBridge.set(102, str);
                        }
                        i11 = 1;
                    }
                    int i12 = i11;
                    if (!m64387a(customInfo.mJavaCrashLogFileName, customInfo2.mJavaCrashLogFileName)) {
                        customInfo2.mJavaCrashLogFileName = customInfo.mJavaCrashLogFileName;
                        i11++;
                    }
                    if (!m64387a(customInfo.mNativeCrashLogFileName, customInfo2.mNativeCrashLogFileName)) {
                        String str2 = customInfo.mNativeCrashLogFileName;
                        customInfo2.mNativeCrashLogFileName = str2;
                        if (C11739b.f66572d) {
                            JNIBridge.set(100, str2);
                        }
                        i11++;
                        i12 = 1;
                    }
                    if (!m64387a(customInfo.mUnexpCrashLogFileName, customInfo2.mUnexpCrashLogFileName)) {
                        String str3 = customInfo.mUnexpCrashLogFileName;
                        customInfo2.mUnexpCrashLogFileName = str3;
                        if (C11739b.f66572d) {
                            JNIBridge.set(101, str3);
                        }
                        i11++;
                        i12 = 1;
                    }
                    if (i12 != 0) {
                        C11742e.m64253c();
                        if (C11739b.f66572d) {
                            JNIBridge.cmd(2);
                        }
                    }
                    boolean z12 = customInfo2.mPrintStackInfos;
                    boolean z13 = customInfo.mPrintStackInfos;
                    if (z12 != z13) {
                        customInfo2.mPrintStackInfos = z13;
                        if (C11739b.f66572d) {
                            JNIBridge.set(11, z13);
                        }
                        i11++;
                    }
                    boolean z14 = customInfo2.mDebug;
                    boolean z15 = customInfo.mDebug;
                    if (z14 != z15) {
                        customInfo2.mDebug = z15;
                        if (C11739b.f66572d) {
                            JNIBridge.set(18, z15);
                        }
                        i11++;
                    }
                    boolean z16 = customInfo2.mBackupLogs;
                    boolean z17 = customInfo.mBackupLogs;
                    if (z16 != z17) {
                        customInfo2.mBackupLogs = z17;
                        if (C11739b.f66572d) {
                            JNIBridge.set(12, z17);
                        }
                        i11++;
                    }
                    boolean z18 = customInfo2.mOmitNativeCrash;
                    boolean z19 = customInfo.mOmitNativeCrash;
                    if (z18 != z19) {
                        customInfo2.mOmitNativeCrash = z19;
                        if (C11739b.f66572d) {
                            JNIBridge.set(21, z19);
                        }
                        i11++;
                    }
                    int i13 = customInfo2.mCrashRestartInterval;
                    int i14 = customInfo.mCrashRestartInterval;
                    if (i13 != i14) {
                        customInfo2.mCrashRestartInterval = i14;
                        if (C11739b.f66572d) {
                            JNIBridge.set(13, i14);
                        }
                        if (customInfo2.mCrashRestartInterval >= 0) {
                            C11739b.m64107M();
                        }
                        i11++;
                    }
                    int i15 = customInfo2.mMaxBuiltinLogFilesCount;
                    int i16 = customInfo.mMaxBuiltinLogFilesCount;
                    if (i15 != i16) {
                        customInfo2.mMaxBuiltinLogFilesCount = i16;
                        if (C11739b.f66572d) {
                            JNIBridge.set(14, i16);
                        }
                        i11++;
                    }
                    int i17 = customInfo2.mMaxNativeLogcatLineCount;
                    int i18 = customInfo.mMaxNativeLogcatLineCount;
                    if (i17 != i18) {
                        customInfo2.mMaxNativeLogcatLineCount = i18;
                        if (C11739b.f66572d) {
                            JNIBridge.set(15, i18);
                        }
                        i11++;
                    }
                    int i19 = customInfo2.mMaxJavaLogcatLineCount;
                    int i20 = customInfo.mMaxJavaLogcatLineCount;
                    if (i19 != i20) {
                        customInfo2.mMaxJavaLogcatLineCount = i20;
                        i11++;
                    }
                    int i21 = customInfo2.mMaxUnexpLogcatLineCount;
                    int i22 = customInfo.mMaxUnexpLogcatLineCount;
                    if (i21 != i22) {
                        customInfo2.mMaxUnexpLogcatLineCount = i22;
                        if (C11739b.f66572d) {
                            JNIBridge.set(16, i22);
                        }
                        i11++;
                    }
                    int i23 = customInfo2.mMaxAnrLogcatLineCount;
                    int i24 = customInfo.mMaxAnrLogcatLineCount;
                    if (i23 != i24) {
                        customInfo2.mMaxAnrLogcatLineCount = i24;
                        if (C11739b.f66572d) {
                            JNIBridge.set(31, i24);
                        }
                        i11++;
                    }
                    boolean z20 = customInfo2.mZipLog;
                    boolean z21 = customInfo.mZipLog;
                    if (z20 != z21) {
                        customInfo2.mZipLog = z21;
                        if (!z21) {
                            C11730a.m63971d("DEBUG", "updateCustomInfoImpl set mZipLog to false");
                            f66684a = new RuntimeException("updateCustomInfoImpl set mZipLog to false");
                        }
                        i11++;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (m64387a(customInfo.mZippedLogExtension, customInfo2.mZippedLogExtension)) {
                        z11 = z10;
                    } else {
                        customInfo2.mZippedLogExtension = customInfo.mZippedLogExtension;
                        i11++;
                    }
                    if (z11 && C11739b.f66572d) {
                        JNIBridge.nativeSet(3, customInfo2.mZipLog ? 1L : 0L, customInfo2.mZippedLogExtension, null);
                    }
                    int i25 = customInfo2.mLogMaxBytesLimit;
                    int i26 = customInfo.mLogMaxBytesLimit;
                    if (i25 != i26) {
                        customInfo2.mLogMaxBytesLimit = i26;
                        if (C11739b.f66572d) {
                            JNIBridge.set(4, i26);
                        }
                        i11++;
                    }
                    boolean z22 = customInfo2.mEncryptLog;
                    boolean z23 = customInfo.mEncryptLog;
                    if (z22 != z23) {
                        customInfo2.mEncryptLog = z23;
                        if (z23) {
                            C11730a.m63971d("DEBUG", "updateCustomInfoImpl set mEncryptLog to true");
                            f66685b = new RuntimeException("updateCustomInfoImpl set mEncryptLog to true");
                        }
                        i11++;
                    }
                    boolean z24 = customInfo2.mSyncUploadSetupCrashLogs;
                    boolean z25 = customInfo.mSyncUploadSetupCrashLogs;
                    if (z24 != z25) {
                        customInfo2.mSyncUploadSetupCrashLogs = z25;
                        i11++;
                    }
                    boolean z26 = customInfo2.mSyncUploadLogs;
                    boolean z27 = customInfo.mSyncUploadLogs;
                    if (z26 != z27) {
                        customInfo2.mSyncUploadLogs = z27;
                        i11++;
                    }
                    int i27 = customInfo2.mMaxCustomLogFilesCount;
                    int i28 = customInfo.mMaxCustomLogFilesCount;
                    if (i27 != i28) {
                        customInfo2.mMaxCustomLogFilesCount = i28;
                        i11++;
                    }
                    boolean z28 = customInfo2.mOmitJavaCrash;
                    boolean z29 = customInfo.mOmitJavaCrash;
                    if (z28 != z29) {
                        customInfo2.mOmitJavaCrash = z29;
                        i11++;
                    }
                    int i29 = customInfo2.mLogMaxUploadBytesLimit;
                    int i30 = customInfo.mLogMaxUploadBytesLimit;
                    if (i29 != i30) {
                        customInfo2.mLogMaxUploadBytesLimit = i30;
                        i11++;
                    }
                    long j10 = customInfo2.mMaxUploadBytesPerDay;
                    long j11 = customInfo.mMaxUploadBytesPerDay;
                    if (j10 != j11) {
                        customInfo2.mMaxUploadBytesPerDay = j11;
                        i11++;
                    }
                    int i31 = customInfo2.mMaxUploadBuiltinLogCountPerDay;
                    int i32 = customInfo.mMaxUploadBuiltinLogCountPerDay;
                    if (i31 != i32) {
                        customInfo2.mMaxUploadBuiltinLogCountPerDay = i32;
                        i11++;
                    }
                    int i33 = customInfo2.mMaxUploadCustomLogCountPerDay;
                    int i34 = customInfo.mMaxUploadCustomLogCountPerDay;
                    if (i33 != i34) {
                        customInfo2.mMaxUploadCustomLogCountPerDay = i34;
                        i11++;
                    }
                    int i35 = customInfo2.mMaxCustomLogCountPerTypePerDay;
                    int i36 = customInfo.mMaxCustomLogCountPerTypePerDay;
                    if (i35 != i36) {
                        customInfo2.mMaxCustomLogCountPerTypePerDay = i36;
                        i11++;
                    }
                    int i37 = customInfo2.mMaxAnrLogCountPerProcess;
                    int i38 = customInfo.mMaxAnrLogCountPerProcess;
                    if (i37 != i38) {
                        customInfo2.mMaxAnrLogCountPerProcess = i38;
                        if (C11739b.f66572d) {
                            JNIBridge.set(32, f66687d.mMaxAnrLogCountPerProcess);
                        }
                        i11++;
                    }
                    boolean z30 = customInfo2.mCallJavaDefaultHandler;
                    boolean z31 = customInfo.mCallJavaDefaultHandler;
                    if (z30 != z31) {
                        customInfo2.mCallJavaDefaultHandler = z31;
                        i11++;
                    }
                    boolean z32 = customInfo2.mEnableKillProcessAfterCrash;
                    boolean z33 = customInfo.mEnableKillProcessAfterCrash;
                    if (z32 != z33) {
                        customInfo2.mEnableKillProcessAfterCrash = z33;
                        i11++;
                    }
                    boolean z34 = customInfo2.mCallNativeDefaultHandler;
                    boolean z35 = customInfo.mCallNativeDefaultHandler;
                    if (z34 != z35) {
                        customInfo2.mCallNativeDefaultHandler = z35;
                        i11++;
                        if (C11739b.f66572d) {
                            JNIBridge.set(5, f66687d.mCallNativeDefaultHandler);
                        }
                    }
                    boolean z36 = customInfo2.mDumpUserSolibBuildId;
                    boolean z37 = customInfo.mDumpUserSolibBuildId;
                    if (z36 != z37) {
                        customInfo2.mDumpUserSolibBuildId = z37;
                        i11++;
                        if (C11739b.f66572d) {
                            JNIBridge.set(6, f66687d.mDumpUserSolibBuildId);
                        }
                    }
                    boolean z38 = customInfo2.mDumpHprofDataForJavaOOM;
                    boolean z39 = customInfo.mDumpHprofDataForJavaOOM;
                    if (z38 != z39) {
                        customInfo2.mDumpHprofDataForJavaOOM = z39;
                        i11++;
                    }
                    boolean z40 = customInfo2.mRenameFileToDefaultName;
                    boolean z41 = customInfo.mRenameFileToDefaultName;
                    if (z40 != z41) {
                        customInfo2.mRenameFileToDefaultName = z41;
                        i11++;
                    }
                    boolean z42 = customInfo2.mAutoDeleteOldVersionStats;
                    boolean z43 = customInfo.mAutoDeleteOldVersionStats;
                    if (z42 != z43) {
                        customInfo2.mAutoDeleteOldVersionStats = z43;
                        i11++;
                    }
                    int i39 = customInfo2.mFdDumpMinLimit;
                    int i40 = customInfo.mFdDumpMinLimit;
                    if (i39 != i40) {
                        customInfo2.mFdDumpMinLimit = i40;
                        if (C11739b.f66572d) {
                            JNIBridge.set(10, i40);
                        }
                        i11++;
                    }
                    int i41 = customInfo2.mThreadsDumpMinLimit;
                    int i42 = customInfo.mThreadsDumpMinLimit;
                    if (i41 != i42) {
                        customInfo2.mThreadsDumpMinLimit = i42;
                        if (C11739b.f66572d) {
                            JNIBridge.set(22, i42);
                        }
                        i11++;
                    }
                    int i43 = customInfo2.mInfoUpdateInterval;
                    int i44 = customInfo.mInfoUpdateInterval;
                    if (i43 != i44) {
                        if (i43 <= 0 && i44 > 0) {
                            C11729a.m63944a(false);
                        }
                        customInfo2.mInfoUpdateInterval = customInfo.mInfoUpdateInterval;
                        i11++;
                    }
                    int i45 = customInfo2.mInfoSaveFrequency;
                    int i46 = customInfo.mInfoSaveFrequency;
                    if (i45 != i46) {
                        customInfo2.mInfoSaveFrequency = i46;
                        i11++;
                    }
                    long j12 = customInfo2.mDisableBackgroundSignals;
                    long j13 = customInfo.mDisableBackgroundSignals;
                    if (j12 != j13) {
                        customInfo2.mDisableBackgroundSignals = j13;
                        if (C11739b.f66572d) {
                            JNIBridge.set(9, j13);
                        }
                        i11++;
                    }
                    boolean z44 = customInfo2.mEnableStatReport;
                    boolean z45 = customInfo.mEnableStatReport;
                    if (z44 != z45) {
                        customInfo2.mEnableStatReport = z45;
                        if (z45) {
                            C11742e.m64181B();
                        }
                        i11++;
                    }
                    boolean z46 = customInfo2.mEnableCrpStat;
                    boolean z47 = customInfo.mEnableCrpStat;
                    if (z46 != z47) {
                        customInfo2.mEnableCrpStat = z47;
                        i11++;
                    }
                    boolean z48 = customInfo2.mEnableStatToWPKDirect;
                    boolean z49 = customInfo.mEnableStatToWPKDirect;
                    if (z48 != z49) {
                        customInfo2.mEnableStatToWPKDirect = z49;
                        i11++;
                    }
                    boolean z50 = customInfo2.mIsInternational;
                    boolean z51 = customInfo.mIsInternational;
                    if (z50 != z51) {
                        customInfo2.mIsInternational = z51;
                        if (C11739b.f66572d) {
                            JNIBridge.set(23, z51);
                        }
                        C11742e.m64289l();
                        C11733d.m63994c();
                        C11737h.m64081k();
                        i11++;
                    }
                    boolean z52 = customInfo2.mAutoDetectLifeCycle;
                    boolean z53 = customInfo.mAutoDetectLifeCycle;
                    if (z52 != z53) {
                        customInfo2.mAutoDetectLifeCycle = z53;
                        if (z53) {
                            C11739b.m64097C();
                        }
                        i11++;
                    }
                    boolean z54 = customInfo2.mMonitorBattery;
                    boolean z55 = customInfo.mMonitorBattery;
                    if (z54 != z55) {
                        customInfo2.mMonitorBattery = z55;
                        C11742e.m64256c(C11739b.m64096B());
                        i11++;
                    }
                    int i47 = customInfo2.mUnexpSubTypes;
                    int i48 = customInfo.mUnexpSubTypes;
                    if (i47 != i48) {
                        customInfo2.mUnexpSubTypes = i48;
                        i11++;
                    }
                    boolean z56 = customInfo2.mEnableMemoryGroup;
                    boolean z57 = customInfo.mEnableMemoryGroup;
                    if (z56 != z57) {
                        customInfo2.mEnableMemoryGroup = z57;
                        if (C11739b.f66572d) {
                            JNIBridge.set(35, z57);
                        }
                        i11++;
                    }
                    boolean z58 = customInfo2.mEnableLibcMallocDetail;
                    boolean z59 = customInfo.mEnableLibcMallocDetail;
                    if (z58 != z59) {
                        customInfo2.mEnableLibcMallocDetail = z59;
                        if (C11739b.f66572d) {
                            JNIBridge.set(36, z59);
                        }
                        i11++;
                    }
                    String str4 = customInfo2.mLibcMallocDetailConfig;
                    String str5 = customInfo.mLibcMallocDetailConfig;
                    if (str4 != str5) {
                        customInfo2.mLibcMallocDetailConfig = str5;
                        if (C11739b.f66572d) {
                            JNIBridge.set(131, str5);
                        }
                        i11++;
                    }
                    if (!m64387a(customInfo.mUserId, customInfo2.mUserId)) {
                        customInfo2.mUserId = customInfo.mUserId;
                        i11++;
                    }
                    if (!m64387a(customInfo.mChannel, customInfo2.mChannel)) {
                        customInfo2.mChannel = customInfo.mChannel;
                        i11++;
                    }
                    if (!m64387a(customInfo2.mCrashLogUploadUrl, customInfo.mCrashLogUploadUrl)) {
                        customInfo2.mCrashLogUploadUrl = customInfo.mCrashLogUploadUrl;
                        i11++;
                    }
                    if (!m64387a(customInfo2.mCrashRateUploadUrl, customInfo.mCrashRateUploadUrl)) {
                        String str6 = customInfo.mCrashRateUploadUrl;
                        customInfo2.mCrashRateUploadUrl = str6;
                        i11++;
                        if (C11739b.f66572d) {
                            JNIBridge.set(38, str6);
                        }
                    }
                    if (!m64387a(customInfo2.mCrashSDKAuthUrl, customInfo.mCrashSDKAuthUrl)) {
                        String str7 = customInfo.mCrashSDKAuthUrl;
                        customInfo2.mCrashSDKAuthUrl = str7;
                        i11++;
                        if (C11739b.f66572d) {
                            JNIBridge.set(39, str7);
                        }
                    }
                    i10 = i11;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static void m64396c() {
        JNIBridge.set(11, m64370Q());
        JNIBridge.set(12, f66687d.mBackupLogs);
        JNIBridge.set(13, f66687d.mCrashRestartInterval);
        JNIBridge.set(14, f66687d.mMaxBuiltinLogFilesCount);
        JNIBridge.set(15, f66687d.mMaxNativeLogcatLineCount);
        JNIBridge.set(16, f66687d.mMaxUnexpLogcatLineCount);
        JNIBridge.set(31, f66687d.mMaxAnrLogcatLineCount);
        JNIBridge.set(18, m64369P());
        JNIBridge.set(20, Build.VERSION.SDK_INT);
        JNIBridge.set(21, f66687d.mOmitNativeCrash);
        JNIBridge.set(32, f66687d.mMaxAnrLogCountPerProcess);
        JNIBridge.set(8, f66687d.mDisableSignals);
        JNIBridge.set(9, f66687d.mDisableBackgroundSignals);
        CustomInfo customInfo = f66687d;
        JNIBridge.nativeSet(3, customInfo.mZipLog ? 1L : 0L, customInfo.mZippedLogExtension, null);
        JNIBridge.set(4, f66687d.mLogMaxBytesLimit);
        JNIBridge.set(119, Build.FINGERPRINT);
    }

    /* JADX INFO: renamed from: d */
    public static void m64398d() {
        JNIBridge.set(23, f66687d.mIsInternational);
        if (C11739b.m64102H()) {
            JNIBridge.set(34, true);
        }
        if (C11742e.m64283i()) {
            JNIBridge.set(1, true);
        }
        JNIBridge.set(10, f66687d.mFdDumpMinLimit);
        JNIBridge.nativeCmd(3, f66687d.mReservedNativeFileHandleCount, null, null);
        JNIBridge.nativeSetForeground(C11739b.m64096B());
        JNIBridge.set(2, C11739b.m64100F());
        C11729a.m63953e();
        C11729a.m63955g();
        C11729a.m63957i();
        C11729a.m63959k();
        JNIBridge.set(113, C11729a.f66452a);
        JNIBridge.cmd(1);
        JNIBridge.set(22, f66687d.mThreadsDumpMinLimit);
        JNIBridge.set(UMErrorCode.E_UM_BE_ERROR_WORK_MODE, C11729a.m63933a());
        JNIBridge.set(33, C11729a.m63950c());
        m64393af();
        C11739b.m64105K();
        C11739b.m64098D();
        C11736g.m64042k();
    }

    /* JADX INFO: renamed from: e */
    public static String m64399e() {
        return f66687d.mAppId;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m64400f() {
        if (C11736g.m64028b(f66687d.mJavaCrashLogFileName) || C11736g.m64028b(f66687d.mNativeCrashLogFileName)) {
            return true;
        }
        return C11736g.m64028b(f66687d.mUnexpCrashLogFileName);
    }

    /* JADX INFO: renamed from: g */
    public static String m64401g() {
        return f66687d.mJavaCrashLogFileName;
    }

    /* JADX INFO: renamed from: h */
    public static int m64402h() {
        return f66687d.mCrashRestartInterval;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m64403i() {
        return f66687d.mCallJavaDefaultHandler;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m64404j() {
        return f66687d.mEnableKillProcessAfterCrash;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m64405k() {
        return f66687d.mDumpHprofDataForJavaOOM;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m64406l() {
        return f66687d.mRenameFileToDefaultName;
    }

    /* JADX INFO: renamed from: m */
    public static int m64407m() {
        return f66687d.mMaxBuiltinLogFilesCount;
    }

    /* JADX INFO: renamed from: n */
    public static int m64408n() {
        return f66687d.mMaxCustomLogFilesCount;
    }

    /* JADX INFO: renamed from: o */
    public static int m64409o() {
        return f66687d.mMaxJavaLogcatLineCount;
    }

    /* JADX INFO: renamed from: p */
    public static int m64410p() {
        return f66687d.mUnexpDelayMillSeconds;
    }

    /* JADX INFO: renamed from: q */
    public static int m64411q() {
        return f66687d.mUnexpSubTypes;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m64412r() {
        return f66687d.mBackupLogs;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m64413s() {
        return f66687d.mSyncUploadSetupCrashLogs;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m64414t() {
        return f66687d.mSyncUploadLogs;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m64415u() {
        return f66687d.mOmitJavaCrash;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m64416v() {
        return f66687d.mAutoDeleteOldVersionStats;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m64417w() {
        return f66687d.mZipLog;
    }

    /* JADX INFO: renamed from: x */
    public static String m64418x() {
        return f66687d.mZippedLogExtension;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m64419y() {
        return f66687d.mEncryptLog;
    }

    /* JADX INFO: renamed from: z */
    public static String m64420z() {
        return f66687d.mCrashLogUploadUrl;
    }

    /* JADX INFO: renamed from: a */
    public static void m64384a(CustomInfo customInfo) {
        boolean z10 = f66686c;
        if (!z10 && customInfo.mTagFilesFolderName == null) {
            C3531m.m15300a();
            return;
        }
        if (!z10 && customInfo.mCrashLogsFolderName == null) {
            C3531m.m15300a();
        } else if (customInfo.mTagFilesFolderName.equals(customInfo.mCrashLogsFolderName)) {
            C16412h0.m82600a("mTagFilesFolderName and mCrashLogsFolderName can not be set to the same!");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64386a(VersionInfo versionInfo) {
        synchronized (f66689f) {
            try {
                f66688e = new VersionInfo(versionInfo);
                C11742e.m64253c();
                if (C11739b.f66572d) {
                    JNIBridge.set(109, m64374U());
                    JNIBridge.set(110, m64375V());
                    JNIBridge.set(111, m64376W());
                    JNIBridge.set(112, "240515102041");
                    JNIBridge.cmd(2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64383a() {
        C11739b.m64166y();
        C11739b.m64165x();
        if (f66687d.mBackupLogs) {
            File file = new File(m64379Z());
            if (file.exists()) {
                return;
            }
            file.mkdirs();
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m64382a(String str) {
        return (str == null || !str.contains(JNISearchConst.LAYER_ID_DIVIDER)) ? str : str.replaceAll(JNISearchConst.LAYER_ID_DIVIDER, "-");
    }

    /* JADX INFO: renamed from: a */
    public static void m64385a(CustomInfo customInfo, VersionInfo versionInfo) {
        CustomInfo customInfo2 = new CustomInfo(customInfo);
        f66687d = customInfo2;
        m64397c(customInfo2);
        if (!f66687d.mZipLog) {
            f66684a = new RuntimeException("initialize set mZipLog to false, info.mZipLog: " + customInfo.mZipLog);
        }
        if (f66687d.mEncryptLog) {
            f66685b = new RuntimeException("initialize set mEncryptLog to true, info.mEncryptLog: " + customInfo.mEncryptLog);
        }
        f66688e = new VersionInfo(versionInfo);
        if (C11739b.m64106L()) {
            return;
        }
        try {
            m64383a();
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m64397c(CustomInfo customInfo) {
        if (customInfo.mZippedLogExtension == null) {
            customInfo.mZippedLogExtension = "";
        }
        if (!customInfo.mZippedLogExtension.equals(".tmp")) {
            if (customInfo.mOmitJavaCrash) {
                customInfo.mCallJavaDefaultHandler = false;
            }
            if (customInfo.mOmitNativeCrash) {
                customInfo.mCallNativeDefaultHandler = false;
            }
            long jM64239b = C11742e.m64239b();
            if (jM64239b >= 1) {
                customInfo.mMaxBuiltinLogFilesCount = 200;
                customInfo.mMaxCustomLogFilesCount = 100;
                customInfo.mMaxUploadBytesPerDay = 268435456L;
                customInfo.mMaxUploadBuiltinLogCountPerDay = 2000;
                customInfo.mMaxUploadCustomLogCountPerDay = 2000;
                customInfo.mMaxCustomLogCountPerTypePerDay = 100;
                customInfo.mMaxAnrLogCountPerProcess = 100;
                customInfo.mAnrTraceStrategy = 2;
                if (jM64239b >= 2) {
                    customInfo.mSyncUploadSetupCrashLogs = true;
                    customInfo.mSyncUploadLogs = true;
                    if (jM64239b >= 3) {
                        customInfo.mBackupLogs = true;
                        customInfo.mPrintStackInfos = true;
                        customInfo.mDebug = true;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        C16412h0.m82600a("mZippedLogExtension can not be '.tmp'!");
    }

    /* JADX INFO: renamed from: a */
    public static VersionInfo m64381a(Bundle bundle) {
        VersionInfo versionInfo;
        VersionInfo versionInfo2 = f66688e;
        if (versionInfo2 == null) {
            versionInfo = new VersionInfo();
        } else {
            versionInfo = new VersionInfo(versionInfo2);
        }
        String string = bundle.getString("mVersion");
        if (!C11736g.m64023a(string)) {
            versionInfo.mVersion = string;
        }
        String string2 = bundle.getString("mSubVersion");
        if (!C11736g.m64023a(string2)) {
            versionInfo.mSubVersion = string2;
        }
        String string3 = bundle.getString("mBuildId");
        if (!C11736g.m64023a(string3)) {
            versionInfo.mBuildId = string3;
        }
        String string4 = bundle.getString("crver");
        if (!C11736g.m64023a(string4)) {
            C11729a.f66453b = string4;
            m64393af();
        }
        return versionInfo;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m64387a(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m64395b() {
        JNIBridge.set(103, C11736g.m64025b());
        JNIBridge.set(104, f66687d.mTagFilesFolderName);
        JNIBridge.set(105, f66687d.mCrashLogsFolderName);
        JNIBridge.set(106, m64379Z());
        JNIBridge.set(107, C11742e.m64280h());
        JNIBridge.set(108, C11739b.m64122a());
        JNIBridge.set(109, m64374U());
        JNIBridge.set(110, m64375V());
        JNIBridge.set(111, m64376W());
        JNIBridge.set(112, "240515102041");
        JNIBridge.set(116, Build.MODEL);
        JNIBridge.set(117, Build.VERSION.RELEASE);
        JNIBridge.set(118, C11742e.m64298q());
        JNIBridge.set(5, f66687d.mCallNativeDefaultHandler);
        JNIBridge.set(6, f66687d.mDumpUserSolibBuildId);
        JNIBridge.set(7, f66687d.mReservedNativeMemoryBytes);
        JNIBridge.set(100, f66687d.mNativeCrashLogFileName);
        JNIBridge.set(101, f66687d.mUnexpCrashLogFileName);
        JNIBridge.set(35, f66687d.mEnableMemoryGroup);
        JNIBridge.set(36, f66687d.mEnableLibcMallocDetail);
        JNIBridge.set(131, f66687d.mLibcMallocDetailConfig);
        JNIBridge.set(102, f66687d.mAppId);
        JNIBridge.set(38, f66687d.mCrashRateUploadUrl);
        JNIBridge.set(39, f66687d.mCrashSDKAuthUrl);
    }
}
