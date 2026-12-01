package com.jieli.jl_rcsp.model.command.file_op;

import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceExtendParamCmd extends CommandWithParamAndResponse<Param, Response> {
    public static final byte OP_DELETE_FILE = 1;
    public static final byte OP_FILE_TRANSFER = 0;
    public static final byte OP_READ_FILE = 2;

    public DeviceExtendParamCmd(Param param) {
        super(39, DeviceExtendParamCmd.class.getSimpleName(), param);
    }

    public static class DeleteFileParam extends DevParam {
        public DeleteFileParam(int i10) {
            super((byte) 1, i10);
        }

        public DeleteFileParam(byte[] bArr) {
            super(bArr);
        }
    }

    public static class ReadFileParam extends DevParam {
        public ReadFileParam(int i10) {
            super((byte) 2, i10);
        }

        public ReadFileParam(byte[] bArr) {
            super(bArr);
        }
    }

    public static class DevParam extends Param {
        private int dev;

        public DevParam(byte b10, int i10) {
            super(b10);
            this.dev = i10;
        }

        public int getDev() {
            return this.dev;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            int i10;
            int i11 = super.parse(bArr);
            if (i11 == 0 || (i10 = i11 + 4) > bArr.length) {
                return i11;
            }
            this.dev = CHexConver.bytesToInt(bArr, i11, 4);
            return i10;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.toData());
                byteArrayOutputStream.write(CHexConver.intToBigBytes(this.dev));
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "DevParam{op=" + ((int) getOp()) + ", dev=" + this.dev + "} ";
        }

        public DevParam(byte[] bArr) {
            super(bArr);
        }
    }

    public static class FileTransferParam extends DevParam {
        private boolean hasCrc16;

        public FileTransferParam(int i10, boolean z10) {
            super((byte) 0, i10);
            this.hasCrc16 = z10;
        }

        public boolean isHasCrc16() {
            return this.hasCrc16;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.DevParam, com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            int i10;
            int i11 = super.parse(bArr);
            if (i11 == 0 || (i10 = i11 + 1) > bArr.length) {
                return i11;
            }
            this.hasCrc16 = CHexConver.byteToInt(bArr[i11]) == 1;
            return i10;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.DevParam, com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.toData());
                byteArrayOutputStream.write(this.hasCrc16 ? 1 : 0);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.DevParam, com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "FileTransferParam{hasCrc16=" + this.hasCrc16 + ", dev=" + getDev() + ", op=" + ((int) getOp()) + "} ";
        }

        public FileTransferParam(byte[] bArr) {
            super(bArr);
        }
    }

    public static class FileTransferResponse extends Response {
        public boolean hasCrc16;

        public FileTransferResponse(boolean z10) {
            super((byte) 0);
            this.hasCrc16 = z10;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Response, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            int i10;
            int i11 = super.parse(bArr);
            if (i11 == 0 || (i10 = i11 + 1) > bArr.length) {
                return i11;
            }
            this.hasCrc16 = CHexConver.byteToInt(bArr[i11]) == 1;
            return i10;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Response, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.toData());
                byteArrayOutputStream.write(this.hasCrc16 ? 1 : 0);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            return "FileTransferResponse{hasCrc16=" + this.hasCrc16 + "} ";
        }

        public FileTransferResponse(byte[] bArr) {
            super(bArr);
        }
    }

    public static class Param extends BaseParameter implements IDataOp {

        /* JADX INFO: renamed from: op */
        private byte f65086op;

        public Param(byte[] bArr) {
            parse(bArr);
        }

        public byte getOp() {
            return this.f65086op;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return toData();
        }

        public int parse(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            this.f65086op = bArr[0];
            return 1;
        }

        public byte[] toData() {
            return new byte[]{this.f65086op};
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "Param{op=" + ((int) this.f65086op) + "} ";
        }

        public Param(byte b10) {
            this.f65086op = b10;
        }
    }

    public static class Response extends CommonResponse implements IDataOp {

        /* JADX INFO: renamed from: op */
        private byte f65087op;

        public Response(byte[] bArr) {
            parse(bArr);
        }

        public byte getOp() {
            return this.f65087op;
        }

        public int parse(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            this.f65087op = bArr[0];
            return 1;
        }

        public byte[] toData() {
            return new byte[]{this.f65087op};
        }

        public Response(byte b10) {
            this.f65087op = b10;
        }
    }
}
