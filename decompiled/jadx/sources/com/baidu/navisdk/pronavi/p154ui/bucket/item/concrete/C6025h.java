package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.h */
/* JADX INFO: loaded from: classes2.dex */
public class C6025h extends C6007c {

    /* JADX INFO: renamed from: n */
    private boolean f28365n;

    public C6025h(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, C4662R.drawable.bn_ic_rg_setting, C4662R.string.nsdk_string_rg_alert_setting, lifecycleOwner);
        this.f28365n = true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public void mo29286a(View view) {
        super.mo29286a(view);
        if (C7086h.m37839a()) {
            return;
        }
        if (C6784b.m34169g0().m34171A()) {
            this.f28270a.m20786j().m19141e("RGSettingPageComponent").m19123a(10005).m19124a((Object) 1).m19126a();
            C7411b.m39083r().mo21702a("3.7", "1");
        } else {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviSettingBtn", "onClicked: not hasCalcRouteOk");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m29380b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviSettingBtn", "updateBtnState: " + z10);
        }
        this.f28365n = z10;
        refreshVisible();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        if (!C6784b.m34169g0().m34171A()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("NaviSettingBtn", "visibility: not hasCalcRouteOk");
            }
            return 8;
        }
        if (this.f28270a.m29115f0()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("NaviSettingBtn", "visibility: isShowXDPanel");
            }
            return 8;
        }
        if (C6929b0.m36405D().m36456y()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("NaviSettingBtn", "visibility: isYawing");
            }
            return 8;
        }
        if (!BNSettingManager.isSettingButtonVisible()) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("NaviSettingBtn", "visibility: not isSettingButtonVisible");
            }
            return 8;
        }
        EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
        if (enumC7268i5.m38120d()) {
            enumC7268i5.m38122e("NaviSettingBtn", "visibility:" + i10 + SystemInfoUtil.COMMA + this.f28365n + SystemInfoUtil.COMMA + m29258b());
        }
        return (this.f28365n || m29260b(RGFSMTable.FsmState.BrowseMap)) ? 0 : 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void loadBucketItem(ViewGroup viewGroup, int i10, Context context) {
        super.loadBucketItem(viewGroup, i10, context);
        m29276w();
        getView().setTag("bucket_setting_btn");
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: y */
    public String[] mo29292y() {
        return new String[]{"Setting"};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public void mo29287a(InterfaceC5953a interfaceC5953a) {
        m29288a(interfaceC5953a, "RGAllStyleResId");
    }
}
