package org.bouncycastle.asn1.p532x9;

import com.baidu.p057b.p058a.C3533o;
import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class DHDomainParameters extends ASN1Object {

    /* JADX INFO: renamed from: g */
    private ASN1Integer f87743g;

    /* JADX INFO: renamed from: j */
    private ASN1Integer f87744j;

    /* JADX INFO: renamed from: p */
    private ASN1Integer f87745p;

    /* JADX INFO: renamed from: q */
    private ASN1Integer f87746q;
    private DHValidationParms validationParms;

    private DHDomainParameters(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() < 3 || aSN1Sequence.size() > 5) {
            C3533o.m15302a("Bad sequence size: ", aSN1Sequence.size());
            throw null;
        }
        Enumeration objects = aSN1Sequence.getObjects();
        this.f87745p = ASN1Integer.getInstance(objects.nextElement());
        this.f87743g = ASN1Integer.getInstance(objects.nextElement());
        this.f87746q = ASN1Integer.getInstance(objects.nextElement());
        ASN1Encodable next = getNext(objects);
        if (next != null && (next instanceof ASN1Integer)) {
            this.f87744j = ASN1Integer.getInstance(next);
            next = getNext(objects);
        }
        if (next != null) {
            this.validationParms = DHValidationParms.getInstance(next.toASN1Primitive());
        }
    }

    public static DHDomainParameters getInstance(Object obj) {
        if (obj == null || (obj instanceof DHDomainParameters)) {
            return (DHDomainParameters) obj;
        }
        if (obj instanceof ASN1Sequence) {
            return new DHDomainParameters((ASN1Sequence) obj);
        }
        C16412h0.m82600a("Invalid DHDomainParameters: ".concat(obj.getClass().getName()));
        return null;
    }

    private static ASN1Encodable getNext(Enumeration enumeration) {
        if (enumeration.hasMoreElements()) {
            return (ASN1Encodable) enumeration.nextElement();
        }
        return null;
    }

    public ASN1Integer getG() {
        return this.f87743g;
    }

    public ASN1Integer getJ() {
        return this.f87744j;
    }

    public ASN1Integer getP() {
        return this.f87745p;
    }

    public ASN1Integer getQ() {
        return this.f87746q;
    }

    public DHValidationParms getValidationParms() {
        return this.validationParms;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(5);
        aSN1EncodableVector.add(this.f87745p);
        aSN1EncodableVector.add(this.f87743g);
        aSN1EncodableVector.add(this.f87746q);
        ASN1Integer aSN1Integer = this.f87744j;
        if (aSN1Integer != null) {
            aSN1EncodableVector.add(aSN1Integer);
        }
        DHValidationParms dHValidationParms = this.validationParms;
        if (dHValidationParms != null) {
            aSN1EncodableVector.add(dHValidationParms);
        }
        return new DERSequence(aSN1EncodableVector);
    }

    public static DHDomainParameters getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z10) {
        return getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, z10));
    }

    public DHDomainParameters(ASN1Integer aSN1Integer, ASN1Integer aSN1Integer2, ASN1Integer aSN1Integer3, ASN1Integer aSN1Integer4, DHValidationParms dHValidationParms) {
        if (aSN1Integer == null) {
            C16412h0.m82600a("'p' cannot be null");
            throw null;
        }
        if (aSN1Integer2 == null) {
            C16412h0.m82600a("'g' cannot be null");
            throw null;
        }
        if (aSN1Integer3 == null) {
            C16412h0.m82600a("'q' cannot be null");
            throw null;
        }
        this.f87745p = aSN1Integer;
        this.f87743g = aSN1Integer2;
        this.f87746q = aSN1Integer3;
        this.f87744j = aSN1Integer4;
        this.validationParms = dHValidationParms;
    }

    public DHDomainParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, DHValidationParms dHValidationParms) {
        if (bigInteger == null) {
            C16412h0.m82600a("'p' cannot be null");
            throw null;
        }
        if (bigInteger2 == null) {
            C16412h0.m82600a("'g' cannot be null");
            throw null;
        }
        if (bigInteger3 == null) {
            C16412h0.m82600a("'q' cannot be null");
            throw null;
        }
        this.f87745p = new ASN1Integer(bigInteger);
        this.f87743g = new ASN1Integer(bigInteger2);
        this.f87746q = new ASN1Integer(bigInteger3);
        this.f87744j = new ASN1Integer(bigInteger4);
        this.validationParms = dHValidationParms;
    }
}
