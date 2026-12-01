package com.baidu.navisdk.framework.interfaces.impl;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mapframework.location.LocationChangeListener;
import com.baidu.mapframework.location.LocationManager;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.adapter.BNaviCommonParams;
import com.baidu.navisdk.adapter.struct.VehicleConstant;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.C4577a;
import com.baidu.navisdk.comapi.routeplan.InterfaceC4578b;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4585b;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4876c0;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.motorbike.logic.plate.C5113c;
import com.baidu.navisdk.module.routepreference.AbstractC5262a;
import com.baidu.navisdk.module.routepreference.C5263b;
import com.baidu.navisdk.module.routepreference.C5264c;
import com.baidu.navisdk.module.routepreference.C5265d;
import com.baidu.navisdk.module.routepreference.C5269g;
import com.baidu.navisdk.module.routepreference.C5270h;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5351c;
import com.baidu.navisdk.module.trucknavi.preferences.C5352a;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.logic.AbstractC7364f;
import com.baidu.navisdk.util.logic.C7359a;
import com.baidu.navisdk.util.logic.C7361c;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.statistic.C7409u;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.impl.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4700g implements InterfaceC4578b {

    /* JADX INFO: renamed from: b */
    private static final Set<String> f22343b;

    /* JADX INFO: renamed from: a */
    private final ArrayList<C4876c0> f22344a = new ArrayList<>();

    static {
        HashSet hashSet = new HashSet();
        f22343b = hashSet;
        hashSet.add("起点");
        hashSet.add("终点");
        hashSet.add("地图上的点");
        hashSet.add("位置");
        hashSet.add("我的目的地");
        hashSet.add("结束");
        hashSet.add("目标位置");
        hashSet.add("[位置]");
        hashSet.add("目的地");
        hashSet.add("房源位置");
        hashSet.add("订单位置");
        hashSet.add("停车位置");
        hashSet.add("终点位置");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31, types: [int] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39, types: [int] */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r11v30, types: [int] */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX INFO: renamed from: b */
    private void m21202b(C4585b c4585b, AbstractC5262a abstractC5262a) {
        int i10;
        int i11;
        C5263b c5263b;
        int i12;
        String str;
        String str2;
        C5270h c5270hM25069a;
        ?? r10;
        boolean z10;
        ?? r11;
        abstractC5262a.m25049f(c4585b.f21871d);
        c4585b.f21871d = abstractC5262a.m25046e();
        Bundle bundle = c4585b.f21887t;
        if (BNSettingManager.isShowedDrivingHabitEnter() && (c4585b.f21871d & 1) == 1) {
            c4585b.f21872e = BNSettingManager.getRouteSortDrivingHabitValue();
        } else {
            c4585b.f21872e = 0;
        }
        int iM20435m = c4585b.m20435m();
        int iM20433k = c4585b.m20433k();
        C5263b c5263bMo23482b = abstractC5262a.mo23482b(iM20433k);
        Bundle bundle2 = c4585b.f21885r;
        if (bundle2 != null && bundle2.getParcelable("truckInfo") != null) {
            C5263b c5263b2 = (C5263b) c4585b.f21885r.getParcelable("truckInfo");
            try {
                JSONObject jSONObject = new JSONObject(c4585b.f21885r.getString("route_plan_trajectory_restore"));
                c4585b.f21885r.putString(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_ID, jSONObject.getString("id"));
                c4585b.f21885r.putInt(BNaviCommonParams.RoutePlanKey.EXTRA_KEY_TRAJECTORY_RESTORE_TYPE, jSONObject.getInt("type"));
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            c5263bMo23482b = c5263b2;
        }
        if (c5263bMo23482b == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RoutePlan", "repairPreference --> plateModel == null!!!!!");
                return;
            }
            return;
        }
        if (C5044f.m23195c().f24119c.f24314r0 && BNSettingManager.isNoviceMode()) {
            BNRouteGuider.getInstance().setActivityMode(1, true);
        }
        bundle.clear();
        c4585b.f21888u.clear();
        c4585b.m20423a(c5263bMo23482b.getPlate(iM20433k));
        bundle.putString("carNum", c5263bMo23482b.getPlateNumber(iM20433k));
        bundle.putString("carPA", c5263bMo23482b.getPlatePA(iM20433k));
        bundle.putInt(VehicleConstant.PlateBundleKey.POWER_TYPE, abstractC5262a.mo23480a(c4585b.m20421a()));
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RoutePlan", "repairPreference --> vehicleType = " + iM20435m + ", subVehicleType = " + iM20433k + ", plateModel = " + c5263bMo23482b);
        }
        if (iM20435m == 2 && (c5263bMo23482b instanceof C5113c)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RoutePlan", "repairPreference --> MOTOR！");
            }
            C5113c c5113c = (C5113c) c5263bMo23482b;
            String str3 = c5113c.f24640c;
            int i13 = c5113c.f24638a;
            bundle.putString("carCC", str3);
            bundle.putInt("plateType", i13);
            int i14 = c5113c.isEtc;
            if (i14 >= 0) {
                c4585b.f21888u.put("isEtc", String.valueOf(i14));
            }
            str = "";
            i11 = 1;
            i12 = iM20433k;
            i10 = iM20435m;
            str2 = "RoutePlan";
            c5263b = c5263bMo23482b;
        } else if (iM20435m == 3 && (c5263bMo23482b instanceof C5351c)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RoutePlan", "repairPreference --> TRUCK！");
            }
            C5351c c5351c = (C5351c) c5263bMo23482b;
            int iM25553A = c5351c.f26152a;
            if (TextUtils.isEmpty(c4585b.m20421a())) {
                iM25553A = C5352a.m25551m0().m25553A();
            }
            int i15 = c5351c.f26153b;
            int i16 = c5351c.f26161j;
            float f10 = c5351c.f26156e / 1000.0f;
            float fM25548b = c5351c.m25548b() / 1000.0f;
            float f11 = c5351c.f26162k / 1000.0f;
            float f12 = c5351c.f26157f / 1000.0f;
            float f13 = c5351c.f26159h / 1000.0f;
            float fM25543a = c5351c.m25543a() / 1000.0f;
            float f14 = c5351c.f26160i / 1000.0f;
            float f15 = c5351c.f26158g / 1000.0f;
            String str4 = c5351c.f26163l;
            int i17 = c5351c.f26155d;
            C5263b c5263b3 = c5263bMo23482b;
            int i18 = c5351c.f26154c;
            int iM25549c = c5351c.m25549c();
            int i19 = c5351c.f26167p;
            String str5 = c5351c.f26168q;
            bundle.putString(VehicleConstant.PlateBundleKey.OIL_COST, str4);
            bundle.putInt(VehicleConstant.PlateBundleKey.TRUCK_TYPE, iM25553A);
            bundle.putInt(VehicleConstant.PlateBundleKey.EMIS_LIMIT, i15);
            bundle.putFloat(VehicleConstant.PlateBundleKey.LOAD_WEIGHT, f11);
            bundle.putFloat(VehicleConstant.PlateBundleKey.TRUCK_HEIGHT, f12);
            bundle.putFloat(VehicleConstant.PlateBundleKey.TOTAL_WEIGHT, fM25548b != LlmConfig.TEMPERATURE_MIN ? fM25548b : f10);
            bundle.putFloat(VehicleConstant.PlateBundleKey.TRUCK_TALL, fM25543a != LlmConfig.TEMPERATURE_MIN ? fM25543a : f13);
            bundle.putFloat(VehicleConstant.PlateBundleKey.AXLE_WEIGHT, f14);
            bundle.putFloat(VehicleConstant.PlateBundleKey.TRUCK_WIDTH, f15);
            bundle.putInt("plateType", i17);
            bundle.putInt("axleCnt", i16);
            bundle.putInt("truckPowerType", i18);
            bundle.putInt("truckFuncOn", iM25549c);
            c4585b.f21888u.put("plateType", String.valueOf(i17));
            c4585b.f21888u.put("truckTrailer", String.valueOf(i19));
            int i20 = c5351c.isEtc;
            if (i20 >= 0) {
                c4585b.f21888u.put("isEtc", String.valueOf(i20));
            }
            if (!TextUtils.isEmpty(str5)) {
                c4585b.f21888u.put(VehicleConstant.PlateBundleKey.TRUCK_EXT, str5);
            }
            i12 = iM20433k;
            str = "";
            str2 = "RoutePlan";
            c5263b = c5263b3;
            i10 = iM20435m;
            i11 = 1;
        } else {
            C5263b c5263b4 = c5263bMo23482b;
            i10 = iM20435m;
            if (i10 == 1) {
                c5263b = c5263b4;
                if (c5263b instanceof C5269g) {
                    if (LogUtil.LOGGABLE) {
                        str2 = "RoutePlan";
                        LogUtil.m37974e(str2, "repairPreference --> CAR！");
                    } else {
                        str2 = "RoutePlan";
                    }
                    C5269g c5269g = (C5269g) c5263b;
                    int i21 = c5269g.f25730d;
                    if (i21 >= 0) {
                        c4585b.f21888u.put("etcClass", String.valueOf(i21));
                    }
                    int i22 = c5269g.f25731e;
                    if (i22 >= 0) {
                        c4585b.f21888u.put("etcColor", String.valueOf(i22));
                    }
                    int i23 = c5269g.isEtc;
                    if (i23 >= 0) {
                        c4585b.f21888u.put("isEtc", String.valueOf(i23));
                    }
                    c4585b.f21888u.put("carinfo_type", String.valueOf(c5269g.f25732f));
                    i12 = iM20433k;
                    i11 = 1;
                    if (i12 == 1) {
                        bundle.putInt(VehicleConstant.PlateBundleKey.POWER_TYPE, 1);
                        if (TextUtils.isEmpty(c4585b.m20421a())) {
                            str = "";
                            c5270hM25069a = C5270h.m25073a(str, BNSettingManager.getLocalChargingPrefer());
                        } else {
                            str = "";
                            c5270hM25069a = c5269g.m25069a();
                        }
                        if (c5270hM25069a == null) {
                            return;
                        }
                        String str6 = c5269g.f25737k + "|" + c5269g.f25738l + "|" + c5269g.f25739m;
                        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38121e("repairPreference --> pileBrandPrefers = " + c5270hM25069a.f25749g);
                            enumC7268i.m38121e("repairPreference --> brandName = ".concat(str6));
                            enumC7268i.m38121e("repairPreference --> brandId = " + c5269g.f25734h);
                            enumC7268i.m38121e("repairPreference --> pilePrefer = " + c5270hM25069a.f25748f);
                            enumC7268i.m38121e("repairPreference --> mileage = " + c5270hM25069a.f25743a);
                            enumC7268i.m38121e("repairPreference --> remainMileage = " + c5269g.m25072b());
                            enumC7268i.m38121e("repairPreference --> chargeStart = " + c5270hM25069a.f25744b);
                            enumC7268i.m38121e("repairPreference --> chargeEnd = " + c5270hM25069a.f25745c);
                            enumC7268i.m38121e("repairPreference --> routeChargePrefer = " + BNSettingManager.getRouteChargePrefer());
                        }
                        if (!TextUtils.isEmpty(c5270hM25069a.f25749g)) {
                            bundle.putString("charging_station_brand", c5270hM25069a.f25749g);
                        }
                        bundle.putString("car_series", str6);
                        bundle.putInt("car_model", c5269g.f25734h);
                        bundle.putInt("charging_preference", c5270hM25069a.f25748f);
                        int i24 = c5270hM25069a.f25743a;
                        if (i24 >= 0) {
                            bundle.putInt("official_mileage", i24);
                            bundle.putInt("manual_mileage", c5270hM25069a.f25743a);
                        }
                        int iM25072b = c5269g.m25072b();
                        if (iM25072b >= 0) {
                            bundle.putInt("remain_mileage", iM25072b);
                        }
                        bundle.putInt("charging_range_min", Math.min(100, Math.max(c5270hM25069a.f25744b, 0)));
                        bundle.putInt("charging_range_max", Math.min(100, Math.max(c5270hM25069a.f25745c, 0)));
                        bundle.putInt("real_mileage", c5270hM25069a.f25750h);
                        bundle.putInt("charging_intr", BNSettingManager.getNewEnergyChargeIntr());
                        bundle.putBoolean("is_info_update", (c5270hM25069a.f25743a == 400 && iM25072b == 400) ? false : true);
                        bundle.putInt("ne_route_preference", BNCommSettingManager.getInstance().getRouteChargePrefer());
                        C7409u.m39052u().f35525S = BNCommSettingManager.getInstance().getRouteChargePrefer();
                    } else {
                        str = "";
                    }
                } else {
                    i11 = 1;
                }
            } else {
                i11 = 1;
                c5263b = c5263b4;
            }
            i12 = iM20433k;
            str = "";
            str2 = "RoutePlan";
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(str2, "repairPreference --> CAR！");
            }
        }
        if (!TextUtils.isEmpty(c5263b.getAreaPlate())) {
            c4585b.f21888u.put("isAreaPlate", c5263b.getAreaPlate());
        }
        ArrayList<C4876c0> passportInfos = c5263b.getPassportInfos(i10, i12, c5263b.getPlate(i12));
        if (passportInfos.size() == this.f22344a.size() && passportInfos.containsAll(this.f22344a)) {
            i11 = 0;
        } else {
            this.f22344a.clear();
            this.f22344a.addAll(passportInfos);
        }
        Bundle[] passportBundleInfos = c5263b.getPassportBundleInfos(i10, i12, c5263b.getPlate(i12), i11);
        if (LogUtil.LOGGABLE) {
            LogUtil.printList(str2, "repairPreference", "passportInfos", passportBundleInfos == null ? null : Arrays.asList(passportBundleInfos));
            if (passportBundleInfos != null) {
                for (Bundle bundle3 : passportBundleInfos) {
                    bundle3.getString("pass_id", str);
                }
            }
        }
        if (passportBundleInfos != null && passportBundleInfos.length != 0) {
            bundle.putParcelableArray("passportInfos", passportBundleInfos);
        }
        Bundle bundle4 = c4585b.f21885r;
        if (bundle4 != null) {
            if (bundle4.containsKey("is_rp_by_third_point")) {
                z10 = false;
                r11 = c4585b.f21885r.getBoolean("is_rp_by_third_point", false);
            } else {
                z10 = false;
                r11 = 0;
            }
            r10 = r11;
            if (c4585b.f21885r.containsKey("from_baidumap")) {
                boolean z11 = c4585b.f21885r.getBoolean("from_baidumap", z10);
                ?? r12 = z10;
                if (z11) {
                    r12 = 2;
                }
                r10 = r11 + r12;
            }
            if (r10 > 0) {
                c4585b.f21888u.put("commonExt", Integer.valueOf(r10 == true ? 1 : 0));
            }
        } else {
            r10 = 0;
        }
        if (m21210d()) {
            m21215i(c4585b);
        }
        m21214h(c4585b);
        m21212f(c4585b);
        m21211e(c4585b);
        m21213g(c4585b);
        EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(str2, "repairPreference --> commonExt = 0b" + Integer.toBinaryString(r10));
            enumC7268i2.m38122e(str2, "repairPreference --> extraClientInfo = " + c4585b.f21888u);
        }
        C7411b.m39083r().m39087a("8.4.3", c4585b.m20421a(), null, null);
    }

    /* JADX INFO: renamed from: c */
    private void m21207c(RoutePlanNode routePlanNode) {
        C4906l c4906lM38669a;
        if (TextUtils.equals(routePlanNode.getName(), "我的位置")) {
            routePlanNode.mSensorAngle = C4666b.m21094y();
            routePlanNode.setFrom(3);
            routePlanNode.setNodeType(3);
            routePlanNode.setName("我的位置");
            routePlanNode.setDistrictID(C4666b.m21041d(routePlanNode.getDistrictID()));
            routePlanNode.setUID("");
            if (LocationManager.getInstance().isLocationValid()) {
                LocationManager.LocData curLocation = LocationManager.getInstance().getCurLocation((LocationChangeListener.CoordType) null);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RoutePlan", "calcRouteV2 --> curLocData = " + curLocation);
                }
                if (curLocation == null) {
                    return;
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RoutePlan", "calcRouteV2 --> curLocData.type = " + curLocation.type + ", curLocData.networkLocType = " + curLocation.networkLocType + ", curLocData.longitude = " + curLocation.longitude + ", curLocData.latitude = " + curLocation.latitude + ", curLocData.direction = " + curLocation.direction + ", curLocData.accuracy = " + curLocation.accuracy + ", curLocData.speed = " + curLocation.speed + ", curLocData.altitude = " + curLocation.altitude + ", curLocData.floorId = " + curLocation.floorId + ", curLocData.buildingId = " + curLocation.buildingId + ", curLocData.timestamps = " + curLocation.timestamps);
                }
                routePlanNode.setGeoPoint(C7286r.m38257a(new C7505c(curLocation.longitude, curLocation.latitude)));
                routePlanNode.setTimestamp(curLocation.timestamps);
                routePlanNode.mGPSAngle = -2.0f;
                routePlanNode.mGPSSpeed = -2.0f;
                if (curLocation.accuracy >= LlmConfig.TEMPERATURE_MIN) {
                    routePlanNode.mGPSAccuracy = curLocation.accuracy;
                } else {
                    routePlanNode.mGPSAccuracy = -2.0f;
                }
                routePlanNode.setFloorId(curLocation.floorId);
                routePlanNode.setBuildingID(curLocation.buildingId);
                if (EnumC7268i.f34754g0 && C7269i0.m38129a(C4665a.m20958c().m20959a()).m38137a(SettingParams.Key.VDR_MOCK_FOR_DEBUG, false) && TextUtils.isEmpty(routePlanNode.getFloorId()) && TextUtils.isEmpty(routePlanNode.mBuildingID) && (c4906lM38669a = C7361c.m38661l().m38669a(3, 10000)) != null) {
                    routePlanNode.setFloorId(c4906lM38669a.f23373p);
                    routePlanNode.setBuildingID(c4906lM38669a.f23374q);
                }
                if (curLocation.type == 61) {
                    routePlanNode.mLocType = 1;
                    routePlanNode.mGPSAngle = curLocation.direction;
                    routePlanNode.mGPSAccuracy = curLocation.accuracy;
                    routePlanNode.mGPSSpeed = curLocation.speed / 3.6f;
                    routePlanNode.mBias = curLocation.bias;
                    routePlanNode.mAltitude = (float) curLocation.altitude;
                    return;
                }
                if (curLocation.type != 161) {
                    routePlanNode.mLocType = 0;
                    return;
                }
                if ("wf".equalsIgnoreCase(curLocation.networkLocType)) {
                    routePlanNode.mLocType = 2;
                } else if ("cl".equalsIgnoreCase(curLocation.networkLocType)) {
                    routePlanNode.mLocType = 3;
                } else {
                    routePlanNode.mLocType = 0;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m21209d(RoutePlanNode routePlanNode) {
        if (TextUtils.equals(routePlanNode.getName(), "我的位置")) {
            AbstractC7364f abstractC7364fM38638j = C4820j.m21714i() ? C7359a.m38638j() : C7369k.m38753r();
            routePlanNode.mSensorAngle = C4666b.m21094y();
            routePlanNode.setFrom(3);
            routePlanNode.setNodeType(3);
            routePlanNode.setName("我的位置");
            routePlanNode.setDistrictID(C4666b.m21041d(routePlanNode.getDistrictID()));
            routePlanNode.setUID("");
            C4906l c4906lM38691a = abstractC7364fM38638j.m38691a();
            if (c4906lM38691a == null) {
                return;
            }
            LogUtil.out("RoutePlan", "calcRouteV2 --> curLocData.type = " + c4906lM38691a.f23366i + ", curLocData.networkLocType = " + c4906lM38691a.f23370m + ", curLocData.longitude = " + c4906lM38691a.f23359b + ", curLocData.latitude = " + c4906lM38691a.f23358a + ", curLocData.direction = " + c4906lM38691a.f23362e + ", curLocData.accuracy = " + c4906lM38691a.f23363f + ", curLocData.speed = " + c4906lM38691a.f23360c + ", curLocData.altitude = " + c4906lM38691a.f23365h + ", curLocData.floorId = " + c4906lM38691a.f23373p + ", curLocData.buildingId = " + c4906lM38691a.f23374q);
            routePlanNode.setGeoPoint(new GeoPoint((int) (c4906lM38691a.f23359b * 100000.0d), (int) (c4906lM38691a.f23358a * 100000.0d)));
            routePlanNode.mLocType = c4906lM38691a.f23368k;
            routePlanNode.mGPSAngle = c4906lM38691a.f23362e;
            routePlanNode.mGPSAccuracy = c4906lM38691a.f23363f;
            routePlanNode.mGPSSpeed = c4906lM38691a.f23360c / 3.6f;
            routePlanNode.mBias = c4906lM38691a.f23361d;
            routePlanNode.mAltitude = (float) c4906lM38691a.f23365h;
            routePlanNode.setFloorId(c4906lM38691a.f23373p);
            routePlanNode.setBuildingID(c4906lM38691a.f23374q);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m21211e(C4585b c4585b) {
        Bundle bundle = c4585b.f21885r;
        if (bundle != null && bundle.containsKey("is_from_llm")) {
            c4585b.f21888u.put("is_from_llm", Boolean.valueOf(bundle.getBoolean("is_from_llm", false)));
        }
        if (bundle == null || !bundle.containsKey("asr_to_service")) {
            return;
        }
        c4585b.f21888u.put("asr_to_service", bundle.getString("asr_to_service", null));
    }

    /* JADX INFO: renamed from: f */
    private void m21212f(C4585b c4585b) {
        if (c4585b.f21885r == null) {
            c4585b.f21885r = new Bundle();
        }
        int iM20435m = c4585b.m20435m();
        Bundle bundle = c4585b.f21885r;
        if (iM20435m == 3) {
            bundle.putString("data_monitor_sub_key", "c44051100db34fec");
        } else {
            bundle.putString("data_monitor_sub_key", "4dac77dcbb6c809b");
        }
    }

    /* JADX INFO: renamed from: g */
    private void m21213g(C4585b c4585b) {
        Bundle bundle = c4585b.f21885r;
        if (bundle == null || !bundle.containsKey("dxm_inherit")) {
            return;
        }
        c4585b.f21888u.put("dxm_inherit", bundle.getString("dxm_inherit", "0"));
    }

    /* JADX INFO: renamed from: h */
    private void m21214h(C4585b c4585b) {
        int i10 = c4585b.f21873f;
        if (i10 == 7 || i10 == 35 || i10 == 64) {
            ArrayList arrayList = new ArrayList();
            RoutePlanNode routePlanNode = c4585b.f21868a;
            if (routePlanNode != null) {
                arrayList.add(routePlanNode);
            }
            List<RoutePlanNode> list = c4585b.f21870c;
            if (list != null) {
                arrayList.addAll(list);
            }
            RoutePlanNode routePlanNode2 = c4585b.f21869b;
            if (routePlanNode2 != null) {
                arrayList.add(routePlanNode2);
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                RoutePlanNode routePlanNode3 = (RoutePlanNode) it.next();
                if (routePlanNode3 != null) {
                    JSONObject jSONObject = new JSONObject();
                    Bundle userInfo = routePlanNode3.getUserInfo();
                    Iterator it2 = it;
                    if (TextUtils.equals(routePlanNode3.getName(), "我的位置") || userInfo == null) {
                        boolean z11 = z10;
                        GeoPoint geoPoint = routePlanNode3.getGeoPoint() == null ? new GeoPoint() : routePlanNode3.getGeoPoint();
                        try {
                            jSONObject.put("selected", "0");
                            jSONObject.put("keyword", routePlanNode3.getName());
                            jSONObject.put("xy", (((double) geoPoint.getLongitudeE6()) / 100000.0d) + SystemInfoUtil.COMMA + (((double) geoPoint.getLatitudeE6()) / 100000.0d));
                            jSONObject.put("uid", routePlanNode3.getUID());
                        } catch (JSONException e10) {
                            EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
                            if (enumC7268i.m38114b()) {
                                enumC7268i.m38122e("RoutePlan", "setOpenApiPositions --> parse node exception node = " + routePlanNode3);
                                enumC7268i.m38122e("RoutePlan", "setOpenApiPositions --> e = " + e10);
                            }
                        }
                        z10 = z11;
                    } else {
                        boolean z12 = z10;
                        boolean z13 = userInfo.getBoolean("open_api_reselect", false);
                        GeoPoint geoPointM38257a = C7286r.m38257a(new C7505c(userInfo.getDouble("open_api_ori_point_x", 0.0d), userInfo.getDouble("open_api_ori_point_y", 0.0d)));
                        String string = userInfo.getString("open_api_ori_name", "");
                        String str = (((double) geoPointM38257a.getLongitudeE6()) / 100000.0d) + SystemInfoUtil.COMMA + (((double) geoPointM38257a.getLatitudeE6()) / 100000.0d);
                        String string2 = userInfo.getString("open_api_ori_uid", "");
                        boolean z14 = z12 || z13;
                        try {
                            jSONObject.put("selected", z13 ? "1" : "0");
                            jSONObject.put("keyword", string);
                            jSONObject.put("xy", str);
                            jSONObject.put("uid", string2);
                        } catch (JSONException e11) {
                            EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_PLAN;
                            if (enumC7268i2.m38114b()) {
                                enumC7268i2.m38122e("RoutePlan", "setOpenApiPositions --> parse node exception node = " + routePlanNode3);
                                enumC7268i2.m38122e("RoutePlan", "setOpenApiPositions --> e = " + e11);
                            }
                        }
                        z10 = z14;
                    }
                    JSONArray jSONArray2 = jSONArray;
                    jSONArray2.put(jSONObject);
                    jSONArray = jSONArray2;
                    it = it2;
                }
            }
            JSONArray jSONArray3 = jSONArray;
            boolean z15 = z10;
            EnumC7268i enumC7268i3 = EnumC7268i.B4NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RoutePlan", "setOpenApiPositions --> positions = " + jSONArray3);
            }
            if (z15) {
                c4585b.f21873f = 64;
                if (c4585b.f21888u == null) {
                    c4585b.f21888u = new HashMap();
                }
                c4585b.f21888u.put("last_openapi_positions", jSONArray3);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m21215i(C4585b c4585b) {
        Bundle bundle = c4585b.f21885r;
        int i10 = bundle != null ? bundle.getInt("push_type", 0) : 0;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isVehicleSystem", m21210d());
            jSONObject.put("push_type", i10);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        c4585b.f21888u.put("vehicle_system_info", jSONObject);
    }

    @Override // com.baidu.navisdk.comapi.routeplan.InterfaceC4578b
    /* JADX INFO: renamed from: a */
    public void mo20390a(C4585b c4585b, boolean z10) {
        int iM20435m = c4585b.m20435m();
        int iM20433k = c4585b.m20433k();
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("calcRouteV2 --> vehicle = " + iM20435m + ", subVehicle = " + iM20433k);
            ArrayList arrayList = new ArrayList();
            arrayList.add(c4585b.f21868a);
            List<RoutePlanNode> list = c4585b.f21870c;
            if (list != null) {
                arrayList.addAll(list);
            }
            arrayList.add(c4585b.f21869b);
            enumC7268i.m38106a("RoutePlan", "beforeUpdateRpNodes", "nodeList", arrayList);
        }
        int i10 = c4585b.f21876i;
        boolean z11 = i10 == 0 || i10 == 2;
        m21205b(c4585b.f21868a, z10, iM20435m, iM20433k, z11);
        m21201a(c4585b.f21870c, z10, iM20435m, iM20433k, z11);
        m21200a(c4585b.f21869b, z10, iM20435m, iM20433k, z11);
        if (enumC7268i.m38114b()) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(c4585b.f21868a);
            List<RoutePlanNode> list2 = c4585b.f21870c;
            if (list2 != null) {
                arrayList2.addAll(list2);
            }
            arrayList2.add(c4585b.f21869b);
            enumC7268i.m38106a("RoutePlan", "afterUpdateRpNodes", "nodeList", arrayList2);
            try {
                enumC7268i.m38122e("RoutePlan", "calcRouteV2 --> hasOnEvent=" + C7409u.m39052u().m39069q());
                m21195a(c4585b.f21873f, c4585b.f21868a);
                enumC7268i.m38122e("[[[checkList_RoutePlan]]]", "calcRouteV2 --> startNode" + c4585b.f21868a);
                enumC7268i.m38122e("[[[checkList_RoutePlan]]]", "calcRouteV2 --> endNode" + c4585b.f21869b);
            } catch (Exception e10) {
                EnumC7268i.ROUTE_PLAN.m38122e("RoutePlan", "calcRouteV2 --> exception = " + e10);
            }
        }
    }

    @Override // com.baidu.navisdk.comapi.routeplan.InterfaceC4578b
    /* JADX INFO: renamed from: a */
    public void mo20388a(int i10) {
        C5265d.m25064i().m25066g(i10);
    }

    @Override // com.baidu.navisdk.comapi.routeplan.InterfaceC4578b
    /* JADX INFO: renamed from: a */
    public int mo20387a() {
        int i10;
        boolean zMo38645g = C7369k.m38753r().mo38645g();
        boolean zM38769m = C7369k.m38753r().m38769m();
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoutePlan", "calcRouteInner (1087): --> gpsEnabled: " + zMo38645g + ", locValid: " + zM38769m);
        }
        if (zMo38645g) {
            i10 = zM38769m ? 1 : 2;
        } else {
            i10 = 0;
        }
        if (i10 == 1) {
            if (System.currentTimeMillis() - C7369k.m38753r().m38702e() > 5000) {
                return 2;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    private void m21196a(C4585b c4585b, AbstractC5262a abstractC5262a) {
        LogUtil.m37974e("RoutePlan", "repairData networkMode:" + c4585b.f21876i);
        if (c4585b.f21876i == -1) {
            c4585b.f21876i = abstractC5262a.mo23484c();
        }
        m21202b(c4585b, abstractC5262a);
        m21206c(c4585b);
        m21208d(c4585b);
    }

    /* JADX INFO: renamed from: d */
    private void m21208d(C4585b c4585b) {
        if (c4585b.f21885r == null) {
            c4585b.f21885r = new Bundle();
        }
        Bundle bundle = c4585b.f21885r;
        int iM20435m = c4585b.m20435m();
        if (bundle.containsKey("isNovice")) {
            boolean z10 = bundle.getBoolean("isNovice", false);
            if (iM20435m == 0 || iM20435m == 1) {
                BNSettingManager.putNavPreferMode(z10 ? 1 : 0);
                return;
            }
            return;
        }
        if (iM20435m != 0 && iM20435m != 1) {
            bundle.putBoolean("isNovice", false);
        } else {
            bundle.putBoolean("isNovice", BNSettingManager.isNoviceMode());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21201a(List<RoutePlanNode> list, boolean z10, int i10, int i11, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (RoutePlanNode routePlanNode : list) {
            if (routePlanNode != null) {
                m21197a(routePlanNode);
                m21199a(routePlanNode, z11);
                m21204b(routePlanNode, z11);
                m21198a(routePlanNode, i10, i11, true);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21200a(RoutePlanNode routePlanNode, boolean z10, int i10, int i11, boolean z11) {
        if (routePlanNode == null) {
            return;
        }
        m21197a(routePlanNode);
        m21199a(routePlanNode, z11);
        m21204b(routePlanNode, z11);
        m21198a(routePlanNode, i10, i11, false);
        if (z10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RoutePlan", "calcRouteV2 --> updateEndNode, endNodeName = " + routePlanNode.mName);
            }
            m21203b(routePlanNode);
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m21210d() {
        Activity activityM20961b = C4665a.m20958c().m20961b();
        if (activityM20961b != null) {
            return ScreenUtil.isTablet(activityM20961b.getResources().getConfiguration());
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m21197a(RoutePlanNode routePlanNode) {
        GeoPoint geoPoint = routePlanNode.mGeoPoint;
        if (geoPoint == null || geoPoint.isValid()) {
            return;
        }
        routePlanNode.mGeoPoint = new GeoPoint();
    }

    /* JADX INFO: renamed from: a */
    private void m21199a(RoutePlanNode routePlanNode, boolean z10) {
        boolean zM23224a = C5044f.m23195c().f24116a0.m23224a();
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoutePlan", "updateFrom --> isCloudUpdateType = " + zM23224a + ", node = " + routePlanNode);
        }
        if (C4820j.m21710e() && zM23224a) {
            if (TextUtils.equals(routePlanNode.mName, "我的位置")) {
                routePlanNode.setFrom(3);
                return;
            }
            if (!TextUtils.isEmpty(routePlanNode.mUID) && !z10) {
                routePlanNode.setFrom(0);
                return;
            }
            if (routePlanNode.mFrom == 2) {
                routePlanNode.setFrom(2);
                return;
            }
            GeoPoint geoPoint = routePlanNode.mGeoPoint;
            if (geoPoint != null && geoPoint.isValid()) {
                routePlanNode.setFrom(1);
                return;
            } else {
                routePlanNode.setFrom(2);
                return;
            }
        }
        if (TextUtils.equals(routePlanNode.mName, "我的位置")) {
            routePlanNode.setFrom(3);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21198a(RoutePlanNode routePlanNode, int i10, int i11, boolean z10) {
        C4577a.a aVar = C4577a.f21849b;
        aVar.m20385a().m20384b(routePlanNode);
        if (z10 && i10 == 1 && i11 == 1) {
            if (routePlanNode.mIconType > 0 || !aVar.m20385a().m20383a(routePlanNode)) {
                return;
            }
            routePlanNode.setIconType(1);
            return;
        }
        routePlanNode.setIconType(0);
    }

    /* JADX INFO: renamed from: a */
    private void m21195a(int i10, RoutePlanNode routePlanNode) {
        if (routePlanNode == null) {
            return;
        }
        if (routePlanNode.mSensorAngle < LlmConfig.TEMPERATURE_MIN && "我的位置".equals(routePlanNode.getName())) {
            LogUtil.m37974e("[[[checkList_RoutePlan]]]", "calcRouteV2 startNode 传感器角度异常");
            if (i10 != 43) {
                TTSPlayerControl.playXDTTSText("传感器角度异常", 1);
            }
        }
        if (routePlanNode.mDistrictID < 0) {
            LogUtil.m37974e("[[[checkList_RoutePlan]]]", "calcRouteV2 startNode 城市 id 异常");
        }
        if (routePlanNode.getNodeType() == 2 || routePlanNode.getNodeType() == 4) {
            return;
        }
        GeoPoint geoPoint = routePlanNode.mGeoPoint;
        if (geoPoint == null || !geoPoint.isValid()) {
            LogUtil.m37974e("[[[checkList_RoutePlan]]]", "calcRouteV2 startNode 引导坐标经纬度异常");
        }
    }

    @Override // com.baidu.navisdk.comapi.routeplan.InterfaceC4578b
    /* JADX INFO: renamed from: a */
    public void mo20389a(C4585b c4585b) {
        AbstractC5262a abstractC5262aM25058d = C5264c.m25058d(c4585b.m20435m());
        int nodePrefer = c4585b.f21868a.getNodePrefer();
        if (nodePrefer == 0) {
            nodePrefer = 1;
        }
        List<RoutePlanNode> list = c4585b.f21870c;
        int size = (list == null || list.size() <= 0) ? 0 : c4585b.f21870c.size();
        int[] iArr = new int[size + 1];
        iArr[0] = abstractC5262aM25058d.m25042a(nodePrefer);
        LogUtil.out("RoutePlan", "calcRouteV2 --> viasPrefer viaNodeSize = " + size);
        List<RoutePlanNode> list2 = c4585b.f21870c;
        if (list2 != null && list2.size() > 0) {
            Random random = new Random();
            for (int i10 = 0; i10 < size; i10++) {
                RoutePlanNode routePlanNode = c4585b.f21870c.get(i10);
                int nodePrefer2 = routePlanNode.getNodePrefer();
                if (LogUtil.LOGGABLE) {
                    LogUtil.out("RoutePlan", "calcRouteV2 --> viasPrefer viaNode preference = " + nodePrefer2);
                }
                if (nodePrefer2 != 0) {
                    iArr[i10 + 1] = abstractC5262aM25058d.m25042a(nodePrefer2);
                } else {
                    iArr[i10 + 1] = iArr[i10];
                }
                if ("0".equals(routePlanNode.getId())) {
                    int iAbs = Math.abs(random.nextInt());
                    if (iAbs != Integer.MAX_VALUE) {
                        iAbs++;
                    }
                    routePlanNode.setId(iAbs);
                }
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RoutePlan", "calcRouteV2 --> viasPrefer = " + Arrays.toString(iArr));
        }
        c4585b.f21882o = iArr;
    }

    /* JADX INFO: renamed from: c */
    private void m21206c(C4585b c4585b) {
        BNRoutePlaner.getInstance().m20499f(c4585b.f21873f);
    }

    @Override // com.baidu.navisdk.comapi.routeplan.InterfaceC4578b
    /* JADX INFO: renamed from: c */
    public void mo20394c() {
        C4906l c4906lM38691a = C7359a.m38638j().m38691a();
        if (c4906lM38691a == null || !c4906lM38691a.m22381b()) {
            return;
        }
        String str = c4906lM38691a.f23371n;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RoutePlan", "calcRouteV2() roadLoc:" + str);
        }
        if (!TextUtils.isEmpty(str)) {
            JNIGuidanceControl.getInstance().setStartPosLocInfo(str);
        } else {
            JNIGuidanceControl.getInstance().setStartPosLocInfo("");
        }
    }

    @Override // com.baidu.navisdk.comapi.routeplan.InterfaceC4578b
    /* JADX INFO: renamed from: b */
    public int mo20391b(int i10) {
        return C5264c.m25059e(i10);
    }

    @Override // com.baidu.navisdk.comapi.routeplan.InterfaceC4578b
    /* JADX INFO: renamed from: b */
    public void mo20392b() {
        C7369k.m38753r().m38772p();
    }

    @Override // com.baidu.navisdk.comapi.routeplan.InterfaceC4578b
    /* JADX INFO: renamed from: b */
    public void mo20393b(C4585b c4585b) {
        m21196a(c4585b, C5264c.m25058d(c4585b.m20435m()));
    }

    /* JADX INFO: renamed from: b */
    private void m21205b(RoutePlanNode routePlanNode, boolean z10, int i10, int i11, boolean z11) {
        if (routePlanNode == null) {
            return;
        }
        m21197a(routePlanNode);
        m21199a(routePlanNode, z11);
        m21204b(routePlanNode, z11);
        m21198a(routePlanNode, i10, i11, false);
        if (z10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RoutePlan", "calcRouteV2 --> updateStartNode, startNodeName = " + routePlanNode.mName);
            }
            m21203b(routePlanNode);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m21204b(RoutePlanNode routePlanNode, boolean z10) {
        boolean zM23224a = C5044f.m23195c().f24116a0.m23224a();
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RoutePlan", "updateNodeType --> isCloudUpdateType = " + zM23224a + ", node = " + routePlanNode);
        }
        if (C4820j.m21710e() && zM23224a) {
            if (TextUtils.equals(routePlanNode.mName, "我的位置")) {
                if (routePlanNode.getNodeType() != 3) {
                    enumC7268i.m38104a("node type err: " + routePlanNode.getNodeType());
                }
                routePlanNode.setNodeType(3);
                return;
            }
            if (routePlanNode.mNodeType == 4) {
                routePlanNode.setNodeType(4);
                return;
            }
            if (!TextUtils.isEmpty(routePlanNode.mUID) && !z10) {
                routePlanNode.setNodeType(0);
                return;
            }
            if (routePlanNode.mNodeType == 2) {
                routePlanNode.setNodeType(2);
                return;
            }
            GeoPoint geoPoint = routePlanNode.mGeoPoint;
            if (geoPoint != null && geoPoint.isValid()) {
                boolean zIsEmpty = TextUtils.isEmpty(routePlanNode.mName);
                boolean zContains = f22343b.contains(routePlanNode.mName);
                if (!routePlanNode.isUserPokingPoint && !zIsEmpty && !zContains && !z10) {
                    routePlanNode.setNodeType(5);
                    return;
                }
                routePlanNode.setNodeType(1);
                routePlanNode.setUserPokingPoint(true);
                if (zIsEmpty) {
                    routePlanNode.mName = "地图上的点";
                    return;
                }
                return;
            }
            routePlanNode.setNodeType(2);
            return;
        }
        if (TextUtils.equals(routePlanNode.mName, "我的位置")) {
            if (routePlanNode.getNodeType() != 3) {
                enumC7268i.m38104a("node type err: " + routePlanNode.getNodeType());
            }
            routePlanNode.setNodeType(3);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m21203b(RoutePlanNode routePlanNode) {
        if (TextUtils.equals(routePlanNode.getName(), "我的位置")) {
            if (C4820j.m21710e()) {
                m21207c(routePlanNode);
            } else {
                m21209d(routePlanNode);
            }
        }
    }
}
