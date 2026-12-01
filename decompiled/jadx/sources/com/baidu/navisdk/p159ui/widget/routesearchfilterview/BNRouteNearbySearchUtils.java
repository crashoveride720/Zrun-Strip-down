package com.baidu.navisdk.p159ui.widget.routesearchfilterview;

import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: loaded from: classes3.dex */
public enum BNRouteNearbySearchUtils {
    INSTANCE;

    private static final int DELAY_TIME = 10000;
    private static final long ONE_HUNDRED_KILOMETERS = 100000;
    private static final String TAG = "BNRouteNearbySearchUtils";
    private AbstractC7421f<String, String> queryTask;
    private long lastMilea = 0;
    private int times = 0;

    BNRouteNearbySearchUtils() {
        initTask();
    }

    public static /* synthetic */ int access$008(BNRouteNearbySearchUtils bNRouteNearbySearchUtils) {
        int i10 = bNRouteNearbySearchUtils.times;
        bNRouteNearbySearchUtils.times = i10 + 1;
        return i10;
    }

    public static int getPoiViaPointNotificationIcon(int i10, int i11) {
        LogUtil.m37974e(TAG, "getPoiViaPointNotificationIcon: --> type: " + i10 + ", brandId: " + i11);
        int i12 = C4662R.drawable.nsdk_notification_via_point;
        if (i10 == 0) {
            if (i11 != 460) {
                return i11 != 470 ? C4662R.drawable.nsdk_notification_gas_station_default : C4662R.drawable.nsdk_notification_gas_station_zsy;
            }
            return C4662R.drawable.nsdk_notification_gas_station_zsh;
        }
        if (i10 != 7) {
            return i10 != 8 ? i12 : C4662R.drawable.nsdk_notification_charge_station_default;
        }
        if (i11 == 480) {
            return C4662R.drawable.nsdk_notification_bank_jsyh;
        }
        if (i11 == 492) {
            return C4662R.drawable.nsdk_notification_bank_zgyh;
        }
        if (i11 != 534) {
            return i11 != 649 ? C4662R.drawable.nsdk_notification_bank_default : C4662R.drawable.nsdk_notification_bank_gsyh;
        }
        return C4662R.drawable.nsdk_notification_bank_nyyh;
    }

    public static String getRouteAroundCategoryByStyleId(int i10) {
        if (i10 == 71269) {
            return IBNRouteResultManager.NearbySearchKeyword.Spots;
        }
        switch (i10) {
            case 71199:
            case 71203:
                return IBNRouteResultManager.NearbySearchKeyword.Charging_Station;
            case 71200:
                return IBNRouteResultManager.NearbySearchKeyword.Service;
            case 71201:
            case 71202:
            case 71204:
            case 71205:
            case 71206:
                return IBNRouteResultManager.NearbySearchKeyword.Gas_Station;
            default:
                return "";
        }
    }

    public static int getRouteAroundIconByStyleId(int i10) {
        if (i10 == 71269) {
            return C4662R.drawable.nsdk_notification_around_spots;
        }
        switch (i10) {
            case 71199:
            case 71203:
                return C4662R.drawable.nsdk_notification_around_charging_station;
            case 71200:
                return C4662R.drawable.nsdk_notification_around_service_area;
            case 71201:
            case 71202:
            case 71204:
            case 71205:
            case 71206:
                return C4662R.drawable.nsdk_notification_around_gas_station;
            default:
                return C4662R.drawable.nsdk_notification_via_point;
        }
    }

    public static String getRouteAroundOpsTypeByStyleId(int i10) {
        if (i10 == 71269) {
            return "4";
        }
        switch (i10) {
            case 71199:
            case 71203:
                return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
            case 71200:
                return "1";
            case 71201:
            case 71202:
            case 71204:
            case 71205:
            case 71206:
                return "3";
            default:
                return "";
        }
    }

    private void initTask() {
        if (this.queryTask == null) {
            this.queryTask = new AbstractC7421f<String, String>("queryTask-".concat(BNRouteNearbySearchUtils.class.getSimpleName()), null) { // from class: com.baidu.navisdk.ui.widget.routesearchfilterview.BNRouteNearbySearchUtils.1
                @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
                public String execute() {
                    String currentUUID = JNITrajectoryControl.sInstance.getCurrentUUID();
                    if (currentUUID != null && currentUUID.length() > 0) {
                        long trajectoryLength = JNITrajectoryControl.sInstance.getTrajectoryLength(currentUUID);
                        if (BNRouteNearbySearchUtils.this.times == 0) {
                            BNRouteNearbySearchUtils.access$008(BNRouteNearbySearchUtils.this);
                            BNRouteNearbySearchUtils.this.lastMilea = trajectoryLength;
                        }
                        if (trajectoryLength - BNRouteNearbySearchUtils.this.lastMilea >= BNRouteNearbySearchUtils.ONE_HUNDRED_KILOMETERS) {
                            BNRouteNearbySearchUtils.this.lastMilea = trajectoryLength;
                            if (!BNRouteNearbySearchUtils.this.isOffLineMode() && C4666b.m20982T()) {
                                TTSPlayerControl.playTTS(JarUtils.getResources().getString(C4662R.string.nsdk_string_route_search_charging_play_text), 0);
                            }
                        }
                    }
                    C7418c.m39119a().mo18733a((AbstractCallableC7422g) BNRouteNearbySearchUtils.this.queryTask, false);
                    C7418c.m39119a().mo39124a(BNRouteNearbySearchUtils.this.queryTask, new C7420e(2, 0), 10000L);
                    return null;
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isOffLineMode() {
        if (C4665a.m20958c().m20959a() == null || C7257c0.m38017d(C4665a.m20958c().m20959a())) {
            return true;
        }
        return BNRoutePlaner.getInstance().m20332B();
    }

    public void startQuery() {
        this.lastMilea = 0L;
        this.times = 0;
        C7418c.m39119a().mo39124a(this.queryTask, new C7420e(2, 0), 10000L);
    }

    public void stopQuery() {
        if (this.queryTask != null) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.queryTask, false);
        }
        this.lastMilea = 0L;
        this.times = 0;
    }
}
