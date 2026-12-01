package com.baidu.navisdk.p159ui.routeguide.model;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.skyeye.C6433a;
import com.baidu.navisdk.util.common.C7270j;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.n */
/* JADX INFO: loaded from: classes3.dex */
public class C6943n {

    /* JADX INFO: renamed from: c */
    private a f33706c;

    /* JADX INFO: renamed from: d */
    private RoutePlanNode f33707d;

    /* JADX INFO: renamed from: g */
    private String f33710g;

    /* JADX INFO: renamed from: i */
    private int f33712i;

    /* JADX INFO: renamed from: j */
    private int f33713j;

    /* JADX INFO: renamed from: o */
    public String f33718o;

    /* JADX INFO: renamed from: p */
    public String f33719p;

    /* JADX INFO: renamed from: r */
    private int f33721r;

    /* JADX INFO: renamed from: s */
    private int f33722s;

    /* JADX INFO: renamed from: t */
    private String f33723t;

    /* JADX INFO: renamed from: a */
    private int f33704a = 0;

    /* JADX INFO: renamed from: b */
    private List<String> f33705b = new ArrayList();

    /* JADX INFO: renamed from: e */
    private String f33708e = JarUtils.getResources().getString(C4662R.string.nsdk_indoorpark_more_stall_not_info);

    /* JADX INFO: renamed from: f */
    private int f33709f = 0;

    /* JADX INFO: renamed from: h */
    private String f33711h = "";

    /* JADX INFO: renamed from: k */
    private String f33714k = "";

    /* JADX INFO: renamed from: l */
    private String f33715l = "";

    /* JADX INFO: renamed from: m */
    private boolean f33716m = true;

    /* JADX INFO: renamed from: n */
    private boolean f33717n = false;

