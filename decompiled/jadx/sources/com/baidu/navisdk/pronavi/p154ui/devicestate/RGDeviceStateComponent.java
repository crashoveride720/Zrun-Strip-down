package com.baidu.navisdk.pronavi.p154ui.devicestate;

import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6900n;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class RGDeviceStateComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private C6900n f28616s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGDeviceStateComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m29870K() {
        if (this.f28616s == null || ((C5978b) this.f22320i).m29106a0()) {
            return;
        }
        m29873N();
    }

    /* JADX INFO: renamed from: L */
    private final void m29871L() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideDeviceStateView: ");
        }
        C6900n c6900n = this.f28616s;
        if (c6900n != null) {
            c6900n.mo23851a();
        }
    }

    /* JADX INFO: renamed from: M */
    private final boolean m29872M() {
        C6900n c6900n = this.f28616s;
        if (c6900n != null) {
            return c6900n.mo23778f();
        }
        return false;
    }

    /* JADX INFO: renamed from: N */
    private final void m29873N() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showDeviceStateView ");
        }
        if (!C6784b.m34170h0()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "showDeviceStateView(), !isNaviBegin() return");
            }
        } else {
            if (C6929b0.m36405D().m36454w() && !C7050b.m37611s()) {
                LogUtil.m37974e(this.f22318g, "showDeviceStateView(),isShowFollowView() return");
                return;
            }
            C6900n c6900n = this.f28616s;
            if (c6900n != null) {
                c6900n.mo23955g();
            }
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1000001 || iM19143f == 1000002) {
            m29870K();
            return null;
        }
        switch (iM19143f) {
            case 10001:
                m29873N();
                return null;
            case 10002:
                m29871L();
                return null;
            case 10003:
                return C4330h.m19157a().m19159a(Boolean.valueOf(m29872M()));
            default:
                return super.mo19154a(c4323a);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        this.f28616s = C5121a.m23683e().m23687a(((C5978b) this.f22320i).mo20781e(), this.f34645j, ((C5978b) this.f22320i).m26210z());
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C6900n c6900n = this.f28616s;
        if (c6900n != null) {
            c6900n.mo23860b();
        }
        this.f28616s = null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGDeviceStateComponent";
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        C6900n c6900n = this.f28616s;
        if (c6900n != null) {
            c6900n.mo23854a(this.f34645j, this.f28203q);
        }
        C6900n c6900n2 = this.f28616s;
        if (c6900n2 != null) {
            c6900n2.mo24535a(((C5978b) this.f22320i).m26210z());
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
}
