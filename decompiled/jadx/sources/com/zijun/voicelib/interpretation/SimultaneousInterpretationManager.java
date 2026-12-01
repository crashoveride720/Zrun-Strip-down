package com.zijun.voicelib.interpretation;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.zijun.voicelib.asr.AsrConfig;
import com.zijun.voicelib.asr.AsrError;
import com.zijun.voicelib.asr.AsrResult;
import com.zijun.voicelib.asr.IAsrEngine;
import com.zijun.voicelib.common.VoiceError;
import com.zijun.voicelib.common.VoiceErrorCode;
import com.zijun.voicelib.player.IAudioPlayer;
import com.zijun.voicelib.player.PlayerError;
import com.zijun.voicelib.tts.ITtsEngine;
import com.zijun.voicelib.tts.TtsConfig;
import com.zijun.voicelib.tts.TtsError;
import com.zijun.voicelib.tts.TtsResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p020ap.EnumC1304a;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20230l;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class SimultaneousInterpretationManager {
    private final int MAX_AUDIO_BUFFER_SIZE;
    private final String TAG;
    private final InterfaceC2057v<InterpretationEvent> _eventFlow;
    private final InterfaceC2058w<InterpretationState> _stateFlow;
    private final IAsrEngine asrEngine;
    private final Object audioLock;
    private final IAudioPlayer audioPlayer;
    private final List<byte[]> collectedAudioChunks;
    private InterpretationConfig config;
    private int currentAudioBufferSize;
    private final InterfaceC2021a0<InterpretationEvent> eventFlow;
    private InterfaceC20820b2 flowCollectionJob;
    private volatile boolean isAudioPlaybackEnabled;
    private final boolean isExternalScope;
    private boolean isPlaying;
    private final InterfaceC20877n0 scope;
    private final InterfaceC2041k0<InterpretationState> stateFlow;
    private final IInterpretationTranslateService translateService;
    private final ITtsEngine ttsEngine;

    /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$cancel$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$cancel$1", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {147}, m71963m = "invokeSuspend")
    public static final class C123191 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C123191(InterfaceC2014e<? super C123191> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SimultaneousInterpretationManager.this.new C123191(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C123191) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                IAudioPlayer iAudioPlayer = SimultaneousInterpretationManager.this.audioPlayer;
                this.label = 1;
                if (iAudioPlayer.stop(this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$collectPlayerCompletion$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {304}, m71963m = "collectPlayerCompletion")
    public static final class C123221 extends AbstractC13433d {
        int label;
        /* synthetic */ Object result;

        public C123221(InterfaceC2014e<? super C123221> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SimultaneousInterpretationManager.this.collectPlayerCompletion(this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$collectPlayerErrors$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {314}, m71963m = "collectPlayerErrors")
    public static final class C123241 extends AbstractC13433d {
        int label;
        /* synthetic */ Object result;

        public C123241(InterfaceC2014e<? super C123241> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SimultaneousInterpretationManager.this.collectPlayerErrors(this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$emitEvent$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$emitEvent$1", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {415}, m71963m = "invokeSuspend")
    public static final class C123281 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ InterpretationEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C123281(InterpretationEvent interpretationEvent, InterfaceC2014e<? super C123281> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$event = interpretationEvent;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SimultaneousInterpretationManager.this.new C123281(this.$event, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C123281) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = SimultaneousInterpretationManager.this._eventFlow;
                InterpretationEvent interpretationEvent = this.$event;
                this.label = 1;
                if (interfaceC2057v.emit(interpretationEvent, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$handleError$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$handleError$1", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {398}, m71963m = "invokeSuspend")
    public static final class C123291 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C123291(InterfaceC2014e<? super C123291> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SimultaneousInterpretationManager.this.new C123291(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C123291) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                IAudioPlayer iAudioPlayer = SimultaneousInterpretationManager.this.audioPlayer;
                this.label = 1;
                if (iAudioPlayer.stop(this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$setAudioPlaybackEnabled$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$setAudioPlaybackEnabled$1", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {178}, m71963m = "invokeSuspend")
    public static final class C123301 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C123301(InterfaceC2014e<? super C123301> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SimultaneousInterpretationManager.this.new C123301(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C123301) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    SimultaneousInterpretationManager.this.ttsEngine.stop();
                    IAudioPlayer iAudioPlayer = SimultaneousInterpretationManager.this.audioPlayer;
                    this.label = 1;
                    if (iAudioPlayer.stop(this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                SimultaneousInterpretationManager.this.isPlaying = false;
                C15836a.f84054a.m80962q(SimultaneousInterpretationManager.this.TAG).mo80953a("已停止 TTS 和音频播放", new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(SimultaneousInterpretationManager.this.TAG).mo80955c(e10, "停止音频播放失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$start$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {93}, m71963m = "start")
    public static final class C123311 extends AbstractC13433d {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C123311(InterfaceC2014e<? super C123311> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SimultaneousInterpretationManager.this.start(this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startFlowCollectors$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startFlowCollectors$1", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C123321 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startFlowCollectors$1$1, reason: invalid class name */
        @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startFlowCollectors$1$1", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {221}, m71963m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
            int label;
            final /* synthetic */ SimultaneousInterpretationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SimultaneousInterpretationManager simultaneousInterpretationManager, InterfaceC2014e<? super AnonymousClass1> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.this$0 = simultaneousInterpretationManager;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new AnonymousClass1(this.this$0, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((AnonymousClass1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.label;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    SimultaneousInterpretationManager simultaneousInterpretationManager = this.this$0;
                    this.label = 1;
                    if (simultaneousInterpretationManager.collectAsrResults(this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startFlowCollectors$1$2, reason: invalid class name */
        @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startFlowCollectors$1$2", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {222}, m71963m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
            int label;
            final /* synthetic */ SimultaneousInterpretationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(SimultaneousInterpretationManager simultaneousInterpretationManager, InterfaceC2014e<? super AnonymousClass2> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.this$0 = simultaneousInterpretationManager;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new AnonymousClass2(this.this$0, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((AnonymousClass2) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.label;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    SimultaneousInterpretationManager simultaneousInterpretationManager = this.this$0;
                    this.label = 1;
                    if (simultaneousInterpretationManager.collectAsrErrors(this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startFlowCollectors$1$3, reason: invalid class name */
        @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startFlowCollectors$1$3", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {223}, m71963m = "invokeSuspend")
        public static final class AnonymousClass3 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
            int label;
            final /* synthetic */ SimultaneousInterpretationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(SimultaneousInterpretationManager simultaneousInterpretationManager, InterfaceC2014e<? super AnonymousClass3> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.this$0 = simultaneousInterpretationManager;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new AnonymousClass3(this.this$0, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((AnonymousClass3) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.label;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    SimultaneousInterpretationManager simultaneousInterpretationManager = this.this$0;
                    this.label = 1;
                    if (simultaneousInterpretationManager.collectTtsResults(this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startFlowCollectors$1$4, reason: invalid class name */
        @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startFlowCollectors$1$4", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {224}, m71963m = "invokeSuspend")
        public static final class AnonymousClass4 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
            int label;
            final /* synthetic */ SimultaneousInterpretationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(SimultaneousInterpretationManager simultaneousInterpretationManager, InterfaceC2014e<? super AnonymousClass4> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.this$0 = simultaneousInterpretationManager;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new AnonymousClass4(this.this$0, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((AnonymousClass4) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.label;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    SimultaneousInterpretationManager simultaneousInterpretationManager = this.this$0;
                    this.label = 1;
                    if (simultaneousInterpretationManager.collectTtsErrors(this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startFlowCollectors$1$5, reason: invalid class name */
        @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startFlowCollectors$1$5", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {225}, m71963m = "invokeSuspend")
        public static final class AnonymousClass5 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
            int label;
            final /* synthetic */ SimultaneousInterpretationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(SimultaneousInterpretationManager simultaneousInterpretationManager, InterfaceC2014e<? super AnonymousClass5> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.this$0 = simultaneousInterpretationManager;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new AnonymousClass5(this.this$0, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((AnonymousClass5) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.label;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    SimultaneousInterpretationManager simultaneousInterpretationManager = this.this$0;
                    this.label = 1;
                    if (simultaneousInterpretationManager.collectPlayerCompletion(this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startFlowCollectors$1$6, reason: invalid class name */
        @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startFlowCollectors$1$6", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {226}, m71963m = "invokeSuspend")
        public static final class AnonymousClass6 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
            int label;
            final /* synthetic */ SimultaneousInterpretationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(SimultaneousInterpretationManager simultaneousInterpretationManager, InterfaceC2014e<? super AnonymousClass6> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.this$0 = simultaneousInterpretationManager;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new AnonymousClass6(this.this$0, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((AnonymousClass6) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.label;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    SimultaneousInterpretationManager simultaneousInterpretationManager = this.this$0;
                    this.label = 1;
                    if (simultaneousInterpretationManager.collectPlayerErrors(this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        public C123321(InterfaceC2014e<? super C123321> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            C123321 c123321 = SimultaneousInterpretationManager.this.new C123321(interfaceC2014e);
            c123321.L$0 = obj;
            return c123321;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C123321) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.L$0;
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C20852i.m97865d(interfaceC20877n0, null, null, new AnonymousClass1(SimultaneousInterpretationManager.this, null), 3, null);
            C20852i.m97865d(interfaceC20877n0, null, null, new AnonymousClass2(SimultaneousInterpretationManager.this, null), 3, null);
            C20852i.m97865d(interfaceC20877n0, null, null, new AnonymousClass3(SimultaneousInterpretationManager.this, null), 3, null);
            C20852i.m97865d(interfaceC20877n0, null, null, new AnonymousClass4(SimultaneousInterpretationManager.this, null), 3, null);
            C20852i.m97865d(interfaceC20877n0, null, null, new AnonymousClass5(SimultaneousInterpretationManager.this, null), 3, null);
            C20852i.m97865d(interfaceC20877n0, null, null, new AnonymousClass6(SimultaneousInterpretationManager.this, null), 3, null);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startTranslation$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startTranslation$1", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {333}, m71963m = "invokeSuspend")
    public static final class C123331 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C123331(String str, InterfaceC2014e<? super C123331> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$text = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SimultaneousInterpretationManager.this.new C123331(this.$text, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C123331) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0063 A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:17:0x005d, B:19:0x0063, B:22:0x0090, B:24:0x0094, B:25:0x00d3, B:26:0x00d8, B:14:0x0056), top: B:36:0x0056 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x0090 A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:17:0x005d, B:19:0x0063, B:22:0x0090, B:24:0x0094, B:25:0x00d3, B:26:0x00d8, B:14:0x0056), top: B:36:0x0056 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0094 A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:17:0x005d, B:19:0x0063, B:22:0x0090, B:24:0x0094, B:25:0x00d3, B:26:0x00d8, B:14:0x0056), top: B:36:0x0056 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x00d3 A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:17:0x005d, B:19:0x0063, B:22:0x0090, B:24:0x0094, B:25:0x00d3, B:26:0x00d8, B:14:0x0056), top: B:36:0x0056 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x00f9  */
        /* JADX WARN: Code duplicated, block: B:32:0x00fb  */
        /* JADX WARN: Instruction removed from duplicated block: B:24:0x0094, please report this as an issue */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C123331 c123331;
            Exception exc;
            String message;
            String str;
            InterpretationTranslateResult interpretationTranslateResult;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                SimultaneousInterpretationManager.this.updateState(new InterpretationState.Translating(this.$text), new InterpretationEvent.TranslationStarted(this.$text));
                try {
                    IInterpretationTranslateService iInterpretationTranslateService = SimultaneousInterpretationManager.this.translateService;
                    String str2 = this.$text;
                    String sourceLanguage = SimultaneousInterpretationManager.this.config.getSourceLanguage();
                    String targetLanguage = SimultaneousInterpretationManager.this.config.getTargetLanguage();
                    this.label = 1;
                    c123331 = this;
                    try {
                        obj = iInterpretationTranslateService.translate(str2, sourceLanguage, targetLanguage, "", c123331);
                        if (obj == objM10689f) {
                            return objM10689f;
                        }
                        interpretationTranslateResult = (InterpretationTranslateResult) obj;
                        if (interpretationTranslateResult instanceof InterpretationTranslateResult.Success) {
                            SimultaneousInterpretationManager.this.updateState(new InterpretationState.Translated(((InterpretationTranslateResult.Success) interpretationTranslateResult).getTranslatedText()), new InterpretationEvent.TranslationCompleted(((InterpretationTranslateResult.Success) interpretationTranslateResult).getTranslatedText()));
                            SimultaneousInterpretationManager.this.startTtsSynthesis(((InterpretationTranslateResult.Success) interpretationTranslateResult).getTranslatedText());
                        } else {
                            if (interpretationTranslateResult instanceof InterpretationTranslateResult.Error) {
                                throw new C20230l();
                            }
                            C15836a.f84054a.m80962q(SimultaneousInterpretationManager.this.TAG).mo80954b("翻译失败: " + ((InterpretationTranslateResult.Error) interpretationTranslateResult).getMessage(), new Object[0]);
                            SimultaneousInterpretationManager.this.handleError(new VoiceError(((InterpretationTranslateResult.Error) interpretationTranslateResult).getCode(), ((InterpretationTranslateResult.Error) interpretationTranslateResult).getMessage(), null, 4, null));
                        }
                    } catch (Exception e10) {
                        e = e10;
                        exc = e;
                        C15836a.f84054a.m80962q(SimultaneousInterpretationManager.this.TAG).mo80955c(exc, "翻译异常", new Object[0]);
                        SimultaneousInterpretationManager simultaneousInterpretationManager = SimultaneousInterpretationManager.this;
                        message = exc.getMessage();
                        if (message == null) {
                            str = "翻译异常";
                        } else {
                            str = message;
                        }
                        simultaneousInterpretationManager.handleError(new VoiceError(3001, str, null, 4, null));
                    }
                } catch (Exception e11) {
                    e = e11;
                    c123331 = this;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                try {
                    C20234p.m95621b(obj);
                    c123331 = this;
                    interpretationTranslateResult = (InterpretationTranslateResult) obj;
                    if (interpretationTranslateResult instanceof InterpretationTranslateResult.Success) {
                        SimultaneousInterpretationManager.this.updateState(new InterpretationState.Translated(((InterpretationTranslateResult.Success) interpretationTranslateResult).getTranslatedText()), new InterpretationEvent.TranslationCompleted(((InterpretationTranslateResult.Success) interpretationTranslateResult).getTranslatedText()));
                        SimultaneousInterpretationManager.this.startTtsSynthesis(((InterpretationTranslateResult.Success) interpretationTranslateResult).getTranslatedText());
                    } else {
                        if (interpretationTranslateResult instanceof InterpretationTranslateResult.Error) {
                            throw new C20230l();
                        }
                        C15836a.f84054a.m80962q(SimultaneousInterpretationManager.this.TAG).mo80954b("翻译失败: " + ((InterpretationTranslateResult.Error) interpretationTranslateResult).getMessage(), new Object[0]);
                        SimultaneousInterpretationManager.this.handleError(new VoiceError(((InterpretationTranslateResult.Error) interpretationTranslateResult).getCode(), ((InterpretationTranslateResult.Error) interpretationTranslateResult).getMessage(), null, 4, null));
                    }
                } catch (Exception e12) {
                    exc = e12;
                    c123331 = this;
                    C15836a.f84054a.m80962q(SimultaneousInterpretationManager.this.TAG).mo80955c(exc, "翻译异常", new Object[0]);
                    SimultaneousInterpretationManager simultaneousInterpretationManager2 = SimultaneousInterpretationManager.this;
                    message = exc.getMessage();
                    if (message == null) {
                        str = "翻译异常";
                    } else {
                        str = message;
                    }
                    simultaneousInterpretationManager2.handleError(new VoiceError(3001, str, null, 4, null));
                }
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startTtsSynthesis$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$startTtsSynthesis$1", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {388}, m71963m = "invokeSuspend")
    public static final class C123341 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ String $text;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C123341(String str, InterfaceC2014e<? super C123341> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$text = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SimultaneousInterpretationManager.this.new C123341(this.$text, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C123341) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    SimultaneousInterpretationManager.this.updateState(new InterpretationState.Synthesizing(this.$text), new InterpretationEvent.SynthesisStarted(this.$text));
                    if (!SimultaneousInterpretationManager.this.isAudioPlaybackEnabled) {
                        C15836a.f84054a.m80962q(SimultaneousInterpretationManager.this.TAG).mo80953a("音频播放已关闭，跳过 TTS 合成（字幕已发送）", new Object[0]);
                        return C20221e0.f100007a;
                    }
                    SimultaneousInterpretationManager.this.isPlaying = false;
                    TtsConfig ttsConfig = new TtsConfig(SimultaneousInterpretationManager.this.config.getTtsVoiceName(), SimultaneousInterpretationManager.this.config.getTtsSpeed(), SimultaneousInterpretationManager.this.config.getTtsPitch(), SimultaneousInterpretationManager.this.config.getTtsVolume(), 0, 16, null);
                    ITtsEngine iTtsEngine = SimultaneousInterpretationManager.this.ttsEngine;
                    String str = this.$text;
                    String targetLanguage = SimultaneousInterpretationManager.this.config.getTargetLanguage();
                    this.L$0 = C13441l.m71974a(ttsConfig);
                    this.label = 1;
                    if (iTtsEngine.synthesize(str, ttsConfig, targetLanguage, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(SimultaneousInterpretationManager.this.TAG).mo80955c(e10, "TTS 合成失败", new Object[0]);
                SimultaneousInterpretationManager simultaneousInterpretationManager = SimultaneousInterpretationManager.this;
                String message = e10.getMessage();
                simultaneousInterpretationManager.handleError(new VoiceError(4001, message == null ? "TTS 合成失败" : message, null, 4, null));
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager$stop$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.interpretation.SimultaneousInterpretationManager", m71961f = "SimultaneousInterpretationManager.kt", m71962l = {115, 117}, m71963m = "stop")
    public static final class C123351 extends AbstractC13433d {
        int label;
        /* synthetic */ Object result;

        public C123351(InterfaceC2014e<? super C123351> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SimultaneousInterpretationManager.this.stop(this);
        }
    }

    public SimultaneousInterpretationManager(IAsrEngine iAsrEngine, ITtsEngine iTtsEngine, IAudioPlayer iAudioPlayer, IInterpretationTranslateService iInterpretationTranslateService, InterfaceC20877n0 interfaceC20877n0) {
        iAsrEngine.getClass();
        iTtsEngine.getClass();
        iAudioPlayer.getClass();
        iInterpretationTranslateService.getClass();
        this.asrEngine = iAsrEngine;
        this.ttsEngine = iTtsEngine;
        this.audioPlayer = iAudioPlayer;
        this.translateService = iInterpretationTranslateService;
        this.TAG = "SimInterpretationMgr";
        this.scope = interfaceC20877n0 == null ? C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97803a())) : interfaceC20877n0;
        this.isExternalScope = interfaceC20877n0 != null;
        InterfaceC2058w<InterpretationState> interfaceC2058wM8759a = C2045m0.m8759a(InterpretationState.Idle.INSTANCE);
        this._stateFlow = interfaceC2058wM8759a;
        this.stateFlow = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2057v<InterpretationEvent> interfaceC2057vM8675a = C2025c0.m8675a(1, 20, EnumC1304a.DROP_OLDEST);
        this._eventFlow = interfaceC2057vM8675a;
        this.eventFlow = C2030f.m8695a(interfaceC2057vM8675a);
        this.config = new InterpretationConfig(null, null, false, false, null, 0, 0, 0, false, 511, null);
        this.isAudioPlaybackEnabled = true;
        this.collectedAudioChunks = new ArrayList();
        this.audioLock = new Object();
        this.MAX_AUDIO_BUFFER_SIZE = BmLocated.ALIGN_RIGHT_BOTTOM;
    }

    private final void clearCollectedAudio() {
        synchronized (this.audioLock) {
            this.collectedAudioChunks.clear();
            this.currentAudioBufferSize = 0;
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object collectAsrErrors(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objMo1397a = this.asrEngine.getErrorFlow().mo1397a(new InterfaceC2028e() { // from class: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager.collectAsrErrors.2
            public final Object emit(AsrError asrError, InterfaceC2014e<? super C20221e0> interfaceC2014e2) {
                SimultaneousInterpretationManager.this.handleError(new VoiceError(asrError.getCode(), asrError.getMessage(), null, 4, null));
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e2) {
                return emit((AsrError) obj, (InterfaceC2014e<? super C20221e0>) interfaceC2014e2);
            }
        }, interfaceC2014e);
        return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object collectAsrResults(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objMo1397a = this.asrEngine.getResultFlow().mo1397a(new InterfaceC2028e() { // from class: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager.collectAsrResults.2
            public final Object emit(AsrResult asrResult, InterfaceC2014e<? super C20221e0> interfaceC2014e2) {
                String translatedText;
                C15836a.f84054a.m80962q(SimultaneousInterpretationManager.this.TAG).mo80953a("ASR result: isPartial=" + asrResult.isPartial() + ", isFinal=" + asrResult.isFinal() + ", isTranslation=" + asrResult.isTranslationResult() + ", text=" + asrResult.getText() + ", translated=" + asrResult.getTranslatedText(), new Object[0]);
                if (asrResult.isTranslationResult() && (translatedText = asrResult.getTranslatedText()) != null && translatedText.length() != 0) {
                    SimultaneousInterpretationManager.this.updateState(new InterpretationState.Translated(asrResult.getTranslatedText()), new InterpretationEvent.TranslationCompleted(asrResult.getTranslatedText()));
                    SimultaneousInterpretationManager.this.startTtsSynthesis(asrResult.getTranslatedText());
                } else if (asrResult.isPartial()) {
                    SimultaneousInterpretationManager.this.updateState(new InterpretationState.Transcribing(asrResult.getText()), new InterpretationEvent.TranscribingPartial(asrResult.getText()));
                } else if (asrResult.isFinal()) {
                    SimultaneousInterpretationManager.this.updateState(new InterpretationState.Transcribed(asrResult.getText(), asrResult.getSid()), new InterpretationEvent.TranscribedSentence(asrResult.getText(), asrResult.getSid()));
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e2) {
                return emit((AsrResult) obj, (InterfaceC2014e<? super C20221e0>) interfaceC2014e2);
            }
        }, interfaceC2014e);
        return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object collectPlayerCompletion(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C123221 c123221;
        if (interfaceC2014e instanceof C123221) {
            c123221 = (C123221) interfaceC2014e;
            int i10 = c123221.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c123221.label = i10 - Integer.MIN_VALUE;
            } else {
                c123221 = new C123221(interfaceC2014e);
            }
        } else {
            c123221 = new C123221(interfaceC2014e);
        }
        Object obj = c123221.result;
        Object objM10689f = C2524c.m10689f();
        int i11 = c123221.label;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            InterfaceC2021a0<C20221e0> completionFlow = this.audioPlayer.getCompletionFlow();
            InterfaceC2028e<? super C20221e0> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager.collectPlayerCompletion.2
                public final Object emit(C20221e0 c20221e0, InterfaceC2014e<? super C20221e0> interfaceC2014e2) {
                    C15836a.f84054a.m80962q(SimultaneousInterpretationManager.this.TAG).mo80953a("AudioPlayer completion", new Object[0]);
                    if (SimultaneousInterpretationManager.this.isPlaying) {
                        SimultaneousInterpretationManager.this.isPlaying = false;
                    }
                    SimultaneousInterpretationManager.this.emitEvent(InterpretationEvent.PlaybackCompleted.INSTANCE);
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e2) {
                    return emit((C20221e0) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e2);
                }
            };
            c123221.label = 1;
            if (completionFlow.mo1397a(interfaceC2028e, c123221) == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
        }
        C19620j0.m93943a();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object collectPlayerErrors(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C123241 c123241;
        if (interfaceC2014e instanceof C123241) {
            c123241 = (C123241) interfaceC2014e;
            int i10 = c123241.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c123241.label = i10 - Integer.MIN_VALUE;
            } else {
                c123241 = new C123241(interfaceC2014e);
            }
        } else {
            c123241 = new C123241(interfaceC2014e);
        }
        Object obj = c123241.result;
        Object objM10689f = C2524c.m10689f();
        int i11 = c123241.label;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            InterfaceC2021a0<PlayerError> errorFlow = this.audioPlayer.getErrorFlow();
            InterfaceC2028e<? super PlayerError> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager.collectPlayerErrors.2
                public final Object emit(PlayerError playerError, InterfaceC2014e<? super C20221e0> interfaceC2014e2) {
                    C15836a.f84054a.m80962q(SimultaneousInterpretationManager.this.TAG).mo80954b("AudioPlayer error: " + playerError.getMessage(), new Object[0]);
                    SimultaneousInterpretationManager.this.isPlaying = false;
                    SimultaneousInterpretationManager.this.handleError(new VoiceError(playerError.getCode(), playerError.getMessage(), null, 4, null));
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e2) {
                    return emit((PlayerError) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e2);
                }
            };
            c123241.label = 1;
            if (errorFlow.mo1397a(interfaceC2028e, c123241) == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
        }
        C19620j0.m93943a();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object collectTtsErrors(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objMo1397a = this.ttsEngine.getErrorFlow().mo1397a(new InterfaceC2028e() { // from class: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager.collectTtsErrors.2
            public final Object emit(TtsError ttsError, InterfaceC2014e<? super C20221e0> interfaceC2014e2) {
                SimultaneousInterpretationManager.this.handleError(new VoiceError(ttsError.getCode(), ttsError.getMessage(), null, 4, null));
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e2) {
                return emit((TtsError) obj, (InterfaceC2014e<? super C20221e0>) interfaceC2014e2);
            }
        }, interfaceC2014e);
        return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object collectTtsResults(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objMo1397a = this.ttsEngine.getAudioFlow().mo1397a(new InterfaceC2028e() { // from class: com.zijun.voicelib.interpretation.SimultaneousInterpretationManager.collectTtsResults.2
            public final Object emit(TtsResult ttsResult, InterfaceC2014e<? super C20221e0> interfaceC2014e2) {
                C15836a.f84054a.m80962q(SimultaneousInterpretationManager.this.TAG).mo80953a("TTS result: dataSize=" + ttsResult.getAudioData().length + ", isComplete=" + ttsResult.isComplete(), new Object[0]);
                if (SimultaneousInterpretationManager.this.config.getEnableAudioCollection()) {
                    if (!(ttsResult.getAudioData().length == 0)) {
                        Object obj = SimultaneousInterpretationManager.this.audioLock;
                        SimultaneousInterpretationManager simultaneousInterpretationManager = SimultaneousInterpretationManager.this;
                        synchronized (obj) {
                            List list = simultaneousInterpretationManager.collectedAudioChunks;
                            byte[] audioData = ttsResult.getAudioData();
                            list.add(Arrays.copyOf(audioData, audioData.length));
                            simultaneousInterpretationManager.currentAudioBufferSize += ttsResult.getAudioData().length;
                            C20221e0 c20221e0 = C20221e0.f100007a;
                        }
                    }
                }
                if (!(ttsResult.getAudioData().length == 0)) {
                    if (!SimultaneousInterpretationManager.this.isPlaying) {
                        SimultaneousInterpretationManager.this.isPlaying = true;
                        SimultaneousInterpretationManager.this.updateState(InterpretationState.Playing.INSTANCE, InterpretationEvent.PlaybackStarted.INSTANCE);
                    }
                    SimultaneousInterpretationManager.this.audioPlayer.playChunk(ttsResult.getAudioData());
                }
                if (ttsResult.isComplete()) {
                    SimultaneousInterpretationManager.this.audioPlayer.notifyStreamComplete();
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e2) {
                return emit((TtsResult) obj, (InterfaceC2014e<? super C20221e0>) interfaceC2014e2);
            }
        }, interfaceC2014e);
        return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitEvent(InterpretationEvent interpretationEvent) {
        C20852i.m97865d(this.scope, null, null, new C123281(interpretationEvent, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleError(VoiceError voiceError) {
        this.isPlaying = false;
        C20852i.m97865d(this.scope, null, null, new C123291(null), 3, null);
        updateState(new InterpretationState.Error(voiceError), new InterpretationEvent.Error(voiceError));
    }

    private final void startFlowCollectors() {
        this.flowCollectionJob = C20852i.m97865d(this.scope, null, null, new C123321(null), 3, null);
    }

    private final void startTranslation(String str) {
        if (C19614g0.m93923o0(str)) {
            return;
        }
        C20852i.m97865d(this.scope, null, null, new C123331(str, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startTtsSynthesis(String str) {
        if (C19614g0.m93923o0(str)) {
            return;
        }
        C20852i.m97865d(this.scope, null, null, new C123341(str, null), 3, null);
    }

    private final void stopFlowCollectors() {
        InterfaceC20820b2 interfaceC20820b2 = this.flowCollectionJob;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.flowCollectionJob = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateState(InterpretationState interpretationState, InterpretationEvent interpretationEvent) {
        this._stateFlow.setValue(interpretationState);
        if (interpretationEvent != null) {
            emitEvent(interpretationEvent);
        }
    }

    public static /* synthetic */ void updateState$default(SimultaneousInterpretationManager simultaneousInterpretationManager, InterpretationState interpretationState, InterpretationEvent interpretationEvent, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interpretationEvent = null;
        }
        simultaneousInterpretationManager.updateState(interpretationState, interpretationEvent);
    }

    private final boolean validateLanguageConfig() {
        LanguageMapper languageMapper = LanguageMapper.INSTANCE;
        if (!languageMapper.isLanguageSupported(this.config.getSourceLanguage())) {
            handleError(new VoiceError(VoiceErrorCode.ASR_RECOGNITION_FAILED, "不支持的源语言: " + this.config.getSourceLanguage(), null, 4, null));
            return false;
        }
        if (languageMapper.isLanguageSupported(this.config.getTargetLanguage())) {
            if (!C15526s.m79938b(this.config.getSourceLanguage(), this.config.getTargetLanguage())) {
                return true;
            }
            handleError(new VoiceError(VoiceErrorCode.ASR_RECOGNITION_FAILED, "源语言与目标语言不能相同", null, 4, null));
            return false;
        }
        handleError(new VoiceError(4001, "不支持的目标语言: " + this.config.getTargetLanguage(), null, 4, null));
        return false;
    }

    public final void cancel() {
        clearCollectedAudio();
        this.asrEngine.cancel();
        this.ttsEngine.stop();
        C20852i.m97865d(this.scope, null, null, new C123191(null), 3, null);
        this.isPlaying = false;
        stopFlowCollectors();
        updateState(InterpretationState.Idle.INSTANCE, InterpretationEvent.Stopped.INSTANCE);
    }

    public final void configure(InterpretationConfig interpretationConfig) {
        interpretationConfig.getClass();
        this.config = interpretationConfig;
        C15836a.f84054a.m80962q(this.TAG).mo80953a("configure() called: enableAudioCollection=" + interpretationConfig.getEnableAudioCollection(), new Object[0]);
    }

    public final void feedAudioData(byte[] bArr) {
        bArr.getClass();
        InterpretationState value = this._stateFlow.getValue();
        if (!(value instanceof InterpretationState.Idle) && !(value instanceof InterpretationState.Error)) {
            this.asrEngine.writeAudioData(bArr);
            return;
        }
        C15836a.f84054a.m80962q(this.TAG).mo80959n("feedAudioData 被忽略: 当前状态=" + value + ", 数据大小=" + bArr.length, new Object[0]);
    }

    public final InterpretationState getCurrentState() {
        return this._stateFlow.getValue();
    }

    public final InterfaceC2021a0<InterpretationEvent> getEventFlow() {
        return this.eventFlow;
    }

    public final InterfaceC2041k0<InterpretationState> getStateFlow() {
        return this.stateFlow;
    }

    public final void release() {
        InterfaceC20820b2 interfaceC20820b2 = this.flowCollectionJob;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        if (!this.isExternalScope) {
            C20881o0.m98020d(this.scope, null, 1, null);
        }
        this.asrEngine.release();
        this.ttsEngine.release();
        this.audioPlayer.release();
    }

    public final void setAudioPlaybackEnabled(boolean z10) {
        boolean z11 = this.isAudioPlaybackEnabled;
        this.isAudioPlaybackEnabled = z10;
        C15836a.f84054a.m80962q(this.TAG).mo80953a("音频播放开关: " + z11 + " -> " + z10, new Object[0]);
        if (!z11 || z10) {
            return;
        }
        C20852i.m97865d(this.scope, null, null, new C123301(null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object start(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C123311 c123311;
        if (interfaceC2014e instanceof C123311) {
            c123311 = (C123311) interfaceC2014e;
            int i10 = c123311.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c123311.label = i10 - Integer.MIN_VALUE;
            } else {
                c123311 = new C123311(interfaceC2014e);
            }
        } else {
            c123311 = new C123311(interfaceC2014e);
        }
        Object obj = c123311.result;
        Object objM10689f = C2524c.m10689f();
        int i11 = c123311.label;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                if (!C15526s.m79938b(this._stateFlow.getValue(), InterpretationState.Idle.INSTANCE)) {
                    C15836a.f84054a.m80962q(this.TAG).mo80959n("start() 调用失败: 当前状态 = " + this._stateFlow.getValue(), new Object[0]);
                    return C20221e0.f100007a;
                }
                if (!validateLanguageConfig()) {
                    return C20221e0.f100007a;
                }
                startFlowCollectors();
                LanguageMapper languageMapper = LanguageMapper.INSTANCE;
                String strBcp47ToRtasr = languageMapper.bcp47ToRtasr(this.config.getSourceLanguage());
                String strBcp47ToRtasr2 = languageMapper.bcp47ToRtasr(this.config.getTargetLanguage());
                C15836a.f84054a.m80962q(this.TAG).mo80953a("语言映射: source=" + this.config.getSourceLanguage() + " -> " + strBcp47ToRtasr + ", target=" + this.config.getTargetLanguage() + " -> " + strBcp47ToRtasr2, new Object[0]);
                AsrConfig asrConfig = new AsrConfig(strBcp47ToRtasr, null, null, 0, 0, this.config.getEnablePunctuation(), true, strBcp47ToRtasr2, 30, null);
                IAsrEngine iAsrEngine = this.asrEngine;
                c123311.L$0 = C13441l.m71974a(strBcp47ToRtasr);
                c123311.L$1 = C13441l.m71974a(strBcp47ToRtasr2);
                c123311.L$2 = C13441l.m71974a(asrConfig);
                c123311.label = 1;
                if (iAsrEngine.start(asrConfig, c123311) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            updateState(InterpretationState.Listening.INSTANCE, InterpretationEvent.Started.INSTANCE);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.TAG).mo80955c(e10, "RTASR 启动失败", new Object[0]);
            String message = e10.getMessage();
            handleError(new VoiceError(2001, message == null ? "RTASR 启动失败" : message, null, 4, null));
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0084, code lost:
    
        if (r10.stop(r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object stop(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C123351 c123351;
        int length;
        byte[] bArr;
        if (interfaceC2014e instanceof C123351) {
            c123351 = (C123351) interfaceC2014e;
            int i10 = c123351.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c123351.label = i10 - Integer.MIN_VALUE;
            } else {
                c123351 = new C123351(interfaceC2014e);
            }
        } else {
            c123351 = new C123351(interfaceC2014e);
        }
        Object obj = c123351.result;
        Object objM10689f = C2524c.m10689f();
        int i11 = c123351.label;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q(this.TAG).mo80953a("stop() called: enableAudioCollection=" + this.config.getEnableAudioCollection() + ", collectedChunks=" + this.collectedAudioChunks.size(), new Object[0]);
                IAsrEngine iAsrEngine = this.asrEngine;
                c123351.label = 1;
                if (iAsrEngine.stop(c123351) == objM10689f) {
                }
                return objM10689f;
            }
            if (i11 == 1) {
                C20234p.m95621b(obj);
            } else {
                if (i11 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (this.config.getEnableAudioCollection() && !this.collectedAudioChunks.isEmpty()) {
                synchronized (this.audioLock) {
                    try {
                        Iterator<T> it = this.collectedAudioChunks.iterator();
                        length = 0;
                        while (it.hasNext()) {
                            length += ((byte[]) it.next()).length;
                        }
                        bArr = new byte[length];
                        int length2 = 0;
                        for (byte[] bArr2 : this.collectedAudioChunks) {
                            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                            length2 += bArr2.length;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                C15836a.f84054a.m80962q(this.TAG).mo80956h("TTS 音频数据已收集: " + length + " bytes", new Object[0]);
                emitEvent(new InterpretationEvent.AudioDataReady(bArr));
                clearCollectedAudio();
            }
            stopFlowCollectors();
            updateState(InterpretationState.Idle.INSTANCE, InterpretationEvent.Stopped.INSTANCE);
            return C20221e0.f100007a;
            this.ttsEngine.stop();
            IAudioPlayer iAudioPlayer = this.audioPlayer;
            c123351.label = 2;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.TAG).mo80955c(e10, "停止同声传译异常", new Object[0]);
        }
    }

    public /* synthetic */ SimultaneousInterpretationManager(IAsrEngine iAsrEngine, ITtsEngine iTtsEngine, IAudioPlayer iAudioPlayer, IInterpretationTranslateService iInterpretationTranslateService, InterfaceC20877n0 interfaceC20877n0, int i10, C15509j c15509j) {
        this(iAsrEngine, iTtsEngine, iAudioPlayer, iInterpretationTranslateService, (i10 & 16) != 0 ? null : interfaceC20877n0);
    }
}
