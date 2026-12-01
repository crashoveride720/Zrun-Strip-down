package com.baidu.navisdk.comapi.trajectory;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public class NaviTrajectoryGPSData {
    public boolean bBrake;
    public boolean bCurve;
    public boolean bMaxSpeed;
    public boolean bOverSpeed;
    public boolean bRapidAcc;
    public boolean bYaw;
    public int enLocType;
    public float fMaxSpeed;
    public float mAccuracy;
    public float mBearing;
    public long mGpsTime;
    public double mLatitude;
    public long mLinkId;
    public double mLongitude;
    public float mSpeed;
    public int unLimitSpeed;

    public boolean isEnable() {
        return (this.mLongitude == 0.0d || this.mLatitude == 0.0d || this.mSpeed == LlmConfig.TEMPERATURE_MIN) ? false : true;
    }

    public String toString() {
        return "mSpeed:" + this.mSpeed + " mBearing:" + this.mBearing + " mAccuracy:" + this.mAccuracy;
    }
}
