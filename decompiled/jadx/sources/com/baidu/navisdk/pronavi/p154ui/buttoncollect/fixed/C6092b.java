package com.baidu.navisdk.pronavi.p154ui.buttoncollect.fixed;

import android.view.View;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.data.model.C5484y;
import com.baidu.navisdk.pronavi.icar.p140ui.buttoncollect.btnlogic.C5633b;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6066b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6067c;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6068d;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6069e;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6071g;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6076j;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6074a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic.C6085b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.umeng.analytics.pro.C11791bd;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.C20232n;
import p739xn.C20237s;
import p739xn.InterfaceC20227i;
import p765yn.C20796n;
import p765yn.C20810y;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6092b extends C5429d {

    /* JADX INFO: renamed from: b */
    private final ArrayList<AbstractC6065a> f28526b = new ArrayList<>(8);

    /* JADX INFO: renamed from: c */
    private final ArrayList<C6083a> f28527c = new ArrayList<>(4);

    /* JADX INFO: renamed from: d */
    private final ArrayList<C6083a> f28528d = new ArrayList<>(6);

    /* JADX INFO: renamed from: e */
    private final C1014a0<ArrayList<C6083a>> f28529e = new C1014a0<>();

    /* JADX INFO: renamed from: f */
    private final C1014a0<C20232n<C6083a, Integer>> f28530f = new C1014a0<>();

    /* JADX INFO: renamed from: g */
    private ArrayList<C6083a> f28531g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    private final C1014a0<ArrayList<C6083a>> f28532h = new C1014a0<>();

    /* JADX INFO: renamed from: i */
    private final C1014a0<C20232n<Boolean, Boolean>> f28533i = new C1014a0<>();

    /* JADX INFO: renamed from: j */
    private int f28534j = 6;

    /* JADX INFO: renamed from: k */
    private final C4749c<Integer> f28535k;

    /* JADX INFO: renamed from: l */
    private final C4749c<Integer> f28536l;

    /* JADX INFO: renamed from: m */
    private final e f28537m;

    /* JADX INFO: renamed from: n */
    private final ArrayList<C6083a> f28538n;

    /* JADX INFO: renamed from: o */
    private final ArrayList<C6083a> f28539o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC20227i f28540p;

    /* JADX INFO: renamed from: q */
    private final AbstractC7421f<String, String> f28541q;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.b$a */
    public static final class a implements C4749c.a<Integer> {
        public a() {
        }

        @Override // com.baidu.navisdk.framework.lifecycle.C4749c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            if (num == null || num.intValue() != 0) {
                C7424a.m39130a(C6092b.this.f28537m);
            } else {
                C7424a.m39130a(C6092b.this.f28537m);
                C7424a.m39133a((AbstractRunnableC7425b) C6092b.this.f28537m, 10001, 10000L);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.b$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<BNExpandConstraintLayout.State>> {

        /* JADX INFO: renamed from: a */
        public static final c f28543a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<BNExpandConstraintLayout.State> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.b$d */
    public static final class d extends AbstractC7421f<String, String> {
        public d() {
            super("RGFixedBtnCollectVM-autoHideTask", null);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C6092b.this.m29719r();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.b$e */
    public static final class e extends AbstractRunnableC7425b {
        public e(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6092b.this.m29739h().setValue(8);
        }
    }

    static {
        new b(null);
    }

    public C6092b() {
        C4749c<Integer> c4749c = new C4749c<>();
        this.f28535k = c4749c;
        C4749c<Integer> c4749c2 = new C4749c<>();
        this.f28536l = c4749c2;
        this.f28537m = new e("BNWorkerCentermultiMapAutoHide");
        ArrayList<C6083a> arrayList = new ArrayList<>(3);
        this.f28538n = arrayList;
        ArrayList<C6083a> arrayList2 = new ArrayList<>(3);
        this.f28539o = arrayList2;
        this.f28540p = C20228j.m95603a(c.f28543a);
        C6083a c6083a = new C6083a("");
        C6068d.a aVar = C6068d.f28467b;
        C20237s<Integer, Integer, Integer> c20237sM29556a = aVar.m29556a(0, true);
        c6083a.m29593b(String.valueOf(0));
        c6083a.m29592b(c20237sM29556a.m95625d().intValue());
        String string = JarUtils.getResources().getString(c20237sM29556a.m95626e().intValue());
        string.getClass();
        c6083a.m29597c(string);
        c6083a.m29601e(c20237sM29556a.m95627f().intValue());
        arrayList.add(c6083a);
        C6083a c6083a2 = new C6083a("");
        C20237s<Integer, Integer, Integer> c20237sM29556a2 = aVar.m29556a(2, true);
        c6083a2.m29593b(String.valueOf(2));
        c6083a2.m29592b(c20237sM29556a2.m95625d().intValue());
        String string2 = JarUtils.getResources().getString(c20237sM29556a2.m95626e().intValue());
        string2.getClass();
        c6083a2.m29597c(string2);
        c6083a2.m29601e(c20237sM29556a2.m95627f().intValue());
        arrayList.add(c6083a2);
        C6083a c6083a3 = new C6083a("");
        C20237s<Integer, Integer, Integer> c20237sM29556a3 = aVar.m29556a(3, true);
        c6083a3.m29593b(String.valueOf(3));
        c6083a3.m29592b(c20237sM29556a3.m95625d().intValue());
        String string3 = JarUtils.getResources().getString(c20237sM29556a3.m95626e().intValue());
        string3.getClass();
        c6083a3.m29597c(string3);
        c6083a3.m29601e(c20237sM29556a3.m95627f().intValue());
        arrayList.add(c6083a3);
        C6083a c6083a4 = new C6083a("");
        EnumC5850a enumC5850a = EnumC5850a.D3;
        C6067c.a aVar2 = C6067c.f28465b;
        C20237s<Integer, CharSequence[], Integer> c20237sM29553a = aVar2.m29553a(enumC5850a, enumC5850a);
        c6083a4.m29593b(enumC5850a.name());
        c6083a4.m29592b(c20237sM29553a.m95625d().intValue());
        c6083a4.m29597c(c20237sM29553a.m95626e()[0].toString());
        c6083a4.m29589a(C20796n.m97695k0(c20237sM29553a.m95626e()));
        c6083a4.m29601e(c20237sM29553a.m95627f().intValue());
        arrayList2.add(c6083a4);
        C6083a c6083a5 = new C6083a("");
        EnumC5850a enumC5850a2 = EnumC5850a.D2;
        C20237s<Integer, CharSequence[], Integer> c20237sM29553a2 = aVar2.m29553a(enumC5850a2, enumC5850a2);
        c6083a5.m29593b(enumC5850a2.name());
        c6083a5.m29592b(c20237sM29553a2.m95625d().intValue());
        c6083a5.m29597c(c20237sM29553a2.m95626e()[0].toString());
        c6083a5.m29589a(C20796n.m97695k0(c20237sM29553a2.m95626e()));
        c6083a5.m29601e(c20237sM29553a2.m95627f().intValue());
        arrayList2.add(c6083a5);
        C6083a c6083a6 = new C6083a("");
        EnumC5850a enumC5850a3 = EnumC5850a.SPLIT;
        C20237s<Integer, CharSequence[], Integer> c20237sM29553a3 = aVar2.m29553a(enumC5850a3, enumC5850a3);
        c6083a6.m29593b(enumC5850a3.name());
        c6083a6.m29592b(c20237sM29553a3.m95625d().intValue());
        c6083a6.m29597c(c20237sM29553a3.m95626e()[0].toString());
        c6083a6.m29589a(C20796n.m97695k0(c20237sM29553a3.m95626e()));
        c6083a6.m29601e(c20237sM29553a3.m95627f().intValue());
        arrayList2.add(c6083a6);
        c4749c2.m21394a(new a());
        c4749c2.addSource(m29736e(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.d
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6092b.m29702a(this.f28558a, (BNExpandConstraintLayout.State) obj);
            }
        });
        c4749c2.addSource(c4749c, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.e
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6092b.m29703a(this.f28559a, (Integer) obj);
            }
        });
        c4749c.addSource(c4749c2, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.f
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6092b.m29708b(this.f28560a, (Integer) obj);
            }
        });
        this.f28541q = new d();
    }

    /* JADX INFO: renamed from: c */
    private final void m29711c(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectVM", "updateBtnItem: " + str);
        }
        if (m29704a(str)) {
            m25964a(this.f28532h, this.f28531g);
        }
        int size = this.f28528d.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (C15526s.m79938b(this.f28528d.get(i10).m29605i(), str)) {
                m25964a(this.f28530f, new C20232n(this.f28528d.get(i10), Integer.valueOf(i10)));
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m29712d(int i10) {
        C6068d c6068d = (C6068d) m29695a("naviPlay", C6068d.class);
        if (c6068d != null) {
            C6083a c6083aM29709c = m29709c(i10);
            C6083a c6083aM29532a = c6068d.m29532a();
            if (c6083aM29532a != null) {
                c6083aM29532a.m29592b(c6083aM29709c.m29600e());
            }
            C6083a c6083aM29532a2 = c6068d.m29532a();
            if (c6083aM29532a2 != null) {
                c6083aM29532a2.m29597c(c6083aM29709c.m29606j());
            }
            C6083a c6083aM29532a3 = c6068d.m29532a();
            if (c6083aM29532a3 != null) {
                c6083aM29532a3.m29601e(c6083aM29709c.m29607k());
            }
            m29711c("naviPlay");
        }
    }

    /* JADX INFO: renamed from: q */
    private final void m29718q() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f28541q, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final void m29719r() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectVM", "hideByTimeOut: ");
        }
        m29730a(true);
    }

    /* JADX INFO: renamed from: s */
    private final void m29720s() {
        C6083a c6083a = new C6083a("naviPlay");
        C6083a c6083a2 = this.f28538n.get(0);
        c6083a2.getClass();
        C6083a c6083a3 = c6083a2;
        c6083a.m29597c(c6083a3.m29606j());
        c6083a.m29592b(c6083a3.m29600e());
        c6083a.m29601e(c6083a3.m29607k());
        C6068d c6068d = new C6068d();
        c6068d.m29533a(c6083a);
        this.f28526b.add(c6068d);
        C6083a c6083a4 = new C6083a(C11791bd.f66937j);
        c6083a4.m29597c("上报");
        c6083a4.m29592b(C4662R.drawable.bnav_ic_ugc_report_new);
        C6076j c6076j = new C6076j(true);
        c6076j.m29533a(c6083a4);
        this.f28526b.add(c6076j);
        C6083a c6083a5 = new C6083a("refresh");
        c6083a5.m29597c("刷新");
        c6083a5.m29592b(C4662R.drawable.nsdk_drawable_common_ic_avoid_traffic_refresh);
        C6071g c6071g = new C6071g();
        c6071g.m29533a(c6083a5);
        this.f28526b.add(c6071g);
        C6083a c6083a6 = new C6083a("offlineToOn");
        c6083a6.m29597c("转在线");
        c6083a6.m29592b(C4662R.drawable.nsdk_drawable_common_ic_offline_to_online);
        C6069e c6069e = new C6069e();
        c6069e.m29533a(c6083a6);
        this.f28526b.add(c6069e);
        C6083a c6083a7 = new C6083a("setting");
        c6083a7.m29597c("设置");
        c6083a7.m29592b(C4662R.drawable.bnav_rg_ic_setting);
        C5633b c5633b = new C5633b();
        c5633b.m29533a(c6083a7);
        this.f28526b.add(c5633b);
        C6083a c6083a8 = new C6083a("switch");
        C6083a c6083a9 = this.f28539o.get(0);
        c6083a9.getClass();
        C6083a c6083a10 = c6083a9;
        c6083a8.m29597c(c6083a10.m29606j());
        c6083a8.m29592b(c6083a10.m29600e());
        c6083a8.m29601e(c6083a10.m29607k());
        c6083a8.m29589a(c6083a10.m29591b());
        C6067c c6067c = new C6067c();
        c6067c.m29533a(c6083a8);
        this.f28526b.add(c6067c);
        C6083a c6083a11 = new C6083a("full");
        c6083a11.m29597c("全览");
        c6083a11.m29592b(C4662R.drawable.nsdk_drawable_common_ic_fullview_mode);
        C6066b c6066b = new C6066b();
        c6066b.m29533a(c6083a11);
        this.f28526b.add(c6066b);
        m29745n();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public final void m29729a(String str, String str2) {
        AbstractC6065a abstractC6065aM29705b;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectVM", "enterFSMState " + str2 + " -> " + str + ": ");
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -1834120729:
                    if (str.equals(RGFSMTable.FsmState.IndoorParkBrowse)) {
                        m29734c(true);
                    }
                    break;
                case -1814734476:
                    if (str.equals(RGFSMTable.FsmState.IndoorParkChoose)) {
                        m29730a(true);
                    }
                    break;
                case -1510446851:
                    if (str.equals(RGFSMTable.FsmState.IndoorPark)) {
                        m29730a(true);
                    }
                    break;
                case -502482441:
                    if (str.equals(RGFSMTable.FsmState.North2D)) {
                        m29730a(true);
                        abstractC6065aM29705b = m29705b("full");
                        if (abstractC6065aM29705b != null) {
                            abstractC6065aM29705b.mo29539f();
                        }
                        m29711c("full");
                    }
                    break;
                case 64876837:
                    if (str.equals(RGFSMTable.FsmState.Car3D)) {
                        m29730a(true);
                        abstractC6065aM29705b = m29705b("full");
                        if (abstractC6065aM29705b != null) {
                            abstractC6065aM29705b.mo29539f();
                        }
                        m29711c("full");
                    }
                    break;
                case 661670346:
                    if (str.equals(RGFSMTable.FsmState.EnlargeRoadmap)) {
                        m29730a(true);
                    }
                    break;
                case 1028825682:
                    if (str.equals(RGFSMTable.FsmState.BrowseMap)) {
                        m29734c(true);
                    }
                    break;
                case 1396695508:
                    if (str.equals(RGFSMTable.FsmState.Fullview)) {
                        m29730a(true);
                        abstractC6065aM29705b = m29705b("full");
                        if (abstractC6065aM29705b != null) {
                            abstractC6065aM29705b.mo29539f();
                        }
                        m29711c("full");
                    }
                    break;
            }
        }
        if (!C15526s.m79938b(RGFSMTable.FsmState.BrowseMap, str2) || C15526s.m79938b(RGFSMTable.FsmState.BrowseMap, str)) {
            return;
        }
        m29730a(true);
        m29721a(8);
    }

    /* JADX INFO: renamed from: b */
    public final void m29732b(String str, View view) {
        view.getClass();
        AbstractC6065a abstractC6065aM29705b = m29705b(str);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("onClickDynamicItem: ");
            sb2.append(str);
            sb2.append((char) 65307);
            sb2.append(abstractC6065aM29705b != null ? abstractC6065aM29705b.m29532a() : null);
            enumC7268i.m38122e("RGFixedBtnCollectVM", sb2.toString());
        }
        if (abstractC6065aM29705b == null || m25963a() == null) {
            return;
        }
        C5978b c5978bM25963a = m25963a();
        c5978bM25963a.getClass();
        if (InterfaceC6074a.a.m29561a(abstractC6065aM29705b, c5978bM25963a, view, null, 4, null)) {
            m29701a(this, abstractC6065aM29705b, false, 2, null);
            if (abstractC6065aM29705b.mo29537d()) {
                m29745n();
            } else if (abstractC6065aM29705b.mo29538e()) {
                abstractC6065aM29705b.mo29539f();
                m25964a(this.f28530f, new C20232n(abstractC6065aM29705b.m29532a(), Integer.valueOf(m29694a(abstractC6065aM29705b.m29532a()))));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<BNExpandConstraintLayout.State> m29736e() {
        return (C4750d) this.f28540p.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final C4749c<Integer> m29740i() {
        return this.f28535k;
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC1063x<C20232n<Boolean, Boolean>> m29741j() {
        return this.f28533i;
    }

    /* JADX INFO: renamed from: k */
    public final void m29742k() {
        m25964a(this.f28529e, this.f28528d);
        m25964a(this.f28532h, this.f28531g);
    }

    /* JADX INFO: renamed from: l */
    public final void m29743l() {
        Integer value;
        C5484y c5484y;
        C4750d<Integer> c4750dM26681c;
        for (C6083a c6083a : this.f28538n) {
            C20237s<Integer, Integer, Integer> c20237sM29556a = C6068d.f28467b.m29556a(Integer.parseInt(c6083a.m29605i()), true);
            int iIntValue = c20237sM29556a.m95622a().intValue();
            int iIntValue2 = c20237sM29556a.m95623b().intValue();
            int iIntValue3 = c20237sM29556a.m95624c().intValue();
            String string = JarUtils.getResources().getString(iIntValue2);
            string.getClass();
            c6083a.m29597c(string);
            c6083a.m29592b(iIntValue);
            c6083a.m29601e(iIntValue3);
        }
        Iterator<T> it = this.f28526b.iterator();
        while (it.hasNext()) {
            C6083a c6083aM29532a = ((AbstractC6065a) it.next()).m29532a();
            if (c6083aM29532a != null) {
                c6083aM29532a.m29601e(C4662R.color.nsdk_cl_text_h);
            }
            String strM29605i = c6083aM29532a != null ? c6083aM29532a.m29605i() : null;
            if (strM29605i != null) {
                int iHashCode = strM29605i.hashCode();
                if (iHashCode != -889473228) {
                    if (iHashCode != 1085444827) {
                        if (iHashCode == 2101819386 && strM29605i.equals("naviPlay")) {
                            C5978b c5978bM25963a = m25963a();
                            if (c5978bM25963a == null || (c5484y = (C5484y) c5978bM25963a.m25968b(C5484y.class)) == null || (c4750dM26681c = c5484y.m26681c()) == null || (value = c4750dM26681c.getValue()) == null) {
                                value = 0;
                            }
                            C6083a c6083aM29709c = m29709c(value.intValue());
                            c6083aM29532a.m29597c(c6083aM29709c.m29606j());
                            c6083aM29532a.m29592b(c6083aM29709c.m29600e());
                            c6083aM29532a.m29601e(c6083aM29709c.m29607k());
                        }
                    } else if (strM29605i.equals("refresh")) {
                        c6083aM29532a.m29592b(C4662R.drawable.nsdk_drawable_common_ic_avoid_traffic_refresh);
                    }
                } else if (strM29605i.equals("switch")) {
                    c6083aM29532a.m29601e(C4662R.color.bnav_switch_btn_selected_color);
                }
            }
        }
        m29742k();
    }

    /* JADX INFO: renamed from: m */
    public final void m29744m() {
        m29698a(10000L);
    }

    /* JADX INFO: renamed from: n */
    public final void m29745n() {
        C5978b c5978bM25963a;
        C6085b c6085b;
        this.f28527c.clear();
        int i10 = 1;
        for (AbstractC6065a abstractC6065a : this.f28526b) {
            if (abstractC6065a.mo27486a(m25963a()) && abstractC6065a.m29532a() != null) {
                abstractC6065a.mo29539f();
                ArrayList<C6083a> arrayList = this.f28527c;
                C6083a c6083aM29532a = abstractC6065a.m29532a();
                c6083aM29532a.getClass();
                arrayList.add(c6083aM29532a);
                C6083a c6083aM29532a2 = abstractC6065a.m29532a();
                c6083aM29532a2.getClass();
                if (C15526s.m79938b(c6083aM29532a2.m29605i(), "switch")) {
                    i10 = 2;
                }
            }
            if (this.f28527c.size() >= this.f28534j) {
                break;
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectVM", "updateAllData: " + this.f28527c);
        }
        this.f28531g.clear();
        if (i10 == 1) {
            m29721a(8);
        }
        int size = this.f28527c.size() - 1;
        int size2 = this.f28527c.size() - i10;
        if (size2 <= size) {
            while (true) {
                C6083a c6083aRemove = this.f28527c.remove(size);
                c6083aRemove.getClass();
                C6083a c6083a = c6083aRemove;
                if (!this.f28531g.contains(c6083a) && (c5978bM25963a = m25963a()) != null && (c6085b = (C6085b) c5978bM25963a.mo25969c(C6085b.class)) != null) {
                    c6085b.m29646b(!C15526s.m79938b(c6083a.m29605i(), C11791bd.f66937j));
                }
                this.f28531g.add(c6083a);
                if (size == size2) {
                    break;
                } else {
                    size--;
                }
            }
        }
        C20810y.m97753N(this.f28531g);
        m25964a(this.f28532h, this.f28531g);
        this.f28528d.clear();
        this.f28528d.addAll(this.f28527c);
        m25964a(this.f28529e, this.f28528d);
        this.f28527c.clear();
    }

    /* JADX INFO: renamed from: o */
    public final void m29746o() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectVM", "updateFullBtn: ");
        }
        C6066b c6066b = (C6066b) m29695a("full", C6066b.class);
        if (c6066b != null) {
            c6066b.mo29539f();
            m29711c(c6066b.m29534b());
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m29747p() {
        C6076j c6076j = (C6076j) m29695a(C11791bd.f66937j, C6076j.class);
        if (c6076j != null) {
            m29711c(c6076j.m29534b());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.b$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC1063x<ArrayList<C6083a>> m29737f() {
        return this.f28529e;
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC1063x<C20232n<C6083a, Integer>> m29738g() {
        return this.f28530f;
    }

    /* JADX INFO: renamed from: h */
    public final C4749c<Integer> m29739h() {
        return this.f28536l;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1063x<ArrayList<C6083a>> m29735d() {
        return this.f28532h;
    }

    /* JADX INFO: renamed from: c */
    public final void m29734c(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectVM", "openBtnCollect: " + z10);
        }
        m25964a(this.f28533i, new C20232n(Boolean.TRUE, Boolean.valueOf(z10)));
    }

    /* JADX INFO: renamed from: c */
    private final C6083a m29709c(int i10) {
        Object next;
        String strValueOf = String.valueOf(i10);
        Iterator<T> it = this.f28538n.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C15526s.m79938b(((C6083a) next).m29605i(), strValueOf));
        C6083a c6083a = (C6083a) next;
        if (c6083a != null) {
            return c6083a;
        }
        C6083a c6083a2 = this.f28538n.get(0);
        c6083a2.getClass();
        return c6083a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m29710c(C6092b c6092b, Integer num) {
        c6092b.getClass();
        num.getClass();
        c6092b.m29712d(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m29708b(C6092b c6092b, Integer num) {
        c6092b.getClass();
        if (num != null && num.intValue() == 0) {
            Integer value = c6092b.f28535k.getValue();
            if (value != null && value.intValue() == 8) {
                return;
            }
            c6092b.f28535k.setValue(8);
        }
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        m29720s();
    }

    /* JADX INFO: renamed from: b */
    private final void m29706b(EnumC5850a enumC5850a) {
        C6067c c6067c = (C6067c) m29695a("switch", C6067c.class);
        if (c6067c != null) {
            C6083a c6083aM29696a = m29696a(enumC5850a);
            C6083a c6083aM29532a = c6067c.m29532a();
            if (c6083aM29532a != null) {
                c6083aM29532a.m29592b(c6083aM29696a.m29600e());
            }
            C6083a c6083aM29532a2 = c6067c.m29532a();
            if (c6083aM29532a2 != null) {
                c6083aM29532a2.m29597c(c6083aM29696a.m29606j());
            }
            C6083a c6083aM29532a3 = c6067c.m29532a();
            if (c6083aM29532a3 != null) {
                c6083aM29532a3.m29589a(c6083aM29696a.m29591b());
            }
            C6083a c6083aM29532a4 = c6067c.m29532a();
            if (c6083aM29532a4 != null) {
                c6083aM29532a4.m29601e(c6083aM29696a.m29607k());
            }
            m29711c("switch");
        }
    }

    /* JADX INFO: renamed from: b */
    private final AbstractC6065a m29705b(String str) {
        Object next;
        Iterator<T> it = this.f28526b.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (C15526s.m79938b(((AbstractC6065a) next).m29534b(), str)) {
                return (AbstractC6065a) next;
            }
        }
        next = null;
        return (AbstractC6065a) next;
    }

    /* JADX INFO: renamed from: b */
    public final void m29733b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectVM", "onFixedBtnCollectStatusChange: " + z10);
        }
        if (z10) {
            C5978b c5978bM25963a = m25963a();
            if (c5978bM25963a == null || c5978bM25963a.m26194c(RGFSMTable.FsmState.BrowseMap)) {
                return;
            }
            m29698a(10000L);
            return;
        }
        m29718q();
    }

    /* JADX INFO: renamed from: b */
    public final void m29731b(int i10) {
        this.f28535k.setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29702a(C6092b c6092b, BNExpandConstraintLayout.State state) {
        c6092b.getClass();
        if (state == BNExpandConstraintLayout.State.CLOSE) {
            c6092b.f28536l.setValue(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29703a(C6092b c6092b, Integer num) {
        c6092b.getClass();
        if (num != null && num.intValue() == 0) {
            Integer value = c6092b.f28536l.getValue();
            if (value != null && value.intValue() == 8) {
                return;
            }
            c6092b.f28536l.setValue(8);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29725a(C5978b c5978b, LifecycleOwner lifecycleOwner) {
        C5474o c5474o;
        C4750d<C5474o.b> c4750dM26559c;
        C5484y c5484y;
        C4750d<Integer> c4750dM26681c;
        lifecycleOwner.getClass();
        if (c5978b != null && (c5484y = (C5484y) c5978b.m25968b(C5484y.class)) != null && (c4750dM26681c = c5484y.m26681c()) != null) {
            c4750dM26681c.observe(lifecycleOwner, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.g
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C6092b.m29710c(this.f28561a, (Integer) obj);
                }
            });
        }
        if (c5978b == null || (c5474o = (C5474o) c5978b.m25968b(C5474o.class)) == null || (c4750dM26559c = c5474o.m26559c()) == null) {
            return;
        }
        c4750dM26559c.observe(lifecycleOwner, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.h
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6092b.m29700a(this.f28562a, (C5474o.b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29700a(C6092b c6092b, C5474o.b bVar) {
        c6092b.getClass();
        c6092b.m29706b(bVar.m26572c());
        c6092b.m29745n();
    }

    /* JADX INFO: renamed from: a */
    public final void m29730a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectVM", "closeBtnCollect: " + z10);
        }
        m25964a(this.f28533i, new C20232n(Boolean.FALSE, Boolean.valueOf(z10)));
    }

    /* JADX INFO: renamed from: a */
    public final void m29724a(int i10, String str, int i11) {
        str.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectVM", "updateUgcReportBtnState: " + i10 + ", " + str + ',' + i11);
        }
        C6076j c6076j = (C6076j) m29695a(C11791bd.f66937j, C6076j.class);
        if (c6076j != null) {
            C6083a c6083aM29532a = c6076j.m29532a();
            if (c6083aM29532a != null) {
                c6083aM29532a.m29597c(str);
            }
            if (i10 == 0) {
                C6083a c6083aM29532a2 = c6076j.m29532a();
                if (c6083aM29532a2 != null) {
                    c6083aM29532a2.m29592b(C4662R.drawable.bnav_ic_ugc_report_new);
                }
            } else {
                C6083a c6083aM29532a3 = c6076j.m29532a();
                if (c6083aM29532a3 != null) {
                    c6083aM29532a3.m29592b(i11);
                }
            }
            c6076j.m29562a(i10);
            m29711c(c6076j.m29534b());
        }
    }

    /* JADX INFO: renamed from: a */
    private final C6083a m29696a(EnumC5850a enumC5850a) {
        Object next;
        String string = enumC5850a.toString();
        Iterator<T> it = this.f28539o.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C15526s.m79938b(((C6083a) next).m29605i(), string));
        C6083a c6083a = (C6083a) next;
        if (c6083a != null) {
            return c6083a;
        }
        C6083a c6083a2 = this.f28539o.get(0);
        c6083a2.getClass();
        return c6083a2;
    }

    /* JADX INFO: renamed from: a */
    public final void m29728a(String str, View view) {
        Object obj;
        Object next;
        boolean zM29561a;
        view.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnCollectVM", "onClickBottomFixedItem: " + str + ", " + this.f28531g);
        }
        if (str == null || str.length() == 0) {
            return;
        }
        Iterator<T> it = this.f28531g.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C15526s.m79938b(((C6083a) next).m29605i(), str));
        C6083a c6083a = (C6083a) next;
        if (!C15526s.m79938b(str, c6083a != null ? c6083a.m29605i() : null) || m25963a() == null) {
            return;
        }
        for (Object obj2 : this.f28526b) {
            if (C15526s.m79938b(((AbstractC6065a) obj2).m29534b(), str)) {
                obj = obj2;
                break;
            }
        }
        AbstractC6065a abstractC6065a = (AbstractC6065a) obj;
        boolean z10 = false;
        if (abstractC6065a != null) {
            C5978b c5978bM25963a = m25963a();
            c5978bM25963a.getClass();
            zM29561a = InterfaceC6074a.a.m29561a(abstractC6065a, c5978bM25963a, view, null, 4, null);
        } else {
            zM29561a = false;
        }
        if (zM29561a) {
            m29699a(abstractC6065a, false);
            if (abstractC6065a != null && abstractC6065a.mo29537d()) {
                m29745n();
                return;
            }
            if (abstractC6065a != null && abstractC6065a.mo29538e()) {
                z10 = true;
            }
            if (z10) {
                abstractC6065a.mo29539f();
                m25964a(this.f28532h, this.f28531g);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final int m29694a(C6083a c6083a) {
        int size = this.f28528d.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (C15526s.m79938b(this.f28528d.get(i10).m29605i(), c6083a != null ? c6083a.m29605i() : null)) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m29701a(C6092b c6092b, AbstractC6065a abstractC6065a, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        c6092b.m29699a(abstractC6065a, z10);
    }

    /* JADX INFO: renamed from: a */
    private final void m29699a(AbstractC6065a abstractC6065a, boolean z10) {
        if (abstractC6065a != null && abstractC6065a.mo29536c()) {
            m29730a(true);
        } else if (z10) {
            m29698a(10000L);
        }
    }

    /* JADX INFO: renamed from: a */
    private final <T extends AbstractC6065a> T m29695a(String str, Class<T> cls) {
        Object next;
        Iterator<T> it = this.f28526b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C15526s.m79938b(((AbstractC6065a) next).m29534b(), str));
        AbstractC6065a abstractC6065a = (AbstractC6065a) next;
        if (cls.isInstance(abstractC6065a)) {
            return cls.cast(abstractC6065a);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m29704a(String str) {
        Iterator<C6083a> it = this.f28531g.iterator();
        while (it.hasNext()) {
            if (C15526s.m79938b(it.next().m29605i(), str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private final void m29698a(long j10) {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f28541q, false);
        C7418c.m39119a().mo39124a(this.f28541q, new C7420e(2, 0), j10);
    }

    /* JADX INFO: renamed from: a */
    public final void m29727a(String str, int i10, int i11) {
        Object obj;
        C6083a c6083aM29532a;
        str.getClass();
        Iterator<T> it = this.f28526b.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C6083a c6083aM29532a2 = ((AbstractC6065a) next).m29532a();
            if (C15526s.m79938b(c6083aM29532a2 != null ? c6083aM29532a2.m29605i() : null, str)) {
                obj = next;
                break;
            }
        }
        AbstractC6065a abstractC6065a = (AbstractC6065a) obj;
        if (abstractC6065a == null || (c6083aM29532a = abstractC6065a.m29532a()) == null) {
            return;
        }
        if (i10 != 0) {
            c6083aM29532a.m29601e(i10);
        }
        if (i11 != 0) {
            c6083aM29532a.m29592b(i11);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29723a(int i10, int i11, int i12) {
        Integer value;
        Object next;
        C6083a c6083aM29532a;
        C5484y c5484y;
        C4750d<Integer> c4750dM26681c;
        for (C6083a c6083a : this.f28538n) {
            int i13 = Integer.parseInt(c6083a.m29605i());
            if (i13 == 0 || i13 == 1) {
                if (i10 != 0) {
                    c6083a.m29601e(i10);
                }
                if (i11 != 0) {
                    c6083a.m29592b(i11);
                }
            } else if (i13 == 3) {
                if (i10 != 0) {
                    c6083a.m29601e(i10);
                }
                if (i12 != 0) {
                    c6083a.m29592b(i12);
                }
            }
        }
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c5484y = (C5484y) c5978bM25963a.m25968b(C5484y.class)) == null || (c4750dM26681c = c5484y.m26681c()) == null || (value = c4750dM26681c.getValue()) == null) {
            value = 0;
        }
        int iIntValue = value.intValue();
        Iterator<T> it = this.f28526b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C15526s.m79938b(((AbstractC6065a) next).m29534b(), "naviPlay"));
        AbstractC6065a abstractC6065a = (AbstractC6065a) next;
        if (abstractC6065a == null || (c6083aM29532a = abstractC6065a.m29532a()) == null) {
            return;
        }
        C6083a c6083aM29709c = m29709c(iIntValue);
        c6083aM29532a.m29597c(c6083aM29709c.m29606j());
        c6083aM29532a.m29592b(c6083aM29709c.m29600e());
        c6083aM29532a.m29601e(c6083aM29709c.m29607k());
    }

    /* JADX INFO: renamed from: a */
    public final void m29722a(int i10, int i11) {
        Object obj;
        C6083a c6083aM29532a;
        Iterator<T> it = this.f28526b.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C6083a c6083aM29532a2 = ((AbstractC6065a) next).m29532a();
            if (C15526s.m79938b(c6083aM29532a2 != null ? c6083aM29532a2.m29605i() : null, C11791bd.f66937j)) {
                obj = next;
                break;
            }
        }
        AbstractC6065a abstractC6065a = (AbstractC6065a) obj;
        if (abstractC6065a == null || (c6083aM29532a = abstractC6065a.m29532a()) == null) {
            return;
        }
        if (i10 != 0) {
            c6083aM29532a.m29601e(i10);
        }
        c6083aM29532a.m29596c(i11);
    }

    /* JADX INFO: renamed from: a */
    public final void m29726a(BNExpandConstraintLayout.State state) {
        state.getClass();
        BNExpandConstraintLayout.State value = m29736e().getValue();
        if (value == null) {
            value = BNExpandConstraintLayout.State.CLOSE;
        }
        value.getClass();
        if (value != state) {
            m29736e().setValue(state);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29721a(int i10) {
        Integer value = this.f28536l.getValue();
        if (value != null && value.intValue() == i10) {
            return;
        }
        this.f28536l.setValue(Integer.valueOf(i10));
    }
}
