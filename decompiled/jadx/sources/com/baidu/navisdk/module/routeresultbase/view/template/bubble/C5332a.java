package com.baidu.navisdk.module.routeresultbase.view.template.bubble;

import com.baidu.baidunavis.maplayer.BMItemizedOverlay;
import com.baidu.baidunavis.maplayer.C3584a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.platform.comapi.map.OverlayItem;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.template.bubble.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5332a {

    /* JADX INFO: renamed from: a */
    private BMItemizedOverlay f26031a;

    /* JADX INFO: renamed from: b */
    private C3584a f26032b = C3584a.m15515h();

    /* JADX INFO: renamed from: a */
    public synchronized void m25437a() {
        try {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("DynamicCard111", "removeBubbles");
            }
            BMItemizedOverlay bMItemizedOverlay = this.f26031a;
            if (bMItemizedOverlay != null) {
                bMItemizedOverlay.setOnTapListener(null);
                this.f26031a.removeAll();
                this.f26032b.m15527c(this.f26031a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public OverlayItem m25436a(int i10) {
        BMItemizedOverlay bMItemizedOverlay = this.f26031a;
        if (bMItemizedOverlay == null) {
            return null;
        }
        return bMItemizedOverlay.getItem(i10);
    }
}
