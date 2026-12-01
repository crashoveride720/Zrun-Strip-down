package co;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import kotlin.jvm.internal.C15520o0;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import p314eo.AbstractC13430a;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13439j;
import p314eo.C13437h;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: co.b */
/* JADX INFO: loaded from: classes5.dex */
public class C2523b {

    /* JADX INFO: renamed from: co.b$a */
    public static final class a extends AbstractC13439j {

        /* JADX INFO: renamed from: h */
        public int f11884h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16571p f11885i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Object f11886j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC2014e interfaceC2014e, InterfaceC16571p interfaceC16571p, Object obj) {
            super(interfaceC2014e);
            this.f11885i = interfaceC16571p;
            this.f11886j = obj;
            interfaceC2014e.getClass();
        }

        @Override // p314eo.AbstractC13430a
        public Object invokeSuspend(Object obj) throws Throwable {
            int i10 = this.f11884h;
            if (i10 == 0) {
                this.f11884h = 1;
                C20234p.m95621b(obj);
                this.f11885i.getClass();
                return ((InterfaceC16571p) C15520o0.m79916e(this.f11885i, 2)).invoke(this.f11886j, this);
            }
            if (i10 != 1) {
                C18248r0.m88772a("This coroutine had already completed");
                return null;
            }
            this.f11884h = 2;
            C20234p.m95621b(obj);
            return obj;
        }
    }

    /* JADX INFO: renamed from: co.b$b */
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public int f11887h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16571p f11888i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Object f11889j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2014e interfaceC2014e, InterfaceC2018i interfaceC2018i, InterfaceC16571p interfaceC16571p, Object obj) {
            super(interfaceC2014e, interfaceC2018i);
            this.f11888i = interfaceC16571p;
            this.f11889j = obj;
            interfaceC2014e.getClass();
        }

        @Override // p314eo.AbstractC13430a
        public Object invokeSuspend(Object obj) throws Throwable {
            int i10 = this.f11887h;
            if (i10 == 0) {
                this.f11887h = 1;
                C20234p.m95621b(obj);
                this.f11888i.getClass();
                return ((InterfaceC16571p) C15520o0.m79916e(this.f11888i, 2)).invoke(this.f11889j, this);
            }
            if (i10 != 1) {
                C18248r0.m88772a("This coroutine had already completed");
                return null;
            }
            this.f11887h = 2;
            C20234p.m95621b(obj);
            return obj;
        }
    }

    /* JADX INFO: renamed from: co.b$c */
    public static final class c extends AbstractC13439j {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC2014e<? super T> interfaceC2014e) {
            super(interfaceC2014e);
            interfaceC2014e.getClass();
        }

        @Override // p314eo.AbstractC13430a
        public Object invokeSuspend(Object obj) throws Throwable {
            C20234p.m95621b(obj);
            return obj;
        }
    }

    /* JADX INFO: renamed from: co.b$d */
    public static final class d extends AbstractC13433d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC2014e<? super T> interfaceC2014e, InterfaceC2018i interfaceC2018i) {
            super(interfaceC2014e, interfaceC2018i);
            interfaceC2014e.getClass();
        }

        @Override // p314eo.AbstractC13430a
        public Object invokeSuspend(Object obj) throws Throwable {
            C20234p.m95621b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static <R, T> InterfaceC2014e<C20221e0> m10684a(InterfaceC16571p<? super R, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, R r10, InterfaceC2014e<? super T> interfaceC2014e) {
        interfaceC16571p.getClass();
        interfaceC2014e.getClass();
        InterfaceC2014e<?> interfaceC2014eM71969a = C13437h.m71969a(interfaceC2014e);
        if (interfaceC16571p instanceof AbstractC13430a) {
            return ((AbstractC13430a) interfaceC16571p).create(r10, interfaceC2014eM71969a);
        }
        InterfaceC2018i context = interfaceC2014eM71969a.getContext();
        return context == C2019j.f9277a ? new a(interfaceC2014eM71969a, interfaceC16571p, r10) : new b(interfaceC2014eM71969a, context, interfaceC16571p, r10);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC2014e<T> m10685b(InterfaceC2014e<? super T> interfaceC2014e) {
        InterfaceC2018i context = interfaceC2014e.getContext();
        return context == C2019j.f9277a ? new c(interfaceC2014e) : new d(interfaceC2014e, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static <T> InterfaceC2014e<T> m10686c(InterfaceC2014e<? super T> interfaceC2014e) {
        InterfaceC2014e<T> interfaceC2014e2;
        interfaceC2014e.getClass();
        AbstractC13433d abstractC13433d = interfaceC2014e instanceof AbstractC13433d ? (AbstractC13433d) interfaceC2014e : null;
        return (abstractC13433d == null || (interfaceC2014e2 = (InterfaceC2014e<T>) abstractC13433d.intercepted()) == null) ? interfaceC2014e : interfaceC2014e2;
    }

    /* JADX INFO: renamed from: d */
    public static <R, T> Object m10687d(InterfaceC16571p<? super R, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, R r10, InterfaceC2014e<? super T> interfaceC2014e) {
        interfaceC16571p.getClass();
        interfaceC2014e.getClass();
        return ((InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2)).invoke(r10, m10685b(C13437h.m71969a(interfaceC2014e)));
    }

    /* JADX INFO: renamed from: e */
    public static <R, P, T> Object m10688e(InterfaceC16572q<? super R, ? super P, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16572q, R r10, P p10, InterfaceC2014e<? super T> interfaceC2014e) {
        interfaceC16572q.getClass();
        interfaceC2014e.getClass();
        return ((InterfaceC16572q) C15520o0.m79916e(interfaceC16572q, 3)).invoke(r10, p10, m10685b(C13437h.m71969a(interfaceC2014e)));
    }
}
