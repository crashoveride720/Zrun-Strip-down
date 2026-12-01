package p035bp;

import bo.InterfaceC2014e;
import co.C2524c;
import kotlin.jvm.internal.C15504g0;
import no.InterfaceC16571p;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: bp.i0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2037i0 implements InterfaceC2033g0 {

    /* JADX INFO: renamed from: bp.i0$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.StartedLazily$command$1", m71961f = "SharingStarted.kt", m71962l = {151}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC2028e<? super EnumC2029e0>, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f9339h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f9340i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC2041k0<Integer> f9341j;

        /* JADX INFO: renamed from: bp.i0$a$a, reason: collision with other inner class name */
        public static final class C21442a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C15504g0 f9342a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC2028e<EnumC2029e0> f9343b;

            /* JADX INFO: renamed from: bp.i0$a$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", m71961f = "SharingStarted.kt", m71962l = {154}, m71963m = "emit")
            public static final class C21443a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public /* synthetic */ Object f9344h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C21442a<T> f9345i;

                /* JADX INFO: renamed from: j */
                public int f9346j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C21443a(C21442a<? super T> c21442a, InterfaceC2014e<? super C21443a> interfaceC2014e) {
                    super(interfaceC2014e);
                    this.f9345i = c21442a;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f9344h = obj;
                    this.f9346j |= Integer.MIN_VALUE;
                    return this.f9345i.m8738a(0, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C21442a(C15504g0 c15504g0, InterfaceC2028e<? super EnumC2029e0> interfaceC2028e) {
                this.f9342a = c15504g0;
                this.f9343b = interfaceC2028e;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX INFO: renamed from: a */
            public final Object m8738a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                C21443a c21443a;
                if (interfaceC2014e instanceof C21443a) {
                    c21443a = (C21443a) interfaceC2014e;
                    int i11 = c21443a.f9346j;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c21443a.f9346j = i11 - Integer.MIN_VALUE;
                    } else {
                        c21443a = new C21443a(this, interfaceC2014e);
                    }
                } else {
                    c21443a = new C21443a(this, interfaceC2014e);
                }
                Object obj = c21443a.f9344h;
                Object objM10689f = C2524c.m10689f();
                int i12 = c21443a.f9346j;
                if (i12 == 0) {
                    C20234p.m95621b(obj);
                    if (i10 > 0) {
                        C15504g0 c15504g0 = this.f9342a;
                        if (!c15504g0.f83328a) {
                            c15504g0.f83328a = true;
                            InterfaceC2028e<EnumC2029e0> interfaceC2028e = this.f9343b;
                            EnumC2029e0 enumC2029e0 = EnumC2029e0.START;
                            c21443a.f9346j = 1;
                            if (interfaceC2028e.emit(enumC2029e0, c21443a) == objM10689f) {
                                return objM10689f;
                            }
                        }
                    }
                    return C20221e0.f100007a;
                }
                if (i12 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m8738a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC2041k0<Integer> interfaceC2041k0, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f9341j = interfaceC2041k0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            a aVar = new a(this.f9341j, interfaceC2014e);
            aVar.f9340i = obj;
            return aVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f9339h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f9340i;
                C15504g0 c15504g0 = new C15504g0();
                InterfaceC2041k0<Integer> interfaceC2041k0 = this.f9341j;
                C21442a c21442a = new C21442a(c15504g0, interfaceC2028e);
                this.f9339h = 1;
                if (interfaceC2041k0.mo1397a(c21442a, this) == objM10689f) {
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

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super EnumC2029e0> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC2028e, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    @Override // p035bp.InterfaceC2033g0
    /* JADX INFO: renamed from: a */
    public InterfaceC2026d<EnumC2029e0> mo8723a(InterfaceC2041k0<Integer> interfaceC2041k0) {
        return C2030f.m8716v(new a(interfaceC2041k0, null));
    }

    public String toString() {
        return "SharingStarted.Lazily";
    }
}
