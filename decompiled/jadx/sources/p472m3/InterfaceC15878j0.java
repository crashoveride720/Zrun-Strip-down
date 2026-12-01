package p472m3;

import p631t2.C18598a;

/* JADX INFO: renamed from: m3.j0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC15878j0 {
    /* JADX INFO: renamed from: b */
    a mo72628b(long j10);

    /* JADX INFO: renamed from: d */
    boolean mo72629d();

    /* JADX INFO: renamed from: f */
    long mo72506f();

    /* JADX INFO: renamed from: m3.j0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C15880k0 f84263a;

        /* JADX INFO: renamed from: b */
        public final C15880k0 f84264b;

        public a(C15880k0 c15880k0, C15880k0 c15880k1) {
            this.f84263a = (C15880k0) C18598a.m90016e(c15880k0);
            this.f84264b = (C15880k0) C18598a.m90016e(c15880k1);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f84263a.equals(aVar.f84263a) && this.f84264b.equals(aVar.f84264b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f84263a.hashCode() * 31) + this.f84264b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(this.f84263a);
            if (this.f84263a.equals(this.f84264b)) {
                str = "";
            } else {
                str = ", " + this.f84264b;
            }
            sb2.append(str);
            sb2.append("]");
            return sb2.toString();
        }

        public a(C15880k0 c15880k0) {
            this(c15880k0, c15880k0);
        }
    }

    /* JADX INFO: renamed from: m3.j0$b */
    public static class b implements InterfaceC15878j0 {

        /* JADX INFO: renamed from: a */
        public final long f84265a;

        /* JADX INFO: renamed from: b */
        public final a f84266b;

        public b(long j10, long j11) {
            this.f84265a = j10;
            this.f84266b = new a(j11 == 0 ? C15880k0.f84267c : new C15880k0(0L, j11));
        }

        @Override // p472m3.InterfaceC15878j0
        /* JADX INFO: renamed from: b */
        public a mo72628b(long j10) {
            return this.f84266b;
        }

        @Override // p472m3.InterfaceC15878j0
        /* JADX INFO: renamed from: d */
        public boolean mo72629d() {
            return false;
        }

        @Override // p472m3.InterfaceC15878j0
        /* JADX INFO: renamed from: f */
        public long mo72506f() {
            return this.f84265a;
        }

        public b(long j10) {
            this(j10, 0L);
        }
    }
}
