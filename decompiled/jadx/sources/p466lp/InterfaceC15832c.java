package p466lp;

import kp.InterfaceC15559f;
import p399ip.InterfaceC14674a;
import p563pp.AbstractC17522c;
import p614rp.C18237m;

/* JADX INFO: renamed from: lp.c */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15832c {

    /* JADX INFO: renamed from: a */
    public static final a f84052a = a.f84053a;

    /* JADX INFO: renamed from: lp.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f84053a = new a();
    }

    /* JADX INFO: renamed from: t */
    static /* synthetic */ Object m80943t(InterfaceC15832c interfaceC15832c, InterfaceC15559f interfaceC15559f, int i10, InterfaceC14674a interfaceC14674a, Object obj, int i11, Object obj2) {
        if (obj2 != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
            return null;
        }
        if ((i11 & 8) != 0) {
            obj = null;
        }
        return interfaceC15832c.mo80886F(interfaceC15559f, i10, interfaceC14674a, obj);
    }

    /* JADX INFO: renamed from: B */
    char mo80882B(InterfaceC15559f interfaceC15559f, int i10);

    /* JADX INFO: renamed from: C */
    double mo80883C(InterfaceC15559f interfaceC15559f, int i10);

    /* JADX INFO: renamed from: D */
    InterfaceC15834e mo80884D(InterfaceC15559f interfaceC15559f, int i10);

    /* JADX INFO: renamed from: F */
    <T> T mo80886F(InterfaceC15559f interfaceC15559f, int i10, InterfaceC14674a<? extends T> interfaceC14674a, T t10);

    /* JADX INFO: renamed from: H */
    String mo80888H(InterfaceC15559f interfaceC15559f, int i10);

    /* JADX INFO: renamed from: I */
    <T> T mo80889I(InterfaceC15559f interfaceC15559f, int i10, InterfaceC14674a<? extends T> interfaceC14674a, T t10);

    /* JADX INFO: renamed from: a */
    void mo80892a(InterfaceC15559f interfaceC15559f);

    /* JADX INFO: renamed from: b */
    AbstractC17522c mo80944b();

    /* JADX INFO: renamed from: e */
    int mo80894e(InterfaceC15559f interfaceC15559f, int i10);

    /* JADX INFO: renamed from: f */
    default int mo80895f(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        return -1;
    }

    /* JADX INFO: renamed from: g */
    int mo80945g(InterfaceC15559f interfaceC15559f);

    /* JADX INFO: renamed from: h */
    long mo80896h(InterfaceC15559f interfaceC15559f, int i10);

    /* JADX INFO: renamed from: i */
    short mo80897i(InterfaceC15559f interfaceC15559f, int i10);

    /* JADX INFO: renamed from: o */
    default boolean mo80902o() {
        return false;
    }

    /* JADX INFO: renamed from: q */
    byte mo80904q(InterfaceC15559f interfaceC15559f, int i10);

    /* JADX INFO: renamed from: y */
    float mo80911y(InterfaceC15559f interfaceC15559f, int i10);

    /* JADX INFO: renamed from: z */
    boolean mo80912z(InterfaceC15559f interfaceC15559f, int i10);
}
