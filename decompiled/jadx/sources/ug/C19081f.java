package ug;

import java.util.Iterator;
import java.util.LinkedList;
import p732xg.C20164a;

/* JADX INFO: renamed from: ug.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C19081f {

    /* JADX INFO: renamed from: e */
    public static final C19081f f96749e = new C19081f(AbstractC19082g.f96754b, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f96750a;

    /* JADX INFO: renamed from: b */
    public final AbstractC19082g f96751b;

    /* JADX INFO: renamed from: c */
    public final int f96752c;

    /* JADX INFO: renamed from: d */
    public final int f96753d;

    public C19081f(AbstractC19082g abstractC19082g, int i10, int i11, int i12) {
        this.f96751b = abstractC19082g;
        this.f96750a = i10;
        this.f96752c = i11;
        this.f96753d = i12;
    }

    /* JADX INFO: renamed from: b */
    public static int m92492b(C19081f c19081f) {
        int i10 = c19081f.f96752c;
        if (i10 > 62) {
            return 21;
        }
        if (i10 > 31) {
            return 20;
        }
        return i10 > 0 ? 10 : 0;
    }

    /* JADX INFO: renamed from: a */
    public C19081f m92493a(int i10) {
        int i11;
        AbstractC19082g abstractC19082gM92502a = this.f96751b;
        int i12 = this.f96750a;
        int i13 = this.f96753d;
        if (i12 == 4 || i12 == 2) {
            int i14 = C19079d.f96742c[i12][0];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            abstractC19082gM92502a = abstractC19082gM92502a.m92502a(i15, i16);
            i13 += i16;
            i12 = 0;
        }
        int i17 = this.f96752c;
        if (i17 == 0 || i17 == 31) {
            i11 = 18;
        } else {
            i11 = i17 == 62 ? 9 : 8;
        }
        C19081f c19081f = new C19081f(abstractC19082gM92502a, i12, i17 + 1, i13 + i11);
        return c19081f.f96752c == 2078 ? c19081f.m92494c(i10 + 1) : c19081f;
    }

    /* JADX INFO: renamed from: c */
    public C19081f m92494c(int i10) {
        int i11 = this.f96752c;
        return i11 == 0 ? this : new C19081f(this.f96751b.m92503b(i10 - i11, i11), this.f96750a, 0, this.f96753d);
    }

    /* JADX INFO: renamed from: d */
    public int m92495d() {
        return this.f96752c;
    }

    /* JADX INFO: renamed from: e */
    public int m92496e() {
        return this.f96753d;
    }

    /* JADX INFO: renamed from: f */
    public int m92497f() {
        return this.f96750a;
    }

    /* JADX INFO: renamed from: g */
    public boolean m92498g(C19081f c19081f) {
        int iM92492b = this.f96753d + (C19079d.f96742c[this.f96750a][c19081f.f96750a] >> 16);
        int i10 = this.f96752c;
        int i11 = c19081f.f96752c;
        if (i10 < i11) {
            iM92492b += m92492b(c19081f) - m92492b(this);
        } else if (i10 > i11 && i11 > 0) {
            iM92492b += 10;
        }
        return iM92492b <= c19081f.f96753d;
    }

    /* JADX INFO: renamed from: h */
    public C19081f m92499h(int i10, int i11) {
        int i12 = this.f96753d;
        AbstractC19082g abstractC19082gM92502a = this.f96751b;
        int i13 = this.f96750a;
        if (i10 != i13) {
            int i14 = C19079d.f96742c[i13][i10];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            abstractC19082gM92502a = abstractC19082gM92502a.m92502a(i15, i16);
            i12 += i16;
        }
        int i17 = i10 == 2 ? 4 : 5;
        return new C19081f(abstractC19082gM92502a.m92502a(i11, i17), i10, 0, i12 + i17);
    }

    /* JADX INFO: renamed from: i */
    public C19081f m92500i(int i10, int i11) {
        AbstractC19082g abstractC19082g = this.f96751b;
        int i12 = this.f96750a;
        int i13 = i12 == 2 ? 4 : 5;
        return new C19081f(abstractC19082g.m92502a(C19079d.f96744e[i12][i10], i13).m92502a(i11, 5), this.f96750a, 0, this.f96753d + i13 + 5);
    }

    /* JADX INFO: renamed from: j */
    public C20164a m92501j(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (AbstractC19082g abstractC19082gM92504d = m92494c(bArr.length).f96751b; abstractC19082gM92504d != null; abstractC19082gM92504d = abstractC19082gM92504d.m92504d()) {
            linkedList.addFirst(abstractC19082gM92504d);
        }
        C20164a c20164a = new C20164a();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((AbstractC19082g) it.next()).mo92475c(c20164a, bArr);
        }
        return c20164a;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", C19079d.f96741b[this.f96750a], Integer.valueOf(this.f96753d), Integer.valueOf(this.f96752c));
    }
}
