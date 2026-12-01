package com.zijun.voicelib.tti;

import bo.InterfaceC2014e;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2041k0;
import p614rp.C18237m;

/* JADX INFO: loaded from: classes5.dex */
public interface ITtiEngine {

    public static final class DefaultImpls {
    }

    static /* synthetic */ Object generate$default(ITtiEngine iTtiEngine, String str, TtiConfig ttiConfig, InterfaceC2014e interfaceC2014e, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: generate");
            return null;
        }
        if ((i10 & 2) != 0) {
            ttiConfig = null;
        }
        return iTtiEngine.generate(str, ttiConfig, interfaceC2014e);
    }

    static /* synthetic */ void generateAsync$default(ITtiEngine iTtiEngine, String str, TtiConfig ttiConfig, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: generateAsync");
            return;
        }
        if ((i10 & 2) != 0) {
            ttiConfig = null;
        }
        iTtiEngine.generateAsync(str, ttiConfig);
    }

    Object generate(String str, int i10, int i11, InterfaceC2014e<? super TtiResult> interfaceC2014e);

    Object generate(String str, TtiConfig ttiConfig, InterfaceC2014e<? super TtiResult> interfaceC2014e);

    void generateAsync(String str, TtiConfig ttiConfig);

    InterfaceC2026d<TtiError> getErrorFlow();

    InterfaceC2026d<TtiResult> getResultFlow();

    InterfaceC2041k0<TtiState> getStateFlow();

    void release();

    void stop();
}
