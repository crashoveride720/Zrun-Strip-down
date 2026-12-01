package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.DERUTF8String;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class IetfAttrSyntax extends ASN1Object {
    public static final int VALUE_OCTETS = 1;
    public static final int VALUE_OID = 2;
    public static final int VALUE_UTF8 = 3;
    GeneralNames policyAuthority;
    int valueChoice;
    Vector values = new Vector();

    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    /* JADX WARN: Code duplicated, block: B:14:0x0050  */
    /* JADX WARN: Code duplicated, block: B:16:0x005a  */
    /* JADX WARN: Code duplicated, block: B:17:0x005c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071 A[LOOP:0: B:12:0x004a->B:28:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:37:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0077 A[SYNTHETIC] */
    private IetfAttrSyntax(ASN1Sequence aSN1Sequence) {
        Enumeration objects;
        ASN1Primitive aSN1Primitive;
        int i10;
        GeneralNames generalNames;
        this.policyAuthority = null;
        this.valueChoice = -1;
        int i11 = 0;
        if (!(aSN1Sequence.getObjectAt(0) instanceof ASN1TaggedObject)) {
            generalNames = aSN1Sequence.size() == 2 ? GeneralNames.getInstance(aSN1Sequence.getObjectAt(0)) : generalNames;
            if (aSN1Sequence.getObjectAt(i11) instanceof ASN1Sequence) {
                C16412h0.m82600a("Non-IetfAttrSyntax encoding");
                throw null;
            }
            objects = ((ASN1Sequence) aSN1Sequence.getObjectAt(i11)).getObjects();
            while (objects.hasMoreElements()) {
                aSN1Primitive = (ASN1Primitive) objects.nextElement();
                if (aSN1Primitive instanceof ASN1ObjectIdentifier) {
                    i10 = 2;
                } else if (aSN1Primitive instanceof DERUTF8String) {
                    i10 = 3;
                } else {
                    if (aSN1Primitive instanceof DEROctetString) {
                        C16412h0.m82600a("Bad value type encoding IetfAttrSyntax");
                        throw null;
                    }
                    i10 = 1;
                }
                if (this.valueChoice < 0) {
                    this.valueChoice = i10;
                }
                if (i10 == this.valueChoice) {
                    C16412h0.m82600a("Mix of value types in IetfAttrSyntax");
                    throw null;
                }
                this.values.addElement(aSN1Primitive);
            }
        }
        generalNames = GeneralNames.getInstance((ASN1TaggedObject) aSN1Sequence.getObjectAt(0), false);
        this.policyAuthority = generalNames;
        i11 = 1;
        if (aSN1Sequence.getObjectAt(i11) instanceof ASN1Sequence) {
            C16412h0.m82600a("Non-IetfAttrSyntax encoding");
            throw null;
        }
        objects = ((ASN1Sequence) aSN1Sequence.getObjectAt(i11)).getObjects();
        while (objects.hasMoreElements()) {
            aSN1Primitive = (ASN1Primitive) objects.nextElement();
            if (aSN1Primitive instanceof ASN1ObjectIdentifier) {
                i10 = 2;
            } else if (aSN1Primitive instanceof DERUTF8String) {
                i10 = 3;
            } else {
                if (aSN1Primitive instanceof DEROctetString) {
                    C16412h0.m82600a("Bad value type encoding IetfAttrSyntax");
                    throw null;
                }
                i10 = 1;
            }
            if (this.valueChoice < 0) {
                this.valueChoice = i10;
            }
            if (i10 == this.valueChoice) {
                C16412h0.m82600a("Mix of value types in IetfAttrSyntax");
                throw null;
            }
            this.values.addElement(aSN1Primitive);
        }
    }

    public static IetfAttrSyntax getInstance(Object obj) {
        if (obj instanceof IetfAttrSyntax) {
            return (IetfAttrSyntax) obj;
        }
        if (obj != null) {
            return new IetfAttrSyntax(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public GeneralNames getPolicyAuthority() {
        return this.policyAuthority;
    }

    public int getValueType() {
        return this.valueChoice;
    }

    public Object[] getValues() {
        int i10 = 0;
        if (getValueType() == 1) {
            int size = this.values.size();
            ASN1OctetString[] aSN1OctetStringArr = new ASN1OctetString[size];
            while (i10 != size) {
                aSN1OctetStringArr[i10] = (ASN1OctetString) this.values.elementAt(i10);
                i10++;
            }
            return aSN1OctetStringArr;
        }
        int valueType = getValueType();
        Vector vector = this.values;
        if (valueType == 2) {
            int size2 = vector.size();
            ASN1ObjectIdentifier[] aSN1ObjectIdentifierArr = new ASN1ObjectIdentifier[size2];
            while (i10 != size2) {
                aSN1ObjectIdentifierArr[i10] = (ASN1ObjectIdentifier) this.values.elementAt(i10);
                i10++;
            }
            return aSN1ObjectIdentifierArr;
        }
        int size3 = vector.size();
        DERUTF8String[] dERUTF8StringArr = new DERUTF8String[size3];
        while (i10 != size3) {
            dERUTF8StringArr[i10] = (DERUTF8String) this.values.elementAt(i10);
            i10++;
        }
        return dERUTF8StringArr;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(2);
        GeneralNames generalNames = this.policyAuthority;
        if (generalNames != null) {
            aSN1EncodableVector.add(new DERTaggedObject(0, generalNames));
        }
        ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector(this.values.size());
        Enumeration enumerationElements = this.values.elements();
        while (enumerationElements.hasMoreElements()) {
            aSN1EncodableVector2.add((ASN1Encodable) enumerationElements.nextElement());
        }
        aSN1EncodableVector.add(new DERSequence(aSN1EncodableVector2));
        return new DERSequence(aSN1EncodableVector);
    }
}
