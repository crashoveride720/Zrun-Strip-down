package p398ik;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.baidu.tts.client.SpeechSynthesizer;
import java.io.File;

/* JADX INFO: renamed from: ik.g */
/* JADX INFO: loaded from: classes5.dex */
public class C14640g {
    /* JADX INFO: renamed from: a */
    public static String m76221a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "image/jpeg";
            }
            String name = new File(str).getName();
            return "image/".concat(name.substring(name.lastIndexOf(".") + 1));
        } catch (Exception e10) {
            e10.printStackTrace();
            return "image/jpeg";
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    public static String m76222b(String str) {
        try {
            int iLastIndexOf = str.lastIndexOf(".");
            if (iLastIndexOf > 0) {
                String strSubstring = str.substring(iLastIndexOf);
                switch (strSubstring.hashCode()) {
                    case 1436279:
                        if (strSubstring.equals(".BMP")) {
                            return strSubstring;
                        }
                        break;
                    case 1440950:
                        if (strSubstring.equals(".GIF")) {
                            return strSubstring;
                        }
                        break;
                    case 1449755:
                        if (strSubstring.equals(".PNG")) {
                            return strSubstring;
                        }
                        break;
                    case 1468055:
                        if (strSubstring.equals(".bmp")) {
                            return strSubstring;
                        }
                        break;
                    case 1472726:
                        if (strSubstring.equals(".gif")) {
                            return strSubstring;
                        }
                        break;
                    case 1475827:
                        if (strSubstring.equals(".jpg")) {
                            return strSubstring;
                        }
                        break;
                    case 1481531:
                        if (strSubstring.equals(".png")) {
                            return strSubstring;
                        }
                        break;
                    case 44765590:
                        if (strSubstring.equals(".JPEG")) {
                            return strSubstring;
                        }
                        break;
                    case 45142218:
                        if (strSubstring.equals(".WEBP")) {
                            return strSubstring;
                        }
                        break;
                    case 45750678:
                        if (strSubstring.equals(".jpeg")) {
                            return strSubstring;
                        }
                        break;
                    case 46127306:
                        if (strSubstring.equals(".webp")) {
                            return strSubstring;
                        }
                        break;
                    default:
                        break;
                }
            }
            return ".png";
        } catch (Exception e10) {
            e10.printStackTrace();
            return ".png";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m76223c(Context context, Uri uri) {
        String mimeTypeFromExtension;
        if (uri.getScheme().equals("content")) {
            mimeTypeFromExtension = context.getContentResolver().getType(uri);
        } else {
            mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(uri.toString()).toLowerCase());
        }
        return TextUtils.isEmpty(mimeTypeFromExtension) ? "image/jpeg" : mimeTypeFromExtension;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m76224d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("content://");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m76225e(String str) {
        if (str != null) {
            return str.equals("image/gif") || str.equals("image/GIF");
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m76226f(String str) {
        return (str != null && str.startsWith(".gif")) || str.startsWith(".GIF");
    }

    /* JADX INFO: renamed from: g */
    public static boolean m76227g(String str) {
        return str != null && str.startsWith("image");
    }

    /* JADX INFO: renamed from: h */
    public static boolean m76228h(String str) {
        return str != null && str.startsWith("video");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m76229i(String str) {
        return (!TextUtils.isEmpty(str) && str.startsWith(SpeechSynthesizer.REQUEST_PROTOCOL_HTTP)) || str.startsWith(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS);
    }
}
