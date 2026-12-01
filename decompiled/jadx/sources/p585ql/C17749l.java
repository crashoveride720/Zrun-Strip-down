package p585ql;

import bo.InterfaceC2014e;
import cm.C2245c;
import cm.C2248d;
import cm.C2256f1;
import cm.C2286p1;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.Command;
import com.theeasiestway.opus.Constants;
import com.theeasiestway.opus.Opus;
import com.zijun.voicelib.asr.AsrConfig;
import com.zijun.voicelib.asr.AsrError;
import com.zijun.voicelib.asr.AsrResult;
import com.zijun.voicelib.asr.AsrState;
import com.zijun.voicelib.asr.IAsrEngine;
import com.zijun.voicelib.iflytek.factory.SparkChainEngineFactory;
import com.zijun.voicelib.iflytek.tts.SparkChainTtsEngine;
import com.zijun.voicelib.player.AudioPlayer;
import com.zijun.voicelib.player.PlayerError;
import com.zijun.voicelib.tts.TtsConfig;
import com.zijun.voicelib.tts.TtsError;
import com.zijun.voicelib.tts.TtsResult;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import np.AbstractC16581b;
import np.C16589f;
import np.C16613x;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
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
import p663ul.C19105i;
import p687vo.C19604b0;
import p687vo.C19614g0;
import p687vo.C19618i0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20232n;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.C20238t;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20796n;
import p765yn.C20808w;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import to.C18912h;

