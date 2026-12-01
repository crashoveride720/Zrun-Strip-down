package p640tb;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15407z;
import ng.C16470a;
import p416jg.C14886i;
import p456ld.C15678a;
import p456ld.C15682c;
import p603rc.C18077o0;

/* JADX INFO: renamed from: tb.q3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18834q3 implements InterfaceC18790i {

    /* JADX INFO: renamed from: b */
    public static final C18834q3 f95693b = new C18834q3(AbstractC15407z.m79719C());

    /* JADX INFO: renamed from: c */
    public static final InterfaceC18790i.a<C18834q3> f95694c = new InterfaceC18790i.a() { // from class: tb.o3
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C18834q3.m91500a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final AbstractC15407z<a> f95695a;

    /* JADX INFO: renamed from: tb.q3$a */
    public static final class a implements InterfaceC18790i {

        /* JADX INFO: renamed from: e */
        public static final InterfaceC18790i.a<a> f95696e = new InterfaceC18790i.a() { // from class: tb.p3
            @Override // p640tb.InterfaceC18790i.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC18790i mo76066a(Bundle bundle) {
                return C18834q3.a.m91504a(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        public final C18077o0 f95697a;

        /* JADX INFO: renamed from: b */
        public final int[] f95698b;

        /* JADX INFO: renamed from: c */
        public final int f95699c;

        /* JADX INFO: renamed from: d */
        public final boolean[] f95700d;

        public a(C18077o0 c18077o0, int[] iArr, int i10, boolean[] zArr) {
            int i11 = c18077o0.f92957a;
            C15678a.m80389a(i11 == iArr.length && i11 == zArr.length);
            this.f95697a = c18077o0;
            this.f95698b = (int[]) iArr.clone();
            this.f95699c = i10;
            this.f95700d = (boolean[]) zArr.clone();
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ a m91504a(Bundle bundle) {
            C18077o0 c18077o0 = (C18077o0) C15682c.m80466e(C18077o0.f92956e, bundle.getBundle(m91505h(0)));
            C15678a.m80393e(c18077o0);
            return new a(c18077o0, (int[]) C14886i.m77269a(bundle.getIntArray(m91505h(1)), new int[c18077o0.f92957a]), bundle.getInt(m91505h(2), -1), (boolean[]) C14886i.m77269a(bundle.getBooleanArray(m91505h(3)), new boolean[c18077o0.f92957a]));
        }

        /* JADX INFO: renamed from: h */
        private static String m91505h(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: renamed from: b */
        public C18077o0 m91506b() {
            return this.f95697a;
        }

        /* JADX INFO: renamed from: c */
        public int m91507c() {
            return this.f95699c;
        }

        /* JADX INFO: renamed from: d */
        public boolean m91508d() {
            return C16470a.m82768a(this.f95700d, true);
        }

        /* JADX INFO: renamed from: e */
        public boolean m91509e(int i10) {
            return this.f95700d[i10];
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f95699c == aVar.f95699c && this.f95697a.equals(aVar.f95697a) && Arrays.equals(this.f95698b, aVar.f95698b) && Arrays.equals(this.f95700d, aVar.f95700d)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public boolean m91510f(int i10) {
            return m91511g(i10, false);
        }

        /* JADX INFO: renamed from: g */
        public boolean m91511g(int i10, boolean z10) {
            int i11 = this.f95698b[i10];
            if (i11 != 4) {
                return z10 && i11 == 3;
            }
            return true;
        }

        public int hashCode() {
            return (((((this.f95697a.hashCode() * 31) + Arrays.hashCode(this.f95698b)) * 31) + this.f95699c) * 31) + Arrays.hashCode(this.f95700d);
        }
    }

    public C18834q3(List<a> list) {
        this.f95695a = AbstractC15407z.m79735w(list);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C18834q3 m91500a(Bundle bundle) {
        return new C18834q3(C15682c.m80464c(a.f95696e, bundle.getParcelableArrayList(m91501d(0)), AbstractC15407z.m79719C()));
    }

    /* JADX INFO: renamed from: d */
    private static String m91501d(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: b */
    public AbstractC15407z<a> m91502b() {
        return this.f95695a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m91503c(int i10) {
        for (int i11 = 0; i11 < this.f95695a.size(); i11++) {
            a aVar = this.f95695a.get(i11);
            if (aVar.m91508d() && aVar.m91507c() == i10) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18834q3.class != obj.getClass()) {
            return false;
        }
        return this.f95695a.equals(((C18834q3) obj).f95695a);
    }

    public int hashCode() {
        return this.f95695a.hashCode();
    }
}
