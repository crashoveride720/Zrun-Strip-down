package com.baidu.platform.core.route;

import com.baidu.mapapi.common.Logger;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import com.baidu.mapapi.search.route.DrivingRouteLine;
import com.baidu.mapapi.search.route.DrivingRouteResult;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.umeng.analytics.pro.C11869f;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.core.route.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7930c extends C7939l {
    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    /* JADX WARN: Code duplicated, block: B:19:0x002d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:37:0x010e  */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x0081, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00b9, please report this as an issue */
    /* JADX INFO: renamed from: a */
    private List<DrivingRouteLine.DrivingStep> m42578a(JSONArray jSONArray, JSONArray jSONArray2) {
        int length;
        int length2;
        boolean z10;
        ArrayList arrayList;
        int i10;
        int i11;
        JSONObject jSONObjectOptJSONObject;
        DrivingRouteLine.DrivingStep drivingStep;
        String strOptString;
        String strOptString2;
        int i12;
        List<LatLng> listM42580b;
        int distance;
        if (jSONArray == null || (length = jSONArray.length()) <= 0) {
            return null;
        }
        if (jSONArray2 != null) {
            length2 = jSONArray2.length();
            if (length2 > 0) {
                z10 = true;
            }
            arrayList = new ArrayList();
            i11 = 0;
            for (i10 = 0; i10 < length; i10++) {
                jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject == null) {
                    drivingStep = new DrivingRouteLine.DrivingStep();
                    drivingStep.setDistance(jSONObjectOptJSONObject.optInt("distance"));
                    drivingStep.setDirection(jSONObjectOptJSONObject.optInt("direction") * 30);
                    strOptString = jSONObjectOptJSONObject.optString("instructions");
                    if (strOptString != null && strOptString.length() >= 4) {
                        strOptString = strOptString.replaceAll("/?[a-zA-Z]{1,10};", "").replaceAll("<[^>]*>", "").replaceAll("[(/>)<]", "");
                    }
                    drivingStep.setInstructions(strOptString);
                    strOptString2 = jSONObjectOptJSONObject.optString("start_instructions");
                    if (strOptString2 == null) {
                        distance = drivingStep.getDistance();
                        if (distance < 1000) {
                            strOptString2 = " - " + distance + "米";
                            i12 = 1;
                        } else {
                            StringBuilder sb2 = new StringBuilder(" - ");
                            i12 = 1;
                            sb2.append(((double) distance) / 1000.0d);
                            sb2.append("公里");
                            strOptString2 = sb2.toString();
                        }
                        if (i11 <= arrayList.size()) {
                            strOptString2 = ((DrivingRouteLine.DrivingStep) arrayList.get(i11 - 1)).getExitInstructions() + strOptString2;
                        }
                    } else {
                        length2 = length2;
                        i12 = 1;
                    }
                    drivingStep.setEntranceInstructions(strOptString2);
                    drivingStep.setExitInstructions(jSONObjectOptJSONObject.optString("end_instructions"));
                    drivingStep.setNumTurns(jSONObjectOptJSONObject.optInt("turn"));
                    drivingStep.setRoadLevel(jSONObjectOptJSONObject.optInt("road_level"));
                    drivingStep.setRoadName(jSONObjectOptJSONObject.optString("road_name"));
                    listM42580b = m42580b(jSONObjectOptJSONObject.optJSONArray("spath"));
                    drivingStep.setPathList(listM42580b);
                    if (listM42580b != null) {
                        RouteNode routeNode = new RouteNode();
                        routeNode.setLocation(listM42580b.get(0));
                        drivingStep.setEntrance(routeNode);
                        RouteNode routeNode2 = new RouteNode();
                        routeNode2.setLocation(listM42580b.get(listM42580b.size() - i12));
                        drivingStep.setExit(routeNode2);
                    }
                    length2 = length2;
                    if (z10 && i10 < length2) {
                        drivingStep.setTrafficList(m42584c(jSONArray2.optJSONObject(i10)));
                    }
                    i11++;
                    arrayList.add(drivingStep);
                }
            }
            return arrayList;
        }
        length2 = 0;
        z10 = false;
        arrayList = new ArrayList();
        i11 = 0;
        while (i10 < length) {
            jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject == null) {
                drivingStep = new DrivingRouteLine.DrivingStep();
                drivingStep.setDistance(jSONObjectOptJSONObject.optInt("distance"));
                drivingStep.setDirection(jSONObjectOptJSONObject.optInt("direction") * 30);
                strOptString = jSONObjectOptJSONObject.optString("instructions");
                if (strOptString != null) {
                    strOptString = strOptString.replaceAll("/?[a-zA-Z]{1,10};", "").replaceAll("<[^>]*>", "").replaceAll("[(/>)<]", "");
                }
                drivingStep.setInstructions(strOptString);
                strOptString2 = jSONObjectOptJSONObject.optString("start_instructions");
                if (strOptString2 == null) {
                    distance = drivingStep.getDistance();
                    if (distance < 1000) {
                        strOptString2 = " - " + distance + "米";
                        i12 = 1;
                    } else {
                        StringBuilder sb3 = new StringBuilder(" - ");
                        i12 = 1;
                        sb3.append(((double) distance) / 1000.0d);
                        sb3.append("公里");
                        strOptString2 = sb3.toString();
                    }
                    if (i11 <= arrayList.size()) {
                        strOptString2 = ((DrivingRouteLine.DrivingStep) arrayList.get(i11 - 1)).getExitInstructions() + strOptString2;
                    }
                } else {
                    length2 = length2;
                    i12 = 1;
                }
                drivingStep.setEntranceInstructions(strOptString2);
                drivingStep.setExitInstructions(jSONObjectOptJSONObject.optString("end_instructions"));
                drivingStep.setNumTurns(jSONObjectOptJSONObject.optInt("turn"));
                drivingStep.setRoadLevel(jSONObjectOptJSONObject.optInt("road_level"));
                drivingStep.setRoadName(jSONObjectOptJSONObject.optString("road_name"));
                listM42580b = m42580b(jSONObjectOptJSONObject.optJSONArray("spath"));
                drivingStep.setPathList(listM42580b);
                if (listM42580b != null) {
                    RouteNode routeNode3 = new RouteNode();
                    routeNode3.setLocation(listM42580b.get(0));
                    drivingStep.setEntrance(routeNode3);
                    RouteNode routeNode4 = new RouteNode();
                    routeNode4.setLocation(listM42580b.get(listM42580b.size() - i12));
                    drivingStep.setExit(routeNode4);
                }
                length2 = length2;
                if (z10) {
                    drivingStep.setTrafficList(m42584c(jSONArray2.optJSONObject(i10)));
                }
                i11++;
                arrayList.add(drivingStep);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r12v1, types: [com.baidu.mapapi.search.core.RouteLine, com.baidu.mapapi.search.route.DrivingRouteLine, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.baidu.mapapi.search.core.SearchResult, com.baidu.mapapi.search.route.DrivingRouteResult] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    /* JADX INFO: renamed from: b */
    private boolean m42582b(String str, DrivingRouteResult drivingRouteResult) {
        boolean z10;
        boolean z11 = false;
        if (str == null || "".equals(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
            if (jSONObjectOptJSONObject == null) {
                return false;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt(C11869f.f67394U);
            boolean z12 = true;
            if (iOptInt != 0) {
                if (iOptInt != 4) {
                    return false;
                }
                drivingRouteResult.error = SearchResult.ERRORNO.ST_EN_TOO_NEAR;
                return true;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("cars");
            if (jSONObjectOptJSONObject2 == null) {
                return false;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("option");
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("content");
            if (jSONObjectOptJSONObject3 == null || jSONObjectOptJSONObject4 == null) {
                return false;
            }
            RouteNode routeNodeM42579b = m42579b(jSONObjectOptJSONObject3.optJSONObject("start"));
            ArrayList arrayList = new ArrayList();
            RouteNode routeNodeM42577a = m42577a(jSONObjectOptJSONObject3.optJSONArray("end"), arrayList);
            List<DrivingRouteLine.DrivingStep> listM42578a = m42578a(jSONObjectOptJSONObject4.optJSONArray("steps"), jSONObjectOptJSONObject4.optJSONArray("stepts"));
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray("routes");
            if (jSONArrayOptJSONArray == null) {
                return false;
            }
            int i10 = 0;
            while (i10 < jSONArrayOptJSONArray.length()) {
                ?? drivingRouteLine = new DrivingRouteLine();
                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject5 == null) {
                    z10 = z11;
                } else {
                    ?? OptJSONArray = jSONObjectOptJSONObject5.optJSONArray("legs");
                    if (OptJSONArray == 0) {
                        return z11;
                    }
                    int length = OptJSONArray.length();
                    z10 = z11;
                    ArrayList arrayList3 = new ArrayList();
                    boolean z13 = z10;
                    boolean z14 = z13;
                    int iOptInt2 = z14 ? 1 : 0;
                    ?? r10 = z13;
                    ?? OptInt = z14;
                    while (r10 < length) {
                        int i11 = length;
                        JSONObject jSONObjectOptJSONObject6 = OptJSONArray.optJSONObject(r10);
                        ?? r20 = r10;
                        if (jSONObjectOptJSONObject6 != null) {
                            iOptInt2 += jSONObjectOptJSONObject6.optInt("distance");
                            OptInt += jSONObjectOptJSONObject6.optInt("duration");
                            List<DrivingRouteLine.DrivingStep> listM42581b = m42581b(jSONObjectOptJSONObject6.optJSONArray("stepis"), listM42578a);
                            if (listM42581b != null) {
                                arrayList3.addAll(listM42581b);
                            }
                        }
                        length = i11;
                        r10 = (r20 == true ? 1 : 0) + 1;
                        OptInt = OptInt;
                    }
                    drivingRouteLine.setStarting(routeNodeM42579b);
                    drivingRouteLine.setTerminal(routeNodeM42577a);
                    if (arrayList.size() == 0) {
                        drivingRouteLine.setWayPoints(null);
                    } else {
                        drivingRouteLine.setWayPoints(arrayList);
                    }
                    drivingRouteLine.setDistance(iOptInt2);
                    drivingRouteLine.setDuration(OptInt);
                    drivingRouteLine.setCongestionDistance(jSONObjectOptJSONObject5.optInt("congestion_length"));
                    drivingRouteLine.setLightNum(jSONObjectOptJSONObject5.optInt("light_num"));
                    drivingRouteLine.setToll(jSONObjectOptJSONObject5.optInt("toll"));
                    if (arrayList3.size() == 0) {
                        drivingRouteLine.setSteps(null);
                    } else {
                        drivingRouteLine.setSteps(arrayList3);
                    }
                    arrayList2.add(drivingRouteLine);
                }
                i10++;
                z12 = z12;
                z11 = z10;
                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
            }
            boolean z15 = z12;
            drivingRouteResult.setRouteLines(arrayList2);
            drivingRouteResult.setTaxiInfos(m42583c(jSONObjectOptJSONObject4.optString("taxis")));
            return z15;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private int[] m42584c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("end");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("status");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        int length2 = jSONArrayOptJSONArray2.length();
        int i10 = 0;
        while (i10 < length) {
            int iOptInt = jSONArrayOptJSONArray.optInt(i10);
            int iOptInt2 = i10 < length2 ? jSONArrayOptJSONArray2.optInt(i10) : 0;
            for (int i11 = 0; i11 < iOptInt; i11++) {
                arrayList.add(Integer.valueOf(iOptInt2));
            }
            i10++;
        }
        int[] iArr = new int[arrayList.size()];
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            iArr[i12] = ((Integer) arrayList.get(i12)).intValue();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: c */
    private List<TaxiInfo> m42583c(String str) {
        if (str != null && str.length() > 0) {
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    if (jSONObject != null) {
                        TaxiInfo taxiInfo = new TaxiInfo();
                        String strOptString = jSONObject.optString("total_price");
                        if (strOptString != null && !strOptString.equals("")) {
                            taxiInfo.setTotalPrice(Float.parseFloat(strOptString));
                        } else {
                            taxiInfo.setTotalPrice(LlmConfig.TEMPERATURE_MIN);
                        }
                        arrayList.add(taxiInfo);
                    }
                }
                return arrayList;
            } catch (JSONException e10) {
                if (Logger.debugEnable()) {
                    e10.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private RouteNode m42577a(JSONArray jSONArray, List<RouteNode> list) {
        int length;
        if (jSONArray != null && (length = jSONArray.length()) > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    RouteNode routeNodeM42579b = m42579b(jSONObjectOptJSONObject);
                    if (i10 == length - 1) {
                        return routeNodeM42579b;
                    }
                    list.add(routeNodeM42579b);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m42585a(String str, DrivingRouteResult drivingRouteResult) {
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("SDK_InnerError")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                    if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                        drivingRouteResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                        return;
                    }
                    if (jSONObjectOptJSONObject.has("httpStateError")) {
                        String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                        if (strOptString.equals("NETWORK_ERROR")) {
                            drivingRouteResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                            return;
                        } else if (strOptString.equals("REQUEST_ERROR")) {
                            drivingRouteResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                            return;
                        } else {
                            drivingRouteResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                            return;
                        }
                    }
                }
                if (m40206a(str, drivingRouteResult, false) || m42582b(str, drivingRouteResult)) {
                    return;
                }
                drivingRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return;
            } catch (Exception unused) {
                drivingRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return;
            }
        }
        drivingRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
    }

    /* JADX INFO: renamed from: b */
    private RouteNode m42579b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        RouteNode routeNode = new RouteNode();
        routeNode.setTitle(jSONObject.optString("wd"));
        routeNode.setUid(jSONObject.optString("uid"));
        GeoPoint geoPoint = new GeoPoint(0, 0);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("spt");
        if (jSONArrayOptJSONArray != null) {
            geoPoint.setLongitudeE6(jSONArrayOptJSONArray.optInt(0));
            geoPoint.setLatitudeE6(jSONArrayOptJSONArray.optInt(1));
        }
        routeNode.setLocation(CoordUtil.mc2ll(geoPoint));
        return routeNode;
    }

    /* JADX INFO: renamed from: b */
    private List<LatLng> m42580b(JSONArray jSONArray) {
        int length;
        if (jSONArray == null || (length = jSONArray.length()) < 6) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        double dOptInt = 0.0d;
        double dOptInt2 = 0.0d;
        for (int i10 = 5; i10 < length; i10++) {
            if (i10 % 2 != 0) {
                dOptInt2 += (double) jSONArray.optInt(i10);
            } else {
                dOptInt += (double) jSONArray.optInt(i10);
                arrayList.add(CoordUtil.mc2ll(new GeoPoint(dOptInt, dOptInt2)));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private List<DrivingRouteLine.DrivingStep> m42581b(JSONArray jSONArray, List<DrivingRouteLine.DrivingStep> list) {
        int length;
        if (jSONArray == null || (length = jSONArray.length()) <= 0 || list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt("n");
                int iOptInt2 = jSONObjectOptJSONObject.optInt("s");
                for (int i11 = 0; i11 < iOptInt; i11++) {
                    int i12 = iOptInt2 + i11;
                    if (i12 < list.size()) {
                        arrayList.add(list.get(i12));
                    }
                }
            }
        }
        return arrayList;
    }
}
