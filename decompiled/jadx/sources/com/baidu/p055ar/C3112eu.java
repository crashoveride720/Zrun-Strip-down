package com.baidu.p055ar;

import android.text.TextUtils;
import java.io.Closeable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.baidu.ar.eu */
/* JADX INFO: loaded from: classes.dex */
final class C3112eu {
    /* JADX INFO: renamed from: a */
    public static String m13679a(String str, Charset charset) {
        String strName;
        if (charset != null) {
            try {
                strName = charset.name();
            } catch (UnsupportedEncodingException unused) {
                return str;
            }
        } else {
            strName = null;
        }
        return URLEncoder.encode(str, strName);
    }

    /* JADX INFO: renamed from: aC */
    public static String[] m13680aC(String str) {
        int iIndexOf;
        if (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf(58)) <= 0 || iIndexOf == str.length() - 1) {
            return null;
        }
        return new String[]{str.substring(0, iIndexOf), str.substring(iIndexOf + 1).trim()};
    }

    /* JADX INFO: renamed from: aD */
    public static String m13681aD(String str) {
        String contentTypeFor = URLConnection.getFileNameMap().getContentTypeFor(str);
        return TextUtils.isEmpty(contentTypeFor) ? "application/octet-stream" : contentTypeFor;
    }

    /* JADX INFO: renamed from: aE */
    public static String m13682aE(String str) {
        return (str == null || !str.startsWith("\ufeff")) ? str : str.substring(1);
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }
}
