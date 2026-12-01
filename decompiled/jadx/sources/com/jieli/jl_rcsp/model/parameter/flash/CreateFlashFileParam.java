package com.jieli.jl_rcsp.model.parameter.flash;

import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class CreateFlashFileParam extends ExternalFlashIOCtrlParam {
    private String filePath;
    private int fileSize;

    public CreateFlashFileParam(int i10, int i11, String str) {
        super(2, i10, buildPayload(i10, i11, str));
        this.fileSize = i11;
        this.filePath = str;
    }

    private static byte[] buildPayload(int i10, int i11, String str) {
        if (i10 == 0) {
            return new byte[0];
        }
        if (str == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(i11));
            byteArrayOutputStream.write(str.getBytes());
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String getFilePath() {
        return this.filePath;
    }

    public int getFileSize() {
        return this.fileSize;
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i10 = super.parse(bArr);
        if (i10 > 0) {
            if (getOp() != 2) {
                return 0;
            }
            if (getFlag() != 0) {
                byte[] payload = getPayload();
                if (payload.length < 4) {
                    return 0;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
                this.fileSize = byteBufferWrap.getInt();
                byte[] bArr2 = new byte[byteBufferWrap.remaining()];
                if (!byteBufferWrap.hasRemaining()) {
                    this.filePath = "";
                    return i10;
                }
                byteBufferWrap.get(bArr2);
                try {
                    this.filePath = new String(bArr2);
                    return i10;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    this.filePath = "";
                    return i10;
                }
            }
        }
        return i10;
    }

    @Override // com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam, com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "CreateFlashFileParam{flag=" + getFlag() + ", fileSize=" + this.fileSize + ", filePath='" + this.filePath + "'}";
    }

    public CreateFlashFileParam(int i10, String str) {
        this(1, i10, str);
    }

    public CreateFlashFileParam() {
        this(0, 0, "");
    }
}
