package com.baidu.mapapi.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.common.AppTools;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.navi.NaviParaOption;
import com.baidu.mapapi.navi.TruckNaviOption;
import com.baidu.mapapi.utils.poi.DispathcPoiData;
import com.baidu.mapapi.utils.poi.PoiParaOption;
import com.baidu.mapapi.utils.route.RouteParaOption;
import com.baidu.mapframework.open.aidl.IComOpenClient;
import com.baidu.mapframework.open.aidl.InterfaceC4062a;
import com.baidu.mapframework.open.aidl.InterfaceC4063b;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.verify.SignUtils;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.component.utils.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.mapapi.utils.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3915a {

    /* JADX INFO: renamed from: A */
    private static double f19710A = 0.0d;

    /* JADX INFO: renamed from: B */
    private static double f19711B = 0.0d;

    /* JADX INFO: renamed from: C */
    private static double f19712C = 0.0d;

    /* JADX INFO: renamed from: D */
    private static double f19713D = 0.0d;

    /* JADX INFO: renamed from: E */
    private static double f19714E = 0.0d;

    /* JADX INFO: renamed from: F */
    private static int f19715F = 0;

    /* JADX INFO: renamed from: G */
    private static boolean f19716G = false;

    /* JADX INFO: renamed from: H */
    private static String f19717H = null;

    /* JADX INFO: renamed from: I */
    private static int f19718I = 0;

    /* JADX INFO: renamed from: J */
    private static int f19719J = 0;

    /* JADX INFO: renamed from: K */
    private static int f19720K = 0;

    /* JADX INFO: renamed from: L */
    private static int f19721L = 0;

    /* JADX INFO: renamed from: M */
    private static int f19722M = 0;

    /* JADX INFO: renamed from: a */
    private static final String f19724a = "com.baidu.mapapi.utils.a";

    /* JADX INFO: renamed from: b */
    private static InterfaceC4062a f19725b = null;

    /* JADX INFO: renamed from: c */
    private static IComOpenClient f19726c = null;

    /* JADX INFO: renamed from: d */
    public static int f19727d = -1;

    /* JADX INFO: renamed from: e */
    private static int f19728e;

    /* JADX INFO: renamed from: f */
    private static String f19729f;

    /* JADX INFO: renamed from: g */
    private static String f19730g;

    /* JADX INFO: renamed from: h */
    private static String f19731h;

    /* JADX INFO: renamed from: q */
    private static String f19740q;

    /* JADX INFO: renamed from: r */
    private static RouteParaOption.EBusStrategyType f19741r;

    /* JADX INFO: renamed from: y */
    private static Thread f19748y;

    /* JADX INFO: renamed from: z */
    private static int f19749z;

    /* JADX INFO: renamed from: i */
    private static List<DispathcPoiData> f19732i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private static LatLng f19733j = null;

    /* JADX INFO: renamed from: k */
    private static LatLng f19734k = null;

    /* JADX INFO: renamed from: l */
    private static String f19735l = null;

    /* JADX INFO: renamed from: m */
    private static String f19736m = null;

    /* JADX INFO: renamed from: n */
    private static String f19737n = null;

    /* JADX INFO: renamed from: o */
    private static String f19738o = null;

    /* JADX INFO: renamed from: p */
    private static String f19739p = null;

    /* JADX INFO: renamed from: s */
    private static String f19742s = null;

    /* JADX INFO: renamed from: t */
    private static String f19743t = null;

    /* JADX INFO: renamed from: u */
    private static LatLng f19744u = null;

    /* JADX INFO: renamed from: v */
    private static int f19745v = 0;

    /* JADX INFO: renamed from: w */
    private static boolean f19746w = false;

    /* JADX INFO: renamed from: x */
    private static boolean f19747x = false;

    /* JADX INFO: renamed from: N */
    static ServiceConnection f19723N = new b();

    /* JADX INFO: renamed from: com.baidu.mapapi.utils.a$a */
    public static class a extends InterfaceC4063b.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f19750a;

        public a(int i10) {
            this.f19750a = i10;
        }

        @Override // com.baidu.mapframework.open.aidl.InterfaceC4063b
        /* JADX INFO: renamed from: a */
        public void mo17179a(IBinder iBinder) throws RemoteException {
            Log.d(C3915a.f19724a, "onClientReady");
            if (C3915a.f19726c != null) {
                IComOpenClient unused = C3915a.f19726c = null;
            }
            IComOpenClient unused2 = C3915a.f19726c = IComOpenClient.AbstractBinderC4061a.m17439b(iBinder);
            C3915a.m17146a(this.f19750a);
            boolean unused3 = C3915a.f19746w = true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.utils.a$b */
    public static class b implements ServiceConnection {

        /* JADX INFO: renamed from: com.baidu.mapapi.utils.a$b$a */
        public class a extends InterfaceC4063b.a {
            public a() {
            }

            @Override // com.baidu.mapframework.open.aidl.InterfaceC4063b
            /* JADX INFO: renamed from: a */
            public void mo17179a(IBinder iBinder) throws RemoteException {
                Log.d(C3915a.f19724a, "onClientReady");
                if (C3915a.f19726c != null) {
                    IComOpenClient unused = C3915a.f19726c = null;
                }
                IComOpenClient unused2 = C3915a.f19726c = IComOpenClient.AbstractBinderC4061a.m17439b(iBinder);
                if (!C3915a.f19746w) {
                    C3915a.m17146a(C3915a.f19727d);
                }
                boolean unused3 = C3915a.f19746w = true;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (C3915a.f19748y != null) {
                C3915a.f19748y.interrupt();
            }
            Log.d(C3915a.f19724a, "onServiceConnected " + componentName);
            try {
                if (C3915a.f19725b != null) {
                    InterfaceC4062a unused = C3915a.f19725b = null;
                }
                InterfaceC4062a unused2 = C3915a.f19725b = InterfaceC4062a.a.m17442b(iBinder);
                C3915a.f19725b.mo17440a(new a());
            } catch (RemoteException e10) {
                Log.d(C3915a.f19724a, "getComOpenClient ", e10);
                if (C3915a.f19725b != null) {
                    InterfaceC4062a unused3 = C3915a.f19725b = null;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d(C3915a.f19724a, "onServiceDisconnected " + componentName);
            if (C3915a.f19725b != null) {
                InterfaceC4062a unused = C3915a.f19725b = null;
                boolean unused2 = C3915a.f19747x = false;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.utils.a$c */
    public static class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19752a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f19753b;

        public c(Context context, int i10) {
            this.f19752a = context;
            this.f19753b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            do {
                if (System.currentTimeMillis() - jCurrentTimeMillis > 3000) {
                    C3915a.m17174j(this.f19752a);
                    C3915a.m17142a(this.f19753b, this.f19752a);
                }
            } while (!C3915a.f19748y.isInterrupted());
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m17144a(TruckNaviOption truckNaviOption) {
        f19749z = 0;
        f19710A = 0.0d;
        f19711B = 0.0d;
        f19712C = 0.0d;
        f19713D = 0.0d;
        f19714E = 0.0d;
        f19715F = 0;
        f19716G = false;
        f19717H = null;
        f19718I = 0;
        f19719J = 0;
        f19720K = 0;
        f19721L = 0;
        f19722M = 0;
        if (truckNaviOption.getNaviRoutePolicy() != null) {
            f19740q = truckNaviOption.getNaviRoutePolicy();
        }
        JSONArray wayPoint = truckNaviOption.getWayPoint();
        if (wayPoint != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viaPoints", wayPoint);
                try {
                    f19739p = URLEncoder.encode(jSONObject.toString(), DataUtil.UTF8);
                } catch (UnsupportedEncodingException e10) {
                    e10.printStackTrace();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        f19749z = truckNaviOption.getTruckType();
        f19710A = truckNaviOption.getHeight();
        f19711B = truckNaviOption.getWidth();
        f19712C = truckNaviOption.getWeight();
        f19713D = truckNaviOption.getLength();
        f19714E = truckNaviOption.getAxleWeight();
        f19715F = truckNaviOption.getAxleCount();
        f19716G = truckNaviOption.getIsTrailer();
        f19717H = truckNaviOption.getPlateNumber();
        f19718I = truckNaviOption.getPlateColor();
        f19719J = truckNaviOption.getDisplacement();
        f19720K = truckNaviOption.getPowerType();
        f19721L = truckNaviOption.getEmissionLimit();
        f19722M = truckNaviOption.getLoadWeight();
    }

    /* JADX INFO: renamed from: b */
    private static void m17153b(Context context) {
        Thread thread = f19748y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/navi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f19733j = CoordTrans.gcjToBaidu(f19733j);
            f19734k = CoordTrans.gcjToBaidu(f19734k);
        }
        sb2.append(f19733j.latitude);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(f19733j.longitude);
        if (!TextUtils.isEmpty(f19735l)) {
            sb2.append("&origin_uid=");
            sb2.append(f19735l);
        }
        sb2.append("&location=");
        sb2.append(f19734k.latitude);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(f19734k.longitude);
        if (!TextUtils.isEmpty(f19736m)) {
            sb2.append("&destination_uid=");
            sb2.append(f19736m);
        }
        sb2.append("&src=");
        sb2.append("sdk_[" + f19729f + "]");
        if (!TextUtils.isEmpty(f19739p)) {
            sb2.append("&viaPoints=");
            sb2.append(f19739p);
        }
        sb2.append("&type=");
        sb2.append(f19740q);
        sb2.append("&mode=neweng");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: c */
    private static void m17159c(Context context) {
        Thread thread = f19748y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/truck/navigation?location=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f19734k = CoordTrans.gcjToBaidu(f19734k);
        }
        sb2.append(f19734k.latitude);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(f19734k.longitude);
        if (!TextUtils.isEmpty(f19735l)) {
            sb2.append("&origin_uid=");
            sb2.append(f19735l);
        }
        if (!TextUtils.isEmpty(f19736m)) {
            sb2.append("&destination_uid=");
            sb2.append(f19736m);
        }
        sb2.append("&src=");
        sb2.append("sdk_[" + f19729f + "]");
        if (!TextUtils.isEmpty(f19739p)) {
            sb2.append("&viaPoints=");
            sb2.append(f19739p);
        }
        sb2.append("&type=");
        sb2.append(f19740q);
        int i10 = f19749z;
        if (i10 <= 0 || i10 > 4) {
            C16412h0.m82600a("BDMapSDKException: truckType Must be between 1 and 4");
            return;
        }
        sb2.append("&truck_type=");
        sb2.append(f19749z);
        double d10 = f19710A;
        if (d10 <= 0.0d || d10 > 10.0d) {
            C16412h0.m82600a("BDMapSDKException: height Must be between 1 and 10");
            return;
        }
        sb2.append("&height=");
        sb2.append(f19710A);
        double d11 = f19711B;
        if (d11 <= 0.0d || d11 > 5.0d) {
            C16412h0.m82600a("BDMapSDKException: width Must be between 1 and 5");
            return;
        }
        sb2.append("&width=");
        sb2.append(f19711B);
        double d12 = f19712C;
        if (d12 <= 0.0d || d12 > 100.0d) {
            C16412h0.m82600a("BDMapSDKException: weight Must be between 1 and 100");
            return;
        }
        sb2.append("&weight=");
        sb2.append(f19712C);
        double d13 = f19713D;
        if (d13 <= 0.0d || d13 > 25.0d) {
            C16412h0.m82600a("BDMapSDKException: length Must be between 1 and 25");
            return;
        }
        sb2.append("&length=");
        sb2.append(f19713D);
        double d14 = f19714E;
        if (d14 >= 0.0d && d14 <= 100.0d) {
            sb2.append("&axle_weight=");
            sb2.append(f19714E);
        }
        int i11 = f19715F;
        if (i11 <= 1 || i11 > 8) {
            C16412h0.m82600a("BDMapSDKException: axleCount Must be between 2 and 8");
            return;
        }
        sb2.append("&axle_count=");
        sb2.append(f19715F);
        if (f19716G) {
            sb2.append("&is_trailer=1");
        } else {
            sb2.append("&is_trailer=0");
        }
        if (TextUtils.isEmpty(f19717H)) {
            C16412h0.m82600a("BDMapSDKException: plateNumber Can not be null");
            return;
        }
        if (f19717H.length() != 7 && f19717H.length() != 8) {
            C16412h0.m82600a("BDMapSDKException: plateNumber error Please fill in the correct license plate");
            return;
        }
        sb2.append("&plate_number=");
        sb2.append(f19717H);
        int i12 = f19718I;
        if (i12 >= 0 && i12 <= 4) {
            sb2.append("&plate_color=");
            sb2.append(f19718I);
        }
        if (f19719J > 0) {
            sb2.append("&displacement=");
            sb2.append(f19719J);
        }
        int i13 = f19720K;
        if (i13 <= 0 || i13 > 4) {
            C16412h0.m82600a("BDMapSDKException: powerType Must be between 1 and 4");
            return;
        }
        sb2.append("&power_type=");
        sb2.append(f19720K);
        int i14 = f19721L;
        if (i14 < 0 || i14 > 6) {
            C16412h0.m82600a("BDMapSDKException: emissionLimit Must be between 0 and 6");
            return;
        }
        sb2.append("&emission_limit=");
        sb2.append(f19721L);
        int i15 = f19722M;
        if (i15 <= 0 || i15 > 100) {
            C16412h0.m82600a("BDMapSDKException: loadWeight Must be between 1 and 100");
            return;
        }
        sb2.append("&load_weight=");
        sb2.append(f19722M);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: d */
    private static void m17163d(Context context) {
        Thread thread = f19748y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/bikenavi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f19733j = CoordTrans.gcjToBaidu(f19733j);
            f19734k = CoordTrans.gcjToBaidu(f19734k);
        }
        LatLng latLng = f19733j;
        if (latLng == null || f19734k == null) {
            return;
        }
        sb2.append(latLng.latitude);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(f19733j.longitude);
        if (!TextUtils.isEmpty(f19735l)) {
            sb2.append("&origin_uid=");
            sb2.append(f19735l);
        }
        sb2.append("&destination=");
        sb2.append(f19734k.latitude);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(f19734k.longitude);
        if (!TextUtils.isEmpty(f19736m)) {
            sb2.append("&destination_uid=");
            sb2.append(f19736m);
        }
        sb2.append("&src=");
        sb2.append("sdk_[" + f19729f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: e */
    private static void m17165e(Context context) {
        Thread thread = f19748y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/navi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f19733j = CoordTrans.gcjToBaidu(f19733j);
            f19734k = CoordTrans.gcjToBaidu(f19734k);
        }
        sb2.append(f19733j.latitude);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(f19733j.longitude);
        if (!TextUtils.isEmpty(f19735l)) {
            sb2.append("&origin_uid=");
            sb2.append(f19735l);
        }
        sb2.append("&location=");
        sb2.append(f19734k.latitude);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(f19734k.longitude);
        if (!TextUtils.isEmpty(f19736m)) {
            sb2.append("&destination_uid=");
            sb2.append(f19736m);
        }
        sb2.append("&src=");
        sb2.append("sdk_[" + f19729f + "]");
        if (!TextUtils.isEmpty(f19739p)) {
            sb2.append("&viaPoints=");
            sb2.append(f19739p);
        }
        sb2.append("&type=");
        sb2.append(f19740q);
        sb2.append("&mode=driving");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: f */
    private static boolean m17167f() {
        List<DispathcPoiData> list = f19732i;
        if (list != null && list.size() > 0) {
            try {
                String str = f19724a;
                Log.d(str, "callDispatchPoiToBaiduMap");
                String strMo17436a = f19726c.mo17436a("map.android.baidu.mainmap");
                if (strMo17436a != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("target", "favorite_page");
                    Bundle bundle2 = new Bundle();
                    JSONArray jSONArray = new JSONArray();
                    int i10 = 0;
                    for (int i11 = 0; i11 < f19732i.size(); i11++) {
                        if (f19732i.get(i11).name != null && !f19732i.get(i11).name.equals("") && f19732i.get(i11).f19758pt != null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("name", f19732i.get(i11).name);
                                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(f19732i.get(i11).f19758pt);
                                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, geoPointLl2mc.getLongitudeE6());
                                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, geoPointLl2mc.getLatitudeE6());
                                jSONObject.put("addr", f19732i.get(i11).addr);
                                jSONObject.put("uid", f19732i.get(i11).uid);
                                i10++;
                                jSONArray.put(jSONObject);
                            } catch (JSONException e10) {
                                e10.printStackTrace();
                            }
                        }
                    }
                    if (i10 == 0) {
                        return false;
                    }
                    bundle2.putString("data", jSONArray.toString());
                    bundle2.putString("from", f19730g);
                    bundle2.putString("pkg", f19729f);
                    bundle2.putString("cls", f19731h);
                    bundle2.putInt("count", i10);
                    bundle.putBundle("base_params", bundle2);
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("launch_from", "sdk_[" + f19729f + "]");
                    bundle.putBundle("ext_params", bundle3);
                    return f19726c.mo17437a("map.android.baidu.mainmap", strMo17436a, bundle);
                }
                Log.d(str, "callDispatchPoiToBaiduMap com not found");
            } catch (RemoteException e11) {
                Log.d(f19724a, "callDispatchPoiToBaiduMap exception", e11);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private static void m17168g(Context context) {
        Thread thread = f19748y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/walknavi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f19733j = CoordTrans.gcjToBaidu(f19733j);
            f19734k = CoordTrans.gcjToBaidu(f19734k);
        }
        LatLng latLng = f19733j;
        if (latLng == null || f19734k == null) {
            return;
        }
        sb2.append(latLng.latitude);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(f19733j.longitude);
        if (!TextUtils.isEmpty(f19735l)) {
            sb2.append("&origin_uid=");
            sb2.append(f19735l);
        }
        sb2.append("&destination=");
        sb2.append(f19734k.latitude);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(f19734k.longitude);
        if (!TextUtils.isEmpty(f19736m)) {
            sb2.append("&destination_uid=");
            sb2.append(f19736m);
        }
        sb2.append("&mode=walking_ar&src=");
        sb2.append("sdk_[" + f19729f + "]");
        Log.e("test", sb2.toString());
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: h */
    private static boolean m17171h() {
        try {
            String str = f19724a;
            Log.d(str, "callDispatchTakeOutPoiNearbySearch");
            String strMo17436a = f19726c.mo17436a("map.android.baidu.mainmap");
            if (strMo17436a == null) {
                Log.d(str, "callDispatchTakeOut com not found");
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putString("target", "poi_search_page");
            Bundle bundle2 = new Bundle();
            String str2 = f19743t;
            if (str2 != null) {
                bundle2.putString("search_key", str2);
            } else {
                bundle2.putString("search_key", "");
            }
            LatLng latLng = f19744u;
            if (latLng != null) {
                bundle2.putInt("center_pt_x", (int) CoordUtil.ll2mc(latLng).getLongitudeE6());
                bundle2.putInt("center_pt_y", (int) CoordUtil.ll2mc(f19744u).getLatitudeE6());
            } else {
                bundle2.putString("search_key", "");
            }
            int i10 = f19745v;
            if (i10 != 0) {
                bundle2.putInt("search_radius", i10);
            } else {
                bundle2.putInt("search_radius", 1000);
            }
            bundle2.putBoolean("is_direct_search", true);
            bundle2.putBoolean("is_direct_area_search", true);
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f19729f + "]");
            bundle.putBundle("ext_params", bundle3);
            return f19726c.mo17437a("map.android.baidu.mainmap", strMo17436a, bundle);
        } catch (RemoteException e10) {
            Log.d(f19724a, "callDispatchTakeOut exception", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    private static boolean m17173i() {
        try {
            String str = f19724a;
            Log.d(str, "callDispatchTakeOutRoute");
            String strMo17436a = f19726c.mo17436a("map.android.baidu.mainmap");
            if (strMo17436a == null) {
                Log.d(str, "callDispatchTakeOut com not found");
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putString("target", "route_search_page");
            Bundle bundle2 = new Bundle();
            if (f19728e == 102) {
                f19728e = 7;
            }
            bundle2.putInt("route_type", f19728e);
            bundle2.putInt("bus_strategy", f19741r.ordinal());
            bundle2.putInt("cross_city_bus_strategy", 5);
            if (f19733j != null) {
                bundle2.putInt("start_type", 1);
                bundle2.putInt("start_longitude", (int) CoordUtil.ll2mc(f19733j).getLongitudeE6());
                bundle2.putInt("start_latitude", (int) CoordUtil.ll2mc(f19733j).getLatitudeE6());
            } else {
                bundle2.putInt("start_type", 2);
                bundle2.putInt("start_longitude", 0);
                bundle2.putInt("start_latitude", 0);
            }
            String str2 = f19737n;
            if (str2 != null) {
                bundle2.putString("start_keyword", str2);
            } else {
                bundle2.putString("start_keyword", "地图上的点");
            }
            bundle2.putString("start_uid", f19735l);
            if (f19734k != null) {
                bundle2.putInt("end_type", 1);
                bundle2.putInt("end_longitude", (int) CoordUtil.ll2mc(f19734k).getLongitudeE6());
                bundle2.putInt("end_latitude", (int) CoordUtil.ll2mc(f19734k).getLatitudeE6());
            } else {
                bundle2.putInt("end_type", 2);
                bundle2.putInt("end_longitude", 0);
                bundle2.putInt("end_latitude", 0);
            }
            String str3 = f19738o;
            if (str3 != null) {
                bundle2.putString("end_keyword", str3);
            } else {
                bundle2.putString("end_keyword", "地图上的点");
            }
            bundle2.putString("end_uid", f19736m);
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f19729f + "]");
            bundle.putBundle("ext_params", bundle3);
            return f19726c.mo17437a("map.android.baidu.mainmap", strMo17436a, bundle);
        } catch (RemoteException e10) {
            Log.d(f19724a, "callDispatchTakeOut exception", e10);
        }
    }

    /* JADX INFO: renamed from: j */
    private static boolean m17175j() {
        try {
            String str = f19724a;
            Log.d(str, "callDispatchTakeOutRouteNavi");
            String strMo17436a = f19726c.mo17436a("map.android.baidu.mainmap");
            if (strMo17436a == null) {
                Log.d(str, "callDispatchTakeOut com not found");
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putString("target", "navigation_page");
            Bundle bundle2 = new Bundle();
            bundle2.putString("coord_type", "bd09ll");
            StringBuffer stringBuffer = new StringBuffer();
            if (f19737n != null) {
                stringBuffer.append("name:" + f19737n + "|");
            }
            CoordType coordType = SDKInitializer.getCoordType();
            CoordType coordType2 = CoordType.GCJ02;
            if (coordType == coordType2) {
                f19733j = CoordTrans.gcjToBaidu(f19733j);
            }
            stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(f19733j.latitude), Double.valueOf(f19733j.longitude)));
            if (!TextUtils.isEmpty(f19735l)) {
                stringBuffer.append("|origin_uid:");
                stringBuffer.append(f19735l);
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            if (f19738o != null) {
                stringBuffer2.append("name:" + f19738o + "|");
            }
            if (SDKInitializer.getCoordType() == coordType2) {
                f19734k = CoordTrans.gcjToBaidu(f19734k);
            }
            stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(f19734k.latitude), Double.valueOf(f19734k.longitude)));
            if (!TextUtils.isEmpty(f19736m)) {
                stringBuffer2.append("|destination_uid:");
                stringBuffer2.append(f19736m);
            }
            bundle2.putString("origin", stringBuffer.toString());
            bundle2.putString("destination", stringBuffer2.toString());
            if (!TextUtils.isEmpty(f19739p)) {
                bundle2.putString("viaPoints", f19739p);
            }
            if (!TextUtils.isEmpty(f19740q)) {
                bundle2.putString("type", f19740q);
            }
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f19729f + "]");
            bundle.putBundle("ext_params", bundle3);
            return f19726c.mo17437a("map.android.baidu.mainmap", strMo17436a, bundle);
        } catch (RemoteException e10) {
            Log.d(f19724a, "callDispatchTakeOut exception", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: k */
    private static boolean m17176k() {
        try {
            String str = f19724a;
            Log.d(str, "callDispatchTakeOutRouteRidingNavi");
            String strMo17436a = f19726c.mo17436a("map.android.baidu.mainmap");
            if (strMo17436a == null) {
                Log.d(str, "callDispatchTakeOut com not found");
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putString("target", "bikenavi_page");
            Bundle bundle2 = new Bundle();
            bundle2.putString("coord_type", "bd09ll");
            StringBuffer stringBuffer = new StringBuffer();
            if (f19737n != null) {
                stringBuffer.append("name:" + f19737n + "|");
            }
            CoordType coordType = SDKInitializer.getCoordType();
            CoordType coordType2 = CoordType.GCJ02;
            if (coordType == coordType2) {
                f19733j = CoordTrans.gcjToBaidu(f19733j);
            }
            stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(f19733j.latitude), Double.valueOf(f19733j.longitude)));
            if (!TextUtils.isEmpty(f19735l)) {
                stringBuffer.append("|origin_uid:");
                stringBuffer.append(f19735l);
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            if (f19738o != null) {
                stringBuffer2.append("name:" + f19738o + "|");
            }
            if (SDKInitializer.getCoordType() == coordType2) {
                f19734k = CoordTrans.gcjToBaidu(f19734k);
            }
            stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(f19734k.latitude), Double.valueOf(f19734k.longitude)));
            if (!TextUtils.isEmpty(f19736m)) {
                stringBuffer2.append("|destination_uid:");
                stringBuffer2.append(f19736m);
            }
            bundle2.putString("origin", stringBuffer.toString());
            bundle2.putString("destination", stringBuffer2.toString());
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f19729f + "]");
            bundle.putBundle("ext_params", bundle3);
            return f19726c.mo17437a("map.android.baidu.mainmap", strMo17436a, bundle);
        } catch (RemoteException e10) {
            Log.d(f19724a, "callDispatchTakeOut exception", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: l */
    private static boolean m17177l() {
        try {
            String str = f19724a;
            Log.d(str, "callDispatchTakeOutRouteNavi");
            String strMo17436a = f19726c.mo17436a("map.android.baidu.mainmap");
            if (strMo17436a == null) {
                Log.d(str, "callDispatchTakeOut com not found");
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putString("target", "walknavi_page");
            Bundle bundle2 = new Bundle();
            bundle2.putString("coord_type", "bd09ll");
            StringBuffer stringBuffer = new StringBuffer();
            if (f19737n != null) {
                stringBuffer.append("name:" + f19737n + "|");
            }
            CoordType coordType = SDKInitializer.getCoordType();
            CoordType coordType2 = CoordType.GCJ02;
            if (coordType == coordType2) {
                f19733j = CoordTrans.gcjToBaidu(f19733j);
            }
            stringBuffer.append(String.format("latlng:%f,%f", Double.valueOf(f19733j.latitude), Double.valueOf(f19733j.longitude)));
            if (!TextUtils.isEmpty(f19735l)) {
                stringBuffer.append("|origin_uid:");
                stringBuffer.append(f19735l);
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            if (f19738o != null) {
                stringBuffer2.append("name:" + f19738o + "|");
            }
            if (SDKInitializer.getCoordType() == coordType2) {
                f19734k = CoordTrans.gcjToBaidu(f19734k);
            }
            stringBuffer2.append(String.format("latlng:%f,%f", Double.valueOf(f19734k.latitude), Double.valueOf(f19734k.longitude)));
            if (!TextUtils.isEmpty(f19736m)) {
                stringBuffer2.append("|destination_uid:");
                stringBuffer2.append(f19736m);
            }
            bundle2.putString("origin", stringBuffer.toString());
            bundle2.putString("destination", stringBuffer2.toString());
            bundle.putBundle("base_params", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("launch_from", "sdk_[" + f19729f + "]");
            bundle.putBundle("ext_params", bundle3);
            return f19726c.mo17437a("map.android.baidu.mainmap", strMo17436a, bundle);
        } catch (Exception e10) {
            Log.d(f19724a, "callDispatchTakeOut exception", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    public static String m17178m() {
        return AppTools.getBaiduMapToken();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17149a(RouteParaOption routeParaOption, Context context, int i10) {
        m17156b(routeParaOption, context, i10);
        return m17157b(context, i10);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17148a(PoiParaOption poiParaOption, Context context, int i10) {
        m17155b(poiParaOption, context, i10);
        return m17157b(context, i10);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17147a(NaviParaOption naviParaOption, Context context, int i10) {
        m17154b(naviParaOption, context, i10);
        return m17157b(context, i10);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17150a(List<DispathcPoiData> list, Context context, int i10) {
        m17145a(list, context);
        return m17157b(context, i10);
    }

    /* JADX INFO: renamed from: h */
    private static void m17170h(Context context) {
        Thread thread = f19748y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/place/detail?uid=");
        sb2.append(f19742s);
        sb2.append("&show_type=detail_page&src=");
        sb2.append("sdk_[" + f19729f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17146a(int i10) {
        if (i10 != 101 && i10 != 102) {
            switch (i10) {
                case 0:
                case 1:
                case 2:
                    break;
                case 3:
                    return m17169g();
                case 4:
                    return m17171h();
                case 5:
                    return m17175j();
                case 6:
                    return m17167f();
                case 7:
                    return m17177l();
                case 8:
                    return m17176k();
                default:
                    return false;
            }
        }
        return m17173i();
    }

    /* JADX INFO: renamed from: g */
    private static boolean m17169g() {
        try {
            String str = f19724a;
            Log.d(str, "callDispatchTakeOutPoiDetials");
            String strMo17436a = f19726c.mo17436a("map.android.baidu.mainmap");
            if (strMo17436a != null) {
                Bundle bundle = new Bundle();
                bundle.putString("target", "request_poi_detail_page");
                Bundle bundle2 = new Bundle();
                String str2 = f19742s;
                if (str2 != null) {
                    bundle2.putString("uid", str2);
                } else {
                    bundle2.putString("uid", "");
                }
                bundle.putBundle("base_params", bundle2);
                Bundle bundle3 = new Bundle();
                bundle3.putString("launch_from", "sdk_[" + f19729f + "]");
                bundle.putBundle("ext_params", bundle3);
                return f19726c.mo17437a("map.android.baidu.mainmap", strMo17436a, bundle);
            }
            Log.d(str, "callDispatchTakeOut com not found");
            return false;
        } catch (RemoteException e10) {
            Log.d(f19724a, "callDispatchTakeOut exception", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17142a(int i10, Context context) {
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            if (i10 == 3) {
                m17170h(context);
                return;
            }
            if (i10 == 4) {
                m17172i(context);
                return;
            }
            if (i10 == 5) {
                m17165e(context);
                return;
            }
            if (i10 == 7) {
                m17166f(context);
                return;
            }
            if (i10 == 8) {
                m17163d(context);
                return;
            }
            if (i10 != 9) {
                switch (i10) {
                    case 103:
                        m17153b(context);
                        break;
                    case 104:
                        m17159c(context);
                        break;
                }
                return;
            }
            m17168g(context);
            return;
        }
        m17160c(context, i10);
    }

    /* JADX INFO: renamed from: a */
    private static void m17143a(Context context, int i10) {
        Intent intent = new Intent();
        String strM17178m = m17178m();
        if (strM17178m == null) {
            return;
        }
        intent.putExtra("api_token", strM17178m);
        intent.setAction("com.baidu.map.action.OPEN_SERVICE");
        intent.setPackage(Constants.PACKAGE_NAME_MAP_BAIDU);
        if (i10 != 9) {
            f19747x = context.bindService(intent, f19723N, 1);
        }
        if (f19747x) {
            Thread thread = new Thread(new c(context, i10));
            f19748y = thread;
            thread.setDaemon(true);
            f19748y.start();
            return;
        }
        Log.e("baidumapsdk", "bind service failed，call openapi");
        m17142a(i10, context);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m17157b(Context context, int i10) {
        try {
            if (!SignUtils.verifySign(context)) {
                Log.d(f19724a, "package sign verify failed");
                return false;
            }
            f19746w = false;
            switch (i10) {
                case 0:
                    f19727d = 0;
                    break;
                case 1:
                    f19727d = 1;
                    break;
                case 2:
                    f19727d = 2;
                    break;
                case 3:
                    f19727d = 3;
                    break;
                case 4:
                    f19727d = 4;
                    break;
                case 5:
                    f19727d = 5;
                    break;
                case 6:
                    f19727d = 6;
                    break;
                case 7:
                    f19727d = 7;
                    break;
                case 8:
                    f19727d = 8;
                    break;
                case 9:
                    f19727d = 9;
                    break;
                default:
                    switch (i10) {
                        case 101:
                            f19727d = 101;
                            break;
                        case 102:
                            f19727d = 102;
                            break;
                        case 103:
                            f19727d = 103;
                            break;
                        case 104:
                            f19727d = 104;
                            break;
                    }
                    break;
            }
            if (i10 == 9) {
                f19747x = false;
            }
            InterfaceC4062a interfaceC4062a = f19725b;
            if (interfaceC4062a != null && f19747x) {
                if (f19726c != null) {
                    f19746w = true;
                    return m17146a(i10);
                }
                interfaceC4062a.mo17440a(new a(i10));
            } else {
                m17143a(context, i10);
            }
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m17145a(List<DispathcPoiData> list, Context context) {
        f19729f = context.getPackageName();
        f19730g = m17141a(context);
        f19731h = "";
        List<DispathcPoiData> list2 = f19732i;
        if (list2 != null) {
            list2.clear();
        }
        Iterator<DispathcPoiData> it = list.iterator();
        while (it.hasNext()) {
            f19732i.add(it.next());
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m17141a(Context context) {
        PackageManager packageManager;
        ApplicationInfo applicationInfo = null;
        try {
            packageManager = context.getPackageManager();
            try {
                applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            packageManager = null;
        }
        return (String) packageManager.getApplicationLabel(applicationInfo);
    }

    /* JADX INFO: renamed from: b */
    private static void m17156b(RouteParaOption routeParaOption, Context context, int i10) {
        f19737n = null;
        f19733j = null;
        f19738o = null;
        f19734k = null;
        f19735l = null;
        f19736m = null;
        f19729f = context.getPackageName();
        if (routeParaOption.getStartPoint() != null) {
            f19733j = routeParaOption.getStartPoint();
        }
        if (routeParaOption.getEndPoint() != null) {
            f19734k = routeParaOption.getEndPoint();
        }
        if (routeParaOption.getStartName() != null) {
            f19737n = routeParaOption.getStartName();
        }
        if (routeParaOption.getEndName() != null) {
            f19738o = routeParaOption.getEndName();
        }
        if (!TextUtils.isEmpty(routeParaOption.getStartPoiId())) {
            f19735l = routeParaOption.getStartPoiId();
        }
        if (!TextUtils.isEmpty(routeParaOption.getEndPoiId())) {
            f19736m = routeParaOption.getEndPoiId();
        }
        if (routeParaOption.getBusStrategyType() != null) {
            f19741r = routeParaOption.getBusStrategyType();
        }
        if (i10 == 0) {
            f19728e = 0;
            return;
        }
        if (i10 == 1) {
            f19728e = 1;
            return;
        }
        if (i10 == 2) {
            f19728e = 2;
        } else if (i10 == 101) {
            f19728e = 101;
        } else {
            if (i10 != 102) {
                return;
            }
            f19728e = 102;
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m17155b(PoiParaOption poiParaOption, Context context, int i10) {
        f19742s = null;
        f19743t = null;
        f19744u = null;
        f19745v = 0;
        f19729f = context.getPackageName();
        if (poiParaOption.getUid() != null) {
            f19742s = poiParaOption.getUid();
        }
        if (poiParaOption.getKey() != null) {
            f19743t = poiParaOption.getKey();
        }
        if (poiParaOption.getCenter() != null) {
            f19744u = poiParaOption.getCenter();
        }
        if (poiParaOption.getRadius() != 0) {
            f19745v = poiParaOption.getRadius();
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m17154b(NaviParaOption naviParaOption, Context context, int i10) {
        f19729f = context.getPackageName();
        f19737n = null;
        f19733j = null;
        f19738o = null;
        f19734k = null;
        f19739p = null;
        f19735l = null;
        f19736m = null;
        if (naviParaOption.getStartPoint() != null) {
            f19733j = naviParaOption.getStartPoint();
        }
        if (naviParaOption.getEndPoint() != null) {
            f19734k = naviParaOption.getEndPoint();
        }
        if (naviParaOption.getStartName() != null) {
            f19737n = naviParaOption.getStartName();
        }
        if (naviParaOption.getEndName() != null) {
            f19738o = naviParaOption.getEndName();
        }
        if (!TextUtils.isEmpty(naviParaOption.getStartUid())) {
            f19735l = naviParaOption.getStartUid();
        }
        if (!TextUtils.isEmpty(naviParaOption.getEndUid())) {
            f19736m = naviParaOption.getEndUid();
        }
        if (naviParaOption.getNaviRoutePolicy() != null) {
            f19740q = naviParaOption.getNaviRoutePolicy();
        }
        JSONArray wayPoint = naviParaOption.getWayPoint();
        if (wayPoint != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viaPoints", wayPoint);
                try {
                    f19739p = URLEncoder.encode(jSONObject.toString(), DataUtil.UTF8);
                } catch (UnsupportedEncodingException e10) {
                    e10.printStackTrace();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (naviParaOption instanceof TruckNaviOption) {
            m17144a((TruckNaviOption) naviParaOption);
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m17172i(Context context) {
        Thread thread = f19748y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/nearbysearch?center=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f19744u = CoordTrans.gcjToBaidu(f19744u);
        }
        sb2.append(f19744u.latitude);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(f19744u.longitude);
        sb2.append("&query=");
        sb2.append(f19743t);
        sb2.append("&radius=");
        sb2.append(f19745v);
        sb2.append("&src=");
        sb2.append("sdk_[" + f19729f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: f */
    private static void m17166f(Context context) {
        Thread thread = f19748y;
        if (thread != null) {
            thread.interrupt();
        }
        StringBuilder sb2 = new StringBuilder("baidumap://map/walknavi?origin=");
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f19733j = CoordTrans.gcjToBaidu(f19733j);
            f19734k = CoordTrans.gcjToBaidu(f19734k);
        }
        LatLng latLng = f19733j;
        if (latLng == null || f19734k == null) {
            return;
        }
        sb2.append(latLng.latitude);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(f19733j.longitude);
        if (!TextUtils.isEmpty(f19735l)) {
            sb2.append("&origin_uid=");
            sb2.append(f19735l);
        }
        sb2.append("&destination=");
        sb2.append(f19734k.latitude);
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(f19734k.longitude);
        if (!TextUtils.isEmpty(f19736m)) {
            sb2.append("&destination_uid=");
            sb2.append(f19736m);
        }
        sb2.append("&src=");
        sb2.append("sdk_[" + f19729f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: j */
    public static void m17174j(Context context) {
        if (f19747x) {
            context.unbindService(f19723N);
            f19747x = false;
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m17160c(Context context, int i10) {
        Thread thread = f19748y;
        if (thread != null) {
            thread.interrupt();
        }
        if (i10 == 101) {
            i10 = 3;
        }
        if (i10 == 102) {
            i10 = 4;
        }
        String[] strArr = {"driving", "transit", "walking", "neweng", "truck"};
        StringBuilder sb2 = new StringBuilder("baidumap://map/direction?origin=");
        if (f19733j != null && SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f19733j = CoordTrans.gcjToBaidu(f19733j);
        }
        if (!TextUtils.isEmpty(f19737n) && f19733j != null) {
            sb2.append("name:");
            sb2.append(f19737n);
            sb2.append("|latlng:");
            sb2.append(f19733j.latitude);
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append(f19733j.longitude);
        } else if (!TextUtils.isEmpty(f19737n)) {
            sb2.append(f19737n);
        } else {
            LatLng latLng = f19733j;
            if (latLng != null) {
                sb2.append(latLng.latitude);
                sb2.append(SystemInfoUtil.COMMA);
                sb2.append(f19733j.longitude);
            }
        }
        if (!TextUtils.isEmpty(f19735l)) {
            sb2.append("&origin_uid=");
            sb2.append(f19735l);
        }
        sb2.append("&destination=");
        if (f19734k != null && SDKInitializer.getCoordType() == CoordType.GCJ02) {
            f19734k = CoordTrans.gcjToBaidu(f19734k);
        }
        if (!TextUtils.isEmpty(f19738o) && f19734k != null) {
            sb2.append("name:");
            sb2.append(f19738o);
            sb2.append("|latlng:");
            sb2.append(f19734k.latitude);
            sb2.append(SystemInfoUtil.COMMA);
            sb2.append(f19734k.longitude);
        } else if (!TextUtils.isEmpty(f19738o)) {
            sb2.append(f19738o);
        } else {
            LatLng latLng2 = f19734k;
            if (latLng2 != null) {
                sb2.append(latLng2.latitude);
                sb2.append(SystemInfoUtil.COMMA);
                sb2.append(f19734k.longitude);
            }
        }
        if (!TextUtils.isEmpty(f19736m)) {
            sb2.append("&destination_uid=");
            sb2.append(f19736m);
        }
        sb2.append("&mode=");
        sb2.append(strArr[i10]);
        sb2.append("&target=1&src=");
        sb2.append("sdk_[" + f19729f + "]");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb2.toString()));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }
}
