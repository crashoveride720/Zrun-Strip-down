package org.bouncycastle.math.p539ec.custom.sec;

import com.jieli.jl_rcsp.constant.Command;
import java.math.BigInteger;
import org.bouncycastle.math.p539ec.ECFieldElement;
import org.bouncycastle.math.raw.Nat192;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class SecT163FieldElement extends ECFieldElement.AbstractF2m {

    /* JADX INFO: renamed from: x */
    protected long[] f88420x;

    public SecT163FieldElement(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 163) {
            C16412h0.m82600a("x value invalid for SecT163FieldElement");
            throw null;
        }
        this.f88420x = SecT163Field.fromBigInteger(bigInteger);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement) {
        long[] jArrCreate64 = Nat192.create64();
        SecT163Field.add(this.f88420x, ((SecT163FieldElement) eCFieldElement).f88420x, jArrCreate64);
        return new SecT163FieldElement(jArrCreate64);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public ECFieldElement addOne() {
        long[] jArrCreate64 = Nat192.create64();
        SecT163Field.addOne(this.f88420x, jArrCreate64);
        return new SecT163FieldElement(jArrCreate64);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public ECFieldElement divide(ECFieldElement eCFieldElement) {
        return multiply(eCFieldElement.invert());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SecT163FieldElement) {
            return Nat192.eq64(this.f88420x, ((SecT163FieldElement) obj).f88420x);
        }
        return false;
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public String getFieldName() {
        return "SecT163Field";
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public int getFieldSize() {
        return Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP;
    }

    public int getK1() {
        return 3;
    }

    public int getK2() {
        return 6;
    }

    public int getK3() {
        return 7;
    }

    public int getM() {
        return Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP;
    }

    public int getRepresentation() {
        return 3;
    }

    @Override // org.bouncycastle.math.ec.ECFieldElement.AbstractF2m
    public ECFieldElement halfTrace() {
        long[] jArrCreate64 = Nat192.create64();
        SecT163Field.halfTrace(this.f88420x, jArrCreate64);
        return new SecT163FieldElement(jArrCreate64);
    }

    @Override // org.bouncycastle.math.ec.ECFieldElement.AbstractF2m
    public boolean hasFastTrace() {
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f88420x, 0, 3) ^ 163763;
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public ECFieldElement invert() {
        long[] jArrCreate64 = Nat192.create64();
        SecT163Field.invert(this.f88420x, jArrCreate64);
        return new SecT163FieldElement(jArrCreate64);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public boolean isOne() {
        return Nat192.isOne64(this.f88420x);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public boolean isZero() {
        return Nat192.isZero64(this.f88420x);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public ECFieldElement multiply(ECFieldElement eCFieldElement) {
        long[] jArrCreate64 = Nat192.create64();
        SecT163Field.multiply(this.f88420x, ((SecT163FieldElement) eCFieldElement).f88420x, jArrCreate64);
        return new SecT163FieldElement(jArrCreate64);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiplyPlusProduct(eCFieldElement, eCFieldElement2, eCFieldElement3);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        long[] jArr = this.f88420x;
        long[] jArr2 = ((SecT163FieldElement) eCFieldElement).f88420x;
        long[] jArr3 = ((SecT163FieldElement) eCFieldElement2).f88420x;
        long[] jArr4 = ((SecT163FieldElement) eCFieldElement3).f88420x;
        long[] jArrCreateExt64 = Nat192.createExt64();
        SecT163Field.multiplyAddToExt(jArr, jArr2, jArrCreateExt64);
        SecT163Field.multiplyAddToExt(jArr3, jArr4, jArrCreateExt64);
        long[] jArrCreate64 = Nat192.create64();
        SecT163Field.reduce(jArrCreateExt64, jArrCreate64);
        return new SecT163FieldElement(jArrCreate64);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public ECFieldElement negate() {
        return this;
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public ECFieldElement sqrt() {
        long[] jArrCreate64 = Nat192.create64();
        SecT163Field.sqrt(this.f88420x, jArrCreate64);
        return new SecT163FieldElement(jArrCreate64);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public ECFieldElement square() {
        long[] jArrCreate64 = Nat192.create64();
        SecT163Field.square(this.f88420x, jArrCreate64);
        return new SecT163FieldElement(jArrCreate64);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public ECFieldElement squareMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return squarePlusProduct(eCFieldElement, eCFieldElement2);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        long[] jArr = this.f88420x;
        long[] jArr2 = ((SecT163FieldElement) eCFieldElement).f88420x;
        long[] jArr3 = ((SecT163FieldElement) eCFieldElement2).f88420x;
        long[] jArrCreateExt64 = Nat192.createExt64();
        SecT163Field.squareAddToExt(jArr, jArrCreateExt64);
        SecT163Field.multiplyAddToExt(jArr2, jArr3, jArrCreateExt64);
        long[] jArrCreate64 = Nat192.create64();
        SecT163Field.reduce(jArrCreateExt64, jArrCreate64);
        return new SecT163FieldElement(jArrCreate64);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public ECFieldElement squarePow(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] jArrCreate64 = Nat192.create64();
        SecT163Field.squareN(this.f88420x, i10, jArrCreate64);
        return new SecT163FieldElement(jArrCreate64);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public ECFieldElement subtract(ECFieldElement eCFieldElement) {
        return add(eCFieldElement);
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public boolean testBitZero() {
        return (this.f88420x[0] & 1) != 0;
    }

    @Override // org.bouncycastle.math.p539ec.ECFieldElement
    public BigInteger toBigInteger() {
        return Nat192.toBigInteger64(this.f88420x);
    }

    @Override // org.bouncycastle.math.ec.ECFieldElement.AbstractF2m
    public int trace() {
        return SecT163Field.trace(this.f88420x);
    }

    public SecT163FieldElement() {
        this.f88420x = Nat192.create64();
    }

    public SecT163FieldElement(long[] jArr) {
        this.f88420x = jArr;
    }
}
