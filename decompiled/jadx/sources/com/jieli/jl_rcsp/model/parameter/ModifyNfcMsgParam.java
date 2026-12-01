package com.jieli.jl_rcsp.model.parameter;

import android.text.TextUtils;
import com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class ModifyNfcMsgParam extends NFCOperationCmd.ModifyMsgParam {
    private final String nickName;
    private final long updateTime;

    public ModifyNfcMsgParam(int i10, short s10, long j10, String str) {
        super(i10, s10, getMask(j10, str), getMaskData(j10, str));
        this.updateTime = j10;
        this.nickName = new String(RcspUtil.getData(str, 24));
    }

    private static int getMask(long j10, String str) {
        int i10 = j10 > 0 ? 1 : 0;
        return !TextUtils.isEmpty(str) ? i10 | 2 : i10;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021 A[Catch: Exception -> 0x0019, TRY_LEAVE, TryCatch #0 {Exception -> 0x0019, blocks: (B:4:0x000d, B:7:0x001b, B:9:0x0021), top: B:14:0x000d }] */
    /* JADX WARN: Instruction removed from duplicated block: B:9:0x0021, please report this as an issue */
    private static byte[] getMaskData(long j10, String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (j10 > 0) {
            try {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(RcspUtil.time2Int(j10)));
                if (!TextUtils.isEmpty(str)) {
                    byte[] bArr = new byte[24];
                    System.arraycopy(str.getBytes(), 0, bArr, 0, str.getBytes().length);
                    JL_Log.m62990i("ModifyNfcMsgParam", "getMaskData", "modify name : " + str + ", data = " + CHexConver.byte2HexStr(bArr));
                    byteArrayOutputStream.write(bArr);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } else if (!TextUtils.isEmpty(str)) {
            byte[] bArr2 = new byte[24];
            System.arraycopy(str.getBytes(), 0, bArr2, 0, str.getBytes().length);
            JL_Log.m62990i("ModifyNfcMsgParam", "getMaskData", "modify name : " + str + ", data = " + CHexConver.byte2HexStr(bArr2));
            byteArrayOutputStream.write(bArr2);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String getNickName() {
        return this.nickName;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }
}
