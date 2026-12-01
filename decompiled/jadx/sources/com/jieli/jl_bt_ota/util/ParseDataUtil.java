package com.jieli.jl_bt_ota.util;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class ParseDataUtil {

    /* JADX INFO: renamed from: a */
    private static final String f64792a = "ParseDataUtil";

    /* JADX INFO: renamed from: b */
    private static final char[] f64793b = com.jieli.jl_rcsp.util.CHexConver.f65630a.toCharArray();

    static {
        System.loadLibrary(BluetoothConstant.JL_AUTH);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m62346a(byte[] bArr) {
        if (bArr == null || bArr.length <= 1) {
            return bArr;
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr2[i10] = bArr[(bArr.length - i10) - 1];
        }
        return bArr2;
    }

    public static int filterFile(byte[] bArr, int i10, int i11) {
        return nativeFilterFile(bArr, i10, i11, 0);
    }

    public static String hexDataCovetToAddress(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        if (bArr != null && bArr.length == 6) {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                char[] cArr = f64793b;
                sb2.append(cArr[(bArr[i10] & 255) >> 4]);
                sb2.append(cArr[bArr[i10] & 15]);
                if (i10 != bArr.length - 1) {
                    sb2.append(SystemInfoUtil.COLON);
                }
            }
        }
        return sb2.toString();
    }

    private static native int nativeFilterFile(byte[] bArr, int i10, int i11, int i12);

    public static BleScanMessage parseOTAFlagFilterWithBroad(byte[] bArr, String str) {
        BleScanMessage withOTAFlagFilter = null;
        if (bArr != null && bArr.length > 2) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 2;
                if (i11 <= bArr.length) {
                    int iByteToInt = CHexConver.byteToInt(bArr[i10]);
                    if (iByteToInt != 0) {
                        if (iByteToInt < 1) {
                            break;
                        }
                        int i12 = i10 + 1;
                        if (i12 + iByteToInt >= bArr.length) {
                            break;
                        }
                        if (CHexConver.byteToInt(bArr[i12]) == 255) {
                            int i13 = iByteToInt - 1;
                            byte[] bArr2 = new byte[i13];
                            System.arraycopy(bArr, i11, bArr2, 0, i13);
                            withOTAFlagFilter = parseWithOTAFlagFilter(bArr2, str);
                            if (withOTAFlagFilter != null) {
                                return withOTAFlagFilter;
                            }
                        }
                        i10 += iByteToInt + 1;
                    } else {
                        i10++;
                    }
                } else {
                    break;
                }
            }
        }
        return withOTAFlagFilter;
    }

    public static BleScanMessage parseWithOTAFlagFilter(byte[] bArr, String str) {
        if (bArr == null || str == null || str.length() == 0 || bArr.length <= str.getBytes().length + 2) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        short s10 = byteBufferWrap.getShort();
        byte[] bArr2 = new byte[str.getBytes().length];
        ByteBuffer byteBuffer = byteBufferWrap.get(bArr2);
        byte[] bArrM62346a = m62346a(bArr2);
        if (!Arrays.equals(bArrM62346a, str.getBytes())) {
            JL_Log.m62338i(f64792a, "parseWithOTAFlagFilter", CommonUtil.formatString("flag not match. adv flag : %s, flag : %s", CHexConver.byte2HexStr(bArrM62346a), CHexConver.byte2HexStr(str.getBytes())));
            return null;
        }
        int iByteToInt = CHexConver.byteToInt(byteBuffer.get());
        if (iByteToInt != 1) {
            byte[] bArr3 = new byte[6];
            ByteBuffer byteBuffer2 = byteBuffer.get(bArr3);
            String strHexDataCovetToAddress = hexDataCovetToAddress(m62346a(bArr3));
            byteBuffer2.get(new byte[byteBuffer2.remaining()]);
            return new BleScanMessage().setVid(s10).setOTA(true).setIdentify(str).setVersion(iByteToInt).setOldBleAddress(strHexDataCovetToAddress);
        }
        byte[] bArr4 = new byte[6];
        ByteBuffer byteBuffer3 = byteBuffer.get(bArr4);
        String strHexDataCovetToAddress2 = hexDataCovetToAddress(m62346a(bArr4));
        short s11 = byteBuffer3.getShort();
        short s12 = byteBuffer3.getShort();
        byte b10 = byteBuffer3.get();
        int iByteToInt2 = CHexConver.byteToInt(byteBuffer3.get());
        byteBuffer3.get(new byte[byteBuffer3.remaining()]);
        return new BleScanMessage().setOTA(true).setIdentify(str).setVersion(iByteToInt).setOldBleAddress(strHexDataCovetToAddress2).setVid(s10).setUid(s11).setPid(s12).setDeviceType((b10 >> 4) & 255).setDeviceVersion(b10 & 15).setBattery(iByteToInt2);
    }
}
