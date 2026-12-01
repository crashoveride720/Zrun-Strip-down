package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.watchchat.whatsapp.sdk.WaTypes;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.Y */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class AbstractC12085Y {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f69063a;

    static {
        int[] iArr = new int[WaTypes.MediaKind.values().length];
        f69063a = iArr;
        try {
            iArr[WaTypes.MediaKind.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f69063a[WaTypes.MediaKind.VOICE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f69063a[WaTypes.MediaKind.AUDIO.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f69063a[WaTypes.MediaKind.VIDEO.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f69063a[WaTypes.MediaKind.FILE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f69063a[WaTypes.MediaKind.STICKER.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
