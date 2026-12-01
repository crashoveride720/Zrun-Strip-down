package p288dl;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.qix.library.bean.AIFunctionReturn;
import com.qix.library.sdk.BTCommandManager;
import kotlin.jvm.internal.C15509j;
import kotlinx.coroutines.sync.Mutex;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2057v;
import p311el.AbstractC13410o;
import p311el.C13402g;
import p311el.EnumC13403h;
import p311el.InterfaceC13408m;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p378hp.C14410g;
import p467lq.C15836a;
import p508o6.C16666h;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21328y0;

/* JADX INFO: renamed from: dl.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C13165s {

    /* JADX INFO: renamed from: l */
    public static final a f74140l = new a(null);

    /* JADX INFO: renamed from: m */
    public static final InterfaceC20227i<C13165s> f74141m = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: dl.r
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13165s.m70733a();
        }
    });

    /* JADX INFO: renamed from: d */
    public boolean f74145d;

    /* JADX INFO: renamed from: e */
    public boolean f74146e;

    /* JADX INFO: renamed from: i */
    public int f74150i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC2057v<AbstractC13166t> f74151j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC2021a0<AbstractC13166t> f74152k;

    /* JADX INFO: renamed from: a */
    public final String f74142a = "TranslateManager";

    /* JADX INFO: renamed from: b */
    public final InterfaceC20877n0 f74143b = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));

    /* JADX INFO: renamed from: c */
    public final Mutex f74144c = C14410g.m75290b(false, 1, null);

    /* JADX INFO: renamed from: f */
    public String f74147f = "";

    /* JADX INFO: renamed from: g */
    public String f74148g = "es_US";

    /* JADX INFO: renamed from: h */
    public String f74149h = "es_US";

    /* JADX INFO: renamed from: dl.s$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.TranslateManager", m71961f = "TranslateManager.kt", m71962l = {154, PoiResult.Contents.GUILD_BUTTON_FIELD_NUMBER}, m71963m = "checkAndStartTranslator")
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public boolean f74153h;

        /* JADX INFO: renamed from: i */
        public boolean f74154i;

        /* JADX INFO: renamed from: j */
        public Object f74155j;

        /* JADX INFO: renamed from: k */
        public int f74156k;

        /* JADX INFO: renamed from: l */
        public int f74157l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f74158m;

        /* JADX INFO: renamed from: o */
        public int f74160o;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f74158m = obj;
            this.f74160o |= Integer.MIN_VALUE;
            return C13165s.this.m70738f(false, false, this);
        }
    }

    /* JADX INFO: renamed from: dl.s$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.TranslateManager$setRecognizedText$1", m71961f = "TranslateManager.kt", m71962l = {60, 61}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74161h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f74163j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f74163j = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13165s.this.new c(this.f74163j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
        
            if (r6.m70738f(true, false, r5) == r0) goto L15;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74161h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C13165s.this.f74151j;
                AbstractC13166t.a aVar = new AbstractC13166t.a(this.f74163j);
                this.f74161h = 1;
                if (interfaceC2057v.emit(aVar, this) != objM10689f) {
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
            C13165s c13165s = C13165s.this;
            this.f74161h = 2;
        }
    }

    /* JADX INFO: renamed from: dl.s$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.TranslateManager$setTranslateLanguage$1", m71961f = "TranslateManager.kt", m71962l = {71}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74164h;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13165s.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74164h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C13165s c13165s = C13165s.this;
                this.f74164h = 1;
                if (c13165s.m70738f(false, true, this) == objM10689f) {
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

    /* JADX INFO: renamed from: dl.s$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.TranslateManager", m71961f = "TranslateManager.kt", m71962l = {112, 123, 127}, m71963m = "startTranslate")
    public static final class e extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f74166h;

        /* JADX INFO: renamed from: i */
        public Object f74167i;

        /* JADX INFO: renamed from: j */
        public Object f74168j;

        /* JADX INFO: renamed from: k */
        public Object f74169k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f74170l;

        /* JADX INFO: renamed from: n */
        public int f74172n;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f74170l = obj;
            this.f74172n |= Integer.MIN_VALUE;
            return C13165s.this.m70742j(this);
        }
    }

    public C13165s() {
        InterfaceC2057v<AbstractC13166t> interfaceC2057vM8676b = C2025c0.m8676b(0, 10, null, 5, null);
        this.f74151j = interfaceC2057vM8676b;
        this.f74152k = C2030f.m8695a(interfaceC2057vM8676b);
    }

    /* JADX INFO: renamed from: a */
    public static C13165s m70733a() {
        return new C13165s();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m70738f(boolean z10, boolean z11, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        b bVar;
        Mutex mutex;
        boolean z12;
        int i10;
        Mutex mutex2;
        if (interfaceC2014e instanceof b) {
            bVar = (b) interfaceC2014e;
            int i11 = bVar.f74160o;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bVar.f74160o = i11 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2014e);
            }
        } else {
            bVar = new b(interfaceC2014e);
        }
        Object obj = bVar.f74158m;
        Object objM10689f = C2524c.m10689f();
        int i12 = bVar.f74160o;
        if (i12 == 0) {
            C20234p.m95621b(obj);
            mutex = this.f74144c;
            bVar.f74155j = mutex;
            bVar.f74153h = z10;
            bVar.f74154i = z11;
            bVar.f74156k = 0;
            bVar.f74160o = 1;
            if (mutex.mo73556c(null, bVar) != objM10689f) {
                z12 = z11;
                i10 = 0;
            }
            return objM10689f;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex2 = (Mutex) bVar.f74155j;
            try {
                C20234p.m95621b(obj);
                this.f74145d = false;
                this.f74146e = false;
                C20221e0 c20221e0 = C20221e0.f100007a;
                mutex2.mo73557d(null);
                return C20221e0.f100007a;
            } catch (Throwable th2) {
                th = th2;
                mutex2.mo73557d(null);
                throw th;
            }
        }
        int i13 = bVar.f74156k;
        boolean z13 = bVar.f74154i;
        boolean z14 = bVar.f74153h;
        Mutex mutex3 = (Mutex) bVar.f74155j;
        C20234p.m95621b(obj);
        i10 = i13;
        z10 = z14;
        z12 = z13;
        mutex = mutex3;
        if (z10) {
            try {
                this.f74145d = true;
            } catch (Throwable th3) {
                th = th3;
                mutex2 = mutex;
                mutex2.mo73557d(null);
                throw th;
            }
        }
        if (z12) {
            this.f74146e = true;
        }
        if (this.f74145d && this.f74146e) {
            bVar.f74155j = mutex;
            bVar.f74153h = z10;
            bVar.f74154i = z12;
            bVar.f74156k = i10;
            bVar.f74157l = 0;
            bVar.f74160o = 2;
            if (m70742j(bVar) != objM10689f) {
                mutex2 = mutex;
                this.f74145d = false;
                this.f74146e = false;
            }
            return objM10689f;
        }
        mutex2 = mutex;
        C20221e0 c20221e1 = C20221e0.f100007a;
        mutex2.mo73557d(null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: g */
    public final int m70739g() {
        return this.f74150i;
    }

    /* JADX INFO: renamed from: h */
    public final void m70740h(String str) {
        str.getClass();
        this.f74147f = str;
        BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 5);
        BTCommandManager.getInstance().command_a2d_send_translator_cur_msg(str);
        BTCommandManager.getInstance().command_a2d_send_translator_state((byte) 1);
        BTCommandManager.getInstance().command_a2d_send_translator_state((byte) 2);
        C20852i.m97865d(this.f74143b, null, null, new c(str, null), 3, null);
    }

    /* JADX INFO: renamed from: i */
    public final void m70741i(int i10, int i11) {
        C21328y0.a aVar = C21328y0.f103277a;
        this.f74148g = aVar.m99418n((byte) i10);
        this.f74149h = aVar.m99418n((byte) i11);
        this.f74150i = i10;
        C20852i.m97865d(this.f74143b, null, null, new d(null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0156, code lost:
    
        if (r4.emit(r8, r6) == r0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0194, code lost:
    
        if (r4.emit(r5, r6) == r0) goto L54;
     */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m70742j(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        e eVar;
        InterfaceC13408m interfaceC13408mM71929s;
        InterfaceC13408m interfaceC13408m;
        String str;
        Integer num;
        if (interfaceC2014e instanceof e) {
            eVar = (e) interfaceC2014e;
            int i10 = eVar.f74172n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f74172n = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC2014e);
            }
        } else {
            eVar = new e(interfaceC2014e);
        }
        e eVar2 = eVar;
        Object objTranslate = eVar2.f74170l;
        Object objM10689f = C2524c.m10689f();
        int i11 = eVar2.f74172n;
        if (i11 == 0) {
            C20234p.m95621b(objTranslate);
            if (this.f74147f.length() == 0) {
                return C20221e0.f100007a;
            }
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(this.f74142a).mo80953a("开始翻译：" + this.f74147f, new Object[0]);
            C21275b0 c21275b0 = C21275b0.f103086a;
            String strM99174n = c21275b0.m99174n("device_mac", "");
            if (strM99174n == null) {
                return C20221e0.f100007a;
            }
            AIFunctionReturn aIFunctionReturn = (AIFunctionReturn) c21275b0.m99172k().m63907f("ai_function_config", AIFunctionReturn.class);
            Integer numM71958e = aIFunctionReturn != null ? C13431b.m71958e(aIFunctionReturn.getProvider()) : null;
            if (numM71958e != null && numM71958e.intValue() == 1) {
                aVar.m80962q(this.f74142a).mo80953a("AI类型=科大讯飞，翻译走 SparkChain ITRANS", new Object[0]);
                interfaceC13408mM71929s = C13402g.f75299a.m71939r(EnumC13403h.SPARK_CHAIN);
            } else {
                interfaceC13408mM71929s = C13402g.m71929s(C13402g.f75299a, null, 1, null);
            }
            interfaceC13408m = interfaceC13408mM71929s;
            String str2 = this.f74147f;
            String str3 = this.f74148g;
            String str4 = this.f74149h;
            eVar2.f74166h = C13441l.m71974a(strM99174n);
            eVar2.f74167i = C13441l.m71974a(numM71958e);
            eVar2.f74168j = C13441l.m71974a(interfaceC13408m);
            eVar2.f74172n = 1;
            objTranslate = interfaceC13408m.translate(str2, str3, str4, strM99174n, eVar2);
            if (objTranslate != objM10689f) {
                str = strM99174n;
                num = numM71958e;
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C20234p.m95621b(objTranslate);
                return C20221e0.f100007a;
            }
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objTranslate);
            return C20221e0.f100007a;
        }
        interfaceC13408m = (InterfaceC13408m) eVar2.f74168j;
        num = (Integer) eVar2.f74167i;
        str = (String) eVar2.f74166h;
        C20234p.m95621b(objTranslate);
        AbstractC13410o abstractC13410o = (AbstractC13410o) objTranslate;
        if (abstractC13410o instanceof AbstractC13410o.b) {
            AbstractC13410o.b bVar = (AbstractC13410o.b) abstractC13410o;
            BTCommandManager.getInstance().command_a2d_send_translator_target_msg(bVar.m71950a());
            BTCommandManager.getInstance().command_a2d_send_translator_state((byte) 3);
            InterfaceC2057v<AbstractC13166t> interfaceC2057v = this.f74151j;
            AbstractC13166t.c cVar = new AbstractC13166t.c(bVar.m71950a());
            eVar2.f74166h = C13441l.m71974a(str);
            eVar2.f74167i = C13441l.m71974a(num);
            eVar2.f74168j = C13441l.m71974a(interfaceC13408m);
            eVar2.f74169k = C13441l.m71974a(abstractC13410o);
            eVar2.f74172n = 2;
        } else {
            if (!(abstractC13410o instanceof AbstractC13410o.a)) {
                C16666h.m83504a();
                return null;
            }
            BTCommandManager.getInstance().command_a2d_send_translator_state((byte) 6);
            InterfaceC2057v<AbstractC13166t> interfaceC2057v2 = this.f74151j;
            AbstractC13166t.b bVar2 = new AbstractC13166t.b(((AbstractC13410o.a) abstractC13410o).m71949b());
            eVar2.f74166h = C13441l.m71974a(str);
            eVar2.f74167i = C13441l.m71974a(num);
            eVar2.f74168j = C13441l.m71974a(interfaceC13408m);
            eVar2.f74169k = C13441l.m71974a(abstractC13410o);
            eVar2.f74172n = 3;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: dl.s$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C13165s m70743a() {
            return (C13165s) C13165s.f74141m.getValue();
        }

        public a() {
        }
    }
}
