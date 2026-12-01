package com.jieli.jl_rcsp.model.parameter.flash;

import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;

/* JADX INFO: loaded from: classes4.dex */
public class GetFlashFileInfoParam extends ExternalFlashIOCtrlParam {
    private String filePath;

    public GetFlashFileInfoParam(String str) {
        super(11, 0, str.getBytes());
        this.filePath = str;
    }

    public String getFilePath() {
        return this.filePath;
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 <= 0 || getOp() != 11) {
            return 0;
        }
        byte[] payload = getPayload();
        if (payload.length == 0) {
            this.filePath = "";
            return i10;
        }
        try {
            this.filePath = new String(payload);
            return i10;
        } catch (Exception e10) {
            e10.printStackTrace();
            this.filePath = "";
            return i10;
        }
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "GetFlashFileInfoParam{filePath='" + this.filePath + "'}";
    }

    public GetFlashFileInfoParam() {
        this("");
    }
}
