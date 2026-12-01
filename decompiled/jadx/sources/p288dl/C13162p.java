package p288dl;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.qix.library.sdk.BTCommandManager;
import com.theeasiestway.opus.Constants;
import com.theeasiestway.opus.Opus;
import com.zijun.voicelib.iflytek.factory.AsrType;
import com.zijun.voicelib.iflytek.factory.SparkChainEngineFactory;
import com.zijun.voicelib.interpretation.IInterpretationTranslateService;
import com.zijun.voicelib.interpretation.InterpretationConfig;
import com.zijun.voicelib.interpretation.InterpretationEvent;
import com.zijun.voicelib.interpretation.InterpretationState;
import com.zijun.voicelib.interpretation.InterpretationTranslateResult;
import com.zijun.voicelib.interpretation.SimultaneousInterpretationManager;
import com.zijun.voicelib.player.AudioPlayer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import org.bouncycastle.math.Primes;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p311el.AbstractC13410o;
import p311el.C13402g;
import p311el.EnumC13403h;
import p311el.InterfaceC13408m;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p508o6.C16666h;
import p614rp.C18248r0;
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
import to.C18912h;

/* JADX INFO: renamed from: dl.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C13162p {

    /* JADX INFO: renamed from: l */
    public static final a f74089l = new a(null);

    /* JADX INFO: renamed from: m */
    public static final InterfaceC20227i<C13162p> f74090m = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: dl.n
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13162p.m70708b();
        }
    });

    /* JADX INFO: renamed from: d */
    public SimultaneousInterpretationManager f74094d;

    /* JADX INFO: renamed from: g */
    public final InterfaceC2058w<Boolean> f74097g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC2041k0<Boolean> f74098h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC2057v<AbstractC13159m> f74099i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC2021a0<AbstractC13159m> f74100j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC20227i f74101k;

    /* JADX INFO: renamed from: a */
    public final String f74091a = "AIInterpretationManager";

    /* JADX INFO: renamed from: b */
    public final InterfaceC20877n0 f74092b = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f74093c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e */
    public InterpretationConfig f74095e = new InterpretationConfig(null, null, false, false, null, 0, 0, 0, false, 511, null);

    /* JADX INFO: renamed from: f */
    public final InterfaceC13408m f74096f = C13402g.f75299a.m71939r(EnumC13403h.CT_HELPER);

    /* JADX INFO: renamed from: dl.p$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIInterpretationManager$init$1$1", m71961f = "AIInterpretationManager.kt", m71962l = {138}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74102h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SimultaneousInterpretationManager f74104j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SimultaneousInterpretationManager simultaneousInterpretationManager, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f74104j = simultaneousInterpretationManager;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13162p.this.new b(this.f74104j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74102h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C13162p c13162p = C13162p.this;
                SimultaneousInterpretationManager simultaneousInterpretationManager = this.f74104j;
                this.f74102h = 1;
                if (c13162p.m70724r(simultaneousInterpretationManager, this) == objM10689f) {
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

    /* JADX INFO: renamed from: dl.p$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIInterpretationManager$init$1$2", m71961f = "AIInterpretationManager.kt", m71962l = {139}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74105h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SimultaneousInterpretationManager f74107j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SimultaneousInterpretationManager simultaneousInterpretationManager, InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f74107j = simultaneousInterpretationManager;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13162p.this.new c(this.f74107j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74105h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C13162p c13162p = C13162p.this;
                SimultaneousInterpretationManager simultaneousInterpretationManager = this.f74107j;
                this.f74105h = 1;
                if (c13162p.m70723q(simultaneousInterpretationManager, this) == objM10689f) {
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

    /* JADX INFO: renamed from: dl.p$d */
    public static final class d implements IInterpretationTranslateService {

        /* JADX INFO: renamed from: dl.p$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIInterpretationManager$init$translateServiceAdapter$1", m71961f = "AIInterpretationManager.kt", m71962l = {100}, m71963m = "translate")
        public static final class a extends AbstractC13433d {

            /* JADX INFO: renamed from: h */
            public Object f74109h;

            /* JADX INFO: renamed from: i */
            public Object f74110i;

            /* JADX INFO: renamed from: j */
            public Object f74111j;

            /* JADX INFO: renamed from: k */
            public Object f74112k;

            /* JADX INFO: renamed from: l */
            public /* synthetic */ Object f74113l;

            /* JADX INFO: renamed from: n */
            public int f74115n;

            public a(InterfaceC2014e<? super a> interfaceC2014e) {
                super(interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) {
                this.f74113l = obj;
                this.f74115n |= Integer.MIN_VALUE;
                return d.this.translate(null, null, null, null, this);
            }
        }

        public d() {
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        @Override // com.zijun.voicelib.interpretation.IInterpretationTranslateService
        public Object translate(String str, String str2, String str3, String str4, InterfaceC2014e<? super InterpretationTranslateResult> interfaceC2014e) throws Throwable {
            a aVar;
            if (interfaceC2014e instanceof a) {
                aVar = (a) interfaceC2014e;
                int i10 = aVar.f74115n;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f74115n = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC2014e);
                }
            } else {
                aVar = new a(interfaceC2014e);
            }
            a aVar2 = aVar;
            Object objTranslate = aVar2.f74113l;
            Object objM10689f = C2524c.m10689f();
            int i11 = aVar2.f74115n;
            if (i11 == 0) {
                C20234p.m95621b(objTranslate);
                InterfaceC13408m interfaceC13408m = C13162p.this.f74096f;
                aVar2.f74109h = C13441l.m71974a(str);
                aVar2.f74110i = C13441l.m71974a(str2);
                aVar2.f74111j = C13441l.m71974a(str3);
                aVar2.f74112k = C13441l.m71974a(str4);
                aVar2.f74115n = 1;
                objTranslate = interfaceC13408m.translate(str, str2, str3, str4, aVar2);
                if (objTranslate == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(objTranslate);
            }
            AbstractC13410o abstractC13410o = (AbstractC13410o) objTranslate;
            if (abstractC13410o instanceof AbstractC13410o.b) {
                return new InterpretationTranslateResult.Success(((AbstractC13410o.b) abstractC13410o).m71950a());
            }
            if (abstractC13410o instanceof AbstractC13410o.a) {
                AbstractC13410o.a aVar3 = (AbstractC13410o.a) abstractC13410o;
                return new InterpretationTranslateResult.Error(aVar3.m71948a(), aVar3.m71949b());
            }
            C16666h.m83504a();
            return null;
        }
    }

    /* JADX INFO: renamed from: dl.p$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIInterpretationManager", m71961f = "AIInterpretationManager.kt", m71962l = {Primes.SMALL_FACTOR_LIMIT}, m71963m = "observeEvents")
    public static final class e extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f74116h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f74117i;

        /* JADX INFO: renamed from: k */
        public int f74119k;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f74117i = obj;
            this.f74119k |= Integer.MIN_VALUE;
            return C13162p.this.m70723q(null, this);
        }
    }

    /* JADX INFO: renamed from: dl.p$f */
    public static final class f<T> implements InterfaceC2028e {

        /* JADX INFO: renamed from: dl.p$f$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIInterpretationManager$observeEvents$2", m71961f = "AIInterpretationManager.kt", m71962l = {215, 219, 223, 230, 234, 239, 244, 248, 252, BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED, BNMapObserver.EventMapView.EVENT_CLICKED_COMPASS_LAYER}, m71963m = "emit")
        public static final class a extends AbstractC13433d {

            /* JADX INFO: renamed from: h */
            public Object f74121h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f74122i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ f<T> f74123j;

            /* JADX INFO: renamed from: k */
            public int f74124k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(f<? super T> fVar, InterfaceC2014e<? super a> interfaceC2014e) {
                super(interfaceC2014e);
                this.f74123j = fVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) {
                this.f74122i = obj;
                this.f74124k |= Integer.MIN_VALUE;
                return this.f74123j.emit(null, this);
            }
        }

        public f() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00c0, code lost:
        
            if (r9.emit(r2, r0) == r1) goto L98;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x010d, code lost:
        
            if (r9.emit(r3, r0) == r1) goto L98;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x015a, code lost:
        
            if (r9.emit(r4, r0) == r1) goto L98;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x01d2, code lost:
        
            if (r9.emit(r3, r0) == r1) goto L98;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x021f, code lost:
        
            if (r9.emit(r3, r0) == r1) goto L98;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x0268, code lost:
        
            if (r9.emit(r3, r0) == r1) goto L98;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x02ac, code lost:
        
            if (r9.emit(r2, r0) == r1) goto L98;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x02e4, code lost:
        
            if (r9.emit(r2, r0) == r1) goto L98;
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x0338, code lost:
        
            if (r9.emit(r3, r0) == r1) goto L98;
         */
        /* JADX WARN: Code restructure failed: missing block: B:90:0x037d, code lost:
        
            if (r9.emit(r2, r0) == r1) goto L98;
         */
        /* JADX WARN: Code restructure failed: missing block: B:97:0x03df, code lost:
        
            if (r9.emit(r3, r0) == r1) goto L98;
         */
        @Override // p035bp.InterfaceC2028e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(InterpretationEvent interpretationEvent, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
            a aVar;
            if (interfaceC2014e instanceof a) {
                aVar = (a) interfaceC2014e;
                int i10 = aVar.f74124k;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f74124k = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, interfaceC2014e);
                }
            } else {
                aVar = new a(this, interfaceC2014e);
            }
            Object obj = aVar.f74122i;
            Object objM10689f = C2524c.m10689f();
            switch (aVar.f74124k) {
                case 0:
                    C20234p.m95621b(obj);
                    if (!C15526s.m79938b(interpretationEvent, InterpretationEvent.Started.INSTANCE)) {
                        if (interpretationEvent instanceof InterpretationEvent.TranscribingPartial) {
                            InterpretationEvent.TranscribingPartial transcribingPartial = (InterpretationEvent.TranscribingPartial) interpretationEvent;
                            C15836a.f84054a.m80962q(C13162p.this.f74091a).mo80953a("TranscribingPartial: " + transcribingPartial.getText(), new Object[0]);
                            InterfaceC2057v interfaceC2057v = C13162p.this.f74099i;
                            AbstractC13159m.i iVar = new AbstractC13159m.i(transcribingPartial.getText());
                            aVar.f74121h = C13441l.m71974a(interpretationEvent);
                            aVar.f74124k = 2;
                        } else if (interpretationEvent instanceof InterpretationEvent.TranscribedSentence) {
                            InterpretationEvent.TranscribedSentence transcribedSentence = (InterpretationEvent.TranscribedSentence) interpretationEvent;
                            C15836a.f84054a.m80962q(C13162p.this.f74091a).mo80956h("TranscribedSentence: " + transcribedSentence.getText(), new Object[0]);
                            InterfaceC2057v interfaceC2057v2 = C13162p.this.f74099i;
                            AbstractC13159m.h hVar = new AbstractC13159m.h(transcribedSentence.getText(), transcribedSentence.getSid());
                            aVar.f74121h = interpretationEvent;
                            aVar.f74124k = 3;
                        } else if (interpretationEvent instanceof InterpretationEvent.TranslationStarted) {
                            InterpretationEvent.TranslationStarted translationStarted = (InterpretationEvent.TranslationStarted) interpretationEvent;
                            C15836a.f84054a.m80962q(C13162p.this.f74091a).mo80956h("TranslationStarted: " + translationStarted.getSourceText(), new Object[0]);
                            InterfaceC2057v interfaceC2057v3 = C13162p.this.f74099i;
                            AbstractC13159m.k kVar = new AbstractC13159m.k(translationStarted.getSourceText());
                            aVar.f74121h = C13441l.m71974a(interpretationEvent);
                            aVar.f74124k = 4;
                        } else if (interpretationEvent instanceof InterpretationEvent.TranslationCompleted) {
                            InterpretationEvent.TranslationCompleted translationCompleted = (InterpretationEvent.TranslationCompleted) interpretationEvent;
                            C15836a.f84054a.m80962q(C13162p.this.f74091a).mo80956h("TranslationCompleted: " + translationCompleted.getTranslatedText(), new Object[0]);
                            InterfaceC2057v interfaceC2057v4 = C13162p.this.f74099i;
                            AbstractC13159m.j jVar = new AbstractC13159m.j(translationCompleted.getTranslatedText());
                            aVar.f74121h = C13441l.m71974a(interpretationEvent);
                            aVar.f74124k = 5;
                        } else if (interpretationEvent instanceof InterpretationEvent.SynthesisStarted) {
                            InterpretationEvent.SynthesisStarted synthesisStarted = (InterpretationEvent.SynthesisStarted) interpretationEvent;
                            C15836a.f84054a.m80962q(C13162p.this.f74091a).mo80956h("SynthesisStarted: " + synthesisStarted.getText(), new Object[0]);
                            InterfaceC2057v interfaceC2057v5 = C13162p.this.f74099i;
                            AbstractC13159m.g gVar = new AbstractC13159m.g(synthesisStarted.getText());
                            aVar.f74121h = interpretationEvent;
                            aVar.f74124k = 6;
                        } else if (C15526s.m79938b(interpretationEvent, InterpretationEvent.PlaybackStarted.INSTANCE)) {
                            C15836a.f84054a.m80962q(C13162p.this.f74091a).mo80956h("PlaybackStarted", new Object[0]);
                            InterfaceC2057v interfaceC2057v6 = C13162p.this.f74099i;
                            AbstractC13159m.d dVar = AbstractC13159m.d.f74080a;
                            aVar.f74121h = C13441l.m71974a(interpretationEvent);
                            aVar.f74124k = 7;
                        } else if (C15526s.m79938b(interpretationEvent, InterpretationEvent.PlaybackCompleted.INSTANCE)) {
                            C15836a.f84054a.m80962q(C13162p.this.f74091a).mo80956h("PlaybackCompleted", new Object[0]);
                            InterfaceC2057v interfaceC2057v7 = C13162p.this.f74099i;
                            AbstractC13159m.c cVar = AbstractC13159m.c.f74079a;
                            aVar.f74121h = C13441l.m71974a(interpretationEvent);
                            aVar.f74124k = 8;
                        } else if (interpretationEvent instanceof InterpretationEvent.AudioDataReady) {
                            InterpretationEvent.AudioDataReady audioDataReady = (InterpretationEvent.AudioDataReady) interpretationEvent;
                            C15836a.f84054a.m80962q(C13162p.this.f74091a).mo80956h("AudioDataReady: " + audioDataReady.getAudioData().length + " bytes", new Object[0]);
                            InterfaceC2057v interfaceC2057v8 = C13162p.this.f74099i;
                            AbstractC13159m.a aVar2 = new AbstractC13159m.a(audioDataReady.getAudioData());
                            aVar.f74121h = C13441l.m71974a(interpretationEvent);
                            aVar.f74124k = 9;
                        } else if (C15526s.m79938b(interpretationEvent, InterpretationEvent.Stopped.INSTANCE)) {
                            C15836a.f84054a.m80962q(C13162p.this.f74091a).mo80956h("Stopped", new Object[0]);
                            C13162p.this.f74097g.setValue(C13431b.m71954a(false));
                            InterfaceC2057v interfaceC2057v9 = C13162p.this.f74099i;
                            AbstractC13159m.f fVar = AbstractC13159m.f.f74082a;
                            aVar.f74121h = C13441l.m71974a(interpretationEvent);
                            aVar.f74124k = 10;
                        } else {
                            if (!(interpretationEvent instanceof InterpretationEvent.Error)) {
                                C16666h.m83504a();
                                return null;
                            }
                            InterpretationEvent.Error error = (InterpretationEvent.Error) interpretationEvent;
                            C15836a.f84054a.m80962q(C13162p.this.f74091a).mo80954b("Error: " + error.getError().getMessage(), new Object[0]);
                            C13162p.this.f74097g.setValue(C13431b.m71954a(false));
                            InterfaceC2057v interfaceC2057v10 = C13162p.this.f74099i;
                            AbstractC13159m.b bVar = new AbstractC13159m.b(error.getError().getMessage());
                            aVar.f74121h = C13441l.m71974a(interpretationEvent);
                            aVar.f74124k = 11;
                        }
                        break;
                    } else {
                        C15836a.f84054a.m80962q(C13162p.this.f74091a).mo80956h("Started", new Object[0]);
                        InterfaceC2057v interfaceC2057v11 = C13162p.this.f74099i;
                        AbstractC13159m.e eVar = AbstractC13159m.e.f74081a;
                        aVar.f74121h = C13441l.m71974a(interpretationEvent);
                        aVar.f74124k = 1;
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
                    interpretationEvent = (InterpretationEvent) aVar.f74121h;
                    C20234p.m95621b(obj);
                    String text = ((InterpretationEvent.TranscribedSentence) interpretationEvent).getText();
                    C15836a.f84054a.m80962q(C13162p.this.f74091a).mo80956h("TranscribedSentence1: " + text, new Object[0]);
                    BTCommandManager.getInstance().command_a2d_send_interpretation_original(text);
                    return C20221e0.f100007a;
                case 4:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 5:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 6:
                    interpretationEvent = (InterpretationEvent) aVar.f74121h;
                    C20234p.m95621b(obj);
                    BTCommandManager.getInstance().command_a2d_send_interpretation_translated(((InterpretationEvent.SynthesisStarted) interpretationEvent).getText());
                    return C20221e0.f100007a;
                case 7:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 8:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 9:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 10:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 11:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                default:
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }
    }

    /* JADX INFO: renamed from: dl.p$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIInterpretationManager", m71961f = "AIInterpretationManager.kt", m71962l = {FAUEnum.PR_TRACK_FAILED}, m71963m = "observeState")
    public static final class g extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f74125h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f74126i;

        /* JADX INFO: renamed from: k */
        public int f74128k;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f74126i = obj;
            this.f74128k |= Integer.MIN_VALUE;
            return C13162p.this.m70724r(null, this);
        }
    }

    /* JADX INFO: renamed from: dl.p$h */
    public static final class h<T> implements InterfaceC2028e {
        public h() {
        }

        @Override // p035bp.InterfaceC2028e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(InterpretationState interpretationState, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            C13162p.this.f74097g.setValue(C13431b.m71954a(!(interpretationState instanceof InterpretationState.Idle)));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: dl.p$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIInterpretationManager$start$1", m71961f = "AIInterpretationManager.kt", m71962l = {151}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74130h;

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13162p.this.new i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74130h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                SimultaneousInterpretationManager simultaneousInterpretationManager = C13162p.this.f74094d;
                if (simultaneousInterpretationManager != null) {
                    this.f74130h = 1;
                    if (simultaneousInterpretationManager.start(this) == objM10689f) {
                        return objM10689f;
                    }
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

    /* JADX INFO: renamed from: dl.p$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIInterpretationManager$stop$1", m71961f = "AIInterpretationManager.kt", m71962l = {169}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74132h;

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13162p.this.new j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74132h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                SimultaneousInterpretationManager simultaneousInterpretationManager = C13162p.this.f74094d;
                if (simultaneousInterpretationManager != null) {
                    this.f74132h = 1;
                    if (simultaneousInterpretationManager.stop(this) == objM10689f) {
                        return objM10689f;
                    }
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

    public C13162p() {
        InterfaceC2058w<Boolean> interfaceC2058wM8759a = C2045m0.m8759a(Boolean.FALSE);
        this.f74097g = interfaceC2058wM8759a;
        this.f74098h = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2057v<AbstractC13159m> interfaceC2057vM8676b = C2025c0.m8676b(0, 20, null, 5, null);
        this.f74099i = interfaceC2057vM8676b;
        this.f74100j = C2030f.m8695a(interfaceC2057vM8676b);
        this.f74101k = C20228j.m95603a(new InterfaceC16556a() { // from class: dl.o
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C13162p.m70707a();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static Opus m70707a() {
        Opus opus = new Opus();
        opus.decoderInit(Constants.SampleRate.Companion._16000(), Constants.Channels.Companion.mono());
        return opus;
    }

    /* JADX INFO: renamed from: b */
    public static C13162p m70708b() {
        return new C13162p();
    }

    /* JADX INFO: renamed from: k */
    public final void m70717k() {
        SimultaneousInterpretationManager simultaneousInterpretationManager = this.f74094d;
        if (simultaneousInterpretationManager != null) {
            simultaneousInterpretationManager.cancel();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m70718l(String str, String str2, String str3, boolean z10) {
        str.getClass();
        str2.getClass();
        InterpretationConfig interpretationConfig = this.f74095e;
        if (str3 == null) {
            str3 = interpretationConfig.getTtsVoiceName();
        }
        InterpretationConfig interpretationConfigCopy$default = InterpretationConfig.copy$default(interpretationConfig, str, str2, false, false, str3, 0, 0, 0, z10, 236, null);
        this.f74095e = interpretationConfigCopy$default;
        SimultaneousInterpretationManager simultaneousInterpretationManager = this.f74094d;
        if (simultaneousInterpretationManager != null) {
            simultaneousInterpretationManager.configure(interpretationConfigCopy$default);
        }
        C15836a.f84054a.m80962q(this.f74091a).mo80953a("Config updated: source=" + str + ", target=" + str2 + ", voice=" + this.f74095e.getTtsVoiceName() + ", audioCollection=" + z10, new Object[0]);
    }

    /* JADX INFO: renamed from: m */
    public final void m70719m(byte[] bArr) {
        SimultaneousInterpretationManager simultaneousInterpretationManager;
        bArr.getClass();
        int length = bArr.length / 40;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 * 40;
            i10++;
            byte[] bArrDecode$default = Opus.decode$default(m70721o(), C20796n.m97690f0(bArr, C18912h.m91904p(i11, i10 * 40)), Constants.FrameSize.Companion._320(), 0, 4, (Object) null);
            if (bArrDecode$default != null && (simultaneousInterpretationManager = this.f74094d) != null) {
                simultaneousInterpretationManager.feedAudioData(bArrDecode$default);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC2021a0<AbstractC13159m> m70720n() {
        return this.f74100j;
    }

    /* JADX INFO: renamed from: o */
    public final Opus m70721o() {
        return (Opus) this.f74101k.getValue();
    }

    /* JADX INFO: renamed from: p */
    public final void m70722p(String str) {
        str.getClass();
        if (!this.f74093c.compareAndSet(false, true)) {
            C15836a.f84054a.m80962q(this.f74091a).mo80953a("AIInterpretationManager already initialized", new Object[0]);
            return;
        }
        try {
            SparkChainEngineFactory asrType = new SparkChainEngineFactory(str).setAsrType(AsrType.RTASR);
            this.f74094d = new SimultaneousInterpretationManager(asrType.createAsrEngine(), asrType.createTtsEngine(), new AudioPlayer(0, 1, null), new d(), this.f74092b);
            C21275b0 c21275b0 = C21275b0.f103086a;
            String strM99174n = c21275b0.m99174n("interpretation_default_source_lang", "zh-CN");
            String str2 = strM99174n == null ? "zh-CN" : strM99174n;
            String strM99174n2 = c21275b0.m99174n("interpretation_default_target_lang", "en-US");
            String str3 = strM99174n2 == null ? "en-US" : strM99174n2;
            InterpretationConfig interpretationConfig = new InterpretationConfig(str2, str3, c21275b0.m99167a("interpretation_enable_partial", true), true, null, 55, 55, 80, false, BNMapObserver.EventMapView.EVENT_CLICKED_BACKGROUD, null);
            this.f74095e = interpretationConfig;
            SimultaneousInterpretationManager simultaneousInterpretationManager = this.f74094d;
            if (simultaneousInterpretationManager != null) {
                simultaneousInterpretationManager.configure(interpretationConfig);
            }
            SimultaneousInterpretationManager simultaneousInterpretationManager2 = this.f74094d;
            if (simultaneousInterpretationManager2 != null) {
                C20852i.m97865d(this.f74092b, null, null, new b(simultaneousInterpretationManager2, null), 3, null);
                C20852i.m97865d(this.f74092b, null, null, new c(simultaneousInterpretationManager2, null), 3, null);
            }
            C15836a.f84054a.m80962q(this.f74091a).mo80956h("AIInterpretationManager initialized: source=" + str2 + ", target=" + str3 + ", voice=auto", new Object[0]);
        } catch (Exception e10) {
            this.f74093c.set(false);
            C15836a.f84054a.m80962q(this.f74091a).mo80955c(e10, "AIInterpretationManager init failed", new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public final Object m70723q(SimultaneousInterpretationManager simultaneousInterpretationManager, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        e eVar;
        if (interfaceC2014e instanceof e) {
            eVar = (e) interfaceC2014e;
            int i10 = eVar.f74119k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f74119k = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC2014e);
            }
        } else {
            eVar = new e(interfaceC2014e);
        }
        Object obj = eVar.f74117i;
        Object objM10689f = C2524c.m10689f();
        int i11 = eVar.f74119k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            InterfaceC2021a0<InterpretationEvent> eventFlow = simultaneousInterpretationManager.getEventFlow();
            f fVar = new f();
            eVar.f74116h = C13441l.m71974a(simultaneousInterpretationManager);
            eVar.f74119k = 1;
            if (eventFlow.mo1397a(fVar, eVar) == objM10689f) {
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
    /* JADX INFO: renamed from: r */
    public final Object m70724r(SimultaneousInterpretationManager simultaneousInterpretationManager, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        g gVar;
        if (interfaceC2014e instanceof g) {
            gVar = (g) interfaceC2014e;
            int i10 = gVar.f74128k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f74128k = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC2014e);
            }
        } else {
            gVar = new g(interfaceC2014e);
        }
        Object obj = gVar.f74126i;
        Object objM10689f = C2524c.m10689f();
        int i11 = gVar.f74128k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            InterfaceC2041k0<InterpretationState> stateFlow = simultaneousInterpretationManager.getStateFlow();
            h hVar = new h();
            gVar.f74125h = C13441l.m71974a(simultaneousInterpretationManager);
            gVar.f74128k = 1;
            if (stateFlow.mo1397a(hVar, gVar) == objM10689f) {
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

    /* JADX INFO: renamed from: s */
    public final void m70725s(boolean z10) {
        SimultaneousInterpretationManager simultaneousInterpretationManager = this.f74094d;
        if (simultaneousInterpretationManager != null) {
            simultaneousInterpretationManager.setAudioPlaybackEnabled(z10);
        }
        C15836a.f84054a.m80962q(this.f74091a).mo80953a("设置音频播放开关: " + z10, new Object[0]);
    }

    /* JADX INFO: renamed from: t */
    public final void m70726t() {
        C20852i.m97865d(this.f74092b, null, null, new i(null), 3, null);
    }

    /* JADX INFO: renamed from: u */
    public final void m70727u() {
        C20852i.m97865d(this.f74092b, null, null, new j(null), 3, null);
    }

    /* JADX INFO: renamed from: dl.p$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C13162p m70728a() {
            return (C13162p) C13162p.f74090m.getValue();
        }

        public a() {
        }
    }
}
