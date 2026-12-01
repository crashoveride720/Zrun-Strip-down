package com.baidu.navisdk.jni.nativeif;

import android.graphics.Rect;
import android.os.Bundle;
import com.baidu.navisdk.comapi.trajectory.MileageInfo;
import com.baidu.navisdk.comapi.trajectory.NaviTrajectory;
import com.baidu.navisdk.comapi.trajectory.NaviTrajectoryGPSData;
import com.baidu.navisdk.comapi.trajectory.NaviTrajectoryStatusInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class JNITrajectoryInterface extends JniInterface {
    public JNITrajectoryInterface(long j10) {
        super(j10);
    }

    private final native int cancelSync(long j10);

    private final native boolean carNaviTrajectorySendPostRecord(long j10, String str, String str2, String str3, String str4);

    private final native void checkNaviDistForBusiness(long j10, String str, Bundle bundle);

    private final native int delete(long j10, String str);

    private final native int endRecord(long j10, String str, String str2, boolean z10, Bundle bundle);

    private final native int endRecordCarNavi(long j10, String str, String str2, boolean z10, Bundle bundle);

    private final native String eventIdEncode(long j10, long j11);

    private final native int getGpsListBound(long j10, String str, Rect rect);

    private final native int getLastSyncTime(long j10, String str, Bundle bundle);

    private final native int getMileageDataById(long j10, String str, MileageInfo mileageInfo);

    private final native int getNotSyncMileageByUser(long j10, String str, String str2, ArrayList<Bundle> arrayList);

    private final native void getPostParams(long j10, int i10, String str, Bundle bundle);

    private final native void getPostParamsForBdussUpdated(long j10, Bundle bundle, String str);

    private final native int getPostParamsForNavingUpload(long j10, String str, Bundle bundle);

    private final native boolean getTrackPostResultData(long j10, Bundle bundle);

    private final native String getTrajecotryFilePath(long j10, String str);

    private final native int getTrajectoryById(long j10, String str, NaviTrajectory naviTrajectory);

    private final native int getTrajectoryCnt(long j10, String str, String str2);

    private final native int getTrajectoryGPSListDirect(long j10, String str, ArrayList<NaviTrajectoryGPSData> arrayList);

    private final native long getTrajectoryLength(long j10, String str);

    private final native int getTrajectoryList(long j10, String str, String str2, ArrayList<NaviTrajectory> arrayList);

    private final native int getTrajectoryStatusById(long j10, String str, NaviTrajectoryStatusInfo naviTrajectoryStatusInfo);

    private final native int getUnSyncTrajectoryCnt(long j10, String str, String str2);

    private final native String getUrlParamsSign(long j10, String str);

    private final native String getUrlParamsSignRp(long j10, String str);

    private final native int logoutCleanUp(long j10);

    private final native int patchDelete(long j10, ArrayList<String> arrayList);

    private final native int recording(long j10, double d10, double d11, float f10, float f11, float f12, long j11, int i10, int i11, String str);

    private final native int recordingCarNavi(long j10, double d10, double d11, float f10, float f11, float f12, long j11, int i10);

    private final native int rename(long j10, String str, String str2);

    private final native int startRecord(long j10, String str, String str2, String str3, int i10, boolean z10, String str4, String str5, String str6);

    private final native int startRecordCarNavi(long j10, String str, String str2, String str3, int i10, boolean z10);

    private final native int startSync(long j10, String str, String str2);

    private final native boolean trajectoryVdrRecodingWithJson(long j10, String str);

    private final native int updateEndName(long j10, String str, String str2);

    private final native int updateStartName(long j10, String str, String str2);

    private final native void updateUserInfo(long j10, String str, String str2, int i10);

    public final int cancelSync() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return cancelSync(getJniEngineAddr());
    }

    public final boolean carNaviTrajectorySendPostRecord(String str, String str2, String str3, String str4) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return carNaviTrajectorySendPostRecord(getJniEngineAddr(), str, str2, str3, str4);
    }

    public final void checkNaviDistForBusiness(String str, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        checkNaviDistForBusiness(getJniEngineAddr(), str, bundle);
    }

    public final int delete(String str) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return delete(getJniEngineAddr(), str);
    }

    public final int endRecord(String str, String str2, boolean z10, Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return endRecord(getJniEngineAddr(), str, str2, z10, bundle);
    }

    public final int endRecordCarNavi(String str, String str2, boolean z10, Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return endRecordCarNavi(getJniEngineAddr(), str, str2, z10, bundle);
    }

    public final String eventIdEncode(long j10) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return eventIdEncode(getJniEngineAddr(), j10);
    }

    public final int getGpsListBound(String str, Rect rect) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getGpsListBound(getJniEngineAddr(), str, rect);
    }

    public final int getLastSyncTime(String str, Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getLastSyncTime(getJniEngineAddr(), str, bundle);
    }

    public final int getMileageDataById(String str, MileageInfo mileageInfo) {
        mileageInfo.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getMileageDataById(getJniEngineAddr(), str, mileageInfo);
    }

    public final int getNotSyncMileageByUser(String str, String str2, ArrayList<Bundle> arrayList) {
        arrayList.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getNotSyncMileageByUser(getJniEngineAddr(), str, str2, arrayList);
    }

    public final void getPostParams(int i10, String str, Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return;
        }
        getPostParams(getJniEngineAddr(), i10, str, bundle);
    }

    public final void getPostParamsForBdussUpdated(Bundle bundle, String str) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return;
        }
        getPostParamsForBdussUpdated(getJniEngineAddr(), bundle, str);
    }

    public final int getPostParamsForNavingUpload(String str, Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getPostParamsForNavingUpload(getJniEngineAddr(), str, bundle);
    }

    public final boolean getTrackPostResultData(Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getTrackPostResultData(getJniEngineAddr(), bundle);
    }

    public final String getTrajecotryFilePath(String str) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getTrajecotryFilePath(getJniEngineAddr(), str);
    }

    public final int getTrajectoryById(String str, NaviTrajectory naviTrajectory) {
        naviTrajectory.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getTrajectoryById(getJniEngineAddr(), str, naviTrajectory);
    }

    public final int getTrajectoryCnt(String str, String str2) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getTrajectoryCnt(getJniEngineAddr(), str, str2);
    }

    public final int getTrajectoryGPSListDirect(String str, ArrayList<NaviTrajectoryGPSData> arrayList) {
        arrayList.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getTrajectoryGPSListDirect(getJniEngineAddr(), str, arrayList);
    }

    public final long getTrajectoryLength(String str) {
        if (getJniEngineAddr() == 0) {
            return 0L;
        }
        return getTrajectoryLength(getJniEngineAddr(), str);
    }

    public final int getTrajectoryList(String str, String str2, ArrayList<NaviTrajectory> arrayList) {
        arrayList.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getTrajectoryList(getJniEngineAddr(), str, str2, arrayList);
    }

    public final int getTrajectoryStatusById(String str, NaviTrajectoryStatusInfo naviTrajectoryStatusInfo) {
        naviTrajectoryStatusInfo.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getTrajectoryStatusById(getJniEngineAddr(), str, naviTrajectoryStatusInfo);
    }

    public final int getUnSyncTrajectoryCnt(String str, String str2) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getUnSyncTrajectoryCnt(getJniEngineAddr(), str, str2);
    }

    public final String getUrlParamsSign(String str) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getUrlParamsSign(getJniEngineAddr(), str);
    }

    public final String getUrlParamsSignRp(String str) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getUrlParamsSignRp(getJniEngineAddr(), str);
    }

    public final int logoutCleanUp() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return logoutCleanUp(getJniEngineAddr());
    }

    public final int patchDelete(ArrayList<String> arrayList) {
        arrayList.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return patchDelete(getJniEngineAddr(), arrayList);
    }

    public final int recording(double d10, double d11, float f10, float f11, float f12, long j10, int i10, int i11, String str) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return recording(getJniEngineAddr(), d10, d11, f10, f11, f12, j10, i10, i11, str);
    }

    public final int recordingCarNavi(double d10, double d11, float f10, float f11, float f12, long j10, int i10) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return recordingCarNavi(getJniEngineAddr(), d10, d11, f10, f11, f12, j10, i10);
    }

    public final int rename(String str, String str2) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return rename(getJniEngineAddr(), str, str2);
    }

    public final int startRecord(String str, String str2, String str3, int i10, boolean z10, String str4, String str5, String str6) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return startRecord(getJniEngineAddr(), str, str2, str3, i10, z10, str4, str5, str6);
    }

    public final int startRecordCarNavi(String str, String str2, String str3, int i10, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return startRecordCarNavi(getJniEngineAddr(), str, str2, str3, i10, z10);
    }

    public final int startSync(String str, String str2) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return startSync(getJniEngineAddr(), str, str2);
    }

    public final boolean trajectoryVdrRecodingWithJson(String str) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return trajectoryVdrRecodingWithJson(getJniEngineAddr(), str);
    }

    public final int updateEndName(String str, String str2) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return updateEndName(getJniEngineAddr(), str, str2);
    }

    public final int updateStartName(String str, String str2) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return updateStartName(getJniEngineAddr(), str, str2);
    }

    public final void updateUserInfo(String str, String str2, int i10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        updateUserInfo(getJniEngineAddr(), str, str2, i10);
    }
}
