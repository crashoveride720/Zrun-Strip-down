package com.baidu.baidunavis.maplayer;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.platform.comapi.map.OverlayItem;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.baidunavis.maplayer.d */
/* JADX INFO: loaded from: classes.dex */
public class C3587d extends OverlayItem {

    /* JADX INFO: renamed from: a */
    private Map<String, Object> f16463a;

    public C3587d(C7505c c7505c, String str, String str2) {
        super(C3591h.m15574a(c7505c), str, str2);
    }

    /* JADX INFO: renamed from: a */
    public Object m15534a(String str) {
        Map<String, Object> map = this.f16463a;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* JADX INFO: renamed from: b */
    public String m15540b() {
        return super.getTitle();
    }

    /* JADX INFO: renamed from: b */
    public void m15541b(int i10) {
        super.setMask(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m15538a(Drawable drawable) {
        super.setMarker(drawable);
    }

    /* JADX INFO: renamed from: a */
    public void m15536a(float f10, float f11) {
        super.setAnchor(f10, f11);
    }

    /* JADX INFO: renamed from: a */
    public void m15537a(int i10) {
        super.setAnchor(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m15539a(Bundle bundle) {
        super.addClickRect(bundle);
    }

    /* JADX INFO: renamed from: a */
    public String m15535a() {
        return super.getSnippet();
    }
}
