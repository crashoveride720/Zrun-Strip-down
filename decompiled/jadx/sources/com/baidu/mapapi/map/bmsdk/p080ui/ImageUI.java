package com.baidu.mapapi.map.bmsdk.p080ui;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.platform.comapi.bmsdk.p173ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p173ui.BmImageUI;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;

/* JADX INFO: loaded from: classes2.dex */
public class ImageUI extends BaseUI {

    /* JADX INFO: renamed from: c */
    private BmImageUI f19177c;

    public ImageUI() {
        BmImageUI bmImageUI = new BmImageUI();
        this.f19177c = bmImageUI;
        bmImageUI.m40577a(this);
    }

    @Override // com.baidu.mapapi.map.bmsdk.p080ui.BaseUI
    public BmBaseUI getBmBaseUI() {
        return this.f19177c;
    }

    public void setClickable(boolean z10) {
        this.f19177c.m40582a(z10);
    }

    public void setColor(int i10) {
        this.f19177c.m40596j(i10);
    }

    public void setDrawableResource(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f19177c.m40594b(new BmBitmapResource(bitmapDescriptor.getBitmap()));
    }

    public void setHeight(int i10) {
        this.f19177c.m40588f(i10);
    }

    public void setMargin(int i10, int i11, int i12, int i13) {
        this.f19177c.m40580a(i10, i11, i12, i13);
    }

    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f19177c.m40584b(i10, i11, i12, i13);
    }

    public void setWidth(int i10) {
        this.f19177c.m40591i(i10);
    }
}
