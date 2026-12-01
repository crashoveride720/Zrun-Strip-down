package com.baidu.navisdk.adapter;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.view.KeyEvent;
import android.view.View;
import com.baidu.navisdk.adapter.struct.BNGuideConfig;
import com.baidu.navisdk.adapter.struct.BNRoutePlanInfo;
import com.baidu.navisdk.adapter.struct.BNSearchPoi;
import com.baidu.navisdk.adapter.struct.BNaviResultInfo;
import com.baidu.navisdk.adapter.struct.RoadEventItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface IBNRouteGuideManager {

    public interface ChangeRouteListener {
        void onFail();

        void onSuccess();
    }

    public interface ISearchPoiListener {
        void onSearchExit();

        void onSearchFailed();

        void onSearchSuccess(List<BNSearchPoi> list);
    }

    public static abstract class NaviAddViewCallback {
        public abstract View getAddedView();

        public int getViewHeight() {
            return 0;
        }
    }

    public interface RefreshRouteListener {
        void onFail();

        void onNoNewRoute();

        void onRefreshTimeout();

        void onSuccess();
    }

    public interface RoutePlanCallbackListener {
        public static final int TYPE_ADD_VIA = 1;
        public static final int TYPE_CHANGE_END_NODE = 10;
        public static final int TYPE_DELETE_VIA = 6;

        void onFail(int i10, BNRoutePlanInfo bNRoutePlanInfo);

        void onStart();

        void onSuccess(int i10, BNRoutePlanInfo bNRoutePlanInfo);
    }

    void addViaNodes(List<BNRoutePlanNode> list);

    void changeRouteByMainSideBridge(int i10, ChangeRouteListener changeRouteListener);

    void continueNavi();

    void deleteViaNodes();

    void forceQuitNaviWithoutDialog();

    void fullView(boolean z10);

    List<RoadEventItem> getForwardRoadEvent();

    int getMainSideBridgeType();

    BNaviResultInfo getNaviResultInfo();

    String getNextGuideText();

    void minimize();

    void onActivityResult(int i10, int i11, Intent intent);

    void onBackPressed(boolean z10);

    void onBackPressed(boolean z10, boolean z11);

    void onBackground();

    void onConfigurationChanged(Configuration configuration);

    View onCreate(Activity activity, BNGuideConfig bNGuideConfig);

    void onDestroy(boolean z10);

    void onForeground();

    boolean onKeyDown(int i10, KeyEvent keyEvent);

    void onPause();

    void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr);

    void onResume();

    void onStart();

    void onStop();

    void pauseRouteGuide();

    void reCalcRouteWithPrefer(int i10);

    void refreshRoute(RefreshRouteListener refreshRouteListener);

    void removeNaviListener(IBNaviListener iBNaviListener);

    boolean resetEndNodeInNavi(BNRoutePlanNode bNRoutePlanNode);

    boolean resetEndNodeInNavi(BNRoutePlanNode bNRoutePlanNode, boolean z10);

    void resumeRouteGuide();

    boolean routeSearchPoi(String str, ArrayList<String> arrayList, ISearchPoiListener iSearchPoiListener);

    void selectRoute(int i10);

    void setNaviListener(IBNaviListener iBNaviListener);

    void setNaviViewListener(IBNaviViewListener iBNaviViewListener);

    void setRoutePlanCallback(RoutePlanCallbackListener routePlanCallbackListener);

    void stopNavi();
}
