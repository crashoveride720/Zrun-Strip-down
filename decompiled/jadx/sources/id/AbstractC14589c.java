package id;

import java.util.Arrays;
import java.util.Comparator;
import p456ld.C15678a;
import p603rc.C18077o0;
import p640tb.C18822o1;

/* JADX INFO: renamed from: id.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC14589c implements InterfaceC14603q {

    /* JADX INFO: renamed from: a */
    public final C18077o0 f79861a;

    /* JADX INFO: renamed from: b */
    public final int f79862b;

    /* JADX INFO: renamed from: c */
    public final int[] f79863c;

    /* JADX INFO: renamed from: d */
    public final int f79864d;

    /* JADX INFO: renamed from: e */
    public final C18822o1[] f79865e;

    /* JADX INFO: renamed from: f */
    public final long[] f79866f;

    /* JADX INFO: renamed from: g */
    public int f79867g;

    public AbstractC14589c(C18077o0 c18077o0, int[] iArr, int i10) {
        C18822o1[] c18822o1Arr;
        int i11 = 0;
        C15678a.m80394f(iArr.length > 0);
        this.f79864d = i10;
        this.f79861a = (C18077o0) C15678a.m80393e(c18077o0);
        int length = iArr.length;
        this.f79862b = length;
        this.f79865e = new C18822o1[length];
        int i12 = 0;
        while (true) {
            int length2 = iArr.length;
            c18822o1Arr = this.f79865e;
            if (i12 >= length2) {
                break;
            }
            c18822o1Arr[i12] = c18077o0.m88217b(iArr[i12]);
            i12++;
        }
        Arrays.sort(c18822o1Arr, new Comparator() { // from class: id.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC14589c.m75942m((C18822o1) obj, (C18822o1) obj2);
            }
        });
        this.f79863c = new int[this.f79862b];
        while (true) {
            int i13 = this.f79862b;
            if (i11 >= i13) {
                this.f79866f = new long[i13];
                return;
            } else {
                this.f79863c[i11] = c18077o0.m88218c(this.f79865e[i11]);
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ int m75942m(C18822o1 c18822o1, C18822o1 c18822o2) {
        return c18822o2.f95610h - c18822o1.f95610h;
    }

    @Override // id.InterfaceC14606t
    /* JADX INFO: renamed from: a */
    public final C18822o1 mo75943a(int i10) {
        return this.f79865e[i10];
    }

    @Override // id.InterfaceC14606t
    /* JADX INFO: renamed from: b */
    public final int mo75944b(int i10) {
        return this.f79863c[i10];
    }

    @Override // id.InterfaceC14606t
    /* JADX INFO: renamed from: c */
    public final int mo75945c(int i10) {
        for (int i11 = 0; i11 < this.f79862b; i11++) {
            if (this.f79863c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // id.InterfaceC14603q
    /* JADX INFO: renamed from: d */
    public void mo75924d() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC14589c abstractC14589c = (AbstractC14589c) obj;
            if (this.f79861a == abstractC14589c.f79861a && Arrays.equals(this.f79863c, abstractC14589c.f79863c)) {
                return true;
            }
        }
        return false;
    }

    @Override // id.InterfaceC14603q
    /* JADX INFO: renamed from: f */
    public void mo75926f(float f10) {
    }

    @Override // id.InterfaceC14606t
    /* JADX INFO: renamed from: h */
    public final C18077o0 mo75946h() {
        return this.f79861a;
    }

    public int hashCode() {
        if (this.f79867g == 0) {
            this.f79867g = (System.identityHashCode(this.f79861a) * 31) + Arrays.hashCode(this.f79863c);
        }
        return this.f79867g;
    }

    @Override // id.InterfaceC14603q
    /* JADX INFO: renamed from: j */
    public void mo75927j() {
    }

    @Override // id.InterfaceC14603q
    /* JADX INFO: renamed from: k */
    public final C18822o1 mo75947k() {
        return this.f79865e[mo75925e()];
    }

    @Override // id.InterfaceC14606t
    public final int length() {
        return this.f79863c.length;
    }
}
