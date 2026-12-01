package com.google.protobuf.micro;

import com.baidu.p055ar.C3091e0;
import com.qix.library.command.CommandCode;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import p614rp.C18248r0;
import p742y.C20340s0;

/* JADX INFO: loaded from: classes4.dex */
public final class CodedInputStreamMicro {
    private static final int BUFFER_SIZE = 4096;
    private static final int DEFAULT_RECURSION_LIMIT = 64;
    private static final int DEFAULT_SIZE_LIMIT = 67108864;
    private final byte[] buffer;
    private int bufferPos;
    private int bufferSize;
    private int bufferSizeAfterLimit;
    private int currentLimit;
    private final InputStream input;
    private int lastTag;
    private int recursionDepth;
    private int recursionLimit;
    private int sizeLimit;
    private int totalBytesRetired;

    private CodedInputStreamMicro(InputStream inputStream) {
        this.currentLimit = Integer.MAX_VALUE;
        this.recursionLimit = 64;
        this.sizeLimit = DEFAULT_SIZE_LIMIT;
        this.buffer = new byte[4096];
        this.bufferSize = 0;
        this.bufferPos = 0;
        this.input = inputStream;
    }

    public static int decodeZigZag32(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long decodeZigZag64(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static CodedInputStreamMicro newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    private void recomputeBufferSizeAfterLimit() {
        int i10 = this.bufferSize + this.bufferSizeAfterLimit;
        this.bufferSize = i10;
        int i11 = this.totalBytesRetired + i10;
        int i12 = this.currentLimit;
        if (i11 <= i12) {
            this.bufferSizeAfterLimit = 0;
            return;
        }
        int i13 = i11 - i12;
        this.bufferSizeAfterLimit = i13;
        this.bufferSize = i10 - i13;
    }

    private boolean refillBuffer(boolean z10) throws IOException {
        int i10 = this.bufferPos;
        int i11 = this.bufferSize;
        if (i10 < i11) {
            C18248r0.m88772a("refillBuffer() called when buffer wasn't empty.");
            return false;
        }
        int i12 = this.totalBytesRetired;
        if (i12 + i11 == this.currentLimit) {
            if (z10) {
                throw InvalidProtocolBufferMicroException.truncatedMessage();
            }
            return false;
        }
        this.totalBytesRetired = i12 + i11;
        this.bufferPos = 0;
        InputStream inputStream = this.input;
        int i13 = inputStream == null ? -1 : inputStream.read(this.buffer);
        this.bufferSize = i13;
        if (i13 == 0 || i13 < -1) {
            C20340s0.m95970a("InputStream#read(byte[]) returned invalid result: ", this.bufferSize, "\nThe InputStream implementation is buggy.");
            return false;
        }
        if (i13 == -1) {
            this.bufferSize = 0;
            if (z10) {
                throw InvalidProtocolBufferMicroException.truncatedMessage();
            }
            return false;
        }
        recomputeBufferSizeAfterLimit();
        int i14 = this.totalBytesRetired + this.bufferSize + this.bufferSizeAfterLimit;
        if (i14 > this.sizeLimit || i14 < 0) {
            throw InvalidProtocolBufferMicroException.sizeLimitExceeded();
        }
        return true;
    }

    public void checkLastTagWas(int i10) throws InvalidProtocolBufferMicroException {
        if (this.lastTag != i10) {
            throw InvalidProtocolBufferMicroException.invalidEndTag();
        }
    }

    public int getBytesUntilLimit() {
        int i10 = this.currentLimit;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - (this.totalBytesRetired + this.bufferPos);
    }

    public boolean isAtEnd() throws IOException {
        return this.bufferPos == this.bufferSize && !refillBuffer(false);
    }

    public void popLimit(int i10) {
        this.currentLimit = i10;
        recomputeBufferSizeAfterLimit();
    }

    public int pushLimit(int i10) throws InvalidProtocolBufferMicroException {
        if (i10 < 0) {
            throw InvalidProtocolBufferMicroException.negativeSize();
        }
        int i11 = i10 + this.totalBytesRetired + this.bufferPos;
        int i12 = this.currentLimit;
        if (i11 > i12) {
            throw InvalidProtocolBufferMicroException.truncatedMessage();
        }
        this.currentLimit = i11;
        recomputeBufferSizeAfterLimit();
        return i12;
    }

    public boolean readBool() throws IOException {
        return readRawVarint32() != 0;
    }

    public ByteStringMicro readBytes() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i10 = this.bufferSize;
        int i11 = this.bufferPos;
        if (rawVarint32 > i10 - i11 || rawVarint32 <= 0) {
            return ByteStringMicro.copyFrom(readRawBytes(rawVarint32));
        }
        ByteStringMicro byteStringMicroCopyFrom = ByteStringMicro.copyFrom(this.buffer, i11, rawVarint32);
        this.bufferPos += rawVarint32;
        return byteStringMicroCopyFrom;
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readRawLittleEndian64());
    }

