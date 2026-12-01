package p585ql;

import bo.InterfaceC2014e;
import cm.C2241a1;
import cm.C2256f1;
import cm.C2286p1;
import cm.C2306z0;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.baidu.platform.comapi.UIMsg;
import com.jieli.jl_rcsp.constant.Command;
import com.qix.library.sdk.BTCommandManager;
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
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16135n4;
import nl.C16522u;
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
import p687vo.C19614g0;
import p687vo.C19618i0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20233o;
import p739xn.C20234p;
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

/* JADX INFO: renamed from: ql.j1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17745j1 {

    /* JADX INFO: renamed from: u */
    public static final a f90597u = new a(null);

    /* JADX INFO: renamed from: v */
    public static final InterfaceC20227i<C17745j1> f90598v = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: ql.e1
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C17745j1.m86496d();
        }
    });

    /* JADX INFO: renamed from: a */
    public final InterfaceC20877n0 f90599a = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));

    /* JADX INFO: renamed from: b */
    public final C19105i f90600b = new C19105i();

    /* JADX INFO: renamed from: c */
    public final AbstractC16581b f90601c = C16613x.m83265b(null, new InterfaceC16567l() { // from class: ql.f1
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return C17745j1.m86497e((C16589f) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: d */
    public final SimpleDateFormat f90602d = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    /* JADX INFO: renamed from: e */
    public final InterfaceC2058w<AbstractC17748k1> f90603e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC2041k0<AbstractC17748k1> f90604f;

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f90605g;

    /* JADX INFO: renamed from: h */
    public IAsrEngine f90606h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f90607i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC20227i f90608j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC20227i f90609k;

    /* JADX INFO: renamed from: l */
    public boolean f90610l;

    /* JADX INFO: renamed from: m */
    public String f90611m;

    /* JADX INFO: renamed from: n */
    public String f90612n;

    /* JADX INFO: renamed from: o */
    public String f90613o;

    /* JADX INFO: renamed from: p */
    public final AtomicBoolean f90614p;

    /* JADX INFO: renamed from: q */
    public final AtomicBoolean f90615q;

    /* JADX INFO: renamed from: r */
    public InterfaceC20820b2 f90616r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2057v<AbstractC17751l1> f90617s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2021a0<AbstractC17751l1> f90618t;

    /* JADX INFO: renamed from: ql.j1$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<C16522u> f90619a;

        /* JADX INFO: renamed from: b */
        public final String f90620b;

        /* JADX INFO: renamed from: c */
        public final String f90621c;

        public b(List<C16522u> list, String str, String str2) {
            list.getClass();
            str.getClass();
            str2.getClass();
            this.f90619a = list;
            this.f90620b = str;
            this.f90621c = str2;
        }

        /* JADX INFO: renamed from: a */
        public final List<C16522u> m86537a() {
            return this.f90619a;
        }

        /* JADX INFO: renamed from: b */
        public final String m86538b() {
            return this.f90620b;
        }

        /* JADX INFO: renamed from: c */
        public final String m86539c() {
            return this.f90621c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f90619a, bVar.f90619a) && C15526s.m79938b(this.f90620b, bVar.f90620b) && C15526s.m79938b(this.f90621c, bVar.f90621c);
        }

        public int hashCode() {
            return (((this.f90619a.hashCode() * 31) + this.f90620b.hashCode()) * 31) + this.f90621c.hashCode();
        }

        public String toString() {
            return "ParsedContent(entities=" + this.f90619a + ", message=" + this.f90620b + ", operate=" + this.f90621c + ")";
        }
    }

    /* JADX INFO: renamed from: ql.j1$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager", m71961f = "ScheduleManager.kt", m71962l = {512, UIMsg.MsgDefine.MSG_COMMON_ENGINE}, m71963m = "handleAsrResult")
    public static final class c extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f90622h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f90623i;

        /* JADX INFO: renamed from: k */
        public int f90625k;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f90623i = obj;
            this.f90625k |= Integer.MIN_VALUE;
            return C17745j1.this.m86520E(null, this);
        }
    }

    /* JADX INFO: renamed from: ql.j1$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager", m71961f = "ScheduleManager.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED, BNMapObserver.EventMapView.EVENT_CLICKED_BACKGROUD, 281, 299, 309}, m71963m = "handleResponseSuccess")
    public static final class d extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f90626h;

        /* JADX INFO: renamed from: i */
        public Object f90627i;

        /* JADX INFO: renamed from: j */
        public Object f90628j;

        /* JADX INFO: renamed from: k */
        public Object f90629k;

        /* JADX INFO: renamed from: l */
        public Object f90630l;

        /* JADX INFO: renamed from: m */
        public Object f90631m;

        /* JADX INFO: renamed from: n */
        public Object f90632n;

        /* JADX INFO: renamed from: o */
        public int f90633o;

        /* JADX INFO: renamed from: p */
        public /* synthetic */ Object f90634p;

        /* JADX INFO: renamed from: r */
        public int f90636r;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f90634p = obj;
            this.f90636r |= Integer.MIN_VALUE;
            return C17745j1.this.m86521F(null, this);
        }
    }

    /* JADX INFO: renamed from: ql.j1$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager$init$1$1", m71961f = "ScheduleManager.kt", m71962l = {151}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90637h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IAsrEngine f90638i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17745j1 f90639j;

        /* JADX INFO: renamed from: ql.j1$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17745j1 f90640a;

            public a(C17745j1 c17745j1) {
                this.f90640a = c17745j1;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AsrResult asrResult, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                Object objM86520E = this.f90640a.m86520E(asrResult, interfaceC2014e);
                return objM86520E == C2524c.m10689f() ? objM86520E : C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(IAsrEngine iAsrEngine, C17745j1 c17745j1, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90638i = iAsrEngine;
            this.f90639j = c17745j1;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new e(this.f90638i, this.f90639j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90637h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<AsrResult> resultFlow = this.f90638i.getResultFlow();
                a aVar = new a(this.f90639j);
                this.f90637h = 1;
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

    /* JADX INFO: renamed from: ql.j1$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager$init$1$2", m71961f = "ScheduleManager.kt", m71962l = {154}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90641h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IAsrEngine f90642i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17745j1 f90643j;

        /* JADX INFO: renamed from: ql.j1$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17745j1 f90644a;

            public a(C17745j1 c17745j1) {
                this.f90644a = c17745j1;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AsrError asrError, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q("ScheduleManager").mo80954b("ASR error: code=" + asrError.getCode() + ", msg=" + asrError.getMessage(), new Object[0]);
                this.f90644a.f90610l = false;
                this.f90644a.f90611m = null;
                InterfaceC2057v interfaceC2057v = this.f90644a.f90617s;
                String message = asrError.getMessage();
                if (message == null) {
                    message = "语音识别失败";
                }
                Object objEmit = interfaceC2057v.emit(new AbstractC17751l1.a(message), interfaceC2014e);
                return objEmit == C2524c.m10689f() ? objEmit : C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(IAsrEngine iAsrEngine, C17745j1 c17745j1, InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90642i = iAsrEngine;
            this.f90643j = c17745j1;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new f(this.f90642i, this.f90643j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90641h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<AsrError> errorFlow = this.f90642i.getErrorFlow();
                a aVar = new a(this.f90643j);
                this.f90641h = 1;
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

    /* JADX INFO: renamed from: ql.j1$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager$init$1$3", m71961f = "ScheduleManager.kt", m71962l = {Command.CMD_NFC_OPERATION}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90645h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IAsrEngine f90646i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17745j1 f90647j;

        /* JADX INFO: renamed from: ql.j1$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17745j1 f90648a;

            public a(C17745j1 c17745j1) {
                this.f90648a = c17745j1;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AsrState asrState, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object objEmit;
                C15836a.f84054a.m80962q("ScheduleManager").mo80958m("ASR state: " + asrState, new Object[0]);
                return (asrState == AsrState.LISTENING && (objEmit = this.f90648a.f90617s.emit(AbstractC17751l1.b.f90801a, interfaceC2014e)) == C2524c.m10689f()) ? objEmit : C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(IAsrEngine iAsrEngine, C17745j1 c17745j1, InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90646i = iAsrEngine;
            this.f90647j = c17745j1;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new g(this.f90646i, this.f90647j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90645h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<AsrState> stateFlow = this.f90646i.getStateFlow();
                a aVar = new a(this.f90647j);
                this.f90645h = 1;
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

    /* JADX INFO: renamed from: ql.j1$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager$init$2", m71961f = "ScheduleManager.kt", m71962l = {175}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90649h;

        /* JADX INFO: renamed from: ql.j1$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17745j1 f90651a;

            public a(C17745j1 c17745j1) {
                this.f90651a = c17745j1;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(TtsResult ttsResult, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (!(ttsResult.getAudioData().length == 0)) {
                    this.f90651a.m86535z().playChunk(ttsResult.getAudioData());
                }
                if (ttsResult.isComplete()) {
                    this.f90651a.m86535z().notifyStreamComplete();
                }
                return C20221e0.f100007a;
            }
        }

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17745j1.this.new h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90649h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<TtsResult> audioFlow = C17745j1.this.m86518C().getAudioFlow();
                a aVar = new a(C17745j1.this);
                this.f90649h = 1;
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

    /* JADX INFO: renamed from: ql.j1$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager$init$3", m71961f = "ScheduleManager.kt", m71962l = {186}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90652h;

        /* JADX INFO: renamed from: ql.j1$i$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17745j1 f90654a;

            public a(C17745j1 c17745j1) {
                this.f90654a = c17745j1;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(TtsError ttsError, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q("ScheduleManager").mo80954b("TTS error: code=" + ttsError.getCode() + ", msg=" + ttsError.getMessage(), new Object[0]);
                this.f90654a.f90614p.set(false);
                InterfaceC2057v interfaceC2057v = this.f90654a.f90617s;
                String message = ttsError.getMessage();
                if (message == null) {
                    message = "语音合成失败";
                }
                Object objEmit = interfaceC2057v.emit(new AbstractC17751l1.a(message), interfaceC2014e);
                return objEmit == C2524c.m10689f() ? objEmit : C20221e0.f100007a;
            }
        }

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17745j1.this.new i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90652h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<TtsError> errorFlow = C17745j1.this.m86518C().getErrorFlow();
                a aVar = new a(C17745j1.this);
                this.f90652h = 1;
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

    /* JADX INFO: renamed from: ql.j1$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager$init$4", m71961f = "ScheduleManager.kt", m71962l = {197}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90655h;

        /* JADX INFO: renamed from: ql.j1$j$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17745j1 f90657a;

            public a(C17745j1 c17745j1) {
                this.f90657a = c17745j1;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C20221e0 c20221e0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object objEmit;
                return (this.f90657a.f90614p.compareAndSet(true, false) && (objEmit = this.f90657a.f90617s.emit(AbstractC17751l1.c.f90802a, interfaceC2014e)) == C2524c.m10689f()) ? objEmit : C20221e0.f100007a;
            }
        }

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17745j1.this.new j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90655h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C20221e0> completionFlow = C17745j1.this.m86535z().getCompletionFlow();
                a aVar = new a(C17745j1.this);
                this.f90655h = 1;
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

    /* JADX INFO: renamed from: ql.j1$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager$init$5", m71961f = "ScheduleManager.kt", m71962l = {FAUEnum.PR_TRACK_FAILED}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90658h;

        /* JADX INFO: renamed from: ql.j1$k$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17745j1 f90660a;

            public a(C17745j1 c17745j1) {
                this.f90660a = c17745j1;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(PlayerError playerError, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q("ScheduleManager").mo80954b("AudioPlayer error: code=" + playerError.getCode() + ", msg=" + playerError.getMessage(), new Object[0]);
                this.f90660a.f90614p.set(false);
                InterfaceC2057v interfaceC2057v = this.f90660a.f90617s;
                String message = playerError.getMessage();
                if (message == null) {
                    message = "音频播放失败";
                }
                Object objEmit = interfaceC2057v.emit(new AbstractC17751l1.a(message), interfaceC2014e);
                return objEmit == C2524c.m10689f() ? objEmit : C20221e0.f100007a;
            }
        }

        public k(InterfaceC2014e<? super k> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17745j1.this.new k(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90658h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<PlayerError> errorFlow = C17745j1.this.m86535z().getErrorFlow();
                a aVar = new a(C17745j1.this);
                this.f90658h = 1;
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

    /* JADX INFO: renamed from: ql.j1$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager$scheduleStopTimeout$1", m71961f = "ScheduleManager.kt", m71962l = {435, 447}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f90661h;

        /* JADX INFO: renamed from: i */
        public int f90662i;

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17745j1.this.new l(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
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
            int i10 = this.f90662i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f90662i = 1;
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
            if (C17745j1.this.f90615q.get()) {
                C15836a.f84054a.m80962q("ScheduleManager").mo80953a("Stop timeout: sendRequest already dispatched, skip", new Object[0]);
                return C20221e0.f100007a;
            }
            String str = C17745j1.this.f90611m;
            if (str == null || C19614g0.m93923o0(str) || !C17745j1.this.f90615q.compareAndSet(false, true)) {
                C15836a.f84054a.m80962q("ScheduleManager").mo80959n("ASR final timeout, no result available", new Object[0]);
                InterfaceC2057v interfaceC2057v = C17745j1.this.f90617s;
                String string = MyApp.f69527f.m66896a().getString(R.string.asr_no_recognition_result_prompt);
                string.getClass();
                AbstractC17751l1.a aVar = new AbstractC17751l1.a(string);
                this.f90661h = C13441l.m71974a(str);
                this.f90662i = 2;
            } else {
                C17745j1.this.f90611m = null;
                C15836a.f84054a.m80962q("ScheduleManager").mo80953a("Stop timeout: late dispatch with cached final: " + str, new Object[0]);
                C17745j1 c17745j1 = C17745j1.this;
                c17745j1.m86527L(str, c17745j1.f90612n, C17745j1.this.f90613o);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.j1$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager$sendRequest$1", m71961f = "ScheduleManager.kt", m71962l = {240, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, 247}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f90664h;

        /* JADX INFO: renamed from: i */
        public Object f90665i;

        /* JADX INFO: renamed from: j */
        public Object f90666j;

        /* JADX INFO: renamed from: k */
        public int f90667k;

        /* JADX INFO: renamed from: l */
        public int f90668l;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ String f90670n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ String f90671o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ String f90672p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, String str2, String str3, InterfaceC2014e<? super m> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90670n = str;
            this.f90671o = str2;
            this.f90672p = str3;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17745j1.this.new m(this.f90670n, this.f90671o, this.f90672p, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x007c A[PHI: r1
          0x007c: PHI (r1v4 java.lang.Object) = (r1v3 java.lang.Object), (r1v3 java.lang.Object), (r1v10 java.lang.Object) binds: [B:17:0x0064, B:19:0x0079, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:23:0x0084  */
        /* JADX WARN: Code duplicated, block: B:25:0x008a  */
        /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM92543c;
            Object obj2;
            C17745j1 c17745j1;
            Throwable thM95614e;
            String message;
            InterfaceC2057v interfaceC2057v;
            AbstractC17751l1.a aVar;
            Throwable th2;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90668l;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C17745j1.this.f90603e.setValue(AbstractC17748k1.c.f90691a);
                C19105i c19105i = C17745j1.this.f90600b;
                String str = this.f90670n;
                String str2 = this.f90671o;
                String str3 = this.f90672p;
                this.f90668l = 1;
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
                    obj2 = this.f90664h;
                    C20234p.m95621b(obj);
                    c17745j1 = C17745j1.this;
                    thM95614e = C20233o.m95614e(obj2);
                    if (thM95614e != null) {
                        message = thM95614e.getMessage();
                        if (message == null) {
                            message = "请求失败";
                        }
                        c17745j1.f90603e.setValue(new AbstractC17748k1.a(message));
                        interfaceC2057v = c17745j1.f90617s;
                        aVar = new AbstractC17751l1.a(message);
                        this.f90664h = obj2;
                        this.f90665i = thM95614e;
                        this.f90666j = C13441l.m71974a(message);
                        this.f90667k = 0;
                        this.f90668l = 3;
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
                th2 = (Throwable) this.f90665i;
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q("ScheduleManager").mo80955c(th2, "日程请求异常", new Object[0]);
            return C20221e0.f100007a;
            obj2 = objM92543c;
            C17745j1 c17745j2 = C17745j1.this;
            if (C20233o.m95617h(obj2)) {
                C2256f1 c2256f1 = (C2256f1) obj2;
                this.f90664h = obj2;
                this.f90665i = C13441l.m71974a(c2256f1);
                this.f90667k = 0;
                this.f90668l = 2;
                if (c17745j2.m86521F(c2256f1, this) != objM10689f) {
                    c17745j1 = C17745j1.this;
                    thM95614e = C20233o.m95614e(obj2);
                    if (thM95614e != null) {
                        message = thM95614e.getMessage();
                        if (message == null) {
                            message = "请求失败";
                        }
                        c17745j1.f90603e.setValue(new AbstractC17748k1.a(message));
                        interfaceC2057v = c17745j1.f90617s;
                        aVar = new AbstractC17751l1.a(message);
                        this.f90664h = obj2;
                        this.f90665i = thM95614e;
                        this.f90666j = C13441l.m71974a(message);
                        this.f90667k = 0;
                        this.f90668l = 3;
                        if (interfaceC2057v.emit(aVar, this) != objM10689f) {
                            th2 = thM95614e;
                            C15836a.f84054a.m80962q("ScheduleManager").mo80955c(th2, "日程请求异常", new Object[0]);
                        }
                    }
                }
                return objM10689f;
            }
            c17745j1 = C17745j1.this;
            thM95614e = C20233o.m95614e(obj2);
            if (thM95614e != null) {
                message = thM95614e.getMessage();
                if (message == null) {
                    message = "请求失败";
                }
                c17745j1.f90603e.setValue(new AbstractC17748k1.a(message));
                interfaceC2057v = c17745j1.f90617s;
                aVar = new AbstractC17751l1.a(message);
                this.f90664h = obj2;
                this.f90665i = thM95614e;
                this.f90666j = C13441l.m71974a(message);
                this.f90667k = 0;
                this.f90668l = 3;
                if (interfaceC2057v.emit(aVar, this) != objM10689f) {
                    th2 = thM95614e;
                    C15836a.f84054a.m80962q("ScheduleManager").mo80955c(th2, "日程请求异常", new Object[0]);
                }
                return objM10689f;
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.j1$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager", m71961f = "ScheduleManager.kt", m71962l = {537, UIMsg.MsgDefine.MSG_NETWORK_CHANNEL, 553}, m71963m = "speak")
    public static final class n extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f90673h;

        /* JADX INFO: renamed from: i */
        public Object f90674i;

        /* JADX INFO: renamed from: j */
        public Object f90675j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f90676k;

        /* JADX INFO: renamed from: m */
        public int f90678m;

        public n(InterfaceC2014e<? super n> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f90676k = obj;
            this.f90678m |= Integer.MIN_VALUE;
            return C17745j1.this.m86529P(null, this);
        }
    }

    /* JADX INFO: renamed from: ql.j1$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager$startAsrListening$1", m71961f = "ScheduleManager.kt", m71962l = {386}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90679h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IAsrEngine f90680i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(IAsrEngine iAsrEngine, InterfaceC2014e<? super o> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90680i = iAsrEngine;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new o(this.f90680i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90679h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                IAsrEngine iAsrEngine = this.f90680i;
                AsrConfig asrConfig = new AsrConfig(AsrConfig.LANGUAGE_CHINESE, AsrConfig.DOMAIN_IAT, null, 16000, 0, false, false, null, 244, null);
                this.f90679h = 1;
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
            C15836a.f84054a.m80962q("ScheduleManager").mo80953a("ASR listening started", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.j1$p */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager$stopAsrListening$1", m71961f = "ScheduleManager.kt", m71962l = {409}, m71963m = "invokeSuspend")
    public static final class p extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90681h;

        public p(InterfaceC2014e<? super p> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17745j1.this.new p(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((p) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90681h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                IAsrEngine iAsrEngine = C17745j1.this.f90606h;
                if (iAsrEngine != null) {
                    this.f90681h = 1;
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
            aVar.m80962q("ScheduleManager").mo80953a("ASR listening stopped", new Object[0]);
            String str = C17745j1.this.f90611m;
            if (str == null || C19614g0.m93923o0(str) || !C17745j1.this.f90615q.compareAndSet(false, true)) {
                C17745j1.this.m86526K();
                return C20221e0.f100007a;
            }
            C17745j1.this.f90611m = null;
            aVar.m80962q("ScheduleManager").mo80953a("Auto sendRequest with cached final: " + str, new Object[0]);
            C17745j1 c17745j1 = C17745j1.this;
            c17745j1.m86527L(str, c17745j1.f90612n, C17745j1.this.f90613o);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ql.j1$q */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.ScheduleManager$stopSpeakingInternal$2", m71961f = "ScheduleManager.kt", m71962l = {565}, m71963m = "invokeSuspend")
    public static final class q extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90683h;

        public q(InterfaceC2014e<? super q> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17745j1.this.new q(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((q) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90683h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    AudioPlayer audioPlayerM86535z = C17745j1.this.m86535z();
                    this.f90683h = 1;
                    if (audioPlayerM86535z.stop(this) == objM10689f) {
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

    public C17745j1() {
        InterfaceC2058w<AbstractC17748k1> interfaceC2058wM8759a = C2045m0.m8759a(AbstractC17748k1.b.f90690a);
        this.f90603e = interfaceC2058wM8759a;
        this.f90604f = C2030f.m8696b(interfaceC2058wM8759a);
        this.f90605g = new AtomicBoolean(false);
        this.f90607i = C20228j.m95603a(new InterfaceC16556a() { // from class: ql.g1
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C17745j1.m86495c();
            }
        });
        this.f90608j = C20228j.m95603a(new InterfaceC16556a() { // from class: ql.h1
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C17745j1.m86494b();
            }
        });
        this.f90609k = C20228j.m95603a(new InterfaceC16556a() { // from class: ql.i1
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C17745j1.m86493a();
            }
        });
        this.f90612n = "";
        this.f90613o = "1";
        this.f90614p = new AtomicBoolean(false);
        this.f90615q = new AtomicBoolean(false);
        InterfaceC2057v<AbstractC17751l1> interfaceC2057vM8676b = C2025c0.m8676b(0, 20, null, 5, null);
        this.f90617s = interfaceC2057vM8676b;
        this.f90618t = C2030f.m8695a(interfaceC2057vM8676b);
    }

    /* JADX INFO: renamed from: M */
    public static /* synthetic */ void m86491M(C17745j1 c17745j1, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = "1";
        }
        c17745j1.m86527L(str, str2, str3);
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ void m86492O(C17745j1 c17745j1, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "1";
        }
        c17745j1.m86528N(str);
    }

    /* JADX INFO: renamed from: a */
    public static Opus m86493a() {
        Opus opus = new Opus();
        opus.decoderInit(Constants.SampleRate.Companion._16000(), Constants.Channels.Companion.mono());
        return opus;
    }

    /* JADX INFO: renamed from: b */
    public static AudioPlayer m86494b() {
        return new AudioPlayer(16000);
    }

    /* JADX INFO: renamed from: c */
    public static SparkChainTtsEngine m86495c() {
        return new SparkChainTtsEngine();
    }

    /* JADX INFO: renamed from: d */
    public static C17745j1 m86496d() {
        return new C17745j1();
    }

    /* JADX INFO: renamed from: e */
    public static C20221e0 m86497e(C16589f c16589f) {
        c16589f.getClass();
        c16589f.m83186e(true);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: A */
    public final Opus m86516A() {
        return (Opus) this.f90609k.getValue();
    }

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<AbstractC17748k1> m86517B() {
        return this.f90604f;
    }

    /* JADX INFO: renamed from: C */
    public final SparkChainTtsEngine m86518C() {
        return (SparkChainTtsEngine) this.f90607i.getValue();
    }

    /* JADX INFO: renamed from: D */
    public final InterfaceC2021a0<AbstractC17751l1> m86519D() {
        return this.f90618t;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if (r7.emit(r2, r0) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d4, code lost:
    
        if (r7.emit(r2, r0) == r1) goto L35;
     */
    /* JADX INFO: renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m86520E(AsrResult asrResult, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        c cVar;
        if (interfaceC2014e instanceof c) {
            cVar = (c) interfaceC2014e;
            int i10 = cVar.f90625k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f90625k = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2014e);
            }
        } else {
            cVar = new c(interfaceC2014e);
        }
        Object obj = cVar.f90623i;
        Object objM10689f = C2524c.m10689f();
        int i11 = cVar.f90625k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            if (asrResult.isFinal()) {
                this.f90611m = asrResult.getText();
                InterfaceC2057v<AbstractC17751l1> interfaceC2057v = this.f90617s;
                AbstractC17751l1.d dVar = new AbstractC17751l1.d(asrResult.getText());
                cVar.f90622h = asrResult;
                cVar.f90625k = 1;
            } else {
                InterfaceC2057v<AbstractC17751l1> interfaceC2057v2 = this.f90617s;
                AbstractC17751l1.e eVar = new AbstractC17751l1.e(asrResult.getText());
                cVar.f90622h = C13441l.m71974a(asrResult);
                cVar.f90625k = 2;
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
        asrResult = (AsrResult) cVar.f90622h;
        C20234p.m95621b(obj);
        C15836a.f84054a.m80962q("ScheduleManager").mo80953a("ASR final: " + asrResult.getText() + ", isRecording=" + this.f90610l, new Object[0]);
        if (!this.f90610l && !C19614g0.m93923o0(asrResult.getText()) && this.f90615q.compareAndSet(false, true)) {
            this.f90611m = null;
            InterfaceC20820b2 interfaceC20820b2 = this.f90616r;
            if (interfaceC20820b2 != null) {
                InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
            }
            m86527L(asrResult.getText(), this.f90612n, this.f90613o);
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0214, code lost:
    
        if (r5.emit(r6, r2) == r3) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x033f, code lost:
    
        if (m86529P(r6, r2) == r3) goto L88;
     */
    /* JADX INFO: renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m86521F(C2256f1 c2256f1, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        d dVar;
        List<C16522u> arrayList;
        List arrayList2;
        List arrayList3;
        int i10;
        C2256f1 c2256f2;
        List list;
        int i11;
        List list2;
        C2256f1.b bVar;
        String str;
        String strM9418a;
        C2256f1.b.c cVarM9414a;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i12 = dVar.f90636r;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                dVar.f90636r = i12 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        Object obj = dVar.f90634p;
        Object objM10689f = C2524c.m10689f();
        int i13 = dVar.f90636r;
        if (i13 != 0) {
            if (i13 == 1) {
                str = (String) dVar.f90627i;
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q("ScheduleManager").mo80954b("日程请求失败: " + str, new Object[0]);
                return C20221e0.f100007a;
            }
            if (i13 == 2) {
                bVar = (C2256f1.b) dVar.f90630l;
                C20234p.m95621b(obj);
                BTCommandManager.getInstance().command_a2d_send_schedule_state(131);
                C15836a.f84054a.m80962q("ScheduleManager").mo80959n("日程页收到闹钟结构响应，判定识别不准确: " + bVar.m9414a().m9418a(), new Object[0]);
                return C20221e0.f100007a;
            }
            if (i13 == 3) {
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q("ScheduleManager").mo80954b("日程请求失败: parseContent 返回 null,放弃本次写库", new Object[0]);
                return C20221e0.f100007a;
            }
            if (i13 == 4) {
                i11 = dVar.f90633o;
                list2 = (List) dVar.f90629k;
                list = (List) dVar.f90628j;
                List<C16522u> list3 = (List) dVar.f90627i;
                C2256f1 c2256f3 = (C2256f1) dVar.f90626h;
                C20234p.m95621b(obj);
                arrayList = list3;
                c2256f2 = c2256f3;
                C15836a.f84054a.m80962q("ScheduleManager").mo80953a("全量同步日程: " + arrayList.size() + "条(已替换本地数据)", new Object[0]);
                i10 = i11;
                arrayList3 = list2;
                arrayList2 = list;
            } else {
                if (i13 != 5) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
        C20234p.m95621b(obj);
        if (C15526s.m79938b(c2256f1.m9410e(), "Success")) {
            arrayList = new ArrayList<>();
            arrayList2 = new ArrayList();
            arrayList3 = new ArrayList();
            for (C2256f1.b bVar2 : c2256f1.m9409d()) {
                if (C2286p1.f10240a.m9536b(bVar2.m9414a().m9418a()) == C2286p1.c.ALARM) {
                    String string = MyApp.f69527f.m66896a().getString(R.string.ai_recognition_inaccurate_retry);
                    string.getClass();
                    this.f90603e.setValue(new AbstractC17748k1.a(string));
                    InterfaceC2057v<AbstractC17751l1> interfaceC2057v = this.f90617s;
                    AbstractC17751l1.a aVar = new AbstractC17751l1.a(string);
                    dVar.f90626h = C13441l.m71974a(c2256f1);
                    dVar.f90627i = C13441l.m71974a(arrayList);
                    dVar.f90628j = C13441l.m71974a(arrayList2);
                    dVar.f90629k = C13441l.m71974a(arrayList3);
                    dVar.f90630l = bVar2;
                    dVar.f90631m = C13441l.m71974a(string);
                    dVar.f90636r = 2;
                    if (interfaceC2057v.emit(aVar, dVar) != objM10689f) {
                        bVar = bVar2;
                        BTCommandManager.getInstance().command_a2d_send_schedule_state(131);
                        C15836a.f84054a.m80962q("ScheduleManager").mo80959n("日程页收到闹钟结构响应，判定识别不准确: " + bVar.m9414a().m9418a(), new Object[0]);
                        return C20221e0.f100007a;
                    }
                } else {
                    b bVarM86523H = m86523H(bVar2.m9414a().m9418a());
                    if (bVarM86523H == null) {
                        this.f90603e.setValue(new AbstractC17748k1.a("日程响应解析失败"));
                        InterfaceC2057v<AbstractC17751l1> interfaceC2057v2 = this.f90617s;
                        AbstractC17751l1.a aVar2 = new AbstractC17751l1.a("日程响应解析失败");
                        dVar.f90626h = C13441l.m71974a(c2256f1);
                        dVar.f90627i = C13441l.m71974a(arrayList);
                        dVar.f90628j = C13441l.m71974a(arrayList2);
                        dVar.f90629k = C13441l.m71974a(arrayList3);
                        dVar.f90630l = C13441l.m71974a(bVar2);
                        dVar.f90631m = C13441l.m71974a(bVarM86523H);
                        dVar.f90632n = C13441l.m71974a("日程响应解析失败");
                        dVar.f90636r = 3;
                    } else {
                        C20808w.m97740A(arrayList, bVarM86523H.m86537a());
                        if (!C19614g0.m93923o0(bVarM86523H.m86538b())) {
                            arrayList2.add(bVarM86523H.m86538b());
                        }
                        arrayList3.add(bVarM86523H.m86539c());
                    }
                }
            }
            if (!arrayList.isEmpty() || arrayList3.isEmpty()) {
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
                C15836a.f84054a.m80962q("ScheduleManager").mo80953a("DEFAULT 占位响应,跳过写库保留本地数据", new Object[0]);
                c2256f2 = c2256f1;
            } else {
                InterfaceC16135n4 interfaceC16135n4Mo66950x = C17726d0.f90531a.m86442b().mo66950x();
                c2256f2 = c2256f1;
                dVar.f90626h = c2256f2;
                dVar.f90627i = arrayList;
                dVar.f90628j = arrayList2;
                dVar.f90629k = C13441l.m71974a(arrayList3);
                dVar.f90633o = i10;
                dVar.f90636r = 4;
                if (interfaceC16135n4Mo66950x.mo81972e(arrayList, dVar) != objM10689f) {
                    list = arrayList2;
                    i11 = i10;
                    list2 = arrayList3;
                    C15836a.f84054a.m80962q("ScheduleManager").mo80953a("全量同步日程: " + arrayList.size() + "条(已替换本地数据)", new Object[0]);
                    i10 = i11;
                    arrayList3 = list2;
                    arrayList2 = list;
                }
            }
        } else {
            String strM9410e = c2256f1.m9410e();
            if (strM9410e.length() == 0) {
                strM9410e = "未知错误";
            }
            this.f90603e.setValue(new AbstractC17748k1.a(strM9410e));
            InterfaceC2057v<AbstractC17751l1> interfaceC2057v3 = this.f90617s;
            AbstractC17751l1.a aVar3 = new AbstractC17751l1.a(strM9410e);
            dVar.f90626h = C13441l.m71974a(c2256f1);
            dVar.f90627i = strM9410e;
            dVar.f90636r = 1;
            if (interfaceC2057v3.emit(aVar3, dVar) != objM10689f) {
                str = strM9410e;
                C15836a.f84054a.m80962q("ScheduleManager").mo80954b("日程请求失败: " + str, new Object[0]);
                return C20221e0.f100007a;
            }
        }
        return objM10689f;
        String strM97542h0 = C20771a0.m97542h0(arrayList2, "。", null, null, 0, null, null, 62, null);
        InterfaceC2058w<AbstractC17748k1> interfaceC2058w = this.f90603e;
        C2256f1.b bVar3 = (C2256f1.b) C20771a0.m97534Z(c2256f2.m9409d());
        if (bVar3 == null || (cVarM9414a = bVar3.m9414a()) == null || (strM9418a = cVarM9414a.m9418a()) == null) {
            strM9418a = "";
        }
        interfaceC2058w.setValue(new AbstractC17748k1.d(strM9418a));
        if (C19614g0.m93923o0(strM97542h0)) {
            return C20221e0.f100007a;
        }
        dVar.f90626h = C13441l.m71974a(c2256f2);
        dVar.f90627i = C13441l.m71974a(arrayList);
        dVar.f90628j = C13441l.m71974a(arrayList2);
        dVar.f90629k = C13441l.m71974a(arrayList3);
        dVar.f90630l = C13441l.m71974a(strM97542h0);
        dVar.f90633o = i10;
        dVar.f90636r = 5;
    }

    /* JADX INFO: renamed from: G */
    public final void m86522G() {
        if (!this.f90605g.compareAndSet(false, true)) {
            C15836a.f84054a.m80962q("ScheduleManager").mo80953a("ScheduleManager already initialized", new Object[0]);
            return;
        }
        IAsrEngine iAsrEngineCreateAsrEngine = new SparkChainEngineFactory(null, 1, null).createAsrEngine();
        this.f90606h = iAsrEngineCreateAsrEngine;
        if (iAsrEngineCreateAsrEngine != null) {
            C20852i.m97865d(this.f90599a, null, null, new e(iAsrEngineCreateAsrEngine, this, null), 3, null);
            C20852i.m97865d(this.f90599a, null, null, new f(iAsrEngineCreateAsrEngine, this, null), 3, null);
            C20852i.m97865d(this.f90599a, null, null, new g(iAsrEngineCreateAsrEngine, this, null), 3, null);
        }
        C20852i.m97865d(this.f90599a, null, null, new h(null), 3, null);
        C20852i.m97865d(this.f90599a, null, null, new i(null), 3, null);
        C20852i.m97865d(this.f90599a, null, null, new j(null), 3, null);
        C20852i.m97865d(this.f90599a, null, null, new k(null), 3, null);
        C15836a.f84054a.m80962q("ScheduleManager").mo80956h("ScheduleManager initialized", new Object[0]);
    }

    /* JADX INFO: renamed from: H */
    public final b m86523H(String str) {
        C16522u c16522u;
        try {
            String strM9537c = C2286p1.f10240a.m9537c(str);
            AbstractC16581b abstractC16581b = this.f90601c;
            abstractC16581b.m83166d();
            C2306z0 c2306z0 = (C2306z0) abstractC16581b.m83163a(C2306z0.Companion.serializer(), strM9537c);
            C15836a.f84054a.m80962q("ScheduleManager").mo80953a("解析日程 operate=" + c2306z0.m9640f() + ", data=" + c2306z0.m9638d().size() + "条, message=" + c2306z0.m9639e(), new Object[0]);
            List<C2241a1> listM9638d = c2306z0.m9638d();
            ArrayList arrayList = new ArrayList();
            for (C2241a1 c2241a1 : listM9638d) {
                long jM86524I = m86524I(c2241a1.m9362a());
                if (jM86524I > 0) {
                    c16522u = new C16522u(0L, c2241a1.m9363b(), jM86524I, null, 9, null);
                } else {
                    C15836a.f84054a.m80962q("ScheduleManager").mo80959n("跳过无效时间: next_time=" + c2241a1.m9362a() + ", title=" + c2241a1.m9363b(), new Object[0]);
                    c16522u = null;
                }
                if (c16522u != null) {
                    arrayList.add(c16522u);
                }
            }
            return new b(arrayList, c2306z0.m9639e(), c2306z0.m9640f());
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("ScheduleManager").mo80955c(e10, "解析日程失败, content=" + str, new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: I */
    public final long m86524I(String str) {
        try {
            Date date = this.f90602d.parse(str);
            if (date != null) {
                return date.getTime();
            }
            return 0L;
        } catch (Exception unused) {
            C15836a.f84054a.m80962q("ScheduleManager").mo80959n("时间解析失败: " + str, new Object[0]);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m86525J() {
        this.f90603e.setValue(AbstractC17748k1.b.f90690a);
    }

    /* JADX INFO: renamed from: K */
    public final void m86526K() {
        InterfaceC20820b2 interfaceC20820b2 = this.f90616r;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f90616r = C20852i.m97865d(this.f90599a, null, null, new l(null), 3, null);
    }

    /* JADX INFO: renamed from: L */
    public final void m86527L(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        C20852i.m97865d(this.f90599a, null, null, new m(str, str2, str3, null), 3, null);
    }

    /* JADX INFO: renamed from: N */
    public final void m86528N(String str) {
        str.getClass();
        C21275b0 c21275b0 = C21275b0.f103086a;
        String strM99174n = c21275b0.m99174n("kv_sr_user_id", "");
        strM99174n.getClass();
        if (strM99174n.length() == 0) {
            strM99174n = UUID.randomUUID().toString();
            c21275b0.m99175p("kv_sr_user_id", strM99174n);
        }
        this.f90612n = strM99174n;
        this.f90613o = str;
        C15836a.f84054a.m80962q("ScheduleManager").mo80953a("setVoiceContext userId=" + strM99174n + ", bindId=" + str, new Object[0]);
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
    /* JADX INFO: renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m86529P(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        n nVar;
        ?? r10;
        ?? r12;
        if (interfaceC2014e instanceof n) {
            nVar = (n) interfaceC2014e;
            int i10 = nVar.f90678m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar.f90678m = i10 - Integer.MIN_VALUE;
            } else {
                nVar = new n(interfaceC2014e);
            }
        } else {
            nVar = new n(interfaceC2014e);
        }
        n nVar2 = nVar;
        Object obj = nVar2.f90676k;
        Object objM10689f = C2524c.m10689f();
        ?? r11 = nVar2.f90678m;
        try {
            if (r11 == 0) {
                C20234p.m95621b(obj);
                ?? M93942u1 = str.length() > 800 ? C19618i0.m93942u1(str, 800) : str;
                if (C19614g0.m93923o0(M93942u1)) {
                    return C20221e0.f100007a;
                }
                m86532S();
                this.f90614p.set(true);
                InterfaceC2057v<AbstractC17751l1> interfaceC2057v = this.f90617s;
                AbstractC17751l1.f fVar = AbstractC17751l1.f.f90805a;
                nVar2.f90673h = C13441l.m71974a(str);
                nVar2.f90674i = M93942u1;
                nVar2.f90678m = 1;
                if (interfaceC2057v.emit(fVar, nVar2) != objM10689f) {
                    r10 = str;
                    r12 = M93942u1;
                }
                return objM10689f;
            }
            if (r11 == 1) {
                String str2 = (String) nVar2.f90674i;
                String str3 = (String) nVar2.f90673h;
                C20234p.m95621b(obj);
                r10 = str3;
                r12 = str2;
            } else if (r11 == 2) {
                String str4 = (String) nVar2.f90674i;
                String str5 = (String) nVar2.f90673h;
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
            ?? M86518C = m86518C();
            TtsConfig ttsConfig = new TtsConfig("x4_yezi", 55, 55, 80, 16000);
            nVar2.f90673h = C13441l.m71974a(r10);
            nVar2.f90674i = C13441l.m71974a(r12);
            nVar2.f90678m = 2;
            Object objSynthesize = M86518C.synthesize(r12, ttsConfig, nVar2);
            r11 = r10;
            str = objSynthesize;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("ScheduleManager").mo80955c(e10, "TTS synthesize 异常", new Object[0]);
            this.f90614p.set(false);
            InterfaceC2057v<AbstractC17751l1> interfaceC2057v2 = this.f90617s;
            String message = e10.getMessage();
            if (message == null) {
                message = "语音合成失败";
            }
            AbstractC17751l1.a aVar = new AbstractC17751l1.a(message);
            nVar2.f90673h = C13441l.m71974a(r11);
            nVar2.f90674i = C13441l.m71974a(str);
            nVar2.f90675j = C13441l.m71974a(e10);
            nVar2.f90678m = 3;
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m86530Q() {
        if (!this.f90605g.get()) {
            C15836a.f84054a.m80962q("ScheduleManager").mo80959n("startAsrListening before init, ignored", new Object[0]);
            return;
        }
        IAsrEngine iAsrEngine = this.f90606h;
        if (iAsrEngine == null) {
            C15836a.f84054a.m80962q("ScheduleManager").mo80954b("ASR engine is null", new Object[0]);
            return;
        }
        m86532S();
        InterfaceC20820b2 interfaceC20820b2 = this.f90616r;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f90611m = null;
        this.f90615q.set(false);
        this.f90610l = true;
        C20852i.m97865d(this.f90599a, null, null, new o(iAsrEngine, null), 3, null);
    }

    /* JADX INFO: renamed from: R */
    public final void m86531R() {
        if (this.f90605g.get()) {
            this.f90610l = false;
            C20852i.m97865d(this.f90599a, null, null, new p(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m86532S() {
        if (this.f90614p.compareAndSet(true, false)) {
            try {
                m86518C().stop();
            } catch (Exception unused) {
            }
            C20852i.m97865d(this.f90599a, null, null, new q(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m86533x() {
        this.f90610l = false;
        this.f90611m = null;
        this.f90615q.set(false);
        InterfaceC20820b2 interfaceC20820b2 = this.f90616r;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        try {
            IAsrEngine iAsrEngine = this.f90606h;
            if (iAsrEngine != null) {
                iAsrEngine.cancel();
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("ScheduleManager").mo80960o(e10, "asrEngine.cancel failed", new Object[0]);
        }
        m86532S();
    }

    /* JADX INFO: renamed from: y */
    public final void m86534y(byte[] bArr) {
        IAsrEngine iAsrEngine;
        if (bArr == null || bArr.length == 0 || (iAsrEngine = this.f90606h) == null || !this.f90610l) {
            return;
        }
        int length = bArr.length / 40;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 * 40;
            i10++;
            byte[] bArrDecode$default = Opus.decode$default(m86516A(), C20796n.m97690f0(bArr, C18912h.m91904p(i11, i10 * 40)), Constants.FrameSize.Companion._320(), 0, 4, (Object) null);
            if (bArrDecode$default != null) {
                iAsrEngine.writeAudioData(bArrDecode$default);
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final AudioPlayer m86535z() {
        return (AudioPlayer) this.f90608j.getValue();
    }

    /* JADX INFO: renamed from: ql.j1$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C17745j1 m86536a() {
            return (C17745j1) C17745j1.f90598v.getValue();
        }

        public a() {
        }
    }
}
