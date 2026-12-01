package com.baidu.entity.p068pb;

import com.google.protobuf.micro.CodedInputStreamMicro;
import com.google.protobuf.micro.CodedOutputStreamMicro;
import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import com.google.protobuf.micro.MessageMicro;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class TransPanelPoint extends MessageMicro {
    public static final int X_FIELD_NUMBER = 1;
    public static final int Y_FIELD_NUMBER = 2;
    private boolean hasX;
    private boolean hasY;

    /* JADX INFO: renamed from: x_ */
    private int f16492x_ = 0;

    /* JADX INFO: renamed from: y_ */
    private int f16493y_ = 0;
    private int cachedSize = -1;

    public static TransPanelPoint parseFrom(byte[] bArr) throws InvalidProtocolBufferMicroException {
        return (TransPanelPoint) new TransPanelPoint().mergeFrom(bArr);
    }

    public final TransPanelPoint clear() {
        clearX();
        clearY();
        this.cachedSize = -1;
        return this;
    }

    public TransPanelPoint clearX() {
        this.hasX = false;
        this.f16492x_ = 0;
        return this;
    }

    public TransPanelPoint clearY() {
        this.hasY = false;
        this.f16493y_ = 0;
        return this;
    }

    @Override // com.google.protobuf.micro.MessageMicro
    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    @Override // com.google.protobuf.micro.MessageMicro
    public int getSerializedSize() {
        int iComputeInt32Size = hasX() ? CodedOutputStreamMicro.computeInt32Size(1, getX()) : 0;
        if (hasY()) {
            iComputeInt32Size += CodedOutputStreamMicro.computeInt32Size(2, getY());
        }
        this.cachedSize = iComputeInt32Size;
        return iComputeInt32Size;
    }

    public int getX() {
        return this.f16492x_;
    }

    public int getY() {
        return this.f16493y_;
    }

    public boolean hasX() {
        return this.hasX;
    }

    public boolean hasY() {
        return this.hasY;
    }

    public final boolean isInitialized() {
        return this.hasX && this.hasY;
    }

    @Override // com.google.protobuf.micro.MessageMicro
    public TransPanelPoint mergeFrom(CodedInputStreamMicro codedInputStreamMicro) throws IOException {
        while (true) {
            int tag = codedInputStreamMicro.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                setX(codedInputStreamMicro.readInt32());
            } else if (tag == 16) {
                setY(codedInputStreamMicro.readInt32());
            } else if (!parseUnknownField(codedInputStreamMicro, tag)) {
                break;
            }
        }
        return this;
    }

    public TransPanelPoint setX(int i10) {
        this.hasX = true;
        this.f16492x_ = i10;
        return this;
    }

    public TransPanelPoint setY(int i10) {
        this.hasY = true;
        this.f16493y_ = i10;
        return this;
    }

    @Override // com.google.protobuf.micro.MessageMicro
    public void writeTo(CodedOutputStreamMicro codedOutputStreamMicro) throws IOException {
        if (hasX()) {
            codedOutputStreamMicro.writeInt32(1, getX());
        }
        if (hasY()) {
            codedOutputStreamMicro.writeInt32(2, getY());
        }
    }

    public static TransPanelPoint parseFrom(CodedInputStreamMicro codedInputStreamMicro) throws IOException {
        return new TransPanelPoint().mergeFrom(codedInputStreamMicro);
    }
}
