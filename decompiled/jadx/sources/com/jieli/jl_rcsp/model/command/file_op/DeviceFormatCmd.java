package com.jieli.jl_rcsp.model.command.file_op;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceFormatCmd extends CommandWithParamAndResponse<Param, Response> {

    public static class Param extends BaseParameter {
        private int devHandle;

        public Param(int i10) {
            this.devHandle = i10;
        }

        public int getDevHandle() {
            return this.devHandle;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return CHexConver.intToBigBytes(this.devHandle);
        }

        public void setDevHandle(int i10) {
            this.devHandle = i10;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "Param{devHandle=" + this.devHandle + '}';
        }
    }

    public static class Response extends CommonResponse {
        private int reason;

        public Response(int i10) {
            this.reason = i10;
        }

        public int getReason() {
            return this.reason;
        }

        public void setReason(int i10) {
            this.reason = i10;
        }

        @Override // com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            return "Response{reason=" + this.reason + '}';
        }
    }

    public DeviceFormatCmd(Param param) {
        super(34, DelDevFileCmd.class.getSimpleName(), param);
    }
}
