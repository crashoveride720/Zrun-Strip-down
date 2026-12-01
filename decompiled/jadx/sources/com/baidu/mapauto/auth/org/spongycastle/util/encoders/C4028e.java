package com.baidu.mapauto.auth.org.spongycastle.util.encoders;

import com.qix.library.command.CommandCode;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.util.encoders.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4028e {

    /* JADX INFO: renamed from: a */
    public final byte[] f20072a = {48, 49, 50, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_BF_DATA, 57, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_REQ_UNBIND, 99, 100, 101, 102};

    /* JADX INFO: renamed from: b */
    public final byte[] f20073b = new byte[128];

    public C4028e() {
        m17373a();
    }

    /* JADX INFO: renamed from: a */
    public final void m17373a() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f20073b;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = -1;
            i11++;
        }
        while (true) {
            byte[] bArr2 = this.f20072a;
            int length = bArr2.length;
            byte[] bArr3 = this.f20073b;
            if (i10 >= length) {
                bArr3[65] = bArr3[97];
                bArr3[66] = bArr3[98];
                bArr3[67] = bArr3[99];
                bArr3[68] = bArr3[100];
                bArr3[69] = bArr3[101];
                bArr3[70] = bArr3[102];
                return;
            }
            bArr3[bArr2[i10]] = (byte) i10;
            i10++;
        }
    }
}
