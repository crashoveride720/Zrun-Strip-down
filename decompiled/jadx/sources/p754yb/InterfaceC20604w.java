package p754yb;

import p456ld.C15678a;

/* JADX INFO: renamed from: yb.w */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC20604w {
    /* JADX INFO: renamed from: b */
    a mo9217b(long j10);

    /* JADX INFO: renamed from: d */
    boolean mo9218d();

    /* JADX INFO: renamed from: f */
    long mo9219f();

    /* JADX INFO: renamed from: yb.w$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C20605x f101370a;

        /* JADX INFO: renamed from: b */
        public final C20605x f101371b;

        public a(C20605x c20605x, C20605x c20605x2) {
            this.f101370a = (C20605x) C15678a.m80393e(c20605x);
            this.f101371b = (C20605x) C15678a.m80393e(c20605x2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f101370a.equals(aVar.f101370a) && this.f101371b.equals(aVar.f101371b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f101370a.hashCode() * 31) + this.f101371b.hashCode();
        }

        public String toString() {
            String string;
            String strValueOf = String.valueOf(this.f101370a);
            if (this.f101370a.equals(this.f101371b)) {
                string = "";
            } else {
                String strValueOf2 = String.valueOf(this.f101371b);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 2);
                sb2.append(", ");
                sb2.append(strValueOf2);
                string = sb2.toString();
            }
            StringBuilder sb3 = new StringBuilder(strValueOf.length() + 2 + string.length());
            sb3.append("[");
            sb3.append(strValueOf);
            sb3.append(string);
            sb3.append("]");
            return sb3.toString();
        }

        public a(C20605x c20605x) {
            this(c20605x, c20605x);
        }
    }

    /* JADX INFO: renamed from: yb.w$b */
    public static class b implements InterfaceC20604w {

        /* JADX INFO: renamed from: a */
        public final long f101372a;

        /* JADX INFO: renamed from: b */
        public final a f101373b;

        public b(long j10, long j11) {
            this.f101372a = j10;
            this.f101373b = new a(j11 == 0 ? C20605x.f101374c : new C20605x(0L, j11));
        }

        @Override // p754yb.InterfaceC20604w
        /* JADX INFO: renamed from: b */
        public a mo9217b(long j10) {
            return this.f101373b;
        }

        @Override // p754yb.InterfaceC20604w
        /* JADX INFO: renamed from: d */
        public boolean mo9218d() {
            return false;
        }

        @Override // p754yb.InterfaceC20604w
        /* JADX INFO: renamed from: f */
        public long mo9219f() {
            return this.f101372a;
        }

        public b(long j10) {
            this(j10, 0L);
        }
    }
}
