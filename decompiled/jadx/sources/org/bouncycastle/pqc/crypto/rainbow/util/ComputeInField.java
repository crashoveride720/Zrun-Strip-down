package org.bouncycastle.pqc.crypto.rainbow.util;

import com.baidu.p057b.p060c.p061a.C3552j;
import java.lang.reflect.Array;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class ComputeInField {

    /* JADX INFO: renamed from: A */
    private short[][] f88575A;

    /* JADX INFO: renamed from: x */
    short[] f88576x;

    private void computeZerosAbove() throws RuntimeException {
        for (int length = this.f88575A.length - 1; length > 0; length--) {
            for (int i10 = length - 1; i10 >= 0; i10--) {
                short[][] sArr = this.f88575A;
                short s10 = sArr[i10][length];
                short sInvElem = GF2Field.invElem(sArr[length][length]);
                if (sInvElem == 0) {
                    C3552j.m15396a("The matrix is not invertible");
                    return;
                }
                int i11 = length;
                while (true) {
                    short[][] sArr2 = this.f88575A;
                    if (i11 < sArr2.length * 2) {
                        short sMultElem = GF2Field.multElem(s10, GF2Field.multElem(sArr2[length][i11], sInvElem));
                        short[] sArr3 = this.f88575A[i10];
                        sArr3[i11] = GF2Field.addElem(sArr3[i11], sMultElem);
                        i11++;
                    }
                }
            }
        }
    }

    private void computeZerosUnder(boolean z10) throws RuntimeException {
        short[][] sArr = this.f88575A;
        int length = z10 ? sArr.length * 2 : sArr.length + 1;
        int i10 = 0;
        while (i10 < this.f88575A.length - 1) {
            int i11 = i10 + 1;
            int i12 = i11;
            while (true) {
                short[][] sArr2 = this.f88575A;
                if (i12 < sArr2.length) {
                    short s10 = sArr2[i12][i10];
                    short sInvElem = GF2Field.invElem(sArr2[i10][i10]);
                    if (sInvElem == 0) {
                        C18248r0.m88772a("Matrix not invertible! We have to choose another one!");
                        return;
                    }
                    for (int i13 = i10; i13 < length; i13++) {
                        short sMultElem = GF2Field.multElem(s10, GF2Field.multElem(this.f88575A[i10][i13], sInvElem));
                        short[] sArr3 = this.f88575A[i12];
                        sArr3[i13] = GF2Field.addElem(sArr3[i13], sMultElem);
                    }
                    i12++;
                }
            }
            i10 = i11;
        }
    }

    private void substitute() throws IllegalStateException {
        String str;
        short[][] sArr;
        short[][] sArr2 = this.f88575A;
        short sInvElem = GF2Field.invElem(sArr2[sArr2.length - 1][sArr2.length - 1]);
        if (sInvElem != 0) {
            short[] sArr3 = this.f88576x;
            short[][] sArr4 = this.f88575A;
            sArr3[sArr4.length - 1] = GF2Field.multElem(sArr4[sArr4.length - 1][sArr4.length], sInvElem);
            for (int length = this.f88575A.length - 2; length >= 0; length--) {
                short[][] sArr5 = this.f88575A;
                short sAddElem = sArr5[length][sArr5.length];
                int length2 = sArr5.length;
                while (true) {
                    length2--;
                    sArr = this.f88575A;
                    if (length2 <= length) {
                        break;
                    } else {
                        sAddElem = GF2Field.addElem(sAddElem, GF2Field.multElem(sArr[length][length2], this.f88576x[length2]));
                    }
                }
                short sInvElem2 = GF2Field.invElem(sArr[length][length]);
                if (sInvElem2 != 0) {
                    this.f88576x[length] = GF2Field.multElem(sAddElem, sInvElem2);
                } else {
                    str = "Not solvable equation system";
                }
            }
            return;
        }
        str = "The equation system is not solvable";
        C18248r0.m88772a(str);
    }

    public short[][] addSquareMatrix(short[][] sArr, short[][] sArr2) {
        if (sArr.length != sArr2.length || sArr[0].length != sArr2[0].length) {
            C3552j.m15396a("Addition is not possible!");
            return null;
        }
        short[][] sArr3 = (short[][]) Array.newInstance((Class<?>) Short.TYPE, sArr.length, sArr.length);
        for (int i10 = 0; i10 < sArr.length; i10++) {
            for (int i11 = 0; i11 < sArr2.length; i11++) {
                sArr3[i10][i11] = GF2Field.addElem(sArr[i10][i11], sArr2[i10][i11]);
            }
        }
        return sArr3;
    }

    public short[] addVect(short[] sArr, short[] sArr2) {
        if (sArr.length != sArr2.length) {
            C3552j.m15396a("Multiplication is not possible!");
            return null;
        }
        int length = sArr.length;
        short[] sArr3 = new short[length];
        for (int i10 = 0; i10 < length; i10++) {
            sArr3[i10] = GF2Field.addElem(sArr[i10], sArr2[i10]);
        }
        return sArr3;
    }

    public short[][] inverse(short[][] sArr) {
        short[][] sArr2;
        Class cls = Short.TYPE;
        try {
            int i10 = 0;
            this.f88575A = (short[][]) Array.newInstance((Class<?>) cls, sArr.length, sArr.length * 2);
            if (sArr.length != sArr[0].length) {
                throw new RuntimeException("The matrix is not invertible. Please choose another one!");
            }
            for (int i11 = 0; i11 < sArr.length; i11++) {
                for (int i12 = 0; i12 < sArr.length; i12++) {
                    this.f88575A[i11][i12] = sArr[i11][i12];
                }
                int length = sArr.length;
                while (true) {
                    int length2 = sArr.length * 2;
                    sArr2 = this.f88575A;
                    if (length < length2) {
                        sArr2[i11][length] = 0;
                        length++;
                    }
                }
                sArr2[i11][sArr2.length + i11] = 1;
            }
            computeZerosUnder(true);
            int i13 = 0;
            while (true) {
                short[][] sArr3 = this.f88575A;
                if (i13 >= sArr3.length) {
                    break;
                }
                short sInvElem = GF2Field.invElem(sArr3[i13][i13]);
                int i14 = i13;
                while (true) {
                    short[][] sArr4 = this.f88575A;
                    if (i14 < sArr4.length * 2) {
                        short[] sArr5 = sArr4[i13];
                        sArr5[i14] = GF2Field.multElem(sArr5[i14], sInvElem);
                        i14++;
                    }
                }
                i13++;
            }
            computeZerosAbove();
            short[][] sArr6 = this.f88575A;
            short[][] sArr7 = (short[][]) Array.newInstance((Class<?>) cls, sArr6.length, sArr6.length);
            while (true) {
                short[][] sArr8 = this.f88575A;
                if (i10 >= sArr8.length) {
                    return sArr7;
                }
                int length3 = sArr8.length;
                while (true) {
                    short[][] sArr9 = this.f88575A;
                    if (length3 < sArr9.length * 2) {
                        sArr7[i10][length3 - sArr9.length] = sArr9[i10][length3];
                        length3++;
                    }
                }
                i10++;
            }
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public short[][] multMatrix(short s10, short[][] sArr) {
        short[][] sArr2 = (short[][]) Array.newInstance((Class<?>) Short.TYPE, sArr.length, sArr[0].length);
        for (int i10 = 0; i10 < sArr.length; i10++) {
            for (int i11 = 0; i11 < sArr[0].length; i11++) {
                sArr2[i10][i11] = GF2Field.multElem(s10, sArr[i10][i11]);
            }
        }
        return sArr2;
    }

    public short[] multVect(short s10, short[] sArr) {
        int length = sArr.length;
        short[] sArr2 = new short[length];
        for (int i10 = 0; i10 < length; i10++) {
            sArr2[i10] = GF2Field.multElem(s10, sArr[i10]);
        }
        return sArr2;
    }

    public short[][] multVects(short[] sArr, short[] sArr2) {
        if (sArr.length != sArr2.length) {
            C3552j.m15396a("Multiplication is not possible!");
            return null;
        }
        short[][] sArr3 = (short[][]) Array.newInstance((Class<?>) Short.TYPE, sArr.length, sArr2.length);
        for (int i10 = 0; i10 < sArr.length; i10++) {
            for (int i11 = 0; i11 < sArr2.length; i11++) {
                sArr3[i10][i11] = GF2Field.multElem(sArr[i10], sArr2[i11]);
            }
        }
        return sArr3;
    }

    public short[][] multiplyMatrix(short[][] sArr, short[][] sArr2) throws RuntimeException {
        if (sArr[0].length != sArr2.length) {
            C3552j.m15396a("Multiplication is not possible!");
            return null;
        }
        this.f88575A = (short[][]) Array.newInstance((Class<?>) Short.TYPE, sArr.length, sArr2[0].length);
        for (int i10 = 0; i10 < sArr.length; i10++) {
            for (int i11 = 0; i11 < sArr2.length; i11++) {
                for (int i12 = 0; i12 < sArr2[0].length; i12++) {
                    short sMultElem = GF2Field.multElem(sArr[i10][i11], sArr2[i11][i12]);
                    short[] sArr3 = this.f88575A[i10];
                    sArr3[i12] = GF2Field.addElem(sArr3[i12], sMultElem);
                }
            }
        }
        return this.f88575A;
    }

    public short[] solveEquation(short[][] sArr, short[] sArr2) {
        if (sArr.length != sArr2.length) {
            return null;
        }
        try {
            this.f88575A = (short[][]) Array.newInstance((Class<?>) Short.TYPE, sArr.length, sArr.length + 1);
            this.f88576x = new short[sArr.length];
            for (int i10 = 0; i10 < sArr.length; i10++) {
                for (int i11 = 0; i11 < sArr[0].length; i11++) {
                    this.f88575A[i10][i11] = sArr[i10][i11];
                }
            }
            for (int i12 = 0; i12 < sArr2.length; i12++) {
                short[] sArr3 = this.f88575A[i12];
                sArr3[sArr2.length] = GF2Field.addElem(sArr2[i12], sArr3[sArr2.length]);
            }
            computeZerosUnder(false);
            substitute();
            return this.f88576x;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public short[] multiplyMatrix(short[][] sArr, short[] sArr2) throws RuntimeException {
        if (sArr[0].length != sArr2.length) {
            C3552j.m15396a("Multiplication is not possible!");
            return null;
        }
        short[] sArr3 = new short[sArr.length];
        for (int i10 = 0; i10 < sArr.length; i10++) {
            for (int i11 = 0; i11 < sArr2.length; i11++) {
                sArr3[i10] = GF2Field.addElem(sArr3[i10], GF2Field.multElem(sArr[i10][i11], sArr2[i11]));
            }
        }
        return sArr3;
    }
}
