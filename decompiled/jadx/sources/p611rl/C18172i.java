package p611rl;

import kotlin.jvm.internal.C15509j;
import no.InterfaceC16567l;
import p009a8.C0150d;
import p739xn.C20221e0;

/* JADX INFO: renamed from: rl.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C18172i {

    /* JADX INFO: renamed from: a */
    public final long f93270a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16567l<Long, C20221e0> f93271b;

    public /* synthetic */ C18172i(long j10, InterfaceC16567l interfaceC16567l, int i10, C15509j c15509j) {
        this(j10, (i10 & 2) != 0 ? new InterfaceC16567l() { // from class: rl.h
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C18172i.m88489a(((Long) obj).longValue());
            }
        } : interfaceC16567l);
    }

    /* JADX INFO: renamed from: a */
    public static C20221e0 m88489a(long j10) {
        C0150d.m752a(j10);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public final void m88490b() {
        this.f93271b.invoke(Long.valueOf(this.f93270a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C18172i(long j10, InterfaceC16567l<? super Long, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        this.f93270a = j10;
        this.f93271b = interfaceC16567l;
    }
}
