package p720x4;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p593r2.C17977e;
import p593r2.C17983k;
import p593r2.InterfaceC17979g;
import p631t2.C18598a;
import p631t2.C18643w0;
import p718x2.C19874l;

/* JADX INFO: renamed from: x4.n */
/* JADX INFO: loaded from: classes.dex */
public final class C19999n implements InterfaceC19957e {

    /* JADX INFO: renamed from: a */
    public final boolean f99238a;

    /* JADX INFO: renamed from: b */
    public final boolean f99239b;

    /* JADX INFO: renamed from: c */
    public final boolean f99240c;

    /* JADX INFO: renamed from: d */
    public final SparseArray<d> f99241d;

    /* JADX INFO: renamed from: e */
    public int f99242e;

    /* JADX INFO: renamed from: f */
    public InterfaceC17979g.a f99243f;

    /* JADX INFO: renamed from: g */
    public int f99244g;

    /* JADX INFO: renamed from: h */
    public c[] f99245h;

    /* JADX INFO: renamed from: i */
    public long f99246i;

    /* JADX INFO: renamed from: j */
    public long f99247j;

    /* JADX INFO: renamed from: k */
    public long f99248k;

    /* JADX INFO: renamed from: l */
    public long f99249l;

    /* JADX INFO: renamed from: m */
    public long f99250m;

    /* JADX INFO: renamed from: x4.n$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f99254a;

        /* JADX INFO: renamed from: b */
        public final long f99255b;

        /* JADX INFO: renamed from: c */
        public final long f99256c;

