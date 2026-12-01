package p429k4;

import java.util.ArrayDeque;
import p405j4.AbstractC14751q;
import p405j4.C14747m;
import p405j4.C14750p;
import p405j4.InterfaceC14745k;
import p405j4.InterfaceC14746l;
import p631t2.C18598a;
import p631t2.C18643w0;
import p692w2.AbstractC19653g;

/* JADX INFO: renamed from: k4.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC15234e implements InterfaceC14746l {

    /* JADX INFO: renamed from: a */
    public final ArrayDeque<b> f82357a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b */
    public final ArrayDeque<AbstractC14751q> f82358b;

    /* JADX INFO: renamed from: c */
    public final ArrayDeque<b> f82359c;

    /* JADX INFO: renamed from: d */
    public b f82360d;

    /* JADX INFO: renamed from: e */
    public long f82361e;

    /* JADX INFO: renamed from: f */
    public long f82362f;

    /* JADX INFO: renamed from: g */
    public long f82363g;

    /* JADX INFO: renamed from: k4.e$b */
    public static final class b extends C14750p implements Comparable<b> {

        /* JADX INFO: renamed from: k */
        public long f82364k;

        public b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (m94044l() != bVar.m94044l()) {
                return m94044l() ? 1 : -1;
            }
            long j10 = this.f98247f - bVar.f98247f;
            if (j10 == 0) {
                j10 = this.f82364k - bVar.f82364k;
                if (j10 == 0) {
                    return 0;
                }
            }
            return j10 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: renamed from: k4.e$c */
    public static final class c extends AbstractC14751q {

        /* JADX INFO: renamed from: g */
        public AbstractC19653g.a<c> f82365g;

        public c(AbstractC19653g.a<c> aVar) {
            this.f82365g = aVar;
        }

        @Override // p692w2.AbstractC19653g
        /* JADX INFO: renamed from: s */
        public final void mo9040s() {
            this.f82365g.mo78861a(this);
        }
    }

    public AbstractC15234e() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f82357a.add(new b());
        }
        this.f82358b = new ArrayDeque<>();
        for (int i11 = 0; i11 < 2; i11++) {
            this.f82358b.add(new c(new AbstractC19653g.a() { // from class: k4.d
                @Override // p692w2.AbstractC19653g.a
                /* JADX INFO: renamed from: a */
                public final void mo78861a(AbstractC19653g abstractC19653g) {
                    this.f82356a.m78868p((AbstractC15234e.c) abstractC19653g);
                }
            }));
        }
        this.f82359c = new ArrayDeque<>();
        this.f82363g = -9223372036854775807L;
    }

    @Override // p405j4.InterfaceC14746l
    /* JADX INFO: renamed from: b */
    public void mo76478b(long j10) {
        this.f82361e = j10;
    }

    @Override // p692w2.InterfaceC19650d
    /* JADX INFO: renamed from: f */
    public final void mo78864f(long j10) {
        this.f82363g = j10;
    }

    @Override // p692w2.InterfaceC19650d
    public void flush() {
        this.f82362f = 0L;
        this.f82361e = 0L;
        while (!this.f82359c.isEmpty()) {
            m78867o((b) C18643w0.m90423h(this.f82359c.poll()));
        }
        b bVar = this.f82360d;
        if (bVar != null) {
            m78867o(bVar);
            this.f82360d = null;
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract InterfaceC14745k mo78799g();

    /* JADX INFO: renamed from: h */
    public abstract void mo78800h(C14750p c14750p);

    @Override // p692w2.InterfaceC19650d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public C14750p mo78863d() throws C14747m {
        C18598a.m90018g(this.f82360d == null);
        if (this.f82357a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.f82357a.pollFirst();
        this.f82360d = bVarPollFirst;
        return bVarPollFirst;
    }

    @Override // p692w2.InterfaceC19650d, p041c3.InterfaceC2102b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public AbstractC14751q mo9033a() throws C14747m {
        if (this.f82358b.isEmpty()) {
            return null;
        }
        while (!this.f82359c.isEmpty() && ((b) C18643w0.m90423h(this.f82359c.peek())).f98247f <= this.f82361e) {
            b bVar = (b) C18643w0.m90423h(this.f82359c.poll());
            if (bVar.m94044l()) {
                AbstractC14751q abstractC14751q = (AbstractC14751q) C18643w0.m90423h(this.f82358b.pollFirst());
                abstractC14751q.m94041e(4);
                m78867o(bVar);
                return abstractC14751q;
            }
            mo78800h(bVar);
            if (mo78803m()) {
                InterfaceC14745k interfaceC14745kMo78799g = mo78799g();
                AbstractC14751q abstractC14751q2 = (AbstractC14751q) C18643w0.m90423h(this.f82358b.pollFirst());
                abstractC14751q2.m76490t(bVar.f98247f, interfaceC14745kMo78799g, Long.MAX_VALUE);
                m78867o(bVar);
                return abstractC14751q2;
            }
            m78867o(bVar);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final AbstractC14751q m78865k() {
        return this.f82358b.pollFirst();
    }

    /* JADX INFO: renamed from: l */
    public final long m78866l() {
        return this.f82361e;
    }

    /* JADX INFO: renamed from: m */
    public abstract boolean mo78803m();

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    @Override // p692w2.InterfaceC19650d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo78862c(C14750p c14750p) throws C14747m {
        C18598a.m90012a(c14750p == this.f82360d);
        b bVar = (b) c14750p;
        if (bVar.m94044l()) {
            long j10 = this.f82362f;
            this.f82362f = 1 + j10;
            bVar.f82364k = j10;
            this.f82359c.add(bVar);
        } else {
            long j11 = bVar.f98247f;
            if (j11 != Long.MIN_VALUE) {
                long j12 = this.f82363g;
                if (j12 == -9223372036854775807L || j11 >= j12) {
                    long j13 = this.f82362f;
                    this.f82362f = 1 + j13;
                    bVar.f82364k = j13;
                    this.f82359c.add(bVar);
                } else {
                    m78867o(bVar);
                }
            } else {
                long j14 = this.f82362f;
                this.f82362f = 1 + j14;
                bVar.f82364k = j14;
                this.f82359c.add(bVar);
            }
        }
        this.f82360d = null;
    }

    /* JADX INFO: renamed from: o */
    public final void m78867o(b bVar) {
        bVar.mo9047f();
        this.f82357a.add(bVar);
    }

    /* JADX INFO: renamed from: p */
    public void m78868p(AbstractC14751q abstractC14751q) {
        abstractC14751q.mo9047f();
        this.f82358b.add(abstractC14751q);
    }

    @Override // p692w2.InterfaceC19650d
    public void release() {
    }
}
