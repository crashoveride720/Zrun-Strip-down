package com.zijun.voicelib.iflytek.asr;

import bo.InterfaceC2014e;
import co.C2524c;
import com.iflytek.sparkchain.core.rtasr.RTASR;
import com.iflytek.sparkchain.core.rtasr.RTASRCallbacks;
import com.zijun.voicelib.asr.AsrConfig;
import com.zijun.voicelib.asr.AsrError;
import com.zijun.voicelib.asr.AsrResult;
import com.zijun.voicelib.asr.AsrState;
import com.zijun.voicelib.asr.IAsrEngine;
import java.util.Locale;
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
import p467lq.C15836a;
import p614rp.C18248r0;
import p687vo.C19636y;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class SparkChainRtAsrEngine implements IAsrEngine {
    private final String TAG;
    private final InterfaceC2057v<AsrError> _errorFlow;
    private final InterfaceC2057v<AsrResult> _resultFlow;
    private final InterfaceC2058w<AsrState> _stateFlow;
    private StringBuilder accumulatedText;
    private AsrConfig currentConfig;
    private final InterfaceC2026d<AsrError> errorFlow;
    private final InterfaceC2026d<AsrResult> resultFlow;
    private final String rtAsrApiKey;
    private RTASR rtasr;
    private final SparkChainRtAsrEngine$rtasrCallbacks$1 rtasrCallbacks;
    private final InterfaceC2041k0<AsrState> stateFlow;

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.asr.SparkChainRtAsrEngine$stop$2 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.asr.SparkChainRtAsrEngine$stop$2", m71961f = "SparkChainRtAsrEngine.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C123002 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C123002(InterfaceC2014e<? super C123002> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SparkChainRtAsrEngine.this.new C123002(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C123002) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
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
                RTASR rtasr = SparkChainRtAsrEngine.this.rtasr;
                if (rtasr != null) {
                    C13431b.m71958e(rtasr.stop());
                }
                C15836a.f84054a.m80962q(SparkChainRtAsrEngine.this.TAG).mo80953a("RTASR stopped", new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(SparkChainRtAsrEngine.this.TAG).mo80955c(e10, "RTASR stop exception", new Object[0]);
            }
            SparkChainRtAsrEngine.this._stateFlow.setValue(AsrState.IDLE);
            return C20221e0.f100007a;
        }
    }

    /* JADX WARN: Type inference failed for: r12v9, types: [com.zijun.voicelib.iflytek.asr.SparkChainRtAsrEngine$rtasrCallbacks$1] */
    public SparkChainRtAsrEngine(String str) {
        str.getClass();
        this.rtAsrApiKey = str;
        this.TAG = "SparkChainRtAsrEngine";
        this.currentConfig = new AsrConfig(null, null, null, 0, 0, false, false, null, 255, null);
        this.accumulatedText = new StringBuilder();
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
        this.rtasrCallbacks = new RTASRCallbacks() { // from class: com.zijun.voicelib.iflytek.asr.SparkChainRtAsrEngine$rtasrCallbacks$1
            @Override // com.iflytek.sparkchain.core.rtasr.RTASRCallbacks
            public void onError(RTASR.RtAsrError rtAsrError, Object obj) {
                if (rtAsrError == null) {
                    return;
                }
                C15836a.f84054a.m80962q(this.this$0.TAG).mo80954b("onError: code=" + rtAsrError.getCode() + ", msg=" + rtAsrError.getErrMsg() + ", sid=" + rtAsrError.getSid(), new Object[0]);
                this.this$0._stateFlow.setValue(AsrState.ERROR);
                InterfaceC2057v interfaceC2057v = this.this$0._errorFlow;
                int code = rtAsrError.getCode();
                String errMsg = rtAsrError.getErrMsg();
                if (errMsg == null) {
                    errMsg = "Unknown RTASR error";
                }
                interfaceC2057v.mo8667b(new AsrError(code, errMsg, rtAsrError.getSid()));
            }

            @Override // com.iflytek.sparkchain.core.rtasr.RTASRCallbacks
            public void onResult(RTASR.RtAsrResult rtAsrResult, Object obj) {
                String src;
                String dst;
                if (rtAsrResult == null) {
                    return;
                }
                String data = rtAsrResult.getData();
                String str2 = data == null ? "" : data;
                int status = rtAsrResult.getStatus();
                String sid = rtAsrResult.getSid();
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q(this.this$0.TAG).mo80953a("onResult: status=" + status + ", text=" + str2 + ", sid=" + sid, new Object[0]);
                if (status == 0) {
                    RTASR.RtTransResult transResult = rtAsrResult.getTransResult();
                    String str3 = (transResult == null || (dst = transResult.getDst()) == null) ? "" : dst;
                    String str4 = (transResult == null || (src = transResult.getSrc()) == null) ? "" : src;
                    aVar.m80962q(this.this$0.TAG).mo80953a("Translation result: src=" + str4 + ", dst=" + str3, new Object[0]);
                    if (str3.length() > 0) {
                        this.this$0._resultFlow.mo8667b(new AsrResult(str4, false, false, sid, str3, true));
                        return;
                    }
                    return;
                }
                if (status == 1) {
                    this.this$0._resultFlow.mo8667b(new AsrResult(str2, true, false, sid, null, false, 48, null));
                    return;
                }
                if (status == 2) {
                    if (str2.length() > 0) {
                        this.this$0._resultFlow.mo8667b(new AsrResult(str2, false, true, sid, null, false, 48, null));
                        this.this$0.accumulatedText.append(str2);
                        return;
                    }
                    return;
                }
                if (status != 3) {
                    return;
                }
                if (str2.length() > 0) {
                    this.this$0._resultFlow.mo8667b(new AsrResult(str2, false, true, sid, null, false, 48, null));
                    this.this$0.accumulatedText.append(str2);
                }
                aVar.m80962q(this.this$0.TAG).mo80953a("RTASR session ended, accumulated: " + ((Object) this.this$0.accumulatedText), new Object[0]);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:66:0x00c1 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0085, code lost:
    
        if (r1.equals("vi") == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008c, code lost:
    
        if (r1.equals("ru") == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0093, code lost:
    
        if (r1.equals("ko") == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009a, code lost:
    
        if (r1.equals("ja") == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a1, code lost:
    
        if (r1.equals("fr") == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a8, code lost:
    
        if (r1.equals("es") == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00af, code lost:
    
        if (r1.equals("en") == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b6, code lost:
    
        if (r1.equals("cn") == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bf, code lost:
    
        if (r1.equals("cn_cantonese") == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00c2, code lost:
    
        r12 = r12.toLowerCase(r0);
        r12.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00c9, code lost:
    
        return r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String mapLanguage(String str) {
        String str2;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -718207936:
                break;
            case 3179:
                break;
            case 3241:
                break;
            case 3246:
                break;
            case 3276:
                break;
            case 3383:
                break;
            case 3428:
                break;
            case 3651:
                break;
            case 3763:
                break;
            case 96599618:
                if (lowerCase.equals("en-us")) {
                    return "en";
                }
                return "cn";
            case 96647668:
                if (lowerCase.equals(AsrConfig.LANGUAGE_ENGLISH)) {
                    return "en";
                }
                return "cn";
            case 96748077:
                if (lowerCase.equals("es-es")) {
                    return "es";
                }
                return "cn";
            case 97641837:
                if (lowerCase.equals("fr-fr")) {
                    return "fr";
                }
                return "cn";
            case 100829596:
                if (lowerCase.equals("ja-jp")) {
                    return "ja";
                }
                return "cn";
            case 102170224:
                if (lowerCase.equals("ko-kr")) {
                    return "ko";
                }
                return "cn";
            case 108813837:
                if (lowerCase.equals("ru-ru")) {
                    return "ru";
                }
                return "cn";
            case 112150546:
                if (lowerCase.equals("vi-vn")) {
                    return "vi";
                }
                return "cn";
            case 115814250:
                str2 = "zh-cn";
                lowerCase.equals(str2);
                return "cn";
            case 115862300:
                str2 = AsrConfig.LANGUAGE_CHINESE;
                lowerCase.equals(str2);
                return "cn";
            default:
                return "cn";
        }
    }

    @Override // com.zijun.voicelib.asr.IAsrEngine
    public void cancel() {
        try {
            RTASR rtasr = this.rtasr;
            if (rtasr != null) {
                rtasr.stop();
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
        this.rtasr = null;
        C19636y.m94008q(this.accumulatedText);
        this._stateFlow.setValue(AsrState.IDLE);
    }

    @Override // com.zijun.voicelib.asr.IAsrEngine
    public Object start(AsrConfig asrConfig, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM97842g = C20842g.m97842g(C20834e1.m97804b(), new C122992(asrConfig, null), interfaceC2014e);
        return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
    }

    @Override // com.zijun.voicelib.asr.IAsrEngine
    public Object stop(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM97842g = C20842g.m97842g(C20834e1.m97804b(), new C123002(null), interfaceC2014e);
        return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
    }

    @Override // com.zijun.voicelib.asr.IAsrEngine
    public void writeAudioData(byte[] bArr) {
        bArr.getClass();
        AsrState value = this._stateFlow.getValue();
        AsrState asrState = AsrState.LISTENING;
        if (value != asrState && value != AsrState.PROCESSING) {
            C15836a.f84054a.m80962q(this.TAG).mo80959n("writeAudioData 被忽略: 当前状态=" + value + ", 数据大小=" + bArr.length, new Object[0]);
            return;
        }
        try {
            RTASR rtasr = this.rtasr;
            if (rtasr != null) {
                rtasr.write(bArr);
            }
            if (value == asrState) {
                this._stateFlow.setValue(AsrState.PROCESSING);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.TAG).mo80955c(e10, "writeAudioData exception", new Object[0]);
            InterfaceC2057v<AsrError> interfaceC2057v = this._errorFlow;
            String message = e10.getMessage();
            if (message == null) {
                message = "Write audio data failed";
            }
            interfaceC2057v.mo8667b(new AsrError(2002, message, null, 4, null));
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.asr.SparkChainRtAsrEngine$start$2 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.asr.SparkChainRtAsrEngine$start$2", m71961f = "SparkChainRtAsrEngine.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C122992 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Object>, Object> {
        final /* synthetic */ AsrConfig $config;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122992(AsrConfig asrConfig, InterfaceC2014e<? super C122992> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$config = asrConfig;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SparkChainRtAsrEngine.this.new C122992(this.$config, interfaceC2014e);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<Object> interfaceC2014e) {
            return ((C122992) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String targetLanguage;
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            SparkChainRtAsrEngine sparkChainRtAsrEngine = SparkChainRtAsrEngine.this;
            AsrConfig asrConfig = this.$config;
            if (asrConfig == null) {
                asrConfig = new AsrConfig(null, null, null, 0, 0, false, false, null, 255, null);
            }
            sparkChainRtAsrEngine.currentConfig = asrConfig;
            SparkChainRtAsrEngine.this._stateFlow.setValue(AsrState.STARTING);
            C19636y.m94008q(SparkChainRtAsrEngine.this.accumulatedText);
            try {
                SparkChainRtAsrEngine sparkChainRtAsrEngine2 = SparkChainRtAsrEngine.this;
                String strMapLanguage = sparkChainRtAsrEngine2.mapLanguage(sparkChainRtAsrEngine2.currentConfig.getLanguage());
                SparkChainRtAsrEngine sparkChainRtAsrEngine3 = SparkChainRtAsrEngine.this;
                RTASR rtasr = new RTASR(sparkChainRtAsrEngine3.rtAsrApiKey);
                SparkChainRtAsrEngine sparkChainRtAsrEngine4 = SparkChainRtAsrEngine.this;
                rtasr.lang(strMapLanguage);
                rtasr.punc(sparkChainRtAsrEngine4.currentConfig.getEnablePunctuation() ? "1" : "0");
                if (C15526s.m79938b(strMapLanguage, "cn") || C15526s.m79938b(strMapLanguage, "en")) {
                    rtasr.engLangType(1);
                }
                if (sparkChainRtAsrEngine4.currentConfig.getEnableTranslation() && (targetLanguage = sparkChainRtAsrEngine4.currentConfig.getTargetLanguage()) != null && targetLanguage.length() != 0) {
                    String targetLanguage2 = sparkChainRtAsrEngine4.currentConfig.getTargetLanguage();
                    targetLanguage2.getClass();
                    String strMapLanguage2 = sparkChainRtAsrEngine4.mapLanguage(targetLanguage2);
                    C15836a.f84054a.m80962q(sparkChainRtAsrEngine4.TAG).mo80953a("启用翻译: targetLang=" + strMapLanguage2, new Object[0]);
                    rtasr.transType("normal");
                    rtasr.transStrategy(1);
                    rtasr.targetLang(strMapLanguage2);
                }
                rtasr.vadMdn(2);
                rtasr.registerCallbacks(sparkChainRtAsrEngine4.rtasrCallbacks);
                sparkChainRtAsrEngine3.rtasr = rtasr;
                RTASR rtasr2 = SparkChainRtAsrEngine.this.rtasr;
                int iStart = rtasr2 != null ? rtasr2.start(null) : -1;
                SparkChainRtAsrEngine sparkChainRtAsrEngine5 = SparkChainRtAsrEngine.this;
                if (iStart == 0) {
                    sparkChainRtAsrEngine5._stateFlow.setValue(AsrState.LISTENING);
                    C15836a.f84054a.m80962q(SparkChainRtAsrEngine.this.TAG).mo80953a("RTASR started successfully", new Object[0]);
                    return C20221e0.f100007a;
                }
                sparkChainRtAsrEngine5._stateFlow.setValue(AsrState.ERROR);
                return C13431b.m71954a(SparkChainRtAsrEngine.this._errorFlow.mo8667b(new AsrError(2001, "RTASR start failed with code: " + iStart, null, 4, null)));
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(SparkChainRtAsrEngine.this.TAG).mo80955c(e10, "RTASR start exception", new Object[0]);
                SparkChainRtAsrEngine.this._stateFlow.setValue(AsrState.ERROR);
                InterfaceC2057v interfaceC2057v = SparkChainRtAsrEngine.this._errorFlow;
                String message = e10.getMessage();
                if (message == null) {
                    message = "RTASR start failed";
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
