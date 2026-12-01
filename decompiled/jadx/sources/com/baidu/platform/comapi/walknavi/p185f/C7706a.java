package com.baidu.platform.comapi.walknavi.p185f;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.f.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7706a extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private static final String f37385a = "com.baidu.platform.comapi.walknavi.f.a";

    /* JADX INFO: renamed from: b */
    private Context f37386b;

    /* JADX INFO: renamed from: c */
    C7707b f37387c;

    /* JADX INFO: renamed from: d */
    MapTextureView f37388d;

    public C7706a(Context context) {
        super(context);
        this.f37387c = null;
        this.f37386b = context;
        m41162a();
    }

    /* JADX INFO: renamed from: a */
    public void m41163a(MapTextureView mapTextureView) {
        addView(mapTextureView, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: b */
    public void m41164b() {
        MapController controller;
        MapTextureView mapTextureView = this.f37388d;
        if (mapTextureView == null || (controller = mapTextureView.getController()) == null) {
            return;
        }
        controller.onPause();
    }

    /* JADX INFO: renamed from: c */
    public void m41165c() {
        MapController controller;
        MapTextureView mapTextureView = this.f37388d;
        if (mapTextureView == null || (controller = mapTextureView.getController()) == null) {
            return;
        }
        controller.onResume();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        AppBaseMap baseMap;
        super.onAttachedToWindow();
        try {
            C7707b c7707b = new C7707b(this.f37386b);
            this.f37387c = c7707b;
            MapTextureView mapTextureViewM41166a = c7707b.m41166a();
            this.f37388d = mapTextureViewM41166a;
            mapTextureViewM41166a.setFPS(15);
            MapController controller = this.f37388d.getController();
            if (this.f37388d == null || controller == null || (baseMap = controller.getBaseMap()) == null) {
                return;
            }
            C7699b.m41013m().m41071a(baseMap.GetId());
            m41163a(this.f37388d);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C7707b c7707b = this.f37387c;
        if (c7707b != null) {
            c7707b.m41167b();
        }
        C7699b.m41013m().m41105h0();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    /* JADX INFO: renamed from: a */
    private void m41162a() {
    }
}
