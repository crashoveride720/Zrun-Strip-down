package com.zijun.voicelib.iflytek.tts;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import bo.InterfaceC2014e;
import co.C2524c;
import com.iflytek.sparkchain.core.tts.OnlineTTS;
import com.zijun.voicelib.tts.ITtsEngine;
import com.zijun.voicelib.tts.TtsConfig;
import com.zijun.voicelib.tts.TtsError;
import com.zijun.voicelib.tts.TtsResult;
import com.zijun.voicelib.tts.TtsState;
import com.zijun.voicelib.tts.TtsVoiceMapper;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import p020ap.C1314j;
import p020ap.C1315k;
import p020ap.EnumC1304a;
import p020ap.InterfaceC1311g;
import p020ap.InterfaceC1328x;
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
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class SparkChainTtsEngine implements ITtsEngine {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "SparkChainTtsEngine";
    private final InterfaceC2057v<TtsError> _errorFlow;
    private final InterfaceC2058w<TtsState> _stateFlow;
    private final InterfaceC1311g<TtsResult> audioChannel;
    private final InterfaceC2026d<TtsResult> audioFlow;
    private TtsConfig currentConfig = new TtsConfig(null, 0, 0, 0, 0, 31, null);
    private final InterfaceC2026d<TtsError> errorFlow;
    private final InterfaceC2041k0<TtsState> stateFlow;
    private OnlineTTS tts;
    private final SparkChainTtsEngine$ttsCallbacks$1 ttsCallbacks;
    private final Handler workerHandler;
    private final HandlerThread workerThread;

    public SparkChainTtsEngine() {
        HandlerThread handlerThread = new HandlerThread("TtsWorkerThread");
        handlerThread.start();
        this.workerThread = handlerThread;
        this.workerHandler = new Handler(handlerThread.getLooper());
        InterfaceC1311g<TtsResult> interfaceC1311gM7104b = C1314j.m7104b(Integer.MAX_VALUE, null, null, 6, null);
        this.audioChannel = interfaceC1311gM7104b;
        this.audioFlow = C2030f.m8691E(interfaceC1311gM7104b);
        InterfaceC2057v<TtsError> interfaceC2057vM8675a = C2025c0.m8675a(0, 5, EnumC1304a.DROP_OLDEST);
        this._errorFlow = interfaceC2057vM8675a;
        this.errorFlow = C2030f.m8695a(interfaceC2057vM8675a);
        InterfaceC2058w<TtsState> interfaceC2058wM8759a = C2045m0.m8759a(TtsState.IDLE);
        this._stateFlow = interfaceC2058wM8759a;
        this.stateFlow = C2030f.m8696b(interfaceC2058wM8759a);
        this.ttsCallbacks = new SparkChainTtsEngine$ttsCallbacks$1(this);
    }

    @Override // com.zijun.voicelib.tts.ITtsEngine
    public void clearAudioBuffer() {
        int i10 = 0;
        while (C1315k.m7114j(this.audioChannel.mo7044r())) {
            i10++;
        }
        if (i10 > 0) {
            Log.d(TAG, "clearAudioBuffer drained " + i10 + " stale chunks");
        }
    }

    @Override // com.zijun.voicelib.tts.ITtsEngine
    public InterfaceC2026d<TtsResult> getAudioFlow() {
        return this.audioFlow;
    }

    @Override // com.zijun.voicelib.tts.ITtsEngine
    public InterfaceC2026d<TtsError> getErrorFlow() {
        return this.errorFlow;
    }

    @Override // com.zijun.voicelib.tts.ITtsEngine
    public InterfaceC2041k0<TtsState> getStateFlow() {
        return this.stateFlow;
    }

    @Override // com.zijun.voicelib.tts.ITtsEngine
    public void release() {
        stop();
        this.tts = null;
        InterfaceC1328x.a.m7147a(this.audioChannel, null, 1, null);
        this._stateFlow.setValue(TtsState.IDLE);
        try {
            this.workerThread.quitSafely();
        } catch (Exception unused) {
        }
    }

    @Override // com.zijun.voicelib.tts.ITtsEngine
    public void stop() {
        try {
            OnlineTTS onlineTTS = this.tts;
            if (onlineTTS != null) {
                onlineTTS.stop();
            }
        } catch (Exception unused) {
        }
        this._stateFlow.setValue(TtsState.IDLE);
    }

    @Override // com.zijun.voicelib.tts.ITtsEngine
    public Object synthesize(String str, TtsConfig ttsConfig, String str2, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM97842g = C20842g.m97842g(C20834e1.m97804b(), new C123173(ttsConfig, str2, this, str, null), interfaceC2014e);
        return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.tts.SparkChainTtsEngine$synthesize$3 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.tts.SparkChainTtsEngine$synthesize$3", m71961f = "SparkChainTtsEngine.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C123173 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Object>, Object> {
        final /* synthetic */ TtsConfig $config;
        final /* synthetic */ String $language;
        final /* synthetic */ String $text;
        int label;
        final /* synthetic */ SparkChainTtsEngine this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C123173(TtsConfig ttsConfig, String str, SparkChainTtsEngine sparkChainTtsEngine, String str2, InterfaceC2014e<? super C123173> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$config = ttsConfig;
            this.$language = str;
            this.this$0 = sparkChainTtsEngine;
            this.$text = str2;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new C123173(this.$config, this.$language, this.this$0, this.$text, interfaceC2014e);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<Object> interfaceC2014e) {
            return ((C123173) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            TtsConfig ttsConfig = this.$config;
            TtsConfig ttsConfig2 = ttsConfig == null ? new TtsConfig(null, 0, 0, 0, 0, 31, null) : ttsConfig;
            String str = this.$language;
            if (str != null && !C19614g0.m93923o0(str)) {
                ttsConfig2 = TtsConfig.copy$default(ttsConfig2, TtsVoiceMapper.INSTANCE.getVoiceName(this.$language), 0, 0, 0, 0, 30, null);
            }
            this.this$0.currentConfig = ttsConfig2;
            this.this$0._stateFlow.setValue(TtsState.SYNTHESIZING);
            try {
                if (this.this$0.tts == null) {
                    SparkChainTtsEngine sparkChainTtsEngine = this.this$0;
                    sparkChainTtsEngine.tts = new OnlineTTS(sparkChainTtsEngine.currentConfig.getVoiceName());
                }
                OnlineTTS onlineTTS = this.this$0.tts;
                if (onlineTTS != null) {
                    SparkChainTtsEngine sparkChainTtsEngine2 = this.this$0;
                    onlineTTS.vcn(sparkChainTtsEngine2.currentConfig.getVoiceName());
                    onlineTTS.speed(sparkChainTtsEngine2.currentConfig.getSpeed());
                    onlineTTS.pitch(sparkChainTtsEngine2.currentConfig.getPitch());
                    onlineTTS.volume(sparkChainTtsEngine2.currentConfig.getVolume());
                    onlineTTS.aue("raw");
                    onlineTTS.auf("audio/L16;rate=" + sparkChainTtsEngine2.currentConfig.getSampleRate());
                    onlineTTS.registerCallbacks(sparkChainTtsEngine2.ttsCallbacks);
                }
                OnlineTTS onlineTTS2 = this.this$0.tts;
                if (onlineTTS2 != null) {
                    return C13431b.m71958e(onlineTTS2.aRun(this.$text));
                }
                return null;
            } catch (Exception e10) {
                this.this$0._stateFlow.setValue(TtsState.ERROR);
                InterfaceC2057v interfaceC2057v = this.this$0._errorFlow;
                String message = e10.getMessage();
                if (message == null) {
                    message = "TTS synthesis failed";
                }
                return C13431b.m71954a(interfaceC2057v.mo8667b(new TtsError(4001, message, null, 4, null)));
            }
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super Object> interfaceC2014e) {
            return invoke2(interfaceC20877n0, (InterfaceC2014e<Object>) interfaceC2014e);
        }
    }

    @Override // com.zijun.voicelib.tts.ITtsEngine
    public Object synthesize(String str, TtsConfig ttsConfig, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objSynthesize = synthesize(str, ttsConfig, null, interfaceC2014e);
        return objSynthesize == C2524c.m10689f() ? objSynthesize : C20221e0.f100007a;
    }
}
