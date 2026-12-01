package p624s8;

import java.util.Queue;
import p365h9.C14193h;
import p365h9.C14197l;

/* JADX INFO: renamed from: s8.n */
/* JADX INFO: loaded from: classes3.dex */
public class C18430n<A, B> {

    /* JADX INFO: renamed from: a */
    public final C14193h<b<A>, B> f94012a;

    /* JADX INFO: renamed from: s8.n$a */
    public class a extends C14193h<b<A>, B> {
        public a(long j10) {
            super(j10);
        }

        @Override // p365h9.C14193h
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void mo74646j(b<A> bVar, B b10) {
            bVar.m89429c();
        }
    }

    /* JADX INFO: renamed from: s8.n$b */
    public static final class b<A> {

        /* JADX INFO: renamed from: d */
        public static final Queue<b<?>> f94014d = C14197l.m74664g(0);

        /* JADX INFO: renamed from: a */
        public int f94015a;

        /* JADX INFO: renamed from: b */
        public int f94016b;

        /* JADX INFO: renamed from: c */
        public A f94017c;

        /* JADX INFO: renamed from: a */
        public static <A> b<A> m89427a(A a10, int i10, int i11) {
            b<A> bVar;
            Queue<b<?>> queue = f94014d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.m89428b(a10, i10, i11);
            return bVar;
        }

        /* JADX INFO: renamed from: b */
        public final void m89428b(A a10, int i10, int i11) {
            this.f94017c = a10;
            this.f94016b = i10;
            this.f94015a = i11;
        }

        /* JADX INFO: renamed from: c */
        public void m89429c() {
            Queue<b<?>> queue = f94014d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f94016b == bVar.f94016b && this.f94015a == bVar.f94015a && this.f94017c.equals(bVar.f94017c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f94015a * 31) + this.f94016b) * 31) + this.f94017c.hashCode();
        }
    }

    public C18430n(long j10) {
        this.f94012a = new a(j10);
    }

    /* JADX INFO: renamed from: a */
    public B m89424a(A a10, int i10, int i11) {
        b<A> bVarM89427a = b.m89427a(a10, i10, i11);
        B bM74643g = this.f94012a.m74643g(bVarM89427a);
        bVarM89427a.m89429c();
        return bM74643g;
    }

    /* JADX INFO: renamed from: b */
    public void m89425b(A a10, int i10, int i11, B b10) {
        this.f94012a.m74647k(b.m89427a(a10, i10, i11), b10);
    }
}
