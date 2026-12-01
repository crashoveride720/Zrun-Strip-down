package com.baidu.navisdk.pronavi.p154ui.newnavi.component;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4721a;
import com.baidu.navisdk.model.datastruct.destrec.C4892h;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.data.C5440b;
import com.baidu.navisdk.pronavi.data.C5456l;
import com.baidu.navisdk.pronavi.data.model.C5476q;
import com.baidu.navisdk.pronavi.data.p138vm.C5528h;
import com.baidu.navisdk.pronavi.data.p138vm.C5577r;
import com.baidu.navisdk.pronavi.logic.service.parkrec.C5863a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup;
import com.baidu.navisdk.pronavi.p154ui.newnavi.bottom.RGNewSimpleEtaView;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNewSimpleEtaComponent extends RGUiModuleGroup implements InterfaceC4721a {

    /* JADX INFO: renamed from: r */
    private RGNewSimpleEtaView f29155r;

    /* JADX INFO: renamed from: s */
    private View f29156s;

    /* JADX INFO: renamed from: t */
    private TextView f29157t;

    /* JADX INFO: renamed from: u */
    private TextView f29158u;

    /* JADX INFO: renamed from: v */
    private View f29159v;

    /* JADX INFO: renamed from: w */
    private boolean f29160w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNewSimpleEtaComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f29160w = true;
    }

    /* JADX INFO: renamed from: J */
    private final void m30742J() {
        RGNewSimpleEtaView rGNewSimpleEtaView = this.f29155r;
        if (rGNewSimpleEtaView != null) {
            if (this.f29156s == null) {
                this.f29156s = rGNewSimpleEtaView.findViewById(C4662R.id.bnav_rg_new_rec_parking_ll);
                this.f29157t = (TextView) rGNewSimpleEtaView.findViewById(C4662R.id.bnav_rg_new_rec_parking_tip);
                this.f29158u = (TextView) rGNewSimpleEtaView.findViewById(C4662R.id.bnav_rg_new_rec_parking_location);
            }
            if (this.f29159v == null) {
                this.f29159v = rGNewSimpleEtaView.findViewById(C4662R.id.bnav_rg_new_eta_time_ll);
            }
        }
        RGNewSimpleEtaView rGNewSimpleEtaView2 = this.f29155r;
        if (rGNewSimpleEtaView2 != null) {
            rGNewSimpleEtaView2.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.o0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RGNewSimpleEtaComponent.m30747a(this.f29198a, view);
                }
            });
        }
        m30753e(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    private final boolean m30745K() {
        C1065y<Boolean> c1065yM27166d;
        C5577r c5577r = (C5577r) ((C5978b) m21129l()).mo25969c(C5577r.class);
        if (c5577r == null || (c1065yM27166d = c5577r.m27166d()) == null) {
            return false;
        }
        return C15526s.m79938b(c1065yM27166d.getValue(), Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    private final void m30751d(String str) {
        TextView textView = this.f29158u;
        if (textView != null) {
            textView.setText(str);
        }
        m30754f(((C5978b) m21129l()).mo26199o());
    }

    /* JADX INFO: renamed from: e */
    private final void m30752e(int i10) {
        ViewGroup viewGroup = this.f34645j;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.bottomMargin != i10) {
                marginLayoutParams.bottomMargin = i10;
                ViewGroup viewGroup2 = this.f34645j;
                viewGroup2.getClass();
                viewGroup2.requestLayout();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    private final void m30755f(boolean z10) {
        if (z10 && !m30745K() && C7050b.m37602j().m21273g(((C5978b) m21129l()).m26186K())) {
            RGNewSimpleEtaView rGNewSimpleEtaView = this.f29155r;
            if (rGNewSimpleEtaView != null) {
                rGNewSimpleEtaView.m30606d();
                return;
            }
            return;
        }
        RGNewSimpleEtaView rGNewSimpleEtaView2 = this.f29155r;
        if (rGNewSimpleEtaView2 != null) {
            rGNewSimpleEtaView2.m30600a();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1) {
            m30755f(true);
            return null;
        }
        if (iM19143f == 2) {
            m30755f(false);
            return null;
        }
        if (iM19143f == 4) {
            String strM19140d = c4323a.m19140d("paramA");
            if (strM19140d != null) {
                m30751d(strM19140d);
            }
            View view = this.f29156s;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.f29159v;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            return null;
        }
        if (iM19143f != 5) {
            if (iM19143f != 6 && iM19143f != 7) {
                return super.mo19154a(c4323a);
            }
            return C4330h.m19157a().m19164b("resultA", this);
        }
        View view3 = this.f29156s;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.f29159v;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (this.f29155r == null) {
            Context contextMo20774a = ((C5978b) m21129l()).mo20774a();
            contextMo20774a.getClass();
            this.f29155r = new RGNewSimpleEtaView(contextMo20774a);
        }
        RGNewSimpleEtaView rGNewSimpleEtaView = this.f29155r;
        if (rGNewSimpleEtaView != null) {
            return rGNewSimpleEtaView;
        }
        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.pronavi.ui.newnavi.bottom.RGNewSimpleEtaView");
        return null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGNewSimpleEtaComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        super.mo27552r();
        C5528h c5528h = (C5528h) ((C5978b) this.f22320i).mo25969c(C5528h.class);
        if (c5528h != null) {
            c5528h.m26891f().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.l0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewSimpleEtaComponent.m30748a(this.f29192a, (C5440b) obj);
                }
            });
            c5528h.m26896k().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.m0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewSimpleEtaComponent.m30749a(this.f29194a, (C5456l) obj);
                }
            });
        }
        C5476q c5476q = (C5476q) ((C5978b) this.f22320i).m25968b(C5476q.class);
        if (c5476q != null) {
            c5476q.m26581g().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.n0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewSimpleEtaComponent.m30750a(this.f29196a, (C5863a) obj);
                }
            });
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m30742J();
    }

    /* JADX INFO: renamed from: e */
    private final void m30753e(boolean z10) {
        View view = this.f34646k;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
        }
        m30755f(z10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        this.f29160w = true;
    }

    /* JADX INFO: renamed from: f */
    private final void m30754f(int i10) {
        if (i10 == 1) {
            TextView textView = this.f29157t;
            if (textView != null) {
                textView.setTextSize(1, 20.0f);
            }
            TextView textView2 = this.f29158u;
            if (textView2 != null) {
                textView2.setTextSize(1, 20.0f);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        TextView textView3 = this.f29157t;
        if (textView3 != null) {
            textView3.setTextSize(1, 17.0f);
        }
        TextView textView4 = this.f29158u;
        if (textView4 != null) {
            textView4.setTextSize(1, 17.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.state.UiStateModuleGroup, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        if (C7050b.m37602j().m21273g(((C5978b) m21129l()).m26186K())) {
            m30753e(true);
            RGNewSimpleEtaView rGNewSimpleEtaView = this.f29155r;
            if (rGNewSimpleEtaView != null) {
                rGNewSimpleEtaView.m30605c();
            }
        } else {
            m30753e(false);
        }
        if (configuration != null) {
            m30754f(configuration.orientation);
        }
        C5528h c5528h = (C5528h) ((C5978b) this.f22320i).mo25969c(C5528h.class);
        if (c5528h != null) {
            c5528h.m26897l();
        }
        if (((C5978b) m21129l()).m26186K()) {
            m30752e(C7050b.m37577a(true, (C4723c) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30748a(RGNewSimpleEtaComponent rGNewSimpleEtaComponent, C5440b c5440b) {
        rGNewSimpleEtaComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewSimpleEtaComponent.f22318g, "initLiveData: getDestShowLiveData = " + c5440b);
        }
        RGNewSimpleEtaView rGNewSimpleEtaView = rGNewSimpleEtaComponent.f29155r;
        if (rGNewSimpleEtaView != null) {
            rGNewSimpleEtaView.m30601a(c5440b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30749a(RGNewSimpleEtaComponent rGNewSimpleEtaComponent, C5456l c5456l) {
        rGNewSimpleEtaComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewSimpleEtaComponent.f22318g, "initLiveData: getViaShowLiveData = " + c5456l);
        }
        RGNewSimpleEtaView rGNewSimpleEtaView = rGNewSimpleEtaComponent.f29155r;
        if (rGNewSimpleEtaView != null) {
            rGNewSimpleEtaView.m30602a(c5456l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30750a(RGNewSimpleEtaComponent rGNewSimpleEtaComponent, C5863a c5863a) {
        String strM22302c;
        rGNewSimpleEtaComponent.getClass();
        if (c5863a != null) {
            if (c5863a.m28560d()) {
                C4892h c4892hM28558b = c5863a.m28558b();
                if (c4892hM28558b == null || (strM22302c = c4892hM28558b.m22302c()) == null || strM22302c.length() <= 0) {
                    return;
                }
                if (rGNewSimpleEtaComponent.f29160w) {
                    C7411b.m39083r().m39087a("38.0.21.1471", null, null, null);
                } else {
                    C7411b.m39083r().m39087a("38.0.21.1472", null, null, null);
                }
                rGNewSimpleEtaComponent.m30751d(strM22302c);
                View view = rGNewSimpleEtaComponent.f29156s;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = rGNewSimpleEtaComponent.f29159v;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(8);
                return;
            }
            View view3 = rGNewSimpleEtaComponent.f29156s;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = rGNewSimpleEtaComponent.f29159v;
            if (view4 == null) {
                return;
            }
            view4.setVisibility(0);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        ViewGroup viewGroup = view != null ? (ViewGroup) view.findViewById(C4662R.id.nsdk_rg_simple_eta_container) : null;
        this.f34645j = viewGroup;
        return viewGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30747a(RGNewSimpleEtaComponent rGNewSimpleEtaComponent, View view) {
        rGNewSimpleEtaComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewSimpleEtaComponent.f22318g, "onClick: ");
        }
        if (((C5978b) rGNewSimpleEtaComponent.m21129l()).m26180E()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(rGNewSimpleEtaComponent.f22318g, "onClick: is ar navi");
            }
        } else {
            if (C15526s.m79938b(RGFSMTable.FsmState.DynamicLayer, RouteGuideFSM.getInstance().getTopState())) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
            }
            ((C5978b) rGNewSimpleEtaComponent.m21129l()).m20786j().m19141e("RGNewBottomComponent").m19123a(5005).m19126a();
        }
    }
}
