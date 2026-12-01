package p321f3;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: renamed from: f3.b1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC13503b1 {
    /* JADX INFO: renamed from: a */
    InterfaceC13503b1 mo72266a(int i10, int i11);

    /* JADX INFO: renamed from: b */
    int mo72267b(int i10);

    /* JADX INFO: renamed from: c */
    int mo72268c(int i10);

    /* JADX INFO: renamed from: d */
    int mo72269d();

    /* JADX INFO: renamed from: e */
    InterfaceC13503b1 mo72270e();

    /* JADX INFO: renamed from: f */
    int mo72271f();

    /* JADX INFO: renamed from: g */
    InterfaceC13503b1 mo72272g(int i10, int i11);

    int getLength();

    /* JADX INFO: renamed from: f3.b1$a */
    public static class a implements InterfaceC13503b1 {

        /* JADX INFO: renamed from: a */
        public final Random f75570a;

        /* JADX INFO: renamed from: b */
        public final int[] f75571b;

        /* JADX INFO: renamed from: c */
        public final int[] f75572c;

        public a(int[] iArr, Random random) {
            this.f75571b = iArr;
            this.f75570a = random;
            this.f75572c = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f75572c[iArr[i10]] = i10;
            }
        }

        /* JADX INFO: renamed from: h */
        public static int[] m72273h(int i10, Random random) {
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

        @Override // p321f3.InterfaceC13503b1
        /* JADX INFO: renamed from: a */
        public InterfaceC13503b1 mo72266a(int i10, int i11) {
            int i12 = i11 - i10;
            int[] iArr = new int[this.f75571b.length - i12];
            int i13 = 0;
            int i14 = 0;
            while (true) {
                int[] iArr2 = this.f75571b;
                if (i13 >= iArr2.length) {
                    return new a(iArr, new Random(this.f75570a.nextLong()));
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

        @Override // p321f3.InterfaceC13503b1
        /* JADX INFO: renamed from: b */
        public int mo72267b(int i10) {
            int i11 = this.f75572c[i10] - 1;
            if (i11 >= 0) {
                return this.f75571b[i11];
            }
            return -1;
        }

        @Override // p321f3.InterfaceC13503b1
        /* JADX INFO: renamed from: c */
        public int mo72268c(int i10) {
            int i11 = this.f75572c[i10] + 1;
            int[] iArr = this.f75571b;
            if (i11 < iArr.length) {
                return iArr[i11];
            }
            return -1;
        }

        @Override // p321f3.InterfaceC13503b1
        /* JADX INFO: renamed from: d */
        public int mo72269d() {
            int[] iArr = this.f75571b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // p321f3.InterfaceC13503b1
        /* JADX INFO: renamed from: e */
        public InterfaceC13503b1 mo72270e() {
            return new a(0, new Random(this.f75570a.nextLong()));
        }

        @Override // p321f3.InterfaceC13503b1
        /* JADX INFO: renamed from: f */
        public int mo72271f() {
            int[] iArr = this.f75571b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // p321f3.InterfaceC13503b1
        /* JADX INFO: renamed from: g */
        public InterfaceC13503b1 mo72272g(int i10, int i11) {
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int i12 = 0;
            int i13 = 0;
            while (i13 < i11) {
                iArr[i13] = this.f75570a.nextInt(this.f75571b.length + 1);
                int i14 = i13 + 1;
                int iNextInt = this.f75570a.nextInt(i14);
                iArr2[i13] = iArr2[iNextInt];
                iArr2[iNextInt] = i13 + i10;
                i13 = i14;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f75571b.length + i11];
            int i15 = 0;
            int i16 = 0;
            while (true) {
                int[] iArr4 = this.f75571b;
                if (i12 >= iArr4.length + i11) {
                    return new a(iArr3, new Random(this.f75570a.nextLong()));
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

        @Override // p321f3.InterfaceC13503b1
        public int getLength() {
            return this.f75571b.length;
        }

        public a(int i10, Random random) {
            this(m72273h(i10, random), random);
        }

        public a(int i10) {
            this(i10, new Random());
        }
    }
}
