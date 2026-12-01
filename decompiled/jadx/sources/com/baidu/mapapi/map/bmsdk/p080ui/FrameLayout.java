package com.baidu.mapapi.map.bmsdk.p080ui;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.Overlay;
import com.baidu.platform.comapi.bmsdk.p173ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p173ui.BmFrameLayout;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;

/* JADX INFO: loaded from: classes2.dex */
public class FrameLayout extends GroupUI {

    /* JADX INFO: renamed from: c */
    private BmFrameLayout f19175c;

    public FrameLayout() {
        BmFrameLayout bmFrameLayout = new BmFrameLayout();
        this.f19175c = bmFrameLayout;
        bmFrameLayout.m40577a(this);
    }

    @Override // com.baidu.mapapi.map.bmsdk.p080ui.GroupUI
    public void addView(BaseUI baseUI) {
        if (baseUI == null) {
            return;
        }
        this.f19175c.m40592a(baseUI.getBmBaseUI());
    }

    @Override // com.baidu.mapapi.map.bmsdk.p080ui.GroupUI, com.baidu.mapapi.map.bmsdk.p080ui.BaseUI
    public BmBaseUI getBmBaseUI() {
        return this.f19175c;
    }

    public void setBackground(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f19175c.m40581a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
    }

    public void setBackgroundColor(int i10) {
        this.f19175c.m40583b(i10);
    }

    public void setClickable(boolean z10) {
        this.f19175c.m40582a(z10);
    }

    public void setGravity(int i10) {
        this.f19175c.m40587e(i10);
    }

    public void setMargin(int i10, int i11, int i12, int i13) {
        this.f19175c.m40580a(i10, i11, i12, i13);
    }

    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f19175c.m40584b(i10, i11, i12, i13);
    }

    public void updateAddView(BaseUI baseUI, Overlay overlay) {
        if (baseUI == null || overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f19175c.m40592a(baseUI.getBmBaseUI());
        overlay.getBmLayer().m40484b();
    }

    public void updateBackground(BitmapDescriptor bitmapDescriptor, Overlay overlay) {
        if (bitmapDescriptor == null || overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f19175c.m40581a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
        overlay.getBmLayer().m40484b();
    }

    public void updateBackgroundColor(int i10, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f19175c.m40583b(i10);
        overlay.getBmLayer().m40484b();
    }

    public void updateClickable(boolean z10, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f19175c.m40582a(z10);
        overlay.getBmLayer().m40484b();
    }

    public void updateGravity(int i10, Overlay overlay) {
        if (overlay == null || overlay.getBmLayer() == null) {
            return;
        }
        this.f19175c.m40587e(i10);
        overlay.getBmLayer().m40484b();
    }
}
