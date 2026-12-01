package com.baidu.mapapi.search.recommendstop;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.RecommendStationStopInfo;
import com.baidu.mapapi.search.core.RecommendStopInfo;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RecommendStopResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<RecommendStopResult> CREATOR = new C3881a();

    /* JADX INFO: renamed from: a */
    private List<RecommendStopInfo> f19503a;

    /* JADX INFO: renamed from: b */
    private List<RecommendStationStopInfo> f19504b;

    public RecommendStopResult(Parcel parcel) {
        super(parcel);
        this.f19503a = parcel.createTypedArrayList(RecommendStopInfo.CREATOR);
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<RecommendStopInfo> getRecommendStopInfoList() {
        return this.f19503a;
    }

    public List<RecommendStationStopInfo> getStationInfoList() {
        return this.f19504b;
    }

    public void setRecommendStopInfoList(List<RecommendStopInfo> list) {
        this.f19503a = list;
    }

    public void setStationInfoList(List<RecommendStationStopInfo> list) {
        this.f19504b = list;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("RecommendStopResult: ");
        List<RecommendStopInfo> list = this.f19503a;
        if (list == null || list.isEmpty()) {
            stringBuffer.append("null");
        } else {
            for (int i10 = 0; i10 < this.f19503a.size(); i10++) {
                stringBuffer.append(" ");
                stringBuffer.append(i10);
                stringBuffer.append(" ");
                RecommendStopInfo recommendStopInfo = this.f19503a.get(i10);
                if (recommendStopInfo == null) {
                    stringBuffer.append("null");
                } else {
                    stringBuffer.append(recommendStopInfo.toString());
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeTypedList(this.f19503a);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.recommendstop.RecommendStopResult$a */
    public static class C3881a implements Parcelable.Creator<RecommendStopResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendStopResult createFromParcel(Parcel parcel) {
            return new RecommendStopResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendStopResult[] newArray(int i10) {
            return new RecommendStopResult[i10];
        }
    }

    public RecommendStopResult() {
    }
}
