package com.baidu.navisdk.pronavi.test.uiadapter;

import android.app.Activity;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.p057b.C3582i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGUiAdapterTestComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private C5968a f28183s;

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        C5968a c5968a = this.f28183s;
        if (c5968a != null) {
            c5968a.m29053a(((C5978b) this.f22320i).m26176A());
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        View viewM29052a;
        super.mo27505b(i10, view);
        if (this.f28183s == null && view != null) {
            Activity activityMo20781e = ((C5978b) this.f22320i).mo20781e();
            activityMo20781e.getClass();
            this.f28183s = new C5968a(activityMo20781e);
        }
        C5968a c5968a = this.f28183s;
        if (c5968a != null) {
            Activity activityMo20781e2 = ((C5978b) this.f22320i).mo20781e();
            activityMo20781e2.getClass();
            if (view == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup");
                return null;
            }
            InterfaceC6638b interfaceC6638bM26176A = ((C5978b) this.f22320i).m26176A();
            interfaceC6638bM26176A.getClass();
            viewM29052a = c5968a.m29052a(activityMo20781e2, (ViewGroup) view, interfaceC6638bM26176A);
        } else {
            viewM29052a = null;
        }
        C5968a c5968a2 = this.f28183s;
        if (c5968a2 != null) {
            c5968a2.m29053a(((C5978b) this.f22320i).m26176A());
        }
        return viewM29052a;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: c */
    public int mo29051c(int i10) {
        return C4662R.id.bnav_rg_small_screen_guide_panel_container;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGUiAdapterTestComponent";
    }
}
