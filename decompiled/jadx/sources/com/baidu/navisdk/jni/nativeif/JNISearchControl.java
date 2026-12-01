package com.baidu.navisdk.jni.nativeif;

import android.os.Bundle;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import com.baidu.navisdk.model.datastruct.C4904j;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.offlinedata.BNOfflineDataManager;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class JNISearchControl implements JNISearchConst {
    public static JNISearchControl sInstance = new JNISearchControl();

    private JNISearchControl() {
    }

    private JNISearchInterface getSearchInterface() {
        return DefaultJniNavControl.sInstance.getSearchInterface();
    }

    public int clearBkgCache() {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.clearBkgCache();
    }

    public int clearFavPoiCache() {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.clearFavPoiCache();
    }

    public int clearPoiCache() {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.clearPoiCache();
    }

    public int getChildDistrict(int i10, ArrayList<Bundle> arrayList) {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.getChildDistrict(i10, arrayList);
    }

    public int getChildDistrictAndParse(int i10, ArrayList<C4904j> arrayList) {
        if (arrayList == null) {
            return -1;
        }
        ArrayList<Bundle> arrayList2 = new ArrayList<>();
        if (sInstance.getChildDistrict(i10, arrayList2) != 0) {
            return -3;
        }
        int size = arrayList2.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            C4904j districtBundle = parseDistrictBundle(arrayList2.get(i12));
            if (districtBundle != null) {
                arrayList.add(districtBundle);
                i11++;
            }
        }
        return i11;
    }

    public int getCompDistrictId(int i10) {
        if (i10 == -1) {
            return i10;
        }
        C4904j districtById = sInstance.getDistrictById(i10);
        if (districtById == null) {
            districtById = new C4904j();
            districtById.f23348b = i10;
        }
        int i11 = districtById.f23348b;
        int i12 = districtById.f23347a;
        if (i12 == 3) {
            C4904j parentDistrict = sInstance.getParentDistrict(i11);
            if (parentDistrict != null && parentDistrict.f23347a == 2) {
                i11 = ((parentDistrict.f23348b << 16) & (-65536)) | (districtById.f23348b & 65535);
            }
        } else if (i12 == 2) {
            i11 = (i11 << 16) & (-65536);
        }
        LogUtil.m37974e("", "compDistrictId: " + i11);
        return i11;
    }

    public C4904j getDistrictById(int i10) {
        Bundle bundle = new Bundle();
        try {
            if (sInstance.getDistrictInfoById(i10, bundle) != 0) {
                return null;
            }
            return parseDistrictBundle(bundle);
        } catch (Throwable unused) {
            return null;
        }
    }

    public C4904j getDistrictByPoint(GeoPoint geoPoint, int i10) {
        if (geoPoint == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("CenterX", geoPoint.getLongitudeE6());
        bundle.putInt("CenterY", geoPoint.getLatitudeE6());
        Bundle bundle2 = new Bundle();
        try {
            if (sInstance.getDistrictInfoByPoint(bundle, bundle2) != 0) {
                return null;
            }
            return parseDistrictBundle(bundle2);
        } catch (Throwable unused) {
            return null;
        }
    }

    public int getDistrictInfoById(int i10, Bundle bundle) {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.getDistrictInfoById(i10, bundle);
    }

    public int getDistrictInfoByPoint(Bundle bundle, Bundle bundle2) {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.getDistrictInfoByPoint(bundle, bundle2);
    }

    public C4904j[] getDistrictsByPoint(GeoPoint geoPoint) {
        C4904j c4904j;
        C4904j[] c4904jArr = new C4904j[2];
        if (geoPoint != null) {
            if (BNOfflineDataManager.getInstance().isProvinceDataDownload(0)) {
                C4904j districtByPoint = sInstance.getDistrictByPoint(geoPoint, 0);
                c4904jArr[0] = districtByPoint;
                if (districtByPoint != null) {
                    int i10 = districtByPoint.f23347a;
                    if (i10 <= 2) {
                        c4904jArr[0] = null;
                    } else if (i10 == 4) {
                        C4904j parentDistrict = getParentDistrict(districtByPoint.f23348b, 0);
                        if (parentDistrict == null || parentDistrict.f23347a != 3) {
                            c4904jArr[0] = null;
                        } else {
                            c4904jArr[0] = parentDistrict;
                            c4904jArr[1] = getParentDistrict(parentDistrict.f23348b, 0);
                        }
                    } else {
                        C4904j parentDistrict2 = getParentDistrict(districtByPoint.f23348b, 0);
                        c4904jArr[1] = parentDistrict2;
                        if (parentDistrict2 != null && parentDistrict2.f23347a != 2) {
                            c4904jArr[1] = null;
                        }
                    }
                }
            }
            if (C7259d0.m38033a(C4665a.m20958c().m20959a())) {
                if (c4904jArr[0] == null) {
                    c4904jArr[0] = sInstance.getDistrictByPoint(geoPoint, 1);
                    LogUtil.m37974e("", "get online, district: " + c4904jArr[0]);
                    C4904j c4904j2 = c4904jArr[0];
                    if (c4904j2 != null && c4904j2.f23347a == 3) {
                        c4904jArr[1] = getParentDistrict(c4904j2.f23348b, 1);
                        LogUtil.m37974e("", "get online, parent district: " + c4904jArr[1]);
                    }
                }
                if (c4904jArr[1] == null && (c4904j = c4904jArr[0]) != null) {
                    c4904jArr[1] = getParentDistrict(c4904j.f23348b, 1);
                }
            }
        }
        return c4904jArr;
    }

    public int getNearestPoiByPoint(Bundle bundle, Bundle bundle2) {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.getNearestPoiByPoint(bundle, bundle2);
    }

    public int getNetMode() {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.getNetMode();
    }

    public int getNetModeOfLastResult() {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.getNetModeOfLastResult();
    }

    public C4904j getParentDistrict(int i10) {
        try {
            Bundle bundle = new Bundle();
            if (sInstance.getParentDistrict(i10, bundle) != 0) {
                return null;
            }
            return parseDistrictBundle(bundle);
        } catch (Throwable unused) {
            return null;
        }
    }

    public C4904j getTopDistrict() {
        try {
            Bundle bundle = new Bundle();
            if (sInstance.getTopDistrict(bundle) != 0) {
                return null;
            }
            return parseDistrictBundle(bundle);
        } catch (Throwable unused) {
            return null;
        }
    }

    public C4904j parseDistrictBundle(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        C4904j c4904j = new C4904j();
        c4904j.f23347a = bundle.getInt("Type", -1);
        c4904j.f23348b = bundle.getInt("Id", 0);
        c4904j.f23350d = bundle.getInt("CityId", -1);
        c4904j.f23351e = bundle.getInt("ProvinceId", -1);
        c4904j.f23349c = bundle.getString("Name");
        new GeoPoint(bundle.getInt("CenterX", 0), bundle.getInt("CenterY", 0));
        bundle.getInt("ChildCount", 0);
        return c4904j;
    }

    public C4918x parsePoiBundle(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        C4918x c4918x = new C4918x();
        c4918x.f23485e = C7283p0.m38230e(bundle.getString("Name"));
        c4918x.f23488h = bundle.getInt(JNISearchConst.JNI_UN_CUR_POS_DISTANCE);
        c4918x.f23487g = C7283p0.m38230e(bundle.getString(JNISearchConst.JNI_ADDRESS));
        c4918x.f23489i = bundle.getString(JNISearchConst.JNI_PHONE);
        c4918x.f23490j = new GeoPoint(bundle.getInt(JNISearchConst.JNI_GUIDE_LONGITUDE, 0), bundle.getInt(JNISearchConst.JNI_GUIDE_LATITUDE, 0));
        c4918x.f23491k = new GeoPoint(bundle.getInt(JNISearchConst.JNI_VIEW_LONGITUDE, 0), bundle.getInt(JNISearchConst.JNI_VIEW_LATITUDE, 0));
        c4918x.f23492l = bundle.getInt("DistrictId", 0);
        c4918x.f23493m = bundle.getInt("Type", 0);
        String string = bundle.getString(JNISearchConst.JNI_STREET_ID);
        c4918x.f23494n = string;
        if (string != null && string.length() <= 0) {
            c4918x.f23494n = null;
        }
        c4918x.f23495o = bundle.getInt("Id", 0);
        if (bundle.containsKey(JNISearchConst.JNI_POI_ORIGIN_UID)) {
            c4918x.f23496p = bundle.getString(JNISearchConst.JNI_POI_ORIGIN_UID);
        }
        c4918x.f23497q = bundle.getInt(JNISearchConst.JNI_WEIGHT, 0);
        c4918x.f23499s = bundle.getInt(JNISearchConst.JNI_POI_BRAND_ID, 0);
        c4918x.f23500t = bundle.getString(JNISearchConst.JNI_POI_TAG, "");
        c4918x.f23501u = bundle.getString(JNISearchConst.JNI_ROUTE_COST, "");
        c4918x.f23505y = bundle.getString(JNISearchConst.JNI_SHOP_OPEN_TIME, "");
        c4918x.f23504x = bundle.getInt(JNISearchConst.JNI_SHOP_OPEN_TIME_COLOR, 1);
        c4918x.f23478A = bundle.getString(JNISearchConst.JNI_STD_TAG_INFO, "");
        return c4918x;
    }

    public int searchByCircle(Bundle bundle, ArrayList<Bundle> arrayList) {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.searchByCircle(bundle, arrayList);
    }

    public int searchByCircleWithPager(Bundle bundle, ArrayList<Bundle> arrayList) {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.searchByCircleWithPager(bundle, arrayList);
    }

    public int searchByKeyInRouteWithPager(Bundle bundle, Bundle bundle2, ArrayList<Bundle> arrayList) {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.searchByKeyInRouteWithPager(bundle, bundle2, arrayList);
    }

    public int searchByNameWithPager(Bundle bundle, ArrayList<Bundle> arrayList) {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.searchByNameWithPager(bundle, arrayList);
    }

    public int setNetMode(int i10) {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.setNetMode(i10);
    }

    public int updateBkgCache(ArrayList<Bundle> arrayList, int i10, int i11, int i12) {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.updateBkgCache(arrayList, i10, i11, i12);
    }

    public boolean updateBkgPoiCache(GeoPoint geoPoint, boolean z10, int i10) {
        if (geoPoint == null) {
            return false;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("Id", 0);
            bundle.putString("Name", JNISearchConst.LAYER_POI);
            bundle.putInt(JNISearchConst.JNI_LONGITUDE, geoPoint.getLongitudeE6());
            bundle.putInt("Latitude", geoPoint.getLatitudeE6());
            bundle.putBoolean(JNISearchConst.JNI_IS_MADIAN, z10);
            bundle.putInt(JNISearchConst.JNI_FOCUS_INDEX, i10);
            return sInstance.updatePoiCache(bundle) == 0;
        } catch (Throwable unused) {
        }
    }

    public boolean updatePoiCache(GeoPoint geoPoint) {
        if (geoPoint == null) {
            return false;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("Id", 0);
            bundle.putString("Name", JNISearchConst.LAYER_POI);
            bundle.putInt(JNISearchConst.JNI_LONGITUDE, geoPoint.getLongitudeE6());
            bundle.putInt("Latitude", geoPoint.getLatitudeE6());
            return sInstance.updatePoiCache(bundle) == 0;
        } catch (Throwable unused) {
        }
    }

    public int updatePoiCacheWithList(ArrayList<Bundle> arrayList) {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.updatePoiCacheWithList(arrayList);
    }

    public int getTopDistrict(Bundle bundle) {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.getTopDistrict(bundle);
    }

    public int getParentDistrict(int i10, Bundle bundle) {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.getParentDistrict(i10, bundle);
    }

    public C4904j getParentDistrict(int i10, int i11) {
        try {
            Bundle bundle = new Bundle();
            if (sInstance.getParentDistrict(i10, bundle) != 0) {
                return null;
            }
            return parseDistrictBundle(bundle);
        } catch (Throwable unused) {
            return null;
        }
    }

    public int updatePoiCache(Bundle bundle) {
        JNISearchInterface searchInterface = getSearchInterface();
        if (searchInterface == null) {
            return -1;
        }
        return searchInterface.updatePoiCache(bundle);
    }

    public int getCompDistrictId(C4904j c4904j) {
        int i10 = c4904j.f23348b;
        int i11 = c4904j.f23347a;
        if (i11 == 3) {
            int i12 = c4904j.f23351e;
            if (i12 == -1) {
                C4904j parentDistrict = sInstance.getParentDistrict(i10);
                if (parentDistrict != null && parentDistrict.f23347a == 2) {
                    i10 = ((parentDistrict.f23348b << 16) & (-65536)) | (c4904j.f23348b & 65535);
                }
            } else {
                i10 = (i10 & 65535) | ((i12 << 16) & (-65536));
            }
        } else if (i11 == 2) {
            i10 = (i10 << 16) & (-65536);
        }
        LogUtil.m37974e("", "compDistrictId: " + i10);
        return i10;
    }
}
