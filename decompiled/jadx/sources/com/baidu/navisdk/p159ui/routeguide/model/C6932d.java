package com.baidu.navisdk.p159ui.routeguide.model;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.model.datastruct.chargestation.C4882f;
import com.baidu.navisdk.module.userclassification.C5366f;
import com.baidu.navisdk.module.userclassification.InterfaceC5365e;
import com.baidu.navisdk.pronavi.newenergy.logic.data.C5893a;
import com.baidu.navisdk.pronavi.p154ui.park.component.RGParkingTipComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6932d {

    /* JADX INFO: renamed from: e */
    public static boolean f33571e = false;

    /* JADX INFO: renamed from: a */
    private HashMap<String, String> f33572a;

    /* JADX INFO: renamed from: b */
    private final HashSet<String> f33573b;

    /* JADX INFO: renamed from: c */
    private C4882f f33574c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC5365e f33575d;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.d$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C6932d f33577a = new C6932d(null);
    }

    private C6932d() {
        this.f33573b = new HashSet<>();
        this.f33575d = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m36464a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject != null) {
                map.put(next, jSONObjectOptJSONObject.optString("icon_url", ""));
            }
        }
        this.f33572a = new HashMap<>(map);
    }

    /* JADX INFO: renamed from: c */
    public static C4878b m36465c(String str) {
        Bundle bundleM20339a = BNRoutePlaner.getInstance().m20339a(JNIGuidanceControl.getInstance().getSelectRouteIdx(), str);
        C4878b c4878bM22113a = C4878b.f23093E.m22113a(bundleM20339a);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGChargeStationModel", "getChargeStationFromEngine --> data = " + bundleM20339a + ", info = " + c4878bM22113a);
        }
        return c4878bM22113a;
    }

    /* JADX INFO: renamed from: e */
    public static C5893a m36466e() {
        if (!EnumC7268i.PRO_NAV.m38120d()) {
            return null;
        }
        C5893a c5893a = new C5893a();
        c5893a.m28641c(new Random().nextInt(6));
        c5893a.m28638b("111");
        c5893a.m28637b(100);
        c5893a.m28639b(RGParkingTipComponent.f29254s.m30865a());
        return c5893a;
    }

    /* JADX INFO: renamed from: f */
    public static C6932d m36467f() {
        return b.f33577a;
    }

    /* JADX INFO: renamed from: g */
    private C4882f m36468g() {
        int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
        ArrayList<Bundle> arrayList = new ArrayList<>();
        ArrayList<Bundle> arrayList2 = new ArrayList<>();
        Bundle bundle = new Bundle();
        BNRoutePlaner.getInstance().m20350a(selectRouteIdx, arrayList, bundle, 2);
        BNRoutePlaner.getInstance().m20349a(selectRouteIdx, arrayList2);
        return C4882f.f23182n.m22212a(arrayList, arrayList2, bundle, null);
    }

    /* JADX INFO: renamed from: b */
    public void m36472b() {
        C5366f.m25719a().m25739a(this.f33575d);
        this.f33573b.clear();
    }

    /* JADX INFO: renamed from: d */
    public void m36475d() {
        this.f33574c = m36468g();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.d$a */
    public class a implements InterfaceC5365e {
        public a() {
        }

        @Override // com.baidu.navisdk.module.userclassification.InterfaceC5365e
        /* JADX INFO: renamed from: a */
        public void mo22783a(Map<String, JSONObject> map, boolean z10, long j10) {
            C6932d.this.m36464a(map.get("new_eng_charge_station_config_info"));
        }

        @Override // com.baidu.navisdk.module.userclassification.InterfaceC5365e
        /* JADX INFO: renamed from: a */
        public Set<String> mo22782a() {
            HashSet hashSet = new HashSet();
            hashSet.add("new_eng_charge_station_config_info");
            return hashSet;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m36473b(String str) {
        return this.f33573b.contains(str);
    }

    public /* synthetic */ C6932d(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public String m36470a(int i10) {
        HashMap<String, String> map = this.f33572a;
        return map == null ? "" : map.get(String.valueOf(i10));
    }

    /* JADX INFO: renamed from: a */
    public void m36471a(String str) {
        this.f33573b.add(str);
    }

    /* JADX INFO: renamed from: a */
    public C4882f m36469a() {
        return this.f33574c;
    }

    /* JADX INFO: renamed from: c */
    public void m36474c() {
        C5366f.m25719a().m25740b(this.f33575d);
        HashMap<String, String> map = this.f33572a;
        if (map != null) {
            map.clear();
            this.f33572a = null;
        }
        this.f33573b.clear();
    }
}
