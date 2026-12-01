package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.h */
/* JADX INFO: loaded from: classes.dex */
public class C1163h {

    /* JADX INFO: renamed from: a */
    public static final Comparator<d> f5325a = new a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$a */
    public class a implements Comparator<d> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return dVar.f5328a - dVar2.f5328a;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$b */
    public static abstract class b {
        public abstract boolean areContentsTheSame(int i10, int i11);

        public abstract boolean areItemsTheSame(int i10, int i11);

        public Object getChangePayload(int i10, int i11) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final int[] f5326a;

        /* JADX INFO: renamed from: b */
        public final int f5327b;

        public c(int i10) {
            int[] iArr = new int[i10];
            this.f5326a = iArr;
            this.f5327b = iArr.length / 2;
        }

        /* JADX INFO: renamed from: a */
        public int[] m6260a() {
            return this.f5326a;
        }

        /* JADX INFO: renamed from: b */
        public int m6261b(int i10) {
            return this.f5326a[i10 + this.f5327b];
        }

        /* JADX INFO: renamed from: c */
        public void m6262c(int i10, int i11) {
            this.f5326a[i10 + this.f5327b] = i11;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final int f5328a;

        /* JADX INFO: renamed from: b */
        public final int f5329b;

        /* JADX INFO: renamed from: c */
        public final int f5330c;

        public d(int i10, int i11, int i12) {
            this.f5328a = i10;
            this.f5329b = i11;
            this.f5330c = i12;
        }

        /* JADX INFO: renamed from: a */
        public int m6263a() {
            return this.f5328a + this.f5330c;
        }

        /* JADX INFO: renamed from: b */
        public int m6264b() {
            return this.f5329b + this.f5330c;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final List<d> f5331a;

        /* JADX INFO: renamed from: b */
        public final int[] f5332b;

        /* JADX INFO: renamed from: c */
        public final int[] f5333c;

        /* JADX INFO: renamed from: d */
        public final b f5334d;

        /* JADX INFO: renamed from: e */
        public final int f5335e;

        /* JADX INFO: renamed from: f */
        public final int f5336f;

        /* JADX INFO: renamed from: g */
        public final boolean f5337g;

        public e(b bVar, List<d> list, int[] iArr, int[] iArr2, boolean z10) {
            this.f5331a = list;
            this.f5332b = iArr;
            this.f5333c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f5334d = bVar;
            this.f5335e = bVar.getOldListSize();
            this.f5336f = bVar.getNewListSize();
            this.f5337g = z10;
            m6266a();
            m6270e();
        }

        /* JADX INFO: renamed from: g */
        public static g m6265g(Collection<g> collection, int i10, boolean z10) {
            g next;
            Iterator<g> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.f5338a == i10 && next.f5340c == z10) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                g next2 = it.next();
                if (z10) {
                    next2.f5339b--;
                } else {
                    next2.f5339b++;
                }
            }
            return next;
        }

        /* JADX INFO: renamed from: a */
        public final void m6266a() {
            d dVar = this.f5331a.isEmpty() ? null : this.f5331a.get(0);
            if (dVar == null || dVar.f5328a != 0 || dVar.f5329b != 0) {
                this.f5331a.add(0, new d(0, 0, 0));
            }
            this.f5331a.add(new d(this.f5335e, this.f5336f, 0));
        }

