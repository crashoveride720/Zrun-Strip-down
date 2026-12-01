package com.jieli.jl_rcsp.model.parameter.flash;

import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;

/* JADX INFO: loaded from: classes4.dex */
public class GetFlashFreeSpaceParam extends ExternalFlashIOCtrlParam {
    public GetFlashFreeSpaceParam() {
        super(12, 0, new byte[0]);
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 > 0 && getOp() == 12) {
            return i10;
        }
        return 0;
    }
}
