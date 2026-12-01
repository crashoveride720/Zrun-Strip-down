package p593r2;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kg.AbstractC15407z;
import p631t2.C18598a;

/* JADX INFO: renamed from: r2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C17978f {

    /* JADX INFO: renamed from: a */
    public final AbstractC15407z<InterfaceC17979g> f92259a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC17979g> f92260b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public ByteBuffer[] f92261c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d */
    public InterfaceC17979g.a f92262d;

    /* JADX INFO: renamed from: e */
    public InterfaceC17979g.a f92263e;

    /* JADX INFO: renamed from: f */
    public boolean f92264f;

    public C17978f(AbstractC15407z<InterfaceC17979g> abstractC15407z) {
        this.f92259a = abstractC15407z;
        InterfaceC17979g.a aVar = InterfaceC17979g.a.f92266e;
        this.f92262d = aVar;
        this.f92263e = aVar;
        this.f92264f = false;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC17979g.a m87654a(InterfaceC17979g.a aVar) throws InterfaceC17979g.b {
        if (aVar.equals(InterfaceC17979g.a.f92266e)) {
            throw new InterfaceC17979g.b(aVar);
        }
        for (int i10 = 0; i10 < this.f92259a.size(); i10++) {
            InterfaceC17979g interfaceC17979g = this.f92259a.get(i10);
            InterfaceC17979g.a aVarMo87666f = interfaceC17979g.mo87666f(aVar);
            if (interfaceC17979g.isActive()) {
                C18598a.m90018g(!aVarMo87666f.equals(InterfaceC17979g.a.f92266e));
                aVar = aVarMo87666f;
            }
        }
        this.f92263e = aVar;
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public void m87655b() {
        this.f92260b.clear();
        this.f92262d = this.f92263e;
        this.f92264f = false;
        for (int i10 = 0; i10 < this.f92259a.size(); i10++) {
            InterfaceC17979g interfaceC17979g = this.f92259a.get(i10);
            interfaceC17979g.flush();
            if (interfaceC17979g.isActive()) {
                this.f92260b.add(interfaceC17979g);
            }
        }
        this.f92261c = new ByteBuffer[this.f92260b.size()];
        for (int i11 = 0; i11 <= m87656c(); i11++) {
            this.f92261c[i11] = this.f92260b.get(i11).mo384b();
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m87656c() {
        return this.f92261c.length - 1;
    }

    /* JADX INFO: renamed from: d */
    public ByteBuffer m87657d() {
        if (!m87660g()) {
            return InterfaceC17979g.f92265a;
        }
        ByteBuffer byteBuffer = this.f92261c[m87656c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        m87661h(InterfaceC17979g.f92265a);
        return this.f92261c[m87656c()];
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC17979g.a m87658e() {
        return this.f92262d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17978f)) {
            return false;
        }
        C17978f c17978f = (C17978f) obj;
        if (this.f92259a.size() != c17978f.f92259a.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f92259a.size(); i10++) {
            if (this.f92259a.get(i10) != c17978f.f92259a.get(i10)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m87659f() {
        return this.f92264f && this.f92260b.get(m87656c()).mo383a() && !this.f92261c[m87656c()].hasRemaining();
    }

    /* JADX INFO: renamed from: g */
    public boolean m87660g() {
        return !this.f92260b.isEmpty();
    }

    /* JADX INFO: renamed from: h */
    public final void m87661h(ByteBuffer byteBuffer) {
        boolean z10;
        for (boolean z11 = true; z11; z11 = z10) {
            z10 = false;
            for (int i10 = 0; i10 <= m87656c(); i10++) {
                if (!this.f92261c[i10].hasRemaining()) {
                    InterfaceC17979g interfaceC17979g = this.f92260b.get(i10);
                    if (!interfaceC17979g.mo383a()) {
                        ByteBuffer byteBuffer2 = i10 > 0 ? this.f92261c[i10 - 1] : byteBuffer.hasRemaining() ? byteBuffer : InterfaceC17979g.f92265a;
                        long jRemaining = byteBuffer2.remaining();
                        interfaceC17979g.mo330c(byteBuffer2);
                        this.f92261c[i10] = interfaceC17979g.mo384b();
                        z10 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f92261c[i10].hasRemaining();
                    } else if (!this.f92261c[i10].hasRemaining() && i10 < m87656c()) {
                        this.f92260b.get(i10 + 1).mo87665d();
                    }
                }
            }
        }
    }

    public int hashCode() {
        return this.f92259a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public void m87662i() {
        if (!m87660g() || this.f92264f) {
            return;
        }
        this.f92264f = true;
        this.f92260b.get(0).mo87665d();
    }

    /* JADX INFO: renamed from: j */
    public void m87663j(ByteBuffer byteBuffer) {
        if (!m87660g() || this.f92264f) {
            return;
        }
        m87661h(byteBuffer);
    }

    /* JADX INFO: renamed from: k */
    public void m87664k() {
        for (int i10 = 0; i10 < this.f92259a.size(); i10++) {
            InterfaceC17979g interfaceC17979g = this.f92259a.get(i10);
            interfaceC17979g.flush();
            interfaceC17979g.reset();
        }
        this.f92261c = new ByteBuffer[0];
        InterfaceC17979g.a aVar = InterfaceC17979g.a.f92266e;
        this.f92262d = aVar;
        this.f92263e = aVar;
        this.f92264f = false;
    }
}
