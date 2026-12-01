package com.baidu.navisdk.module.routeresultbase.logic.longdistance.city;

import com.baidu.navisdk.module.routeresultbase.logic.longdistance.InterfaceC5287a;
import com.baidu.nplatform.comapi.basestruct.C7505c;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.city.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5292a implements InterfaceC5287a {

    /* JADX INFO: renamed from: e */
    public C7505c f25809e;

    /* JADX INFO: renamed from: g */
    public String f25811g;

    /* JADX INFO: renamed from: h */
    public String f25812h;

    /* JADX INFO: renamed from: i */
    public String f25813i;

    /* JADX INFO: renamed from: a */
    public String f25805a = null;

    /* JADX INFO: renamed from: b */
    public int f25806b = 0;

    /* JADX INFO: renamed from: c */
    public long f25807c = 0;

    /* JADX INFO: renamed from: d */
    public long f25808d = 0;

    /* JADX INFO: renamed from: f */
    public int f25810f = 0;

    /* JADX INFO: renamed from: j */
    public boolean f25814j = false;

    /* JADX INFO: renamed from: k */
    public boolean f25815k = false;

    /* JADX INFO: renamed from: a */
    public void m25160a(InterfaceC5287a interfaceC5287a) {
        if (interfaceC5287a instanceof C5292a) {
            C5292a c5292a = (C5292a) interfaceC5287a;
            this.f25810f = c5292a.f25810f;
            this.f25806b = c5292a.f25806b;
            this.f25807c = c5292a.f25807c;
            this.f25811g = c5292a.f25811g;
            this.f25805a = c5292a.f25805a;
            this.f25808d = c5292a.f25808d;
            this.f25812h = c5292a.f25812h;
            this.f25814j = c5292a.f25814j;
            this.f25813i = c5292a.f25813i;
            this.f25815k = c5292a.f25815k;
            C7505c c7505c = c5292a.f25809e;
            if (c7505c != null) {
                this.f25809e = new C7505c(c7505c.m39801c(), c5292a.f25809e.m39802d());
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5292a.class != obj.getClass()) {
            return false;
        }
        C5292a c5292a = (C5292a) obj;
        if (this.f25806b == c5292a.f25806b && this.f25805a.equals(c5292a.f25805a)) {
            return this.f25809e.m39797a(c5292a.f25809e);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f25805a.hashCode() * 31) + this.f25806b) * 31) + this.f25809e.hashCode();
    }

    public String toString() {
        return "CarPassCityInfo{mCityName='" + this.f25805a + "', mCityCode=" + this.f25806b + ", mDistance=" + this.f25807c + ", mArriveTime=" + this.f25808d + ", mPoint=" + this.f25809e + ", rank=" + this.f25810f + ", mClimate='" + this.f25811g + "', mTemperature='" + this.f25812h + "', mIconUrl='" + this.f25813i + "', isAlarm=" + this.f25814j + ", hasUpdateWeather=" + this.f25815k + '}';
    }
}
