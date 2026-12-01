package org.bouncycastle.util;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;

/* JADX INFO: loaded from: classes6.dex */
public class IPAddress {
    private static boolean isMaskValue(String str, int i10) {
        try {
            int i11 = Integer.parseInt(str);
            return i11 >= 0 && i11 <= i10;
        } catch (NumberFormatException unused) {
        }
    }

    public static boolean isValid(String str) {
        return isValidIPv4(str) || isValidIPv6(str);
    }

    public static boolean isValidIPv4(String str) {
        int iIndexOf;
        if (str.length() == 0) {
            return false;
        }
        String strConcat = str.concat(".");
        int i10 = 0;
        int i11 = 0;
        while (i10 < strConcat.length() && (iIndexOf = strConcat.indexOf(46, i10)) > i10) {
            if (i11 == 4) {
                return false;
            }
            try {
                int i12 = Integer.parseInt(strConcat.substring(i10, iIndexOf));
                if (i12 < 0 || i12 > 255) {
                    return false;
                }
                i10 = iIndexOf + 1;
                i11++;
            } catch (NumberFormatException unused) {
            }
        }
        return i11 == 4;
    }

    public static boolean isValidIPv4WithNetmask(String str) {
        int iIndexOf = str.indexOf(WatchConstant.FAT_FS_ROOT);
        String strSubstring = str.substring(iIndexOf + 1);
        return iIndexOf > 0 && isValidIPv4(str.substring(0, iIndexOf)) && (isValidIPv4(strSubstring) || isMaskValue(strSubstring, 32));
    }

    public static boolean isValidIPv6(String str) {
        int iIndexOf;
        if (str.length() == 0) {
            return false;
        }
        String strConcat = str.concat(SystemInfoUtil.COLON);
        int i10 = 0;
        int i11 = 0;
        boolean z10 = false;
        while (i10 < strConcat.length() && (iIndexOf = strConcat.indexOf(58, i10)) >= i10) {
            if (i11 == 8) {
                return false;
            }
            if (i10 != iIndexOf) {
                String strSubstring = strConcat.substring(i10, iIndexOf);
                if (iIndexOf != strConcat.length() - 1 || strSubstring.indexOf(46) <= 0) {
                    try {
                        int i12 = Integer.parseInt(strConcat.substring(i10, iIndexOf), 16);
                        if (i12 < 0 || i12 > 65535) {
                            return false;
                        }
                    } catch (NumberFormatException unused) {
                    }
                } else {
                    if (!isValidIPv4(strSubstring)) {
                        return false;
                    }
                    i11++;
                }
            } else {
                if (iIndexOf != 1 && iIndexOf != strConcat.length() - 1 && z10) {
                    return false;
                }
                z10 = true;
            }
            i10 = iIndexOf + 1;
            i11++;
        }
        return i11 == 8 || z10;
    }

    public static boolean isValidIPv6WithNetmask(String str) {
        int iIndexOf = str.indexOf(WatchConstant.FAT_FS_ROOT);
        String strSubstring = str.substring(iIndexOf + 1);
        return iIndexOf > 0 && isValidIPv6(str.substring(0, iIndexOf)) && (isValidIPv6(strSubstring) || isMaskValue(strSubstring, 128));
    }

    public static boolean isValidWithNetMask(String str) {
        return isValidIPv4WithNetmask(str) || isValidIPv6WithNetmask(str);
    }
}
