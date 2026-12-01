package com.zijun.voicelib.iflytek.asr;

import bo.InterfaceC2014e;
import co.C2524c;
import com.iflytek.sparkchain.core.asr.ASR;
import com.iflytek.sparkchain.core.asr.AsrCallbacks;
import com.zijun.voicelib.asr.AsrConfig;
import com.zijun.voicelib.asr.AsrError;
import com.zijun.voicelib.asr.AsrResult;
import com.zijun.voicelib.asr.AsrState;
import com.zijun.voicelib.asr.IAsrEngine;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p020ap.EnumC1304a;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class SparkChainAsrEngine implements IAsrEngine {
    private final InterfaceC2057v<AsrError> _errorFlow;
    private final InterfaceC2057v<AsrResult> _resultFlow;
    private final InterfaceC2058w<AsrState> _stateFlow;
    private ASR asr;
    private final SparkChainAsrEngine$asrCallbacks$1 asrCallbacks;
    private AsrConfig currentConfig = new AsrConfig(null, null, null, 0, 0, false, false, null, 255, null);
    private final InterfaceC2026d<AsrError> errorFlow;
    private final InterfaceC2026d<AsrResult> resultFlow;
    private final InterfaceC2041k0<AsrState> stateFlow;

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.asr.SparkChainAsrEngine$stop$2 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.asr.SparkChainAsrEngine$stop$2", m71961f = "SparkChainAsrEngine.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C122982 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C122982(InterfaceC2014e<? super C122982> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SparkChainAsrEngine.this.new C122982(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122982) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                ASR asr = SparkChainAsrEngine.this.asr;
                if (asr != null) {
                    C13431b.m71958e(asr.stop(false));
                }
            } catch (Exception unused) {
            }
            SparkChainAsrEngine.this._stateFlow.setValue(AsrState.IDLE);
            return C20221e0.f100007a;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.zijun.voicelib.iflytek.asr.SparkChainAsrEngine$asrCallbacks$1] */
    public SparkChainAsrEngine() {
        EnumC1304a enumC1304a = EnumC1304a.DROP_OLDEST;
        InterfaceC2057v<AsrResult> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, enumC1304a);
        this._resultFlow = interfaceC2057vM8675a;
        this.resultFlow = C2030f.m8695a(interfaceC2057vM8675a);
        InterfaceC2057v<AsrError> interfaceC2057vM8675a2 = C2025c0.m8675a(0, 5, enumC1304a);
        this._errorFlow = interfaceC2057vM8675a2;
        this.errorFlow = C2030f.m8695a(interfaceC2057vM8675a2);
        InterfaceC2058w<AsrState> interfaceC2058wM8759a = C2045m0.m8759a(AsrState.IDLE);
        this._stateFlow = interfaceC2058wM8759a;
        this.stateFlow = C2030f.m8696b(interfaceC2058wM8759a);
        this.asrCallbacks = new AsrCallbacks() { // from class: com.zijun.voicelib.iflytek.asr.SparkChainAsrEngine$asrCallbacks$1
            @Override // com.iflytek.sparkchain.core.asr.AsrCallbacks
            public void onError(ASR.ASRError aSRError, Object obj) {
                if (aSRError == null) {
                    return;
                }
                this.this$0._stateFlow.setValue(AsrState.ERROR);
                InterfaceC2057v interfaceC2057v = this.this$0._errorFlow;
                int code = aSRError.getCode();
                String errMsg = aSRError.getErrMsg();
                if (errMsg == null) {
                    errMsg = "Unknown ASR error";
                }
                interfaceC2057v.mo8667b(new AsrError(code, errMsg, aSRError.getSid()));
            }

            @Override // com.iflytek.sparkchain.core.asr.AsrCallbacks
            public void onResult(ASR.ASRResult aSRResult, Object obj) {
                if (aSRResult == null) {
                    return;
                }
                String bestMatchText = aSRResult.getBestMatchText();
                if (bestMatchText == null) {
                    bestMatchText = "";
                }
                String str = bestMatchText;
                int status = aSRResult.getStatus();
                boolean z10 = status == 2;
                this.this$0._resultFlow.mo8667b(new AsrResult(str, status < 2, z10, aSRResult.getSid(), null, false, 48, null));
                if (z10) {
                    this.this$0._stateFlow.setValue(AsrState.PROCESSING);
                }
            }
        };
    }

    @Override // com.zijun.voicelib.asr.IAsrEngine
    public void cancel() {
        try {
            ASR asr = this.asr;
            if (asr != null) {
                asr.stop(true);
            }
        } catch (Exception unused) {
        }
        this._stateFlow.setValue(AsrState.STOPPED);
    }

    @Override // com.zijun.voicelib.asr.IAsrEngine
    public InterfaceC2026d<AsrError> getErrorFlow() {
        return this.errorFlow;
    }

    @Override // com.zijun.voicelib.asr.IAsrEngine
    public InterfaceC2026d<AsrResult> getResultFlow() {
        return this.resultFlow;
    }

    @Override // com.zijun.voicelib.asr.IAsrEngine
    public InterfaceC2041k0<AsrState> getStateFlow() {
        return this.stateFlow;
    }

    @Override // com.zijun.voicelib.asr.IAsrEngine
    public void release() {
        cancel();
        this.asr = null;
        this._stateFlow.setValue(AsrState.IDLE);
    }

    @Override // com.zijun.voicelib.asr.IAsrEngine
    public Object start(AsrConfig asrConfig, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM97842g = C20842g.m97842g(C20834e1.m97804b(), new C122972(asrConfig, null), interfaceC2014e);
        return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
    }

    @Override // com.zijun.voicelib.asr.IAsrEngine
    public Object stop(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM97842g = C20842g.m97842g(C20834e1.m97804b(), new C122982(null), interfaceC2014e);
        return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
    }

    @Override // com.zijun.voicelib.asr.IAsrEngine
    public void writeAudioData(byte[] bArr) {
        bArr.getClass();
        AsrState value = this._stateFlow.getValue();
        AsrState asrState = AsrState.LISTENING;
        if (value == asrState || value == AsrState.PROCESSING) {
            try {
                ASR asr = this.asr;
                if (asr != null) {
                    asr.write(bArr);
                }
                if (value == asrState) {
                    this._stateFlow.setValue(AsrState.PROCESSING);
                }
            } catch (Exception e10) {
                InterfaceC2057v<AsrError> interfaceC2057v = this._errorFlow;
                String message = e10.getMessage();
                if (message == null) {
                    message = "Write audio data failed";
                }
                interfaceC2057v.mo8667b(new AsrError(2002, message, null, 4, null));
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.asr.SparkChainAsrEngine$start$2 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.asr.SparkChainAsrEngine$start$2", m71961f = "SparkChainAsrEngine.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C122972 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Object>, Object> {
        final /* synthetic */ AsrConfig $config;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122972(AsrConfig asrConfig, InterfaceC2014e<? super C122972> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$config = asrConfig;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SparkChainAsrEngine.this.new C122972(this.$config, interfaceC2014e);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<Object> interfaceC2014e) {
            return ((C122972) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            SparkChainAsrEngine sparkChainAsrEngine = SparkChainAsrEngine.this;
            AsrConfig asrConfig = this.$config;
            if (asrConfig == null) {
                asrConfig = new AsrConfig(null, null, null, 0, 0, false, false, null, 255, null);
            }
            sparkChainAsrEngine.currentConfig = asrConfig;
            SparkChainAsrEngine.this._stateFlow.setValue(AsrState.STARTING);
            try {
                SparkChainAsrEngine sparkChainAsrEngine2 = SparkChainAsrEngine.this;
                ASR asr = new ASR(sparkChainAsrEngine2.currentConfig.getLanguage(), SparkChainAsrEngine.this.currentConfig.getDomain(), SparkChainAsrEngine.this.currentConfig.getAccent());
                SparkChainAsrEngine sparkChainAsrEngine3 = SparkChainAsrEngine.this;
                asr.registerCallbacks(sparkChainAsrEngine3.asrCallbacks);
                String language = sparkChainAsrEngine3.currentConfig.getLanguage();
                boolean zM79938b = C15526s.m79938b(language, AsrConfig.LANGUAGE_CHINESE);
                boolean zM79938b2 = C15526s.m79938b(language, AsrConfig.LANGUAGE_ENGLISH);
                if (zM79938b || zM79938b2) {
                    asr.vadEos(sparkChainAsrEngine3.currentConfig.getVadEos());
                    asr.ptt(sparkChainAsrEngine3.currentConfig.getEnablePunctuation());
                }
                if (zM79938b) {
                    asr.dwa("wpgs");
                }
                sparkChainAsrEngine2.asr = asr;
                ASR asr2 = SparkChainAsrEngine.this.asr;
                int iStart = asr2 != null ? asr2.start(null) : -1;
                SparkChainAsrEngine sparkChainAsrEngine4 = SparkChainAsrEngine.this;
                if (iStart == 0) {
                    sparkChainAsrEngine4._stateFlow.setValue(AsrState.LISTENING);
                    return C20221e0.f100007a;
                }
                sparkChainAsrEngine4._stateFlow.setValue(AsrState.ERROR);
                return C13431b.m71954a(SparkChainAsrEngine.this._errorFlow.mo8667b(new AsrError(2001, "ASR start failed with code: " + iStart, null, 4, null)));
            } catch (Exception e10) {
                SparkChainAsrEngine.this._stateFlow.setValue(AsrState.ERROR);
                InterfaceC2057v interfaceC2057v = SparkChainAsrEngine.this._errorFlow;
                String message = e10.getMessage();
                if (message == null) {
                    message = "ASR start failed";
                }
                return C13431b.m71954a(interfaceC2057v.mo8667b(new AsrError(2001, message, null, 4, null)));
            }
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super Object> interfaceC2014e) {
            return invoke2(interfaceC20877n0, (InterfaceC2014e<Object>) interfaceC2014e);
        }
    }
}
