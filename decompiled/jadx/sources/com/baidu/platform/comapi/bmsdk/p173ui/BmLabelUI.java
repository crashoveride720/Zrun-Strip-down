package com.baidu.platform.comapi.bmsdk.p173ui;

import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;

/* JADX INFO: loaded from: classes3.dex */
public class BmLabelUI extends BmBaseUI {

    /* JADX INFO: renamed from: g */
    private String f36674g;

    /* JADX INFO: renamed from: h */
    private BmTextStyle f36675h;

    public BmLabelUI() {
        super(33, nativeCreate());
        this.f36674g = "";
    }

    private static native long nativeCreate();

    private static native boolean nativeSetMaxLines(long j10, int i10);

    private static native boolean nativeSetMinLines(long j10, int i10);

    private static native boolean nativeSetStyle(long j10, long j11);

    private static native boolean nativeSetText(long j10, String str);

    /* JADX INFO: renamed from: a */
    public boolean m40597a(BmTextStyle bmTextStyle) {
        this.f36675h = bmTextStyle;
        long j10 = this.nativeInstance;
        return bmTextStyle != null ? nativeSetStyle(j10, bmTextStyle.getNativeInstance()) : nativeSetStyle(j10, 0L);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40599b(String str) {
        this.f36674g = str;
        return nativeSetText(this.nativeInstance, str);
    }

    /* JADX INFO: renamed from: j */
    public boolean m40600j(int i10) {
        if (i10 <= 0) {
            return false;
        }
        return nativeSetMaxLines(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: b */
    public String m40598b() {
        return this.f36674g;
    }
}
