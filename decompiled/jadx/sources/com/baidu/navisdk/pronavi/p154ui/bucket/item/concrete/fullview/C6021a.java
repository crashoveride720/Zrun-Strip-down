package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.fullview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7087i;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c;
import com.baidu.navisdk.pronavi.widget.RGImageTextBtn;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.fullview.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6021a extends C6007c {

    /* JADX INFO: renamed from: n */
    private final C7087i f28335n;

    public C6021a(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, C4662R.drawable.nsdk_drawable_common_ic_fullview_mode, "全览", lifecycleOwner);
        this.f28335n = new C7087i();
    }

    /* JADX INFO: renamed from: A */
    private void m29353A() {
        RGImageTextBtn rGImageTextBtnM29291x = m29291x();
        if (rGImageTextBtnM29291x != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("FullViewBtn", "updateBtnContent: " + C6936g.m36525g().m36530a());
            }
            if (C6936g.m36525g().m36530a()) {
                rGImageTextBtnM29291x.setTextContent("退出全览");
            } else {
                rGImageTextBtnM29291x.setTextContent("全览");
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public void mo29286a(View view) {
        super.mo29286a(view);
        C7087i c7087i = this.f28335n;
        if (c7087i != null && c7087i.m37841a()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("FullViewBtn", "mFullViewModeBtn.onClick() -> fast click, return!!!");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("FullViewBtn", "mFullViewModeBtn.onClick() -> getFullViewState = " + C6936g.m36525g().m36530a());
        }
        if (C6938i.m36542u().m36568l()) {
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("FullViewBtn", "mFullViewModeBtn.onClick() -> isAnyEnlargeRoadMapShowing,return!");
                return;
            }
            return;
        }
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("FullViewBtn", "onClicked: " + C6936g.m36525g().m36530a());
        }
        InterfaceC7030a interfaceC7030aM26210z = this.f28270a.m26210z();
        if (C6936g.m36525g().m36530a()) {
            C7411b.m39083r().m39087a("3.3.1", "1", null, null);
            if (interfaceC7030aM26210z != null) {
                interfaceC7030aM26210z.mo37326a(3, 0, 0, null);
                RouteGuideFSM.getInstance().setFullViewByUser(false);
                if (this.f28270a.m26208x() != null) {
                    this.f28270a.m26208x().mo20006i(false);
                }
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_fullview_exit"));
            }
        } else {
            C7411b.m39083r().m39087a("3.3.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            boolean zMo37331b = interfaceC7030aM26210z != null ? interfaceC7030aM26210z.mo37331b(true) : false;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("FullViewBtn", "onFullViewBtnClicked: " + zMo37331b);
            }
            if (zMo37331b) {
                C6828x.m34987a().m35315l(0);
                RouteGuideFSM.getInstance().setFullViewByUser(true);
                if (this.f28270a.m26208x() != null) {
                    this.f28270a.m26208x().mo20006i(true);
                }
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_fullview"));
            }
        }
        m29353A();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("FullViewBtn", "onVisibility: " + this.f28270a.m26197m());
        }
        if (C6828x.m34987a().f32543A) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("FullViewBtn", "visibility: mIsForceSwitchPanelShow");
            }
            return 8;
        }
        if (m29266i()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("FullViewBtn", "visibility: isHideRoadConditionMiniMap");
            }
            return 8;
        }
        if (C6929b0.m36405D().m36456y() || C6929b0.m36405D().m36445n() || this.f28270a.m29115f0()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("FullViewBtn", "showMapSwitchOrRoadBar-> return ! isBrowseState: " + RouteGuideFSM.getInstance().isBrowseState() + ", isEnlargeOrColladaShow:" + C6828x.m34987a().m35354u0() + ", isYawing: " + C6929b0.m36405D().m36456y() + ", isFakeYawing: " + C6929b0.m36405D().m36445n() + ", isRoused: " + this.f28270a.m29115f0());
            }
            return 8;
        }
        if (!C6784b.m34169g0().m34171A()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("FullViewBtn", "showMapSwitchOrRoadBar: hasCalcRoute not ok");
            }
            return 8;
        }
        if (C6828x.m34987a().m35366y0()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("FullViewBtn", "visibility:isFuzzyMode ");
            }
            return 0;
        }
        if (C6828x.m34987a().m35184N0()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("FullViewBtn", "visibility: isVdrFuzzyMode");
            }
            return 0;
        }
        int iM29093O = this.f28270a.m29093O();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("FullViewBtn", "visibility:mapSwitch " + iM29093O);
        }
        if (iM29093O == 0) {
            return 8;
        }
        m29353A();
        return 0;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void loadBucketItem(ViewGroup viewGroup, int i10, Context context) {
        super.loadBucketItem(viewGroup, i10, context);
        m29353A();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: m */
    public boolean mo29270m() {
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        super.onVisibleChange(i10);
        if (i10 == 0) {
            m29353A();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.BrowseMap, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }
}