    /* JADX INFO: renamed from: q */
    private int f33720q = 0;

    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX INFO: renamed from: a */
    public boolean m36651a() {
        boolean z10;
        if (this.f33716m) {
            C6433a.m31364m().m31367a(EnumC7268i.INDOOR_PARK, "start node building_id is null");
            z10 = true;
        } else {
            if (m36682u()) {
                C6433a.m31364m().m31367a(EnumC7268i.INDOOR_PARK, "outdoor park");
            } else {
                if (!m36679r() || TextUtils.isEmpty(m36672k())) {
                    z10 = false;
                }
                if (!z10) {
                    C6433a.m31364m().m31367a(EnumC7268i.INDOOR_PARK, "indoor floor or bid is null");
                }
            }
            z10 = true;
            if (!z10) {
                C6433a.m31364m().m31367a(EnumC7268i.INDOOR_PARK, "indoor floor or bid is null");
            }
        }
        boolean z11 = this.f33717n ? true : z10;
        EnumC7268i enumC7268i = EnumC7268i.INDOOR_PARK;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIndoorParkModel", "allowEnterIndoorPark->result = " + z11 + ", FloorList=" + this.f33705b.size() + ", MainBid=" + m36672k() + ", ParkType=" + this.f33720q + ", isOutDoorParkType=" + m36682u() + "");
        }
        return z11;
    }

    /* JADX INFO: renamed from: b */
    public void m36654b(String str) {
        this.f33710g = str;
    }

    /* JADX INFO: renamed from: c */
    public RoutePlanNode m36655c() {
        return this.f33707d;
    }

    /* JADX INFO: renamed from: d */
    public void m36659d(int i10) {
        this.f33712i = i10;
    }

    /* JADX INFO: renamed from: e */
    public void m36662e(int i10) {
        this.f33713j = i10;
    }

    /* JADX INFO: renamed from: f */
    public String m36664f() {
        return this.f33710g;
    }

    /* JADX INFO: renamed from: g */
    public void m36668g(String str) {
        this.f33723t = str;
    }

    /* JADX INFO: renamed from: h */
    public String m36669h() {
        return this.f33715l;
    }

    /* JADX INFO: renamed from: i */
    public int m36670i() {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        RoutePlanNode routePlanNodeM22508g = c4927f != null ? c4927f.m22508g() : null;
        if (routePlanNodeM22508g != null) {
            return routePlanNodeM22508g.getParkType();
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public List<String> m36671j() {
        return this.f33705b;
    }

    /* JADX INFO: renamed from: k */
    public String m36672k() {
        return this.f33716m ? this.f33714k : this.f33715l;
    }

    /* JADX INFO: renamed from: l */
    public int m36673l() {
        return this.f33720q;
    }

    /* JADX INFO: renamed from: m */
    public String m36674m() {
        return this.f33719p;
    }

    /* JADX INFO: renamed from: n */
    public String m36675n() {
        try {
            return new JSONObject(this.f33718o).optString("indoorpark_ext", null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    public int m36676o() {
        return this.f33712i;
    }

    /* JADX INFO: renamed from: p */
    public int m36677p() {
        return this.f33713j;
    }

    /* JADX INFO: renamed from: q */
    public String m36678q() {
        return this.f33723t;
    }

    /* JADX INFO: renamed from: r */
    public boolean m36679r() {
        List<String> list = this.f33705b;
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: s */
    public boolean m36680s() {
        return this.f33720q == 0;
    }

    /* JADX INFO: renamed from: t */
    public boolean m36681t() {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f == null || c4927f.m22508g() == null) {
            return false;
        }
        return C7270j.m38150c(c4927f.m22508g().getParkType());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RGIndoorParkModel{type=");
        sb2.append(this.f33704a);
        sb2.append(", floorList=");
        sb2.append(this.f33705b);
        sb2.append(", cardText='");
        sb2.append(this.f33708e);
        sb2.append("', action=");
        sb2.append(this.f33709f);
        sb2.append(", curFloor='");
        sb2.append(this.f33710g);
        sb2.append("', mainBid='");
        sb2.append(this.f33711h);
        sb2.append("', parkTotal=");
        sb2.append(this.f33712i);
        sb2.append(", parkleft=");
        sb2.append(this.f33713j);
        sb2.append(", mNaviMode=");
        sb2.append(this.f33720q);
        sb2.append(", mEndNodeParkType=");
        sb2.append(this.f33721r);
        sb2.append(", curStall=");
        a aVar = this.f33706c;
        sb2.append(aVar != null ? aVar.toString() : null);
        sb2.append(", \n\tbeforeEndNode=");
        RoutePlanNode routePlanNode = this.f33707d;
        sb2.append(routePlanNode != null ? routePlanNode.toString() : null);
        sb2.append('}');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public boolean m36682u() {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        RoutePlanNode routePlanNodeM22508g = c4927f != null ? c4927f.m22508g() : null;
        if (routePlanNodeM22508g != null) {
            return C7270j.m38151d(routePlanNodeM22508g.getParkType());
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public boolean m36683v() {
        return this.f33720q == 1;
    }

    /* JADX INFO: renamed from: w */
    public boolean m36684w() {
        return this.f33720q == 2;
    }

    /* JADX INFO: renamed from: x */
    public boolean m36685x() {
        int i10 = this.f33720q;
        return i10 == 2 || i10 == 1;
    }

    /* JADX INFO: renamed from: y */
    public boolean m36686y() {
        return this.f33716m;
    }

    /* JADX INFO: renamed from: z */
    public void m36687z() {
        this.f33716m = false;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.n$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private String f33724a = "";

        /* JADX INFO: renamed from: b */
        private String f33725b = "";

        /* JADX INFO: renamed from: c */
        private String f33726c = "";

        /* JADX INFO: renamed from: d */
        private String f33727d = "";

        /* JADX INFO: renamed from: e */
        private int f33728e;

        /* JADX INFO: renamed from: f */
        private int f33729f;

        /* JADX INFO: renamed from: g */
        private double f33730g;

        /* JADX INFO: renamed from: h */
        private double f33731h;

        /* JADX INFO: renamed from: a */
        public static a m36688a(JSONObject jSONObject) {
            a aVar;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkModel", "newInstance->jsonObject=" + jSONObject.toString());
            }
            try {
                String string = jSONObject.getString("name");
                String string2 = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_BID);
                String string3 = jSONObject.getString("uid");
                String string4 = jSONObject.getString("floor");
                float f10 = (float) jSONObject.getDouble("x");
                float f11 = (float) jSONObject.getDouble("y");
                aVar = new a();
                try {
                    aVar.m36690a(f10);
                    aVar.m36694b(f11);
                    Bundle bundleM38261b = C7286r.m38261b((int) f10, (int) f11);
                    if (bundleM38261b != null) {
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("RGIndoorParkModel", "newInstance->location=" + bundleM38261b.toString());
                        }
                        aVar.m36691a(bundleM38261b.getInt("LLx"));
                        aVar.m36695b(bundleM38261b.getInt("LLy"));
                    }
                    aVar.m36700d(string2);
                    aVar.m36698c(string3);
                    aVar.m36696b(string);
                    aVar.m36692a(string4);
                    return aVar;
                } catch (JSONException e10) {
                    e = e10;
                    EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                    if (enumC7268i2.m38120d()) {
                        e.printStackTrace();
                        enumC7268i2.m38122e("RGIndoorParkModel", "newInstance->exception=" + e.toString());
                    }
                    return aVar;
                }
            } catch (JSONException e11) {
                e = e11;
                aVar = null;
            }
        }

        /* JADX INFO: renamed from: b */
        public void m36696b(String str) {
            this.f33724a = str;
        }

        /* JADX INFO: renamed from: c */
        public int m36697c() {
            return this.f33728e;
        }

        /* JADX INFO: renamed from: d */
        public void m36700d(String str) {
            this.f33725b = str;
        }

        public String toString() {
            return "IndoorStall{name='" + this.f33724a + "', bID='" + this.f33725b + "', uid='" + this.f33726c + "', floor='" + this.f33727d + "', x=" + this.f33728e + ", y=" + this.f33729f + ", xMC=" + this.f33730g + ", yMC=" + this.f33731h + '}';
        }

        /* JADX INFO: renamed from: b */
        public void m36695b(int i10) {
            this.f33729f = i10;
        }

        /* JADX INFO: renamed from: c */
        public void m36698c(String str) {
            this.f33726c = str;
        }

        /* JADX INFO: renamed from: d */
        public int m36699d() {
            return this.f33729f;
        }

        /* JADX INFO: renamed from: b */
        public void m36694b(double d10) {
            this.f33731h = d10;
        }

        /* JADX INFO: renamed from: b */
        public String m36693b() {
            return this.f33726c;
        }

        /* JADX INFO: renamed from: a */
        public void m36692a(String str) {
            this.f33727d = str;
        }

        /* JADX INFO: renamed from: a */
        public void m36691a(int i10) {
            this.f33728e = i10;
        }

        /* JADX INFO: renamed from: a */
        public void m36690a(double d10) {
            this.f33730g = d10;
        }

        /* JADX INFO: renamed from: a */
        public String m36689a() {
            return this.f33724a;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m36652b() {
        return this.f33709f;
    }

    /* JADX INFO: renamed from: c */
    public void m36657c(String str) {
        this.f33715l = str;
    }

    /* JADX INFO: renamed from: d */
    public String m36658d() {
        return this.f33708e;
    }

    /* JADX INFO: renamed from: e */
    public int m36661e() {
        return this.f33722s;
    }

    /* JADX INFO: renamed from: f */
    public void m36666f(String str) {
        this.f33714k = str;
    }

    /* JADX INFO: renamed from: g */
    public a m36667g() {
        return this.f33706c;
    }

    /* JADX INFO: renamed from: b */
    public void m36653b(int i10) {
        this.f33722s = i10;
    }

    /* JADX INFO: renamed from: c */
    public void m36656c(int i10) {
        this.f33720q = i10;
    }

    /* JADX INFO: renamed from: d */
    public void m36660d(String str) {
        this.f33719p = str;
    }

    /* JADX INFO: renamed from: e */
    public void m36663e(String str) {
        this.f33718o = str;
    }

    /* JADX INFO: renamed from: f */
    public void m36665f(int i10) {
        this.f33704a = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m36650a(boolean z10) {
        this.f33717n = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m36645a(int i10) {
        this.f33709f = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m36648a(String str) {
        this.f33708e = str;
    }

    /* JADX INFO: renamed from: a */
    public void m36647a(a aVar) {
        this.f33706c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m36649a(JSONObject jSONObject) throws Exception {
        if (jSONObject != null) {
            m36644a(jSONObject.getJSONArray("floor_inuse"));
            int i10 = jSONObject.getInt("parktotal");
            int i11 = jSONObject.getInt("parkleft");
            String string = jSONObject.getString("parent_bid");
            String string2 = jSONObject.getString("tts");
            m36659d(i10);
            m36662e(i11);
            m36657c(string);
            m36668g(string2);
            a aVarM36688a = a.m36688a(jSONObject.getJSONObject("data"));
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGIndoorParkModel", "fillIndoorParkData->model=" + toString());
            }
            if (aVarM36688a != null) {
                this.f33706c = aVarM36688a;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m36644a(JSONArray jSONArray) {
        this.f33705b.clear();
        for (int i10 = 0; jSONArray != null && i10 < jSONArray.length(); i10++) {
            String strOptString = jSONArray.optString(i10);
            if (!TextUtils.isEmpty(strOptString)) {
                this.f33705b.add(strOptString);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m36646a(RoutePlanNode routePlanNode) {
        this.f33707d = routePlanNode;
    }
}
