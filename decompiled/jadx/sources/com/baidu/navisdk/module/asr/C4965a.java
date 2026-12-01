package com.baidu.navisdk.module.asr;

import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.commute.InterfaceC4681b;
import com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4965a {

    /* JADX INFO: renamed from: a */
    private static C4965a f23799a;

    private C4965a() {
    }

    /* JADX INFO: renamed from: b */
    public static C4965a m22720b() {
        if (f23799a == null) {
            f23799a = new C4965a();
        }
        return f23799a;
    }

    /* JADX INFO: renamed from: a */
    public void m22722a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("XDVoiceBNAsrCommonManager", "setWakeUpEnable() isEnable : " + z10);
        }
        if (C7255b0.m38006t()) {
            C7255b0.m37986a(3, z10);
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("XDVoiceBNAsrCommonManager", "setWakeUpEnable() inNavi");
                return;
            }
            return;
        }
        InterfaceC4705a interfaceC4705aM21158h = C4678c.m21147p().m21158h();
        if (interfaceC4705aM21158h != null && interfaceC4705aM21158h.mo21228u0()) {
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("XDVoiceBNAsrCommonManager", "setWakeUpEnable() inLightNavi");
            }
            interfaceC4705aM21158h.mo21227o(z10);
            return;
        }
        InterfaceC4681b interfaceC4681bM21154d = C4678c.m21147p().m21154d();
        if (interfaceC4681bM21154d != null && interfaceC4681bM21154d.m21170d()) {
            interfaceC4681bM21154d.m21167a(z10);
        }
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("XDVoiceBNAsrCommonManager", "setWakeUpEnable() inOther");
        }
        C4666b.m21055f(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m22721a() {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("XDVoiceBNAsrCommonManager", "cancelPanel() ");
        }
        C4338e.m19198E().m19241d();
    }
}
