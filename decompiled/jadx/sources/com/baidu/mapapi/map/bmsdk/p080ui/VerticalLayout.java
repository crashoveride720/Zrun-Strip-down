package com.baidu.mapapi.map.bmsdk.p080ui;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.platform.comapi.bmsdk.p173ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p173ui.BmVerticalLayout;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;

/* JADX INFO: loaded from: classes2.dex */
public class VerticalLayout extends GroupUI {

    /* JADX INFO: renamed from: c */
    private BmVerticalLayout f19186c;

    public VerticalLayout() {
        BmVerticalLayout bmVerticalLayout = new BmVerticalLayout();
        this.f19186c = bmVerticalLayout;
        bmVerticalLayout.m40577a(this);
    }

    @Override // com.baidu.mapapi.map.bmsdk.p080ui.GroupUI
    public void addView(BaseUI baseUI) {
        if (baseUI == null) {
            return;
        }
        this.f19186c.m40592a(baseUI.getBmBaseUI());
    }

    @Override // com.baidu.mapapi.map.bmsdk.p080ui.GroupUI, com.baidu.mapapi.map.bmsdk.p080ui.BaseUI
    public BmBaseUI getBmBaseUI() {
        return this.f19186c;
    }

    public void setBackground(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f19186c.m40581a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
    }

    public void setBackgroundColor(int i10) {
        this.f19186c.m40583b(i10);
    }

    public void setClickable(boolean z10) {
        this.f19186c.m40582a(z10);
    }

    public void setGravity(UIGravity uIGravity) {
        this.f19186c.m40587e(uIGravity.getNumber());
    }

    public void setMargin(int i10, int i11, int i12, int i13) {
        this.f19186c.m40580a(i10, i11, i12, i13);
    }

    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f19186c.m40584b(i10, i11, i12, i13);
    }

    public void addView(BaseUI baseUI, int i10) {
        if (baseUI == null) {
            return;
        }
        this.f19186c.m40593a(baseUI.getBmBaseUI(), i10);
    }
}
