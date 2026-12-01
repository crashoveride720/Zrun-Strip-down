package com.baidu.navisdk.pronavi.state;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.module.pronavi.InterfaceC5234b;
import com.baidu.navisdk.module.pronavi.msg.InterfaceC5259c;
import com.baidu.navisdk.p159ui.widget.RGRootViewFrameLayout;
import com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame;
import com.baidu.navisdk.pronavi.state.AbstractC5945b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RGUiStateFrame<C extends AbstractC5945b> extends BaseUiFrame<C> implements InterfaceC5944a, InterfaceC5234b, InterfaceC5259c, BNMapObserver {

    /* JADX INFO: renamed from: u */
    protected RGRootViewFrameLayout f28132u;

    public RGUiStateFrame(String str, C c10, View view, boolean z10) {
        super(str, c10, view, z10);
        mo26146s();
    }

    /* JADX INFO: renamed from: A */
    public void m28893A() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "onNavPageToBackground: ");
        }
    }

    /* JADX INFO: renamed from: B */
    public void m28894B() {
    }

    /* JADX INFO: renamed from: C */
    public final void m28895C() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "sizeChanged!");
        }
        m28894B();
        ((RGUiStateModuleGroup) m37914e()).m28937F();
    }

    @Override // com.baidu.navisdk.pronavi.state.InterfaceC5944a
    /* JADX INFO: renamed from: a */
    public final void mo28898a(String str, String str2, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "enter: " + str + SystemInfoUtil.COMMA + str2 + SystemInfoUtil.COMMA + bundle);
        }
        m28902c(str, str2, bundle);
        ((RGUiStateModuleGroup) m37914e()).mo28898a(str, str2, bundle);
    }

    @Override // com.baidu.navisdk.pronavi.state.InterfaceC5944a
    /* JADX INFO: renamed from: b */
    public final void mo28901b(String str, String str2, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "exit: " + str + SystemInfoUtil.COMMA + str2 + SystemInfoUtil.COMMA + bundle);
        }
        m28904d(str, str2, bundle);
        ((RGUiStateModuleGroup) m37914e()).mo28901b(str, str2, bundle);
    }

    /* JADX INFO: renamed from: c */
    public boolean m28903c(Message message) {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void m28904d(String str, String str2, Bundle bundle) {
    }

    @Override // com.baidu.navisdk.uiframe.state.UiStateFrame, com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: h */
    public void mo26143h() {
        super.mo26143h();
    }

    @Override // com.baidu.navisdk.uiframe.state.UiStateFrame, com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: i */
    public void mo26144i() {
        super.mo26144i();
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: j */
    public void mo28905j() {
        super.mo28905j();
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: k */
    public void mo28906k() {
        super.mo28906k();
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: l */
    public void mo28907l() {
        super.mo28907l();
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: m */
    public void mo28908m() {
        super.mo28908m();
    }

    /* JADX INFO: renamed from: s */
    public void mo26146s() {
    }

    /* JADX INFO: renamed from: t */
    public final void m28909t() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "background: ");
        }
        m28913x();
        ((RGUiStateModuleGroup) m37914e()).m28948x();
    }

    /* JADX INFO: renamed from: u */
    public void m28910u() {
        m28914y();
        ((RGUiStateModuleGroup) m37914e()).mo28949y();
    }

    @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
    public void update(C4543c c4543c, int i10, int i11, Object obj) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "update: " + c4543c + ",type:" + i10 + ",event: " + i11 + ", arg:" + obj);
        }
        m28897a(c4543c, i10, i11, obj);
        ((RGUiStateModuleGroup) m37914e()).update(c4543c, i10, i11, obj);
    }

    /* JADX INFO: renamed from: v */
    public final void m28911v() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "foreground: ");
        }
        m28915z();
        ((RGUiStateModuleGroup) m37914e()).m28950z();
    }

    /* JADX INFO: renamed from: w */
    public final void m28912w() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "navPageToBackground: ");
        }
        m28893A();
        ((RGUiStateModuleGroup) m37914e()).m28932A();
    }

    /* JADX INFO: renamed from: x */
    public void m28913x() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "onBackground: ");
        }
    }

    /* JADX INFO: renamed from: y */
    public void m28914y() {
    }

    /* JADX INFO: renamed from: z */
    public void m28915z() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "onForeground: ");
        }
    }

    /* JADX INFO: renamed from: c */
    public void m28902c(String str, String str2, Bundle bundle) {
    }

    @Override // com.baidu.navisdk.module.pronavi.msg.InterfaceC5259c
    /* JADX INFO: renamed from: a */
    public int[] mo25026a() {
        return null;
    }

    @Override // com.baidu.navisdk.module.pronavi.InterfaceC5234b
    /* JADX INFO: renamed from: b */
    public boolean mo24812b(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "receiveNaviSubStatus: " + message);
        }
        m28903c(message);
        ((RGUiStateModuleGroup) m37914e()).mo24812b(message);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m28897a(C4543c c4543c, int i10, int i11, Object obj) {
    }

    @Override // com.baidu.navisdk.module.pronavi.msg.InterfaceC5259c
    /* JADX INFO: renamed from: a */
    public void mo25025a(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "receiveMsg: " + message);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo28899a(boolean z10) {
        ((RGUiStateModuleGroup) m37914e()).mo28947d(z10);
    }

    /* JADX INFO: renamed from: b */
    public void m28900b(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "onNavPageToTop: ");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m28896a(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "navPageToTop: ");
        }
        m28900b(bundle);
        ((RGUiStateModuleGroup) m37914e()).m28938a(bundle);
    }
}
