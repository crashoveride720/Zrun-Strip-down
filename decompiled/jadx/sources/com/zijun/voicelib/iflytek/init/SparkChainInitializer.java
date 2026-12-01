package com.zijun.voicelib.iflytek.init;

import android.content.Context;
import bo.InterfaceC2014e;
import co.C2524c;
import com.iflytek.sparkchain.core.SparkChain;
import com.iflytek.sparkchain.core.SparkChainConfig;
import com.zijun.voicelib.common.VoiceConfig;
import com.zijun.voicelib.init.IVoiceSdkInitializer;
import com.zijun.voicelib.init.InitState;
import no.InterfaceC16571p;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2041k0;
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
public final class SparkChainInitializer implements IVoiceSdkInitializer {
    private final InterfaceC2058w<InitState> _initStateFlow;
    private final InterfaceC2041k0<InitState> initStateFlow;
    private volatile boolean initialized;

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.init.SparkChainInitializer$initialize$2 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.init.SparkChainInitializer$initialize$2", m71961f = "SparkChainInitializer.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C123012 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Boolean>, Object> {
        final /* synthetic */ VoiceConfig $config;
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C123012(VoiceConfig voiceConfig, Context context, InterfaceC2014e<? super C123012> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$config = voiceConfig;
            this.$context = context;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SparkChainInitializer.this.new C123012(this.$config, this.$context, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super Boolean> interfaceC2014e) {
            return ((C123012) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            SparkChainInitializer.this._initStateFlow.setValue(InitState.INITIALIZING);
            boolean z10 = false;
            try {
                SparkChainConfig sparkChainConfigLogLevel = SparkChainConfig.builder().appID(this.$config.getAppId()).apiKey(this.$config.getApiKey()).apiSecret(this.$config.getApiSecret()).uid(this.$config.getMac()).logLevel(this.$config.getLogLevel());
                String logPath = this.$config.getLogPath();
                if (logPath != null) {
                    sparkChainConfigLogLevel.logPath(logPath);
                }
                int iInit = SparkChain.getInst().init(this.$context.getApplicationContext(), sparkChainConfigLogLevel);
                SparkChainInitializer sparkChainInitializer = SparkChainInitializer.this;
                if (iInit == 0) {
                    sparkChainInitializer.initialized = true;
                    SparkChainInitializer.this._initStateFlow.setValue(InitState.INITIALIZED);
                    z10 = true;
                } else {
                    sparkChainInitializer._initStateFlow.setValue(InitState.ERROR);
                }
            } catch (Throwable unused) {
                SparkChainInitializer.this._initStateFlow.setValue(InitState.ERROR);
            }
            return C13431b.m71954a(z10);
        }
    }

    public SparkChainInitializer() {
        InterfaceC2058w<InitState> interfaceC2058wM8759a = C2045m0.m8759a(InitState.NOT_INITIALIZED);
        this._initStateFlow = interfaceC2058wM8759a;
        this.initStateFlow = C2030f.m8696b(interfaceC2058wM8759a);
    }

    @Override // com.zijun.voicelib.init.IVoiceSdkInitializer
    public InterfaceC2041k0<InitState> getInitStateFlow() {
        return this.initStateFlow;
    }

    @Override // com.zijun.voicelib.init.IVoiceSdkInitializer
    public Object initialize(Context context, VoiceConfig voiceConfig, InterfaceC2014e<? super Boolean> interfaceC2014e) {
        return this.initialized ? C13431b.m71954a(true) : C20842g.m97842g(C20834e1.m97804b(), new C123012(voiceConfig, context, null), interfaceC2014e);
    }

    @Override // com.zijun.voicelib.init.IVoiceSdkInitializer
    public boolean isInitialized() {
        return this.initialized;
    }

    @Override // com.zijun.voicelib.init.IVoiceSdkInitializer
    public void release() {
        if (this.initialized) {
            try {
                SparkChain.getInst().unInit();
            } catch (Throwable unused) {
            }
            this.initialized = false;
            this._initStateFlow.setValue(InitState.NOT_INITIALIZED);
        }
    }
}
