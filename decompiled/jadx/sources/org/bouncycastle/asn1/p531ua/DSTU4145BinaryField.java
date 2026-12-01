package org.bouncycastle.asn1.p531ua;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class DSTU4145BinaryField extends ASN1Object {

    /* JADX INFO: renamed from: j */
    private int f87699j;

    /* JADX INFO: renamed from: k */
    private int f87700k;

    /* JADX INFO: renamed from: l */
    private int f87701l;

    /* JADX INFO: renamed from: m */
    private int f87702m;

    private DSTU4145BinaryField(ASN1Sequence aSN1Sequence) {
        this.f87702m = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(0)).intPositiveValueExact();
        if (aSN1Sequence.getObjectAt(1) instanceof ASN1Integer) {
            this.f87700k = ((ASN1Integer) aSN1Sequence.getObjectAt(1)).intPositiveValueExact();
            return;
        }
        if (!(aSN1Sequence.getObjectAt(1) instanceof ASN1Sequence)) {
            C16412h0.m82600a("object parse error");
            throw null;
        }
        ASN1Sequence aSN1Sequence2 = ASN1Sequence.getInstance(aSN1Sequence.getObjectAt(1));
        this.f87700k = ASN1Integer.getInstance(aSN1Sequence2.getObjectAt(0)).intPositiveValueExact();
        this.f87699j = ASN1Integer.getInstance(aSN1Sequence2.getObjectAt(1)).intPositiveValueExact();
        this.f87701l = ASN1Integer.getInstance(aSN1Sequence2.getObjectAt(2)).intPositiveValueExact();
    }

    public static DSTU4145BinaryField getInstance(Object obj) {
        if (obj instanceof DSTU4145BinaryField) {
            return (DSTU4145BinaryField) obj;
        }
        if (obj != null) {
            return new DSTU4145BinaryField(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public int getK1() {
        return this.f87700k;
    }

    public int getK2() {
        return this.f87699j;
    }

    public int getK3() {
        return this.f87701l;
    }

    public int getM() {
        return this.f87702m;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(2);
        aSN1EncodableVector.add(new ASN1Integer(this.f87702m));
        if (this.f87699j == 0) {
            aSN1EncodableVector.add(new ASN1Integer(this.f87700k));
        } else {
            ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector(3);
            aSN1EncodableVector2.add(new ASN1Integer(this.f87700k));
            aSN1EncodableVector2.add(new ASN1Integer(this.f87699j));
            aSN1EncodableVector2.add(new ASN1Integer(this.f87701l));
            aSN1EncodableVector.add(new DERSequence(aSN1EncodableVector2));
        }
        return new DERSequence(aSN1EncodableVector);
    }

    public DSTU4145BinaryField(int i10, int i11, int i12, int i13) {
        this.f87702m = i10;
        this.f87700k = i11;
        this.f87699j = i12;
        this.f87701l = i13;
    }

    public DSTU4145BinaryField(int i10, int i11) {
        this(i10, i11, 0, 0);
    }
}
