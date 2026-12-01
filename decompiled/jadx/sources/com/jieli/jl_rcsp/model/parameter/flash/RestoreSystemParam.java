package com.jieli.jl_rcsp.model.parameter.flash;

import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;

/* JADX INFO: loaded from: classes4.dex */
public class RestoreSystemParam extends ExternalFlashIOCtrlParam {
    public RestoreSystemParam() {
        super(10, 0, new byte[0]);
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 > 0 && getOp() == 10) {
            return i10;
        }
        return 0;
    }
}
