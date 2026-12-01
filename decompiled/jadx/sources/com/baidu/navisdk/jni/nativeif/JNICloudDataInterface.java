package com.baidu.navisdk.jni.nativeif;

import java.util.ArrayList;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes2.dex */
public final class JNICloudDataInterface extends JniInterface {
    private final ArrayList<CloudDataObserver> mObservers;

    public static final class CloudDataDataId {
        public static final int BRULE = 3003;
        public static final long DYNAMIC_NAVI_PANEL_UI = 1200;
        public static final int DYNA_UI = 3001;
        public static final int DYNA_UI_DATA = 3002;
        public static final CloudDataDataId INSTANCE = new CloudDataDataId();
        public static final long Invalid = 0;
        public static final long YELLOW_TIPS = 1000;

        private CloudDataDataId() {
        }

        public static /* synthetic */ void getDYNA_UI_DATA$annotations() {
        }
    }

    public static abstract class CloudDataObserver {

        /* JADX INFO: renamed from: id */
        private final long f22763id;

        public CloudDataObserver(long j10) {
            this.f22763id = j10;
        }

        public final long getId() {
            return this.f22763id;
        }

        public abstract void update(int i10, int i11, long j10);
    }

    public JNICloudDataInterface(long j10) {
        super(j10);
        this.mObservers = new ArrayList<>();
    }

    private final native boolean addObserver(long j10, long j11);

    private final native boolean clearCloudDataById(long j10, long[] jArr);

    private final native boolean deleteObserver(long j10, long j11);

    private final native byte[] getCloudDataPB(long j10, long[] jArr);

    private final native String getCloudFilePath(long j10, int i10);

    private final native void release(long j10);

    private final native boolean updateCloudConfig(long j10, int[] iArr);

    public final void addObserver(CloudDataObserver cloudDataObserver) {
        cloudDataObserver.getClass();
        synchronized (this.mObservers) {
            if (this.mObservers.contains(cloudDataObserver)) {
                return;
            }
            this.mObservers.add(cloudDataObserver);
            if (getJniEngineAddr() == 0) {
                return;
            }
            addObserver(cloudDataObserver.getId(), getJniEngineAddr());
        }
    }

    public final Boolean clearCloudDataById(long j10) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return Boolean.valueOf(clearCloudDataById(getJniEngineAddr(), new long[]{j10}));
    }

    public final void deleteObserver(CloudDataObserver cloudDataObserver) {
        cloudDataObserver.getClass();
        synchronized (this.mObservers) {
            int iIndexOf = this.mObservers.indexOf(cloudDataObserver);
            if (iIndexOf == -1) {
                return;
            }
            this.mObservers.remove(iIndexOf);
            if (getJniEngineAddr() == 0) {
                return;
            }
            deleteObserver(getJniEngineAddr(), cloudDataObserver.getId());
        }
    }

    public final void dispatch(int i10, int i11, long j10) {
        synchronized (this.mObservers) {
            try {
                for (int size = this.mObservers.size() - 1; size >= 0 && this.mObservers.get(size) != null && this.mObservers.get(size).getId() == j10; size--) {
                    this.mObservers.get(size).update(i10, i11, j10);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final byte[] getCloudDataPB(long j10) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getCloudDataPB(getJniEngineAddr(), new long[]{j10});
    }

    public final String getCloudFilePath(int i10) {
        return getJniEngineAddr() == 0 ? "" : getCloudFilePath(getJniEngineAddr(), i10);
    }

    public final boolean updateCloudConfig(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return updateCloudConfig(getJniEngineAddr(), new int[]{i10});
    }
}
