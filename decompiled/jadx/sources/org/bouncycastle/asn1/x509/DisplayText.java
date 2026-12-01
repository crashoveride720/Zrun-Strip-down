package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1String;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERBMPString;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.DERUTF8String;
import org.bouncycastle.asn1.DERVisibleString;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class DisplayText extends ASN1Object implements ASN1Choice {
    public static final int CONTENT_TYPE_BMPSTRING = 1;
    public static final int CONTENT_TYPE_IA5STRING = 0;
    public static final int CONTENT_TYPE_UTF8STRING = 2;
    public static final int CONTENT_TYPE_VISIBLESTRING = 3;
    public static final int DISPLAY_TEXT_MAXIMUM_SIZE = 200;
    int contentType;
    ASN1String contents;

    public DisplayText(int i10, String str) {
        str = str.length() > 200 ? str.substring(0, 200) : str;
        this.contentType = i10;
        ASN1String dERUTF8String = i10 != 0 ? i10 != 1 ? (i10 == 2 || i10 != 3) ? new DERUTF8String(str) : new DERVisibleString(str) : new DERBMPString(str) : new DERIA5String(str);
        this.contents = dERUTF8String;
    }

    public static DisplayText getInstance(Object obj) {
        if (obj instanceof ASN1String) {
            return new DisplayText((ASN1String) obj);
        }
        if (obj == null || (obj instanceof DisplayText)) {
            return (DisplayText) obj;
        }
        C16412h0.m82600a("illegal object in getInstance: ".concat(obj.getClass().getName()));
        return null;
    }

    public String getString() {
        return this.contents.getString();
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        return (ASN1Primitive) this.contents;
    }

    public static DisplayText getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z10) {
        return getInstance(aSN1TaggedObject.getObject());
    }

    public DisplayText(String str) {
        str = str.length() > 200 ? str.substring(0, 200) : str;
        this.contentType = 2;
        this.contents = new DERUTF8String(str);
    }

    private DisplayText(ASN1String aSN1String) {
        int i10;
        this.contents = aSN1String;
        if (aSN1String instanceof DERUTF8String) {
            i10 = 2;
        } else if (aSN1String instanceof DERBMPString) {
            i10 = 1;
        } else if (aSN1String instanceof DERIA5String) {
            i10 = 0;
        } else {
            if (!(aSN1String instanceof DERVisibleString)) {
                C16412h0.m82600a("unknown STRING type in DisplayText");
                throw null;
            }
            i10 = 3;
        }
        this.contentType = i10;
    }
}
