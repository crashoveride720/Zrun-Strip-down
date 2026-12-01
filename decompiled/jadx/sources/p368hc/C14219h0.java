package p368hc;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p456ld.C15678a;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p456ld.C15697j0;
import p456ld.C15703m0;
import p640tb.C18798j2;
import p754yb.C20603v;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;
import p754yb.InterfaceC20604w;

/* JADX INFO: renamed from: hc.h0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14219h0 implements InterfaceC20589h {

    /* JADX INFO: renamed from: t */
    public static final InterfaceC20594m f78429t = new InterfaceC20594m() { // from class: hc.g0
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return C14219h0.m74741b();
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f78430a;

    /* JADX INFO: renamed from: b */
    public final int f78431b;

    /* JADX INFO: renamed from: c */
    public final List<C15697j0> f78432c;

    /* JADX INFO: renamed from: d */
    public final C15681b0 f78433d;

    /* JADX INFO: renamed from: e */
    public final SparseIntArray f78434e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC14221i0.c f78435f;

    /* JADX INFO: renamed from: g */
    public final SparseArray<InterfaceC14221i0> f78436g;

    /* JADX INFO: renamed from: h */
    public final SparseBooleanArray f78437h;

    /* JADX INFO: renamed from: i */
    public final SparseBooleanArray f78438i;

    /* JADX INFO: renamed from: j */
    public final C14215f0 f78439j;

    /* JADX INFO: renamed from: k */
    public C14213e0 f78440k;

    /* JADX INFO: renamed from: l */
    public InterfaceC20591j f78441l;

    /* JADX INFO: renamed from: m */
    public int f78442m;

    /* JADX INFO: renamed from: n */
    public boolean f78443n;

    /* JADX INFO: renamed from: o */
    public boolean f78444o;

    /* JADX INFO: renamed from: p */
    public boolean f78445p;

    /* JADX INFO: renamed from: q */
    public InterfaceC14221i0 f78446q;

    /* JADX INFO: renamed from: r */
    public int f78447r;

    /* JADX INFO: renamed from: s */
    public int f78448s;

    /* JADX INFO: renamed from: hc.h0$a */
    public class a implements InterfaceC14207b0 {

        /* JADX INFO: renamed from: a */
        public final C15679a0 f78449a = new C15679a0(new byte[4]);

        public a() {
        }

        @Override // p368hc.InterfaceC14207b0
        /* JADX INFO: renamed from: b */
        public void mo74705b(C15697j0 c15697j0, InterfaceC20591j interfaceC20591j, InterfaceC14221i0.d dVar) {
        }

        @Override // p368hc.InterfaceC14207b0
        /* JADX INFO: renamed from: c */
        public void mo74706c(C15681b0 c15681b0) {
            if (c15681b0.m80422D() == 0 && (c15681b0.m80422D() & 128) != 0) {
                c15681b0.m80435Q(6);
                int iM80436a = c15681b0.m80436a() / 4;
                for (int i10 = 0; i10 < iM80436a; i10++) {
                    c15681b0.m80444i(this.f78449a, 4);
                    int iM80405h = this.f78449a.m80405h(16);
                    this.f78449a.m80415r(3);
                    C15679a0 c15679a0 = this.f78449a;
                    if (iM80405h == 0) {
                        c15679a0.m80415r(13);
                    } else {
                        int iM80405h2 = c15679a0.m80405h(13);
                        if (C14219h0.this.f78436g.get(iM80405h2) == null) {
                            C14219h0.this.f78436g.put(iM80405h2, new C14209c0(C14219h0.this.new b(iM80405h2)));
                            C14219h0.m74747k(C14219h0.this);
                        }
                    }
                }
                if (C14219h0.this.f78430a != 2) {
                    C14219h0.this.f78436g.remove(0);
                }
            }
        }
    }

    /* JADX INFO: renamed from: hc.h0$b */
    public class b implements InterfaceC14207b0 {

        /* JADX INFO: renamed from: a */
        public final C15679a0 f78451a = new C15679a0(new byte[5]);

        /* JADX INFO: renamed from: b */
        public final SparseArray<InterfaceC14221i0> f78452b = new SparseArray<>();

        /* JADX INFO: renamed from: c */
        public final SparseIntArray f78453c = new SparseIntArray();

        /* JADX INFO: renamed from: d */
        public final int f78454d;

        public b(int i10) {
            this.f78454d = i10;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0043  */
        /* JADX WARN: Code duplicated, block: B:24:0x0055  */
        /* JADX WARN: Code duplicated, block: B:27:0x005b  */
        /* JADX INFO: renamed from: a */
        public final InterfaceC14221i0.b m74762a(C15681b0 c15681b0, int i10) {
            int iM80440e = c15681b0.m80440e();
            int i11 = i10 + iM80440e;
            int i12 = -1;
            String strTrim = null;
            ArrayList arrayList = null;
            while (c15681b0.m80440e() < i11) {
                int iM80422D = c15681b0.m80422D();
                int iM80440e2 = c15681b0.m80440e() + c15681b0.m80422D();
                if (iM80440e2 > i11) {
                    break;
                }
                if (iM80422D == 5) {
                    long jM80424F = c15681b0.m80424F();
                    if (jM80424F == 1094921523) {
                        i12 = 129;
                    } else if (jM80424F == 1161904947) {
                        i12 = 135;
                    } else if (jM80424F == 1094921524) {
                        i12 = 172;
                    } else if (jM80424F == 1212503619) {
                        i12 = 36;
                    }
                } else if (iM80422D == 106) {
                    i12 = 129;
                } else if (iM80422D == 122) {
                    i12 = 135;
                } else if (iM80422D == 127) {
                    if (c15681b0.m80422D() == 21) {
                        i12 = 172;
                    }
                } else if (iM80422D == 123) {
                    i12 = 138;
                } else if (iM80422D == 10) {
                    strTrim = c15681b0.m80419A(3).trim();
                } else if (iM80422D == 89) {
                    ArrayList arrayList2 = new ArrayList();
                    while (c15681b0.m80440e() < iM80440e2) {
                        String strTrim2 = c15681b0.m80419A(3).trim();
                        int iM80422D2 = c15681b0.m80422D();
                        byte[] bArr = new byte[4];
                        c15681b0.m80445j(bArr, 0, 4);
                        arrayList2.add(new InterfaceC14221i0.a(strTrim2, iM80422D2, bArr));
                    }
                    arrayList = arrayList2;
                    i12 = 89;
                } else if (iM80422D == 111) {
                    i12 = BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED;
                }
                c15681b0.m80435Q(iM80440e2 - c15681b0.m80440e());
            }
            c15681b0.m80434P(i11);
            return new InterfaceC14221i0.b(i12, strTrim, arrayList, Arrays.copyOfRange(c15681b0.m80439d(), iM80440e, i11));
        }

        @Override // p368hc.InterfaceC14207b0
        /* JADX INFO: renamed from: b */
        public void mo74705b(C15697j0 c15697j0, InterfaceC20591j interfaceC20591j, InterfaceC14221i0.d dVar) {
        }

        @Override // p368hc.InterfaceC14207b0
        /* JADX INFO: renamed from: c */
        public void mo74706c(C15681b0 c15681b0) {
            C15697j0 c15697j0;
            if (c15681b0.m80422D() != 2) {
                return;
            }
            if (C14219h0.this.f78430a == 1 || C14219h0.this.f78430a == 2 || C14219h0.this.f78442m == 1) {
                c15697j0 = (C15697j0) C14219h0.this.f78432c.get(0);
            } else {
                c15697j0 = new C15697j0(((C15697j0) C14219h0.this.f78432c.get(0)).m80555c());
                C14219h0.this.f78432c.add(c15697j0);
            }
            if ((c15681b0.m80422D() & 128) == 0) {
                return;
            }
            c15681b0.m80435Q(1);
            int iM80428J = c15681b0.m80428J();
            int i10 = 3;
            c15681b0.m80435Q(3);
            c15681b0.m80444i(this.f78451a, 2);
            this.f78451a.m80415r(3);
            int i11 = 13;
            C14219h0.this.f78448s = this.f78451a.m80405h(13);
            c15681b0.m80444i(this.f78451a, 2);
            int i12 = 4;
            this.f78451a.m80415r(4);
            c15681b0.m80435Q(this.f78451a.m80405h(12));
            if (C14219h0.this.f78430a == 2 && C14219h0.this.f78446q == null) {
                InterfaceC14221i0.b bVar = new InterfaceC14221i0.b(21, null, null, C15703m0.f83827f);
                C14219h0 c14219h0 = C14219h0.this;
                c14219h0.f78446q = c14219h0.f78435f.mo74782b(21, bVar);
                if (C14219h0.this.f78446q != null) {
                    C14219h0.this.f78446q.mo74716b(c15697j0, C14219h0.this.f78441l, new InterfaceC14221i0.d(iM80428J, 21, 8192));
                }
            }
            this.f78452b.clear();
            this.f78453c.clear();
            int iM80436a = c15681b0.m80436a();
            while (iM80436a > 0) {
                c15681b0.m80444i(this.f78451a, 5);
                int iM80405h = this.f78451a.m80405h(8);
                this.f78451a.m80415r(i10);
                int iM80405h2 = this.f78451a.m80405h(i11);
                this.f78451a.m80415r(i12);
                int iM80405h3 = this.f78451a.m80405h(12);
                InterfaceC14221i0.b bVarM74762a = m74762a(c15681b0, iM80405h3);
                if (iM80405h == 6 || iM80405h == 5) {
                    iM80405h = bVarM74762a.f78481a;
                }
                iM80436a -= iM80405h3 + 5;
                int i13 = C14219h0.this.f78430a == 2 ? iM80405h : iM80405h2;
                if (!C14219h0.this.f78437h.get(i13)) {
                    InterfaceC14221i0 interfaceC14221i0Mo74782b = (C14219h0.this.f78430a == 2 && iM80405h == 21) ? C14219h0.this.f78446q : C14219h0.this.f78435f.mo74782b(iM80405h, bVarM74762a);
                    if (C14219h0.this.f78430a != 2 || iM80405h2 < this.f78453c.get(i13, 8192)) {
                        this.f78453c.put(i13, iM80405h2);
                        this.f78452b.put(i13, interfaceC14221i0Mo74782b);
                    }
                }
                i10 = 3;
                i12 = 4;
                i11 = 13;
            }
            int size = this.f78453c.size();
            for (int i14 = 0; i14 < size; i14++) {
                int iKeyAt = this.f78453c.keyAt(i14);
                int iValueAt = this.f78453c.valueAt(i14);
                C14219h0.this.f78437h.put(iKeyAt, true);
                C14219h0.this.f78438i.put(iValueAt, true);
                InterfaceC14221i0 interfaceC14221i0ValueAt = this.f78452b.valueAt(i14);
                if (interfaceC14221i0ValueAt != null) {
                    if (interfaceC14221i0ValueAt != C14219h0.this.f78446q) {
                        interfaceC14221i0ValueAt.mo74716b(c15697j0, C14219h0.this.f78441l, new InterfaceC14221i0.d(iM80428J, iKeyAt, 8192));
                    }
                    C14219h0.this.f78436g.put(iValueAt, interfaceC14221i0ValueAt);
                }
            }
            int i15 = C14219h0.this.f78430a;
            C14219h0 c14219h1 = C14219h0.this;
            if (i15 == 2) {
                if (c14219h1.f78443n) {
                    return;
                }
                C14219h0.this.f78441l.mo9214j();
                C14219h0.this.f78442m = 0;
                C14219h0.this.f78443n = true;
                return;
            }
            c14219h1.f78436g.remove(this.f78454d);
            C14219h0 c14219h2 = C14219h0.this;
            c14219h2.f78442m = c14219h2.f78430a == 1 ? 0 : C14219h0.this.f78442m - 1;
            if (C14219h0.this.f78442m == 0) {
                C14219h0.this.f78441l.mo9214j();
                C14219h0.this.f78443n = true;
            }
        }
    }

    public C14219h0(int i10, C15697j0 c15697j0, InterfaceC14221i0.c cVar, int i11) {
        this.f78435f = (InterfaceC14221i0.c) C15678a.m80393e(cVar);
        this.f78431b = i11;
        this.f78430a = i10;
        if (i10 == 1 || i10 == 2) {
            this.f78432c = Collections.singletonList(c15697j0);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f78432c = arrayList;
            arrayList.add(c15697j0);
        }
        this.f78433d = new C15681b0(new byte[9400], 0);
        this.f78437h = new SparseBooleanArray();
        this.f78438i = new SparseBooleanArray();
        this.f78436g = new SparseArray<>();
        this.f78434e = new SparseIntArray();
        this.f78439j = new C14215f0(i11);
        this.f78441l = InterfaceC20591j.f101340n1;
        this.f78448s = -1;
        m74760x();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20589h[] m74741b() {
        return new InterfaceC20589h[]{new C14219h0()};
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ int m74747k(C14219h0 c14219h0) {
        int i10 = c14219h0.f78442m;
        c14219h0.f78442m = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: w */
    private void m74757w(long j10) {
        if (this.f78444o) {
            return;
        }
        this.f78444o = true;
        if (this.f78439j.m74727b() == -9223372036854775807L) {
            this.f78441l.mo9216u(new InterfaceC20604w.b(this.f78439j.m74727b()));
            return;
        }
        C14213e0 c14213e0 = new C14213e0(this.f78439j.m74728c(), this.f78439j.m74727b(), j10, this.f78448s, this.f78431b);
        this.f78440k = c14213e0;
        this.f78441l.mo9216u(c14213e0.m97027b());
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        C14213e0 c14213e0;
        C15678a.m80394f(this.f78430a != 2);
        int size = this.f78432c.size();
        for (int i10 = 0; i10 < size; i10++) {
            C15697j0 c15697j0 = this.f78432c.get(i10);
            boolean z10 = c15697j0.m80557e() == -9223372036854775807L;
            if (!z10) {
                long jM80555c = c15697j0.m80555c();
                z10 = (jM80555c == -9223372036854775807L || jM80555c == 0 || jM80555c == j11) ? false : true;
            }
            if (z10) {
                c15697j0.m80558g(j11);
            }
        }
        if (j11 != 0 && (c14213e0 = this.f78440k) != null) {
            c14213e0.m97033h(j11);
        }
        this.f78433d.m80430L(0);
        this.f78434e.clear();
        for (int i11 = 0; i11 < this.f78436g.size(); i11++) {
            this.f78436g.valueAt(i11).mo74715a();
        }
        this.f78447r = 0;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f78441l = interfaceC20591j;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        long j10;
        long length = interfaceC20590i.getLength();
        if (this.f78443n) {
            if (length != -1 && this.f78430a != 2 && !this.f78439j.m74729d()) {
                return this.f78439j.m74730e(interfaceC20590i, c20603v, this.f78448s);
            }
            m74757w(length);
            if (this.f78445p) {
                this.f78445p = false;
                mo807a(0L, 0L);
                if (interfaceC20590i.getPosition() != 0) {
                    c20603v.f101369a = 0L;
                    return 1;
                }
            }
            C14213e0 c14213e0 = this.f78440k;
            if (c14213e0 != null && c14213e0.m97029d()) {
                return this.f78440k.m97028c(interfaceC20590i, c20603v);
            }
        }
        if (!m74758u(interfaceC20590i)) {
            return -1;
        }
        int iM74759v = m74759v();
        int iM80441f = this.f78433d.m80441f();
        if (iM74759v > iM80441f) {
            return 0;
        }
        int iM80449n = this.f78433d.m80449n();
        if ((8388608 & iM80449n) != 0) {
            this.f78433d.m80434P(iM74759v);
            return 0;
        }
        int i10 = (4194304 & iM80449n) != 0 ? 1 : 0;
        int i11 = (2096896 & iM80449n) >> 8;
        boolean z10 = (iM80449n & 32) != 0;
        InterfaceC14221i0 interfaceC14221i0 = (iM80449n & 16) != 0 ? this.f78436g.get(i11) : null;
        if (interfaceC14221i0 == null) {
            this.f78433d.m80434P(iM74759v);
            return 0;
        }
        if (this.f78430a != 2) {
            int i12 = iM80449n & 15;
            j10 = -1;
            int i13 = this.f78434e.get(i11, i12 - 1);
            this.f78434e.put(i11, i12);
            if (i13 == i12) {
                this.f78433d.m80434P(iM74759v);
                return 0;
            }
            if (i12 != ((i13 + 1) & 15)) {
                interfaceC14221i0.mo74715a();
            }
        } else {
            j10 = -1;
        }
        if (z10) {
            int iM80422D = this.f78433d.m80422D();
            i10 |= (this.f78433d.m80422D() & 64) != 0 ? 2 : 0;
            this.f78433d.m80435Q(iM80422D - 1);
        }
        boolean z11 = this.f78443n;
        if (m74761y(i11)) {
            this.f78433d.m80433O(iM74759v);
            interfaceC14221i0.mo74717c(this.f78433d, i10);
            this.f78433d.m80433O(iM80441f);
        }
        if (this.f78430a != 2 && !z11 && this.f78443n && length != j10) {
            this.f78445p = true;
        }
        this.f78433d.m80434P(iM74759v);
        return 0;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: i */
    public boolean mo814i(InterfaceC20590i interfaceC20590i) throws IOException {
        byte[] bArrM80439d = this.f78433d.m80439d();
        interfaceC20590i.mo97096k(bArrM80439d, 0, 940);
        for (int i10 = 0; i10 < 188; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 >= 5) {
                    interfaceC20590i.mo97094i(i10);
                    return true;
                }
                if (bArrM80439d[(i11 * 188) + i10] != 71) {
                    break;
                }
                i11++;
            }
        }
        return false;
    }

    @Override // p754yb.InterfaceC20589h
    public void release() {
    }

    /* JADX INFO: renamed from: u */
    public final boolean m74758u(InterfaceC20590i interfaceC20590i) throws IOException {
        byte[] bArrM80439d = this.f78433d.m80439d();
        if (9400 - this.f78433d.m80440e() < 188) {
            int iM80436a = this.f78433d.m80436a();
            if (iM80436a > 0) {
                System.arraycopy(bArrM80439d, this.f78433d.m80440e(), bArrM80439d, 0, iM80436a);
            }
            this.f78433d.m80432N(bArrM80439d, iM80436a);
        }
        while (this.f78433d.m80436a() < 188) {
            int iM80441f = this.f78433d.m80441f();
            int i10 = interfaceC20590i.read(bArrM80439d, iM80441f, 9400 - iM80441f);
            if (i10 == -1) {
                return false;
            }
            this.f78433d.m80433O(iM80441f + i10);
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final int m74759v() throws C18798j2 {
        int iM80440e = this.f78433d.m80440e();
        int iM80441f = this.f78433d.m80441f();
        int iM74791a = C14223j0.m74791a(this.f78433d.m80439d(), iM80440e, iM80441f);
        this.f78433d.m80434P(iM74791a);
        int i10 = iM74791a + 188;
        if (i10 <= iM80441f) {
            this.f78447r = 0;
            return i10;
        }
        int i11 = this.f78447r + (iM74791a - iM80440e);
        this.f78447r = i11;
        if (this.f78430a != 2 || i11 <= 376) {
            return i10;
        }
        throw C18798j2.m91184a("Cannot find sync byte. Most likely not a Transport Stream.", null);
    }

    /* JADX INFO: renamed from: x */
    public final void m74760x() {
        this.f78437h.clear();
        this.f78436g.clear();
        SparseArray<InterfaceC14221i0> sparseArrayMo74781a = this.f78435f.mo74781a();
        int size = sparseArrayMo74781a.size();
        int i10 = 0;
        while (true) {
            SparseArray<InterfaceC14221i0> sparseArray = this.f78436g;
            if (i10 >= size) {
                sparseArray.put(0, new C14209c0(new a()));
                this.f78446q = null;
                return;
            } else {
                sparseArray.put(sparseArrayMo74781a.keyAt(i10), sparseArrayMo74781a.valueAt(i10));
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m74761y(int i10) {
        return this.f78430a == 2 || this.f78443n || !this.f78438i.get(i10, false);
    }

    public C14219h0(int i10) {
        this(1, i10, 112800);
    }

    public C14219h0(int i10, int i11, int i12) {
        this(i10, new C15697j0(0L), new C14222j(i11), i12);
    }

    public C14219h0() {
        this(0);
    }
}
