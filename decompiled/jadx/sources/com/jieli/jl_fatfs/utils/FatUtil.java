package com.jieli.jl_fatfs.utils;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.jieli.jl_fatfs.model.CallInfo;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.util.WatchFileUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FatUtil {
    public static byte[] getCallInfoData(List<CallInfo> list) {
        if (list == null || list.isEmpty()) {
            return new byte[20];
        }
        byte[] bArr = new byte[list.size() * 40];
        Iterator<CallInfo> it = list.iterator();
        int length = 0;
        while (it.hasNext()) {
            byte[] bytes = it.next().getBytes();
            if (bytes != null) {
                System.arraycopy(bytes, 0, bArr, length, bytes.length);
                length += bytes.length;
            }
        }
        return bArr;
    }

    public static String getFatFilePath(String str, String str2) {
        String fileName = WatchFileUtil.getFileName(str2);
        if (fileName == null || str == null) {
            return null;
        }
        String fatFsName = getFatFsName(fileName);
        if (str.equalsIgnoreCase(fatFsName)) {
            return str;
        }
        if (str.equalsIgnoreCase(WatchConstant.FAT_FS_ROOT)) {
            return str + fatFsName;
        }
        return str + WatchConstant.FAT_FS_ROOT + fatFsName;
    }

    public static String getFatFsErrorCodeMsg(int i10) {
        return WatchError.getErrorDesc(WatchError.fatfsToWatchErr(i10));
    }

    public static String getFatFsName(int i10, String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        if (str.length() > i10) {
            int iLastIndexOf = str.lastIndexOf(".");
            if (iLastIndexOf != -1) {
                String strSubstring = str.substring(0, iLastIndexOf);
                String strSubstring2 = str.substring(iLastIndexOf + 1);
                int length = (i10 - 1) - strSubstring2.length();
                if (length > strSubstring.length()) {
                    length = strSubstring.length();
                }
                str = strSubstring.substring(0, length).replaceAll("\\.", JNISearchConst.LAYER_ID_DIVIDER) + "." + strSubstring2;
            } else {
                str = str.substring(0, i10);
            }
        }
        return str.toUpperCase();
    }

    public static List<CallInfo> parseCallInfoList(byte[] bArr) {
        if (bArr == null || bArr.length < 40) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (bArr.length - i10 >= 40) {
            String strTrim = new String(bArr, i10, 20).trim();
            String strTrim2 = new String(bArr, i10 + 20, 20).trim();
            i10 += 40;
            arrayList.add(new CallInfo(strTrim, strTrim2));
        }
        return arrayList;
    }

    public static String getFatFilePath(String str) {
        return getFatFilePath(WatchConstant.FAT_FS_ROOT, str);
    }

    public static String getFatFsName(String str) {
        return getFatFsName(12, str);
    }
}
