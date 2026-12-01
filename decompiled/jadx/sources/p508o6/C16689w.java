package p508o6;

import p348g7.C13882f0;
import p348g7.C13888k;
import p614rp.AbstractC18249s;
import p614rp.C18219e0;
import p614rp.C18238m0;
import p614rp.C18248r0;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18235l;
import p739xn.C20220e;
import p739xn.C20221e0;

/* JADX INFO: renamed from: o6.w */
/* JADX INFO: loaded from: classes.dex */
public final class C16689w implements InterfaceC16686t {

    /* JADX INFO: renamed from: a */
    public final AbstractC18249s f86633a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16686t.a f86634b;

    /* JADX INFO: renamed from: c */
    public final Object f86635c = new Object();

    /* JADX INFO: renamed from: d */
    public boolean f86636d;

    /* JADX INFO: renamed from: e */
    public InterfaceC18235l f86637e;

    /* JADX INFO: renamed from: f */
    public C18238m0 f86638f;

    public C16689w(InterfaceC18235l interfaceC18235l, AbstractC18249s abstractC18249s, InterfaceC16686t.a aVar) {
        this.f86633a = abstractC18249s;
        this.f86634b = aVar;
        this.f86637e = interfaceC18235l;
    }

    /* JADX INFO: renamed from: g */
    private final void m83540g() {
        if (this.f86636d) {
            C18248r0.m88772a("closed");
        }
    }

    @Override // p508o6.InterfaceC16686t
    /* JADX INFO: renamed from: T0 */
    public C18238m0 mo83529T0() {
        Throwable th2;
        synchronized (this.f86635c) {
            try {
                m83540g();
                C18238m0 c18238m0 = this.f86638f;
                if (c18238m0 != null) {
                    return c18238m0;
                }
                C18238m0 c18238m0M73667c = C13888k.m73667c(getFileSystem());
                InterfaceC18233k interfaceC18233kM88560c = C18219e0.m88560c(getFileSystem().mo85139c0(c18238m0M73667c, false));
                try {
                    InterfaceC18235l interfaceC18235l = this.f86637e;
                    interfaceC18235l.getClass();
                    interfaceC18233kM88560c.mo88658r0(interfaceC18235l);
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
                this.f86637e = null;
                this.f86638f = c18238m0M73667c;
                return c18238m0M73667c;
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.f86635c) {
            try {
                this.f86636d = true;
                InterfaceC18235l interfaceC18235l = this.f86637e;
                if (interfaceC18235l != null) {
                    C13882f0.m73637f(interfaceC18235l);
                }
                C18238m0 c18238m0 = this.f86638f;
                if (c18238m0 != null) {
                    getFileSystem().m88780m(c18238m0);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p508o6.InterfaceC16686t
    public AbstractC18249s getFileSystem() {
        return this.f86633a;
    }

    @Override // p508o6.InterfaceC16686t
    /* JADX INFO: renamed from: m1 */
    public C18238m0 mo83532m1() {
        C18238m0 c18238m0;
        synchronized (this.f86635c) {
            m83540g();
            c18238m0 = this.f86638f;
        }
        return c18238m0;
    }

    @Override // p508o6.InterfaceC16686t
    /* JADX INFO: renamed from: r */
    public InterfaceC16686t.a mo83533r() {
        return this.f86634b;
    }

    @Override // p508o6.InterfaceC16686t
    public InterfaceC18235l source() {
        synchronized (this.f86635c) {
            m83540g();
            InterfaceC18235l interfaceC18235l = this.f86637e;
            if (interfaceC18235l != null) {
                return interfaceC18235l;
            }
            AbstractC18249s fileSystem = getFileSystem();
            C18238m0 c18238m0 = this.f86638f;
            c18238m0.getClass();
            InterfaceC18235l interfaceC18235lM88561d = C18219e0.m88561d(fileSystem.mo88546e0(c18238m0));
            this.f86637e = interfaceC18235lM88561d;
            return interfaceC18235lM88561d;
        }
    }
}
