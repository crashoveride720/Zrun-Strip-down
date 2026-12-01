package org.bouncycastle.asn1.p532x9;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class DHPublicKey extends ASN1Object {

    /* JADX INFO: renamed from: y */
    private ASN1Integer f87747y;

    public DHPublicKey(BigInteger bigInteger) {
        if (bigInteger != null) {
            this.f87747y = new ASN1Integer(bigInteger);
        } else {
            C16412h0.m82600a("'y' cannot be null");
            throw null;
        }
    }

    public static DHPublicKey getInstance(Object obj) {
        if (obj == null || (obj instanceof DHPublicKey)) {
            return (DHPublicKey) obj;
        }
        if (obj instanceof ASN1Integer) {
            return new DHPublicKey((ASN1Integer) obj);
        }
        C16412h0.m82600a("Invalid DHPublicKey: ".concat(obj.getClass().getName()));
        return null;
    }

    public BigInteger getY() {
        return this.f87747y.getPositiveValue();
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        return this.f87747y;
    }

    private DHPublicKey(ASN1Integer aSN1Integer) {
        if (aSN1Integer != null) {
            this.f87747y = aSN1Integer;
        } else {
            C16412h0.m82600a("'y' cannot be null");
            throw null;
        }
    }

    public static DHPublicKey getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z10) {
        return getInstance(ASN1Integer.getInstance(aSN1TaggedObject, z10));
    }
}
