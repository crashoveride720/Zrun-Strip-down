package com.baidu.navisdk.adapter;

import android.content.Context;
import android.view.ViewGroup;
import com.baidu.navisdk.adapter.struct.BNSearchPoi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface IBNRouteResultManager {

    public interface ICalcRouteByViaListener {
        void onFailed(int i10);

        void onStart();

        void onSuccess();
    }

    public interface IRouteClickedListener {
        void routeClicked(int i10);
    }

    public interface IThroughNodeClickedListener {
        void onThroughNodeClicked(int i10, BNRoutePlanNode bNRoutePlanNode);
    }

    public interface NearbySearchKeyword {
        public static final String Bank = "银行";
        public static final String Charging_Station = "充电站";
        public static final String Gas_Station = "加油站";
        public static final String Hotel = "酒店";
        public static final String Park = "停车场";
        public static final String Restaurant = "餐饮";
        public static final String Service = "服务区";
        public static final String Spots = "景点";
        public static final String Toilet = "厕所";
    }

    public interface PoiSearchListener {
        void onFailed();

        void onStart();

        void onSuccess(List<BNSearchPoi> list);
    }

    void addYellowTipsToContainer(ViewGroup viewGroup);

    void fullView();

    void fullViewByNode(List<BNRoutePlanNode> list);

    void handleCheckpointClick(boolean z10);

    void handleCityClick(boolean z10);

    void handleRouteClick(boolean z10);

    void handleServiceClick(boolean z10);

    void handleWeatherClick(boolean z10);

    boolean isLongDistance();

    void onCreate(Context context);

    void onDestroy();

    void onPause();

    void onResume();

    void poiSearch(ArrayList<String> arrayList, PoiSearchListener poiSearchListener);

    void removeYellowTipsFromContainer();

    void selectRoute(int i10);

    void setCalcRouteByViaListener(ICalcRouteByViaListener iCalcRouteByViaListener);

    void setOnThroughNodeClickListener(IThroughNodeClickedListener iThroughNodeClickedListener);

    void setRouteClickedListener(IRouteClickedListener iRouteClickedListener);

    void showTruckLimitIcon(boolean z10);

    boolean startNavi();
}
