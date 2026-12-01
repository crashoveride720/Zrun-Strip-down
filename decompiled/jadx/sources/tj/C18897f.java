package tj;

import java.util.WeakHashMap;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16572q;
import p583qj.C17712k;
import p662uj.C19092f;
import p739xn.C20221e0;

/* JADX INFO: renamed from: tj.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C18897f {

    /* JADX INFO: renamed from: a */
    public static long f96023a = 0;

    /* JADX INFO: renamed from: b */
    public static int f96024b = 30;

    /* JADX INFO: renamed from: c */
    public static final C19092f<String, InterfaceC18895d> f96025c;

    /* JADX INFO: renamed from: d */
    public static final WeakHashMap<String, InterfaceC18895d> f96026d;

    /* JADX INFO: renamed from: tj.f$a */
    public static final class a extends AbstractC15528u implements InterfaceC16572q<String, InterfaceC18895d, InterfaceC18895d, C20221e0> {

        /* JADX INFO: renamed from: f */
        public static final a f96027f = new a();

        public a() {
            super(3);
        }

        /* JADX INFO: renamed from: b */
        public final void m91848b(String str, InterfaceC18895d interfaceC18895d, InterfaceC18895d interfaceC18895d2) {
            C18897f.f96026d.put(str, interfaceC18895d);
        }

        @Override // no.InterfaceC16572q
        public /* bridge */ /* synthetic */ C20221e0 invoke(String str, InterfaceC18895d interfaceC18895d, InterfaceC18895d interfaceC18895d2) {
            m91848b(str, interfaceC18895d, interfaceC18895d2);
            return C20221e0.f100007a;
        }
    }

    static {
        C19092f<String, InterfaceC18895d> c19092f = new C19092f<>(f96024b);
        c19092f.m92525a(a.f96027f);
        f96025c = c19092f;
        f96026d = new WeakHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public static void m91845a(InterfaceC18895d interfaceC18895d) {
        interfaceC18895d.getClass();
        C19092f<String, InterfaceC18895d> c19092f = f96025c;
        long j10 = f96023a;
        f96023a = 1 + j10;
        c19092f.put(String.valueOf(j10), interfaceC18895d);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m91847c(final InterfaceC18895d interfaceC18895d) {
        interfaceC18895d.getClass();
        return C17712k.m86365g(new Runnable() { // from class: tj.e
            @Override // java.lang.Runnable
            public final void run() {
                C18897f.m91845a(interfaceC18895d);
            }
        });
    }
}
