package p348g7;

import java.util.List;
import java.util.ServiceLoader;
import no.InterfaceC16556a;
import p666uo.C19134r;
import p666uo.C19138v;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: g7.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13872a0 {

    /* JADX INFO: renamed from: a */
    public static final C13872a0 f77185a = new C13872a0();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC20227i f77186b = C20228j.m95603a(new InterfaceC16556a() { // from class: g7.y
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13872a0.m73609a();
        }
    });

    /* JADX INFO: renamed from: c */
    public static final InterfaceC20227i f77187c = C20228j.m95603a(new InterfaceC16556a() { // from class: g7.z
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13872a0.m73610b();
        }
    });

    /* JADX INFO: renamed from: a */
    public static List m73609a() {
        return C13875c.m73620c(C19138v.m92601I(C19134r.m92581g(ServiceLoader.load(InterfaceC13886i.class, InterfaceC13886i.class.getClassLoader()).iterator())));
    }

    /* JADX INFO: renamed from: b */
    public static List m73610b() {
        return C13875c.m73620c(C19138v.m92601I(C19134r.m92581g(ServiceLoader.load(InterfaceC13883g.class, InterfaceC13883g.class.getClassLoader()).iterator())));
    }

    /* JADX INFO: renamed from: c */
    public final List<InterfaceC13883g> m73611c() {
        return (List) f77187c.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final List<InterfaceC13886i<?>> m73612d() {
        return (List) f77186b.getValue();
    }
}
