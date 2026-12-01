package com.baidu.navisdk.pronavi.p154ui.share;

import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.module.pronavi.InterfaceC5235c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.p154ui.other.C6320a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.iflytek.sparkchain.utils.constants.ErrorCode;

/* JADX INFO: loaded from: classes2.dex */
public final class RGShareComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private C6320a f29293s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGShareComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m30913K() {
        C4323a c4323aM19141e;
        C4323a c4323aM19123a;
        C4323a c4323aM19132b;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideSafetyShareLoading: ");
        }
        C4323a c4323aM20786j = ((C5978b) this.f22320i).m20786j();
        if (c4323aM20786j == null || (c4323aM19141e = c4323aM20786j.m19141e("RGBottomBarStatusComponent")) == null || (c4323aM19123a = c4323aM19141e.m19123a(ErrorCode.MSP_ERROR_INVALID_PARA_VALUE)) == null || (c4323aM19132b = c4323aM19123a.m19132b("show_type", 4)) == null) {
            return;
        }
        c4323aM19132b.m19126a();
    }

    /* JADX INFO: renamed from: L */
    private final boolean m30914L() {
        C6320a c6320a = this.f29293s;
        return c6320a != null && c6320a.m30800b();
    }

    /* JADX INFO: renamed from: M */
    private final void m30915M() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "shareSafetyEnd: ");
        }
        C6320a c6320a = this.f29293s;
        if (c6320a != null) {
            c6320a.m30797a();
        }
        this.f29293s = null;
    }

    /* JADX INFO: renamed from: N */
    private final void m30916N() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showSafetyShareGuide: ");
        }
        if (this.f29293s == null) {
            this.f29293s = new C6320a();
        }
        C6320a c6320a = this.f29293s;
        if (c6320a != null) {
            c6320a.m30799b(this.f34645j);
        }
    }

    /* JADX INFO: renamed from: O */
    private final void m30917O() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showSafetyShareLoading: ");
        }
        m30919a("分享请求中...", new InterfaceC5235c() { // from class: com.baidu.navisdk.pronavi.ui.share.a
            @Override // com.baidu.navisdk.module.pronavi.InterfaceC5235c
            /* JADX INFO: renamed from: a */
            public final void mo24813a() {
                RGShareComponent.m30918P();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final void m30918P() {
        C4929a.m22560i().f23671l = true;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case 10001:
                m30916N();
                return null;
            case 10002:
                m30915M();
                return null;
            case 10003:
                m30917O();
                return null;
            case 10004:
                m30913K();
                return null;
            case 10005:
                return C4330h.m19157a().m19159a(Boolean.valueOf(m30914L()));
            default:
                return super.mo19154a(c4323a);
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGShareComponent";
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        C6320a c6320a = this.f29293s;
        if (c6320a != null) {
            c6320a.m30798a(this.f34645j);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        this.f34645j = view instanceof ViewGroup ? (ViewGroup) view : null;
        return super.mo27503a(i10, view);
    }

    /* JADX INFO: renamed from: a */
    private final void m30919a(String str, InterfaceC5235c interfaceC5235c) {
        C4323a c4323aM19141e;
        C4323a c4323aM19123a;
        C4323a c4323aM19132b;
        C4323a c4323aM19132b2;
        C4323a c4323aM19132b3;
        C4323a c4323aM20786j = ((C5978b) this.f22320i).m20786j();
        if (c4323aM20786j == null || (c4323aM19141e = c4323aM20786j.m19141e("RGBottomBarStatusComponent")) == null || (c4323aM19123a = c4323aM19141e.m19123a(ErrorCode.MSP_ERROR_INVALID_PARA_VALUE)) == null || (c4323aM19132b = c4323aM19123a.m19132b("show_type", 3)) == null || (c4323aM19132b2 = c4323aM19132b.m19132b("show_text", str)) == null || (c4323aM19132b3 = c4323aM19132b2.m19132b("show_callback", interfaceC5235c)) == null) {
            return;
        }
        c4323aM19132b3.m19126a();
    }
}
