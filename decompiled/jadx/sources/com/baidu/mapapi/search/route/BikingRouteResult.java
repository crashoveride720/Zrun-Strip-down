package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BikingRouteResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<BikingRouteResult> CREATOR = new C3884a();

    /* JADX INFO: renamed from: a */
    private List<BikingRouteLine> f19519a;

    /* JADX INFO: renamed from: b */
    private SuggestAddrInfo f19520b;

    /* JADX INFO: renamed from: c */
    private String f19521c = "";

    public BikingRouteResult(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.f19519a = arrayList;
        parcel.readList(arrayList, BikingRouteLine.class.getClassLoader());
        this.f19520b = (SuggestAddrInfo) parcel.readParcelable(SuggestAddrInfo.class.getClassLoader());
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMessage() {
        return this.f19521c;
    }

    public List<BikingRouteLine> getRouteLines() {
        return this.f19519a;
    }

    public SuggestAddrInfo getSuggestAddrInfo() {
        return this.f19520b;
    }

    public void setMessage(String str) {
        this.f19521c = str;
    }

    public void setRouteLines(List<BikingRouteLine> list) {
        this.f19519a = list;
    }

    public void setSuggestAddrInfo(SuggestAddrInfo suggestAddrInfo) {
        this.f19520b = suggestAddrInfo;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeList(this.f19519a);
        parcel.writeParcelable(this.f19520b, 1);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.BikingRouteResult$a */
    public static class C3884a implements Parcelable.Creator<BikingRouteResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BikingRouteResult createFromParcel(Parcel parcel) {
            return new BikingRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BikingRouteResult[] newArray(int i10) {
            return new BikingRouteResult[i10];
        }
    }

    public BikingRouteResult() {
    }
}
