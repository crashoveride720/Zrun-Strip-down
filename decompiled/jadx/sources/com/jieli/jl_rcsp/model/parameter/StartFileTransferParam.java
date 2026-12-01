package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class StartFileTransferParam extends BaseParameter {
    private byte flag;
    private String path;
    private int size;

    public StartFileTransferParam(String str, int i10) {
        this.path = str;
        this.size = i10;
    }

    public StartFileTransferParam enableDataNeedResponse(boolean z10) {
        byte b10 = this.flag;
        if (z10) {
            this.flag = (byte) (b10 | 1);
            return this;
        }
        this.flag = (byte) (b10 & 254);
        return this;
    }

    public byte getFlag() {
        return this.flag;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.flag);
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.size));
            String str = this.path;
            if (str != null) {
                byteArrayOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String getPath() {
        return this.path;
    }

    public int getSize() {
        return this.size;
    }

    public StartFileTransferParam setFlag(byte b10) {
        this.flag = b10;
        return this;
    }

    public StartFileTransferParam setPath(String str) {
        this.path = str;
        return this;
    }

    public StartFileTransferParam setSize(int i10) {
        this.size = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "StartFileTransferParam{flag=" + ((int) this.flag) + ", size=" + this.size + ", path='" + this.path + "'}";
    }
}
