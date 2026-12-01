package com.artillery.wechat.model;

import androidx.annotation.Keep;
import java.util.Arrays;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class WxImageMessage {
    public static final Companion Companion = new Companion(null);
    private final String imageBase64;
    private final byte[] imageData;
    public final String toWxid;

    private WxImageMessage(String str, byte[] bArr, String str2) {
        this.toWxid = str;
        this.imageData = bArr;
        this.imageBase64 = str2;
    }

    @Keep
    public static final WxImageMessage fromBase64(String str, String str2) {
        return Companion.fromBase64(str, str2);
    }

    @Keep
    public static final WxImageMessage fromData(byte[] bArr, String str) {
        return Companion.fromData(bArr, str);
    }

    public final String getImageBase64$WeChat_release() {
        return this.imageBase64;
    }

    public final byte[] getImageData$WeChat_release() {
        return this.imageData;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Keep
        public final WxImageMessage fromBase64(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new WxImageMessage(str2, null, str, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Keep
        public final WxImageMessage fromData(byte[] bArr, String str) {
            bArr.getClass();
            str.getClass();
            return new WxImageMessage(str, Arrays.copyOf(bArr, bArr.length), null, 0 == true ? 1 : 0);
        }

        private Companion() {
        }
    }

    public /* synthetic */ WxImageMessage(String str, byte[] bArr, String str2, C15509j c15509j) {
        this(str, bArr, str2);
    }
}
