package p603rc;

import android.os.Bundle;
import java.util.Arrays;
import kg.AbstractC15407z;
import p456ld.C15678a;
import p456ld.C15682c;
import p456ld.C15710s;
import p640tb.C18822o1;
import p640tb.InterfaceC18790i;

/* JADX INFO: renamed from: rc.o0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18077o0 implements InterfaceC18790i {

    /* JADX INFO: renamed from: e */
    public static final InterfaceC18790i.a<C18077o0> f92956e = new InterfaceC18790i.a() { // from class: rc.n0
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C18077o0.m88212a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f92957a;

    /* JADX INFO: renamed from: b */
    public final String f92958b;

    /* JADX INFO: renamed from: c */
    public final C18822o1[] f92959c;

    /* JADX INFO: renamed from: d */
    public int f92960d;

    public C18077o0(String str, C18822o1... c18822o1Arr) {
        C15678a.m80389a(c18822o1Arr.length > 0);
        this.f92958b = str;
        this.f92959c = c18822o1Arr;
        this.f92957a = c18822o1Arr.length;
        m88219h();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C18077o0 m88212a(Bundle bundle) {
        return new C18077o0(bundle.getString(m88213d(1), ""), (C18822o1[]) C15682c.m80464c(C18822o1.f95596H, bundle.getParcelableArrayList(m88213d(0)), AbstractC15407z.m79719C()).toArray(new C18822o1[0]));
    }

    /* JADX INFO: renamed from: d */
    private static String m88213d(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: e */
    public static void m88214e(String str, String str2, String str3, int i10) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 78 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb2.append("Different ");
        sb2.append(str);
        sb2.append(" combined in one TrackGroup: '");
        sb2.append(str2);
        sb2.append("' (track 0) and '");
        sb2.append(str3);
        sb2.append("' (track ");
        sb2.append(i10);
        sb2.append(")");
        C15710s.m80712d("TrackGroup", "", new IllegalStateException(sb2.toString()));
    }

    /* JADX INFO: renamed from: f */
    public static String m88215f(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    /* JADX INFO: renamed from: g */
    public static int m88216g(int i10) {
        return i10 | 16384;
    }

    /* JADX INFO: renamed from: b */
    public C18822o1 m88217b(int i10) {
        return this.f92959c[i10];
    }

    /* JADX INFO: renamed from: c */
    public int m88218c(C18822o1 c18822o1) {
        int i10 = 0;
        while (true) {
            C18822o1[] c18822o1Arr = this.f92959c;
            if (i10 >= c18822o1Arr.length) {
                return -1;
            }
            if (c18822o1 == c18822o1Arr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C18077o0.class == obj.getClass()) {
            C18077o0 c18077o0 = (C18077o0) obj;
            if (this.f92957a == c18077o0.f92957a && this.f92958b.equals(c18077o0.f92958b) && Arrays.equals(this.f92959c, c18077o0.f92959c)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final void m88219h() {
        String strM88215f = m88215f(this.f92959c[0].f95605c);
        int iM88216g = m88216g(this.f92959c[0].f95607e);
        int i10 = 1;
        while (true) {
            C18822o1[] c18822o1Arr = this.f92959c;
            if (i10 >= c18822o1Arr.length) {
                return;
            }
            boolean zEquals = strM88215f.equals(m88215f(c18822o1Arr[i10].f95605c));
            C18822o1[] c18822o1Arr2 = this.f92959c;
            if (!zEquals) {
                m88214e("languages", c18822o1Arr2[0].f95605c, c18822o1Arr2[i10].f95605c, i10);
                return;
            } else {
                if (iM88216g != m88216g(c18822o1Arr2[i10].f95607e)) {
                    m88214e("role flags", Integer.toBinaryString(this.f92959c[0].f95607e), Integer.toBinaryString(this.f92959c[i10].f95607e), i10);
                    return;
                }
                i10++;
            }
        }
    }

    public int hashCode() {
        if (this.f92960d == 0) {
            this.f92960d = ((527 + this.f92958b.hashCode()) * 31) + Arrays.hashCode(this.f92959c);
        }
        return this.f92960d;
    }
}
