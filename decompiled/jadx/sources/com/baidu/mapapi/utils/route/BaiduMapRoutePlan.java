package com.baidu.mapapi.utils.route;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.navi.IllegalNaviArgumentException;
import com.baidu.mapapi.utils.C3915a;
import com.baidu.mapapi.utils.OpenClientUtil;
import com.baidu.mapapi.utils.poi.IllegalPoiSearchArgumentException;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduMapRoutePlan {

    /* JADX INFO: renamed from: a */
    private static boolean f19763a = true;

    /* JADX INFO: renamed from: a */
    private static void m17186a(RouteParaOption routeParaOption, Context context, int i10) {
        String str;
        String str2;
        String str3;
        StringBuilder sb2 = new StringBuilder("https://api.map.baidu.com/direction?origin=");
        LatLng latLngGcjToBaidu = routeParaOption.f19764a;
        CoordType coordType = SDKInitializer.getCoordType();
        CoordType coordType2 = CoordType.GCJ02;
        if (coordType == coordType2 && latLngGcjToBaidu != null) {
            latLngGcjToBaidu = CoordTrans.gcjToBaidu(latLngGcjToBaidu);
        }
        if (routeParaOption.f19764a != null && (str3 = routeParaOption.f19766c) != null && !str3.equals("") && latLngGcjToBaidu != null) {
            sb2.append("latlng:");
            sb2.append(latLngGcjToBaidu.latitude);
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append(latLngGcjToBaidu.longitude);
            sb2.append("|name:");
            sb2.append(routeParaOption.f19766c);
        } else if (routeParaOption.f19764a == null || latLngGcjToBaidu == null) {
            sb2.append(routeParaOption.f19766c);
        } else {
            sb2.append(latLngGcjToBaidu.latitude);
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append(latLngGcjToBaidu.longitude);
        }
        if (!TextUtils.isEmpty(routeParaOption.getStartPoiId())) {
            sb2.append("&origin_uid=");
            sb2.append(routeParaOption.getStartPoiId());
        }
        LatLng latLngGcjToBaidu2 = routeParaOption.f19765b;
        if (SDKInitializer.getCoordType() == coordType2 && latLngGcjToBaidu2 != null) {
            latLngGcjToBaidu2 = CoordTrans.gcjToBaidu(latLngGcjToBaidu2);
        }
        sb2.append("&destination=");
        if (routeParaOption.f19765b != null && (str2 = routeParaOption.f19767d) != null && !str2.equals("") && latLngGcjToBaidu2 != null) {
            sb2.append("latlng:");
            sb2.append(latLngGcjToBaidu2.latitude);
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append(latLngGcjToBaidu2.longitude);
            sb2.append("|name:");
            sb2.append(routeParaOption.f19767d);
        } else if (routeParaOption.f19765b == null || latLngGcjToBaidu2 == null) {
            sb2.append(routeParaOption.f19767d);
        } else {
            sb2.append(latLngGcjToBaidu2.latitude);
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append(latLngGcjToBaidu2.longitude);
        }
        if (!TextUtils.isEmpty(routeParaOption.getEndPoiId())) {
            sb2.append("&destination_uid=");
            sb2.append(routeParaOption.getEndPoiId());
        }
        if (i10 == 0) {
            str = "driving";
        } else if (i10 != 1) {
            str = i10 != 2 ? "" : "walking";
        } else {
            str = "transit";
        }
        sb2.append("&mode=");
        sb2.append(str);
        sb2.append("&region=");
        if (routeParaOption.getCityName() == null || routeParaOption.getCityName().equals("")) {
            sb2.append("全国");
        } else {
            sb2.append(routeParaOption.getCityName());
        }
        sb2.append("&output=html&src=");
        sb2.append(context.getPackageName());
        Uri uri = Uri.parse(sb2.toString());
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setFlags(268435456);
        intent.setData(uri);
        context.startActivity(intent);
    }

    public static void finish(Context context) {
        if (context != null) {
            C3915a.m17174j(context);
        }
    }

    public static boolean openBaiduMapDrivingRoute(RouteParaOption routeParaOption, Context context) {
        if (routeParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = routeParaOption.f19766c;
        if (str == null && routeParaOption.f19764a == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: startPoint and startName not all null.");
        }
        if (routeParaOption.f19767d == null && routeParaOption.f19765b == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: endPoint and endName not all null.");
        }
        if ((TextUtils.isEmpty(str) && routeParaOption.f19764a == null) || (TextUtils.isEmpty(routeParaOption.f19767d) && routeParaOption.f19765b == null)) {
            Log.e(BaiduMapRoutePlan.class.getName(), "poi startName or endName can not be empty string while pt is null");
            return false;
        }
        if (routeParaOption.f19771h == null) {
            routeParaOption.f19771h = RouteParaOption.EBusStrategyType.bus_recommend_way;
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f19763a) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m17186a(routeParaOption, context, 0);
            return true;
        }
        if (baiduMapVersion >= 810) {
            return C3915a.m17149a(routeParaOption, context, 0);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
        if (!f19763a) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
        }
        m17186a(routeParaOption, context, 0);
        return true;
    }

    public static boolean openBaiduMapNewEnergyRoute(RouteParaOption routeParaOption, Context context) {
        if (routeParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = routeParaOption.f19766c;
        if (str == null && routeParaOption.f19764a == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: startPoint and startName not all null.");
        }
        if (routeParaOption.f19767d == null && routeParaOption.f19765b == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: endPoint and endName not all null.");
        }
        if ((TextUtils.isEmpty(str) && routeParaOption.f19764a == null) || (TextUtils.isEmpty(routeParaOption.f19767d) && routeParaOption.f19765b == null)) {
            Log.e(BaiduMapRoutePlan.class.getName(), "poi startName or endName can not be empty string while pt is null");
            return false;
        }
        if (routeParaOption.f19771h == null) {
            routeParaOption.f19771h = RouteParaOption.EBusStrategyType.bus_recommend_way;
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f19763a) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m17186a(routeParaOption, context, 101);
            return true;
        }
        if (baiduMapVersion >= 810) {
            return C3915a.m17149a(routeParaOption, context, 101);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
        if (!f19763a) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
        }
        m17186a(routeParaOption, context, 101);
        return true;
    }

    public static boolean openBaiduMapTransitRoute(RouteParaOption routeParaOption, Context context) {
        if (routeParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = routeParaOption.f19766c;
        if (str == null && routeParaOption.f19764a == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: startPoint and startName not all null.");
        }
        if (routeParaOption.f19767d == null && routeParaOption.f19765b == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: endPoint and endName not all null.");
        }
        if ((TextUtils.isEmpty(str) && routeParaOption.f19764a == null) || (TextUtils.isEmpty(routeParaOption.f19767d) && routeParaOption.f19765b == null)) {
            Log.e(BaiduMapRoutePlan.class.getName(), "poi startName or endName can not be empty string while pt is null");
            return false;
        }
        if (routeParaOption.f19771h == null) {
            routeParaOption.f19771h = RouteParaOption.EBusStrategyType.bus_recommend_way;
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f19763a) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m17186a(routeParaOption, context, 1);
            return true;
        }
        if (baiduMapVersion >= 810) {
            return C3915a.m17149a(routeParaOption, context, 1);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
        if (!f19763a) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
        }
        m17186a(routeParaOption, context, 1);
        return true;
    }

    public static boolean openBaiduMapTruckRoute(RouteParaOption routeParaOption, Context context) {
        if (routeParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = routeParaOption.f19766c;
        if (str == null && routeParaOption.f19764a == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: startPoint and startName not all null.");
        }
        if (routeParaOption.f19767d == null && routeParaOption.f19765b == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: endPoint and endName not all null.");
        }
        if ((TextUtils.isEmpty(str) && routeParaOption.f19764a == null) || (TextUtils.isEmpty(routeParaOption.f19767d) && routeParaOption.f19765b == null)) {
            Log.e(BaiduMapRoutePlan.class.getName(), "poi startName or endName can not be empty string while pt is null");
            return false;
        }
        if (routeParaOption.f19771h == null) {
            routeParaOption.f19771h = RouteParaOption.EBusStrategyType.bus_recommend_way;
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f19763a) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m17186a(routeParaOption, context, 7);
            return true;
        }
        if (baiduMapVersion >= 810) {
            return C3915a.m17149a(routeParaOption, context, 102);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
        if (!f19763a) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
        }
        m17186a(routeParaOption, context, 7);
        return true;
    }

    public static boolean openBaiduMapWalkingRoute(RouteParaOption routeParaOption, Context context) {
        if (routeParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = routeParaOption.f19766c;
        if (str == null && routeParaOption.f19764a == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: startPoint and startName not all null.");
        }
        if (routeParaOption.f19767d == null && routeParaOption.f19765b == null) {
            throw new IllegalNaviArgumentException("BDMapSDKException: endPoint and endName not all null.");
        }
        if ((TextUtils.isEmpty(str) && routeParaOption.f19764a == null) || (TextUtils.isEmpty(routeParaOption.f19767d) && routeParaOption.f19765b == null)) {
            Log.e(BaiduMapRoutePlan.class.getName(), "poi startName or endName can not be empty string while pt is null");
            return false;
        }
        if (routeParaOption.f19771h == null) {
            routeParaOption.f19771h = RouteParaOption.EBusStrategyType.bus_recommend_way;
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f19763a) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m17186a(routeParaOption, context, 2);
            return true;
        }
        if (baiduMapVersion >= 810) {
            return C3915a.m17149a(routeParaOption, context, 2);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
        if (!f19763a) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
        }
        m17186a(routeParaOption, context, 2);
        return true;
    }

    public static void setSupportWebRoute(boolean z10) {
        f19763a = z10;
    }
}
