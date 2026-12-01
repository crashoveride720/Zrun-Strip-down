package com.baidu.platform.core.route;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.C3867a;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.route.IndoorRouteLine;
import com.baidu.mapapi.search.route.IntegralRouteResult;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.mapapi.search.route.WalkingRouteLine;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC7565b;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.core.route.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7934g extends AbstractC7565b {
    /* JADX INFO: renamed from: a */
    private boolean m42594a(String str, IntegralRouteResult integralRouteResult) {
        JSONObject jSONObjectOptJSONObject;
        boolean z10;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray2;
        JSONArray jSONArrayOptJSONArray3;
        JSONArray jSONArray;
        RouteNode routeNode;
        if (str == null || "".equals(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (integralRouteResult == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("result")) == null) {
                return false;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt(C11869f.f67394U);
            boolean z11 = true;
            if (iOptInt != 0) {
                if (iOptInt != 4) {
                    return false;
                }
                integralRouteResult.error = SearchResult.ERRORNO.ST_EN_TOO_NEAR;
                return true;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("walk_plan");
            if (jSONObjectOptJSONObject3 == null) {
                return false;
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject3.optJSONArray("routes");
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("option");
            JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject3.optJSONArray("indoor_navis");
            if (jSONObjectOptJSONObject4 == null || (jSONArrayOptJSONArray4 == null && jSONArrayOptJSONArray5 == null)) {
                return false;
            }
            if (jSONArrayOptJSONArray5 != null && jSONArrayOptJSONArray5.length() > 1 && jSONArrayOptJSONArray4 != null) {
                integralRouteResult.error = SearchResult.ERRORNO.INTEGRAL_ROUTE_NOT_SUPPORT_MULTIPLE_INDOOR;
                return true;
            }
            if (jSONArrayOptJSONArray4 != null) {
                RouteNode routeNodeM42592a = m42592a(jSONObjectOptJSONObject4.optJSONObject("start"));
                RouteNode routeNodeM42596b = m42596b(jSONObjectOptJSONObject4.optJSONArray("end"));
                ArrayList arrayList = new ArrayList();
                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray4.optJSONObject(0);
                if (jSONObjectOptJSONObject5 != null && (jSONArrayOptJSONArray3 = jSONObjectOptJSONObject5.optJSONArray("legs")) != null && jSONArrayOptJSONArray3.length() > 0) {
                    int i10 = 0;
                    while (i10 < jSONArrayOptJSONArray3.length()) {
                        JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray3.optJSONObject(i10);
                        if (jSONObjectOptJSONObject6 == null) {
                            jSONArray = jSONArrayOptJSONArray3;
                            routeNode = routeNodeM42596b;
                        } else {
                            WalkingRouteLine walkingRouteLine = new WalkingRouteLine();
                            walkingRouteLine.setStarting(routeNodeM42592a);
                            walkingRouteLine.setTerminal(routeNodeM42596b);
                            walkingRouteLine.setDistance(jSONObjectOptJSONObject6.optInt("distance"));
                            walkingRouteLine.setDuration(jSONObjectOptJSONObject6.optInt("duration"));
                            walkingRouteLine.setSteps(m42597c(jSONObjectOptJSONObject6.optJSONArray("steps")));
                            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject("leg_linked");
                            if (jSONObjectOptJSONObject7 != null) {
                                C3867a c3867a = new C3867a();
                                jSONArray = jSONArrayOptJSONArray3;
                                routeNode = routeNodeM42596b;
                                c3867a.m17025a(jSONObjectOptJSONObject7.optInt("next", -1));
                                c3867a.m17027b(jSONObjectOptJSONObject7.optInt("priv", -1));
                                if (c3867a.m17024a() != -1 || c3867a.m17026b() != -1) {
                                    walkingRouteLine.setLegLinked(c3867a);
                                }
                            } else {
                                jSONArray = jSONArrayOptJSONArray3;
                                routeNode = routeNodeM42596b;
                            }
                            arrayList.add(walkingRouteLine);
                        }
                        i10++;
                        z11 = z11;
                        jSONArrayOptJSONArray3 = jSONArray;
                        routeNodeM42596b = routeNode;
                    }
                }
                z10 = z11;
                integralRouteResult.setRouteLines(arrayList);
            } else {
                z10 = true;
            }
            if (jSONArrayOptJSONArray5 != null) {
                ArrayList arrayList2 = new ArrayList();
                JSONObject jSONObjectOptJSONObject8 = jSONArrayOptJSONArray5.optJSONObject(0);
                if (jSONObjectOptJSONObject8 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject8.optJSONArray("routes")) != null && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("legs")) != null) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                        IndoorRouteLine indoorRouteLine = new IndoorRouteLine();
                        JSONObject jSONObjectOptJSONObject9 = jSONArrayOptJSONArray2.optJSONObject(i11);
                        if (jSONObjectOptJSONObject9 != null) {
                            indoorRouteLine.setDistance(jSONObjectOptJSONObject9.optInt("distance"));
                            indoorRouteLine.setDuration(jSONObjectOptJSONObject9.optInt("duration"));
                            indoorRouteLine.setStarting(RouteNode.location(m42595b(jSONObjectOptJSONObject9, "sstart_location")));
                            indoorRouteLine.setTerminal(RouteNode.location(m42595b(jSONObjectOptJSONObject9, "send_location")));
                            indoorRouteLine.setSteps(m42593a(jSONObjectOptJSONObject9.optJSONArray("steps")));
                            arrayList2.add(indoorRouteLine);
                        }
                    }
                }
                if (arrayList2.size() > 0) {
                    integralRouteResult.setIndoorRouteLines(arrayList2);
                }
            }
            return z10;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private LatLng m42595b(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        GeoPoint geoPoint = new GeoPoint(0, 0);
        geoPoint.setLatitudeE6((int) jSONArrayOptJSONArray.optDouble(1));
        geoPoint.setLongitudeE6((int) jSONArrayOptJSONArray.optDouble(0));
        return CoordUtil.mc2ll(geoPoint);
    }

    /* JADX INFO: renamed from: c */
    private List<WalkingRouteLine.WalkingStep> m42597c(JSONArray jSONArray) {
        int length;
        if (jSONArray == null || (length = jSONArray.length()) <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                WalkingRouteLine.WalkingStep walkingStep = new WalkingRouteLine.WalkingStep();
                walkingStep.setDirection(jSONObjectOptJSONObject.optInt("direction"));
                walkingStep.setDistance(jSONObjectOptJSONObject.optInt("distance"));
                walkingStep.setDuration(jSONObjectOptJSONObject.optInt("duration"));
                walkingStep.setEntrance(RouteNode.location(m42591a(jSONObjectOptJSONObject, "sstart_location")));
                walkingStep.setExit(RouteNode.location(m42591a(jSONObjectOptJSONObject, "send_location")));
                String strOptString = jSONObjectOptJSONObject.optString("instructions");
                if (strOptString.length() >= 4) {
                    strOptString = strOptString.replaceAll("</?[a-z]>", "");
                }
                walkingStep.setInstructions(strOptString);
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("spath");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    int length2 = (jSONArrayOptJSONArray.length() - 5) >> 1;
                    int iOptInt = 0;
                    int iOptInt2 = 0;
                    for (int i11 = 0; i11 < length2; i11++) {
                        int i12 = i11 << 1;
                        iOptInt2 += jSONArrayOptJSONArray.optInt(i12 + 6);
                        iOptInt += jSONArrayOptJSONArray.optInt(i12 + 5);
                        arrayList2.add(CoordUtil.mc2ll(new GeoPoint(iOptInt2, iOptInt)));
                    }
                    walkingStep.setWayPoints(arrayList2);
                }
                arrayList.add(walkingStep);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private RouteNode m42596b(JSONArray jSONArray) {
        int length;
        if (jSONArray == null || (length = jSONArray.length()) <= 0) {
            return null;
        }
        return m42592a(jSONArray.optJSONObject(length - 1));
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public void mo40204a(SearchResult searchResult, Object obj) {
        if (obj instanceof OnGetRoutePlanResultListener) {
            ((OnGetRoutePlanResultListener) obj).onGetIntegralRouteResult((IntegralRouteResult) searchResult);
        }
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public SearchResult mo40202a(String str) {
        IntegralRouteResult integralRouteResult = new IntegralRouteResult();
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("SDK_InnerError")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                    if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                        integralRouteResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                        return integralRouteResult;
                    }
                    if (jSONObjectOptJSONObject.has("NO_ADVANCED_PERMISSION")) {
                        integralRouteResult.error = SearchResult.ERRORNO.NO_ADVANCED_PERMISSION;
                        return integralRouteResult;
                    }
                    if (jSONObjectOptJSONObject.has("httpStateError")) {
                        String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                        if (strOptString.equals("NETWORK_ERROR")) {
                            integralRouteResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                            return integralRouteResult;
                        }
                        if (strOptString.equals("REQUEST_ERROR")) {
                            integralRouteResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                            return integralRouteResult;
                        }
                        integralRouteResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                        return integralRouteResult;
                    }
                }
                if (!m42594a(str, integralRouteResult)) {
                    integralRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                }
                return integralRouteResult;
            } catch (Exception unused) {
                integralRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return integralRouteResult;
            }
        }
        integralRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
        return integralRouteResult;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX INFO: renamed from: a */
    private List<IndoorRouteLine.IndoorRouteStep> m42593a(JSONArray jSONArray) {
        List<IndoorRouteLine.IndoorRouteStep> list;
        int i10;
        List<IndoorRouteLine.IndoorRouteStep> list2 = null;
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        while (i12 < jSONArray.length()) {
            IndoorRouteLine.IndoorRouteStep indoorRouteStep = new IndoorRouteLine.IndoorRouteStep();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i12);
            if (jSONObjectOptJSONObject == null) {
                list = list2;
                i10 = i12;
            } else {
                indoorRouteStep.setDistance(jSONObjectOptJSONObject.optInt("distance"));
                indoorRouteStep.setDuration(jSONObjectOptJSONObject.optInt("duration"));
                indoorRouteStep.setBuildingId(jSONObjectOptJSONObject.optString("buildingid"));
                indoorRouteStep.setFloorId(jSONObjectOptJSONObject.optString("floorid"));
                indoorRouteStep.setEntrace(RouteNode.location(m42595b(jSONObjectOptJSONObject, "sstart_location")));
                indoorRouteStep.setExit(RouteNode.location(m42595b(jSONObjectOptJSONObject, "send_location")));
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("spath");
                if (jSONArrayOptJSONArray == null) {
                    list = list2;
                    i10 = i12;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    int length = (jSONArrayOptJSONArray.length() - 5) >> 1;
                    double dOptDouble = 0.0d;
                    int i13 = i11;
                    double dOptDouble2 = 0.0d;
                    while (i13 < length) {
                        int i14 = i13 << 1;
                        List<IndoorRouteLine.IndoorRouteStep> list3 = list2;
                        dOptDouble2 += jSONArrayOptJSONArray.optDouble(i14 + 6);
                        dOptDouble += jSONArrayOptJSONArray.optDouble(i14 + 5);
                        GeoPoint geoPoint = new GeoPoint(i11, i11);
                        geoPoint.setLatitudeE6((int) dOptDouble2);
                        geoPoint.setLongitudeE6((int) dOptDouble);
                        LatLng latLngMc2ll = CoordUtil.mc2ll(geoPoint);
                        arrayList2.add(Double.valueOf(latLngMc2ll.latitude));
                        arrayList2.add(Double.valueOf(latLngMc2ll.longitude));
                        i13++;
                        list2 = list3;
                        i12 = i12;
                        i11 = 0;
                    }
                    list = list2;
                    i10 = i12;
                    indoorRouteStep.setPath(arrayList2);
                    indoorRouteStep.setInstructions(jSONObjectOptJSONObject.optString("instructions"));
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("pois");
                    if (jSONArrayOptJSONArray2 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i15 = 0; i15 < jSONArrayOptJSONArray2.length(); i15++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i15);
                            if (jSONObjectOptJSONObject2 != null) {
                                IndoorRouteLine.IndoorRouteStep.IndoorStepNode indoorStepNode = new IndoorRouteLine.IndoorRouteStep.IndoorStepNode();
                                indoorStepNode.setDetail(jSONObjectOptJSONObject2.optString("detail"));
                                indoorStepNode.setName(jSONObjectOptJSONObject2.optString("name"));
                                indoorStepNode.setType(jSONObjectOptJSONObject2.optInt("type"));
                                indoorStepNode.setLocation(m42595b(jSONObjectOptJSONObject2, "location"));
                                arrayList3.add(indoorStepNode);
                            }
                        }
                        indoorRouteStep.setStepNodes(arrayList3);
                    }
                    arrayList.add(indoorRouteStep);
                }
            }
            i12 = i10 + 1;
            list2 = list;
            i11 = 0;
        }
        return arrayList.size() == 0 ? list2 : arrayList;
    }

    /* JADX INFO: renamed from: a */
    private RouteNode m42592a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        RouteNode routeNode = new RouteNode();
        routeNode.setTitle(jSONObject.optString("wd"));
        routeNode.setUid(jSONObject.optString("uid"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("spt");
        if (jSONArrayOptJSONArray != null) {
            routeNode.setLocation(CoordUtil.mc2ll(new GeoPoint(jSONArrayOptJSONArray.optInt(1), jSONArrayOptJSONArray.optInt(0))));
        }
        return routeNode;
    }

    /* JADX INFO: renamed from: a */
    private LatLng m42591a(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        return m42590a(new LatLng(jSONArrayOptJSONArray.optDouble(1) / 100000.0d, jSONArrayOptJSONArray.optDouble(0) / 100000.0d));
    }

    /* JADX INFO: renamed from: a */
    private LatLng m42590a(LatLng latLng) {
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? latLng : CoordTrans.gcjToBaidu(latLng);
    }
}
