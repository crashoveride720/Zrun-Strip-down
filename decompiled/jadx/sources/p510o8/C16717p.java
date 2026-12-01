package p510o8;

import p365h9.C14196k;
import p477m8.InterfaceC15924f;

/* JADX INFO: renamed from: o8.p */
/* JADX INFO: loaded from: classes3.dex */
public class C16717p<Z> implements InterfaceC16723v<Z> {

    /* JADX INFO: renamed from: a */
    public final boolean f86856a;

    /* JADX INFO: renamed from: b */
    public final boolean f86857b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16723v<Z> f86858c;

    /* JADX INFO: renamed from: d */
    public final a f86859d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC15924f f86860e;

    /* JADX INFO: renamed from: f */
    public int f86861f;

    /* JADX INFO: renamed from: g */
    public boolean f86862g;

    /* JADX INFO: renamed from: o8.p$a */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo83665c(InterfaceC15924f interfaceC15924f, C16717p<?> c16717p);
    }

    public C16717p(InterfaceC16723v<Z> interfaceC16723v, boolean z10, boolean z11, InterfaceC15924f interfaceC15924f, a aVar) {
        this.f86858c = (InterfaceC16723v) C14196k.m74656d(interfaceC16723v);
        this.f86856a = z10;
        this.f86857b = z11;
        this.f86860e = interfaceC15924f;
        this.f86859d = (a) C14196k.m74656d(aVar);
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: a */
    public synchronized void mo83702a() {
        if (this.f86861f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f86862g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f86862g = true;
        if (this.f86857b) {
            this.f86858c.mo83702a();
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m83703b() {
        if (this.f86862g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f86861f++;
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: c */
    public Class<Z> mo83704c() {
        return this.f86858c.mo83704c();
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC16723v<Z> m83705d() {
        return this.f86858c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m83706e() {
        return this.f86856a;
    }

    /* JADX INFO: renamed from: f */
    public void m83707f() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f86861f;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i11 = i10 - 1;
            this.f86861f = i11;
            if (i11 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            this.f86859d.mo83665c(this.f86860e, this);
        }
    }

    @Override // p510o8.InterfaceC16723v
    public Z get() {
        return this.f86858c.get();
    }

    @Override // p510o8.InterfaceC16723v
    public int getSize() {
        return this.f86858c.getSize();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f86856a + ", listener=" + this.f86859d + ", key=" + this.f86860e + ", acquired=" + this.f86861f + ", isRecycled=" + this.f86862g + ", resource=" + this.f86858c + '}';
    }
}
