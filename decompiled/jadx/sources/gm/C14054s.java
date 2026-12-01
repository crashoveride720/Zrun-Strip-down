package gm;

import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import nl.C16499b;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p034bl.C1637f;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p585ql.C17762r;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: gm.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C14054s extends C1637f {

    /* JADX INFO: renamed from: s */
    public final C14053r f77635s;

    /* JADX INFO: renamed from: gm.s$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AlarmClockViewModel$requestAlarmClock$1", m71961f = "AlarmClockViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f77636h;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new a(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f77636h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.f90892k1.m86958a().m86925r4();
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: gm.s$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AlarmClockViewModel$updateAll$1", m71961f = "AlarmClockViewModel.kt", m71962l = {34}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f77637h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<C16499b> f77639j;

        /* JADX INFO: renamed from: gm.s$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AlarmClockViewModel$updateAll$1$1", m71961f = "AlarmClockViewModel.kt", m71962l = {35}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f77640h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C14054s f77641i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List<C16499b> f77642j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C14054s c14054s, List<C16499b> list, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f77641i = c14054s;
                this.f77642j = list;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f77641i, this.f77642j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f77640h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C14053r c14053r = this.f77641i.f77635s;
                    List<C16499b> list = this.f77642j;
                    this.f77640h = 1;
                    if (c14053r.m74032b(list, this) == objM10689f) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<C16499b> list, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f77639j = list;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C14054s.this.new b(this.f77639j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f77637h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                a aVar = new a(C14054s.this, this.f77639j, null);
                this.f77637h = 1;
                if (C20842g.m97842g(abstractC20858j0M97804b, aVar, this) == objM10689f) {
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

    public C14054s(C14053r c14053r) {
        c14053r.getClass();
        this.f77635s = c14053r;
    }

    /* JADX INFO: renamed from: S */
    public final InterfaceC2026d<List<C16499b>> m74034S() {
        return this.f77635s.m74031a();
    }

    /* JADX INFO: renamed from: T */
    public final void m74035T() {
        m8339P(new a(null));
    }

    /* JADX INFO: renamed from: U */
    public final void m74036U(List<C16499b> list) {
        list.getClass();
        C17762r.f90892k1.m86958a().m86804L3(list);
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC20820b2 m74037V(List<C16499b> list) {
        list.getClass();
        return C20852i.m97865d(C1064x0.m5375a(this), null, null, new b(list, null), 3, null);
    }
}
