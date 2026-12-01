package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class DrivingRouteResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<DrivingRouteResult> CREATOR = new C3887a();

    /* JADX INFO: renamed from: a */
    private List<DrivingRouteLine> f19543a;

    /* JADX INFO: renamed from: b */
    private List<TaxiInfo> f19544b;

    /* JADX INFO: renamed from: c */
    private TaxiInfo f19545c;

    /* JADX INFO: renamed from: d */
    private SuggestAddrInfo f19546d;

    public DrivingRouteResult(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.f19543a = arrayList;
        parcel.readTypedList(arrayList, DrivingRouteLine.CREATOR);
        ArrayList arrayList2 = new ArrayList();
        this.f19544b = arrayList2;
        parcel.readTypedList(arrayList2, TaxiInfo.CREATOR);
        this.f19546d = (SuggestAddrInfo) parcel.readParcelable(SuggestAddrInfo.class.getClassLoader());
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<DrivingRouteLine> getRouteLines() {
        return this.f19543a;
    }

    public SuggestAddrInfo getSuggestAddrInfo() {
        return this.f19546d;
    }

    @Deprecated
    public TaxiInfo getTaxiInfo() {
        return this.f19545c;
    }

    public List<TaxiInfo> getTaxiInfos() {
        return this.f19544b;
    }

    public void setRouteLines(List<DrivingRouteLine> list) {
        this.f19543a = list;
    }

    public void setSuggestAddrInfo(SuggestAddrInfo suggestAddrInfo) {
        this.f19546d = suggestAddrInfo;
    }

    public void setTaxiInfos(List<TaxiInfo> list) {
        this.f19544b = list;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeTypedList(this.f19543a);
        parcel.writeTypedList(this.f19544b);
        parcel.writeParcelable(this.f19546d, 1);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.DrivingRouteResult$a */
    public static class C3887a implements Parcelable.Creator<DrivingRouteResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrivingRouteResult createFromParcel(Parcel parcel) {
            return new DrivingRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrivingRouteResult[] newArray(int i10) {
            return new DrivingRouteResult[i10];
        }
    }

    public DrivingRouteResult() {
    }
}
