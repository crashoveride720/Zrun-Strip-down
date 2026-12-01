package com.baidu.platform.comapi.wnplatform.walkmap;

import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.model.OverLookingMode;
import com.baidu.platform.comjni.bikenavi.JNINaviMap;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.walkmap.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7879d {

    /* JADX INFO: renamed from: a */
    private JNINaviMap f38337a;

    public C7879d() {
        this.f38337a = null;
        this.f38337a = new JNINaviMap();
    }

    /* JADX INFO: renamed from: a */
    public boolean m42455a(long j10, float f10) {
        boolean zInitExtMap = this.f38337a.initExtMap(m42451a(), j10);
        if (zInitExtMap) {
            this.f38337a.setExtDefaultLevel(m42451a(), f10);
            this.f38337a.setExtDefaultOverlooking(m42451a(), LlmConfig.TEMPERATURE_MIN);
            this.f38337a.setExtRotateMode(m42451a(), 0);
        }
        return zInitExtMap;
    }

    /* JADX INFO: renamed from: b */
    public float m42458b() {
        return this.f38337a.getRouteDirection(m42451a());
    }

    /* JADX INFO: renamed from: c */
    public boolean m42461c(int i10) {
        return this.f38337a.showLayer(m42451a(), i10, true);
    }

    /* JADX INFO: renamed from: d */
    public boolean m42462d() {
        return this.f38337a.resetBackgroundColor(m42451a());
    }

    /* JADX INFO: renamed from: e */
    public boolean m42463e() {
        return this.f38337a.resetMapStatusLimits(m42451a());
    }

    /* JADX INFO: renamed from: f */
    public void m42464f() {
        this.f38337a.uninitExtMap(m42451a());
    }

    /* JADX INFO: renamed from: g */
    public boolean m42465g() {
        return this.f38337a.updataBaseLayers(m42451a());
    }

    /* JADX INFO: renamed from: b */
    public void m42459b(int i10) {
        this.f38337a.setExtRotateMode(m42451a(), i10);
    }

    /* JADX INFO: renamed from: c */
    public void m42460c() {
        this.f38337a = null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m42456a(boolean z10) {
        return this.f38337a.showBaseLayers(m42451a(), z10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m42457a(int[] iArr, int[] iArr2) {
        return this.f38337a.convertScrPt2GeoPoint(m42451a(), iArr, iArr2);
    }

    /* JADX INFO: renamed from: a */
    public void m42452a(float f10) {
        this.f38337a.setExtDefaultLevel(m42451a(), f10);
    }

    /* JADX INFO: renamed from: a */
    public void m42453a(OverLookingMode overLookingMode) {
        this.f38337a.setExtDefaultOverlooking(m42451a(), overLookingMode.getValue());
    }

    /* JADX INFO: renamed from: a */
    public boolean m42454a(int i10) {
        return this.f38337a.showLayer(m42451a(), i10, false);
    }

    /* JADX INFO: renamed from: a */
    private long m42451a() {
        return C7699b.m41013m().m41103h().m41159d();
    }
}
