package com.zijun.voicelib.conversation;

import android.util.Log;
import bo.InterfaceC2014e;
import co.C2524c;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.zijun.voicelib.asr.AsrConfig;
import com.zijun.voicelib.asr.AsrError;
import com.zijun.voicelib.asr.AsrResult;
import com.zijun.voicelib.asr.IAsrEngine;
import com.zijun.voicelib.common.MarkdownCleaner;
import com.zijun.voicelib.common.VoiceError;
import com.zijun.voicelib.common.VoiceErrorCode;
import com.zijun.voicelib.llm.ILlmEngine;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.voicelib.llm.LlmError;
import com.zijun.voicelib.llm.LlmResult;
import com.zijun.voicelib.player.AudioPlayer;
import com.zijun.voicelib.player.IAudioPlayer;
import com.zijun.voicelib.player.PlayerError;
import com.zijun.voicelib.tts.ITtsEngine;
import com.zijun.voicelib.tts.TtsConfig;
import com.zijun.voicelib.tts.TtsError;
import com.zijun.voicelib.tts.TtsResult;
import java.util.ArrayList;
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
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p687vo.C19618i0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20916x;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p766yo.InterfaceC20908v;

/* JADX INFO: loaded from: classes5.dex */
public final class VoiceConversationManager {
    public static final Companion Companion = new Companion(null);
    private static final String SENTENCE_END_CHARS = "。！？；!?;\n";
    public static final int TTS_SEGMENT_MAX_TOKENS = 100;
    private final String TAG;
    private final InterfaceC2057v<ConversationEvent> _eventFlow;
    private final InterfaceC2058w<ConversationState> _stateFlow;
    private AsrConfig asrConfig;
    private final IAsrEngine asrEngine;
    private final IAudioPlayer audioPlayer;
    private final ConversationHistory conversationHistory;
    private String conversationLanguage;
    private String currentAssistantMessage;
    private String currentChatId;
    private String currentUserMessage;
    private final InterfaceC2021a0<ConversationEvent> eventFlow;
    private InterfaceC20820b2 flowCollectionJob;
    private final boolean isExternalScope;
    private boolean isPlaying;
    private boolean isStopListeningCalled;
    private LlmConfig llmConfig;
    private final ILlmEngine llmEngine;
    private final String noRecognitionResultPrompt;
    private String pendingAsrText;
    private final InterfaceC20877n0 scope;
    private InterfaceC20908v<C20221e0> segmentCompleteSignal;
    private final InterfaceC2041k0<ConversationState> stateFlow;
    private TtsConfig ttsConfig;
    private final ITtsEngine ttsEngine;
    private InterfaceC20820b2 ttsPipelineJob;

