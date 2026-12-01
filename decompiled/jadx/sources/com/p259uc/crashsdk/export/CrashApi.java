package com.p259uc.crashsdk.export;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.webkit.ValueCallback;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.C3091e0;
import com.baidu.p057b.C3582i;
import com.p259uc.crashsdk.C11729a;
import com.p259uc.crashsdk.C11739b;
import com.p259uc.crashsdk.C11741d;
import com.p259uc.crashsdk.C11742e;
import com.p259uc.crashsdk.C11744g;
import com.p259uc.crashsdk.JNIBridge;
import com.p259uc.crashsdk.p260a.C11730a;
import com.p259uc.crashsdk.p260a.C11733d;
import com.p259uc.crashsdk.p260a.C11736g;
import com.p259uc.crashsdk.p260a.C11737h;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes3.dex */
public class CrashApi {

    /* JADX INFO: renamed from: a */
    private static CrashApi f66675a = null;

    /* JADX INFO: renamed from: c */
    private static boolean f66676c = true;

    /* JADX INFO: renamed from: d */
    private static boolean f66677d = false;

    /* JADX INFO: renamed from: b */
    private boolean f66678b;

    private CrashApi(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient, boolean z10, boolean z11, boolean z12) {
        this.f66678b = false;
        Context contextM64316a = m64316a(context);
        m64322b(contextM64316a);
        C11739b.f66575g = z11;
        C11739b.f66576h = z12;
        if (C11739b.m64106L()) {
            m64322b(contextM64316a);
            m64318a(contextM64316a, customInfo, versionInfo, iCrashClient);
            if (z10) {
                m64317a();
            }
            if (C11739b.f66575g && C11742e.m64268e("libcrashsdk.so")) {
                C11739b.f66574f = true;
                m64321b();
                return;
            }
            return;
        }
        if (customInfo == null || versionInfo == null) {
            C11730a.m63971d("crashsdk", "VersionInfo and CustomInfo can not be null!");
            throw null;
        }
        C11744g.m64384a(customInfo);
        try {
            m64318a(contextM64316a, customInfo, versionInfo, iCrashClient);
        } catch (Throwable th2) {
            m64319a(th2);
        }
        if (z10) {
            try {
                m64317a();
            } catch (Throwable th3) {
                m64319a(th3);
            }
        }
        try {
            C11739b.m64107M();
            C11737h.m64047a();
            C11733d.m63990a();
            C11736g.m64041j();
        } catch (Throwable th4) {
            C11736g.m64018a(th4);
        }
        try {
            if (!C11739b.m64127a(contextM64316a)) {
                C11730a.m63971d("crashsdk", "registerLifecycleCallbacks failed!");
            }
        } catch (Throwable th5) {
            C11736g.m64018a(th5);
        }
        try {
            C11729a.m63962n();
            try {
                C11742e.m64180A();
            } catch (Throwable th6) {
                C11736g.m64027b(th6);
            }
            C11742e.m64181B();
        } catch (Throwable th7) {
            C11736g.m64018a(th7);
        }
        try {
            if (C11744g.m64413s() && C11739b.m64100F() && !this.f66678b) {
                C11742e.m64186G();
                this.f66678b = true;
            }
        } catch (Throwable th8) {
            C11736g.m64027b(th8);
        }
    }

