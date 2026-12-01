package p614rp;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.C15509j;
import p490n6.C16412h0;
import p765yn.AbstractC20776d;
import p765yn.C20796n;
import p765yn.C20803r;
import p765yn.C20807v;

/* JADX INFO: renamed from: rp.j0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C18232j0 extends AbstractC20776d<C18241o> implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final a f93344d = new a(null);

    /* JADX INFO: renamed from: b */
    public final C18241o[] f93345b;

    /* JADX INFO: renamed from: c */
    public final int[] f93346c;

    public C18232j0(C18241o[] c18241oArr, int[] iArr) {
        this.f93345b = c18241oArr;
        this.f93346c = iArr;
    }

    /* JADX INFO: renamed from: s */
    public static final C18232j0 m88676s(C18241o... c18241oArr) {
        return f93344d.m88686d(c18241oArr);
    }

    @Override // p765yn.AbstractC20772b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C18241o) {
            return m88677h((C18241o) obj);
        }
        return false;
    }

    @Override // p765yn.AbstractC20772b
    /* JADX INFO: renamed from: g */
    public int mo73171g() {
        return this.f93345b.length;
    }

    /* JADX INFO: renamed from: h */
    public /* bridge */ boolean m88677h(C18241o c18241o) {
        return super.contains(c18241o);
    }

    @Override // p765yn.AbstractC20776d, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public C18241o get(int i10) {
        return this.f93345b[i10];
    }

    @Override // p765yn.AbstractC20776d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C18241o) {
            return m88681q((C18241o) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public final C18241o[] m88679j() {
        return this.f93345b;
    }

    @Override // p765yn.AbstractC20776d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C18241o) {
            return m88682r((C18241o) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: o */
    public final int[] m88680o() {
        return this.f93346c;
    }

    /* JADX INFO: renamed from: q */
    public /* bridge */ int m88681q(C18241o c18241o) {
        return super.indexOf(c18241o);
    }

    /* JADX INFO: renamed from: r */
    public /* bridge */ int m88682r(C18241o c18241o) {
        return super.lastIndexOf(c18241o);
    }

    /* JADX INFO: renamed from: rp.j0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m88683b(a aVar, long j10, C18231j c18231j, int i10, List list, int i11, int i12, List list2, int i13, Object obj) throws IOException {
            if ((i13 & 1) != 0) {
                j10 = 0;
            }
            aVar.m88684a(j10, c18231j, (i13 & 4) != 0 ? 0 : i10, list, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? list.size() : i12, list2);
        }

        /* JADX INFO: renamed from: a */
        public final void m88684a(long j10, C18231j c18231j, int i10, List<? extends C18241o> list, int i11, int i12, List<Integer> list2) throws IOException {
            int i13;
            int i14;
            int i15;
            long j11;
            int i16 = i10;
            if (i11 >= i12) {
                C16412h0.m82600a("Failed requirement.");
                return;
            }
            for (int i17 = i11; i17 < i12; i17++) {
                if (list.get(i17).m88719F() < i16) {
                    C16412h0.m82600a("Failed requirement.");
                    return;
                }
            }
            C18241o c18241o = list.get(i11);
            C18241o c18241o2 = list.get(i12 - 1);
            if (i16 == c18241o.m88719F()) {
                int iIntValue = list2.get(i11).intValue();
                int i18 = i11 + 1;
                C18241o c18241o3 = list.get(i18);
                i13 = i18;
                i14 = iIntValue;
                c18241o = c18241o3;
            } else {
                i13 = i11;
                i14 = -1;
            }
            if (c18241o.m88730f(i16) == c18241o2.m88730f(i16)) {
                int iMin = Math.min(c18241o.m88719F(), c18241o2.m88719F());
                int i19 = 0;
                for (int i20 = i16; i20 < iMin && c18241o.m88730f(i20) == c18241o2.m88730f(i20); i20++) {
                    i19++;
                }
                long jM88685c = j10 + m88685c(c18231j) + ((long) 2) + ((long) i19) + 1;
                c18231j.writeInt(-i19);
                c18231j.writeInt(i14);
                int i21 = i16 + i19;
                while (i16 < i21) {
                    c18231j.writeInt(c18241o.m88730f(i16) & 255);
                    i16++;
                }
                if (i13 + 1 == i12) {
                    if (i21 == list.get(i13).m88719F()) {
                        c18231j.writeInt(list2.get(i13).intValue());
                        return;
                    } else {
                        C18248r0.m88772a("Check failed.");
                        return;
                    }
                }
                C18231j c18231j2 = new C18231j();
                c18231j.writeInt(((int) (m88685c(c18231j2) + jM88685c)) * (-1));
                m88684a(jM88685c, c18231j2, i21, list, i13, i12, list2);
                c18231j.mo88658r0(c18231j2);
                return;
            }
            int i22 = 1;
            for (int i23 = i13 + 1; i23 < i12; i23++) {
                if (list.get(i23 - 1).m88730f(i16) != list.get(i23).m88730f(i16)) {
                    i22++;
                }
            }
            long jM88685c2 = j10 + m88685c(c18231j) + ((long) 2) + ((long) (i22 * 2));
            c18231j.writeInt(i22);
            c18231j.writeInt(i14);
            for (int i24 = i13; i24 < i12; i24++) {
                byte bM88730f = list.get(i24).m88730f(i16);
                if (i24 == i13 || bM88730f != list.get(i24 - 1).m88730f(i16)) {
                    c18231j.writeInt(bM88730f & 255);
                }
            }
            C18231j c18231j3 = new C18231j();
            while (i13 < i12) {
                byte bM88730f2 = list.get(i13).m88730f(i16);
                int i25 = i13 + 1;
                int i26 = i25;
                while (true) {
                    if (i26 >= i12) {
                        i15 = i12;
                        break;
                    } else {
                        if (bM88730f2 != list.get(i26).m88730f(i16)) {
                            i15 = i26;
                            break;
                        }
                        i26++;
                    }
                }
                if (i25 == i15 && i16 + 1 == list.get(i13).m88719F()) {
                    c18231j.writeInt(list2.get(i13).intValue());
                    j11 = jM88685c2;
                } else {
                    c18231j.writeInt(((int) (m88685c(c18231j3) + jM88685c2)) * (-1));
                    j11 = jM88685c2;
                    m88684a(j11, c18231j3, i16 + 1, list, i13, i15, list2);
                }
                jM88685c2 = j11;
                i13 = i15;
            }
            c18231j.mo88658r0(c18231j3);
        }

        /* JADX INFO: renamed from: c */
        public final long m88685c(C18231j c18231j) {
            return c18231j.size() / ((long) 4);
        }

        /* JADX INFO: renamed from: d */
        public final C18232j0 m88686d(C18241o... c18241oArr) throws IOException {
            c18241oArr.getClass();
            C15509j c15509j = null;
            if (c18241oArr.length == 0) {
                return new C18232j0(new C18241o[0], new int[]{0, -1}, c15509j);
            }
            List listM97697m0 = C20796n.m97697m0(c18241oArr);
            C20807v.m97738y(listM97697m0);
            int size = listM97697m0.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(-1);
            }
            int length = c18241oArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                arrayList.set(C20803r.m97724k(listM97697m0, c18241oArr[i11], 0, 0, 6, null), Integer.valueOf(i12));
                i11++;
                i12++;
            }
            if (((C18241o) listM97697m0.get(0)).m88719F() <= 0) {
                C16412h0.m82600a("the empty byte string is not a supported option");
                return null;
            }
            int i13 = 0;
            while (i13 < listM97697m0.size()) {
                C18241o c18241o = (C18241o) listM97697m0.get(i13);
                int i14 = i13 + 1;
                int i15 = i14;
                while (i15 < listM97697m0.size()) {
                    C18241o c18241o2 = (C18241o) listM97697m0.get(i15);
                    if (!c18241o2.m88720G(c18241o)) {
                        break;
                    }
                    if (c18241o2.m88719F() == c18241o.m88719F()) {
                        C18230i0.m88597a("duplicate option: ", c18241o2);
                        return null;
                    }
                    if (((Number) arrayList.get(i15)).intValue() > ((Number) arrayList.get(i13)).intValue()) {
                        listM97697m0.remove(i15);
                        ((Number) arrayList.remove(i15)).intValue();
                    } else {
                        i15++;
                    }
                }
                i13 = i14;
            }
            C18231j c18231j = new C18231j();
            m88683b(this, 0L, c18231j, 0, listM97697m0, 0, 0, arrayList, 53, null);
            int iM88685c = (int) m88685c(c18231j);
            int[] iArr = new int[iM88685c];
            for (int i16 = 0; i16 < iM88685c; i16++) {
                iArr[i16] = c18231j.readInt();
            }
            return new C18232j0((C18241o[]) Arrays.copyOf(c18241oArr, c18241oArr.length), iArr, c15509j);
        }

        public a() {
        }
    }

    public /* synthetic */ C18232j0(C18241o[] c18241oArr, int[] iArr, C15509j c15509j) {
        this(c18241oArr, iArr);
    }
}
