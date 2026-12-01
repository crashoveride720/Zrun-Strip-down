package com.jieli.jl_rcsp.model.command.file_op;

import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class StopLargeFileTransferCmd extends CommandWithParamAndResponse<Param, CommonResponse> {
    public StopLargeFileTransferCmd(Param param) {
        super(28, StopLargeFileTransferCmd.class.getSimpleName(), param);
    }

    public static class Param extends BaseParameter implements IDataOp {
        private int reason;

        public Param(byte[] bArr) {
            this.reason = -1;
            parse(bArr);
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return toData();
        }

        public int getReason() {
            return this.reason;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            this.reason = CHexConver.byteToInt(bArr[0]);
            return 1;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            return new byte[]{(byte) this.reason};
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "Param{reason=" + this.reason + '}';
        }

        public Param(int i10) {
            this.reason = i10;
        }
    }
}
