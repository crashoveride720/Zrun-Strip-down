package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.module.international.C5101a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.o */
/* JADX INFO: loaded from: classes2.dex */
public class C6047o extends C6007c {
    public C6047o(C5978b c5978b, C6002c c6002c) {
        super(c5978b, c6002c, C4662R.drawable.nsdk_drawable_operate_state_travel_share_btn, "行程分享", (LifecycleOwner) null);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public void mo29286a(View view) {
        super.mo29286a(view);
        C7411b.m39083r().m39089b("3.5.j.3");
        if (C7086h.m37839a() || C5101a.m23461a(this.f28270a.mo20774a())) {
            return;
        }
        C4929a.m22560i().m22571a(C6784b.m34169g0().m34220c(), 0, true);
        C4505a.m19873a().m19879a(new C4488b("asr_e_c_route_share"));
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        if (!EnumC4802b.FUNC_TRAVEL_SHARE.m21675b()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("TravelShareBtn", "visibility: isEnable not");
            }
            return 8;
        }
        if (C5101a.m23462b() || C4666b.m20984V()) {
            return 8;
        }
        if (m29263f()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("TravelShareBtn", "visibility:isHideControlPanelBtn ");
            }
            return 8;
        }
        if (!this.f28270a.m29115f0()) {
            return 0;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("TravelShareBtn", "visibility: isRoused");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: g */
    public boolean mo29264g() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.SimpleGuide, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }
}
