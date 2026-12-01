package p603rc;

import android.os.Bundle;
import kg.AbstractC15407z;
import p456ld.C15682c;
import p456ld.C15710s;
import p640tb.InterfaceC18790i;

/* JADX INFO: renamed from: rc.q0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18081q0 implements InterfaceC18790i {

    /* JADX INFO: renamed from: d */
    public static final C18081q0 f92966d = new C18081q0(new C18077o0[0]);

    /* JADX INFO: renamed from: e */
    public static final InterfaceC18790i.a<C18081q0> f92967e = new InterfaceC18790i.a() { // from class: rc.p0
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C18081q0.m88222a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f92968a;

    /* JADX INFO: renamed from: b */
    public final AbstractC15407z<C18077o0> f92969b;

    /* JADX INFO: renamed from: c */
    public int f92970c;

    public C18081q0(C18077o0... c18077o0Arr) {
        this.f92969b = AbstractC15407z.m79737y(c18077o0Arr);
        this.f92968a = c18077o0Arr.length;
        m88224e();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C18081q0 m88222a(Bundle bundle) {
        return new C18081q0((C18077o0[]) C15682c.m80464c(C18077o0.f92956e, bundle.getParcelableArrayList(m88223d(0)), AbstractC15407z.m79719C()).toArray(new C18077o0[0]));
    }

    /* JADX INFO: renamed from: d */
    private static String m88223d(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: e */
    private void m88224e() {
        int i10 = 0;
        while (i10 < this.f92969b.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.f92969b.size(); i12++) {
                if (this.f92969b.get(i10).equals(this.f92969b.get(i12))) {
                    C15710s.m80712d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: b */
    public C18077o0 m88225b(int i10) {
        return this.f92969b.get(i10);
    }

    /* JADX INFO: renamed from: c */
    public int m88226c(C18077o0 c18077o0) {
        int iIndexOf = this.f92969b.indexOf(c18077o0);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C18081q0.class == obj.getClass()) {
            C18081q0 c18081q0 = (C18081q0) obj;
            if (this.f92968a == c18081q0.f92968a && this.f92969b.equals(c18081q0.f92969b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f92970c == 0) {
            this.f92970c = this.f92969b.hashCode();
        }
        return this.f92970c;
    }
}
