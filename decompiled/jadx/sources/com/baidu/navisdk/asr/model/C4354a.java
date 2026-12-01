package com.baidu.navisdk.asr.model;

import com.baidu.location.LocationConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.model.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4354a {

    /* JADX INFO: renamed from: a */
    private final JSONObject f21342a = new JSONObject();

    /* JADX INFO: renamed from: e */
    private String m19332e(String str) {
        try {
            Object obj = this.f21342a.get("client");
            if (obj instanceof JSONObject) {
                return ((JSONObject) obj).getString(str);
            }
            return null;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public C4354a m19333a(int i10) {
        switch (i10) {
            case 1:
                m19335a("NaviPage", "", "");
                break;
            case 2:
                m19335a("RoutePage", "", "light_navi");
                break;
            case 3:
                m19335a("RoutePage", "", "navi_commute");
                break;
            case 4:
                m19335a("TruckPage", "", "");
                break;
            case 5:
                m19335a("MotorPage", "", "");
                break;
            case 6:
                m19335a("NewEngPage", "", "");
                break;
            case 7:
                m19335a("RoutePage", "RouteResultScene", "car_result");
                break;
            case 8:
                m19335a("RoutePage", "MotorRouteResultScene", "motor_result");
                break;
            case 9:
                m19335a("RoutePage", "TruckRouteResultScene", "truck_result");
                break;
            default:
                switch (i10) {
                    case 16:
                        m19335a("RoutePage", "NewEngResultScene", "neweng_result");
                        break;
                    case 17:
                        m19335a("FutureTravelPage", "FutureTravelScene", "future_trip");
                        break;
                    case 18:
                        m19335a("OnwaySearchClarifyPage", "OnwaySearchClarifyPage", "onway_search_clarify");
                        break;
                }
                break;
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C4354a m19342b(JSONObject jSONObject) {
        try {
            this.f21342a.put("j_info", jSONObject);
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: c */
    public C4354a m19345c(String str) {
        try {
            this.f21342a.put("resp_navi", str);
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: d */
    public C4354a m19347d(Object obj) {
        try {
            this.f21342a.put("list", obj);
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: f */
    public C4354a m19351f(Object obj) {
        try {
            this.f21342a.put("pgid", obj);
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: g */
    public C4354a m19352g(Object obj) {
        try {
            this.f21342a.put("pgname", obj);
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: h */
    public C4354a m19353h(Object obj) {
        try {
            this.f21342a.put("pgtype", obj);
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: i */
    public C4354a m19354i(Object obj) {
        try {
            this.f21342a.put("prodtype", obj);
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: j */
    public C4354a m19355j(Object obj) {
        try {
            this.f21342a.put("navi_route_list", obj);
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: k */
    public C4354a m19356k(Object obj) {
        m19337a("sceneid", obj);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C4354a m19357l(Object obj) {
        try {
            this.f21342a.put("speak_again", obj);
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: m */
    public C4354a m19358m(Object obj) {
        m19337a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, obj);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m19343b() {
        return m19332e("intention");
    }

    /* JADX INFO: renamed from: c */
    public C4354a m19344c(Object obj) {
        m19337a("intention", obj);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C4354a m19349d(JSONObject jSONObject) {
        try {
            this.f21342a.put("road_info", jSONObject);
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: b */
    public C4354a m19340b(Object obj) {
        m19337a("change", obj);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C4354a m19346c(JSONObject jSONObject) {
        try {
            this.f21342a.put("pois_info", jSONObject);
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: b */
    public C4354a m19341b(String str) {
        try {
            this.f21342a.put("cxt_speech", str);
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: d */
    public C4354a m19348d(String str) {
        m19337a("response_type", str);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C4354a m19350e(Object obj) {
        try {
            this.f21342a.put("node_list", obj);
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    public C4354a m19335a(Object obj, Object obj2, Object obj3) {
        m19352g(obj);
        m19351f(obj2);
        m19353h(obj3);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4354a m19337a(String str, Object obj) {
        try {
            Object objOpt = this.f21342a.opt("client");
            if (objOpt == null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str, obj);
                this.f21342a.put("client", jSONObject);
                return this;
            }
            if (objOpt instanceof JSONObject) {
                ((JSONObject) objOpt).put(str, obj);
            }
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    public C4354a m19334a(Object obj) {
        m19337a("is_ask_type", obj);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4354a m19338a(JSONObject jSONObject) {
        try {
            this.f21342a.put("intention_detail", jSONObject);
            return this;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    public C4354a m19336a(String str) {
        m19337a("broad_tts", str);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m19339a() {
        return this.f21342a.toString();
    }
}
