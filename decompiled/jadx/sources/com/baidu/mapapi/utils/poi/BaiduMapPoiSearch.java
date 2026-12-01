package com.baidu.mapapi.utils.poi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.utils.C3915a;
import com.baidu.mapapi.utils.OpenClientUtil;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.p057b.C3582i;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.platform.comapi.pano.C7682a;
import com.baidu.platform.comapi.pano.C7683b;
import com.baidu.platform.comapi.pano.PanoStateError;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduMapPoiSearch {

    /* JADX INFO: renamed from: a */
    private static boolean f19754a = true;

    /* JADX INFO: renamed from: com.baidu.mapapi.utils.poi.BaiduMapPoiSearch$b */
    public static /* synthetic */ class C3917b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f19756a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f19757b;

        static {
            int[] iArr = new int[HttpClient.HttpStateError.values().length];
            f19757b = iArr;
            try {
                iArr[HttpClient.HttpStateError.NETWORK_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19757b[HttpClient.HttpStateError.INNER_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[PanoStateError.values().length];
            f19756a = iArr2;
            try {
                iArr2[PanoStateError.PANO_UID_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19756a[PanoStateError.PANO_NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19756a[PanoStateError.PANO_NO_TOKEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19756a[PanoStateError.PANO_NO_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m17180a(PoiParaOption poiParaOption, Context context) {
        Uri uri = Uri.parse("https://api.map.baidu.com/place/detail?uid=" + poiParaOption.f19759a + "&output=html&src=" + context.getPackageName());
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setFlags(268435456);
        intent.setData(uri);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m17183b(String str, Context context) {
        if (str == null || str.length() == 0) {
            C3552j.m15396a("BDMapSDKException: pano id can not be null.");
            return;
        }
        if (context == null) {
            C3552j.m15396a("BDMapSDKException: context cannot be null.");
            return;
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/streetscape?panoid=");
        sb2.append(str);
        sb2.append("&pid=");
        sb2.append(str);
        sb2.append("&panotype=street&src=");
        sb2.append("sdk_[" + context.getPackageName() + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        } else {
            C3552j.m15396a("BDMapSDKException: BaiduMap app is not installed.");
        }
    }

    public static boolean dispatchPoiToBaiduMap(List<DispathcPoiData> list, Context context) throws Exception {
        if (list.isEmpty() || list.size() <= 0) {
            C3582i.m15514a("BDMapSDKException: dispatch poidata is null");
            return false;
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            return false;
        }
        if (baiduMapVersion >= 840) {
            return C3915a.m17150a(list, context, 6);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.4");
        return false;
    }

    public static void finish(Context context) {
        if (context != null) {
            C3915a.m17174j(context);
        }
    }

    public static void openBaiduMapPanoShow(String str, Context context) {
        new C7682a().m40941a(str, new C3916a(context));
    }

    public static boolean openBaiduMapPoiDetialsPage(PoiParaOption poiParaOption, Context context) {
        if (poiParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = poiParaOption.f19759a;
        if (str == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi uid can not be null.");
        }
        if (str.equals("")) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi uid can not be empty string.");
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f19754a) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m17180a(poiParaOption, context);
            return true;
        }
        if (baiduMapVersion >= 810) {
            return C3915a.m17148a(poiParaOption, context, 3);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
        if (!f19754a) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
        }
        m17180a(poiParaOption, context);
        return true;
    }

    public static boolean openBaiduMapPoiNearbySearch(PoiParaOption poiParaOption, Context context) {
        if (poiParaOption == null || context == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: para or context can not be null.");
        }
        String str = poiParaOption.f19760b;
        if (str == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi search key can not be null.");
        }
        LatLng latLng = poiParaOption.f19761c;
        if (latLng == null) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi search center can not be null.");
        }
        if (latLng.longitude == 0.0d || latLng.latitude == 0.0d) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi search center longitude or latitude can not be 0.");
        }
        if (poiParaOption.f19762d == 0) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi search radius larger than 0.");
        }
        if (str.equals("")) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: poi key can not be empty string");
        }
        int baiduMapVersion = OpenClientUtil.getBaiduMapVersion(context);
        if (baiduMapVersion == 0) {
            Log.e("baidumapsdk", "BaiduMap app is not installed.");
            if (!f19754a) {
                throw new IllegalPoiSearchArgumentException("BDMapSDKException: BaiduMap app is not installed.");
            }
            m17182b(poiParaOption, context);
            return true;
        }
        if (baiduMapVersion >= 810) {
            return C3915a.m17148a(poiParaOption, context, 4);
        }
        Log.e("baidumapsdk", "Baidumap app version is too lowl.Version is greater than 8.1");
        if (!f19754a) {
            throw new IllegalPoiSearchArgumentException("BDMapSDKException: Baidumap app version is too lowl.Version is greater than 8.1");
        }
        m17182b(poiParaOption, context);
        return true;
    }

    public static void setSupportWebPoi(boolean z10) {
        f19754a = z10;
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.utils.poi.BaiduMapPoiSearch$a */
    public static class C3916a implements C7682a.b<C7683b> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19755a;

        public C3916a(Context context) {
            this.f19755a = context;
        }

        @Override // com.baidu.platform.comapi.pano.C7682a.b
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo17185a(C7683b c7683b) {
            if (c7683b == null) {
                Log.d("baidumapsdk", "pano info is null");
                return;
            }
            int i10 = C3917b.f19756a[c7683b.m40942a().ordinal()];
            if (i10 == 1) {
                Log.d("baidumapsdk", "pano uid is error, please check param poi uid");
                return;
            }
            if (i10 == 2) {
                Log.d("baidumapsdk", "pano id not found for this poi point");
                return;
            }
            if (i10 == 3) {
                Log.d("baidumapsdk", "please check ak for permission");
                return;
            }
            if (i10 != 4) {
                return;
            }
            if (c7683b.m40945b() != 1) {
                Log.d("baidumapsdk", "this point do not support for pano show");
                return;
            }
            try {
                BaiduMapPoiSearch.m17183b(c7683b.m40946c(), this.f19755a);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        @Override // com.baidu.platform.comapi.pano.C7682a.b
        /* JADX INFO: renamed from: a */
        public void mo17184a(HttpClient.HttpStateError httpStateError) {
            int i10 = C3917b.f19757b[httpStateError.ordinal()];
            if (i10 == 1) {
                Log.d("baidumapsdk", "current network is not available");
            } else {
                if (i10 != 2) {
                    return;
                }
                Log.d("baidumapsdk", "network inner error, please check network");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m17182b(PoiParaOption poiParaOption, Context context) {
        StringBuilder sb2 = new StringBuilder("https://api.map.baidu.com/place/search?query=");
        sb2.append(poiParaOption.f19760b);
        sb2.append("&location=");
        LatLng latLngGcjToBaidu = poiParaOption.f19761c;
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            latLngGcjToBaidu = CoordTrans.gcjToBaidu(latLngGcjToBaidu);
        }
        sb2.append(latLngGcjToBaidu.latitude);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(latLngGcjToBaidu.longitude);
        sb2.append("&radius=");
        sb2.append(poiParaOption.f19762d);
        sb2.append("&output=html&src=");
        sb2.append(context.getPackageName());
        Uri uri = Uri.parse(sb2.toString());
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setFlags(268435456);
        intent.setData(uri);
        context.startActivity(intent);
    }
}
