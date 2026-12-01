package com.zijun.voicelib.asr;

import bo.InterfaceC2014e;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2041k0;
import p614rp.C18237m;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes5.dex */
public interface IAsrEngine {

    public static final class DefaultImpls {
    }

    static /* synthetic */ Object start$default(IAsrEngine iAsrEngine, AsrConfig asrConfig, InterfaceC2014e interfaceC2014e, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: start");
            return null;
        }
        if ((i10 & 1) != 0) {
            asrConfig = null;
        }
        return iAsrEngine.start(asrConfig, interfaceC2014e);
    }

    void cancel();

    InterfaceC2026d<AsrError> getErrorFlow();

    InterfaceC2026d<AsrResult> getResultFlow();

    InterfaceC2041k0<AsrState> getStateFlow();

    void release();

    Object start(AsrConfig asrConfig, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    Object stop(InterfaceC2014e<? super C20221e0> interfaceC2014e);

    void writeAudioData(byte[] bArr);
}
