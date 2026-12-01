package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class IndoorRouteResult extends SearchResult {
    public static final Parcelable.Creator<IndoorRouteResult> CREATOR = new C3889a();

    /* JADX INFO: renamed from: a */
    private List<IndoorRouteLine> f19560a;

    public IndoorRouteResult(Parcel parcel) {
        super(parcel);
        this.f19560a = parcel.createTypedArrayList(IndoorRouteLine.CREATOR);
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<IndoorRouteLine> getRouteLines() {
        return this.f19560a;
    }

    public void setRouteLines(List<IndoorRouteLine> list) {
        this.f19560a = list;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeTypedList(this.f19560a);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.IndoorRouteResult$a */
    public static class C3889a implements Parcelable.Creator<IndoorRouteResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IndoorRouteResult createFromParcel(Parcel parcel) {
            return new IndoorRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IndoorRouteResult[] newArray(int i10) {
            return new IndoorRouteResult[i10];
        }
    }

    public IndoorRouteResult() {
    }
}
