package p603rc;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: renamed from: rc.k0 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC18069k0 {
    /* JADX INFO: renamed from: a */
    InterfaceC18069k0 mo88177a(int i10, int i11);

    /* JADX INFO: renamed from: b */
    int mo88178b(int i10);

    /* JADX INFO: renamed from: c */
    int mo88179c(int i10);

    /* JADX INFO: renamed from: d */
    int mo88180d();

    /* JADX INFO: renamed from: e */
    InterfaceC18069k0 mo88181e();

    /* JADX INFO: renamed from: f */
    int mo88182f();

    /* JADX INFO: renamed from: g */
    InterfaceC18069k0 mo88183g(int i10, int i11);

    int getLength();

    /* JADX INFO: renamed from: rc.k0$a */
    public static class a implements InterfaceC18069k0 {

        /* JADX INFO: renamed from: a */
        public final Random f92900a;

        /* JADX INFO: renamed from: b */
        public final int[] f92901b;

        /* JADX INFO: renamed from: c */
        public final int[] f92902c;

        public a(int[] iArr, Random random) {
            this.f92901b = iArr;
            this.f92900a = random;
            this.f92902c = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f92902c[iArr[i10]] = i10;
            }
        }

        /* JADX INFO: renamed from: h */
        public static int[] m88184h(int i10, Random random) {
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i11 + 1;
                int iNextInt = random.nextInt(i12);
                iArr[i11] = iArr[iNextInt];
                iArr[iNextInt] = i11;
                i11 = i12;
            }
            return iArr;
        }

        @Override // p603rc.InterfaceC18069k0
        /* JADX INFO: renamed from: a */
        public InterfaceC18069k0 mo88177a(int i10, int i11) {
            int i12 = i11 - i10;
            int[] iArr = new int[this.f92901b.length - i12];
            int i13 = 0;
            int i14 = 0;
            while (true) {
                int[] iArr2 = this.f92901b;
                if (i13 >= iArr2.length) {
                    return new a(iArr, new Random(this.f92900a.nextLong()));
                }
                int i15 = iArr2[i13];
                if (i15 < i10 || i15 >= i11) {
                    int i16 = i13 - i14;
                    if (i15 >= i10) {
                        i15 -= i12;
                    }
                    iArr[i16] = i15;
                } else {
                    i14++;
                }
                i13++;
            }
        }

        @Override // p603rc.InterfaceC18069k0
        /* JADX INFO: renamed from: b */
        public int mo88178b(int i10) {
            int i11 = this.f92902c[i10] - 1;
            if (i11 >= 0) {
                return this.f92901b[i11];
            }
            return -1;
        }

        @Override // p603rc.InterfaceC18069k0
        /* JADX INFO: renamed from: c */
        public int mo88179c(int i10) {
            int i11 = this.f92902c[i10] + 1;
            int[] iArr = this.f92901b;
            if (i11 < iArr.length) {
                return iArr[i11];
            }
            return -1;
        }

        @Override // p603rc.InterfaceC18069k0
        /* JADX INFO: renamed from: d */
        public int mo88180d() {
            int[] iArr = this.f92901b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // p603rc.InterfaceC18069k0
        /* JADX INFO: renamed from: e */
        public InterfaceC18069k0 mo88181e() {
            return new a(0, new Random(this.f92900a.nextLong()));
        }

        @Override // p603rc.InterfaceC18069k0
        /* JADX INFO: renamed from: f */
        public int mo88182f() {
            int[] iArr = this.f92901b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // p603rc.InterfaceC18069k0
        /* JADX INFO: renamed from: g */
        public InterfaceC18069k0 mo88183g(int i10, int i11) {
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int i12 = 0;
            int i13 = 0;
            while (i13 < i11) {
                iArr[i13] = this.f92900a.nextInt(this.f92901b.length + 1);
                int i14 = i13 + 1;
                int iNextInt = this.f92900a.nextInt(i14);
                iArr2[i13] = iArr2[iNextInt];
                iArr2[iNextInt] = i13 + i10;
                i13 = i14;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f92901b.length + i11];
            int i15 = 0;
            int i16 = 0;
            while (true) {
                int[] iArr4 = this.f92901b;
                if (i12 >= iArr4.length + i11) {
                    return new a(iArr3, new Random(this.f92900a.nextLong()));
                }
                if (i15 >= i11 || i16 != iArr[i15]) {
                    int i17 = i16 + 1;
                    int i18 = iArr4[i16];
                    iArr3[i12] = i18;
                    if (i18 >= i10) {
                        iArr3[i12] = i18 + i11;
                    }
                    i16 = i17;
                } else {
                    iArr3[i12] = iArr2[i15];
                    i15++;
                }
                i12++;
            }
        }

        @Override // p603rc.InterfaceC18069k0
        public int getLength() {
            return this.f92901b.length;
        }

        public a(int i10, Random random) {
            this(m88184h(i10, random), random);
        }

        public a(int i10) {
            this(i10, new Random());
        }
    }
}
