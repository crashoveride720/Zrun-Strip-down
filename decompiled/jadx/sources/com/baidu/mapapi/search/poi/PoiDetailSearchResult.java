package com.baidu.mapapi.search.poi;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.PoiDetailInfo;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PoiDetailSearchResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<PoiDetailSearchResult> CREATOR = new C3876a();

    /* JADX INFO: renamed from: a */
    private List<PoiDetailInfo> f19468a;

    public PoiDetailSearchResult(Parcel parcel) {
        super(parcel);
        this.f19468a = parcel.createTypedArrayList(PoiDetailInfo.CREATOR);
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<PoiDetailInfo> getPoiDetailInfoList() {
        return this.f19468a;
    }

    public void setPoiDetailInfoList(List<PoiDetailInfo> list) {
        this.f19468a = list;
    }

    public String toString() {
        List<PoiDetailInfo> list = this.f19468a;
        if (list == null || list.isEmpty()) {
            return "PoiDetailSearchResult is null";
        }
        StringBuffer stringBuffer = new StringBuffer("PoiDetailSearchResult:");
        for (int i10 = 0; i10 < this.f19468a.size(); i10++) {
            stringBuffer.append(" ");
            stringBuffer.append(i10);
            stringBuffer.append(" ");
            PoiDetailInfo poiDetailInfo = this.f19468a.get(i10);
            if (poiDetailInfo != null) {
                stringBuffer.append(poiDetailInfo.toString());
            } else {
                stringBuffer.append("null");
            }
        }
        return stringBuffer.toString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeTypedList(this.f19468a);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.poi.PoiDetailSearchResult$a */
    public static class C3876a implements Parcelable.Creator<PoiDetailSearchResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiDetailSearchResult createFromParcel(Parcel parcel) {
            return new PoiDetailSearchResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiDetailSearchResult[] newArray(int i10) {
            return new PoiDetailSearchResult[i10];
        }
    }

    public PoiDetailSearchResult(SearchResult.ERRORNO errorno) {
        super(errorno);
    }

    public PoiDetailSearchResult() {
    }
}
