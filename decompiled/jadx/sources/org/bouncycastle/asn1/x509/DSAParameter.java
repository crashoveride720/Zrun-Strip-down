package org.bouncycastle.asn1.x509;

import com.baidu.p057b.p058a.C3533o;
import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;

/* JADX INFO: loaded from: classes5.dex */
public class DSAParameter extends ASN1Object {

    /* JADX INFO: renamed from: g */
    ASN1Integer f87728g;

    /* JADX INFO: renamed from: p */
    ASN1Integer f87729p;

    /* JADX INFO: renamed from: q */
    ASN1Integer f87730q;

    private DSAParameter(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() != 3) {
            C3533o.m15302a("Bad sequence size: ", aSN1Sequence.size());
            throw null;
        }
        Enumeration objects = aSN1Sequence.getObjects();
        this.f87729p = ASN1Integer.getInstance(objects.nextElement());
        this.f87730q = ASN1Integer.getInstance(objects.nextElement());
        this.f87728g = ASN1Integer.getInstance(objects.nextElement());
    }

    public static DSAParameter getInstance(Object obj) {
        if (obj instanceof DSAParameter) {
            return (DSAParameter) obj;
        }
        if (obj != null) {
            return new DSAParameter(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public BigInteger getG() {
        return this.f87728g.getPositiveValue();
    }

    public BigInteger getP() {
        return this.f87729p.getPositiveValue();
    }

    public BigInteger getQ() {
        return this.f87730q.getPositiveValue();
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(3);
        aSN1EncodableVector.add(this.f87729p);
        aSN1EncodableVector.add(this.f87730q);
        aSN1EncodableVector.add(this.f87728g);
        return new DERSequence(aSN1EncodableVector);
    }

    public static DSAParameter getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z10) {
        return getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, z10));
    }

    public DSAParameter(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f87729p = new ASN1Integer(bigInteger);
        this.f87730q = new ASN1Integer(bigInteger2);
        this.f87728g = new ASN1Integer(bigInteger3);
    }
}
