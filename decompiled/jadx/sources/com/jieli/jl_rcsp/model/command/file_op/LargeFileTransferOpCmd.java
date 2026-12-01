package com.jieli.jl_rcsp.model.command.file_op;

import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParam;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class LargeFileTransferOpCmd extends CommandWithParam<Param> {
    public static final int OP_READ_DATA = 0;

    public LargeFileTransferOpCmd(Param param) {
        super(29, LargeFileTransferOpCmd.class.getSimpleName(), param);
    }

    public static class Param extends BaseParameter implements IDataOp {

        /* JADX INFO: renamed from: op */
        private int f65088op;
        private byte[] payload;

        public Param() {
            this(-1, new byte[0]);
        }

        public int getOp() {
            return this.f65088op;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return toData();
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public byte[] getPayload() {
            return this.payload;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            if (bArr == null || bArr.length < 1) {
                return 0;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            this.f65088op = CHexConver.byteToInt(byteBufferWrap.get());
            this.payload = new byte[byteBufferWrap.remaining()];
            if (byteBufferWrap.hasRemaining()) {
                byteBufferWrap.get(this.payload);
            }
            return bArr.length;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(this.f65088op);
            byte[] bArr = this.payload;
            if (bArr != null) {
                try {
                    byteArrayOutputStream.write(bArr);
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "Param{op=" + this.f65088op + ", payload=" + CHexConver.byte2HexStr(this.payload) + '}';
        }

        public Param(int i10, byte[] bArr) {
            this.f65088op = i10;
            this.payload = bArr;
        }
    }

    public static class ReadDataParam extends Param {
        private int bufSize;
        private int offset;

        public ReadDataParam(int i10, int i11) {
            super(0, buildPayload(i10, i11));
            this.bufSize = i10;
            this.offset = i11;
        }

        private static byte[] buildPayload(int i10, int i11) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(CHexConver.int2byte2(i10));
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i11));
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public int getBufSize() {
            return this.bufSize;
        }

        public int getOffset() {
            return this.offset;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.LargeFileTransferOpCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] payload;
            int i10 = super.parse(bArr);
            if (i10 <= 0 || getOp() != 0 || (payload = getPayload()) == null || payload.length < 6) {
                return 0;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
            this.bufSize = byteBufferWrap.getShort();
            this.offset = byteBufferWrap.getInt();
            return i10;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.LargeFileTransferOpCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "ReadDataParam{bufSize=" + this.bufSize + ", offset=" + this.offset + '}';
        }

        public ReadDataParam() {
            this(0, 0);
        }
    }
}
