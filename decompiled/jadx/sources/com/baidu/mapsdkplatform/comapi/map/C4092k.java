package com.baidu.mapsdkplatform.comapi.map;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.EnvironmentUtilities;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.k */
/* JADX INFO: loaded from: classes2.dex */
public class C4092k {

    /* JADX INFO: renamed from: a */
    private static C4092k f20461a;

    /* JADX INFO: renamed from: b */
    @SuppressLint({"HandlerLeak"})
    private static Handler f20462b;

    /* JADX INFO: renamed from: c */
    private AppBaseMap f20463c;

    /* JADX INFO: renamed from: d */
    private C4096o f20464d;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.k$a */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        @SuppressLint({"HandlerLeak"})
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (C4092k.f20461a != null) {
                C4092k.this.f20464d.m17767a(message);
            }
        }
    }

    private C4092k() {
    }

    /* JADX INFO: renamed from: f */
    public static C4092k m17747f() {
        if (f20461a == null) {
            C4092k c4092k = new C4092k();
            f20461a = c4092k;
            c4092k.m17748g();
        }
        return f20461a;
    }

    /* JADX INFO: renamed from: h */
    private void m17749h() {
        EnvironmentUtilities.initAppDirectory(BMapManager.getContext());
        AppBaseMap appBaseMap = new AppBaseMap();
        this.f20463c = appBaseMap;
        appBaseMap.Create();
        String moduleFileName = SysOSUtil.getModuleFileName();
        String appSDCardPath = EnvironmentUtilities.getAppSDCardPath();
        String appCachePath = EnvironmentUtilities.getAppCachePath();
        String appSecondCachePath = EnvironmentUtilities.getAppSecondCachePath();
        int mapTmpStgMax = EnvironmentUtilities.getMapTmpStgMax();
        int domTmpStgMax = EnvironmentUtilities.getDomTmpStgMax();
        int itsTmpStgMax = EnvironmentUtilities.getItsTmpStgMax();
        int ssgTmpStgMax = EnvironmentUtilities.getSsgTmpStgMax();
        String str = com.baidu.platform.comapi.util.SysOSUtil.getInstance().getDensityDPI() >= 180 ? "/h/" : "/l/";
        String str2 = moduleFileName + "/cfg";
        String str3 = appSDCardPath + "/vmp";
        String strConcat = str2.concat("/a/");
        String strConcat2 = str2.concat("/a/");
        String str4 = appCachePath + "/tmp/";
        this.f20463c.Init(strConcat, str2.concat("/idrres/"), str3.concat(str), str4, appSecondCachePath + "/tmp/", str3.concat(str), strConcat2, com.baidu.platform.comapi.util.SysOSUtil.getInstance().getScreenWidth(), com.baidu.platform.comapi.util.SysOSUtil.getInstance().getScreenHeight(), com.baidu.platform.comapi.util.SysOSUtil.getInstance().getDensityDPI(), mapTmpStgMax, domTmpStgMax, itsTmpStgMax, ssgTmpStgMax, false, false);
        this.f20463c.OnResume();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0076  */
    /* JADX INFO: renamed from: a */
    public ArrayList<C4091j> m17750a(String str) {
        AppBaseMap appBaseMap;
        ArrayList<C4091j> arrayList;
        ArrayList<C4091j> arrayList2;
        ArrayList<C4091j> arrayList3 = null;
        if (!str.equals("") && (appBaseMap = this.f20463c) != null) {
            String strOnSchcityGet = appBaseMap.OnSchcityGet(str);
            if (strOnSchcityGet == null || strOnSchcityGet.equals("")) {
                return null;
            }
            ArrayList<C4091j> arrayList4 = new ArrayList<>();
            try {
                JSONObject jSONObject = new JSONObject(strOnSchcityGet);
                if (jSONObject.length() == 0) {
                    return null;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    return null;
                }
                int i10 = 0;
                while (i10 < jSONArrayOptJSONArray.length()) {
                    C4091j c4091j = new C4091j();
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                    int iOptInt = jSONObject2.optInt("id");
                    if (iOptInt <= 2000 || iOptInt == 2912 || iOptInt == 2911 || iOptInt == 9000) {
                        c4091j.f20456a = iOptInt;
                        c4091j.f20457b = jSONObject2.optString("name");
                        c4091j.f20458c = jSONObject2.optInt("mapsize");
                        c4091j.f20459d = jSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                        if (jSONObject2.has(MapBundleKey.OfflineMapKey.OFFLINE_CHILD)) {
                            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray(MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                            if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0) {
                                arrayList2 = arrayList3;
                            } else {
                                ArrayList<C4091j> arrayList5 = new ArrayList<>();
                                int i11 = 0;
                                while (i11 < jSONArrayOptJSONArray2.length()) {
                                    C4091j c4091j2 = new C4091j();
                                    arrayList = arrayList3;
                                    try {
                                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i11);
                                        c4091j2.f20456a = jSONObjectOptJSONObject.optInt("id");
                                        c4091j2.f20457b = jSONObjectOptJSONObject.optString("name");
                                        c4091j2.f20458c = jSONObjectOptJSONObject.optInt("mapsize");
                                        c4091j2.f20459d = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                                        arrayList5.add(c4091j2);
                                        i11++;
                                        arrayList3 = arrayList;
                                    } catch (JSONException e10) {
                                        e = e10;
                                    }
                                }
                                arrayList2 = arrayList3;
                                c4091j.m17744a(arrayList5);
                            }
                        } else {
                            arrayList2 = arrayList3;
                        }
                        arrayList4.add(c4091j);
                    } else {
                        arrayList2 = arrayList3;
                    }
                    i10++;
                    arrayList3 = arrayList2;
                }
                return arrayList4;
            } catch (JSONException e11) {
                e = e11;
                arrayList = arrayList3;
            }
            e.printStackTrace();
            return arrayList;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public C4094m m17754b(int i10) {
        String strOnRecordGetAt;
        AppBaseMap appBaseMap = this.f20463c;
        if (appBaseMap != null && i10 >= 0 && (strOnRecordGetAt = appBaseMap.OnRecordGetAt(i10)) != null && !strOnRecordGetAt.equals("")) {
            C4094m c4094m = new C4094m();
            C4093l c4093l = new C4093l();
            try {
                JSONObject jSONObject = new JSONObject(strOnRecordGetAt);
                if (jSONObject.length() == 0) {
                    return null;
                }
                int iOptInt = jSONObject.optInt("id");
                if (iOptInt > 2000 && iOptInt != 2912 && iOptInt != 2911 && iOptInt != 9000) {
                    return null;
                }
                c4093l.f20466a = iOptInt;
                c4093l.f20467b = jSONObject.optString("name");
                c4093l.f20468c = jSONObject.optString("pinyin");
                c4093l.f20469d = jSONObject.optString("headchar");
                c4093l.f20473h = jSONObject.optInt("mapoldsize");
                c4093l.f20474i = jSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
                c4093l.f20477l = jSONObject.optInt("status");
                c4093l.f20472g = new GeoPoint(jSONObject.optInt("y"), jSONObject.optInt("x"));
                boolean z10 = true;
                if (jSONObject.optInt("up") != 1) {
                    z10 = false;
                }
                c4093l.f20475j = z10;
                c4093l.f20470e = jSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_LEVEL);
                if (c4093l.f20475j) {
                    c4093l.f20476k = jSONObject.optInt("mapsize");
                } else {
                    c4093l.f20476k = 0;
                }
                c4093l.f20471f = jSONObject.optInt("ver");
                c4094m.m17766a(c4093l);
                return c4094m;
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX INFO: renamed from: c */
    public ArrayList<C4091j> m17757c() {
        ArrayList<C4091j> arrayList;
        AppBaseMap appBaseMap = this.f20463c;
        ArrayList<C4091j> arrayList2 = null;
        if (appBaseMap == null) {
            return null;
        }
        String strOnSchcityGet = appBaseMap.OnSchcityGet("");
        ArrayList<C4091j> arrayList3 = new ArrayList<>();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(strOnSchcityGet).optJSONArray("dataset");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                return null;
            }
            int i10 = 0;
            while (i10 < jSONArrayOptJSONArray.length()) {
                C4091j c4091j = new C4091j();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                int iOptInt = jSONObjectOptJSONObject.optInt("id");
                if (iOptInt <= 2000 || iOptInt == 2912 || iOptInt == 2911 || iOptInt == 9000) {
                    c4091j.f20456a = iOptInt;
                    c4091j.f20457b = jSONObjectOptJSONObject.optString("name");
                    c4091j.f20458c = jSONObjectOptJSONObject.optInt("mapsize");
                    c4091j.f20459d = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                    if (jSONObjectOptJSONObject.has(MapBundleKey.OfflineMapKey.OFFLINE_CHILD)) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                        if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0) {
                            arrayList = arrayList2;
                        } else {
                            ArrayList<C4091j> arrayList4 = new ArrayList<>();
                            int i11 = 0;
                            while (i11 < jSONArrayOptJSONArray2.length()) {
                                C4091j c4091j2 = new C4091j();
                                ArrayList<C4091j> arrayList5 = arrayList2;
                                try {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i11);
                                    c4091j2.f20456a = jSONObjectOptJSONObject2.optInt("id");
                                    c4091j2.f20457b = jSONObjectOptJSONObject2.optString("name");
                                    c4091j2.f20458c = jSONObjectOptJSONObject2.optInt("mapsize");
                                    c4091j2.f20459d = jSONObjectOptJSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                                    arrayList4.add(c4091j2);
                                    i11++;
                                    arrayList2 = arrayList5;
                                } catch (JSONException | Exception unused) {
                                    return arrayList5;
                                }
                            }
                            arrayList = arrayList2;
                            c4091j.m17744a(arrayList4);
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    arrayList3.add(c4091j);
                } else {
                    arrayList = arrayList2;
                }
                i10++;
                arrayList2 = arrayList;
            }
            return arrayList3;
        } catch (JSONException unused2) {
            return arrayList2;
        } catch (Exception unused3) {
            return arrayList2;
        }
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<C4094m> m17759d() {
        String strOnRecordGetAll;
        JSONArray jSONArrayOptJSONArray;
        AppBaseMap appBaseMap = this.f20463c;
        if (appBaseMap != null && (strOnRecordGetAll = appBaseMap.OnRecordGetAll()) != null && !strOnRecordGetAll.equals("")) {
            ArrayList<C4094m> arrayList = new ArrayList<>();
            try {
                JSONObject jSONObject = new JSONObject(strOnRecordGetAll);
                if (jSONObject.length() != 0 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset")) != null && jSONArrayOptJSONArray.length() != 0) {
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        C4094m c4094m = new C4094m();
                        C4093l c4093l = new C4093l();
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                        c4093l.f20466a = jSONObjectOptJSONObject.optInt("id");
                        c4093l.f20467b = jSONObjectOptJSONObject.optString("name");
                        c4093l.f20468c = jSONObjectOptJSONObject.optString("pinyin");
                        c4093l.f20473h = jSONObjectOptJSONObject.optInt("mapoldsize");
                        c4093l.f20474i = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
                        c4093l.f20477l = jSONObjectOptJSONObject.optInt("status");
                        c4093l.f20472g = new GeoPoint(jSONObjectOptJSONObject.optInt("y"), jSONObjectOptJSONObject.optInt("x"));
                        boolean z10 = true;
                        if (jSONObjectOptJSONObject.optInt("up") != 1) {
                            z10 = false;
                        }
                        c4093l.f20475j = z10;
                        c4093l.f20470e = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_LEVEL);
                        if (c4093l.f20475j) {
                            c4093l.f20476k = jSONObjectOptJSONObject.optInt("mapsize");
                        } else {
                            c4093l.f20476k = 0;
                        }
                        c4094m.m17766a(c4093l);
                        arrayList.add(c4094m);
                    }
                    return arrayList;
                }
                return null;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public ArrayList<C4091j> m17761e() {
        ArrayList<C4091j> arrayList;
        ArrayList<C4091j> arrayList2;
        AppBaseMap appBaseMap = this.f20463c;
        ArrayList<C4091j> arrayList3 = null;
        if (appBaseMap == null) {
            return null;
        }
        String strOnHotcityGet = appBaseMap.OnHotcityGet();
        ArrayList<C4091j> arrayList4 = new ArrayList<>();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(strOnHotcityGet).optJSONArray("dataset");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                return null;
            }
            int i10 = 0;
            while (i10 < jSONArrayOptJSONArray.length()) {
                C4091j c4091j = new C4091j();
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                c4091j.f20456a = jSONObjectOptJSONObject.optInt("id");
                c4091j.f20457b = jSONObjectOptJSONObject.optString("name");
                c4091j.f20458c = jSONObjectOptJSONObject.optInt("mapsize");
                c4091j.f20459d = jSONObjectOptJSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                if (jSONObjectOptJSONObject.has(MapBundleKey.OfflineMapKey.OFFLINE_CHILD)) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                    if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0) {
                        arrayList2 = arrayList3;
                    } else {
                        ArrayList<C4091j> arrayList5 = new ArrayList<>();
                        int i11 = 0;
                        while (i11 < jSONArrayOptJSONArray2.length()) {
                            C4091j c4091j2 = new C4091j();
                            arrayList = arrayList3;
                            try {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i11);
                                c4091j2.f20456a = jSONObjectOptJSONObject2.optInt("id");
                                c4091j2.f20457b = jSONObjectOptJSONObject2.optString("name");
                                c4091j2.f20458c = jSONObjectOptJSONObject2.optInt("mapsize");
                                c4091j2.f20459d = jSONObjectOptJSONObject2.optInt(MapBundleKey.OfflineMapKey.OFFLINE_CITY_TYPE);
                                arrayList5.add(c4091j2);
                                i11++;
                                arrayList3 = arrayList;
                            } catch (JSONException e10) {
                                e = e10;
                            }
                        }
                        arrayList2 = arrayList3;
                        c4091j.m17744a(arrayList5);
                    }
                    i10++;
                    arrayList3 = arrayList2;
                } else {
                    arrayList2 = arrayList3;
                }
                arrayList4.add(c4091j);
                i10++;
                arrayList3 = arrayList2;
            }
            return arrayList4;
        } catch (JSONException e11) {
            e = e11;
            arrayList = arrayList3;
        }
        e.printStackTrace();
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public boolean m17764g(int i10) {
        AppBaseMap appBaseMap = this.f20463c;
        if (appBaseMap == null || i10 < 0) {
            return false;
        }
        if (i10 <= 2000 || i10 == 2912 || i10 == 2911 || i10 == 9000) {
            return appBaseMap.OnRecordReload(i10, false);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m17763f(int i10) {
        AppBaseMap appBaseMap = this.f20463c;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.OnRecordSuspend(0, true, i10);
    }

    /* JADX INFO: renamed from: g */
    private void m17748g() {
        m17749h();
        this.f20464d = new C4096o();
        a aVar = new a();
        f20462b = aVar;
        MessageCenter.registMessage(65289, aVar);
    }

    /* JADX INFO: renamed from: b */
    public void m17756b(InterfaceC4095n interfaceC4095n) {
        C4096o c4096o = this.f20464d;
        if (c4096o != null) {
            c4096o.m17769b(interfaceC4095n);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m17762e(int i10) {
        AppBaseMap appBaseMap = this.f20463c;
        if (appBaseMap == null || i10 < 0) {
            return false;
        }
        return appBaseMap.OnRecordSuspend(i10, false, 0);
    }

    /* JADX INFO: renamed from: b */
    public void m17755b() {
        MessageCenter.unregistMessage(65289, f20462b);
        this.f20463c.releaseFromOfflineMap();
        f20461a = null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m17760d(int i10) {
        AppBaseMap appBaseMap = this.f20463c;
        if (appBaseMap == null || i10 < 0) {
            return false;
        }
        if (i10 <= 2000 || i10 == 2912 || i10 == 2911 || i10 == 9000) {
            return appBaseMap.OnRecordStart(i10, false, 0);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public boolean m17758c(int i10) {
        AppBaseMap appBaseMap = this.f20463c;
        if (appBaseMap == null || i10 < 0) {
            return false;
        }
        return appBaseMap.OnRecordRemove(i10, false);
    }

    /* JADX INFO: renamed from: a */
    public void m17751a(InterfaceC4095n interfaceC4095n) {
        C4096o c4096o = this.f20464d;
        if (c4096o != null) {
            c4096o.m17768a(interfaceC4095n);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m17752a(int i10) {
        AppBaseMap appBaseMap = this.f20463c;
        if (appBaseMap == null || i10 < 0) {
            return false;
        }
        if (i10 <= 2000 || i10 == 2912 || i10 == 2911 || i10 == 9000) {
            return appBaseMap.OnRecordAdd(i10);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m17753a(boolean z10, boolean z11) {
        AppBaseMap appBaseMap = this.f20463c;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.OnRecordImport(z10, z11);
    }
}
