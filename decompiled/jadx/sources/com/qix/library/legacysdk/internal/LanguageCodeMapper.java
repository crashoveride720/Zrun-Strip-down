package com.qix.library.legacysdk.internal;

import android.content.res.Resources;
import com.qix.library.sdk.BTConstants;
import com.umeng.analytics.pro.C11807bt;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class LanguageCodeMapper {
    private LanguageCodeMapper() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int codeOf(Locale locale) {
        String language = locale.getLanguage();
        byte b10 = 2;
        if ("zh".equals(language)) {
            return "CN".equals(locale.getCountry()) ? 0 : 2;
        }
        language.getClass();
        switch (language.hashCode()) {
            case 3121:
                b10 = !language.equals("ar") ? (byte) -1 : (byte) 0;
                break;
            case 3141:
                b10 = !language.equals("bg") ? (byte) -1 : (byte) 1;
                break;
            case 3184:
                if (!language.equals("cs")) {
                    b10 = -1;
                }
                break;
            case 3201:
                b10 = !language.equals("de") ? (byte) -1 : (byte) 3;
                break;
            case 3239:
                b10 = !language.equals("el") ? (byte) -1 : (byte) 4;
                break;
            case 3246:
                b10 = !language.equals("es") ? (byte) -1 : (byte) 5;
                break;
            case 3259:
                b10 = !language.equals("fa") ? (byte) -1 : (byte) 6;
                break;
            case 3276:
                b10 = !language.equals("fr") ? (byte) -1 : (byte) 7;
                break;
            case 3329:
                b10 = !language.equals("hi") ? (byte) -1 : (byte) 8;
                break;
            case 3365:
                b10 = !language.equals("in") ? (byte) -1 : (byte) 9;
                break;
            case 3371:
                b10 = !language.equals("it") ? (byte) -1 : (byte) 10;
                break;
            case 3374:
                b10 = !language.equals("iw") ? (byte) -1 : (byte) 11;
                break;
            case 3383:
                b10 = !language.equals("ja") ? (byte) -1 : (byte) 12;
                break;
            case 3428:
                b10 = !language.equals("ko") ? (byte) -1 : (byte) 13;
                break;
            case 3494:
                b10 = !language.equals("ms") ? (byte) -1 : (byte) 14;
                break;
            case 3500:
                b10 = !language.equals("my") ? (byte) -1 : (byte) 15;
                break;
            case 3518:
                b10 = !language.equals("nl") ? (byte) -1 : (byte) 16;
                break;
            case 3580:
                b10 = !language.equals(C11807bt.f67022aF) ? (byte) -1 : (byte) 17;
                break;
            case 3588:
                b10 = !language.equals("pt") ? (byte) -1 : (byte) 18;
                break;
            case 3651:
                b10 = !language.equals("ru") ? (byte) -1 : (byte) 19;
                break;
            case 3672:
                b10 = !language.equals("sk") ? (byte) -1 : (byte) 20;
                break;
            case 3700:
                b10 = !language.equals("th") ? (byte) -1 : (byte) 21;
                break;
            case 3710:
                b10 = !language.equals("tr") ? (byte) -1 : (byte) 22;
                break;
            case 3734:
                b10 = !language.equals("uk") ? (byte) -1 : BTConstants.NOTIFY_TYPE_XMLY;
                break;
            case 3763:
                b10 = !language.equals("vi") ? (byte) -1 : BTConstants.NOTIFY_TYPE_MEITUAN;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return 9;
            case 1:
                return 26;
            case 2:
                return 22;
            case 3:
                return 7;
            case 4:
                return 12;
            case 5:
                return 18;
            case 6:
                return 16;
            case 7:
                return 6;
            case 8:
                return 19;
            case 9:
                return 24;
            case 10:
                return 10;
            case 11:
                return 17;
            case 12:
                return 3;
            case 13:
                return 4;
            case 14:
                return 21;
            case 15:
                return 25;
            case 16:
                return 15;
            case 17:
                return 11;
            case 18:
                return 13;
            case 19:
                return 8;
            case 20:
                return 23;
            case 21:
                return 5;
            case 22:
                return 14;
            case 23:
                return 27;
            case 24:
                return 20;
            default:
                return 1;
        }
    }

    public static int systemLanguageCode() {
        return codeOf(systemLocale());
    }

    private static Locale systemLocale() {
        try {
            return Resources.getSystem().getConfiguration().getLocales().get(0);
        } catch (Exception unused) {
            return Locale.getDefault();
        }
    }
}
