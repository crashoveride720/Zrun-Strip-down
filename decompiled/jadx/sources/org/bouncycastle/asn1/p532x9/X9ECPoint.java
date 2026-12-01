package org.bouncycastle.asn1.p532x9;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.math.p539ec.ECCurve;
import org.bouncycastle.math.p539ec.ECPoint;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class X9ECPoint extends ASN1Object {

    /* JADX INFO: renamed from: c */
    private ECCurve f87755c;
    private final ASN1OctetString encoding;

    /* JADX INFO: renamed from: p */
    private ECPoint f87756p;

    public X9ECPoint(ECPoint eCPoint, boolean z10) {
        this.f87756p = eCPoint.normalize();
        this.encoding = new DEROctetString(eCPoint.getEncoded(z10));
    }

    public synchronized ECPoint getPoint() {
        try {
            if (this.f87756p == null) {
                this.f87756p = this.f87755c.decodePoint(this.encoding.getOctets()).normalize();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f87756p;
    }

    public byte[] getPointEncoding() {
        return Arrays.clone(this.encoding.getOctets());
    }

    public boolean isPointCompressed() {
        byte b10;
        byte[] octets = this.encoding.getOctets();
        return octets != null && octets.length > 0 && ((b10 = octets[0]) == 2 || b10 == 3);
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        return this.encoding;
    }

    public X9ECPoint(ECCurve eCCurve, byte[] bArr) {
        this.f87755c = eCCurve;
        this.encoding = new DEROctetString(Arrays.clone(bArr));
    }

    public X9ECPoint(ECCurve eCCurve, ASN1OctetString aSN1OctetString) {
        this(eCCurve, aSN1OctetString.getOctets());
    }
}
