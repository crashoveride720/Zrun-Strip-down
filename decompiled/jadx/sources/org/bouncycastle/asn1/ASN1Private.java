package org.bouncycastle.asn1;

import com.baidu.p055ar.C2923a0;
import com.google.gson.C10590a;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.io.IOException;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.encoders.Hex;
import p490n6.C16412h0;
import p614rp.C18229i;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ASN1Private extends ASN1Primitive {
    protected final boolean isConstructed;
    protected final byte[] octets;
    protected final int tag;

    public ASN1Private(boolean z10, int i10, byte[] bArr) {
        this.isConstructed = z10;
        this.tag = i10;
        this.octets = Arrays.clone(bArr);
    }

    public static ASN1Private getInstance(Object obj) {
        if (obj == null || (obj instanceof ASN1Private)) {
            return (ASN1Private) obj;
        }
        if (!(obj instanceof byte[])) {
            C16412h0.m82600a("unknown object in getInstance: ".concat(obj.getClass().getName()));
            return null;
        }
        try {
            return getInstance(ASN1Primitive.fromByteArray((byte[]) obj));
        } catch (IOException e10) {
            C18229i.m88596a("Failed to construct object from byte[]: ", e10.getMessage());
            return null;
        }
    }

    public static int getLengthOfHeader(byte[] bArr) {
        byte b10 = bArr[1];
        int i10 = b10 & 255;
        if (i10 == 128 || i10 <= 127) {
            return 2;
        }
        int i11 = b10 & 127;
        if (i11 <= 4) {
            return i11 + 2;
        }
        C10590a.m61652a("DER length more than 4 bytes: ", i11);
        return 0;
    }

    private byte[] replaceTagNumber(int i10, byte[] bArr) throws IOException {
        int i11;
        if ((bArr[0] & BTConstants.NOTIFY_TYPE_OTHER) == 31) {
            byte b10 = bArr[1];
            int i12 = b10 & 255;
            if ((b10 & 127) == 0) {
                C2923a0.m12816a("corrupted stream - invalid high tag number found");
                return null;
            }
            i11 = 2;
            while ((i12 & 128) != 0) {
                i12 = bArr[i11] & 255;
                i11++;
            }
        } else {
            i11 = 1;
        }
        int length = bArr.length - i11;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, i11, bArr2, 1, length);
        bArr2[0] = (byte) i10;
        return bArr2;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof ASN1Private)) {
            return false;
        }
        ASN1Private aSN1Private = (ASN1Private) aSN1Primitive;
        return this.isConstructed == aSN1Private.isConstructed && this.tag == aSN1Private.tag && Arrays.areEqual(this.octets, aSN1Private.octets);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public void encode(ASN1OutputStream aSN1OutputStream, boolean z10) throws IOException {
        aSN1OutputStream.writeEncoded(z10, this.isConstructed ? 224 : 192, this.tag, this.octets);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public int encodedLength() throws IOException {
        return StreamUtil.calculateTagLength(this.tag) + StreamUtil.calculateBodyLength(this.octets.length) + this.octets.length;
    }

    public byte[] getContents() {
        return Arrays.clone(this.octets);
    }

    public ASN1Primitive getObject(int i10) throws IOException {
        if (i10 >= 31) {
            C2923a0.m12816a("unsupported tag number");
            return null;
        }
        byte[] encoded = getEncoded();
        byte[] bArrReplaceTagNumber = replaceTagNumber(i10, encoded);
        if ((encoded[0] & CommandCode.COMMAND_SET_REAL_SYNCH) != 0) {
            bArrReplaceTagNumber[0] = (byte) (bArrReplaceTagNumber[0] | CommandCode.COMMAND_SET_REAL_SYNCH);
        }
        return ASN1Primitive.fromByteArray(bArrReplaceTagNumber);
    }

    public int getPrivateTag() {
        return this.tag;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.ASN1Object
    public int hashCode() {
        boolean z10 = this.isConstructed;
        return ((z10 ? 1 : 0) ^ this.tag) ^ Arrays.hashCode(this.octets);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public boolean isConstructed() {
        return this.isConstructed;
    }

    public String toString() {
        String hexString;
        StringBuffer stringBuffer = new StringBuffer("[");
        if (isConstructed()) {
            stringBuffer.append("CONSTRUCTED ");
        }
        stringBuffer.append("PRIVATE ");
        stringBuffer.append(Integer.toString(getPrivateTag()));
        stringBuffer.append("]");
        if (this.octets != null) {
            stringBuffer.append(" #");
            hexString = Hex.toHexString(this.octets);
        } else {
            hexString = " #null";
        }
        stringBuffer.append(hexString);
        stringBuffer.append(" ");
        return stringBuffer.toString();
    }

    public ASN1Primitive getObject() throws IOException {
        return ASN1Primitive.fromByteArray(getContents());
    }
}
