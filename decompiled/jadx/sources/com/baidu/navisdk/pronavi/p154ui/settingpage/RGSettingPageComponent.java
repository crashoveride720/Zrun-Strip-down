package com.baidu.navisdk.pronavi.p154ui.settingpage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.module.newguide.settings.C5135c;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.module.convoy.C6956a;
import com.baidu.navisdk.pronavi.data.p138vm.C5528h;
import com.baidu.navisdk.pronavi.data.p138vm.C5574q;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGSettingPageComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private C5135c f29292s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSettingPageComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m30907K() {
        C5135c c5135c = this.f29292s;
        if (c5135c != null) {
            c5135c.m23884b();
        }
    }

    /* JADX INFO: renamed from: L */
    private final void m30908L() {
        C5135c c5135c = this.f29292s;
        if (c5135c != null) {
            c5135c.m23886c();
        }
        C5574q c5574q = (C5574q) ((C5978b) this.f22320i).mo25969c(C5574q.class);
        if (c5574q != null) {
            c5574q.m27144c(false);
        }
    }

    /* JADX INFO: renamed from: M */
    private final void m30909M() {
        C5135c c5135c = this.f29292s;
        if (c5135c != null) {
            c5135c.m23895l();
        }
        C5528h c5528h = (C5528h) ((C5978b) this.f22320i).mo25969c(C5528h.class);
        if (c5528h != null) {
            c5528h.m26888b(C6956a.f33873c);
        }
    }

    /* JADX INFO: renamed from: N */
    private final void m30910N() {
        if (this.f29292s == null) {
            this.f29292s = new C5135c();
        }
        C5135c c5135c = this.f29292s;
        if (c5135c != null) {
            Context contextMo20774a = ((C5978b) this.f22320i).mo20774a();
            C5978b c5978b = (C5978b) this.f22320i;
            c5135c.m23880a(contextMo20774a, c5978b, this.f34645j, c5978b.m26210z());
        }
        C5574q c5574q = (C5574q) ((C5978b) this.f22320i).mo25969c(C5574q.class);
        if (c5574q != null) {
            c5574q.m27144c(true);
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m30911e(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideSettingPage: " + z10);
        }
        C5574q c5574q = (C5574q) ((C5978b) this.f22320i).mo25969c(C5574q.class);
        if (c5574q != null) {
            c5574q.m27142a(z10);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m30912f(int i10) {
        if (this.f34645j == null) {
            EnumC7268i.PRO_NAV.m38105a("Common: ", "showMenuMoreView mRootViewGroup is null");
            return;
        }
        if (this.f29292s == null) {
            this.f29292s = new C5135c();
        }
        C5135c c5135c = this.f29292s;
        if (c5135c != null) {
            Activity activityMo20781e = ((C5978b) this.f22320i).mo20781e();
            C5978b c5978b = (C5978b) this.f22320i;
            c5135c.m23879a(activityMo20781e, c5978b, this.f34645j, c5978b.m26210z(), i10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: C */
    public void mo28919C() {
        super.mo28919C();
        C5135c c5135c = this.f29292s;
        if (c5135c != null) {
            c5135c.m23892i();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case 10001:
                m30909M();
                return null;
            case 10002:
                m30910N();
                return null;
            case 10003:
                m30908L();
                return null;
            case 10004:
                C4330h c4330hM19157a = C4330h.m19157a();
                C5135c c5135c = this.f29292s;
                return c4330hM19157a.m19159a(Boolean.valueOf(c5135c != null ? c5135c.m23888e() : false));
            case 10005:
                m30912f(c4323a.m19135c("paramA"));
                return null;
            case 10006:
                m30911e(c4323a.m19134b("paramA"));
                return null;
            case 10007:
                C5135c c5135c2 = this.f29292s;
                if (c5135c2 != null) {
                    c5135c2.m23883a(c4323a.m19134b("paramA"));
                }
                return null;
            case 10008:
                C5135c c5135c3 = this.f29292s;
                if (c5135c3 != null) {
                    c5135c3.m23889f();
                }
                return null;
            case 10009:
                m30907K();
                return null;
            default:
                return super.mo19154a(c4323a);
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: b */
    public void mo28922b(Bundle bundle) {
        super.mo28922b(bundle);
        String string = (bundle == null || !bundle.containsKey("from_page")) ? null : bundle.getString("from_page");
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onNavPageToTop: " + string);
        }
        C5135c c5135c = this.f29292s;
        if (c5135c != null) {
            c5135c.m23882a(string);
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        super.mo26216c(str, str2, bundle);
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode != 82833682) {
                if (iHashCode != 137996810) {
                    if (iHashCode != 661670346 || !str2.equals(RGFSMTable.FsmState.EnlargeRoadmap)) {
                        return;
                    }
                } else if (!str2.equals(RGFSMTable.FsmState.Colladamap)) {
                    return;
                }
            } else if (!str2.equals(RGFSMTable.FsmState.Voice)) {
                return;
            }
            m30911e(true);
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        C5135c c5135c = this.f29292s;
        if (c5135c != null) {
            c5135c.m23885b(z10);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
        C5135c c5135c = this.f29292s;
        if (c5135c != null) {
            c5135c.m23893j();
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGSettingPageComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: n */
    public boolean mo27919n() {
        return false;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: t */
    public boolean mo30203t() {
        C5135c c5135c = this.f29292s;
        if (c5135c != null && c5135c.m23888e()) {
            m30911e(true);
            return true;
        }
        C5135c c5135c2 = this.f29292s;
        if (c5135c2 != null) {
            return c5135c2.m23890g();
        }
        return false;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: x */
    public void mo28928x() {
        super.mo28928x();
        C5135c c5135c = this.f29292s;
        if (c5135c != null) {
            c5135c.m23877a();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C5135c c5135c = this.f29292s;
        if (c5135c != null) {
            c5135c.m23891h();
        }
        this.f29292s = null;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo28924c() {
        super.mo28924c();
        C5135c c5135c = this.f29292s;
        if (c5135c != null) {
            c5135c.m23894k();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        super.mo27503a(i10, view);
        this.f34645j = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (C5232a.f25532j == 2) {
            m30908L();
        } else {
            m30910N();
        }
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        C5135c c5135c = this.f29292s;
        if (c5135c != null) {
            c5135c.m23881a(this.f34645j, this.f28203q);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo30873a(int i10, int i11, Intent intent) {
        C5135c c5135c;
        super.mo30873a(i10, i11, intent);
        if ((i10 == 3001 || i10 == 3006 || i10 == 4101 || i10 == 4104) && (c5135c = this.f29292s) != null) {
            c5135c.m23878a(i10, i11, intent);
        }
    }
}
