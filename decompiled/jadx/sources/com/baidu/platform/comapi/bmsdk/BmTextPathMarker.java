package com.baidu.platform.comapi.bmsdk;

import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;

/* JADX INFO: loaded from: classes3.dex */
public class BmTextPathMarker extends BmDrawItem {

    /* JADX INFO: renamed from: i */
    private String f36605i;

    /* JADX INFO: renamed from: j */
    private BmTextStyle f36606j;

    public BmTextPathMarker() {
        super(6, nativeCreate());
    }

    private static native boolean nativeAddGeoElement(long j10, long j11);

    private static native boolean nativeClearGeoElements(long j10);

    private static native long nativeCreate();

    private static native boolean nativeSetGeoElement(long j10, long j11);

    private static native boolean nativeSetStyle(long j10, long j11);

    private static native boolean nativeSetText(long j10, String str);

    /* JADX INFO: renamed from: a */
    public boolean m40536a(BmTextStyle bmTextStyle) {
        this.f36606j = bmTextStyle;
        long j10 = this.nativeInstance;
        return bmTextStyle != null ? nativeSetStyle(j10, bmTextStyle.nativeInstance) : nativeSetStyle(j10, 0L);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40537a(String str) {
        this.f36605i = str;
        return nativeSetText(this.nativeInstance, str);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40535a(BmGeoElement bmGeoElement) {
        return nativeAddGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }
}
