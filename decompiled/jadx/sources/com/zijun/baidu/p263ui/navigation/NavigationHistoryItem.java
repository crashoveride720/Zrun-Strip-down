package com.zijun.baidu.p263ui.navigation;

import com.baidu.mapapi.model.LatLng;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationHistoryItem {
    public static final Companion Companion = new Companion(null);
    private final String address;
    private final double latitude;
    private final double longitude;
    private final String name;
    private final long timestamp;

    public /* synthetic */ NavigationHistoryItem(String str, String str2, double d10, double d11, long j10, int i10, C15509j c15509j) {
        this(str, str2, d10, d11, (i10 & 16) != 0 ? System.currentTimeMillis() : j10);
    }

    public static /* synthetic */ NavigationHistoryItem copy$default(NavigationHistoryItem navigationHistoryItem, String str, String str2, double d10, double d11, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = navigationHistoryItem.name;
        }
        if ((i10 & 2) != 0) {
            str2 = navigationHistoryItem.address;
        }
        if ((i10 & 4) != 0) {
            d10 = navigationHistoryItem.latitude;
        }
        if ((i10 & 8) != 0) {
            d11 = navigationHistoryItem.longitude;
        }
        if ((i10 & 16) != 0) {
            j10 = navigationHistoryItem.timestamp;
        }
        long j11 = j10;
        double d12 = d11;
        return navigationHistoryItem.copy(str, str2, d10, d12, j11);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.address;
    }

    public final double component3() {
        return this.latitude;
    }

    public final double component4() {
        return this.longitude;
    }

    public final long component5() {
        return this.timestamp;
    }

    public final NavigationHistoryItem copy(String str, String str2, double d10, double d11, long j10) {
        str.getClass();
        str2.getClass();
        return new NavigationHistoryItem(str, str2, d10, d11, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NavigationHistoryItem)) {
            return false;
        }
        NavigationHistoryItem navigationHistoryItem = (NavigationHistoryItem) obj;
        return C15526s.m79938b(this.name, navigationHistoryItem.name) && C15526s.m79938b(this.address, navigationHistoryItem.address) && Double.compare(this.latitude, navigationHistoryItem.latitude) == 0 && Double.compare(this.longitude, navigationHistoryItem.longitude) == 0 && this.timestamp == navigationHistoryItem.timestamp;
    }

    public final String getAddress() {
        return this.address;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getName() {
        return this.name;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((((((this.name.hashCode() * 31) + this.address.hashCode()) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude)) * 31) + Long.hashCode(this.timestamp);
    }

    public final PoiItem toPoiItem() {
        return new PoiItem(this.name, this.address, new LatLng(this.latitude, this.longitude), true);
    }

    public String toString() {
        return "NavigationHistoryItem(name=" + this.name + ", address=" + this.address + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", timestamp=" + this.timestamp + ")";
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final NavigationHistoryItem fromPoiItem(PoiItem poiItem) {
            poiItem.getClass();
            return new NavigationHistoryItem(poiItem.getName(), poiItem.getAddress(), poiItem.getLatLng().latitude, poiItem.getLatLng().longitude, 0L, 16, null);
        }

        private Companion() {
        }
    }

    public NavigationHistoryItem(String str, String str2, double d10, double d11, long j10) {
        str.getClass();
        str2.getClass();
        this.name = str;
        this.address = str2;
        this.latitude = d10;
        this.longitude = d11;
        this.timestamp = j10;
    }
}
