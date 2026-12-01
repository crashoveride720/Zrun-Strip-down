package org.bouncycastle.math.p539ec;

import com.baidu.p057b.p060c.p061a.C3552j;
import java.math.BigInteger;
import java.util.Random;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.BigIntegers;
import org.bouncycastle.util.Integers;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ECFieldElement implements ECConstants {

    public static abstract class AbstractF2m extends ECFieldElement {
        public ECFieldElement halfTrace() {
            int fieldSize = getFieldSize();
            if ((fieldSize & 1) == 0) {
                C18248r0.m88772a("Half-trace only defined for odd m");
                return null;
            }
            int i10 = (fieldSize + 1) >>> 1;
            int iNumberOfLeadingZeros = 31 - Integers.numberOfLeadingZeros(i10);
            ECFieldElement eCFieldElementAdd = this;
            int i11 = 1;
            while (iNumberOfLeadingZeros > 0) {
                eCFieldElementAdd = eCFieldElementAdd.squarePow(i11 << 1).add(eCFieldElementAdd);
                iNumberOfLeadingZeros--;
                i11 = i10 >>> iNumberOfLeadingZeros;
                if ((i11 & 1) != 0) {
                    eCFieldElementAdd = eCFieldElementAdd.squarePow(2).add(this);
                }
            }
            return eCFieldElementAdd;
        }

        public boolean hasFastTrace() {
            return false;
        }

        public int trace() {
            int fieldSize = getFieldSize();
            int iNumberOfLeadingZeros = 31 - Integers.numberOfLeadingZeros(fieldSize);
            ECFieldElement eCFieldElementAdd = this;
            int i10 = 1;
            while (iNumberOfLeadingZeros > 0) {
                eCFieldElementAdd = eCFieldElementAdd.squarePow(i10).add(eCFieldElementAdd);
                iNumberOfLeadingZeros--;
                i10 = fieldSize >>> iNumberOfLeadingZeros;
                if ((i10 & 1) != 0) {
                    eCFieldElementAdd = eCFieldElementAdd.square().add(this);
                }
            }
            if (eCFieldElementAdd.isZero()) {
                return 0;
            }
            if (eCFieldElementAdd.isOne()) {
                return 1;
            }
            C18248r0.m88772a("Internal error in trace calculation");
            return 0;
        }
    }

    public static abstract class AbstractFp extends ECFieldElement {
    }

    public abstract ECFieldElement add(ECFieldElement eCFieldElement);

    public abstract ECFieldElement addOne();

    public int bitLength() {
        return toBigInteger().bitLength();
    }

    public abstract ECFieldElement divide(ECFieldElement eCFieldElement);

    public byte[] getEncoded() {
        return BigIntegers.asUnsignedByteArray((getFieldSize() + 7) / 8, toBigInteger());
    }

    public abstract String getFieldName();

    public abstract int getFieldSize();

    public abstract ECFieldElement invert();

    public boolean isOne() {
        return bitLength() == 1;
    }

    public boolean isZero() {
        return toBigInteger().signum() == 0;
    }

    public abstract ECFieldElement multiply(ECFieldElement eCFieldElement);

    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiply(eCFieldElement).subtract(eCFieldElement2.multiply(eCFieldElement3));
    }

    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiply(eCFieldElement).add(eCFieldElement2.multiply(eCFieldElement3));
    }

    public abstract ECFieldElement negate();

    public abstract ECFieldElement sqrt();

    public abstract ECFieldElement square();

    public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return square().subtract(eCFieldElement.multiply(eCFieldElement2));
    }

    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return square().add(eCFieldElement.multiply(eCFieldElement2));
    }

    public ECFieldElement squarePow(int i10) {
        ECFieldElement eCFieldElementSquare = this;
        for (int i11 = 0; i11 < i10; i11++) {
            eCFieldElementSquare = eCFieldElementSquare.square();
        }
        return eCFieldElementSquare;
    }

    public abstract ECFieldElement subtract(ECFieldElement eCFieldElement);

    public boolean testBitZero() {
        return toBigInteger().testBit(0);
    }

    public abstract BigInteger toBigInteger();

    public String toString() {
        return toBigInteger().toString(16);
    }

    /* JADX INFO: renamed from: org.bouncycastle.math.ec.ECFieldElement$Fp */
    public static class C17287Fp extends AbstractFp {

        /* JADX INFO: renamed from: q */
        BigInteger f88340q;

        /* JADX INFO: renamed from: r */
        BigInteger f88341r;

        /* JADX INFO: renamed from: x */
        BigInteger f88342x;

        public C17287Fp(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            if (bigInteger3 == null || bigInteger3.signum() < 0 || bigInteger3.compareTo(bigInteger) >= 0) {
                C16412h0.m82600a("x value invalid in Fp field element");
                throw null;
            }
            this.f88340q = bigInteger;
            this.f88341r = bigInteger2;
            this.f88342x = bigInteger3;
        }

        public static BigInteger calculateResidue(BigInteger bigInteger) {
            int iBitLength = bigInteger.bitLength();
            if (iBitLength < 96 || bigInteger.shiftRight(iBitLength - 64).longValue() != -1) {
                return null;
            }
            return ECConstants.ONE.shiftLeft(iBitLength).subtract(bigInteger);
        }

        private ECFieldElement checkSqrt(ECFieldElement eCFieldElement) {
            if (eCFieldElement.square().equals(this)) {
                return eCFieldElement;
            }
            return null;
        }

        private BigInteger[] lucasSequence(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            int iBitLength = bigInteger3.bitLength();
            int lowestSetBit = bigInteger3.getLowestSetBit();
            BigInteger bigIntegerModMult = ECConstants.ONE;
            BigInteger bigIntegerModReduce = bigInteger;
            BigInteger bigIntegerModMult2 = bigIntegerModMult;
            BigInteger bigIntegerModReduce2 = ECConstants.TWO;
            BigInteger bigIntegerModMult3 = bigIntegerModMult2;
            for (int i10 = iBitLength - 1; i10 >= lowestSetBit + 1; i10--) {
                bigIntegerModMult = modMult(bigIntegerModMult, bigIntegerModMult3);
                if (bigInteger3.testBit(i10)) {
                    bigIntegerModMult3 = modMult(bigIntegerModMult, bigInteger2);
                    bigIntegerModMult2 = modMult(bigIntegerModMult2, bigIntegerModReduce);
                    bigIntegerModReduce2 = modReduce(bigIntegerModReduce.multiply(bigIntegerModReduce2).subtract(bigInteger.multiply(bigIntegerModMult)));
                    bigIntegerModReduce = modReduce(bigIntegerModReduce.multiply(bigIntegerModReduce).subtract(bigIntegerModMult3.shiftLeft(1)));
                } else {
                    BigInteger bigIntegerModReduce3 = modReduce(bigIntegerModMult2.multiply(bigIntegerModReduce2).subtract(bigIntegerModMult));
                    BigInteger bigIntegerModReduce4 = modReduce(bigIntegerModReduce.multiply(bigIntegerModReduce2).subtract(bigInteger.multiply(bigIntegerModMult)));
                    bigIntegerModReduce2 = modReduce(bigIntegerModReduce2.multiply(bigIntegerModReduce2).subtract(bigIntegerModMult.shiftLeft(1)));
                    bigIntegerModReduce = bigIntegerModReduce4;
                    bigIntegerModMult2 = bigIntegerModReduce3;
                    bigIntegerModMult3 = bigIntegerModMult;
                }
            }
            BigInteger bigIntegerModMult4 = modMult(bigIntegerModMult, bigIntegerModMult3);
            BigInteger bigIntegerModMult5 = modMult(bigIntegerModMult4, bigInteger2);
            BigInteger bigIntegerModReduce5 = modReduce(bigIntegerModMult2.multiply(bigIntegerModReduce2).subtract(bigIntegerModMult4));
            BigInteger bigIntegerModReduce6 = modReduce(bigIntegerModReduce.multiply(bigIntegerModReduce2).subtract(bigInteger.multiply(bigIntegerModMult4)));
            BigInteger bigIntegerModMult6 = modMult(bigIntegerModMult4, bigIntegerModMult5);
            for (int i11 = 1; i11 <= lowestSetBit; i11++) {
                bigIntegerModReduce5 = modMult(bigIntegerModReduce5, bigIntegerModReduce6);
                bigIntegerModReduce6 = modReduce(bigIntegerModReduce6.multiply(bigIntegerModReduce6).subtract(bigIntegerModMult6.shiftLeft(1)));
                bigIntegerModMult6 = modMult(bigIntegerModMult6, bigIntegerModMult6);
            }
            return new BigInteger[]{bigIntegerModReduce5, bigIntegerModReduce6};
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement add(ECFieldElement eCFieldElement) {
            return new C17287Fp(this.f88340q, this.f88341r, modAdd(this.f88342x, eCFieldElement.toBigInteger()));
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement addOne() {
            BigInteger bigIntegerAdd = this.f88342x.add(ECConstants.ONE);
            if (bigIntegerAdd.compareTo(this.f88340q) == 0) {
                bigIntegerAdd = ECConstants.ZERO;
            }
            return new C17287Fp(this.f88340q, this.f88341r, bigIntegerAdd);
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement divide(ECFieldElement eCFieldElement) {
            return new C17287Fp(this.f88340q, this.f88341r, modMult(this.f88342x, modInverse(eCFieldElement.toBigInteger())));
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C17287Fp)) {
                return false;
            }
            C17287Fp c17287Fp = (C17287Fp) obj;
            return this.f88340q.equals(c17287Fp.f88340q) && this.f88342x.equals(c17287Fp.f88342x);
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public String getFieldName() {
            return "Fp";
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public int getFieldSize() {
            return this.f88340q.bitLength();
        }

        public BigInteger getQ() {
            return this.f88340q;
        }

        public int hashCode() {
            return this.f88340q.hashCode() ^ this.f88342x.hashCode();
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement invert() {
            return new C17287Fp(this.f88340q, this.f88341r, modInverse(this.f88342x));
        }

        public BigInteger modAdd(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger bigIntegerAdd = bigInteger.add(bigInteger2);
            return bigIntegerAdd.compareTo(this.f88340q) >= 0 ? bigIntegerAdd.subtract(this.f88340q) : bigIntegerAdd;
        }

        public BigInteger modDouble(BigInteger bigInteger) {
            BigInteger bigIntegerShiftLeft = bigInteger.shiftLeft(1);
            return bigIntegerShiftLeft.compareTo(this.f88340q) >= 0 ? bigIntegerShiftLeft.subtract(this.f88340q) : bigIntegerShiftLeft;
        }

        public BigInteger modHalf(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f88340q.add(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }

        public BigInteger modHalfAbs(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f88340q.subtract(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }

        public BigInteger modInverse(BigInteger bigInteger) {
            return BigIntegers.modOddInverse(this.f88340q, bigInteger);
        }

        public BigInteger modMult(BigInteger bigInteger, BigInteger bigInteger2) {
            return modReduce(bigInteger.multiply(bigInteger2));
        }

        public BigInteger modReduce(BigInteger bigInteger) {
            if (this.f88341r == null) {
                return bigInteger.mod(this.f88340q);
            }
            boolean z10 = bigInteger.signum() < 0;
            if (z10) {
                bigInteger = bigInteger.abs();
            }
            int iBitLength = this.f88340q.bitLength();
            boolean zEquals = this.f88341r.equals(ECConstants.ONE);
            while (bigInteger.bitLength() > iBitLength + 1) {
                BigInteger bigIntegerShiftRight = bigInteger.shiftRight(iBitLength);
                BigInteger bigIntegerSubtract = bigInteger.subtract(bigIntegerShiftRight.shiftLeft(iBitLength));
                if (!zEquals) {
                    bigIntegerShiftRight = bigIntegerShiftRight.multiply(this.f88341r);
                }
                bigInteger = bigIntegerShiftRight.add(bigIntegerSubtract);
            }
            while (bigInteger.compareTo(this.f88340q) >= 0) {
                bigInteger = bigInteger.subtract(this.f88340q);
            }
            return (!z10 || bigInteger.signum() == 0) ? bigInteger : this.f88340q.subtract(bigInteger);
        }

        public BigInteger modSubtract(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger2);
            return bigIntegerSubtract.signum() < 0 ? bigIntegerSubtract.add(this.f88340q) : bigIntegerSubtract;
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement multiply(ECFieldElement eCFieldElement) {
            return new C17287Fp(this.f88340q, this.f88341r, modMult(this.f88342x, eCFieldElement.toBigInteger()));
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            BigInteger bigInteger = this.f88342x;
            BigInteger bigInteger2 = eCFieldElement.toBigInteger();
            BigInteger bigInteger3 = eCFieldElement2.toBigInteger();
            BigInteger bigInteger4 = eCFieldElement3.toBigInteger();
            return new C17287Fp(this.f88340q, this.f88341r, modReduce(bigInteger.multiply(bigInteger2).subtract(bigInteger3.multiply(bigInteger4))));
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            BigInteger bigInteger = this.f88342x;
            BigInteger bigInteger2 = eCFieldElement.toBigInteger();
            BigInteger bigInteger3 = eCFieldElement2.toBigInteger();
            BigInteger bigInteger4 = eCFieldElement3.toBigInteger();
            return new C17287Fp(this.f88340q, this.f88341r, modReduce(bigInteger.multiply(bigInteger2).add(bigInteger3.multiply(bigInteger4))));
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement negate() {
            if (this.f88342x.signum() == 0) {
                return this;
            }
            BigInteger bigInteger = this.f88340q;
            return new C17287Fp(bigInteger, this.f88341r, bigInteger.subtract(this.f88342x));
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement sqrt() {
            if (isZero() || isOne()) {
                return this;
            }
            if (!this.f88340q.testBit(0)) {
                C3552j.m15396a("not done yet");
                return null;
            }
            boolean zTestBit = this.f88340q.testBit(1);
            BigInteger bigInteger = this.f88340q;
            if (zTestBit) {
                BigInteger bigIntegerAdd = bigInteger.shiftRight(2).add(ECConstants.ONE);
                BigInteger bigInteger2 = this.f88340q;
                return checkSqrt(new C17287Fp(bigInteger2, this.f88341r, this.f88342x.modPow(bigIntegerAdd, bigInteger2)));
            }
            if (bigInteger.testBit(2)) {
                BigInteger bigIntegerModPow = this.f88342x.modPow(this.f88340q.shiftRight(3), this.f88340q);
                BigInteger bigIntegerModMult = modMult(bigIntegerModPow, this.f88342x);
                boolean zEquals = modMult(bigIntegerModMult, bigIntegerModPow).equals(ECConstants.ONE);
                BigInteger bigInteger3 = this.f88340q;
                if (zEquals) {
                    return checkSqrt(new C17287Fp(bigInteger3, this.f88341r, bigIntegerModMult));
                }
                return checkSqrt(new C17287Fp(this.f88340q, this.f88341r, modMult(bigIntegerModMult, ECConstants.TWO.modPow(bigInteger3.shiftRight(2), this.f88340q))));
            }
            BigInteger bigIntegerShiftRight = this.f88340q.shiftRight(1);
            BigInteger bigIntegerModPow2 = this.f88342x.modPow(bigIntegerShiftRight, this.f88340q);
            BigInteger bigInteger4 = ECConstants.ONE;
            if (!bigIntegerModPow2.equals(bigInteger4)) {
                return null;
            }
            BigInteger bigInteger5 = this.f88342x;
            BigInteger bigIntegerModDouble = modDouble(modDouble(bigInteger5));
            BigInteger bigIntegerAdd2 = bigIntegerShiftRight.add(bigInteger4);
            BigInteger bigIntegerSubtract = this.f88340q.subtract(bigInteger4);
            Random random = new Random();
            while (true) {
                BigInteger bigInteger6 = new BigInteger(this.f88340q.bitLength(), random);
                if (bigInteger6.compareTo(this.f88340q) < 0 && modReduce(bigInteger6.multiply(bigInteger6).subtract(bigIntegerModDouble)).modPow(bigIntegerShiftRight, this.f88340q).equals(bigIntegerSubtract)) {
                    BigInteger[] bigIntegerArrLucasSequence = lucasSequence(bigInteger6, bigInteger5, bigIntegerAdd2);
                    BigInteger bigInteger7 = bigIntegerArrLucasSequence[0];
                    BigInteger bigInteger8 = bigIntegerArrLucasSequence[1];
                    if (modMult(bigInteger8, bigInteger8).equals(bigIntegerModDouble)) {
                        return new C17287Fp(this.f88340q, this.f88341r, modHalfAbs(bigInteger8));
                    }
                    if (!bigInteger7.equals(ECConstants.ONE) && !bigInteger7.equals(bigIntegerSubtract)) {
                        return null;
                    }
                }
            }
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement square() {
            BigInteger bigInteger = this.f88340q;
            BigInteger bigInteger2 = this.f88341r;
            BigInteger bigInteger3 = this.f88342x;
            return new C17287Fp(bigInteger, bigInteger2, modMult(bigInteger3, bigInteger3));
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            BigInteger bigInteger = this.f88342x;
            BigInteger bigInteger2 = eCFieldElement.toBigInteger();
            BigInteger bigInteger3 = eCFieldElement2.toBigInteger();
            return new C17287Fp(this.f88340q, this.f88341r, modReduce(bigInteger.multiply(bigInteger).subtract(bigInteger2.multiply(bigInteger3))));
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            BigInteger bigInteger = this.f88342x;
            BigInteger bigInteger2 = eCFieldElement.toBigInteger();
            BigInteger bigInteger3 = eCFieldElement2.toBigInteger();
            return new C17287Fp(this.f88340q, this.f88341r, modReduce(bigInteger.multiply(bigInteger).add(bigInteger2.multiply(bigInteger3))));
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement subtract(ECFieldElement eCFieldElement) {
            return new C17287Fp(this.f88340q, this.f88341r, modSubtract(this.f88342x, eCFieldElement.toBigInteger()));
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public BigInteger toBigInteger() {
            return this.f88342x;
        }

        public C17287Fp(BigInteger bigInteger, BigInteger bigInteger2) {
            this(bigInteger, calculateResidue(bigInteger), bigInteger2);
        }
    }

    public static class F2m extends AbstractF2m {
        public static final int GNB = 1;
        public static final int PPB = 3;
        public static final int TPB = 2;

        /* JADX INFO: renamed from: ks */
        private int[] f88337ks;

        /* JADX INFO: renamed from: m */
        private int f88338m;
        private int representation;

        /* JADX INFO: renamed from: x */
        LongArray f88339x;

        public F2m(int i10, int i11, int i12, int i13, BigInteger bigInteger) {
            if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > i10) {
                C16412h0.m82600a("x value invalid in F2m field element");
                throw null;
            }
            if (i12 == 0 && i13 == 0) {
                this.representation = 2;
                this.f88337ks = new int[]{i11};
            } else {
                if (i12 >= i13) {
                    C16412h0.m82600a("k2 must be smaller than k3");
                    throw null;
                }
                if (i12 <= 0) {
                    C16412h0.m82600a("k2 must be larger than 0");
                    throw null;
                }
                this.representation = 3;
                this.f88337ks = new int[]{i11, i12, i13};
            }
            this.f88338m = i10;
            this.f88339x = new LongArray(bigInteger);
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement add(ECFieldElement eCFieldElement) {
            LongArray longArray = (LongArray) this.f88339x.clone();
            longArray.addShiftedByWords(((F2m) eCFieldElement).f88339x, 0);
            return new F2m(this.f88338m, this.f88337ks, longArray);
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement addOne() {
            return new F2m(this.f88338m, this.f88337ks, this.f88339x.addOne());
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public int bitLength() {
            return this.f88339x.degree();
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement divide(ECFieldElement eCFieldElement) {
            return multiply(eCFieldElement.invert());
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof F2m)) {
                return false;
            }
            F2m f2m = (F2m) obj;
            return this.f88338m == f2m.f88338m && this.representation == f2m.representation && Arrays.areEqual(this.f88337ks, f2m.f88337ks) && this.f88339x.equals(f2m.f88339x);
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public String getFieldName() {
            return "F2m";
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public int getFieldSize() {
            return this.f88338m;
        }

        public int getK1() {
            return this.f88337ks[0];
        }

        public int getK2() {
            int[] iArr = this.f88337ks;
            if (iArr.length >= 2) {
                return iArr[1];
            }
            return 0;
        }

        public int getK3() {
            int[] iArr = this.f88337ks;
            if (iArr.length >= 3) {
                return iArr[2];
            }
            return 0;
        }

        public int getM() {
            return this.f88338m;
        }

        public int getRepresentation() {
            return this.representation;
        }

        public int hashCode() {
            return (this.f88339x.hashCode() ^ this.f88338m) ^ Arrays.hashCode(this.f88337ks);
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement invert() {
            int i10 = this.f88338m;
            int[] iArr = this.f88337ks;
            return new F2m(i10, iArr, this.f88339x.modInverse(i10, iArr));
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public boolean isOne() {
            return this.f88339x.isOne();
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public boolean isZero() {
            return this.f88339x.isZero();
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement multiply(ECFieldElement eCFieldElement) {
            int i10 = this.f88338m;
            int[] iArr = this.f88337ks;
            return new F2m(i10, iArr, this.f88339x.modMultiply(((F2m) eCFieldElement).f88339x, i10, iArr));
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            return multiplyPlusProduct(eCFieldElement, eCFieldElement2, eCFieldElement3);
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            LongArray longArray = this.f88339x;
            LongArray longArray2 = ((F2m) eCFieldElement).f88339x;
            LongArray longArray3 = ((F2m) eCFieldElement2).f88339x;
            LongArray longArray4 = ((F2m) eCFieldElement3).f88339x;
            LongArray longArrayMultiply = longArray.multiply(longArray2, this.f88338m, this.f88337ks);
            LongArray longArrayMultiply2 = longArray3.multiply(longArray4, this.f88338m, this.f88337ks);
            if (longArrayMultiply == longArray || longArrayMultiply == longArray2) {
                longArrayMultiply = (LongArray) longArrayMultiply.clone();
            }
            longArrayMultiply.addShiftedByWords(longArrayMultiply2, 0);
            longArrayMultiply.reduce(this.f88338m, this.f88337ks);
            return new F2m(this.f88338m, this.f88337ks, longArrayMultiply);
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement negate() {
            return this;
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement sqrt() {
            return (this.f88339x.isZero() || this.f88339x.isOne()) ? this : squarePow(this.f88338m - 1);
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement square() {
            int i10 = this.f88338m;
            int[] iArr = this.f88337ks;
            return new F2m(i10, iArr, this.f88339x.modSquare(i10, iArr));
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            return squarePlusProduct(eCFieldElement, eCFieldElement2);
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            LongArray longArray = this.f88339x;
            LongArray longArray2 = ((F2m) eCFieldElement).f88339x;
            LongArray longArray3 = ((F2m) eCFieldElement2).f88339x;
            LongArray longArraySquare = longArray.square(this.f88338m, this.f88337ks);
            LongArray longArrayMultiply = longArray2.multiply(longArray3, this.f88338m, this.f88337ks);
            if (longArraySquare == longArray) {
                longArraySquare = (LongArray) longArraySquare.clone();
            }
            longArraySquare.addShiftedByWords(longArrayMultiply, 0);
            longArraySquare.reduce(this.f88338m, this.f88337ks);
            return new F2m(this.f88338m, this.f88337ks, longArraySquare);
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement squarePow(int i10) {
            if (i10 < 1) {
                return this;
            }
            int i11 = this.f88338m;
            int[] iArr = this.f88337ks;
            return new F2m(i11, iArr, this.f88339x.modSquareN(i10, i11, iArr));
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public ECFieldElement subtract(ECFieldElement eCFieldElement) {
            return add(eCFieldElement);
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public boolean testBitZero() {
            return this.f88339x.testBitZero();
        }

        @Override // org.bouncycastle.math.p539ec.ECFieldElement
        public BigInteger toBigInteger() {
            return this.f88339x.toBigInteger();
        }

        public F2m(int i10, int[] iArr, LongArray longArray) {
            this.f88338m = i10;
            this.representation = iArr.length == 1 ? 2 : 3;
            this.f88337ks = iArr;
            this.f88339x = longArray;
        }
    }
}
