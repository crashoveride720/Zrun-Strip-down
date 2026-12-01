package com.baidu.mapapi.search.aoi;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.AoiInfo;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AoiResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<AoiResult> CREATOR = new C3845a();

    /* JADX INFO: renamed from: a */
    private List<AoiInfo> f19303a;

    public AoiResult(Parcel parcel) {
        this.f19303a = parcel.createTypedArrayList(AoiInfo.CREATOR);
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<AoiInfo> getAoiList() {
        return this.f19303a;
    }

    public void setAoiList(List<AoiInfo> list) {
        this.f19303a = list;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("AoiResult: ");
        List<AoiInfo> list = this.f19303a;
        if (list == null || list.isEmpty()) {
            stringBuffer.append("null");
        } else {
            for (int i10 = 0; i10 < this.f19303a.size(); i10++) {
                stringBuffer.append(" ");
                stringBuffer.append(i10);
                stringBuffer.append(" ");
                AoiInfo aoiInfo = this.f19303a.get(i10);
                if (aoiInfo == null) {
                    stringBuffer.append("null");
                } else {
                    stringBuffer.append(aoiInfo.toString());
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeTypedList(this.f19303a);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.aoi.AoiResult$a */
    public static class C3845a implements Parcelable.Creator<AoiResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AoiResult createFromParcel(Parcel parcel) {
            return new AoiResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AoiResult[] newArray(int i10) {
            return new AoiResult[i10];
        }
    }

    public AoiResult() {
    }
}
