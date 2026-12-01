package org.bouncycastle.asn1.oiw;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

/* JADX INFO: loaded from: classes5.dex */
public class ElGamalParameter extends ASN1Object {

    /* JADX INFO: renamed from: g */
    ASN1Integer f87692g;

    /* JADX INFO: renamed from: p */
    ASN1Integer f87693p;

    private ElGamalParameter(ASN1Sequence aSN1Sequence) {
        Enumeration objects = aSN1Sequence.getObjects();
        this.f87693p = (ASN1Integer) objects.nextElement();
        this.f87692g = (ASN1Integer) objects.nextElement();
    }

    public static ElGamalParameter getInstance(Object obj) {
        if (obj instanceof ElGamalParameter) {
            return (ElGamalParameter) obj;
        }
        if (obj != null) {
            return new ElGamalParameter(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public BigInteger getG() {
        return this.f87692g.getPositiveValue();
    }

    public BigInteger getP() {
        return this.f87693p.getPositiveValue();
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(2);
        aSN1EncodableVector.add(this.f87693p);
        aSN1EncodableVector.add(this.f87692g);
        return new DERSequence(aSN1EncodableVector);
    }

    public ElGamalParameter(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f87693p = new ASN1Integer(bigInteger);
        this.f87692g = new ASN1Integer(bigInteger2);
    }
}
