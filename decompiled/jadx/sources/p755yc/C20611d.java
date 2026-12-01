package p755yc;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import kg.AbstractC15407z;
import p456ld.C15678a;

/* JADX INFO: renamed from: yc.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C20611d implements InterfaceC20614g {

    /* JADX INFO: renamed from: a */
    public final C20610c f101424a = new C20610c();

    /* JADX INFO: renamed from: b */
    public final C20617j f101425b = new C20617j();

    /* JADX INFO: renamed from: c */
    public final Deque<AbstractC20618k> f101426c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    public int f101427d;

    /* JADX INFO: renamed from: e */
    public boolean f101428e;

    /* JADX INFO: renamed from: yc.d$a */
    public class a extends AbstractC20618k {
        public a() {
        }

        @Override // p701wb.AbstractC19693h
        /* JADX INFO: renamed from: r */
        public void mo94194r() {
            C20611d.this.m97181i(this);
        }
    }

    /* JADX INFO: renamed from: yc.d$b */
    public static final class b implements InterfaceC20613f {

        /* JADX INFO: renamed from: a */
        public final long f101430a;

        /* JADX INFO: renamed from: b */
        public final AbstractC15407z<C20609b> f101431b;

        public b(long j10, AbstractC15407z<C20609b> abstractC15407z) {
            this.f101430a = j10;
            this.f101431b = abstractC15407z;
        }

        @Override // p755yc.InterfaceC20613f
        /* JADX INFO: renamed from: a */
        public int mo841a(long j10) {
            return this.f101430a > j10 ? 0 : -1;
        }

        @Override // p755yc.InterfaceC20613f
        /* JADX INFO: renamed from: b */
        public List<C20609b> mo842b(long j10) {
            return j10 >= this.f101430a ? this.f101431b : AbstractC15407z.m79719C();
        }

        @Override // p755yc.InterfaceC20613f
        /* JADX INFO: renamed from: c */
        public long mo843c(int i10) {
            C15678a.m80389a(i10 == 0);
            return this.f101430a;
        }

        @Override // p755yc.InterfaceC20613f
        /* JADX INFO: renamed from: d */
        public int mo844d() {
            return 1;
        }
    }

    public C20611d() {
        for (int i10 = 0; i10 < 2; i10++) {
            this.f101426c.addFirst(new a());
        }
        this.f101427d = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m97181i(AbstractC20618k abstractC20618k) {
        C15678a.m80394f(this.f101426c.size() < 2);
        C15678a.m80389a(!this.f101426c.contains(abstractC20618k));
        abstractC20618k.mo76911f();
        this.f101426c.addFirst(abstractC20618k);
    }

    @Override // p755yc.InterfaceC20614g
    /* JADX INFO: renamed from: b */
    public void mo97182b(long j10) {
    }

    @Override // p701wb.InterfaceC19689d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C20617j mo94184d() throws C20615h {
        C15678a.m80394f(!this.f101428e);
        if (this.f101427d != 0) {
            return null;
        }
        this.f101427d = 1;
        return this.f101425b;
    }

    @Override // p701wb.InterfaceC19689d
    public void flush() {
        C15678a.m80394f(!this.f101428e);
        this.f101425b.mo76911f();
        this.f101427d = 0;
    }

    @Override // p701wb.InterfaceC19689d
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC20618k mo94182a() throws C20615h {
        C15678a.m80394f(!this.f101428e);
        if (this.f101427d != 2 || this.f101426c.isEmpty()) {
            return null;
        }
        AbstractC20618k abstractC20618kRemoveFirst = this.f101426c.removeFirst();
        if (this.f101425b.m94174n()) {
            abstractC20618kRemoveFirst.m94169e(4);
        } else {
            C20617j c20617j = this.f101425b;
            abstractC20618kRemoveFirst.m97193s(this.f101425b.f98373e, new b(c20617j.f98373e, this.f101424a.m97179a(((ByteBuffer) C15678a.m80393e(c20617j.f98371c)).array())), 0L);
        }
        this.f101425b.mo76911f();
        this.f101427d = 0;
        return abstractC20618kRemoveFirst;
    }

    @Override // p701wb.InterfaceC19689d
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo94183c(C20617j c20617j) throws C20615h {
        C15678a.m80394f(!this.f101428e);
        C15678a.m80394f(this.f101427d == 1);
        C15678a.m80389a(this.f101425b == c20617j);
        this.f101427d = 2;
    }

    @Override // p701wb.InterfaceC19689d
    public void release() {
        this.f101428e = true;
    }
}