    /* JADX INFO: renamed from: a */
    private static Context m64316a(Context context) {
        if (context == null) {
            C11730a.m63971d("crashsdk", "context can not be null!");
            throw null;
        }
        if (!f66676c || (context instanceof Application)) {
            return context;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null && (applicationContext instanceof Application)) {
            return applicationContext;
        }
        C11730a.m63971d("crashsdk", "Can not get Application context from given context!");
        C16412h0.m82600a("Can not get Application context from given context!");
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static void m64321b() {
        synchronized (C11739b.f66573e) {
            try {
                if (C11739b.f66575g && C11739b.f66574f) {
                    if (C11739b.f66570b) {
                        C11730a.m63968b("Has enabled native log!");
                        return;
                    }
                    m64323c();
                    C11742e.m64183D();
                    C11739b.f66570b = true;
                    JNIBridge.cmd(6);
                    C11744g.m64398d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m64323c() {
        if (C11739b.f66572d) {
            return;
        }
        C11744g.m64395b();
        JNIBridge.cmd(5);
        C11744g.m64396c();
        C11739b.f66572d = true;
    }

    public static synchronized CrashApi createInstance(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient, boolean z10, boolean z11, boolean z12) {
        try {
            if (f66675a == null) {
                f66675a = new CrashApi(context, customInfo, versionInfo, iCrashClient, z10, z11, z12);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f66675a;
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z10, Bundle bundle, ICrashClient iCrashClient) {
        CrashApi crashApi = f66675a;
        if (crashApi != null) {
            return crashApi;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        f66676c = bundle.getBoolean("useApplicationContext", true);
        Context contextM64316a = m64316a(context);
        m64322b(contextM64316a);
        CustomInfo customInfo = new CustomInfo(str);
        customInfo.mEnableStatReport = false;
        customInfo.mZipLog = true;
        customInfo.mPrintStackInfos = z10;
        bundle.putString("crver", "2.0");
        CustomInfo customInfoM64380a = C11744g.m64380a(customInfo, bundle);
        VersionInfo versionInfoM64381a = C11744g.m64381a(bundle);
        boolean z11 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_JAVA, true);
        boolean z12 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_NATIVE, true);
        boolean z13 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_UNEXP, C11739b.m64100F());
        boolean z14 = bundle.getBoolean(UMCrash.KEY_ENABLE_ANR, true);
        CrashApi crashApiCreateInstance = createInstance(contextM64316a, customInfoM64380a, versionInfoM64381a, iCrashClient, z11, z12, z13);
        crashApiCreateInstance.disableLog(805306368);
        C11739b.m64125a(z14);
        if (z12 || z13) {
            if (C11742e.m64268e("libcrashsdk.so")) {
                crashApiCreateInstance.crashSoLoaded();
            } else {
                C11730a.m63971d("crashsdk", "load libcrashsdk.so failed!");
            }
        }
        int i10 = bundle.getInt("uploadLogDelaySeconds", 15);
        if (i10 >= 0 && C11739b.m64100F()) {
            C11742e.m64241b(i10);
        }
        return crashApiCreateInstance;
    }

    public static CrashApi getInstance() {
        return f66675a;
    }

    public int addCachedInfo(String str, String str2) {
        if (str == null || str2 == null) {
            throw null;
        }
        return C11729a.m63945b(str, str2);
    }

    public int addDumpFile(String str, String str2, int i10, Bundle bundle) {
        DumpFileInfo dumpFileInfo = new DumpFileInfo(str, str2, i10);
        if (bundle != null) {
            dumpFileInfo.mIsEncrypted = bundle.getBoolean("mIsEncrypted", dumpFileInfo.mIsEncrypted);
            dumpFileInfo.mWriteCategory = bundle.getBoolean("mWriteCategory", dumpFileInfo.mWriteCategory);
            dumpFileInfo.mDeleteAfterDump = bundle.getBoolean("mDeleteAfterDump", dumpFileInfo.mDeleteAfterDump);
        }
        return addDumpFile(dumpFileInfo);
    }

    public void addHeaderInfo(String str, String str2) {
        str.getClass();
        C11729a.m63941a(str, str2);
    }

    public boolean addStatInfo(String str, String str2) {
        if (m64320a("addStatInfo")) {
            return false;
        }
        if (C11736g.m64023a(str)) {
            throw null;
        }
        if (str.length() > 24) {
            C16412h0.m82600a("key is too long!");
            return false;
        }
        if (str2 != null && str2.length() > 512) {
            str2 = str2.substring(0, 512);
        }
        return C11737h.m64059a(str, str2);
    }

    public void crashSoLoaded() {
        if (m64320a("crashSoLoaded")) {
            return;
        }
        C11739b.f66574f = true;
        m64321b();
        synchronized (C11739b.f66573e) {
            try {
                if (C11739b.f66576h && C11739b.f66574f && !C11739b.f66571c) {
                    if (!C11739b.f66572d) {
                        m64323c();
                        C11744g.m64398d();
                    }
                    C11742e.m64308x();
                    C11739b.f66571c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C11729a.m63962n();
        C11742e.m64291m();
    }

    public int createCachedInfo(String str, int i10, int i11) {
        str.getClass();
        if (i10 <= 0) {
            C16412h0.m82600a("capacity must > 0!");
            return 0;
        }
        if ((1048849 & i11) == 0) {
            return 0;
        }
        return C11729a.m63930a(str, i10, i11);
    }

    public void disableLog(int i10) {
        synchronized (C11739b.f66573e) {
            try {
                C11739b.m64136b(i10);
                if (LogType.isForJava(i10) && C11739b.f66558a) {
                    C11742e.m64304t();
                    C11739b.f66558a = false;
                }
                if (LogType.isForNative(i10)) {
                    if (C11739b.f66570b) {
                        JNIBridge.cmd(9);
                        C11739b.f66570b = false;
                    } else {
                        C11739b.f66575g = false;
                    }
                }
                if (LogType.isForANR(i10)) {
                    C11739b.m64125a(false);
                }
                if (LogType.isForUnexp(i10)) {
                    if (!C11739b.f66571c) {
                        C11739b.f66576h = false;
                    } else if (C11742e.m64310z()) {
                        C11739b.f66571c = false;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean generateCustomLog(CustomLogInfo customLogInfo) {
        String str;
        StringBuilder sb2;
        customLogInfo.getClass();
        if (customLogInfo.mData == null || (str = customLogInfo.mLogType) == null) {
            C3582i.m15514a("mData or mLogType is null!");
            return false;
        }
        if (str.contains(JNISearchConst.LAYER_ID_DIVIDER) || customLogInfo.mLogType.contains(" ")) {
            C16412h0.m82600a("mLogType can not contain char '_' and ' '");
            return false;
        }
        ArrayList<Integer> arrayList = customLogInfo.mDumpTids;
        if (arrayList == null || arrayList.size() <= 0) {
            sb2 = null;
        } else {
            sb2 = new StringBuilder();
            Iterator<Integer> it = customLogInfo.mDumpTids.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().intValue());
                sb2.append(" ");
            }
        }
        long j10 = customLogInfo.mAddHeader ? 1L : 0L;
        if (customLogInfo.mAddFooter) {
            j10 |= 2;
        }
        if (customLogInfo.mAddLogcat) {
            j10 |= 4;
        }
        if (customLogInfo.mAddThreadsDump) {
            j10 |= 8;
        }
        if (customLogInfo.mAddBuildId) {
            j10 |= 16;
        }
        if (customLogInfo.mUploadNow) {
            j10 |= 32;
        }
        return C11742e.m64234a(customLogInfo.mData, customLogInfo.mLogType, j10, customLogInfo.mDumpFiles, customLogInfo.mCallbacks, customLogInfo.mCachedInfos, sb2 != null ? sb2.toString() : null);
    }

    public boolean generateTraces(String str, long j10) {
        if (m64320a("generateTraces")) {
            return false;
        }
        if (C11739b.f66572d) {
            return JNIBridge.nativeCmd(12, j10, str, null) == 1;
        }
        C11730a.m63971d("crashsdk", "Crash so is not loaded!");
        return false;
    }

    public String getCrashLogUploadUrl() {
        if (m64320a("getCrashLogUploadUrl")) {
            return null;
        }
        return C11742e.m64286k();
    }

    public ParcelFileDescriptor getHostFd() {
        return C11742e.m64184E();
    }

    public ParcelFileDescriptor getIsolatedHostFd() {
        return C11742e.m64184E();
    }

    public int getLastExitType() {
        if (m64320a("getLastExitType")) {
            return 1;
        }
        return C11739b.m64103I();
    }

    public int getLastExitTypeEx() {
        if (m64320a("getLastExitTypeEx")) {
            return 1;
        }
        return C11739b.m64104J();
    }

    public Throwable getUncaughtException() {
        return C11742e.m64306v();
    }

    public int getUnexpReason() {
        if (m64320a("getUnexpReason")) {
            return 100;
        }
        return C11742e.m64307w();
    }

    public void onExit() {
        C11739b.m64164w();
    }

    public boolean registerCallback(int i10, ValueCallback<Bundle> valueCallback) {
        valueCallback.getClass();
        if (i10 == 1) {
            return C11741d.m64176a(valueCallback);
        }
        if (i10 == 2) {
            return C11741d.m64178c(valueCallback);
        }
        if (i10 == 3) {
            return C11741d.m64179d(valueCallback);
        }
        if (i10 == 4) {
            return C11741d.m64177b(valueCallback);
        }
        C3091e0.m13616a("Unknown event type: ", i10);
        return false;
    }

    public int registerInfoCallback(String str, int i10, Callable<String> callable) {
        if (str == null || callable == null) {
            throw null;
        }
        if ((1048849 & i10) == 0) {
            return 0;
        }
        return C11729a.m63931a(str, i10, callable, 0L, 0);
    }

    public int registerThread(int i10, String str) {
        return C11729a.m63929a(i10, str);
    }

    public int reportCrashStats(boolean z10) {
        if (m64320a("reportCrashStats")) {
            return 0;
        }
        if (C11744g.m64369P()) {
            C11730a.m63965a("CrashApi::reportCrashStats. currentProcessOnly: " + z10);
        }
        C11742e.m64261d(z10);
        return C11742e.m64265e(z10);
    }

    public int resetCrashStats(boolean z10) {
        if (m64320a("resetCrashStats")) {
            return 0;
        }
        if (C11744g.m64369P()) {
            C11730a.m63965a("CrashApi::resetCrashStats. currentProcessOnly: " + z10);
        }
        return C11742e.m64270f(z10);
    }

    public void setForeground(boolean z10) {
        C11739b.m64138b(z10);
    }

    public boolean setHostFd(ParcelFileDescriptor parcelFileDescriptor) {
        return C11742e.m64229a(parcelFileDescriptor);
    }

    public boolean setIsolatedHostFd(ParcelFileDescriptor parcelFileDescriptor) {
        return C11742e.m64229a(parcelFileDescriptor);
    }

    public void setNewInstall() {
        if (m64320a("setNewInstall")) {
            return;
        }
        C11739b.m64163v();
    }

    public int updateCustomInfo(Bundle bundle) {
        bundle.getClass();
        return updateCustomInfo(C11744g.m64380a((CustomInfo) null, bundle));
    }

    public boolean updateUnexpInfo() {
        if (m64320a("updateUnexpInfo")) {
            return false;
        }
        return C11729a.m63944a(true);
    }

    public void updateVersionInfo(Bundle bundle) {
        bundle.getClass();
        updateVersionInfo(C11744g.m64381a(bundle));
    }

    public void uploadCrashLogs() {
        if (m64320a("uploadCrashLogs")) {
            return;
        }
        C11742e.m64235a(false, true);
    }

    public void updateVersionInfo(VersionInfo versionInfo) {
        versionInfo.getClass();
        C11744g.m64386a(versionInfo);
    }

    public int updateCustomInfo(CustomInfo customInfo) {
        customInfo.getClass();
        return C11744g.m64394b(customInfo);
    }

    public int registerInfoCallback(String str, int i10) {
        str.getClass();
        if ((1048849 & i10) == 0) {
            return 0;
        }
        return C11729a.m63931a(str, i10, null, 0L, 0);
    }

    /* JADX INFO: renamed from: a */
    private static void m64318a(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient) {
        C11741d.m64172a(iCrashClient);
        C11744g.m64385a(customInfo, versionInfo);
        if (C11739b.m64106L()) {
            return;
        }
        C11742e.m64296p();
        C11742e.m64217a(context);
        C11742e.m64242b(context);
    }

    public int addDumpFile(DumpFileInfo dumpFileInfo) {
        String str;
        dumpFileInfo.getClass();
        String str2 = dumpFileInfo.mCategory;
        if (str2 != null && (str = dumpFileInfo.mFileTobeDump) != null) {
            int i10 = dumpFileInfo.mLogType;
            if ((1048849 & i10) == 0) {
                return 0;
            }
            return C11729a.m63932a(str2, str, dumpFileInfo.mIsEncrypted, dumpFileInfo.mWriteCategory, i10, dumpFileInfo.mDeleteAfterDump);
        }
        throw null;
    }

    /* JADX INFO: renamed from: a */
    private static void m64317a() {
        if (C11739b.f66558a) {
            C11730a.m63968b("Has enabled java log!");
            return;
        }
        C11742e.m64303s();
        C11742e.m64294o();
        C11739b.f66558a = true;
    }

    /* JADX INFO: renamed from: b */
    private static void m64322b(Context context) {
        try {
            if (f66677d) {
                return;
            }
            C11736g.m64015a(context);
            C11729a.f66452a = context.getPackageName();
            f66677d = true;
        } catch (Throwable th2) {
            m64319a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m64319a(Throwable th2) {
        new C11742e().m64311a(Thread.currentThread(), th2, true);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m64320a(String str) {
        if (!C11739b.m64106L()) {
            return false;
        }
        C11730a.m63971d("crashsdk", "Can not call '" + str + "' in isolated process!");
        return true;
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z10, Bundle bundle) {
        return createInstanceEx(context, str, z10, bundle, null);
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z10) {
        return createInstanceEx(context, str, z10, null);
    }

    public boolean generateCustomLog(StringBuffer stringBuffer, String str, Bundle bundle) {
        CustomLogInfo customLogInfo = new CustomLogInfo(stringBuffer, str);
        if (bundle != null) {
            customLogInfo.mAddHeader = bundle.getBoolean("mAddHeader", customLogInfo.mAddHeader);
            customLogInfo.mAddFooter = bundle.getBoolean("mAddFooter", customLogInfo.mAddFooter);
            customLogInfo.mAddLogcat = bundle.getBoolean("mAddLogcat", customLogInfo.mAddLogcat);
            customLogInfo.mUploadNow = bundle.getBoolean("mUploadNow", customLogInfo.mUploadNow);
            customLogInfo.mAddThreadsDump = bundle.getBoolean("mAddThreadsDump", customLogInfo.mAddThreadsDump);
            customLogInfo.mAddBuildId = bundle.getBoolean("mAddBuildId", customLogInfo.mAddBuildId);
            customLogInfo.mDumpFiles = bundle.getStringArrayList("mDumpFiles");
            customLogInfo.mCallbacks = bundle.getStringArrayList("mCallbacks");
            customLogInfo.mCachedInfos = bundle.getStringArrayList("mCachedInfos");
            customLogInfo.mDumpTids = bundle.getIntegerArrayList("mDumpTids");
        }
        return generateCustomLog(customLogInfo);
    }
}