        /* JADX INFO: renamed from: b */
        public void m6267b(InterfaceC1173r interfaceC1173r) {
            int i10;
            C1159e c1159e = interfaceC1173r instanceof C1159e ? (C1159e) interfaceC1173r : new C1159e(interfaceC1173r);
            int i11 = this.f5335e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i12 = this.f5335e;
            int i13 = this.f5336f;
            for (int size = this.f5331a.size() - 1; size >= 0; size--) {
                d dVar = this.f5331a.get(size);
                int iM6263a = dVar.m6263a();
                int iM6264b = dVar.m6264b();
                while (true) {
                    if (i12 <= iM6263a) {
                        break;
                    }
                    i12--;
                    int i14 = this.f5332b[i12];
                    if ((i14 & 12) != 0) {
                        int i15 = i14 >> 4;
                        g gVarM6265g = m6265g(arrayDeque, i15, false);
                        if (gVarM6265g != null) {
                            int i16 = (i11 - gVarM6265g.f5339b) - 1;
                            c1159e.mo6146d(i12, i16);
                            if ((i14 & 4) != 0) {
                                c1159e.mo6145c(i16, 1, this.f5334d.getChangePayload(i12, i15));
                            }
                        } else {
                            arrayDeque.add(new g(i12, (i11 - i12) - 1, true));
                        }
                    } else {
                        c1159e.mo6144b(i12, 1);
                        i11--;
                    }
                }
                while (i13 > iM6264b) {
                    i13--;
                    int i17 = this.f5333c[i13];
                    if ((i17 & 12) != 0) {
                        int i18 = i17 >> 4;
                        g gVarM6265g2 = m6265g(arrayDeque, i18, true);
                        if (gVarM6265g2 == null) {
                            arrayDeque.add(new g(i13, i11 - i12, false));
                        } else {
                            c1159e.mo6146d((i11 - gVarM6265g2.f5339b) - 1, i12);
                            if ((i17 & 4) != 0) {
                                c1159e.mo6145c(i12, 1, this.f5334d.getChangePayload(i18, i13));
                            }
                        }
                    } else {
                        c1159e.mo6143a(i12, 1);
                        i11++;
                    }
                }
                int i19 = dVar.f5328a;
                int i20 = dVar.f5329b;
                for (i10 = 0; i10 < dVar.f5330c; i10++) {
                    if ((this.f5332b[i19] & 15) == 2) {
                        c1159e.mo6145c(i19, 1, this.f5334d.getChangePayload(i19, i20));
                    }
                    i19++;
                    i20++;
                }
                i12 = dVar.f5328a;
                i13 = dVar.f5329b;
            }
            c1159e.m6195e();
        }

        /* JADX INFO: renamed from: c */
        public void m6268c(RecyclerView.AbstractC1126h abstractC1126h) {
            m6267b(new C1153b(abstractC1126h));
        }

