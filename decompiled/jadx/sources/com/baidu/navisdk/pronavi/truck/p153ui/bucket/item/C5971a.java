package com.baidu.navisdk.pronavi.truck.p153ui.bucket.item;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.subview.widget.RGTruckAvoidanceBGView;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.truck.ui.bucket.item.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5971a extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private View f28190i;

    /* JADX INFO: renamed from: j */
    private RGTruckAvoidanceBGView f28191j;

    /* JADX INFO: renamed from: k */
    private TextView f28192k;

    /* JADX INFO: renamed from: l */
    private int f28193l;

    /* JADX INFO: renamed from: m */
    private int f28194m;

    public C5971a(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        if (this.f28190i == null) {
            View viewM37782a = C7080b.m37782a(context, C4662R.layout.bnav_truck_avoidance_reminder_layout, (ViewGroup) null);
            this.f28190i = viewM37782a;
            this.f28191j = (RGTruckAvoidanceBGView) viewM37782a.findViewById(C4662R.id.circle_background_panel);
            this.f28192k = (TextView) this.f28190i.findViewById(C4662R.id.aboidance_reminder_info);
            this.f28191j.setArcStrockeColor(JarUtils.getResources().getColor(C4662R.color.nsdk_rg_truck_aboidance_info_bg_color));
            this.f28191j.setArcStrokeWidth(JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_3dp));
            this.f28191j.setCircleColor(-1);
            this.f28191j.setTextSize(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_16dp));
            this.f28191j.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_interval_speed_default_text_color));
        }
        m29054d(this.f28193l, this.f28194m);
        return this.f28190i;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        if (C5369b.m25766i().mo21370c() != 3) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGTruckAvoidanceReminderView", "visibility gone: Vehicle not TRUCK");
            }
            return 8;
        }
        if (!C5254j.m24998g().m25007c()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGTruckAvoidanceReminderView", "visibility gone: !hasTruckAvoidanceRemainder");
            }
            return 8;
        }
        if (!BNSettingManager.isAvoidanceReminderVisible()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGTruckAvoidanceReminderView", "visibility gone: !isAvoidanceReminderVisible");
            }
            return 8;
        }
        if (!RouteGuideFSM.getInstance().getCurrentState().equals(RGFSMTable.FsmState.SimpleGuide)) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGTruckAvoidanceReminderView", "visibility gone: NOT SimpleGuide state");
            }
            return 8;
        }
        if (this.f28193l != 0 && this.f28194m != 0) {
            return 0;
        }
        EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
        if (enumC7268i5.m38120d()) {
            enumC7268i5.m38122e("RGTruckAvoidanceReminderView", "visibility gone: data not ready!");
        }
        return 8;
    }

    /* JADX INFO: renamed from: d */
    public void m29054d(int i10, int i11) {
        String str;
        RGTruckAvoidanceBGView rGTruckAvoidanceBGView;
        this.f28193l = i10;
        this.f28194m = i11;
        StringBuilder sb2 = new StringBuilder();
        C7283p0.m38219a(i11, C7283p0.a.EN, sb2);
        if (i10 == 1) {
            sb2.append("处");
            str = "禁行";
        } else if (i10 == 2) {
            str = "限高";
        } else if (i10 != 3) {
            str = i10 != 4 ? "" : "限重";
        } else {
            str = "限宽";
        }
        if (C7283p0.m38228d(str) || this.f28192k == null || (rGTruckAvoidanceBGView = this.f28191j) == null) {
            return;
        }
        rGTruckAvoidanceBGView.setText(str);
        if (i11 <= 0) {
            sb2.setLength(0);
            sb2.append(HttpClient.ENDFLAG);
        }
        this.f28192k.setText(sb2.toString());
    }
}
