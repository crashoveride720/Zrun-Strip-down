package p321f3;

import kg.AbstractC15407z;
import kg.C15378l0;
import p416jg.InterfaceC14884g;
import p567q2.C17571l0;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: f3.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C13527j1 {

    /* JADX INFO: renamed from: d */
    public static final C13527j1 f75718d = new C13527j1(new C17571l0[0]);

    /* JADX INFO: renamed from: e */
    public static final String f75719e = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: a */
    public final int f75720a;

    /* JADX INFO: renamed from: b */
    public final AbstractC15407z<C17571l0> f75721b;

    /* JADX INFO: renamed from: c */
    public int f75722c;

    public C13527j1(C17571l0... c17571l0Arr) {
        this.f75721b = AbstractC15407z.m79737y(c17571l0Arr);
        this.f75720a = c17571l0Arr.length;
        m72399e();
    }

    /* JADX INFO: renamed from: b */
    public C17571l0 m72396b(int i10) {
        return this.f75721b.get(i10);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC15407z<Integer> m72397c() {
        return AbstractC15407z.m79735w(C15378l0.m79565h(this.f75721b, new InterfaceC14884g() { // from class: f3.i1
            @Override // p416jg.InterfaceC14884g
            public final Object apply(Object obj) {
                return Integer.valueOf(((C17571l0) obj).f89558c);
            }
        }));
    }

    /* JADX INFO: renamed from: d */
    public int m72398d(C17571l0 c17571l0) {
        int iIndexOf = this.f75721b.indexOf(c17571l0);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m72399e() {
        int i10 = 0;
        while (i10 < this.f75721b.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.f75721b.size(); i12++) {
                if (this.f75721b.get(i10).equals(this.f75721b.get(i12))) {
                    C18642w.m90340e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C13527j1.class == obj.getClass()) {
            C13527j1 c13527j1 = (C13527j1) obj;
            if (this.f75720a == c13527j1.f75720a && this.f75721b.equals(c13527j1.f75721b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f75722c == 0) {
            this.f75722c = this.f75721b.hashCode();
        }
        return this.f75722c;
    }

    public String toString() {
        return this.f75721b.toString();
    }
}
