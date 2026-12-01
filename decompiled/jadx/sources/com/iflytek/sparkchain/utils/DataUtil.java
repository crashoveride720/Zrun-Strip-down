package com.iflytek.sparkchain.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.iflytek.sparkchain.utils.log.LogUtil;
import com.qix.library.sdk.BTConstants;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class DataUtil {
    public static final String DEF_CHARSET = "gb2312";
    public static final String GB2312 = "gb2312";
    public static final int SIZE_1K = 1024;
    public static final int SIZE_64K = 65536;
    public static final String UNICODE = "unicode";
    public static final String UTF8 = "utf-8";
    public static DisplayMetrics mMetrics;

    public static int RandomInt(int i10, int i11) {
        return i10 + new Random().nextInt(i11 - i10);
    }

    public static long byteToLong(byte[] bArr, int i10) {
        long j10 = 0;
        if (bArr != null && bArr.length >= 8) {
            for (int i11 = 0; i11 < 8; i11++) {
                j10 |= (long) (bArr[i11] & 255);
                if (i11 < 7) {
                    j10 <<= 8;
                }
            }
        }
        return j10;
    }

    public static boolean compareJsonInt(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            return jSONObject2.getInt(str) >= jSONObject.getInt(str);
        } catch (JSONException unused) {
            LogUtil.m61789e("invalid jsonobject,compare " + str + " error");
            return false;
        }
    }

    public static boolean compareJsonLong(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            return jSONObject2.getLong(str) >= jSONObject.getLong(str);
        } catch (JSONException unused) {
            LogUtil.m61789e("invalid jsonobject,compare " + str + " error");
            return false;
        }
    }

    public static boolean compareJsonString(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            String string = jSONObject.getString(str);
            String string2 = jSONObject2.getString(str);
            return (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || !string.equalsIgnoreCase(string2)) ? false : true;
        } catch (JSONException unused) {
            LogUtil.m61789e("invalid jsonobject,compare " + str + " error");
            return false;
        }
    }

    public static int dip2px(Context context, float f10) {
        if (mMetrics == null) {
            mMetrics = context.getResources().getDisplayMetrics();
        }
        return (int) TypedValue.applyDimension(1, f10, mMetrics);
    }

    public static String getComplexDateTime(long j10) {
        return new SimpleDateFormat("yyyy/MM/dd HH:mm:ss SSS").format(Long.valueOf(j10));
    }

    public static String getFileNameByDateTime(Date date) {
        try {
            return new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(date);
        } catch (Exception e10) {
            LogUtil.m61789e(e10);
            return null;
        }
    }

    public static byte[] getNativeByteArray(String str, String str2) throws UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        if (str.length() <= 0) {
            return new byte[]{0};
        }
        byte[] bytes = str.getBytes(str2);
        byte[] bArr = new byte[bytes.length + 1];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        bArr[bytes.length] = 0;
        return bArr;
    }

    public static String getSimpleDateTime(long j10) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(j10));
    }

    public static String getStringFromNativeByteArray(byte[] bArr, String str) {
        if (bArr == null) {
            return null;
        }
        int i10 = 0;
        while (i10 < bArr.length && bArr[i10] != 0) {
            i10++;
        }
        return new String(bArr, 0, Math.min(i10, bArr.length), Charset.forName(str));
    }

    public static byte[] getUTF8Bom(String str) {
        byte[] bArr = null;
        try {
            byte[] bytes = str.getBytes(UTF8);
            int length = bytes.length + 3;
            bArr = new byte[length];
            bArr[0] = -17;
            bArr[1] = -69;
            bArr[2] = -65;
            for (int i10 = 3; i10 < length; i10++) {
                bArr[i10] = bytes[i10 - 3];
            }
            return bArr;
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return bArr;
        }
    }

    public static int hexstring2Int(String str) {
        if (str.substring(0, 2).equalsIgnoreCase("0x")) {
            str = str.substring(2);
        }
        return (int) Long.parseLong(str.toLowerCase(), 16);
    }

    public static byte[] longToByte(long j10) {
        byte[] bArr = new byte[8];
        for (int i10 = 7; i10 >= 0; i10 += -1) {
            bArr[i10] = (byte) (255 & j10);
            LogUtil.m61786d(" i = " + ((int) bArr[i10]));
            j10 >>= 8;
        }
        return bArr;
    }

    public static int readInt(byte[] bArr, int i10) {
        return ((bArr[i10] << BTConstants.NOTIFY_TYPE_MEITUAN) & (-16777216)) | (bArr[i10 + 3] & 255) | ((bArr[i10 + 2] << 8) & 65280) | ((bArr[i10 + 1] << 16) & 16711680);
    }

    public static int sp2px(Context context, float f10) {
        if (mMetrics == null) {
            mMetrics = context.getResources().getDisplayMetrics();
        }
        return (int) TypedValue.applyDimension(2, f10, mMetrics);
    }

    public static int spModify(Context context, float f10) {
        if (mMetrics == null) {
            mMetrics = context.getResources().getDisplayMetrics();
        }
        return (int) ((f10 * TypedValue.applyDimension(1, 1.0f, mMetrics)) / TypedValue.applyDimension(2, 1.0f, mMetrics));
    }

    public static ArrayList<byte[]> splitBuffer(byte[] bArr, int i10, int i11, int i12) {
        ArrayList<byte[]> arrayList = new ArrayList<>();
        if (i12 > 0 && i11 > 0 && bArr != null && bArr.length >= i11 + i10) {
            int i13 = 0;
            while (i13 < i11 - i10) {
                int i14 = (i11 - i13) - i10;
                if (i12 < i14) {
                    byte[] bArr2 = new byte[i12];
                    System.arraycopy(bArr, i13 + i10, bArr2, 0, i12);
                    arrayList.add(bArr2);
                    i13 += i12;
                } else {
                    byte[] bArr3 = new byte[i14];
                    System.arraycopy(bArr, i13 + i10, bArr3, 0, i14);
                    arrayList.add(bArr3);
                    i13 += i14;
                }
            }
        }
        return arrayList;
    }

    public static String getStringFromNativeByteArray(byte[] bArr) {
        return getStringFromNativeByteArray(bArr, "gb2312");
    }

    public static byte[] getNativeByteArray(String str) throws UnsupportedEncodingException {
        return getNativeByteArray(str, "gb2312");
    }

    public static byte[] getUTF8Bom(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 3];
        bArr2[0] = -17;
        bArr2[1] = -69;
        bArr2[2] = -65;
        System.arraycopy(bArr, 0, bArr2, 3, bArr.length);
        return bArr2;
    }
}
