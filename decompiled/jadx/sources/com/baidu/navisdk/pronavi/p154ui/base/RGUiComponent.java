package com.baidu.navisdk.pronavi.p154ui.base;

import android.content.res.Configuration;
import android.os.Message;
import android.view.View;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.pronavi.base.C5428c;
import com.baidu.navisdk.pronavi.state.RGUiStateModule;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RGUiComponent<C extends C5428c> extends RGUiStateModule<C> {

    /* JADX INFO: renamed from: q */
    protected int f28203q;

    /* JADX INFO: renamed from: r */
    private final AbstractC7421f<String, String> f28204r;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.base.RGUiComponent$a */
    public class C5975a extends AbstractC7421f<String, String> {
        public C5975a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            RGUiComponent.this.mo27566I();
            return null;
        }
    }

    public RGUiComponent(C c10) {
        super(c10);
        this.f28203q = 1;
        this.f28204r = new C5975a("BNBaseView-autoHideTask", null);
    }

    /* JADX INFO: renamed from: d */
    private void m29077d(Message message) {
        int i10 = message.arg1;
        if (i10 != 2) {
            if (i10 == 3) {
                mo29080G();
                return;
            } else if (i10 == 4) {
                mo29079F();
                return;
            } else if (i10 != 12) {
                return;
            }
        }
        if (C5044f.m23195c().f24119c.f24300k0) {
            return;
        }
        mo28738H();
    }

    /* JADX INFO: renamed from: E */
    public void m29078E() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f28204r, false);
    }

    /* JADX INFO: renamed from: F */
    public void mo29079F() {
    }

    /* JADX INFO: renamed from: G */
    public void mo29080G() {
    }

    /* JADX INFO: renamed from: H */
    public void mo28738H() {
    }

    /* JADX INFO: renamed from: I */
    public void mo27566I() {
    }

    /* JADX INFO: renamed from: J */
    public boolean mo27578J() {
        return ((C5428c) this.f22320i).m26182G();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        if (configuration == null) {
            this.f28203q = 1;
        } else {
            this.f28203q = configuration.orientation;
        }
        super.mo27504a(configuration);
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.module.pronavi.InterfaceC5234b
    /* JADX INFO: renamed from: b */
    public boolean mo24812b(Message message) {
        super.mo24812b(message);
        int i10 = message.what;
        if (i10 == 4098) {
            m29077d(message);
            m29082c(message);
            return false;
        }
        if (i10 != 4474 || !C5044f.m23195c().f24119c.f24300k0) {
            return false;
        }
        mo28738H();
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m29082c(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onNaviSightChanged: " + message.toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public void m29083e(int i10) {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f28204r, false);
        C7418c.m39119a().mo39124a(this.f28204r, new C7420e(2, 0), i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public <T> void m29081a(AbstractC1063x<T> abstractC1063x, InterfaceC1017b0<T> interfaceC1017b0) {
        if (abstractC1063x != null) {
            abstractC1063x.observe(this, interfaceC1017b0);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        ((C5428c) this.f22320i).m26193b(this);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        this.f28203q = i10;
        return super.mo27505b(i10, view);
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        ((C5428c) this.f22320i).m26189a(this);
        this.f28203q = ((C5428c) this.f22320i).mo26199o();
    }
}
