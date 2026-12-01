package com.baidu.navisdk.pronavi.p154ui.newnavi.component;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.pronavi.data.C5440b;
import com.baidu.navisdk.pronavi.data.p138vm.C5528h;
import com.baidu.navisdk.pronavi.data.p138vm.C5574q;
import com.baidu.navisdk.pronavi.data.p138vm.C5577r;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.p154ui.driving.C6139a;
import com.baidu.navisdk.pronavi.style.AbstractC5950c;
import com.baidu.navisdk.pronavi.style.C5952e;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.platform.comapi.map.NodeType;
import com.baidu.tts.client.SpeechSynthesizer;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNewContinueComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private ViewGroup f29119s;

    /* JADX INFO: renamed from: t */
    private TextView f29120t;

    /* JADX INFO: renamed from: u */
    private TextView f29121u;

    /* JADX INFO: renamed from: v */
    private InterfaceC5953a f29122v;

    /* JADX INFO: renamed from: w */
    private InterfaceC7030a f29123w;

    /* JADX INFO: renamed from: x */
    private C6139a f29124x;

    /* JADX INFO: renamed from: y */
    private C5574q f29125y;

    /* JADX INFO: renamed from: z */
    private C5528h f29126z;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.component.RGNewContinueComponent$a */
    public static final class C6264a extends AbstractC5950c {
        public C6264a(Integer[] numArr) {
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
            TextView textView = RGNewContinueComponent.this.f29120t;
            if (textView == null) {
                C15526s.m79949m("mContinueView");
                textView = null;
            }
            mo28981a((View) textView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNewContinueComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f29125y = (C5574q) c5978b.mo25969c(C5574q.class);
        this.f29126z = (C5528h) c5978b.mo25969c(C5528h.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    private final void m30633K() {
        C1065y<Boolean> c1065yM27166d;
        C5577r c5577r = (C5577r) ((C5978b) m21129l()).mo25969c(C5577r.class);
        if (c5577r == null || (c1065yM27166d = c5577r.m27166d()) == null) {
            return;
        }
        c1065yM27166d.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.m
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGNewContinueComponent.m30645a(this.f29193a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: L */
    private final void m30635L() {
        C6139a c6139a = this.f29124x;
        if (c6139a != null) {
            c6139a.mo23851a();
        }
    }

    /* JADX INFO: renamed from: M */
    private final void m30636M() {
        View viewFindViewById = this.f34645j.findViewById(C4662R.id.bn_rg_bottombar_new_continue_ly);
        viewFindViewById.getClass();
        this.f29119s = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = this.f34645j.findViewById(C4662R.id.bnav_rg_bottombar_new_continue_nav);
        viewFindViewById2.getClass();
        this.f29120t = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.f34645j.findViewById(C4662R.id.bnav_rg_bmbar_arrive_time_in_3tab);
        viewFindViewById3.getClass();
        this.f29121u = (TextView) viewFindViewById3;
        m30641Q();
    }

    /* JADX INFO: renamed from: N */
    private final void m30638N() {
        ViewGroup viewGroup = this.f29119s;
        if (viewGroup == null) {
            C15526s.m79949m("continueViewLayout");
            viewGroup = null;
        }
        viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RGNewContinueComponent.m30643a(this.f29191a, view);
            }
        });
        m30639O();
    }

    /* JADX INFO: renamed from: O */
    private final void m30639O() {
        InterfaceC5953a interfaceC5953a = this.f29122v;
        if (interfaceC5953a == null) {
            C6264a c6264a = new C6264a(new Integer[0]);
            this.f29122v = c6264a;
            C5952e.f28160a.m29024a("RGContinueNavi", c6264a);
            return;
        }
        TextView textView = this.f29120t;
        if (textView == null) {
            C15526s.m79949m("mContinueView");
            textView = null;
        }
        interfaceC5953a.mo28981a((View) textView);
        InterfaceC5953a interfaceC5953a2 = this.f29122v;
        interfaceC5953a2.getClass();
        interfaceC5953a2.mo28984a("RGContinueNavi");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P */
    private final void m30640P() {
        if (this.f29124x == null) {
            Context contextMo20774a = ((C5978b) m21129l()).mo20774a();
            ViewGroup viewGroup = this.f29119s;
            if (viewGroup == null) {
                C15526s.m79949m("continueViewLayout");
                viewGroup = null;
            }
            C6139a c6139a = new C6139a(contextMo20774a, viewGroup);
            this.f29124x = c6139a;
            c6139a.f28646p = mo27578J();
        }
        C6139a c6139a2 = this.f29124x;
        if (c6139a2 != null) {
            c6139a2.mo23955g();
        }
    }

    /* JADX INFO: renamed from: Q */
    private final void m30641Q() {
        try {
            TextView textView = null;
            if (this.f28203q == 1) {
                TextView textView2 = this.f29120t;
                if (textView2 == null) {
                    C15526s.m79949m("mContinueView");
                    textView2 = null;
                }
                textView2.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_21dp));
                TextView textView3 = this.f29121u;
                if (textView3 == null) {
                    C15526s.m79949m("mArriveTimeIn3Tab");
                } else {
                    textView = textView3;
                }
                textView.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_17dp));
                return;
            }
            boolean zMo27578J = mo27578J();
            TextView textView4 = this.f29120t;
            if (zMo27578J) {
                if (textView4 == null) {
                    C15526s.m79949m("mContinueView");
                    textView4 = null;
                }
                textView4.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.nsdk_rg_icar_eta_continue_txt_size));
                TextView textView5 = this.f29121u;
                if (textView5 == null) {
                    C15526s.m79949m("mArriveTimeIn3Tab");
                } else {
                    textView = textView5;
                }
                textView.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_18dp));
                return;
            }
            if (textView4 == null) {
                C15526s.m79949m("mContinueView");
                textView4 = null;
            }
            textView4.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_17dp));
            TextView textView6 = this.f29121u;
            if (textView6 == null) {
                C15526s.m79949m("mArriveTimeIn3Tab");
            } else {
                textView = textView6;
            }
            textView.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_15dp));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30643a(RGNewContinueComponent rGNewContinueComponent, View view) {
        rGNewContinueComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewContinueComponent.f22318g, "mContinueView onClick: ");
        }
        Bundle bundle = null;
        C6784b.m34169g0().m34244u().m37273a(false, null);
        TextView textView = rGNewContinueComponent.f29121u;
        if (textView == null) {
            C15526s.m79949m("mArriveTimeIn3Tab");
            textView = null;
        }
        C7411b.m39083r().mo21702a("3.5.j.6", textView.getVisibility() == 0 ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        InterfaceC7030a interfaceC7030aM26210z = ((C5978b) rGNewContinueComponent.m21129l()).m26210z();
        rGNewContinueComponent.f29123w = interfaceC7030aM26210z;
        if (interfaceC7030aM26210z != null) {
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo19948A();
            }
            if (C7050b.m37609q()) {
                bundle = new Bundle();
                bundle.putBoolean(RGFSMTable.FsmParamsKey.IS_NEED_EXECUTE_GLASS_FMS, false);
            }
            interfaceC7030aM26210z.mo37326a(3, 0, 0, bundle);
            RouteGuideFSM.getInstance().setFullViewByUser(false);
        }
        C4505a.m19873a().m19879a(new C4488b("asr_e_c_continue_navi"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    private final void m30646e(boolean z10) {
        if (!z10) {
            m30647f(8);
            ((C5978b) m21129l()).m20786j().m19141e("RGNewEtaComponent").m19123a(ARPMessageType.MSG_TYPE_MODEL_LOAD_PROGRESS).m19126a();
        } else {
            m30647f(0);
            m30641Q();
            ((C5978b) m21129l()).m20786j().m19141e("RGNewEtaComponent").m19123a(NodeType.E_TRAFFIC_UGC).m19126a();
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m30647f(int i10) {
        C4750d<Integer> c4750dM27149h;
        Integer value;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "setContinueViewVisible: " + i10);
        }
        ViewGroup viewGroup = this.f29119s;
        TextView textView = null;
        if (viewGroup == null) {
            C15526s.m79949m("continueViewLayout");
            viewGroup = null;
        }
        viewGroup.setVisibility(i10);
        if (i10 != 0) {
            m30635L();
            TextView textView2 = this.f29121u;
            if (textView2 == null) {
                C15526s.m79949m("mArriveTimeIn3Tab");
            } else {
                textView = textView2;
            }
            textView.setVisibility(8);
            return;
        }
        C5574q c5574q = this.f29125y;
        if (c5574q == null || (c4750dM27149h = c5574q.m27149h()) == null || (value = c4750dM27149h.getValue()) == null || value.intValue() != 1) {
            m30635L();
            TextView textView3 = this.f29121u;
            if (textView3 == null) {
                C15526s.m79949m("mArriveTimeIn3Tab");
            } else {
                textView = textView3;
            }
            textView.setVisibility(0);
            return;
        }
        m30640P();
        TextView textView4 = this.f29121u;
        if (textView4 == null) {
            C15526s.m79949m("mArriveTimeIn3Tab");
        } else {
            textView = textView4;
        }
        textView.setVisibility(8);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m30636M();
        m30638N();
        m30633K();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGNewContinueComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.bn_rg_bottombar_new_ly;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        C1065y<C5440b> c1065yM26891f;
        C5528h c5528h = this.f29126z;
        if (c5528h == null || (c1065yM26891f = c5528h.m26891f()) == null) {
            return;
        }
        c1065yM26891f.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.k
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGNewContinueComponent.m30644a(this.f29189a, (C5440b) obj);
            }
        });
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: s */
    public String[] mo27970s() {
        return new String[]{"bottom_eta_init"};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C6139a c6139a = this.f29124x;
        if (c6139a != null) {
            c6139a.mo23860b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30644a(RGNewContinueComponent rGNewContinueComponent, C5440b c5440b) {
        rGNewContinueComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewContinueComponent.f22318g, "initLiveData: getDestShowLiveData = " + c5440b);
        }
        TextView textView = rGNewContinueComponent.f29121u;
        if (textView == null) {
            C15526s.m79949m("mArriveTimeIn3Tab");
            textView = null;
        }
        textView.setText(c5440b.m26238a());
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1) {
            m30647f(0);
            return null;
        }
        if (iM19143f != 2) {
            return super.mo19154a(c4323a);
        }
        m30647f(8);
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        configuration.getClass();
        super.mo27504a(configuration);
        m30641Q();
        C6139a c6139a = this.f29124x;
        if (c6139a != null) {
            ViewGroup viewGroup = this.f29119s;
            if (viewGroup == null) {
                C15526s.m79949m("continueViewLayout");
                viewGroup = null;
            }
            c6139a.mo23854a(viewGroup, configuration.orientation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30645a(RGNewContinueComponent rGNewContinueComponent, Boolean bool) {
        rGNewContinueComponent.getClass();
        bool.getClass();
        rGNewContinueComponent.m30646e(bool.booleanValue());
    }
}
