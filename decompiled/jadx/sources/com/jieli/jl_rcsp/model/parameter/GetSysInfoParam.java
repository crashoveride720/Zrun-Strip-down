package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class GetSysInfoParam extends BaseParameter {
    private int function;
    private int mask;

    public GetSysInfoParam(int i10, int i11) {
        this.function = i10;
        this.mask = i11;
    }

    public int getFunction() {
        return this.function;
    }

    public int getMask() {
        return this.mask;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.function);
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.mask));
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public GetSysInfoParam setFunction(int i10) {
        this.function = i10;
        return this;
    }

    public GetSysInfoParam setMask(int i10) {
        this.mask = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "GetSysInfoParam{function=" + this.function + ", mask=" + this.mask + '}';
    }
}
