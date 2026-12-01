package p620s4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p405j4.InterfaceC14745k;
import p618s2.C18339a;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: s4.j */
/* JADX INFO: loaded from: classes.dex */
public final class C18363j implements InterfaceC14745k {

    /* JADX INFO: renamed from: a */
    public final List<C18357d> f93756a;

    /* JADX INFO: renamed from: b */
    public final long[] f93757b;

    /* JADX INFO: renamed from: c */
    public final long[] f93758c;

    public C18363j(List<C18357d> list) {
        this.f93756a = Collections.unmodifiableList(new ArrayList(list));
        this.f93757b = new long[list.size() * 2];
        for (int i10 = 0; i10 < list.size(); i10++) {
            C18357d c18357d = list.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.f93757b;
            jArr[i11] = c18357d.f93727b;
            jArr[i11 + 1] = c18357d.f93728c;
        }
        long[] jArr2 = this.f93757b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f93758c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: a */
    public int mo76464a(long j10) {
        int iM90411d = C18643w0.m90411d(this.f93758c, j10, false, false);
        if (iM90411d < this.f93758c.length) {
            return iM90411d;
        }
        return -1;
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: b */
    public List<C18339a> mo76465b(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < this.f93756a.size(); i10++) {
            long[] jArr = this.f93757b;
            int i11 = i10 * 2;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                C18357d c18357d = this.f93756a.get(i10);
                C18339a c18339a = c18357d.f93726a;
                if (c18339a.f93618e == -3.4028235E38f) {
                    arrayList2.add(c18357d);
                } else {
                    arrayList.add(c18339a);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: s4.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((C18357d) obj).f93727b, ((C18357d) obj2).f93727b);
            }
        });
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            arrayList.add(((C18357d) arrayList2.get(i12)).f93726a.m89002a().m89012h((-1) - i12, 1).m89005a());
        }
        return arrayList;
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: c */
    public long mo76466c(int i10) {
        C18598a.m90012a(i10 >= 0);
        C18598a.m90012a(i10 < this.f93758c.length);
        return this.f93758c[i10];
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: d */
    public int mo76467d() {
        return this.f93758c.length;
    }
}
