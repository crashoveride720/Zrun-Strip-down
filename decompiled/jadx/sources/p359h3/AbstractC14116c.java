package p359h3;

import androidx.media3.common.C1072a;
import java.util.Arrays;
import java.util.Comparator;
import p567q2.C17571l0;
import p631t2.C18598a;

/* JADX INFO: renamed from: h3.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC14116c implements InterfaceC14142y {

    /* JADX INFO: renamed from: a */
    public final C17571l0 f77958a;

    /* JADX INFO: renamed from: b */
    public final int f77959b;

    /* JADX INFO: renamed from: c */
    public final int[] f77960c;

    /* JADX INFO: renamed from: d */
    public final int f77961d;

    /* JADX INFO: renamed from: e */
    public final C1072a[] f77962e;

    /* JADX INFO: renamed from: f */
    public final long[] f77963f;

    /* JADX INFO: renamed from: g */
    public int f77964g;

    /* JADX INFO: renamed from: h */
    public boolean f77965h;

    public AbstractC14116c(C17571l0 c17571l0, int[] iArr, int i10) {
        C1072a[] c1072aArr;
        C18598a.m90018g(iArr.length > 0);
        this.f77961d = i10;
        this.f77958a = (C17571l0) C18598a.m90016e(c17571l0);
        int length = iArr.length;
        this.f77959b = length;
        this.f77962e = new C1072a[length];
        int i11 = 0;
        while (true) {
            int length2 = iArr.length;
            c1072aArr = this.f77962e;
            if (i11 >= length2) {
                break;
            }
            c1072aArr[i11] = c17571l0.m85769a(iArr[i11]);
            i11++;
        }
        Arrays.sort(c1072aArr, new Comparator() { // from class: h3.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC14116c.m74362n((C1072a) obj, (C1072a) obj2);
            }
        });
        this.f77960c = new int[this.f77959b];
        int i12 = 0;
        while (true) {
            int i13 = this.f77959b;
            if (i12 >= i13) {
                this.f77963f = new long[i13];
                this.f77965h = false;
                return;
            } else {
                this.f77960c[i12] = c17571l0.m85770b(this.f77962e[i12]);
                i12++;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ int m74362n(C1072a c1072a, C1072a c1072a2) {
        return c1072a2.f4699j - c1072a.f4699j;
    }

    @Override // p359h3.InterfaceC14117c0
    /* JADX INFO: renamed from: a */
    public final C1072a mo72414a(int i10) {
        return this.f77962e[i10];
    }

    @Override // p359h3.InterfaceC14117c0
    /* JADX INFO: renamed from: b */
    public final int mo74341b(int i10) {
        return this.f77960c[i10];
    }

    @Override // p359h3.InterfaceC14117c0
    /* JADX INFO: renamed from: c */
    public final int mo74342c(int i10) {
        for (int i11 = 0; i11 < this.f77959b; i11++) {
            if (this.f77960c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // p359h3.InterfaceC14142y
    /* JADX INFO: renamed from: d */
    public void mo74335d() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC14116c abstractC14116c = (AbstractC14116c) obj;
            if (this.f77958a.equals(abstractC14116c.f77958a) && Arrays.equals(this.f77960c, abstractC14116c.f77960c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p359h3.InterfaceC14142y
    /* JADX INFO: renamed from: f */
    public void mo74337f(float f10) {
    }

    @Override // p359h3.InterfaceC14117c0
    /* JADX INFO: renamed from: h */
    public final C17571l0 mo72415h() {
        return this.f77958a;
    }

    public int hashCode() {
        if (this.f77964g == 0) {
            this.f77964g = (System.identityHashCode(this.f77958a) * 31) + Arrays.hashCode(this.f77960c);
        }
        return this.f77964g;
    }

    @Override // p359h3.InterfaceC14142y
    /* JADX INFO: renamed from: i */
    public void mo74344i(boolean z10) {
        this.f77965h = z10;
    }

    @Override // p359h3.InterfaceC14142y
    /* JADX INFO: renamed from: j */
    public void mo74338j() {
    }

    @Override // p359h3.InterfaceC14142y
    /* JADX INFO: renamed from: k */
    public final C1072a mo72416k() {
        return this.f77962e[mo74336e()];
    }

    @Override // p359h3.InterfaceC14117c0
    public final int length() {
        return this.f77960c.length;
    }

    @Override // p359h3.InterfaceC14142y
    /* JADX INFO: renamed from: m */
    public final int mo74346m() {
        return this.f77960c[mo74336e()];
    }
}
