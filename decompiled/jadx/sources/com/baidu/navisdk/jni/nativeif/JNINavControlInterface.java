package com.baidu.navisdk.jni.nativeif;

import android.os.Bundle;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public final class JNINavControlInterface {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "JniNavInitInterface";
    private JNICloudDataInterface cloudDataInterface;
    private JNIGuidanceInterface guidanceInterface;
    private JNIIdssInterface idssInterface;
    private int initState = -1;
    private long jniEngineAddr;
    private JNIMapInterface mapInterface;
    private JNIOfflineDataInterface offlineDataInterface;
    private JNISDKMap sdkMapInterface;
    private JNISearchInterface searchInterface;
    private JNIStatisticsInterface statisticsInterface;
    private JNITrajectoryInterface trajectoryInterface;

    public interface GetConfigType {
        public static final int CORE_STATISTIC = 3;
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int Invalid = 0;
        public static final int LIMIT_FRAME = 2;
        public static final int POLYPHONE = 1;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int CORE_STATISTIC = 3;
            public static final int Invalid = 0;
            public static final int LIMIT_FRAME = 2;
            public static final int POLYPHONE = 1;

            private Companion() {
            }
        }
    }

    public interface LogPathType {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int INIT_LOG = 0;
        public static final int RP_LOG = 1;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int INIT_LOG = 0;
            public static final int RP_LOG = 1;

            private Companion() {
            }
        }
    }

    public interface RetEnum {
        public static final int ACTIVATE_FAIL = 2;
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int DATA_FORMAT_ERROR = 3;
        public static final int FAIL = 1;
        public static final int INVALID = -1;
        public static final int SUCCESS = 0;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int ACTIVATE_FAIL = 2;
            public static final int DATA_FORMAT_ERROR = 3;
            public static final int FAIL = 1;
            public static final int INVALID = -1;
            public static final int SUCCESS = 0;

            private Companion() {
            }
        }
    }

    private final void createInterfaces(Bundle bundle) {
        long j10 = bundle.getLong("jni_nav_engine_addr", 0L);
        this.jniEngineAddr = j10;
        if (j10 == 0) {
            return;
        }
        this.mapInterface = new JNIMapInterface(j10);
        this.guidanceInterface = new JNIGuidanceInterface(this.jniEngineAddr);
        this.idssInterface = new JNIIdssInterface(this.jniEngineAddr);
        this.trajectoryInterface = new JNITrajectoryInterface(this.jniEngineAddr);
        this.offlineDataInterface = new JNIOfflineDataInterface(this.jniEngineAddr);
        this.searchInterface = new JNISearchInterface(this.jniEngineAddr);
        this.cloudDataInterface = new JNICloudDataInterface(this.jniEngineAddr);
        this.statisticsInterface = new JNIStatisticsInterface(this.jniEngineAddr);
        this.sdkMapInterface = new JNISDKMap(this.jniEngineAddr);
    }

    private final void destroyInterfaces() {
        this.jniEngineAddr = 0L;
        this.mapInterface = null;
        this.guidanceInterface = null;
        this.cloudDataInterface = null;
        this.trajectoryInterface = null;
        this.offlineDataInterface = null;
        this.searchInterface = null;
        this.idssInterface = null;
        this.statisticsInterface = null;
        this.sdkMapInterface = null;
    }

    private final native boolean getABTestResultById(long j10, int i10, Bundle bundle);

    private final native boolean getConfigParamFromEngine(long j10, int i10, Bundle bundle);

    private final native String getIPByHost(long j10, String str);

    private final native String getInitLogPath(long j10, int i10);

    private final native int initNaviManager(Object obj, Bundle bundle);

    private final native void initNaviStatistics(long j10, int i10);

    private final native int initSubSystem(long j10, int i10);

    private final native int reInitSearchEngine(long j10, int i10, Object obj);

    private final native int reloadNaviManager(long j10, int i10, String str);

    private final native boolean setABTestBuffer(long j10, String str);

    private final native int uninitNaviManager(long j10);

    private final native void uninitNaviStatistics(long j10);

    private final native void uninitSubSystem(long j10, int i10);

    private final native int updateAppSource(long j10, int i10);

    public final boolean getABTestResultById(int i10, Bundle bundle) {
        bundle.getClass();
        long j10 = this.jniEngineAddr;
        if (j10 == 0) {
            return false;
        }
        return getABTestResultById(j10, i10, bundle);
    }

    public final JNICloudDataInterface getCloudDataInterface() {
        return this.cloudDataInterface;
    }

    public final boolean getConfigParamFromEngine(int i10, Bundle bundle) {
        bundle.getClass();
        long j10 = this.jniEngineAddr;
        if (j10 == 0) {
            return false;
        }
        return getConfigParamFromEngine(j10, i10, bundle);
    }

    public final JNIGuidanceInterface getGuidanceInterface() {
        return this.guidanceInterface;
    }

    public final String getIPByHost(String str) {
        str.getClass();
        long j10 = this.jniEngineAddr;
        if (j10 == 0) {
            return null;
        }
        return getIPByHost(j10, str);
    }

    public final JNIIdssInterface getIdssInterface() {
        return this.idssInterface;
    }

    public final String getInitLogPath(int i10) {
        long j10 = this.jniEngineAddr;
        if (j10 == 0) {
            return null;
        }
        return getInitLogPath(j10, i10);
    }

    public final long getJniEngineAddr() {
        return this.jniEngineAddr;
    }

    public final JNIMapInterface getMapInterface() {
        return this.mapInterface;
    }

    public final JNIOfflineDataInterface getOfflineDataInterface() {
        return this.offlineDataInterface;
    }

    public final JNISDKMap getSdkMapInterface() {
        return this.sdkMapInterface;
    }

    public final JNISearchInterface getSearchInterface() {
        return this.searchInterface;
    }

    public final JNIStatisticsInterface getStatisticsInterface() {
        return this.statisticsInterface;
    }

    public final JNITrajectoryInterface getTrajectoryInterface() {
        return this.trajectoryInterface;
    }

    public final synchronized int init(Object obj) {
        try {
            obj.getClass();
            Bundle bundle = new Bundle();
            this.initState = initNaviManager(obj, bundle);
            EnumC7268i enumC7268i = EnumC7268i.F_BASE;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "int ret:" + this.initState + ", addrData:" + bundle);
            }
            if (this.initState == 0) {
                createInterfaces(bundle);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.initState;
    }

    public final void initNaviStatistics(int i10) {
        long j10 = this.jniEngineAddr;
        if (j10 == 0) {
            return;
        }
        initNaviStatistics(j10, i10);
    }

    public final int initSubSystem(int i10) {
        long j10 = this.jniEngineAddr;
        if (j10 == 0) {
            return 0;
        }
        return initSubSystem(j10, i10);
    }

    public final int reInitSearchEngine(int i10, Object obj) {
        obj.getClass();
        long j10 = this.jniEngineAddr;
        if (j10 == 0) {
            return 0;
        }
        return reInitSearchEngine(j10, i10, obj);
    }

    public final int reloadNaviManager(int i10, String str) {
        str.getClass();
        long j10 = this.jniEngineAddr;
        if (j10 == 0) {
            return 0;
        }
        return reloadNaviManager(j10, i10, str);
    }

    public final boolean setABTestBuffer(String str) {
        str.getClass();
        long j10 = this.jniEngineAddr;
        if (j10 == 0) {
            return false;
        }
        return setABTestBuffer(j10, str);
    }

    public final void setSdkMapInterface(JNISDKMap jNISDKMap) {
        this.sdkMapInterface = jNISDKMap;
    }

    public final void setStatisticsInterface(JNIStatisticsInterface jNIStatisticsInterface) {
        this.statisticsInterface = jNIStatisticsInterface;
    }

    public final synchronized int unInit() {
        int iUninitNaviManager;
        destroyInterfaces();
        iUninitNaviManager = uninitNaviManager(this.jniEngineAddr);
        this.initState = -1;
        EnumC7268i enumC7268i = EnumC7268i.F_BASE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "unInit ret:" + iUninitNaviManager);
        }
        return iUninitNaviManager;
    }

    public final void uninitNaviStatistics() {
        long j10 = this.jniEngineAddr;
        if (j10 == 0) {
            return;
        }
        uninitNaviStatistics(j10);
    }

    public final void uninitSubSystem(int i10) {
        long j10 = this.jniEngineAddr;
        if (j10 == 0) {
            return;
        }
        uninitSubSystem(j10, i10);
    }

    public final int updateAppSource(int i10) {
        long j10 = this.jniEngineAddr;
        if (j10 == 0) {
            return 0;
        }
        return updateAppSource(j10, i10);
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }
}
