package com.baidu.navisdk.comapi.mapcontrol;

import android.os.Bundle;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class BNDynamicOverlay {
    private static final String TAG = "BNDynamicMap";
    private ViewOnKeyListenerC7547l mMapController;
    private final List<OnClickListener> mOnClickedListenerList = new CopyOnWriteArrayList();

    public interface ExtraType {
        public static final int Car = 1;
        public static final int EndNode = 4;
        public static final int Route = 5;
        public static final int StartNode = 2;
        public static final int ViaNode = 3;
    }

    public interface Key {
        public static final int ACE_CUR_STALL_BUBBLE = 972;
        public static final int ACE_RECOMMEND_STALL_BUBBLE = 900;
        public static final int ACE_REC_PARK_LAYER = 974;
        public static final int DEST_RECOMMEND_NAVI_TIP = 10023;
        public static final int DEST_RECOMMEND_POI = 10022;
        public static final int DEST_REC_LAYER = 989;
        public static final int J_POI_LAYER = 981;
        public static final int MOSS_TIP_BUBBLE = 991;
        public static final int NAVI_MAY_STOP_BUBBLE_LAYER = 985;
        public static final int NEW_ENG_CHARGE_MAP_LAYER = 988;
        public static final int NE_APPROACH_BUBBLE = 100;
        public static final int NE_CHARGE_DRAW_LINE = 982;
        public static final int NE_CHARGING_END_BUBBLE = 997;
        public static final int NE_CHARGING_STATION = 996;
        public static final int NE_CHARGING_STATION_TALOS = 5001;
        public static final int NE_LIGHT_CIRCLE = 984;
        public static final int PANORAMA_TRANSHIP_LAYER = 965;
        public static final int ROUTE_ACE_BUBBLE = 978;
        public static final int ROUTE_AROUND_NE_CS_BUBBLE = 994;
        public static final int ROUTE_END_ICON = 101;
        public static final int ROUTE_END_NAME = 990;
        public static final int ROUTE_EXPLAIN = 999;
        public static final int ROUTE_EXPLAIN_BUBBLE = 992;
        public static final int ROUTE_EXPLAIN_TRAFFIC_BUBBLE = 998;
        public static final int ROUTE_TRIP_NAVI_TIP = 993;
        public static final int RR_DEST_REC_TALOS = 5002;
        public static final int SERVICE_AREA = 1005;
        public static final int SERVICE_AREA_ADD_VIA = 986;
    }

    public interface OnClickListener {
        void onClicked(int i10, int i11, String str, MapItem mapItem);
    }

    public interface Type {
        public static final int All = 1;

        /* JADX INFO: renamed from: No */
        public static final int f21813No = 0;
        public static final int Route = 2;
        public static final int Whitelist = 3;
    }

    public void addClickedListener(OnClickListener onClickListener) {
        if (this.mOnClickedListenerList.contains(onClickListener)) {
            return;
        }
        this.mOnClickedListenerList.add(onClickListener);
    }

    public void cancelFocusAll(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "cancelFocusAll --> key:" + i10);
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40034a(i10, 0, (long[]) null);
    }

    public void cancelFocusAllBySid(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "cancelFocusAllBySid --> key = " + i10);
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40037a(i10, 0, (String[]) null);
    }

    public void cancelFocusIds(int i10, long... jArr) {
        focus(i10, 0, jArr);
    }

    public void cancelFocusIdsBySid(int i10, String... strArr) {
        focusBySid(i10, 0, strArr);
    }

    public void cancelZoom(int i10, int i11, int i12) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "cancelZoom2 --> key = " + i10);
        }
        zoom(i10, 0, null, null, i11, i12);
    }

    public void cancelZoomBySid(int i10, int i11, int i12) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "cancelZoomBySid2 --> key = " + i10);
        }
        zoomBySid(i10, 0, null, null, i11, i12);
    }

    public void clear(int i10) {
        setDataSet(i10, (List<C4873b>) new ArrayList());
    }

    public void focus(int i10, int i11, long[] jArr, int[] iArr) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "focus --> key:" + i10 + " type:" + i11 + " ids:" + Arrays.toString(jArr) + " rIds:" + Arrays.toString(iArr));
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40035a(i10, i11, jArr, iArr);
    }

    public void focusAll(int i10) {
        focus(i10, 1, null);
    }

    public void focusAllBySid(int i10) {
        focusBySid(i10, 1, null);
    }

    public void focusBySid(int i10, int i11, String[] strArr) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "focusBySid --> key:" + i10 + " type:" + i11 + " ids:" + Arrays.toString(strArr));
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40037a(i10, i11, strArr);
    }

    public void focusIds(int i10, long... jArr) {
        focus(i10, 3, jArr);
    }

    public void focusIdsBySid(int i10, String... strArr) {
        focusBySid(i10, 3, strArr);
    }

    public void hideAll(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "hideAll --> key = " + i10);
        }
        show(i10, 0, null);
    }

    public void hideAllBySid(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "hideAllBySid --> key = " + i10);
        }
        showBySid(i10, 0, null);
    }

    public void onClicked(MapItem mapItem) {
        C4873b.a aVarM22045a = C4873b.a.m22045a(mapItem.clickInfo);
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onClicked --> clickAction = " + aVarM22045a);
        }
        Iterator<OnClickListener> it = this.mOnClickedListenerList.iterator();
        while (it.hasNext()) {
            it.next().onClicked(mapItem.mBzid, mapItem.mItemID, mapItem.mItemSID, mapItem);
        }
    }

    public void reduce(int i10, int i11, long[] jArr, int[] iArr) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "reduce --> key:" + i10 + " type:" + i11 + " ids:" + Arrays.toString(jArr) + " rIds:" + Arrays.toString(iArr));
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40075b(i10, i11, jArr, iArr);
    }

    public void reduceBySid(int i10, int i11, String[] strArr) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "reduceBySid --> key:" + i10 + " type:" + i11 + " ids:" + Arrays.toString(strArr));
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40076b(i10, i11, strArr);
    }

    public void removeClickedListener(OnClickListener onClickListener) {
        this.mOnClickedListenerList.remove(onClickListener);
    }

    public void setDataSet(int i10, List<C4873b> list) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "setDataSet --> key = " + i10 + " dataSet:" + list.toString());
        }
        if (this.mMapController == null) {
            return;
        }
        ArrayList<Bundle> arrayList = new ArrayList<>();
        Iterator<C4873b> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m22041b());
        }
        this.mMapController.m40039a(i10, arrayList);
    }

    public boolean setDynamicLayerShowKeys(int... iArr) {
        if (this.mMapController == null) {
            EnumC7268i.MAP.m38116c(TAG, "mMapController is null");
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setDynamicLayerShowKeys --> keys = " + Arrays.toString(iArr));
        }
        return this.mMapController.m40071a(iArr);
    }

    public void setMapController(ViewOnKeyListenerC7547l viewOnKeyListenerC7547l) {
        this.mMapController = viewOnKeyListenerC7547l;
    }

    public void show(int i10, int i11, long[] jArr, int[] iArr) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "show --> key:" + i10 + " type:" + i11 + " ids:" + Arrays.toString(jArr) + " rIds:" + Arrays.toString(iArr));
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40092c(i10, i11, jArr, iArr);
    }

    public void showAll(int i10) {
        show(i10, 1, null);
    }

    public void showAllBySid(int i10) {
        showBySid(i10, 1, null);
    }

    public void showBySid(int i10, int i11, String[] strArr) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "showBySid --> key:" + i10 + " type:" + i11 + " ids:" + Arrays.toString(strArr));
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40093c(i10, i11, strArr);
    }

    public void showIds(int i10, long... jArr) {
        show(i10, 3, jArr);
    }

    public void showIdsBySid(int i10, String... strArr) {
        showBySid(i10, 3, strArr);
    }

    public void unInit() {
        this.mMapController = null;
    }

    public void zoom(int i10, int i11, long[] jArr, int[] iArr, int i12, int i13) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "zoom --> key:" + i10 + " type:" + i11 + " ids:" + Arrays.toString(jArr) + " extraTypes:" + Arrays.toString(iArr) + " minLevel:" + i12 + " maxLevel:" + i13);
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40036a(i10, i11, jArr, iArr, i12, i13);
    }

    public void zoomAll(int i10, int i11, int i12) {
        zoom(i10, 1, null, null, i11, i12);
    }

    public void zoomAllBySid(int i10, int i11, int i12) {
        zoomBySid(i10, 1, null, null, i11, i12);
    }

    public void zoomBySid(int i10, int i11, String[] strArr, int[] iArr, int i12, int i13) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "zoomBySid --> key:" + i10 + " type:" + i11 + " ids:" + Arrays.toString(strArr) + " extraTypes:" + Arrays.toString(iArr) + " minLevel:" + i12 + " maxLevel:" + i13);
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40038a(i10, i11, strArr, iArr, i12, i13);
    }

    public void zoomIds(int i10, int i11, int i12, long... jArr) {
        zoom(i10, 3, jArr, null, i11, i12);
    }

    public void zoomIdsBySid(int i10, int i11, int i12, String... strArr) {
        zoomBySid(i10, 3, strArr, null, i11, i12);
    }

    public void cancelFocusIds(int i10, long[] jArr, int[] iArr) {
        focus(i10, 0, jArr, iArr);
    }

    public void zoomAll(int i10) {
        zoom(i10, 1, null, null);
    }

    public void zoomAllBySid(int i10) {
        zoomBySid(i10, 1, null, null);
    }

    public void zoomIds(int i10, long... jArr) {
        zoom(i10, 3, jArr, null);
    }

    public void zoomIdsBySid(int i10, String... strArr) {
        zoomBySid(i10, 3, strArr, null);
    }

    public void zoomIds(int i10, int i11, int i12, int[] iArr, long... jArr) {
        zoom(i10, 3, jArr, iArr, i11, i12);
    }

    public void cancelZoom(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "cancelZoom --> key = " + i10);
        }
        zoom(i10, 0, null, null);
    }

    public void cancelZoomBySid(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "cancelZoomBySid --> key = " + i10);
        }
        zoomBySid(i10, 0, null, null);
    }

    private void show(int i10, int i11, long[] jArr) {
        show(i10, i11, jArr, null);
    }

    public void focus(int i10, int i11, long[] jArr) {
        focus(i10, i11, jArr, null);
    }

    public void reduce(int i10, int i11, long[] jArr) {
        reduce(i10, i11, jArr, null);
    }

    public void setDataSet(int i10, ArrayList<Bundle> arrayList) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "setDataSet --> key = " + i10 + " dataSetBundles:" + arrayList.toString());
        }
        this.mMapController.m40039a(i10, arrayList);
    }

    public void zoom(int i10, int i11, long[] jArr, int[] iArr) {
        zoom(i10, i11, jArr, iArr, 3, 21);
    }

    public void zoomBySid(int i10, int i11, String[] strArr, int[] iArr) {
        zoomBySid(i10, i11, strArr, iArr, 3, 21);
    }
}
