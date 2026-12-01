package com.baidu.navisdk.pronavi.p154ui.ugc;

import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6861d0;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup;
import com.baidu.navisdk.ugc.replenishdetails.C6553f;
import com.baidu.navisdk.ugc.utils.C6615f;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: loaded from: classes2.dex */
public final class RGUgcGroupComponent extends RGUiModuleGroup<C5978b> {

    /* JADX INFO: renamed from: r */
    private RGUgcComponent f29414r;

    /* JADX INFO: renamed from: s */
    private RGUgcReportPanelTalosComponent f29415s;

    /* JADX INFO: renamed from: t */
    private boolean f29416t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGUgcGroupComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: a */
    private final void m31041a(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showUgcReport comeFrom:" + i10 + ", " + z10 + ", isTalos:" + this.f29416t + ' ');
        }
        if (!this.f29416t || C6553f.m32663s().m32670a(2)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "showUgcReport: isShowEventVerifyPanel || isUseTalos:" + this.f29416t);
            }
            RGUgcComponent rGUgcComponent = this.f29414r;
            if (rGUgcComponent != null) {
                C4323a c4323aM19131b = C4323a.m19121g().m19123a(10005).m19124a(Integer.valueOf(i10)).m19131b(Boolean.valueOf(z10));
                c4323aM19131b.getClass();
                rGUgcComponent.mo19154a(c4323aM19131b);
                return;
            }
            return;
        }
        if (!C6553f.m32663s().m32673b(2)) {
            RGUgcReportPanelTalosComponent rGUgcReportPanelTalosComponent = this.f29415s;
            if (rGUgcReportPanelTalosComponent != null) {
                C4323a c4323aM19124a = ((C5978b) this.f22320i).m20786j().m19141e("RGUgcReportPanelTalosComponent").m19123a(11).m19124a((Object) "report");
                c4323aM19124a.getClass();
                rGUgcReportPanelTalosComponent.mo19154a(c4323aM19124a);
                return;
            }
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showUgcReport: " + C6553f.m32663s().m32689p());
        }
        if (C6553f.m32663s().m32689p()) {
            RGUgcReportPanelTalosComponent rGUgcReportPanelTalosComponent2 = this.f29415s;
            if (rGUgcReportPanelTalosComponent2 != null) {
                C4323a c4323aM19131b2 = ((C5978b) this.f22320i).m20786j().m19141e("RGUgcReportPanelTalosComponent").m19123a(11).m19124a((Object) "supply_detail").m19131b(C6553f.m32663s().m32682i());
                c4323aM19131b2.getClass();
                rGUgcReportPanelTalosComponent2.mo19154a(c4323aM19131b2);
            }
        } else {
            RGUgcComponent rGUgcComponent2 = this.f29414r;
            if (rGUgcComponent2 != null) {
                C4323a c4323aM19131b3 = C4323a.m19121g().m19123a(10005).m19124a(Integer.valueOf(i10)).m19131b(Boolean.valueOf(z10));
                c4323aM19131b3.getClass();
                rGUgcComponent2.mo19154a(c4323aM19131b3);
            }
        }
        C7411b.m39083r().m39087a("8.8.1.5", C6615f.f31298a.m33266a(), SpeechSynthesizer.REQUEST_HTTP_DNS_ON, C6553f.m32663s().m32681h() + "");
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        C6861d0.m35542o();
        this.f29414r = (RGUgcComponent) m37921c("RGUgcComponent");
        this.f29415s = (RGUgcReportPanelTalosComponent) m37921c("RGUgcReportPanelTalosComponent");
        this.f29416t = C5044f.m23195c().f24148q0.f24432a && this.f29415s != null;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            C4820j.m21709d();
            enumC7268i.m38122e(this.f22318g, "onCreate: " + this.f29416t + ", " + C5044f.m23195c().f24148q0.f24432a + ", " + this.f29415s);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        try {
            C6861d0.m35547t();
        } catch (Exception e10) {
            EnumC7268i.PRO_NAV.m38104a("uninitUgcParamConfig err :" + e10.getLocalizedMessage());
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGUgcGroupComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        RGUgcReportPanelTalosComponent rGUgcReportPanelTalosComponent;
        RGUgcReportPanelTalosComponent rGUgcReportPanelTalosComponent2;
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 10008) {
            if (this.f29416t && (rGUgcReportPanelTalosComponent = this.f29415s) != null) {
                C4323a c4323aM19123a = C4323a.m19121g().m19123a(12);
                c4323aM19123a.getClass();
                rGUgcReportPanelTalosComponent.mo19154a(c4323aM19123a);
            }
            RGUgcComponent rGUgcComponent = this.f29414r;
            if (rGUgcComponent != null) {
                C4323a c4323aM19123a2 = C4323a.m19121g().m19123a(10008);
                c4323aM19123a2.getClass();
                return rGUgcComponent.mo19154a(c4323aM19123a2);
            }
        } else if (iM19143f != 10012) {
            switch (iM19143f) {
                case 10001:
                    if (this.f29416t) {
                        RGUgcReportPanelTalosComponent rGUgcReportPanelTalosComponent3 = this.f29415s;
                        if (rGUgcReportPanelTalosComponent3 != null) {
                            C4323a c4323aM19123a3 = C4323a.m19121g().m19123a(10001);
                            c4323aM19123a3.getClass();
                            return rGUgcReportPanelTalosComponent3.mo19154a(c4323aM19123a3);
                        }
                    } else {
                        RGUgcComponent rGUgcComponent2 = this.f29414r;
                        if (rGUgcComponent2 != null) {
                            C4323a c4323aM19123a4 = C4323a.m19121g().m19123a(10001);
                            c4323aM19123a4.getClass();
                            return rGUgcComponent2.mo19154a(c4323aM19123a4);
                        }
                    }
                case 10002:
                    m31041a(c4323a.m19135c("paramA"), c4323a.m19134b("paramB"));
                    return null;
                case 10003:
                    if (this.f29416t && (rGUgcReportPanelTalosComponent2 = this.f29415s) != null) {
                        C4323a c4323aM19123a5 = C4323a.m19121g().m19123a(12);
                        c4323aM19123a5.getClass();
                        rGUgcReportPanelTalosComponent2.mo19154a(c4323aM19123a5);
                    }
                    RGUgcComponent rGUgcComponent3 = this.f29414r;
                    if (rGUgcComponent3 != null) {
                        C4323a c4323aM19123a6 = C4323a.m19121g().m19123a(10003);
                        c4323aM19123a6.getClass();
                        return rGUgcComponent3.mo19154a(c4323aM19123a6);
                    }
                    break;
                default:
                    return super.mo19154a(c4323a);
            }
        } else {
            C6861d0.m35546s();
            return null;
        }
        return null;
    }
}
