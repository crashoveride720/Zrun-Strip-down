package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.fullview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7087i;
import com.baidu.navisdk.pronavi.data.p138vm.C5612w;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.jmode.panel.C5701c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.util.C6379b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.map.C7528b;
import com.baidu.nplatform.comapi.map.InterfaceC7545j;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.fullview.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6022b extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private C5612w f28336i;

    /* JADX INFO: renamed from: j */
    private C5548c f28337j;

    /* JADX INFO: renamed from: k */
    private LifecycleOwner f28338k;

    /* JADX INFO: renamed from: l */
    private InterfaceC7545j f28339l;

    /* JADX INFO: renamed from: m */
    private final C7087i f28340m;

    /* JADX INFO: renamed from: n */
    private int f28341n;

    /* JADX INFO: renamed from: o */
    private InterfaceC1017b0 f28342o;

    /* JADX INFO: renamed from: p */
    private InterfaceC1017b0 f28343p;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.fullview.b$a */
    public class a implements InterfaceC1017b0<Integer> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            if (num != null) {
                C6022b.this.f28341n = num.intValue();
            }
            C6022b.this.refreshVisible();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.fullview.b$b */
    public class b implements InterfaceC1017b0<Boolean> {
        public b() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            C6022b.this.refreshVisible();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.fullview.b$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6022b.this.f28340m != null && C6022b.this.f28340m.m37841a()) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("MiniMapWindow", "mMapSwitchlayout.onClick() -> fast click, return!!!");
                    return;
                }
                return;
            }
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("MiniMapWindow", "onClick: " + C6936g.m36525g().m36530a());
            }
            InterfaceC4704l interfaceC4704lM26208x = ((AbstractC6005a) C6022b.this).f28270a.m26208x();
            InterfaceC7030a interfaceC7030aM26210z = ((AbstractC6005a) C6022b.this).f28270a.m26210z();
            if (C6936g.m36525g().m36530a()) {
                C7411b.m39083r().m39087a("3.3", "1", null, null);
                if (interfaceC7030aM26210z != null) {
                    if (interfaceC4704lM26208x != null) {
                        interfaceC4704lM26208x.mo19997e(false);
                    }
                    interfaceC7030aM26210z.mo37326a(3, 0, 0, null);
                    RouteGuideFSM.getInstance().setFullViewByUser(false);
                    C4505a.m19873a().m19879a(new C4488b("asr_e_c_fullview_exit"));
                    return;
                }
                return;
            }
            C7411b.m39083r().m39087a("3.3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            if (interfaceC7030aM26210z != null) {
                boolean zMo37331b = interfaceC7030aM26210z.mo37331b(true);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("MiniMapWindow", "onClick onFullViewAction: " + zMo37331b);
                }
                if (zMo37331b) {
                    RouteGuideFSM.getInstance().setFullViewByUser(true);
                    if (interfaceC4704lM26208x != null) {
                        interfaceC4704lM26208x.mo19997e(true);
                    }
                }
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_fullview"));
            }
        }
    }

    public C6022b(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
        this.f28341n = BNCommSettingManager.getInstance().getIsShowMapSwitch();
        this.f28342o = new a();
        this.f28343p = new b();
        this.f28340m = new C7087i();
        this.f28336i = (C5612w) c5978b.mo25969c(C5612w.class);
        this.f28337j = (C5548c) c5978b.mo25969c(C5548c.class);
        this.f28338k = C6784b.m34169g0().m34231h();
        this.f28336i.m27365h().observe(this.f28338k, this.f28342o);
        this.f28337j.m27093e().observe(this.f28338k, this.f28343p);
    }

    /* JADX INFO: renamed from: d */
    private int m29358d(int i10) {
        return this.f28270a.m26176A().mo26157a("mini_map", C6379b.f29442a.m31115a());
    }

    /* JADX INFO: renamed from: x */
    private boolean m29359x() {
        int isShowMapSwitch = BNCommSettingManager.getInstance().getIsShowMapSwitch();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("MiniMapWindow", "isSettingMiniMap:mapSwitch " + isShowMapSwitch);
        }
        return isShowMapSwitch == 0;
    }

    /* JADX INFO: renamed from: y */
    private void m29360y() {
        removeFromParent();
        InterfaceC7545j interfaceC7545j = this.f28339l;
        if (interfaceC7545j != null) {
            interfaceC7545j.unInit();
            this.f28339l = null;
        }
        setView(null);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        m29360y();
        this.f28339l = C7528b.f36215a.m39937a(context);
        int iM29358d = m29358d(i10);
        ((View) this.f28339l).setLayoutParams(new ViewGroup.MarginLayoutParams(iM29358d, iM29358d));
        return (View) this.f28339l;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: b */
    public int mo28705b(int i10, int i11) {
        if (i10 != 2) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_left);
        }
        return 0;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("MiniMapWindow", "onVisibility: " + this.f28270a.m26197m());
        }
        if (C6828x.m34987a().f32543A) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("MiniMapWindow", "visibility: mIsForceSwitchPanelShow");
            }
            return 8;
        }
        if (this.f28341n != 0) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("MiniMapWindow", "visibility: is not SettingMiniMap");
            }
            return 8;
        }
        if (m29266i()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("MiniMapWindow", "visibility: isHideRoadConditionMiniMap");
            }
            return 8;
        }
        if (C6929b0.m36405D().m36456y() || C6929b0.m36405D().m36445n() || this.f28270a.m29115f0()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("MiniMapWindow", "showMapSwitchOrRoadBar-> return ! isBrowseState: " + RouteGuideFSM.getInstance().isBrowseState() + ", isEnlargeOrColladaShow:" + C6828x.m34987a().m35354u0() + ", isYawing: " + C6929b0.m36405D().m36456y() + ", isFakeYawing: " + C6929b0.m36405D().m36445n() + ", isRoused: " + this.f28270a.m29115f0());
            }
            return 8;
        }
        if (!C6784b.m34169g0().m34171A()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("MiniMapWindow", "showMapSwitchOrRoadBar: hasCalcRoute not ok");
            }
            return 8;
        }
        if (C6828x.m34987a().m35366y0()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("MiniMapWindow", "visibility:isFuzzyMode ");
            }
            return 8;
        }
        if (C6828x.m34987a().m35184N0()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("MiniMapWindow", "visibility: isVdrFuzzyMode");
            }
            return 8;
        }
        C5701c c5701c = (C5701c) this.f28270a.mo25969c(C5701c.class);
        if (c5701c != null && Boolean.TRUE.equals(c5701c.m27854e().getValue())) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("MiniMapWindow", "getVisibility: isShowJPanelView");
            }
            return 8;
        }
        C5548c c5548c = (C5548c) this.f28270a.mo25969c(C5548c.class);
        if (c5548c == null || !Boolean.TRUE.equals(Boolean.valueOf(c5548c.m27099k()))) {
            return 0;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("MiniMapWindow", "getVisibility: isShowMultiRouteTabView");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public View.OnClickListener getOnClickListener() {
        return new c();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onDestroy() {
        super.onDestroy();
        m29360y();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onRefreshViewStyle(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onRefreshViewStyle(i10);
        View view = getView();
        if (view == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        int iM29358d = m29358d(i10);
        marginLayoutParams.width = iM29358d;
        marginLayoutParams.height = iM29358d;
        view.requestLayout();
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        super.onVisibleChange(i10);
        if (i10 != 8 || m29359x()) {
            return;
        }
        m29360y();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.BrowseMap, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public int mo28703a(int i10, int i11) {
        if (i10 == 2) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_5dp);
        }
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_4dp);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28707c(int i10, int i11) {
        if (this.f28270a.m26182G()) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_12dp);
        }
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
    }
}
