package com.baidu.navisdk.pronavi.state;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import androidx.lifecycle.AbstractC1035j;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.module.pronavi.InterfaceC5234b;
import com.baidu.navisdk.module.pronavi.msg.InterfaceC5259c;
import com.baidu.navisdk.pronavi.state.AbstractC5945b;
import com.baidu.navisdk.uiframe.UiModule;
import com.baidu.navisdk.uiframe.state.UiStateModuleGroup;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RGUiStateModuleGroup<C extends AbstractC5945b> extends UiStateModuleGroup implements InterfaceC5944a, InterfaceC5234b, InterfaceC5259c, BNMapObserver {
    public RGUiStateModuleGroup(C c10) {
        super(c10);
    }

    /* JADX INFO: renamed from: G */
    private boolean m28931G() {
        return getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED);
    }

    /* JADX INFO: renamed from: A */
    public final void m28932A() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "navPageToBackground: ");
        }
        if (m28931G()) {
            m28936E();
            for (UiModule uiModule : this.f34652q.values()) {
                if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                    if (uiModule instanceof RGUiStateModule) {
                        ((RGUiStateModule) uiModule).m28930z();
                    } else if (uiModule instanceof RGUiStateModuleGroup) {
                        ((RGUiStateModuleGroup) uiModule).m28932A();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public void m28933B() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onBackground: ");
        }
    }

    /* JADX INFO: renamed from: C */
    public void m28934C() {
    }

    /* JADX INFO: renamed from: D */
    public void m28935D() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onForeground: ");
        }
    }

    /* JADX INFO: renamed from: E */
    public void m28936E() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onNavPageToBackground: ");
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m28937F() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "sizeChanged!");
        }
        if (!Func.C4671a.f22321a || m28931G()) {
            m28942c();
            for (UiModule uiModule : this.f34652q.values()) {
                if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                    if (uiModule instanceof RGUiStateModule) {
                        ((RGUiStateModule) uiModule).m28920D();
                    } else if (uiModule instanceof RGUiStateModuleGroup) {
                        ((RGUiStateModuleGroup) uiModule).m28937F();
                    }
                }
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.InterfaceC5944a
    /* JADX INFO: renamed from: a */
    public final void mo28898a(String str, String str2, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "enter: " + str + SystemInfoUtil.COMMA + str2 + SystemInfoUtil.COMMA + bundle + ",uiHasLoaded:" + m28931G());
        }
        if (!Func.C4671a.f22321a || m28931G()) {
            mo28943c(str, str2, bundle);
            for (UiModule uiModule : this.f34652q.values()) {
                if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                    if (uiModule instanceof RGUiStateModule) {
                        ((RGUiStateModule) uiModule).mo28898a(str, str2, bundle);
                    } else if (uiModule instanceof RGUiStateModuleGroup) {
                        ((RGUiStateModuleGroup) uiModule).mo28898a(str, str2, bundle);
                    }
                }
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.InterfaceC5944a
    /* JADX INFO: renamed from: b */
    public final void mo28901b(String str, String str2, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "exit: " + str + SystemInfoUtil.COMMA + str2 + SystemInfoUtil.COMMA + bundle + ",uiHasLoaded:" + m28931G());
        }
        if (!Func.C4671a.f22321a || m28931G()) {
            m28946d(str, str2, bundle);
            for (UiModule uiModule : this.f34652q.values()) {
                if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                    if (uiModule instanceof RGUiStateModule) {
                        ((RGUiStateModule) uiModule).mo28901b(str, str2, bundle);
                    } else if (uiModule instanceof RGUiStateModuleGroup) {
                        ((RGUiStateModuleGroup) uiModule).mo28901b(str, str2, bundle);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo28944c(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a(this.f22318g, "onDisableAnimation: " + z10);
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo28947d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onUpdateStyle: " + z10);
        }
        if (m28931G()) {
            for (UiModule uiModule : this.f34652q.values()) {
                if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                    if (uiModule instanceof RGUiStateModule) {
                        ((RGUiStateModule) uiModule).mo27506d(z10);
                    } else if (uiModule instanceof RGUiStateModuleGroup) {
                        ((RGUiStateModuleGroup) uiModule).mo28947d(z10);
                    }
                }
            }
        }
    }

    @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
    public void update(C4543c c4543c, int i10, int i11, Object obj) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "update: " + c4543c + ",type:" + i10 + ",event: " + i11 + ", arg:" + obj);
        }
        if (m28931G()) {
            m28939a(c4543c, i10, i11, obj);
            for (UiModule uiModule : this.f34652q.values()) {
                if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                    if (uiModule instanceof RGUiStateModule) {
                        ((RGUiStateModule) uiModule).update(c4543c, i10, i11, obj);
                    } else if (uiModule instanceof RGUiStateModuleGroup) {
                        ((RGUiStateModuleGroup) uiModule).update(c4543c, i10, i11, obj);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m28948x() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "background: ");
        }
        if (m28931G()) {
            m28933B();
            for (UiModule uiModule : this.f34652q.values()) {
                if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                    if (uiModule instanceof RGUiStateModule) {
                        ((RGUiStateModule) uiModule).m28927w();
                    } else if (uiModule instanceof RGUiStateModuleGroup) {
                        ((RGUiStateModuleGroup) uiModule).m28948x();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public void mo28949y() {
        if (m28931G()) {
            m28934C();
            for (UiModule uiModule : this.f34652q.values()) {
                if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                    if (uiModule instanceof RGUiStateModule) {
                        ((RGUiStateModule) uiModule).mo28928x();
                    } else if (uiModule instanceof RGUiStateModuleGroup) {
                        ((RGUiStateModuleGroup) uiModule).mo28949y();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m28950z() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "foreground: ");
        }
        if (m28931G()) {
            m28935D();
            for (UiModule uiModule : this.f34652q.values()) {
                if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                    if (uiModule instanceof RGUiStateModule) {
                        ((RGUiStateModule) uiModule).m28929y();
                    } else if (uiModule instanceof RGUiStateModuleGroup) {
                        ((RGUiStateModuleGroup) uiModule).m28950z();
                    }
                }
            }
        }
    }

    public RGUiStateModuleGroup(C c10, View view) {
        super(c10, view);
    }

    /* JADX INFO: renamed from: c */
    public void mo28943c(String str, String str2, Bundle bundle) {
    }

    /* JADX INFO: renamed from: c */
    public boolean mo28945c(Message message) {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m28942c() {
    }

    /* JADX INFO: renamed from: d */
    public void m28946d(String str, String str2, Bundle bundle) {
    }

    @Override // com.baidu.navisdk.module.pronavi.msg.InterfaceC5259c
    /* JADX INFO: renamed from: a */
    public int[] mo25026a() {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m28941b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a(this.f22318g, "disableAnimation: " + z10);
        }
        if (!Func.C4671a.f22321a || m28931G()) {
            mo28944c(z10);
            for (UiModule uiModule : this.f34652q.values()) {
                if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                    if (uiModule instanceof RGUiStateModule) {
                        ((RGUiStateModule) uiModule).m28923b(z10);
                    } else if (uiModule instanceof RGUiStateModuleGroup) {
                        ((RGUiStateModuleGroup) uiModule).m28941b(z10);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m28939a(C4543c c4543c, int i10, int i11, Object obj) {
    }

    @Override // com.baidu.navisdk.module.pronavi.msg.InterfaceC5259c
    /* JADX INFO: renamed from: a */
    public void mo25025a(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "receiveMsg: " + message);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m28938a(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "navPageToTop: ");
        }
        if (m28931G()) {
            m28940b(bundle);
            for (UiModule uiModule : this.f34652q.values()) {
                if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                    if (uiModule instanceof RGUiStateModule) {
                        ((RGUiStateModule) uiModule).m28921a(bundle);
                    } else if (uiModule instanceof RGUiStateModuleGroup) {
                        ((RGUiStateModuleGroup) uiModule).m28938a(bundle);
                    }
                }
            }
        }
    }

    @Override // com.baidu.navisdk.module.pronavi.InterfaceC5234b
    /* JADX INFO: renamed from: b */
    public boolean mo24812b(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "receiveNaviSubStatus: " + message + ",uiHasLoaded" + m28931G());
        }
        if (!m28931G()) {
            return false;
        }
        mo28945c(message);
        for (UiModule uiModule : this.f34652q.values()) {
            if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                if (uiModule instanceof RGUiStateModule) {
                    ((RGUiStateModule) uiModule).mo24812b(message);
                } else if (uiModule instanceof RGUiStateModuleGroup) {
                    ((RGUiStateModuleGroup) uiModule).mo24812b(message);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m28940b(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onNavPageToTop: ");
        }
    }
}
