package com.baidu.navisdk.jni.nativeif;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class JNISearchInterface extends JniInterface {
    public JNISearchInterface(long j10) {
        super(j10);
    }

    private final native int clearBkgCache(long j10);

    private final native int clearFavPoiCache(long j10);

    private final native int clearPoiCache(long j10);

    private final native int getChildDistrict(long j10, int i10, ArrayList<Bundle> arrayList);

    private final native int getDistrictInfoById(long j10, int i10, Bundle bundle);

    private final native int getDistrictInfoByPoint(long j10, Bundle bundle, Bundle bundle2);

    private final native int getNearestPoiByPoint(long j10, Bundle bundle, Bundle bundle2);

    private final native int getNetMode(long j10);

    private final native int getNetModeOfLastResult(long j10);

    private final native int getParentDistrict(long j10, int i10, Bundle bundle);

    private final native int getTopDistrict(long j10, Bundle bundle);

    private final native int searchByCircle(long j10, Bundle bundle, ArrayList<Bundle> arrayList);

    private final native int searchByCircleWithPager(long j10, Bundle bundle, ArrayList<Bundle> arrayList);

    private final native int searchByKeyInRouteWithPager(long j10, Bundle bundle, Bundle bundle2, ArrayList<Bundle> arrayList);

    private final native int searchByNameWithPager(long j10, Bundle bundle, ArrayList<Bundle> arrayList);

    private final native int setNetMode(long j10, int i10);

    private final native int updateBkgCache(long j10, ArrayList<Bundle> arrayList, int i10, int i11, int i12);

    private final native int updatePoiCache(long j10, Bundle bundle);

    private final native int updatePoiCacheWithList(long j10, ArrayList<Bundle> arrayList);

    public final int clearBkgCache() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return clearBkgCache(getJniEngineAddr());
    }

    public final int clearFavPoiCache() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return clearFavPoiCache(getJniEngineAddr());
    }

    public final int clearPoiCache() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return clearPoiCache(getJniEngineAddr());
    }

    public final int getChildDistrict(int i10, ArrayList<Bundle> arrayList) {
        arrayList.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getChildDistrict(getJniEngineAddr(), i10, arrayList);
    }

    public final int getDistrictInfoById(int i10, Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getDistrictInfoById(getJniEngineAddr(), i10, bundle);
    }

    public final int getDistrictInfoByPoint(Bundle bundle, Bundle bundle2) {
        bundle2.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getDistrictInfoByPoint(getJniEngineAddr(), bundle, bundle2);
    }

    public final int getNearestPoiByPoint(Bundle bundle, Bundle bundle2) {
        bundle2.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getNearestPoiByPoint(getJniEngineAddr(), bundle, bundle2);
    }

    public final int getNetMode() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getNetMode(getJniEngineAddr());
    }

    public final int getNetModeOfLastResult() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getNetModeOfLastResult(getJniEngineAddr());
    }

    public final int getParentDistrict(int i10, Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getParentDistrict(getJniEngineAddr(), i10, bundle);
    }

    public final int getTopDistrict(Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getTopDistrict(getJniEngineAddr(), bundle);
    }

    public final int searchByCircle(Bundle bundle, ArrayList<Bundle> arrayList) {
        bundle.getClass();
        arrayList.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return searchByCircle(getJniEngineAddr(), bundle, arrayList);
    }

    public final int searchByCircleWithPager(Bundle bundle, ArrayList<Bundle> arrayList) {
        bundle.getClass();
        arrayList.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return searchByCircleWithPager(getJniEngineAddr(), bundle, arrayList);
    }

    public final int searchByKeyInRouteWithPager(Bundle bundle, Bundle bundle2, ArrayList<Bundle> arrayList) {
        bundle.getClass();
        bundle2.getClass();
        arrayList.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return searchByKeyInRouteWithPager(getJniEngineAddr(), bundle, bundle2, arrayList);
    }

    public final int searchByNameWithPager(Bundle bundle, ArrayList<Bundle> arrayList) {
        bundle.getClass();
        arrayList.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return searchByNameWithPager(getJniEngineAddr(), bundle, arrayList);
    }

    public final int setNetMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return setNetMode(getJniEngineAddr(), i10);
    }

    public final int updateBkgCache(ArrayList<Bundle> arrayList, int i10, int i11, int i12) {
        arrayList.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return updateBkgCache(getJniEngineAddr(), arrayList, i10, i11, i12);
    }

    public final int updatePoiCache(Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return updatePoiCache(getJniEngineAddr(), bundle);
    }

    public final int updatePoiCacheWithList(ArrayList<Bundle> arrayList) {
        arrayList.getClass();
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return updatePoiCacheWithList(getJniEngineAddr(), arrayList);
    }
}
