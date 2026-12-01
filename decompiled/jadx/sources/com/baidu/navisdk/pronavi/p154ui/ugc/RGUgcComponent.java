package com.baidu.navisdk.pronavi.p154ui.ugc;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6861d0;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.ugc.C6466d;
import com.baidu.navisdk.ugc.dialog.C6473g;
import com.baidu.navisdk.ugc.external.C6510d;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: loaded from: classes2.dex */
public final class RGUgcComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private C6861d0 f29413s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGUgcComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final C6861d0 m31022K() {
        if (this.f29413s == null) {
            this.f29413s = new C6861d0();
        }
        return this.f29413s;
    }

    /* JADX INFO: renamed from: L */
    private final void m31023L() {
        C6861d0 c6861d0 = this.f29413s;
        if (c6861d0 != null) {
            c6861d0.m35558c();
        }
    }

    /* JADX INFO: renamed from: M */
    private final boolean m31024M() {
        C6861d0 c6861d0 = this.f29413s;
        return c6861d0 != null && c6861d0.m35560e();
    }

    /* JADX INFO: renamed from: N */
    private final boolean m31025N() {
        C6861d0 c6861d0 = this.f29413s;
        return c6861d0 != null && c6861d0.m35559d();
    }

    /* JADX INFO: renamed from: O */
    private final boolean m31026O() {
        C6861d0 c6861d0 = this.f29413s;
        return c6861d0 != null && c6861d0.m35561f();
    }

    /* JADX INFO: renamed from: P */
    private final void m31027P() {
        C6861d0 c6861d0 = this.f29413s;
        if (c6861d0 != null) {
            c6861d0.m35562g();
        }
    }

    /* JADX INFO: renamed from: Q */
    private final void m31028Q() {
        C6861d0 c6861d0 = this.f29413s;
        if (c6861d0 == null || !c6861d0.m35560e()) {
            return;
        }
        C6861d0 c6861d1 = this.f29413s;
        if (c6861d1 != null) {
            c6861d1.m35563h();
        }
        this.f29413s = null;
    }

    /* JADX INFO: renamed from: R */
    private final void m31029R() {
        C6861d0 c6861d0 = this.f29413s;
        if (c6861d0 != null) {
            c6861d0.m35566k();
        }
    }

    /* JADX INFO: renamed from: S */
    private final void m31030S() {
        C6861d0 c6861d0 = this.f29413s;
        if (c6861d0 == null || !c6861d0.m35561f()) {
            return;
        }
        C6861d0 c6861d1 = this.f29413s;
        if (c6861d1 != null) {
            c6861d1.m35567l();
        }
        this.f29413s = null;
    }

    /* JADX INFO: renamed from: b */
    private final void m31033b(int i10, int i11, Intent intent) {
        C6473g.m31595e().m31597a(i10, i11, intent);
    }

    /* JADX INFO: renamed from: d */
    private final void m31035d(int i10, int i11, Intent intent) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onUgcReportActivityResult: " + i10 + ',' + i11);
        }
        C6861d0 c6861d0 = this.f29413s;
        if (c6861d0 != null) {
            c6861d0.m35556b(i10, i11, intent);
        }
    }

    /* JADX INFO: renamed from: g */
    private final boolean m31039g(int i10) {
        C6861d0 c6861d0 = this.f29413s;
        return c6861d0 != null && c6861d0.m35554a(i10);
    }

    /* JADX INFO: renamed from: h */
    private final boolean m31040h(int i10) {
        C6861d0 c6861d0 = this.f29413s;
        return c6861d0 != null && c6861d0.m35557b(i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: H */
    public void mo28738H() {
        super.mo28738H();
        if (C6466d.m31544a()) {
            return;
        }
        m31030S();
        m31028Q();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case 10001:
                return C4330h.m19157a().m19159a(Boolean.valueOf(m31026O()));
            case 10002:
                return C4330h.m19157a().m19159a(Boolean.valueOf(m31025N()));
            case 10003:
                m31023L();
                return null;
            case 10004:
                return C4330h.m19157a().m19159a(Boolean.valueOf(m31026O() || m31025N()));
            case 10005:
                if (m31026O()) {
                    m31030S();
                } else {
                    C7411b.m39083r().m39087a("3.u", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
                    m31031a(c4323a.m19135c("paramA"), c4323a.m19134b("paramB"));
                }
                return null;
            case 10006:
            default:
                return super.mo19154a(c4323a);
            case 10007:
                return C4330h.m19157a().m19159a(Boolean.valueOf(m31024M()));
            case 10008:
                m31030S();
                m31028Q();
                return null;
            case 10009:
                String strM19129a = c4323a.m19129a("paramA", (String) null);
                Object objM19127a = c4323a.m19127a("paramB");
                m31032a(strM19129a, objM19127a instanceof Bundle ? (Bundle) objM19127a : null, c4323a.m19134b("paramC"));
                return null;
            case 10010:
                Object objM19127a2 = c4323a.m19127a("paramA");
                m31036d(objM19127a2 instanceof Message ? (Message) objM19127a2 : null);
                return null;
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
            m31030S();
            m31028Q();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C6861d0 c6861d0 = this.f29413s;
        if (c6861d0 != null) {
            c6861d0.m35555b();
        }
        m31030S();
        m31028Q();
        m31037e(false);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
        super.mo19494f();
        C6861d0 c6861d0M31022K = m31022K();
        if (c6861d0M31022K != null) {
            c6861d0M31022K.m35564i();
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGUgcComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: t */
    public boolean mo30203t() {
        super.mo30203t();
        if (m31026O()) {
            m31029R();
            return true;
        }
        if (!m31024M()) {
            return false;
        }
        m31027P();
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: x */
    public void mo28928x() {
        super.mo28928x();
        C6861d0 c6861d0 = this.f29413s;
        if (c6861d0 != null) {
            c6861d0.m35548a();
        }
    }

    /* JADX INFO: renamed from: f */
    private final boolean m31038f(int i10) {
        return C6473g.m31595e().m31604a(i10);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
        C6861d0 c6861d0M31022K = m31022K();
        if (c6861d0M31022K != null) {
            c6861d0M31022K.m35565j();
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m31037e(boolean z10) {
        C6861d0.m35534a(z10);
    }

    /* JADX INFO: renamed from: d */
    private final void m31036d(Message message) {
        if (message == null) {
            return;
        }
        if (this.f29413s == null) {
            this.f29413s = new C6861d0();
        }
        C6861d0 c6861d0 = this.f29413s;
        if (c6861d0 != null) {
            c6861d0.m35550a(message);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m31034c(int i10, int i11, Intent intent) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onUgcDetailActivityResult: " + i10 + ',' + i11);
        }
        C6861d0 c6861d0 = this.f29413s;
        if (c6861d0 != null) {
            c6861d0.m35549a(i10, i11, intent);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        C6861d0 c6861d0 = this.f29413s;
        if (c6861d0 != null) {
            c6861d0.m35555b();
            if (C6510d.f30575n) {
                c6861d0.m35551a(this.f34645j, configuration != null ? configuration.orientation : 1);
            }
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        this.f34645j = view instanceof ViewGroup ? (ViewGroup) view : null;
        return super.mo27503a(i10, view);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo30873a(int i10, int i11, Intent intent) {
        super.mo30873a(i10, i11, intent);
        if (m31039g(i10)) {
            m31034c(i10, i11, intent);
        } else if (m31040h(i10)) {
            m31035d(i10, i11, intent);
        } else if (m31038f(i10)) {
            m31033b(i10, i11, intent);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m31031a(int i10, boolean z10) {
        if (this.f29413s == null) {
            this.f29413s = new C6861d0();
        }
        C6861d0 c6861d0 = this.f29413s;
        if (c6861d0 != null) {
            C5978b c5978b = (C5978b) this.f22320i;
            c6861d0.m35553a(c5978b, this.f34645j, c5978b.m26210z(), i10, z10);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m31032a(String str, Bundle bundle, boolean z10) {
        if (this.f29413s == null) {
            this.f29413s = new C6861d0();
        }
        C6861d0 c6861d0 = this.f29413s;
        if (c6861d0 != null) {
            c6861d0.m35552a(this.f34645j, ((C5978b) this.f22320i).m26210z(), str, bundle, z10);
        }
    }
}
