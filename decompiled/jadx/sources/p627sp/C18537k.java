package p627sp;

import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p614rp.AbstractC18245q;
import p614rp.AbstractC18249s;
import p614rp.C18219e0;
import p614rp.C18220e1;
import p614rp.C18238m0;
import p614rp.C18247r;
import p614rp.InterfaceC18258w0;
import p614rp.InterfaceC18262y0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20228j;
import p739xn.C20232n;
import p739xn.C20238t;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20804s;
import p765yn.C20808w;

/* JADX INFO: renamed from: sp.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C18537k extends AbstractC18249s {

    /* JADX INFO: renamed from: h */
    public static final a f94304h = new a(null);

    /* JADX INFO: renamed from: i */
    public static final C18238m0 f94305i = C18238m0.a.m88703e(C18238m0.f93349b, WatchConstant.FAT_FS_ROOT, false, 1, null);

    /* JADX INFO: renamed from: e */
    public final ClassLoader f94306e;

    /* JADX INFO: renamed from: f */
    public final AbstractC18249s f94307f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC20227i f94308g;

    public C18537k(ClassLoader classLoader, boolean z10, AbstractC18249s abstractC18249s) {
        classLoader.getClass();
        abstractC18249s.getClass();
        this.f94306e = classLoader;
        this.f94307f = abstractC18249s;
        this.f94308g = C20228j.m95603a(new InterfaceC16556a() { // from class: sp.i
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C18537k.m89878f0(this.f94303a);
            }
        });
        if (z10) {
            m89884p0().size();
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static List m89878f0(C18537k c18537k) {
        return c18537k.m89885q0(c18537k.f94306e);
    }

    /* JADX INFO: renamed from: h0 */
    public static boolean m89879h0(C18538l c18538l) {
        c18538l.getClass();
        return f94304h.m89889c(c18538l.m89892b());
    }

    /* JADX INFO: renamed from: o0 */
    private final C18238m0 m89881o0(C18238m0 c18238m0) {
        return f94305i.m88699m(c18238m0, true);
    }

    /* JADX INFO: renamed from: A0 */
    public final C20232n<AbstractC18249s, C18238m0> m89882A0(URL url) {
        int iM93928s0;
        String string = url.toString();
        string.getClass();
        if (C19606c0.m93828U(string, "jar:file:", false, 2, null) && (iM93928s0 = C19614g0.m93928s0(string, "!", 0, false, 6, null)) != -1) {
            return C20238t.m95628a(C18545s.m89912i(C18238m0.a.m88702d(C18238m0.f93349b, new File(URI.create(string.substring(4, iM93928s0))), false, 1, null), this.f94307f, new InterfaceC16567l() { // from class: sp.j
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C18537k.m89879h0((C18538l) obj));
                }
            }), f94305i);
        }
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public final String m89883E0(C18238m0 c18238m0) {
        return m89881o0(c18238m0).m88697h(f94305i).toString();
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: F */
    public List<C18238m0> mo88541F(C18238m0 c18238m0) throws FileNotFoundException {
        c18238m0.getClass();
        String strM89883E0 = m89883E0(c18238m0);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z10 = false;
        for (C20232n<AbstractC18249s, C18238m0> c20232n : m89884p0()) {
            AbstractC18249s abstractC18249sM95606a = c20232n.m95606a();
            C18238m0 c18238m0M95607b = c20232n.m95607b();
            try {
                List<C18238m0> listMo88541F = abstractC18249sM95606a.mo88541F(c18238m0M95607b.m88698l(strM89883E0));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listMo88541F) {
                    if (f94304h.m89889c((C18238m0) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C20804s.m97735v(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(f94304h.m89890d((C18238m0) it.next(), c18238m0M95607b));
                }
                C20808w.m97740A(linkedHashSet, arrayList2);
                z10 = true;
            } catch (IOException unused) {
            }
        }
        if (z10) {
            return C20771a0.m97515D0(linkedHashSet);
        }
        C18220e1.m88572a("file not found: ", c18238m0);
        return null;
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: W */
    public C18247r mo88542W(C18238m0 c18238m0) throws IOException {
        c18238m0.getClass();
        if (!f94304h.m89889c(c18238m0)) {
            return null;
        }
        String strM89883E0 = m89883E0(c18238m0);
        for (C20232n<AbstractC18249s, C18238m0> c20232n : m89884p0()) {
            C18247r c18247rMo88542W = c20232n.m95606a().mo88542W(c20232n.m95607b().m88698l(strM89883E0));
            if (c18247rMo88542W != null) {
                return c18247rMo88542W;
            }
        }
        return null;
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: Z */
    public AbstractC18245q mo88543Z(C18238m0 c18238m0) throws FileNotFoundException {
        c18238m0.getClass();
        if (!f94304h.m89889c(c18238m0)) {
            C18220e1.m88572a("file not found: ", c18238m0);
            return null;
        }
        String strM89883E0 = m89883E0(c18238m0);
        for (C20232n<AbstractC18249s, C18238m0> c20232n : m89884p0()) {
            try {
                return c20232n.m95606a().mo88543Z(c20232n.m95607b().m88698l(strM89883E0));
            } catch (FileNotFoundException unused) {
            }
        }
        C18220e1.m88572a("file not found: ", c18238m0);
        return null;
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: c0 */
    public InterfaceC18258w0 mo85139c0(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: d */
    public InterfaceC18258w0 mo88544d(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: e */
    public void mo88545e(C18238m0 c18238m0, C18238m0 c18238m1) throws IOException {
        c18238m0.getClass();
        c18238m1.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: e0 */
    public InterfaceC18262y0 mo88546e0(C18238m0 c18238m0) throws IOException {
        c18238m0.getClass();
        if (!f94304h.m89889c(c18238m0)) {
            C18220e1.m88572a("file not found: ", c18238m0);
            return null;
        }
        C18238m0 c18238m1 = f94305i;
        URL resource = this.f94306e.getResource(C18238m0.m88689n(c18238m1, c18238m0, false, 2, null).m88697h(c18238m1).toString());
        if (resource == null) {
            C18220e1.m88572a("file not found: ", c18238m0);
            return null;
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        inputStream.getClass();
        return C18219e0.m88570m(inputStream);
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: k */
    public void mo88550k(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: n */
    public void mo88551n(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        throw new IOException(this + " is read-only");
    }

    /* JADX INFO: renamed from: p0 */
    public final List<C20232n<AbstractC18249s, C18238m0>> m89884p0() {
        return (List) this.f94308g.getValue();
    }

    /* JADX INFO: renamed from: q0 */
    public final List<C20232n<AbstractC18249s, C18238m0>> m89885q0(ClassLoader classLoader) throws IOException {
        Enumeration<URL> resources = classLoader.getResources("");
        resources.getClass();
        ArrayList<URL> list = Collections.list(resources);
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (URL url : list) {
            url.getClass();
            C20232n<AbstractC18249s, C18238m0> c20232nM89886x0 = m89886x0(url);
            if (c20232nM89886x0 != null) {
                arrayList.add(c20232nM89886x0);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        resources2.getClass();
        ArrayList<URL> list2 = Collections.list(resources2);
        list2.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (URL url2 : list2) {
            url2.getClass();
            C20232n<AbstractC18249s, C18238m0> c20232nM89882A0 = m89882A0(url2);
            if (c20232nM89882A0 != null) {
                arrayList2.add(c20232nM89882A0);
            }
        }
        return C20771a0.m97548n0(arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: x0 */
    public final C20232n<AbstractC18249s, C18238m0> m89886x0(URL url) {
        if (C15526s.m79938b(url.getProtocol(), "file")) {
            return C20238t.m95628a(this.f94307f, C18238m0.a.m88702d(C18238m0.f93349b, new File(url.toURI()), false, 1, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: sp.k$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final C18238m0 m89888b() {
            return C18537k.f94305i;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m89889c(C18238m0 c18238m0) {
            return !C19606c0.m93813F(c18238m0.m88694e(), ".class", true);
        }

        /* JADX INFO: renamed from: d */
        public final C18238m0 m89890d(C18238m0 c18238m0, C18238m0 c18238m1) {
            c18238m0.getClass();
            c18238m1.getClass();
            return m89888b().m88698l(C19606c0.m93823P(C19614g0.m93869F0(c18238m0.toString(), c18238m1.toString()), '\\', '/', false, 4, null));
        }

        public a() {
        }
    }

    public /* synthetic */ C18537k(ClassLoader classLoader, boolean z10, AbstractC18249s abstractC18249s, int i10, C15509j c15509j) {
        this(classLoader, z10, (i10 & 4) != 0 ? AbstractC18249s.f93389b : abstractC18249s);
    }
}
