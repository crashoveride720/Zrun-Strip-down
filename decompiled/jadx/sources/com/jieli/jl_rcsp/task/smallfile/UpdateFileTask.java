package com.jieli.jl_rcsp.task.smallfile;

import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.model.command.file_op.SmallFileTransferCmd;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateFileTask extends AddFileTask {

    /* JADX INFO: renamed from: d */
    public final Param f65278d;

    public static class Param extends AddFileTask.Param {

        /* JADX INFO: renamed from: d */
        public final short f65279d;

        public Param(byte b10, short s10, byte[] bArr) {
            super(b10, bArr);
            this.f65279d = s10;
        }

        public short getId() {
            return this.f65279d;
        }
    }

    public UpdateFileTask(RcspOpImpl rcspOpImpl, Param param) throws RuntimeException {
        super(rcspOpImpl, param);
        this.f65278d = param;
        this.f65250c = new QueryFileTask.File(param.type, param.f65279d, param.size);
    }

    @Override // com.jieli.jl_rcsp.task.smallfile.AddFileTask
    /* JADX INFO: renamed from: a */
    public SmallFileTransferCmd.Param mo62688a(short s10, short s11, byte[] bArr, short s12) {
        Param param = this.f65278d;
        return new SmallFileTransferCmd.UpdateFileParam(param.type, param.f65279d, s10, s11, bArr, s12);
    }
}
