package com.baidu.navisdk.pronavi.p154ui.logo;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6925z;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.p157vm.view.C6383a;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGScaleLogoComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private C6925z f28961s;

    /* JADX INFO: renamed from: t */
    private int f28962t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGScaleLogoComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m30393K() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideScaleLevelAndLogo ");
        }
        C6925z c6925z = this.f28961s;
        if (c6925z != null) {
            c6925z.m36379R();
        }
    }

    /* JADX INFO: renamed from: L */
    private final void m30394L() {
        if (this.f28961s == null) {
            this.f28961s = new C6925z(((C5978b) this.f22320i).mo20781e(), (C5978b) this.f22320i, this.f34645j);
        }
    }

    /* JADX INFO: renamed from: M */
    private final void m30395M() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateScale: ");
        }
        C6925z c6925z = this.f28961s;
        if (c6925z != null) {
            c6925z.m36380S();
        }
        C6383a c6383a = (C6383a) ((C5978b) this.f22320i).mo25969c(C6383a.class);
        if (c6383a != null) {
            c6383a.m31128d();
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m30397f(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "nearbySearchSwitchMode: " + i10);
        }
        C6925z c6925z = this.f28961s;
        if (c6925z != null) {
            c6925z.m36382f(i10);
        }
        C6383a c6383a = (C6383a) ((C5978b) this.f22320i).mo25969c(C6383a.class);
        if (c6383a != null) {
            c6383a.m31127b(i10);
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m30398g(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "switchScaleViewMode: " + i10);
        }
        C6925z c6925z = this.f28961s;
        if (c6925z != null) {
            c6925z.m36381e(i10);
        }
        C6383a c6383a = (C6383a) ((C5978b) this.f22320i).mo25969c(C6383a.class);
        if (c6383a != null) {
            c6383a.m31126a(i10);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "execute: " + c4323a);
        }
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1000001 || iM19143f == 1000002) {
            m30394L();
            m30395M();
            return null;
        }
        switch (iM19143f) {
            case 10001:
                m30395M();
                return null;
            case 10002:
                m30397f(c4323a.m19135c("paramA"));
                return null;
            case 10003:
                int iM19135c = c4323a.m19135c("paramA");
                this.f28962t = iM19135c;
                C6925z c6925z = this.f28961s;
                if (c6925z != null) {
                    c6925z.m36383g(iM19135c);
                }
                return null;
            case 10004:
                m30398g(c4323a.m19135c("paramA"));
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
                case -1714812435:
                    if (str2.equals(RGFSMTable.FsmState.Highway)) {
                        m30394L();
                        m30395M();
                        break;
                    }
                    break;
                case -1557469827:
                    if (!str2.equals(RGFSMTable.FsmState.NaviReady)) {
                    }
                    m30394L();
                    m30395M();
                    m30398g(1);
                    break;
                case -1510446851:
                    if (!str2.equals(RGFSMTable.FsmState.IndoorPark)) {
                    }
                    m30393K();
                    break;
                case -790691271:
                    if (!str2.equals(RGFSMTable.FsmState.ArriveDest)) {
                    }
                    m30393K();
                    break;
                case 82833682:
                    if (!str2.equals(RGFSMTable.FsmState.Voice)) {
                    }
                    m30394L();
                    m30395M();
                    m30398g(1);
                    break;
                case 84718887:
                    if (str2.equals(RGFSMTable.FsmState.NearbySearch)) {
                        m30398g(2);
                        if (C6741d.m33915k().m33928d()) {
                            m30395M();
                        }
                        break;
                    }
                    break;
                case 137996810:
                    if (str2.equals(RGFSMTable.FsmState.Colladamap) && !C15526s.m79938b(RouteGuideParams.NavState.NAV_STATE_OPERATE, C6936g.m36525g().m36531b())) {
                        m30395M();
                    }
                    break;
                case 226885706:
                    if (!str2.equals(RGFSMTable.FsmState.SimpleGuide)) {
                    }
                    m30394L();
                    m30395M();
                    m30398g(1);
                    break;
                case 661670346:
                    if (str2.equals(RGFSMTable.FsmState.EnlargeRoadmap)) {
                        if (!C15526s.m79938b(RouteGuideParams.NavState.NAV_STATE_OPERATE, C6936g.m36525g().m36531b())) {
                            m30395M();
                        }
                        m30398g(1);
                        break;
                    }
                    break;
                case 727722098:
                    if (str2.equals(RGFSMTable.FsmState.DynamicLayer)) {
                        m30398g(2);
                        m30393K();
                        break;
                    }
                    break;
                case 1028825682:
                    if (str2.equals(RGFSMTable.FsmState.BrowseMap) && !m30396a(str, bundle)) {
                        m30398g(2);
                        if (C6741d.m33915k().m33928d()) {
                            m30395M();
                        }
                    }
                    break;
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        C6925z c6925z = this.f28961s;
        if (c6925z != null) {
            c6925z.mo23857a(z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C6925z c6925z = this.f28961s;
        if (c6925z != null) {
            c6925z.mo23860b();
        }
        this.f28961s = null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGScaleLogoComponent";
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        C6925z c6925z = this.f28961s;
        if (c6925z != null) {
            c6925z.mo23854a(this.f34645j, this.f28203q);
        }
        C6925z c6925z2 = this.f28961s;
        if (c6925z2 != null) {
            c6925z2.m36383g(this.f28962t);
        }
        if (((C5978b) this.f22320i).m26194c(RGFSMTable.FsmState.BrowseMap)) {
            m30398g(2);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        super.mo27503a(i10, view);
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m30396a(String str, Bundle bundle) {
        if (!C15526s.m79938b(RGFSMTable.FsmState.BrowseMap, str)) {
            return false;
        }
        if (bundle != null) {
            return (bundle.containsKey(RGFSMTable.FsmParamsKey.ORIENTATION_CHANGE) || C15526s.m79938b(bundle.getString(RGFSMTable.FsmParamsKey.RUN_EVENT, ""), RGFSMTable.FsmEvent.VOICE_STATE_EXIT)) ? false : true;
        }
        return true;
    }
}
