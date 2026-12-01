package com.baidu.navisdk.pronavi.page;

import android.app.Activity;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.framework.data.C4668a;
import com.baidu.navisdk.logicframe.C4861b;
import com.baidu.navisdk.module.dynamicui.C5054b;
import com.baidu.navisdk.module.dynamicui.model.C5075b;
import com.baidu.navisdk.module.dynamicui.p129i.InterfaceC5072b;
import com.baidu.navisdk.module.pronavi.model.C5252h;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pageframe.store.C5399b;
import com.baidu.navisdk.pageframe.store.C5400c;
import com.baidu.navisdk.pronavi.base.RGDefaultBaseUiFrame;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.car.C5430a;
import com.baidu.navisdk.pronavi.car.logic.RGCarLogicFrame;
import com.baidu.navisdk.pronavi.car.p136ui.RGCarUiFrame;
import com.baidu.navisdk.pronavi.logic.C5753a;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.motor.C5891a;
import com.baidu.navisdk.pronavi.motor.logic.RGMotorLogicFrame;
import com.baidu.navisdk.pronavi.motor.p149ui.RGMotorUiFrame;
import com.baidu.navisdk.pronavi.newenergy.C5892a;
import com.baidu.navisdk.pronavi.newenergy.logic.RGNewEnergyLogicFrame;
import com.baidu.navisdk.pronavi.newenergy.p151ui.RGNewEnergyUiFrame;
import com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame;
import com.baidu.navisdk.pronavi.smallscreen.flipdevice.RGSmallScreenCarUiFrame;
import com.baidu.navisdk.pronavi.smallscreen.uiframe.C5942a;
import com.baidu.navisdk.pronavi.state.RGUiStateFrame;
import com.baidu.navisdk.pronavi.truck.C5969a;
import com.baidu.navisdk.pronavi.truck.logic.RGTruckLogicFrame;
import com.baidu.navisdk.pronavi.truck.p153ui.RGTruckUiFrame;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.uiframe.framework.C7246a;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;
import p614rp.C18237m;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.page.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5920c extends AbstractC5918a<RGUiStateFrame<?>, RGBaseLogicFrame> implements InterfaceC5919b {

    /* JADX INFO: renamed from: e */
    protected C5252h f28095e;

    /* JADX INFO: renamed from: f */
    protected InterfaceC7030a f28096f;

    /* JADX INFO: renamed from: g */
    protected FrameLayout f28097g;

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: c */
    private final RGUiStateFrame<?> m28788c(Bundle bundle) {
        Activity activityM28777c = m28777c();
        activityM28777c.getClass();
        C4668a c4668aM21115b = C4668a.m21115b();
        c4668aM21115b.getClass();
        RGSmallScreenCarUiFrame rGSmallScreenCarUiFrame = new RGSmallScreenCarUiFrame(new C5942a(activityM28777c, c4668aM21115b, this.f28095e, this.f28096f, new C5400c(), this.f28097g, m28779e()), this.f28097g, bundle);
        rGSmallScreenCarUiFrame.m28851H();
        return rGSmallScreenCarUiFrame;
    }

    @Override // com.baidu.navisdk.pronavi.page.AbstractC5918a
    /* JADX INFO: renamed from: a */
    public RGBaseLogicFrame mo28771a() {
        C5252h c5252h = this.f28095e;
        boolean zM24982n = c5252h != null ? c5252h.m24982n() : false;
        boolean zM31110k = C6378a.f29433a.m31110k();
        C5252h c5252h2 = this.f28095e;
        int iM24975g = c5252h2 != null ? c5252h2.m24975g() : 1;
        if (zM24982n) {
            Activity activityM28777c = m28777c();
            activityM28777c.getClass();
            C4668a c4668aM21115b = C4668a.m21115b();
            c4668aM21115b.getClass();
            return new RGNewEnergyLogicFrame(new C5753a(activityM28777c, c4668aM21115b, new C5399b(), zM31110k, this.f28095e));
        }
        if (iM24975g == 3) {
            Activity activityM28777c2 = m28777c();
            activityM28777c2.getClass();
            C4668a c4668aM21115b2 = C4668a.m21115b();
            c4668aM21115b2.getClass();
            return new RGTruckLogicFrame(new C5753a(activityM28777c2, c4668aM21115b2, new C5399b(), zM31110k, this.f28095e));
        }
        if (iM24975g == 2) {
            Activity activityM28777c3 = m28777c();
            activityM28777c3.getClass();
            C4668a c4668aM21115b3 = C4668a.m21115b();
            c4668aM21115b3.getClass();
            return new RGMotorLogicFrame(new C5753a(activityM28777c3, c4668aM21115b3, new C5399b(), zM31110k, this.f28095e));
        }
        Activity activityM28777c4 = m28777c();
        activityM28777c4.getClass();
        C4668a c4668aM21115b4 = C4668a.m21115b();
        c4668aM21115b4.getClass();
        return new RGCarLogicFrame(new C5753a(activityM28777c4, c4668aM21115b4, new C5399b(), zM31110k, this.f28095e));
    }

    @Override // com.baidu.navisdk.pronavi.page.AbstractC5918a
    /* JADX INFO: renamed from: b */
    public RGUiStateFrame<?> mo28775b() {
        RGDefaultBaseUiFrame rGCarUiFrame;
        C5252h c5252h = this.f28095e;
        boolean zM24982n = c5252h != null ? c5252h.m24982n() : false;
        C5252h c5252h2 = this.f28095e;
        int iM24975g = c5252h2 != null ? c5252h2.m24975g() : 1;
        if (zM24982n) {
            Activity activityM28777c = m28777c();
            activityM28777c.getClass();
            rGCarUiFrame = new RGNewEnergyUiFrame(new C5892a(activityM28777c, C4668a.m21115b(), this.f28095e, this.f28096f, new C5400c(), this.f28097g, m28779e()), this.f28097g);
        } else if (iM24975g == 3) {
            Activity activityM28777c2 = m28777c();
            activityM28777c2.getClass();
            rGCarUiFrame = new RGTruckUiFrame(new C5969a(activityM28777c2, C4668a.m21115b(), this.f28095e, this.f28096f, new C5400c(), this.f28097g, m28779e()), this.f28097g);
        } else if (iM24975g == 2) {
            Activity activityM28777c3 = m28777c();
            activityM28777c3.getClass();
            rGCarUiFrame = new RGMotorUiFrame(new C5891a(activityM28777c3, C4668a.m21115b(), this.f28095e, this.f28096f, new C5400c(), this.f28097g, m28779e()), this.f28097g);
        } else {
            Activity activityM28777c4 = m28777c();
            activityM28777c4.getClass();
            rGCarUiFrame = new RGCarUiFrame(new C5430a(activityM28777c4, C4668a.m21115b(), this.f28095e, this.f28096f, new C5400c(), this.f28097g, m28779e()), this.f28097g);
        }
        rGCarUiFrame.m26125E();
        return rGCarUiFrame;
    }

    @Override // com.baidu.navisdk.pronavi.page.AbstractC5918a
    /* JADX INFO: renamed from: d */
    public C5758a mo28778d() {
        C4861b c4861bMo28778d = super.mo28778d();
        if (c4861bMo28778d instanceof C5758a) {
            return (C5758a) c4861bMo28778d;
        }
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.page.AbstractC5918a
    /* JADX INFO: renamed from: f */
    public C5978b mo28780f() {
        C7246a c7246aMo28780f = super.mo28780f();
        if (c7246aMo28780f instanceof C5978b) {
            return (C5978b) c7246aMo28780f;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final RGUiFrame<?> m28793k() {
        BaseUiFrame<?> baseUiFrameM97602q = m28782h().m97602q();
        RGUiFrame<?> rGUiFrame = baseUiFrameM97602q instanceof RGUiFrame ? (RGUiFrame) baseUiFrameM97602q : null;
        if (rGUiFrame != null) {
            return rGUiFrame;
        }
        RGUiStateFrame<?> rGUiStateFrameM28781g = m28781g();
        if (rGUiStateFrameM28781g instanceof RGUiFrame) {
            return (RGUiFrame) rGUiStateFrameM28781g;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public void mo28794l() {
        RGUiFrame<?> rGUiFrameM28793k = m28793k();
        if (rGUiFrameM28793k != null) {
            rGUiFrameM28793k.m28912w();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m28795m() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDefaultPage", "showDefaultScreenUi: ");
        }
        m28784j();
    }

    /* JADX INFO: renamed from: n */
    public final void m28796n() {
        m28786a(this, null, 1, null);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onBackground() {
        RGUiFrame<?> rGUiFrameM28793k = m28793k();
        if (rGUiFrameM28793k != null) {
            rGUiFrameM28793k.m28909t();
        }
        TipTool.setIsForeground(false);
    }

    @Override // com.baidu.navisdk.pronavi.page.AbstractC5918a, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onDestroy() {
        super.onDestroy();
        C5054b.m23304b().m23307a("com_page_api");
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onForeground() {
        RGUiFrame<?> rGUiFrameM28793k = m28793k();
        if (rGUiFrameM28793k != null) {
            rGUiFrameM28793k.m28911v();
        }
        TipTool.setIsForeground(true);
    }

    @Override // com.baidu.navisdk.pronavi.page.AbstractC5918a, com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onStart() {
        super.onStart();
        C5054b.m23304b().m23306a("com_page_api", new InterfaceC5072b() { // from class: com.baidu.navisdk.pronavi.page.d
            @Override // com.baidu.navisdk.module.dynamicui.p129i.InterfaceC5072b
            /* JADX INFO: renamed from: a */
            public final void mo23351a(C5075b c5075b) {
                C5920c.m28787a(this.f28098a, c5075b);
            }
        });
    }

    @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
    public void update(C4543c c4543c, int i10, int i11, Object obj) {
        RGUiFrame<?> rGUiFrameM28793k = m28793k();
        if (rGUiFrameM28793k != null) {
            rGUiFrameM28793k.update(c4543c, i10, i11, obj);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.page.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    public final C4330h m28792c(String str) {
        str.getClass();
        C5978b c5978bMo28780f = mo28780f();
        if (c5978bMo28780f != null) {
            return c5978bMo28780f.m25970d(str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28787a(C5920c c5920c, C5075b c5075b) {
        c5920c.getClass();
        String strM23359b = c5075b.m23356a().m23359b();
        strM23359b.getClass();
        c5920c.m28792c(strM23359b);
    }

    /* JADX INFO: renamed from: a */
    public void mo28790a(Bundle bundle) {
        RGUiFrame<?> rGUiFrameM28793k = m28793k();
        if (rGUiFrameM28793k != null) {
            rGUiFrameM28793k.m28896a(bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m28786a(C5920c c5920c, Bundle bundle, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: showFlipOuterScreenUiFrame");
            return;
        }
        if ((i10 & 1) != 0) {
            bundle = null;
        }
        c5920c.m28791b(bundle);
    }

    @Override // com.baidu.navisdk.pronavi.page.InterfaceC5919b
    /* JADX INFO: renamed from: a */
    public void mo28785a(String str) {
        C5978b c5978b;
        str.getClass();
        RGUiFrame<?> rGUiFrameM28793k = m28793k();
        if (rGUiFrameM28793k == null || (c5978b = (C5978b) rGUiFrameM28793k.mo26138d()) == null) {
            return;
        }
        c5978b.mo28891g(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m28791b(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDefaultPage", "showFlipOuterScreenUiFrame: " + bundle);
        }
        m28772a(0, m28788c(bundle));
    }
}
