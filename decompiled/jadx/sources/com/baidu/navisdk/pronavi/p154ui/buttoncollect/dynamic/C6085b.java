package com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic;

import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.park.C5203a;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5460c;
import com.baidu.navisdk.pronavi.data.model.C5484y;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6070f;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6072h;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6073i;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6076j;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6077k;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6078l;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.mab.C6079a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.mab.C6081c;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.mab.C6082d;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.umeng.analytics.pro.C11791bd;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.dynamic.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6085b extends C5429d {

    /* JADX INFO: renamed from: b */
    private final ArrayList<AbstractC6065a> f28507b = new ArrayList<>(5);

    /* JADX INFO: renamed from: c */
    private final ArrayList<C6083a> f28508c = new ArrayList<>(4);

    /* JADX INFO: renamed from: d */
    private final ArrayList<C6083a> f28509d = new ArrayList<>(2);

    /* JADX INFO: renamed from: e */
    private final C4749c<ArrayList<C6083a>> f28510e = new C4749c<>();

    /* JADX INFO: renamed from: f */
    private final C1014a0<Integer> f28511f = new C1014a0<>();

    /* JADX INFO: renamed from: g */
    private boolean f28512g;

    /* JADX INFO: renamed from: h */
    private boolean f28513h;

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: c */
    private final void m29627c(String str) {
        Object next;
        Iterator<T> it = this.f28509d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C15526s.m79938b(((C6083a) next).m29605i(), str));
        C6083a c6083a = (C6083a) next;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectVM", "updateDynamicItem: " + c6083a);
        }
        if (c6083a != null) {
            m25964a(this.f28510e, this.f28509d);
        } else {
            m29659k();
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m29630e(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectVM", "updateMABType: " + i10);
        }
        C6079a c6079a = (C6079a) m29635a("bridgeOnUnder", C6079a.class);
        if (c6079a != null) {
            c6079a.m29581d(i10);
        }
        C6081c c6081c = (C6081c) m29635a("mainAuxiliaryRoad", C6081c.class);
        if (c6081c != null) {
            c6081c.m29581d(i10);
        }
        m29651d(true);
    }

    /* JADX INFO: renamed from: n */
    private final void m29634n() {
        int i10 = (this.f28512g || this.f28509d.isEmpty() || this.f28513h) ? 8 : 0;
        Integer value = this.f28511f.getValue();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectVM", "updateDynamicBtnVisible " + value + " -> " + i10 + ' ');
        }
        if (value != null && i10 == value.intValue()) {
            return;
        }
        m25964a(this.f28511f, Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: a */
    public final void m29642a(String str, View view) {
        C5978b c5978bM25963a;
        view.getClass();
        AbstractC6065a abstractC6065aM29621a = m29621a(str);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectVM", "onClickDynamicItem: " + str + (char) 65307 + abstractC6065aM29621a);
        }
        if (abstractC6065aM29621a == null || (c5978bM25963a = m25963a()) == null) {
            return;
        }
        boolean zMo27487a = abstractC6065aM29621a.mo27487a(c5978bM25963a, view, null);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectVM", "handleClickItem:" + zMo27487a + ", " + str + ", " + abstractC6065aM29621a);
        }
        if (zMo27487a) {
            if (abstractC6065aM29621a.mo29537d()) {
                m29659k();
            } else if (abstractC6065aM29621a.mo29538e()) {
                abstractC6065aM29621a.mo29539f();
                m29627c(str);
            }
        }
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        C5484y c5484y;
        C4750d<Integer> c4750dM26681c;
        C5460c c5460c;
        C4750d<Boolean> c4750dM26411i;
        C5460c c5460c2;
        mo27493h();
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null && (c5460c2 = (C5460c) c5978bM25963a.m25968b(C5460c.class)) != null) {
            this.f28510e.addSource(c5460c2.m26406d(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.dynamic.d
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C6085b.m29624a(this.f28519a, (Integer) obj);
                }
            });
        }
        C5978b c5978bM25963a2 = m25963a();
        if (c5978bM25963a2 != null && c5978bM25963a2.m29092N() != null && (c5460c = (C5460c) c5978bM25963a2.m25968b(C5460c.class)) != null && (c4750dM26411i = c5460c.m26411i()) != null) {
            LifecycleOwner lifecycleOwnerM29092N = c5978bM25963a2.m29092N();
            lifecycleOwnerM29092N.getClass();
            c4750dM26411i.observe(lifecycleOwnerM29092N, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.dynamic.e
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C6085b.m29623a(this.f28520a, (Boolean) obj);
                }
            });
        }
        C5978b c5978bM25963a3 = m25963a();
        if (c5978bM25963a3 == null || c5978bM25963a3.m29092N() == null || (c5484y = (C5484y) c5978bM25963a3.m25968b(C5484y.class)) == null || (c4750dM26681c = c5484y.m26681c()) == null) {
            return;
        }
        LifecycleOwner lifecycleOwnerM29092N2 = c5978bM25963a3.m29092N();
        lifecycleOwnerM29092N2.getClass();
        c4750dM26681c.observe(lifecycleOwnerM29092N2, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.dynamic.f
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6085b.m29625b(this.f28521a, (Integer) obj);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final void m29651d(boolean z10) {
        this.f28508c.clear();
        int size = this.f28507b.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC6065a abstractC6065a = this.f28507b.get(i10);
            abstractC6065a.getClass();
            AbstractC6065a abstractC6065a2 = abstractC6065a;
            if (abstractC6065a2.mo27486a(m25963a())) {
                abstractC6065a2.mo29539f();
                ArrayList<C6083a> arrayList = this.f28508c;
                C6083a c6083aM29532a = abstractC6065a2.m29532a();
                c6083aM29532a.getClass();
                arrayList.add(0, c6083aM29532a);
                if (this.f28508c.size() >= mo27492g()) {
                    break;
                }
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectVM", "updateAllData: " + this.f28508c);
        }
        if (z10 || this.f28509d.size() != this.f28508c.size()) {
            z11 = true;
            break;
        }
        int size2 = this.f28509d.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (!C15526s.m79938b(this.f28509d.get(i11), this.f28508c.get(i11))) {
                z11 = true;
                break;
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGDynamicBtnCollectVM", "updateAllData: isNeedUpdateList-" + z11);
        }
        if (z11) {
            this.f28509d.clear();
            this.f28509d.addAll(this.f28508c);
            m25964a(this.f28510e, this.f28509d);
        }
        this.f28508c.clear();
        m29634n();
    }

    /* JADX INFO: renamed from: f */
    public final void m29655f(boolean z10) {
        C6078l c6078l = (C6078l) m29635a("weatherBtn", C6078l.class);
        if (c6078l == null || !c6078l.m29573a(z10)) {
            return;
        }
        m29626b("weatherBtn");
    }

    /* JADX INFO: renamed from: g */
    public final void m29656g(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectVM", "updateParkBtnState: isEnable = " + z10);
        }
        C6070f c6070f = (C6070f) m29635a("parkBtn", C6070f.class);
        if (c6070f != null) {
            c6070f.m29558a(z10);
        }
        m29626b("parkBtn");
    }

    /* JADX INFO: renamed from: h */
    public void mo27493h() {
        C6083a c6083a = new C6083a("tripShare");
        if (C15526s.m79938b(C5044f.m23195c().f24142n0.f24246a, "share")) {
            c6083a.m29594b(true);
        }
        String str = C5044f.m23195c().f24142n0.f24248c;
        String str2 = C5044f.m23195c().f24142n0.f24247b;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            c6083a.m29597c("行程分享");
            c6083a.m29592b(C4662R.drawable.nsdk_drawable_dynamic_trip_share);
        } else {
            str.getClass();
            c6083a.m29597c(str);
            str2.getClass();
            c6083a.m29588a(str2);
            c6083a.m29587a(C4662R.drawable.nsdk_drawable_dynamic_trip_share);
        }
        C6082d c6082d = new C6082d();
        c6082d.m29533a(c6083a);
        if (c6083a.m29599d()) {
            c6083a.m29598d(0);
            this.f28507b.add(c6082d);
        }
        C6083a c6083a2 = new C6083a("voiceQuite");
        c6083a2.m29597c("静音");
        c6083a2.m29592b(C4662R.drawable.nsdk_drawable_rg_cp_voice_quiet_red);
        c6083a2.m29598d(0);
        C6077k c6077k = new C6077k(m25963a());
        c6077k.m29533a(c6083a2);
        this.f28507b.add(c6077k);
        C6083a c6083a3 = new C6083a("parkBtn");
        c6083a3.m29597c(IBNRouteResultManager.NearbySearchKeyword.Park);
        c6083a3.m29592b(C4662R.drawable.nsdk_drawable_common_ic_park);
        c6083a3.m29598d(1);
        C6070f c6070f = new C6070f();
        c6070f.m29533a(c6083a3);
        this.f28507b.add(c6070f);
        C6083a c6083a4 = new C6083a("saveParkBtn");
        c6083a4.m29597c("记录车位");
        c6083a4.m29592b(C4662R.drawable.nsdk_drawable_common_ic_save_park);
        c6083a4.m29598d(2);
        C6072h c6072h = new C6072h();
        c6072h.m29533a(c6083a4);
        this.f28507b.add(c6072h);
        C6083a c6083a5 = new C6083a("bridgeOnUnder");
        String string = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_on_bridge);
        string.getClass();
        c6083a5.m29597c(string);
        c6083a5.m29592b(C4662R.drawable.nsdk_drawable_switch_on_bridge);
        c6083a5.m29598d(3);
        C6079a c6079a = new C6079a();
        c6079a.m29533a(c6083a5);
        this.f28507b.add(c6079a);
        C6083a c6083a6 = new C6083a("mainAuxiliaryRoad");
        String string2 = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_in_main_road);
        string2.getClass();
        c6083a6.m29597c(string2);
        c6083a6.m29592b(C4662R.drawable.nsdk_drawable_switch_main_road);
        c6083a6.m29598d(4);
        C6081c c6081c = new C6081c();
        c6081c.m29533a(c6083a6);
        this.f28507b.add(c6081c);
        if (!c6083a.m29599d()) {
            c6083a.m29598d(5);
            this.f28507b.add(c6082d);
        }
        C6083a c6083a7 = new C6083a(C11791bd.f66937j);
        c6083a7.m29597c("上报");
        c6083a7.m29592b(C4662R.drawable.bnav_ic_ugc_report_new);
        c6083a7.m29596c(C4662R.color.bnav_ugc_report_panel_color);
        c6083a7.m29598d(6);
        C6076j c6076j = new C6076j(false);
        c6076j.m29533a(c6083a7);
        this.f28507b.add(c6076j);
        C6083a c6083a8 = new C6083a("weatherBtn");
        c6083a8.m29597c("天气");
        c6083a8.m29592b(C4662R.drawable.nsdk_drawable_common_ic_weather);
        c6083a8.m29598d(7);
        C6078l c6078l = new C6078l();
        c6078l.m29533a(c6083a8);
        this.f28507b.add(c6078l);
        C6083a c6083a9 = new C6083a("scenicBroadcast");
        c6083a9.m29597c("景区介绍");
        c6083a9.m29592b(C4662R.drawable.nsdk_drawable_audio_play);
        c6083a9.m29598d(8);
        C6073i c6073i = new C6073i();
        c6073i.m29533a(c6083a9);
        this.f28507b.add(c6073i);
        m29659k();
    }

    /* JADX INFO: renamed from: i */
    public final void m29657i() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectVM", "refreshBroadcastVisible: ");
        }
        m29626b("scenicBroadcast");
    }

    /* JADX INFO: renamed from: j */
    public final void m29658j() {
        C6079a c6079a = (C6079a) m29635a("bridgeOnUnder", C6079a.class);
        if (c6079a != null) {
            c6079a.m29575a(C4662R.drawable.nsdk_drawable_switch_on_bridge, C4662R.drawable.nsdk_drawable_switch_under_bridge);
            C6083a c6083aM29532a = c6079a.m29532a();
            if (c6083aM29532a != null) {
                c6083aM29532a.m29601e(C4662R.color.nsdk_cl_text_h);
            }
        }
        C6081c c6081c = (C6081c) m29635a("mainAuxiliaryRoad", C6081c.class);
        if (c6081c != null) {
            c6081c.m29584a(C4662R.drawable.nsdk_drawable_switch_main_road, C4662R.drawable.nsdk_drawable_switch_auxiliary_road);
            C6083a c6083aM29532a2 = c6081c.m29532a();
            if (c6083aM29532a2 != null) {
                c6083aM29532a2.m29601e(C4662R.color.nsdk_cl_text_h);
            }
        }
        m29637a(C4662R.color.nsdk_cl_text_h, C4662R.color.bnav_ugc_report_panel_color);
        m29641a("parkBtn", C4662R.color.nsdk_cl_text_h, C4662R.drawable.nsdk_drawable_common_ic_park);
        m29641a("saveParkBtn", C4662R.color.nsdk_cl_text_h, C4662R.drawable.nsdk_drawable_common_ic_save_park);
        m29641a("mapSwitch", C4662R.color.bnav_switch_btn_selected_color, 0);
        m29660l();
    }

    /* JADX INFO: renamed from: k */
    public final void m29659k() {
        m29651d(false);
    }

    /* JADX INFO: renamed from: l */
    public final void m29660l() {
        m25964a(this.f28510e, this.f28509d);
    }

    /* JADX INFO: renamed from: m */
    public final void m29661m() {
        C6078l c6078l = (C6078l) m29635a("weatherBtn", C6078l.class);
        if (c6078l != null) {
            c6078l.mo29539f();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.dynamic.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList<AbstractC6065a> m29654f() {
        return this.f28507b;
    }

    /* JADX INFO: renamed from: g */
    public int mo27492g() {
        return 2;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC1063x<Integer> m29652e() {
        return this.f28511f;
    }

    /* JADX INFO: renamed from: e */
    public final void m29653e(boolean z10) {
        this.f28512g = z10;
        m29634n();
    }

    /* JADX INFO: renamed from: c */
    public final void m29647c(int i10) {
        C6079a c6079a = (C6079a) m29635a("bridgeOnUnder", C6079a.class);
        if (c6079a != null) {
            c6079a.m29581d(i10);
        }
        m29626b("bridgeOnUnder");
    }

    /* JADX INFO: renamed from: c */
    public final void m29648c(boolean z10) {
        C6077k c6077k = (C6077k) m29635a("voiceQuite", C6077k.class);
        if (c6077k != null) {
            c6077k.m29571a(z10);
        }
        m29622a(c6077k);
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: c */
    public void mo25967c() {
        super.mo25967c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29623a(C6085b c6085b, Boolean bool) {
        c6085b.getClass();
        bool.getClass();
        c6085b.m29633h(bool.booleanValue());
    }

    /* JADX INFO: renamed from: a */
    public final void m29644a(boolean z10, int i10) {
        this.f28513h = z10 && i10 == 2;
        m29634n();
    }

    /* JADX INFO: renamed from: a */
    public final void m29640a(C5203a c5203a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectVM", "updateSaveParkData: saveParkData = " + c5203a);
        }
        C6072h c6072h = (C6072h) m29635a("saveParkBtn", C6072h.class);
        if (c6072h != null) {
            c6072h.m29560a(c5203a);
        }
        m29626b("saveParkBtn");
    }

    /* JADX INFO: renamed from: b */
    public void mo27491b(int i10) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m29625b(C6085b c6085b, Integer num) {
        c6085b.getClass();
        num.getClass();
        c6085b.m29636a(num.intValue());
    }

    /* JADX INFO: renamed from: b */
    private final void m29626b(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectVM", "refreshItemVisible: " + str);
        }
        m29622a(m29621a(str));
    }

    /* JADX INFO: renamed from: a */
    public final void m29639a(int i10, String str, int i11) {
        str.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectVM", "updateUgcReportBtnState: " + i10 + ", " + str + ',' + i11);
        }
        C6076j c6076j = (C6076j) m29635a(C11791bd.f66937j, C6076j.class);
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
            m29629d(C11791bd.f66937j);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29645b(int i10, int i11, int i12) {
        C6081c c6081c = (C6081c) m29635a("mainAuxiliaryRoad", C6081c.class);
        if (c6081c != null) {
            c6081c.m29584a(i11, i12);
            C6083a c6083aM29532a = c6081c.m29532a();
            if (c6083aM29532a == null) {
                return;
            }
            c6083aM29532a.m29601e(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29646b(boolean z10) {
        C6076j c6076j = (C6076j) m29635a(C11791bd.f66937j, C6076j.class);
        if (c6076j == null || !c6076j.m29564b(z10)) {
            return;
        }
        m29622a(c6076j);
    }

    /* JADX INFO: renamed from: a */
    public final void m29643a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectVM", "setAllowShowingUgcBtn: " + z10);
        }
        C6076j c6076j = (C6076j) m29635a(C11791bd.f66937j, C6076j.class);
        if (c6076j == null || !c6076j.m29563a(z10)) {
            return;
        }
        m29626b(C11791bd.f66937j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29624a(C6085b c6085b, Integer num) {
        c6085b.getClass();
        num.getClass();
        c6085b.m29630e(num.intValue());
    }

    /* JADX INFO: renamed from: a */
    private final AbstractC6065a m29621a(String str) {
        Object next;
        Iterator<T> it = this.f28507b.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (C15526s.m79938b(((AbstractC6065a) next).m29534b(), str)) {
                return (AbstractC6065a) next;
            }
        }
        next = null;
        return (AbstractC6065a) next;
    }

    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC6065a> T m29635a(String str, Class<T> cls) {
        Object next;
        str.getClass();
        cls.getClass();
        Iterator<T> it = this.f28507b.iterator();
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
    private final void m29622a(AbstractC6065a abstractC6065a) {
        C6083a c6083aM29532a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        Object obj = null;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("refreshItemVisible:");
            sb2.append(abstractC6065a != null ? abstractC6065a.m29532a() : null);
            enumC7268i.m38122e("RGDynamicBtnCollectVM", sb2.toString());
        }
        int iM29604h = (abstractC6065a == null || (c6083aM29532a = abstractC6065a.m29532a()) == null) ? Integer.MAX_VALUE : c6083aM29532a.m29604h();
        for (Object obj2 : this.f28509d) {
            if (((C6083a) obj2).m29604h() >= iM29604h) {
                obj = obj2;
                break;
            }
        }
        if (((C6083a) obj) != null || this.f28509d.size() < mo27492g()) {
            m29659k();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29638a(int i10, int i11, int i12) {
        C6079a c6079a = (C6079a) m29635a("bridgeOnUnder", C6079a.class);
        if (c6079a != null) {
            c6079a.m29575a(i11, i12);
            C6083a c6083aM29532a = c6079a.m29532a();
            if (c6083aM29532a == null) {
                return;
            }
            c6083aM29532a.m29601e(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29637a(int i10, int i11) {
        Object obj;
        C6083a c6083aM29532a;
        Iterator<T> it = this.f28507b.iterator();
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
    public final void m29641a(String str, int i10, int i11) {
        Object obj;
        C6083a c6083aM29532a;
        str.getClass();
        Iterator<T> it = this.f28507b.iterator();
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
    public final void m29636a(int i10) {
        C6077k c6077k = (C6077k) m29635a("voiceQuite", C6077k.class);
        if (c6077k != null) {
            c6077k.m29569a(i10);
        }
        m29629d("voiceQuite");
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1063x<ArrayList<C6083a>> m29649d() {
        return this.f28510e;
    }

    /* JADX INFO: renamed from: d */
    public final void m29650d(int i10) {
        C6081c c6081c = (C6081c) m29635a("mainAuxiliaryRoad", C6081c.class);
        if (c6081c != null) {
            c6081c.m29581d(i10);
        }
        m29626b("mainAuxiliaryRoad");
    }

    /* JADX INFO: renamed from: d */
    private final void m29629d(String str) {
        Object next;
        Iterator<T> it = this.f28509d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C15526s.m79938b(((C6083a) next).m29605i(), str));
        C6083a c6083a = (C6083a) next;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectVM", "updateShowedItem: " + c6083a);
        }
        if (c6083a != null) {
            m25964a(this.f28510e, this.f28509d);
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m29633h(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnCollectVM", "refreshShareBtnVisible: ");
        }
        C6082d c6082d = (C6082d) m29635a("tripShare", C6082d.class);
        if (c6082d != null) {
            c6082d.m29585a(z10);
        }
        m29626b("tripShare");
    }
}
