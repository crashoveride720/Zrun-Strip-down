package com.zijun.zrun.p266ui.sport;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import kn.C15464o0;
import ml.InterfaceC16093i5;
import nl.C16502c0;
import nl.C16525x;
import no.InterfaceC16571p;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20771a0;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.zijun.zrun.ui.sport.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C12843c extends C1637f {

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.c$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportViewModel$getHeightCm$2", m71961f = "SportViewModel.kt", m71962l = {29}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Integer>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72454h;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super Integer> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72454h;
            int iM82936c = 0;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2026d<List<C16502c0>> interfaceC2026dMo81752b = C17726d0.f90531a.m86442b().mo66928F().mo81752b();
                    this.f72454h = 1;
                    obj = C2030f.m8713s(interfaceC2026dMo81752b, this);
                    if (obj == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                C16502c0 c16502c0 = (C16502c0) C20771a0.m97534Z((List) obj);
                if (c16502c0 != null) {
                    iM82936c = c16502c0.m82936c();
                }
            } catch (Exception unused) {
            }
            return C13431b.m71958e(iM82936c);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.c$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportViewModel$getWeightKg$2", m71961f = "SportViewModel.kt", m71962l = {20}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Integer>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72455h;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super Integer> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72455h;
            int iM82939f = 60;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2026d<List<C16502c0>> interfaceC2026dMo81752b = C17726d0.f90531a.m86442b().mo66928F().mo81752b();
                    this.f72455h = 1;
                    obj = C2030f.m8713s(interfaceC2026dMo81752b, this);
                    if (obj == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                C16502c0 c16502c0 = (C16502c0) C20771a0.m97534Z((List) obj);
                if (c16502c0 != null) {
                    iM82939f = c16502c0.m82939f();
                }
            } catch (Exception unused) {
            }
            return C13431b.m71958e(iM82939f);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.c$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportViewModel$saveRecord$2", m71961f = "SportViewModel.kt", m71962l = {40}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Integer>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72456h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C12841a.a f72457i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C12841a.a aVar, InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72457i = aVar;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new c(this.f72457i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super Integer> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objMo81883f;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72456h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC16093i5 interfaceC16093i5Mo66923A = C17726d0.f90531a.m86442b().mo66923A();
                C16525x c16525x = new C16525x(0, this.f72457i.m69381e().m69391g(), this.f72457i.m69382f(), (int) this.f72457i.m69379c(), this.f72457i.m69378b(), this.f72457i.m69377a(), C15464o0.f83275a.m79841b(this.f72457i.m69383g()), this.f72457i.m69380d(), 1, null);
                this.f72456h = 1;
                objMo81883f = interfaceC16093i5Mo66923A.mo81883f(c16525x, this);
                if (objMo81883f == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                objMo81883f = obj;
            }
            return C13431b.m71958e((int) ((Number) objMo81883f).longValue());
        }
    }

    /* JADX INFO: renamed from: R */
    public final Object m69393R(InterfaceC2014e<? super Integer> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new a(null), interfaceC2014e);
    }

    /* JADX INFO: renamed from: S */
    public final Object m69394S(InterfaceC2014e<? super Integer> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new b(null), interfaceC2014e);
    }

    /* JADX INFO: renamed from: T */
    public final Object m69395T(C12841a.a aVar, InterfaceC2014e<? super Integer> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new c(aVar, null), interfaceC2014e);
    }
}
