package com.baidu.tts.tools;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.baidu.tts.C8139y4;
import com.baidu.tts.EnumC8131x2;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes3.dex */
public class ResourceTools {
    public static final int TEXT_LENGTH_LIMIT = 1024;

    public static C8139y4 format(String str, String str2, C8139y4 c8139y4) {
        try {
            c8139y4.f39482a = new String(c8139y4.f39482a.getBytes(str), str2);
            c8139y4.f39483b = str2;
            return c8139y4;
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static String getAppExtDir() {
        return "/sdcard/bds-tts/";
    }

    public static String getAppFilesDirPath(Context context) {
        return context.getFilesDir().getAbsolutePath() + WatchConstant.FAT_FS_ROOT;
    }

    public static String getAppFilesPath(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.dataDir + "/files/";
        } catch (Exception unused) {
            return context.getFilesDir().getAbsolutePath() + WatchConstant.FAT_FS_ROOT;
        }
    }

    public static String getByteMapAbsName(Context context, String str) {
        return getModelFileAbsName(context, str + ".bm");
    }

    public static String getModelFileAbsName(Context context, String str) {
        return FileTools.jointPathAndName(getAppFilesPath(context) + "modelDir/", str);
    }

    public static String getNetworkOperatorName(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
    }

    public static EnumC8131x2 isTextValid(String str) {
        if (TextUtils.isEmpty(str)) {
            return EnumC8131x2.f39406u0;
        }
        try {
            if (str.getBytes("gbk").length > 1024) {
                return EnumC8131x2.f39408v0;
            }
            return null;
        } catch (UnsupportedEncodingException unused) {
            return EnumC8131x2.f39410w0;
        }
    }

    public static byte[] stringToByteArrayAddNull(String str) {
        if (str == null) {
            str = "";
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[bytes.length + 1];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        System.arraycopy(new byte[]{0}, 0, bArr, bytes.length, 1);
        return bArr;
    }
}
