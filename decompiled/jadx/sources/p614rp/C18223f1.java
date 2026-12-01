package p614rp;

import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.jvm.internal.C15509j;
import p627sp.C18534h;
import p627sp.C18538l;
import p627sp.C18545s;
import p739xn.C20220e;
import p765yn.C20771a0;

/* JADX INFO: renamed from: rp.f1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C18223f1 extends AbstractC18249s {

    /* JADX INFO: renamed from: i */
    public static final a f93327i = new a(null);

    /* JADX INFO: renamed from: j */
    public static final C18238m0 f93328j = C18238m0.a.m88703e(C18238m0.f93349b, WatchConstant.FAT_FS_ROOT, false, 1, null);

    /* JADX INFO: renamed from: e */
    public final C18238m0 f93329e;

    /* JADX INFO: renamed from: f */
    public final AbstractC18249s f93330f;

    /* JADX INFO: renamed from: g */
    public final Map<C18238m0, C18538l> f93331g;

    /* JADX INFO: renamed from: h */
    public final String f93332h;

    public C18223f1(C18238m0 c18238m0, AbstractC18249s abstractC18249s, Map<C18238m0, C18538l> map, String str) {
        c18238m0.getClass();
        abstractC18249s.getClass();
        map.getClass();
        this.f93329e = c18238m0;
        this.f93330f = abstractC18249s;
        this.f93331g = map;
        this.f93332h = str;
    }

    /* JADX INFO: renamed from: h0 */
    private final List<C18238m0> m88585h0(C18238m0 c18238m0, boolean z10) throws IOException {
        C18538l c18538l = this.f93331g.get(m88586f0(c18238m0));
        if (c18538l != null) {
            return C20771a0.m97515D0(c18538l.m89893c());
        }
        if (!z10) {
            return null;
        }
        C18217d1.m88556a("not a directory: ", c18238m0);
        return null;
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: F */
    public List<C18238m0> mo88541F(C18238m0 c18238m0) throws IOException {
        c18238m0.getClass();
        List<C18238m0> listM88585h0 = m88585h0(c18238m0, true);
        listM88585h0.getClass();
        return listM88585h0;
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: W */
    public C18247r mo88542W(C18238m0 c18238m0) throws Throwable {
        Throwable th2;
        Throwable th3;
        c18238m0.getClass();
        C18538l c18538lM89917n = this.f93331g.get(m88586f0(c18238m0));
        if (c18538lM89917n == null) {
            return null;
        }
        if (c18538lM89917n.m89899i() != -1) {
            AbstractC18245q abstractC18245qMo88543Z = this.f93330f.mo88543Z(this.f93329e);
            try {
                InterfaceC18235l interfaceC18235lM88561d = C18219e0.m88561d(abstractC18245qMo88543Z.m88762F(c18538lM89917n.m89899i()));
                try {
                    c18538lM89917n = C18545s.m89917n(interfaceC18235lM88561d, c18538lM89917n);
                    if (interfaceC18235lM88561d != null) {
                        try {
                            interfaceC18235lM88561d.close();
                        } catch (Throwable th4) {
                            th3 = th4;
                        }
                    }
                    th3 = null;
                } catch (Throwable th5) {
                    if (interfaceC18235lM88561d != null) {
                        try {
                            interfaceC18235lM88561d.close();
                        } catch (Throwable th6) {
                            C20220e.m95598a(th5, th6);
                        }
                    }
                    th3 = th5;
                    c18538lM89917n = null;
                }
                if (th3 != null) {
                    throw th3;
                }
                if (abstractC18245qMo88543Z != null) {
                    try {
                        abstractC18245qMo88543Z.close();
                    } catch (Throwable th7) {
                        th2 = th7;
                    }
                }
                th2 = null;
            } catch (Throwable th8) {
                if (abstractC18245qMo88543Z != null) {
                    try {
                        abstractC18245qMo88543Z.close();
                    } catch (Throwable th9) {
                        C20220e.m95598a(th8, th9);
                    }
                }
                th2 = th8;
                c18538lM89917n = null;
            }
            if (th2 != null) {
                throw th2;
            }
        }
        return new C18247r(!c18538lM89917n.m89901k(), c18538lM89917n.m89901k(), null, c18538lM89917n.m89901k() ? null : Long.valueOf(c18538lM89917n.m89900j()), c18538lM89917n.m89896f(), c18538lM89917n.m89898h(), c18538lM89917n.m89897g(), null, 128, null);
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: Z */
    public AbstractC18245q mo88543Z(C18238m0 c18238m0) {
        c18238m0.getClass();
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: c0 */
    public InterfaceC18258w0 mo85139c0(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: d */
    public InterfaceC18258w0 mo88544d(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: e */
    public void mo88545e(C18238m0 c18238m0, C18238m0 c18238m1) throws IOException {
        c18238m0.getClass();
        c18238m1.getClass();
        throw new IOException("zip file systems are read-only");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: e0 */
    public InterfaceC18262y0 mo88546e0(C18238m0 c18238m0) throws IllegalAccessException, IOException, InvocationTargetException {
        c18238m0.getClass();
        C18538l c18538l = this.f93331g.get(m88586f0(c18238m0));
        if (c18538l == null) {
            C18220e1.m88572a("no such file: ", c18238m0);
            return null;
        }
        AbstractC18245q abstractC18245qMo88543Z = this.f93330f.mo88543Z(this.f93329e);
        InterfaceC18235l th2 = null;
        try {
            InterfaceC18235l interfaceC18235lM88561d = C18219e0.m88561d(abstractC18245qMo88543Z.m88762F(c18538l.m89899i()));
            if (abstractC18245qMo88543Z != null) {
                try {
                    abstractC18245qMo88543Z.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            }
            th = th2;
            th2 = interfaceC18235lM88561d;
        } catch (Throwable th4) {
            th = th4;
            if (abstractC18245qMo88543Z != null) {
                try {
                    abstractC18245qMo88543Z.close();
                } catch (Throwable th5) {
                    C20220e.m95598a(th, th5);
                }
            }
        }
        if (th != 0) {
            throw th;
        }
        C18545s.m89920q(th2);
        return c18538l.m89895e() == 0 ? new C18534h(th2, c18538l.m89900j(), true) : new C18534h(new C18261y(new C18534h(th2, c18538l.m89894d(), true), new Inflater(true)), c18538l.m89900j(), false);
    }

    /* JADX INFO: renamed from: f0 */
    public final C18238m0 m88586f0(C18238m0 c18238m0) {
        return f93328j.m88699m(c18238m0, true);
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: k */
    public void mo88550k(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: n */
    public void mo88551n(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        throw new IOException("zip file systems are read-only");
    }

    /* JADX INFO: renamed from: rp.f1$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
