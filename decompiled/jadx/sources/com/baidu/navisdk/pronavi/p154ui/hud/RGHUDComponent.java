package com.baidu.navisdk.pronavi.p154ui.hud;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6937h;
import com.baidu.navisdk.p159ui.routeguide.model.C6941l;
import com.baidu.navisdk.p159ui.routeguide.subview.hud.C7032a;
import com.baidu.navisdk.pronavi.data.model.C5464g;
import com.baidu.navisdk.pronavi.data.model.C5468k;
import com.baidu.navisdk.pronavi.data.p138vm.C5494c;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.pronavi.logic.service.hud.RGHudService;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.C7270j;
import com.baidu.navisdk.util.common.LogUtil;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGHUDComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private C7032a f28849s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGHUDComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m30245K() {
        C7032a c7032a = this.f28849s;
        if (c7032a != null) {
            Activity activityMo20781e = ((C5978b) this.f22320i).mo20781e();
            if (activityMo20781e == null || !activityMo20781e.isFinishing()) {
                c7032a.m37449a();
            }
            RGHudService rGHudService = (RGHudService) ((C5978b) this.f22320i).m25971e("RGHudService");
            if (rGHudService != null) {
                rGHudService.m28456d(false);
            }
        }
        this.f28849s = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    private final void m30247L() {
        if (((C5978b) m21129l()).m26194c(RGFSMTable.FsmState.HUD, RGFSMTable.FsmState.HUDMirror)) {
            m30248M();
            C6941l.f33675e = C7270j.m38146a();
        }
    }

    /* JADX INFO: renamed from: M */
    private final void m30248M() {
        boolean z10 = false;
        C6941l.m36596d(false);
        C7032a c7032a = this.f28849s;
        if (c7032a != null) {
            Activity activityMo20781e = ((C5978b) this.f22320i).mo20781e();
            if (activityMo20781e != null && activityMo20781e.isFinishing()) {
                z10 = true;
            }
            if (z10) {
                c7032a = null;
            }
            if (c7032a != null) {
                c7032a.m37457c(C6941l.m36597f().m36602b(C6929b0.m36405D().m36409C()));
                c7032a.m37459d();
            }
        }
    }

    /* JADX INFO: renamed from: N */
    private final void m30250N() {
        C7032a c7032a = this.f28849s;
        if (c7032a != null) {
            c7032a.m37459d();
        }
    }

    /* JADX INFO: renamed from: O */
    private final void m30252O() {
        C7032a c7032a = this.f28849s;
        if (c7032a != null) {
            c7032a.m37453b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30259a(RGHUDComponent rGHUDComponent, Integer num) {
        rGHUDComponent.getClass();
        if ((num != null && num.intValue() == 7) || C6813d.m34556K().m34636o()) {
            return;
        }
        rGHUDComponent.m30247L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m30260b(RGHUDComponent rGHUDComponent, Boolean bool) {
        rGHUDComponent.getClass();
        bool.getClass();
        if (bool.booleanValue()) {
            rGHUDComponent.m30247L();
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m30262e(boolean z10) {
        if (this.f28849s == null) {
            Activity activityMo20781e = ((C5978b) this.f22320i).mo20781e();
            if (activityMo20781e != null && activityMo20781e.isFinishing()) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(this.f22318g, "initHUDView return activity is null");
                    return;
                }
                return;
            }
            this.f28849s = new C7032a(((C5978b) this.f22320i).mo20781e(), null, z10);
            if (C6941l.m36597f().m36607d()) {
                m30250N();
                return;
            }
            C7032a c7032a = this.f28849s;
            if (c7032a != null) {
                c7032a.m37460e();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m30263f(boolean z10) {
        C7032a c7032a = this.f28849s;
        if (c7032a != null) {
            Activity activityMo20781e = ((C5978b) this.f22320i).mo20781e();
            if (activityMo20781e != null && activityMo20781e.isFinishing()) {
                c7032a = null;
            }
            if (c7032a != null) {
                c7032a.m37452a(z10);
                c7032a.m37456c();
                RGHudService rGHudService = (RGHudService) ((C5978b) this.f22320i).m25971e("RGHudService");
                if (rGHudService != null) {
                    rGHudService.m28456d(true);
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        super.mo26216c(str, str2, bundle);
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1714812435:
                    if (str2.equals(RGFSMTable.FsmState.Highway)) {
                        m30250N();
                        return;
                    }
                    return;
                case -1510446851:
                    if (!str2.equals(RGFSMTable.FsmState.IndoorPark)) {
                        return;
                    }
                    break;
                case -947047562:
                    if (str2.equals(RGFSMTable.FsmState.HUDMirror)) {
                        m30262e(true);
                        m30263f(true);
                        return;
                    }
                    return;
                case -790691271:
                    if (!str2.equals(RGFSMTable.FsmState.ArriveDest)) {
                        return;
                    }
                    break;
                case 71895:
                    if (str2.equals(RGFSMTable.FsmState.HUD)) {
                        m30262e(false);
                        m30263f(false);
                        return;
                    }
                    return;
                default:
                    return;
            }
            m30245K();
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo28926d(String str, String str2, Bundle bundle) {
        super.mo28926d(str, str2, bundle);
        if (C15526s.m79938b(str, RGFSMTable.FsmState.HUD)) {
            if (bundle == null || !C15526s.m79938b(bundle.getString(RGFSMTable.FsmParamsKey.RUN_EVENT), RGFSMTable.FsmEvent.MSG_HUD_GOTO_MIRROR)) {
                m30245K();
                return;
            }
            return;
        }
        if (C15526s.m79938b(str, RGFSMTable.FsmState.HUDMirror)) {
            if (bundle == null || !C15526s.m79938b(bundle.getString(RGFSMTable.FsmParamsKey.RUN_EVENT), RGFSMTable.FsmEvent.MSG_MIRROR_GOTO_HUD)) {
                m30245K();
            }
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGHUDComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        super.mo27552r();
        C5494c c5494c = (C5494c) ((C5978b) m21129l()).mo25969c(C5494c.class);
        if (c5494c != null) {
            C4750d<Boolean> c4750dM26743h = c5494c.m26743h();
            if (c4750dM26743h != null) {
                c4750dM26743h.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.hud.a
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        RGHUDComponent.m30258a(this.f28850a, (Boolean) obj);
                    }
                });
            }
            C4750d<Boolean> c4750dM26742g = c5494c.m26742g();
            if (c4750dM26742g != null) {
                c4750dM26742g.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.hud.b
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        RGHUDComponent.m30260b(this.f28851a, (Boolean) obj);
                    }
                });
            }
            C4750d<Integer> c4750dM26740e = c5494c.m26740e();
            if (c4750dM26740e != null) {
                c4750dM26740e.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.hud.c
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        RGHUDComponent.m30259a(this.f28852a, (Integer) obj);
                    }
                });
            }
        }
        C5468k c5468k = (C5468k) ((C5978b) m21129l()).m25968b(C5468k.class);
        if (c5468k != null) {
            c5468k.m26504b().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.hud.d
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGHUDComponent.m30255a(this.f28853a, (C5468k.a) obj);
                }
            });
        }
        C5618y c5618y = (C5618y) ((C5978b) m21129l()).mo25969c(C5618y.class);
        if (c5618y != null) {
            c5618y.m27381d().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.hud.e
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGHUDComponent.m30256a(this.f28854a, (C5618y.b) obj);
                }
            });
        }
        C5464g c5464g = (C5464g) ((C5978b) m21129l()).m25968b(C5464g.class);
        if (c5464g != null) {
            c5464g.m26452c().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.hud.f
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGHUDComponent.m30257a(this.f28855a, (C6937h) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30258a(RGHUDComponent rGHUDComponent, Boolean bool) {
        rGHUDComponent.getClass();
        bool.getClass();
        if (bool.booleanValue()) {
            rGHUDComponent.m30247L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30255a(RGHUDComponent rGHUDComponent, C5468k.a aVar) {
        rGHUDComponent.getClass();
        if (aVar != null) {
            rGHUDComponent.m30261c(aVar.m26506a());
            if (aVar.m26509b()) {
                rGHUDComponent.m30250N();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30256a(RGHUDComponent rGHUDComponent, C5618y.b bVar) {
        rGHUDComponent.getClass();
        C7032a c7032a = rGHUDComponent.f28849s;
        if (c7032a != null) {
            c7032a.m37451a(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30257a(RGHUDComponent rGHUDComponent, C6937h c6937h) {
        rGHUDComponent.getClass();
        C7032a c7032a = rGHUDComponent.f28849s;
        if (c7032a != null) {
            c7032a.m37461f();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        if (c4323a.m19143f() == 1000001) {
            m30252O();
            return null;
        }
        return super.mo19154a(c4323a);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        m30252O();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m30245K();
    }

    /* JADX INFO: renamed from: c */
    private final void m30261c(Bundle bundle) {
        C7032a c7032a = this.f28849s;
        if (c7032a != null) {
            c7032a.m37457c(bundle);
        }
    }
}
