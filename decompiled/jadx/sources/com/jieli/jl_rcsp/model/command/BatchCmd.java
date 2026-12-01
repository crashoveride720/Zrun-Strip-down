package com.jieli.jl_rcsp.model.command;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class BatchCmd extends CommandBase<Param, Response> {
    public static final byte OP_CANCEL = -127;
    public static final byte OP_START = 0;
    public static final byte OP_STOP = -128;

    public static class Param extends BaseParameter {

        /* JADX INFO: renamed from: op */
        private final byte f65081op;
        private final byte[] param;

        public Param(byte b10, byte[] bArr) {
            this.f65081op = b10;
            this.param = bArr;
        }

        public byte getOp() {
            return this.f65081op;
        }

        public byte[] getParam() {
            return this.param;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            byte[] bArr = this.param;
            byte[] bArr2 = new byte[bArr.length + 2];
            bArr2[0] = this.f65081op;
            bArr2[1] = (byte) bArr.length;
            System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
            return bArr2;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "Param{op=" + ((int) this.f65081op) + ", param=" + CHexConver.byte2HexStr(this.param) + '}';
        }
    }

    public static class Response extends CommonResponse {

        /* JADX INFO: renamed from: op */
        private final byte f65082op;
        private final byte ret;

        public Response(byte b10, byte b11) {
            this.f65082op = b10;
            this.ret = b11;
        }

        public byte getOp() {
            return this.f65082op;
        }

        public byte getRet() {
            return this.ret;
        }

        @Override // com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            return "Response{op=" + ((int) this.f65082op) + ", ret=" + ((int) this.ret) + '}';
        }
    }

    public BatchCmd(int i10, Param param) {
        super(38, BatchCmd.class.getSimpleName(), i10);
        setParam(param);
    }

    public BatchCmd(Param param) {
        this(2, param);
    }
}
