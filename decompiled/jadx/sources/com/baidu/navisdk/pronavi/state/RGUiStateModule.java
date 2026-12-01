package com.baidu.navisdk.pronavi.state;

import android.os.Bundle;
import android.os.Message;
import androidx.lifecycle.AbstractC1035j;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.module.pronavi.InterfaceC5234b;
import com.baidu.navisdk.module.pronavi.msg.InterfaceC5259c;
import com.baidu.navisdk.pronavi.state.AbstractC5945b;
import com.baidu.navisdk.uiframe.UiModule;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RGUiStateModule<C extends AbstractC5945b> extends UiModule<C> implements InterfaceC5944a, InterfaceC5234b, InterfaceC5259c, BNMapObserver {
    public RGUiStateModule(C c10) {
        super(c10);
    }

    /* JADX INFO: renamed from: E */
    private boolean m28916E() {
        return getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED);
    }

    /* JADX INFO: renamed from: A */
    public void mo28917A() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onBackground: ");
        }
    }

    /* JADX INFO: renamed from: B */
    public void mo28918B() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onForeground: ");
        }
    }

    /* JADX INFO: renamed from: C */
    public void mo28919C() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onNavPageToBackground: ");
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m28920D() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "sizeChanged!");
        }
        if (!Func.C4671a.f22321a || m28916E()) {
            mo28924c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo25025a(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "receiveMsg: " + message.what + SystemInfoUtil.COMMA + message.arg1 + ", " + message.arg2 + ", " + message.obj);
        }
    }

    @Override // com.baidu.navisdk.module.pronavi.InterfaceC5234b
    /* JADX INFO: renamed from: b */
    public boolean mo24812b(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38120d()) {
            return false;
        }
        enumC7268i.m38122e(this.f22318g, "receiveNaviSubStatus: " + message.what + SystemInfoUtil.COMMA + message.arg1 + ", " + message.arg2 + ", " + message.obj);
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onEnter orgState: " + str + ",destState： " + str2 + SystemInfoUtil.COMMA + bundle);
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo28926d(String str, String str2, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onExit: " + str + ", " + str2 + SystemInfoUtil.COMMA + bundle);
        }
    }

    @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
    public void update(C4543c c4543c, int i10, int i11, Object obj) {
    }

    /* JADX INFO: renamed from: w */
    public final void m28927w() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "background: ");
        }
        if (m28916E()) {
            mo28917A();
        }
    }

    /* JADX INFO: renamed from: x */
    public void mo28928x() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "disposeCutoutSafetyPadding: ");
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m28929y() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "foreground: ");
        }
        if (m28916E()) {
            mo28918B();
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m28930z() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "navPageToBackground: ");
        }
        if (m28916E()) {
            mo28919C();
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo28925c(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onDisableAnimation:" + z10);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
    }

    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
    }

    /* JADX INFO: renamed from: c */
    public void mo28924c() {
    }

    @Override // com.baidu.navisdk.pronavi.state.InterfaceC5944a
    /* JADX INFO: renamed from: a */
    public final void mo28898a(String str, String str2, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "enter --> cur = " + str2 + ", uiHasLoaded = " + m28916E());
        }
        if (!Func.C4671a.f22321a || m28916E()) {
            mo26216c(str, str2, bundle);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m28923b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "disableAnimation:" + z10);
        }
        if (!Func.C4671a.f22321a || m28916E()) {
            mo28925c(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public int[] mo25026a() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m28921a(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "navPageToTop: ");
        }
        if (m28916E()) {
            mo28922b(bundle);
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.InterfaceC5944a
    /* JADX INFO: renamed from: b */
    public final void mo28901b(String str, String str2, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "exit --> cur = " + str2 + ", uiHasLoaded = " + m28916E());
        }
        if (!Func.C4671a.f22321a || m28916E()) {
            mo28926d(str, str2, bundle);
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo28922b(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onNavPageToTop: " + bundle);
        }
    }
}
