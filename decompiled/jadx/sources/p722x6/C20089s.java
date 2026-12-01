package p722x6;

import bo.InterfaceC2014e;
import java.io.IOException;
import kotlin.jvm.internal.C15526s;
import p314eo.C13431b;
import p614rp.AbstractC18249s;
import p614rp.C18219e0;
import p614rp.C18238m0;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18235l;
import p739xn.C20220e;
import p739xn.C20221e0;

/* JADX INFO: renamed from: x6.s */
/* JADX INFO: loaded from: classes.dex */
public final class C20089s implements InterfaceC20088r {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18235l f99696a;

    public /* synthetic */ C20089s(InterfaceC18235l interfaceC18235l) {
        this.f99696a = interfaceC18235l;
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ C20089s m95246c(InterfaceC18235l interfaceC18235l) {
        return new C20089s(interfaceC18235l);
    }

    /* JADX INFO: renamed from: d */
    public static void m95247d(InterfaceC18235l interfaceC18235l) throws IOException {
        interfaceC18235l.close();
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC18235l m95248e(InterfaceC18235l interfaceC18235l) {
        return interfaceC18235l;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m95249g(InterfaceC18235l interfaceC18235l, Object obj) {
        return (obj instanceof C20089s) && C15526s.m79938b(interfaceC18235l, ((C20089s) obj).m95254l());
    }

    /* JADX INFO: renamed from: j */
    public static int m95250j(InterfaceC18235l interfaceC18235l) {
        return interfaceC18235l.hashCode();
    }

    /* JADX INFO: renamed from: k */
    public static String m95251k(InterfaceC18235l interfaceC18235l) {
        return "SourceResponseBody(source=" + interfaceC18235l + ')';
    }

    /* JADX INFO: renamed from: m */
    public static Object m95252m(InterfaceC18235l interfaceC18235l, InterfaceC18233k interfaceC18233k, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws IOException {
        interfaceC18235l.mo88622Q(interfaceC18233k);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: n */
    public static Object m95253n(InterfaceC18235l interfaceC18235l, AbstractC18249s abstractC18249s, C18238m0 c18238m0, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        InterfaceC18233k interfaceC18233kM88560c = C18219e0.m88560c(abstractC18249s.mo85139c0(c18238m0, false));
        try {
            C13431b.m71959f(interfaceC18235l.mo88622Q(interfaceC18233kM88560c));
            if (interfaceC18233kM88560c != null) {
                try {
                    interfaceC18233kM88560c.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            th = null;
        } catch (Throwable th3) {
            th = th3;
            if (interfaceC18233kM88560c != null) {
                try {
                    interfaceC18233kM88560c.close();
                } catch (Throwable th4) {
                    C20220e.m95598a(th, th4);
                }
            }
        }
        if (th == null) {
            return C20221e0.f100007a;
        }
        throw th;
    }

    @Override // p722x6.InterfaceC20088r
    /* JADX INFO: renamed from: Y0 */
    public Object mo95244Y0(AbstractC18249s abstractC18249s, C18238m0 c18238m0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m95253n(this.f99696a, abstractC18249s, c18238m0, interfaceC2014e);
    }

    @Override // java.lang.AutoCloseable
    public void close() throws IOException {
        m95247d(this.f99696a);
    }

    public boolean equals(Object obj) {
        return m95249g(this.f99696a, obj);
    }

    @Override // p722x6.InterfaceC20088r
    /* JADX INFO: renamed from: h */
    public Object mo95245h(InterfaceC18233k interfaceC18233k, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m95252m(this.f99696a, interfaceC18233k, interfaceC2014e);
    }

    public int hashCode() {
        return m95250j(this.f99696a);
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC18235l m95254l() {
        return this.f99696a;
    }

    public String toString() {
        return m95251k(this.f99696a);
    }
}
