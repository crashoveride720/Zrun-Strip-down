package p510o8;

import p365h9.C14196k;
import p390i9.AbstractC14575c;
import p390i9.C14573a;
import p630t1.InterfaceC18591e;

/* JADX INFO: renamed from: o8.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C16722u<Z> implements InterfaceC16723v<Z>, C14573a.f {

    /* JADX INFO: renamed from: e */
    public static final InterfaceC18591e<C16722u<?>> f86878e = C14573a.m75872d(20, new a());

    /* JADX INFO: renamed from: a */
    public final AbstractC14575c f86879a = AbstractC14575c.m75887a();

    /* JADX INFO: renamed from: b */
    public InterfaceC16723v<Z> f86880b;

    /* JADX INFO: renamed from: c */
    public boolean f86881c;

    /* JADX INFO: renamed from: d */
    public boolean f86882d;

    /* JADX INFO: renamed from: o8.u$a */
    public class a implements C14573a.d<C16722u<?>> {
        @Override // p390i9.C14573a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C16722u<?> create() {
            return new C16722u<>();
        }
    }

    /* JADX INFO: renamed from: e */
    public static <Z> C16722u<Z> m83727e(InterfaceC16723v<Z> interfaceC16723v) {
        C16722u<Z> c16722u = (C16722u) C14196k.m74656d(f86878e.mo75879b());
        c16722u.m83729b(interfaceC16723v);
        return c16722u;
    }

    /* JADX INFO: renamed from: f */
    private void m83728f() {
        this.f86880b = null;
        f86878e.mo75878a(this);
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: a */
    public synchronized void mo83702a() {
        this.f86879a.mo75889c();
        this.f86882d = true;
        if (!this.f86881c) {
            this.f86880b.mo83702a();
            m83728f();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m83729b(InterfaceC16723v<Z> interfaceC16723v) {
        this.f86882d = false;
        this.f86881c = true;
        this.f86880b = interfaceC16723v;
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: c */
    public Class<Z> mo83704c() {
        return this.f86880b.mo83704c();
    }

    @Override // p390i9.C14573a.f
    /* JADX INFO: renamed from: d */
    public AbstractC14575c mo75880d() {
        return this.f86879a;
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m83730g() {
        this.f86879a.mo75889c();
        if (!this.f86881c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f86881c = false;
        if (this.f86882d) {
            mo83702a();
        }
    }

    @Override // p510o8.InterfaceC16723v
    public Z get() {
        return this.f86880b.get();
    }

    @Override // p510o8.InterfaceC16723v
    public int getSize() {
        return this.f86880b.getSize();
    }
}
