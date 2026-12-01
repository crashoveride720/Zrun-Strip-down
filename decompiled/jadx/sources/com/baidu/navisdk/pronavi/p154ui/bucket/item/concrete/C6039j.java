package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.j */
/* JADX INFO: loaded from: classes2.dex */
public class C6039j extends C6007c {
    public C6039j(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, C4662R.drawable.nsdk_drawable_common_ic_avoid_traffic_refresh, "刷新", lifecycleOwner);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public void mo29286a(View view) {
        super.mo29286a(view);
        C7411b.m39083r().m39089b("3.5.l");
        if (C6828x.m34987a().m35151C0()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RefreshRoadBtn", "刷新路线 isInterceptRecalRouteForVdrGuide: ");
                return;
            }
            return;
        }
        InterfaceC7030a interfaceC7030aM26210z = this.f28270a.m26210z();
        if (interfaceC7030aM26210z != null) {
            interfaceC7030aM26210z.mo37346p();
        }
        C6828x.m34987a().m35261c();
    }

    /* JADX INFO: renamed from: b */
    public void m29416b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RefreshRoadBtn", "setEnable: " + z10);
        }
        View view = getView();
        if (view != null) {
            view.setEnabled(z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        if (m29263f()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RefreshRoadBtn", "visibility: isHideControlPanelBtn");
            }
            return 8;
        }
        if (this.f28270a.m29115f0()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RefreshRoadBtn", "visibility: isRoused");
            }
            return 8;
        }
        if (!BNSettingManager.isRefreshButtonVisible()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RefreshRoadBtn", "visibility: not isRefreshButtonVisible");
            }
            return 8;
        }
        if (!EnumC4802b.FUNC_REFRESH.m21675b()) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RefreshRoadBtn", "visibility: not isEnable");
            }
            return 8;
        }
        if (BNRoutePlaner.getInstance().m20332B()) {
            EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
            if (enumC7268i5.m38120d()) {
                enumC7268i5.m38122e("RefreshRoadBtn", "visibility: isCurDriveRouteOnline");
            }
            return 8;
        }
        if (C6784b.m34169g0().m34183M()) {
            EnumC7268i enumC7268i6 = EnumC7268i.PRO_NAV;
            if (enumC7268i6.m38120d()) {
                enumC7268i6.m38122e("RefreshRoadBtn", "visibility: isTrajectoryRestoreGuide");
            }
            return 8;
        }
        if (!m29260b(RGFSMTable.FsmState.BrowseMap) || !BNRouteGuider.getInstance().isCurDriveRouteOnline() || !C7259d0.m38034b(this.f28270a.mo20774a()) || !C5256l.m25012f().m25016c() || JNIGuidanceControl.getInstance().getViaCnt() != 0) {
            EnumC7268i enumC7268i7 = EnumC7268i.PRO_NAV;
            if (enumC7268i7.m38120d()) {
                enumC7268i7.m38122e("RefreshRoadBtn", "visibility gone");
            }
            return 8;
        }
        EnumC7268i enumC7268i8 = EnumC7268i.PRO_NAV;
        if (!enumC7268i8.m38120d()) {
            return 0;
        }
        enumC7268i8.m38122e("RefreshRoadBtn", "visibility: visible");
        return 0;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void loadBucketItem(ViewGroup viewGroup, int i10, Context context) {
        super.loadBucketItem(viewGroup, i10, context);
        m29276w();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.SimpleGuide, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: y */
    public String[] mo29292y() {
        return new String[]{"Refresh"};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public void mo29287a(InterfaceC5953a interfaceC5953a) {
        m29288a(interfaceC5953a, "RGAllStyleResId");
    }
}
