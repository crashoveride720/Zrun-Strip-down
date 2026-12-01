package com.zijun.baidu.p263ui.navigation;

import com.baidu.mapapi.model.LatLng;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class PoiItem {
    private final String address;
    private final boolean isHistory;
    private final LatLng latLng;
    private final String name;

    public PoiItem(String str, String str2, LatLng latLng, boolean z10) {
        str.getClass();
        str2.getClass();
        latLng.getClass();
        this.name = str;
        this.address = str2;
        this.latLng = latLng;
        this.isHistory = z10;
    }

    public static /* synthetic */ PoiItem copy$default(PoiItem poiItem, String str, String str2, LatLng latLng, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = poiItem.name;
        }
        if ((i10 & 2) != 0) {
            str2 = poiItem.address;
        }
        if ((i10 & 4) != 0) {
            latLng = poiItem.latLng;
        }
        if ((i10 & 8) != 0) {
            z10 = poiItem.isHistory;
        }
        return poiItem.copy(str, str2, latLng, z10);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.address;
    }

    public final LatLng component3() {
        return this.latLng;
    }

    public final boolean component4() {
        return this.isHistory;
    }

    public final PoiItem copy(String str, String str2, LatLng latLng, boolean z10) {
        str.getClass();
        str2.getClass();
        latLng.getClass();
        return new PoiItem(str, str2, latLng, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiItem)) {
            return false;
        }
        PoiItem poiItem = (PoiItem) obj;
        return C15526s.m79938b(this.name, poiItem.name) && C15526s.m79938b(this.address, poiItem.address) && C15526s.m79938b(this.latLng, poiItem.latLng) && this.isHistory == poiItem.isHistory;
    }

    public final String getAddress() {
        return this.address;
    }

    public final LatLng getLatLng() {
        return this.latLng;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.address.hashCode()) * 31) + this.latLng.hashCode()) * 31) + Boolean.hashCode(this.isHistory);
    }

    public final boolean isHistory() {
        return this.isHistory;
    }

    public String toString() {
        return "PoiItem(name=" + this.name + ", address=" + this.address + ", latLng=" + this.latLng + ", isHistory=" + this.isHistory + ")";
    }

    public /* synthetic */ PoiItem(String str, String str2, LatLng latLng, boolean z10, int i10, C15509j c15509j) {
        this(str, str2, latLng, (i10 & 8) != 0 ? false : z10);
    }
}
