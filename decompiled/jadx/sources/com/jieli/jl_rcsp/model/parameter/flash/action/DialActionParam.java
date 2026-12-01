package com.jieli.jl_rcsp.model.parameter.flash.action;

import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;

/* JADX INFO: loaded from: classes4.dex */
public class DialActionParam extends ExternalFlashIOCtrlParam {
    public static final int FLAG_ENABLE_CUSTOM_DIAL_BG = 4;
    public static final int FLAG_GET_DIAL_BG = 5;
    public static final int FLAG_GET_DIAL_EXTERNAL_INFO = 3;
    public static final int FLAG_GET_USING_DIAL = 0;
    public static final int FLAG_NOTIFY_USING_DIAL = 2;
    public static final int FLAG_SET_USING_DIAL = 1;
    private String filePath;

    public DialActionParam(int i10, String str) {
        super(3, i10, str.getBytes());
        this.filePath = str;
    }

    public static String printDialAction(int i10) {
        if (i10 == 0) {
            return "FLAG_GET_USING_DIAL(0)";
        }
        if (i10 == 1) {
            return "FLAG_SET_USING_DIAL(1)";
        }
        if (i10 == 2) {
            return "FLAG_NOTIFY_USING_DIAL(2)";
        }
        if (i10 == 3) {
            return "FLAG_GET_DIAL_EXTERNAL_INFO(3)";
        }
        if (i10 == 4) {
            return "FLAG_ENABLE_CUSTOM_DIAL_BG(4)";
        }
        if (i10 == 5) {
            return "FLAG_GET_DIAL_BG(5)";
        }
        return "UNKNOWN_FLAG = " + i10;
    }

    public String getFilePath() {
        return this.filePath;
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 <= 0 || getOp() != 3) {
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
        return "DialActionParam{flag=" + printDialAction(getFlag()) + ", filePath='" + this.filePath + "'}";
    }

    public DialActionParam() {
        this(0, "");
    }
}
