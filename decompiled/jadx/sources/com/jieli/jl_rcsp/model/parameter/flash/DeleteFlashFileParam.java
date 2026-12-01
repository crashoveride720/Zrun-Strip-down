package com.jieli.jl_rcsp.model.parameter.flash;

import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;

/* JADX INFO: loaded from: classes4.dex */
public class DeleteFlashFileParam extends ExternalFlashIOCtrlParam {
    private String filePath;

    public DeleteFlashFileParam(int i10, String str) {
        super(5, i10, str.getBytes());
        this.filePath = str;
    }

    public String getFilePath() {
        return this.filePath;
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 <= 0 || getOp() != 5) {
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
        } catch (Exception unused) {
            this.filePath = "";
            return i10;
        }
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "DeleteFlashFileParam{Flag=" + getFlag() + ", filePath='" + this.filePath + "'}";
    }

    public DeleteFlashFileParam(String str) {
        this(1, str);
    }

    public DeleteFlashFileParam() {
        this(0, "");
    }
}
