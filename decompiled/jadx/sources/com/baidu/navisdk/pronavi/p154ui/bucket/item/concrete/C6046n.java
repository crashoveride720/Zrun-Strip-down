package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.international.C5101a;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c;
import com.baidu.navisdk.pronavi.widget.RGImageTextBtn;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.n */
/* JADX INFO: loaded from: classes2.dex */
public class C6046n extends C6007c {
    public C6046n(C5978b c5978b, C6002c c6002c) {
        super(c5978b, c6002c, C4662R.drawable.nsdk_drawable_common_btn_traffic_on, C4662R.string.nsdk_string_its_name, (LifecycleOwner) null);
    }

    /* JADX INFO: renamed from: b */
    private void m29445b(boolean z10) {
        RGImageTextBtn rGImageTextBtnM29291x = m29291x();
        if (rGImageTextBtnM29291x != null) {
            rGImageTextBtnM29291x.setIcon(z10 ? C4662R.drawable.nsdk_drawable_common_btn_traffic_on : C4662R.drawable.nsdk_drawable_common_btn_traffic_off);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public void mo29286a(View view) {
        super.mo29286a(view);
        if (C7086h.m37839a() || C5101a.m23461a(C4665a.m20958c().m20959a())) {
            return;
        }
        if (C5256l.m25012f().f25699b) {
            C5256l.m25012f().f25699b = false;
            C6851a.m35113X1().m35282e(true);
            BNMapController.getInstance().recoveryHighLightRoute();
        }
        if (BNCommSettingManager.getInstance().isRoadCondOnOrOff()) {
            C7411b.m39083r().m39087a("3.5.2", null, "", "1");
            InterfaceC7030a interfaceC7030aM26210z = this.f28270a.m26210z();
            if (interfaceC7030aM26210z != null) {
                interfaceC7030aM26210z.mo37333c(false);
            }
        } else {
            C7411b.m39083r().m39087a("3.5.2", "", null, "1");
            if (C7259d0.m38034b(C4665a.m20958c().m20959a())) {
                InterfaceC7030a interfaceC7030aM26210z2 = this.f28270a.m26210z();
                if (interfaceC7030aM26210z2 != null) {
                    interfaceC7030aM26210z2.mo37333c(true);
                }
            } else {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_its_real_offline));
            }
        }
        m29445b(BNCommSettingManager.getInstance().isRoadCondOnOrOff());
        C6828x.m34987a().m35227a(0L);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        return (BNSettingManager.isRoadConditionButtonVisible() && !m29263f() && !this.f28270a.m29115f0() && m29260b(RGFSMTable.FsmState.BrowseMap, RGFSMTable.FsmState.NearbySearch)) ? 0 : 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void loadBucketItem(ViewGroup viewGroup, int i10, Context context) {
        super.loadBucketItem(viewGroup, i10, context);
        m29445b(BNCommSettingManager.getInstance().isRoadCondOnOrOff());
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        super.onVisibleChange(i10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TrafficBtn", "onVisibleChange: " + i10);
        }
        if (i10 == 0) {
            m29445b(BNCommSettingManager.getInstance().isRoadCondOnOrOff());
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.SimpleGuide, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.ArriveDest};
    }
}
