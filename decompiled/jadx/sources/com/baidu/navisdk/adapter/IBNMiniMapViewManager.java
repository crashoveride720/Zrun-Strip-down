package com.baidu.navisdk.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public interface IBNMiniMapViewManager {

    public interface IRouteClickedListener {
        void routeClicked(int i10);
    }

    public enum MapDIYImageTypeEnum {
        CarLogo(0),
        StartPoint(1),
        EndPoint(2),
        WayPoint(3);

        private int type;

        MapDIYImageTypeEnum(int i10) {
            this.type = i10;
        }

        public int getType() {
            return this.type;
        }

        public void setType(int i10) {
            this.type = i10;
        }
    }

    public enum MapElementTypeEnum {
        Undefined(0),
        Camera(1),
        EnterRoad(2),
        Jam(3),
        Route(4),
        TrafficSign(5),
        Ugc(6),
        Guide(7),
        RouteDesc(8),
        DestNode(9),
        NoCondition(10),
        TrafficLight(11),
        RouteOld(12),
        RouteConditionForecast(13),
        Construction(14),
        RouteExplain(15),
        AnpRoute(16),
        POIMark(17);

        private int type;

        MapElementTypeEnum(int i10) {
            this.type = i10;
        }

        public int getType() {
            return this.type;
        }

        public void setType(int i10) {
            this.type = i10;
        }
    }

    public interface NaviMode {
        public static final int CRUISE = 3;
        public static final int FINISH = 4;
        public static final int NORMAL = 1;
        public static final int ROUTE = 5;
        public static final int SLIGHT = 2;
    }

    void fullView(boolean z10);

    boolean getAuthResult();

    Bitmap getMapViewBitmap();

    void offset(long j10, long j11);

    View onCreate(Context context);

    void onDestroy();

    void onPause();

    void onResume();

    void openBackgroundDrawNavi(boolean z10);

    boolean setDIYImageToMap(Bitmap bitmap, MapDIYImageTypeEnum mapDIYImageTypeEnum);

    void setFullViewMarginSize(int i10, int i11, int i12, int i13);

    void setMapDpiScale(float f10);

    void setMapElementShow(boolean z10, ArrayList<MapElementTypeEnum> arrayList);

    void setNaviMode(int i10);

    void setNightMode(boolean z10);

    void setRouteClickedListener(IRouteClickedListener iRouteClickedListener);

    void touchAble(boolean z10);
}