    /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$cancel$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$cancel$1", m71961f = "VoiceConversationManager.kt", m71962l = {333}, m71963m = "invokeSuspend")
    public static final class C122791 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C122791(InterfaceC2014e<? super C122791> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VoiceConversationManager.this.new C122791(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122791) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                IAudioPlayer iAudioPlayer = VoiceConversationManager.this.audioPlayer;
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

    /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$collectPlayerCompletion$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager", m71961f = "VoiceConversationManager.kt", m71962l = {256}, m71963m = "collectPlayerCompletion")
    public static final class C122841 extends AbstractC13433d {
        int label;
        /* synthetic */ Object result;

        public C122841(InterfaceC2014e<? super C122841> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceConversationManager.this.collectPlayerCompletion(this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$collectPlayerErrors$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager", m71961f = "VoiceConversationManager.kt", m71962l = {266}, m71963m = "collectPlayerErrors")
    public static final class C122861 extends AbstractC13433d {
        int label;
        /* synthetic */ Object result;

        public C122861(InterfaceC2014e<? super C122861> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceConversationManager.this.collectPlayerErrors(this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$emitEvent$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$emitEvent$1", m71961f = "VoiceConversationManager.kt", m71962l = {488}, m71963m = "invokeSuspend")
    public static final class C122901 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ ConversationEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122901(ConversationEvent conversationEvent, InterfaceC2014e<? super C122901> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$event = conversationEvent;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VoiceConversationManager.this.new C122901(this.$event, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122901) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = VoiceConversationManager.this._eventFlow;
                ConversationEvent conversationEvent = this.$event;
                this.label = 1;
                if (interfaceC2057v.emit(conversationEvent, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1", m71961f = "VoiceConversationManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C122911 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$1, reason: invalid class name */
        @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$1", m71961f = "VoiceConversationManager.kt", m71962l = {111}, m71963m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
            int label;
            final /* synthetic */ VoiceConversationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super AnonymousClass1> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.this$0 = voiceConversationManager;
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
                    VoiceConversationManager voiceConversationManager = this.this$0;
                    this.label = 1;
                    if (voiceConversationManager.collectAsrResults(this) == objM10689f) {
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

        /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$2, reason: invalid class name */
        @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$2", m71961f = "VoiceConversationManager.kt", m71962l = {112}, m71963m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
            int label;
            final /* synthetic */ VoiceConversationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super AnonymousClass2> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.this$0 = voiceConversationManager;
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
                    VoiceConversationManager voiceConversationManager = this.this$0;
                    this.label = 1;
                    if (voiceConversationManager.collectAsrErrors(this) == objM10689f) {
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

        /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$3, reason: invalid class name */
        @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$3", m71961f = "VoiceConversationManager.kt", m71962l = {113}, m71963m = "invokeSuspend")
        public static final class AnonymousClass3 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
            int label;
            final /* synthetic */ VoiceConversationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super AnonymousClass3> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.this$0 = voiceConversationManager;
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
                    VoiceConversationManager voiceConversationManager = this.this$0;
                    this.label = 1;
                    if (voiceConversationManager.collectLlmResults(this) == objM10689f) {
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

        /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$4, reason: invalid class name */
        @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$4", m71961f = "VoiceConversationManager.kt", m71962l = {114}, m71963m = "invokeSuspend")
        public static final class AnonymousClass4 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
            int label;
            final /* synthetic */ VoiceConversationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super AnonymousClass4> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.this$0 = voiceConversationManager;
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
                    VoiceConversationManager voiceConversationManager = this.this$0;
                    this.label = 1;
                    if (voiceConversationManager.collectLlmErrors(this) == objM10689f) {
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

        /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$5, reason: invalid class name */
        @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$5", m71961f = "VoiceConversationManager.kt", m71962l = {115}, m71963m = "invokeSuspend")
        public static final class AnonymousClass5 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
            int label;
            final /* synthetic */ VoiceConversationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super AnonymousClass5> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.this$0 = voiceConversationManager;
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
                    VoiceConversationManager voiceConversationManager = this.this$0;
                    this.label = 1;
                    if (voiceConversationManager.collectTtsResults(this) == objM10689f) {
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

        /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$6, reason: invalid class name */
        @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$6", m71961f = "VoiceConversationManager.kt", m71962l = {116}, m71963m = "invokeSuspend")
        public static final class AnonymousClass6 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
            int label;
            final /* synthetic */ VoiceConversationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super AnonymousClass6> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.this$0 = voiceConversationManager;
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
                    VoiceConversationManager voiceConversationManager = this.this$0;
                    this.label = 1;
                    if (voiceConversationManager.collectTtsErrors(this) == objM10689f) {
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

        /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$7, reason: invalid class name */
        @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$7", m71961f = "VoiceConversationManager.kt", m71962l = {117}, m71963m = "invokeSuspend")
        public static final class AnonymousClass7 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
            int label;
            final /* synthetic */ VoiceConversationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super AnonymousClass7> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.this$0 = voiceConversationManager;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new AnonymousClass7(this.this$0, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((AnonymousClass7) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.label;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    VoiceConversationManager voiceConversationManager = this.this$0;
                    this.label = 1;
                    if (voiceConversationManager.collectPlayerCompletion(this) == objM10689f) {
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

        /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$8, reason: invalid class name */
        @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$setupFlowCollectors$1$8", m71961f = "VoiceConversationManager.kt", m71962l = {118}, m71963m = "invokeSuspend")
        public static final class AnonymousClass8 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
            int label;
            final /* synthetic */ VoiceConversationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super AnonymousClass8> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.this$0 = voiceConversationManager;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new AnonymousClass8(this.this$0, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((AnonymousClass8) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.label;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    VoiceConversationManager voiceConversationManager = this.this$0;
                    this.label = 1;
                    if (voiceConversationManager.collectPlayerErrors(this) == objM10689f) {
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

        public C122911(InterfaceC2014e<? super C122911> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            C122911 c122911 = VoiceConversationManager.this.new C122911(interfaceC2014e);
            c122911.L$0 = obj;
            return c122911;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122911) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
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
            C20852i.m97865d(interfaceC20877n0, null, null, new AnonymousClass1(VoiceConversationManager.this, null), 3, null);
            C20852i.m97865d(interfaceC20877n0, null, null, new AnonymousClass2(VoiceConversationManager.this, null), 3, null);
            C20852i.m97865d(interfaceC20877n0, null, null, new AnonymousClass3(VoiceConversationManager.this, null), 3, null);
            C20852i.m97865d(interfaceC20877n0, null, null, new AnonymousClass4(VoiceConversationManager.this, null), 3, null);
            C20852i.m97865d(interfaceC20877n0, null, null, new AnonymousClass5(VoiceConversationManager.this, null), 3, null);
            C20852i.m97865d(interfaceC20877n0, null, null, new AnonymousClass6(VoiceConversationManager.this, null), 3, null);
            C20852i.m97865d(interfaceC20877n0, null, null, new AnonymousClass7(VoiceConversationManager.this, null), 3, null);
            C20852i.m97865d(interfaceC20877n0, null, null, new AnonymousClass8(VoiceConversationManager.this, null), 3, null);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$startLlmChat$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$startLlmChat$1", m71961f = "VoiceConversationManager.kt", m71962l = {394}, m71963m = "invokeSuspend")
    public static final class C122921 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122921(String str, InterfaceC2014e<? super C122921> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$text = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VoiceConversationManager.this.new C122921(this.$text, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122921) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                ILlmEngine iLlmEngine = VoiceConversationManager.this.llmEngine;
                String str = this.$text;
                LlmConfig llmConfig = VoiceConversationManager.this.llmConfig;
                this.label = 1;
                if (iLlmEngine.chat(str, llmConfig, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$startTtsSynthesis$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$startTtsSynthesis$1", m71961f = "VoiceConversationManager.kt", m71962l = {429, 431, 434}, m71963m = "invokeSuspend")
    public static final class C122931 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ String $text;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        final /* synthetic */ VoiceConversationManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122931(String str, VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super C122931> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$text = str;
            this.this$0 = voiceConversationManager;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            C122931 c122931 = new C122931(this.$text, this.this$0, interfaceC2014e);
            c122931.L$0 = obj;
            return c122931;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122931) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x009a  */
        /* JADX WARN: Code duplicated, block: B:18:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:20:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:29:0x012e A[PHI: r3 r7 r8 r9 r10 r11 r12 r13
          0x012e: PHI (r3v4 int) = (r3v6 int), (r3v7 int), (r3v11 int) binds: [B:28:0x012d, B:31:0x015b, B:12:0x005a] A[DONT_GENERATE, DONT_INLINE]
          0x012e: PHI (r7v1 int) = (r7v2 int), (r7v8 int), (r7v0 int) binds: [B:28:0x012d, B:31:0x015b, B:12:0x005a] A[DONT_GENERATE, DONT_INLINE]
          0x012e: PHI (r8v3 int) = (r8v5 int), (r8v7 int), (r8v9 int) binds: [B:28:0x012d, B:31:0x015b, B:12:0x005a] A[DONT_GENERATE, DONT_INLINE]
          0x012e: PHI (r9v1 yo.v) = (r9v2 yo.v), (r9v5 yo.v), (r9v7 yo.v) binds: [B:28:0x012d, B:31:0x015b, B:12:0x005a] A[DONT_GENERATE, DONT_INLINE]
          0x012e: PHI (r10v3 java.lang.String) = (r10v5 java.lang.String), (r10v7 java.lang.String), (r10v10 java.lang.String) binds: [B:28:0x012d, B:31:0x015b, B:12:0x005a] A[DONT_GENERATE, DONT_INLINE]
          0x012e: PHI (r11v1 java.util.Iterator) = (r11v2 java.util.Iterator), (r11v3 java.util.Iterator), (r11v6 java.util.Iterator) binds: [B:28:0x012d, B:31:0x015b, B:12:0x005a] A[DONT_GENERATE, DONT_INLINE]
          0x012e: PHI (r12v1 java.lang.String) = (r12v2 java.lang.String), (r12v3 java.lang.String), (r12v6 java.lang.String) binds: [B:28:0x012d, B:31:0x015b, B:12:0x005a] A[DONT_GENERATE, DONT_INLINE]
          0x012e: PHI (r13v1 java.util.List) = (r13v2 java.util.List), (r13v3 java.util.List), (r13v6 java.util.List) binds: [B:28:0x012d, B:31:0x015b, B:12:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:30:0x0134  */
        /* JADX WARN: Code duplicated, block: B:37:0x0183  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x012a, code lost:
        
            if (r4.synthesize(r10, r5, r12, r16) == r2) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x017d, code lost:
        
            if (r9.mo76751o0(r16) == r2) goto L35;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:18:0x00a9, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:20:0x00c3, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:37:0x0183, please report this as an issue */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x017d -> B:8:0x0032). Please report as a decompilation issue!!! */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            List list;
            String str;
            int i10;
            Iterator it;
            String str2;
            InterfaceC20908v interfaceC20908vM98060b;
            int i11;
            Iterator it2;
            List list2;
            ITtsEngine iTtsEngine;
            TtsConfig ttsConfig;
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.L$0;
            Object objM10689f = C2524c.m10689f();
            int i12 = this.label;
            InterfaceC20820b2 interfaceC20820b2 = null;
            int i13 = 1;
            if (i12 == 0) {
                C20234p.m95621b(obj);
                List listSplitTextForTts$default = Companion.splitTextForTts$default(VoiceConversationManager.Companion, this.$text, 0, 2, null);
                String str3 = this.this$0.conversationLanguage;
                Iterator it3 = listSplitTextForTts$default.iterator();
                list = listSplitTextForTts$default;
                str = str3;
                i10 = 0;
                it = it3;
                if (it.hasNext()) {
                    Log.d(this.this$0.TAG, "TTS pipeline all " + list.size() + " segments synthesized, notify stream complete");
                    this.this$0.audioPlayer.notifyStreamComplete();
                    return C20221e0.f100007a;
                }
                i11 = i10 + 1;
                str2 = (String) it.next();
                if (!C20881o0.m98023g(interfaceC20877n0)) {
                    Log.d(this.this$0.TAG, "TTS pipeline cancelled before segment " + i11);
                    return C20221e0.f100007a;
                }
                interfaceC20908vM98060b = C20916x.m98060b(interfaceC20820b2, i13, interfaceC20820b2);
                this.this$0.segmentCompleteSignal = interfaceC20908vM98060b;
                Log.d(this.this$0.TAG, "TTS synthesize segment " + i11 + WatchConstant.FAT_FS_ROOT + list.size() + ", len=" + str2.length());
                if (str != null || C19614g0.m93923o0(str)) {
                    iTtsEngine = this.this$0.ttsEngine;
                    ttsConfig = this.this$0.ttsConfig;
                    this.L$0 = interfaceC20877n0;
                    this.L$1 = list;
                    this.L$2 = str;
                    this.L$3 = it;
                    this.L$4 = C13441l.m71974a(str2);
                    this.L$5 = interfaceC20908vM98060b;
                    this.I$0 = i11;
                    this.I$1 = i10;
                    i13 = 1;
                    this.label = 1;
                    if (iTtsEngine.synthesize(str2, ttsConfig, this) != objM10689f) {
                        int i14 = i10;
                        i10 = i11;
                        String str4 = str2;
                        it2 = it;
                        list2 = list;
                        this.L$0 = interfaceC20877n0;
                        this.L$1 = list2;
                        this.L$2 = str;
                        this.L$3 = it2;
                        this.L$4 = C13441l.m71974a(str4);
                        this.L$5 = C13441l.m71974a(interfaceC20908vM98060b);
                        this.I$0 = i10;
                        this.I$1 = i14;
                        this.label = 3;
                    }
                } else {
                    ITtsEngine iTtsEngine2 = this.this$0.ttsEngine;
                    TtsConfig ttsConfig2 = this.this$0.ttsConfig;
                    this.L$0 = interfaceC20877n0;
                    this.L$1 = list;
                    this.L$2 = str;
                    this.L$3 = it;
                    this.L$4 = C13441l.m71974a(str2);
                    this.L$5 = interfaceC20908vM98060b;
                    this.I$0 = i11;
                    this.I$1 = i10;
                    this.label = 2;
                }
                return objM10689f;
            }
            if (i12 == 1) {
                i10 = this.I$1;
                i11 = this.I$0;
                interfaceC20908vM98060b = (InterfaceC20908v) this.L$5;
                str2 = (String) this.L$4;
                it = (Iterator) this.L$3;
                str = (String) this.L$2;
                list = (List) this.L$1;
                C20234p.m95621b(obj);
                int i15 = i10;
                i10 = i11;
                String str5 = str2;
                it2 = it;
                list2 = list;
                this.L$0 = interfaceC20877n0;
                this.L$1 = list2;
                this.L$2 = str;
                this.L$3 = it2;
                this.L$4 = C13441l.m71974a(str5);
                this.L$5 = C13441l.m71974a(interfaceC20908vM98060b);
                this.I$0 = i10;
                this.I$1 = i15;
                this.label = 3;
            } else if (i12 == 2) {
                i10 = this.I$1;
                i11 = this.I$0;
                interfaceC20908vM98060b = (InterfaceC20908v) this.L$5;
                str2 = (String) this.L$4;
                it = (Iterator) this.L$3;
                str = (String) this.L$2;
                list = (List) this.L$1;
                C20234p.m95621b(obj);
                i13 = 1;
                int i16 = i10;
                i10 = i11;
                String str6 = str2;
                it2 = it;
                list2 = list;
                this.L$0 = interfaceC20877n0;
                this.L$1 = list2;
                this.L$2 = str;
                this.L$3 = it2;
                this.L$4 = C13441l.m71974a(str6);
                this.L$5 = C13441l.m71974a(interfaceC20908vM98060b);
                this.I$0 = i10;
                this.I$1 = i16;
                this.label = 3;
            } else {
                if (i12 != 3) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i10 = this.I$0;
                it2 = (Iterator) this.L$3;
                String str7 = (String) this.L$2;
                list2 = (List) this.L$1;
                C20234p.m95621b(obj);
                str = str7;
            }
            it = it2;
            list = list2;
            interfaceC20820b2 = null;
            if (it.hasNext()) {
                Log.d(this.this$0.TAG, "TTS pipeline all " + list.size() + " segments synthesized, notify stream complete");
                this.this$0.audioPlayer.notifyStreamComplete();
                return C20221e0.f100007a;
            }
            i11 = i10 + 1;
            str2 = (String) it.next();
            if (!C20881o0.m98023g(interfaceC20877n0)) {
                Log.d(this.this$0.TAG, "TTS pipeline cancelled before segment " + i11);
                return C20221e0.f100007a;
            }
            interfaceC20908vM98060b = C20916x.m98060b(interfaceC20820b2, i13, interfaceC20820b2);
            this.this$0.segmentCompleteSignal = interfaceC20908vM98060b;
            Log.d(this.this$0.TAG, "TTS synthesize segment " + i11 + WatchConstant.FAT_FS_ROOT + list.size() + ", len=" + str2.length());
            if (str != null) {
                iTtsEngine = this.this$0.ttsEngine;
                ttsConfig = this.this$0.ttsConfig;
                this.L$0 = interfaceC20877n0;
                this.L$1 = list;
                this.L$2 = str;
                this.L$3 = it;
                this.L$4 = C13441l.m71974a(str2);
                this.L$5 = interfaceC20908vM98060b;
                this.I$0 = i11;
                this.I$1 = i10;
                i13 = 1;
                this.label = 1;
                if (iTtsEngine.synthesize(str2, ttsConfig, this) != objM10689f) {
                    int i17 = i10;
                    i10 = i11;
                    String str8 = str2;
                    it2 = it;
                    list2 = list;
                    this.L$0 = interfaceC20877n0;
                    this.L$1 = list2;
                    this.L$2 = str;
                    this.L$3 = it2;
                    this.L$4 = C13441l.m71974a(str8);
                    this.L$5 = C13441l.m71974a(interfaceC20908vM98060b);
                    this.I$0 = i10;
                    this.I$1 = i17;
                    this.label = 3;
                }
            } else {
                iTtsEngine = this.this$0.ttsEngine;
                ttsConfig = this.this$0.ttsConfig;
                this.L$0 = interfaceC20877n0;
                this.L$1 = list;
                this.L$2 = str;
                this.L$3 = it;
                this.L$4 = C13441l.m71974a(str2);
                this.L$5 = interfaceC20908vM98060b;
                this.I$0 = i11;
                this.I$1 = i10;
                i13 = 1;
                this.label = 1;
                if (iTtsEngine.synthesize(str2, ttsConfig, this) != objM10689f) {
                    int i18 = i10;
                    i10 = i11;
                    String str9 = str2;
                    it2 = it;
                    list2 = list;
                    this.L$0 = interfaceC20877n0;
                    this.L$1 = list2;
                    this.L$2 = str;
                    this.L$3 = it2;
                    this.L$4 = C13441l.m71974a(str9);
                    this.L$5 = C13441l.m71974a(interfaceC20908vM98060b);
                    this.I$0 = i10;
                    this.I$1 = i18;
                    this.label = 3;
                }
            }
            return objM10689f;
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$stopListening$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager", m71961f = "VoiceConversationManager.kt", m71962l = {304}, m71963m = "stopListening")
    public static final class C122941 extends AbstractC13433d {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C122941(InterfaceC2014e<? super C122941> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceConversationManager.this.stopListening(this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$stopTtsPipeline$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$stopTtsPipeline$1", m71961f = "VoiceConversationManager.kt", m71962l = {455}, m71963m = "invokeSuspend")
    public static final class C122951 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C122951(InterfaceC2014e<? super C122951> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VoiceConversationManager.this.new C122951(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C122951) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                IAudioPlayer iAudioPlayer = VoiceConversationManager.this.audioPlayer;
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

    public VoiceConversationManager(IAsrEngine iAsrEngine, ILlmEngine iLlmEngine, ITtsEngine iTtsEngine, IAudioPlayer iAudioPlayer, ConversationHistory conversationHistory, InterfaceC20877n0 interfaceC20877n0, String str) {
        iAsrEngine.getClass();
        iLlmEngine.getClass();
        iTtsEngine.getClass();
        iAudioPlayer.getClass();
        conversationHistory.getClass();
        str.getClass();
        this.asrEngine = iAsrEngine;
        this.llmEngine = iLlmEngine;
        this.ttsEngine = iTtsEngine;
        this.audioPlayer = iAudioPlayer;
        this.conversationHistory = conversationHistory;
        this.noRecognitionResultPrompt = str;
        this.TAG = "VoiceConversationMgr";
        this.scope = interfaceC20877n0 == null ? C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97803a())) : interfaceC20877n0;
        this.isExternalScope = interfaceC20877n0 != null;
        InterfaceC2058w<ConversationState> interfaceC2058wM8759a = C2045m0.m8759a(ConversationState.Idle.INSTANCE);
        this._stateFlow = interfaceC2058wM8759a;
        this.stateFlow = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2057v<ConversationEvent> interfaceC2057vM8675a = C2025c0.m8675a(1, 20, EnumC1304a.DROP_OLDEST);
        this._eventFlow = interfaceC2057vM8675a;
        this.eventFlow = C2030f.m8695a(interfaceC2057vM8675a);
        this.currentUserMessage = "";
        this.currentAssistantMessage = "";
        setupFlowCollectors();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object collectAsrErrors(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objMo1397a = this.asrEngine.getErrorFlow().mo1397a(new InterfaceC2028e() { // from class: com.zijun.voicelib.conversation.VoiceConversationManager.collectAsrErrors.2
            public final Object emit(AsrError asrError, InterfaceC2014e<? super C20221e0> interfaceC2014e2) {
                VoiceConversationManager.this.handleError(asrError);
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
        Log.d(this.TAG, "collectAsrResults started");
        Object objMo1397a = this.asrEngine.getResultFlow().mo1397a(new InterfaceC2028e() { // from class: com.zijun.voicelib.conversation.VoiceConversationManager.collectAsrResults.2
            public final Object emit(AsrResult asrResult, InterfaceC2014e<? super C20221e0> interfaceC2014e2) {
                Log.d(VoiceConversationManager.this.TAG, "ASR result: isPartial=" + asrResult.isPartial() + ", isFinal=" + asrResult.isFinal() + ", text=" + asrResult.getText());
                if (asrResult.isPartial()) {
                    VoiceConversationManager.this.updateState(new ConversationState.Recognizing(asrResult.getText()), new ConversationEvent.RecognizingPartial(asrResult.getText()));
                } else if (asrResult.isFinal()) {
                    VoiceConversationManager.this.currentUserMessage = asrResult.getText();
                    boolean z10 = VoiceConversationManager.this.isStopListeningCalled;
                    VoiceConversationManager voiceConversationManager = VoiceConversationManager.this;
                    if (z10) {
                        voiceConversationManager.isStopListeningCalled = false;
                        VoiceConversationManager.this.startLlmChat(asrResult.getText());
                    } else {
                        voiceConversationManager.pendingAsrText = asrResult.getText();
                    }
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
    public final Object collectLlmErrors(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objMo1397a = this.llmEngine.getErrorFlow().mo1397a(new InterfaceC2028e() { // from class: com.zijun.voicelib.conversation.VoiceConversationManager.collectLlmErrors.2
            public final Object emit(LlmError llmError, InterfaceC2014e<? super C20221e0> interfaceC2014e2) {
                Log.w(VoiceConversationManager.this.TAG, "LLM引擎错误: code=" + llmError.getCode() + ", msg=" + llmError.getMessage() + ", state=" + VoiceConversationManager.this._stateFlow.getValue());
                VoiceConversationManager.this.handleError(llmError);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e2) {
                return emit((LlmError) obj, (InterfaceC2014e<? super C20221e0>) interfaceC2014e2);
            }
        }, interfaceC2014e);
        return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object collectLlmResults(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Log.d(this.TAG, "collectLlmResults started");
        Object objMo1397a = this.llmEngine.getResultFlow().mo1397a(new InterfaceC2028e() { // from class: com.zijun.voicelib.conversation.VoiceConversationManager.collectLlmResults.2

            /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$collectLlmResults$2$1, reason: invalid class name */
            @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$collectLlmResults$2$1", m71961f = "VoiceConversationManager.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class AnonymousClass1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
                int label;
                final /* synthetic */ VoiceConversationManager this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super AnonymousClass1> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.this$0 = voiceConversationManager;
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
                    C2524c.m10689f();
                    if (this.label != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    VoiceConversationManager voiceConversationManager = this.this$0;
                    voiceConversationManager.startTtsSynthesis(voiceConversationManager.currentAssistantMessage);
                    return C20221e0.f100007a;
                }
            }

            /* JADX INFO: renamed from: com.zijun.voicelib.conversation.VoiceConversationManager$collectLlmResults$2$2, reason: invalid class name */
            @InterfaceC13435f(m71960c = "com.zijun.voicelib.conversation.VoiceConversationManager$collectLlmResults$2$2", m71961f = "VoiceConversationManager.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class AnonymousClass2 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
                int label;
                final /* synthetic */ VoiceConversationManager this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super AnonymousClass2> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.this$0 = voiceConversationManager;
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
                    C2524c.m10689f();
                    if (this.label != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    VoiceConversationManager voiceConversationManager = this.this$0;
                    voiceConversationManager.startTtsSynthesis(voiceConversationManager.currentAssistantMessage);
                    return C20221e0.f100007a;
                }
            }

            public final Object emit(LlmResult llmResult, InterfaceC2014e<? super C20221e0> interfaceC2014e2) {
                Log.d(VoiceConversationManager.this.TAG, "LLM result: isStreaming=" + llmResult.isStreaming() + ", isComplete=" + llmResult.isComplete() + ", content=" + C19618i0.m93942u1(llmResult.getContent(), 50) + ", sid=" + llmResult.getSid());
                if (llmResult.getSid() != null) {
                    VoiceConversationManager.this.currentChatId = llmResult.getSid();
                    Log.d(VoiceConversationManager.this.TAG, "Updated chatId: " + llmResult.getSid());
                }
                if (llmResult.isStreaming() && !llmResult.isComplete()) {
                    VoiceConversationManager voiceConversationManager = VoiceConversationManager.this;
                    voiceConversationManager.currentAssistantMessage = voiceConversationManager.currentAssistantMessage + llmResult.getContent();
                    VoiceConversationManager voiceConversationManager2 = VoiceConversationManager.this;
                    voiceConversationManager2.updateState(new ConversationState.Answering(voiceConversationManager2.currentAssistantMessage, VoiceConversationManager.this.currentChatId), new ConversationEvent.AnswerStreaming(VoiceConversationManager.this.currentAssistantMessage, VoiceConversationManager.this.currentChatId));
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } else if (llmResult.isStreaming() && llmResult.isComplete()) {
                    VoiceConversationManager voiceConversationManager3 = VoiceConversationManager.this;
                    voiceConversationManager3.currentAssistantMessage = voiceConversationManager3.currentAssistantMessage + llmResult.getContent();
                    VoiceConversationManager voiceConversationManager4 = VoiceConversationManager.this;
                    voiceConversationManager4.currentAssistantMessage = MarkdownCleaner.INSTANCE.clean(voiceConversationManager4.currentAssistantMessage);
                    VoiceConversationManager voiceConversationManager5 = VoiceConversationManager.this;
                    voiceConversationManager5.updateState(new ConversationState.Answered(voiceConversationManager5.currentAssistantMessage, VoiceConversationManager.this.currentChatId), new ConversationEvent.AnswerCompleted(VoiceConversationManager.this.currentAssistantMessage, VoiceConversationManager.this.currentChatId));
                    VoiceConversationManager.this.saveConversationTurn();
                    C20852i.m97865d(VoiceConversationManager.this.scope, null, null, new AnonymousClass1(VoiceConversationManager.this, null), 3, null);
                } else {
                    VoiceConversationManager.this.currentAssistantMessage = MarkdownCleaner.INSTANCE.clean(llmResult.getContent());
                    VoiceConversationManager voiceConversationManager6 = VoiceConversationManager.this;
                    voiceConversationManager6.updateState(new ConversationState.Answered(voiceConversationManager6.currentAssistantMessage, VoiceConversationManager.this.currentChatId), new ConversationEvent.AnswerCompleted(VoiceConversationManager.this.currentAssistantMessage, VoiceConversationManager.this.currentChatId));
                    VoiceConversationManager.this.saveConversationTurn();
                    C20852i.m97865d(VoiceConversationManager.this.scope, null, null, new AnonymousClass2(VoiceConversationManager.this, null), 3, null);
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e2) {
                return emit((LlmResult) obj, (InterfaceC2014e<? super C20221e0>) interfaceC2014e2);
            }
        }, interfaceC2014e);
        return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object collectPlayerCompletion(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C122841 c122841;
        if (interfaceC2014e instanceof C122841) {
            c122841 = (C122841) interfaceC2014e;
            int i10 = c122841.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c122841.label = i10 - Integer.MIN_VALUE;
            } else {
                c122841 = new C122841(interfaceC2014e);
            }
        } else {
            c122841 = new C122841(interfaceC2014e);
        }
        Object obj = c122841.result;
        Object objM10689f = C2524c.m10689f();
        int i11 = c122841.label;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            InterfaceC2021a0<C20221e0> completionFlow = this.audioPlayer.getCompletionFlow();
            InterfaceC2028e<? super C20221e0> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.voicelib.conversation.VoiceConversationManager.collectPlayerCompletion.2
                public final Object emit(C20221e0 c20221e0, InterfaceC2014e<? super C20221e0> interfaceC2014e2) {
                    Log.d(VoiceConversationManager.this.TAG, "AudioPlayer completion, isPlaying=" + VoiceConversationManager.this.isPlaying);
                    if (VoiceConversationManager.this.isPlaying) {
                        VoiceConversationManager.this.isPlaying = false;
                    }
                    VoiceConversationManager.this.updateState(ConversationState.Idle.INSTANCE, ConversationEvent.PlaybackFinished.INSTANCE);
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e2) {
                    return emit((C20221e0) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e2);
                }
            };
            c122841.label = 1;
            if (completionFlow.mo1397a(interfaceC2028e, c122841) == objM10689f) {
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
        C122861 c122861;
        if (interfaceC2014e instanceof C122861) {
            c122861 = (C122861) interfaceC2014e;
            int i10 = c122861.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c122861.label = i10 - Integer.MIN_VALUE;
            } else {
                c122861 = new C122861(interfaceC2014e);
            }
        } else {
            c122861 = new C122861(interfaceC2014e);
        }
        Object obj = c122861.result;
        Object objM10689f = C2524c.m10689f();
        int i11 = c122861.label;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            InterfaceC2021a0<PlayerError> errorFlow = this.audioPlayer.getErrorFlow();
            InterfaceC2028e<? super PlayerError> interfaceC2028e = new InterfaceC2028e() { // from class: com.zijun.voicelib.conversation.VoiceConversationManager.collectPlayerErrors.2
                public final Object emit(PlayerError playerError, InterfaceC2014e<? super C20221e0> interfaceC2014e2) {
                    Log.e(VoiceConversationManager.this.TAG, "AudioPlayer error: code=" + playerError.getCode() + ", message=" + playerError.getMessage());
                    VoiceConversationManager.this.isPlaying = false;
                    VoiceConversationManager.this.handleError(new VoiceError(playerError.getCode(), playerError.getMessage(), null, 4, null));
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC2014e interfaceC2014e2) {
                    return emit((PlayerError) obj2, (InterfaceC2014e<? super C20221e0>) interfaceC2014e2);
                }
            };
            c122861.label = 1;
            if (errorFlow.mo1397a(interfaceC2028e, c122861) == objM10689f) {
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
        Object objMo1397a = this.ttsEngine.getErrorFlow().mo1397a(new InterfaceC2028e() { // from class: com.zijun.voicelib.conversation.VoiceConversationManager.collectTtsErrors.2
            public final Object emit(TtsError ttsError, InterfaceC2014e<? super C20221e0> interfaceC2014e2) {
                Log.w(VoiceConversationManager.this.TAG, "TTS引擎错误: code=" + ttsError.getCode() + ", msg=" + ttsError.getMessage() + ", state=" + VoiceConversationManager.this._stateFlow.getValue());
                VoiceConversationManager.this.handleError(ttsError);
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
        Object objMo1397a = this.ttsEngine.getAudioFlow().mo1397a(new InterfaceC2028e() { // from class: com.zijun.voicelib.conversation.VoiceConversationManager.collectTtsResults.2
            public final Object emit(TtsResult ttsResult, InterfaceC2014e<? super C20221e0> interfaceC2014e2) {
                InterfaceC20908v interfaceC20908v;
                Log.d(VoiceConversationManager.this.TAG, "TTS result received: dataSize=" + ttsResult.getAudioData().length + ", isComplete=" + ttsResult.isComplete() + ", currentState=" + VoiceConversationManager.this._stateFlow.getValue());
                InterfaceC20820b2 interfaceC20820b2 = VoiceConversationManager.this.ttsPipelineJob;
                if (interfaceC20820b2 == null || !interfaceC20820b2.isActive()) {
                    Log.d(VoiceConversationManager.this.TAG, "Drop stale TTS chunk (pipeline inactive), size=" + ttsResult.getAudioData().length);
                    return C20221e0.f100007a;
                }
                if (!(ttsResult.getAudioData().length == 0)) {
                    if (!VoiceConversationManager.this.isPlaying) {
                        VoiceConversationManager.this.isPlaying = true;
                        VoiceConversationManager.this.updateState(ConversationState.Playing.INSTANCE, ConversationEvent.Playing.INSTANCE);
                    }
                    VoiceConversationManager.this.audioPlayer.playChunk(ttsResult.getAudioData());
                }
                if (ttsResult.isComplete() && (interfaceC20908v = VoiceConversationManager.this.segmentCompleteSignal) != null) {
                    C13431b.m71954a(interfaceC20908v.mo98056f0(C20221e0.f100007a));
                }
                if (ttsResult.isComplete() && !VoiceConversationManager.this.isPlaying) {
                    VoiceConversationManager.this.updateState(ConversationState.Idle.INSTANCE, ConversationEvent.Idle.INSTANCE);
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

    public static /* synthetic */ void configure$default(VoiceConversationManager voiceConversationManager, AsrConfig asrConfig, LlmConfig llmConfig, TtsConfig ttsConfig, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            asrConfig = null;
        }
        if ((i10 & 2) != 0) {
            llmConfig = null;
        }
        if ((i10 & 4) != 0) {
            ttsConfig = null;
        }
        if ((i10 & 8) != 0) {
            str = null;
        }
        voiceConversationManager.configure(asrConfig, llmConfig, ttsConfig, str);
    }

    private final void emitEvent(ConversationEvent conversationEvent) {
        C20852i.m97865d(this.scope, null, null, new C122901(conversationEvent, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleError(VoiceError voiceError) {
        stopTtsPipeline();
        updateState(new ConversationState.Error(voiceError), new ConversationEvent.Error(voiceError));
    }

    private final void resetCurrentConversation() {
        this.currentUserMessage = "";
        this.currentAssistantMessage = "";
        this.currentChatId = null;
        this.pendingAsrText = null;
        this.isStopListeningCalled = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveConversationTurn() {
        if (C19614g0.m93923o0(this.currentUserMessage) || C19614g0.m93923o0(this.currentAssistantMessage)) {
            return;
        }
        this.conversationHistory.addTurn(new ConversationTurn(this.currentUserMessage, this.currentAssistantMessage, 0L, 4, null));
    }

    private final void setupFlowCollectors() {
        this.flowCollectionJob = C20852i.m97865d(this.scope, null, null, new C122911(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startLlmChat(String str) {
        Log.d(this.TAG, "startLlmChat: text=" + str);
        if (C19614g0.m93923o0(str)) {
            handleError(new AsrError(VoiceErrorCode.ASR_RECOGNITION_FAILED, this.noRecognitionResultPrompt, null, 4, null));
            return;
        }
        updateState(new ConversationState.Recognized(str), new ConversationEvent.RecognizedFinal(str));
        updateState(ConversationState.Thinking.INSTANCE, ConversationEvent.Thinking.INSTANCE);
        C20852i.m97865d(this.scope, null, null, new C122921(str, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startTtsSynthesis(String str) {
        Log.d(this.TAG, "startTtsSynthesis: text=" + str);
        if (C19614g0.m93923o0(str)) {
            updateState(ConversationState.Idle.INSTANCE, ConversationEvent.Idle.INSTANCE);
            return;
        }
        this.isPlaying = false;
        updateState(ConversationState.Synthesizing.INSTANCE, ConversationEvent.Synthesizing.INSTANCE);
        this.ttsEngine.clearAudioBuffer();
        this.ttsPipelineJob = C20852i.m97865d(this.scope, null, null, new C122931(str, this, null), 3, null);
    }

    private final void stopAllPipelines() {
        this.asrEngine.cancel();
        this.llmEngine.stop();
        stopTtsPipeline();
        this.pendingAsrText = null;
        this.isStopListeningCalled = false;
    }

    private final void stopTtsPipeline() {
        InterfaceC20820b2 interfaceC20820b2 = this.ttsPipelineJob;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.ttsPipelineJob = null;
        InterfaceC20908v<C20221e0> interfaceC20908v = this.segmentCompleteSignal;
        if (interfaceC20908v != null) {
            interfaceC20908v.mo98056f0(C20221e0.f100007a);
        }
        this.segmentCompleteSignal = null;
        this.ttsEngine.stop();
        this.ttsEngine.clearAudioBuffer();
        C20852i.m97865d(this.scope, null, null, new C122951(null), 3, null);
        this.isPlaying = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateState(ConversationState conversationState, ConversationEvent conversationEvent) {
        this._stateFlow.setValue(conversationState);
        if (conversationEvent != null) {
            emitEvent(conversationEvent);
        }
    }

    public static /* synthetic */ void updateState$default(VoiceConversationManager voiceConversationManager, ConversationState conversationState, ConversationEvent conversationEvent, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            conversationEvent = null;
        }
        voiceConversationManager.updateState(conversationState, conversationEvent);
    }

    public final void cancel() {
        ConversationState value = this._stateFlow.getValue();
        if ((value instanceof ConversationState.Listening) || (value instanceof ConversationState.Recognizing)) {
            this.asrEngine.cancel();
        } else if ((value instanceof ConversationState.Thinking) || (value instanceof ConversationState.Answering)) {
            this.llmEngine.stop();
        } else if (value instanceof ConversationState.Synthesizing) {
            this.ttsEngine.stop();
        } else if (value instanceof ConversationState.Playing) {
            C20852i.m97865d(this.scope, null, null, new C122791(null), 3, null);
        }
        stopAllPipelines();
        updateState(ConversationState.Idle.INSTANCE, ConversationEvent.Idle.INSTANCE);
    }

    public final void clearHistory() {
        this.conversationHistory.clear();
        this.llmEngine.clearHistory();
    }

    public final void configure(AsrConfig asrConfig, LlmConfig llmConfig, TtsConfig ttsConfig, String str) {
        this.asrConfig = asrConfig;
        this.llmConfig = llmConfig;
        this.ttsConfig = ttsConfig;
        this.conversationLanguage = str;
    }

    public final void feedAudioData(byte[] bArr) {
        bArr.getClass();
        ConversationState value = this._stateFlow.getValue();
        if ((value instanceof ConversationState.Listening) || (value instanceof ConversationState.Recognizing)) {
            this.asrEngine.writeAudioData(bArr);
        }
    }

    public final void forceReset() {
        stopAllPipelines();
        updateState(ConversationState.Idle.INSTANCE, ConversationEvent.Idle.INSTANCE);
    }

    public final List<ConversationTurn> getConversationHistory() {
        return this.conversationHistory.getHistory();
    }

    public final ConversationState getCurrentState() {
        return this._stateFlow.getValue();
    }

    public final InterfaceC2021a0<ConversationEvent> getEventFlow() {
        return this.eventFlow;
    }

    public final InterfaceC2041k0<ConversationState> getStateFlow() {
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
        this.llmEngine.release();
        this.ttsEngine.release();
        this.audioPlayer.release();
    }

    public final boolean sendTextMessage(String str) {
        str.getClass();
        Log.d(this.TAG, "sendTextMessage: text=" + str);
        if (C19614g0.m93923o0(str)) {
            handleError(new LlmError(3001, this.noRecognitionResultPrompt, null, 4, null));
            return false;
        }
        if (!C15526s.m79938b(this._stateFlow.getValue(), ConversationState.Idle.INSTANCE)) {
            Log.d(this.TAG, "当前状态非空闲，先停止当前对话: " + this._stateFlow.getValue());
            cancel();
        }
        resetCurrentConversation();
        this.currentUserMessage = str;
        startLlmChat(str);
        return true;
    }

    public final Object startListening(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        if (!C15526s.m79938b(this._stateFlow.getValue(), ConversationState.Idle.INSTANCE)) {
            return C20221e0.f100007a;
        }
        resetCurrentConversation();
        updateState(ConversationState.Listening.INSTANCE, ConversationEvent.ListeningStarted.INSTANCE);
        Object objStart = this.asrEngine.start(this.asrConfig, interfaceC2014e);
        return objStart == C2524c.m10689f() ? objStart : C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0070  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object stopListening(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C122941 c122941;
        ConversationState value;
        ConversationState conversationState;
        String str;
        if (interfaceC2014e instanceof C122941) {
            c122941 = (C122941) interfaceC2014e;
            int i10 = c122941.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c122941.label = i10 - Integer.MIN_VALUE;
            } else {
                c122941 = new C122941(interfaceC2014e);
            }
        } else {
            c122941 = new C122941(interfaceC2014e);
        }
        Object obj = c122941.result;
        Object objM10689f = C2524c.m10689f();
        int i11 = c122941.label;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            value = this._stateFlow.getValue();
            if ((value instanceof ConversationState.Listening) || (value instanceof ConversationState.Recognizing)) {
                IAsrEngine iAsrEngine = this.asrEngine;
                c122941.L$0 = value;
                c122941.label = 1;
                if (iAsrEngine.stop(c122941) == objM10689f) {
                    return objM10689f;
                }
                conversationState = value;
            }
            str = this.pendingAsrText;
            if (str == null && !C19614g0.m93923o0(str)) {
                this.pendingAsrText = null;
                startLlmChat(str);
            } else if ((value instanceof ConversationState.Listening) || (value instanceof ConversationState.Recognizing)) {
                this.isStopListeningCalled = true;
            }
            return C20221e0.f100007a;
        }
        if (i11 != 1) {
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        conversationState = (ConversationState) c122941.L$0;
        C20234p.m95621b(obj);
        value = conversationState;
        str = this.pendingAsrText;
        if (str == null) {
            if (value instanceof ConversationState.Listening) {
                this.isStopListeningCalled = true;
            } else {
                this.isStopListeningCalled = true;
            }
        } else if (value instanceof ConversationState.Listening) {
            this.isStopListeningCalled = true;
        } else {
            this.isStopListeningCalled = true;
        }
        return C20221e0.f100007a;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public static /* synthetic */ List splitTextForTts$default(Companion companion, String str, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                i10 = 100;
            }
            return companion.splitTextForTts(str, i10);
        }

        public final List<String> splitTextForTts(String str, int i10) {
            int i11;
            str.getClass();
            ArrayList arrayList = new ArrayList();
            String string = C19614g0.m93920m1(str).toString();
            while (string.length() > i10) {
                String strSubstring = string.substring(0, i10);
                int length = strSubstring.length() - 1;
                while (true) {
                    if (length <= 0) {
                        i11 = -1;
                        break;
                    }
                    if (C19614g0.m93893Z(VoiceConversationManager.SENTENCE_END_CHARS, strSubstring.charAt(length), false, 2, null)) {
                        i11 = length + 1;
                        break;
                    }
                    length--;
                }
                if (i11 <= 0) {
                    i11 = i10;
                }
                arrayList.add(C19614g0.m93920m1(string.substring(0, i11)).toString());
                string = C19614g0.m93920m1(string.substring(i11)).toString();
            }
            if (string.length() > 0) {
                arrayList.add(string);
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    public /* synthetic */ VoiceConversationManager(IAsrEngine iAsrEngine, ILlmEngine iLlmEngine, ITtsEngine iTtsEngine, IAudioPlayer iAudioPlayer, ConversationHistory conversationHistory, InterfaceC20877n0 interfaceC20877n0, String str, int i10, C15509j c15509j) {
        this(iAsrEngine, iLlmEngine, iTtsEngine, (i10 & 8) != 0 ? new AudioPlayer(0, 1, null) : iAudioPlayer, (i10 & 16) != 0 ? new ConversationHistory(0, 1, null) : conversationHistory, (i10 & 32) != 0 ? null : interfaceC20877n0, str);
    }
}
