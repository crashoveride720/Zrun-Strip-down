package com.baidu.mapapi.search.poi;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.CityInfo;
import com.baidu.mapapi.search.core.PoiInfo;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PoiResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<PoiResult> CREATOR = new C3880a();

    /* JADX INFO: renamed from: a */
    private int f19490a;

    /* JADX INFO: renamed from: b */
    private int f19491b;

    /* JADX INFO: renamed from: c */
    private int f19492c;

    /* JADX INFO: renamed from: d */
    private int f19493d;

    /* JADX INFO: renamed from: e */
    private List<PoiInfo> f19494e;

    /* JADX INFO: renamed from: f */
    private boolean f19495f;

    /* JADX INFO: renamed from: g */
    private List<PoiAddrInfo> f19496g;

    /* JADX INFO: renamed from: h */
    private List<CityInfo> f19497h;

    /* JADX INFO: renamed from: i */
    private String f19498i;

    /* JADX INFO: renamed from: j */
    private String f19499j;

    public PoiResult(Parcel parcel) {
        super(parcel);
        this.f19490a = 0;
        this.f19491b = 0;
        this.f19492c = 0;
        this.f19493d = 0;
        this.f19495f = false;
        this.f19490a = parcel.readInt();
        this.f19491b = parcel.readInt();
        this.f19492c = parcel.readInt();
        this.f19493d = parcel.readInt();
        this.f19494e = parcel.createTypedArrayList(PoiInfo.CREATOR);
        this.f19495f = parcel.readByte() != 0;
        this.f19497h = parcel.createTypedArrayList(CityInfo.CREATOR);
        this.f19499j = parcel.readString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<PoiAddrInfo> getAllAddr() {
        return this.f19496g;
    }

    public List<PoiInfo> getAllPoi() {
        return this.f19494e;
    }

    public int getCurrentPageCapacity() {
        return this.f19492c;
    }

    public int getCurrentPageNum() {
        return this.f19490a;
    }

    public String getQueryType() {
        return this.f19499j;
    }

    public String getResultType() {
        return this.f19498i;
    }

    @Deprecated
    public List<CityInfo> getSuggestCityList() {
        return this.f19497h;
    }

    public int getTotalPageNum() {
        return this.f19491b;
    }

    public int getTotalPoiNum() {
        return this.f19493d;
    }

    public boolean isHasAddrInfo() {
        return this.f19495f;
    }

    public void setAddrInfo(List<PoiAddrInfo> list) {
        this.f19496g = list;
    }

    public void setCurrentPageCapacity(int i10) {
        this.f19492c = i10;
    }

    public void setCurrentPageNum(int i10) {
        this.f19490a = i10;
    }

    public void setHasAddrInfo(boolean z10) {
        this.f19495f = z10;
    }

    public void setPoiInfo(List<PoiInfo> list) {
        this.f19494e = list;
    }

    public void setQueryType(String str) {
        this.f19499j = str;
    }

    public void setResultType(String str) {
        this.f19498i = str;
    }

    @Deprecated
    public void setSuggestCityList(List<CityInfo> list) {
        this.f19497h = list;
    }

    public void setTotalPageNum(int i10) {
        this.f19491b = i10;
    }

    public void setTotalPoiNum(int i10) {
        this.f19493d = i10;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeInt(this.f19490a);
        parcel.writeInt(this.f19491b);
        parcel.writeInt(this.f19492c);
        parcel.writeInt(this.f19493d);
        parcel.writeTypedList(this.f19494e);
        parcel.writeByte(this.f19495f ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.f19497h);
        parcel.writeString(this.f19499j);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.poi.PoiResult$a */
    public static class C3880a implements Parcelable.Creator<PoiResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiResult createFromParcel(Parcel parcel) {
            return new PoiResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiResult[] newArray(int i10) {
            return new PoiResult[i10];
        }
    }

    public PoiResult(SearchResult.ERRORNO errorno) {
        super(errorno);
        this.f19490a = 0;
        this.f19491b = 0;
        this.f19492c = 0;
        this.f19493d = 0;
        this.f19495f = false;
    }

    public PoiResult() {
        this.f19490a = 0;
        this.f19491b = 0;
        this.f19492c = 0;
        this.f19493d = 0;
        this.f19495f = false;
    }
}
