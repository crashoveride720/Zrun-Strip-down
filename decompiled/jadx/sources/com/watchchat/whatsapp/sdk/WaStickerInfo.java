package com.watchchat.whatsapp.sdk;

import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12132w0;
import com.watchchat.whatsapp.sdk.internal.obfuscated.C12130v0;
import p015ak.C0315s1;

/* JADX INFO: loaded from: classes5.dex */
public final class WaStickerInfo {
    public final boolean animated;
    public final int durationMillis;
    public final int frameCount;
    public final int width = 512;
    public final int height = 512;

    public WaStickerInfo(C12130v0 c12130v0) {
        this.animated = c12130v0.f69149a;
        this.frameCount = c12130v0.f69151c;
        this.durationMillis = c12130v0.f69150b;
    }

    public static WaStickerInfo inspect(byte[] bArr) {
        C12130v0 c12130v0M66569a = AbstractC12132w0.m66569a(bArr);
        if (c12130v0M66569a != null) {
            return new WaStickerInfo(c12130v0M66569a);
        }
        C0315s1.m1252a(WaErrorCode.INVALID_ARGUMENT, "sticker requires valid 512x512 WebP; static <=100 KiB or animated <=500 KiB, frames >=8 ms, cycle <=10 s");
        return null;
    }
}
