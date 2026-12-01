package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class IntegralRouteResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<IntegralRouteResult> CREATOR = new C3890a();

    /* JADX INFO: renamed from: a */
    private List<WalkingRouteLine> f19561a;

    /* JADX INFO: renamed from: b */
    private List<IndoorRouteLine> f19562b;

    public IntegralRouteResult(Parcel parcel) {
        super(parcel);
        ArrayList arrayList = new ArrayList();
        this.f19561a = arrayList;
        parcel.readList(arrayList, WalkingRouteLine.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.f19562b = arrayList2;
        parcel.readList(arrayList2, IndoorRouteLine.class.getClassLoader());
    }

    public List<IndoorRouteLine> getIndoorRouteLines() {
        return this.f19562b;
    }

    public List<WalkingRouteLine> getRouteLines() {
        return this.f19561a;
    }

    public void setIndoorRouteLines(List<IndoorRouteLine> list) {
        this.f19562b = list;
    }

    public void setRouteLines(List<WalkingRouteLine> list) {
        this.f19561a = list;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeList(this.f19561a);
        parcel.writeTypedList(this.f19562b);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.IntegralRouteResult$a */
    public static class C3890a implements Parcelable.Creator<IntegralRouteResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IntegralRouteResult createFromParcel(Parcel parcel) {
            return new IntegralRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IntegralRouteResult[] newArray(int i10) {
            return new IntegralRouteResult[i10];
        }
    }

    public IntegralRouteResult() {
    }
}
