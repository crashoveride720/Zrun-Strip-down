package p553p6;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p348g7.C13875c;
import p348g7.C13881f;
import p348g7.C13882f0;
import p348g7.C13888k;
import p490n6.C16412h0;
import p614rp.AbstractC18249s;
import p614rp.AbstractC18251t;
import p614rp.C18217d1;
import p614rp.C18219e0;
import p614rp.C18238m0;
import p614rp.C18248r0;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18235l;
import p614rp.InterfaceC18258w0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19626o;
import p739xn.C20220e;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.AbstractC20858j0;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: p6.d */
/* JADX INFO: loaded from: classes.dex */
public final class C17395d implements AutoCloseable {

    /* JADX INFO: renamed from: t */
    public static final a f88872t = new a(null);

    /* JADX INFO: renamed from: u */
    public static final C19626o f88873u = new C19626o("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: a */
    public final C18238m0 f88874a;

    /* JADX INFO: renamed from: b */
    public final long f88875b;

    /* JADX INFO: renamed from: c */
    public final int f88876c;

    /* JADX INFO: renamed from: d */
    public final int f88877d;

    /* JADX INFO: renamed from: e */
    public final C18238m0 f88878e;

    /* JADX INFO: renamed from: f */
    public final C18238m0 f88879f;

    /* JADX INFO: renamed from: g */
    public final C18238m0 f88880g;

    /* JADX INFO: renamed from: h */
    public final Map<String, c> f88881h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC20877n0 f88882i;

    /* JADX INFO: renamed from: j */
    public final Object f88883j;

    /* JADX INFO: renamed from: k */
    public long f88884k;

    /* JADX INFO: renamed from: l */
    public int f88885l;

    /* JADX INFO: renamed from: m */
    public InterfaceC18233k f88886m;

    /* JADX INFO: renamed from: n */
    public boolean f88887n;

    /* JADX INFO: renamed from: o */
    public boolean f88888o;

    /* JADX INFO: renamed from: p */
    public boolean f88889p;

    /* JADX INFO: renamed from: q */
    public boolean f88890q;

    /* JADX INFO: renamed from: r */
    public boolean f88891r;

    /* JADX INFO: renamed from: s */
    public final e f88892s;

    /* JADX INFO: renamed from: p6.d$b */
    public final class b {

        /* JADX INFO: renamed from: a */
        public final c f88893a;

        /* JADX INFO: renamed from: b */
        public boolean f88894b;

        /* JADX INFO: renamed from: c */
        public final boolean[] f88895c;

        public b(c cVar) {
            this.f88893a = cVar;
            this.f88895c = new boolean[C17395d.this.f88877d];
        }

        /* JADX INFO: renamed from: a */
        public final void m85114a() {
            m85117d(false);
        }

        /* JADX INFO: renamed from: b */
        public final void m85115b() {
            m85117d(true);
        }

        /* JADX INFO: renamed from: c */
        public final d m85116c() {
            d dVarM85109i0;
            Object obj = C17395d.this.f88883j;
            C17395d c17395d = C17395d.this;
            synchronized (obj) {
                m85115b();
                dVarM85109i0 = c17395d.m85109i0(this.f88893a.m85125d());
            }
            return dVarM85109i0;
        }

        /* JADX INFO: renamed from: d */
        public final void m85117d(boolean z10) {
            Object obj = C17395d.this.f88883j;
            C17395d c17395d = C17395d.this;
            synchronized (obj) {
                try {
                    if (this.f88894b) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (C15526s.m79938b(this.f88893a.m85123b(), this)) {
                        c17395d.m85103e0(this, z10);
                    }
                    this.f88894b = true;
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m85118e() {
            if (C15526s.m79938b(this.f88893a.m85123b(), this)) {
                this.f88893a.m85134m(true);
            }
        }

        /* JADX INFO: renamed from: f */
        public final C18238m0 m85119f(int i10) {
            C18238m0 c18238m0;
            Object obj = C17395d.this.f88883j;
            C17395d c17395d = C17395d.this;
            synchronized (obj) {
                if (this.f88894b) {
                    throw new IllegalStateException("editor is closed");
                }
                this.f88895c[i10] = true;
                C18238m0 c18238m1 = this.f88893a.m85124c().get(i10);
                C13888k.m73666b(c17395d.f88892s, c18238m1, false, 2, null);
                c18238m0 = c18238m1;
            }
            return c18238m0;
        }

        /* JADX INFO: renamed from: g */
        public final c m85120g() {
            return this.f88893a;
        }

        /* JADX INFO: renamed from: h */
        public final boolean[] m85121h() {
            return this.f88895c;
        }
    }

    /* JADX INFO: renamed from: p6.d$c */
    public final class c {

        /* JADX INFO: renamed from: a */
        public final String f88897a;

        /* JADX INFO: renamed from: b */
        public final long[] f88898b;

        /* JADX INFO: renamed from: c */
        public final ArrayList<C18238m0> f88899c;

        /* JADX INFO: renamed from: d */
        public final ArrayList<C18238m0> f88900d;

        /* JADX INFO: renamed from: e */
        public boolean f88901e;

        /* JADX INFO: renamed from: f */
        public boolean f88902f;

        /* JADX INFO: renamed from: g */
        public b f88903g;

        /* JADX INFO: renamed from: h */
        public int f88904h;

        public c(String str) {
            this.f88897a = str;
            this.f88898b = new long[C17395d.this.f88877d];
            this.f88899c = new ArrayList<>(C17395d.this.f88877d);
            this.f88900d = new ArrayList<>(C17395d.this.f88877d);
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            int i10 = C17395d.this.f88877d;
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append(i11);
                this.f88899c.add(C17395d.this.f88874a.m88698l(sb2.toString()));
                sb2.append(".tmp");
                this.f88900d.add(C17395d.this.f88874a.m88698l(sb2.toString()));
                sb2.setLength(length);
            }
        }

        /* JADX INFO: renamed from: a */
        public final ArrayList<C18238m0> m85122a() {
            return this.f88899c;
        }

        /* JADX INFO: renamed from: b */
        public final b m85123b() {
            return this.f88903g;
        }

        /* JADX INFO: renamed from: c */
        public final ArrayList<C18238m0> m85124c() {
            return this.f88900d;
        }

        /* JADX INFO: renamed from: d */
        public final String m85125d() {
            return this.f88897a;
        }

        /* JADX INFO: renamed from: e */
        public final long[] m85126e() {
            return this.f88898b;
        }

        /* JADX INFO: renamed from: f */
        public final int m85127f() {
            return this.f88904h;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m85128g() {
            return this.f88901e;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m85129h() {
            return this.f88902f;
        }

        /* JADX INFO: renamed from: i */
        public final void m85130i(b bVar) {
            this.f88903g = bVar;
        }

        /* JADX INFO: renamed from: j */
        public final void m85131j(List<String> list) throws IOException {
            if (list.size() != C17395d.this.f88877d) {
                C18217d1.m88556a("unexpected journal line: ", list);
                return;
            }
            try {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f88898b[i10] = Long.parseLong(list.get(i10));
                }
            } catch (NumberFormatException unused) {
                C18217d1.m88556a("unexpected journal line: ", list);
            }
        }

        /* JADX INFO: renamed from: k */
        public final void m85132k(int i10) {
            this.f88904h = i10;
        }

        /* JADX INFO: renamed from: l */
        public final void m85133l(boolean z10) {
            this.f88901e = z10;
        }

        /* JADX INFO: renamed from: m */
        public final void m85134m(boolean z10) {
            this.f88902f = z10;
        }

        /* JADX INFO: renamed from: n */
        public final d m85135n() {
            if (!this.f88901e || this.f88903g != null || this.f88902f) {
                return null;
            }
            ArrayList<C18238m0> arrayList = this.f88899c;
            C17395d c17395d = C17395d.this;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (!c17395d.f88892s.m88774D(arrayList.get(i10))) {
                    try {
                        c17395d.m85100I0(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
            }
            this.f88904h++;
            return C17395d.this.new d(this);
        }

        /* JADX INFO: renamed from: o */
        public final void m85136o(InterfaceC18233k interfaceC18233k) throws IOException {
            for (long j10 : this.f88898b) {
                interfaceC18233k.writeByte(32).mo88661u0(j10);
            }
        }
    }

    /* JADX INFO: renamed from: p6.d$d */
    public final class d implements AutoCloseable {

        /* JADX INFO: renamed from: a */
        public final c f88906a;

        /* JADX INFO: renamed from: b */
        public boolean f88907b;

        public d(c cVar) {
            this.f88906a = cVar;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            if (this.f88907b) {
                return;
            }
            this.f88907b = true;
            Object obj = C17395d.this.f88883j;
            C17395d c17395d = C17395d.this;
            synchronized (obj) {
                try {
                    c cVar = this.f88906a;
                    cVar.m85132k(cVar.m85127f() - 1);
                    if (this.f88906a.m85127f() == 0 && this.f88906a.m85129h()) {
                        c17395d.m85100I0(this.f88906a);
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public final b m85137g() {
            b bVarM85107h0;
            Object obj = C17395d.this.f88883j;
            C17395d c17395d = C17395d.this;
            synchronized (obj) {
                close();
                bVarM85107h0 = c17395d.m85107h0(this.f88906a.m85125d());
            }
            return bVarM85107h0;
        }

        /* JADX INFO: renamed from: j */
        public final C18238m0 m85138j(int i10) {
            if (!this.f88907b) {
                return this.f88906a.m85122a().get(i10);
            }
            C18248r0.m88772a("snapshot is closed");
            return null;
        }
    }

    /* JADX INFO: renamed from: p6.d$e */
    public static final class e extends AbstractC18251t {
        public e(AbstractC18249s abstractC18249s) {
            super(abstractC18249s);
        }

        @Override // p614rp.AbstractC18251t, p614rp.AbstractC18249s
        /* JADX INFO: renamed from: c0 */
        public InterfaceC18258w0 mo85139c0(C18238m0 c18238m0, boolean z10) throws IOException {
            C18238m0 c18238m0M88696g = c18238m0.m88696g();
            if (c18238m0M88696g != null) {
                m88778g(c18238m0M88696g);
            }
            return super.mo85139c0(c18238m0, z10);
        }
    }

    /* JADX INFO: renamed from: p6.d$f */
    @InterfaceC13435f(m71960c = "coil3.disk.DiskLruCache$launchCleanup$1", m71961f = "DiskLruCache.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f88909h;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17395d.this.new f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f88909h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            Object obj2 = C17395d.this.f88883j;
            C17395d c17395d = C17395d.this;
            synchronized (obj2) {
                try {
                    if (!c17395d.f88888o || c17395d.f88889p) {
                        return C20221e0.f100007a;
                    }
                    try {
                        c17395d.m85105f1();
                    } catch (IOException unused) {
                        c17395d.f88890q = true;
                    }
                    try {
                        if (c17395d.m85111p0()) {
                            c17395d.m85108h1();
                        }
                    } catch (IOException unused2) {
                        c17395d.f88891r = true;
                        c17395d.f88886m = C18219e0.m88560c(C18219e0.m88559b());
                    }
                    return C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C17395d(AbstractC18249s abstractC18249s, C18238m0 c18238m0, InterfaceC2018i interfaceC2018i, long j10, int i10, int i11) {
        this.f88874a = c18238m0;
        this.f88875b = j10;
        this.f88876c = i10;
        this.f88877d = i11;
        if (j10 <= 0) {
            C16412h0.m82600a("maxSize <= 0");
            throw null;
        }
        if (i11 <= 0) {
            C16412h0.m82600a("valueCount <= 0");
            throw null;
        }
        this.f88878e = c18238m0.m88698l("journal");
        this.f88879f = c18238m0.m88698l("journal.tmp");
        this.f88880g = c18238m0.m88698l("journal.bkp");
        this.f88881h = C13875c.m73619b(0, LlmConfig.TEMPERATURE_MIN, 3, null);
        InterfaceC2018i interfaceC2018iMo6503f1 = interfaceC2018i.mo6503f1(C20923y2.m98072b(null, 1, null));
        AbstractC20858j0 abstractC20858j0M73639h = C13882f0.m73639h(interfaceC2018i);
        this.f88882i = C20881o0.m98017a(interfaceC2018iMo6503f1.mo6503f1(AbstractC20858j0.m97934B1(abstractC20858j0M73639h == null ? C13881f.m73631a() : abstractC20858j0M73639h, 1, null, 2, null)));
        this.f88883j = new Object();
        this.f88892s = new e(abstractC18249s);
    }

    /* JADX INFO: renamed from: c */
    public static C20221e0 m85088c(C17395d c17395d, IOException iOException) {
        c17395d.f88887n = true;
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m85097A0() throws IOException {
        Iterator<c> it = this.f88881h.values().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            c next = it.next();
            int i10 = 0;
            if (next.m85123b() == null) {
                int i11 = this.f88877d;
                while (i10 < i11) {
                    j10 += next.m85126e()[i10];
                    i10++;
                }
            } else {
                next.m85130i(null);
                int i12 = this.f88877d;
                while (i10 < i12) {
                    this.f88892s.m88780m(next.m85122a().get(i10));
                    this.f88892s.m88780m(next.m85124c().get(i10));
                    i10++;
                }
                it.remove();
            }
        }
        this.f88884k = j10;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c0  */
    /* JADX INFO: renamed from: E0 */
    public final void m85098E0() throws Throwable {
        InterfaceC18235l interfaceC18235lM88561d = C18219e0.m88561d(this.f88892s.mo88546e0(this.f88878e));
        try {
            String strMo88634d0 = interfaceC18235lM88561d.mo88634d0();
            String strMo88634d1 = interfaceC18235lM88561d.mo88634d0();
            String strMo88634d2 = interfaceC18235lM88561d.mo88634d0();
            String strMo88634d3 = interfaceC18235lM88561d.mo88634d0();
            String strMo88634d4 = interfaceC18235lM88561d.mo88634d0();
            if (!C15526s.m79938b("libcore.io.DiskLruCache", strMo88634d0) || !C15526s.m79938b("1", strMo88634d1) || !C15526s.m79938b(String.valueOf(this.f88876c), strMo88634d2) || !C15526s.m79938b(String.valueOf(this.f88877d), strMo88634d3) || strMo88634d4.length() > 0) {
                throw new IOException("unexpected journal header: [" + strMo88634d0 + ", " + strMo88634d1 + ", " + strMo88634d2 + ", " + strMo88634d3 + ", " + strMo88634d4 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    m85099H0(interfaceC18235lM88561d.mo88634d0());
                    i10++;
                } catch (EOFException unused) {
                    this.f88885l = i10 - this.f88881h.size();
                    if (interfaceC18235lM88561d.mo88618M0()) {
                        this.f88886m = m85113x0();
                    } else {
                        m85108h1();
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    if (interfaceC18235lM88561d != null) {
                        try {
                            interfaceC18235lM88561d.close();
                        } catch (Throwable th2) {
                            th = th2;
                            if (th != null) {
                                throw th;
                            }
                        }
                    }
                    th = null;
                    if (th != null) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (interfaceC18235lM88561d != null) {
                try {
                    interfaceC18235lM88561d.close();
                } catch (Throwable th4) {
                    C20220e.m95598a(th, th4);
                }
            }
            if (th != null) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: H0 */
    public final void m85099H0(String str) throws IOException {
        String strSubstring;
        int iM93917l0 = C19614g0.m93917l0(str, ' ', 0, false, 6, null);
        if (iM93917l0 == -1) {
            C18217d1.m88556a("unexpected journal line: ", str);
            return;
        }
        int i10 = iM93917l0 + 1;
        int iM93917l1 = C19614g0.m93917l0(str, ' ', i10, false, 4, null);
        if (iM93917l1 == -1) {
            strSubstring = str.substring(i10);
            if (iM93917l0 == 6 && C19606c0.m93828U(str, "REMOVE", false, 2, null)) {
                this.f88881h.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iM93917l1);
        }
        Map<String, c> map = this.f88881h;
        c cVar = map.get(strSubstring);
        if (cVar == null) {
            cVar = new c(strSubstring);
            map.put(strSubstring, cVar);
        }
        c cVar2 = cVar;
        if (iM93917l1 != -1 && iM93917l0 == 5 && C19606c0.m93828U(str, "CLEAN", false, 2, null)) {
            List<String> listM93878O0 = C19614g0.m93878O0(str.substring(iM93917l1 + 1), new char[]{' '}, false, 0, 6, null);
            cVar2.m85133l(true);
            cVar2.m85130i(null);
            cVar2.m85131j(listM93878O0);
            return;
        }
        if (iM93917l1 == -1 && iM93917l0 == 5 && C19606c0.m93828U(str, "DIRTY", false, 2, null)) {
            cVar2.m85130i(new b(cVar2));
        } else {
            if (iM93917l1 == -1 && iM93917l0 == 4 && C19606c0.m93828U(str, "READ", false, 2, null)) {
                return;
            }
            C18217d1.m88556a("unexpected journal line: ", str);
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final boolean m85100I0(c cVar) throws IOException {
        InterfaceC18233k interfaceC18233k;
        if (cVar.m85127f() > 0 && (interfaceC18233k = this.f88886m) != null) {
            interfaceC18233k.mo88620O("DIRTY");
            interfaceC18233k.writeByte(32);
            interfaceC18233k.mo88620O(cVar.m85125d());
            interfaceC18233k.writeByte(10);
            interfaceC18233k.flush();
        }
        if (cVar.m85127f() > 0 || cVar.m85123b() != null) {
            cVar.m85134m(true);
            return true;
        }
        int i10 = this.f88877d;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f88892s.m88780m(cVar.m85122a().get(i11));
            this.f88884k -= cVar.m85126e()[i11];
            cVar.m85126e()[i11] = 0;
        }
        this.f88885l++;
        InterfaceC18233k interfaceC18233k2 = this.f88886m;
        if (interfaceC18233k2 != null) {
            interfaceC18233k2.mo88620O("REMOVE");
            interfaceC18233k2.writeByte(32);
            interfaceC18233k2.mo88620O(cVar.m85125d());
            interfaceC18233k2.writeByte(10);
            interfaceC18233k2.flush();
        }
        this.f88881h.remove(cVar.m85125d());
        if (m85111p0()) {
            m85112q0();
        }
        return true;
    }

    /* JADX INFO: renamed from: J0 */
    public final boolean m85101J0() throws IOException {
        for (c cVar : this.f88881h.values()) {
            if (!cVar.m85129h()) {
                m85100I0(cVar);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m85102c0() {
        if (this.f88889p) {
            C18248r0.m88772a("cache is closed");
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.f88883j) {
            try {
                if (this.f88888o && !this.f88889p) {
                    for (c cVar : (c[]) this.f88881h.values().toArray(new c[0])) {
                        b bVarM85123b = cVar.m85123b();
                        if (bVarM85123b != null) {
                            bVarM85123b.m85118e();
                        }
                    }
                    m85105f1();
                    C20881o0.m98020d(this.f88882i, null, 1, null);
                    InterfaceC18233k interfaceC18233k = this.f88886m;
                    interfaceC18233k.getClass();
                    interfaceC18233k.close();
                    this.f88886m = null;
                    this.f88889p = true;
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    return;
                }
                this.f88889p = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m85103e0(b bVar, boolean z10) {
        synchronized (this.f88883j) {
            c cVarM85120g = bVar.m85120g();
            if (!C15526s.m79938b(cVarM85120g.m85123b(), bVar)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z10 || cVarM85120g.m85129h()) {
                int i10 = this.f88877d;
                for (int i11 = 0; i11 < i10; i11++) {
                    this.f88892s.m88780m(cVarM85120g.m85124c().get(i11));
                }
            } else {
                int i12 = this.f88877d;
                for (int i13 = 0; i13 < i12; i13++) {
                    if (bVar.m85121h()[i13] && !this.f88892s.m88774D(cVarM85120g.m85124c().get(i13))) {
                        bVar.m85114a();
                        return;
                    }
                }
                int i14 = this.f88877d;
                for (int i15 = 0; i15 < i14; i15++) {
                    C18238m0 c18238m0 = cVarM85120g.m85124c().get(i15);
                    C18238m0 c18238m1 = cVarM85120g.m85122a().get(i15);
                    boolean zM88774D = this.f88892s.m88774D(c18238m0);
                    e eVar = this.f88892s;
                    if (zM88774D) {
                        eVar.mo88545e(c18238m0, c18238m1);
                    } else {
                        C13888k.m73666b(eVar, cVarM85120g.m85122a().get(i15), false, 2, null);
                    }
                    long j10 = cVarM85120g.m85126e()[i15];
                    Long lM88769d = this.f88892s.m88775P(c18238m1).m88769d();
                    long jLongValue = lM88769d != null ? lM88769d.longValue() : 0L;
                    cVarM85120g.m85126e()[i15] = jLongValue;
                    this.f88884k = (this.f88884k - j10) + jLongValue;
                }
            }
            cVarM85120g.m85130i(null);
            if (cVarM85120g.m85129h()) {
                m85100I0(cVarM85120g);
                return;
            }
            this.f88885l++;
            InterfaceC18233k interfaceC18233k = this.f88886m;
            interfaceC18233k.getClass();
            if (z10 || cVarM85120g.m85128g()) {
                cVarM85120g.m85133l(true);
                interfaceC18233k.mo88620O("CLEAN");
                interfaceC18233k.writeByte(32);
                interfaceC18233k.mo88620O(cVarM85120g.m85125d());
                cVarM85120g.m85136o(interfaceC18233k);
                interfaceC18233k.writeByte(10);
            } else {
                this.f88881h.remove(cVarM85120g.m85125d());
                interfaceC18233k.mo88620O("REMOVE");
                interfaceC18233k.writeByte(32);
                interfaceC18233k.mo88620O(cVarM85120g.m85125d());
                interfaceC18233k.writeByte(10);
            }
            interfaceC18233k.flush();
            if (this.f88884k > this.f88875b || m85111p0()) {
                m85112q0();
            }
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m85104f0() throws IOException {
        close();
        C13888k.m73668d(this.f88892s, this.f88874a);
    }

    /* JADX INFO: renamed from: f1 */
    public final void m85105f1() {
        while (this.f88884k > this.f88875b) {
            if (!m85101J0()) {
                return;
            }
        }
        this.f88890q = false;
    }

    /* JADX INFO: renamed from: g1 */
    public final void m85106g1(String str) {
        if (f88873u.m93975g(str)) {
            return;
        }
        C17393b.m85081a("keys must match regex [a-z0-9_-]{1,120}: \"", str);
    }

    /* JADX INFO: renamed from: h0 */
    public final b m85107h0(String str) {
        synchronized (this.f88883j) {
            m85102c0();
            m85106g1(str);
            m85110o0();
            c cVar = this.f88881h.get(str);
            if ((cVar != null ? cVar.m85123b() : null) != null) {
                return null;
            }
            if (cVar != null && cVar.m85127f() != 0) {
                return null;
            }
            if (!this.f88890q && !this.f88891r) {
                InterfaceC18233k interfaceC18233k = this.f88886m;
                interfaceC18233k.getClass();
                interfaceC18233k.mo88620O("DIRTY");
                interfaceC18233k.writeByte(32);
                interfaceC18233k.mo88620O(str);
                interfaceC18233k.writeByte(10);
                interfaceC18233k.flush();
                if (this.f88887n) {
                    return null;
                }
                if (cVar == null) {
                    cVar = new c(str);
                    this.f88881h.put(str, cVar);
                }
                b bVar = new b(cVar);
                cVar.m85130i(bVar);
                return bVar;
            }
            m85112q0();
            return null;
        }
    }

    /* JADX INFO: renamed from: h1 */
    public final void m85108h1() {
        Throwable th2;
        synchronized (this.f88883j) {
            try {
                InterfaceC18233k interfaceC18233k = this.f88886m;
                if (interfaceC18233k != null) {
                    interfaceC18233k.close();
                }
                InterfaceC18233k interfaceC18233kM88560c = C18219e0.m88560c(this.f88892s.mo85139c0(this.f88879f, false));
                try {
                    interfaceC18233kM88560c.mo88620O("libcore.io.DiskLruCache").writeByte(10);
                    interfaceC18233kM88560c.mo88620O("1").writeByte(10);
                    interfaceC18233kM88560c.mo88661u0(this.f88876c).writeByte(10);
                    interfaceC18233kM88560c.mo88661u0(this.f88877d).writeByte(10);
                    interfaceC18233kM88560c.writeByte(10);
                    for (c cVar : this.f88881h.values()) {
                        if (cVar.m85123b() != null) {
                            interfaceC18233kM88560c.mo88620O("DIRTY");
                            interfaceC18233kM88560c.writeByte(32);
                            interfaceC18233kM88560c.mo88620O(cVar.m85125d());
                            interfaceC18233kM88560c.writeByte(10);
                        } else {
                            interfaceC18233kM88560c.mo88620O("CLEAN");
                            interfaceC18233kM88560c.writeByte(32);
                            interfaceC18233kM88560c.mo88620O(cVar.m85125d());
                            cVar.m85136o(interfaceC18233kM88560c);
                            interfaceC18233kM88560c.writeByte(10);
                        }
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    if (interfaceC18233kM88560c != null) {
                        try {
                            interfaceC18233kM88560c.close();
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    }
                    th2 = null;
                } catch (Throwable th4) {
                    if (interfaceC18233kM88560c != null) {
                        try {
                            interfaceC18233kM88560c.close();
                        } catch (Throwable th5) {
                            C20220e.m95598a(th4, th5);
                        }
                    }
                    th2 = th4;
                }
                if (th2 != null) {
                    throw th2;
                }
                boolean zM88774D = this.f88892s.m88774D(this.f88878e);
                e eVar = this.f88892s;
                if (zM88774D) {
                    eVar.mo88545e(this.f88878e, this.f88880g);
                    this.f88892s.mo88545e(this.f88879f, this.f88878e);
                    this.f88892s.m88780m(this.f88880g);
                } else {
                    eVar.mo88545e(this.f88879f, this.f88878e);
                }
                this.f88886m = m85113x0();
                this.f88885l = 0;
                this.f88887n = false;
                this.f88891r = false;
                C20221e0 c20221e1 = C20221e0.f100007a;
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final d m85109i0(String str) {
        d dVarM85135n;
        synchronized (this.f88883j) {
            m85102c0();
            m85106g1(str);
            m85110o0();
            c cVar = this.f88881h.get(str);
            if (cVar != null && (dVarM85135n = cVar.m85135n()) != null) {
                this.f88885l++;
                InterfaceC18233k interfaceC18233k = this.f88886m;
                interfaceC18233k.getClass();
                interfaceC18233k.mo88620O("READ");
                interfaceC18233k.writeByte(32);
                interfaceC18233k.mo88620O(str);
                interfaceC18233k.writeByte(10);
                interfaceC18233k.flush();
                if (m85111p0()) {
                    m85112q0();
                }
                return dVarM85135n;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m85110o0() {
        synchronized (this.f88883j) {
            try {
                if (this.f88888o) {
                    return;
                }
                this.f88892s.m88780m(this.f88879f);
                if (this.f88892s.m88774D(this.f88880g)) {
                    boolean zM88774D = this.f88892s.m88774D(this.f88878e);
                    e eVar = this.f88892s;
                    if (zM88774D) {
                        eVar.m88780m(this.f88880g);
                    } else {
                        eVar.mo88545e(this.f88880g, this.f88878e);
                    }
                }
                if (this.f88892s.m88774D(this.f88878e)) {
                    try {
                        m85098E0();
                        m85097A0();
                        this.f88888o = true;
                        return;
                    } catch (IOException unused) {
                        try {
                            m85104f0();
                            this.f88889p = false;
                            m85108h1();
                            this.f88888o = true;
                            C20221e0 c20221e0 = C20221e0.f100007a;
                        } catch (Throwable th2) {
                            this.f88889p = false;
                            throw th2;
                        }
                    }
                }
                m85108h1();
                this.f88888o = true;
                C20221e0 c20221e1 = C20221e0.f100007a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m85111p0() {
        return this.f88885l >= 2000;
    }

    /* JADX INFO: renamed from: q0 */
    public final void m85112q0() {
        C20852i.m97865d(this.f88882i, null, null, new f(null), 3, null);
    }

    /* JADX INFO: renamed from: x0 */
    public final InterfaceC18233k m85113x0() {
        return C18219e0.m88560c(new C17396e(this.f88892s.m88777c(this.f88878e), new InterfaceC16567l() { // from class: p6.c
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C17395d.m85088c(this.f88871a, (IOException) obj);
            }
        }));
    }

    /* JADX INFO: renamed from: p6.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
