package com.zijun.baidu.p263ui.navigation;

import com.baidu.mapapi.model.LatLng;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class LocationInfo {
    private final String address;
    private final String cityName;
    private final LatLng latLng;

    public LocationInfo(LatLng latLng, String str, String str2) {
        latLng.getClass();
        str.getClass();
        str2.getClass();
        this.latLng = latLng;
        this.address = str;
        this.cityName = str2;
    }

    public static /* synthetic */ LocationInfo copy$default(LocationInfo locationInfo, LatLng latLng, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            latLng = locationInfo.latLng;
        }
        if ((i10 & 2) != 0) {
            str = locationInfo.address;
        }
        if ((i10 & 4) != 0) {
            str2 = locationInfo.cityName;
        }
        return locationInfo.copy(latLng, str, str2);
    }

    public final LatLng component1() {
        return this.latLng;
    }

    public final String component2() {
        return this.address;
    }

    public final String component3() {
        return this.cityName;
    }

    public final LocationInfo copy(LatLng latLng, String str, String str2) {
        latLng.getClass();
        str.getClass();
        str2.getClass();
        return new LocationInfo(latLng, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationInfo)) {
            return false;
        }
        LocationInfo locationInfo = (LocationInfo) obj;
        return C15526s.m79938b(this.latLng, locationInfo.latLng) && C15526s.m79938b(this.address, locationInfo.address) && C15526s.m79938b(this.cityName, locationInfo.cityName);
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getCityName() {
        return this.cityName;
    }

    public final LatLng getLatLng() {
        return this.latLng;
    }

    public int hashCode() {
        return (((this.latLng.hashCode() * 31) + this.address.hashCode()) * 31) + this.cityName.hashCode();
    }

    public String toString() {
        return "LocationInfo(latLng=" + this.latLng + ", address=" + this.address + ", cityName=" + this.cityName + ")";
    }

    public /* synthetic */ LocationInfo(LatLng latLng, String str, String str2, int i10, C15509j c15509j) {
        this(latLng, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2);
    }
}
