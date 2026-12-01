package com.artillery.wechat.model;

import androidx.annotation.Keep;
import java.util.Arrays;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class WxVoiceMessage {
    public static final Companion Companion = new Companion(null);
    public final String toWxid;
    public final String voiceBase64;
    public final byte[] voiceData;
    public final long voiceDuration;
    public final String voiceUrl;

    private WxVoiceMessage(String str, long j10, String str2, byte[] bArr, String str3) {
        this.toWxid = str;
        this.voiceDuration = j10;
        this.voiceBase64 = str2;
        this.voiceData = bArr;
        this.voiceUrl = str3;
    }

    @Keep
    public static final WxVoiceMessage fromBase64(String str, long j10, String str2) {
        return Companion.fromBase64(str, j10, str2);
    }

    @Keep
    public static final WxVoiceMessage fromData(byte[] bArr, long j10, String str) {
        return Companion.fromData(bArr, j10, str);
    }

    @Keep
    public static final WxVoiceMessage fromUrl(String str, long j10, String str2) {
        return Companion.fromUrl(str, j10, str2);
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        @Keep
        public final WxVoiceMessage fromBase64(String str, long j10, String str2) {
            str.getClass();
            str2.getClass();
            return new WxVoiceMessage(str2, j10, str, null, null, null);
        }

        @Keep
        public final WxVoiceMessage fromData(byte[] bArr, long j10, String str) {
            bArr.getClass();
            str.getClass();
            return new WxVoiceMessage(str, j10, null, Arrays.copyOf(bArr, bArr.length), null, null);
        }

        @Keep
        public final WxVoiceMessage fromUrl(String str, long j10, String str2) {
            str.getClass();
            str2.getClass();
            return new WxVoiceMessage(str2, j10, null, null, str, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ WxVoiceMessage(String str, long j10, String str2, byte[] bArr, String str3, C15509j c15509j) {
        this(str, j10, str2, bArr, str3);
    }
}
