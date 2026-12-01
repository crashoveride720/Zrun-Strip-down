package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class TransitRouteResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<TransitRouteResult> CREATOR = new C3899a();

    /* JADX INFO: renamed from: a */
    private TaxiInfo f19617a;

    /* JADX INFO: renamed from: b */
    private List<TransitRouteLine> f19618b;

    /* JADX INFO: renamed from: c */
    private SuggestAddrInfo f19619c;

    public TransitRouteResult(Parcel parcel) {
        this.f19617a = (TaxiInfo) parcel.readParcelable(TaxiInfo.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        this.f19618b = arrayList;
        parcel.readList(arrayList, TransitRouteLine.class.getClassLoader());
        this.f19619c = (SuggestAddrInfo) parcel.readParcelable(SuggestAddrInfo.class.getClassLoader());
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<TransitRouteLine> getRouteLines() {
        return this.f19618b;
    }

    public SuggestAddrInfo getSuggestAddrInfo() {
        return this.f19619c;
    }

    public TaxiInfo getTaxiInfo() {
        return this.f19617a;
    }

    public void setRoutelines(List<TransitRouteLine> list) {
        this.f19618b = list;
    }

    public void setSuggestAddrInfo(SuggestAddrInfo suggestAddrInfo) {
        this.f19619c = suggestAddrInfo;
    }

    public void setTaxiInfo(TaxiInfo taxiInfo) {
        this.f19617a = taxiInfo;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f19617a, 1);
        parcel.writeList(this.f19618b);
        parcel.writeParcelable(this.f19619c, 1);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.TransitRouteResult$a */
    public static class C3899a implements Parcelable.Creator<TransitRouteResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitRouteResult createFromParcel(Parcel parcel) {
            return new TransitRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitRouteResult[] newArray(int i10) {
            return new TransitRouteResult[i10];
        }
    }

    public TransitRouteResult() {
    }
}
