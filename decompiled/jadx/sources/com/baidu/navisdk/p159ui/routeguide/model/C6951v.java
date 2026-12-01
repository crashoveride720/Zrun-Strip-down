package com.baidu.navisdk.p159ui.routeguide.model;

import com.baidu.navisdk.model.datastruct.destrec.C4886b;
import com.baidu.navisdk.model.datastruct.destrec.C4896l;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C6951v {

    /* JADX INFO: renamed from: m */
    private static final int f33819m = 0;

    /* JADX INFO: renamed from: o */
    private static final int f33821o = 0;

    /* JADX INFO: renamed from: b */
    private String f33825b;

    /* JADX INFO: renamed from: c */
    private int f33826c;

    /* JADX INFO: renamed from: d */
    private int f33827d;

    /* JADX INFO: renamed from: e */
    private String f33828e;

    /* JADX INFO: renamed from: g */
    private List<a> f33830g;

    /* JADX INFO: renamed from: h */
    private b f33831h;

    /* JADX INFO: renamed from: j */
    private boolean f33833j;

    /* JADX INFO: renamed from: k */
    private boolean f33834k;

    /* JADX INFO: renamed from: l */
    public static final c f33818l = new c(null);

    /* JADX INFO: renamed from: n */
    private static final int f33820n = 2;

    /* JADX INFO: renamed from: p */
    private static final int f33822p = 1;

    /* JADX INFO: renamed from: q */
    private static final int f33823q = 2;

    /* JADX INFO: renamed from: a */
    private final String f33824a = "RGRemainStallModel";

    /* JADX INFO: renamed from: f */
    private int f33829f = f33821o;

    /* JADX INFO: renamed from: i */
    private int f33832i = f33819m;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.v$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f33835a;

        /* JADX INFO: renamed from: b */
        private int f33836b;

        /* JADX INFO: renamed from: c */
        private int f33837c;

        /* JADX INFO: renamed from: d */
        private b f33838d;

        /* JADX INFO: renamed from: e */
        private boolean f33839e;

        public a(String str, int i10, int i11, b bVar, boolean z10) {
            this.f33835a = str;
            this.f33836b = i10;
            this.f33837c = i11;
            this.f33838d = bVar;
            this.f33839e = z10;
        }

        /* JADX INFO: renamed from: a */
        public final b m36830a() {
            return this.f33838d;
        }

        /* JADX INFO: renamed from: b */
        public final int m36831b() {
            return this.f33836b;
        }

        /* JADX INFO: renamed from: c */
        public final String m36832c() {
            return this.f33835a;
        }

        /* JADX INFO: renamed from: d */
        public final int m36833d() {
            return this.f33837c;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m36834e() {
            return this.f33839e;
        }

        public String toString() {
            return "name: " + this.f33835a + ", left: " + this.f33836b + ", total: " + this.f33837c + ", chargeInfo: " + this.f33838d + ", isTesla: " + this.f33839e;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.v$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private String f33840a;

        /* JADX INFO: renamed from: b */
        private String f33841b;

        /* JADX INFO: renamed from: c */
        private String f33842c;

        public b(String str, String str2, String str3) {
            this.f33840a = str;
            this.f33841b = str2;
            this.f33842c = str3;
        }

        /* JADX INFO: renamed from: a */
        public final String m36835a() {
            return this.f33842c;
        }

        /* JADX INFO: renamed from: b */
        public final String m36836b() {
            return this.f33841b;
        }

        /* JADX INFO: renamed from: c */
        public final String m36837c() {
            return this.f33840a;
        }

        public String toString() {
            return "(standard=" + this.f33840a + ", dcPower=" + this.f33841b + ", acPower=" + this.f33842c + ')';
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m36819b(JSONObject jSONObject) {
        if (jSONObject == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f33824a, "fillChargeInfo-> json is null");
                return;
            }
            return;
        }
        if (!jSONObject.isNull("chargeinfo")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("chargeinfo");
            jSONObjectOptJSONObject.getClass();
            this.f33831h = new b(jSONObjectOptJSONObject.optString("standard"), jSONObjectOptJSONObject.optString("dc_power"), jSONObjectOptJSONObject.optString("ac_power"));
        } else {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f33824a, "fillChargeInfo-> chargeinfo is null");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final C4886b m36821a() {
        C4886b c4886b = new C4886b();
        String str = this.f33825b;
        str.getClass();
        c4886b.m22244a(str);
        String str2 = this.f33828e;
        str2.getClass();
        c4886b.m22248b(str2);
        c4886b.m22247b(this.f33826c);
        c4886b.m22254d(this.f33827d);
        c4886b.m22256e(2);
        List<a> list = this.f33830g;
        c4886b.m22245a((list == null || list.isEmpty()) ? false : true);
        c4886b.m22249b(this.f33833j);
        c4886b.m22252c(this.f33834k);
        c4886b.m22243a(this.f33832i == f33820n ? 1 : 0);
        if (this.f33826c <= 0) {
            c4886b.m22251c(3);
        }
        List<a> list2 = this.f33830g;
        if (list2 != null && list2.size() > 0) {
            List<a> list3 = this.f33830g;
            list3.getClass();
            for (a aVar : list3) {
                C4896l c4896l = new C4896l();
                String strM36832c = aVar.m36832c();
                strM36832c.getClass();
                c4896l.m22345a(strM36832c);
                c4896l.m22346b(aVar.m36833d());
                c4896l.m22344a(aVar.m36831b());
                c4886b.m22242a().add(c4896l);
            }
        }
        return c4886b;
    }

    /* JADX INFO: renamed from: c */
    public final int m36825c() {
        return this.f33832i;
    }

    /* JADX INFO: renamed from: d */
    public final String m36826d() {
        return this.f33825b;
    }

    /* JADX INFO: renamed from: e */
    public final int m36827e() {
        return this.f33826c;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m36828f() {
        int i10 = this.f33829f;
        return i10 == f33822p || i10 == f33823q;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m36829g() {
        return this.f33834k;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("name: ");
        sb2.append(this.f33825b);
        sb2.append(", park_left: ");
        sb2.append(this.f33826c);
        sb2.append(", park_total: ");
        sb2.append(this.f33827d);
        sb2.append(", uid: ");
        String str = this.f33828e;
        sb2.append(str != null ? str.toString() : null);
        sb2.append(", dynamic: ");
        sb2.append(this.f33832i);
        sb2.append(", smartParklotType: ");
        sb2.append(this.f33829f);
        sb2.append(", area_carport_list: ");
        List<a> list = this.f33830g;
        sb2.append(list != null ? list.toString() : null);
        sb2.append(", chargeInfo: ");
        b bVar = this.f33831h;
        sb2.append(bVar != null ? bVar.toString() : null);
        sb2.append(", isTesla: ");
        sb2.append(this.f33834k);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.v$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m36838a() {
            return C6951v.f33820n;
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final List<a> m36824b() {
        return this.f33830g;
    }

    /* JADX INFO: renamed from: a */
    public final void m36822a(JSONObject jSONObject, boolean z10) throws JSONException {
        if (jSONObject == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f33824a, "fillData-> json is null");
                return;
            }
            return;
        }
        String string = jSONObject.getString("name");
        String string2 = jSONObject.getString("uid");
        int i10 = jSONObject.getInt("park_left");
        int i11 = jSONObject.getInt("park_total");
        if (jSONObject.has("smart_parklot")) {
            this.f33829f = jSONObject.getInt("smart_parklot");
        }
        if (jSONObject.has("dynamic")) {
            this.f33832i = jSONObject.getInt("dynamic");
        }
        if (jSONObject.has("park_status")) {
            jSONObject.getInt("park_status");
        }
        this.f33825b = string;
        this.f33826c = i10;
        this.f33827d = i11;
        this.f33828e = string2;
        this.f33834k = z10;
        m36819b(jSONObject);
        m36818a(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private final void m36818a(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f33824a, "fillAreaCarportListInfo-> json is null");
                return;
            }
            return;
        }
        JSONArray jSONArray = !jSONObject.isNull("area_carport_list") ? jSONObject.getJSONArray("area_carport_list") : null;
        if (jSONArray == null && jSONObject.has("region_list")) {
            jSONArray = jSONObject.getJSONArray("region_list");
        }
        if (jSONArray == null) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f33824a, "fillAreaCarportListInfo-> jsonArray is null");
                return;
            }
            return;
        }
        this.f33830g = new ArrayList();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            jSONObject2.getClass();
            String string = jSONObject2.getString("name");
            int i11 = jSONObject2.getInt("left");
            int i12 = jSONObject2.getInt("total");
            List<a> list = this.f33830g;
            list.getClass();
            list.add(new a(string, i11, i12, this.f33831h, this.f33834k));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m36823a(boolean z10) {
        this.f33833j = z10;
    }
}
