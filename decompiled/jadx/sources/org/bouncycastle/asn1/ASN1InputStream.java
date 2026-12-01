package org.bouncycastle.asn1;

import com.baidu.p055ar.C2923a0;
import com.umeng.analytics.pro.C11759a0;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.internal.http2.C16892b;
import org.bouncycastle.util.p541io.Streams;
import p627sp.C18539m;

/* JADX INFO: loaded from: classes5.dex */
public class ASN1InputStream extends FilterInputStream implements BERTags {
    private final boolean lazyEvaluate;
    private final int limit;
    private final byte[][] tmpBuffers;

    public ASN1InputStream(InputStream inputStream, int i10, boolean z10) {
        super(inputStream);
        this.limit = i10;
        this.lazyEvaluate = z10;
        this.tmpBuffers = new byte[11][];
    }

    public static ASN1Primitive createPrimitiveDERObject(int i10, DefiniteLengthInputStream definiteLengthInputStream, byte[][] bArr) throws IOException {
        if (i10 == 10) {
            return ASN1Enumerated.fromOctetString(getBuffer(definiteLengthInputStream, bArr));
        }
        if (i10 == 12) {
            return new DERUTF8String(definiteLengthInputStream.toByteArray());
        }
        if (i10 == 30) {
            return new DERBMPString(getBMPCharBuffer(definiteLengthInputStream));
        }
        switch (i10) {
            case 1:
                return ASN1Boolean.fromOctetString(getBuffer(definiteLengthInputStream, bArr));
            case 2:
                return new ASN1Integer(definiteLengthInputStream.toByteArray(), false);
            case 3:
                return ASN1BitString.fromInputStream(definiteLengthInputStream.getRemaining(), definiteLengthInputStream);
            case 4:
                return new DEROctetString(definiteLengthInputStream.toByteArray());
            case 5:
                return DERNull.INSTANCE;
            case 6:
                return ASN1ObjectIdentifier.fromOctetString(getBuffer(definiteLengthInputStream, bArr));
            default:
                switch (i10) {
                    case 18:
                        return new DERNumericString(definiteLengthInputStream.toByteArray());
                    case 19:
                        return new DERPrintableString(definiteLengthInputStream.toByteArray());
                    case 20:
                        return new DERT61String(definiteLengthInputStream.toByteArray());
                    case 21:
                        return new DERVideotexString(definiteLengthInputStream.toByteArray());
                    case 22:
                        return new DERIA5String(definiteLengthInputStream.toByteArray());
                    case 23:
                        return new ASN1UTCTime(definiteLengthInputStream.toByteArray());
                    case 24:
                        return new ASN1GeneralizedTime(definiteLengthInputStream.toByteArray());
                    case 25:
                        return new DERGraphicString(definiteLengthInputStream.toByteArray());
                    case 26:
                        return new DERVisibleString(definiteLengthInputStream.toByteArray());
                    case 27:
                        return new DERGeneralString(definiteLengthInputStream.toByteArray());
                    case 28:
                        return new DERUniversalString(definiteLengthInputStream.toByteArray());
                    default:
                        C16892b.m84294a("unknown tag ", i10, " encountered");
                        return null;
                }
        }
    }

    private static char[] getBMPCharBuffer(DefiniteLengthInputStream definiteLengthInputStream) throws IOException {
        int remaining = definiteLengthInputStream.getRemaining();
        if ((remaining & 1) != 0) {
            C2923a0.m12816a("malformed BMPString encoding encountered");
            return null;
        }
        int i10 = remaining / 2;
        char[] cArr = new char[i10];
        byte[] bArr = new byte[8];
        int i11 = 0;
        int i12 = 0;
        while (remaining >= 8) {
            if (Streams.readFully(definiteLengthInputStream, bArr, 0, 8) != 8) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            cArr[i12] = (char) ((bArr[0] << 8) | (bArr[1] & 255));
            cArr[i12 + 1] = (char) ((bArr[2] << 8) | (bArr[3] & 255));
            cArr[i12 + 2] = (char) ((bArr[4] << 8) | (bArr[5] & 255));
            cArr[i12 + 3] = (char) ((bArr[6] << 8) | (bArr[7] & 255));
            i12 += 4;
            remaining -= 8;
        }
        if (remaining > 0) {
            if (Streams.readFully(definiteLengthInputStream, bArr, 0, remaining) != remaining) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            do {
                int i13 = i11 + 1;
                int i14 = bArr[i11] << 8;
                i11 += 2;
                cArr[i12] = (char) ((bArr[i13] & 255) | i14);
                i12++;
            } while (i11 < remaining);
        }
        if (definiteLengthInputStream.getRemaining() == 0 && i10 == i12) {
            return cArr;
        }
        C11759a0.m64510a();
        return null;
    }

