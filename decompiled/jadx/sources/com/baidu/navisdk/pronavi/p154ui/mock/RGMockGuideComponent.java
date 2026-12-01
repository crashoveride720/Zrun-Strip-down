package com.baidu.navisdk.pronavi.p154ui.mock;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6871f0;
import com.baidu.navisdk.pronavi.data.p138vm.C5565n;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.C7255b0;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGMockGuideComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private C6871f0 f28966s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGMockGuideComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m30407K() {
        if (!C7255b0.m38005s()) {
            this.f28966s = null;
            return;
        }
        if (this.f28966s == null) {
            this.f28966s = new C6871f0((C5978b) this.f22320i, this.f34645j, false);
        }
        C6871f0 c6871f0 = this.f28966s;
        if (c6871f0 != null) {
            c6871f0.mo23955g();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        C6871f0 c6871f0 = this.f28966s;
        if (c6871f0 != null) {
            c6871f0.mo23854a(this.f34645j, configuration != null ? configuration.orientation : 1);
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        C5565n c5565n;
        super.mo26216c(str, str2, bundle);
        if (!(C15526s.m79938b(str2, RGFSMTable.FsmState.ArriveDest) ? true : C15526s.m79938b(str2, RGFSMTable.FsmState.IndoorPark)) || (c5565n = (C5565n) ((C5978b) this.f22320i).mo25969c(C5565n.class)) == null) {
            return;
        }
        c5565n.m27106g();
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        C6871f0 c6871f0 = this.f28966s;
        if (c6871f0 != null) {
            c6871f0.mo23857a(z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C6871f0 c6871f0 = this.f28966s;
        if (c6871f0 != null) {
            c6871f0.mo23860b();
            this.f28966s = null;
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGMockGuideComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: s */
    public String[] mo27970s() {
        return new String[]{"onCreate"};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m30407K();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        this.f34645j = view instanceof ViewGroup ? (ViewGroup) view : null;
        return super.mo27503a(i10, view);
    }
}
