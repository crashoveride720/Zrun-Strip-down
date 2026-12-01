package com.baidu.navisdk.lightnavi;

import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a;
import com.baidu.navisdk.lightnavi.asr.C4832c;
import com.baidu.navisdk.lightnavi.controller.C4834a;
import com.baidu.navisdk.lightnavi.controller.C4835b;
import com.baidu.navisdk.lightnavi.utils.C4851b;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4828a implements InterfaceC4705a {
    @Override // com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a
    /* JADX INFO: renamed from: Z */
    public void mo21222Z() {
        C4851b.m21918a(C4665a.m20958c().m20961b()).m21920b();
    }

    @Override // com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a
    /* JADX INFO: renamed from: a */
    public void mo21223a(boolean z10) {
        C4834a.getInstance().m21765c(z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a
    /* JADX INFO: renamed from: g */
    public void mo21224g(boolean z10) {
        C4832c.m21743b().m21746b(z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a
    /* JADX INFO: renamed from: g0 */
    public void mo21225g0() {
        C4851b.m21918a(C4665a.m20958c().m20961b()).m21919a();
    }

    @Override // com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a
    /* JADX INFO: renamed from: m */
    public void mo21226m(boolean z10) {
        C4835b.m21777c().m21779a(z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a
    /* JADX INFO: renamed from: o */
    public void mo21227o(boolean z10) {
        C4832c.m21743b().m21747c(z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a
    /* JADX INFO: renamed from: u0 */
    public boolean mo21228u0() {
        return C4834a.getInstance().m21771i();
    }

    @Override // com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a
    /* JADX INFO: renamed from: y */
    public boolean mo21229y() {
        return C4835b.m21777c().m21780a();
    }
}
