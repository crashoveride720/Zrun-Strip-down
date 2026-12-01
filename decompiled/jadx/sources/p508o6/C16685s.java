package p508o6;

import p348g7.C13882f0;
import p614rp.AbstractC18249s;
import p614rp.C18219e0;
import p614rp.C18238m0;
import p614rp.C18248r0;
import p614rp.InterfaceC18235l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: o6.s */
/* JADX INFO: loaded from: classes.dex */
public final class C16685s implements InterfaceC16686t {

    /* JADX INFO: renamed from: a */
    public final C18238m0 f86622a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18249s f86623b;

    /* JADX INFO: renamed from: c */
    public final String f86624c;

    /* JADX INFO: renamed from: d */
    public final AutoCloseable f86625d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC16686t.a f86626e;

    /* JADX INFO: renamed from: f */
    public final Object f86627f = new Object();

    /* JADX INFO: renamed from: g */
    public boolean f86628g;

    /* JADX INFO: renamed from: h */
    public InterfaceC18235l f86629h;

    public C16685s(C18238m0 c18238m0, AbstractC18249s abstractC18249s, String str, AutoCloseable autoCloseable, InterfaceC16686t.a aVar) {
        this.f86622a = c18238m0;
        this.f86623b = abstractC18249s;
        this.f86624c = str;
        this.f86625d = autoCloseable;
        this.f86626e = aVar;
    }

    @Override // p508o6.InterfaceC16686t
    /* JADX INFO: renamed from: T0 */
    public C18238m0 mo83529T0() {
        C18238m0 c18238m0;
        synchronized (this.f86627f) {
            m83530g();
            c18238m0 = this.f86622a;
        }
        return c18238m0;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.f86627f) {
            try {
                this.f86628g = true;
                InterfaceC18235l interfaceC18235l = this.f86629h;
                if (interfaceC18235l != null) {
                    C13882f0.m73637f(interfaceC18235l);
                }
                AutoCloseable autoCloseable = this.f86625d;
                if (autoCloseable != null) {
                    C13882f0.m73638g(autoCloseable);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m83530g() {
        if (this.f86628g) {
            C18248r0.m88772a("closed");
        }
    }

    @Override // p508o6.InterfaceC16686t
    public AbstractC18249s getFileSystem() {
        return this.f86623b;
    }

    /* JADX INFO: renamed from: j */
    public final String m83531j() {
        return this.f86624c;
    }

    @Override // p508o6.InterfaceC16686t
    /* JADX INFO: renamed from: m1 */
    public C18238m0 mo83532m1() {
        return mo83529T0();
    }

    @Override // p508o6.InterfaceC16686t
    /* JADX INFO: renamed from: r */
    public InterfaceC16686t.a mo83533r() {
        return this.f86626e;
    }

    @Override // p508o6.InterfaceC16686t
    public InterfaceC18235l source() {
        synchronized (this.f86627f) {
            m83530g();
            InterfaceC18235l interfaceC18235l = this.f86629h;
            if (interfaceC18235l != null) {
                return interfaceC18235l;
            }
            InterfaceC18235l interfaceC18235lM88561d = C18219e0.m88561d(getFileSystem().mo88546e0(this.f86622a));
            this.f86629h = interfaceC18235lM88561d;
            return interfaceC18235lM88561d;
        }
    }
}
