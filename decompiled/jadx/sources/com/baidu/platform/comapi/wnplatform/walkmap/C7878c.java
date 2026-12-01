package com.baidu.platform.comapi.wnplatform.walkmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.WinRound;
import com.baidu.mapapi.model.inner.MapBound;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.walknavi.AbstractC7698a;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.model.OverLookingMode;
import com.baidu.platform.comapi.wnplatform.p223p.C7855f;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.walkmap.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7878c extends AbstractC7698a {

    /* JADX INFO: renamed from: a */
    private C7879d f38330a;

    /* JADX INFO: renamed from: b */
    private C7876a f38331b = null;

    /* JADX INFO: renamed from: c */
    private MapView f38332c = null;

    /* JADX INFO: renamed from: d */
    public boolean f38333d = false;

    /* JADX INFO: renamed from: e */
    private boolean f38334e = true;

    /* JADX INFO: renamed from: f */
    private Bitmap f38335f = null;

    /* JADX INFO: renamed from: g */
    private BitmapDescriptor f38336g = null;

    public C7878c() {
        this.f38330a = null;
        this.f38330a = new C7879d();
    }

    /* JADX INFO: renamed from: a */
    public float m42424a(MapBound mapBound, int i10, int i11) {
        Bundle bundle = new Bundle();
        bundle.putInt("left", mapBound.ptLB.getIntX());
        bundle.putInt("bottom", mapBound.ptLB.getIntY());
        bundle.putInt("right", mapBound.ptRT.getIntX());
        bundle.putInt("top", mapBound.ptRT.getIntY());
        C7876a c7876a = this.f38331b;
        if (c7876a != null) {
            return c7876a.m42412a(bundle, i10, i11);
        }
        return 15.0f;
    }

    /* JADX INFO: renamed from: b */
    public void m42435b() {
        C7876a c7876a = this.f38331b;
        if (c7876a != null) {
            c7876a.m42413a();
        }
        if (this.f38332c != null) {
            this.f38332c = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public MapStatus m42437c() {
        MapStatus mapStatusM42439d = C7699b.m41013m().m41117s().m42439d();
        if (mapStatusM42439d == null) {
            return mapStatusM42439d;
        }
        WinRound winRound = mapStatusM42439d.winRound;
        int i10 = winRound.left;
        Math.abs(winRound.bottom + winRound.top);
        WinRound winRound2 = mapStatusM42439d.winRound;
        int i11 = (winRound2.right + winRound2.left) / 2;
        int iAbs = (int) (0.0d - ((((double) Math.abs(winRound2.bottom - winRound2.top)) * 1.5d) / 10.0d));
        WinRound winRound3 = mapStatusM42439d.winRound;
        return new MapStatus.Builder(mapStatusM42439d).targetScreen(new Point(i11, ((winRound3.top + winRound3.bottom) / 2) - iAbs)).build();
    }

    /* JADX INFO: renamed from: d */
    public void m42440d(int i10) {
        C7879d c7879d = this.f38330a;
        if (c7879d == null) {
            return;
        }
        if (i10 == 0) {
            c7879d.m42454a(0);
            this.f38330a.m42454a(1);
            this.f38330a.m42454a(2);
            this.f38330a.m42454a(5);
            this.f38330a.m42454a(6);
            this.f38330a.m42454a(9);
            this.f38330a.m42454a(10);
            return;
        }
        if (i10 != 1) {
            return;
        }
        boolean z10 = C7699b.m41013m().m41117s().f38333d;
        C7879d c7879d2 = this.f38330a;
        if (z10) {
            c7879d2.m42461c(0);
            return;
        }
        c7879d2.m42461c(0);
        this.f38330a.m42461c(1);
        this.f38330a.m42461c(2);
        if (WorkModeConfig.m41893b().m41906j()) {
            this.f38330a.m42454a(5);
        } else if (WorkModeConfig.m41893b().m41901e()) {
            this.f38330a.m42461c(5);
        }
        this.f38330a.m42461c(6);
    }

    /* JADX INFO: renamed from: e */
    public MapView m42441e() {
        MapView mapView = this.f38332c;
        if (mapView == null) {
            return null;
        }
        return mapView;
    }

    /* JADX INFO: renamed from: f */
    public float m42442f() {
        C7879d c7879d = this.f38330a;
        if (c7879d != null) {
            return c7879d.m42458b();
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: g */
    public float m42443g() {
        C7876a c7876a = this.f38331b;
        if (c7876a != null) {
            return c7876a.m42421c();
        }
        return 3.0f;
    }

    /* JADX INFO: renamed from: h */
    public void m42444h() {
        C7876a c7876a = this.f38331b;
        if (c7876a != null) {
            c7876a.m42422d();
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m42445i() {
        return this.f38334e;
    }

    /* JADX INFO: renamed from: j */
    public boolean m42446j() {
        C7879d c7879d = this.f38330a;
        if (c7879d != null) {
            return c7879d.m42462d();
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean m42447k() {
        C7879d c7879d = this.f38330a;
        if (c7879d != null) {
            return c7879d.m42463e();
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public void m42448l() {
        C7879d c7879d = this.f38330a;
        if (c7879d != null) {
            c7879d.m42464f();
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m42449m() {
        C7879d c7879d = this.f38330a;
        if (c7879d != null) {
            return c7879d.m42465g();
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public void m42450n() {
        GeoPoint geoPointM41968n = C7699b.m41013m().m41116r().m41968n();
        MapStatus mapStatusM42439d = C7699b.m41013m().m41117s().m42439d();
        if (mapStatusM42439d != null) {
            MapStatus.Builder builder = new MapStatus.Builder(mapStatusM42439d);
            builder.overlook(LlmConfig.TEMPERATURE_MIN);
            if (geoPointM41968n.getLongitudeE6() == 0.0d || geoPointM41968n.getLatitudeE6() == 0.0d) {
                return;
            }
            builder.target(C7855f.m42315a(geoPointM41968n));
            m42428a(builder.build());
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        m42440d(0);
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        m42440d(0);
        C7879d c7879d = this.f38330a;
        if (c7879d != null) {
            c7879d.m42460c();
            this.f38330a = null;
        }
        C7876a c7876a = this.f38331b;
        if (c7876a != null) {
            c7876a.m42423e();
            this.f38331b = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m42436b(boolean z10) {
        C7879d c7879d = this.f38330a;
        if (c7879d != null) {
            return c7879d.m42456a(z10);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m42427a(Context context, MapView mapView) {
        this.f38332c = mapView;
        C7876a c7876a = this.f38331b;
        if (c7876a == null) {
            this.f38331b = new C7876a(mapView);
        } else {
            c7876a.m42417a(mapView);
        }
        this.f38331b.m42419a(false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m42434a(int[] iArr, int[] iArr2) {
        C7879d c7879d = this.f38330a;
        if (c7879d != null) {
            return c7879d.m42457a(iArr, iArr2);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m42428a(MapStatus mapStatus) {
        C7876a c7876a = this.f38331b;
        if (c7876a != null) {
            c7876a.m42416a(C7855f.m42314a(mapStatus));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42429a(MapStatus mapStatus, int i10) {
        C7876a c7876a = this.f38331b;
        if (c7876a != null) {
            c7876a.m42415a(mapStatus, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42426a(int i10, int i11) {
        C7876a c7876a = this.f38331b;
        if (c7876a != null) {
            c7876a.m42414a(i10, i11);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42432a(boolean z10) {
    }

    /* JADX INFO: renamed from: a */
    public void m42431a(InterfaceC7880e interfaceC7880e) {
        C7876a c7876a = this.f38331b;
        if (c7876a != null) {
            c7876a.m42418a(interfaceC7880e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42425a(float f10) {
        C7879d c7879d = this.f38330a;
        if (c7879d != null) {
            c7879d.m42452a(f10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42430a(OverLookingMode overLookingMode) {
        C7879d c7879d = this.f38330a;
        if (c7879d != null) {
            c7879d.m42453a(overLookingMode);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m42433a(long j10, float f10) {
        C7879d c7879d = this.f38330a;
        if (c7879d != null) {
            return c7879d.m42455a(j10, f10);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m42438c(int i10) {
        C7879d c7879d = this.f38330a;
        if (c7879d != null) {
            c7879d.m42459b(i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public MapStatus m42439d() {
        C7876a c7876a = this.f38331b;
        if (c7876a != null) {
            return c7876a.m42420b();
        }
        return null;
    }
}
