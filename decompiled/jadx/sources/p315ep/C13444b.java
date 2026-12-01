package p315ep;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2523b;
import co.C2524c;
import kotlin.jvm.internal.C15520o0;
import no.InterfaceC16571p;
import p290dp.C13177a0;
import p290dp.C13199l0;
import p314eo.AbstractC13430a;
import p314eo.C13437h;
import p687vo.C19620j0;
import p739xn.C20233o;
import p739xn.C20234p;
import p766yo.C20813a0;
import p766yo.C20831d3;
import p766yo.C20860j2;
import p766yo.C20925z0;

/* JADX INFO: renamed from: ep.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13444b {
    /* JADX INFO: renamed from: a */
    public static final Void m71978a(C13177a0<?> c13177a0, C20925z0 c20925z0) throws Throwable {
        c13177a0.m97908p0(new C20813a0(c20925z0.getCause(), false, 2, null));
        throw c20925z0.getCause();
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m71979b(C13177a0<?> c13177a0, Throwable th2) {
        return ((th2 instanceof C20831d3) && ((C20831d3) th2).f102035a == c13177a0) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public static final <R, T> void m71980c(InterfaceC16571p<? super R, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, R r10, InterfaceC2014e<? super T> interfaceC2014e) {
        InterfaceC2014e interfaceC2014eM71969a = C13437h.m71969a(interfaceC2014e);
        try {
            InterfaceC2018i context = interfaceC2014eM71969a.getContext();
            Object objM70900f = C13199l0.m70900f(context, null);
            try {
                C13437h.m71970b(interfaceC2014eM71969a);
                Object objM10687d = !(interfaceC16571p instanceof AbstractC13430a) ? C2523b.m10687d(interfaceC16571p, r10, interfaceC2014eM71969a) : ((InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2)).invoke(r10, interfaceC2014eM71969a);
                C13199l0.m70898d(context, objM70900f);
                if (objM10687d != C2524c.m10689f()) {
                    interfaceC2014eM71969a.resumeWith(C20233o.m95611b(objM10687d));
                }
            } catch (Throwable th2) {
                C13199l0.m70898d(context, objM70900f);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            if (th instanceof C20925z0) {
                th = ((C20925z0) th).getCause();
            }
            C20233o.a aVar = C20233o.f100018b;
            interfaceC2014eM71969a.resumeWith(C20233o.m95611b(C20234p.m95620a(th)));
        }
    }

    /* JADX INFO: renamed from: d */
    public static final <T, R> Object m71981d(C13177a0<? super T> c13177a0, R r10, InterfaceC16571p<? super R, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p) {
        return m71983f(c13177a0, true, r10, interfaceC16571p);
    }

    /* JADX INFO: renamed from: e */
    public static final <T, R> Object m71982e(C13177a0<? super T> c13177a0, R r10, InterfaceC16571p<? super R, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p) {
        return m71983f(c13177a0, false, r10, interfaceC16571p);
    }

    /* JADX INFO: renamed from: f */
    public static final <T, R> Object m71983f(C13177a0<? super T> c13177a0, boolean z10, R r10, InterfaceC16571p<? super R, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p) throws Throwable {
        Object c20813a0;
        Object objM97909q0;
        try {
            c20813a0 = !(interfaceC16571p instanceof AbstractC13430a) ? C2523b.m10687d(interfaceC16571p, r10, c13177a0) : ((InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2)).invoke(r10, c13177a0);
        } catch (C20925z0 e10) {
            m71978a(c13177a0, e10);
            C19620j0.m93943a();
            return null;
        } catch (Throwable th2) {
            c20813a0 = new C20813a0(th2, false, 2, null);
        }
        if (c20813a0 != C2524c.m10689f() && (objM97909q0 = c13177a0.m97909q0(c20813a0)) != C20860j2.f102072b) {
            c13177a0.mo70815V0();
            if (!(objM97909q0 instanceof C20813a0)) {
                return C20860j2.m97944h(objM97909q0);
            }
            if (z10 || m71979b(c13177a0, ((C20813a0) objM97909q0).f102020a)) {
                throw ((C20813a0) objM97909q0).f102020a;
            }
            if (c20813a0 instanceof C20813a0) {
                throw ((C20813a0) c20813a0).f102020a;
            }
            return c20813a0;
        }
        return C2524c.m10689f();
    }
}
