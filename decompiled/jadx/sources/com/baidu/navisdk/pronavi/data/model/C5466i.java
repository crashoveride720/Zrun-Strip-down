package com.baidu.navisdk.pronavi.data.model;

import android.text.TextUtils;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.module.pronavi.model.C5246b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.module.pronavi.model.C5253i;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5466i extends C5403b {

    /* JADX INFO: renamed from: e */
    private boolean f26678e;

    /* JADX INFO: renamed from: h */
    private int f26681h;

    /* JADX INFO: renamed from: i */
    private boolean f26682i;

    /* JADX INFO: renamed from: j */
    private volatile C5249e f26683j;

    /* JADX INFO: renamed from: k */
    private volatile C5249e f26684k;

    /* JADX INFO: renamed from: l */
    private volatile C5249e f26685l;

    /* JADX INFO: renamed from: o */
    private volatile boolean f26688o;

    /* JADX INFO: renamed from: p */
    private C5249e f26689p;

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26674a = C20228j.m95603a(b.f26690a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26675b = C20228j.m95603a(e.f26693a);

    /* JADX INFO: renamed from: c */
    private ArrayList<C5249e> f26676c = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26677d = C20228j.m95603a(c.f26691a);

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f26679f = C20228j.m95603a(d.f26692a);

    /* JADX INFO: renamed from: g */
    private C5253i f26680g = new C5253i();

    /* JADX INFO: renamed from: m */
    private final ArrayList<C5249e> f26686m = new ArrayList<>();

    /* JADX INFO: renamed from: n */
    private final HashMap<String, C5246b> f26687n = new HashMap<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.i$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final b f26690a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.i$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<ArrayList<C5249e>>> {

        /* JADX INFO: renamed from: a */
        public static final c f26691a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<ArrayList<C5249e>> invoke() {
            return new C4750d<>(new ArrayList());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.i$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<String>> {

        /* JADX INFO: renamed from: a */
        public static final d f26692a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<String> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.i$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4750d<ArrayList<C5249e>>> {

        /* JADX INFO: renamed from: a */
        public static final e f26693a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<ArrayList<C5249e>> invoke() {
            return new C4750d<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: e */
    private final boolean m26462e(C5249e c5249e) {
        if (c5249e.m24889s() == 2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighServicePanelM", "pullAllServiceAreaDatas isBadData-> 入口直接跳过");
            }
            return true;
        }
        if (c5249e.m24889s() == 3 || c5249e.m24889s() == 5) {
            if (C7283p0.m38228d(c5249e.m24867e()) && C7283p0.m38228d(c5249e.m24873g())) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGHighServicePanelM", "pullAllServiceAreaDatas isBadData-> 出口没有道路名和方向名，直接过滤");
                }
                return true;
            }
        } else {
            if (c5249e.m24889s() == 6) {
                EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e("RGHighServicePanelM", "pullAllServiceAreaDatas isBadData-> 单独的充电站，直接过滤");
                }
                return true;
            }
            if (c5249e.m24889s() == 7) {
                C4878b c4878b = (C4878b) c5249e.m24848a("charge_station_info");
                if (c4878b == null) {
                    EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
                    if (enumC7268i4.m38120d()) {
                        enumC7268i4.m38122e("RGHighServicePanelM", "pullChargeServiceAreaDatas isBadData-> 没有获取到充电站数据，展示默认ui\n data = " + c5249e);
                    }
                    c5249e.m24874g(4);
                } else if ((c4878b.m22088e().m22131h() <= 0 && c4878b.m22088e().m22123d() <= 0) || TextUtils.isEmpty(c4878b.m22098l())) {
                    EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
                    if (enumC7268i5.m38120d()) {
                        enumC7268i5.m38122e("RGHighServicePanelM", "pullChargeServiceAreaDatas isBadData-> 充电站快慢充总数都为0或者充电站名称为空，展示默认ui\n data = " + c5249e);
                    }
                    c5249e.m24874g(4);
                }
            }
        }
        if (c5249e.m24847a() > 0 && c5249e.m24847a() - this.f26681h > 0) {
            return false;
        }
        EnumC7268i enumC7268i6 = EnumC7268i.PRO_NAV;
        if (enumC7268i6.m38120d()) {
            enumC7268i6.m38122e("RGHighServicePanelM", "pullAllServiceAreaDatas isBadData-> 积算距离为负数，抛弃该服务区!, data.getAddDist()= " + c5249e.m24847a() + ", mCurAddDist= " + this.f26681h);
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    private final C4750d<Integer> m26463s() {
        return (C4750d) this.f26674a.getValue();
    }

    /* JADX INFO: renamed from: t */
    private final C4750d<ArrayList<C5249e>> m26464t() {
        return (C4750d) this.f26677d.getValue();
    }

    /* JADX INFO: renamed from: u */
    private final C4750d<String> m26465u() {
        return (C4750d) this.f26679f.getValue();
    }

    /* JADX INFO: renamed from: v */
    private final C4750d<ArrayList<C5249e>> m26466v() {
        return (C4750d) this.f26675b.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<C5249e> m26468a(boolean z10) {
        ArrayList<C5249e> value = m26464t().getValue();
        ArrayList<C5249e> arrayList = value != null ? new ArrayList<>(value) : null;
        if (!z10 || arrayList == null) {
            return arrayList != null ? arrayList : new ArrayList<>();
        }
        try {
            ArrayList<C5249e> arrayList2 = new ArrayList<>();
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C5249e c5249e = arrayList.get(i10);
                c5249e.getClass();
                C5249e c5249e2 = c5249e;
                if (!m26462e(c5249e2)) {
                    arrayList2.add(c5249e2);
                }
            }
            return arrayList2;
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38108a("getAllServiceAreaListData", e10);
            }
            return new ArrayList<>();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26477b(ArrayList<C5249e> arrayList) {
        arrayList.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighServicePanelM", "updateServiceAreaList: " + arrayList);
        }
        this.f26676c = arrayList;
        m26466v().setValue(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public final String m26479c() {
        return m26465u().getValue();
    }

    /* JADX INFO: renamed from: d */
    public final int m26482d() {
        return this.f26681h;
    }

    /* JADX INFO: renamed from: f */
    public final C5249e m26486f() {
        return this.f26689p;
    }

    /* JADX INFO: renamed from: g */
    public final ArrayList<C5249e> m26487g() {
        return this.f26686m;
    }

    /* JADX INFO: renamed from: h */
    public final HashMap<String, C5246b> m26488h() {
        return this.f26687n;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m26489i() {
        return this.f26682i;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m26490j() {
        return this.f26678e;
    }

    /* JADX INFO: renamed from: k */
    public final C5253i m26491k() {
        return this.f26680g;
    }

    /* JADX INFO: renamed from: l */
    public final C5249e m26492l() {
        return this.f26685l;
    }

    /* JADX INFO: renamed from: m */
    public final C5249e m26493m() {
        return this.f26684k;
    }

    /* JADX INFO: renamed from: n */
    public final C5249e m26494n() {
        return this.f26683j;
    }

    /* JADX INFO: renamed from: o */
    public final C4750d<ArrayList<C5249e>> m26495o() {
        return m26466v();
    }

    /* JADX INFO: renamed from: p */
    public final ArrayList<C5249e> m26496p() {
        return this.f26676c;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m26497q() {
        return this.f26688o;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    /* JADX INFO: renamed from: r */
    public final boolean m26498r() {
        boolean z10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("isNull-> ");
            if (m26466v().getValue() != null) {
                ArrayList<C5249e> value = m26466v().getValue();
                value.getClass();
                if (value.isEmpty()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            sb2.append(z10);
            enumC7268i.m38122e("RGHighwayPanelService", sb2.toString());
        }
        if (m26466v().getValue() != null) {
            ArrayList<C5249e> value2 = m26466v().getValue();
            value2.getClass();
            if (!value2.isEmpty()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGHighwayPanelService", "isHighWay-> " + C6929b0.m36405D().m36448q());
                }
                if (C6929b0.m36405D().m36448q()) {
                    return true;
                }
                if (m26466v().getValue() != null) {
                    ArrayList<C5249e> value3 = m26466v().getValue();
                    value3.getClass();
                    C5249e c5249e = value3.get(0);
                    c5249e.getClass();
                    if (c5249e.m24883m() <= 2000) {
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("RGHighwayPanelService", "isServicePanelCanShow-> true,nextStationData <= 2000");
                        }
                        return true;
                    }
                }
            }
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayPanelService", "isServicePanelCanShow-> false");
        }
        return false;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.i$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m26483d(C5249e c5249e) {
        this.f26683j = c5249e;
    }

    /* JADX INFO: renamed from: d */
    public final void m26484d(boolean z10) {
        this.f26678e = z10;
    }

    /* JADX INFO: renamed from: c */
    public final void m26481c(boolean z10) {
        this.f26688o = z10;
    }

    /* JADX INFO: renamed from: c */
    public final void m26480c(C5249e c5249e) {
        this.f26684k = c5249e;
    }

    /* JADX INFO: renamed from: b */
    public final void m26475b(C5249e c5249e) {
        this.f26685l = c5249e;
    }

    /* JADX INFO: renamed from: b */
    public final void m26474b(int i10) {
        m26463s().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: b */
    public final void m26478b(boolean z10) {
        this.f26682i = z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m26476b(String str) {
        str.getClass();
        m26465u().setValue(str);
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<ArrayList<C5249e>> m26473b() {
        return m26464t();
    }

    /* JADX INFO: renamed from: a */
    public final void m26470a(C5249e c5249e) {
        this.f26689p = c5249e;
    }

    /* JADX INFO: renamed from: a */
    public final void m26471a(C5253i c5253i) {
        c5253i.getClass();
        this.f26680g.m24988a(c5253i.m24995e());
        this.f26680g.m24994d(c5253i.m24993d());
        this.f26680g.m24996e(c5253i.m24997f());
        this.f26680g.m24992c(c5253i.m24991c());
        this.f26680g.m24990b(c5253i.m24989b());
        this.f26680g.m24987a(c5253i.m24986a());
    }

    /* JADX INFO: renamed from: a */
    public final void m26472a(ArrayList<C5249e> arrayList) {
        arrayList.getClass();
        m26464t().setValue(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final void m26469a(int i10) {
        this.f26681h = i10;
    }

    /* JADX INFO: renamed from: a */
    public final C5249e m26467a(String str) {
        str.getClass();
        ArrayList<C5249e> value = m26464t().getValue();
        if (value != null && !TextUtils.isEmpty(str)) {
            int size = value.size();
            for (int i10 = 0; i10 < size; i10++) {
                C5249e c5249e = value.get(i10);
                c5249e.getClass();
                C5249e c5249e2 = c5249e;
                if (C15526s.m79938b(str, c5249e2.m24881k())) {
                    return c5249e2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList<C5249e> m26485e() {
        return this.f26676c;
    }
}
