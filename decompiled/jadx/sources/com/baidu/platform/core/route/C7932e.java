package com.baidu.platform.core.route;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.route.IndoorRouteLine;
import com.baidu.mapapi.search.route.IndoorRouteResult;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.platform.base.AbstractC7565b;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.core.route.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7932e extends AbstractC7565b {
    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX INFO: renamed from: a */
    private boolean m42588a(String str, IndoorRouteResult indoorRouteResult) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArray;
        boolean z10;
        int i10;
        String str2;
        String str3;
        String str4;
        int i11 = 0;
        if (str == null || "".equals(str)) {
            return false;
        }
        try {
            JSONObject jSONObjectOptJSONObject3 = new JSONObject(str).optJSONObject("indoor_navi");
            if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("option")) == null) {
                return false;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt(C11869f.f67394U);
            boolean z11 = true;
            if (iOptInt != 0) {
                if (iOptInt == 6) {
                    indoorRouteResult.error = SearchResult.ERRORNO.INDOOR_ROUTE_NO_IN_BUILDING;
                    return true;
                }
                if (iOptInt != 7) {
                    return false;
                }
                indoorRouteResult.error = SearchResult.ERRORNO.INDOOR_ROUTE_NO_IN_SAME_BUILDING;
                return true;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("routes");
            if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("legs");
            if (jSONArrayOptJSONArray2 == null) {
                return false;
            }
            int i12 = 0;
            while (i12 < jSONArrayOptJSONArray2.length()) {
                IndoorRouteLine indoorRouteLine = new IndoorRouteLine();
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i12);
                if (jSONObjectOptJSONObject4 == null) {
                    jSONArray = jSONArrayOptJSONArray2;
                    z10 = z11;
                    i10 = i12;
                } else {
                    String str5 = "distance";
                    indoorRouteLine.setDistance(jSONObjectOptJSONObject4.optInt("distance"));
                    String str6 = "duration";
                    indoorRouteLine.setDuration(jSONObjectOptJSONObject4.optInt("duration"));
                    String str7 = "sstart_location";
                    indoorRouteLine.setStarting(RouteNode.location(m42587a(jSONObjectOptJSONObject4, "sstart_location")));
                    indoorRouteLine.setTerminal(RouteNode.location(m42587a(jSONObjectOptJSONObject4, "send_location")));
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject4.optJSONArray("steps");
                    if (jSONArrayOptJSONArray3 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int i13 = i11;
                        while (i13 < jSONArrayOptJSONArray3.length()) {
                            IndoorRouteLine.IndoorRouteStep indoorRouteStep = new IndoorRouteLine.IndoorRouteStep();
                            boolean z12 = z11;
                            JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray3.optJSONObject(i13);
                            if (jSONObjectOptJSONObject5 == null) {
                                str2 = str5;
                                str3 = str6;
                                str4 = str7;
                            } else {
                                indoorRouteStep.setDistance(jSONObjectOptJSONObject5.optInt(str5));
                                indoorRouteStep.setDuration(jSONObjectOptJSONObject5.optInt(str6));
                                indoorRouteStep.setBuildingId(jSONObjectOptJSONObject5.optString("buildingid"));
                                indoorRouteStep.setFloorId(jSONObjectOptJSONObject5.optString("floorid"));
                                indoorRouteStep.setEntrace(RouteNode.location(m42587a(jSONObjectOptJSONObject5, str7)));
                                indoorRouteStep.setExit(RouteNode.location(m42587a(jSONObjectOptJSONObject5, "send_location")));
                                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject5.optJSONArray("spath");
                                if (jSONArrayOptJSONArray4 == null) {
                                    str2 = str5;
                                    str3 = str6;
                                    str4 = str7;
                                } else {
                                    ArrayList arrayList3 = new ArrayList();
                                    double d10 = 0.0d;
                                    int i14 = 5;
                                    double d11 = 0.0d;
                                    while (i14 < jSONArrayOptJSONArray4.length()) {
                                        double dOptDouble = d11 + jSONArrayOptJSONArray4.optDouble(i14 + 1);
                                        String str8 = str6;
                                        double dOptDouble2 = d10 + jSONArrayOptJSONArray4.optDouble(i14);
                                        JSONArray jSONArray2 = jSONArrayOptJSONArray4;
                                        GeoPoint geoPoint = new GeoPoint(0, 0);
                                        d11 = dOptDouble;
                                        geoPoint.setLatitudeE6((int) dOptDouble);
                                        geoPoint.setLongitudeE6((int) dOptDouble2);
                                        LatLng latLngMc2ll = CoordUtil.mc2ll(geoPoint);
                                        arrayList3.add(Double.valueOf(latLngMc2ll.latitude));
                                        arrayList3.add(Double.valueOf(latLngMc2ll.longitude));
                                        i14 += 2;
                                        jSONArrayOptJSONArray4 = jSONArray2;
                                        str5 = str5;
                                        d10 = dOptDouble2;
                                        str6 = str8;
                                        str7 = str7;
                                    }
                                    str2 = str5;
                                    str3 = str6;
                                    str4 = str7;
                                    indoorRouteStep.setPath(arrayList3);
                                    indoorRouteStep.setInstructions(jSONObjectOptJSONObject5.optString("instructions"));
                                    JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject5.optJSONArray("pois");
                                    if (jSONArrayOptJSONArray5 != null) {
                                        ArrayList arrayList4 = new ArrayList();
                                        for (int i15 = 0; i15 < jSONArrayOptJSONArray5.length(); i15++) {
                                            JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray5.optJSONObject(i15);
                                            if (jSONObjectOptJSONObject6 != null) {
                                                IndoorRouteLine.IndoorRouteStep.IndoorStepNode indoorStepNode = new IndoorRouteLine.IndoorRouteStep.IndoorStepNode();
                                                indoorStepNode.setDetail(jSONObjectOptJSONObject6.optString("detail"));
                                                indoorStepNode.setName(jSONObjectOptJSONObject6.optString("name"));
                                                indoorStepNode.setType(jSONObjectOptJSONObject6.optInt("type"));
                                                indoorStepNode.setLocation(m42587a(jSONObjectOptJSONObject6, "location"));
                                                arrayList4.add(indoorStepNode);
                                            }
                                        }
                                        indoorRouteStep.setStepNodes(arrayList4);
                                    }
                                    arrayList2.add(indoorRouteStep);
                                }
                            }
                            i13++;
                            z11 = z12;
                            jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
                            i12 = i12;
                            jSONArrayOptJSONArray3 = jSONArrayOptJSONArray3;
                            str6 = str3;
                            str7 = str4;
                            str5 = str2;
                        }
                        jSONArray = jSONArrayOptJSONArray2;
                        z10 = z11;
                        i10 = i12;
                        if (arrayList2.size() > 0) {
                            indoorRouteLine.setSteps(arrayList2);
                        }
                    } else {
                        jSONArray = jSONArrayOptJSONArray2;
                        z10 = z11;
                        i10 = i12;
                    }
                    arrayList.add(indoorRouteLine);
                }
                i12 = i10 + 1;
                z11 = z10;
                jSONArrayOptJSONArray2 = jSONArray;
                i11 = 0;
            }
            boolean z13 = z11;
            indoorRouteResult.setRouteLines(arrayList);
            return z13;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public SearchResult mo40202a(String str) {
        IndoorRouteResult indoorRouteResult = new IndoorRouteResult();
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("SDK_InnerError")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                    if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                        indoorRouteResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                        return indoorRouteResult;
                    }
                    if (jSONObjectOptJSONObject.has("httpStateError")) {
                        String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                        if (strOptString.equals("NETWORK_ERROR")) {
                            indoorRouteResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                            return indoorRouteResult;
                        }
                        if (strOptString.equals("REQUEST_ERROR")) {
                            indoorRouteResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                            return indoorRouteResult;
                        }
                        indoorRouteResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                        return indoorRouteResult;
                    }
                }
                if (!m42588a(str, indoorRouteResult)) {
                    indoorRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                }
                return indoorRouteResult;
            } catch (Exception unused) {
                indoorRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return indoorRouteResult;
            }
        }
        indoorRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
        return indoorRouteResult;
    }

    /* JADX INFO: renamed from: a */
    private LatLng m42587a(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        GeoPoint geoPoint = new GeoPoint(0, 0);
        geoPoint.setLatitudeE6((int) jSONArrayOptJSONArray.optDouble(1));
        geoPoint.setLongitudeE6((int) jSONArrayOptJSONArray.optDouble(0));
        return CoordUtil.mc2ll(geoPoint);
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public void mo40204a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetRoutePlanResultListener)) {
            return;
        }
        ((OnGetRoutePlanResultListener) obj).onGetIndoorRouteResult((IndoorRouteResult) searchResult);
    }
}
