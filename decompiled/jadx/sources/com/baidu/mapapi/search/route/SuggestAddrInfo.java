package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.CityInfo;
import com.baidu.mapapi.search.core.PoiInfo;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SuggestAddrInfo implements Parcelable {
    public static final Parcelable.Creator<SuggestAddrInfo> CREATOR = new C3896a();

    /* JADX INFO: renamed from: a */
    private List<PoiInfo> f19602a;

    /* JADX INFO: renamed from: b */
    private List<PoiInfo> f19603b;

    /* JADX INFO: renamed from: c */
    private List<List<PoiInfo>> f19604c;

    /* JADX INFO: renamed from: d */
    private List<CityInfo> f19605d;

    /* JADX INFO: renamed from: e */
    private List<CityInfo> f19606e;

    /* JADX INFO: renamed from: f */
    private List<List<CityInfo>> f19607f;

    public SuggestAddrInfo(Parcel parcel) {
        this.f19602a = parcel.readArrayList(PoiInfo.class.getClassLoader());
        this.f19603b = parcel.readArrayList(PoiInfo.class.getClassLoader());
        this.f19604c = parcel.readArrayList(PoiInfo.class.getClassLoader());
        this.f19605d = parcel.readArrayList(CityInfo.class.getClassLoader());
        this.f19606e = parcel.readArrayList(CityInfo.class.getClassLoader());
        this.f19607f = parcel.readArrayList(CityInfo.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<CityInfo> getSuggestEndCity() {
        return this.f19606e;
    }

    public List<PoiInfo> getSuggestEndNode() {
        return this.f19603b;
    }

    public List<CityInfo> getSuggestStartCity() {
        return this.f19605d;
    }

    public List<PoiInfo> getSuggestStartNode() {
        return this.f19602a;
    }

    public List<List<CityInfo>> getSuggestWpCity() {
        return this.f19607f;
    }

    public List<List<PoiInfo>> getSuggestWpNode() {
        return this.f19604c;
    }

    public void setSuggestEndCity(List<CityInfo> list) {
        this.f19606e = list;
    }

    public void setSuggestEndNode(List<PoiInfo> list) {
        this.f19603b = list;
    }

    public void setSuggestStartCity(List<CityInfo> list) {
        this.f19605d = list;
    }

    public void setSuggestStartNode(List<PoiInfo> list) {
        this.f19602a = list;
    }

    public void setSuggestWpCity(List<List<CityInfo>> list) {
        this.f19607f = list;
    }

    public void setSuggestWpNode(List<List<PoiInfo>> list) {
        this.f19604c = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeList(this.f19602a);
        parcel.writeList(this.f19603b);
        parcel.writeList(this.f19604c);
        parcel.writeList(this.f19605d);
        parcel.writeList(this.f19606e);
        parcel.writeList(this.f19607f);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.SuggestAddrInfo$a */
    public static class C3896a implements Parcelable.Creator<SuggestAddrInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SuggestAddrInfo createFromParcel(Parcel parcel) {
            return new SuggestAddrInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SuggestAddrInfo[] newArray(int i10) {
            return new SuggestAddrInfo[i10];
        }
    }

    public SuggestAddrInfo() {
    }
}
