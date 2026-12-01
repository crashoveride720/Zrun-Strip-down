package p614rp;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p627sp.C18530d;
import p627sp.C18537k;

/* JADX INFO: renamed from: rp.s */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC18249s implements Closeable {

    /* JADX INFO: renamed from: a */
    public static final a f93388a = new a(null);

    /* JADX INFO: renamed from: b */
    public static final AbstractC18249s f93389b;

    /* JADX INFO: renamed from: c */
    public static final C18238m0 f93390c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC18249s f93391d;

    static {
        AbstractC18249s c18213c0;
        try {
            Class.forName("java.nio.file.Files");
            c18213c0 = new C18216d0();
        } catch (ClassNotFoundException unused) {
            c18213c0 = new C18213c0();
        }
        f93389b = c18213c0;
        C18238m0.a aVar = C18238m0.f93349b;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        f93390c = C18238m0.a.m88703e(aVar, property, false, 1, null);
        ClassLoader classLoader = C18537k.class.getClassLoader();
        classLoader.getClass();
        f93391d = new C18537k(classLoader, false, null, 4, null);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m88773l(AbstractC18249s abstractC18249s, C18238m0 c18238m0, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: createDirectory");
            return;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        abstractC18249s.mo88550k(c18238m0, z10);
    }

    /* JADX INFO: renamed from: D */
    public final boolean m88774D(C18238m0 c18238m0) throws IOException {
        c18238m0.getClass();
        return C18530d.m89851b(this, c18238m0);
    }

    /* JADX INFO: renamed from: F */
    public abstract List<C18238m0> mo88541F(C18238m0 c18238m0) throws IOException;

    /* JADX INFO: renamed from: P */
    public final C18247r m88775P(C18238m0 c18238m0) throws IOException {
        c18238m0.getClass();
        return C18530d.m89852c(this, c18238m0);
    }

    /* JADX INFO: renamed from: W */
    public abstract C18247r mo88542W(C18238m0 c18238m0) throws IOException;

    /* JADX INFO: renamed from: Z */
    public abstract AbstractC18245q mo88543Z(C18238m0 c18238m0) throws IOException;

    /* JADX INFO: renamed from: a0 */
    public final InterfaceC18258w0 m88776a0(C18238m0 c18238m0) throws IOException {
        c18238m0.getClass();
        return mo85139c0(c18238m0, false);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC18258w0 m88777c(C18238m0 c18238m0) throws IOException {
        c18238m0.getClass();
        return mo88544d(c18238m0, false);
    }

    /* JADX INFO: renamed from: c0 */
    public abstract InterfaceC18258w0 mo85139c0(C18238m0 c18238m0, boolean z10) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC18258w0 mo88544d(C18238m0 c18238m0, boolean z10) throws IOException;

    /* JADX INFO: renamed from: e */
    public abstract void mo88545e(C18238m0 c18238m0, C18238m0 c18238m1) throws IOException;

    /* JADX INFO: renamed from: e0 */
    public abstract InterfaceC18262y0 mo88546e0(C18238m0 c18238m0) throws IOException;

    /* JADX INFO: renamed from: g */
    public final void m88778g(C18238m0 c18238m0) throws IOException {
        c18238m0.getClass();
        m88779j(c18238m0, false);
    }

    /* JADX INFO: renamed from: j */
    public final void m88779j(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        C18530d.m89850a(this, c18238m0, z10);
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo88550k(C18238m0 c18238m0, boolean z10) throws IOException;

    /* JADX INFO: renamed from: m */
    public final void m88780m(C18238m0 c18238m0) throws IOException {
        c18238m0.getClass();
        mo88551n(c18238m0, false);
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo88551n(C18238m0 c18238m0, boolean z10) throws IOException;

    /* JADX INFO: renamed from: rp.s$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
