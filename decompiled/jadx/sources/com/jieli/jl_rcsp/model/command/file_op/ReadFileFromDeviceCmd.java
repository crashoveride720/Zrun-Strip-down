package com.jieli.jl_rcsp.model.command.file_op;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes4.dex */
public class ReadFileFromDeviceCmd extends CommandWithParamAndResponse<Param, Response> {

    public static class CancelParam extends Param {
        public byte reason;

        public CancelParam(byte b10) {
            super((byte) -127);
            this.reason = b10;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return new byte[]{this.f65090op, this.reason};
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "CancelParam{reason=" + ((int) this.reason) + '}';
        }
    }

    public static class Param extends BaseParameter {
        public static final byte OP_CANCEL = -127;
        public static final byte OP_START_WITH_CLUSTER = 1;
        public static final byte OP_START_WITH_DEV_AND_NAME = 2;
        public static final byte OP_START_WITH_NAME = 0;
        public static final byte OP_STOP = -128;
        public static final byte OP_UNKNOWN = -1;

        /* JADX INFO: renamed from: op */
        public byte f65090op;

        public Param(byte b10) {
            this.f65090op = b10;
        }

        public static byte[] getNameData(String str, boolean z10) {
            if (!z10) {
                return str.getBytes(Charset.forName("gbk"));
            }
            byte[] bytes = "\\U".getBytes();
            byte[] bytes2 = str.getBytes(StandardCharsets.UTF_16LE);
            byte[] bArr = new byte[bytes2.length + bytes.length + 2];
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            System.arraycopy(bytes2, 0, bArr, bytes.length, bytes2.length);
            return bArr;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return new byte[]{this.f65090op};
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "Param{op=" + ((int) this.f65090op) + '}';
        }
    }

    public static class Response extends CommonResponse {
    }

    public static class StartResponse extends Response {
        public int size;

        public StartResponse(int i10) {
            this.size = i10;
        }

        @Override // com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            return "StartResponse{size=" + this.size + '}';
        }
    }

    public static class StartWithClusterParam extends Param {
        public int cluster;
        public int devHandler;
        public int offset;

        public StartWithClusterParam(int i10, int i11, int i12) {
            super((byte) 1);
            this.offset = i11;
            this.cluster = i12;
            this.devHandler = i10;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(13);
            byteBufferAllocate.put(this.f65090op).putInt(this.devHandler).putInt(this.offset).putInt(this.cluster);
            return byteBufferAllocate.array();
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "StartWithClusterParam{devHandler=" + this.devHandler + ", offset=" + this.offset + ", cluster=" + this.cluster + '}';
        }
    }

    public static class StartWithDevAndNameParam extends Param {
        public int devHandler;
        public String name;
        public int offset;
        public boolean unicode;

        public StartWithDevAndNameParam(int i10, int i11, String str, boolean z10) {
            super((byte) 2);
            this.offset = i11;
            this.devHandler = i10;
            this.name = str;
            this.unicode = z10;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            byte[] nameData = Param.getNameData(this.name, this.unicode);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(nameData.length + 10);
            byteBufferAllocate.put(this.f65090op).putInt(this.devHandler).putInt(this.offset).put((byte) nameData.length).put(nameData);
            return byteBufferAllocate.array();
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "StartWithNameParam{devHandler=" + this.devHandler + ", offset=" + this.offset + ", name='" + this.name + "', unicode='" + this.unicode + "'}";
        }
    }

    @Deprecated
    public static class StartWithNameParam extends Param {
        public String name;
        public int offset;
        public boolean unicode;

        public StartWithNameParam(int i10, String str, boolean z10) {
            super((byte) 0);
            this.offset = i10;
            this.name = str;
            this.unicode = z10;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            byte[] nameData = Param.getNameData(this.name, this.unicode);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(nameData.length + 5);
            byteBufferAllocate.put(this.f65090op).putInt(this.offset).put(nameData);
            return byteBufferAllocate.array();
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "StartWithNameParam{offset=" + this.offset + ", name='" + this.name + "', unicode='" + this.unicode + "'}";
        }
    }

    public static class StopParam extends Param {
        public byte ret;

        public StopParam(byte b10) {
            super((byte) -128);
            this.ret = b10;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return new byte[]{this.f65090op, this.ret};
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "StopParam{ret=" + ((int) this.ret) + '}';
        }
    }

    public ReadFileFromDeviceCmd(Param param) {
        super(36, ReadFileFromDeviceCmd.class.getCanonicalName(), param);
    }
}
