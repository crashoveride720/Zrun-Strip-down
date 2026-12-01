package p405j4;

import androidx.media3.common.C1072a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import ng.C16475f;
import p472m3.C15868e0;
import p472m3.C15876i0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18643w0;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: j4.o */
/* JADX INFO: loaded from: classes.dex */
public class C14749o implements InterfaceC15889p {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14753s f80363a;

    /* JADX INFO: renamed from: c */
    public final C1072a f80365c;

    /* JADX INFO: renamed from: d */
    public final List<b> f80366d;

    /* JADX INFO: renamed from: g */
    public InterfaceC15888o0 f80369g;

    /* JADX INFO: renamed from: h */
    public int f80370h;

    /* JADX INFO: renamed from: i */
    public int f80371i;

    /* JADX INFO: renamed from: j */
    public long[] f80372j;

    /* JADX INFO: renamed from: k */
    public long f80373k;

    /* JADX INFO: renamed from: b */
    public final C14738d f80364b = new C14738d();

    /* JADX INFO: renamed from: f */
    public byte[] f80368f = C18643w0.f94552f;

    /* JADX INFO: renamed from: e */
    public final C18615i0 f80367e = new C18615i0();

    /* JADX INFO: renamed from: j4.o$b */
    public static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a */
        public final long f80374a;

        /* JADX INFO: renamed from: b */
        public final byte[] f80375b;

        public b(long j10, byte[] bArr) {
            this.f80374a = j10;
            this.f80375b = bArr;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return Long.compare(this.f80374a, bVar.f80374a);
        }
    }

    public C14749o(InterfaceC14753s interfaceC14753s, C1072a c1072a) {
        this.f80363a = interfaceC14753s;
        this.f80365c = c1072a != null ? c1072a.m5405b().m5489y0("application/x-media3-cues").m5459U(c1072a.f4704o).m5463Y(interfaceC14753s.mo76493c()).m5454P() : null;
        this.f80366d = new ArrayList();
        this.f80371i = 0;
        this.f80372j = C18643w0.f94553g;
        this.f80373k = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m76481b(C14749o c14749o, C14739e c14739e) {
        c14749o.getClass();
        b bVar = new b(c14739e.f80354b, c14749o.f80364b.m76461a(c14739e.f80353a, c14739e.f80355c));
        c14749o.f80366d.add(bVar);
        long j10 = c14749o.f80373k;
        if (j10 == -9223372036854775807L || c14739e.f80356d >= j10) {
            c14749o.m76486h(bVar);
        }
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        int i10 = this.f80371i;
        C18598a.m90018g((i10 == 0 || i10 == 5) ? false : true);
        this.f80373k = j11;
        if (this.f80371i == 2) {
            this.f80371i = 1;
        }
        if (this.f80371i == 4) {
            this.f80371i = 3;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m76482c() throws IOException {
        try {
            long j10 = this.f80373k;
            this.f80363a.mo76491a(this.f80368f, 0, this.f80370h, j10 != -9223372036854775807L ? InterfaceC14753s.b.m76496c(j10) : InterfaceC14753s.b.m76495b(), new InterfaceC18624n() { // from class: j4.n
                @Override // p631t2.InterfaceC18624n
                public final void accept(Object obj) {
                    C14749o.m76481b(this.f80362a, (C14739e) obj);
                }
            });
            Collections.sort(this.f80366d);
            this.f80372j = new long[this.f80366d.size()];
            for (int i10 = 0; i10 < this.f80366d.size(); i10++) {
                this.f80372j[i10] = this.f80366d.get(i10).f80374a;
            }
            this.f80368f = C18643w0.f94552f;
        } catch (RuntimeException e10) {
            throw C17555d0.m85644a("SubtitleParser failed.", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m76483d(InterfaceC15891q interfaceC15891q) throws IOException {
        byte[] bArr = this.f80368f;
        if (bArr.length == this.f80370h) {
            this.f80368f = Arrays.copyOf(bArr, bArr.length + 1024);
        }
        byte[] bArr2 = this.f80368f;
        int i10 = this.f80370h;
        int i11 = interfaceC15891q.read(bArr2, i10, bArr2.length - i10);
        if (i11 != -1) {
            this.f80370h += i11;
        }
        long length = interfaceC15891q.getLength();
        return (length != -1 && ((long) this.f80370h) == length) || i11 == -1;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m76484e(InterfaceC15891q interfaceC15891q) throws IOException {
        return interfaceC15891q.mo81217a((interfaceC15891q.getLength() > (-1L) ? 1 : (interfaceC15891q.getLength() == (-1L) ? 0 : -1)) != 0 ? C16475f.m82782e(interfaceC15891q.getLength()) : 1024) == -1;
    }

    /* JADX INFO: renamed from: f */
    public final void m76485f() {
        long j10 = this.f80373k;
        for (int iM90420g = j10 == -9223372036854775807L ? 0 : C18643w0.m90420g(this.f80372j, j10, true, true); iM90420g < this.f80366d.size(); iM90420g++) {
            m76486h(this.f80366d.get(iM90420g));
        }
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        C18598a.m90018g(this.f80371i == 0);
        InterfaceC15888o0 interfaceC15888o0Mo72503l = interfaceC15893r.mo72503l(0, 3);
        this.f80369g = interfaceC15888o0Mo72503l;
        C1072a c1072a = this.f80365c;
        if (c1072a != null) {
            interfaceC15888o0Mo72503l.mo72592a(c1072a);
            interfaceC15893r.mo72500j();
            interfaceC15893r.mo72505u(new C15868e0(new long[]{0}, new long[]{0}, -9223372036854775807L));
        }
        this.f80371i = 1;
    }

    /* JADX INFO: renamed from: h */
    public final void m76486h(b bVar) {
        C18598a.m90020i(this.f80369g);
        int length = bVar.f80375b.length;
        this.f80367e.m90108X(bVar.f80375b);
        this.f80369g.m81268f(this.f80367e, length);
        this.f80369g.mo72593b(bVar.f80374a, 1, length, 0, null);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        return true;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        int i10 = this.f80371i;
        C18598a.m90018g((i10 == 0 || i10 == 5) ? false : true);
        if (this.f80371i == 1) {
            int iM82782e = interfaceC15891q.getLength() != -1 ? C16475f.m82782e(interfaceC15891q.getLength()) : 1024;
            if (iM82782e > this.f80368f.length) {
                this.f80368f = new byte[iM82782e];
            }
            this.f80370h = 0;
            this.f80371i = 2;
        }
        if (this.f80371i == 2 && m76483d(interfaceC15891q)) {
            m76482c();
            this.f80371i = 4;
        }
        if (this.f80371i == 3 && m76484e(interfaceC15891q)) {
            m76485f();
            this.f80371i = 4;
        }
        return this.f80371i == 4 ? -1 : 0;
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
        if (this.f80371i == 5) {
            return;
        }
        this.f80363a.reset();
        this.f80371i = 5;
    }
}
