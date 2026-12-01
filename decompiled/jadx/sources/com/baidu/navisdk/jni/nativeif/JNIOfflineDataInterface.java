package com.baidu.navisdk.jni.nativeif;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class JNIOfflineDataInterface extends JniInterface {
    public JNIOfflineDataInterface(long j10) {
        super(j10);
    }

    private final native int cancelUpdateData(long j10, int i10);

    private final native boolean checkCitySpeakDataDownload(long j10, int i10, int i11);

    private final native boolean checkNewVer(long j10, Bundle bundle, int[] iArr);

    private final native int checkVer(long j10, int[] iArr, int[] iArr2);

    private final native boolean copyProvinceMapData(long j10, int i10);

    private final native int downLoadAppData(long j10);

    private final native int downLoadCityMapData(long j10, int i10);

    private final native int downloadData(long j10, int i10);

    private final native int downloadDataRequest(long j10, int i10);

    private final native int getI18nItemTable(long j10, int i10, Bundle[] bundleArr);

    private final native int getItemTable(long j10, int i10, Bundle[] bundleArr);

    private final native int getProvinceMapFileId(long j10, int i10, int[] iArr, int[] iArr2);

    private final native boolean getUpdatedInfo(long j10, int i10, Bundle bundle);

    private final native int pauseAppDataDownLoad(long j10);

    private final native boolean releaseGlobal(long j10);

    private final native int removeAppData(long j10);

    private final native int removeDownloadData(long j10, int i10);

    private final native boolean renameProvinceData(long j10, int i10);

    private final native int suspendDownloadData(long j10, int i10);

    private final native int updateData(long j10, int i10);

    public final int cancelUpdateData(int i10) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return cancelUpdateData(getJniEngineAddr(), i10);
    }

    public final boolean checkCitySpeakDataDownload(int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return checkCitySpeakDataDownload(getJniEngineAddr(), i10, i11);
    }

    public final boolean checkNewVer(Bundle bundle, int[] iArr) {
        bundle.getClass();
        iArr.getClass();
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return checkNewVer(getJniEngineAddr(), bundle, iArr);
    }

    public final int checkVer(int[] iArr, int[] iArr2) {
        iArr.getClass();
        iArr2.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return checkVer(getJniEngineAddr(), iArr, iArr2);
    }

    public final boolean copyProvinceMapData(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return copyProvinceMapData(getJniEngineAddr(), i10);
    }

    public final int downLoadAppData() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return downLoadAppData(getJniEngineAddr());
    }

    public final int downLoadCityMapData(int i10) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return downLoadCityMapData(getJniEngineAddr(), i10);
    }

    public final int downloadData(int i10) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return downloadData(getJniEngineAddr(), i10);
    }

    public final int downloadDataRequest(int i10) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return downloadDataRequest(getJniEngineAddr(), i10);
    }

    public final int getI18nItemTable(int i10, Bundle[] bundleArr) {
        bundleArr.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getI18nItemTable(getJniEngineAddr(), i10, bundleArr);
    }

    public final int getItemTable(int i10, Bundle[] bundleArr) {
        bundleArr.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getItemTable(getJniEngineAddr(), i10, bundleArr);
    }

    public final int getProvinceMapFileId(int i10, int[] iArr, int[] iArr2) {
        iArr.getClass();
        iArr2.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getProvinceMapFileId(getJniEngineAddr(), i10, iArr, iArr2);
    }

    public final boolean getUpdatedInfo(int i10, Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getUpdatedInfo(getJniEngineAddr(), i10, bundle);
    }

    public final int pauseAppDataDownLoad() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return pauseAppDataDownLoad(getJniEngineAddr());
    }

    public final boolean releaseGlobal() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return releaseGlobal(getJniEngineAddr());
    }

    public final int removeAppData() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return removeAppData(getJniEngineAddr());
    }

    public final int removeDownloadData(int i10) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return removeDownloadData(getJniEngineAddr(), i10);
    }

    public final boolean renameProvinceData(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return renameProvinceData(getJniEngineAddr(), i10);
    }

    public final int suspendDownloadData(int i10) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return suspendDownloadData(getJniEngineAddr(), i10);
    }

    public final int updateData(int i10) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return updateData(getJniEngineAddr(), i10);
    }
}
