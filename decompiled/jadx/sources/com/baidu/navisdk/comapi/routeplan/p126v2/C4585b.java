package com.baidu.navisdk.comapi.routeplan.p126v2;

import android.os.Bundle;
import android.os.Handler;
import com.baidu.navisdk.adapter.BNaviCommonParams;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.v2.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4585b {

    /* JADX INFO: renamed from: o */
    public int[] f21882o;

    /* JADX INFO: renamed from: a */
    public RoutePlanNode f21868a = null;

    /* JADX INFO: renamed from: b */
    public RoutePlanNode f21869b = null;

    /* JADX INFO: renamed from: c */
    public List<RoutePlanNode> f21870c = null;

    /* JADX INFO: renamed from: d */
    public int f21871d = 0;

    /* JADX INFO: renamed from: e */
    public int f21872e = 0;

    /* JADX INFO: renamed from: f */
    public int f21873f = 29;

    /* JADX INFO: renamed from: g */
    public int f21874g = 1;

    /* JADX INFO: renamed from: h */
    public int f21875h = -1;

    /* JADX INFO: renamed from: i */
    public int f21876i = -1;

    /* JADX INFO: renamed from: j */
    public boolean f21877j = false;

    /* JADX INFO: renamed from: k */
    public String f21878k = "";

    /* JADX INFO: renamed from: l */
    String f21879l = "";

    /* JADX INFO: renamed from: m */
    public int f21880m = 30;

    /* JADX INFO: renamed from: n */
    public int f21881n = 1440;

    /* JADX INFO: renamed from: p */
    public AbstractC4584a f21883p = null;

    /* JADX INFO: renamed from: q */
    public Handler f21884q = null;

    /* JADX INFO: renamed from: r */
    public Bundle f21885r = null;

    /* JADX INFO: renamed from: s */
    public int f21886s = -1;

    /* JADX INFO: renamed from: t */
    public Bundle f21887t = new Bundle();

    /* JADX INFO: renamed from: u */
    public Map<String, Object> f21888u = new HashMap();

    /* JADX INFO: renamed from: a */
    public String m20422a(int i10) {
        if (i10 == 2) {
            return "导航内的算路";
        }
        if (i10 == 10) {
            return "路线算路结果页算路(轻导航)";
        }
        if (i10 == 107) {
            return "首页全量算路";
        }
        if (i10 == 15) {
            return "快捷方式调起的算路(导航)";
        }
        if (i10 == 16) {
            return "静默自动进入轻导航";
        }
        switch (i10) {
            case 4:
                return "路线入口算路";
            case 5:
                return "POI页面点导航";
            case 6:
                return "POI页面点到这去";
            case 7:
                return "OPEN API 调用算路";
            case 8:
                return "pbdata 调用算路";
            default:
                switch (i10) {
                    case 20:
                        return "点击回家";
                    case 21:
                        return "点击去公司";
                    case 22:
                        return "crash恢复算路导航";
                    case 23:
                        return "驾车页刷新按钮算路";
                    case 24:
                        return "驾车页改偏好重新算路";
                    case 25:
                        return "驾车页修改途经点算路";
                    case 26:
                        return "驾车页进入导航因二次分片数据获取失败发起的全量算路";
                    case 27:
                        return "驾车页点击小黄条上离线转在线按钮";
                    case 28:
                        return "驾车页进入导航因mrsl失效发起的算路";
                    case 29:
                        return "其他入口，比如收藏夹等";
                    case 30:
                        return "行程助手发起算路";
                    case 31:
                        return "预加载算路";
                    case 32:
                        return "用车，仅算路并获取路线全量cars";
                    case 33:
                        return "路线算路来源 － 驾车首页 - 历史记录";
                    case 34:
                        return "从语音进入算路结果页";
                    case 35:
                        return "OpenAPI直接发起导航";
                    case 36:
                        return "终点通知型消息";
                    case 37:
                        return "综合出行";
                    case 38:
                        return "行前语音更新个性化路线，走XX路，不走XX路";
                    case 39:
                        return "直接语音进导航";
                    case 40:
                        return "路线雷达点击刷新";
                    case 41:
                        return "路线雷达其他入口";
                    case 42:
                        return "前置算路，地图首页大框模糊检索预加载算路";
                    case 43:
                        return "未来出行";
                    case 44:
                        return "ugc躲避拥堵";
                    case 45:
                        return "拥堵路段躲避拥堵";
                    case 46:
                        return "驾车页定位方式和精度变化后刷新路线";
                    case 47:
                        return "新版收藏夹发起算路";
                    default:
                        switch (i10) {
                            case 49:
                                return "moss 回家";
                            case 50:
                                return "moss 去公司";
                            case 51:
                                return "moss 回家带路线";
                            case 52:
                                return "moss 去公司带路线";
                            case 53:
                                return "护航";
                            case 54:
                                return "moss 关注路线";
                            case 55:
                                return "极速导航";
                            default:
                                switch (i10) {
                                    case 57:
                                        return "室内导航，最近一个绑路点发起算路";
                                    case 58:
                                        return "轨迹还原路线";
                                    case 59:
                                        return "moss 去常用地址";
                                    default:
                                        switch (i10) {
                                            case 102:
                                                return "du eta";
                                            case 103:
                                                return "外部sdk算路";
                                            case 104:
                                                return "智行算路";
                                            default:
                                                return "算路 entry 异常，请注意";
                                        }
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: b */
    public String m20424b() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : this.f21888u.keySet()) {
                jSONObject.put(str, m20420a(str, this.f21888u.get(str)));
            }
        } catch (JSONException e10) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a("getClientInfo err", e10.toString());
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("", e10);
            }
        }
        Bundle bundle = this.f21885r;
        if (bundle != null && bundle.containsKey("strategy_label")) {
            try {
                jSONObject.put("strategy_label", this.f21885r.getString("strategy_label"));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        Bundle bundle2 = this.f21885r;
        if (bundle2 != null && bundle2.containsKey(BNaviCommonParams.RoutePlanKey.ASSIGN_ROUTE)) {
            try {
                jSONObject.put("extra", this.f21885r.getString(BNaviCommonParams.RoutePlanKey.ASSIGN_ROUTE));
                return jSONObject.toString();
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: c */
    public String m20425c() {
        int i10 = this.f21873f;
        if (i10 == 39 || i10 == 41 || i10 == 2) {
            Bundle bundle = this.f21885r;
            if (bundle == null || !bundle.containsKey("speech_id")) {
                return null;
            }
            return this.f21885r.getString("speech_id");
        }
        Bundle bundle2 = this.f21885r;
        if (bundle2 == null || !bundle2.containsKey("src_open_api")) {
            return null;
        }
        return this.f21885r.getString("src_open_api");
    }

    /* JADX INFO: renamed from: d */
    public float m20426d() {
        Bundle bundle = this.f21885r;
        return (bundle == null || !bundle.containsKey("map_level")) ? LlmConfig.TEMPERATURE_MIN : this.f21885r.getFloat("map_level");
    }

    /* JADX INFO: renamed from: e */
    public byte[] m20427e() {
        Bundle bundle = this.f21885r;
        if (bundle == null || !bundle.containsKey("pb_data")) {
            return null;
        }
        return this.f21885r.getByteArray("pb_data");
    }

    /* JADX INFO: renamed from: f */
    public int m20428f() {
        Bundle bundle = this.f21885r;
        if (bundle == null || !bundle.containsKey("pb_data")) {
            return 0;
        }
        return this.f21885r.getByteArray("pb_data").length;
    }

    /* JADX INFO: renamed from: g */
    public int m20429g() {
        Bundle bundle = this.f21885r;
        if (bundle == null || !bundle.containsKey("pb_data_route_data_mode")) {
            return -1;
        }
        return this.f21885r.getInt("pb_data_route_data_mode");
    }

    /* JADX INFO: renamed from: h */
    public int m20430h() {
        Bundle bundle = this.f21885r;
        if (bundle == null || !bundle.containsKey("pb_data_type")) {
            return -1;
        }
        return this.f21885r.getInt("pb_data_type");
    }

    /* JADX INFO: renamed from: i */
    public String m20431i() {
        Bundle bundle = this.f21885r;
        if (bundle == null || !bundle.containsKey("place_name")) {
            return null;
        }
        return this.f21885r.getString("place_name");
    }

    /* JADX INFO: renamed from: j */
    public int m20432j() {
        Bundle bundle = this.f21885r;
        if (bundle == null || !bundle.containsKey("place_type")) {
            return 0;
        }
        return this.f21885r.getInt("place_type");
    }

    /* JADX INFO: renamed from: k */
    public int m20433k() {
        Bundle bundle = this.f21885r;
        if (bundle == null) {
            return 0;
        }
        int i10 = bundle.getInt("calc_route_sub_vehicle_type", 0);
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (!this.f21885r.containsKey("calc_route_sub_vehicle_type") || this.f21885r.getInt("calc_route_sub_vehicle_type") != 1 || interfaceC4704lM21161k == null || interfaceC4704lM21161k.mo19961U()) {
            return i10;
        }
        LogUtil.out("RPRequest", "getSubVehicleType() sdk 鉴权 --> 无新能源算路权限，已返回普通车辆类型");
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public int m20434l() {
        Bundle bundle = this.f21885r;
        if (bundle == null || !bundle.containsKey("user_action")) {
            return 0;
        }
        return this.f21885r.getInt("user_action");
    }

    /* JADX INFO: renamed from: m */
    public int m20435m() {
        Bundle bundle = this.f21885r;
        if (bundle == null) {
            return 1;
        }
        return bundle.getInt(BNaviCommonParams.RoutePlanKey.VEHICLE_TYPE, 1);
    }

    /* JADX INFO: renamed from: n */
    public int m20436n() {
        if (this.f21875h != 1) {
            return 0;
        }
        if (m20427e() == null || m20427e().length <= 0) {
            return 5061;
        }
        return (m20430h() == 0 || m20430h() == 1 || m20430h() == 2 || m20430h() == 4) ? 0 : 5061;
    }

    /* JADX INFO: renamed from: o */
    public String m20437o() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f21868a != null) {
            sb2.append("|uid=" + this.f21868a.mUID + ", from=" + this.f21868a.mFrom + ", geoP=" + this.f21868a.mGeoPoint);
        }
        if (this.f21869b != null) {
            sb2.append("|uid=" + this.f21869b.mUID + ", from=" + this.f21869b.mFrom + ", geoP=" + this.f21869b.mGeoPoint);
        }
        sb2.append("|prefer=");
        sb2.append(this.f21871d);
        sb2.append("|entry=");
        sb2.append(this.f21873f);
        sb2.append("|extra=");
        sb2.append(this.f21885r);
        sb2.append("|carPlate=");
        sb2.append(this.f21879l);
        sb2.append("|vehicle=");
        sb2.append(m20435m());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: p */
    public String m20438p() {
        try {
            RoutePlanNode routePlanNode = this.f21868a;
            String stringForAutoCheck = routePlanNode != null ? routePlanNode.toStringForAutoCheck() : null;
            RoutePlanNode routePlanNode2 = this.f21869b;
            return "{\"startNode\":" + stringForAutoCheck + ", \"endNode\":" + (routePlanNode2 != null ? routePlanNode2.toStringForAutoCheck() : null) + ", \"preference\":" + this.f21871d + ", \"subPreference\":" + this.f21872e + ", \"entry\":" + this.f21873f + ", \"source\":" + this.f21874g + ", \"intent\":" + this.f21875h + ", \"networkMode\":" + this.f21876i + ", \"hasMrsl\":" + this.f21877j + ", \"mrsl\":\"" + this.f21878k + "\", \"carNumber\":\"" + this.f21879l + "\", \"localRouteCarInfo\":\"" + this.f21887t.toString() + "\", \"mDriveRefTimeInterval\":" + this.f21880m + ", \"mDriveRefTimeDuration\":" + this.f21881n + ", \"outRoutePlanID\":" + this.f21886s + ", \"vehicle\":" + m20435m() + ", \"subVehicle\":" + m20433k() + '}';
        } catch (Exception unused) {
            return "";
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("hashCode=" + hashCode());
        if (this.f21868a != null) {
            stringBuffer.append("|start:name=" + this.f21868a.mName + ", uid=" + this.f21868a.mUID + ", from=" + this.f21868a.mFrom + ", nodeType=" + this.f21868a.mNodeType + ", poking=" + this.f21868a.isUserPokingPoint + ", did=" + this.f21868a.mDistrictID + ", geoP=" + this.f21868a.mGeoPoint + ", viewP=" + this.f21868a.mViewPoint);
        }
        if (this.f21869b != null) {
            stringBuffer.append("|end:name=" + this.f21869b.mName + ", uid=" + this.f21869b.mUID + ", from=" + this.f21869b.mFrom + ", nodeType=" + this.f21869b.mNodeType + ", poking=" + this.f21869b.isUserPokingPoint + ", did=" + this.f21869b.mDistrictID + ", geoP=" + this.f21869b.mGeoPoint + ", viewP=" + this.f21869b.mViewPoint);
        }
        List<RoutePlanNode> list = this.f21870c;
        if (list != null) {
            for (RoutePlanNode routePlanNode : list) {
                stringBuffer.append("|via:name=" + routePlanNode.mName + ", uid=" + routePlanNode.mUID + ", from=" + routePlanNode.mFrom + ", nodeType=" + routePlanNode.mNodeType + ", poking=" + routePlanNode.isUserPokingPoint + ", did=" + routePlanNode.mDistrictID + ", geoP=" + routePlanNode.mGeoPoint + ", viewP=" + routePlanNode.mViewPoint);
            }
        }
        stringBuffer.append("|prefer=" + this.f21871d);
        stringBuffer.append("|entry=" + this.f21873f);
        if (LogUtil.LOGGABLE) {
            stringBuffer.append("(");
            stringBuffer.append(m20422a(this.f21873f));
            stringBuffer.append(")");
        }
        stringBuffer.append("|intent=" + this.f21875h);
        stringBuffer.append("|source=" + this.f21874g);
        stringBuffer.append("|car=" + this.f21879l);
        stringBuffer.append("|listener=" + this.f21883p);
        stringBuffer.append("|handler=" + this.f21884q);
        stringBuffer.append("|extra=" + this.f21885r);
        stringBuffer.append("|networkMode=" + this.f21876i);
        stringBuffer.append("|localRouteCarInfo=" + this.f21887t.toString());
        stringBuffer.append("|carPlate=");
        stringBuffer.append(this.f21879l);
        stringBuffer.append("|vehicle=");
        stringBuffer.append(m20435m());
        stringBuffer.append("|subVehicle=");
        stringBuffer.append(m20433k());
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    private Object m20420a(String str, Object obj) {
        str.getClass();
        if (str.equals("asr_to_service")) {
            try {
                return new JSONObject((String) obj);
            } catch (Exception unused) {
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: a */
    public void m20423a(String str) {
        this.f21879l = str;
    }

    /* JADX INFO: renamed from: a */
    public String m20421a() {
        return this.f21879l;
    }
}
