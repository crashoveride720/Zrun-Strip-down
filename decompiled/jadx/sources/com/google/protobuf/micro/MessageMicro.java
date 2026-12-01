package com.google.protobuf.micro;

import com.baidu.p057b.p060c.p061a.C3552j;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MessageMicro {
    public abstract int getCachedSize();

    public abstract int getSerializedSize();

    public abstract MessageMicro mergeFrom(CodedInputStreamMicro codedInputStreamMicro) throws IOException;

    public MessageMicro mergeFrom(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferMicroException {
        try {
            CodedInputStreamMicro codedInputStreamMicroNewInstance = CodedInputStreamMicro.newInstance(bArr, i10, i11);
            mergeFrom(codedInputStreamMicroNewInstance);
            codedInputStreamMicroNewInstance.checkLastTagWas(0);
            return this;
        } catch (InvalidProtocolBufferMicroException e10) {
            throw e10;
        } catch (IOException unused) {
            C3552j.m15396a("Reading from a byte array threw an IOException (should never happen).");
            return null;
        }
    }

    public boolean parseUnknownField(CodedInputStreamMicro codedInputStreamMicro, int i10) throws IOException {
        return codedInputStreamMicro.skipField(i10);
    }

    public void toByteArray(byte[] bArr, int i10, int i11) {
        try {
            CodedOutputStreamMicro codedOutputStreamMicroNewInstance = CodedOutputStreamMicro.newInstance(bArr, i10, i11);
            writeTo(codedOutputStreamMicroNewInstance);
            codedOutputStreamMicroNewInstance.checkNoSpaceLeft();
        } catch (IOException unused) {
            C3552j.m15396a("Serializing to a byte array threw an IOException (should never happen).");
        }
    }

    public abstract void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException;

    public byte[] toByteArray() {
        int serializedSize = getSerializedSize();
        byte[] bArr = new byte[serializedSize];
        toByteArray(bArr, 0, serializedSize);
        return bArr;
    }

    public MessageMicro mergeFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return mergeFrom(bArr, 0, bArr.length);
    }
}
