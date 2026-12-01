package com.baidu.navisdk.pronavi.p154ui.newnavi.component;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.data.p138vm.C5577r;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.style.AbstractC5950c;
import com.baidu.navisdk.pronavi.style.C5952e;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNewSimpleContinueComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private View f29150s;

    /* JADX INFO: renamed from: t */
    private View f29151t;

    /* JADX INFO: renamed from: u */
    private InterfaceC5953a f29152u;

    /* JADX INFO: renamed from: v */
    private InterfaceC7030a f29153v;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.component.RGNewSimpleContinueComponent$a */
    public static final class C6266a extends AbstractC5950c {
        public C6266a(Integer[] numArr) {
            super(numArr);
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: a */
        public String mo24560a() {
            return "RGContinueNavi";
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: b */
        public void mo24561b(String str) {
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: c */
        public void mo24562c() {
            mo28981a(RGNewSimpleContinueComponent.this.f29151t);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNewSimpleContinueComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    private final void m30732K() {
        C1065y<Boolean> c1065yM27166d;
        C5577r c5577r = (C5577r) ((C5978b) m21129l()).mo25969c(C5577r.class);
        if (c5577r == null || (c1065yM27166d = c5577r.m27166d()) == null) {
            return;
        }
        c1065yM27166d.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.k0
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGNewSimpleContinueComponent.m30739a(this.f29190a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: L */
    private final void m30734L() {
        ViewGroup viewGroup = this.f34645j;
        this.f29150s = viewGroup != null ? viewGroup.findViewById(C4662R.id.bn_rg_bottombar_new_simple_continue_ly) : null;
        ViewGroup viewGroup2 = this.f34645j;
        this.f29151t = viewGroup2 != null ? viewGroup2.findViewById(C4662R.id.bnav_rg_bottombar_new_continue_nav) : null;
    }

    /* JADX INFO: renamed from: M */
    private final void m30735M() {
        View view = this.f29151t;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RGNewSimpleContinueComponent.m30738a(this.f29188a, view2);
                }
            });
        }
        m30736N();
    }

    /* JADX INFO: renamed from: N */
    private final void m30736N() {
        InterfaceC5953a interfaceC5953a = this.f29152u;
        if (interfaceC5953a == null) {
            C6266a c6266a = new C6266a(new Integer[0]);
            this.f29152u = c6266a;
            C5952e.f28160a.m29024a("RGContinueNavi", c6266a);
        } else {
            interfaceC5953a.mo28981a(this.f29151t);
            InterfaceC5953a interfaceC5953a2 = this.f29152u;
            interfaceC5953a2.getClass();
            interfaceC5953a2.mo28984a("RGContinueNavi");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30738a(RGNewSimpleContinueComponent rGNewSimpleContinueComponent, View view) {
        Bundle bundle;
        rGNewSimpleContinueComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewSimpleContinueComponent.f22318g, "mContinueView onClick: ");
        }
        C7411b.m39083r().m39089b("3.5.j.6");
        InterfaceC7030a interfaceC7030aM26210z = ((C5978b) rGNewSimpleContinueComponent.m21129l()).m26210z();
        rGNewSimpleContinueComponent.f29153v = interfaceC7030aM26210z;
        if (interfaceC7030aM26210z != null) {
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo19948A();
            }
            if (C7050b.m37609q()) {
                bundle = new Bundle();
                bundle.putBoolean(RGFSMTable.FsmParamsKey.IS_NEED_EXECUTE_GLASS_FMS, false);
            } else {
                bundle = null;
            }
            interfaceC7030aM26210z.mo37326a(3, 0, 0, bundle);
        }
        C4505a.m19873a().m19879a(new C4488b("asr_e_c_continue_navi"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    private final void m30740e(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateContinueViewState show = " + z10);
        }
        View view = this.f29150s;
        if (z10) {
            if (view != null) {
                view.setVisibility(0);
            }
            ((C5978b) m21129l()).m20786j().m19141e("RGNewSimpleEtaComponent").m19123a(2).m19126a();
        } else {
            if (view != null) {
                view.setVisibility(8);
            }
            ((C5978b) m21129l()).m20786j().m19141e("RGNewSimpleEtaComponent").m19123a(1).m19126a();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m30734L();
        m30735M();
        m30732K();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGNewSimpleContinueComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.bn_rg_simple_bottom_ly;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1) {
            View view = this.f29150s;
            if (view != null) {
                view.setVisibility(0);
            }
            return null;
        }
        if (iM19143f != 2) {
            return super.mo19154a(c4323a);
        }
        View view2 = this.f29150s;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        configuration.getClass();
        super.mo27504a(configuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30739a(RGNewSimpleContinueComponent rGNewSimpleContinueComponent, Boolean bool) {
        rGNewSimpleContinueComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewSimpleContinueComponent.f22318g, "getContinueViewVisibleModel visible = " + bool);
        }
        bool.getClass();
        rGNewSimpleContinueComponent.m30740e(bool.booleanValue());
    }
}
