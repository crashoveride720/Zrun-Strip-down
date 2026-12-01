package org.bouncycastle.asn1;

import com.baidu.p055ar.C2923a0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.internal.http2.C16892b;

/* JADX INFO: loaded from: classes5.dex */
public class ASN1StreamParser {
    private final InputStream _in;
    private final int _limit;
    private final byte[][] tmpBuffers;

    public ASN1StreamParser(InputStream inputStream, int i10) {
        this._in = inputStream;
        this._limit = i10;
        this.tmpBuffers = new byte[11][];
    }

    private void set00Check(boolean z10) {
        InputStream inputStream = this._in;
        if (inputStream instanceof IndefiniteLengthInputStream) {
            ((IndefiniteLengthInputStream) inputStream).setEofOn00(z10);
        }
    }

    public ASN1Encodable readImplicit(boolean z10, int i10) throws IOException {
        InputStream inputStream = this._in;
        if (inputStream instanceof IndefiniteLengthInputStream) {
            if (z10) {
                return readIndef(i10);
            }
            C2923a0.m12816a("indefinite-length primitive encoding encountered");
            return null;
        }
        if (z10) {
            if (i10 == 4) {
                return new BEROctetStringParser(this);
            }
            if (i10 == 16) {
                return new DLSequenceParser(this);
            }
            if (i10 == 17) {
                return new DLSetParser(this);
            }
        } else {
            if (i10 == 4) {
                return new DEROctetStringParser((DefiniteLengthInputStream) inputStream);
            }
            if (i10 == 16) {
                throw new ASN1Exception("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
            }
            if (i10 == 17) {
                throw new ASN1Exception("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
            }
        }
        throw new ASN1Exception("implicit tagging not implemented");
    }

    public ASN1Encodable readIndef(int i10) throws IOException {
        if (i10 == 4) {
            return new BEROctetStringParser(this);
        }
        if (i10 == 8) {
            return new DERExternalParser(this);
        }
        if (i10 == 16) {
            return new BERSequenceParser(this);
        }
        if (i10 == 17) {
            return new BERSetParser(this);
        }
        throw new ASN1Exception("unknown BER object encountered: 0x" + Integer.toHexString(i10));
    }

    public ASN1Encodable readObject() throws IOException {
        int i10 = this._in.read();
        if (i10 == -1) {
            return null;
        }
        set00Check(false);
        int tagNumber = ASN1InputStream.readTagNumber(this._in, i10);
        boolean z10 = (i10 & 32) != 0;
        int length = ASN1InputStream.readLength(this._in, this._limit, tagNumber == 4 || tagNumber == 16 || tagNumber == 17 || tagNumber == 8);
        if (length < 0) {
            if (!z10) {
                C2923a0.m12816a("indefinite-length primitive encoding encountered");
                return null;
            }
            ASN1StreamParser aSN1StreamParser = new ASN1StreamParser(new IndefiniteLengthInputStream(this._in, this._limit), this._limit);
            if ((i10 & 192) == 192) {
                return new BERPrivateParser(tagNumber, aSN1StreamParser);
            }
            if ((i10 & 64) != 0) {
                return new BERApplicationSpecificParser(tagNumber, aSN1StreamParser);
            }
            return (i10 & 128) != 0 ? new BERTaggedObjectParser(true, tagNumber, aSN1StreamParser) : aSN1StreamParser.readIndef(tagNumber);
        }
        DefiniteLengthInputStream definiteLengthInputStream = new DefiniteLengthInputStream(this._in, length, this._limit);
        if ((i10 & 192) == 192) {
            return new DLPrivate(z10, tagNumber, definiteLengthInputStream.toByteArray());
        }
        if ((i10 & 64) != 0) {
            return new DLApplicationSpecific(z10, tagNumber, definiteLengthInputStream.toByteArray());
        }
        if ((i10 & 128) != 0) {
            return new BERTaggedObjectParser(z10, tagNumber, new ASN1StreamParser(definiteLengthInputStream));
        }
        if (!z10) {
            if (tagNumber == 4) {
                return new DEROctetStringParser(definiteLengthInputStream);
            }
            try {
                return ASN1InputStream.createPrimitiveDERObject(tagNumber, definiteLengthInputStream, this.tmpBuffers);
            } catch (IllegalArgumentException e10) {
                throw new ASN1Exception("corrupted stream detected", e10);
            }
        }
        if (tagNumber == 4) {
            return new BEROctetStringParser(new ASN1StreamParser(definiteLengthInputStream));
        }
        if (tagNumber == 8) {
            return new DERExternalParser(new ASN1StreamParser(definiteLengthInputStream));
        }
        if (tagNumber == 16) {
            return new DLSequenceParser(new ASN1StreamParser(definiteLengthInputStream));
        }
        if (tagNumber == 17) {
            return new DLSetParser(new ASN1StreamParser(definiteLengthInputStream));
        }
        C16892b.m84294a("unknown tag ", tagNumber, " encountered");
        return null;
    }

    public ASN1Primitive readTaggedObject(boolean z10, int i10) throws IOException {
        if (!z10) {
            return new DLTaggedObject(false, i10, new DEROctetString(((DefiniteLengthInputStream) this._in).toByteArray()));
        }
        ASN1EncodableVector vector = readVector();
        if (this._in instanceof IndefiniteLengthInputStream) {
            return vector.size() == 1 ? new BERTaggedObject(true, i10, vector.get(0)) : new BERTaggedObject(false, i10, BERFactory.createSequence(vector));
        }
        return vector.size() == 1 ? new DLTaggedObject(true, i10, vector.get(0)) : new DLTaggedObject(false, i10, DLFactory.createSequence(vector));
    }

    public ASN1EncodableVector readVector() throws IOException {
        ASN1Encodable object = readObject();
        if (object == null) {
            return new ASN1EncodableVector(0);
        }
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        do {
            aSN1EncodableVector.add(object instanceof InMemoryRepresentable ? ((InMemoryRepresentable) object).getLoadedObject() : object.toASN1Primitive());
            object = readObject();
        } while (object != null);
        return aSN1EncodableVector;
    }

    public ASN1StreamParser(InputStream inputStream) {
        this(inputStream, StreamUtil.findLimit(inputStream));
    }

    public ASN1StreamParser(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }
}
