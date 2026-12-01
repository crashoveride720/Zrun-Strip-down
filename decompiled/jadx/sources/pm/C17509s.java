package pm;

import android.content.Context;
import bo.InterfaceC2014e;
import co.C2524c;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.analytics.pro.C11869f;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.util.Locale;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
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
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20847h;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import sk.C18510e;
import sk.EnumC18512g;
import tk.C18900b;

/* JADX INFO: renamed from: pm.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C17509s {

    /* JADX INFO: renamed from: l */
    public static final a f89242l = new a(null);

    /* JADX INFO: renamed from: a */
    public final Context f89243a;

    /* JADX INFO: renamed from: b */
    public final int f89244b;

    /* JADX INFO: renamed from: c */
    public final int f89245c;

    /* JADX INFO: renamed from: d */
    public final EnumC18512g f89246d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2058w<b> f89247e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC2041k0<b> f89248f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC20877n0 f89249g;

    /* JADX INFO: renamed from: h */
    public C18900b f89250h;

    /* JADX INFO: renamed from: i */
    public final C18510e f89251i;

    /* JADX INFO: renamed from: j */
    public EnumC18512g f89252j;

    /* JADX INFO: renamed from: k */
    public InterfaceC20820b2 f89253k;

    /* JADX INFO: renamed from: pm.s$b */
    public enum b {
        IDLE,
        PLAYING,
        STOPPED,
        ERROR;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f89259f = C13782b.m73170a(m85491a());
    }

    /* JADX INFO: renamed from: pm.s$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationAudioPlayer", m71961f = "InterpretationAudioPlayer.kt", m71962l = {249, 251}, m71963m = "handleOutputModeChange")
    public static final class c extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f89260h;

        /* JADX INFO: renamed from: i */
        public int f89261i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f89262j;

        /* JADX INFO: renamed from: l */
        public int f89264l;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f89262j = obj;
            this.f89264l |= Integer.MIN_VALUE;
            return C17509s.this.m85484f(null, this);
        }
    }

    /* JADX INFO: renamed from: pm.s$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationAudioPlayer", m71961f = "InterpretationAudioPlayer.kt", m71962l = {Command.CMD_GET_LOW_LATENCY_SETTINGS}, m71963m = "handlePlayerError")
    public static final class d extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f89265h;

        /* JADX INFO: renamed from: i */
        public Object f89266i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f89267j;

        /* JADX INFO: renamed from: l */
        public int f89269l;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f89267j = obj;
            this.f89269l |= Integer.MIN_VALUE;
            return C17509s.this.m85485g(null, this);
        }
    }

    /* JADX INFO: renamed from: pm.s$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationAudioPlayer$release$1", m71961f = "InterpretationAudioPlayer.kt", m71962l = {358, 360}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f89270h;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17509s.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
        
            if (p766yo.C20917x0.m98062a(100, r6) == r0) goto L22;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89270h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C18900b c18900b = C17509s.this.f89250h;
                    if (c18900b != null) {
                        this.f89270h = 1;
                        if (c18900b.m91851c(this) == objM10689f) {
                        }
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
                C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80953a("播放器已停止，等待释放...", new Object[0]);
                this.f89270h = 2;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80960o(e10, "停止播放器时出错", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: pm.s$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationAudioPlayer", m71961f = "InterpretationAudioPlayer.kt", m71962l = {333}, m71963m = "stop")
    public static final class f extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public /* synthetic */ Object f89272h;

        /* JADX INFO: renamed from: j */
        public int f89274j;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f89272h = obj;
            this.f89274j |= Integer.MIN_VALUE;
            return C17509s.this.m85488k(this);
        }
    }

    /* JADX INFO: renamed from: pm.s$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationAudioPlayer$subscribeToOutputModeChanges$1", m71961f = "InterpretationAudioPlayer.kt", m71962l = {152}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f89275h;

        /* JADX INFO: renamed from: pm.s$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17509s f89277a;

            public a(C17509s c17509s) {
                this.f89277a = c17509s;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(EnumC18512g enumC18512g, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                if (enumC18512g == this.f89277a.f89252j) {
                    return C20221e0.f100007a;
                }
                C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80956h("🔄 检测到音频输出模式变化: " + this.f89277a.f89252j + " → " + enumC18512g, new Object[0]);
                Object objM85484f = this.f89277a.m85484f(enumC18512g, interfaceC2014e);
                return objM85484f == C2524c.m10689f() ? objM85484f : C20221e0.f100007a;
            }
        }

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17509s.this.new g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89275h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<EnumC18512g> interfaceC2041k0M89819s = C17509s.this.f89251i.m89819s();
                a aVar = new a(C17509s.this);
                this.f89275h = 1;
                if (interfaceC2041k0M89819s.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: pm.s$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationAudioPlayer$subscribeToPlayerErrors$1", m71961f = "InterpretationAudioPlayer.kt", m71962l = {177}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f89278h;

        /* JADX INFO: renamed from: pm.s$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17509s f89280a;

            public a(C17509s c17509s) {
                this.f89280a = c17509s;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C18900b.a aVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                if (!(aVar instanceof C18900b.a.C21779a)) {
                    if (aVar instanceof C18900b.a.b) {
                        C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80953a("播放器已停止", new Object[0]);
                    }
                    return C20221e0.f100007a;
                }
                C18900b.a.C21779a c21779a = (C18900b.a.C21779a) aVar;
                C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80960o(c21779a.m91852a(), "播放器错误，尝试自动恢复", new Object[0]);
                Object objM85485g = this.f89280a.m85485g(c21779a.m91852a(), interfaceC2014e);
                return objM85485g == C2524c.m10689f() ? objM85485g : C20221e0.f100007a;
            }
        }

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17509s.this.new h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2021a0<C18900b.a> interfaceC2021a0M91850b;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89278h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C18900b c18900b = C17509s.this.f89250h;
                if (c18900b == null || (interfaceC2021a0M91850b = c18900b.m91850b()) == null) {
                    return C20221e0.f100007a;
                }
                a aVar = new a(C17509s.this);
                this.f89278h = 1;
                if (interfaceC2021a0M91850b.mo1397a(aVar, this) == objM10689f) {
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

    public C17509s(Context context, int i10, int i11, EnumC18512g enumC18512g) {
        context.getClass();
        this.f89243a = context;
        this.f89244b = i10;
        this.f89245c = i11;
        this.f89246d = enumC18512g;
        InterfaceC2058w<b> interfaceC2058wM8759a = C2045m0.m8759a(b.IDLE);
        this.f89247e = interfaceC2058wM8759a;
        this.f89248f = C2030f.m8696b(interfaceC2058wM8759a);
        this.f89249g = C20881o0.m98017a(C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)));
        this.f89251i = C18510e.f94227t.m89828a(context);
        this.f89252j = EnumC18512g.SPEAKER;
        m85483i(this, null, 1, null);
        if (enumC18512g == null) {
            m85489l();
            C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80953a("已启用自动音频输出切换", new Object[0]);
            return;
        }
        C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80959n("已禁用自动音频输出切换（强制使用: " + enumC18512g + "）", new Object[0]);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m85483i(C17509s c17509s, EnumC18512g enumC18512g, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC18512g = null;
        }
        c17509s.m85486h(enumC18512g);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0092 A[Catch: Exception -> 0x003c, PHI: r12 r13
      0x0092: PHI (r12v4 sk.g) = (r12v0 sk.g), (r12v0 sk.g), (r12v9 sk.g) binds: [B:30:0x0083, B:32:0x008f, B:21:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r13v10 int) = (r13v8 int), (r13v8 int), (r13v13 int) binds: [B:30:0x0083, B:32:0x008f, B:21:0x004f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x003c, blocks: (B:13:0x0035, B:37:0x00ae, B:39:0x00b2, B:40:0x00b5, B:42:0x00dc, B:20:0x004c, B:34:0x0092, B:23:0x0055, B:27:0x0062, B:29:0x0081, B:31:0x0085), top: B:47:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2 A[Catch: Exception -> 0x003c, TryCatch #0 {Exception -> 0x003c, blocks: (B:13:0x0035, B:37:0x00ae, B:39:0x00b2, B:40:0x00b5, B:42:0x00dc, B:20:0x004c, B:34:0x0092, B:23:0x0055, B:27:0x0062, B:29:0x0081, B:31:0x0085), top: B:47:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc A[Catch: Exception -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x003c, blocks: (B:13:0x0035, B:37:0x00ae, B:39:0x00b2, B:40:0x00b5, B:42:0x00dc, B:20:0x004c, B:34:0x0092, B:23:0x0055, B:27:0x0062, B:29:0x0081, B:31:0x0085), top: B:47:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ab, code lost:
    
        if (p766yo.C20917x0.m98062a(100, r2) == r3) goto L36;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m85484f(EnumC18512g enumC18512g, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        c cVar;
        int i10;
        C18900b c18900b;
        C15836a.a aVar;
        if (interfaceC2014e instanceof c) {
            cVar = (c) interfaceC2014e;
            int i11 = cVar.f89264l;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                cVar.f89264l = i11 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2014e);
            }
        } else {
            cVar = new c(interfaceC2014e);
        }
        Object obj = cVar.f89262j;
        Object objM10689f = C2524c.m10689f();
        int i12 = cVar.f89264l;
        try {
            if (i12 != 0) {
                if (i12 == 1) {
                    int i13 = cVar.f89261i;
                    EnumC18512g enumC18512g2 = (EnumC18512g) cVar.f89260h;
                    C20234p.m95621b(obj);
                    i10 = i13;
                    enumC18512g = enumC18512g2;
                    C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80953a("旧播放器已停止，等待播放循环结束...", new Object[0]);
                    cVar.f89260h = enumC18512g;
                    cVar.f89261i = i10;
                    cVar.f89264l = 2;
                } else {
                    if (i12 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i14 = cVar.f89261i;
                    EnumC18512g enumC18512g3 = (EnumC18512g) cVar.f89260h;
                    C20234p.m95621b(obj);
                    i10 = i14;
                    enumC18512g = enumC18512g3;
                }
                c18900b = this.f89250h;
                if (c18900b != null) {
                    c18900b.m91849a();
                }
                aVar = C15836a.f84054a;
                aVar.m80962q("InterpretationAudioPlayer").mo80953a("旧播放器已关闭", new Object[0]);
                m85486h(enumC18512g);
                aVar.m80962q("InterpretationAudioPlayer").mo80956h("✅ 音频输出已切换到: " + enumC18512g, new Object[0]);
                if (i10 != 0) {
                    aVar.m80962q("InterpretationAudioPlayer").mo80953a("播放器已准备就绪，等待音频数据恢复播放", new Object[0]);
                }
            } else {
                C20234p.m95621b(obj);
                i10 = this.f89247e.getValue() == b.PLAYING ? 1 : 0;
                C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80953a("准备切换输出模式，当前播放状态: " + this.f89247e.getValue(), new Object[0]);
                if (i10 != 0) {
                    C18900b c18900b2 = this.f89250h;
                    if (c18900b2 != null) {
                        cVar.f89260h = enumC18512g;
                        cVar.f89261i = i10;
                        cVar.f89264l = 1;
                        if (c18900b2.m91851c(cVar) != objM10689f) {
                            C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80953a("旧播放器已停止，等待播放循环结束...", new Object[0]);
                            cVar.f89260h = enumC18512g;
                            cVar.f89261i = i10;
                            cVar.f89264l = 2;
                        }
                    } else {
                        C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80953a("旧播放器已停止，等待播放循环结束...", new Object[0]);
                        cVar.f89260h = enumC18512g;
                        cVar.f89261i = i10;
                        cVar.f89264l = 2;
                    }
                    return objM10689f;
                }
                c18900b = this.f89250h;
                if (c18900b != null) {
                    c18900b.m91849a();
                }
                aVar = C15836a.f84054a;
                aVar.m80962q("InterpretationAudioPlayer").mo80953a("旧播放器已关闭", new Object[0]);
                m85486h(enumC18512g);
                aVar.m80962q("InterpretationAudioPlayer").mo80956h("✅ 音频输出已切换到: " + enumC18512g, new Object[0]);
                if (i10 != 0) {
                    aVar.m80962q("InterpretationAudioPlayer").mo80953a("播放器已准备就绪，等待音频数据恢复播放", new Object[0]);
                }
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80955c(e10, "切换音频输出模式失败", new Object[0]);
            this.f89247e.setValue(b.ERROR);
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m85485g(Throwable th2, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        d dVar;
        String lowerCase;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i10 = dVar.f89269l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f89269l = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        Object obj = dVar.f89267j;
        Object objM10689f = C2524c.m10689f();
        int i11 = dVar.f89269l;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                String message = th2.getMessage();
                if (message != null) {
                    lowerCase = message.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (lowerCase == null) {
                        lowerCase = "";
                    }
                } else {
                    lowerCase = "";
                }
                if (C19614g0.m93895a0(lowerCase, "disconnect", false, 2, null) || C19614g0.m93895a0(lowerCase, "device", false, 2, null) || C19614g0.m93895a0(lowerCase, C11869f.f67394U, false, 2, null)) {
                    C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80959n("检测到音频设备错误，准备重新创建播放器", new Object[0]);
                    dVar.f89265h = C13441l.m71974a(th2);
                    dVar.f89266i = C13441l.m71974a(lowerCase);
                    dVar.f89269l = 1;
                    if (C20917x0.m98062a(200L, dVar) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80955c(th2, "播放器遇到未知错误", new Object[0]);
                    this.f89247e.setValue(b.ERROR);
                }
                return C20221e0.f100007a;
            }
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C18900b c18900b = this.f89250h;
            if (c18900b != null) {
                c18900b.m91849a();
            }
            m85483i(this, null, 1, null);
            C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80956h("✅ 播放器已自动恢复", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80955c(e10, "处理播放器错误时失败", new Object[0]);
            this.f89247e.setValue(b.ERROR);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: h */
    public final void m85486h(EnumC18512g enumC18512g) {
        try {
            EnumC18512g enumC18512g2 = this.f89246d;
            if (enumC18512g2 != null) {
                enumC18512g = enumC18512g2;
            } else if (enumC18512g == null) {
                enumC18512g = this.f89251i.m89820t();
            }
            this.f89252j = enumC18512g;
            this.f89250h = new C18900b(this.f89243a, this.f89244b, this.f89245c, enumC18512g);
            m85490m();
            C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80956h("播放器初始化成功: 采样率=" + this.f89244b + "Hz, 声道=" + this.f89245c + ", 输出模式=" + this.f89252j, new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80955c(e10, "播放器初始化失败", new Object[0]);
            this.f89247e.setValue(b.ERROR);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m85487j() {
        try {
            C20881o0.m98020d(this.f89249g, null, 1, null);
            C20847h.m97847b(null, new e(null), 1, null);
            C18900b c18900b = this.f89250h;
            if (c18900b != null) {
                c18900b.m91849a();
            }
            this.f89250h = null;
            this.f89247e.setValue(b.IDLE);
            C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80953a("播放器资源已释放", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80960o(e10, "释放播放器资源时出错", new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m85488k(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        f fVar;
        if (interfaceC2014e instanceof f) {
            fVar = (f) interfaceC2014e;
            int i10 = fVar.f89274j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f89274j = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC2014e);
            }
        } else {
            fVar = new f(interfaceC2014e);
        }
        Object obj = fVar.f89272h;
        Object objM10689f = C2524c.m10689f();
        int i11 = fVar.f89274j;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                C18900b c18900b = this.f89250h;
                if (c18900b != null) {
                    fVar.f89274j = 1;
                    if (c18900b.m91851c(fVar) == objM10689f) {
                        return objM10689f;
                    }
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            this.f89247e.setValue(b.STOPPED);
            C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80953a("音频播放已停止", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("InterpretationAudioPlayer").mo80955c(e10, "停止播放失败", new Object[0]);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: l */
    public final void m85489l() {
        C20852i.m97865d(this.f89249g, null, null, new g(null), 3, null);
    }

    /* JADX INFO: renamed from: m */
    public final void m85490m() {
        InterfaceC20820b2 interfaceC20820b2 = this.f89253k;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f89253k = C20852i.m97865d(this.f89249g, null, null, new h(null), 3, null);
    }

    /* JADX INFO: renamed from: pm.s$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ C17509s(Context context, int i10, int i11, EnumC18512g enumC18512g, int i12, C15509j c15509j) {
        this(context, (i12 & 2) != 0 ? 16000 : i10, (i12 & 4) != 0 ? 1 : i11, (i12 & 8) != 0 ? null : enumC18512g);
    }
}
