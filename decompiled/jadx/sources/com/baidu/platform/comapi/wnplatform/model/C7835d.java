package com.baidu.platform.comapi.wnplatform.model;

import android.os.Bundle;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.model.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7835d extends AbstractC7832a {

    /* JADX INFO: renamed from: a */
    private float f38175a;

    /* JADX INFO: renamed from: b */
    private float f38176b;

    /* JADX INFO: renamed from: c */
    private double f38177c;

    /* JADX INFO: renamed from: d */
    private double f38178d;

    /* JADX INFO: renamed from: e */
    private float f38179e;

    /* JADX INFO: renamed from: f */
    private float f38180f;

    /* JADX INFO: renamed from: g */
    private double f38181g;

    /* JADX INFO: renamed from: h */
    private double f38182h;

    /* JADX INFO: renamed from: a */
    public boolean m42193a(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        this.f38175a = bundle.getFloat("gpsDirection", -1.0f);
        this.f38176b = bundle.getFloat("gpsSpeed", LlmConfig.TEMPERATURE_MIN);
        LatLng latLngGcjToBaidu = CoordTrans.gcjToBaidu(new LatLng(bundle.getDouble("gpsLatitude", 0.0d), bundle.getDouble("gpsLongitude", 0.0d)));
        CoordType coordType = SDKInitializer.getCoordType();
        CoordType coordType2 = CoordType.GCJ02;
        if (coordType == coordType2) {
            latLngGcjToBaidu = CoordTrans.baiduToGcj(latLngGcjToBaidu);
        }
        this.f38178d = latLngGcjToBaidu.latitude;
        this.f38177c = latLngGcjToBaidu.longitude;
        this.f38179e = bundle.getFloat("postDirection", -1.0f);
        this.f38180f = bundle.getFloat("postSpeed", LlmConfig.TEMPERATURE_MIN);
        LatLng latLngGcjToBaidu2 = CoordTrans.gcjToBaidu(new LatLng(bundle.getDouble("postLatitude", 0.0d), bundle.getDouble("postLongitude", 0.0d)));
        if (SDKInitializer.getCoordType() == coordType2) {
            latLngGcjToBaidu2 = CoordTrans.baiduToGcj(latLngGcjToBaidu2);
        }
        this.f38182h = latLngGcjToBaidu2.latitude;
        this.f38181g = latLngGcjToBaidu2.longitude;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public double m42194b() {
        return this.f38178d;
    }

    /* JADX INFO: renamed from: c */
    public double m42195c() {
        return this.f38177c;
    }

    /* JADX INFO: renamed from: d */
    public float m42196d() {
        return this.f38176b;
    }

    /* JADX INFO: renamed from: e */
    public float m42197e() {
        return this.f38179e;
    }

    /* JADX INFO: renamed from: f */
    public double m42198f() {
        return this.f38182h;
    }

    /* JADX INFO: renamed from: g */
    public double m42199g() {
        return this.f38181g;
    }

    /* JADX INFO: renamed from: h */
    public float m42200h() {
        return this.f38180f;
    }

    /* JADX INFO: renamed from: a */
    public float m42192a() {
        return this.f38175a;
    }
}
