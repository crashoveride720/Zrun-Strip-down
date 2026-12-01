package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Text;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;

/* JADX INFO: loaded from: classes3.dex */
public class BmTextMarker extends BmBaseMarker {

    /* JADX INFO: renamed from: w */
    private String f36602w;

    /* JADX INFO: renamed from: x */
    private BmTextStyle f36603x;

    /* JADX INFO: renamed from: y */
    private Text f36604y;

    public BmTextMarker() {
        super(5, nativeCreate());
    }

    private static native long nativeCreate();

    private static native boolean nativeSetStyle(long j10, long j11);

    private static native boolean nativeSetText(long j10, String str);

    /* JADX INFO: renamed from: a */
    public boolean m40532a(BmTextStyle bmTextStyle) {
        this.f36603x = bmTextStyle;
        long j10 = this.nativeInstance;
        return bmTextStyle != null ? nativeSetStyle(j10, bmTextStyle.nativeInstance) : nativeSetStyle(j10, 0L);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40533b(String str) {
        this.f36602w = str;
        return nativeSetText(this.nativeInstance, str);
    }

    /* JADX INFO: renamed from: d */
    public Text m40534d() {
        return this.f36604y;
    }

    /* JADX INFO: renamed from: a */
    public void m40531a(Text text) {
        this.f36604y = text;
    }
}
