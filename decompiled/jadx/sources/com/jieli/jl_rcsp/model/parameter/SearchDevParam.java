package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class SearchDevParam extends BaseParameter {
    private int type = -1;

    /* JADX INFO: renamed from: op */
    private int f65114op = -1;
    private int timeoutSec = -1;
    private int way = -1;
    private int player = -1;

    public static class SearchDevResultParam extends SearchDevParam {
        private final int result;

        public SearchDevResultParam(int i10) {
            this.result = i10;
        }

        @Override // com.jieli.jl_rcsp.model.parameter.SearchDevParam, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return new byte[]{CHexConver.intToByte(this.result)};
        }

        public int getResult() {
            return this.result;
        }

        @Override // com.jieli.jl_rcsp.model.parameter.SearchDevParam, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "SearchDevResultParam{result=" + this.result + ", type=" + getResult() + ", op=" + getOp() + ", timeoutSec=" + getTimeoutSec() + ", way=" + getWay() + ", player=" + getPlayer() + '}';
        }
    }

    public SearchDevParam(int i10, int i11, int i12, int i13, int i14) {
        setType(i10).setOp(i11).setTimeoutSec(i12).setWay(i13).setPlayer(i14);
    }

    public int getOp() {
        return this.f65114op;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        byte[] bArrInt2byte2 = CHexConver.int2byte2(this.timeoutSec);
        byte[] bArr = {CHexConver.intToByte(this.type), CHexConver.intToByte(this.f65114op), 0, 0, CHexConver.intToByte(this.way), CHexConver.intToByte(this.player)};
        System.arraycopy(bArrInt2byte2, 0, bArr, 2, bArrInt2byte2.length);
        return bArr;
    }

    public int getPlayer() {
        return this.player;
    }

    public int getTimeoutSec() {
        return this.timeoutSec;
    }

    public int getType() {
        return this.type;
    }

    public int getWay() {
        return this.way;
    }

    public SearchDevParam setOp(int i10) {
        this.f65114op = i10;
        return this;
    }

    public SearchDevParam setPlayer(int i10) {
        this.player = i10;
        return this;
    }

    public SearchDevParam setTimeoutSec(int i10) {
        this.timeoutSec = i10;
        return this;
    }

    public SearchDevParam setType(int i10) {
        this.type = i10;
        return this;
    }

    public SearchDevParam setWay(int i10) {
        this.way = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "SearchDevParam{type=" + this.type + ", op=" + this.f65114op + ", timeoutSec=" + this.timeoutSec + ", way=" + this.way + ", player=" + this.player + '}';
    }

    public SearchDevParam() {
    }
}
