package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.mab;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.pronavi.style.view.C5955a;
import com.baidu.navisdk.pronavi.widget.RGImageTextBtn;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.mab.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6044b extends C6007c {

    /* JADX INFO: renamed from: n */
    private final String f28395n;

    /* JADX INFO: renamed from: o */
    protected int f28396o;

    public AbstractC6044b(C5978b c5978b, C6002c c6002c, int i10, int i11, String str, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, i10, i11, lifecycleOwner);
        this.f28396o = -1;
        this.f28395n = str;
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo29442A();

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public void mo29286a(View view) {
        super.mo29286a(view);
        InterfaceC7030a interfaceC7030aM29261c = m29261c();
        if (interfaceC7030aM29261c == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f28395n, "onClicked: subViewListener == null");
                return;
            }
            return;
        }
        if (C7086h.m37839a()) {
            LogUtil.m37974e(this.f28395n, "mRLBridgeSwitch isFastDoubleClick");
        } else if (!C6828x.m34987a().m35151C0()) {
            mo29443a(interfaceC7030aM29261c);
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f28395n, "mRLBridgeSwitch isInterceptReCalRouteForVdrGuide");
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo29443a(InterfaceC7030a interfaceC7030a);

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f28395n, "getVisibility:  " + this.f28396o);
        }
        if (!BNSettingManager.isMainAuxiliaryOrBridgeEnable()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f28395n, "getVisibility: isMainAuxiliaryOrBridgeEnable");
            }
            return 8;
        }
        if (C6929b0.m36405D().m36456y()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f28395n, "getVisibility: isYawing");
            }
            return 8;
        }
        int i11 = this.f28396o;
        if (i11 != 0 && i11 != -1) {
            if (this.f28270a.m29115f0()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f28395n, "getVisibility: isRoused");
                }
                return 8;
            }
            if (this.f28270a.mo28629Y()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f28395n, "isShowChargeStationList visibility gone: ");
                }
                return 8;
            }
            if (this.f28270a.m29113d0()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f28395n, "isShowParkRecList visibility gone: ");
                }
                return 8;
            }
            if (this.f28270a.m29103Z()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f28395n, "isShowDestRecParkPointView visibility gone: ");
                }
                return 8;
            }
            if (mo29444e(this.f28396o)) {
                return 0;
            }
        }
        return 8;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo29444e(int i10);

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: l */
    public boolean mo29269l() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void loadBucketItem(ViewGroup viewGroup, int i10, Context context) {
        super.loadBucketItem(viewGroup, i10, context);
        if (m29275v()) {
            return;
        }
        mo29442A();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.ArriveDest, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.IndoorPark, RGFSMTable.FsmState.IndoorParkBrowse, RGFSMTable.FsmState.IndoorParkChoose, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.C6007c
    /* JADX INFO: renamed from: a */
    public void mo29287a(InterfaceC5953a interfaceC5953a) {
        RGImageTextBtn rGImageTextBtnM29291x = m29291x();
        if (rGImageTextBtnM29291x == null || interfaceC5953a == null) {
            return;
        }
        interfaceC5953a.mo28983a(rGImageTextBtnM29291x.text);
        interfaceC5953a.mo28981a(rGImageTextBtnM29291x);
        if (this.f28286m == null) {
            this.f28286m = new C5955a();
        }
        this.f28286m.setImageView(rGImageTextBtnM29291x.icon);
        this.f28286m.setStrTextView(rGImageTextBtnM29291x.text);
        interfaceC5953a.mo28985a("RGAllStyleResId", this.f28286m);
    }
}
