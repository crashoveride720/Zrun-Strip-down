package p647u2;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: u2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C18952j {

    /* JADX INFO: renamed from: a */
    public final b f96331a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque<C18615i0> f96332b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c */
    public final ArrayDeque<a> f96333c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    public final PriorityQueue<a> f96334d = new PriorityQueue<>();

    /* JADX INFO: renamed from: e */
    public int f96335e = -1;

    /* JADX INFO: renamed from: f */
    public a f96336f;

    /* JADX INFO: renamed from: u2.j$a */
    public static final class a implements Comparable<a> {

        /* JADX INFO: renamed from: b */
        public long f96338b = -9223372036854775807L;

        /* JADX INFO: renamed from: a */
        public final List<C18615i0> f96337a = new ArrayList();

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Long.compare(this.f96338b, aVar.f96338b);
        }

        /* JADX INFO: renamed from: b */
        public void m92126b(long j10, C18615i0 c18615i0) {
            C18598a.m90012a(j10 != -9223372036854775807L);
            C18598a.m90018g(this.f96337a.isEmpty());
            this.f96338b = j10;
            this.f96337a.add(c18615i0);
        }
    }

    /* JADX INFO: renamed from: u2.j$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo73410a(long j10, C18615i0 c18615i0);
    }

    public C18952j(b bVar) {
        this.f96331a = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m92118a(long j10, C18615i0 c18615i0) {
        int i10 = this.f96335e;
        if (i10 == 0 || (i10 != -1 && this.f96334d.size() >= this.f96335e && j10 < ((a) C18643w0.m90423h(this.f96334d.peek())).f96338b)) {
            this.f96331a.mo73410a(j10, c18615i0);
            return;
        }
        C18615i0 c18615i0M92120c = m92120c(c18615i0);
        a aVar = this.f96336f;
        if (aVar != null && j10 == aVar.f96338b) {
            aVar.f96337a.add(c18615i0M92120c);
            return;
        }
        a aVar2 = this.f96333c.isEmpty() ? new a() : this.f96333c.pop();
        aVar2.m92126b(j10, c18615i0M92120c);
        this.f96334d.add(aVar2);
        this.f96336f = aVar2;
        int i11 = this.f96335e;
        if (i11 != -1) {
            m92122e(i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m92119b() {
        this.f96334d.clear();
    }

    /* JADX INFO: renamed from: c */
    public final C18615i0 m92120c(C18615i0 c18615i0) {
        C18615i0 c18615i1 = this.f96332b.isEmpty() ? new C18615i0() : this.f96332b.pop();
        c18615i1.m90107W(c18615i0.m90111a());
        System.arraycopy(c18615i0.m90119f(), c18615i0.m90120g(), c18615i1.m90119f(), 0, c18615i1.m90111a());
        return c18615i1;
    }

    /* JADX INFO: renamed from: d */
    public void m92121d() {
        m92122e(0);
    }

    /* JADX INFO: renamed from: e */
    public final void m92122e(int i10) {
        while (this.f96334d.size() > i10) {
            a aVar = (a) C18643w0.m90423h(this.f96334d.poll());
            for (int i11 = 0; i11 < aVar.f96337a.size(); i11++) {
                this.f96331a.mo73410a(aVar.f96338b, aVar.f96337a.get(i11));
                this.f96332b.push(aVar.f96337a.get(i11));
            }
            aVar.f96337a.clear();
            a aVar2 = this.f96336f;
            if (aVar2 != null && aVar2.f96338b == aVar.f96338b) {
                this.f96336f = null;
            }
            this.f96333c.push(aVar);
        }
    }

    /* JADX INFO: renamed from: f */
    public int m92123f() {
        return this.f96335e;
    }

    /* JADX INFO: renamed from: g */
    public void m92124g(int i10) {
        C18598a.m90018g(i10 >= 0);
        this.f96335e = i10;
        m92122e(i10);
    }
}
