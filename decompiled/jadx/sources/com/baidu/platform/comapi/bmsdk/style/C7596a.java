package com.baidu.platform.comapi.bmsdk.style;

/* JADX INFO: renamed from: com.baidu.platform.comapi.bmsdk.style.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7596a {
    /* JADX INFO: renamed from: a */
    public static int m40571a(int i10) {
        int i11 = ((-16777216) & i10) >> 24;
        int i12 = (65280 & i10) >> 8;
        return ((i10 & 255) << 16) | (i11 << 24) | (i12 << 8) | ((16711680 & i10) >> 16);
    }
}
