package com.baidu.navisdk.pronavi.jmode.p144ui.guidepanel;

import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.pronavi.jmode.p145vm.C5740b;
import com.baidu.navisdk.pronavi.jmode.p145vm.C5742d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup;
import com.baidu.p057b.C3582i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGJGuidePanelComponent extends RGUiModuleGroup<C5978b> {

    /* JADX INFO: renamed from: r */
    private C5730a f27600r;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        RGJGuidePanelComponent rGJGuidePanelComponent;
        View viewMo27954a;
        if (this.f27600r == null) {
            C cM21129l = m21129l();
            cM21129l.getClass();
            rGJGuidePanelComponent = this;
            C5730a c5730a = new C5730a(rGJGuidePanelComponent, (C5978b) cM21129l, ((C5978b) m21129l()).m26178C(), null, 8, null);
            rGJGuidePanelComponent.f27600r = c5730a;
            c5730a.m27957a((C5742d) ((C5978b) m21129l()).mo25969c(C5742d.class));
            C5730a c5730a2 = rGJGuidePanelComponent.f27600r;
            c5730a2.getClass();
            c5730a2.m27956a((C5740b) ((C5978b) m21129l()).mo25969c(C5740b.class));
        } else {
            rGJGuidePanelComponent = this;
        }
        C5730a c5730a3 = rGJGuidePanelComponent.f27600r;
        if (c5730a3 == null) {
            viewMo27954a = null;
        } else {
            if (view == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup");
                return null;
            }
            viewMo27954a = c5730a3.mo27954a((ViewGroup) view, i10);
        }
        viewMo27954a.getClass();
        return viewMo27954a;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C5730a c5730a = this.f27600r;
        if (c5730a != null) {
            c5730a.mo27955a();
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGGuidePanelComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: n */
    public boolean mo27919n() {
        return false;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.bn_rg_top_guide_parent_layout;
    }
}
