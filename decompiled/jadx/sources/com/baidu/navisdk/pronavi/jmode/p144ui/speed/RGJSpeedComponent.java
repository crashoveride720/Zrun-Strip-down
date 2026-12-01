package com.baidu.navisdk.pronavi.jmode.p144ui.speed;

import android.view.View;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.pronavi.jmode.p145vm.C5743e;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.widget.BNLottieSpeedView;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGJSpeedComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private BNLottieSpeedView f27619s;

    /* JADX INFO: renamed from: a */
    private final void m27967a(C5618y.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateSpeedInfo: " + bVar);
        }
        BNLottieSpeedView bNLottieSpeedView = this.f27619s;
        if (bNLottieSpeedView != null) {
            bNLottieSpeedView.m31140a(bVar.m27394d(), bVar.m27397g(), bVar.m27396f());
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (view != null) {
            return view.findViewById(C4662R.id.bnav_rg_speed_layout);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        View viewM37918q = m37918q();
        if (viewM37918q == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.pronavi.widget.BNLottieSpeedView");
            return;
        }
        this.f27619s = (BNLottieSpeedView) viewM37918q;
        C5743e c5743e = (C5743e) ((C5978b) m21129l()).mo25969c(C5743e.class);
        m29081a(c5743e != null ? c5743e.m27381d() : null, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.ui.speed.a
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGJSpeedComponent.m27968a(this.f27620a, (C5618y.b) obj);
            }
        });
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        BNLottieSpeedView bNLottieSpeedView = this.f27619s;
        if (bNLottieSpeedView != null) {
            bNLottieSpeedView.m31139a();
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGSpeedComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: n */
    public boolean mo27919n() {
        return false;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: s */
    public String[] mo27970s() {
        return new String[]{"onCreate"};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27968a(RGJSpeedComponent rGJSpeedComponent, C5618y.b bVar) {
        rGJSpeedComponent.getClass();
        bVar.getClass();
        rGJSpeedComponent.m27967a(bVar);
    }
}
