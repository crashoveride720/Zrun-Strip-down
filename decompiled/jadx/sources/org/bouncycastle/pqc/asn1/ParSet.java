package org.bouncycastle.pqc.asn1;

import com.baidu.p055ar.C3091e0;
import com.baidu.p057b.p058a.C3533o;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class ParSet extends ASN1Object {

    /* JADX INFO: renamed from: h */
    private int[] f88473h;

    /* JADX INFO: renamed from: k */
    private int[] f88474k;

    /* JADX INFO: renamed from: t */
    private int f88475t;

    /* JADX INFO: renamed from: w */
    private int[] f88476w;

    private ParSet(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() != 4) {
            C3533o.m15302a("sie of seqOfParams = ", aSN1Sequence.size());
            throw null;
        }
        this.f88475t = checkBigIntegerInIntRangeAndPositive(aSN1Sequence.getObjectAt(0));
        ASN1Sequence aSN1Sequence2 = (ASN1Sequence) aSN1Sequence.getObjectAt(1);
        ASN1Sequence aSN1Sequence3 = (ASN1Sequence) aSN1Sequence.getObjectAt(2);
        ASN1Sequence aSN1Sequence4 = (ASN1Sequence) aSN1Sequence.getObjectAt(3);
        if (aSN1Sequence2.size() != this.f88475t || aSN1Sequence3.size() != this.f88475t || aSN1Sequence4.size() != this.f88475t) {
            C16412h0.m82600a("invalid size of sequences");
            throw null;
        }
        this.f88473h = new int[aSN1Sequence2.size()];
        this.f88476w = new int[aSN1Sequence3.size()];
        this.f88474k = new int[aSN1Sequence4.size()];
        for (int i10 = 0; i10 < this.f88475t; i10++) {
            this.f88473h[i10] = checkBigIntegerInIntRangeAndPositive(aSN1Sequence2.getObjectAt(i10));
            this.f88476w[i10] = checkBigIntegerInIntRangeAndPositive(aSN1Sequence3.getObjectAt(i10));
            this.f88474k[i10] = checkBigIntegerInIntRangeAndPositive(aSN1Sequence4.getObjectAt(i10));
        }
    }

    private static int checkBigIntegerInIntRangeAndPositive(ASN1Encodable aSN1Encodable) {
        int iIntValueExact = ((ASN1Integer) aSN1Encodable).intValueExact();
        if (iIntValueExact > 0) {
            return iIntValueExact;
        }
        C3091e0.m13616a("BigInteger not in Range: ", iIntValueExact);
        return 0;
    }

    public static ParSet getInstance(Object obj) {
        if (obj instanceof ParSet) {
            return (ParSet) obj;
        }
        if (obj != null) {
            return new ParSet(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public int[] getH() {
        return Arrays.clone(this.f88473h);
    }

    public int[] getK() {
        return Arrays.clone(this.f88474k);
    }

    public int getT() {
        return this.f88475t;
    }

    public int[] getW() {
        return Arrays.clone(this.f88476w);
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
        ASN1EncodableVector aSN1EncodableVector3 = new ASN1EncodableVector();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f88473h;
            if (i10 >= iArr.length) {
                ASN1EncodableVector aSN1EncodableVector4 = new ASN1EncodableVector();
                aSN1EncodableVector4.add(new ASN1Integer(this.f88475t));
                aSN1EncodableVector4.add(new DERSequence(aSN1EncodableVector));
                aSN1EncodableVector4.add(new DERSequence(aSN1EncodableVector2));
                aSN1EncodableVector4.add(new DERSequence(aSN1EncodableVector3));
                return new DERSequence(aSN1EncodableVector4);
            }
            aSN1EncodableVector.add(new ASN1Integer(iArr[i10]));
            aSN1EncodableVector2.add(new ASN1Integer(this.f88476w[i10]));
            aSN1EncodableVector3.add(new ASN1Integer(this.f88474k[i10]));
            i10++;
        }
    }

    public ParSet(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
        this.f88475t = i10;
        this.f88473h = iArr;
        this.f88476w = iArr2;
        this.f88474k = iArr3;
    }
}