        /* JADX INFO: renamed from: d */
        public final void m6269d(int i10) {
            int size = this.f5331a.size();
            int iM6264b = 0;
            for (int i11 = 0; i11 < size; i11++) {
                d dVar = this.f5331a.get(i11);
                while (iM6264b < dVar.f5329b) {
                    if (this.f5333c[iM6264b] == 0 && this.f5334d.areItemsTheSame(i10, iM6264b)) {
                        int i12 = this.f5334d.areContentsTheSame(i10, iM6264b) ? 8 : 4;
                        this.f5332b[i10] = (iM6264b << 4) | i12;
                        this.f5333c[iM6264b] = (i10 << 4) | i12;
                        return;
                    }
                    iM6264b++;
                }
                iM6264b = dVar.m6264b();
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m6270e() {
            for (d dVar : this.f5331a) {
                for (int i10 = 0; i10 < dVar.f5330c; i10++) {
                    int i11 = dVar.f5328a + i10;
                    int i12 = dVar.f5329b + i10;
                    int i13 = this.f5334d.areContentsTheSame(i11, i12) ? 1 : 2;
                    this.f5332b[i11] = (i12 << 4) | i13;
                    this.f5333c[i12] = (i11 << 4) | i13;
                }
            }
            if (this.f5337g) {
                m6271f();
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m6271f() {
            int iM6263a = 0;
            for (d dVar : this.f5331a) {
                while (iM6263a < dVar.f5328a) {
                    if (this.f5332b[iM6263a] == 0) {
                        m6269d(iM6263a);
                    }
                    iM6263a++;
                }
                iM6263a = dVar.m6263a();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$f */
    public static abstract class f<T> {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo6272a(T t10, T t11);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo6273b(T t10, T t11);

        /* JADX INFO: renamed from: c */
        public Object m6274c(T t10, T t11) {
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$g */
    public static class g {

        /* JADX INFO: renamed from: a */
        public int f5338a;

        /* JADX INFO: renamed from: b */
        public int f5339b;

        /* JADX INFO: renamed from: c */
        public boolean f5340c;

        public g(int i10, int i11, boolean z10) {
            this.f5338a = i10;
            this.f5339b = i11;
            this.f5340c = z10;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$i */
    public static class i {

        /* JADX INFO: renamed from: a */
        public int f5345a;

        /* JADX INFO: renamed from: b */
        public int f5346b;

        /* JADX INFO: renamed from: c */
        public int f5347c;

        /* JADX INFO: renamed from: d */
        public int f5348d;

        /* JADX INFO: renamed from: e */
        public boolean f5349e;

        /* JADX INFO: renamed from: a */
        public int m6277a() {
            return Math.min(this.f5347c - this.f5345a, this.f5348d - this.f5346b);
        }

        /* JADX INFO: renamed from: b */
        public boolean m6278b() {
            return this.f5348d - this.f5346b != this.f5347c - this.f5345a;
        }

        /* JADX INFO: renamed from: c */
        public boolean m6279c() {
            return this.f5348d - this.f5346b > this.f5347c - this.f5345a;
        }

        /* JADX INFO: renamed from: d */
        public d m6280d() {
            if (!m6278b()) {
                int i10 = this.f5345a;
                return new d(i10, this.f5346b, this.f5347c - i10);
            }
            if (this.f5349e) {
                return new d(this.f5345a, this.f5346b, m6277a());
            }
            boolean zM6279c = m6279c();
            int i11 = this.f5345a;
            return zM6279c ? new d(i11, this.f5346b + 1, m6277a()) : new d(i11 + 1, this.f5346b, m6277a());
        }
    }

    /* JADX INFO: renamed from: a */
    public static i m6254a(h hVar, b bVar, c cVar, c cVar2, int i10) {
        int iM6261b;
        int i11;
        int i12;
        boolean z10 = (hVar.m6276b() - hVar.m6275a()) % 2 == 0;
        int iM6276b = hVar.m6276b() - hVar.m6275a();
        int i13 = -i10;
        for (int i14 = i13; i14 <= i10; i14 += 2) {
            if (i14 == i13 || (i14 != i10 && cVar2.m6261b(i14 + 1) < cVar2.m6261b(i14 - 1))) {
                iM6261b = cVar2.m6261b(i14 + 1);
                i11 = iM6261b;
            } else {
                iM6261b = cVar2.m6261b(i14 - 1);
                i11 = iM6261b - 1;
            }
            int i15 = hVar.f5344d - ((hVar.f5342b - i11) - i14);
            int i16 = (i10 == 0 || i11 != iM6261b) ? i15 : i15 + 1;
            while (i11 > hVar.f5341a && i15 > hVar.f5343c && bVar.areItemsTheSame(i11 - 1, i15 - 1)) {
                i11--;
                i15--;
            }
            cVar2.m6262c(i14, i11);
            if (z10 && (i12 = iM6276b - i14) >= i13 && i12 <= i10 && cVar.m6261b(i12) >= i11) {
                i iVar = new i();
                iVar.f5345a = i11;
                iVar.f5346b = i15;
                iVar.f5347c = iM6261b;
                iVar.f5348d = i16;
                iVar.f5349e = true;
                return iVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static e m6255b(b bVar) {
        return m6256c(bVar, true);
    }

    /* JADX INFO: renamed from: c */
    public static e m6256c(b bVar, boolean z10) {
        int oldListSize = bVar.getOldListSize();
        int newListSize = bVar.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new h(0, oldListSize, 0, newListSize));
        int i10 = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        c cVar = new c(i10);
        c cVar2 = new c(i10);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            h hVar = (h) arrayList2.remove(arrayList2.size() - 1);
            i iVarM6258e = m6258e(hVar, bVar, cVar, cVar2);
            if (iVarM6258e != null) {
                if (iVarM6258e.m6277a() > 0) {
                    arrayList.add(iVarM6258e.m6280d());
                }
                h hVar2 = arrayList3.isEmpty() ? new h() : (h) arrayList3.remove(arrayList3.size() - 1);
                hVar2.f5341a = hVar.f5341a;
                hVar2.f5343c = hVar.f5343c;
                hVar2.f5342b = iVarM6258e.f5345a;
                hVar2.f5344d = iVarM6258e.f5346b;
                arrayList2.add(hVar2);
                hVar.f5342b = hVar.f5342b;
                hVar.f5344d = hVar.f5344d;
                hVar.f5341a = iVarM6258e.f5347c;
                hVar.f5343c = iVarM6258e.f5348d;
                arrayList2.add(hVar);
            } else {
                arrayList3.add(hVar);
            }
        }
        Collections.sort(arrayList, f5325a);
        return new e(bVar, arrayList, cVar.m6260a(), cVar2.m6260a(), z10);
    }

    /* JADX INFO: renamed from: d */
    public static i m6257d(h hVar, b bVar, c cVar, c cVar2, int i10) {
        int iM6261b;
        int i11;
        int i12;
        boolean z10 = Math.abs(hVar.m6276b() - hVar.m6275a()) % 2 == 1;
        int iM6276b = hVar.m6276b() - hVar.m6275a();
        int i13 = -i10;
        for (int i14 = i13; i14 <= i10; i14 += 2) {
            if (i14 == i13 || (i14 != i10 && cVar.m6261b(i14 + 1) > cVar.m6261b(i14 - 1))) {
                iM6261b = cVar.m6261b(i14 + 1);
                i11 = iM6261b;
            } else {
                iM6261b = cVar.m6261b(i14 - 1);
                i11 = iM6261b + 1;
            }
            int i15 = (hVar.f5343c + (i11 - hVar.f5341a)) - i14;
            int i16 = (i10 == 0 || i11 != iM6261b) ? i15 : i15 - 1;
            while (i11 < hVar.f5342b && i15 < hVar.f5344d && bVar.areItemsTheSame(i11, i15)) {
                i11++;
                i15++;
            }
            cVar.m6262c(i14, i11);
            if (z10 && (i12 = iM6276b - i14) >= i13 + 1 && i12 <= i10 - 1 && cVar2.m6261b(i12) <= i11) {
                i iVar = new i();
                iVar.f5345a = iM6261b;
                iVar.f5346b = i16;
                iVar.f5347c = i11;
                iVar.f5348d = i15;
                iVar.f5349e = false;
                return iVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static i m6258e(h hVar, b bVar, c cVar, c cVar2) {
        if (hVar.m6276b() >= 1 && hVar.m6275a() >= 1) {
            int iM6276b = ((hVar.m6276b() + hVar.m6275a()) + 1) / 2;
            cVar.m6262c(1, hVar.f5341a);
            cVar2.m6262c(1, hVar.f5342b);
            for (int i10 = 0; i10 < iM6276b; i10++) {
                i iVarM6257d = m6257d(hVar, bVar, cVar, cVar2, i10);
                if (iVarM6257d != null) {
                    return iVarM6257d;
                }
                i iVarM6254a = m6254a(hVar, bVar, cVar, cVar2, i10);
                if (iVarM6254a != null) {
                    return iVarM6254a;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$h */
    public static class h {

        /* JADX INFO: renamed from: a */
        public int f5341a;

        /* JADX INFO: renamed from: b */
        public int f5342b;

        /* JADX INFO: renamed from: c */
        public int f5343c;

        /* JADX INFO: renamed from: d */
        public int f5344d;

        public h(int i10, int i11, int i12, int i13) {
            this.f5341a = i10;
            this.f5342b = i11;
            this.f5343c = i12;
            this.f5344d = i13;
        }

        /* JADX INFO: renamed from: a */
        public int m6275a() {
            return this.f5344d - this.f5343c;
        }

        /* JADX INFO: renamed from: b */
        public int m6276b() {
            return this.f5342b - this.f5341a;
        }

        public h() {
        }
    }
}
