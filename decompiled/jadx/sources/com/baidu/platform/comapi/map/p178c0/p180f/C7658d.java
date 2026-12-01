package com.baidu.platform.comapi.map.p178c0.p180f;

import android.graphics.Point;
import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.map.C4100s;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.InterfaceC7677v;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.MapViewInterface;
import com.baidu.platform.comapi.map.p177b0.C7644a;
import com.baidu.platform.comapi.map.p177b0.C7647d;
import com.baidu.platform.comapi.map.p178c0.C7649a;
import com.baidu.platform.comapi.map.p178c0.p179e.C7654b;
import com.baidu.platform.comapi.util.C7686a;
import com.baidu.platform.comapi.util.SysOSUtil;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.f.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7658d extends AbstractC7655a {

    /* JADX INFO: renamed from: b */
    private GeoPoint f37064b;

    /* JADX INFO: renamed from: c */
    private int f37065c;

    /* JADX INFO: renamed from: d */
    private float f37066d;

    /* JADX INFO: renamed from: e */
    private Queue<C7649a.c> f37067e;

    /* JADX INFO: renamed from: f */
    private C7649a.c f37068f;

    /* JADX INFO: renamed from: g */
    private C7649a.c f37069g;

    /* JADX INFO: renamed from: h */
    private boolean f37070h;

    /* JADX INFO: renamed from: i */
    private C7654b f37071i;

    /* JADX INFO: renamed from: j */
    private boolean f37072j;

    /* JADX INFO: renamed from: k */
    private double f37073k;

    /* JADX INFO: renamed from: l */
    private boolean f37074l;

    /* JADX INFO: renamed from: m */
    private long f37075m;

    public C7658d(MapController mapController) {
        super(mapController);
        this.f37067e = new LinkedList();
        this.f37070h = false;
        this.f37072j = false;
        this.f37073k = 0.0d;
        this.f37074l = false;
        this.f37075m = 0L;
    }

    /* JADX INFO: renamed from: b */
    private void m40831b(MapStatus mapStatus) {
        C7654b c7654b = this.f37071i;
        double dAbs = Math.abs(new C7649a.c(new C7649a.a(c7654b.f37048b.f37011a, c7654b.f37049c.f37011a), this.f37071i.f37048b).f37015a);
        C7654b c7654b2 = this.f37071i;
        double dAbs2 = Math.abs(new C7649a.c(new C7649a.a(c7654b2.f37048b.f37012b, c7654b2.f37049c.f37012b), this.f37071i.f37048b).f37015a);
        double d10 = this.f37073k;
        if (d10 == 0.0d || d10 * this.f37069g.f37016b >= 0.0d) {
            if (this.f37072j) {
                mapStatus.rotation = (int) ((((double) this.f37065c) + this.f37068f.f37015a) % 360.0d);
            } else {
                double d11 = this.f37069g.f37016b;
                boolean z10 = false;
                boolean z11 = (d11 < 1.0d && dAbs > 60.0d) || (d11 > 1.0d && Math.abs(dAbs - 180.0d) > 60.0d);
                double d12 = this.f37069g.f37016b;
                if ((d12 > 1.0d && dAbs2 > 60.0d) || (d12 < 1.0d && Math.abs(dAbs2 - 180.0d) > 60.0d)) {
                    z10 = true;
                }
                if (z11 || z10) {
                    if (Math.abs(this.f37068f.f37015a) > (MapController.isCompass ? 30 : 10)) {
                        this.f37072j = true;
                        this.f37054a.getGestureMonitor().m40802c();
                        this.f37065c = (int) (((double) this.f37065c) - this.f37068f.f37015a);
                        if (MapController.isCompass) {
                            this.f37074l = true;
                            C7686a.m40963a().m40966a(new C7644a());
                        }
                    }
                }
            }
            this.f37073k = this.f37069g.f37016b;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m40832c(MapStatus mapStatus) {
        float fLog = this.f37066d + ((float) (Math.log(this.f37068f.f37016b) / Math.log(2.0d)));
        mapStatus.level = fLog;
        if (fLog < 4.0f) {
            fLog = 4.0f;
        }
        mapStatus.level = fLog;
        if (fLog > 22.0f) {
            fLog = 22.0f;
        }
        mapStatus.level = fLog;
    }

    /* JADX INFO: renamed from: a */
    public void m40833a(MapStatus mapStatus, C7654b c7654b, Pair<C7649a.d, C7649a.d> pair) {
        double d10;
        if (pair != null) {
            int iM40828a = m40828a();
            C7649a.d dVar = (C7649a.d) pair.first;
            double d11 = dVar.f37018a;
            C7649a.d dVar2 = (C7649a.d) pair.second;
            double d12 = dVar2.f37018a;
            if (d11 * d12 > 0.0d) {
                d10 = 0.0d;
                if (dVar.f37019b * dVar2.f37019b > 0.0d) {
                    m40830a(mapStatus, iM40828a);
                    return;
                }
            } else {
                d10 = 0.0d;
            }
            if (Math.abs(d11 - d12) < 1.0d || Math.abs(((C7649a.d) pair.first).f37019b - ((C7649a.d) pair.second).f37019b) < 1.0d) {
                m40830a(mapStatus, iM40828a);
                return;
            }
            double dAbs = Math.abs(new C7649a.c(new C7649a.a(c7654b.f37048b.f37011a, c7654b.f37049c.f37011a), c7654b.f37048b).f37015a);
            double dAbs2 = Math.abs(new C7649a.c(new C7649a.a(c7654b.f37048b.f37012b, c7654b.f37049c.f37012b), c7654b.f37048b).f37015a);
            double d13 = this.f37073k;
            if (d13 != d10 && d13 * this.f37069g.f37016b < d10) {
                m40830a(mapStatus, iM40828a);
                return;
            }
            C7649a.d dVar3 = (C7649a.d) pair.first;
            double d14 = dVar3.f37018a;
            C7649a.d dVar4 = (C7649a.d) pair.second;
            double d15 = dVar4.f37018a;
            double d16 = (d14 * d14) + (d15 * d15);
            double d17 = dVar3.f37019b;
            double d18 = dVar4.f37019b;
            float fSqrt = ((float) Math.sqrt(d16 + (d17 * d17) + (d18 * d18))) * 2.0f;
            if (fSqrt > (SysOSUtil.getInstance().getDensityDPI() * 100) / 320) {
                mapStatus.hasAnimation = 1;
                mapStatus.animationTime = UIMsg.MSG_MAP_PANO_DATA;
                C7649a.c cVar = null;
                C7649a.c cVar2 = null;
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < this.f37067e.size(); i12++) {
                    C7649a.c cVarPoll = this.f37067e.poll();
                    if (cVarPoll != null) {
                        C7649a.c cVar3 = cVar;
                        if (this.f37067e.isEmpty() && Math.abs(cVarPoll.f37016b - 1.0d) < 0.01d) {
                            m40830a(mapStatus, iM40828a);
                            return;
                        } else if (cVarPoll.f37016b > 1.0d) {
                            i10++;
                            cVar = cVarPoll;
                        } else {
                            i11++;
                            cVar2 = cVarPoll;
                            cVar = cVar3;
                        }
                    }
                }
                C7649a.c cVar4 = i10 >= i11 ? cVar : cVar2;
                if (cVar4 != null && Math.abs(cVar4.f37016b - 1.0d) < 0.01d) {
                    m40830a(mapStatus, iM40828a);
                    return;
                }
                double d19 = cVar4.f37016b;
                boolean z10 = (d19 < 1.0d && dAbs > 60.0d) || (d19 > 1.0d && Math.abs(dAbs - 180.0d) > 60.0d);
                double d20 = cVar4.f37016b;
                boolean z11 = (d20 > 1.0d && dAbs2 > 60.0d) || (d20 < 1.0d && Math.abs(dAbs2 - 180.0d) > 60.0d);
                if (z10 || z11) {
                    if (Math.abs(this.f37068f.f37015a) > (MapController.isCompass ? 30 : 15)) {
                        m40830a(mapStatus, iM40828a);
                        return;
                    }
                }
                this.f37070h = cVar4.f37016b > 1.0d;
                float densityDPI = fSqrt / (800000 / SysOSUtil.getInstance().getDensityDPI());
                float f10 = densityDPI > 2.0f ? 2.0f : densityDPI;
                boolean z12 = this.f37070h;
                float f11 = mapStatus.level;
                if (z12) {
                    mapStatus.level = f11 + f10;
                } else {
                    mapStatus.level = f11 - f10;
                }
                float f12 = mapStatus.level;
                if (f12 < 4.0f) {
                    f12 = 4.0f;
                }
                mapStatus.level = f12;
                if (f12 > 22.0f) {
                    f12 = 22.0f;
                }
                mapStatus.level = f12;
                if (iM40828a != 0) {
                    mapStatus.rotation = (mapStatus.rotation + iM40828a) % 360;
                }
                this.f37054a.setMapStatus(mapStatus);
                this.f37054a.mIsAnimating = true;
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.p178c0.p180f.AbstractC7655a
    /* JADX INFO: renamed from: a */
    public void mo40823a(C7654b c7654b, MotionEvent motionEvent) {
        this.f37071i = c7654b;
        this.f37068f = new C7649a.c(c7654b.f37047a, c7654b.f37049c);
        this.f37069g = new C7649a.c(c7654b.f37048b, c7654b.f37049c);
        List<InterfaceC7677v> listeners = this.f37054a.getListeners();
        if (listeners != null) {
            C4100s mapStatusInner = this.f37054a.getMapStatusInner();
            float x10 = motionEvent.getX(1) - motionEvent.getX(0);
            float y10 = motionEvent.getY(1) - motionEvent.getY(0);
            Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            Point point2 = new Point((int) (motionEvent.getRawX() + x10), (int) (motionEvent.getRawY() + y10));
            for (int i10 = 0; i10 < listeners.size(); i10++) {
                InterfaceC7677v interfaceC7677v = listeners.get(i10);
                if (interfaceC7677v != null && interfaceC7677v.mo16727d(point, point2, mapStatusInner)) {
                    return;
                }
            }
        }
        MapStatus mapStatus = this.f37054a.getMapStatus();
        if (this.f37054a.isEnableZoom()) {
            m40832c(mapStatus);
        }
        if (this.f37054a.is3DGestureEnable() && this.f37054a.getMapControlMode() != MapController.MapControlMode.STREET) {
            m40831b(mapStatus);
        }
        if (mapStatus.overlooking == 0.0d && this.f37054a.isCanTouchMove()) {
            m40829a(mapStatus);
        }
        this.f37054a.setMapStatus(mapStatus);
        if (this.f37054a.isNaviMode() && this.f37054a.getNaviMapViewListener() != null) {
            this.f37054a.getNaviMapViewListener().onAction(520, null);
        }
        this.f37054a.mapStatusChangeStart();
        if (this.f37067e.size() >= 10) {
            this.f37067e.poll();
        }
        this.f37067e.offer(this.f37069g);
        C7686a.m40963a().m40966a(new C7647d());
        this.f37075m = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    private void m40829a(MapStatus mapStatus) {
        MapViewInterface mapView;
        C7649a.b bVarM40786a;
        com.baidu.platform.comapi.basestruct.Point pixels;
        C7649a.b bVarM40786a2;
        com.baidu.platform.comapi.basestruct.Point pixels2;
        if (this.f37064b != null) {
            if (Math.abs(this.f37069g.f37017c.f37018a) > 0.0d || Math.abs(this.f37069g.f37017c.f37019b) > 0.0d) {
                C7649a.b bVarM40786a3 = this.f37071i.f37047a.m40786a();
                C7649a.b bVarM40786a4 = this.f37071i.f37049c.m40786a();
                double d10 = bVarM40786a4.f37013a - bVarM40786a3.f37013a;
                double d11 = bVarM40786a4.f37014b - bVarM40786a3.f37014b;
                double dSqrt = Math.sqrt((d10 * d10) + (d11 * d11));
                if ((!MapController.isCompass || dSqrt >= 100.0d) && (mapView = this.f37054a.getMapView()) != null) {
                    if (!MapController.isCompass && !this.f37074l) {
                        MapController mapController = this.f37054a;
                        if (mapController != null && mapController.getPointGesturesCenter() != null) {
                            Point pointGesturesCenter = this.f37054a.getPointGesturesCenter();
                            if (pointGesturesCenter == null) {
                                return;
                            }
                            this.f37064b = mapView.getProjection().fromPixels(pointGesturesCenter.x, pointGesturesCenter.y);
                            bVarM40786a2 = new C7649a.b(pointGesturesCenter.x, pointGesturesCenter.y);
                        } else {
                            MapController mapController2 = this.f37054a;
                            if (mapController2 != null && mapController2.getLatLngGesturesCenter() != null) {
                                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f37054a.getLatLngGesturesCenter());
                                if (geoPointLl2mc == null || (pixels2 = this.f37054a.getMapView().getProjection().toPixels(geoPointLl2mc, null)) == null) {
                                    return;
                                }
                                Point point = new Point(pixels2.getIntX(), pixels2.getIntY());
                                this.f37064b = geoPointLl2mc;
                                bVarM40786a2 = new C7649a.b(point.x, point.y);
                            } else {
                                bVarM40786a2 = this.f37071i.f37049c.m40786a();
                            }
                        }
                        if (bVarM40786a2 == null) {
                            return;
                        }
                        mapStatus.centerPtX = this.f37064b.getLongitude();
                        mapStatus.centerPtY = this.f37064b.getLatitude();
                        mapStatus.xOffset = (float) (bVarM40786a2.f37013a - ((double) ((mapStatus.winRound.left + (this.f37054a.getScreenWidth() / 2)) + mapStatus.xScreenOffset)));
                        mapStatus.yOffset = ((float) (bVarM40786a2.f37014b - ((double) ((mapStatus.winRound.top + (this.f37054a.getScreenHeight() / 2)) + mapStatus.yScreenOffset)))) * (-1.0f);
                        return;
                    }
                    this.f37074l = false;
                    C7686a.m40963a().m40966a(new C7644a());
                    MapController mapController3 = this.f37054a;
                    if (mapController3 != null && mapController3.getPointGesturesCenter() != null) {
                        Point pointGesturesCenter2 = this.f37054a.getPointGesturesCenter();
                        if (pointGesturesCenter2 == null) {
                            return;
                        } else {
                            bVarM40786a = new C7649a.b(pointGesturesCenter2.x, pointGesturesCenter2.y);
                        }
                    } else {
                        MapController mapController4 = this.f37054a;
                        if (mapController4 != null && mapController4.getLatLngGesturesCenter() != null) {
                            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f37054a.getLatLngGesturesCenter());
                            if (geoPointLl2mc2 == null || (pixels = this.f37054a.getMapView().getProjection().toPixels(geoPointLl2mc2, null)) == null) {
                                return;
                            }
                            Point point2 = new Point(pixels.getIntX(), pixels.getIntY());
                            this.f37064b = geoPointLl2mc2;
                            bVarM40786a = new C7649a.b(point2.x, point2.y);
                        } else {
                            bVarM40786a = this.f37071i.f37049c.m40786a();
                        }
                    }
                    if (bVarM40786a == null) {
                        return;
                    }
                    this.f37064b = mapView.getProjection().fromPixels((int) bVarM40786a.f37013a, (int) bVarM40786a.f37014b);
                }
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.p178c0.p180f.AbstractC7655a
    /* JADX INFO: renamed from: a */
    public void mo40822a(C7654b c7654b, Pair<C7649a.d, C7649a.d> pair) {
        double d10;
        double latitude;
        MapViewInterface mapView = this.f37054a.getMapView();
        if (mapView == null) {
            return;
        }
        MapStatus mapStatus = this.f37054a.getMapStatus();
        int x10 = (int) c7654b.f37050d.getX();
        int y10 = (int) c7654b.f37050d.getY();
        if (x10 < 0) {
            x10 = 0;
        }
        if (y10 < 0) {
            y10 = 0;
        }
        GeoPoint geoPointFromPixels = mapView.getProjection().fromPixels((int) ((this.f37054a.getScreenWidth() / 2) + mapStatus.winRound.left + mapStatus.xScreenOffset), (int) ((this.f37054a.getScreenHeight() / 2) + mapStatus.winRound.top + mapStatus.yScreenOffset));
        if (geoPointFromPixels != null) {
            double longitude = geoPointFromPixels.getLongitude();
            latitude = geoPointFromPixels.getLatitude();
            d10 = longitude;
        } else {
            d10 = 0.0d;
            latitude = 0.0d;
        }
        this.f37054a.MapMsgProc(5, 1, (y10 << 16) | x10, 0, 0, d10, latitude, 0.0d, 0.0d);
        this.f37054a.getGestureMonitor().m40803c(this.f37054a.getZoomLevel());
        if (System.currentTimeMillis() - this.f37075m <= 100) {
            MapController mapController = this.f37054a;
            if (mapController.mIsInertialAnimation && mapController.isEnableZoom()) {
                m40833a(this.f37054a.getMapStatus(), c7654b, pair);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private int m40828a() {
        if (!this.f37072j) {
            return 0;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(this.f37067e);
        if (linkedList.size() < 2) {
            return 0;
        }
        int i10 = (int) (((C7649a.c) linkedList.get(linkedList.size() - 2)).f37015a * 8.0d);
        if (i10 >= 180) {
            return 179;
        }
        if (i10 <= -180) {
            return -179;
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    private void m40830a(MapStatus mapStatus, int i10) {
        if (i10 != 0) {
            mapStatus.rotation = (mapStatus.rotation + i10) % 360;
            this.f37054a.setMapStatusWithAnimation(mapStatus, UIMsg.MSG_MAP_PANO_DATA);
        }
    }

    @Override // com.baidu.platform.comapi.map.p178c0.p180f.AbstractC7655a
    /* JADX INFO: renamed from: a */
    public void mo40821a(C7654b c7654b) {
        MapViewInterface mapView = this.f37054a.getMapView();
        if (mapView == null) {
            return;
        }
        MapStatus mapStatus = this.f37054a.getMapStatus();
        C7649a.b bVarM40786a = c7654b.f37047a.m40786a();
        this.f37064b = mapView.getProjection().fromPixels((int) bVarM40786a.f37013a, (int) bVarM40786a.f37014b);
        this.f37066d = this.f37054a.getZoomLevel();
        this.f37065c = mapStatus.rotation;
        this.f37073k = 0.0d;
    }
}
