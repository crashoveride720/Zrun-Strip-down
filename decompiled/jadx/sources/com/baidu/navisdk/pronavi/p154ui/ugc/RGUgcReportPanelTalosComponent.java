package com.baidu.navisdk.pronavi.p154ui.ugc;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.baidu.mapframework.talos.utils.TalosEventUtil;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6861d0;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.talos.C5959d;
import com.baidu.navisdk.pronavi.talos.InterfaceC5957b;
import com.baidu.navisdk.ugc.https.C6516d;
import com.baidu.navisdk.ugc.https.C6520e;
import com.baidu.navisdk.ugc.replenishdetails.C6549b;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.talos.report.C6608a;
import com.baidu.navisdk.ugc.utils.C6615f;
import com.baidu.navisdk.ugc.utils.C6620k;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7287r0;
import com.baidu.navisdk.util.common.C7289s0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.talos.TalosManager;
import com.baidu.talos.core.data.ParamMap;
import com.baidu.talos.playground.container.BMTalosRootContainer;
import com.baidu.talos.view.Container;
import com.baidu.talos.view.TalosContainerViewInitParams;
import com.baidu.tts.client.SpeechSynthesizer;
import com.hjq.permissions.Permission;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGUgcReportPanelTalosComponent extends RGUiComponent<C5978b> implements InterfaceC5957b {

    /* JADX INFO: renamed from: A */
    private final InterfaceC20227i f29417A;

    /* JADX INFO: renamed from: s */
    private BMTalosRootContainer f29418s;

    /* JADX INFO: renamed from: t */
    private boolean f29419t;

    /* JADX INFO: renamed from: u */
    private int f29420u;

    /* JADX INFO: renamed from: v */
    private int f29421v;

    /* JADX INFO: renamed from: w */
    private String f29422w;

    /* JADX INFO: renamed from: x */
    private C6549b f29423x;

    /* JADX INFO: renamed from: y */
    private boolean f29424y;

    /* JADX INFO: renamed from: z */
    private final InterfaceC20227i f29425z;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.ugc.RGUgcReportPanelTalosComponent$a */
    public static final class C6369a implements Container.StateListener {
        public C6369a(RGUgcReportPanelTalosComponent rGUgcReportPanelTalosComponent) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.ugc.RGUgcReportPanelTalosComponent$b */
    public static final class C6370b extends AbstractC15528u implements InterfaceC16556a<C6608a> {

        /* JADX INFO: renamed from: a */
        public static final C6370b f29426a = new C6370b();

        public C6370b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C6608a invoke() {
            return new C6608a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.ugc.RGUgcReportPanelTalosComponent$c */
    public static final class C6371c extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.ugc.RGUgcReportPanelTalosComponent$c$a */
        public static final class a implements C6608a.a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RGUgcReportPanelTalosComponent f29428a;

            public a(RGUgcReportPanelTalosComponent rGUgcReportPanelTalosComponent) {
                this.f29428a = rGUgcReportPanelTalosComponent;
            }

            @Override // com.baidu.navisdk.ugc.talos.report.C6608a.a
            /* JADX INFO: renamed from: a */
            public void mo31073a(String str) {
                str.getClass();
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(((Func) this.f29428a).f22318g, "onGeoAddressSuccess: " + str);
                }
                this.f29428a.m31068d(str);
            }
        }

        public C6371c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(RGUgcReportPanelTalosComponent.this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGUgcReportPanelTalosComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f29419t = true;
        this.f29422w = "report";
        this.f29425z = C20228j.m95603a(C6370b.f29426a);
        this.f29417A = C20228j.m95603a(new C6371c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    private final BMTalosRootContainer m31042K() {
        TalosContainerViewInitParams talosContainerViewInitParamsBuild = new TalosContainerViewInitParams.Builder().packageName("bdmap.navi.mainPage").moudleName("BNNaviTalosEventReport").keepLoading(false).stateListener(new C6369a(this)).build();
        Bundle bundleM31049O = m31049O();
        EnumC7268i enumC7268i = EnumC7268i.TALOS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "createTalosView: bundle = " + bundleM31049O);
        }
        BMTalosRootContainer bMTalosRootContainerCreateTalosContainer = TalosManager.getTalosContainerViewManager().createTalosContainer(((C5978b) m21129l()).mo20781e(), talosContainerViewInitParamsBuild, bundleM31049O);
        C5959d.a aVarM29036a = new C5959d.a().m29036a(C11791bd.f66937j);
        C cM21129l = m21129l();
        cM21129l.getClass();
        C5959d c5959dM29037a = aVarM29036a.m29035a((C5978b) cM21129l).m29034a(this).m29037a();
        if (bMTalosRootContainerCreateTalosContainer == null) {
            return bMTalosRootContainerCreateTalosContainer;
        }
        bMTalosRootContainerCreateTalosContainer.setEventListener(c5959dM29037a);
        return bMTalosRootContainerCreateTalosContainer;
    }

    /* JADX INFO: renamed from: L */
    private final void m31044L() {
        C4338e c4338eM19198E;
        if (C6741d.m33915k().m33930f() && C6741d.m33915k().m33925b() && (c4338eM19198E = C4338e.m19198E()) != null) {
            c4338eM19198E.m19241d();
        }
        if (C6938i.m36542u().m36568l()) {
            C6828x.m34987a().m35305j();
        }
    }

    /* JADX INFO: renamed from: M */
    private final C6608a m31045M() {
        return (C6608a) this.f29425z.getValue();
    }

    /* JADX INFO: renamed from: N */
    private final C6371c.a m31047N() {
        return (C6371c.a) this.f29417A.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    private final Bundle m31049O() {
        Bundle bundle = new Bundle();
        this.f29419t = C7080b.m37800b();
        bundle.putString("panel_type", this.f29422w);
        bundle.putString("dayNightStyle", String.valueOf(this.f29419t ? 1 : 0));
        bundle.putBoolean("is_intelligent_car", ((C5978b) m21129l()).m26182G());
        bundle.putBoolean("show_voice_btn", m31051Q());
        if (TextUtils.equals(this.f29422w, "report")) {
            m31067d(bundle);
            return bundle;
        }
        if (TextUtils.equals(this.f29422w, "supply_detail")) {
            m31065c(bundle);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: P */
    private final boolean m31050P() {
        ViewGroup viewGroup = this.f34645j;
        return viewGroup != null && viewGroup.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: Q */
    private final boolean m31051Q() {
        return !C6813d.m34556K().m34633l();
    }

    /* JADX INFO: renamed from: R */
    private final void m31052R() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "queryReportedCount: ");
        }
        C6520e.m32394a(new C6520e.m() { // from class: com.baidu.navisdk.pronavi.ui.ugc.d
            @Override // com.baidu.navisdk.ugc.https.C6520e.m
            /* JADX INFO: renamed from: a */
            public final void mo31074a(int i10) {
                RGUgcReportPanelTalosComponent.m31059a(this.f29430a, i10);
            }
        });
    }

    /* JADX INFO: renamed from: S */
    private final void m31053S() {
        Bundle bundleM32361d = C6516d.m32361d();
        this.f29420u = bundleM32361d.getInt("MCx");
        this.f29421v = bundleM32361d.getInt("MCy");
    }

    /* JADX INFO: renamed from: T */
    private final void m31054T() {
        String strM19339a;
        if (C4338e.m19198E().m19251l() != null) {
            C4354a c4354aMo19328a = C4338e.m19198E().m19251l().mo19328a("report_from_button");
            c4354aMo19328a.m19336a("您要上报什么");
            strM19339a = c4354aMo19328a.m19339a();
        } else {
            strM19339a = null;
        }
        C4338e.m19198E().m19236b(new C4675a.a().m21143c(true).m21145e(true).m21140b("您要上报什么").m21142c(strM19339a).m21139a());
    }

    /* JADX INFO: renamed from: U */
    private final void m31055U() {
        C7411b.m39083r().m39087a("8.8.8.2", C6615f.f31298a.m33266a(), SpeechSynthesizer.REQUEST_HTTP_DNS_ON, C7287r0.m38267a(C4665a.m20958c().m20959a(), Permission.RECORD_AUDIO) ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        if (C7287r0.m38267a(C4665a.m20958c().m20959a(), Permission.RECORD_AUDIO)) {
            m31054T();
        } else {
            C7289s0.m38274b().m38276a(2, new C7289s0.b() { // from class: com.baidu.navisdk.pronavi.ui.ugc.a
                @Override // com.baidu.navisdk.util.common.C7289s0.b
                /* JADX INFO: renamed from: a */
                public final void mo30773a(int i10, boolean z10, ArrayList arrayList) {
                    RGUgcReportPanelTalosComponent.m31058a(i10, z10, arrayList);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    private final void m31067d(Bundle bundle) {
        C6569a c6569a = new C6569a();
        C6516d.m32358a(c6569a);
        bundle.putString("session_id", c6569a.f30957t);
        bundle.putString("mrsl", c6569a.f30958u);
        bundle.putString("guid", c6569a.f30944g);
        bundle.putString("linkidx", c6569a.f30925Q);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f29420u);
        sb2.append(',');
        sb2.append(this.f29421v);
        bundle.putString("point", sb2.toString());
        bundle.putString("user_point", m31045M().m33227a(true, (C6608a.a) m31047N()));
        bundle.putString("from_point", c6569a.f30960w);
        bundle.putString("from_name", c6569a.f30959v);
        bundle.putString("from_uid", c6569a.f30962y);
        bundle.putString("to_point", c6569a.f30961x);
        bundle.putString("to_name", c6569a.f30911C);
        bundle.putString("to_uid", c6569a.f30910B);
        bundle.putInt("car_type", ((C5978b) m21129l()).m26178C());
        C6620k c6620k = C6620k.f31313a;
        bundle.putInt("cityid", c6620k.m33290a());
        bundle.putString("city_name", c6620k.m33291b());
        bundle.putString(C11807bt.f67107o, C7261e0.m38058g());
        bundle.putInt("have_reported_count", BNSettingManager.getUgcReportedCount());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    private final ViewGroup.MarginLayoutParams m31069f(int i10) {
        int iM37599g = i10 == 2 ? C7050b.m37599g() : -1;
        int iM35416a = i10 == 2 ? C6854a.m35415c().m35416a() + C7050b.m37578a(false, ((C5978b) m21129l()).m26182G()) : 0;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(iM37599g, -1);
        marginLayoutParams.leftMargin = iM35416a;
        return marginLayoutParams;
    }

    /* JADX INFO: renamed from: g */
    private final void m31070g(int i10) {
        BMTalosRootContainer.OnEventListener eventListener;
        ViewParent parent;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showPanel: " + i10);
        }
        if (this.f29418s == null) {
            BMTalosRootContainer bMTalosRootContainerM31042K = m31042K();
            this.f29418s = bMTalosRootContainerM31042K;
            if (bMTalosRootContainerM31042K != null) {
                bMTalosRootContainerM31042K.setOnTouchListener(new View.OnTouchListener() { // from class: com.baidu.navisdk.pronavi.ui.ugc.b
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return RGUgcReportPanelTalosComponent.m31064a(view, motionEvent);
                    }
                });
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
        }
        BMTalosRootContainer bMTalosRootContainer = this.f29418s;
        if (bMTalosRootContainer != null && (parent = bMTalosRootContainer.getParent()) != null) {
            ((ViewGroup) parent).removeAllViews();
        }
        ViewGroup viewGroup = this.f34645j;
        if (viewGroup != null) {
            viewGroup.addView((View) this.f29418s, m31069f(i10));
        }
        ViewGroup viewGroup2 = this.f34645j;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        this.f29424y = true;
        ViewGroup viewGroup3 = this.f34645j;
        if (viewGroup3 != null) {
            viewGroup3.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.ugc.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RGUgcReportPanelTalosComponent.m31060a(this.f29429a, view);
                }
            });
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f29418s;
        if (bMTalosRootContainer2 != null) {
            bMTalosRootContainer2.onResume(((C5978b) this.f22320i).mo20781e(), (ParamMap) null);
        }
        BMTalosRootContainer bMTalosRootContainer3 = this.f29418s;
        if (bMTalosRootContainer3 == null || (eventListener = bMTalosRootContainer3.getEventListener()) == null) {
            return;
        }
        ((C5959d) eventListener).m29033c();
    }

    /* JADX INFO: renamed from: h */
    private final void m31071h(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "uploadReportedCountToFe: " + i10);
        }
        HashMap map = new HashMap();
        map.put("upload_count", Integer.valueOf(i10));
        mo25435a(-1, SettingParams.Key.UGC_REPORTED_COUNT, map);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: H */
    public void mo28738H() {
        super.mo28738H();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handlerYawing: ");
        }
        if (m31050P()) {
            m31063a(true, "handlerYawing", false);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        Map<String, ? extends Object> map;
        c4323a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "execute: " + c4323a);
        }
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 10001) {
            return C4330h.m19157a().m19159a(Boolean.valueOf(m31050P()));
        }
        switch (iM19143f) {
            case 11:
                if (!C7259d0.m38033a(C4665a.m20958c().m20959a())) {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_network_not_available));
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(this.f22318g, " 当前网络不可用 ");
                    }
                    return null;
                }
                String strM19140d = c4323a.m19140d("paramA");
                if (strM19140d == null) {
                    strM19140d = "report";
                }
                this.f29422w = strM19140d;
                this.f29423x = (C6549b) c4323a.m19127a("paramB");
                m31053S();
                m31044L();
                m31070g(this.f34650o);
                if (C15526s.m79938b(this.f29422w, "report")) {
                    m31052R();
                }
                return null;
            case 12:
                if (m31050P()) {
                    String strM19140d2 = c4323a.m19140d("paramA");
                    m31063a(true, strM19140d2 != null ? strM19140d2 : "", c4323a.m19134b("paramB"));
                }
                return null;
            case 13:
                return C4330h.m19157a().m19159a(Integer.valueOf(this.f29420u)).m19163b(Integer.valueOf(this.f29421v));
            case 14:
                String strM19140d3 = c4323a.m19140d("paramA");
                if (strM19140d3 == null || (map = (Map) c4323a.m19127a("paramB")) == null) {
                    return null;
                }
                mo25435a(-1, strM19140d3, map);
                return null;
            case 15:
                String strM19140d4 = c4323a.m19140d("paramA");
                String str = strM19140d4 != null ? strM19140d4 : "";
                int iM19135c = c4323a.m19135c("paramB");
                String strM19140d5 = c4323a.m19140d("paramC");
                String str2 = strM19140d5 != null ? strM19140d5 : "report";
                boolean zM19134b = c4323a.m19134b("paramD");
                m31063a(true, "upload", true);
                m31057a(iM19135c, str, str2, zM19134b);
                return null;
            case 16:
                m31063a(true, "voiceUpload", true);
                m31055U();
                return null;
            case 17:
                m31045M().m33230a(this.f28203q, C6861d0.m35540m());
                return null;
            default:
                return super.mo19154a(c4323a);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        super.mo26216c(str, str2, bundle);
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1510446851:
                    if (!str2.equals(RGFSMTable.FsmState.IndoorPark)) {
                        return;
                    }
                    break;
                case -790691271:
                    if (!str2.equals(RGFSMTable.FsmState.ArriveDest)) {
                        return;
                    }
                    break;
                case 82833682:
                    if (!str2.equals(RGFSMTable.FsmState.Voice)) {
                        return;
                    }
                    break;
                case 137996810:
                    if (!str2.equals(RGFSMTable.FsmState.Colladamap)) {
                        return;
                    }
                    break;
                case 661670346:
                    if (!str2.equals(RGFSMTable.FsmState.EnlargeRoadmap)) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            if (m31050P()) {
                m31063a(true, str2, false);
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        BMTalosRootContainer.OnEventListener eventListener;
        super.mo19427e();
        BMTalosRootContainer bMTalosRootContainer = this.f29418s;
        if (bMTalosRootContainer != null && (eventListener = bMTalosRootContainer.getEventListener()) != null) {
            C5959d c5959d = (C5959d) eventListener;
            c5959d.m29032b();
            c5959d.m29031a();
        }
        this.f29424y = false;
        BMTalosRootContainer bMTalosRootContainer2 = this.f29418s;
        if (bMTalosRootContainer2 != null) {
            bMTalosRootContainer2.destroy();
        }
        this.f29418s = null;
        m31045M().m33231b();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGUgcReportPanelTalosComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.navi_rg_ugc_report_talos_layout;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: t */
    public boolean mo30203t() {
        if (!m31050P()) {
            return super.mo30203t();
        }
        m31062a(this, true, "onBackPressed", false, 4, null);
        return true;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
        BMTalosRootContainer.OnEventListener eventListener;
        super.mo19494f();
        BMTalosRootContainer bMTalosRootContainer = this.f29418s;
        if (bMTalosRootContainer != null && (eventListener = bMTalosRootContainer.getEventListener()) != null) {
            ((C5959d) eventListener).m29032b();
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f29418s;
        if (bMTalosRootContainer2 != null) {
            bMTalosRootContainer2.onPause((ParamMap) null);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m31065c(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateDetailBundle: " + bundle + ", " + this.f29423x + ' ');
        }
        C6549b c6549b = this.f29423x;
        if (c6549b != null) {
            bundle.putInt("id", c6549b.m32643b());
            bundle.putString("event_id", c6549b.m32642a());
            bundle.putString("first_upload_data", c6549b.m32644c());
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m31066c(String str) {
        HashMap map = new HashMap();
        map.put("close_type", str);
        mo25435a(-1, "ugc_report_na_close_panel", map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
        BMTalosRootContainer bMTalosRootContainer = this.f29418s;
        if (bMTalosRootContainer != null) {
            bMTalosRootContainer.onResume(((C5978b) m21129l()).mo20781e(), (ParamMap) null);
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        if (this.f29418s != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "updateStyle day:" + z10 + ", mIsCurDayStyle:" + this.f29419t);
            }
            if (this.f29419t == z10) {
                return;
            }
            this.f29419t = z10;
            HashMap map = new HashMap();
            map.put(StyleAttr.NAME_STYLE, Integer.valueOf(z10 ? 1 : 0));
            mo25435a(-1, "com_onDayNightChange", map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m31068d(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "uploadReportedGeoNameToFe: " + str);
        }
        HashMap map = new HashMap();
        map.put("name", str);
        mo25435a(-1, "ugc_report_location_geo_name", map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final boolean m31064a(View view, MotionEvent motionEvent) {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onConfigurationChanged: " + configuration);
        }
        if (this.f29424y) {
            m31070g(this.f34650o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m31058a(int i10, boolean z10, ArrayList arrayList) {
    }

    @Override // com.baidu.navisdk.module.routeresultbase.view.template.InterfaceC5331a
    /* JADX INFO: renamed from: a */
    public void mo25435a(int i10, String str, Map<String, ? extends Object> map) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "sendEvent: eventName = " + str + ", map = " + map + "， " + this.f29418s);
        }
        TalosEventUtil.sendEvent(this.f29418s, str, map);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m31062a(RGUgcReportPanelTalosComponent rGUgcReportPanelTalosComponent, boolean z10, String str, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        rGUgcReportPanelTalosComponent.m31063a(z10, str, z11);
    }

    /* JADX INFO: renamed from: a */
    private final void m31063a(boolean z10, String str, boolean z11) {
        BMTalosRootContainer.OnEventListener eventListener;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hidePanel = " + z10 + ", reason = " + str + ", isFromFe = " + z11);
        }
        if (!z11) {
            m31066c(str);
        }
        ViewGroup viewGroup = this.f34645j;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        this.f29424y = false;
        ViewGroup viewGroup2 = this.f34645j;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
        }
        BMTalosRootContainer bMTalosRootContainer = this.f29418s;
        if (bMTalosRootContainer != null && (eventListener = bMTalosRootContainer.getEventListener()) != null) {
            ((C5959d) eventListener).m29032b();
        }
        BMTalosRootContainer bMTalosRootContainer2 = this.f29418s;
        if (bMTalosRootContainer2 != null) {
            bMTalosRootContainer2.onPause((ParamMap) null);
        }
        BMTalosRootContainer bMTalosRootContainer3 = this.f29418s;
        if (bMTalosRootContainer3 != null) {
            bMTalosRootContainer3.destroy();
        }
        this.f29418s = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m31060a(RGUgcReportPanelTalosComponent rGUgcReportPanelTalosComponent, View view) {
        rGUgcReportPanelTalosComponent.getClass();
        m31062a(rGUgcReportPanelTalosComponent, true, "shadow_close", false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m31059a(RGUgcReportPanelTalosComponent rGUgcReportPanelTalosComponent, int i10) {
        rGUgcReportPanelTalosComponent.getClass();
        int ugcReportedCount = BNSettingManager.getUgcReportedCount();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGUgcReportPanelTalosComponent.f22318g, "queryReportedCount: " + i10 + ", " + ugcReportedCount);
        }
        if (ugcReportedCount == 0 && i10 > 0) {
            rGUgcReportPanelTalosComponent.m31071h(i10);
        }
        if (i10 > 0) {
            BNSettingManager.updateUgcReportedCount(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m31057a(int i10, String str, String str2, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "reportToService: " + str + ", reportType:" + str2 + ", needDetail:" + z10);
        }
        if (!C7259d0.m38033a(C4665a.m20958c().m20959a())) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_network_not_available));
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, " 当前网络不可用 ");
                return;
            }
            return;
        }
        if (RouteGuideFSM.getInstance().isBrowseState()) {
            C6784b.m34169g0().m34244u().m37279p();
        }
        m31045M().m33229a(i10, str, str2, z10, 2);
    }
}
