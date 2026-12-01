package com.zijun.zrun.p266ui.main.badge;

import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import cm.EnumC2246c0;
import cn.C2482v;
import co.C2524c;
import com.qix.library.bean.AIFunctionReturn;
import com.zijun.zrun.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p585ql.AbstractC17776y;
import p585ql.C17762r;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21328y0;

/* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12756a extends C1637f {

    /* JADX INFO: renamed from: u */
    public static final c f72022u = new c(null);

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<List<C2482v>> f72023s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<List<C2482v>> f72024t;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.a$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFunctionViewModel$1", m71961f = "BadgeFunctionViewModel.kt", m71962l = {34}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72025h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.a$a$a, reason: collision with other inner class name */
        public static final class C21658a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12756a f72027a;

            public C21658a(C12756a c12756a) {
                this.f72027a = c12756a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC17776y.a aVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f72027a.m68995T();
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.a$a$b */
        public static final class b implements InterfaceC2026d<Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2026d f72028a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.a$a$b$a, reason: collision with other inner class name */
            public static final class C21659a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2028e f72029a;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.a$a$b$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFunctionViewModel$1$invokeSuspend$$inlined$filterIsInstance$1$2", m71961f = "BadgeFunctionViewModel.kt", m71962l = {50}, m71963m = "emit")
                public static final class C21660a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f72030h;

                    /* JADX INFO: renamed from: i */
                    public int f72031i;

                    /* JADX INFO: renamed from: j */
                    public Object f72032j;

                    /* JADX INFO: renamed from: k */
                    public Object f72033k;

                    /* JADX INFO: renamed from: m */
                    public Object f72035m;

                    /* JADX INFO: renamed from: n */
                    public Object f72036n;

                    /* JADX INFO: renamed from: o */
                    public int f72037o;

                    public C21660a(InterfaceC2014e interfaceC2014e) {
                        super(interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f72030h = obj;
                        this.f72031i |= Integer.MIN_VALUE;
                        return C21659a.this.emit(null, this);
                    }
                }

                public C21659a(InterfaceC2028e interfaceC2028e) {
                    this.f72029a = interfaceC2028e;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p035bp.InterfaceC2028e
                public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                    C21660a c21660a;
                    if (interfaceC2014e instanceof C21660a) {
                        c21660a = (C21660a) interfaceC2014e;
                        int i10 = c21660a.f72031i;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21660a.f72031i = i10 - Integer.MIN_VALUE;
                        } else {
                            c21660a = new C21660a(interfaceC2014e);
                        }
                    } else {
                        c21660a = new C21660a(interfaceC2014e);
                    }
                    Object obj2 = c21660a.f72030h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21660a.f72031i;
                    if (i11 == 0) {
                        C20234p.m95621b(obj2);
                        InterfaceC2028e interfaceC2028e = this.f72029a;
                        if (obj instanceof AbstractC17776y.a) {
                            c21660a.f72032j = C13441l.m71974a(obj);
                            c21660a.f72033k = C13441l.m71974a(c21660a);
                            c21660a.f72035m = C13441l.m71974a(obj);
                            c21660a.f72036n = C13441l.m71974a(interfaceC2028e);
                            c21660a.f72037o = 0;
                            c21660a.f72031i = 1;
                            if (interfaceC2028e.emit(obj, c21660a) == objM10689f) {
                                return objM10689f;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj2);
                    }
                    return C20221e0.f100007a;
                }
            }

            public b(InterfaceC2026d interfaceC2026d) {
                this.f72028a = interfaceC2026d;
            }

            @Override // p035bp.InterfaceC2026d
            /* JADX INFO: renamed from: a */
            public Object mo1397a(InterfaceC2028e<? super Object> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                Object objMo1397a = this.f72028a.mo1397a(new C21659a(interfaceC2028e), interfaceC2014e);
                return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12756a.this.new a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72025h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                b bVar = new b(C17762r.f90892k1.m86958a().m86779E1());
                C21658a c21658a = new C21658a(C12756a.this);
                this.f72025h = 1;
                if (bVar.mo1397a(c21658a, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.a$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFunctionViewModel$2", m71961f = "BadgeFunctionViewModel.kt", m71962l = {39}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72038h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.a$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12756a f72040a;

            public a(C12756a c12756a) {
                this.f72040a = c12756a;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68997a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f72040a.m68995T();
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68997a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.a$b$b, reason: collision with other inner class name */
        public static final class C21661b implements InterfaceC2026d<Integer> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2026d f72041a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.a$b$b$a */
            public static final class a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2028e f72042a;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.a$b$b$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFunctionViewModel$2$invokeSuspend$$inlined$filter$1$2", m71961f = "BadgeFunctionViewModel.kt", m71962l = {50}, m71963m = "emit")
                public static final class C21662a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f72043h;

                    /* JADX INFO: renamed from: i */
                    public int f72044i;

                    /* JADX INFO: renamed from: j */
                    public Object f72045j;

                    /* JADX INFO: renamed from: k */
                    public Object f72046k;

                    /* JADX INFO: renamed from: m */
                    public Object f72048m;

                    /* JADX INFO: renamed from: n */
                    public Object f72049n;

                    /* JADX INFO: renamed from: o */
                    public int f72050o;

                    public C21662a(InterfaceC2014e interfaceC2014e) {
                        super(interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f72043h = obj;
                        this.f72044i |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC2028e interfaceC2028e) {
                    this.f72042a = interfaceC2028e;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p035bp.InterfaceC2028e
                public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                    C21662a c21662a;
                    if (interfaceC2014e instanceof C21662a) {
                        c21662a = (C21662a) interfaceC2014e;
                        int i10 = c21662a.f72044i;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21662a.f72044i = i10 - Integer.MIN_VALUE;
                        } else {
                            c21662a = new C21662a(interfaceC2014e);
                        }
                    } else {
                        c21662a = new C21662a(interfaceC2014e);
                    }
                    Object obj2 = c21662a.f72043h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21662a.f72044i;
                    if (i11 == 0) {
                        C20234p.m95621b(obj2);
                        InterfaceC2028e interfaceC2028e = this.f72042a;
                        if (((Number) obj).intValue() == C17762r.f90892k1.m86960c()) {
                            c21662a.f72045j = C13441l.m71974a(obj);
                            c21662a.f72046k = C13441l.m71974a(c21662a);
                            c21662a.f72048m = C13441l.m71974a(obj);
                            c21662a.f72049n = C13441l.m71974a(interfaceC2028e);
                            c21662a.f72050o = 0;
                            c21662a.f72044i = 1;
                            if (interfaceC2028e.emit(obj, c21662a) == objM10689f) {
                                return objM10689f;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj2);
                    }
                    return C20221e0.f100007a;
                }
            }

            public C21661b(InterfaceC2026d interfaceC2026d) {
                this.f72041a = interfaceC2026d;
            }

            @Override // p035bp.InterfaceC2026d
            /* JADX INFO: renamed from: a */
            public Object mo1397a(InterfaceC2028e<? super Integer> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                Object objMo1397a = this.f72041a.mo1397a(new a(interfaceC2028e), interfaceC2014e);
                return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
            }
        }

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12756a.this.new b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72038h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C21661b c21661b = new C21661b(C17762r.f90892k1.m86958a().m86799K1());
                a aVar = new a(C12756a.this);
                this.f72038h = 1;
                if (c21661b.mo1397a(aVar, this) == objM10689f) {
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

    public C12756a() {
        InterfaceC2058w<List<C2482v>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97725l());
        this.f72023s = interfaceC2058wM8759a;
        this.f72024t = C2030f.m8696b(interfaceC2058wM8759a);
        m68995T();
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new a(null), 3, null);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new b(null), 3, null);
    }

    /* JADX INFO: renamed from: S */
    public final InterfaceC2041k0<List<C2482v>> m68994S() {
        return this.f72024t;
    }

    /* JADX INFO: renamed from: T */
    public final void m68995T() {
        this.f72023s.setValue(f72022u.m68998a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.a$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<C2482v> m68998a() {
            C21275b0 c21275b0 = C21275b0.f103086a;
            byte[] bArrM99168c = c21275b0.m99168c("function_bytes", new byte[0]);
            AIFunctionReturn aIFunctionReturn = (AIFunctionReturn) c21275b0.m99172k().m63907f("ai_function_config", AIFunctionReturn.class);
            bArrM99168c.getClass();
            return m68999b(bArrM99168c, aIFunctionReturn, c21275b0.m99167a("kv_ai_qa_support", false), c21275b0.m99167a("kv_spoken_language_support", false));
        }

        /* JADX INFO: renamed from: b */
        public final List<C2482v> m68999b(byte[] bArr, AIFunctionReturn aIFunctionReturn, boolean z10, boolean z11) {
            bArr.getClass();
            ArrayList arrayList = new ArrayList();
            if (m69001d(bArr)) {
                arrayList.add(new C2482v(R.mipmap.badge_notification_image, R.string.device_message_push, EnumC2246c0.NOTIFICATION_PUSH, 0, 8, null));
            }
            C21328y0.a aVar = C21328y0.f103277a;
            boolean z12 = aVar.m99412h(bArr, 11) == 1;
            boolean z13 = aVar.m99412h(bArr, 47) == 1;
            if (z12 || z13) {
                arrayList.add(new C2482v(R.mipmap.take_photo_image, R.string.device_smart_photography, EnumC2246c0.SMART_TAKE_PHOTO, 0, 8, null));
            }
            if (aVar.m99412h(bArr, 58) != 0) {
                arrayList.add(new C2482v(R.mipmap.badge_electronic_card, R.string.device_card, EnumC2246c0.ELECTRONIC_CARD, 0, 8, null));
            }
            if (aIFunctionReturn != null) {
                if (aIFunctionReturn.isSupportInterpretation()) {
                    arrayList.add(new C2482v(R.mipmap.badge_interpretation_image, R.string.interpretation_title, EnumC2246c0.INTERPRETATION, 0, 8, null));
                }
                if (aIFunctionReturn.isSupportDeepSeek()) {
                    arrayList.add(new C2482v(R.mipmap.badge_deepseek_image, R.string.ai_deepseek_title, EnumC2246c0.DEEPSEEK, 1));
                }
                if (aIFunctionReturn.isSupportDoubao()) {
                    arrayList.add(new C2482v(R.mipmap.badge_doubap_image, R.string.ai_doubao_title, EnumC2246c0.DOUBAO, 2));
                }
                if (aIFunctionReturn.isSupportChatgpt()) {
                    arrayList.add(new C2482v(R.mipmap.badge_chatgpt_image, R.string.ai_chatgpt_title, EnumC2246c0.CHATGPT, 0));
                }
                if (aIFunctionReturn.isSupportAIRecord()) {
                    arrayList.add(new C2482v(R.mipmap.badge_ai_record_image, R.string.record_list_title, EnumC2246c0.AI_RECORD, 0, 8, null));
                }
            }
            if (z10) {
                arrayList.add(new C2482v(R.mipmap.device_qa, R.string.ai_qa_title, EnumC2246c0.AI_QA, 4));
            }
            if (z11) {
                arrayList.add(new C2482v(R.mipmap.badge_spoken_language, R.string.spoken_language_title, EnumC2246c0.SPOKEN_LANGUAGE, 5));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m69000c() {
            byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
            bArrM99168c.getClass();
            return m69001d(bArrM99168c);
        }

        /* JADX INFO: renamed from: d */
        public final boolean m69001d(byte[] bArr) {
            bArr.getClass();
            C21328y0.a aVar = C21328y0.f103277a;
            return (aVar.m99412h(bArr, 3) == 1) || (aVar.m99412h(bArr, 52) == 1) || (aVar.m99412h(bArr, 55) == 1);
        }

        public c() {
        }
    }
}
