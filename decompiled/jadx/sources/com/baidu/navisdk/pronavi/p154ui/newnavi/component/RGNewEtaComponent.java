package com.baidu.navisdk.pronavi.p154ui.newnavi.component;

import android.R;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4721a;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.model.datastruct.EnumC4915u;
import com.baidu.navisdk.model.datastruct.destrec.C4892h;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.C5440b;
import com.baidu.navisdk.pronavi.data.C5456l;
import com.baidu.navisdk.pronavi.data.model.C5476q;
import com.baidu.navisdk.pronavi.data.p138vm.C5528h;
import com.baidu.navisdk.pronavi.data.p138vm.C5574q;
import com.baidu.navisdk.pronavi.data.p138vm.C5612w;
import com.baidu.navisdk.pronavi.logic.service.parkrec.C5863a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.p154ui.newnavi.bottom.RGNewNaviEtaView;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.platform.comapi.map.NodeType;
import com.umeng.analytics.pro.C11807bt;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNewEtaComponent extends RGUiComponent<C5978b> implements InterfaceC4721a {

    /* JADX INFO: renamed from: A */
    private View f29128A;

    /* JADX INFO: renamed from: B */
    private ImageView f29129B;

    /* JADX INFO: renamed from: s */
    private RGNewNaviEtaView f29130s;

    /* JADX INFO: renamed from: t */
    private RelativeLayout f29131t;

    /* JADX INFO: renamed from: u */
    private View f29132u;

    /* JADX INFO: renamed from: v */
    private TextView f29133v;

    /* JADX INFO: renamed from: w */
    private TextView f29134w;

    /* JADX INFO: renamed from: x */
    private View f29135x;

    /* JADX INFO: renamed from: y */
    private boolean f29136y;

    /* JADX INFO: renamed from: z */
    private View f29137z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNewEtaComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f29136y = true;
    }

    /* JADX INFO: renamed from: K */
    private final int m30649K() {
        if (mo27578J() && this.f28203q == 2) {
            return 0;
        }
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_1dp);
    }

    /* JADX INFO: renamed from: L */
    private final int m30651L() {
        if (mo27578J() && this.f28203q == 2) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M */
    private final void m30652M() {
        View view = this.f34646k;
        this.f29137z = view != null ? view.findViewById(C4662R.id.bn_rg_bottombar_new_ly) : null;
        View view2 = this.f34646k;
        this.f29128A = view2 != null ? view2.findViewById(C4662R.id.bn_rg_bottombar_new_ly_shadow) : null;
        View view3 = this.f34646k;
        this.f29131t = view3 != null ? (RelativeLayout) view3.findViewById(C4662R.id.bnav_rg_new_eta_container) : null;
        View view4 = this.f34646k;
        this.f29129B = view4 != null ? (ImageView) view4.findViewById(C4662R.id.bn_rg_bottombar_new_guide) : null;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f22318g;
            StringBuilder sb2 = new StringBuilder("initView bottombar width = ");
            View view5 = this.f34646k;
            sb2.append(view5 != null ? Integer.valueOf(view5.getWidth()) : null);
            sb2.append(' ');
            enumC7268i.m38122e(str, sb2.toString());
        }
        if (enumC7268i.m38120d()) {
            String str2 = this.f22318g;
            StringBuilder sb3 = new StringBuilder("initView etaContainerView width = ");
            RelativeLayout relativeLayout = this.f29131t;
            sb3.append(relativeLayout != null ? Integer.valueOf(relativeLayout.getWidth()) : null);
            sb3.append(' ');
            enumC7268i.m38122e(str2, sb3.toString());
        }
        if (this.f29130s == null) {
            View view6 = this.f34646k;
            RGNewNaviEtaView rGNewNaviEtaView = view6 != null ? (RGNewNaviEtaView) view6.findViewById(C4662R.id.bn_rg_bottombar_new_eta_view) : null;
            this.f29130s = rGNewNaviEtaView;
            rGNewNaviEtaView.getClass();
            rGNewNaviEtaView.setMIsPort(((C5978b) m21129l()).m26186K());
            RGNewNaviEtaView rGNewNaviEtaView2 = this.f29130s;
            rGNewNaviEtaView2.getClass();
            rGNewNaviEtaView2.setMIsICar(mo27578J());
            RGNewNaviEtaView rGNewNaviEtaView3 = this.f29130s;
            rGNewNaviEtaView3.getClass();
            rGNewNaviEtaView3.initView();
            m30656O();
        }
        RGNewNaviEtaView rGNewNaviEtaView4 = this.f29130s;
        if (rGNewNaviEtaView4 != null) {
            if (this.f29132u == null) {
                this.f29132u = rGNewNaviEtaView4.findViewById(C4662R.id.bnav_rg_new_rec_parking_ll);
                this.f29133v = (TextView) rGNewNaviEtaView4.findViewById(C4662R.id.bnav_rg_new_rec_parking_tip);
                this.f29134w = (TextView) rGNewNaviEtaView4.findViewById(C4662R.id.bnav_rg_new_rec_parking_location);
            }
            if (this.f29135x == null) {
                this.f29135x = rGNewNaviEtaView4.findViewById(C4662R.id.bnav_rg_new_eta_time_ll);
            }
        }
        View view7 = this.f34646k;
        if (view7 != null) {
            view7.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view8) {
                    RGNewEtaComponent.m30664a(this.f29209a, view8);
                }
            });
        }
        m30654N();
        m30660Q();
        m30658P();
        ((C5978b) m21129l()).m20786j().m19141e("RGUI").m19123a(10002).m19132b(C11807bt.f67097e, "bottom_eta_init").m19126a();
        if (enumC7268i.m38120d()) {
            String str3 = this.f22318g;
            StringBuilder sb4 = new StringBuilder("initView done bottombar width = ");
            View view8 = this.f34646k;
            sb4.append(view8 != null ? Integer.valueOf(view8.getWidth()) : null);
            sb4.append(' ');
            enumC7268i.m38122e(str3, sb4.toString());
        }
        if (enumC7268i.m38120d()) {
            String str4 = this.f22318g;
            StringBuilder sb5 = new StringBuilder("initView done etaContainerView width = ");
            RelativeLayout relativeLayout2 = this.f29131t;
            sb5.append(relativeLayout2 != null ? Integer.valueOf(relativeLayout2.getWidth()) : null);
            sb5.append(' ');
            enumC7268i.m38122e(str4, sb5.toString());
        }
    }

    /* JADX INFO: renamed from: N */
    private final void m30654N() {
        if (this.f29131t == null) {
            return;
        }
        if (mo27578J() && this.f28203q == 2) {
            C7080b.m37787a(this.f29131t, R.color.transparent);
        } else {
            C7080b.m37787a(this.f29131t, C4662R.drawable.bn_rg_bottom_eta_bg);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    private final void m30656O() {
        RGNewNaviEtaView rGNewNaviEtaView = this.f29130s;
        if (rGNewNaviEtaView != null) {
            C5528h c5528h = (C5528h) ((C5978b) m21129l()).mo25969c(C5528h.class);
            rGNewNaviEtaView.m30558a(c5528h != null ? c5528h.m26894i() : 0);
        }
    }

    /* JADX INFO: renamed from: P */
    private final void m30658P() {
        RelativeLayout relativeLayout;
        if (mo27578J() && (relativeLayout = this.f29131t) != null) {
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = m30649K();
            }
            relativeLayout.requestLayout();
        }
    }

    /* JADX INFO: renamed from: Q */
    private final void m30660Q() {
        if (mo27578J()) {
            View view = this.f29137z;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = m30651L();
                    marginLayoutParams.rightMargin = m30651L();
                }
                view.requestLayout();
            }
            View view2 = this.f29128A;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.leftMargin = m30651L();
                    marginLayoutParams2.rightMargin = m30651L();
                }
                view2.requestLayout();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    private final void m30672c(String str) {
        TextView textView = this.f29134w;
        if (textView != null) {
            textView.setText(str);
        }
        m30674g(((C5978b) m21129l()).mo26199o());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    private final void m30673f(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateBgView:  " + i10 + ", isICar:" + mo27578J() + ", isPortrait:" + ((C5978b) m21129l()).m26186K());
        }
        if (i10 == 3) {
            C7080b.m37787a(this.f29137z, C4662R.drawable.bn_rg_bottom_bar_bg);
            C7080b.m37787a(this.f29128A, C4662R.drawable.bn_rg_bottom_bar_shadow_bg);
            return;
        }
        if (((C5978b) m21129l()).m26186K()) {
            C7080b.m37787a(this.f29137z, C4662R.drawable.bn_rg_bottom_bar_bg);
        } else {
            boolean zMo27578J = mo27578J();
            View view = this.f29137z;
            if (zMo27578J) {
                C7080b.m37787a(view, C4662R.drawable.nsdk_rg_icar_bottom_eta_bg);
            } else {
                C7080b.m37787a(view, C4662R.drawable.bn_rg_bottom_bar_land_bg);
            }
        }
        if (!mo27578J() || ((C5978b) m21129l()).m26186K()) {
            C7080b.m37787a(this.f29128A, C4662R.drawable.bn_rg_bottom_bar_noeta_shadow_bg);
        } else {
            C7080b.m37787a(this.f29128A, C4662R.drawable.transparent);
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m30674g(int i10) {
        if (i10 == 1) {
            TextView textView = this.f29133v;
            if (textView != null) {
                textView.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_20dp));
            }
            TextView textView2 = this.f29134w;
            if (textView2 != null) {
                textView2.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_20dp));
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        TextView textView3 = this.f29133v;
        if (textView3 != null) {
            textView3.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_17dp));
        }
        TextView textView4 = this.f29134w;
        if (textView4 != null) {
            textView4.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_17dp));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        Integer value;
        EnumC4915u value2;
        C4750d<EnumC4915u> c4750dM27146e;
        C4749c<Integer> c4749cM27365h;
        configuration.getClass();
        super.mo27504a(configuration);
        boolean zM21273g = C7050b.m37602j().m21273g(((C5978b) m21129l()).m26186K());
        ViewGroup viewGroup = this.f34645j;
        if (zM21273g) {
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        } else if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        RGNewNaviEtaView rGNewNaviEtaView = this.f29130s;
        if (rGNewNaviEtaView != null) {
            rGNewNaviEtaView.m30559a(((C5978b) m21129l()).m29094P(), configuration.orientation);
        }
        m30656O();
        m30674g(configuration.orientation);
        C5528h c5528h = (C5528h) ((C5978b) this.f22320i).mo25969c(C5528h.class);
        if (c5528h != null) {
            c5528h.m26897l();
        }
        C5612w c5612w = (C5612w) ((C5978b) m21129l()).mo25969c(C5612w.class);
        if (c5612w == null || (c4749cM27365h = c5612w.m27365h()) == null || (value = c4749cM27365h.getValue()) == null) {
            value = 1;
        }
        m30673f(value.intValue());
        m30654N();
        m30660Q();
        m30658P();
        C5574q c5574q = (C5574q) ((C5978b) m21129l()).mo25969c(C5574q.class);
        if (c5574q == null || (c4750dM27146e = c5574q.m27146e()) == null || (value2 = c4750dM27146e.getValue()) == null) {
            value2 = EnumC4915u.BOTTOM;
        }
        value2.getClass();
        m30663a(value2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (this.f34646k == null) {
            this.f34646k = C7080b.m37783a(((C5978b) m21129l()).mo20774a(), C4662R.layout.nsdk_layout_rg_bottombar_new_navi, null, false);
        }
        View view2 = this.f34646k;
        view2.getClass();
        return view2;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m30652M();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        this.f29136y = true;
        RGNewNaviEtaView rGNewNaviEtaView = this.f29130s;
        if (rGNewNaviEtaView != null) {
            rGNewNaviEtaView.m30563c();
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGNewEtaComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        super.mo27552r();
        C5528h c5528h = (C5528h) ((C5978b) this.f22320i).mo25969c(C5528h.class);
        if (c5528h != null) {
            c5528h.m26891f().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.n
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewEtaComponent.m30666a(this.f29195a, (C5440b) obj);
                }
            });
            c5528h.m26896k().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.o
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewEtaComponent.m30667a(this.f29197a, (C5456l) obj);
                }
            });
            c5528h.m26895j().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.p
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewEtaComponent.m30669a(this.f29199a, (Boolean) obj);
                }
            });
            c5528h.m26890e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.q
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewEtaComponent.m30671b(this.f29201a, (Boolean) obj);
                }
            });
        }
        C5612w c5612w = (C5612w) ((C5978b) m21129l()).mo25969c(C5612w.class);
        if (c5612w != null) {
            c5612w.m27365h().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.r
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewEtaComponent.m30670a(this.f29203a, (Integer) obj);
                }
            });
        }
        C5476q c5476q = (C5476q) ((C5978b) this.f22320i).m25968b(C5476q.class);
        if (c5476q != null) {
            c5476q.m26581g().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.s
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewEtaComponent.m30668a(this.f29205a, (C5863a) obj);
                }
            });
        }
        C5574q c5574q = (C5574q) ((C5978b) m21129l()).mo25969c(C5574q.class);
        if (c5574q != null) {
            c5574q.m27146e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.t
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewEtaComponent.m30665a(this.f29207a, (EnumC4915u) obj);
                }
            });
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        m30656O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m30671b(RGNewEtaComponent rGNewEtaComponent, Boolean bool) {
        rGNewEtaComponent.getClass();
        rGNewEtaComponent.m30656O();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        int dimensionPixelSize;
        ViewGroup viewGroup = view != null ? (ViewGroup) view.findViewById(C4662R.id.bn_rg_bottombar_container) : null;
        this.f34645j = viewGroup;
        if (viewGroup == null) {
            return viewGroup;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams != null) {
            if (i10 == 1) {
                dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_bar_new_height);
            } else if (mo27578J()) {
                dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_eta_height);
            } else {
                dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_bar_new_height_land);
            }
            layoutParams.height = dimensionPixelSize;
        }
        return this.f34645j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30666a(RGNewEtaComponent rGNewEtaComponent, C5440b c5440b) {
        rGNewEtaComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewEtaComponent.f22318g, "initLiveData: getDestShowLiveData = " + c5440b);
        }
        RGNewNaviEtaView rGNewNaviEtaView = rGNewEtaComponent.f29130s;
        if (rGNewNaviEtaView != null) {
            rGNewNaviEtaView.m30560a(c5440b);
        }
        if (enumC7268i.m38120d()) {
            String str = rGNewEtaComponent.f22318g;
            StringBuilder sb2 = new StringBuilder("updateDestinationEtaInfo bottombar width = ");
            View view = rGNewEtaComponent.f34646k;
            sb2.append(view != null ? Integer.valueOf(view.getWidth()) : null);
            sb2.append(' ');
            enumC7268i.m38122e(str, sb2.toString());
        }
        if (enumC7268i.m38120d()) {
            String str2 = rGNewEtaComponent.f22318g;
            StringBuilder sb3 = new StringBuilder("updateDestinationEtaInfo etaContainerView width = ");
            RelativeLayout relativeLayout = rGNewEtaComponent.f29131t;
            sb3.append(relativeLayout != null ? Integer.valueOf(relativeLayout.getWidth()) : null);
            sb3.append(' ');
            enumC7268i.m38122e(str2, sb3.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30667a(RGNewEtaComponent rGNewEtaComponent, C5456l c5456l) {
        rGNewEtaComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewEtaComponent.f22318g, "initLiveData: getViaShowLiveData = " + c5456l);
        }
        RGNewNaviEtaView rGNewNaviEtaView = rGNewEtaComponent.f29130s;
        if (rGNewNaviEtaView != null) {
            rGNewNaviEtaView.m30561a(c5456l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30669a(RGNewEtaComponent rGNewEtaComponent, Boolean bool) {
        rGNewEtaComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewEtaComponent.f22318g, "initLiveData: getRemoveViaPointInfoModel = " + bool);
        }
        RGNewNaviEtaView rGNewNaviEtaView = rGNewEtaComponent.f29130s;
        if (rGNewNaviEtaView != null) {
            bool.getClass();
            rGNewNaviEtaView.m30562b(bool.booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30670a(RGNewEtaComponent rGNewEtaComponent, Integer num) {
        rGNewEtaComponent.getClass();
        num.getClass();
        rGNewEtaComponent.m30673f(num.intValue());
        rGNewEtaComponent.m30660Q();
        rGNewEtaComponent.m30658P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30668a(RGNewEtaComponent rGNewEtaComponent, C5863a c5863a) {
        String strM22302c;
        rGNewEtaComponent.getClass();
        if (c5863a != null) {
            if (c5863a.m28560d()) {
                C4892h c4892hM28558b = c5863a.m28558b();
                if (c4892hM28558b == null || (strM22302c = c4892hM28558b.m22302c()) == null || strM22302c.length() <= 0) {
                    return;
                }
                if (rGNewEtaComponent.f29136y) {
                    C7411b.m39083r().m39087a("38.0.21.1471", null, null, null);
                } else {
                    C7411b.m39083r().m39087a("38.0.21.1472", null, null, null);
                }
                rGNewEtaComponent.f29136y = false;
                rGNewEtaComponent.m30672c(strM22302c);
                View view = rGNewEtaComponent.f29132u;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = rGNewEtaComponent.f29135x;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(8);
                return;
            }
            View view3 = rGNewEtaComponent.f29132u;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = rGNewEtaComponent.f29135x;
            if (view4 == null) {
                return;
            }
            view4.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30665a(RGNewEtaComponent rGNewEtaComponent, EnumC4915u enumC4915u) {
        rGNewEtaComponent.getClass();
        enumC4915u.getClass();
        rGNewEtaComponent.m30663a(enumC4915u);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case ARPMessageType.MSG_TYPE_MODEL_LOAD_PROGRESS /* 6001 */:
                RGNewNaviEtaView rGNewNaviEtaView = this.f29130s;
                if (rGNewNaviEtaView != null) {
                    rGNewNaviEtaView.setVisibility(0);
                }
                return null;
            case NodeType.E_TRAFFIC_UGC /* 6002 */:
                RGNewNaviEtaView rGNewNaviEtaView2 = this.f29130s;
                if (rGNewNaviEtaView2 != null) {
                    rGNewNaviEtaView2.setVisibility(4);
                }
                return null;
            case 6003:
            default:
                return super.mo19154a(c4323a);
            case 6004:
                String strM19140d = c4323a.m19140d("paramA");
                if (strM19140d != null) {
                    m30672c(strM19140d);
                }
                View view = this.f29132u;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = this.f29135x;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                return null;
            case 6005:
                View view3 = this.f29132u;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                View view4 = this.f29135x;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                return null;
            case 6006:
                return C4330h.m19157a().m19164b("resultA", this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30664a(RGNewEtaComponent rGNewEtaComponent, View view) {
        rGNewEtaComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewEtaComponent.f22318g, "onClick: ");
        }
        if (BNSettingManager.isBottomBarOpen()) {
            if (C15526s.m79938b(RGFSMTable.FsmState.DynamicLayer, RouteGuideFSM.getInstance().getTopState())) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
            }
            ((C5978b) rGNewEtaComponent.m21129l()).m20786j().m19141e("RGNewBottomComponent").m19123a(5005).m19126a();
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo19987b0();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m30663a(EnumC4915u enumC4915u) {
        ImageView imageView = this.f29129B;
        if (imageView != null) {
            if (((C5978b) this.f22320i).m26182G()) {
                imageView.setVisibility(8);
                return;
            }
            imageView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (this.f28203q == 2) {
                if (layoutParams != null) {
                    layoutParams.width = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_24dp);
                }
                if (enumC4915u == EnumC4915u.BOTTOM) {
                    C7080b.m37789a(imageView, C4662R.drawable.bn_rg_bottombar_guide_up_land);
                    return;
                } else {
                    C7080b.m37789a(imageView, C4662R.drawable.bn_rg_bottombar_guide_down_land);
                    return;
                }
            }
            if (layoutParams != null) {
                layoutParams.width = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_28dp);
            }
            if (enumC4915u == EnumC4915u.BOTTOM) {
                C7080b.m37789a(imageView, C4662R.drawable.bn_rg_bottombar_guide_up_ori);
            } else {
                C7080b.m37789a(imageView, C4662R.drawable.bn_rg_bottombar_guide_down_ori);
            }
        }
    }
}
