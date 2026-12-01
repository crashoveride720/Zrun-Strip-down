package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WalkingRouteResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<WalkingRouteResult> CREATOR = new C3902a();

    /* JADX INFO: renamed from: a */
    private List<WalkingRouteLine> f19627a;

    /* JADX INFO: renamed from: b */
    private TaxiInfo f19628b;

    /* JADX INFO: renamed from: c */
    private SuggestAddrInfo f19629c;

    public WalkingRouteResult(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.f19627a = arrayList;
        parcel.readList(arrayList, WalkingRouteLine.class.getClassLoader());
        this.f19628b = (TaxiInfo) parcel.readParcelable(TaxiInfo.class.getClassLoader());
        this.f19629c = (SuggestAddrInfo) parcel.readParcelable(SuggestAddrInfo.class.getClassLoader());
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<WalkingRouteLine> getRouteLines() {
        return this.f19627a;
    }

    public SuggestAddrInfo getSuggestAddrInfo() {
        return this.f19629c;
    }

    public TaxiInfo getTaxiInfo() {
        return this.f19628b;
    }

    public void setRouteLines(List<WalkingRouteLine> list) {
        this.f19627a = list;
    }

    public void setSuggestAddrInfo(SuggestAddrInfo suggestAddrInfo) {
        this.f19629c = suggestAddrInfo;
    }

    public void setTaxiInfo(TaxiInfo taxiInfo) {
        this.f19628b = taxiInfo;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeList(this.f19627a);
        parcel.writeParcelable(this.f19628b, 1);
        parcel.writeParcelable(this.f19629c, 1);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.WalkingRouteResult$a */
    public static class C3902a implements Parcelable.Creator<WalkingRouteResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WalkingRouteResult createFromParcel(Parcel parcel) {
            return new WalkingRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WalkingRouteResult[] newArray(int i10) {
            return new WalkingRouteResult[i10];
        }
    }

    public WalkingRouteResult() {
    }
}
