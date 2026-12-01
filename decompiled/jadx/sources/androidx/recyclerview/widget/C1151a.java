package androidx.recyclerview.widget;

import com.baidu.p055ar.C2968b0;
import java.util.ArrayList;
import java.util.List;
import p490n6.C16412h0;
import p630t1.C18592f;
import p630t1.InterfaceC18591e;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1151a implements C1174s.a {

    /* JADX INFO: renamed from: a */
    public InterfaceC18591e<b> f5207a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<b> f5208b;

    /* JADX INFO: renamed from: c */
    public final ArrayList<b> f5209c;

    /* JADX INFO: renamed from: d */
    public final a f5210d;

    /* JADX INFO: renamed from: e */
    public Runnable f5211e;

    /* JADX INFO: renamed from: f */
    public final boolean f5212f;

    /* JADX INFO: renamed from: g */
    public final C1174s f5213g;

    /* JADX INFO: renamed from: h */
    public int f5214h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo5895a(int i10, int i11);

        /* JADX INFO: renamed from: b */
        void mo5896b(b bVar);

        /* JADX INFO: renamed from: c */
        void mo5897c(b bVar);

        /* JADX INFO: renamed from: d */
        void mo5898d(int i10, int i11);

        /* JADX INFO: renamed from: e */
        void mo5899e(int i10, int i11, Object obj);

        /* JADX INFO: renamed from: f */
        RecyclerView.AbstractC1122d0 mo5900f(int i10);

        /* JADX INFO: renamed from: g */
        void mo5901g(int i10, int i11);

        /* JADX INFO: renamed from: h */
        void mo5902h(int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public int f5215a;

        /* JADX INFO: renamed from: b */
        public int f5216b;

        /* JADX INFO: renamed from: c */
        public Object f5217c;

        /* JADX INFO: renamed from: d */
        public int f5218d;

        public b(int i10, int i11, int i12, Object obj) {
            this.f5215a = i10;
            this.f5216b = i11;
            this.f5218d = i12;
            this.f5217c = obj;
        }

        /* JADX INFO: renamed from: a */
        public String m6139a() {
            int i10 = this.f5215a;
            if (i10 == 1) {
                return "add";
            }
            if (i10 == 2) {
                return "rm";
            }
            if (i10 != 4) {
                return i10 != 8 ? "??" : "mv";
            }
            return "up";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f5215a;
            if (i10 != bVar.f5215a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f5218d - this.f5216b) == 1 && this.f5218d == bVar.f5216b && this.f5216b == bVar.f5218d) {
                return true;
            }
            if (this.f5218d != bVar.f5218d || this.f5216b != bVar.f5216b) {
                return false;
            }
            Object obj2 = this.f5217c;
            Object obj3 = bVar.f5217c;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f5215a * 31) + this.f5216b) * 31) + this.f5218d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m6139a() + ",s:" + this.f5216b + "c:" + this.f5218d + ",p:" + this.f5217c + "]";
        }
    }

    public C1151a(a aVar, boolean z10) {
        this.f5207a = new C18592f(30);
        this.f5208b = new ArrayList<>();
        this.f5209c = new ArrayList<>();
        this.f5214h = 0;
        this.f5210d = aVar;
        this.f5212f = z10;
        this.f5213g = new C1174s(this);
    }

    @Override // androidx.recyclerview.widget.C1174s.a
    /* JADX INFO: renamed from: a */
    public b mo6113a(int i10, int i11, int i12, Object obj) {
        b bVarMo75879b = this.f5207a.mo75879b();
        if (bVarMo75879b == null) {
            return new b(i10, i11, i12, obj);
        }
        bVarMo75879b.f5215a = i10;
        bVarMo75879b.f5216b = i11;
        bVarMo75879b.f5218d = i12;
        bVarMo75879b.f5217c = obj;
        return bVarMo75879b;
    }

    @Override // androidx.recyclerview.widget.C1174s.a
    /* JADX INFO: renamed from: b */
    public void mo6114b(b bVar) {
        if (this.f5212f) {
            return;
        }
        bVar.f5217c = null;
        this.f5207a.mo75878a(bVar);
    }

    /* JADX INFO: renamed from: c */
    public final void m6115c(b bVar) {
        m6134v(bVar);
    }

    /* JADX INFO: renamed from: d */
    public final void m6116d(b bVar) {
        m6134v(bVar);
    }

    /* JADX INFO: renamed from: e */
    public int m6117e(int i10) {
        int size = this.f5208b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f5208b.get(i11);
            int i12 = bVar.f5215a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f5216b;
                    if (i13 <= i10) {
                        int i14 = bVar.f5218d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f5216b;
                    if (i15 == i10) {
                        i10 = bVar.f5218d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f5218d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f5216b <= i10) {
                i10 += bVar.f5218d;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: f */
    public final void m6118f(b bVar) {
        boolean z10;
        byte b10;
        int i10 = bVar.f5216b;
        int i11 = bVar.f5218d + i10;
        byte b11 = -1;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f5210d.mo5900f(i12) != null || m6120h(i12)) {
                if (b11 == 0) {
                    m6123k(mo6113a(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 1;
            } else {
                if (b11 == 1) {
                    m6134v(mo6113a(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 0;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            b11 = b10;
        }
        if (i13 != bVar.f5218d) {
            mo6114b(bVar);
            bVar = mo6113a(2, i10, i13, null);
        }
        if (b11 == 0) {
            m6123k(bVar);
        } else {
            m6134v(bVar);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m6119g(b bVar) {
        int i10 = bVar.f5216b;
        int i11 = bVar.f5218d + i10;
        int i12 = 0;
        byte b10 = -1;
        int i13 = i10;
        while (i10 < i11) {
            if (this.f5210d.mo5900f(i10) != null || m6120h(i10)) {
                if (b10 == 0) {
                    m6123k(mo6113a(4, i13, i12, bVar.f5217c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 1;
            } else {
                if (b10 == 1) {
                    m6134v(mo6113a(4, i13, i12, bVar.f5217c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 0;
            }
            i12++;
            i10++;
        }
        if (i12 != bVar.f5218d) {
            Object obj = bVar.f5217c;
            mo6114b(bVar);
            bVar = mo6113a(4, i13, i12, obj);
        }
        if (b10 == 0) {
            m6123k(bVar);
        } else {
            m6134v(bVar);
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m6120h(int i10) {
        int size = this.f5209c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f5209c.get(i11);
            int i12 = bVar.f5215a;
            if (i12 == 8) {
                if (m6126n(bVar.f5218d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f5216b;
                int i14 = bVar.f5218d + i13;
                while (i13 < i14) {
                    if (m6126n(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public void m6121i() {
        int size = this.f5209c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f5210d.mo5897c(this.f5209c.get(i10));
        }
        m6136x(this.f5209c);
        this.f5214h = 0;
    }

    /* JADX INFO: renamed from: j */
    public void m6122j() {
        m6121i();
        int size = this.f5208b.size();
        int i10 = 0;
        while (true) {
            ArrayList<b> arrayList = this.f5208b;
            if (i10 >= size) {
                m6136x(arrayList);
                this.f5214h = 0;
                return;
            }
            b bVar = arrayList.get(i10);
            int i11 = bVar.f5215a;
            if (i11 == 1) {
                this.f5210d.mo5897c(bVar);
                this.f5210d.mo5901g(bVar.f5216b, bVar.f5218d);
            } else if (i11 == 2) {
                this.f5210d.mo5897c(bVar);
                this.f5210d.mo5902h(bVar.f5216b, bVar.f5218d);
            } else if (i11 == 4) {
                this.f5210d.mo5897c(bVar);
                this.f5210d.mo5899e(bVar.f5216b, bVar.f5218d, bVar.f5217c);
            } else if (i11 == 8) {
                this.f5210d.mo5897c(bVar);
                this.f5210d.mo5895a(bVar.f5216b, bVar.f5218d);
            }
            Runnable runnable = this.f5211e;
            if (runnable != null) {
                runnable.run();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m6123k(b bVar) {
        int i10;
        int i11 = bVar.f5215a;
        if (i11 == 1 || i11 == 8) {
            C16412h0.m82600a("should not dispatch add or move for pre layout");
            return;
        }
        int iM6138z = m6138z(bVar.f5216b, i11);
        int i12 = bVar.f5216b;
        int i13 = bVar.f5215a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                C2968b0.m13077a("op should be remove or update.", bVar);
                return;
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f5218d; i15++) {
            int iM6138z2 = m6138z(bVar.f5216b + (i10 * i15), bVar.f5215a);
            int i16 = bVar.f5215a;
            if (i16 == 2 ? iM6138z2 != iM6138z : !(i16 == 4 && iM6138z2 == iM6138z + 1)) {
                b bVarMo6113a = mo6113a(i16, iM6138z, i14, bVar.f5217c);
                m6124l(bVarMo6113a, i12);
                mo6114b(bVarMo6113a);
                if (bVar.f5215a == 4) {
                    i12 += i14;
                }
                i14 = 1;
                iM6138z = iM6138z2;
            } else {
                i14++;
            }
        }
        Object obj = bVar.f5217c;
        mo6114b(bVar);
        if (i14 > 0) {
            b bVarMo6113a2 = mo6113a(bVar.f5215a, iM6138z, i14, obj);
            m6124l(bVarMo6113a2, i12);
            mo6114b(bVarMo6113a2);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m6124l(b bVar, int i10) {
        this.f5210d.mo5896b(bVar);
        int i11 = bVar.f5215a;
        if (i11 == 2) {
            this.f5210d.mo5902h(i10, bVar.f5218d);
        } else if (i11 == 4) {
            this.f5210d.mo5899e(i10, bVar.f5218d, bVar.f5217c);
        } else {
            C16412h0.m82600a("only remove and update ops can be dispatched in first pass");
        }
    }

    /* JADX INFO: renamed from: m */
    public int m6125m(int i10) {
        return m6126n(i10, 0);
    }

    /* JADX INFO: renamed from: n */
    public int m6126n(int i10, int i11) {
        int size = this.f5209c.size();
        while (i11 < size) {
            b bVar = this.f5209c.get(i11);
            int i12 = bVar.f5215a;
            int i13 = bVar.f5216b;
            if (i12 == 8) {
                if (i13 == i10) {
                    i10 = bVar.f5218d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f5218d <= i10) {
                        i10++;
                    }
                }
            } else if (i13 > i10) {
                continue;
            } else if (i12 == 2) {
                int i14 = bVar.f5218d;
                if (i10 < i13 + i14) {
                    return -1;
                }
                i10 -= i14;
            } else if (i12 == 1) {
                i10 += bVar.f5218d;
            }
            i11++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: o */
    public boolean m6127o(int i10) {
        return (i10 & this.f5214h) != 0;
    }

    /* JADX INFO: renamed from: p */
    public boolean m6128p() {
        return this.f5208b.size() > 0;
    }

    /* JADX INFO: renamed from: q */
    public boolean m6129q() {
        return (this.f5209c.isEmpty() || this.f5208b.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: r */
    public boolean m6130r(int i10, int i11, Object obj) {
        if (i11 < 1) {
            return false;
        }
        this.f5208b.add(mo6113a(4, i10, i11, obj));
        this.f5214h |= 4;
        return this.f5208b.size() == 1;
    }

    /* JADX INFO: renamed from: s */
    public boolean m6131s(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f5208b.add(mo6113a(1, i10, i11, null));
        this.f5214h |= 1;
        return this.f5208b.size() == 1;
    }

    /* JADX INFO: renamed from: t */
    public boolean m6132t(int i10, int i11, int i12) {
        if (i10 == i11) {
            return false;
        }
        if (i12 != 1) {
            C16412h0.m82600a("Moving more than 1 item is not supported yet");
            return false;
        }
        this.f5208b.add(mo6113a(8, i10, i11, null));
        this.f5214h |= 8;
        return this.f5208b.size() == 1;
    }

    /* JADX INFO: renamed from: u */
    public boolean m6133u(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f5208b.add(mo6113a(2, i10, i11, null));
        this.f5214h |= 2;
        return this.f5208b.size() == 1;
    }

    /* JADX INFO: renamed from: v */
    public final void m6134v(b bVar) {
        this.f5209c.add(bVar);
        int i10 = bVar.f5215a;
        if (i10 == 1) {
            this.f5210d.mo5901g(bVar.f5216b, bVar.f5218d);
            return;
        }
        if (i10 == 2) {
            this.f5210d.mo5898d(bVar.f5216b, bVar.f5218d);
            return;
        }
        if (i10 == 4) {
            this.f5210d.mo5899e(bVar.f5216b, bVar.f5218d, bVar.f5217c);
        } else if (i10 == 8) {
            this.f5210d.mo5895a(bVar.f5216b, bVar.f5218d);
        } else {
            C2968b0.m13077a("Unknown update op type for ", bVar);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m6135w() {
        this.f5213g.m6360b(this.f5208b);
        int size = this.f5208b.size();
        int i10 = 0;
        while (true) {
            ArrayList<b> arrayList = this.f5208b;
            if (i10 >= size) {
                arrayList.clear();
                return;
            }
            b bVar = arrayList.get(i10);
            int i11 = bVar.f5215a;
            if (i11 == 1) {
                m6115c(bVar);
            } else if (i11 == 2) {
                m6118f(bVar);
            } else if (i11 == 4) {
                m6119g(bVar);
            } else if (i11 == 8) {
                m6116d(bVar);
            }
            Runnable runnable = this.f5211e;
            if (runnable != null) {
                runnable.run();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: x */
    public void m6136x(List<b> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            mo6114b(list.get(i10));
        }
        list.clear();
    }

    /* JADX INFO: renamed from: y */
    public void m6137y() {
        m6136x(this.f5208b);
        m6136x(this.f5209c);
        this.f5214h = 0;
    }

    /* JADX INFO: renamed from: z */
    public final int m6138z(int i10, int i11) {
        ArrayList<b> arrayList;
        int i12;
        int i13;
        int size = this.f5209c.size() - 1;
        while (true) {
            arrayList = this.f5209c;
            if (size < 0) {
                break;
            }
            b bVar = arrayList.get(size);
            int i14 = bVar.f5215a;
            int i15 = bVar.f5216b;
            if (i14 == 8) {
                int i16 = bVar.f5218d;
                if (i15 < i16) {
                    i13 = i16;
                    i12 = i15;
                } else {
                    i12 = i16;
                    i13 = i15;
                }
                if (i10 < i12 || i10 > i13) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            bVar.f5216b = i15 + 1;
                            bVar.f5218d = i16 + 1;
                        } else if (i11 == 2) {
                            bVar.f5216b = i15 - 1;
                            bVar.f5218d = i16 - 1;
                        }
                    }
                } else if (i12 == i15) {
                    if (i11 == 1) {
                        bVar.f5218d = i16 + 1;
                    } else if (i11 == 2) {
                        bVar.f5218d = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        bVar.f5216b = i15 + 1;
                    } else if (i11 == 2) {
                        bVar.f5216b = i15 - 1;
                    }
                    i10--;
                }
            } else if (i15 <= i10) {
                if (i14 == 1) {
                    i10 -= bVar.f5218d;
                } else if (i14 == 2) {
                    i10 += bVar.f5218d;
                }
            } else if (i11 == 1) {
                bVar.f5216b = i15 + 1;
            } else if (i11 == 2) {
                bVar.f5216b = i15 - 1;
            }
            size--;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f5209c.get(size2);
            int i17 = bVar2.f5215a;
            int i18 = bVar2.f5218d;
            if (i17 == 8) {
                if (i18 == bVar2.f5216b || i18 < 0) {
                    this.f5209c.remove(size2);
                    mo6114b(bVar2);
                }
            } else if (i18 <= 0) {
                this.f5209c.remove(size2);
                mo6114b(bVar2);
            }
        }
        return i10;
    }

    public C1151a(a aVar) {
        this(aVar, false);
    }
}
