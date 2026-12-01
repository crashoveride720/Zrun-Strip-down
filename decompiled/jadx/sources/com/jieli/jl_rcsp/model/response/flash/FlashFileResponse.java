package com.jieli.jl_rcsp.model.response.flash;

import com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse;

/* JADX INFO: loaded from: classes4.dex */
public class FlashFileResponse extends ExternalFlashIOCtrlResponse {
    private String filePath;

    public FlashFileResponse(int i10, String str) {
        super(i10, str.getBytes());
        this.filePath = str;
    }

    public String getFilePath() {
        return this.filePath;
    }

    @Override // com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 <= 0) {
            return 0;
        }
        byte[] responseData = getResponseData();
        if (responseData.length == 0) {
            this.filePath = "";
            return i10;
        }
        try {
            this.filePath = new String(responseData).trim();
            return i10;
        } catch (Exception e10) {
            e10.printStackTrace();
            this.filePath = "";
            return i10;
        }
    }

    @Override // com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse, com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "FlashFileResponse{result=" + getResult() + ", filePath='" + this.filePath + "'}";
    }

    public FlashFileResponse() {
        this(-1, "");
    }
}
