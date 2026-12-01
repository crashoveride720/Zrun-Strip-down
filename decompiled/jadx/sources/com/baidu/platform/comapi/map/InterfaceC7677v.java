package com.baidu.platform.comapi.map;

import android.graphics.Point;
import android.view.MotionEvent;
import com.baidu.mapsdkplatform.comapi.map.C4100s;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.v */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7677v {
    /* JADX INFO: renamed from: a */
    void mo16704a();

    /* JADX INFO: renamed from: a */
    void mo16705a(MotionEvent motionEvent);

    /* JADX INFO: renamed from: a */
    void mo16706a(C4100s c4100s);

    /* JADX INFO: renamed from: a */
    void mo16707a(GeoPoint geoPoint);

    /* JADX INFO: renamed from: a */
    void mo16708a(GL10 gl10, C4100s c4100s);

    /* JADX INFO: renamed from: a */
    void mo16709a(boolean z10);

    /* JADX INFO: renamed from: a */
    void mo16710a(boolean z10, int i10);

    /* JADX INFO: renamed from: a */
    boolean mo16711a(Point point, Point point2, C4100s c4100s);

    /* JADX INFO: renamed from: a */
    boolean mo16712a(Point point, C4100s c4100s);

    /* JADX INFO: renamed from: a */
    boolean mo16713a(MotionEvent motionEvent, float f10, float f11, C4100s c4100s);

    /* JADX INFO: renamed from: a */
    boolean mo16714a(BmDrawItem bmDrawItem);

    /* JADX INFO: renamed from: a */
    boolean mo16715a(String str);

    /* JADX INFO: renamed from: b */
    void mo16716b();

    /* JADX INFO: renamed from: b */
    void mo16717b(C4100s c4100s);

    /* JADX INFO: renamed from: b */
    void mo16718b(GeoPoint geoPoint);

    /* JADX INFO: renamed from: b */
    void mo16719b(String str);

    /* JADX INFO: renamed from: b */
    boolean mo16720b(Point point, Point point2, C4100s c4100s);

    /* JADX INFO: renamed from: c */
    void mo16721c();

    /* JADX INFO: renamed from: c */
    void mo16722c(C4100s c4100s);

    /* JADX INFO: renamed from: c */
    void mo16723c(GeoPoint geoPoint);

    /* JADX INFO: renamed from: c */
    boolean mo16724c(Point point, Point point2, C4100s c4100s);

    /* JADX INFO: renamed from: d */
    void mo16725d();

    /* JADX INFO: renamed from: d */
    void mo16726d(GeoPoint geoPoint);

    /* JADX INFO: renamed from: d */
    boolean mo16727d(Point point, Point point2, C4100s c4100s);

    /* JADX INFO: renamed from: e */
    void mo16728e(GeoPoint geoPoint);

    /* JADX INFO: renamed from: f */
    void mo16729f(GeoPoint geoPoint);

    /* JADX INFO: renamed from: g */
    void mo16730g(GeoPoint geoPoint);

    void onFirstMapTileLoaded();
}