    public int readEnum() throws IOException {
        return readRawVarint32();
    }

    public int readFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    public long readFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readRawLittleEndian32());
    }

    public void readGroup(MessageMicro messageMicro, int i10) throws IOException {
        int i11 = this.recursionDepth;
        if (i11 >= this.recursionLimit) {
            throw InvalidProtocolBufferMicroException.recursionLimitExceeded();
        }
        this.recursionDepth = i11 + 1;
        messageMicro.mergeFrom(this);
        checkLastTagWas(WireFormatMicro.makeTag(i10, 4));
        this.recursionDepth--;
    }

    public int readInt32() throws IOException {
        return readRawVarint32();
    }

    public long readInt64() throws IOException {
        return readRawVarint64();
    }

    public void readMessage(MessageMicro messageMicro) throws IOException {
        int rawVarint32 = readRawVarint32();
        if (this.recursionDepth >= this.recursionLimit) {
            throw InvalidProtocolBufferMicroException.recursionLimitExceeded();
        }
        int iPushLimit = pushLimit(rawVarint32);
        this.recursionDepth++;
        messageMicro.mergeFrom(this);
        checkLastTagWas(0);
        this.recursionDepth--;
        popLimit(iPushLimit);
    }

    public byte readRawByte() throws IOException {
        if (this.bufferPos == this.bufferSize) {
            refillBuffer(true);
        }
        byte[] bArr = this.buffer;
        int i10 = this.bufferPos;
        this.bufferPos = i10 + 1;
        return bArr[i10];
    }

    public byte[] readRawBytes(int i10) throws IOException {
        if (i10 < 0) {
            throw InvalidProtocolBufferMicroException.negativeSize();
        }
        int i11 = this.totalBytesRetired;
        int i12 = this.bufferPos;
        int i13 = i11 + i12 + i10;
        int i14 = this.currentLimit;
        if (i13 > i14) {
            skipRawBytes((i14 - i11) - i12);
            throw InvalidProtocolBufferMicroException.truncatedMessage();
        }
        int i15 = this.bufferSize;
        if (i10 <= i15 - i12) {
            byte[] bArr = new byte[i10];
            System.arraycopy(this.buffer, i12, bArr, 0, i10);
            this.bufferPos += i10;
            return bArr;
        }
        if (i10 >= 4096) {
            this.totalBytesRetired = i11 + i15;
            this.bufferPos = 0;
            this.bufferSize = 0;
            int length = i15 - i12;
            int i16 = i10 - length;
            Vector vector = new Vector();
            while (i16 > 0) {
                int iMin = Math.min(i16, 4096);
                byte[] bArr2 = new byte[iMin];
                int i17 = 0;
                while (i17 < iMin) {
                    InputStream inputStream = this.input;
                    int i18 = inputStream == null ? -1 : inputStream.read(bArr2, i17, iMin - i17);
                    if (i18 == -1) {
                        throw InvalidProtocolBufferMicroException.truncatedMessage();
                    }
                    this.totalBytesRetired += i18;
                    i17 += i18;
                }
                i16 -= iMin;
                vector.addElement(bArr2);
            }
            byte[] bArr3 = new byte[i10];
            System.arraycopy(this.buffer, i12, bArr3, 0, length);
            for (int i19 = 0; i19 < vector.size(); i19++) {
                byte[] bArr4 = (byte[]) vector.elementAt(i19);
                System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
                length += bArr4.length;
            }
            return bArr3;
        }
        byte[] bArr5 = new byte[i10];
        int i20 = i15 - i12;
        System.arraycopy(this.buffer, i12, bArr5, 0, i20);
        this.bufferPos = this.bufferSize;
        refillBuffer(true);
        while (true) {
            int i21 = i10 - i20;
            int i22 = this.bufferSize;
            byte[] bArr6 = this.buffer;
            if (i21 <= i22) {
                System.arraycopy(bArr6, 0, bArr5, i20, i21);
                this.bufferPos = i21;
                return bArr5;
            }
            System.arraycopy(bArr6, 0, bArr5, i20, i22);
            int i23 = this.bufferSize;
            i20 += i23;
            this.bufferPos = i23;
            refillBuffer(true);
        }
    }

    public int readRawLittleEndian32() throws IOException {
        return (readRawByte() & 255) | ((readRawByte() & 255) << 8) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24);
    }

    public long readRawLittleEndian64() throws IOException {
        byte rawByte = readRawByte();
        return ((((long) readRawByte()) & 255) << 8) | (((long) rawByte) & 255) | ((((long) readRawByte()) & 255) << 16) | ((((long) readRawByte()) & 255) << 24) | ((((long) readRawByte()) & 255) << 32) | ((((long) readRawByte()) & 255) << 40) | ((((long) readRawByte()) & 255) << 48) | ((((long) readRawByte()) & 255) << 56);
    }

    public int readRawVarint32() throws IOException {
        int i10;
        byte rawByte = readRawByte();
        if (rawByte >= 0) {
            return rawByte;
        }
        int i11 = rawByte & 127;
        byte rawByte2 = readRawByte();
        if (rawByte2 >= 0) {
            i10 = rawByte2 << 7;
        } else {
            i11 |= (rawByte2 & 127) << 7;
            byte rawByte3 = readRawByte();
            if (rawByte3 >= 0) {
                i10 = rawByte3 << 14;
            } else {
                i11 |= (rawByte3 & 127) << 14;
                byte rawByte4 = readRawByte();
                if (rawByte4 < 0) {
                    int i12 = i11 | ((rawByte4 & 127) << 21);
                    byte rawByte5 = readRawByte();
                    int i13 = i12 | (rawByte5 << CommandCode.COMMAND_SET_PUSH_DIAL);
                    if (rawByte5 < 0) {
                        for (int i14 = 0; i14 < 5; i14++) {
                            if (readRawByte() < 0) {
                            }
                        }
                        throw InvalidProtocolBufferMicroException.malformedVarint();
                    }
                    return i13;
                }
                i10 = rawByte4 << 21;
            }
        }
        return i11 | i10;
    }

    public long readRawVarint64() throws IOException {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            byte rawByte = readRawByte();
            j10 |= ((long) (rawByte & 127)) << i10;
            if ((rawByte & 128) == 0) {
                return j10;
            }
        }
        throw InvalidProtocolBufferMicroException.malformedVarint();
    }

    public int readSFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    public long readSFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    public int readSInt32() throws IOException {
        return decodeZigZag32(readRawVarint32());
    }

    public long readSInt64() throws IOException {
        return decodeZigZag64(readRawVarint64());
    }

    public String readString() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i10 = this.bufferSize;
        int i11 = this.bufferPos;
        if (rawVarint32 > i10 - i11 || rawVarint32 <= 0) {
            return new String(readRawBytes(rawVarint32), "UTF-8");
        }
        String str = new String(this.buffer, i11, rawVarint32, "UTF-8");
        this.bufferPos += rawVarint32;
        return str;
    }

    public int readTag() throws IOException {
        if (isAtEnd()) {
            this.lastTag = 0;
            return 0;
        }
        int rawVarint32 = readRawVarint32();
        this.lastTag = rawVarint32;
        if (rawVarint32 != 0) {
            return rawVarint32;
        }
        throw InvalidProtocolBufferMicroException.invalidTag();
    }

    public int readUInt32() throws IOException {
        return readRawVarint32();
    }

    public long readUInt64() throws IOException {
        return readRawVarint64();
    }

    public void resetSizeCounter() {
        this.totalBytesRetired = 0;
    }

    public int setRecursionLimit(int i10) {
        if (i10 < 0) {
            C3091e0.m13616a("Recursion limit cannot be negative: ", i10);
            return 0;
        }
        int i11 = this.recursionLimit;
        this.recursionLimit = i10;
        return i11;
    }

    public int setSizeLimit(int i10) {
        if (i10 < 0) {
            C3091e0.m13616a("Size limit cannot be negative: ", i10);
            return 0;
        }
        int i11 = this.sizeLimit;
        this.sizeLimit = i10;
        return i11;
    }

    public boolean skipField(int i10) throws IOException {
        int tagWireType = WireFormatMicro.getTagWireType(i10);
        if (tagWireType == 0) {
            readInt32();
            return true;
        }
        if (tagWireType == 1) {
            readRawLittleEndian64();
            return true;
        }
        if (tagWireType == 2) {
            skipRawBytes(readRawVarint32());
            return true;
        }
        if (tagWireType == 3) {
            skipMessage();
            checkLastTagWas(WireFormatMicro.makeTag(WireFormatMicro.getTagFieldNumber(i10), 4));
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType != 5) {
            throw InvalidProtocolBufferMicroException.invalidWireType();
        }
        readRawLittleEndian32();
        return true;
    }

    public void skipMessage() throws IOException {
        int tag;
        do {
            tag = readTag();
            if (tag == 0) {
                return;
            }
        } while (skipField(tag));
    }

    public void skipRawBytes(int i10) throws IOException {
        if (i10 < 0) {
            throw InvalidProtocolBufferMicroException.negativeSize();
        }
        int i11 = this.totalBytesRetired;
        int i12 = this.bufferPos;
        int i13 = i11 + i12 + i10;
        int i14 = this.currentLimit;
        if (i13 > i14) {
            skipRawBytes((i14 - i11) - i12);
            throw InvalidProtocolBufferMicroException.truncatedMessage();
        }
        int i15 = this.bufferSize;
        if (i10 <= i15 - i12) {
            this.bufferPos = i12 + i10;
            return;
        }
        int i16 = i15 - i12;
        this.totalBytesRetired = i11 + i15;
        this.bufferPos = 0;
        this.bufferSize = 0;
        while (i16 < i10) {
            InputStream inputStream = this.input;
            int iSkip = inputStream == null ? -1 : (int) inputStream.skip(i10 - i16);
            if (iSkip <= 0) {
                throw InvalidProtocolBufferMicroException.truncatedMessage();
            }
            i16 += iSkip;
            this.totalBytesRetired += iSkip;
        }
    }

    public static CodedInputStreamMicro newInstance(InputStream inputStream) {
        return new CodedInputStreamMicro(inputStream);
    }

    public static CodedInputStreamMicro newInstance(byte[] bArr, int i10, int i11) {
        return new CodedInputStreamMicro(bArr, i10, i11);
    }

    private CodedInputStreamMicro(byte[] bArr, int i10, int i11) {
        this.currentLimit = Integer.MAX_VALUE;
        this.recursionLimit = 64;
        this.sizeLimit = DEFAULT_SIZE_LIMIT;
        this.buffer = bArr;
        this.bufferSize = i11 + i10;
        this.bufferPos = i10;
        this.input = null;
    }

    public static int readRawVarint32(InputStream inputStream) throws IOException {
        int i10 = 0;
        int i11 = 0;
        while (i10 < 32) {
            int i12 = inputStream.read();
            if (i12 == -1) {
                throw InvalidProtocolBufferMicroException.truncatedMessage();
            }
            i11 |= (i12 & 127) << i10;
            if ((i12 & 128) == 0) {
                return i11;
            }
            i10 += 7;
        }
        while (i10 < 64) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw InvalidProtocolBufferMicroException.truncatedMessage();
            }
            if ((i13 & 128) == 0) {
                return i11;
            }
            i10 += 7;
        }
        throw InvalidProtocolBufferMicroException.malformedVarint();
    }
}
