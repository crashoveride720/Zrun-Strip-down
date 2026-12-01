package com.baidu.navisdk.adapter.impl;

import android.text.TextUtils;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.InterfaceC4738t;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.module.vdr.C5367a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.C7359a;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BNVdrController implements InterfaceC4738t {

    /* JADX INFO: renamed from: a */
    private final LocationClient f21039a;

    /* JADX INFO: renamed from: b */
    private final BDAbstractLocationListener f21040b;

    public BNVdrController() {
        BDAbstractLocationListener bDAbstractLocationListener = new BDAbstractLocationListener() { // from class: com.baidu.navisdk.adapter.impl.BNVdrController.1
            @Override // com.baidu.location.BDAbstractLocationListener
            public void onReceiveLocation(BDLocation bDLocation) {
                LogUtil.out("BNVdrController", "onReceiveLocation：" + bDLocation.toString());
                int locType = bDLocation.getLocType();
                if (locType == 61 || locType == 161 || locType == 66) {
                    C4906l c4906l = new C4906l();
                    c4906l.f23366i = locType;
                    if (locType == 61) {
                        c4906l.f23368k = 1;
                    } else {
                        c4906l.f23368k = 2;
                    }
                    c4906l.f23358a = bDLocation.getLatitude();
                    c4906l.f23359b = bDLocation.getLongitude();
                    c4906l.f23360c = bDLocation.getSpeed();
                    c4906l.f23363f = Math.min(2000.0f, bDLocation.getRadius());
                    c4906l.f23362e = bDLocation.getDirection();
                    c4906l.f23364g = bDLocation.getSatelliteNumber();
                    c4906l.f23374q = bDLocation.getBuildingID();
                    c4906l.f23373p = bDLocation.getFloor() == null ? null : bDLocation.getFloor().toUpperCase();
                    c4906l.f23369l = bDLocation.getUserIndoorState();
                    c4906l.f23370m = bDLocation.getNetworkLocationType();
                    c4906l.f23365h = bDLocation.getAltitude();
                    c4906l.f23371n = bDLocation.getRoadLocString();
                    c4906l.f23361d = bDLocation.getGpsBiasProb();
                    c4906l.f23375r = bDLocation.getExtraInfo();
                    c4906l.f23371n = bDLocation.getRoadLocString();
                    C7359a.m38638j().m38643d(c4906l);
                    C7359a.m38638j().m38639b(c4906l);
                }
            }

            @Override // com.baidu.location.BDAbstractLocationListener
            public void onReceiveVdrLocation(BDLocation bDLocation) {
                LogUtil.out("BNVdrController", "onReceiveVdrLocation: " + bDLocation.getVdrJsonString());
                C5367a.m25745a(bDLocation.getVdrJsonString());
            }
        };
        this.f21040b = bDAbstractLocationListener;
        try {
            LocationClientOption locationClientOption = new LocationClientOption();
            locationClientOption.setLocationNotify(true);
            locationClientOption.setLocationMode(LocationClientOption.LocationMode.Hight_Accuracy);
            locationClientOption.setScanSpan(3000);
            locationClientOption.setIsNeedAltitude(true);
            LocationClient.setAgreePrivacy(true);
            LocationClient locationClient = new LocationClient(C4665a.m20958c().m20959a(), locationClientOption);
            this.f21039a = locationClient;
            locationClient.requestLocation();
            locationClient.registerLocationListener(bDAbstractLocationListener);
        } catch (Exception unused) {
            C3552j.m15396a("使用VDR功能，请先集成百度定位SDK！");
            throw null;
        }
    }

    /* JADX INFO: renamed from: g */
    private int m18824g(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() < 1) {
            return -1;
        }
        String str = arrayList.get(0);
        if (TextUtils.isEmpty(str) || !str.contains("navi_status")) {
            return -1;
        }
        try {
            return new JSONObject(str).optInt("navi_status");
        } catch (JSONException unused) {
            return -1;
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4738t
    /* JADX INFO: renamed from: d */
    public boolean mo18825d(ArrayList<String> arrayList) {
        if (this.f21039a == null) {
            return false;
        }
        int iM18824g = m18824g(arrayList);
        LogUtil.out("BNVdrController", "state:" + iM18824g);
        if (iM18824g == 0) {
            this.f21039a.unRegisterLocationListener(this.f21040b);
        } else if (iM18824g == 1) {
            this.f21039a.registerLocationListener(this.f21040b);
        }
        return this.f21039a.startVdr(arrayList);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4738t
    /* JADX INFO: renamed from: f0 */
    public boolean mo18826f0() {
        return this.f21039a.isStarted();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4738t
    /* JADX INFO: renamed from: k */
    public void mo18827k(boolean z10) {
        LocationClient locationClient = this.f21039a;
        if (z10) {
            locationClient.start();
        } else {
            locationClient.stop();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4738t
    /* JADX INFO: renamed from: o */
    public boolean mo18828o() {
        return false;
    }
}
