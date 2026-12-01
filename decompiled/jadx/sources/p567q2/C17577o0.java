package p567q2;

import androidx.media3.common.C1072a;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15407z;
import ng.C16470a;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C17577o0 {

    /* JADX INFO: renamed from: b */
    public static final C17577o0 f89686b = new C17577o0(AbstractC15407z.m79719C());

    /* JADX INFO: renamed from: c */
    public static final String f89687c = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: a */
    public final AbstractC15407z<a> f89688a;

    /* JADX INFO: renamed from: q2.o0$a */
    public static final class a {

        /* JADX INFO: renamed from: f */
        public static final String f89689f = C18643w0.m90449t0(0);

        /* JADX INFO: renamed from: g */
        public static final String f89690g = C18643w0.m90449t0(1);

        /* JADX INFO: renamed from: h */
        public static final String f89691h = C18643w0.m90449t0(3);

        /* JADX INFO: renamed from: i */
        public static final String f89692i = C18643w0.m90449t0(4);

        /* JADX INFO: renamed from: a */
        public final int f89693a;

        /* JADX INFO: renamed from: b */
        public final C17571l0 f89694b;

        /* JADX INFO: renamed from: c */
        public final boolean f89695c;

        /* JADX INFO: renamed from: d */
        public final int[] f89696d;

        /* JADX INFO: renamed from: e */
        public final boolean[] f89697e;

        public a(C17571l0 c17571l0, boolean z10, int[] iArr, boolean[] zArr) {
            int i10 = c17571l0.f89556a;
            this.f89693a = i10;
            boolean z11 = false;
            C18598a.m90012a(i10 == iArr.length && i10 == zArr.length);
            this.f89694b = c17571l0;
            if (z10 && i10 > 1) {
                z11 = true;
            }
            this.f89695c = z11;
            this.f89696d = (int[]) iArr.clone();
            this.f89697e = (boolean[]) zArr.clone();
        }

        /* JADX INFO: renamed from: a */
        public C1072a m85824a(int i10) {
            return this.f89694b.m85769a(i10);
        }

        /* JADX INFO: renamed from: b */
        public int m85825b() {
            return this.f89694b.f89558c;
        }

        /* JADX INFO: renamed from: c */
        public boolean m85826c() {
            return C16470a.m82768a(this.f89697e, true);
        }

        /* JADX INFO: renamed from: d */
        public boolean m85827d(int i10) {
            return this.f89697e[i10];
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f89695c == aVar.f89695c && this.f89694b.equals(aVar.f89694b) && Arrays.equals(this.f89696d, aVar.f89696d) && Arrays.equals(this.f89697e, aVar.f89697e)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f89694b.hashCode() * 31) + (this.f89695c ? 1 : 0)) * 31) + Arrays.hashCode(this.f89696d)) * 31) + Arrays.hashCode(this.f89697e);
        }
    }

    public C17577o0(List<a> list) {
        this.f89688a = AbstractC15407z.m79735w(list);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC15407z<a> m85822a() {
        return this.f89688a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m85823b(int i10) {
        for (int i11 = 0; i11 < this.f89688a.size(); i11++) {
            a aVar = this.f89688a.get(i11);
            if (aVar.m85826c() && aVar.m85825b() == i10) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C17577o0.class != obj.getClass()) {
            return false;
        }
        return this.f89688a.equals(((C17577o0) obj).f89688a);
    }

    public int hashCode() {
        return this.f89688a.hashCode();
    }
}
