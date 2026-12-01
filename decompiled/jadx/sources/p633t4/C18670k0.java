package p633t4;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p405j4.C14754t;
import p405j4.InterfaceC14753s;
import p472m3.C15876i0;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p631t2.C18627o0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: t4.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18670k0 implements InterfaceC15889p {

    /* JADX INFO: renamed from: v */
    @Deprecated
    public static final InterfaceC15898u f94718v = new InterfaceC15898u() { // from class: t4.j0
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return C18670k0.m90588b();
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f94719a;

    /* JADX INFO: renamed from: b */
    public final int f94720b;

    /* JADX INFO: renamed from: c */
    public final int f94721c;

    /* JADX INFO: renamed from: d */
    public final List<C18627o0> f94722d;

    /* JADX INFO: renamed from: e */
    public final C18615i0 f94723e;

    /* JADX INFO: renamed from: f */
    public final SparseIntArray f94724f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC18672l0.c f94725g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC14753s.a f94726h;

    /* JADX INFO: renamed from: i */
    public final SparseArray<InterfaceC18672l0> f94727i;

    /* JADX INFO: renamed from: j */
    public final SparseBooleanArray f94728j;

    /* JADX INFO: renamed from: k */
    public final SparseBooleanArray f94729k;

    /* JADX INFO: renamed from: l */
    public final C18666i0 f94730l;

    /* JADX INFO: renamed from: m */
    public C18664h0 f94731m;

    /* JADX INFO: renamed from: n */
    public InterfaceC15893r f94732n;

    /* JADX INFO: renamed from: o */
    public int f94733o;

    /* JADX INFO: renamed from: p */
    public boolean f94734p;

    /* JADX INFO: renamed from: q */
    public boolean f94735q;

    /* JADX INFO: renamed from: r */
    public boolean f94736r;

    /* JADX INFO: renamed from: s */
    public InterfaceC18672l0 f94737s;

    /* JADX INFO: renamed from: t */
    public int f94738t;

    /* JADX INFO: renamed from: u */
    public int f94739u;

    /* JADX INFO: renamed from: t4.k0$a */
    public class a implements InterfaceC18656d0 {

        /* JADX INFO: renamed from: a */
        public final C18613h0 f94740a = new C18613h0(new byte[4]);

        public a() {
        }

        @Override // p633t4.InterfaceC18656d0
        /* JADX INFO: renamed from: b */
        public void mo90527b(C18627o0 c18627o0, InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        }

        @Override // p633t4.InterfaceC18656d0
        /* JADX INFO: renamed from: c */
        public void mo90528c(C18615i0 c18615i0) {
            if (c18615i0.m90096L() == 0 && (c18615i0.m90096L() & 128) != 0) {
                c18615i0.m90114b0(6);
                int iM90111a = c18615i0.m90111a() / 4;
                for (int i10 = 0; i10 < iM90111a; i10++) {
                    c18615i0.m90127p(this.f94740a, 4);
                    int iM90065h = this.f94740a.m90065h(16);
                    this.f94740a.m90075r(3);
                    C18613h0 c18613h0 = this.f94740a;
                    if (iM90065h == 0) {
                        c18613h0.m90075r(13);
                    } else {
                        int iM90065h2 = c18613h0.m90065h(13);
                        if (C18670k0.this.f94727i.get(iM90065h2) == null) {
                            C18670k0.this.f94727i.put(iM90065h2, new C18658e0(C18670k0.this.new b(iM90065h2)));
                            C18670k0.m90594m(C18670k0.this);
                        }
                    }
                }
                if (C18670k0.this.f94719a != 2) {
                    C18670k0.this.f94727i.remove(0);
                }
            }
        }
    }

    /* JADX INFO: renamed from: t4.k0$b */
    public class b implements InterfaceC18656d0 {

        /* JADX INFO: renamed from: a */
        public final C18613h0 f94742a = new C18613h0(new byte[5]);

        /* JADX INFO: renamed from: b */
        public final SparseArray<InterfaceC18672l0> f94743b = new SparseArray<>();

        /* JADX INFO: renamed from: c */
        public final SparseIntArray f94744c = new SparseIntArray();

        /* JADX INFO: renamed from: d */
        public final int f94745d;

        public b(int i10) {
            this.f94745d = i10;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x004a  */
        /* JADX WARN: Code duplicated, block: B:24:0x005c  */
        /* JADX WARN: Code duplicated, block: B:27:0x0063  */
        /* JADX INFO: renamed from: a */
        public final InterfaceC18672l0.b m90609a(C18615i0 c18615i0, int i10) {
            int i11;
            int iM90120g = c18615i0.m90120g();
            int i12 = iM90120g + i10;
            int i13 = -1;
            String str = null;
            ArrayList arrayList = null;
            int iM90096L = 0;
            while (c18615i0.m90120g() < i12) {
                int iM90096L2 = c18615i0.m90096L();
                int iM90120g2 = c18615i0.m90120g() + c18615i0.m90096L();
                if (iM90120g2 > i12) {
                    break;
                }
                if (iM90096L2 == 5) {
                    long jM90098N = c18615i0.m90098N();
                    if (jM90098N == 1094921523) {
                        i13 = 129;
                    } else if (jM90098N == 1161904947) {
                        i13 = 135;
                    } else if (jM90098N == 1094921524) {
                        i13 = 172;
                    } else if (jM90098N == 1212503619) {
                        i13 = 36;
                    }
                } else if (iM90096L2 == 106) {
                    i13 = 129;
                } else if (iM90096L2 == 122) {
                    i13 = 135;
                } else if (iM90096L2 == 127) {
                    int iM90096L3 = c18615i0.m90096L();
                    if (iM90096L3 == 21) {
                        i13 = 172;
                    } else if (iM90096L3 == 14) {
                        i13 = 136;
                    } else if (iM90096L3 == 33) {
                        i13 = 139;
                    }
                } else {
                    if (iM90096L2 == 123) {
                        i11 = 138;
                    } else if (iM90096L2 == 10) {
                        String strTrim = c18615i0.m90093I(3).trim();
                        iM90096L = c18615i0.m90096L();
                        str = strTrim;
                    } else if (iM90096L2 == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (c18615i0.m90120g() < iM90120g2) {
                            String strTrim2 = c18615i0.m90093I(3).trim();
                            int iM90096L4 = c18615i0.m90096L();
                            byte[] bArr = new byte[4];
                            c18615i0.m90128q(bArr, 0, 4);
                            arrayList2.add(new InterfaceC18672l0.a(strTrim2, iM90096L4, bArr));
                        }
                        arrayList = arrayList2;
                        i13 = 89;
                    } else if (iM90096L2 == 111) {
                        i11 = BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED;
                    }
                    i13 = i11;
                }
                c18615i0.m90114b0(iM90120g2 - c18615i0.m90120g());
            }
            c18615i0.m90112a0(i12);
            return new InterfaceC18672l0.b(i13, str, iM90096L, arrayList, Arrays.copyOfRange(c18615i0.m90119f(), iM90120g, i12));
        }

        @Override // p633t4.InterfaceC18656d0
        /* JADX INFO: renamed from: b */
        public void mo90527b(C18627o0 c18627o0, InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        }

        @Override // p633t4.InterfaceC18656d0
        /* JADX INFO: renamed from: c */
        public void mo90528c(C18615i0 c18615i0) {
            C18627o0 c18627o0;
            if (c18615i0.m90096L() != 2) {
                return;
            }
            if (C18670k0.this.f94719a == 1 || C18670k0.this.f94719a == 2 || C18670k0.this.f94733o == 1) {
                c18627o0 = (C18627o0) C18670k0.this.f94722d.get(0);
            } else {
                c18627o0 = new C18627o0(((C18627o0) C18670k0.this.f94722d.get(0)).m90228d());
                C18670k0.this.f94722d.add(c18627o0);
            }
            if ((c18615i0.m90096L() & 128) == 0) {
                return;
            }
            c18615i0.m90114b0(1);
            int iM90104T = c18615i0.m90104T();
            int i10 = 3;
            c18615i0.m90114b0(3);
            c18615i0.m90127p(this.f94742a, 2);
            this.f94742a.m90075r(3);
            int i11 = 13;
            C18670k0.this.f94739u = this.f94742a.m90065h(13);
            c18615i0.m90127p(this.f94742a, 2);
            int i12 = 4;
            this.f94742a.m90075r(4);
            c18615i0.m90114b0(this.f94742a.m90065h(12));
            if (C18670k0.this.f94719a == 2 && C18670k0.this.f94737s == null) {
                InterfaceC18672l0.b bVar = new InterfaceC18672l0.b(21, null, 0, null, C18643w0.f94552f);
                C18670k0 c18670k0 = C18670k0.this;
                c18670k0.f94737s = c18670k0.f94725g.mo90577b(21, bVar);
                if (C18670k0.this.f94737s != null) {
                    C18670k0.this.f94737s.mo90531b(c18627o0, C18670k0.this.f94732n, new InterfaceC18672l0.d(iM90104T, 21, 8192));
                }
            }
            this.f94743b.clear();
            this.f94744c.clear();
            int iM90111a = c18615i0.m90111a();
            while (iM90111a > 0) {
                c18615i0.m90127p(this.f94742a, 5);
                int iM90065h = this.f94742a.m90065h(8);
                this.f94742a.m90075r(i10);
                int iM90065h2 = this.f94742a.m90065h(i11);
                this.f94742a.m90075r(i12);
                int iM90065h3 = this.f94742a.m90065h(12);
                InterfaceC18672l0.b bVarM90609a = m90609a(c18615i0, iM90065h3);
                if (iM90065h == 6 || iM90065h == 5) {
                    iM90065h = bVarM90609a.f94757a;
                }
                iM90111a -= iM90065h3 + 5;
                int i13 = C18670k0.this.f94719a == 2 ? iM90065h : iM90065h2;
                if (!C18670k0.this.f94728j.get(i13)) {
                    InterfaceC18672l0 interfaceC18672l0Mo90577b = (C18670k0.this.f94719a == 2 && iM90065h == 21) ? C18670k0.this.f94737s : C18670k0.this.f94725g.mo90577b(iM90065h, bVarM90609a);
                    if (C18670k0.this.f94719a != 2 || iM90065h2 < this.f94744c.get(i13, 8192)) {
                        this.f94744c.put(i13, iM90065h2);
                        this.f94743b.put(i13, interfaceC18672l0Mo90577b);
                    }
                }
                i10 = 3;
                i12 = 4;
                i11 = 13;
            }
            int size = this.f94744c.size();
            for (int i14 = 0; i14 < size; i14++) {
                int iKeyAt = this.f94744c.keyAt(i14);
                int iValueAt = this.f94744c.valueAt(i14);
                C18670k0.this.f94728j.put(iKeyAt, true);
                C18670k0.this.f94729k.put(iValueAt, true);
                InterfaceC18672l0 interfaceC18672l0ValueAt = this.f94743b.valueAt(i14);
                if (interfaceC18672l0ValueAt != null) {
                    if (interfaceC18672l0ValueAt != C18670k0.this.f94737s) {
                        interfaceC18672l0ValueAt.mo90531b(c18627o0, C18670k0.this.f94732n, new InterfaceC18672l0.d(iM90104T, iKeyAt, 8192));
                    }
                    C18670k0.this.f94727i.put(iValueAt, interfaceC18672l0ValueAt);
                }
            }
            int i15 = C18670k0.this.f94719a;
            C18670k0 c18670k1 = C18670k0.this;
            if (i15 == 2) {
                if (c18670k1.f94734p) {
                    return;
                }
                C18670k0.this.f94732n.mo72500j();
                C18670k0.this.f94733o = 0;
                C18670k0.this.f94734p = true;
                return;
            }
            c18670k1.f94727i.remove(this.f94745d);
            C18670k0 c18670k2 = C18670k0.this;
            c18670k2.f94733o = c18670k2.f94719a == 1 ? 0 : C18670k0.this.f94733o - 1;
            if (C18670k0.this.f94733o == 0) {
                C18670k0.this.f94732n.mo72500j();
                C18670k0.this.f94734p = true;
            }
        }
    }

    public C18670k0(int i10, int i11, InterfaceC14753s.a aVar, C18627o0 c18627o0, InterfaceC18672l0.c cVar, int i12) {
        this.f94725g = (InterfaceC18672l0.c) C18598a.m90016e(cVar);
        this.f94721c = i12;
        this.f94719a = i10;
        this.f94720b = i11;
        this.f94726h = aVar;
        if (i10 == 1 || i10 == 2) {
            this.f94722d = Collections.singletonList(c18627o0);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f94722d = arrayList;
            arrayList.add(c18627o0);
        }
        this.f94723e = new C18615i0(new byte[9400], 0);
        this.f94728j = new SparseBooleanArray();
        this.f94729k = new SparseBooleanArray();
        this.f94727i = new SparseArray<>();
        this.f94724f = new SparseIntArray();
        this.f94730l = new C18666i0(i12);
        this.f94732n = InterfaceC15893r.f84333m1;
        this.f94739u = -1;
        m90608z();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC15889p[] m90588b() {
        return new InterfaceC15889p[]{new C18670k0(1, InterfaceC14753s.a.f80380a)};
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ int m90594m(C18670k0 c18670k0) {
        int i10 = c18670k0.f94733o;
        c18670k0.f94733o = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: y */
    private void m90604y(long j10) {
        if (this.f94735q) {
            return;
        }
        this.f94735q = true;
        if (this.f94730l.m90568b() == -9223372036854775807L) {
            this.f94732n.mo72505u(new InterfaceC15878j0.b(this.f94730l.m90568b()));
            return;
        }
        C18664h0 c18664h0 = new C18664h0(this.f94730l.m90569c(), this.f94730l.m90568b(), j10, this.f94739u, this.f94721c);
        this.f94731m = c18664h0;
        this.f94732n.mo72505u(c18664h0.m81139b());
    }

    /* JADX INFO: renamed from: A */
    public final boolean m90605A(int i10) {
        return this.f94719a == 2 || this.f94734p || !this.f94729k.get(i10, false);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        C18664h0 c18664h0;
        C18598a.m90018g(this.f94719a != 2);
        int size = this.f94722d.size();
        for (int i10 = 0; i10 < size; i10++) {
            C18627o0 c18627o0 = this.f94722d.get(i10);
            boolean z10 = c18627o0.m90230f() == -9223372036854775807L;
            if (!z10) {
                long jM90228d = c18627o0.m90228d();
                z10 = (jM90228d == -9223372036854775807L || jM90228d == 0 || jM90228d == j11) ? false : true;
            }
            if (z10) {
                c18627o0.m90232i(j11);
            }
        }
        if (j11 != 0 && (c18664h0 = this.f94731m) != null) {
            c18664h0.m81145h(j11);
        }
        this.f94723e.m90107W(0);
        this.f94724f.clear();
        for (int i11 = 0; i11 < this.f94727i.size(); i11++) {
            this.f94727i.valueAt(i11).mo90530a();
        }
        this.f94738t = 0;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        if ((this.f94720b & 1) == 0) {
            interfaceC15893r = new C14754t(interfaceC15893r, this.f94726h);
        }
        this.f94732n = interfaceC15893r;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        byte[] bArrM90119f = this.f94723e.m90119f();
        interfaceC15891q.mo81226k(bArrM90119f, 0, 940);
        for (int i10 = 0; i10 < 188; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 >= 5) {
                    interfaceC15891q.mo81224i(i10);
                    return true;
                }
                if (bArrM90119f[(i11 * 188) + i10] != 71) {
                    break;
                }
                i11++;
            }
        }
        return false;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        int i10;
        long length = interfaceC15891q.getLength();
        boolean z10 = this.f94719a == 2;
        if (this.f94734p) {
            if (length != -1 && !z10 && !this.f94730l.m90570d()) {
                return this.f94730l.m90571e(interfaceC15891q, c15876i0, this.f94739u);
            }
            m90604y(length);
            if (this.f94736r) {
                this.f94736r = false;
                mo71439a(0L, 0L);
                if (interfaceC15891q.getPosition() != 0) {
                    c15876i0.f84255a = 0L;
                    return 1;
                }
            }
            C18664h0 c18664h0 = this.f94731m;
            if (c18664h0 != null && c18664h0.m81141d()) {
                return this.f94731m.m81140c(interfaceC15891q, c15876i0);
            }
        }
        if (!m90606w(interfaceC15891q)) {
            for (int i11 = 0; i11 < this.f94727i.size(); i11++) {
                InterfaceC18672l0 interfaceC18672l0ValueAt = this.f94727i.valueAt(i11);
                if (interfaceC18672l0ValueAt instanceof C18688y) {
                    C18688y c18688y = (C18688y) interfaceC18672l0ValueAt;
                    if (c18688y.m90706d(z10)) {
                        c18688y.mo90532c(new C18615i0(), 1);
                    }
                }
            }
            return -1;
        }
        int iM90607x = m90607x();
        int iM90121j = this.f94723e.m90121j();
        if (iM90607x > iM90121j) {
            return 0;
        }
        int iM90132u = this.f94723e.m90132u();
        if ((8388608 & iM90132u) != 0) {
            this.f94723e.m90112a0(iM90607x);
            return 0;
        }
        int i12 = (4194304 & iM90132u) != 0 ? 1 : 0;
        int i13 = (2096896 & iM90132u) >> 8;
        boolean z11 = (iM90132u & 32) != 0;
        InterfaceC18672l0 interfaceC18672l0 = (iM90132u & 16) != 0 ? this.f94727i.get(i13) : null;
        if (interfaceC18672l0 == null) {
            this.f94723e.m90112a0(iM90607x);
            return 0;
        }
        if (this.f94719a != 2) {
            int i14 = iM90132u & 15;
            i10 = 0;
            int i15 = this.f94724f.get(i13, i14 - 1);
            this.f94724f.put(i13, i14);
            if (i15 == i14) {
                this.f94723e.m90112a0(iM90607x);
                return 0;
            }
            if (i14 != ((i15 + 1) & 15)) {
                interfaceC18672l0.mo90530a();
            }
        } else {
            i10 = 0;
        }
        if (z11) {
            int iM90096L = this.f94723e.m90096L();
            i12 |= (this.f94723e.m90096L() & 64) != 0 ? 2 : i10;
            this.f94723e.m90114b0(iM90096L - 1);
        }
        boolean z12 = this.f94734p;
        if (m90605A(i13)) {
            this.f94723e.m90110Z(iM90607x);
            interfaceC18672l0.mo90532c(this.f94723e, i12);
            this.f94723e.m90110Z(iM90121j);
        }
        if (this.f94719a != 2 && !z12 && this.f94734p && length != -1) {
            this.f94736r = true;
        }
        this.f94723e.m90112a0(iM90607x);
        return i10;
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }

    /* JADX INFO: renamed from: w */
    public final boolean m90606w(InterfaceC15891q interfaceC15891q) throws IOException {
        byte[] bArrM90119f = this.f94723e.m90119f();
        if (9400 - this.f94723e.m90120g() < 188) {
            int iM90111a = this.f94723e.m90111a();
            if (iM90111a > 0) {
                System.arraycopy(bArrM90119f, this.f94723e.m90120g(), bArrM90119f, 0, iM90111a);
            }
            this.f94723e.m90109Y(bArrM90119f, iM90111a);
        }
        while (this.f94723e.m90111a() < 188) {
            int iM90121j = this.f94723e.m90121j();
            int i10 = interfaceC15891q.read(bArrM90119f, iM90121j, 9400 - iM90121j);
            if (i10 == -1) {
                return false;
            }
            this.f94723e.m90110Z(iM90121j + i10);
        }
        return true;
    }

    /* JADX INFO: renamed from: x */
    public final int m90607x() throws C17555d0 {
        int iM90120g = this.f94723e.m90120g();
        int iM90121j = this.f94723e.m90121j();
        int iM90616a = C18674m0.m90616a(this.f94723e.m90119f(), iM90120g, iM90121j);
        this.f94723e.m90112a0(iM90616a);
        int i10 = iM90616a + 188;
        if (i10 <= iM90121j) {
            this.f94738t = 0;
            return i10;
        }
        int i11 = this.f94738t + (iM90616a - iM90120g);
        this.f94738t = i11;
        if (this.f94719a != 2 || i11 <= 376) {
            return i10;
        }
        throw C17555d0.m85644a("Cannot find sync byte. Most likely not a Transport Stream.", null);
    }

    /* JADX INFO: renamed from: z */
    public final void m90608z() {
        this.f94728j.clear();
        this.f94727i.clear();
        SparseArray<InterfaceC18672l0> sparseArrayMo90576a = this.f94725g.mo90576a();
        int size = sparseArrayMo90576a.size();
        int i10 = 0;
        while (true) {
            SparseArray<InterfaceC18672l0> sparseArray = this.f94727i;
            if (i10 >= size) {
                sparseArray.put(0, new C18658e0(new a()));
                this.f94737s = null;
                return;
            } else {
                sparseArray.put(sparseArrayMo90576a.keyAt(i10), sparseArrayMo90576a.valueAt(i10));
                i10++;
            }
        }
    }

    public C18670k0(int i10, InterfaceC14753s.a aVar) {
        this(1, i10, aVar, new C18627o0(0L), new C18667j(0), 112800);
    }
}
