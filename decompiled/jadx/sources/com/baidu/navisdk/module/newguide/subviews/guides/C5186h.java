package com.baidu.navisdk.module.newguide.subviews.guides;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6900n;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5502b;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.h */
/* JADX INFO: loaded from: classes2.dex */
public class C5186h extends C6900n {

    /* JADX INFO: renamed from: y */
    private ImageView f25264y;

    public C5186h(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c
    /* JADX INFO: renamed from: S */
    public ViewGroup.LayoutParams mo24503S() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c
    /* JADX INFO: renamed from: T */
    public int mo24504T() {
        return C4662R.id.bnav_rg_device_status_container;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6900n, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c
    /* JADX INFO: renamed from: U */
    public int mo24505U() {
        return C4662R.layout.nsdk_layout_rg_device_state_new;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6900n, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c
    /* JADX INFO: renamed from: V */
    public int mo24506V() {
        return C4662R.layout.nsdk_layout_rg_device_state_new;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6900n, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c
    /* JADX INFO: renamed from: W */
    public String mo24507W() {
        return "RGMMDeviceStateViewNew";
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6900n, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c
    /* JADX INFO: renamed from: Z */
    public void mo24508Z() {
        super.mo24508Z();
        this.f25264y = (ImageView) this.f34372k.findViewById(C4662R.id.bnav_rg_smart_traffic_label);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6900n
    /* JADX INFO: renamed from: a */
    public void mo24509a(C5502b c5502b) {
        super.mo24509a(c5502b);
        if (this.f25264y == null || !C4820j.m21710e()) {
            return;
        }
        if (c5502b == null || !c5502b.m26794c()) {
            this.f25264y.setVisibility(8);
        } else {
            this.f25264y.setVisibility(0);
            this.f25264y.setImageResource(c5502b.m26792a());
        }
    }
}
