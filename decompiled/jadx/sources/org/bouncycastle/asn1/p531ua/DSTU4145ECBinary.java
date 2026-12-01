package org.bouncycastle.asn1.p531ua;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.math.field.PolynomialExtensionField;
import org.bouncycastle.math.p539ec.ECAlgorithms;
import org.bouncycastle.math.p539ec.ECCurve;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class DSTU4145ECBinary extends ASN1Object {

    /* JADX INFO: renamed from: a */
    ASN1Integer f87703a;

    /* JADX INFO: renamed from: b */
    ASN1OctetString f87704b;

    /* JADX INFO: renamed from: bp */
    ASN1OctetString f87705bp;

    /* JADX INFO: renamed from: f */
    DSTU4145BinaryField f87706f;

    /* JADX INFO: renamed from: n */
    ASN1Integer f87707n;
    BigInteger version;

    public DSTU4145ECBinary(ECDomainParameters eCDomainParameters) {
        DSTU4145BinaryField dSTU4145BinaryField;
        this.version = BigInteger.valueOf(0L);
        ECCurve curve = eCDomainParameters.getCurve();
        if (!ECAlgorithms.isF2mCurve(curve)) {
            C16412h0.m82600a("only binary domain is possible");
            throw null;
        }
        int[] exponentsPresent = ((PolynomialExtensionField) curve.getField()).getMinimalPolynomial().getExponentsPresent();
        if (exponentsPresent.length == 3) {
            dSTU4145BinaryField = new DSTU4145BinaryField(exponentsPresent[2], exponentsPresent[1]);
        } else {
            if (exponentsPresent.length != 5) {
                C16412h0.m82600a("curve must have a trinomial or pentanomial basis");
                throw null;
            }
            dSTU4145BinaryField = new DSTU4145BinaryField(exponentsPresent[4], exponentsPresent[1], exponentsPresent[2], exponentsPresent[3]);
        }
        this.f87706f = dSTU4145BinaryField;
        this.f87703a = new ASN1Integer(curve.getA().toBigInteger());
        this.f87704b = new DEROctetString(curve.getB().getEncoded());
        this.f87707n = new ASN1Integer(eCDomainParameters.getN());
        this.f87705bp = new DEROctetString(DSTU4145PointEncoder.encodePoint(eCDomainParameters.getG()));
    }

    public static DSTU4145ECBinary getInstance(Object obj) {
        if (obj instanceof DSTU4145ECBinary) {
            return (DSTU4145ECBinary) obj;
        }
        if (obj != null) {
            return new DSTU4145ECBinary(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public BigInteger getA() {
        return this.f87703a.getValue();
    }

    public byte[] getB() {
        return Arrays.clone(this.f87704b.getOctets());
    }

    public DSTU4145BinaryField getField() {
        return this.f87706f;
    }

    public byte[] getG() {
        return Arrays.clone(this.f87705bp.getOctets());
    }

    public BigInteger getN() {
        return this.f87707n.getValue();
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(6);
        if (this.version.compareTo(BigInteger.valueOf(0L)) != 0) {
            aSN1EncodableVector.add(new DERTaggedObject(true, 0, new ASN1Integer(this.version)));
        }
        aSN1EncodableVector.add(this.f87706f);
        aSN1EncodableVector.add(this.f87703a);
        aSN1EncodableVector.add(this.f87704b);
        aSN1EncodableVector.add(this.f87707n);
        aSN1EncodableVector.add(this.f87705bp);
        return new DERSequence(aSN1EncodableVector);
    }

    private DSTU4145ECBinary(ASN1Sequence aSN1Sequence) {
        this.version = BigInteger.valueOf(0L);
        int i10 = 0;
        if (aSN1Sequence.getObjectAt(0) instanceof ASN1TaggedObject) {
            ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) aSN1Sequence.getObjectAt(0);
            if (!aSN1TaggedObject.isExplicit() || aSN1TaggedObject.getTagNo() != 0) {
                C16412h0.m82600a("object parse error");
                throw null;
            }
            this.version = ASN1Integer.getInstance(aSN1TaggedObject.getLoadedObject()).getValue();
            i10 = 1;
        }
        this.f87706f = DSTU4145BinaryField.getInstance(aSN1Sequence.getObjectAt(i10));
        this.f87703a = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(i10 + 1));
        this.f87704b = ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(i10 + 2));
        this.f87707n = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(i10 + 3));
        this.f87705bp = ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(i10 + 4));
    }
}