    private static byte[] getBuffer(DefiniteLengthInputStream definiteLengthInputStream, byte[][] bArr) throws IOException {
        int remaining = definiteLengthInputStream.getRemaining();
        if (remaining >= bArr.length) {
            return definiteLengthInputStream.toByteArray();
        }
        byte[] bArr2 = bArr[remaining];
        if (bArr2 == null) {
            bArr2 = new byte[remaining];
            bArr[remaining] = bArr2;
        }
        definiteLengthInputStream.readAllIntoByteArray(bArr2);
        return bArr2;
    }

    public static int readLength(InputStream inputStream, int i10, boolean z10) throws IOException {
        int i11 = inputStream.read();
        if (i11 < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (i11 == 128) {
            return -1;
        }
        if (i11 <= 127) {
            return i11;
        }
        int i12 = i11 & 127;
        if (i12 > 4) {
            C18539m.m89902a("DER length more than 4 bytes: ", i12);
            return 0;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            int i15 = inputStream.read();
            if (i15 < 0) {
                throw new EOFException("EOF found reading length");
            }
            i13 = (i13 << 8) + i15;
        }
        if (i13 < 0) {
            C2923a0.m12816a("corrupted stream - negative length found");
            return 0;
        }
        if (i13 < i10 || z10) {
            return i13;
        }
        throw new IOException("corrupted stream - out of bounds length found: " + i13 + " >= " + i10);
    }

    public static int readTagNumber(InputStream inputStream, int i10) throws IOException {
        int i11 = i10 & 31;
        if (i11 != 31) {
            return i11;
        }
        int i12 = inputStream.read();
        if ((i12 & 127) == 0) {
            C2923a0.m12816a("corrupted stream - invalid high tag number found");
            return 0;
        }
        int i13 = 0;
        while (i12 >= 0 && (i12 & 128) != 0) {
            i13 = ((i12 & 127) | i13) << 7;
            i12 = inputStream.read();
        }
        if (i12 >= 0) {
            return (i12 & 127) | i13;
        }
        throw new EOFException("EOF found inside tag value.");
    }

    public ASN1Primitive buildObject(int i10, int i11, int i12) throws IOException {
        boolean z10 = (i10 & 32) != 0;
        DefiniteLengthInputStream definiteLengthInputStream = new DefiniteLengthInputStream(this, i12, this.limit);
        if ((i10 & 192) == 192) {
            return new DLPrivate(z10, i11, definiteLengthInputStream.toByteArray());
        }
        if ((i10 & 64) != 0) {
            return new DLApplicationSpecific(z10, i11, definiteLengthInputStream.toByteArray());
        }
        if ((i10 & 128) != 0) {
            return new ASN1StreamParser(definiteLengthInputStream).readTaggedObject(z10, i11);
        }
        if (!z10) {
            return createPrimitiveDERObject(i11, definiteLengthInputStream, this.tmpBuffers);
        }
        if (i11 != 4) {
            if (i11 == 8) {
                return new DLExternal(readVector(definiteLengthInputStream));
            }
            if (i11 == 16) {
                return this.lazyEvaluate ? new LazyEncodedSequence(definiteLengthInputStream.toByteArray()) : DLFactory.createSequence(readVector(definiteLengthInputStream));
            }
            if (i11 == 17) {
                return DLFactory.createSet(readVector(definiteLengthInputStream));
            }
            C16892b.m84294a("unknown tag ", i11, " encountered");
            return null;
        }
        ASN1EncodableVector vector = readVector(definiteLengthInputStream);
        int size = vector.size();
        ASN1OctetString[] aSN1OctetStringArr = new ASN1OctetString[size];
        for (int i13 = 0; i13 != size; i13++) {
            ASN1Encodable aSN1Encodable = vector.get(i13);
            if (!(aSN1Encodable instanceof ASN1OctetString)) {
                throw new ASN1Exception("unknown object encountered in constructed OCTET STRING: " + aSN1Encodable.getClass());
            }
            aSN1OctetStringArr[i13] = (ASN1OctetString) aSN1Encodable;
        }
        return new BEROctetString(aSN1OctetStringArr);
    }

    public int getLimit() {
        return this.limit;
    }

    public void readFully(byte[] bArr) throws IOException {
        if (Streams.readFully(this, bArr) != bArr.length) {
            throw new EOFException("EOF encountered in middle of object");
        }
    }

    public ASN1Primitive readObject() throws IOException {
        int i10 = read();
        if (i10 <= 0) {
            if (i10 != 0) {
                return null;
            }
            C2923a0.m12816a("unexpected end-of-contents marker");
            return null;
        }
        int tagNumber = readTagNumber(this, i10);
        boolean z10 = (i10 & 32) != 0;
        int length = readLength();
        if (length >= 0) {
            try {
                return buildObject(i10, tagNumber, length);
            } catch (IllegalArgumentException e10) {
                throw new ASN1Exception("corrupted stream detected", e10);
            }
        }
        if (!z10) {
            C2923a0.m12816a("indefinite-length primitive encoding encountered");
            return null;
        }
        ASN1StreamParser aSN1StreamParser = new ASN1StreamParser(new IndefiniteLengthInputStream(this, this.limit), this.limit);
        if ((i10 & 192) == 192) {
            return new BERPrivateParser(tagNumber, aSN1StreamParser).getLoadedObject();
        }
        if ((i10 & 64) != 0) {
            return new BERApplicationSpecificParser(tagNumber, aSN1StreamParser).getLoadedObject();
        }
        if ((i10 & 128) != 0) {
            return new BERTaggedObjectParser(true, tagNumber, aSN1StreamParser).getLoadedObject();
        }
        if (tagNumber == 4) {
            return new BEROctetStringParser(aSN1StreamParser).getLoadedObject();
        }
        if (tagNumber == 8) {
            return new DERExternalParser(aSN1StreamParser).getLoadedObject();
        }
        if (tagNumber == 16) {
            return new BERSequenceParser(aSN1StreamParser).getLoadedObject();
        }
        if (tagNumber == 17) {
            return new BERSetParser(aSN1StreamParser).getLoadedObject();
        }
        C2923a0.m12816a("unknown BER object encountered");
        return null;
    }

    public ASN1EncodableVector readVector(DefiniteLengthInputStream definiteLengthInputStream) throws IOException {
        if (definiteLengthInputStream.getRemaining() < 1) {
            return new ASN1EncodableVector(0);
        }
        ASN1InputStream aSN1InputStream = new ASN1InputStream(definiteLengthInputStream);
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        while (true) {
            ASN1Primitive object = aSN1InputStream.readObject();
            if (object == null) {
                return aSN1EncodableVector;
            }
            aSN1EncodableVector.add(object);
        }
    }

    public ASN1InputStream(InputStream inputStream, int i10) {
        this(inputStream, i10, false);
    }

    public ASN1InputStream(InputStream inputStream) {
        this(inputStream, StreamUtil.findLimit(inputStream));
    }

    public ASN1InputStream(InputStream inputStream, boolean z10) {
        this(inputStream, StreamUtil.findLimit(inputStream), z10);
    }

    public ASN1InputStream(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    public ASN1InputStream(byte[] bArr, boolean z10) {
        this(new ByteArrayInputStream(bArr), bArr.length, z10);
    }

    public int readLength() throws IOException {
        return readLength(this, this.limit, false);
    }
}
