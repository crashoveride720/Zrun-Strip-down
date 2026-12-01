package p780zc;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import p456ld.C15678a;
import p456ld.C15703m0;
import p701wb.AbstractC19693h;
import p755yc.AbstractC20618k;
import p755yc.C20615h;
import p755yc.C20617j;
import p755yc.InterfaceC20613f;
import p755yc.InterfaceC20614g;

/* JADX INFO: renamed from: zc.e */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC21131e implements InterfaceC20614g {

    /* JADX INFO: renamed from: a */
    public final ArrayDeque<b> f102753a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b */
    public final ArrayDeque<AbstractC20618k> f102754b;

    /* JADX INFO: renamed from: c */
    public final PriorityQueue<b> f102755c;

    /* JADX INFO: renamed from: d */
    public b f102756d;

    /* JADX INFO: renamed from: e */
    public long f102757e;

    /* JADX INFO: renamed from: f */
    public long f102758f;

    /* JADX INFO: renamed from: zc.e$b */
    public static final class b extends C20617j implements Comparable<b> {

        /* JADX INFO: renamed from: j */
        public long f102759j;

        public b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (m94174n() != bVar.m94174n()) {
                return m94174n() ? 1 : -1;
            }
            long j10 = this.f98373e - bVar.f98373e;
            if (j10 == 0) {
                j10 = this.f102759j - bVar.f102759j;
                if (j10 == 0) {
                    return 0;
                }
            }
            return j10 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: renamed from: zc.e$c */
    public static final class c extends AbstractC20618k {

        /* JADX INFO: renamed from: f */
        public AbstractC19693h.a<c> f102760f;

        public c(AbstractC19693h.a<c> aVar) {
            this.f102760f = aVar;
        }

        @Override // p701wb.AbstractC19693h
        /* JADX INFO: renamed from: r */
        public final void mo94194r() {
            this.f102760f.mo94195a(this);
        }
    }

    public AbstractC21131e() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f102753a.add(new b());
        }
        this.f102754b = new ArrayDeque<>();
        for (int i11 = 0; i11 < 2; i11++) {
            this.f102754b.add(new c(new AbstractC19693h.a() { // from class: zc.d
                @Override // p701wb.AbstractC19693h.a
                /* JADX INFO: renamed from: a */
                public final void mo94195a(AbstractC19693h abstractC19693h) {
                    this.f102752a.m98772n((AbstractC21131e.c) abstractC19693h);
                }
            }));
        }
        this.f102755c = new PriorityQueue<>();
    }

    @Override // p755yc.InterfaceC20614g
    /* JADX INFO: renamed from: b */
    public void mo97182b(long j10) {
        this.f102757e = j10;
    }

    /* JADX INFO: renamed from: e */
    public abstract InterfaceC20613f mo98706e();

    /* JADX INFO: renamed from: f */
    public abstract void mo98707f(C20617j c20617j);

    @Override // p701wb.InterfaceC19689d
    public void flush() {
        this.f102758f = 0L;
        this.f102757e = 0L;
        while (!this.f102755c.isEmpty()) {
            m98771m((b) C15703m0.m80634j(this.f102755c.poll()));
        }
        b bVar = this.f102756d;
        if (bVar != null) {
            m98771m(bVar);
            this.f102756d = null;
        }
    }

    @Override // p701wb.InterfaceC19689d
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C20617j mo94184d() throws C20615h {
        C15678a.m80394f(this.f102756d == null);
        if (this.f102753a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.f102753a.pollFirst();
        this.f102756d = bVarPollFirst;
        return bVarPollFirst;
    }

    @Override // p701wb.InterfaceC19689d
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC20618k mo94182a() throws C20615h {
        if (this.f102754b.isEmpty()) {
            return null;
        }
        while (!this.f102755c.isEmpty() && ((b) C15703m0.m80634j(this.f102755c.peek())).f98373e <= this.f102757e) {
            b bVar = (b) C15703m0.m80634j(this.f102755c.poll());
            if (bVar.m94174n()) {
                AbstractC20618k abstractC20618k = (AbstractC20618k) C15703m0.m80634j(this.f102754b.pollFirst());
                abstractC20618k.m94169e(4);
                m98771m(bVar);
                return abstractC20618k;
            }
            mo98707f(bVar);
            if (mo98710k()) {
                InterfaceC20613f interfaceC20613fMo98706e = mo98706e();
                AbstractC20618k abstractC20618k2 = (AbstractC20618k) C15703m0.m80634j(this.f102754b.pollFirst());
                abstractC20618k2.m97193s(bVar.f98373e, interfaceC20613fMo98706e, Long.MAX_VALUE);
                m98771m(bVar);
                return abstractC20618k2;
            }
            m98771m(bVar);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC20618k m98769i() {
        return this.f102754b.pollFirst();
    }

    /* JADX INFO: renamed from: j */
    public final long m98770j() {
        return this.f102757e;
    }

    /* JADX INFO: renamed from: k */
    public abstract boolean mo98710k();

    @Override // p701wb.InterfaceC19689d
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo94183c(C20617j c20617j) throws C20615h {
        C15678a.m80389a(c20617j == this.f102756d);
        b bVar = (b) c20617j;
        if (bVar.m94173m()) {
            m98771m(bVar);
        } else {
            long j10 = this.f102758f;
            this.f102758f = 1 + j10;
            bVar.f102759j = j10;
            this.f102755c.add(bVar);
        }
        this.f102756d = null;
    }

    /* JADX INFO: renamed from: m */
    public final void m98771m(b bVar) {
        bVar.mo76911f();
        this.f102753a.add(bVar);
    }

    /* JADX INFO: renamed from: n */
    public void m98772n(AbstractC20618k abstractC20618k) {
        abstractC20618k.mo76911f();
        this.f102754b.add(abstractC20618k);
    }

    @Override // p701wb.InterfaceC19689d
    public void release() {
    }
}
