package p528op;

import com.baidu.tts.client.SpeechSynthesizer;
import com.qix.library.command.CommandCode;
import p687vo.C19606c0;

/* JADX INFO: renamed from: op.n0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17031n0 {

    /* JADX INFO: renamed from: a */
    public static final String[] f87649a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f87650b;

    static {
        String[] strArr = new String[93];
        for (int i10 = 0; i10 < 32; i10++) {
            strArr[i10] = "\\u" + m84608e(i10 >> 12) + m84608e(i10 >> 8) + m84608e(i10 >> 4) + m84608e(i10);
        }
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        f87649a = strArr;
        byte[] bArr = new byte[93];
        for (int i11 = 0; i11 < 32; i11++) {
            bArr[i11] = 1;
        }
        bArr[34] = CommandCode.COMMAND_RET_STEP_DATA;
        bArr[92] = 92;
        bArr[9] = CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE;
        bArr[8] = CommandCode.COMMAND_REQ_UNBIND;
        bArr[10] = 110;
        bArr[13] = CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO;
        bArr[12] = 102;
        f87650b = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static final byte[] m84604a() {
        return f87650b;
    }

    /* JADX INFO: renamed from: b */
    public static final String[] m84605b() {
        return f87649a;
    }

    /* JADX INFO: renamed from: c */
    public static final void m84606c(StringBuilder sb2, String str) {
        sb2.getClass();
        str.getClass();
        sb2.append('\"');
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            String[] strArr = f87649a;
            if (cCharAt < strArr.length && strArr[cCharAt] != null) {
                sb2.append((CharSequence) str, i10, i11);
                sb2.append(strArr[cCharAt]);
                i10 = i11 + 1;
            }
        }
        if (i10 != 0) {
            sb2.append((CharSequence) str, i10, str.length());
        } else {
            sb2.append(str);
        }
        sb2.append('\"');
    }

    /* JADX INFO: renamed from: d */
    public static final Boolean m84607d(String str) {
        str.getClass();
        if (C19606c0.m93815H(str, SpeechSynthesizer.PARAM_OPEN_UPLOG, true)) {
            return Boolean.TRUE;
        }
        if (C19606c0.m93815H(str, SpeechSynthesizer.PARAM_CLOSE_UPLOG, true)) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final char m84608e(int i10) {
        int i11 = i10 & 15;
        return (char) (i11 < 10 ? i11 + 48 : i11 + 87);
    }
}
