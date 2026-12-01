package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes5.dex */
public class CramerShoupCiphertext {

    /* JADX INFO: renamed from: e */
    BigInteger f87987e;

    /* JADX INFO: renamed from: u1 */
    BigInteger f87988u1;

    /* JADX INFO: renamed from: u2 */
    BigInteger f87989u2;

    /* JADX INFO: renamed from: v */
    BigInteger f87990v;

    public CramerShoupCiphertext(byte[] bArr) {
        int iBigEndianToInt = Pack.bigEndianToInt(bArr, 0);
        int i10 = 4 + iBigEndianToInt;
        this.f87988u1 = new BigInteger(Arrays.copyOfRange(bArr, 4, i10));
        int i11 = iBigEndianToInt + 8;
        int iBigEndianToInt2 = Pack.bigEndianToInt(bArr, i10) + i11;
        this.f87989u2 = new BigInteger(Arrays.copyOfRange(bArr, i11, iBigEndianToInt2));
        int iBigEndianToInt3 = Pack.bigEndianToInt(bArr, iBigEndianToInt2);
        int i12 = iBigEndianToInt2 + 4;
        int i13 = iBigEndianToInt3 + i12;
        this.f87987e = new BigInteger(Arrays.copyOfRange(bArr, i12, i13));
        int iBigEndianToInt4 = Pack.bigEndianToInt(bArr, i13);
        int i14 = i13 + 4;
        this.f87990v = new BigInteger(Arrays.copyOfRange(bArr, i14, iBigEndianToInt4 + i14));
    }

    public BigInteger getE() {
        return this.f87987e;
    }

    public BigInteger getU1() {
        return this.f87988u1;
    }

    public BigInteger getU2() {
        return this.f87989u2;
    }

    public BigInteger getV() {
        return this.f87990v;
    }

    public void setE(BigInteger bigInteger) {
        this.f87987e = bigInteger;
    }

    public void setU1(BigInteger bigInteger) {
        this.f87988u1 = bigInteger;
    }

    public void setU2(BigInteger bigInteger) {
        this.f87989u2 = bigInteger;
    }

    public void setV(BigInteger bigInteger) {
        this.f87990v = bigInteger;
    }

    public byte[] toByteArray() {
        byte[] byteArray = this.f87988u1.toByteArray();
        int length = byteArray.length;
        byte[] byteArray2 = this.f87989u2.toByteArray();
        int length2 = byteArray2.length;
        byte[] byteArray3 = this.f87987e.toByteArray();
        int length3 = byteArray3.length;
        byte[] byteArray4 = this.f87990v.toByteArray();
        int length4 = byteArray4.length;
        byte[] bArr = new byte[length + length2 + length3 + length4 + 16];
        Pack.intToBigEndian(length, bArr, 0);
        System.arraycopy(byteArray, 0, bArr, 4, length);
        Pack.intToBigEndian(length2, bArr, 4 + length);
        int i10 = length + 8;
        System.arraycopy(byteArray2, 0, bArr, i10, length2);
        int i11 = i10 + length2;
        Pack.intToBigEndian(length3, bArr, i11);
        int i12 = i11 + 4;
        System.arraycopy(byteArray3, 0, bArr, i12, length3);
        int i13 = i12 + length3;
        Pack.intToBigEndian(length4, bArr, i13);
        System.arraycopy(byteArray4, 0, bArr, i13 + 4, length4);
        return bArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("u1: " + this.f87988u1.toString());
        stringBuffer.append("\nu2: " + this.f87989u2.toString());
        stringBuffer.append("\ne: " + this.f87987e.toString());
        stringBuffer.append("\nv: " + this.f87990v.toString());
        return stringBuffer.toString();
    }

    public CramerShoupCiphertext(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f87988u1 = bigInteger;
        this.f87989u2 = bigInteger2;
        this.f87987e = bigInteger3;
        this.f87990v = bigInteger4;
    }

    public CramerShoupCiphertext() {
    }
}
