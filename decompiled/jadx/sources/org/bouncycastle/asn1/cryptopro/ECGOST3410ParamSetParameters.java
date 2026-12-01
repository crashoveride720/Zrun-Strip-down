package org.bouncycastle.asn1.cryptopro;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class ECGOST3410ParamSetParameters extends ASN1Object {

    /* JADX INFO: renamed from: a */
    ASN1Integer f87678a;

    /* JADX INFO: renamed from: b */
    ASN1Integer f87679b;

    /* JADX INFO: renamed from: p */
    ASN1Integer f87680p;

    /* JADX INFO: renamed from: q */
    ASN1Integer f87681q;

    /* JADX INFO: renamed from: x */
    ASN1Integer f87682x;

    /* JADX INFO: renamed from: y */
    ASN1Integer f87683y;

    public ECGOST3410ParamSetParameters(ASN1Sequence aSN1Sequence) {
        Enumeration objects = aSN1Sequence.getObjects();
        this.f87678a = (ASN1Integer) objects.nextElement();
        this.f87679b = (ASN1Integer) objects.nextElement();
        this.f87680p = (ASN1Integer) objects.nextElement();
        this.f87681q = (ASN1Integer) objects.nextElement();
        this.f87682x = (ASN1Integer) objects.nextElement();
        this.f87683y = (ASN1Integer) objects.nextElement();
    }

    public static ECGOST3410ParamSetParameters getInstance(Object obj) {
        if (obj == null || (obj instanceof ECGOST3410ParamSetParameters)) {
            return (ECGOST3410ParamSetParameters) obj;
        }
        if (obj instanceof ASN1Sequence) {
            return new ECGOST3410ParamSetParameters((ASN1Sequence) obj);
        }
        C16412h0.m82600a("Invalid GOST3410Parameter: ".concat(obj.getClass().getName()));
        return null;
    }

    public BigInteger getA() {
        return this.f87678a.getPositiveValue();
    }

    public BigInteger getP() {
        return this.f87680p.getPositiveValue();
    }

    public BigInteger getQ() {
        return this.f87681q.getPositiveValue();
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(6);
        aSN1EncodableVector.add(this.f87678a);
        aSN1EncodableVector.add(this.f87679b);
        aSN1EncodableVector.add(this.f87680p);
        aSN1EncodableVector.add(this.f87681q);
        aSN1EncodableVector.add(this.f87682x);
        aSN1EncodableVector.add(this.f87683y);
        return new DERSequence(aSN1EncodableVector);
    }

    public static ECGOST3410ParamSetParameters getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z10) {
        return getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, z10));
    }

    public ECGOST3410ParamSetParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, int i10, BigInteger bigInteger5) {
        this.f87678a = new ASN1Integer(bigInteger);
        this.f87679b = new ASN1Integer(bigInteger2);
        this.f87680p = new ASN1Integer(bigInteger3);
        this.f87681q = new ASN1Integer(bigInteger4);
        this.f87682x = new ASN1Integer(i10);
        this.f87683y = new ASN1Integer(bigInteger5);
    }
}
