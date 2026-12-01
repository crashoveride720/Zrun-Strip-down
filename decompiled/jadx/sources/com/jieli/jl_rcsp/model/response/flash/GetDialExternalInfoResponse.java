package com.jieli.jl_rcsp.model.response.flash;

import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes4.dex */
public class GetDialExternalInfoResponse extends FlashFileResponse {
    public GetDialExternalInfoResponse() {
        this(-1, "");
    }

    public String getMessage() {
        return getFilePath();
    }

    public String getUuid() {
        String filePath = getFilePath();
        if (!filePath.contains(SystemInfoUtil.COMMA)) {
            return "";
        }
        String[] strArrSplit = filePath.split(SystemInfoUtil.COMMA);
        return strArrSplit.length > 1 ? strArrSplit[1] : "";
    }

    public String getVersion() {
        String filePath = getFilePath();
        if (!filePath.contains(SystemInfoUtil.COMMA)) {
            return "";
        }
        String[] strArrSplit = filePath.split(SystemInfoUtil.COMMA);
        return strArrSplit.length > 0 ? strArrSplit[0] : "";
    }

    public GetDialExternalInfoResponse(int i10, String str) {
        super(i10, str);
    }
}
