package p776z7;

import com.qix.library.command.CommandCode;
import p409j8.C14781c;

/* JADX INFO: renamed from: z7.r */
/* JADX INFO: loaded from: classes.dex */
public class C21102r {

    /* JADX INFO: renamed from: a */
    public final byte[] f102559a = {CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_TEST_SET_MOTION_STATE, 48, -109, -51, CommandCode.COMMAND_TEST_RESTORE, CommandCode.COMMAND_CON_AI_CONFIG, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_SEND_WEATHER, 101, CommandCode.COMMAND_RET_UPDATE_RESULT, -8, -108, 22, CommandCode.COMMAND_REQ_BIND, -100, CommandCode.COMMAND_SET_ALIPAY_INFO, 109, CommandCode.COMMAND_TEST_RESTART, 105, 91, CommandCode.COMMAND_CON_AI_SCHEDULE, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, 19, CommandCode.COMMAND_SET_PAYMENT_INFO, -3, CommandCode.COMMAND_TEST_GET_USER_CONFIG, -36, -105, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, CommandCode.COMMAND_REQ_TEMP_TEST, 5, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, -44, CommandCode.COMMAND_SEND_NOTIFY, -9, CommandCode.COMMAND_REQ_UPDATE};

    /* JADX INFO: renamed from: b */
    public final byte[] f102560b = {CommandCode.COMMAND_RET_FIRMWA_DATA, 107, -107, -4, -46, 99, CommandCode.COMMAND_SET_BRIGHT_SCREEN, 122, CommandCode.COMMAND_RET_AI_DIAL_INFO, CommandCode.COMMAND_TEST_SYNCH_MOTION_DATA, 49, CommandCode.COMMAND_RET_UA_DATA, -106, -7, 0};

    /* JADX INFO: renamed from: c */
    public final byte[] f102561c = {47, 14, -69, 79, 118, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_SEND_CHATAI_OPST, 79, CommandCode.COMMAND_TEST_RESTART, -128, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, -47, 0};

    /* JADX INFO: renamed from: d */
    public final char[] f102562d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: e */
    public final char[] f102563e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a */
    public String m98573a() {
        byte[] bArr = (byte[]) C21087c.f102490a.clone();
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr[i10] = (byte) (bArr[i10] ^ CommandCode.COMMAND_RET_HR_DATA);
        }
        byte[] bArr2 = (byte[]) C21087c.f102491b.clone();
        for (int i11 = 0; i11 < bArr2.length; i11++) {
            bArr2[i11] = (byte) (bArr2[i11] ^ 89);
        }
        byte[] bArr3 = (byte[]) C21087c.f102492c.clone();
        for (int i12 = 0; i12 < bArr3.length; i12++) {
            bArr3[i12] = (byte) (bArr3[i12] ^ 102);
        }
        return m98574b(C14781c.m76614a(C14781c.m76614a(bArr, bArr2), bArr3));
    }

    /* JADX INFO: renamed from: b */
    public String m98574b(byte[] bArr) {
        return m98575c(bArr, true);
    }

    /* JADX INFO: renamed from: c */
    public String m98575c(byte[] bArr, boolean z10) {
        if (bArr == null) {
            return "";
        }
        char[] cArr = z10 ? this.f102562d : this.f102563e;
        int length = bArr.length;
        if (length <= 0) {
            return "";
        }
        char[] cArr2 = new char[length << 1];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            cArr2[i10] = cArr[(b10 >> 4) & 15];
            i10 += 2;
            cArr2[i11] = cArr[b10 & 15];
        }
        return new String(cArr2);
    }

    /* JADX INFO: renamed from: d */
    public String m98576d() {
        byte[] bArr = (byte[]) C21087c.f102493d.clone();
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr[i10] = (byte) (bArr[i10] ^ CommandCode.COMMAND_RET_HR_DATA);
        }
        byte[] bArr2 = (byte[]) C21087c.f102495f.clone();
        for (int i11 = 0; i11 < bArr2.length; i11++) {
            bArr2[i11] = (byte) (bArr2[i11] ^ 89);
        }
        byte[] bArr3 = (byte[]) C21087c.f102494e.clone();
        for (int i12 = 0; i12 < bArr3.length; i12++) {
            bArr3[i12] = (byte) (bArr3[i12] ^ 102);
        }
        return m98574b(C14781c.m76614a(C14781c.m76614a(bArr, bArr2), bArr3));
    }
}
