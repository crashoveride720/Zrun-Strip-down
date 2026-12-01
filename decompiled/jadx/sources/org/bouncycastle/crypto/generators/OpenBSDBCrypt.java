package org.bouncycastle.crypto.generators;

import com.baidu.p055ar.C3091e0;
import com.baidu.tts.client.SpeechSynthesizer;
import com.qix.library.command.CommandCode;
import com.umeng.analytics.pro.C11843d0;
import java.io.ByteArrayOutputStream;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.math.C17283a;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class OpenBSDBCrypt {
    private static final Set<String> allowedVersions;
    private static final String defaultVersion = "2y";
    private static final byte[] encodingTable = {46, 47, CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_GET_NOTIFY_STATE, 68, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 77, 78, 79, CommandCode.COMMAND_SEND_CONTACTS, 81, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 87, 88, 89, 90, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_REQ_UNBIND, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 117, 118, 119, 120, 121, 122, 48, 49, 50, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_BF_DATA, 57};
    private static final byte[] decodingTable = new byte[128];

    static {
        HashSet hashSet = new HashSet();
        allowedVersions = hashSet;
        hashSet.add(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        hashSet.add("2x");
        hashSet.add("2a");
        hashSet.add(defaultVersion);
        hashSet.add("2b");
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = decodingTable;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = -1;
            i11++;
        }
        while (true) {
            byte[] bArr2 = encodingTable;
            if (i10 >= bArr2.length) {
                return;
            }
            decodingTable[bArr2[i10]] = (byte) i10;
            i10++;
        }
    }

    private OpenBSDBCrypt() {
    }

    public static boolean checkPassword(String str, byte[] bArr) {
        if (bArr != null) {
            return doCheckPassword(str, Arrays.clone(bArr));
        }
        C16412h0.m82600a("Missing password.");
        return false;
    }

    private static String createBcryptString(String str, byte[] bArr, byte[] bArr2, int i10) {
        String string;
        if (!allowedVersions.contains(str)) {
            C17283a.m84787a("Version ", str, " is not accepted by this implementation.");
            return null;
        }
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append('$');
        sb2.append(str);
        sb2.append('$');
        if (i10 < 10) {
            string = "0" + i10;
        } else {
            string = Integer.toString(i10);
        }
        sb2.append(string);
        sb2.append('$');
        encodeData(sb2, bArr2);
        encodeData(sb2, BCrypt.generate(bArr, bArr2, i10));
        return sb2.toString();
    }

    private static byte[] decodeSaltString(String str) {
        char[] charArray = str.toCharArray();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16);
        if (charArray.length != 22) {
            C17172a.m84764a("Invalid base64 salt length: ", charArray.length, " , 22 required.");
            return null;
        }
        for (char c10 : charArray) {
            if (c10 > 'z' || c10 < '.' || (c10 > '9' && c10 < 'A')) {
                C3091e0.m13616a("Salt string contains invalid character: ", c10);
                return null;
            }
        }
        char[] cArr = new char[24];
        System.arraycopy(charArray, 0, cArr, 0, charArray.length);
        for (int i10 = 0; i10 < 24; i10 += 4) {
            byte[] bArr = decodingTable;
            byte b10 = bArr[cArr[i10]];
            byte b11 = bArr[cArr[i10 + 1]];
            byte b12 = bArr[cArr[i10 + 2]];
            byte b13 = bArr[cArr[i10 + 3]];
            byteArrayOutputStream.write((b10 << 2) | (b11 >> 4));
            byteArrayOutputStream.write((b11 << 4) | (b12 >> 2));
            byteArrayOutputStream.write(b13 | (b12 << 6));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byte[] bArr2 = new byte[16];
        System.arraycopy(byteArray, 0, bArr2, 0, 16);
        return bArr2;
    }

    private static boolean doCheckPassword(String str, byte[] bArr) {
        String strSubstring;
        if (str == null) {
            C16412h0.m82600a("Missing bcryptString.");
            return false;
        }
        if (str.charAt(1) != '2') {
            C16412h0.m82600a("not a Bcrypt string");
            return false;
        }
        int length = str.length();
        if (length != 60 && (length != 59 || str.charAt(2) != '$')) {
            throw new DataLengthException("Bcrypt String length: " + length + ", 60 required.");
        }
        int i10 = 3;
        if (str.charAt(2) == '$') {
            if (str.charAt(0) != '$' || str.charAt(5) != '$') {
                C16412h0.m82600a("Invalid Bcrypt String format.");
                return false;
            }
        } else if (str.charAt(0) != '$' || str.charAt(3) != '$' || str.charAt(6) != '$') {
            C16412h0.m82600a("Invalid Bcrypt String format.");
            return false;
        }
        if (str.charAt(2) == '$') {
            strSubstring = str.substring(1, 2);
        } else {
            strSubstring = str.substring(1, 3);
            i10 = 4;
        }
        if (!allowedVersions.contains(strSubstring)) {
            C17283a.m84787a("Bcrypt version '", strSubstring, "' is not supported by this implementation");
            return false;
        }
        String strSubstring2 = str.substring(i10, i10 + 2);
        try {
            int i11 = Integer.parseInt(strSubstring2);
            if (i11 >= 4 && i11 <= 31) {
                return Strings.constantTimeAreEqual(str, doGenerate(strSubstring, bArr, decodeSaltString(str.substring(str.lastIndexOf(36) + 1, length - 31)), i11));
            }
            C11843d0.m64994a("Invalid cost factor: ", i11, ", 4 < cost < 31 expected.");
            return false;
        } catch (NumberFormatException unused) {
            C16412h0.m82600a("Invalid cost factor: ".concat(strSubstring2));
            return false;
        }
    }

    private static String doGenerate(String str, byte[] bArr, byte[] bArr2, int i10) {
        if (!allowedVersions.contains(str)) {
            C17283a.m84787a("Version ", str, " is not accepted by this implementation.");
            return null;
        }
        if (bArr2 == null) {
            C16412h0.m82600a("Salt required.");
            return null;
        }
        if (bArr2.length != 16) {
            throw new DataLengthException("16 byte salt required: " + bArr2.length);
        }
        if (i10 < 4 || i10 > 31) {
            C16412h0.m82600a("Invalid cost factor.");
            return null;
        }
        int length = bArr.length < 72 ? bArr.length + 1 : 72;
        byte[] bArr3 = new byte[length];
        if (length > bArr.length) {
            length = bArr.length;
        }
        System.arraycopy(bArr, 0, bArr3, 0, length);
        Arrays.fill(bArr, (byte) 0);
        String strCreateBcryptString = createBcryptString(str, bArr3, bArr2, i10);
        Arrays.fill(bArr3, (byte) 0);
        return strCreateBcryptString;
    }

    private static void encodeData(StringBuilder sb2, byte[] bArr) {
        boolean z10;
        if (bArr.length != 24 && bArr.length != 16) {
            C17172a.m84764a("Invalid length: ", bArr.length, ", 24 for key or 16 for salt expected");
            return;
        }
        if (bArr.length == 16) {
            byte[] bArr2 = new byte[18];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            bArr = bArr2;
            z10 = true;
        } else {
            bArr[bArr.length - 1] = 0;
            z10 = false;
        }
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int i11 = bArr[i10] & 255;
            int i12 = bArr[i10 + 1] & 255;
            byte b10 = bArr[i10 + 2];
            byte[] bArr3 = encodingTable;
            sb2.append((char) bArr3[(i11 >>> 2) & 63]);
            sb2.append((char) bArr3[((i11 << 4) | (i12 >>> 4)) & 63]);
            sb2.append((char) bArr3[((i12 << 2) | ((b10 & 255) >>> 6)) & 63]);
            sb2.append((char) bArr3[b10 & 63]);
        }
        int length2 = sb2.length();
        if (z10) {
            sb2.setLength(length2 - 2);
        } else {
            sb2.setLength(length2 - 1);
        }
    }

    public static String generate(String str, byte[] bArr, byte[] bArr2, int i10) {
        if (bArr != null) {
            return doGenerate(str, Arrays.clone(bArr), bArr2, i10);
        }
        C16412h0.m82600a("Password required.");
        return null;
    }

    public static boolean checkPassword(String str, char[] cArr) {
        if (cArr != null) {
            return doCheckPassword(str, Strings.toUTF8ByteArray(cArr));
        }
        C16412h0.m82600a("Missing password.");
        return false;
    }

    public static String generate(String str, char[] cArr, byte[] bArr, int i10) {
        if (cArr != null) {
            return doGenerate(str, Strings.toUTF8ByteArray(cArr), bArr, i10);
        }
        C16412h0.m82600a("Password required.");
        return null;
    }

    public static String generate(byte[] bArr, byte[] bArr2, int i10) {
        return generate(defaultVersion, bArr, bArr2, i10);
    }

    public static String generate(char[] cArr, byte[] bArr, int i10) {
        return generate(defaultVersion, cArr, bArr, i10);
    }
}
