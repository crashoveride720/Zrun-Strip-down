package org.bouncycastle.crypto.params;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class DESParameters extends KeyParameter {
    public static final int DES_KEY_LENGTH = 8;
    private static byte[] DES_weak_keys = {1, 1, 1, 1, 1, 1, 1, 1, BTConstants.NOTIFY_TYPE_OTHER, BTConstants.NOTIFY_TYPE_OTHER, BTConstants.NOTIFY_TYPE_OTHER, BTConstants.NOTIFY_TYPE_OTHER, 14, 14, 14, 14, CommandCode.COMMAND_RET_CHATAI, CommandCode.COMMAND_RET_CHATAI, CommandCode.COMMAND_RET_CHATAI, CommandCode.COMMAND_RET_CHATAI, -15, -15, -15, -15, -2, -2, -2, -2, -2, -2, -2, -2, 1, -2, 1, -2, 1, -2, 1, -2, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_RET_CHATAI, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_RET_CHATAI, 14, -15, 14, -15, 1, CommandCode.COMMAND_RET_CHATAI, 1, CommandCode.COMMAND_RET_CHATAI, 1, -15, 1, -15, BTConstants.NOTIFY_TYPE_OTHER, -2, BTConstants.NOTIFY_TYPE_OTHER, -2, 14, -2, 14, -2, 1, BTConstants.NOTIFY_TYPE_OTHER, 1, BTConstants.NOTIFY_TYPE_OTHER, 1, 14, 1, 14, CommandCode.COMMAND_RET_CHATAI, -2, CommandCode.COMMAND_RET_CHATAI, -2, -15, -2, -15, -2, -2, 1, -2, 1, -2, 1, -2, 1, CommandCode.COMMAND_RET_CHATAI, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_RET_CHATAI, BTConstants.NOTIFY_TYPE_OTHER, -15, 14, -15, 14, CommandCode.COMMAND_RET_CHATAI, 1, CommandCode.COMMAND_RET_CHATAI, 1, -15, 1, -15, 1, -2, BTConstants.NOTIFY_TYPE_OTHER, -2, BTConstants.NOTIFY_TYPE_OTHER, -2, 14, -2, 14, BTConstants.NOTIFY_TYPE_OTHER, 1, BTConstants.NOTIFY_TYPE_OTHER, 1, 14, 1, 14, 1, -2, CommandCode.COMMAND_RET_CHATAI, -2, CommandCode.COMMAND_RET_CHATAI, -2, -15, -2, -15};
    private static final int N_DES_WEAK_KEYS = 16;

    public DESParameters(byte[] bArr) {
        super(bArr);
        if (isWeakKey(bArr, 0)) {
            C16412h0.m82600a("attempt to create weak DES key");
            throw null;
        }
    }

    public static boolean isWeakKey(byte[] bArr, int i10) {
        if (bArr.length - i10 < 8) {
            C16412h0.m82600a("key material too short.");
            return false;
        }
        for (int i11 = 0; i11 < 16; i11++) {
            for (int i12 = 0; i12 < 8; i12++) {
                if (bArr[i12 + i10] != DES_weak_keys[(i11 * 8) + i12]) {
                }
            }
            return true;
        }
        return false;
    }

    public static void setOddParity(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            bArr[i10] = (byte) (((((b10 >> 7) ^ ((((((b10 >> 1) ^ (b10 >> 2)) ^ (b10 >> 3)) ^ (b10 >> 4)) ^ (b10 >> 5)) ^ (b10 >> 6))) ^ 1) & 1) | (b10 & 254));
        }
    }
}
