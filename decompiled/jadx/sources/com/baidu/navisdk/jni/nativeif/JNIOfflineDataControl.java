package com.baidu.navisdk.jni.nativeif;

import android.os.Bundle;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;

/* JADX INFO: loaded from: classes2.dex */
public class JNIOfflineDataControl {

    public static class LazyHolder {
        private static JNIOfflineDataControl sInstance = new JNIOfflineDataControl();

        private LazyHolder() {
        }
    }

    private JNIOfflineDataControl() {
        DefaultJniNavControl.sInstance.initSubSystem(3);
    }

    public static JNIOfflineDataControl getInstance() {
        return LazyHolder.sInstance;
    }

    private JNIOfflineDataInterface getOfflineInterface() {
        return DefaultJniNavControl.sInstance.getOfflineDataInterface();
    }

    public int cancelUpdateData(int i10) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return -1;
        }
        return offlineInterface.cancelUpdateData(i10);
    }

    public boolean checkCitySpeakDataDownload(int i10, int i11) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return false;
        }
        return offlineInterface.checkCitySpeakDataDownload(i10, i11);
    }

    public boolean checkNewVer(Bundle bundle, int[] iArr) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return false;
        }
        return offlineInterface.checkNewVer(bundle, iArr);
    }

    public int checkVer(int[] iArr, int[] iArr2) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return -1;
        }
        return offlineInterface.checkVer(iArr, iArr2);
    }

    public boolean copyProvinceMapData(int i10) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return false;
        }
        return offlineInterface.copyProvinceMapData(i10);
    }

    public int downLoadAppData() {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return -1;
        }
        return offlineInterface.downLoadAppData();
    }

    public int downLoadCityMapData(int i10) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return -1;
        }
        return offlineInterface.downLoadCityMapData(i10);
    }

    public int downloadData(int i10) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return -1;
        }
        return offlineInterface.downloadData(i10);
    }

    public int downloadDataRequest(int i10) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return -1;
        }
        return offlineInterface.downloadDataRequest(i10);
    }

    public int getI18nItemTable(int i10, Bundle[] bundleArr) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return -1;
        }
        return offlineInterface.getI18nItemTable(i10, bundleArr);
    }

    public int getItemTable(int i10, Bundle[] bundleArr) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return -1;
        }
        return offlineInterface.getItemTable(i10, bundleArr);
    }

    public int getProvinceMapFileId(int i10, int[] iArr, int[] iArr2) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return -1;
        }
        return offlineInterface.getProvinceMapFileId(i10, iArr, iArr2);
    }

    public boolean getUpdatedInfo(int i10, Bundle bundle) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return false;
        }
        return offlineInterface.getUpdatedInfo(i10, bundle);
    }

    public int pauseAppDataDownLoad() {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return -1;
        }
        return offlineInterface.pauseAppDataDownLoad();
    }

    public boolean releaseGlobal() {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return false;
        }
        return offlineInterface.releaseGlobal();
    }

    public int removeAppData() {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return -1;
        }
        return offlineInterface.removeAppData();
    }

    public int removeDownloadData(int i10) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return -1;
        }
        return offlineInterface.removeDownloadData(i10);
    }

    public boolean renameProvinceData(int i10) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return false;
        }
        return offlineInterface.renameProvinceData(i10);
    }

    public int suspendDownloadData(int i10) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return -1;
        }
        return offlineInterface.suspendDownloadData(i10);
    }

    public int updateData(int i10) {
        JNIOfflineDataInterface offlineInterface = getOfflineInterface();
        if (offlineInterface == null) {
            return -1;
        }
        return offlineInterface.updateData(i10);
    }
}
