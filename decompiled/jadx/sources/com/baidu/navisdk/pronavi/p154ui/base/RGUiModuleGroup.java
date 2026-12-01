package com.baidu.navisdk.pronavi.p154ui.base;

import android.os.Message;
import android.view.View;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.state.RGUiStateModuleGroup;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RGUiModuleGroup<C extends C5978b> extends RGUiStateModuleGroup<C> {
    public RGUiModuleGroup(C c10) {
        super(c10);
    }

    /* JADX INFO: renamed from: e */
    private void m29086e(Message message) {
        int i10 = message.arg1;
        if (i10 != 2) {
            if (i10 == 3) {
                mo29088H();
                return;
            } else if (i10 == 4) {
                m29087G();
                return;
            } else if (i10 != 12) {
                return;
            }
        }
        if (C5044f.m23195c().f24119c.f24300k0) {
            return;
        }
        mo29089I();
    }

    /* JADX INFO: renamed from: G */
    public void m29087G() {
    }

    /* JADX INFO: renamed from: H */
    public void mo29088H() {
    }

    /* JADX INFO: renamed from: I */
    public void mo29089I() {
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModuleGroup
    /* JADX INFO: renamed from: c */
    public boolean mo28945c(Message message) {
        super.mo28945c(message);
        int i10 = message.what;
        if (i10 == 4098) {
            m29086e(message);
            mo29090d(message);
            return false;
        }
        if (i10 != 4474 || !C5044f.m23195c().f24119c.f24300k0) {
            return false;
        }
        mo29089I();
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void mo29090d(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onNaviSightChanged: " + message.toString());
        }
    }

    public RGUiModuleGroup(C c10, View view) {
        super(c10, view);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        ((C5978b) this.f22320i).m26189a(this);
    }

    @Override // com.baidu.navisdk.uiframe.UiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        ((C5978b) this.f22320i).m26193b(this);
    }
}
