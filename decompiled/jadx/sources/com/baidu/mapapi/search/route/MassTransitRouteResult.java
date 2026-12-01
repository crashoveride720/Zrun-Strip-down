package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import com.baidu.mapapi.search.core.TransitResultNode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class MassTransitRouteResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<MassTransitRouteResult> CREATOR = new C3894a();

    /* JADX INFO: renamed from: a */
    private TransitResultNode f19586a;

    /* JADX INFO: renamed from: b */
    private TransitResultNode f19587b;

    /* JADX INFO: renamed from: c */
    private TaxiInfo f19588c;

    /* JADX INFO: renamed from: d */
    private int f19589d;

    /* JADX INFO: renamed from: e */
    private List<MassTransitRouteLine> f19590e;

    /* JADX INFO: renamed from: f */
    private SuggestAddrInfo f19591f;

    public MassTransitRouteResult(Parcel parcel) {
        this.f19586a = (TransitResultNode) parcel.readParcelable(TransitResultNode.class.getClassLoader());
        this.f19587b = (TransitResultNode) parcel.readParcelable(TransitResultNode.class.getClassLoader());
        this.f19588c = (TaxiInfo) parcel.readParcelable(TaxiInfo.class.getClassLoader());
        this.f19589d = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        this.f19590e = arrayList;
        parcel.readList(arrayList, MassTransitRouteLine.class.getClassLoader());
        this.f19591f = (SuggestAddrInfo) parcel.readParcelable(SuggestAddrInfo.class.getClassLoader());
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TransitResultNode getDestination() {
        return this.f19587b;
    }

    public TransitResultNode getOrigin() {
        return this.f19586a;
    }

    public List<MassTransitRouteLine> getRouteLines() {
        return this.f19590e;
    }

    public SuggestAddrInfo getSuggestAddrInfo() {
        return this.f19591f;
    }

    public TaxiInfo getTaxiInfo() {
        return this.f19588c;
    }

    public int getTotal() {
        return this.f19589d;
    }

    public void setDestination(TransitResultNode transitResultNode) {
        this.f19587b = transitResultNode;
    }

    public void setOrigin(TransitResultNode transitResultNode) {
        this.f19586a = transitResultNode;
    }

    public void setRoutelines(List<MassTransitRouteLine> list) {
        this.f19590e = list;
    }

    public void setSuggestAddrInfo(SuggestAddrInfo suggestAddrInfo) {
        this.f19591f = suggestAddrInfo;
    }

    public void setTaxiInfo(TaxiInfo taxiInfo) {
        this.f19588c = taxiInfo;
    }

    public void setTotal(int i10) {
        this.f19589d = i10;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f19586a, 1);
        parcel.writeParcelable(this.f19587b, 1);
        parcel.writeParcelable(this.f19588c, 1);
        parcel.writeInt(this.f19589d);
        parcel.writeList(this.f19590e);
        parcel.writeParcelable(this.f19591f, 1);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.MassTransitRouteResult$a */
    public static class C3894a implements Parcelable.Creator<MassTransitRouteResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MassTransitRouteResult createFromParcel(Parcel parcel) {
            return new MassTransitRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MassTransitRouteResult[] newArray(int i10) {
            return new MassTransitRouteResult[i10];
        }
    }

    public MassTransitRouteResult() {
    }
}