/* JADX INFO: renamed from: ql.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C17749l {

    /* JADX INFO: renamed from: t */
    public static final a f90693t = new a(null);

    /* JADX INFO: renamed from: u */
    public static final InterfaceC20227i<C17749l> f90694u = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: ql.g
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C17749l.m86551a();
        }
    });

    /* JADX INFO: renamed from: a */
    public final InterfaceC20877n0 f90695a = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));

    /* JADX INFO: renamed from: b */
    public final C19105i f90696b = new C19105i();

    /* JADX INFO: renamed from: c */
    public final AbstractC16581b f90697c = C16613x.m83265b(null, new InterfaceC16567l() { // from class: ql.h
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return C17749l.m86552b((C16589f) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: d */
    public final InterfaceC2058w<AbstractC17752m> f90698d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2041k0<AbstractC17752m> f90699e;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f90700f;

    /* JADX INFO: renamed from: g */
    public IAsrEngine f90701g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f90702h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f90703i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC20227i f90704j;

    /* JADX INFO: renamed from: k */
    public boolean f90705k;

    /* JADX INFO: renamed from: l */
    public String f90706l;

    /* JADX INFO: renamed from: m */
    public String f90707m;

    /* JADX INFO: renamed from: n */
    public String f90708n;

    /* JADX INFO: renamed from: o */
    public final AtomicBoolean f90709o;

    /* JADX INFO: renamed from: p */
    public final AtomicBoolean f90710p;

    /* JADX INFO: renamed from: q */
    public InterfaceC20820b2 f90711q;

    /* JADX INFO: renamed from: r */
    public final InterfaceC2057v<AbstractC17754n> f90712r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2021a0<AbstractC17754n> f90713s;

    /* JADX INFO: renamed from: ql.l$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<C2248d> f90714a;

        /* JADX INFO: renamed from: b */
        public final String f90715b;

        /* JADX INFO: renamed from: c */
        public final String f90716c;

        public b(List<C2248d> list, String str, String str2) {
            list.getClass();
            str.getClass();
            str2.getClass();
            this.f90714a = list;
            this.f90715b = str;
            this.f90716c = str2;
        }

        /* JADX INFO: renamed from: a */
        public final List<C2248d> m86599a() {
            return this.f90714a;
        }

        /* JADX INFO: renamed from: b */
        public final String m86600b() {
            return this.f90715b;
        }

        /* JADX INFO: renamed from: c */
        public final String m86601c() {
            return this.f90716c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f90714a, bVar.f90714a) && C15526s.m79938b(this.f90715b, bVar.f90715b) && C15526s.m79938b(this.f90716c, bVar.f90716c);
        }

        public int hashCode() {
            return (((this.f90714a.hashCode() * 31) + this.f90715b.hashCode()) * 31) + this.f90716c.hashCode();
        }

        public String toString() {
            return "ParsedContent(items=" + this.f90714a + ", message=" + this.f90715b + ", operate=" + this.f90716c + ")";
        }
    }

    /* JADX INFO: renamed from: ql.l$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager", m71961f = "AiAlarmManager.kt", m71962l = {291, 311, 325, 333, 342, 344, 350, 357}, m71963m = "applyAlarms")
    public static final class c extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f90717h;

        /* JADX INFO: renamed from: i */
        public Object f90718i;

        /* JADX INFO: renamed from: j */
        public Object f90719j;

        /* JADX INFO: renamed from: k */
        public Object f90720k;

        /* JADX INFO: renamed from: l */
        public Object f90721l;

        /* JADX INFO: renamed from: m */
        public Object f90722m;

        /* JADX INFO: renamed from: n */
        public Object f90723n;

        /* JADX INFO: renamed from: o */
        public Object f90724o;

        /* JADX INFO: renamed from: p */
        public Object f90725p;

        /* JADX INFO: renamed from: q */
        public Object f90726q;

        /* JADX INFO: renamed from: r */
        public int f90727r;

        /* JADX INFO: renamed from: s */
        public int f90728s;

        /* JADX INFO: renamed from: t */
        public int f90729t;

        /* JADX INFO: renamed from: u */
        public int f90730u;

        /* JADX INFO: renamed from: v */
        public int f90731v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f90732w;

        /* JADX INFO: renamed from: y */
        public int f90734y;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f90732w = obj;
            this.f90734y |= Integer.MIN_VALUE;
            return C17749l.this.m86596y(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: ql.l$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager", m71961f = "AiAlarmManager.kt", m71962l = {555, 566}, m71963m = "handleAsrResult")
    public static final class d extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f90735h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f90736i;

        /* JADX INFO: renamed from: k */
        public int f90738k;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f90736i = obj;
            this.f90738k |= Integer.MIN_VALUE;
            return C17749l.this.m86581G(null, this);
        }
    }

    /* JADX INFO: renamed from: ql.l$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager", m71961f = "AiAlarmManager.kt", m71962l = {233, 248, BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED, 273, BNMapObserver.EventMapView.EVENT_CLICKED_POI_LAYER}, m71963m = "handleResponseSuccess")
    public static final class e extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f90739h;

        /* JADX INFO: renamed from: i */
        public Object f90740i;

        /* JADX INFO: renamed from: j */
        public Object f90741j;

        /* JADX INFO: renamed from: k */
        public Object f90742k;

        /* JADX INFO: renamed from: l */
        public Object f90743l;

        /* JADX INFO: renamed from: m */
        public Object f90744m;

        /* JADX INFO: renamed from: n */
        public Object f90745n;

        /* JADX INFO: renamed from: o */
        public Object f90746o;

        /* JADX INFO: renamed from: p */
        public int f90747p;

        /* JADX INFO: renamed from: q */
        public /* synthetic */ Object f90748q;

        /* JADX INFO: renamed from: s */
        public int f90750s;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f90748q = obj;
            this.f90750s |= Integer.MIN_VALUE;
            return C17749l.this.m86582H(null, this);
        }
    }

    /* JADX INFO: renamed from: ql.l$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager$init$1$1", m71961f = "AiAlarmManager.kt", m71962l = {138}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90751h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IAsrEngine f90752i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17749l f90753j;

        /* JADX INFO: renamed from: ql.l$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17749l f90754a;

            public a(C17749l c17749l) {
                this.f90754a = c17749l;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AsrResult asrResult, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                Object objM86581G = this.f90754a.m86581G(asrResult, interfaceC2014e);
                return objM86581G == C2524c.m10689f() ? objM86581G : C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(IAsrEngine iAsrEngine, C17749l c17749l, InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90752i = iAsrEngine;
            this.f90753j = c17749l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new f(this.f90752i, this.f90753j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90751h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<AsrResult> resultFlow = this.f90752i.getResultFlow();
                a aVar = new a(this.f90753j);
                this.f90751h = 1;
                if (resultFlow.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.l$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager$init$1$2", m71961f = "AiAlarmManager.kt", m71962l = {141}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90755h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IAsrEngine f90756i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17749l f90757j;

        /* JADX INFO: renamed from: ql.l$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17749l f90758a;

            public a(C17749l c17749l) {
                this.f90758a = c17749l;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AsrError asrError, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q("AiAlarmManager").mo80954b("ASR error: code=" + asrError.getCode() + ", msg=" + asrError.getMessage(), new Object[0]);
                this.f90758a.f90705k = false;
                this.f90758a.f90706l = null;
                InterfaceC2057v interfaceC2057v = this.f90758a.f90712r;
                String message = asrError.getMessage();
                if (message == null) {
                    message = "语音识别失败";
                }
                Object objEmit = interfaceC2057v.emit(new AbstractC17754n.a(message), interfaceC2014e);
                return objEmit == C2524c.m10689f() ? objEmit : C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(IAsrEngine iAsrEngine, C17749l c17749l, InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90756i = iAsrEngine;
            this.f90757j = c17749l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new g(this.f90756i, this.f90757j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90755h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<AsrError> errorFlow = this.f90756i.getErrorFlow();
                a aVar = new a(this.f90757j);
                this.f90755h = 1;
                if (errorFlow.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.l$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager$init$1$3", m71961f = "AiAlarmManager.kt", m71962l = {149}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90759h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IAsrEngine f90760i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17749l f90761j;

        /* JADX INFO: renamed from: ql.l$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17749l f90762a;

            public a(C17749l c17749l) {
                this.f90762a = c17749l;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AsrState asrState, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object objEmit;
                C15836a.f84054a.m80962q("AiAlarmManager").mo80958m("ASR state: " + asrState, new Object[0]);
                return (asrState == AsrState.LISTENING && (objEmit = this.f90762a.f90712r.emit(AbstractC17754n.b.f90811a, interfaceC2014e)) == C2524c.m10689f()) ? objEmit : C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(IAsrEngine iAsrEngine, C17749l c17749l, InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90760i = iAsrEngine;
            this.f90761j = c17749l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new h(this.f90760i, this.f90761j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90759h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<AsrState> stateFlow = this.f90760i.getStateFlow();
                a aVar = new a(this.f90761j);
                this.f90759h = 1;
                if (stateFlow.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: ql.l$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager$init$2", m71961f = "AiAlarmManager.kt", m71962l = {160}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90763h;

        /* JADX INFO: renamed from: ql.l$i$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17749l f90765a;

            public a(C17749l c17749l) {
                this.f90765a = c17749l;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(TtsResult ttsResult, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (!(ttsResult.getAudioData().length == 0)) {
                    this.f90765a.m86576B().playChunk(ttsResult.getAudioData());
                }
                if (ttsResult.isComplete()) {
                    this.f90765a.m86576B().notifyStreamComplete();
                }
                return C20221e0.f100007a;
            }
        }

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17749l.this.new i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90763h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<TtsResult> audioFlow = C17749l.this.m86579E().getAudioFlow();
                a aVar = new a(C17749l.this);
                this.f90763h = 1;
                if (audioFlow.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.l$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager$init$3", m71961f = "AiAlarmManager.kt", m71962l = {171}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90766h;

        /* JADX INFO: renamed from: ql.l$j$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17749l f90768a;

            public a(C17749l c17749l) {
                this.f90768a = c17749l;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(TtsError ttsError, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q("AiAlarmManager").mo80954b("TTS error: code=" + ttsError.getCode() + ", msg=" + ttsError.getMessage(), new Object[0]);
                this.f90768a.f90709o.set(false);
                InterfaceC2057v interfaceC2057v = this.f90768a.f90712r;
                String message = ttsError.getMessage();
                if (message == null) {
                    message = "语音合成失败";
                }
                Object objEmit = interfaceC2057v.emit(new AbstractC17754n.a(message), interfaceC2014e);
                return objEmit == C2524c.m10689f() ? objEmit : C20221e0.f100007a;
            }
        }

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17749l.this.new j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90766h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<TtsError> errorFlow = C17749l.this.m86579E().getErrorFlow();
                a aVar = new a(C17749l.this);
                this.f90766h = 1;
                if (errorFlow.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.l$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager$init$4", m71961f = "AiAlarmManager.kt", m71962l = {179}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90769h;

        /* JADX INFO: renamed from: ql.l$k$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17749l f90771a;

            public a(C17749l c17749l) {
                this.f90771a = c17749l;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C20221e0 c20221e0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object objEmit;
                return (this.f90771a.f90709o.compareAndSet(true, false) && (objEmit = this.f90771a.f90712r.emit(AbstractC17754n.c.f90812a, interfaceC2014e)) == C2524c.m10689f()) ? objEmit : C20221e0.f100007a;
            }
        }

        public k(InterfaceC2014e<? super k> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17749l.this.new k(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90769h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C20221e0> completionFlow = C17749l.this.m86576B().getCompletionFlow();
                a aVar = new a(C17749l.this);
                this.f90769h = 1;
                if (completionFlow.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: ql.l$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager$init$5", m71961f = "AiAlarmManager.kt", m71962l = {187}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90772h;

        /* JADX INFO: renamed from: ql.l$l$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17749l f90774a;

            public a(C17749l c17749l) {
                this.f90774a = c17749l;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(PlayerError playerError, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q("AiAlarmManager").mo80954b("AudioPlayer error: code=" + playerError.getCode() + ", msg=" + playerError.getMessage(), new Object[0]);
                this.f90774a.f90709o.set(false);
                InterfaceC2057v interfaceC2057v = this.f90774a.f90712r;
                String message = playerError.getMessage();
                if (message == null) {
                    message = "音频播放失败";
                }
                Object objEmit = interfaceC2057v.emit(new AbstractC17754n.a(message), interfaceC2014e);
                return objEmit == C2524c.m10689f() ? objEmit : C20221e0.f100007a;
            }
        }

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17749l.this.new l(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90772h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<PlayerError> errorFlow = C17749l.this.m86576B().getErrorFlow();
                a aVar = new a(C17749l.this);
                this.f90772h = 1;
                if (errorFlow.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: ql.l$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager$scheduleStopTimeout$1", m71961f = "AiAlarmManager.kt", m71962l = {482, 494}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f90775h;

        /* JADX INFO: renamed from: i */
        public int f90776i;

        public m(InterfaceC2014e<? super m> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17749l.this.new m(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x00cd, code lost:
        
            if (r1.emit(r3, r6) == r0) goto L27;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90776i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f90776i = 1;
                if (C20917x0.m98062a(2000L, this) != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                C20234p.m95621b(obj);
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
            if (C17749l.this.f90710p.get()) {
                C15836a.f84054a.m80962q("AiAlarmManager").mo80953a("Stop timeout: sendRequest already dispatched, skip", new Object[0]);
                return C20221e0.f100007a;
            }
            String str = C17749l.this.f90706l;
            if (str == null || C19614g0.m93923o0(str) || !C17749l.this.f90710p.compareAndSet(false, true)) {
                C15836a.f84054a.m80962q("AiAlarmManager").mo80959n("ASR final timeout, no result available", new Object[0]);
                InterfaceC2057v interfaceC2057v = C17749l.this.f90712r;
                String string = MyApp.f69527f.m66896a().getString(R.string.asr_no_recognition_result_prompt);
                string.getClass();
                AbstractC17754n.a aVar = new AbstractC17754n.a(string);
                this.f90775h = C13441l.m71974a(str);
                this.f90776i = 2;
            } else {
                C17749l.this.f90706l = null;
                C15836a.f84054a.m80962q("AiAlarmManager").mo80953a("Stop timeout: late dispatch with cached final: " + str, new Object[0]);
                C17749l c17749l = C17749l.this;
                c17749l.m86589O(str, c17749l.f90707m, C17749l.this.f90708n);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.l$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager$sendRequest$1", m71961f = "AiAlarmManager.kt", m71962l = {Command.CMD_GET_LOW_LATENCY_SETTINGS, 215, 220}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f90778h;

        /* JADX INFO: renamed from: i */
        public Object f90779i;

        /* JADX INFO: renamed from: j */
        public Object f90780j;

        /* JADX INFO: renamed from: k */
        public int f90781k;

        /* JADX INFO: renamed from: l */
        public int f90782l;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ String f90784n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ String f90785o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ String f90786p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str, String str2, String str3, InterfaceC2014e<? super n> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90784n = str;
            this.f90785o = str2;
            this.f90786p = str3;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17749l.this.new n(this.f90784n, this.f90785o, this.f90786p, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x007c A[PHI: r1
          0x007c: PHI (r1v4 java.lang.Object) = (r1v3 java.lang.Object), (r1v3 java.lang.Object), (r1v11 java.lang.Object) binds: [B:17:0x0064, B:19:0x0079, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:23:0x0084  */
        /* JADX WARN: Code duplicated, block: B:25:0x008a  */
        /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM92543c;
            Object obj2;
            C17749l c17749l;
            Throwable thM95614e;
            String message;
            InterfaceC2057v interfaceC2057v;
            AbstractC17754n.a aVar;
            Throwable th2;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90782l;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C17749l.this.f90698d.setValue(AbstractC17752m.c.f90808a);
                C19105i c19105i = C17749l.this.f90696b;
                String str = this.f90784n;
                String str2 = this.f90785o;
                String str3 = this.f90786p;
                this.f90782l = 1;
                objM92543c = c19105i.m92543c(str, str2, str3, this);
                if (objM92543c != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                C20234p.m95621b(obj);
                objM92543c = ((C20233o) obj).m95619j();
            } else {
                if (i10 == 2) {
                    obj2 = this.f90778h;
                    C20234p.m95621b(obj);
                    c17749l = C17749l.this;
                    thM95614e = C20233o.m95614e(obj2);
                    if (thM95614e != null) {
                        message = thM95614e.getMessage();
                        if (message == null) {
                            message = "请求失败";
                        }
                        c17749l.f90698d.setValue(new AbstractC17752m.a(message));
                        interfaceC2057v = c17749l.f90712r;
                        aVar = new AbstractC17754n.a(message);
                        this.f90778h = obj2;
                        this.f90779i = thM95614e;
                        this.f90780j = C13441l.m71974a(message);
                        this.f90781k = 0;
                        this.f90782l = 3;
                        if (interfaceC2057v.emit(aVar, this) != objM10689f) {
                            th2 = thM95614e;
                        }
                        return objM10689f;
                    }
                    return C20221e0.f100007a;
                }
                if (i10 != 3) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th2 = (Throwable) this.f90779i;
                C20234p.m95621b(obj);
            }
            C17762r.f90892k1.m86958a().m86773C3(129);
            C15836a.f84054a.m80962q("AiAlarmManager").mo80955c(th2, "AI闹钟请求异常", new Object[0]);
            return C20221e0.f100007a;
            obj2 = objM92543c;
            C17749l c17749l2 = C17749l.this;
            if (C20233o.m95617h(obj2)) {
                C2256f1 c2256f1 = (C2256f1) obj2;
                this.f90778h = obj2;
                this.f90779i = C13441l.m71974a(c2256f1);
                this.f90781k = 0;
                this.f90782l = 2;
                if (c17749l2.m86582H(c2256f1, this) != objM10689f) {
                    c17749l = C17749l.this;
                    thM95614e = C20233o.m95614e(obj2);
                    if (thM95614e != null) {
                        message = thM95614e.getMessage();
                        if (message == null) {
                            message = "请求失败";
                        }
                        c17749l.f90698d.setValue(new AbstractC17752m.a(message));
                        interfaceC2057v = c17749l.f90712r;
                        aVar = new AbstractC17754n.a(message);
                        this.f90778h = obj2;
                        this.f90779i = thM95614e;
                        this.f90780j = C13441l.m71974a(message);
                        this.f90781k = 0;
                        this.f90782l = 3;
                        if (interfaceC2057v.emit(aVar, this) != objM10689f) {
                            th2 = thM95614e;
                            C17762r.f90892k1.m86958a().m86773C3(129);
                            C15836a.f84054a.m80962q("AiAlarmManager").mo80955c(th2, "AI闹钟请求异常", new Object[0]);
                        }
                    }
                }
                return objM10689f;
            }
            c17749l = C17749l.this;
            thM95614e = C20233o.m95614e(obj2);
            if (thM95614e != null) {
                message = thM95614e.getMessage();
                if (message == null) {
                    message = "请求失败";
                }
                c17749l.f90698d.setValue(new AbstractC17752m.a(message));
                interfaceC2057v = c17749l.f90712r;
                aVar = new AbstractC17754n.a(message);
                this.f90778h = obj2;
                this.f90779i = thM95614e;
                this.f90780j = C13441l.m71974a(message);
                this.f90781k = 0;
                this.f90782l = 3;
                if (interfaceC2057v.emit(aVar, this) != objM10689f) {
                    th2 = thM95614e;
                    C17762r.f90892k1.m86958a().m86773C3(129);
                    C15836a.f84054a.m80962q("AiAlarmManager").mo80955c(th2, "AI闹钟请求异常", new Object[0]);
                }
                return objM10689f;
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.l$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager", m71961f = "AiAlarmManager.kt", m71962l = {577, 580, 593}, m71963m = "speak")
    public static final class o extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f90787h;

        /* JADX INFO: renamed from: i */
        public Object f90788i;

        /* JADX INFO: renamed from: j */
        public Object f90789j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f90790k;

        /* JADX INFO: renamed from: m */
        public int f90792m;

        public o(InterfaceC2014e<? super o> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f90790k = obj;
            this.f90792m |= Integer.MIN_VALUE;
            return C17749l.this.m86591R(null, this);
        }
    }

    /* JADX INFO: renamed from: ql.l$p */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager$startAsrListening$1", m71961f = "AiAlarmManager.kt", m71962l = {447}, m71963m = "invokeSuspend")
    public static final class p extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90793h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IAsrEngine f90794i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(IAsrEngine iAsrEngine, InterfaceC2014e<? super p> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90794i = iAsrEngine;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new p(this.f90794i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((p) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90793h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                IAsrEngine iAsrEngine = this.f90794i;
                AsrConfig asrConfig = new AsrConfig(AsrConfig.LANGUAGE_CHINESE, AsrConfig.DOMAIN_IAT, null, 16000, 0, false, false, null, 244, null);
                this.f90793h = 1;
                if (iAsrEngine.start(asrConfig, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q("AiAlarmManager").mo80953a("ASR listening started", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.l$q */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager$stopAsrListening$1", m71961f = "AiAlarmManager.kt", m71962l = {463}, m71963m = "invokeSuspend")
    public static final class q extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90795h;

        public q(InterfaceC2014e<? super q> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17749l.this.new q(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((q) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90795h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                IAsrEngine iAsrEngine = C17749l.this.f90701g;
                if (iAsrEngine != null) {
                    this.f90795h = 1;
                    if (iAsrEngine.stop(this) == objM10689f) {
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
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q("AiAlarmManager").mo80953a("ASR listening stopped", new Object[0]);
            String str = C17749l.this.f90706l;
            if (str == null || C19614g0.m93923o0(str) || !C17749l.this.f90710p.compareAndSet(false, true)) {
                C17749l.this.m86588N();
                return C20221e0.f100007a;
            }
            C17749l.this.f90706l = null;
            aVar.m80962q("AiAlarmManager").mo80953a("Auto sendRequest with cached final: " + str, new Object[0]);
            C17749l c17749l = C17749l.this;
            c17749l.m86589O(str, c17749l.f90707m, C17749l.this.f90708n);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.l$r */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AiAlarmManager$stopSpeakingInternal$2", m71961f = "AiAlarmManager.kt", m71962l = {605}, m71963m = "invokeSuspend")
    public static final class r extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90797h;

        public r(InterfaceC2014e<? super r> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17749l.this.new r(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((r) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90797h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    AudioPlayer audioPlayerM86576B = C17749l.this.m86576B();
                    this.f90797h = 1;
                    if (audioPlayerM86576B.stop(this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
            } catch (Exception unused) {
            }
            return C20221e0.f100007a;
        }
    }

    public C17749l() {
        InterfaceC2058w<AbstractC17752m> interfaceC2058wM8759a = C2045m0.m8759a(AbstractC17752m.b.f90807a);
        this.f90698d = interfaceC2058wM8759a;
        this.f90699e = C2030f.m8696b(interfaceC2058wM8759a);
        this.f90700f = new AtomicBoolean(false);
        this.f90702h = C20228j.m95603a(new InterfaceC16556a() { // from class: ql.i
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C17749l.m86554d();
            }
        });
        this.f90703i = C20228j.m95603a(new InterfaceC16556a() { // from class: ql.j
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C17749l.m86555e();
            }
        });
        this.f90704j = C20228j.m95603a(new InterfaceC16556a() { // from class: ql.k
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C17749l.m86553c();
            }
        });
        this.f90707m = "";
        this.f90708n = "1";
        this.f90709o = new AtomicBoolean(false);
        this.f90710p = new AtomicBoolean(false);
        InterfaceC2057v<AbstractC17754n> interfaceC2057vM8676b = C2025c0.m8676b(0, 20, null, 5, null);
        this.f90712r = interfaceC2057vM8676b;
        this.f90713s = C2030f.m8695a(interfaceC2057vM8676b);
    }

    /* JADX INFO: renamed from: Q */
    public static /* synthetic */ void m86550Q(C17749l c17749l, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "1";
        }
        c17749l.m86590P(str);
    }

    /* JADX INFO: renamed from: a */
    public static C17749l m86551a() {
        return new C17749l();
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m86552b(C16589f c16589f) {
        c16589f.getClass();
        c16589f.m83186e(true);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public static Opus m86553c() {
        Opus opus = new Opus();
        opus.decoderInit(Constants.SampleRate.Companion._16000(), Constants.Channels.Companion.mono());
        return opus;
    }

    /* JADX INFO: renamed from: d */
    public static SparkChainTtsEngine m86554d() {
        return new SparkChainTtsEngine();
    }

    /* JADX INFO: renamed from: e */
    public static AudioPlayer m86555e() {
        return new AudioPlayer(16000);
    }

    /* JADX INFO: renamed from: A */
    public final void m86575A(byte[] bArr) {
        IAsrEngine iAsrEngine;
        if (bArr == null || bArr.length == 0 || (iAsrEngine = this.f90701g) == null || !this.f90705k) {
            return;
        }
        int length = bArr.length / 40;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 * 40;
            i10++;
            byte[] bArrDecode$default = Opus.decode$default(m86577C(), C20796n.m97690f0(bArr, C18912h.m91904p(i11, i10 * 40)), Constants.FrameSize.Companion._320(), 0, 4, (Object) null);
            if (bArrDecode$default != null) {
                iAsrEngine.writeAudioData(bArrDecode$default);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final AudioPlayer m86576B() {
        return (AudioPlayer) this.f90703i.getValue();
    }

    /* JADX INFO: renamed from: C */
    public final Opus m86577C() {
        return (Opus) this.f90704j.getValue();
    }

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<AbstractC17752m> m86578D() {
        return this.f90699e;
    }

    /* JADX INFO: renamed from: E */
    public final SparkChainTtsEngine m86579E() {
        return (SparkChainTtsEngine) this.f90702h.getValue();
    }

    /* JADX INFO: renamed from: F */
    public final InterfaceC2021a0<AbstractC17754n> m86580F() {
        return this.f90713s;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if (r7.emit(r2, r0) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d4, code lost:
    
        if (r7.emit(r2, r0) == r1) goto L35;
     */
    /* JADX INFO: renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m86581G(AsrResult asrResult, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        d dVar;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i10 = dVar.f90738k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f90738k = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        Object obj = dVar.f90736i;
        Object objM10689f = C2524c.m10689f();
        int i11 = dVar.f90738k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            if (asrResult.isFinal()) {
                this.f90706l = asrResult.getText();
                InterfaceC2057v<AbstractC17754n> interfaceC2057v = this.f90712r;
                AbstractC17754n.d dVar2 = new AbstractC17754n.d(asrResult.getText());
                dVar.f90735h = asrResult;
                dVar.f90738k = 1;
            } else {
                InterfaceC2057v<AbstractC17754n> interfaceC2057v2 = this.f90712r;
                AbstractC17754n.e eVar = new AbstractC17754n.e(asrResult.getText());
                dVar.f90735h = C13441l.m71974a(asrResult);
                dVar.f90738k = 2;
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            return C20221e0.f100007a;
        }
        asrResult = (AsrResult) dVar.f90735h;
        C20234p.m95621b(obj);
        C15836a.f84054a.m80962q("AiAlarmManager").mo80953a("ASR final: " + asrResult.getText() + ", isRecording=" + this.f90705k, new Object[0]);
        if (!this.f90705k && !C19614g0.m93923o0(asrResult.getText()) && this.f90710p.compareAndSet(false, true)) {
            this.f90706l = null;
            InterfaceC20820b2 interfaceC20820b2 = this.f90711q;
            if (interfaceC20820b2 != null) {
                InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
            }
            m86589O(asrResult.getText(), this.f90707m, this.f90708n);
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x021d, code lost:
    
        if (r7.emit(r9, r3) == r4) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x02bf, code lost:
    
        if (m86592S(r2, r19, r3) == r4) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x02e6, code lost:
    
        if (m86596y(r5, r2, r19, r3) == r4) goto L78;
     */
    /* JADX INFO: renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m86582H(C2256f1 c2256f1, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        e eVar;
        int i10;
        String str;
        String str2;
        if (interfaceC2014e instanceof e) {
            eVar = (e) interfaceC2014e;
            int i11 = eVar.f90750s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                eVar.f90750s = i11 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC2014e);
            }
        } else {
            eVar = new e(interfaceC2014e);
        }
        Object obj = eVar.f90748q;
        Object objM10689f = C2524c.m10689f();
        int i12 = eVar.f90750s;
        if (i12 != 0) {
            if (i12 == 1) {
                str2 = (String) eVar.f90740i;
                C20234p.m95621b(obj);
                C17762r.f90892k1.m86958a().m86773C3(131);
                C15836a.f84054a.m80962q("AiAlarmManager").mo80954b("AI闹钟请求失败: " + str2, new Object[0]);
                return C20221e0.f100007a;
            }
            if (i12 == 2) {
                str = (String) eVar.f90744m;
                C20234p.m95621b(obj);
                C17762r.f90892k1.m86958a().m86773C3(131);
                C15836a.f84054a.m80962q("AiAlarmManager").mo80959n("AI闹钟收到日程结构响应，判定识别不准确: " + str, new Object[0]);
                return C20221e0.f100007a;
            }
            if (i12 == 3) {
                C20234p.m95621b(obj);
                C17762r.f90892k1.m86958a().m86773C3(131);
                C15836a.f84054a.m80962q("AiAlarmManager").mo80954b("AI闹钟请求失败: parseContent 返回 null,放弃本次写库", new Object[0]);
                return C20221e0.f100007a;
            }
            if (i12 == 4) {
                C20234p.m95621b(obj);
                return C20221e0.f100007a;
            }
            if (i12 != 5) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            return C20221e0.f100007a;
        }
        C20234p.m95621b(obj);
        if (C15526s.m79938b(c2256f1.m9410e(), "Success")) {
            List<String> arrayList = new ArrayList<>();
            List<C2248d> arrayList2 = new ArrayList<>();
            ArrayList arrayList3 = new ArrayList();
            for (C2256f1.b bVar : c2256f1.m9409d()) {
                String strM9418a = bVar.m9414a().m9418a();
                if (C2286p1.f10240a.m9536b(strM9418a) == C2286p1.c.SCHEDULE) {
                    String string = MyApp.f69527f.m66896a().getString(R.string.ai_recognition_inaccurate_retry);
                    string.getClass();
                    this.f90698d.setValue(new AbstractC17752m.a(string));
                    InterfaceC2057v<AbstractC17754n> interfaceC2057v = this.f90712r;
                    AbstractC17754n.a aVar = new AbstractC17754n.a(string);
                    eVar.f90739h = C13441l.m71974a(c2256f1);
                    eVar.f90740i = C13441l.m71974a(arrayList);
                    eVar.f90741j = C13441l.m71974a(arrayList2);
                    eVar.f90742k = C13441l.m71974a(arrayList3);
                    eVar.f90743l = C13441l.m71974a(bVar);
                    eVar.f90744m = strM9418a;
                    eVar.f90745n = C13441l.m71974a(string);
                    eVar.f90750s = 2;
                    if (interfaceC2057v.emit(aVar, eVar) != objM10689f) {
                        str = strM9418a;
                        C17762r.f90892k1.m86958a().m86773C3(131);
                        C15836a.f84054a.m80962q("AiAlarmManager").mo80959n("AI闹钟收到日程结构响应，判定识别不准确: " + str, new Object[0]);
                        return C20221e0.f100007a;
                    }
                } else {
                    b bVarM86585K = m86585K(strM9418a);
                    if (bVarM86585K == null) {
                        this.f90698d.setValue(new AbstractC17752m.a("AI闹钟响应解析失败"));
                        InterfaceC2057v<AbstractC17754n> interfaceC2057v2 = this.f90712r;
                        AbstractC17754n.a aVar2 = new AbstractC17754n.a("AI闹钟响应解析失败");
                        eVar.f90739h = C13441l.m71974a(c2256f1);
                        eVar.f90740i = C13441l.m71974a(arrayList);
                        eVar.f90741j = C13441l.m71974a(arrayList2);
                        eVar.f90742k = C13441l.m71974a(arrayList3);
                        eVar.f90743l = C13441l.m71974a(bVar);
                        eVar.f90744m = C13441l.m71974a(strM9418a);
                        eVar.f90745n = C13441l.m71974a(bVarM86585K);
                        eVar.f90746o = C13441l.m71974a("AI闹钟响应解析失败");
                        eVar.f90750s = 3;
                    } else {
                        C20808w.m97740A(arrayList2, bVarM86585K.m86599a());
                        if (!C19614g0.m93923o0(bVarM86585K.m86600b())) {
                            arrayList.add(bVarM86585K.m86600b());
                        }
                        arrayList3.add(bVarM86585K.m86601c());
                    }
                }
            }
            if (!arrayList2.isEmpty() || arrayList3.isEmpty()) {
                i10 = 0;
            } else {
                if (!arrayList3.isEmpty()) {
                    Iterator it = arrayList3.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!C15526s.m79938b((String) it.next(), "DEFAULT")) {
                                i10 = 0;
                            }
                        }
                    }
                }
                i10 = 1;
            }
            if (i10 != 0) {
                C15836a.f84054a.m80962q("AiAlarmManager").mo80953a("DEFAULT 占位响应,跳过写库", new Object[0]);
                eVar.f90739h = C13441l.m71974a(c2256f1);
                eVar.f90740i = C13441l.m71974a(arrayList);
                eVar.f90741j = C13441l.m71974a(arrayList2);
                eVar.f90742k = C13441l.m71974a(arrayList3);
                eVar.f90747p = i10;
                eVar.f90750s = 4;
            } else {
                eVar.f90739h = C13441l.m71974a(c2256f1);
                eVar.f90740i = C13441l.m71974a(arrayList);
                eVar.f90741j = C13441l.m71974a(arrayList2);
                eVar.f90742k = C13441l.m71974a(arrayList3);
                eVar.f90747p = i10;
                eVar.f90750s = 5;
            }
        } else {
            String strM9410e = c2256f1.m9410e();
            if (strM9410e.length() == 0) {
                strM9410e = "未知错误";
            }
            this.f90698d.setValue(new AbstractC17752m.a(strM9410e));
            InterfaceC2057v<AbstractC17754n> interfaceC2057v3 = this.f90712r;
            AbstractC17754n.a aVar3 = new AbstractC17754n.a(strM9410e);
            eVar.f90739h = C13441l.m71974a(c2256f1);
            eVar.f90740i = strM9410e;
            eVar.f90750s = 1;
            if (interfaceC2057v3.emit(aVar3, eVar) != objM10689f) {
                str2 = strM9410e;
                C17762r.f90892k1.m86958a().m86773C3(131);
                C15836a.f84054a.m80962q("AiAlarmManager").mo80954b("AI闹钟请求失败: " + str2, new Object[0]);
                return C20221e0.f100007a;
            }
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: I */
    public final void m86583I() {
        if (!this.f90700f.compareAndSet(false, true)) {
            C15836a.f84054a.m80962q("AiAlarmManager").mo80953a("AiAlarmManager already initialized", new Object[0]);
            return;
        }
        IAsrEngine iAsrEngineCreateAsrEngine = new SparkChainEngineFactory(null, 1, null).createAsrEngine();
        this.f90701g = iAsrEngineCreateAsrEngine;
        if (iAsrEngineCreateAsrEngine != null) {
            C20852i.m97865d(this.f90695a, null, null, new f(iAsrEngineCreateAsrEngine, this, null), 3, null);
            C20852i.m97865d(this.f90695a, null, null, new g(iAsrEngineCreateAsrEngine, this, null), 3, null);
            C20852i.m97865d(this.f90695a, null, null, new h(iAsrEngineCreateAsrEngine, this, null), 3, null);
        }
        C20852i.m97865d(this.f90695a, null, null, new i(null), 3, null);
        C20852i.m97865d(this.f90695a, null, null, new j(null), 3, null);
        C20852i.m97865d(this.f90695a, null, null, new k(null), 3, null);
        C20852i.m97865d(this.f90695a, null, null, new l(null), 3, null);
        C15836a.f84054a.m80962q("AiAlarmManager").mo80956h("AiAlarmManager initialized", new Object[0]);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x005f, please report this as an issue */
    /* JADX INFO: renamed from: J */
    public final int m86584J(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase) {
            case "":
                if (!lowerCase.equals("")) {
                    C15836a.f84054a.m80962q("AiAlarmManager").mo80959n("未知闹钟 type=" + str + ",按单次处理", new Object[0]);
                }
                return 0;
            case "day":
                return 127;
            case "one":
            case "once":
                if (!lowerCase.equals("")) {
                    C15836a.f84054a.m80962q("AiAlarmManager").mo80959n("未知闹钟 type=" + str + ",按单次处理", new Object[0]);
                }
                return 0;
            case "daily":
                return 127;
            case "everyday":
                return 127;
            case "weekday":
                return 31;
            case "workday":
                return 31;
            default:
                C15836a.f84054a.m80962q("AiAlarmManager").mo80959n("未知闹钟 type=" + str + ",按单次处理", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: K */
    public final b m86585K(String str) {
        try {
            String strM9537c = C2286p1.f10240a.m9537c(str);
            AbstractC16581b abstractC16581b = this.f90697c;
            abstractC16581b.m83166d();
            C2245c c2245c = (C2245c) abstractC16581b.m83163a(C2245c.Companion.serializer(), strM9537c);
            C15836a.f84054a.m80962q("AiAlarmManager").mo80953a("解析AI闹钟 operate=" + c2245c.m9379f() + ", data=" + c2245c.m9377d().size() + "条, message=" + c2245c.m9378e(), new Object[0]);
            return new b(c2245c.m9377d(), c2245c.m9378e(), c2245c.m9379f());
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AiAlarmManager").mo80955c(e10, "解析AI闹钟失败, content=" + str, new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: L */
    public final C20232n<Integer, Integer> m86586L(String str) {
        Integer numM93802v;
        List listM93879P0 = C19614g0.m93879P0(str, new String[]{SystemInfoUtil.COLON}, false, 0, 6, null);
        if (listM93879P0.size() == 2 && (numM93802v = C19604b0.m93802v((String) listM93879P0.get(0))) != null) {
            int iIntValue = numM93802v.intValue();
            Integer numM93802v2 = C19604b0.m93802v((String) listM93879P0.get(1));
            if (numM93802v2 != null) {
                int iIntValue2 = numM93802v2.intValue();
                if (iIntValue >= 0 && iIntValue < 24 && iIntValue2 >= 0 && iIntValue2 < 60) {
                    return C20238t.m95628a(numM93802v, numM93802v2);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: M */
    public final void m86587M() {
        this.f90698d.setValue(AbstractC17752m.b.f90807a);
    }

    /* JADX INFO: renamed from: N */
    public final void m86588N() {
        InterfaceC20820b2 interfaceC20820b2 = this.f90711q;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f90711q = C20852i.m97865d(this.f90695a, null, null, new m(null), 3, null);
    }

    /* JADX INFO: renamed from: O */
    public final void m86589O(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        C20852i.m97865d(this.f90695a, null, null, new n(str, str2, str3, null), 3, null);
    }

    /* JADX INFO: renamed from: P */
    public final void m86590P(String str) {
        str.getClass();
        C21275b0 c21275b0 = C21275b0.f103086a;
        String strM99174n = c21275b0.m99174n("kv_sr_user_id", "");
        strM99174n.getClass();
        if (strM99174n.length() == 0) {
            strM99174n = UUID.randomUUID().toString();
            c21275b0.m99175p("kv_sr_user_id", strM99174n);
        }
        this.f90707m = strM99174n;
        this.f90708n = str;
        C15836a.f84054a.m80962q("AiAlarmManager").mo80953a("setVoiceContext userId=" + strM99174n + ", bindId=" + str, new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bf, code lost:
    
        if (r12 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fe, code lost:
    
        if (r4.emit(r5, r13) == r1) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.zijun.voicelib.iflytek.tts.SparkChainTtsEngine] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /* JADX INFO: renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m86591R(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        o oVar;
        ?? r10;
        ?? r12;
        if (interfaceC2014e instanceof o) {
            oVar = (o) interfaceC2014e;
            int i10 = oVar.f90792m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f90792m = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(interfaceC2014e);
            }
        } else {
            oVar = new o(interfaceC2014e);
        }
        o oVar2 = oVar;
        Object obj = oVar2.f90790k;
        Object objM10689f = C2524c.m10689f();
        ?? r11 = oVar2.f90792m;
        try {
            if (r11 == 0) {
                C20234p.m95621b(obj);
                ?? M93942u1 = str.length() > 800 ? C19618i0.m93942u1(str, 800) : str;
                if (C19614g0.m93923o0(M93942u1)) {
                    return C20221e0.f100007a;
                }
                m86595V();
                this.f90709o.set(true);
                InterfaceC2057v<AbstractC17754n> interfaceC2057v = this.f90712r;
                AbstractC17754n.f fVar = AbstractC17754n.f.f90815a;
                oVar2.f90787h = C13441l.m71974a(str);
                oVar2.f90788i = M93942u1;
                oVar2.f90792m = 1;
                if (interfaceC2057v.emit(fVar, oVar2) != objM10689f) {
                    r10 = str;
                    r12 = M93942u1;
                }
                return objM10689f;
            }
            if (r11 == 1) {
                String str2 = (String) oVar2.f90788i;
                String str3 = (String) oVar2.f90787h;
                C20234p.m95621b(obj);
                r10 = str3;
                r12 = str2;
            } else if (r11 == 2) {
                String str4 = (String) oVar2.f90788i;
                String str5 = (String) oVar2.f90787h;
                C20234p.m95621b(obj);
                r11 = str5;
                str = str4;
            } else {
                if (r11 != 3) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
            ?? M86579E = m86579E();
            TtsConfig ttsConfig = new TtsConfig("x4_yezi", 55, 55, 80, 16000);
            oVar2.f90787h = C13441l.m71974a(r10);
            oVar2.f90788i = C13441l.m71974a(r12);
            oVar2.f90792m = 2;
            Object objSynthesize = M86579E.synthesize(r12, ttsConfig, oVar2);
            r11 = r10;
            str = objSynthesize;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AiAlarmManager").mo80955c(e10, "TTS synthesize 异常", new Object[0]);
            this.f90709o.set(false);
            InterfaceC2057v<AbstractC17754n> interfaceC2057v2 = this.f90712r;
            String message = e10.getMessage();
            if (message == null) {
                message = "语音合成失败";
            }
            AbstractC17754n.a aVar = new AbstractC17754n.a(message);
            oVar2.f90787h = C13441l.m71974a(r11);
            oVar2.f90788i = C13441l.m71974a(str);
            oVar2.f90789j = C13441l.m71974a(e10);
            oVar2.f90792m = 3;
        }
    }

    /* JADX INFO: renamed from: S */
    public final Object m86592S(List<String> list, C2256f1 c2256f1, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        String strM9418a;
        Object objM86591R;
        C2256f1.b.c cVarM9414a;
        String strM97542h0 = C20771a0.m97542h0(list, "。", null, null, 0, null, null, 62, null);
        InterfaceC2058w<AbstractC17752m> interfaceC2058w = this.f90698d;
        C2256f1.b bVar = (C2256f1.b) C20771a0.m97534Z(c2256f1.m9409d());
        if (bVar == null || (cVarM9414a = bVar.m9414a()) == null || (strM9418a = cVarM9414a.m9418a()) == null) {
            strM9418a = "";
        }
        interfaceC2058w.setValue(new AbstractC17752m.d(strM9418a));
        return (C19614g0.m93923o0(strM97542h0) || (objM86591R = m86591R(strM97542h0, interfaceC2014e)) != C2524c.m10689f()) ? C20221e0.f100007a : objM86591R;
    }

    /* JADX INFO: renamed from: T */
    public final void m86593T() {
        if (!this.f90700f.get()) {
            C15836a.f84054a.m80962q("AiAlarmManager").mo80959n("startAsrListening before init, ignored", new Object[0]);
            return;
        }
        IAsrEngine iAsrEngine = this.f90701g;
        if (iAsrEngine == null) {
            C15836a.f84054a.m80962q("AiAlarmManager").mo80954b("ASR engine is null", new Object[0]);
            return;
        }
        m86595V();
        InterfaceC20820b2 interfaceC20820b2 = this.f90711q;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f90706l = null;
        this.f90710p.set(false);
        this.f90705k = true;
        C20852i.m97865d(this.f90695a, null, null, new p(iAsrEngine, null), 3, null);
    }

    /* JADX INFO: renamed from: U */
    public final void m86594U() {
        if (this.f90700f.get()) {
            this.f90705k = false;
            C20852i.m97865d(this.f90695a, null, null, new q(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m86595V() {
        if (this.f90709o.compareAndSet(true, false)) {
            try {
                m86579E().stop();
            } catch (Exception unused) {
            }
            C20852i.m97865d(this.f90695a, null, null, new r(null), 3, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x01f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x01f3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x017b  */
    /* JADX WARN: Code duplicated, block: B:32:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:34:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:48:0x0246  */
    /* JADX WARN: Code duplicated, block: B:52:0x0260  */
    /* JADX WARN: Code duplicated, block: B:56:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:92:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0208 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x04e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0200 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0287 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x02e1 -> B:57:0x02eb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: y */
    public final java.lang.Object m86596y(java.util.List<cm.C2248d> r29, java.util.List<java.lang.String> r30, cm.C2256f1 r31, bo.InterfaceC2014e<? super p739xn.C20221e0> r32) {
        /*
            Method dump skipped, instruction units count: 1300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p585ql.C17749l.m86596y(java.util.List, java.util.List, cm.f1, bo.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: z */
    public final void m86597z() {
        this.f90705k = false;
        this.f90706l = null;
        this.f90710p.set(false);
        InterfaceC20820b2 interfaceC20820b2 = this.f90711q;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        try {
            IAsrEngine iAsrEngine = this.f90701g;
            if (iAsrEngine != null) {
                iAsrEngine.cancel();
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AiAlarmManager").mo80960o(e10, "asrEngine.cancel failed", new Object[0]);
        }
        m86595V();
    }

    /* JADX INFO: renamed from: ql.l$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C17749l m86598a() {
            return (C17749l) C17749l.f90694u.getValue();
        }

        public a() {
        }
    }
}
