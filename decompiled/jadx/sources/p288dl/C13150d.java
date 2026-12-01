package p288dl;

import android.content.Context;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.UIMsg;
import com.qix.library.bean.AIFunctionReturn;
import com.qix.library.sdk.BTCommandManager;
import com.theeasiestway.opus.Constants;
import com.theeasiestway.opus.Opus;
import com.zijun.voicelib.asr.AsrConfig;
import com.zijun.voicelib.asr.IAsrEngine;
import com.zijun.voicelib.common.MarkdownCleaner;
import com.zijun.voicelib.common.VoiceConfig;
import com.zijun.voicelib.conversation.ConversationEvent;
import com.zijun.voicelib.conversation.ConversationState;
import com.zijun.voicelib.conversation.VoiceConversationManager;
import com.zijun.voicelib.iflytek.factory.SparkChainEngineFactory;
import com.zijun.voicelib.iflytek.init.SparkChainInitializer;
import com.zijun.voicelib.llm.ILlmEngine;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.voicelib.player.AudioPlayer;
import com.zijun.voicelib.tts.ITtsEngine;
import com.zijun.voicelib.tts.TtsConfig;
import com.zijun.zrun.R;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16071g1;
import nl.C16509h;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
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
import p467lq.C15836a;
import p508o6.C16666h;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19618i0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20796n;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21328y0;
import to.C18912h;

