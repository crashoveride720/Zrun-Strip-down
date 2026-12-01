package com.artillery.ctc.uitls;

import android.util.Base64;
import androidx.annotation.Keep;
import java.io.File;
import jo.C15108l;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Base64Utils {
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public Companion() {
        }

        @Keep
        public final byte[] decodeByString(String str) {
            str.getClass();
            byte[] bArrDecode = Base64.decode(str, 2);
            bArrDecode.getClass();
            return bArrDecode;
        }

        @Keep
        public final String encodeToString(File file) {
            file.getClass();
            if (!FileUtils.isFileExists(file)) {
                return "";
            }
            String strEncodeToString = Base64.encodeToString(C15108l.m78117i(file), 2);
            strEncodeToString.getClass();
            return strEncodeToString;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        @Keep
        public final String encodeToString(String str) {
            str.getClass();
            return encodeToString(new File(str));
        }

        @Keep
        public final String encodeToString(byte[] bArr) {
            bArr.getClass();
            String strEncodeToString = Base64.encodeToString(bArr, 2);
            strEncodeToString.getClass();
            return strEncodeToString;
        }
    }
}
