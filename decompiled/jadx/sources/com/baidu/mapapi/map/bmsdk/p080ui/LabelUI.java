package com.baidu.mapapi.map.bmsdk.p080ui;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.TextStyle;
import com.baidu.platform.comapi.bmsdk.p173ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p173ui.BmLabelUI;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;

/* JADX INFO: loaded from: classes2.dex */
public class LabelUI extends BaseUI {

    /* JADX INFO: renamed from: c */
    private BmLabelUI f19178c;

    /* JADX INFO: renamed from: d */
    private TextStyle f19179d;

    public LabelUI() {
        BmLabelUI bmLabelUI = new BmLabelUI();
        this.f19178c = bmLabelUI;
        bmLabelUI.m40577a(this);
    }

    @Override // com.baidu.mapapi.map.bmsdk.p080ui.BaseUI
    public BmBaseUI getBmBaseUI() {
        return this.f19178c;
    }

    public TextStyle getStyle() {
        return this.f19179d;
    }

    public String getText() {
        return this.f19178c.m40598b();
    }

    public void setBackground(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f19178c.m40581a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
    }

    public void setBackgroundColor(int i10) {
        this.f19178c.m40583b(i10);
    }

    public void setClickable(boolean z10) {
        this.f19178c.m40582a(z10);
    }

    public void setGravity(UIGravity uIGravity) {
        this.f19178c.m40587e(uIGravity.getNumber());
    }

    public void setHeight(int i10) {
        this.f19178c.m40588f(i10);
    }

    public void setMargin(int i10, int i11, int i12, int i13) {
        this.f19178c.m40580a(i10, i11, i12, i13);
    }

    public void setMaxLines(int i10) {
        this.f19178c.m40600j(i10);
    }

    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f19178c.m40584b(i10, i11, i12, i13);
    }

    public void setText(String str) {
        this.f19178c.m40599b(str);
    }

    public void setTextStyle(TextStyle textStyle) {
        if (textStyle != null) {
            this.f19179d = textStyle;
            this.f19178c.m40597a(textStyle.getBmTextStyle());
        }
    }

    public void setWidth(int i10) {
        this.f19178c.m40591i(i10);
    }
}