/* JADX INFO: renamed from: dl.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13150d {

    /* JADX INFO: renamed from: s */
    public static final a f73859s = new a(null);

    /* JADX INFO: renamed from: t */
    public static final InterfaceC20227i<C13150d> f73860t = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: dl.b
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13150d.m70589a();
        }
    });

    /* JADX INFO: renamed from: c */
    public VoiceConversationManager f73863c;

    /* JADX INFO: renamed from: e */
    public SparkChainInitializer f73865e;

    /* JADX INFO: renamed from: f */
    public String f73866f;

    /* JADX INFO: renamed from: i */
    public final InterfaceC2058w<Boolean> f73869i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC2041k0<Boolean> f73870j;

    /* JADX INFO: renamed from: k */
    public final C13163q f73871k;

    /* JADX INFO: renamed from: l */
    public int f73872l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC2058w<Boolean> f73873m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC2041k0<Boolean> f73874n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC2057v<AbstractC13147a> f73875o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC2021a0<AbstractC13147a> f73876p;

    /* JADX INFO: renamed from: q */
    public final AtomicBoolean f73877q;

    /* JADX INFO: renamed from: r */
    public final AtomicBoolean f73878r;

    /* JADX INFO: renamed from: a */
    public final String f73861a = "AIChatManager";

    /* JADX INFO: renamed from: b */
    public final InterfaceC20877n0 f73862b = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f73864d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public final AtomicInteger f73867g = new AtomicInteger(0);

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f73868h = C20228j.m95603a(new InterfaceC16556a() { // from class: dl.c
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13150d.m70590b();
        }
    });

    /* JADX INFO: renamed from: dl.d$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIChatManager", m71961f = "AIChatManager.kt", m71962l = {486, 498}, m71963m = "handleAssistantMessage")
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f73879h;

        /* JADX INFO: renamed from: i */
        public Object f73880i;

        /* JADX INFO: renamed from: j */
        public Object f73881j;

        /* JADX INFO: renamed from: k */
        public int f73882k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f73883l;

        /* JADX INFO: renamed from: n */
        public int f73885n;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f73883l = obj;
            this.f73885n |= Integer.MIN_VALUE;
            return C13150d.this.m70629y(null, null, this);
        }
    }

    /* JADX INFO: renamed from: dl.d$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIChatManager", m71961f = "AIChatManager.kt", m71962l = {465}, m71963m = "handleUserMessage")
    public static final class c extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f73886h;

        /* JADX INFO: renamed from: i */
        public Object f73887i;

        /* JADX INFO: renamed from: j */
        public int f73888j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f73889k;

        /* JADX INFO: renamed from: m */
        public int f73891m;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f73889k = obj;
            this.f73891m |= Integer.MIN_VALUE;
            return C13150d.this.m70630z(null, this);
        }
    }

    /* JADX INFO: renamed from: dl.d$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIChatManager$init$1", m71961f = "AIChatManager.kt", m71962l = {204}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f73892h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SparkChainInitializer f73893i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Context f73894j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f73895k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C13150d f73896l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(SparkChainInitializer sparkChainInitializer, Context context, String str, C13150d c13150d, InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f73893i = sparkChainInitializer;
            this.f73894j = context;
            this.f73895k = str;
            this.f73896l = c13150d;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new d(this.f73893i, this.f73894j, this.f73895k, this.f73896l, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f73892h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                SparkChainInitializer sparkChainInitializer = this.f73893i;
                Context context = this.f73894j;
                String str = this.f73895k;
                if (str.length() == 0) {
                    str = "";
                }
                VoiceConfig voiceConfig = new VoiceConfig("68406d6f", "597e97eb35b08839af21569a564004fe", "ZWRlMjZjNjQzY2VjNmM2ODNmNDY1YTcy", str, 0, this.f73894j.getFilesDir().getAbsolutePath() + "/sparkchain.log", 16, null);
                this.f73892h = 1;
                obj = sparkChainInitializer.initialize(context, voiceConfig, this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                C15836a.f84054a.m80962q(this.f73896l.f73861a).mo80956h("SparkChain Initialized with MAC: " + this.f73895k, new Object[0]);
            } else {
                C15836a.f84054a.m80962q(this.f73896l.f73861a).mo80954b("SparkChain Initialized Failed", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: dl.d$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIChatManager$init$2", m71961f = "AIChatManager.kt", m71962l = {236}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f73897h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ VoiceConversationManager f73899j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f73899j = voiceConversationManager;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13150d.this.new e(this.f73899j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f73897h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C13150d c13150d = C13150d.this;
                VoiceConversationManager voiceConversationManager = this.f73899j;
                this.f73897h = 1;
                if (c13150d.m70614I(voiceConversationManager, this) == objM10689f) {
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

    /* JADX INFO: renamed from: dl.d$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIChatManager$init$3", m71961f = "AIChatManager.kt", m71962l = {237}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f73900h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ VoiceConversationManager f73902j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f73902j = voiceConversationManager;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13150d.this.new f(this.f73902j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f73900h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C13150d c13150d = C13150d.this;
                VoiceConversationManager voiceConversationManager = this.f73902j;
                this.f73900h = 1;
                if (c13150d.m70613H(voiceConversationManager, this) == objM10689f) {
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

    /* JADX INFO: renamed from: dl.d$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIChatManager", m71961f = "AIChatManager.kt", m71962l = {375}, m71963m = "observeConversationEvents")
    public static final class g extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f73903h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f73904i;

        /* JADX INFO: renamed from: k */
        public int f73906k;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f73904i = obj;
            this.f73906k |= Integer.MIN_VALUE;
            return C13150d.this.m70613H(null, this);
        }
    }

    /* JADX INFO: renamed from: dl.d$h */
    public static final class h<T> implements InterfaceC2028e {

        /* JADX INFO: renamed from: dl.d$h$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIChatManager$observeConversationEvents$2", m71961f = "AIChatManager.kt", m71962l = {379, 383, 387, 388, 392, UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE, 406, 407, 416, 423, 431, 439, 445, 454}, m71963m = "emit")
        public static final class a extends AbstractC13433d {

            /* JADX INFO: renamed from: h */
            public Object f73908h;

            /* JADX INFO: renamed from: i */
            public Object f73909i;

            /* JADX INFO: renamed from: j */
            public /* synthetic */ Object f73910j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ h<T> f73911k;

            /* JADX INFO: renamed from: l */
            public int f73912l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(h<? super T> hVar, InterfaceC2014e<? super a> interfaceC2014e) {
                super(interfaceC2014e);
                this.f73911k = hVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) {
                this.f73910j = obj;
                this.f73912l |= Integer.MIN_VALUE;
                return this.f73911k.emit(null, this);
            }
        }

        public h() {
        }

        /* JADX WARN: Code duplicated, block: B:73:0x0277 A[PHI: r8
          0x0277: PHI (r8v54 com.zijun.voicelib.conversation.ConversationEvent) = (r8v51 com.zijun.voicelib.conversation.ConversationEvent), (r8v59 com.zijun.voicelib.conversation.ConversationEvent) binds: [B:71:0x0273, B:19:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:75:0x0297  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:103:0x03d5, code lost:
        
            if (r9.emit(r2, r0) == r1) goto L118;
         */
        /* JADX WARN: Code restructure failed: missing block: B:109:0x0422, code lost:
        
            if (r9.emit(r2, r0) == r1) goto L118;
         */
        /* JADX WARN: Code restructure failed: missing block: B:117:0x0498, code lost:
        
            if (r9.emit(r3, r0) == r1) goto L118;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00df, code lost:
        
            if (r9.emit(r2, r0) == r1) goto L118;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x012c, code lost:
        
            if (r9.emit(r3, r0) == r1) goto L118;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x018f, code lost:
        
            if (r9.m70630z(r2, r0) == r1) goto L118;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x01c6, code lost:
        
            if (r9.emit(r2, r0) == r1) goto L118;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x02cd, code lost:
        
            if (r9.emit(r2, r0) == r1) goto L118;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x0321, code lost:
        
            if (r9.emit(r2, r0) == r1) goto L118;
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x0380, code lost:
        
            if (r9.emit(r2, r0) == r1) goto L118;
         */
        @Override // p035bp.InterfaceC2028e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(ConversationEvent conversationEvent, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
            a aVar;
            ConversationEvent conversationEvent2;
            String str;
            C13150d c13150d;
            String text;
            String chatId;
            if (interfaceC2014e instanceof a) {
                aVar = (a) interfaceC2014e;
                int i10 = aVar.f73912l;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f73912l = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, interfaceC2014e);
                }
            } else {
                aVar = new a(this, interfaceC2014e);
            }
            Object obj = aVar.f73910j;
            Object objM10689f = C2524c.m10689f();
            switch (aVar.f73912l) {
                case 0:
                    C20234p.m95621b(obj);
                    if (!C15526s.m79938b(conversationEvent, ConversationEvent.ListeningStarted.INSTANCE)) {
                        if (conversationEvent instanceof ConversationEvent.RecognizingPartial) {
                            ConversationEvent.RecognizingPartial recognizingPartial = (ConversationEvent.RecognizingPartial) conversationEvent;
                            C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80953a("RecognizingPartial: " + recognizingPartial.getText(), new Object[0]);
                            InterfaceC2057v interfaceC2057v = C13150d.this.f73875o;
                            AbstractC13147a.i iVar = new AbstractC13147a.i(recognizingPartial.getText());
                            aVar.f73908h = C13441l.m71974a(conversationEvent);
                            aVar.f73912l = 2;
                        } else if (conversationEvent instanceof ConversationEvent.RecognizedFinal) {
                            ConversationEvent.RecognizedFinal recognizedFinal = (ConversationEvent.RecognizedFinal) conversationEvent;
                            C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80956h("RecognizedFinal: " + recognizedFinal.getText(), new Object[0]);
                            InterfaceC2057v interfaceC2057v2 = C13150d.this.f73875o;
                            AbstractC13147a.h hVar = new AbstractC13147a.h(recognizedFinal.getText());
                            aVar.f73908h = conversationEvent;
                            aVar.f73912l = 3;
                            if (interfaceC2057v2.emit(hVar, aVar) != objM10689f) {
                                C13150d c13150d2 = C13150d.this;
                                String text2 = ((ConversationEvent.RecognizedFinal) conversationEvent).getText();
                                aVar.f73908h = C13441l.m71974a(conversationEvent);
                                aVar.f73912l = 4;
                            }
                        } else if (C15526s.m79938b(conversationEvent, ConversationEvent.Thinking.INSTANCE)) {
                            C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80956h("Thinking", new Object[0]);
                            InterfaceC2057v interfaceC2057v3 = C13150d.this.f73875o;
                            AbstractC13147a.k kVar = AbstractC13147a.k.f73858a;
                            aVar.f73908h = C13441l.m71974a(conversationEvent);
                            aVar.f73912l = 5;
                        } else if (conversationEvent instanceof ConversationEvent.AnswerStreaming) {
                            C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80953a("AnswerStreaming", new Object[0]);
                            ConversationEvent.AnswerStreaming answerStreaming = (ConversationEvent.AnswerStreaming) conversationEvent;
                            String strClean = MarkdownCleaner.INSTANCE.clean(answerStreaming.getText());
                            InterfaceC2057v interfaceC2057v4 = C13150d.this.f73875o;
                            AbstractC13147a.b bVar = new AbstractC13147a.b(strClean, answerStreaming.getChatId());
                            aVar.f73908h = conversationEvent;
                            aVar.f73909i = strClean;
                            aVar.f73912l = 6;
                            if (interfaceC2057v4.emit(bVar, aVar) != objM10689f) {
                                conversationEvent2 = conversationEvent;
                                str = strClean;
                                C13150d.this.m70612G(str, ((ConversationEvent.AnswerStreaming) conversationEvent2).getChatId());
                                return C20221e0.f100007a;
                            }
                        } else if (conversationEvent instanceof ConversationEvent.AnswerCompleted) {
                            C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80956h("AnswerCompleted", new Object[0]);
                            InterfaceC2057v interfaceC2057v5 = C13150d.this.f73875o;
                            ConversationEvent.AnswerCompleted answerCompleted = (ConversationEvent.AnswerCompleted) conversationEvent;
                            AbstractC13147a.a aVar2 = new AbstractC13147a.a(answerCompleted.getText(), answerCompleted.getChatId());
                            aVar.f73908h = conversationEvent;
                            aVar.f73912l = 7;
                            if (interfaceC2057v5.emit(aVar2, aVar) != objM10689f) {
                                c13150d = C13150d.this;
                                ConversationEvent.AnswerCompleted answerCompleted2 = (ConversationEvent.AnswerCompleted) conversationEvent;
                                text = answerCompleted2.getText();
                                chatId = answerCompleted2.getChatId();
                                aVar.f73908h = C13441l.m71974a(conversationEvent);
                                aVar.f73912l = 8;
                                if (c13150d.m70629y(text, chatId, aVar) != objM10689f) {
                                    C13150d.this.f73871k.m70731a();
                                    C13150d.this.f73872l = 0;
                                    if (!((Boolean) C13150d.this.f73873m.getValue()).booleanValue()) {
                                        C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80953a("TTS已关闭，停止TTS合成和播放", new Object[0]);
                                        C13150d.this.f73869i.setValue(C13431b.m71954a(false));
                                        InterfaceC2057v interfaceC2057v6 = C13150d.this.f73875o;
                                        AbstractC13147a.d dVar = AbstractC13147a.d.f73851a;
                                        aVar.f73908h = C13441l.m71974a(conversationEvent);
                                        aVar.f73912l = 9;
                                        break;
                                    }
                                    return C20221e0.f100007a;
                                }
                            }
                        } else if (C15526s.m79938b(conversationEvent, ConversationEvent.Synthesizing.INSTANCE)) {
                            if (!((Boolean) C13150d.this.f73873m.getValue()).booleanValue()) {
                                C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80953a("Synthesizing skipped (TTS disabled)", new Object[0]);
                                return C20221e0.f100007a;
                            }
                            C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80956h("Synthesizing", new Object[0]);
                            InterfaceC2057v interfaceC2057v7 = C13150d.this.f73875o;
                            AbstractC13147a.j jVar = AbstractC13147a.j.f73857a;
                            aVar.f73908h = C13441l.m71974a(conversationEvent);
                            aVar.f73912l = 10;
                        } else {
                            if (C15526s.m79938b(conversationEvent, ConversationEvent.Playing.INSTANCE)) {
                                if (((Boolean) C13150d.this.f73873m.getValue()).booleanValue()) {
                                    C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80956h("Playing", new Object[0]);
                                    InterfaceC2057v interfaceC2057v8 = C13150d.this.f73875o;
                                    AbstractC13147a.g gVar = AbstractC13147a.g.f73854a;
                                    aVar.f73908h = C13441l.m71974a(conversationEvent);
                                    aVar.f73912l = 11;
                                    break;
                                } else {
                                    C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80953a("Playing skipped (TTS disabled)", new Object[0]);
                                }
                                return C20221e0.f100007a;
                            }
                            if (C15526s.m79938b(conversationEvent, ConversationEvent.PlaybackFinished.INSTANCE)) {
                                C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80956h("PlaybackFinished", new Object[0]);
                                InterfaceC2057v interfaceC2057v9 = C13150d.this.f73875o;
                                AbstractC13147a.f fVar = AbstractC13147a.f.f73853a;
                                aVar.f73908h = C13441l.m71974a(conversationEvent);
                                aVar.f73912l = 12;
                            } else if (C15526s.m79938b(conversationEvent, ConversationEvent.Idle.INSTANCE)) {
                                C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80956h("Idle", new Object[0]);
                                C13150d.this.f73869i.setValue(C13431b.m71954a(false));
                                InterfaceC2057v interfaceC2057v10 = C13150d.this.f73875o;
                                AbstractC13147a.d dVar2 = AbstractC13147a.d.f73851a;
                                aVar.f73908h = C13441l.m71974a(conversationEvent);
                                aVar.f73912l = 13;
                            } else {
                                if (!(conversationEvent instanceof ConversationEvent.Error)) {
                                    C16666h.m83504a();
                                    return null;
                                }
                                ConversationEvent.Error error = (ConversationEvent.Error) conversationEvent;
                                C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80954b("Error: " + error.getError(), new Object[0]);
                                C13150d.this.f73869i.setValue(C13431b.m71954a(false));
                                InterfaceC2057v interfaceC2057v11 = C13150d.this.f73875o;
                                AbstractC13147a.c cVar = new AbstractC13147a.c(error.getError().getMessage());
                                aVar.f73908h = C13441l.m71974a(conversationEvent);
                                aVar.f73912l = 14;
                            }
                        }
                        break;
                    } else {
                        C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80956h("ListeningStarted", new Object[0]);
                        InterfaceC2057v interfaceC2057v12 = C13150d.this.f73875o;
                        AbstractC13147a.e eVar = AbstractC13147a.e.f73852a;
                        aVar.f73908h = C13441l.m71974a(conversationEvent);
                        aVar.f73912l = 1;
                        break;
                    }
                    return objM10689f;
                case 1:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 2:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 3:
                    conversationEvent = (ConversationEvent) aVar.f73908h;
                    C20234p.m95621b(obj);
                    C13150d c13150d3 = C13150d.this;
                    String text3 = ((ConversationEvent.RecognizedFinal) conversationEvent).getText();
                    aVar.f73908h = C13441l.m71974a(conversationEvent);
                    aVar.f73912l = 4;
                    break;
                case 4:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 5:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 6:
                    str = (String) aVar.f73909i;
                    conversationEvent2 = (ConversationEvent) aVar.f73908h;
                    C20234p.m95621b(obj);
                    C13150d.this.m70612G(str, ((ConversationEvent.AnswerStreaming) conversationEvent2).getChatId());
                    return C20221e0.f100007a;
                case 7:
                    conversationEvent = (ConversationEvent) aVar.f73908h;
                    C20234p.m95621b(obj);
                    c13150d = C13150d.this;
                    ConversationEvent.AnswerCompleted answerCompleted3 = (ConversationEvent.AnswerCompleted) conversationEvent;
                    text = answerCompleted3.getText();
                    chatId = answerCompleted3.getChatId();
                    aVar.f73908h = C13441l.m71974a(conversationEvent);
                    aVar.f73912l = 8;
                    if (c13150d.m70629y(text, chatId, aVar) != objM10689f) {
                        C13150d.this.f73871k.m70731a();
                        C13150d.this.f73872l = 0;
                        if (!((Boolean) C13150d.this.f73873m.getValue()).booleanValue()) {
                            C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80953a("TTS已关闭，停止TTS合成和播放", new Object[0]);
                            C13150d.this.f73869i.setValue(C13431b.m71954a(false));
                            InterfaceC2057v interfaceC2057v13 = C13150d.this.f73875o;
                            AbstractC13147a.d dVar3 = AbstractC13147a.d.f73851a;
                            aVar.f73908h = C13441l.m71974a(conversationEvent);
                            aVar.f73912l = 9;
                            break;
                        }
                        return C20221e0.f100007a;
                    }
                    return objM10689f;
                case 8:
                    conversationEvent = (ConversationEvent) aVar.f73908h;
                    C20234p.m95621b(obj);
                    C13150d.this.f73871k.m70731a();
                    C13150d.this.f73872l = 0;
                    if (!((Boolean) C13150d.this.f73873m.getValue()).booleanValue()) {
                        C15836a.f84054a.m80962q(C13150d.this.f73861a).mo80953a("TTS已关闭，停止TTS合成和播放", new Object[0]);
                        C13150d.this.f73869i.setValue(C13431b.m71954a(false));
                        InterfaceC2057v interfaceC2057v14 = C13150d.this.f73875o;
                        AbstractC13147a.d dVar4 = AbstractC13147a.d.f73851a;
                        aVar.f73908h = C13441l.m71974a(conversationEvent);
                        aVar.f73912l = 9;
                        break;
                    }
                    return C20221e0.f100007a;
                case 9:
                    C20234p.m95621b(obj);
                    VoiceConversationManager voiceConversationManager = C13150d.this.f73863c;
                    if (voiceConversationManager != null) {
                        voiceConversationManager.cancel();
                    }
                    return C20221e0.f100007a;
                case 10:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 11:
                    C20234p.m95621b(obj);
                    C13150d.this.f73877q.set(true);
                    return C20221e0.f100007a;
                case 12:
                    C20234p.m95621b(obj);
                    C13150d.this.f73877q.set(false);
                    return C20221e0.f100007a;
                case 13:
                    C20234p.m95621b(obj);
                    C13150d.this.f73877q.set(false);
                    if (C13150d.this.f73878r.compareAndSet(true, false)) {
                        C13150d.this.m70618M();
                    }
                    return C20221e0.f100007a;
                case 14:
                    C20234p.m95621b(obj);
                    C13150d.this.f73877q.set(false);
                    return C20221e0.f100007a;
                default:
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }
    }

    /* JADX INFO: renamed from: dl.d$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIChatManager", m71961f = "AIChatManager.kt", m71962l = {369}, m71963m = "observeConversationState")
    public static final class i extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f73913h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f73914i;

        /* JADX INFO: renamed from: k */
        public int f73916k;

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f73914i = obj;
            this.f73916k |= Integer.MIN_VALUE;
            return C13150d.this.m70614I(null, this);
        }
    }

    /* JADX INFO: renamed from: dl.d$j */
    public static final class j<T> implements InterfaceC2028e {
        public j() {
        }

        @Override // p035bp.InterfaceC2028e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(ConversationState conversationState, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            C13150d.this.f73869i.setValue(C13431b.m71954a(!(conversationState instanceof ConversationState.Idle)));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: dl.d$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIChatManager$startListening$1$1", m71961f = "AIChatManager.kt", m71962l = {253}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f73918h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ VoiceConversationManager f73919i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super k> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f73919i = voiceConversationManager;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new k(this.f73919i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f73918h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                VoiceConversationManager voiceConversationManager = this.f73919i;
                this.f73918h = 1;
                if (voiceConversationManager.startListening(this) == objM10689f) {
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

    /* JADX INFO: renamed from: dl.d$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIChatManager$stopListening$1$1", m71961f = "AIChatManager.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_COMPASS_LAYER}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f73920h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ VoiceConversationManager f73921i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super l> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f73921i = voiceConversationManager;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new l(this.f73921i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f73920h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                VoiceConversationManager voiceConversationManager = this.f73921i;
                this.f73920h = 1;
                if (voiceConversationManager.stopListening(this) == objM10689f) {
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

    public C13150d() {
        InterfaceC2058w<Boolean> interfaceC2058wM8759a = C2045m0.m8759a(Boolean.FALSE);
        this.f73869i = interfaceC2058wM8759a;
        this.f73870j = C2030f.m8696b(interfaceC2058wM8759a);
        this.f73871k = new C13163q(0L, 0, null, 7, null);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a2 = C2045m0.m8759a(Boolean.valueOf(C21275b0.f103086a.m99167a("ai_chat_tts_enabled", true)));
        this.f73873m = interfaceC2058wM8759a2;
        this.f73874n = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2057v<AbstractC13147a> interfaceC2057vM8676b = C2025c0.m8676b(0, 20, null, 5, null);
        this.f73875o = interfaceC2057vM8676b;
        this.f73876p = C2030f.m8695a(interfaceC2057vM8676b);
        this.f73877q = new AtomicBoolean(false);
        this.f73878r = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: a */
    public static C13150d m70589a() {
        return new C13150d();
    }

    /* JADX INFO: renamed from: b */
    public static Opus m70590b() {
        Opus opus = new Opus();
        opus.decoderInit(Constants.SampleRate.Companion._16000(), Constants.Channels.Companion.mono());
        return opus;
    }

    /* JADX INFO: renamed from: A */
    public final void m70606A(Context context) {
        String strM93824Q;
        context.getClass();
        C15509j c15509j = null;
        int i10 = 0;
        if (!m70609D()) {
            if (!this.f73864d.get()) {
                C15836a.f84054a.m80962q(this.f73861a).mo80953a("服务商设备，跳过讯飞 SparkChain 初始化", new Object[0]);
                return;
            }
            C15836a.f84054a.m80962q(this.f73861a).mo80956h("服务商设备，释放讯飞 SparkChain（AI 供应商互斥）", new Object[0]);
            SparkChainInitializer sparkChainInitializer = this.f73865e;
            if (sparkChainInitializer != null) {
                sparkChainInitializer.release();
            }
            this.f73864d.set(false);
            this.f73866f = null;
            return;
        }
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        String str = (strM99174n == null || (strM93824Q = C19606c0.m93824Q(strM99174n, SystemInfoUtil.COLON, "", false, 4, null)) == null) ? "" : strM93824Q;
        String str2 = this.f73866f;
        if (str2 != null && !C15526s.m79938b(str2, str) && str.length() > 0) {
            C15836a.f84054a.m80962q(this.f73861a).mo80953a("MAC changed from " + this.f73866f + " to " + str + ", reinitializing SparkChain...", new Object[0]);
            SparkChainInitializer sparkChainInitializer2 = this.f73865e;
            if (sparkChainInitializer2 != null) {
                sparkChainInitializer2.release();
            }
            this.f73864d.set(false);
        }
        int i11 = 1;
        if (!this.f73864d.compareAndSet(false, true)) {
            C15836a.f84054a.m80962q(this.f73861a).mo80953a("AIChatManager already initialized", new Object[0]);
            return;
        }
        this.f73866f = str;
        SparkChainInitializer sparkChainInitializer3 = new SparkChainInitializer();
        this.f73865e = sparkChainInitializer3;
        C20852i.m97865d(this.f73862b, null, null, new d(sparkChainInitializer3, context, str, this, null), 3, null);
        SparkChainEngineFactory sparkChainEngineFactory = new SparkChainEngineFactory(null, 1, null);
        IAsrEngine iAsrEngineCreateAsrEngine = sparkChainEngineFactory.createAsrEngine();
        ILlmEngine iLlmEngineCreateLlmEngine = sparkChainEngineFactory.createLlmEngine();
        ITtsEngine iTtsEngineCreateTtsEngine = sparkChainEngineFactory.createTtsEngine();
        AudioPlayer audioPlayer = new AudioPlayer(i10, i11, c15509j);
        String string = context.getString(R.string.asr_no_recognition_result_prompt);
        string.getClass();
        VoiceConversationManager voiceConversationManager = new VoiceConversationManager(iAsrEngineCreateAsrEngine, iLlmEngineCreateLlmEngine, iTtsEngineCreateTtsEngine, audioPlayer, null, null, string, 48, null);
        this.f73863c = voiceConversationManager;
        m70622r();
        C20852i.m97865d(this.f73862b, null, null, new e(voiceConversationManager, null), 3, null);
        C20852i.m97865d(this.f73862b, null, null, new f(voiceConversationManager, null), 3, null);
        C15836a.f84054a.m80962q(this.f73861a).mo80956h("AIChatManager initialized", new Object[0]);
    }

    /* JADX INFO: renamed from: B */
    public final boolean m70607B() {
        VoiceConversationManager voiceConversationManager;
        InterfaceC2041k0<ConversationState> stateFlow;
        ConversationState value;
        if (!this.f73869i.getValue().booleanValue() || (voiceConversationManager = this.f73863c) == null || (stateFlow = voiceConversationManager.getStateFlow()) == null || (value = stateFlow.getValue()) == null) {
            return false;
        }
        return (value instanceof ConversationState.Thinking) || (value instanceof ConversationState.Answering);
    }

    /* JADX INFO: renamed from: C */
    public final InterfaceC2041k0<Boolean> m70608C() {
        return this.f73870j;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m70609D() {
        C21275b0 c21275b0 = C21275b0.f103086a;
        byte[] bArrM99168c = c21275b0.m99168c("function_bytes", new byte[0]);
        if (bArrM99168c.length >= 16 && C21328y0.f103277a.m99412h(bArrM99168c, 71) == 1) {
            AIFunctionReturn aIFunctionReturn = (AIFunctionReturn) c21275b0.m99172k().m63907f("ai_function_config", AIFunctionReturn.class);
            Integer numValueOf = aIFunctionReturn != null ? Integer.valueOf(aIFunctionReturn.getProvider()) : null;
            if (numValueOf != null && numValueOf.intValue() == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m70610E() {
        InterfaceC2041k0<ConversationState> stateFlow;
        VoiceConversationManager voiceConversationManager = this.f73863c;
        return ((voiceConversationManager == null || (stateFlow = voiceConversationManager.getStateFlow()) == null) ? null : stateFlow.getValue()) instanceof ConversationState.Answering;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m70611F() {
        return this.f73873m.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: G */
    public final void m70612G(String str, String str2) {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: H */
    public final Object m70613H(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        g gVar;
        if (interfaceC2014e instanceof g) {
            gVar = (g) interfaceC2014e;
            int i10 = gVar.f73906k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f73906k = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC2014e);
            }
        } else {
            gVar = new g(interfaceC2014e);
        }
        Object obj = gVar.f73904i;
        Object objM10689f = C2524c.m10689f();
        int i11 = gVar.f73906k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            InterfaceC2021a0<ConversationEvent> eventFlow = voiceConversationManager.getEventFlow();
            h hVar = new h();
            gVar.f73903h = C13441l.m71974a(voiceConversationManager);
            gVar.f73906k = 1;
            if (eventFlow.mo1397a(hVar, gVar) == objM10689f) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: I */
    public final Object m70614I(VoiceConversationManager voiceConversationManager, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        i iVar;
        if (interfaceC2014e instanceof i) {
            iVar = (i) interfaceC2014e;
            int i10 = iVar.f73916k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f73916k = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(interfaceC2014e);
            }
        } else {
            iVar = new i(interfaceC2014e);
        }
        Object obj = iVar.f73914i;
        Object objM10689f = C2524c.m10689f();
        int i11 = iVar.f73916k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            InterfaceC2041k0<ConversationState> stateFlow = voiceConversationManager.getStateFlow();
            j jVar = new j();
            iVar.f73913h = C13441l.m71974a(voiceConversationManager);
            iVar.f73916k = 1;
            if (stateFlow.mo1397a(jVar, iVar) == objM10689f) {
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

    /* JADX INFO: renamed from: J */
    public final boolean m70615J(String str) {
        VoiceConversationManager voiceConversationManager;
        str.getClass();
        if (C19614g0.m93923o0(str) || (voiceConversationManager = this.f73863c) == null || this.f73869i.getValue().booleanValue()) {
            return false;
        }
        boolean zSendTextMessage = voiceConversationManager.sendTextMessage(str);
        if (zSendTextMessage) {
            this.f73869i.setValue(Boolean.TRUE);
        }
        return zSendTextMessage;
    }

    /* JADX INFO: renamed from: K */
    public final void m70616K(int i10) {
        this.f73867g.set(i10);
        C15836a.f84054a.m80962q(this.f73861a).mo80953a("设置AI类型: " + i10, new Object[0]);
        m70622r();
    }

    /* JADX INFO: renamed from: L */
    public final void m70617L(boolean z10) {
        boolean zBooleanValue = this.f73873m.getValue().booleanValue();
        this.f73873m.setValue(Boolean.valueOf(z10));
        C21275b0.f103086a.m99175p("ai_chat_tts_enabled", Boolean.valueOf(z10));
        if (zBooleanValue && !z10 && this.f73869i.getValue().booleanValue()) {
            C15836a.f84054a.m80962q(this.f73861a).mo80953a("TTS关闭，停止当前播放", new Object[0]);
            VoiceConversationManager voiceConversationManager = this.f73863c;
            if (voiceConversationManager != null) {
                voiceConversationManager.cancel();
            }
        }
        C15836a.f84054a.m80962q(this.f73861a).mo80953a("TTS开关已".concat(z10 ? "开启" : "关闭"), new Object[0]);
    }

    /* JADX INFO: renamed from: M */
    public final void m70618M() {
        VoiceConversationManager voiceConversationManager = this.f73863c;
        if (voiceConversationManager != null) {
            boolean z10 = this.f73877q.get();
            boolean zBooleanValue = this.f73869i.getValue().booleanValue();
            if (z10 || zBooleanValue) {
                this.f73878r.set(true);
                voiceConversationManager.cancel();
            } else {
                voiceConversationManager.forceReset();
                C20852i.m97865d(this.f73862b, null, null, new k(voiceConversationManager, null), 3, null);
                BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 1);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m70619N() {
        VoiceConversationManager voiceConversationManager = this.f73863c;
        if (voiceConversationManager != null) {
            voiceConversationManager.cancel();
        }
        this.f73869i.setValue(Boolean.FALSE);
        this.f73871k.m70731a();
    }

    /* JADX INFO: renamed from: O */
    public final void m70620O() {
        VoiceConversationManager voiceConversationManager = this.f73863c;
        if (voiceConversationManager != null) {
            C20852i.m97865d(this.f73862b, null, null, new l(voiceConversationManager, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: P */
    public final String m70621P(String str) {
        if (str.length() <= 150) {
            return str;
        }
        return C19618i0.m93942u1(str, BNExpandConstraintLayout.MIN_DISTANCE) + "...";
    }

    /* JADX INFO: renamed from: r */
    public final void m70622r() {
        VoiceConversationManager voiceConversationManager = this.f73863c;
        if (voiceConversationManager == null) {
            return;
        }
        VoiceConversationManager.configure$default(voiceConversationManager, new AsrConfig(AsrConfig.LANGUAGE_CHINESE, AsrConfig.DOMAIN_IAT, null, 16000, 0, false, false, null, 244, null), new LlmConfig(LlmConfig.DOMAIN_GENERAL_V35, 0.5f, 4096, 4, 5, null, 32, null), new TtsConfig("x4_yezi", 55, 55, 80, 16000), null, 8, null);
    }

    /* JADX INFO: renamed from: s */
    public final String m70623s() {
        C21275b0 c21275b0 = C21275b0.f103086a;
        String strM99174n = c21275b0.m99174n(HttpConstants.HTTP_USER_ID, "");
        if (strM99174n != null && strM99174n.length() != 0) {
            return strM99174n;
        }
        C15836a.f84054a.m80962q(this.f73861a).mo80954b("userID未初始化", new Object[0]);
        String string = UUID.randomUUID().toString();
        c21275b0.m99175p(HttpConstants.HTTP_USER_ID, string);
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: t */
    public final void m70624t(byte[] bArr) {
        bArr.getClass();
        VoiceConversationManager voiceConversationManager = this.f73863c;
        if (voiceConversationManager == null) {
            return;
        }
        int length = bArr.length / 40;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 * 40;
            i10++;
            byte[] bArrDecode$default = Opus.decode$default(m70627w(), C20796n.m97690f0(bArr, C18912h.m91904p(i11, i10 * 40)), Constants.FrameSize.Companion._320(), 0, 4, (Object) null);
            if (bArrDecode$default != null) {
                voiceConversationManager.feedAudioData(bArrDecode$default);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m70625u() {
        VoiceConversationManager voiceConversationManager = this.f73863c;
        if (voiceConversationManager != null) {
            voiceConversationManager.forceReset();
        }
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceC2021a0<AbstractC13147a> m70626v() {
        return this.f73876p;
    }

    /* JADX INFO: renamed from: w */
    public final Opus m70627w() {
        return (Opus) this.f73868h.getValue();
    }

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<Boolean> m70628x() {
        return this.f73874n;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: y */
    public final Object m70629y(String str, String str2, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        b bVar;
        int i10;
        String str3;
        String str4;
        String str5;
        String str6;
        if (interfaceC2014e instanceof b) {
            bVar = (b) interfaceC2014e;
            int i11 = bVar.f73885n;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bVar.f73885n = i11 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2014e);
            }
        } else {
            bVar = new b(interfaceC2014e);
        }
        Object obj = bVar.f73883l;
        Object objM10689f = C2524c.m10689f();
        int i12 = bVar.f73885n;
        try {
            if (i12 == 0) {
                C20234p.m95621b(obj);
                String strM70623s = m70623s();
                int i13 = this.f73867g.get();
                InterfaceC16071g1 interfaceC16071g1Mo66938l = C17726d0.f90531a.m86442b().mo66938l();
                C16509h c16509h = new C16509h(0, str, 0, System.currentTimeMillis(), 0, strM70623s, null, str2, i13, 81, null);
                i10 = i13;
                bVar.f73879h = str;
                str3 = str2;
                bVar.f73880i = str3;
                bVar.f73881j = strM70623s;
                bVar.f73882k = i10;
                bVar.f73885n = 1;
                if (interfaceC16071g1Mo66938l.mo81834a(c16509h, bVar) != objM10689f) {
                    str4 = strM70623s;
                    str5 = str;
                }
                return objM10689f;
            }
            if (i12 == 1) {
                i10 = bVar.f73882k;
                str4 = (String) bVar.f73881j;
                String str7 = (String) bVar.f73880i;
                str5 = (String) bVar.f73879h;
                C20234p.m95621b(obj);
                str3 = str7;
            } else {
                if (i12 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str6 = (String) bVar.f73879h;
                C20234p.m95621b(obj);
            }
            str5 = str6;
            String strM70621P = m70621P(str5);
            BTCommandManager.getInstance().command_a2d_sendChatAI_ResTxt(strM70621P);
            BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 7);
            C15836a.f84054a.m80962q(this.f73861a).mo80959n("BLE完成帧已发: 全文 len=" + str5.length() + ", 下发 len=" + strM70621P.length() + ", 顺序 ResTxt→OPST(0x07)", new Object[0]);
            return C20221e0.f100007a;
            if (str3 != null && str3.length() != 0) {
                InterfaceC16071g1 interfaceC16071g1Mo66938l2 = C17726d0.f90531a.m86442b().mo66938l();
                bVar.f73879h = str5;
                bVar.f73880i = C13441l.m71974a(str3);
                bVar.f73881j = C13441l.m71974a(str4);
                bVar.f73882k = i10;
                bVar.f73885n = 2;
                if (interfaceC16071g1Mo66938l2.mo81837d(str4, str3, bVar) != objM10689f) {
                    str6 = str5;
                    str5 = str6;
                }
                return objM10689f;
            }
            String strM70621P2 = m70621P(str5);
            BTCommandManager.getInstance().command_a2d_sendChatAI_ResTxt(strM70621P2);
            BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 7);
            C15836a.f84054a.m80962q(this.f73861a).mo80959n("BLE完成帧已发: 全文 len=" + str5.length() + ", 下发 len=" + strM70621P2.length() + ", 顺序 ResTxt→OPST(0x07)", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.f73861a).mo80955c(e10, "保存AI消息失败", new Object[0]);
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: z */
    public final Object m70630z(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        c cVar;
        String str2;
        if (interfaceC2014e instanceof c) {
            cVar = (c) interfaceC2014e;
            int i10 = cVar.f73891m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f73891m = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2014e);
            }
        } else {
            cVar = new c(interfaceC2014e);
        }
        Object obj = cVar.f73889k;
        Object objM10689f = C2524c.m10689f();
        int i11 = cVar.f73891m;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                String strM70623s = m70623s();
                int i12 = this.f73867g.get();
                InterfaceC16071g1 interfaceC16071g1Mo66938l = C17726d0.f90531a.m86442b().mo66938l();
                C16509h c16509h = new C16509h(0, str, 1, System.currentTimeMillis(), 0, strM70623s, null, null, i12, 209, null);
                cVar.f73886h = str;
                cVar.f73887i = C13441l.m71974a(strM70623s);
                cVar.f73888j = i12;
                cVar.f73891m = 1;
                if (interfaceC16071g1Mo66938l.mo81834a(c16509h, cVar) == objM10689f) {
                    return objM10689f;
                }
                str2 = str;
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str2 = (String) cVar.f73886h;
                C20234p.m95621b(obj);
            }
            BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 5);
            BTCommandManager.getInstance().command_a2d_sendChatAI_ReqTxt(str2);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.f73861a).mo80955c(e10, "保存用户消息失败", new Object[0]);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: dl.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C13150d m70631a() {
            return (C13150d) C13150d.f73860t.getValue();
        }

        public a() {
        }
    }
}
