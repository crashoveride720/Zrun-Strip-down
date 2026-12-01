package p696w6;

import java.util.Map;
import p348g7.C13898u;
import p490n6.InterfaceC16420n;

/* JADX INFO: renamed from: w6.g */
/* JADX INFO: loaded from: classes.dex */
public final class C19673g implements InterfaceC19675i {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19676j f98300a;

    /* JADX INFO: renamed from: b */
    public final b f98301b;

    /* JADX INFO: renamed from: w6.g$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC16420n f98302a;

        /* JADX INFO: renamed from: b */
        public final Map<String, Object> f98303b;

        /* JADX INFO: renamed from: c */
        public final long f98304c;

        public a(InterfaceC16420n interfaceC16420n, Map<String, ? extends Object> map, long j10) {
            this.f98302a = interfaceC16420n;
            this.f98303b = map;
            this.f98304c = j10;
        }

        /* JADX INFO: renamed from: a */
        public final Map<String, Object> m94125a() {
            return this.f98303b;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC16420n m94126b() {
            return this.f98302a;
        }

        /* JADX INFO: renamed from: c */
        public final long m94127c() {
            return this.f98304c;
        }
    }

    /* JADX INFO: renamed from: w6.g$b */
    public static final class b extends C13898u<InterfaceC19670d.b, a> {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19673g f98305d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, C19673g c19673g) {
            super(j10);
            this.f98305d = c19673g;
        }

        @Override // p348g7.C13898u
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo73685b(InterfaceC19670d.b bVar, a aVar, a aVar2) {
            this.f98305d.f98300a.mo94103d(bVar, aVar.m94126b(), aVar.m94125a(), aVar.m94127c());
        }

        @Override // p348g7.C13898u
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public long mo73693j(InterfaceC19670d.b bVar, a aVar) {
            return aVar.m94127c();
        }
    }

    public C19673g(long j10, InterfaceC19676j interfaceC19676j) {
        this.f98300a = interfaceC19676j;
        this.f98301b = new b(j10, this);
    }

    @Override // p696w6.InterfaceC19675i
    /* JADX INFO: renamed from: a */
    public InterfaceC19670d.c mo94097a(InterfaceC19670d.b bVar) {
        a aVarM73686c = this.f98301b.m73686c(bVar);
        if (aVarM73686c != null) {
            return new InterfaceC19670d.c(aVarM73686c.m94126b(), aVarM73686c.m94125a());
        }
        return null;
    }

    @Override // p696w6.InterfaceC19675i
    /* JADX INFO: renamed from: b */
    public boolean mo94098b(InterfaceC19670d.b bVar) {
        return this.f98301b.m73691h(bVar) != null;
    }

    @Override // p696w6.InterfaceC19675i
    /* JADX INFO: renamed from: c */
    public void mo94099c(long j10) {
        this.f98301b.m73694k(j10);
    }

    @Override // p696w6.InterfaceC19675i
    public void clear() {
        this.f98301b.m73684a();
    }

    @Override // p696w6.InterfaceC19675i
    /* JADX INFO: renamed from: d */
    public void mo94100d(InterfaceC19670d.b bVar, InterfaceC16420n interfaceC16420n, Map<String, ? extends Object> map, long j10) {
        long jM94124f = m94124f();
        b bVar2 = this.f98301b;
        if (j10 <= jM94124f) {
            bVar2.m73689f(bVar, new a(interfaceC16420n, map, j10));
        } else {
            bVar2.m73691h(bVar);
            this.f98300a.mo94103d(bVar, interfaceC16420n, map, j10);
        }
    }

    /* JADX INFO: renamed from: f */
    public long m94124f() {
        return this.f98301b.m73687d();
    }

    @Override // p696w6.InterfaceC19675i
    public long getSize() {
        return this.f98301b.m73688e();
    }
}
