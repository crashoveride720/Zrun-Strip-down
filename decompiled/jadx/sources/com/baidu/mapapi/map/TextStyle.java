package com.baidu.mapapi.map;

import android.graphics.Typeface;
import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;

/* JADX INFO: loaded from: classes2.dex */
public class TextStyle {

    /* JADX INFO: renamed from: a */
    private BmTextStyle f19009a;

    public TextStyle() {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f19009a = new BmTextStyle();
        } else {
            C3582i.m15514a("BDMapSDKException: TextStyle must be used in Overlay2.0");
            throw null;
        }
    }

    public BmTextStyle getBmTextStyle() {
        return this.f19009a;
    }

    public void setBorderColor(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f19009a.m40559a(i10);
        }
    }

    public void setBorderWidth(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f19009a.m40560b(i10);
        }
    }

    public void setFontOption(Typeface typeface) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f19009a.m40561c(typeface.getStyle());
        }
    }

    public void setTextColor(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f19009a.m40562d(i10);
        }
    }

    public void setTextSize(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f19009a.m40563e(i10);
        }
    }
}
