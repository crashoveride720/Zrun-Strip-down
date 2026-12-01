package com.baidu.navisdk.module.park;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.baidu.location.LocationConst;
import com.baidu.mapframework.location.LocationChangeListener;
import com.baidu.mapframework.location.LocationManager;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.park.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5203a implements Serializable {

    /* JADX INFO: renamed from: h */
    private Bitmap f25356h;

    /* JADX INFO: renamed from: a */
    private String f25349a = "";

    /* JADX INFO: renamed from: b */
    private String f25350b = "";

    /* JADX INFO: renamed from: c */
    private String f25351c = "";

    /* JADX INFO: renamed from: d */
    private String f25352d = "";

    /* JADX INFO: renamed from: e */
    private int f25353e = -1;

    /* JADX INFO: renamed from: f */
    private String f25354f = "";

    /* JADX INFO: renamed from: g */
    private int f25355g = 0;

    /* JADX INFO: renamed from: i */
    private String f25357i = "";

    /* JADX INFO: renamed from: j */
    private String f25358j = "";

    /* JADX INFO: renamed from: k */
    private double f25359k = 0.0d;

    /* JADX INFO: renamed from: l */
    private double f25360l = 0.0d;

    /* JADX INFO: renamed from: m */
    private double f25361m = 0.0d;

    /* JADX INFO: renamed from: n */
    private double f25362n = 0.0d;

    /* JADX INFO: renamed from: o */
    private String f25363o = "";

    /* JADX INFO: renamed from: p */
    private String f25364p = "";

    /* JADX INFO: renamed from: c */
    public static C5203a m24616c(String str) {
        C5203a c5203a = new C5203a();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                c5203a.f25349a = jSONObject.optString(LocationConst.PoiDataConst.KEY_INDOOR_PARKING_LOT_UID, "");
                c5203a.f25350b = jSONObject.optString(LocationConst.PoiDataConst.KEY_INDOOR_PARK_UID, "");
                c5203a.f25351c = jSONObject.optString(LocationConst.PoiDataConst.KEY_INDOOR_AREA, "");
                c5203a.f25352d = jSONObject.optString(LocationConst.PoiDataConst.KEY_INDOOR_PARKING_LOT_NUM, "");
                c5203a.f25354f = jSONObject.optString(LocationConst.PoiDataConst.KEY_INDOOR_LOC_NAME, "");
                c5203a.f25353e = jSONObject.optInt(LocationConst.PoiDataConst.KEY_INDOOR_USER_STATUS, 0);
                c5203a.f25355g = jSONObject.optInt(LocationConst.PoiDataConst.KEY_INDOOR_LOC_TYPE, 0);
                c5203a.f25363o = jSONObject.optString("floor", "");
                c5203a.f25364p = jSONObject.optString("building_id", "");
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            LocationManager.LocData curLocation = LocationManager.getInstance().getCurLocation(LocationChangeListener.CoordType.CoordType_BD09LL);
            LocationManager.LocData curLocation2 = LocationManager.getInstance().getCurLocation((LocationChangeListener.CoordType) null);
            c5203a.f25360l = curLocation.latitude;
            c5203a.f25359k = curLocation.longitude;
            c5203a.f25362n = curLocation2.latitude;
            c5203a.f25361m = curLocation2.longitude;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNRouteSaveParkData", "parseSaveParkData: saveParkData = " + c5203a);
            }
        }
        return c5203a;
    }

    /* JADX INFO: renamed from: a */
    public String m24617a() {
        return this.f25354f;
    }

    /* JADX INFO: renamed from: b */
    public String m24620b() {
        return this.f25350b;
    }

    /* JADX INFO: renamed from: d */
    public String m24623d() {
        return this.f25349a;
    }

    /* JADX INFO: renamed from: e */
    public String m24624e() {
        return this.f25357i;
    }

    /* JADX INFO: renamed from: f */
    public Bitmap m24625f() {
        return this.f25356h;
    }

    /* JADX INFO: renamed from: g */
    public String m24626g() {
        return this.f25364p;
    }

    /* JADX INFO: renamed from: h */
    public String m24627h() {
        return this.f25363o;
    }

    /* JADX INFO: renamed from: i */
    public double m24628i() {
        return this.f25360l;
    }

    /* JADX INFO: renamed from: j */
    public double m24629j() {
        return this.f25362n;
    }

    /* JADX INFO: renamed from: k */
    public double m24630k() {
        return this.f25359k;
    }

    /* JADX INFO: renamed from: l */
    public double m24631l() {
        return this.f25361m;
    }

    /* JADX INFO: renamed from: m */
    public String m24632m() {
        return this.f25358j;
    }

    /* JADX INFO: renamed from: n */
    public boolean m24633n() {
        return (TextUtils.isEmpty(this.f25352d) || TextUtils.isEmpty(this.f25349a)) ? false : true;
    }

    public String toString() {
        return "BNRouteSaveParkData{\n\t indoorParkingLotUid='" + this.f25349a + "'\n\t indoorParkUid='" + this.f25350b + "'\n\t indoorArea='" + this.f25351c + "'\n\t indoorParkingLotNum='" + this.f25352d + "'\n\t indoorUserStatus=" + this.f25353e + "\n\t indoorLocName='" + this.f25354f + "'\n\t indoorLocType=" + this.f25355g + "\n\t saveParkBitMap=" + this.f25356h + "\n\t photoPicPath='" + this.f25357i + "'\n\t saveParkTimeStr='" + this.f25358j + "'\n\t saveParkLng=" + this.f25359k + "\n\t saveParkLat=" + this.f25360l + "\n\t saveParkLngBd09Mc=" + this.f25361m + "\n\t saveParkLatBd09Mc=" + this.f25362n + "\n\t saveParkFloor='" + this.f25363o + "'\n\t saveParkBuildingId='" + this.f25364p + "'}";
    }

    /* JADX INFO: renamed from: a */
    public void m24618a(Bitmap bitmap) {
        this.f25356h = bitmap;
    }

    /* JADX INFO: renamed from: b */
    public void m24621b(String str) {
        this.f25358j = str;
    }

    /* JADX INFO: renamed from: a */
    public void m24619a(String str) {
        this.f25357i = str;
    }

    /* JADX INFO: renamed from: c */
    public String m24622c() {
        return this.f25352d;
    }
}
