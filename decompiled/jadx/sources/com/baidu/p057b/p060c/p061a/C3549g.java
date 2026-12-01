package com.baidu.p057b.p060c.p061a;

import com.baidu.p057b.p060c.p063c.C3560b;
import com.qix.library.command.CommandCode;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: renamed from: com.baidu.b.c.a.g */
/* JADX INFO: loaded from: classes.dex */
public class C3549g {

    /* JADX INFO: renamed from: a */
    private static volatile byte[] f16392a;

    /* JADX INFO: renamed from: a */
    public static byte[] m15392a() throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (f16392a == null) {
            synchronized (C3549g.class) {
                try {
                    if (f16392a == null) {
                        byte[] bArr = new byte[16];
                        System.arraycopy(C3560b.m15418b(), 0, bArr, 0, 16);
                        C3545c c3545c = new C3545c();
                        c3545c.m15377a(2, bArr, bArr);
                        f16392a = c3545c.m15378a(new byte[]{CommandCode.COMMAND_TEST_RESPONSE, -100, CommandCode.COMMAND_CON_INTERPRETATION, 26, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_CON_UPGRADE, 14, 14, CommandCode.COMMAND_RET_CHATAI_VSTREAM, -46, -56, 1, 25, -127, -99, -107, -54, CommandCode.COMMAND_REQ_TEMP_TEST, 46, 14, 68, PSSSigner.TRAILER_IMPLICIT, CommandCode.COMMAND_RET_AI_DIAL_MAKEST, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_GET_NOTIFY_TYPE, 19, CommandCode.COMMAND_CON_AI_SCHEDULE, 5, 25, -11, CommandCode.COMMAND_CON_MAPS, 50});
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f16392a;
    }
}
