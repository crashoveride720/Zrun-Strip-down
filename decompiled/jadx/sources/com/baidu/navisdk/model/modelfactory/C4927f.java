package com.baidu.navisdk.model.modelfactory;

import android.content.Context;
import android.os.Bundle;
import com.baidu.entity.p068pb.Cars;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.entity.p068pb.TrafficPois;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.C4911q;
import com.baidu.navisdk.model.datastruct.C4914t;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.model.modelfactory.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4927f extends AbstractC4922a {

    /* JADX INFO: renamed from: y */
    public static ArrayList<RoutePlanNode> f23625y;

    /* JADX INFO: renamed from: b */
    private boolean f23627b;

    /* JADX INFO: renamed from: e */
    public ArrayList<C4914t> f23630e;

    /* JADX INFO: renamed from: f */
    public int f23631f;

    /* JADX INFO: renamed from: g */
    private boolean f23632g;

    /* JADX INFO: renamed from: h */
    private boolean f23633h;

    /* JADX INFO: renamed from: i */
    private int f23634i;

    /* JADX INFO: renamed from: j */
    private int f23635j;

    /* JADX INFO: renamed from: k */
    private Bundle[] f23636k;

    /* JADX INFO: renamed from: l */
    public Map<Integer, a> f23637l;

    /* JADX INFO: renamed from: m */
    private AbstractC7421f<String, String> f23638m;

    /* JADX INFO: renamed from: n */
    private Cars f23639n;

    /* JADX INFO: renamed from: o */
    private Cars f23640o;

    /* JADX INFO: renamed from: p */
    private boolean f23641p;

    /* JADX INFO: renamed from: q */
    private boolean f23642q;

    /* JADX INFO: renamed from: r */
    private boolean f23643r;

    /* JADX INFO: renamed from: s */
    private String f23644s;

    /* JADX INFO: renamed from: t */
    private int f23645t;

    /* JADX INFO: renamed from: u */
    private boolean f23646u;

    /* JADX INFO: renamed from: v */
    private int f23647v;

    /* JADX INFO: renamed from: w */
    private int f23648w;

    /* JADX INFO: renamed from: x */
    private int f23649x;

    /* JADX INFO: renamed from: a */
    private int f23626a = -1;

    /* JADX INFO: renamed from: c */
    private int f23628c = 0;

    /* JADX INFO: renamed from: d */
    private final ArrayList<RoutePlanNode> f23629d = new ArrayList<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.model.modelfactory.f$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public int f23650a;

        /* JADX INFO: renamed from: b */
        public int f23651b;

        /* JADX INFO: renamed from: c */
        public int f23652c;

        public a(C4927f c4927f) {
        }
    }

    static {
        new ArrayList();
    }

    public C4927f() {
        new C4911q();
        this.f23630e = new ArrayList<>();
        this.f23631f = 0;
        this.f23632g = false;
        this.f23633h = false;
        this.f23634i = 0;
        this.f23635j = 0;
        this.f23636k = null;
        this.f23637l = new HashMap();
        this.f23638m = null;
        this.f23646u = false;
        this.f23647v = 0;
        this.f23648w = 0;
        this.f23649x = -1;
    }

    /* JADX INFO: renamed from: b */
    private void m22475b(Context context, Bundle bundle) {
        a aVar = new a(this);
        aVar.f23652c = bundle.getInt("totaldistance");
        aVar.f23650a = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime);
        aVar.f23651b = bundle.getInt("nodenum");
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("parseRouteResult mDistance = " + aVar.f23652c + " mTime = " + aVar.f23650a + " mNodeNum = " + aVar.f23651b);
        }
        if (aVar.f23651b <= 0) {
            enumC7268i.m38104a("route plan not finished mNodeNum si 0");
        }
        String[] stringArray = bundle.getStringArray("nextroadname");
        if (stringArray == null) {
            stringArray = new String[aVar.f23651b];
            Arrays.fill(stringArray, "");
        }
        int[] intArray = bundle.getIntArray("distance");
        int[] intArray2 = bundle.getIntArray("turntype");
        bundle.getIntArray("ptX");
        bundle.getIntArray("ptY");
        bundle.getIntArray("roadCond");
        bundle.getIntArray("linkAngle");
        bundle.getString("mainroads");
        bundle.getInt("trafficlightcnt");
        bundle.getInt("tollfees");
        bundle.getInt("gasmoney");
        bundle.getString("pusDirection");
        bundle.getString("pusDetectedRoad");
        if (stringArray.length >= 1) {
            for (int i10 = 1; i10 < stringArray.length; i10++) {
                if (!C7283p0.m38228d(stringArray[i10])) {
                    String str = stringArray[i10];
                    break;
                }
            }
        }
        if (intArray2.length >= 2) {
            int i11 = intArray2[1];
        }
        if (intArray.length >= 2) {
            int i12 = intArray[0];
        }
        this.f23637l.put(Integer.valueOf(this.f23631f), aVar);
        EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38121e("mAllRoutePlanInfo.put  done mCurRouteIndex = " + this.f23631f);
        }
    }

    /* JADX INFO: renamed from: j */
    private String m22476j(int i10) {
        if (i10 <= 1) {
            return "";
        }
        if (i10 == 2) {
            return "高速优先";
        }
        if (i10 == 4) {
            return "不走高速";
        }
        if (i10 != 8) {
            return i10 != 16 ? "推荐" : "躲避拥堵";
        }
        return "少收费";
    }

    /* JADX INFO: renamed from: w */
    private void m22477w() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f23638m, true);
        this.f23638m = null;
    }

    /* JADX INFO: renamed from: a */
    public void m22487a(ArrayList<Bundle> arrayList) {
        m22492b();
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        m22492b();
        this.f23628c = arrayList.size();
        ArrayList<C4914t> arrayList2 = new ArrayList<>();
        for (int i10 = 0; i10 < this.f23628c; i10++) {
            Bundle bundle = arrayList.get(i10);
            int i11 = bundle.getInt("totaldistance");
            int i12 = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime);
            int i13 = bundle.getInt("trafficlightcnt");
            int i14 = bundle.getInt("tollfees");
            String string = bundle.getString("pusLabelName");
            int iM20487b = BNRoutePlaner.getInstance().m20487b();
            int i15 = bundle.getInt("pusLabelID");
            if ("".equals(string) && iM20487b != 1) {
                if (i10 == 0) {
                    string = m22476j(iM20487b);
                } else {
                    if (i10 == 1) {
                        string = "方案二";
                    }
                    if (i10 == 2) {
                        string = "方案三";
                    }
                }
            }
            arrayList2.add(new C4914t(i10, "", i14, i13, 0, i11, i12, string, bundle.getString("pusLabelTips"), i15));
        }
        this.f23630e = arrayList2;
        Bundle bundle2 = arrayList.get(0);
        bundle2.getIntArray("prefId");
        bundle2.getStringArray("prefStr");
    }

    /* JADX INFO: renamed from: c */
    public void m22496c() {
        LogUtil.m37974e("wangyang", "clearRouteResult");
        this.f23637l.clear();
        this.f23630e = new ArrayList<>();
        this.f23631f = 0;
    }

    /* JADX INFO: renamed from: d */
    public void m22500d(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RoutePlan", "setGuideType,guideType:" + i10);
        }
        this.f23645t = i10;
    }

    /* JADX INFO: renamed from: e */
    public synchronized boolean m22504e(boolean z10) {
        return z10;
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m22507f(boolean z10) {
        this.f23643r = z10;
    }

    /* JADX INFO: renamed from: g */
    public RoutePlanNode m22508g() {
        try {
            if (this.f23629d.size() <= 1) {
                return null;
            }
            ArrayList<RoutePlanNode> arrayList = this.f23629d;
            RoutePlanNode routePlanNode = arrayList.get(arrayList.size() - 1);
            if (!LogUtil.LOGGABLE) {
                return routePlanNode;
            }
            LogUtil.m37974e("RoutePlan", "getEndNode --> endNode = " + routePlanNode);
            return routePlanNode;
        } catch (Exception e10) {
            LogUtil.printException("getEndNode Exception:", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m22513h(boolean z10) {
        this.f23642q = z10;
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m22516i(boolean z10) {
        this.f23627b = z10;
    }

    /* JADX INFO: renamed from: k */
    public ArrayList<RoutePlanNode> m22519k() {
        if (LogUtil.LOGGABLE) {
            m22474a("getRouteInput", this.f23629d);
        }
        return (ArrayList) this.f23629d.clone();
    }

    /* JADX INFO: renamed from: l */
    public ArrayList<C4914t> m22520l() {
        return this.f23630e;
    }

    /* JADX INFO: renamed from: m */
    public Bundle m22521m() {
        LogUtil.m37974e("wangyang", "getRoutePlanBundle start");
        Bundle bundle = new Bundle();
        if (BNRoutePlaner.getInstance().m20335a(this.f23631f, bundle) != 2) {
            return null;
        }
        LogUtil.m37974e("wangyang", "getRoutePlanBundle: full");
        return bundle;
    }

    /* JADX INFO: renamed from: n */
    public int m22522n() {
        return this.f23626a;
    }

    /* JADX INFO: renamed from: o */
    public RoutePlanNode m22523o() {
        try {
            if (this.f23629d.size() <= 0) {
                return null;
            }
            return this.f23629d.get(0);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("getStartNode", e10);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public int m22524p() {
        a aVar = this.f23637l.get(Integer.valueOf(this.f23631f));
        if (aVar != null) {
            LogUtil.m37974e("wangyang", "getTotalDistanceInt-> Parse");
            return aVar.f23652c;
        }
        Bundle bundleM22521m = m22521m();
        if (bundleM22521m != null) {
            m22482a(C4665a.m20958c().m20959a(), bundleM22521m);
            if (m22490a(this.f23631f)) {
                a aVar2 = this.f23637l.get(Integer.valueOf(this.f23631f));
                if (aVar2 != null) {
                    return aVar2.f23652c;
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RoutePlan", "getTotalDistanceInt-> info == null");
                }
                return 0;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: q */
    public int m22525q() {
        try {
            if (m22490a(this.f23631f)) {
                return this.f23637l.get(Integer.valueOf(this.f23631f)).f23650a;
            }
            Bundle bundleM22521m = m22521m();
            if (bundleM22521m == null) {
                return 0;
            }
            m22482a(C4665a.m20958c().m20959a(), bundleM22521m);
            if (!m22490a(this.f23631f) || this.f23637l.get(Integer.valueOf(this.f23631f)) == null) {
                return 0;
            }
            return this.f23637l.get(Integer.valueOf(this.f23631f)).f23650a;
        } catch (Exception e10) {
            if (!LogUtil.LOGGABLE) {
                return 0;
            }
            LogUtil.printException("getTotalTimeInt", e10);
            return 0;
        }
    }

    /* JADX INFO: renamed from: r */
    public synchronized boolean m22526r() {
        return this.f23641p;
    }

    /* JADX INFO: renamed from: s */
    public synchronized boolean m22527s() {
        return this.f23643r;
    }

    /* JADX INFO: renamed from: t */
    public boolean m22528t() {
        return this.f23646u;
    }

    /* JADX INFO: renamed from: u */
    public synchronized boolean m22529u() {
        return this.f23642q;
    }

    /* JADX INFO: renamed from: v */
    public boolean m22530v() {
        return this.f23632g;
    }

    /* JADX INFO: renamed from: e */
    public int m22502e() {
        return this.f23635j;
    }

    /* JADX INFO: renamed from: e */
    public void m22503e(int i10) {
        this.f23647v = i10;
    }

    /* JADX INFO: renamed from: f */
    public void m22506f(int i10) {
        this.f23626a = i10;
    }

    /* JADX INFO: renamed from: h */
    public int m22511h() {
        return this.f23645t;
    }

    /* JADX INFO: renamed from: i */
    public synchronized String m22514i() {
        return this.f23644s;
    }

    /* JADX INFO: renamed from: f */
    public int m22505f() {
        return this.f23634i;
    }

    /* JADX INFO: renamed from: h */
    public void m22512h(int i10) {
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m22515i(int i10) {
        this.f23649x = i10;
    }

    /* JADX INFO: renamed from: c */
    public void m22497c(int i10) {
        this.f23634i = i10;
    }

    /* JADX INFO: renamed from: c */
    public void m22498c(boolean z10) {
        this.f23633h = z10;
    }

    /* JADX INFO: renamed from: d */
    public synchronized Cars m22499d() {
        return this.f23639n;
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m22501d(boolean z10) {
        this.f23641p = z10;
    }

    /* JADX INFO: renamed from: j */
    public void m22518j(boolean z10) {
        this.f23632g = z10;
    }

    /* JADX INFO: renamed from: j */
    public int m22517j() {
        return this.f23647v;
    }

    /* JADX INFO: renamed from: g */
    public void m22510g(boolean z10) {
        this.f23646u = z10;
    }

    /* JADX INFO: renamed from: g */
    public void m22509g(int i10) {
        this.f23648w = i10;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m22485a(TrafficPois trafficPois) {
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m22488a(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m22484a(PoiResult poiResult) {
    }

    /* JADX INFO: renamed from: a */
    public void m22482a(Context context, Bundle bundle) {
        if (context == null) {
            return;
        }
        try {
            m22475b(context, bundle);
        } catch (Exception e10) {
            EnumC7268i.ROUTE_PLAN.m38118d("parseRouteResult err: " + e10.getLocalizedMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m22490a(int i10) {
        return this.f23637l.get(Integer.valueOf(i10)) != null;
    }

    /* JADX INFO: renamed from: a */
    public void m22481a() {
        m22477w();
        this.f23629d.clear();
    }

    /* JADX INFO: renamed from: a */
    private void m22474a(String str, List<RoutePlanNode> list) {
        if (LogUtil.LOGGABLE) {
            if (list == null) {
                LogUtil.m37974e("RoutePlan", str + " --> routePlanNodeList is null!!!");
                return;
            }
            ArrayList<RoutePlanNode> arrayList = new ArrayList(list);
            StringBuilder sb2 = new StringBuilder(str + " --> routePlanNodeList is ");
            for (RoutePlanNode routePlanNode : arrayList) {
                sb2.append("\n       ");
                sb2.append(routePlanNode);
            }
            LogUtil.m37974e("RoutePlan", sb2.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public String m22478a(Context context, boolean z10) {
        return this.f23629d.size() <= 0 ? "" : m22479a(this.f23629d.get(0), z10);
    }

    /* JADX INFO: renamed from: a */
    public String m22480a(boolean z10) {
        try {
            if (this.f23629d.size() <= 1) {
                return "";
            }
            ArrayList<RoutePlanNode> arrayList = this.f23629d;
            return m22479a(arrayList.get(arrayList.size() - 1), z10);
        } catch (Exception e10) {
            LogUtil.printException("getEndName Exception:", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m22479a(RoutePlanNode routePlanNode, boolean z10) {
        String str;
        String str2 = "";
        if (routePlanNode == null || !routePlanNode.isNodeSettedData()) {
            return "";
        }
        try {
            int i10 = routePlanNode.mFrom;
            if (i10 != 1) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        str2 = "家";
                    } else if (i10 == 5) {
                        str2 = "公司";
                    } else if (C7283p0.m38228d(routePlanNode.mName)) {
                        str2 = "未知路";
                    } else {
                        str = routePlanNode.mName;
                        str2 = str;
                    }
                } else if (C7283p0.m38228d(routePlanNode.mName)) {
                    str2 = "我的位置";
                } else {
                    str = routePlanNode.mName;
                    str2 = str;
                }
            } else if (C7283p0.m38228d(routePlanNode.mName)) {
                str2 = "地图上的点";
            } else {
                str = routePlanNode.mName;
                str2 = str;
            }
        } catch (Exception e10) {
            LogUtil.m37974e("RoutePlan", e10.toString());
        }
        return (!z10 || str2.length() <= 6) ? str2 : str2.substring(0, 6).concat("...");
    }

    /* JADX INFO: renamed from: a */
    public void m22489a(Bundle[] bundleArr) {
        this.f23636k = bundleArr;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m22483a(Cars cars) {
        this.f23639n = cars;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m22486a(String str) {
        this.f23644s = str;
    }

    /* JADX INFO: renamed from: b */
    public void m22492b() {
        this.f23630e = new ArrayList<>();
    }

    /* JADX INFO: renamed from: b */
    public void m22495b(ArrayList<RoutePlanNode> arrayList) {
        if (LogUtil.LOGGABLE) {
            m22474a("setRouteInput", arrayList);
        }
        EnumC5120b.INSTANCE.m23672b(arrayList);
        if (arrayList == null) {
            return;
        }
        m22481a();
        for (RoutePlanNode routePlanNode : arrayList) {
            if (routePlanNode != null) {
                this.f23629d.add(routePlanNode.mo99640clone());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public String m22491b(boolean z10) {
        return this.f23629d.size() <= 0 ? "" : m22479a(this.f23629d.get(0), z10);
    }

    /* JADX INFO: renamed from: b */
    public void m22493b(int i10) {
        this.f23635j = i10;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m22494b(Cars cars) {
        this.f23640o = cars;
    }
}
