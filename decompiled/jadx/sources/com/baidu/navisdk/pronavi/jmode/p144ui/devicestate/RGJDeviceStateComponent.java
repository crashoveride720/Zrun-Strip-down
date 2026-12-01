package com.baidu.navisdk.pronavi.jmode.p144ui.devicestate;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5504d;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5507g;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5508h;
import com.baidu.navisdk.pronavi.jmode.p145vm.C5740b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGJDeviceStateComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private C5725a f27588s;

    /* JADX INFO: renamed from: a */
    private final void m27923a(C5507g c5507g) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onVdrDataChange:" + c5507g + ' ');
        }
        C5725a c5725a = this.f27588s;
        if (c5725a != null) {
            c5725a.m27931a(c5507g);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (this.f27588s == null) {
            C cM21129l = m21129l();
            cM21129l.getClass();
            this.f27588s = new C5725a((C5978b) cM21129l);
        }
        C5725a c5725a = this.f27588s;
        if (c5725a == null) {
            return null;
        }
        if (view != null) {
            return c5725a.m27929a((ViewGroup) view, i10);
        }
        C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        C5740b c5740b = (C5740b) ((C5978b) m21129l()).mo25969c(C5740b.class);
        if (c5740b != null) {
            c5740b.m27986d().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.ui.devicestate.b
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGJDeviceStateComponent.m27925a(this.f27596a, (C5504d) obj);
                }
            });
            c5740b.m27987e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.ui.devicestate.c
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGJDeviceStateComponent.m27926a(this.f27597a, (C5507g) obj);
                }
            });
            c5740b.m27988f().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.ui.devicestate.d
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGJDeviceStateComponent.m27927a(this.f27598a, (C5508h) obj);
                }
            });
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGJDeviceStateComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: n */
    public boolean mo27919n() {
        return false;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.bnav_j_guide_device_state_container;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27926a(RGJDeviceStateComponent rGJDeviceStateComponent, C5507g c5507g) {
        rGJDeviceStateComponent.getClass();
        rGJDeviceStateComponent.m27923a(c5507g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27927a(RGJDeviceStateComponent rGJDeviceStateComponent, C5508h c5508h) {
        rGJDeviceStateComponent.getClass();
        rGJDeviceStateComponent.m27924a(c5508h);
    }

    /* JADX INFO: renamed from: a */
    private final void m27922a(C5504d c5504d) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onSatelliteSignalChange: " + c5504d);
        }
        C5725a c5725a = this.f27588s;
        if (c5725a != null) {
            c5725a.m27930a(c5504d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27925a(RGJDeviceStateComponent rGJDeviceStateComponent, C5504d c5504d) {
        rGJDeviceStateComponent.getClass();
        rGJDeviceStateComponent.m27922a(c5504d);
    }

    /* JADX INFO: renamed from: a */
    private final void m27924a(C5508h c5508h) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onVolumeChange:" + c5508h + ' ');
        }
        C5725a c5725a = this.f27588s;
        if (c5725a != null) {
            c5725a.m27932a(c5508h);
        }
    }
}