        public c(ByteBuffer byteBuffer, long j10, long j11) {
            this.f99254a = byteBuffer;
            this.f99255b = j10;
            this.f99256c = j11;
        }
    }

    /* JADX INFO: renamed from: x4.n$d */
    public final class d {

        /* JADX INFO: renamed from: a */
        public long f99257a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC17979g.a f99258b;

        /* JADX INFO: renamed from: c */
        public final C17983k f99259c;

        /* JADX INFO: renamed from: d */
        public C17983k f99260d;

        public d(InterfaceC17979g.a aVar, C17983k c17983k, long j10) {
            this.f99258b = aVar;
            this.f99259c = c17983k;
            this.f99257a = j10;
            this.f99260d = c17983k;
        }

        /* JADX INFO: renamed from: a */
        public void m94947a(ByteBuffer byteBuffer, long j10) {
            C18598a.m90012a(j10 >= this.f99257a);
            byteBuffer.position(byteBuffer.position() + (((int) (j10 - this.f99257a)) * this.f99258b.f92270d));
            this.f99257a = j10;
        }

        /* JADX INFO: renamed from: b */
        public C17983k m94948b() {
            return this.f99260d;
        }

        /* JADX INFO: renamed from: c */
        public long m94949c(ByteBuffer byteBuffer) {
            return this.f99257a + ((long) (byteBuffer.remaining() / this.f99258b.f92270d));
        }

        /* JADX INFO: renamed from: d */
        public void m94950d(ByteBuffer byteBuffer, long j10, ByteBuffer byteBuffer2, InterfaceC17979g.a aVar) {
            C18598a.m90012a(j10 >= this.f99257a);
            C17977e.m87653f(byteBuffer, this.f99258b, byteBuffer2, aVar, this.f99260d, (int) (j10 - this.f99257a), true, C19999n.this.f99239b);
            this.f99257a = j10;
        }
    }

    public C19999n(boolean z10, boolean z11, boolean z12) {
        this.f99238a = z10;
        this.f99239b = z11;
        this.f99240c = z12;
        this.f99241d = new SparseArray<>();
        this.f99243f = InterfaceC17979g.a.f92266e;
        this.f99244g = -1;
        this.f99245h = new c[0];
        this.f99246i = -9223372036854775807L;
        this.f99247j = -1L;
        this.f99249l = Long.MAX_VALUE;
        if (z10) {
            this.f99250m = Long.MAX_VALUE;
        }
    }

    @Override // p720x4.InterfaceC19957e
    /* JADX INFO: renamed from: a */
    public boolean mo94721a() {
        m94942j();
        long j10 = this.f99248k;
        if (j10 < this.f99249l) {
            return j10 >= this.f99250m && this.f99241d.size() == 0;
        }
        return true;
    }

    @Override // p720x4.InterfaceC19957e
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo94722b() {
        m94942j();
        if (mo94721a()) {
            return InterfaceC17979g.f92265a;
        }
        long jMin = this.f99249l;
        if (this.f99241d.size() == 0) {
            jMin = Math.min(jMin, this.f99250m);
        }
        for (int i10 = 0; i10 < this.f99241d.size(); i10++) {
            jMin = Math.min(jMin, this.f99241d.valueAt(i10).f99257a);
        }
        if (jMin <= this.f99248k) {
            return InterfaceC17979g.f92265a;
        }
        c cVar = this.f99245h[0];
        long jMin2 = Math.min(jMin, cVar.f99256c);
        ByteBuffer byteBufferDuplicate = cVar.f99254a.duplicate();
        byteBufferDuplicate.position(((int) (this.f99248k - cVar.f99255b)) * this.f99243f.f92270d).limit(((int) (jMin2 - cVar.f99255b)) * this.f99243f.f92270d);
        ByteBuffer byteBufferOrder = byteBufferDuplicate.slice().order(ByteOrder.nativeOrder());
        if (jMin2 == cVar.f99256c) {
            c[] cVarArr = this.f99245h;
            c cVar2 = cVarArr[1];
            cVarArr[0] = cVar2;
            cVarArr[1] = m94941i(cVar2.f99256c);
        }
        this.f99248k = jMin2;
        m94945m();
        C19874l.m94510f("AudioMixer", "ProducedOutput", -9223372036854775807L, "bytesOutput=%s", Integer.valueOf(byteBufferOrder.remaining()));
        return byteBufferOrder;
    }

    @Override // p720x4.InterfaceC19957e
    /* JADX INFO: renamed from: c */
    public void mo94723c(int i10) {
        m94942j();
        this.f99250m = Math.max(this.f99250m, m94943k(i10).f99257a);
        this.f99241d.delete(i10);
    }

    @Override // p720x4.InterfaceC19957e
    /* JADX INFO: renamed from: d */
    public int mo94724d(InterfaceC17979g.a aVar, long j10) throws InterfaceC17979g.b {
        m94942j();
        if (!m94944l(aVar)) {
            throw new InterfaceC17979g.b("Can not add source. MixerFormat=" + this.f99243f, aVar);
        }
        long jM90356D = C18643w0.m90356D(j10 - this.f99246i, aVar.f92267a);
        int i10 = this.f99242e;
        this.f99242e = i10 + 1;
        SparseArray<d> sparseArray = this.f99241d;
        boolean z10 = this.f99240c;
        int i11 = aVar.f92268b;
        sparseArray.append(i10, new d(aVar, z10 ? C17983k.m87674e(i11, this.f99243f.f92268b) : C17983k.m87673d(i11, this.f99243f.f92268b), jM90356D));
        C19874l.m94510f("AudioMixer", "RegisterNewInputStream", j10, "source(%s):%s", Integer.valueOf(i10), aVar);
        return i10;
    }

    @Override // p720x4.InterfaceC19957e
    /* JADX INFO: renamed from: e */
    public void mo94725e(InterfaceC17979g.a aVar, int i10, long j10) throws InterfaceC17979g.b {
        C18598a.m90019h(this.f99243f.equals(InterfaceC17979g.a.f92266e), "Audio mixer already configured.");
        if (i10 == -1) {
            i10 = 500;
        }
        C18598a.m90012a(i10 > 0);
        if (!C17977e.m87648a(aVar)) {
            throw new InterfaceC17979g.b("Can not mix to this AudioFormat.", aVar);
        }
        this.f99243f = aVar;
        this.f99244g = (i10 * aVar.f92267a) / 1000;
        this.f99246i = j10;
        C19874l.m94510f("AudioMixer", "OutputFormat", j10, "%s", aVar);
        this.f99245h = new c[]{m94941i(0L), m94941i(this.f99244g)};
        m94945m();
    }

    @Override // p720x4.InterfaceC19957e
    /* JADX INFO: renamed from: f */
    public boolean mo94726f(int i10) {
        m94942j();
        return C18643w0.m90440p(this.f99241d, i10);
    }

    @Override // p720x4.InterfaceC19957e
    /* JADX INFO: renamed from: g */
    public void mo94727g(int i10, ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        m94942j();
        if (byteBuffer.hasRemaining()) {
            d dVarM94943k = m94943k(i10);
            if (dVarM94943k.f99257a >= this.f99247j) {
                return;
            }
            long jMin = Math.min(dVarM94943k.m94949c(byteBuffer), this.f99247j);
            if (dVarM94943k.m94948b().m87683n()) {
                dVarM94943k.m94947a(byteBuffer, jMin);
                return;
            }
            long j10 = dVarM94943k.f99257a;
            long j11 = this.f99248k;
            if (j10 < j11) {
                dVarM94943k.m94947a(byteBuffer, Math.min(jMin, j11));
                if (dVarM94943k.f99257a == jMin) {
                    return;
                }
            }
            c[] cVarArr = this.f99245h;
            int length = cVarArr.length;
            int i11 = 0;
            while (i11 < length) {
                c cVar = cVarArr[i11];
                long j12 = dVarM94943k.f99257a;
                if (j12 >= cVar.f99256c) {
                    byteBuffer2 = byteBuffer;
                } else {
                    int i12 = ((int) (j12 - cVar.f99255b)) * this.f99243f.f92270d;
                    ByteBuffer byteBuffer3 = cVar.f99254a;
                    byteBuffer3.position(byteBuffer3.position() + i12);
                    byteBuffer2 = byteBuffer;
                    dVarM94943k.m94950d(byteBuffer2, Math.min(jMin, cVar.f99256c), cVar.f99254a, this.f99243f);
                    cVar.f99254a.reset();
                    if (dVarM94943k.f99257a == jMin) {
                        return;
                    }
                }
                i11++;
                byteBuffer = byteBuffer2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final c m94941i(long j10) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(this.f99244g * this.f99243f.f92270d).order(ByteOrder.nativeOrder());
        byteBufferOrder.mark();
        return new c(byteBufferOrder, j10, j10 + ((long) this.f99244g));
    }

    /* JADX INFO: renamed from: j */
    public final void m94942j() {
        C18598a.m90019h(!this.f99243f.equals(InterfaceC17979g.a.f92266e), "Audio mixer is not configured.");
    }

    /* JADX INFO: renamed from: k */
    public final d m94943k(int i10) {
        C18598a.m90019h(C18643w0.m90440p(this.f99241d, i10), "Source not found.");
        return this.f99241d.get(i10);
    }

    /* JADX INFO: renamed from: l */
    public boolean m94944l(InterfaceC17979g.a aVar) {
        m94942j();
        return C17977e.m87649b(aVar, this.f99243f);
    }

    /* JADX INFO: renamed from: m */
    public final void m94945m() {
        this.f99247j = Math.min(this.f99249l, this.f99248k + ((long) this.f99244g));
    }

    @Override // p720x4.InterfaceC19957e
    public void reset() {
        this.f99241d.clear();
        this.f99242e = 0;
        this.f99243f = InterfaceC17979g.a.f92266e;
        this.f99244g = -1;
        this.f99245h = new c[0];
        this.f99246i = -9223372036854775807L;
        this.f99247j = -1L;
        this.f99248k = 0L;
        this.f99249l = Long.MAX_VALUE;
        this.f99250m = this.f99238a ? Long.MAX_VALUE : 0L;
    }

    /* JADX INFO: renamed from: x4.n$b */
    public static final class b implements InterfaceC19957e.a {

        /* JADX INFO: renamed from: a */
        public final boolean f99251a;

        /* JADX INFO: renamed from: b */
        public final boolean f99252b;

        /* JADX INFO: renamed from: c */
        public final boolean f99253c;

        public b(boolean z10, boolean z11, boolean z12) {
            this.f99251a = z10;
            this.f99252b = z11;
            this.f99253c = z12;
        }

        @Override // p720x4.InterfaceC19957e.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C19999n create() {
            return new C19999n(this.f99251a, this.f99252b, this.f99253c);
        }

        public b() {
            this(false, true, false);
        }
    }
}
