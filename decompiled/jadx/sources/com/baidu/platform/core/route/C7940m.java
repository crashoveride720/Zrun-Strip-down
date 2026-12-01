package com.baidu.platform.core.route;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import com.baidu.mapapi.search.core.VehicleInfo;
import com.baidu.mapapi.search.route.TransitRouteLine;
import com.baidu.mapapi.search.route.TransitRouteResult;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.umeng.analytics.pro.C11869f;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.core.route.m */
/* JADX INFO: loaded from: classes3.dex */
public class C7940m extends C7939l {
    /* JADX WARN: Code duplicated, block: B:40:0x009a  */
    /* JADX INFO: renamed from: a */
    private boolean m42615a(String str, TransitRouteResult transitRouteResult) {
        JSONArray jSONArray;
        int i10;
        RouteNode routeNode;
        int i11 = 0;
        if (str == null || str.length() <= 0) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
            if (jSONObjectOptJSONObject == null) {
                return false;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt(C11869f.f67394U);
            if (iOptInt != 0) {
                if (iOptInt == 1) {
                    transitRouteResult.error = SearchResult.ERRORNO.ST_EN_TOO_NEAR;
                    return true;
                }
                if (iOptInt != 200) {
                    return false;
                }
                transitRouteResult.error = SearchResult.ERRORNO.NOT_SUPPORT_BUS_2CITY;
                return true;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bus");
            if (jSONObjectOptJSONObject2 == null) {
                return false;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("taxi");
            if (jSONObjectOptJSONObject3 != null) {
                transitRouteResult.setTaxiInfo(m42616b(jSONObjectOptJSONObject3));
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("option");
            if (jSONObjectOptJSONObject4 == null) {
                return false;
            }
            RouteNode routeNodeM42617c = m42617c(jSONObjectOptJSONObject4, "start");
            RouteNode routeNodeM42617c2 = m42617c(jSONObjectOptJSONObject4, "end");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("routes");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            int i12 = 0;
            while (i12 < jSONArrayOptJSONArray.length()) {
                JSONObject jSONObject2 = (JSONObject) ((JSONObject) jSONArrayOptJSONArray.opt(i12)).optJSONArray("legs").opt(i11);
                if (jSONObject2 == null) {
                    jSONArray = jSONArrayOptJSONArray;
                    i10 = i11;
                    routeNode = routeNodeM42617c2;
                } else {
                    TransitRouteLine transitRouteLine = new TransitRouteLine();
                    transitRouteLine.setDistance(jSONObject2.optInt("distance"));
                    transitRouteLine.setDuration(jSONObject2.optInt("duration"));
                    transitRouteLine.setStarting(routeNodeM42617c);
                    transitRouteLine.setTerminal(routeNodeM42617c2);
                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("steps");
                    if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                        jSONArray = jSONArrayOptJSONArray;
                        i10 = i11;
                        routeNode = routeNodeM42617c2;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        int i13 = i11;
                        while (i13 < jSONArrayOptJSONArray2.length()) {
                            JSONArray jSONArrayOptJSONArray3 = jSONArrayOptJSONArray2.optJSONObject(i13).optJSONArray("step");
                            if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray3.optJSONObject(i11);
                                TransitRouteLine.TransitStep transitStep = new TransitRouteLine.TransitStep();
                                transitStep.setEntrace(RouteNode.location(CoordUtil.decodeLocation(jSONObjectOptJSONObject5.optString("start_location"))));
                                transitStep.setExit(RouteNode.location(CoordUtil.decodeLocation(jSONObjectOptJSONObject5.optString("end_location"))));
                                if (jSONObjectOptJSONObject5.optInt("type") == 5) {
                                    transitStep.setStepType(TransitRouteLine.TransitStep.TransitRouteStepType.WAKLING);
                                } else {
                                    transitStep.setStepType(TransitRouteLine.TransitStep.TransitRouteStepType.BUSLINE);
                                }
                                transitStep.setInstructions(m42619d(jSONObjectOptJSONObject5.optString("instructions")));
                                transitStep.setDistance(jSONObjectOptJSONObject5.optInt("distance"));
                                transitStep.setDuration(jSONObjectOptJSONObject5.optInt("duration"));
                                transitStep.setPathString(jSONObjectOptJSONObject5.optString("path"));
                                if (jSONObjectOptJSONObject5.has("vehicle")) {
                                    transitStep.setVehicleInfo(m42618c(jSONObjectOptJSONObject5.optString("vehicle")));
                                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("vehicle");
                                    transitStep.getEntrance().setUid(jSONObjectOptJSONObject6.optString("start_uid"));
                                    transitStep.getEntrance().setTitle(jSONObjectOptJSONObject6.optString("start_name"));
                                    transitStep.getExit().setUid(jSONObjectOptJSONObject6.optString("end_uid"));
                                    transitStep.getExit().setTitle(jSONObjectOptJSONObject6.optString("end_name"));
                                    if (jSONObjectOptJSONObject6.optInt("type") == 1) {
                                        transitStep.setStepType(TransitRouteLine.TransitStep.TransitRouteStepType.SUBWAY);
                                    } else {
                                        transitStep.setStepType(TransitRouteLine.TransitStep.TransitRouteStepType.BUSLINE);
                                    }
                                }
                                arrayList2.add(transitStep);
                            }
                            i13++;
                            i11 = i11;
                            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                            routeNodeM42617c2 = routeNodeM42617c2;
                        }
                        jSONArray = jSONArrayOptJSONArray;
                        i10 = i11;
                        routeNode = routeNodeM42617c2;
                        transitRouteLine.setSteps(arrayList2);
                        arrayList.add(transitRouteLine);
                    }
                }
                i12++;
                i11 = i10;
                jSONArrayOptJSONArray = jSONArray;
                routeNodeM42617c2 = routeNode;
            }
            transitRouteResult.setRoutelines(arrayList);
            return true;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private TaxiInfo m42616b(JSONObject jSONObject) {
        float fOptDouble;
        float fOptDouble2;
        float fOptDouble3;
        if (jSONObject == null) {
            return null;
        }
        TaxiInfo taxiInfo = new TaxiInfo();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("detail");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.opt(i10);
            if (jSONObject2 != null && jSONObject2.optString(MapParams.PanoramaKeys.DESC).contains("白天")) {
                fOptDouble = (float) jSONObject2.optDouble("km_price");
                fOptDouble2 = (float) jSONObject2.optDouble("start_price");
                fOptDouble3 = (float) jSONObject2.optDouble("total_price");
                taxiInfo.setDesc(jSONObject.optString("remark"));
                taxiInfo.setDistance(jSONObject.optInt("distance"));
                taxiInfo.setDuration(jSONObject.optInt("duration"));
                taxiInfo.setTotalPrice(fOptDouble3);
                taxiInfo.setStartPrice(fOptDouble2);
                taxiInfo.setPerKMPrice(fOptDouble);
                return taxiInfo;
            }
        }
        fOptDouble = LlmConfig.TEMPERATURE_MIN;
        fOptDouble2 = 0.0f;
        fOptDouble3 = 0.0f;
        taxiInfo.setDesc(jSONObject.optString("remark"));
        taxiInfo.setDistance(jSONObject.optInt("distance"));
        taxiInfo.setDuration(jSONObject.optInt("duration"));
        taxiInfo.setTotalPrice(fOptDouble3);
        taxiInfo.setStartPrice(fOptDouble2);
        taxiInfo.setPerKMPrice(fOptDouble);
        return taxiInfo;
    }

    /* JADX INFO: renamed from: c */
    private VehicleInfo m42618c(String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e10) {
            e10.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        VehicleInfo vehicleInfo = new VehicleInfo();
        vehicleInfo.setZonePrice(jSONObject.optInt("zone_price"));
        vehicleInfo.setTotalPrice(jSONObject.optInt("total_price"));
        vehicleInfo.setTitle(jSONObject.optString("name"));
        vehicleInfo.setPassStationNum(jSONObject.optInt("stop_num"));
        vehicleInfo.setUid(jSONObject.optString("uid"));
        vehicleInfo.setStartTime(jSONObject.optString(C11869f.f67455p));
        vehicleInfo.setEndTime(jSONObject.optString(C11869f.f67456q));
        vehicleInfo.setHeadWay(jSONObject.optString("headway"));
        vehicleInfo.setDirectText(jSONObject.optString("direct_text"));
        return vehicleInfo;
    }

    /* JADX INFO: renamed from: d */
    private String m42619d(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = false;
        for (char c10 : str.toCharArray()) {
            if (c10 == '<') {
                z10 = true;
            } else if (c10 == '>') {
                z10 = false;
            } else if (!z10) {
                sb2.append(c10);
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    private RouteNode m42617c(JSONObject jSONObject, String str) {
        if (jSONObject == null || str == null || "".equals(str)) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        RouteNode routeNode = new RouteNode();
        routeNode.setTitle(jSONObjectOptJSONObject.optString("wd"));
        routeNode.setUid(jSONObjectOptJSONObject.optString("uid"));
        routeNode.setLocation(CoordUtil.decodeLocation(jSONObjectOptJSONObject.optString("pt")));
        return routeNode;
    }

    /* JADX INFO: renamed from: b */
    public void m42620b(String str, TransitRouteResult transitRouteResult) {
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("SDK_InnerError")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                    if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                        transitRouteResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                        return;
                    }
                    if (jSONObjectOptJSONObject.has("httpStateError")) {
                        String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                        if (strOptString.equals("NETWORK_ERROR")) {
                            transitRouteResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                            return;
                        } else if (strOptString.equals("REQUEST_ERROR")) {
                            transitRouteResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                            return;
                        } else {
                            transitRouteResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                            return;
                        }
                    }
                }
                if (m40206a(str, transitRouteResult, false) || m42615a(str, transitRouteResult)) {
                    return;
                }
                transitRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return;
            } catch (Exception unused) {
                transitRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return;
            }
        }
        transitRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
    }
}
