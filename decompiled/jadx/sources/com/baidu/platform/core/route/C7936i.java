package com.baidu.platform.core.route;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.BusInfo;
import com.baidu.mapapi.search.core.CoachInfo;
import com.baidu.mapapi.search.core.PlaneInfo;
import com.baidu.mapapi.search.core.PoiInfo;
import com.baidu.mapapi.search.core.PriceInfo;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import com.baidu.mapapi.search.core.TrainInfo;
import com.baidu.mapapi.search.core.TransitResultNode;
import com.baidu.mapapi.search.route.MassTransitRouteLine;
import com.baidu.mapapi.search.route.MassTransitRouteResult;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.mapapi.search.route.SuggestAddrInfo;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.platform.base.AbstractC7565b;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.core.route.i */
/* JADX INFO: loaded from: classes3.dex */
public class C7936i extends AbstractC7565b {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: b */
    private MassTransitRouteLine.TransitStep m42603b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        MassTransitRouteLine.TransitStep transitStep = new MassTransitRouteLine.TransitStep();
        transitStep.setDistance((int) jSONObject.optDouble("distance"));
        transitStep.setDuration((int) jSONObject.optDouble("duration"));
        transitStep.setInstructions(jSONObject.optString("instructions"));
        transitStep.setPathString(jSONObject.optString("path"));
        transitStep.setTrafficConditions(m42605c(jSONObject.optJSONArray("traffic_condition")));
        transitStep.setTransType(jSONObject.optInt("trans_type", -1));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("start_location");
        if (jSONObjectOptJSONObject != null) {
            LatLng latLng = new LatLng(jSONObjectOptJSONObject.optDouble("lat"), jSONObjectOptJSONObject.optDouble(C11869f.f67377D));
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.baiduToGcj(latLng);
            }
            transitStep.setStartLocation(latLng);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("end_location");
        if (jSONObjectOptJSONObject2 != null) {
            LatLng latLng2 = new LatLng(jSONObjectOptJSONObject2.optDouble("lat"), jSONObjectOptJSONObject2.optDouble(C11869f.f67377D));
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng2 = CoordTrans.baiduToGcj(latLng2);
            }
            transitStep.setEndLocation(latLng2);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(SettingParams.Key.VEHICLE_INFO);
        if (jSONObjectOptJSONObject3 != null) {
            int iOptInt = jSONObjectOptJSONObject3.optInt("type");
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("detail");
            switch (iOptInt) {
                case 1:
                    transitStep.setVehileType(MassTransitRouteLine.TransitStep.StepVehicleInfoType.ESTEP_TRAIN);
                    if (jSONObjectOptJSONObject4 != null) {
                        TrainInfo trainInfo = new TrainInfo();
                        trainInfo.setName(jSONObjectOptJSONObject4.optString("name"));
                        trainInfo.setPrice(jSONObjectOptJSONObject4.optDouble("price"));
                        trainInfo.setBooking(jSONObjectOptJSONObject4.optString("booking"));
                        trainInfo.setDepartureStation(jSONObjectOptJSONObject4.optString("departure_station"));
                        trainInfo.setArriveStation(jSONObjectOptJSONObject4.optString("arrive_station"));
                        trainInfo.setDepartureTime(jSONObjectOptJSONObject4.optString("departure_time"));
                        trainInfo.setArriveTime(jSONObjectOptJSONObject4.optString("arrive_time"));
                        transitStep.setTrainInfo(trainInfo);
                    }
                    break;
                case 2:
                    transitStep.setVehileType(MassTransitRouteLine.TransitStep.StepVehicleInfoType.ESTEP_PLANE);
                    if (jSONObjectOptJSONObject4 != null) {
                        PlaneInfo planeInfo = new PlaneInfo();
                        planeInfo.setName(jSONObjectOptJSONObject4.optString("name"));
                        planeInfo.setPrice(jSONObjectOptJSONObject4.optDouble("price"));
                        planeInfo.setDiscount(jSONObjectOptJSONObject4.optDouble(MapParams.Const.DISCOUNT));
                        planeInfo.setAirlines(jSONObjectOptJSONObject4.optString("airlines"));
                        planeInfo.setBooking(jSONObjectOptJSONObject4.optString("booking"));
                        planeInfo.setDepartureStation(jSONObjectOptJSONObject4.optString("departure_station"));
                        planeInfo.setArriveStation(jSONObjectOptJSONObject4.optString("arrive_station"));
                        planeInfo.setDepartureTime(jSONObjectOptJSONObject4.optString("departure_time"));
                        planeInfo.setArriveTime(jSONObjectOptJSONObject4.optString("arrive_time"));
                        transitStep.setPlaneInfo(planeInfo);
                        return transitStep;
                    }
                    break;
                case 3:
                    transitStep.setVehileType(MassTransitRouteLine.TransitStep.StepVehicleInfoType.ESTEP_BUS);
                    if (jSONObjectOptJSONObject4 != null) {
                        BusInfo busInfo = new BusInfo();
                        busInfo.setName(jSONObjectOptJSONObject4.optString("name"));
                        busInfo.setType(jSONObjectOptJSONObject4.optInt("type"));
                        busInfo.setStopNum(jSONObjectOptJSONObject4.optInt("stop_num"));
                        busInfo.setDepartureStation(jSONObjectOptJSONObject4.optString("on_station"));
                        busInfo.setArriveStation(jSONObjectOptJSONObject4.optString("off_station"));
                        busInfo.setDepartureTime(jSONObjectOptJSONObject4.optString("first_time"));
                        busInfo.setArriveTime(jSONObjectOptJSONObject4.optString("last_time"));
                        busInfo.setDirectText(jSONObjectOptJSONObject4.optString("direct_text"));
                        busInfo.setLineUid(jSONObjectOptJSONObject4.optString("line_id"));
                        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("start_info");
                        if (jSONObjectOptJSONObject5 != null) {
                            busInfo.setStartUid(jSONObjectOptJSONObject5.optString("start_uid"));
                        }
                        JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject4.optJSONObject("end_info");
                        if (jSONObjectOptJSONObject6 != null) {
                            busInfo.setEndUid(jSONObjectOptJSONObject6.optString("end_uid"));
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray("stop_info");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                            ArrayList arrayList = new ArrayList();
                            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                                JSONObject jSONObjectOptJSONObject7 = jSONArrayOptJSONArray.optJSONObject(i10);
                                if (jSONObjectOptJSONObject7 != null) {
                                    RouteNode routeNode = new RouteNode();
                                    routeNode.setTitle(jSONObjectOptJSONObject7.optString("stop_name"));
                                    JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject7.optJSONObject("stop_location");
                                    if (jSONObjectOptJSONObject8 != null) {
                                        LatLng latLng3 = new LatLng(jSONObjectOptJSONObject8.optDouble("lat"), jSONObjectOptJSONObject8.optDouble(C11869f.f67377D));
                                        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                                            routeNode.setLocation(CoordTrans.baiduToGcj(latLng3));
                                        } else {
                                            routeNode.setLocation(latLng3);
                                        }
                                    }
                                    arrayList.add(routeNode);
                                }
                            }
                            busInfo.setPassStopInfoList(arrayList);
                        }
                        transitStep.setBusInfo(busInfo);
                        return transitStep;
                    }
                    break;
                case 4:
                    transitStep.setVehileType(MassTransitRouteLine.TransitStep.StepVehicleInfoType.ESTEP_DRIVING);
                    return transitStep;
                case 5:
                    transitStep.setVehileType(MassTransitRouteLine.TransitStep.StepVehicleInfoType.ESTEP_WALK);
                    return transitStep;
                case 6:
                    transitStep.setVehileType(MassTransitRouteLine.TransitStep.StepVehicleInfoType.ESTEP_COACH);
                    if (jSONObjectOptJSONObject4 != null) {
                        CoachInfo coachInfo = new CoachInfo();
                        coachInfo.setName(jSONObjectOptJSONObject4.optString("name"));
                        coachInfo.setPrice(jSONObjectOptJSONObject4.optDouble("price"));
                        coachInfo.setBooking(jSONObjectOptJSONObject4.optString("booking"));
                        coachInfo.setProviderName(jSONObjectOptJSONObject4.optString("provider_name"));
                        coachInfo.setProviderUrl(jSONObjectOptJSONObject4.optString("provider_url"));
                        coachInfo.setDepartureStation(jSONObjectOptJSONObject4.optString("departure_station"));
                        coachInfo.setArriveStation(jSONObjectOptJSONObject4.optString("arrive_station"));
                        coachInfo.setDepartureTime(jSONObjectOptJSONObject4.optString("departure_time"));
                        coachInfo.setArriveTime(jSONObjectOptJSONObject4.optString("arrive_time"));
                        transitStep.setCoachInfo(coachInfo);
                        return transitStep;
                    }
                    break;
            }
        }
        return transitStep;
    }

    /* JADX INFO: renamed from: c */
    private List<MassTransitRouteLine.TransitStep.TrafficCondition> m42605c(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() < 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                MassTransitRouteLine.TransitStep.TrafficCondition trafficCondition = new MassTransitRouteLine.TransitStep.TrafficCondition();
                trafficCondition.setTrafficStatus(jSONObjectOptJSONObject.optInt("status"));
                trafficCondition.setTrafficGeoCnt(jSONObjectOptJSONObject.optInt("geo_cnt"));
                arrayList.add(trafficCondition);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    private List<List<MassTransitRouteLine.TransitStep>> m42606d(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null || jSONArray.length() < 0) {
            return null;
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONArray jSONArrayOptJSONArray = jSONArray.optJSONArray(i10);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                ArrayList arrayList2 = new ArrayList();
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList2.add(m42603b(jSONObjectOptJSONObject));
                    }
                }
                arrayList.add(arrayList2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public boolean m42607a(String str, MassTransitRouteResult massTransitRouteResult) {
        if (str != null && str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("status_sdk");
                if (iOptInt != 0) {
                    if (iOptInt == 1) {
                        massTransitRouteResult.error = SearchResult.ERRORNO.MASS_TRANSIT_SERVER_ERROR;
                        return true;
                    }
                    if (iOptInt == 2) {
                        massTransitRouteResult.error = SearchResult.ERRORNO.MASS_TRANSIT_OPTION_ERROR;
                        return true;
                    }
                    if (iOptInt != 1002) {
                        return false;
                    }
                    massTransitRouteResult.error = SearchResult.ERRORNO.MASS_TRANSIT_NO_POI_ERROR;
                    return true;
                }
                int iOptInt2 = jSONObject.optInt("type");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                if (jSONObjectOptJSONObject == null) {
                    return false;
                }
                if (iOptInt2 == 1) {
                    massTransitRouteResult.setOrigin(m42599a(iOptInt2, jSONObjectOptJSONObject.optJSONObject("origin_info")));
                    massTransitRouteResult.setDestination(m42599a(iOptInt2, jSONObjectOptJSONObject.optJSONObject("destination_info")));
                    massTransitRouteResult.setSuggestAddrInfo(m42600a(jSONObjectOptJSONObject));
                    massTransitRouteResult.error = SearchResult.ERRORNO.AMBIGUOUS_ROURE_ADDR;
                } else if (iOptInt2 == 2) {
                    TransitResultNode transitResultNodeM42599a = m42599a(iOptInt2, jSONObjectOptJSONObject.optJSONObject("origin"));
                    massTransitRouteResult.setOrigin(transitResultNodeM42599a);
                    TransitResultNode transitResultNodeM42599a2 = m42599a(iOptInt2, jSONObjectOptJSONObject.optJSONObject("destination"));
                    massTransitRouteResult.setDestination(transitResultNodeM42599a2);
                    massTransitRouteResult.setTotal(jSONObjectOptJSONObject.optInt("total"));
                    massTransitRouteResult.setTaxiInfo(m42602b(jSONObjectOptJSONObject.optString("taxi")));
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("routes");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                        return false;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
                        if (jSONObjectOptJSONObject2 != null) {
                            MassTransitRouteLine massTransitRouteLine = new MassTransitRouteLine();
                            massTransitRouteLine.setDistance(jSONObjectOptJSONObject2.optInt("distance"));
                            massTransitRouteLine.setDuration(jSONObjectOptJSONObject2.optInt("duration"));
                            massTransitRouteLine.setArriveTime(jSONObjectOptJSONObject2.optString("arrive_time"));
                            massTransitRouteLine.setPrice(jSONObjectOptJSONObject2.optDouble("price"));
                            massTransitRouteLine.setPriceInfo(m42601a(jSONObjectOptJSONObject2.optJSONArray("price_detail")));
                            if (transitResultNodeM42599a != null) {
                                RouteNode routeNode = new RouteNode();
                                routeNode.setLocation(transitResultNodeM42599a.getLocation());
                                massTransitRouteLine.setStarting(routeNode);
                            }
                            if (transitResultNodeM42599a2 != null) {
                                RouteNode routeNode2 = new RouteNode();
                                routeNode2.setLocation(transitResultNodeM42599a2.getLocation());
                                massTransitRouteLine.setTerminal(routeNode2);
                            }
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("steps");
                            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                                massTransitRouteLine.setNewSteps(m42606d(jSONArrayOptJSONArray2));
                                arrayList.add(massTransitRouteLine);
                            }
                        }
                    }
                    massTransitRouteResult.setRoutelines(arrayList);
                    massTransitRouteResult.error = SearchResult.ERRORNO.NO_ERROR;
                }
                return true;
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public SearchResult mo40202a(String str) {
        MassTransitRouteResult massTransitRouteResult = new MassTransitRouteResult();
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("SDK_InnerError")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDK_InnerError");
                    if (jSONObjectOptJSONObject.has("PermissionCheckError")) {
                        massTransitRouteResult.error = SearchResult.ERRORNO.PERMISSION_UNFINISHED;
                        return massTransitRouteResult;
                    }
                    if (jSONObjectOptJSONObject.has("httpStateError")) {
                        String strOptString = jSONObjectOptJSONObject.optString("httpStateError");
                        if (strOptString.equals("NETWORK_ERROR")) {
                            massTransitRouteResult.error = SearchResult.ERRORNO.NETWORK_ERROR;
                            return massTransitRouteResult;
                        }
                        if (strOptString.equals("REQUEST_ERROR")) {
                            massTransitRouteResult.error = SearchResult.ERRORNO.REQUEST_ERROR;
                            return massTransitRouteResult;
                        }
                        massTransitRouteResult.error = SearchResult.ERRORNO.SEARCH_SERVER_INTERNAL_ERROR;
                        return massTransitRouteResult;
                    }
                }
                if (!m40206a(str, massTransitRouteResult, false) && !m42607a(str, massTransitRouteResult)) {
                    massTransitRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                }
                return massTransitRouteResult;
            } catch (Exception unused) {
                massTransitRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
                return massTransitRouteResult;
            }
        }
        massTransitRouteResult.error = SearchResult.ERRORNO.RESULT_NOT_FOUND;
        return massTransitRouteResult;
    }

    /* JADX INFO: renamed from: a */
    private List<PriceInfo> m42601a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            PriceInfo priceInfo = new PriceInfo();
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                priceInfo.setTicketType(jSONObjectOptJSONObject.optInt("ticket_type"));
                priceInfo.setTicketPrice(jSONObjectOptJSONObject.optDouble("ticket_price"));
            }
            arrayList.add(priceInfo);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private TransitResultNode m42599a(int i10, JSONObject jSONObject) {
        int iOptInt;
        LatLng latLng = null;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("wd");
        String strOptString2 = jSONObject.optString("city_name");
        if (i10 == 1) {
            iOptInt = jSONObject.optInt("city_code");
        } else {
            iOptInt = jSONObject.optInt("city_id");
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("location");
        if (jSONObjectOptJSONObject != null) {
            latLng = new LatLng(jSONObjectOptJSONObject.optDouble("lat"), jSONObjectOptJSONObject.optDouble(C11869f.f67377D));
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.baiduToGcj(latLng);
            }
        }
        return new TransitResultNode(iOptInt, strOptString2, latLng, strOptString);
    }

    /* JADX INFO: renamed from: a */
    private SuggestAddrInfo m42600a(JSONObject jSONObject) {
        SuggestAddrInfo suggestAddrInfo = new SuggestAddrInfo();
        suggestAddrInfo.setSuggestStartNode(m42604b(jSONObject.optJSONArray("origin_list")));
        suggestAddrInfo.setSuggestEndNode(m42604b(jSONObject.optJSONArray("destination_list")));
        return suggestAddrInfo;
    }

    @Override // com.baidu.platform.base.AbstractC7565b
    /* JADX INFO: renamed from: a */
    public void mo40204a(SearchResult searchResult, Object obj) {
        if (obj == null || !(obj instanceof OnGetRoutePlanResultListener)) {
            return;
        }
        ((OnGetRoutePlanResultListener) obj).onGetMassTransitRouteResult((MassTransitRouteResult) searchResult);
    }

    /* JADX INFO: renamed from: b */
    private List<PoiInfo> m42604b(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject = (JSONObject) jSONArray.opt(i10);
            if (jSONObject != null) {
                PoiInfo poiInfo = new PoiInfo();
                poiInfo.address = jSONObject.optString("address");
                poiInfo.uid = jSONObject.optString("uid");
                poiInfo.name = jSONObject.optString("name");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("location");
                if (jSONObjectOptJSONObject != null) {
                    poiInfo.location = new LatLng(jSONObjectOptJSONObject.optDouble("lat"), jSONObjectOptJSONObject.optDouble(C11869f.f67377D));
                    if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                        poiInfo.location = CoordTrans.baiduToGcj(poiInfo.location);
                    }
                }
                arrayList.add(poiInfo);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private TaxiInfo m42602b(String str) {
        JSONObject jSONObject;
        if (str == null || str.length() == 0 || "null".equals(str)) {
            return null;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e10) {
            e10.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        TaxiInfo taxiInfo = new TaxiInfo();
        taxiInfo.setDesc(jSONObject.optString("remark"));
        taxiInfo.setDistance(jSONObject.optInt("distance"));
        taxiInfo.setDuration(jSONObject.optInt("duration"));
        taxiInfo.setTotalPrice((float) jSONObject.optDouble("total_price"));
        taxiInfo.setStartPrice((float) jSONObject.optDouble("start_price"));
        taxiInfo.setPerKMPrice((float) jSONObject.optDouble("km_price"));
        return taxiInfo;
    }
}
