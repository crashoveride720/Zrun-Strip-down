package p421jl;

import bo.InterfaceC2014e;
import co.C2524c;
import ml.InterfaceC16086h7;
import nl.C16506e0;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20847h;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: jl.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C15007o {

    /* JADX INFO: renamed from: a */
    public static final C15007o f81408a = new C15007o();

    /* JADX INFO: renamed from: jl.o$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.ChatVoiceStore$findWeChatVoice$1", m71961f = "ChatVoiceStore.kt", m71962l = {25}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C16506e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f81409h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f81410i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ long f81411j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, long j10, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f81410i = str;
            this.f81411j = j10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new a(this.f81410i, this.f81411j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C16506e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f81409h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            InterfaceC16086h7 interfaceC16086h7Mo66930H = C17726d0.f90531a.m86442b().mo66930H();
            String str = this.f81410i;
            long j10 = this.f81411j;
            this.f81409h = 1;
            Object objMo81876a = interfaceC16086h7Mo66930H.mo81876a(str, j10, this);
            return objMo81876a == objM10689f ? objM10689f : objMo81876a;
        }
    }

    /* JADX INFO: renamed from: jl.o$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.ChatVoiceStore$saveWeChatVoice$1", m71961f = "ChatVoiceStore.kt", m71962l = {18}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f81412h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C16506e0 f81413i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C16506e0 c16506e0, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f81413i = c16506e0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f81413i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f81412h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC16086h7 interfaceC16086h7Mo66930H = C17726d0.f90531a.m86442b().mo66930H();
                C16506e0 c16506e0 = this.f81413i;
                this.f81412h = 1;
                if (interfaceC16086h7Mo66930H.mo81877b(c16506e0, this) == objM10689f) {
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

    /* JADX INFO: renamed from: a */
    public static final C16506e0 m77569a(String str, long j10) {
        str.getClass();
        return (C16506e0) C20847h.m97847b(null, new a(str, j10, null), 1, null);
    }

    /* JADX INFO: renamed from: b */
    public static final void m77570b(C16506e0 c16506e0) {
        c16506e0.getClass();
        C20847h.m97847b(null, new b(c16506e0, null), 1, null);
    }
}
