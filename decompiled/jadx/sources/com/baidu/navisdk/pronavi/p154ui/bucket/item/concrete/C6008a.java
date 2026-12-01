package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4667c;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6008a extends C6007c {

    /* JADX INFO: renamed from: n */
    private boolean f28289n;

    /* JADX INFO: renamed from: o */
    C4667c.e f28290o;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.a$a */
    public class a implements C4667c.e {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.a$a$a, reason: collision with other inner class name */
        public class C21525a extends C4667c.a {
            public C21525a() {
            }

            @Override // com.baidu.navisdk.framework.C4667c.a
            /* JADX INFO: renamed from: a */
            public boolean mo21101a(C4667c.e eVar, int i10, Object obj) {
                C6008a.this.refreshVisible();
                return true;
            }
        }

        public a() {
        }

        @Override // com.baidu.navisdk.framework.C4667c.e
        /* JADX INFO: renamed from: a */
        public C4667c.c mo21114a() {
            C4667c.c cVar = new C4667c.c(C6008a.this.f28290o);
            C21525a c21525a = new C21525a();
            cVar.m21113b((Integer) 17, (C4667c.a) c21525a).m21113b((Integer) 18, (C4667c.a) c21525a).m21109a((Integer) 11, (C4667c.a) c21525a).m21109a((Integer) 16, (C4667c.a) c21525a).m21109a((Integer) 15, (C4667c.a) c21525a);
            return cVar;
        }
    }

    public C6008a(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, C4662R.drawable.bnav_drawable_navi_to_commute_btn, "熟路模式", lifecycleOwner);
        this.f28289n = false;
        m29294A();
    }

    /* JADX INFO: renamed from: A */
    private void m29294A() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CommuteBtn", "initRGMsgStateObserver: ");
        }
        this.f28290o = new a();
        C4667c.m21096b().m21098a(this.f28290o);
    }

    /* JADX INFO: renamed from: B */
    private boolean m29295B() {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        return (c4927f != null && c4927f.m22511h() == 2) || (c4927f != null && c4927f.m22511h() == 1);
    }

    /* JADX INFO: renamed from: C */
    private void m29296C() {
        int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
        boolean zJudgeRouteInfoAllReady = JNIGuidanceControl.getInstance().judgeRouteInfoAllReady(selectRouteIdx);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CommuteBtn", "onToCommuteBtnClick,curRouteIdx：" + selectRouteIdx + "，isReady:" + zJudgeRouteInfoAllReady);
        }
        if (!zJudgeRouteInfoAllReady) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "模式切换失败，请稍后再试");
            return;
        }
        int iNaviSwitchingCalcRoute = BNRouteGuider.getInstance().naviSwitchingCalcRoute(2);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CommuteBtn", "onToCommuteBtnClick,witchActionRet:" + iNaviSwitchingCalcRoute);
        }
        if (iNaviSwitchingCalcRoute > 0) {
            C6784b.m34169g0().m34215b(4, false);
        } else {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "模式切换失败，请稍后再试");
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public void mo29286a(View view) {
        BNSettingManager.putBoolean(SettingParams.Key.EVER_SHOW_RG_MOSS_RED_POINT, true);
        if (C7086h.m37839a()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("CommuteBtn", "mProNavi2CommuteGuideLayout,fastDoubleClick");
                return;
            }
            return;
        }
        if (C6929b0.m36405D().m36444m()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("CommuteBtn", "mProNavi2CommuteGuideLayout,CarFree");
                return;
            }
            return;
        }
        if (C6929b0.m36405D().m36451t()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("CommuteBtn", "mProNavi2CommuteGuideLayout,isReRoutePlaning");
                return;
            }
            return;
        }
        if (!C6929b0.m36405D().m36456y()) {
            C7411b.m39083r().m39089b("3.v.8.1");
            m29296C();
        } else {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("CommuteBtn", "onClicked: isYawing");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m29298b(boolean z10) {
        this.f28289n = z10;
        refreshVisible();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CommuteBtn", "getVisibility: " + i10);
        }
        int i11 = 8;
        if (i10 != 1) {
            return 8;
        }
        if (!C4820j.m21710e()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("CommuteBtn", "getVisibility: not for map");
            }
            return 8;
        }
        if (this.f28270a.m26178C() != 1) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("CommuteBtn", "getVisibility: " + this.f28270a.m26178C());
            }
            return 8;
        }
        if (this.f28270a.m29115f0()) {
            return 8;
        }
        if (C6929b0.m36405D().m36444m()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("CommuteBtn", "getVisibility: is car logo free ");
            }
            return 8;
        }
        if (!C7259d0.m38034b(this.f28270a.mo20774a())) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("CommuteBtn", "getVisibility: not network");
            }
            return 8;
        }
        if (!C6929b0.m36405D().m36456y() && !C6929b0.m36405D().m36451t()) {
            if (BNSettingManager.getLightCommutePreferMode() == 1) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("CommuteBtn", "isForceShow: force moss");
                }
                return 0;
            }
            if (BNRoutePlaner.getInstance().m20332B()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("CommuteBtn", "visibility: isCurDriveRouteOnline");
                }
                return 8;
            }
            boolean zM29295B = m29295B();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("CommuteBtn", "getVisibility isHitCommute: " + zM29295B);
            }
            if (zM29295B && BNSettingManager.canShowCommuteEntrance()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("CommuteBtn", "getVisibility: + canShowCommuteEntrance");
                }
                return 0;
            }
            String strM26197m = this.f28270a.m26197m();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("CommuteBtn", "getVisibility currentState:" + strM26197m);
            }
            if (RGFSMTable.FsmState.SimpleGuide.equals(strM26197m)) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("CommuteBtn", "getVisibility isAllowShow: " + this.f28289n + ", " + BNSettingManager.canShowCommuteEntrance());
                }
                if (this.f28289n && BNSettingManager.canShowCommuteEntrance()) {
                    i11 = 0;
                }
                m29297a(i11, false);
                return i11;
            }
            if (RGFSMTable.FsmState.BrowseMap.equals(strM26197m)) {
                i11 = zM29295B ? 0 : 8;
                m29297a(i11, true);
            }
        }
        return i11;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: g */
    public boolean mo29264g() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c, com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onDestroy() {
        super.onDestroy();
        C4667c.m21096b().m21100b(this.f28290o);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CommuteBtn", "onDestroy: ");
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.ArriveDest, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer};
    }

    /* JADX INFO: renamed from: a */
    private void m29297a(int i10, boolean z10) {
        View view = getView();
        if ((view != null ? view.getVisibility() : 8) != i10) {
            C7411b.m39083r().m39087a("3.v.8", i10 == 0 ? "0" : "1", z10 ? "0" : "1", null);
        }
    }
}
