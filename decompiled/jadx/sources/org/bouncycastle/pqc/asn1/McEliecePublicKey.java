package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;

/* JADX INFO: loaded from: classes5.dex */
public class McEliecePublicKey extends ASN1Object {

    /* JADX INFO: renamed from: g */
    private final GF2Matrix f88470g;

    /* JADX INFO: renamed from: n */
    private final int f88471n;

    /* JADX INFO: renamed from: t */
    private final int f88472t;

    private McEliecePublicKey(ASN1Sequence aSN1Sequence) {
        this.f88471n = ((ASN1Integer) aSN1Sequence.getObjectAt(0)).intValueExact();
        this.f88472t = ((ASN1Integer) aSN1Sequence.getObjectAt(1)).intValueExact();
        this.f88470g = new GF2Matrix(((ASN1OctetString) aSN1Sequence.getObjectAt(2)).getOctets());
    }

    public static McEliecePublicKey getInstance(Object obj) {
        if (obj instanceof McEliecePublicKey) {
            return (McEliecePublicKey) obj;
        }
        if (obj != null) {
            return new McEliecePublicKey(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public GF2Matrix getG() {
        return new GF2Matrix(this.f88470g);
    }

    public int getN() {
        return this.f88471n;
    }

    public int getT() {
        return this.f88472t;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1Integer(this.f88471n));
        aSN1EncodableVector.add(new ASN1Integer(this.f88472t));
        aSN1EncodableVector.add(new DEROctetString(this.f88470g.getEncoded()));
        return new DERSequence(aSN1EncodableVector);
    }

    public McEliecePublicKey(int i10, int i11, GF2Matrix gF2Matrix) {
        this.f88471n = i10;
        this.f88472t = i11;
        this.f88470g = new GF2Matrix(gF2Matrix);
    }
}
