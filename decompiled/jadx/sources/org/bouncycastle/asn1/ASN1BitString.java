package org.bouncycastle.asn1;

import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p057b.C3582i;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.p541io.Streams;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ASN1BitString extends ASN1Primitive implements ASN1String {
    private static final char[] table = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    protected final byte[] data;
    protected final int padBits;

    public ASN1BitString(byte[] bArr, int i10) {
        if (bArr == null) {
            C3582i.m15514a("'data' cannot be null");
            throw null;
        }
        if (bArr.length == 0 && i10 != 0) {
            C16412h0.m82600a("zero length data with non-zero pad bits");
            throw null;
        }
        if (i10 > 7 || i10 < 0) {
            C16412h0.m82600a("pad bits cannot be greater than 7 or less than 0");
            throw null;
        }
        this.data = Arrays.clone(bArr);
        this.padBits = i10;
    }

    public static ASN1BitString fromInputStream(int i10, InputStream inputStream) throws IOException {
        if (i10 < 1) {
            C16412h0.m82600a("truncated BIT STRING detected");
            return null;
        }
        int i11 = inputStream.read();
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        if (i12 != 0) {
            if (Streams.readFully(inputStream, bArr) != i12) {
                throw new EOFException("EOF encountered in middle of BIT STRING");
            }
            if (i11 > 0 && i11 < 8) {
                byte b10 = bArr[i10 - 2];
                if (b10 != ((byte) ((255 << i11) & b10))) {
                    return new DLBitString(bArr, i11);
                }
            }
        }
        return new DERBitString(bArr, i11);
    }

    public static byte[] getBytes(int i10) {
        if (i10 == 0) {
            return new byte[0];
        }
        int i11 = 4;
        for (int i12 = 3; i12 >= 1 && ((255 << (i12 * 8)) & i10) == 0; i12--) {
            i11--;
        }
        byte[] bArr = new byte[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            bArr[i13] = (byte) ((i10 >> (i13 * 8)) & 255);
        }
        return bArr;
    }

    public static int getPadBits(int i10) {
        int i11;
        int i12 = 3;
        while (true) {
            if (i12 < 0) {
                i11 = 0;
                break;
            }
            if (i12 != 0) {
                int i13 = i10 >> (i12 * 8);
                if (i13 != 0) {
                    i11 = i13 & 255;
                    break;
                }
                i12--;
            } else {
                if (i10 != 0) {
                    i11 = i10 & 255;
                    break;
                }
                i12--;
            }
        }
        if (i11 == 0) {
            return 0;
        }
        int i14 = 1;
        while (true) {
            i11 <<= 1;
            if ((i11 & 255) == 0) {
                return 8 - i14;
            }
            i14++;
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof ASN1BitString)) {
            return false;
        }
        ASN1BitString aSN1BitString = (ASN1BitString) aSN1Primitive;
        if (this.padBits != aSN1BitString.padBits) {
            return false;
        }
        byte[] bArr = this.data;
        byte[] bArr2 = aSN1BitString.data;
        int length = bArr.length;
        if (length != bArr2.length) {
            return false;
        }
        int i10 = length - 1;
        if (i10 < 0) {
            return true;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
        }
        byte b10 = bArr[i10];
        int i12 = this.padBits;
        return ((byte) (b10 & (255 << i12))) == ((byte) (bArr2[i10] & (255 << i12)));
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public abstract void encode(ASN1OutputStream aSN1OutputStream, boolean z10) throws IOException;

    public ASN1Primitive getLoadedObject() {
        return toASN1Primitive();
    }

    public byte[] getOctets() {
        if (this.padBits == 0) {
            return Arrays.clone(this.data);
        }
        C18248r0.m88772a("attempt to get non-octet aligned data from BIT STRING");
        return null;
    }

    @Override // org.bouncycastle.asn1.ASN1String
    public String getString() {
        StringBuffer stringBuffer = new StringBuffer("#");
        try {
            byte[] encoded = getEncoded();
            for (int i10 = 0; i10 != encoded.length; i10++) {
                char[] cArr = table;
                stringBuffer.append(cArr[(encoded[i10] >>> 4) & 15]);
                stringBuffer.append(cArr[encoded[i10] & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e10) {
            throw new ASN1ParsingException("Internal error encoding BitString: " + e10.getMessage(), e10);
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.ASN1Object
    public int hashCode() {
        byte[] bArr = this.data;
        int length = bArr.length - 1;
        if (length < 0) {
            return 1;
        }
        return ((Arrays.hashCode(bArr, 0, length) * BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED) ^ ((byte) (bArr[length] & (255 << this.padBits)))) ^ this.padBits;
    }

    public int intValue() {
        int iMin = Math.min(4, this.data.length - 1);
        int i10 = 0;
        for (int i11 = 0; i11 < iMin; i11++) {
            i10 |= (255 & this.data[i11]) << (i11 * 8);
        }
        return (iMin < 0 || iMin >= 4) ? i10 : ((((byte) (this.data[iMin] & (255 << this.padBits))) & 255) << (iMin * 8)) | i10;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public ASN1Primitive toDERObject() {
        return new DERBitString(this.data, this.padBits);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    public ASN1Primitive toDLObject() {
        return new DLBitString(this.data, this.padBits);
    }

    public String toString() {
        return getString();
    }

    public int getPadBits() {
        return this.padBits;
    }

    public byte[] getBytes() {
        byte[] bArr = this.data;
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] bArrClone = Arrays.clone(bArr);
        int length = this.data.length - 1;
        bArrClone[length] = (byte) (bArrClone[length] & (255 << this.padBits));
        return bArrClone;
    }

    public ASN1BitString(byte b10, int i10) {
        if (i10 > 7 || i10 < 0) {
            C16412h0.m82600a("pad bits cannot be greater than 7 or less than 0");
            throw null;
        }
        this.data = new byte[]{b10};
        this.padBits = i10;
    }
}
