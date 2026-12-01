package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class FunctionParam extends BaseParameter {
    private int cmd;
    private byte[] extend;
    private int function;

    public FunctionParam(int i10, int i11) {
        this.function = i10;
        this.cmd = i11;
    }

    public int getCmd() {
        return this.cmd;
    }

    public byte[] getExtend() {
        return this.extend;
    }

    public int getFunction() {
        return this.function;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.function);
        byteArrayOutputStream.write(this.cmd);
        byte[] bArr = this.extend;
        if (bArr != null) {
            try {
                byteArrayOutputStream.write(bArr);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public FunctionParam setCmd(int i10) {
        this.cmd = i10;
        return this;
    }

    public FunctionParam setExtend(byte[] bArr) {
        this.extend = bArr;
        return this;
    }

    public FunctionParam setFunction(int i10) {
        this.function = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "FunctionParam{function=" + this.function + ", cmd=" + this.cmd + ", extend=" + CHexConver.byte2HexStr(this.extend) + '}';
    }

    public FunctionParam() {
        this(0, 0);
    }
}
