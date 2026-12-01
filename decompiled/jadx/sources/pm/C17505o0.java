package pm;

import android.content.Context;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.platform.comapi.UIMsg;
import com.umeng.analytics.pro.C11869f;
import com.zijun.zrun.R;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16028b3;
import nl.C16517p;
import nl.C16518q;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p034bl.C1637f;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p288dl.AbstractC13159m;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p409j8.C14800v;
import p467lq.C15836a;
import p508o6.C16666h;
import p585ql.C17719b;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p687vo.C19618i0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20804s;
import p766yo.C20847h;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21322v0;
import sk.C18510e;
import tk.C18901c;

/* JADX INFO: renamed from: pm.o0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17505o0 extends C1637f {

    /* JADX INFO: renamed from: N */
    public static final a f89163N = new a(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2057v<String> f89164A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2021a0<String> f89165B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2057v<String> f89166C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2021a0<String> f89167D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2058w<Boolean> f89168E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2041k0<Boolean> f89169F;

    /* JADX INFO: renamed from: G */
    public final List<b> f89170G;

    /* JADX INFO: renamed from: H */
    public long f89171H;

    /* JADX INFO: renamed from: I */
    public int f89172I;

    /* JADX INFO: renamed from: J */
    public String f89173J;

    /* JADX INFO: renamed from: K */
    public String f89174K;

    /* JADX INFO: renamed from: L */
    public String f89175L;

    /* JADX INFO: renamed from: M */
    public String f89176M;

    /* JADX INFO: renamed from: s */
    public Context f89177s;

    /* JADX INFO: renamed from: t */
    public C18901c f89178t;

    /* JADX INFO: renamed from: u */
    public C18510e f89179u;

    /* JADX INFO: renamed from: v */
    public C17509s f89180v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<c> f89181w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<c> f89182x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2057v<String> f89183y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2021a0<String> f89184z;

    /* JADX INFO: renamed from: pm.o0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final long f89185a;

        /* JADX INFO: renamed from: b */
        public final String f89186b;

        /* JADX INFO: renamed from: c */
        public final String f89187c;

        /* JADX INFO: renamed from: d */
        public final int f89188d;

        public b(long j10, String str, String str2, int i10) {
            str.getClass();
            str2.getClass();
            this.f89185a = j10;
            this.f89186b = str;
            this.f89187c = str2;
            this.f89188d = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m85469a() {
            return this.f89188d;
        }

        /* JADX INFO: renamed from: b */
        public final String m85470b() {
            return this.f89186b;
        }

        /* JADX INFO: renamed from: c */
        public final long m85471c() {
            return this.f89185a;
        }

        /* JADX INFO: renamed from: d */
        public final String m85472d() {
            return this.f89187c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f89185a == bVar.f89185a && C15526s.m79938b(this.f89186b, bVar.f89186b) && C15526s.m79938b(this.f89187c, bVar.f89187c) && this.f89188d == bVar.f89188d;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.f89185a) * 31) + this.f89186b.hashCode()) * 31) + this.f89187c.hashCode()) * 31) + Integer.hashCode(this.f89188d);
        }

        public String toString() {
            return "SubtitleData(timestamp=" + this.f89185a + ", sourceText=" + this.f89186b + ", translationText=" + this.f89187c + ", sequenceNumber=" + this.f89188d + ")";
        }
    }

    /* JADX INFO: renamed from: pm.o0$c */
    public enum c {
        IDLE,
        INITIALIZING,
        RECORDING,
        TRANSLATING,
        ERROR;


        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ InterfaceC13781a f89195g = C13782b.m73170a(m85473a());
    }

    /* JADX INFO: renamed from: pm.o0$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationViewModel$forceCleanup$1", m71961f = "InterpretationViewModel.kt", m71962l = {844}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f89196h;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17505o0.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89196h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C17509s c17509s = C17505o0.this.f89180v;
                if (c17509s == null) {
                    return null;
                }
                this.f89196h = 1;
                if (c17509s.m85488k(this) == objM10689f) {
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

    /* JADX INFO: renamed from: pm.o0$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationViewModel$forceCleanup$2", m71961f = "InterpretationViewModel.kt", m71962l = {864}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C18901c.d>, Object> {

        /* JADX INFO: renamed from: h */
        public int f89198h;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17505o0.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C18901c.d> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89198h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C18901c c18901c = C17505o0.this.f89178t;
            if (c18901c == null) {
                C15526s.m79949m("recordManager");
                c18901c = null;
            }
            this.f89198h = 1;
            Object objM91857e = c18901c.m91857e(this);
            return objM91857e == objM10689f ? objM10689f : objM91857e;
        }
    }

    /* JADX INFO: renamed from: pm.o0$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationViewModel", m71961f = "InterpretationViewModel.kt", m71962l = {820}, m71963m = "generateTitle")
    public static final class f extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public /* synthetic */ Object f89200h;

        /* JADX INFO: renamed from: j */
        public int f89202j;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f89200h = obj;
            this.f89202j |= Integer.MIN_VALUE;
            return C17505o0.this.m85454h0(this);
        }
    }

    /* JADX INFO: renamed from: pm.o0$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationViewModel$handleTtsAudioData$1", m71961f = "InterpretationViewModel.kt", m71962l = {553}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public boolean f89203h;

        /* JADX INFO: renamed from: i */
        public Object f89204i;

        /* JADX INFO: renamed from: j */
        public Object f89205j;

        /* JADX INFO: renamed from: k */
        public int f89206k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ byte[] f89207l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C17505o0 f89208m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(byte[] bArr, C17505o0 c17505o0, InterfaceC2014e<? super g> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f89207l = bArr;
            this.f89208m = c17505o0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new g(this.f89207l, this.f89208m, interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00b0  */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89206k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C21275b0 c21275b0 = C21275b0.f103086a;
                boolean zM99167a = c21275b0.m99167a("interpretation_save_audio_enabled", true);
                if (zM99167a) {
                    if (this.f89207l.length == 0) {
                        C15836a.f84054a.m80962q(this.f89208m.m8338O()).mo80953a("TTS 音频保存未启用，跳过保存", new Object[0]);
                    } else {
                        String strM99174n = c21275b0.m99174n("interpretation_audio_save_path", "");
                        C21322v0 c21322v0 = C21322v0.f103262a;
                        Context context = this.f89208m.f89177s;
                        if (context == null) {
                            C15526s.m79949m(C11869f.f67397X);
                            context = null;
                        }
                        String strM99382c = c21322v0.m99382c(context, this.f89207l, strM99174n, this.f89208m.f89171H);
                        if (strM99382c != null) {
                            C15836a.f84054a.m80962q(this.f89208m.m8338O()).mo80956h("TTS 音频已保存: ".concat(strM99382c), new Object[0]);
                            if (!this.f89208m.f89170G.isEmpty()) {
                                C17505o0 c17505o0 = this.f89208m;
                                this.f89204i = C13441l.m71974a(strM99174n);
                                this.f89205j = C13441l.m71974a(strM99382c);
                                this.f89203h = zM99167a;
                                this.f89206k = 1;
                                if (c17505o0.m85463q0(strM99382c, this) == objM10689f) {
                                    return objM10689f;
                                }
                            }
                        } else {
                            C15836a.f84054a.m80962q(this.f89208m.m8338O()).mo80954b("TTS 音频保存失败", new Object[0]);
                        }
                    }
                } else {
                    C15836a.f84054a.m80962q(this.f89208m.m8338O()).mo80953a("TTS 音频保存未启用，跳过保存", new Object[0]);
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

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: pm.o0$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationViewModel$onCleared$1", m71961f = "InterpretationViewModel.kt", m71962l = {898}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f89209h;

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17505o0.this.new h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89209h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C17509s c17509s = C17505o0.this.f89180v;
                if (c17509s == null) {
                    return null;
                }
                this.f89209h = 1;
                if (c17509s.m85488k(this) == objM10689f) {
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

    /* JADX INFO: renamed from: pm.o0$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationViewModel$onCleared$2", m71961f = "InterpretationViewModel.kt", m71962l = {919}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C18901c.d>, Object> {

        /* JADX INFO: renamed from: h */
        public int f89211h;

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17505o0.this.new i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C18901c.d> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89211h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C18901c c18901c = C17505o0.this.f89178t;
            if (c18901c == null) {
                C15526s.m79949m("recordManager");
                c18901c = null;
            }
            this.f89211h = 1;
            Object objM91857e = c18901c.m91857e(this);
            return objM91857e == objM10689f ? objM10689f : objM91857e;
        }
    }

    /* JADX INFO: renamed from: pm.o0$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationViewModel$saveHistoryOnStop$1", m71961f = "InterpretationViewModel.kt", m71962l = {648}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public boolean f89213h;

        /* JADX INFO: renamed from: i */
        public int f89214i;

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C17505o0.this.new j(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89214i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                boolean zM99167a = C21275b0.f103086a.m99167a("interpretation_save_audio_enabled", true);
                if (zM99167a) {
                    C15836a.f84054a.m80962q(C17505o0.this.m8338O()).mo80953a("音频保存已启用，由 AudioDataReady 事件处理保存", new Object[0]);
                    return C20221e0.f100007a;
                }
                C17505o0 c17505o0 = C17505o0.this;
                this.f89213h = zM99167a;
                this.f89214i = 1;
                if (c17505o0.m85464r0(this) == objM10689f) {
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

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: pm.o0$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationViewModel", m71961f = "InterpretationViewModel.kt", m71962l = {577, 588, UIMsg.MSG_MAP_PANO_DATA}, m71963m = "saveTranslationHistoryWithAudio")
    public static final class k extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f89216h;

        /* JADX INFO: renamed from: i */
        public Object f89217i;

        /* JADX INFO: renamed from: j */
        public Object f89218j;

        /* JADX INFO: renamed from: k */
        public Object f89219k;

        /* JADX INFO: renamed from: l */
        public long f89220l;

        /* JADX INFO: renamed from: m */
        public long f89221m;

        /* JADX INFO: renamed from: n */
        public /* synthetic */ Object f89222n;

        /* JADX INFO: renamed from: p */
        public int f89224p;

        public k(InterfaceC2014e<? super k> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f89222n = obj;
            this.f89224p |= Integer.MIN_VALUE;
            return C17505o0.this.m85463q0(null, this);
        }
    }

    /* JADX INFO: renamed from: pm.o0$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationViewModel", m71961f = "InterpretationViewModel.kt", m71962l = {664, 675, 688}, m71963m = "saveTranslationHistoryWithoutAudio")
    public static final class l extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public long f89225h;

        /* JADX INFO: renamed from: i */
        public long f89226i;

        /* JADX INFO: renamed from: j */
        public Object f89227j;

        /* JADX INFO: renamed from: k */
        public Object f89228k;

        /* JADX INFO: renamed from: l */
        public Object f89229l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f89230m;

        /* JADX INFO: renamed from: o */
        public int f89232o;

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f89230m = obj;
            this.f89232o |= Integer.MIN_VALUE;
            return C17505o0.this.m85464r0(this);
        }
    }

    /* JADX INFO: renamed from: pm.o0$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationViewModel$subscribeToInterpretationEvents$1", m71961f = "InterpretationViewModel.kt", m71962l = {467}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f89233h;

        /* JADX INFO: renamed from: pm.o0$m$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17505o0 f89235a;

            public a(C17505o0 c17505o0) {
                this.f89235a = c17505o0;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC13159m abstractC13159m, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (abstractC13159m instanceof AbstractC13159m.h) {
                    C15836a.a aVar = C15836a.f84054a;
                    AbstractC13159m.h hVar = (AbstractC13159m.h) abstractC13159m;
                    aVar.m80962q(this.f89235a.m8338O()).mo80953a("收到原文: " + hVar.m70704a(), new Object[0]);
                    if (!this.f89235a.f89183y.mo8667b(hVar.m70704a())) {
                        aVar.m80962q(this.f89235a.m8338O()).mo80959n("原文发送失败，缓冲区已满", new Object[0]);
                    }
                    this.f89235a.f89175L = hVar.m70704a();
                    this.f89235a.m85468v0();
                } else if (!(abstractC13159m instanceof AbstractC13159m.j)) {
                    if (abstractC13159m instanceof AbstractC13159m.b) {
                        AbstractC13159m.b bVar = (AbstractC13159m.b) abstractC13159m;
                        C15836a.f84054a.m80962q(this.f89235a.m8338O()).mo80954b("收到错误: " + bVar.m70702a(), new Object[0]);
                        Object objEmit = this.f89235a.f89166C.emit(bVar.m70702a(), interfaceC2014e);
                        return objEmit == C2524c.m10689f() ? objEmit : C20221e0.f100007a;
                    }
                    if (abstractC13159m instanceof AbstractC13159m.e) {
                        C15836a.f84054a.m80962q(this.f89235a.m8338O()).mo80953a("翻译已启动", new Object[0]);
                    } else if (abstractC13159m instanceof AbstractC13159m.i) {
                        C15836a.f84054a.m80962q(this.f89235a.m8338O()).mo80958m("部分识别结果: " + ((AbstractC13159m.i) abstractC13159m).m70705a(), new Object[0]);
                    } else if (abstractC13159m instanceof AbstractC13159m.k) {
                        C15836a.f84054a.m80962q(this.f89235a.m8338O()).mo80953a("翻译开始: " + ((AbstractC13159m.k) abstractC13159m).m70706a(), new Object[0]);
                    } else if (abstractC13159m instanceof AbstractC13159m.g) {
                        C15836a.a aVar2 = C15836a.f84054a;
                        AbstractC13159m.g gVar = (AbstractC13159m.g) abstractC13159m;
                        aVar2.m80962q(this.f89235a.m8338O()).mo80953a("收到译文: " + gVar.m70703a(), new Object[0]);
                        if (!this.f89235a.f89164A.mo8667b(gVar.m70703a())) {
                            aVar2.m80962q(this.f89235a.m8338O()).mo80959n("译文发送失败，缓冲区已满", new Object[0]);
                        }
                        this.f89235a.f89176M = gVar.m70703a();
                        this.f89235a.m85468v0();
                    } else if (abstractC13159m instanceof AbstractC13159m.d) {
                        C15836a.f84054a.m80962q(this.f89235a.m8338O()).mo80953a("音频播放开始", new Object[0]);
                    } else if (abstractC13159m instanceof AbstractC13159m.c) {
                        C15836a.f84054a.m80962q(this.f89235a.m8338O()).mo80953a("音频播放完成", new Object[0]);
                    } else if (abstractC13159m instanceof AbstractC13159m.f) {
                        C15836a.f84054a.m80962q(this.f89235a.m8338O()).mo80953a("翻译已停止", new Object[0]);
                    } else {
                        if (!(abstractC13159m instanceof AbstractC13159m.a)) {
                            C16666h.m83504a();
                            return null;
                        }
                        AbstractC13159m.a aVar3 = (AbstractC13159m.a) abstractC13159m;
                        C15836a.f84054a.m80962q(this.f89235a.m8338O()).mo80953a("收到TTS音频数据: " + aVar3.m70701a().length + " bytes", new Object[0]);
                        this.f89235a.m85458l0(aVar3.m70701a());
                    }
                }
                return C20221e0.f100007a;
            }
        }

        public m(InterfaceC2014e<? super m> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C17505o0.this.new m(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89233h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<AbstractC13159m> interfaceC2021a0M86429u = C17719b.f90458u.m86435a().m86429u();
                a aVar = new a(C17505o0.this);
                this.f89233h = 1;
                if (interfaceC2021a0M86429u.mo1397a(aVar, this) == objM10689f) {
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

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C17505o0() {
        InterfaceC2058w<c> interfaceC2058wM8759a = C2045m0.m8759a(c.IDLE);
        this.f89181w = interfaceC2058wM8759a;
        this.f89182x = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2057v<String> interfaceC2057vM8676b = C2025c0.m8676b(0, 1, null, 4, null);
        this.f89183y = interfaceC2057vM8676b;
        this.f89184z = C2030f.m8695a(interfaceC2057vM8676b);
        InterfaceC2057v<String> interfaceC2057vM8676b2 = C2025c0.m8676b(0, 1, null, 4, null);
        this.f89164A = interfaceC2057vM8676b2;
        this.f89165B = C2030f.m8695a(interfaceC2057vM8676b2);
        InterfaceC2057v<String> interfaceC2057vM8676b3 = C2025c0.m8676b(0, 0, null, 7, null);
        this.f89166C = interfaceC2057vM8676b3;
        this.f89167D = C2030f.m8695a(interfaceC2057vM8676b3);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a2 = C2045m0.m8759a(Boolean.TRUE);
        this.f89168E = interfaceC2058wM8759a2;
        this.f89169F = C2030f.m8696b(interfaceC2058wM8759a2);
        this.f89170G = new ArrayList();
        this.f89173J = "";
        this.f89174K = "";
        this.f89175L = "";
        this.f89176M = "";
    }

    /* JADX INFO: renamed from: g0 */
    public final void m85453g0() {
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(m8338O()).mo80959n("⚠️ 强制清理资源...", new Object[0]);
        try {
            C18510e c18510e = null;
            C20847h.m97847b(null, new d(null), 1, null);
            aVar.m80962q(m8338O()).mo80953a("音频播放已停止", new Object[0]);
            if (this.f89178t != null) {
                try {
                    C20847h.m97847b(null, new e(null), 1, null);
                    aVar.m80962q(m8338O()).mo80953a("录音已停止", new Object[0]);
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "停止录音失败", new Object[0]);
                }
            }
            C18510e c18510e2 = this.f89179u;
            if (c18510e2 != null) {
                if (c18510e2 == null) {
                    C15526s.m79949m("audioOutputManager");
                    c18510e2 = null;
                }
                if (c18510e2.m89801A()) {
                    C18510e c18510e3 = this.f89179u;
                    if (c18510e3 == null) {
                        C15526s.m79949m("audioOutputManager");
                    } else {
                        c18510e = c18510e3;
                    }
                    c18510e.m89815o();
                    C15836a.f84054a.m80962q(m8338O()).mo80956h("✅ 蓝牙 SCO 已强制停止", new Object[0]);
                }
            }
            this.f89181w.setValue(c.IDLE);
            this.f89170G.clear();
            C15836a.f84054a.m80962q(m8338O()).mo80956h("✅ 强制清理完成", new Object[0]);
        } catch (Exception e11) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e11, "强制清理失败", new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h0 */
    public final Object m85454h0(InterfaceC2014e<? super String> interfaceC2014e) throws Throwable {
        f fVar;
        if (interfaceC2014e instanceof f) {
            fVar = (f) interfaceC2014e;
            int i10 = fVar.f89202j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f89202j = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC2014e);
            }
        } else {
            fVar = new f(interfaceC2014e);
        }
        Object objMo81733e = fVar.f89200h;
        Object objM10689f = C2524c.m10689f();
        int i11 = fVar.f89202j;
        try {
            if (i11 == 0) {
                C20234p.m95621b(objMo81733e);
                InterfaceC16028b3 interfaceC16028b3Mo66946t = C17726d0.f90531a.m86442b().mo66946t();
                fVar.f89202j = 1;
                objMo81733e = interfaceC16028b3Mo66946t.mo81733e(fVar);
                if (objMo81733e == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(objMo81733e);
            }
            int iIntValue = ((Number) objMo81733e).intValue();
            return C14800v.m76699b(R.string.ai_simultaneous_interpretation_title) + (iIntValue + 1);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "获取历史记录数量失败", new Object[0]);
            return C14800v.m76699b(R.string.ai_simultaneous_interpretation_title) + (System.currentTimeMillis() % ((long) 10000));
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final InterfaceC2021a0<String> m85455i0() {
        return this.f89167D;
    }

    /* JADX INFO: renamed from: j0 */
    public final InterfaceC2021a0<String> m85456j0() {
        return this.f89184z;
    }

    /* JADX INFO: renamed from: k0 */
    public final InterfaceC2021a0<String> m85457k0() {
        return this.f89165B;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m85458l0(byte[] bArr) {
        m8339P(new g(bArr, this, null));
    }

    /* JADX INFO: renamed from: m0 */
    public final void m85459m0(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f89170G.clear();
        this.f89172I = 0;
        this.f89171H = System.currentTimeMillis();
        this.f89173J = str;
        this.f89174K = str2;
        this.f89175L = "";
        this.f89176M = "";
        C15836a.f84054a.m80962q(m8338O()).mo80953a("翻译会话已初始化: " + str + " -> " + str2, new Object[0]);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m85460n0(Context context) {
        Context context2;
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.f89177s = applicationContext;
        Context context3 = this.f89177s;
        if (context3 == null) {
            C15526s.m79949m(C11869f.f67397X);
            context3 = null;
        }
        this.f89178t = new C18901c(context3);
        C18510e.b bVar = C18510e.f94227t;
        Context context4 = this.f89177s;
        if (context4 == null) {
            C15526s.m79949m(C11869f.f67397X);
            context4 = null;
        }
        this.f89179u = bVar.m89828a(context4);
        Context context5 = this.f89177s;
        if (context5 == null) {
            C15526s.m79949m(C11869f.f67397X);
            context2 = null;
        } else {
            context2 = context5;
        }
        this.f89180v = new C17509s(context2, 16000, 1, null, 8, null);
        m85466t0();
        C15836a.f84054a.m80962q(m8338O()).mo80953a("InterpretationViewModel 初始化完成（支持蓝牙 SCO 双向通信，16kHz）", new Object[0]);
    }

    /* JADX INFO: renamed from: o0 */
    public final InterfaceC2041k0<Boolean> m85461o0() {
        return this.f89169F;
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        super.onCleared();
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(m8338O()).mo80953a("InterpretationViewModel 清理资源开始...", new Object[0]);
        try {
            C20847h.m97847b(null, new h(null), 1, null);
            aVar.m80962q(m8338O()).mo80953a("音频播放已停止", new Object[0]);
            if (this.f89178t != null) {
                try {
                    C20847h.m97847b(null, new i(null), 1, null);
                    aVar.m80962q(m8338O()).mo80953a("录音已停止", new Object[0]);
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "停止录音失败", new Object[0]);
                }
            }
            C18510e c18510e = this.f89179u;
            if (c18510e != null) {
                if (c18510e == null) {
                    C15526s.m79949m("audioOutputManager");
                    c18510e = null;
                }
                if (c18510e.m89801A()) {
                    C18510e c18510e2 = this.f89179u;
                    if (c18510e2 == null) {
                        C15526s.m79949m("audioOutputManager");
                        c18510e2 = null;
                    }
                    c18510e2.m89815o();
                    C15836a.f84054a.m80962q(m8338O()).mo80956h("✅ 蓝牙 SCO 已停止（onCleared）", new Object[0]);
                }
            }
            C18901c c18901c = this.f89178t;
            if (c18901c != null) {
                if (c18901c == null) {
                    C15526s.m79949m("recordManager");
                    c18901c = null;
                }
                c18901c.m91855c();
                C15836a.f84054a.m80962q(m8338O()).mo80953a("录音资源已释放", new Object[0]);
            }
            C17509s c17509s = this.f89180v;
            if (c17509s != null) {
                c17509s.m85487j();
            }
            this.f89180v = null;
            C15836a.a aVar2 = C15836a.f84054a;
            aVar2.m80962q(m8338O()).mo80953a("音频播放器已释放", new Object[0]);
            aVar2.m80962q(m8338O()).mo80956h("✅ InterpretationViewModel 资源清理完成", new Object[0]);
        } catch (Exception e11) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e11, "清理资源时发生异常", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m85462p0() {
        m8339P(new j(null));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0131 A[Catch: Exception -> 0x0049, LOOP:0: B:40:0x012b->B:42:0x0131, LOOP_END, TryCatch #0 {Exception -> 0x0049, blocks: (B:14:0x0044, B:47:0x0183, B:21:0x0061, B:39:0x00ef, B:40:0x012b, B:42:0x0131, B:43:0x015a, B:24:0x006e, B:35:0x00b0, B:31:0x0095), top: B:52:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0181  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: q0 */
    public final Object m85463q0(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        k kVar;
        long jCurrentTimeMillis;
        String str2;
        String str3;
        long j10;
        String str4;
        C16517p c16517p;
        long jLongValue;
        List<C16518q> arrayList;
        InterfaceC16028b3 interfaceC16028b3Mo66946t;
        long j11;
        String str5;
        if (interfaceC2014e instanceof k) {
            kVar = (k) interfaceC2014e;
            int i10 = kVar.f89224p;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f89224p = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(interfaceC2014e);
            }
        } else {
            kVar = new k(interfaceC2014e);
        }
        Object objMo81735g = kVar.f89222n;
        Object objM10689f = C2524c.m10689f();
        int i11 = kVar.f89224p;
        try {
            if (i11 == 0) {
                C20234p.m95621b(objMo81735g);
                if (this.f89170G.isEmpty()) {
                    C15836a.f84054a.m80962q(m8338O()).mo80959n("字幕数据为空，仅保存音频文件记录", new Object[0]);
                    return C20221e0.f100007a;
                }
                jCurrentTimeMillis = System.currentTimeMillis() - this.f89171H;
                kVar.f89216h = str;
                kVar.f89220l = jCurrentTimeMillis;
                kVar.f89224p = 1;
                Object objM85454h0 = m85454h0(kVar);
                if (objM85454h0 != objM10689f) {
                    str2 = str;
                    objMo81735g = objM85454h0;
                }
                return objM10689f;
            }
            if (i11 == 1) {
                jCurrentTimeMillis = kVar.f89220l;
                String str6 = (String) kVar.f89216h;
                C20234p.m95621b(objMo81735g);
                str2 = str6;
            } else {
                if (i11 == 2) {
                    long j12 = kVar.f89220l;
                    c16517p = (C16517p) kVar.f89218j;
                    String str7 = (String) kVar.f89217i;
                    str4 = (String) kVar.f89216h;
                    C20234p.m95621b(objMo81735g);
                    j10 = j12;
                    str3 = str7;
                    jLongValue = ((Number) objMo81735g).longValue();
                    C15836a.f84054a.m80962q(m8338O()).mo80956h("历史记录已保存: id=" + jLongValue + ", audioPath=" + str4, new Object[0]);
                    List<b> list = this.f89170G;
                    arrayList = new ArrayList<>(C20804s.m97735v(list, 10));
                    for (b bVar : list) {
                        arrayList.add(new C16518q(0L, jLongValue, bVar.m85471c(), bVar.m85470b(), bVar.m85472d(), bVar.m85469a(), 1, null));
                    }
                    interfaceC16028b3Mo66946t = C17726d0.f90531a.m86442b().mo66946t();
                    kVar.f89216h = C13441l.m71974a(str4);
                    kVar.f89217i = str3;
                    kVar.f89218j = C13441l.m71974a(c16517p);
                    kVar.f89219k = arrayList;
                    kVar.f89220l = j10;
                    kVar.f89221m = jLongValue;
                    kVar.f89224p = 3;
                    if (interfaceC16028b3Mo66946t.mo81738j(arrayList, kVar) != objM10689f) {
                        j11 = j10;
                        str5 = str3;
                    }
                    return objM10689f;
                }
                if (i11 != 3) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j11 = kVar.f89220l;
                arrayList = (List) kVar.f89219k;
                str5 = (String) kVar.f89217i;
                C20234p.m95621b(objMo81735g);
            }
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(m8338O()).mo80956h("字幕已保存: count=" + arrayList.size(), new Object[0]);
            this.f89170G.clear();
            this.f89172I = 0;
            aVar.m80962q(m8338O()).mo80956h("✅ 翻译历史保存完成（含音频）: " + str5 + ", 时长=" + j11 + "ms, 字幕=" + arrayList.size() + "条", new Object[0]);
            return C20221e0.f100007a;
            long j13 = jCurrentTimeMillis;
            str3 = (String) objMo81735g;
            C16517p c16517p2 = new C16517p(0L, str3, this.f89171H, j13, str2, this.f89173J, this.f89174K, 1, null);
            j10 = j13;
            str4 = str2;
            InterfaceC16028b3 interfaceC16028b3Mo66946t2 = C17726d0.f90531a.m86442b().mo66946t();
            kVar.f89216h = str4;
            kVar.f89217i = str3;
            kVar.f89218j = C13441l.m71974a(c16517p2);
            kVar.f89220l = j10;
            kVar.f89224p = 2;
            objMo81735g = interfaceC16028b3Mo66946t2.mo81735g(c16517p2, kVar);
            if (objMo81735g != objM10689f) {
                c16517p = c16517p2;
                jLongValue = ((Number) objMo81735g).longValue();
                C15836a.f84054a.m80962q(m8338O()).mo80956h("历史记录已保存: id=" + jLongValue + ", audioPath=" + str4, new Object[0]);
                List<b> list2 = this.f89170G;
                arrayList = new ArrayList<>(C20804s.m97735v(list2, 10));
                while (r0.hasNext()) {
                    arrayList.add(new C16518q(0L, jLongValue, bVar.m85471c(), bVar.m85470b(), bVar.m85472d(), bVar.m85469a(), 1, null));
                }
                interfaceC16028b3Mo66946t = C17726d0.f90531a.m86442b().mo66946t();
                kVar.f89216h = C13441l.m71974a(str4);
                kVar.f89217i = str3;
                kVar.f89218j = C13441l.m71974a(c16517p);
                kVar.f89219k = arrayList;
                kVar.f89220l = j10;
                kVar.f89221m = jLongValue;
                kVar.f89224p = 3;
                if (interfaceC16028b3Mo66946t.mo81738j(arrayList, kVar) != objM10689f) {
                    j11 = j10;
                    str5 = str3;
                    C15836a.a aVar2 = C15836a.f84054a;
                    aVar2.m80962q(m8338O()).mo80956h("字幕已保存: count=" + arrayList.size(), new Object[0]);
                    this.f89170G.clear();
                    this.f89172I = 0;
                    aVar2.m80962q(m8338O()).mo80956h("✅ 翻译历史保存完成（含音频）: " + str5 + ", 时长=" + j11 + "ms, 字幕=" + arrayList.size() + "条", new Object[0]);
                    return C20221e0.f100007a;
                }
            }
            return objM10689f;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "保存翻译历史失败", new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x011a A[Catch: Exception -> 0x0047, LOOP:0: B:38:0x0114->B:40:0x011a, LOOP_END, TryCatch #0 {Exception -> 0x0047, blocks: (B:14:0x0042, B:45:0x0164, B:21:0x005b, B:37:0x00d8, B:38:0x0114, B:40:0x011a, B:41:0x0141, B:24:0x0063, B:33:0x009b, B:30:0x0088), top: B:50:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0162  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: r0 */
    public final Object m85464r0(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        l lVar;
        long jCurrentTimeMillis;
        String str;
        C16517p c16517p;
        long j10;
        long jLongValue;
        List<C16518q> arrayList;
        InterfaceC16028b3 interfaceC16028b3Mo66946t;
        long j11;
        String str2;
        if (interfaceC2014e instanceof l) {
            lVar = (l) interfaceC2014e;
            int i10 = lVar.f89232o;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f89232o = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(interfaceC2014e);
            }
        } else {
            lVar = new l(interfaceC2014e);
        }
        Object objM85454h0 = lVar.f89230m;
        Object objM10689f = C2524c.m10689f();
        int i11 = lVar.f89232o;
        try {
            if (i11 == 0) {
                C20234p.m95621b(objM85454h0);
                if (this.f89170G.isEmpty()) {
                    C15836a.f84054a.m80962q(m8338O()).mo80959n("字幕数据为空，跳过保存", new Object[0]);
                    return C20221e0.f100007a;
                }
                jCurrentTimeMillis = System.currentTimeMillis() - this.f89171H;
                lVar.f89225h = jCurrentTimeMillis;
                lVar.f89232o = 1;
                objM85454h0 = m85454h0(lVar);
                if (objM85454h0 == objM10689f) {
                }
                return objM10689f;
            }
            if (i11 == 1) {
                jCurrentTimeMillis = lVar.f89225h;
                C20234p.m95621b(objM85454h0);
            } else {
                if (i11 == 2) {
                    j10 = lVar.f89225h;
                    c16517p = (C16517p) lVar.f89228k;
                    String str3 = (String) lVar.f89227j;
                    C20234p.m95621b(objM85454h0);
                    str = str3;
                    jLongValue = ((Number) objM85454h0).longValue();
                    C15836a.f84054a.m80962q(m8338O()).mo80956h("历史记录已保存: id=" + jLongValue + ", title=" + str, new Object[0]);
                    List<b> list = this.f89170G;
                    arrayList = new ArrayList<>(C20804s.m97735v(list, 10));
                    for (b bVar : list) {
                        arrayList.add(new C16518q(0L, jLongValue, bVar.m85471c(), bVar.m85470b(), bVar.m85472d(), bVar.m85469a(), 1, null));
                    }
                    interfaceC16028b3Mo66946t = C17726d0.f90531a.m86442b().mo66946t();
                    lVar.f89227j = str;
                    lVar.f89228k = C13441l.m71974a(c16517p);
                    lVar.f89229l = arrayList;
                    lVar.f89225h = j10;
                    lVar.f89226i = jLongValue;
                    lVar.f89232o = 3;
                    if (interfaceC16028b3Mo66946t.mo81738j(arrayList, lVar) != objM10689f) {
                        j11 = j10;
                        str2 = str;
                    }
                    return objM10689f;
                }
                if (i11 != 3) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j11 = lVar.f89225h;
                arrayList = (List) lVar.f89229l;
                str2 = (String) lVar.f89227j;
                C20234p.m95621b(objM85454h0);
            }
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(m8338O()).mo80956h("字幕已保存: count=" + arrayList.size(), new Object[0]);
            this.f89170G.clear();
            this.f89172I = 0;
            this.f89175L = "";
            this.f89176M = "";
            aVar.m80962q(m8338O()).mo80956h("✅ 翻译历史保存完成: " + str2 + ", 时长=" + j11 + "ms, 字幕=" + arrayList.size() + "条", new Object[0]);
            return C20221e0.f100007a;
            long j12 = jCurrentTimeMillis;
            str = (String) objM85454h0;
            C16517p c16517p2 = new C16517p(0L, str, this.f89171H, j12, "", this.f89173J, this.f89174K, 1, null);
            InterfaceC16028b3 interfaceC16028b3Mo66946t2 = C17726d0.f90531a.m86442b().mo66946t();
            lVar.f89227j = str;
            lVar.f89228k = C13441l.m71974a(c16517p2);
            lVar.f89225h = j12;
            lVar.f89232o = 2;
            objM85454h0 = interfaceC16028b3Mo66946t2.mo81735g(c16517p2, lVar);
            if (objM85454h0 != objM10689f) {
                c16517p = c16517p2;
                j10 = j12;
                jLongValue = ((Number) objM85454h0).longValue();
                C15836a.f84054a.m80962q(m8338O()).mo80956h("历史记录已保存: id=" + jLongValue + ", title=" + str, new Object[0]);
                List<b> list2 = this.f89170G;
                arrayList = new ArrayList<>(C20804s.m97735v(list2, 10));
                while (r0.hasNext()) {
                    arrayList.add(new C16518q(0L, jLongValue, bVar.m85471c(), bVar.m85470b(), bVar.m85472d(), bVar.m85469a(), 1, null));
                }
                interfaceC16028b3Mo66946t = C17726d0.f90531a.m86442b().mo66946t();
                lVar.f89227j = str;
                lVar.f89228k = C13441l.m71974a(c16517p);
                lVar.f89229l = arrayList;
                lVar.f89225h = j10;
                lVar.f89226i = jLongValue;
                lVar.f89232o = 3;
                if (interfaceC16028b3Mo66946t.mo81738j(arrayList, lVar) != objM10689f) {
                    j11 = j10;
                    str2 = str;
                    C15836a.a aVar2 = C15836a.f84054a;
                    aVar2.m80962q(m8338O()).mo80956h("字幕已保存: count=" + arrayList.size(), new Object[0]);
                    this.f89170G.clear();
                    this.f89172I = 0;
                    this.f89175L = "";
                    this.f89176M = "";
                    aVar2.m80962q(m8338O()).mo80956h("✅ 翻译历史保存完成: " + str2 + ", 时长=" + j11 + "ms, 字幕=" + arrayList.size() + "条", new Object[0]);
                    return C20221e0.f100007a;
                }
            }
            return objM10689f;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "保存翻译历史失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m85465s0(boolean z10) {
        if (this.f89168E.getValue().booleanValue() != z10) {
            this.f89168E.setValue(Boolean.valueOf(z10));
            C15836a.f84054a.m80962q(m8338O()).mo80953a("音频播放状态已设置为: ".concat(z10 ? "开启" : "关闭"), new Object[0]);
            C17719b.f90458u.m86435a().m86416T(z10);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m85466t0() {
        m8339P(new m(null));
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m85467u0() {
        boolean zBooleanValue = this.f89168E.getValue().booleanValue();
        boolean z10 = !zBooleanValue;
        this.f89168E.setValue(Boolean.valueOf(z10));
        C15836a.f84054a.m80962q(m8338O()).mo80953a("音频播放已".concat(!zBooleanValue ? "开启" : "关闭"), new Object[0]);
        C17719b.f90458u.m86435a().m86416T(z10);
        return z10;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m85468v0() {
        if (C19614g0.m93923o0(this.f89175L) || C19614g0.m93923o0(this.f89176M)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f89171H;
        String str = this.f89175L;
        String str2 = this.f89176M;
        int i10 = this.f89172I;
        this.f89172I = i10 + 1;
        b bVar = new b(jCurrentTimeMillis, str, str2, i10);
        this.f89170G.add(bVar);
        C15836a.f84054a.m80962q(m8338O()).mo80953a("收集字幕 #" + bVar.m85469a() + ": 原文=" + C19618i0.m93942u1(this.f89175L, 20) + "..., 译文=" + C19618i0.m93942u1(this.f89176M, 20) + "...", new Object[0]);
        this.f89175L = "";
        this.f89176M = "";
    }

    /* JADX INFO: renamed from: pm.o0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
