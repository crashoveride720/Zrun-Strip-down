package p553p6;

import bo.InterfaceC2018i;
import kotlin.jvm.internal.C15509j;
import p614rp.AbstractC18249s;
import p614rp.C18238m0;
import p614rp.C18241o;

/* JADX INFO: renamed from: p6.f */
/* JADX INFO: loaded from: classes.dex */
public final class C17397f implements InterfaceC17392a {

    /* JADX INFO: renamed from: e */
    public static final a f88914e = new a(null);

    /* JADX INFO: renamed from: a */
    public final long f88915a;

    /* JADX INFO: renamed from: b */
    public final C18238m0 f88916b;

    /* JADX INFO: renamed from: c */
    public final AbstractC18249s f88917c;

    /* JADX INFO: renamed from: d */
    public final C17395d f88918d;

    /* JADX INFO: renamed from: p6.f$b */
    public static final class b implements InterfaceC17392a.b {

        /* JADX INFO: renamed from: a */
        public final C17395d.b f88919a;

        public b(C17395d.b bVar) {
            this.f88919a = bVar;
        }

        @Override // p553p6.InterfaceC17392a.b
        public void abort() {
            this.f88919a.m85114a();
        }

        @Override // p553p6.InterfaceC17392a.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c mo85077a() {
            C17395d.d dVarM85116c = this.f88919a.m85116c();
            if (dVarM85116c != null) {
                return new c(dVarM85116c);
            }
            return null;
        }

        @Override // p553p6.InterfaceC17392a.b
        public C18238m0 getData() {
            return this.f88919a.m85119f(1);
        }

        @Override // p553p6.InterfaceC17392a.b
        /* JADX INFO: renamed from: r */
        public C18238m0 mo85078r() {
            return this.f88919a.m85119f(0);
        }
    }

    /* JADX INFO: renamed from: p6.f$c */
    public static final class c implements InterfaceC17392a.c {

        /* JADX INFO: renamed from: a */
        public final C17395d.d f88920a;

        public c(C17395d.d dVar) {
            this.f88920a = dVar;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            this.f88920a.close();
        }

        @Override // p553p6.InterfaceC17392a.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b mo85079R0() {
            C17395d.b bVarM85137g = this.f88920a.m85137g();
            if (bVarM85137g != null) {
                return new b(bVarM85137g);
            }
            return null;
        }

        @Override // p553p6.InterfaceC17392a.c
        public C18238m0 getData() {
            return this.f88920a.m85138j(1);
        }

        @Override // p553p6.InterfaceC17392a.c
        /* JADX INFO: renamed from: r */
        public C18238m0 mo85080r() {
            return this.f88920a.m85138j(0);
        }
    }

    public C17397f(long j10, C18238m0 c18238m0, AbstractC18249s abstractC18249s, InterfaceC2018i interfaceC2018i) {
        this.f88915a = j10;
        this.f88916b = c18238m0;
        this.f88917c = abstractC18249s;
        this.f88918d = new C17395d(getFileSystem(), m85140c(), interfaceC2018i, m85141d(), 3, 2);
    }

    @Override // p553p6.InterfaceC17392a
    /* JADX INFO: renamed from: a */
    public InterfaceC17392a.b mo85073a(String str) {
        C17395d.b bVarM85107h0 = this.f88918d.m85107h0(m85142e(str));
        if (bVarM85107h0 != null) {
            return new b(bVarM85107h0);
        }
        return null;
    }

    @Override // p553p6.InterfaceC17392a
    /* JADX INFO: renamed from: b */
    public InterfaceC17392a.c mo85074b(String str) {
        C17395d.d dVarM85109i0 = this.f88918d.m85109i0(m85142e(str));
        if (dVarM85109i0 != null) {
            return new c(dVarM85109i0);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public C18238m0 m85140c() {
        return this.f88916b;
    }

    /* JADX INFO: renamed from: d */
    public long m85141d() {
        return this.f88915a;
    }

    /* JADX INFO: renamed from: e */
    public final String m85142e(String str) {
        return C18241o.f93358d.m88748d(str).m88718E().mo88735n();
    }

    @Override // p553p6.InterfaceC17392a
    public AbstractC18249s getFileSystem() {
        return this.f88917c;
    }

    /* JADX INFO: renamed from: p6.f$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
