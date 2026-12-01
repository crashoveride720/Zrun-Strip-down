package p288dl;

import bo.InterfaceC2014e;
import cm.C2239a;
import co.C2524c;
import com.jieli.jl_rcsp.task.TaskListener;
import com.qix.library.sdk.BTCommandManager;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.zrun.R;
import com.zijun.zrun.model.PictureSizeModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import ml.InterfaceC16015a;
import nl.C16497a;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2057v;
import p311el.AbstractC13409n;
import p311el.C13402g;
import p311el.InterfaceC13406k;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p508o6.C16666h;
import p585ql.C17726d0;
import p585ql.C17732f0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20232n;
import p739xn.C20234p;
import p739xn.C20238t;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20803r;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;
import p789zl.C21272a0;
import p789zl.C21275b0;

/* JADX INFO: renamed from: dl.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13152f {

    /* JADX INFO: renamed from: j */
    public static final a f73922j = new a(null);

    /* JADX INFO: renamed from: k */
    public static final InterfaceC20227i<C13152f> f73923k = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: dl.e
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13152f.m70634a();
        }
    });

    /* JADX INFO: renamed from: l */
    public static final Map<String, Integer> f73924l = C20795m0.m97645k(C20238t.m95628a("205", 0), C20238t.m95628a("106", 1), C20238t.m95628a("105", 2), C20238t.m95628a("101", 3), C20238t.m95628a("303", 4), C20238t.m95628a("302", 5), C20238t.m95628a("305", 6), C20238t.m95628a("306", 7));

    /* JADX INFO: renamed from: a */
    public final String f73925a = "AIDialManager";

    /* JADX INFO: renamed from: b */
    public final InterfaceC20877n0 f73926b = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));

    /* JADX INFO: renamed from: c */
    public final InterfaceC13406k f73927c = C13402g.m71928o(C13402g.f75299a, null, 1, null);

    /* JADX INFO: renamed from: d */
    public String f73928d = "205";

    /* JADX INFO: renamed from: e */
    public String f73929e = "";

    /* JADX INFO: renamed from: f */
    public String f73930f = "";

    /* JADX INFO: renamed from: g */
    public String f73931g = "";

    /* JADX INFO: renamed from: h */
    public final InterfaceC2057v<AbstractC13153g> f73932h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC2021a0<AbstractC13153g> f73933i;

    /* JADX INFO: renamed from: dl.f$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIDialManager$generateImage$1", m71961f = "AIDialManager.kt", m71962l = {108, 110, UMErrorCode.E_UM_BE_EMPTY_URL_PATH, WebSocketProtocol.PAYLOAD_SHORT}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f73934h;

        /* JADX INFO: renamed from: i */
        public int f73935i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f73937k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ PictureSizeModel f73938l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f73939m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, PictureSizeModel pictureSizeModel, String str2, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f73937k = str;
            this.f73938l = pictureSizeModel;
            this.f73939m = str2;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13152f.this.new b(this.f73937k, this.f73938l, this.f73939m, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0071  */
        /* JADX WARN: Code duplicated, block: B:25:0x0080  */
        /* JADX WARN: Code duplicated, block: B:28:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:35:0x00d4  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00a2, code lost:
        
            if (r2.m70648o(r1, r4, r5, r13) == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00ce, code lost:
        
            if (r1.emit(r3, r13) == r0) goto L32;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            b bVar;
            AbstractC13409n abstractC13409n;
            AbstractC13409n.b bVar2;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f73935i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C13152f.this.f73932h;
                AbstractC13153g.e eVar = AbstractC13153g.e.f73963a;
                this.f73935i = 1;
                if (interfaceC2057v.emit(eVar, this) == objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                C20234p.m95621b(obj);
            } else if (i10 == 2) {
                C20234p.m95621b(obj);
                bVar = this;
                abstractC13409n = (AbstractC13409n) obj;
                if (abstractC13409n instanceof AbstractC13409n.b) {
                    bVar2 = (AbstractC13409n.b) abstractC13409n;
                    if (!bVar2.m71947a().isEmpty()) {
                        C13152f c13152f = C13152f.this;
                        String str = (String) ((C20232n) C20771a0.m97532X(bVar2.m71947a())).m95609d();
                        PictureSizeModel pictureSizeModel = bVar.f73938l;
                        String str2 = bVar.f73939m;
                        bVar.f73934h = C13441l.m71974a(abstractC13409n);
                        bVar.f73935i = 3;
                    }
                } else {
                    if (abstractC13409n instanceof AbstractC13409n.a) {
                        C16666h.m83504a();
                        return null;
                    }
                    BTCommandManager.getInstance().command_a2d_send_AiDial_MakeST((byte) 2);
                    InterfaceC2057v interfaceC2057v2 = C13152f.this.f73932h;
                    AbstractC13153g.a aVar = new AbstractC13153g.a(((AbstractC13409n.a) abstractC13409n).m71946a());
                    bVar.f73934h = C13441l.m71974a(abstractC13409n);
                    bVar.f73935i = 4;
                }
            } else {
                if (i10 != 3 && i10 != 4) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
            InterfaceC13406k interfaceC13406k = C13152f.this.f73927c;
            String str3 = this.f73937k;
            int aiDialWidth = this.f73938l.getAiDialWidth();
            int aiDialHeight = this.f73938l.getAiDialHeight();
            String str4 = C13152f.this.f73928d;
            String str5 = this.f73939m;
            this.f73935i = 2;
            bVar = this;
            obj = interfaceC13406k.mo71944a(str3, aiDialWidth, aiDialHeight, str4, str5, bVar);
            if (obj != objM10689f) {
                abstractC13409n = (AbstractC13409n) obj;
                if (abstractC13409n instanceof AbstractC13409n.b) {
                    bVar2 = (AbstractC13409n.b) abstractC13409n;
                    if (!bVar2.m71947a().isEmpty()) {
                        C13152f c13152f2 = C13152f.this;
                        String str6 = (String) ((C20232n) C20771a0.m97532X(bVar2.m71947a())).m95609d();
                        PictureSizeModel pictureSizeModel2 = bVar.f73938l;
                        String str7 = bVar.f73939m;
                        bVar.f73934h = C13441l.m71974a(abstractC13409n);
                        bVar.f73935i = 3;
                    }
                    return C20221e0.f100007a;
                }
                if (abstractC13409n instanceof AbstractC13409n.a) {
                    C16666h.m83504a();
                    return null;
                }
                BTCommandManager.getInstance().command_a2d_send_AiDial_MakeST((byte) 2);
                InterfaceC2057v interfaceC2057v3 = C13152f.this.f73932h;
                AbstractC13153g.a aVar2 = new AbstractC13153g.a(((AbstractC13409n.a) abstractC13409n).m71946a());
                bVar.f73934h = C13441l.m71974a(abstractC13409n);
                bVar.f73935i = 4;
            }
            return objM10689f;
        }
    }

    /* JADX INFO: renamed from: dl.f$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIDialManager", m71961f = "AIDialManager.kt", m71962l = {157}, m71963m = "processGeneratedImage")
    public static final class c extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f73940h;

        /* JADX INFO: renamed from: i */
        public Object f73941i;

        /* JADX INFO: renamed from: j */
        public Object f73942j;

        /* JADX INFO: renamed from: k */
        public Object f73943k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f73944l;

        /* JADX INFO: renamed from: n */
        public int f73946n;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f73944l = obj;
            this.f73946n |= Integer.MIN_VALUE;
            return C13152f.this.m70648o(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: dl.f$d */
    public static final class d implements TaskListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f73948b;

        /* JADX INFO: renamed from: dl.f$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIDialManager$sendImageToDevice$1$onBegin$1", m71961f = "AIDialManager.kt", m71962l = {171}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f73949h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C13152f f73950i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C13152f c13152f, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f73950i = c13152f;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f73950i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f73949h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f73950i.f73932h;
                    AbstractC13153g.d dVar = AbstractC13153g.d.f73962a;
                    this.f73949h = 1;
                    if (interfaceC2057v.emit(dVar, this) == objM10689f) {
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

        /* JADX INFO: renamed from: dl.f$d$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIDialManager$sendImageToDevice$1$onError$1", m71961f = "AIDialManager.kt", m71962l = {192}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f73951h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C13152f f73952i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f73953j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C13152f c13152f, String str, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f73952i = c13152f;
                this.f73953j = str;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f73952i, this.f73953j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f73951h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f73952i.f73932h;
                    AbstractC13153g.a aVar = new AbstractC13153g.a(this.f73953j);
                    this.f73951h = 1;
                    if (interfaceC2057v.emit(aVar, this) == objM10689f) {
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

        /* JADX INFO: renamed from: dl.f$d$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIDialManager$sendImageToDevice$1$onFinish$1", m71961f = "AIDialManager.kt", m71962l = {185}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f73954h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C13152f f73955i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C13152f c13152f, InterfaceC2014e<? super c> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f73955i = c13152f;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f73955i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f73954h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f73955i.f73932h;
                    AbstractC13153g.b bVar = AbstractC13153g.b.f73960a;
                    this.f73954h = 1;
                    if (interfaceC2057v.emit(bVar, this) == objM10689f) {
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

        /* JADX INFO: renamed from: dl.f$d$d, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIDialManager$sendImageToDevice$1$onProgress$1", m71961f = "AIDialManager.kt", m71962l = {178}, m71963m = "invokeSuspend")
        public static final class C21701d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f73956h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C13152f f73957i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f73958j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21701d(C13152f c13152f, int i10, InterfaceC2014e<? super C21701d> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f73957i = c13152f;
                this.f73958j = i10;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new C21701d(this.f73957i, this.f73958j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((C21701d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f73956h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f73957i.f73932h;
                    AbstractC13153g.c cVar = new AbstractC13153g.c(this.f73958j);
                    this.f73956h = 1;
                    if (interfaceC2057v.emit(cVar, this) == objM10689f) {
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

        public d(boolean z10) {
            this.f73948b = z10;
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onBegin() {
            C15836a.f84054a.m80962q(C13152f.this.f73925a).mo80953a("开始传输", new Object[0]);
            if (this.f73948b) {
                C20852i.m97865d(C13152f.this.f73926b, null, null, new a(C13152f.this, null), 3, null);
            }
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onCancel(int i10) {
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onError(int i10, String str) {
            str.getClass();
            C15836a.f84054a.m80962q(C13152f.this.f73925a).mo80954b("传输错误：" + i10 + " " + str, new Object[0]);
            if (this.f73948b) {
                C20852i.m97865d(C13152f.this.f73926b, null, null, new b(C13152f.this, str, null), 3, null);
            }
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            C15836a.f84054a.m80962q(C13152f.this.f73925a).mo80953a("传输完成", new Object[0]);
            if (this.f73948b) {
                C20852i.m97865d(C13152f.this.f73926b, null, null, new c(C13152f.this, null), 3, null);
            }
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onProgress(int i10) {
            C15836a.f84054a.m80962q(C13152f.this.f73925a).mo80953a("传输进度：" + i10, new Object[0]);
            if (this.f73948b) {
                C20852i.m97865d(C13152f.this.f73926b, null, null, new C21701d(C13152f.this, i10, null), 3, null);
            }
        }
    }

    public C13152f() {
        InterfaceC2057v<AbstractC13153g> interfaceC2057vM8676b = C2025c0.m8676b(0, 10, null, 5, null);
        this.f73932h = interfaceC2057vM8676b;
        this.f73933i = C2030f.m8695a(interfaceC2057vM8676b);
    }

    /* JADX INFO: renamed from: a */
    public static C13152f m70634a() {
        return new C13152f();
    }

    /* JADX INFO: renamed from: i */
    public final void m70642i(String str) {
        PictureSizeModel pictureSizeModel;
        C21275b0 c21275b0 = C21275b0.f103086a;
        String strM99174n = c21275b0.m99174n("device_mac", "");
        if (strM99174n == null || (pictureSizeModel = (PictureSizeModel) c21275b0.m99172k().m63907f("device_picture_info", PictureSizeModel.class)) == null) {
            return;
        }
        C20852i.m97865d(this.f73926b, null, null, new b(str, pictureSizeModel, strM99174n, null), 3, null);
    }

    /* JADX INFO: renamed from: j */
    public final List<C2239a> m70643j() {
        return C20803r.m97728o(new C2239a("205", "https://watch-static.cdn.bcebos.com/aigc/sample/v2/205_1.png", R.string.ai_dial_style_1, true), new C2239a("106", "https://watch-static.cdn.bcebos.com/aigc/sample/v2/106_1.png", R.string.ai_dial_style_2, false, 8, null), new C2239a("105", "https://watch-static.cdn.bcebos.com/aigc/sample/v2/105_1.png", R.string.ai_dial_style_3, false, 8, null), new C2239a("101", "https://watch-static.cdn.bcebos.com/aigc/sample/v2/101_1.png", R.string.ai_dial_style_4, false, 8, null), new C2239a("303", "https://watch-static.cdn.bcebos.com/aigc/sample/v2/303_1.png", R.string.ai_dial_style_5, false, 8, null), new C2239a("302", "https://watch-static.cdn.bcebos.com/aigc/sample/v2/302_1.png", R.string.ai_dial_style_6, false, 8, null), new C2239a("305", "https://watch-static.cdn.bcebos.com/aigc/sample/v2/305_1.png", R.string.ai_dial_style_7, false, 8, null), new C2239a("306", "https://watch-static.cdn.bcebos.com/aigc/sample/v2/306_1.png", R.string.ai_dial_style_8, false, 8, null));
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC2021a0<AbstractC13153g> m70644k() {
        return this.f73933i;
    }

    /* JADX INFO: renamed from: l */
    public final void m70645l(int i10) {
        if (i10 == 4) {
            C15836a.f84054a.m80962q(this.f73925a).mo80953a("AI指令：开始生成表盘", new Object[0]);
            m70642i(this.f73931g);
        } else {
            if (i10 != 5) {
                return;
            }
            C15836a.f84054a.m80962q(this.f73925a).mo80953a("AI指令：发送完整表盘", new Object[0]);
            m70649p(this.f73929e, true);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m70646m() {
        BTCommandManager.getInstance().command_a2d_send_AiDial_MakeST((byte) 7);
    }

    /* JADX INFO: renamed from: n */
    public final void m70647n() {
        BTCommandManager.getInstance().command_a2d_send_AiDial_MakeST((byte) 6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: o */
    public final Object m70648o(String str, PictureSizeModel pictureSizeModel, String str2, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        c cVar;
        if (interfaceC2014e instanceof c) {
            cVar = (c) interfaceC2014e;
            int i10 = cVar.f73946n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f73946n = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2014e);
            }
        } else {
            cVar = new c(interfaceC2014e);
        }
        Object obj = cVar.f73944l;
        Object objM10689f = C2524c.m10689f();
        int i11 = cVar.f73946n;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            C21272a0 c21272a0 = C21272a0.f103067a;
            int aiDialWidth = pictureSizeModel.getAiDialWidth();
            int aiDialHeight = pictureSizeModel.getAiDialHeight();
            C21272a0.b bVar = C21272a0.b.JPEG;
            String strM99138k = C21272a0.m99138k(c21272a0, str, aiDialWidth, aiDialHeight, null, null, bVar, 0, 88, null);
            if (strM99138k == null) {
                strM99138k = "";
            }
            this.f73929e = strM99138k;
            String strM99138k2 = C21272a0.m99138k(c21272a0, str, pictureSizeModel.getAiDialShrinkWidth(), pictureSizeModel.getAiDialShrinkHeight(), null, "AI_Plate_Prew", bVar, 0, 72, null);
            String str3 = strM99138k2 != null ? strM99138k2 : "";
            this.f73930f = str3;
            if (str3.length() > 0) {
                BTCommandManager.getInstance().command_a2d_send_AiDial_MakeST((byte) 3);
                C16497a c16497a = new C16497a(0, str2, System.currentTimeMillis() / 1000, this.f73929e, this.f73928d, 1, null);
                InterfaceC16015a interfaceC16015aMo66931e = C17726d0.f90531a.m86442b().mo66931e();
                cVar.f73940h = C13441l.m71974a(str);
                cVar.f73941i = C13441l.m71974a(pictureSizeModel);
                cVar.f73942j = C13441l.m71974a(str2);
                cVar.f73943k = C13441l.m71974a(c16497a);
                cVar.f73946n = 1;
                if (interfaceC16015aMo66931e.mo81687c(c16497a, cVar) == objM10689f) {
                    return objM10689f;
                }
            }
            return C20221e0.f100007a;
        }
        if (i11 != 1) {
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        C20234p.m95621b(obj);
        m70649p(this.f73930f, false);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: p */
    public final void m70649p(String str, boolean z10) {
        BTCommandManager.getInstance().command_a2d_setSendFileType(z10 ? (byte) 6 : (byte) 5);
        C17732f0.m86447h().m86461q(str, new d(z10));
    }

    /* JADX INFO: renamed from: q */
    public final void m70650q(String str) {
        str.getClass();
        this.f73928d = str;
        Integer num = f73924l.get(str);
        if (num != null) {
            BTCommandManager.getInstance().command_a2d_send_AiDial_Style((byte) num.intValue());
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m70651r(String str) {
        str.getClass();
        this.f73931g = str;
    }

    /* JADX INFO: renamed from: dl.f$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C13152f m70652a() {
            return (C13152f) C13152f.f73923k.getValue();
        }

        public a() {
        }
    }
}
