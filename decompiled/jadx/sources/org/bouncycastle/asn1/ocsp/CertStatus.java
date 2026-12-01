package org.bouncycastle.asn1.ocsp;

import com.baidu.p057b.p058a.C3533o;
import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DERTaggedObject;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class CertStatus extends ASN1Object implements ASN1Choice {
    private int tagNo;
    private ASN1Encodable value;

    private CertStatus(ASN1TaggedObject aSN1TaggedObject) {
        ASN1Encodable revokedInfo;
        this.tagNo = aSN1TaggedObject.getTagNo();
        int tagNo = aSN1TaggedObject.getTagNo();
        if (tagNo == 0) {
            revokedInfo = DERNull.INSTANCE;
        } else if (tagNo != 1) {
            if (tagNo != 2) {
                C3533o.m15302a("Unknown tag encountered: ", aSN1TaggedObject.getTagNo());
                throw null;
            }
            revokedInfo = DERNull.INSTANCE;
        } else {
            revokedInfo = RevokedInfo.getInstance(aSN1TaggedObject, false);
        }
        this.value = revokedInfo;
    }

    public static CertStatus getInstance(Object obj) {
        if (obj == null || (obj instanceof CertStatus)) {
            return (CertStatus) obj;
        }
        if (obj instanceof ASN1TaggedObject) {
            return new CertStatus((ASN1TaggedObject) obj);
        }
        C16412h0.m82600a("unknown object in factory: ".concat(obj.getClass().getName()));
        return null;
    }

    public ASN1Encodable getStatus() {
        return this.value;
    }

    public int getTagNo() {
        return this.tagNo;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        return new DERTaggedObject(false, this.tagNo, this.value);
    }

    public static CertStatus getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z10) {
        return getInstance(aSN1TaggedObject.getObject());
    }

    public CertStatus(int i10, ASN1Encodable aSN1Encodable) {
        this.tagNo = i10;
        this.value = aSN1Encodable;
    }

    public CertStatus() {
        this.tagNo = 0;
        this.value = DERNull.INSTANCE;
    }

    public CertStatus(RevokedInfo revokedInfo) {
        this.tagNo = 1;
        this.value = revokedInfo;
    }
}
