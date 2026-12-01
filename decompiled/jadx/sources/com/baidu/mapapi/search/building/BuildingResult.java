package com.baidu.mapapi.search.building;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.BuildingInfo;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BuildingResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<BuildingResult> CREATOR = new C3846a();

    /* JADX INFO: renamed from: a */
    private List<BuildingInfo> f19306a;

    /* JADX INFO: renamed from: b */
    private int f19307b;

    /* JADX INFO: renamed from: c */
    private double f19308c;

    public BuildingResult(Parcel parcel) {
        this.f19306a = parcel.createTypedArrayList(BuildingInfo.CREATOR);
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<BuildingInfo> getBuildingList() {
        return this.f19306a;
    }

    public double getDistance() {
        return this.f19308c;
    }

    public int getRelation() {
        return this.f19307b;
    }

    public void setBuildingList(List<BuildingInfo> list) {
        this.f19306a = list;
    }

    public void setDistance(double d10) {
        this.f19308c = d10;
    }

    public void setRelation(int i10) {
        this.f19307b = i10;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("BuidingResult: ");
        List<BuildingInfo> list = this.f19306a;
        if (list == null || list.isEmpty()) {
            stringBuffer.append("null");
        } else {
            for (int i10 = 0; i10 < this.f19306a.size(); i10++) {
                stringBuffer.append(" ");
                stringBuffer.append(i10);
                stringBuffer.append(" ");
                BuildingInfo buildingInfo = this.f19306a.get(i10);
                if (buildingInfo == null) {
                    stringBuffer.append("null");
                } else {
                    stringBuffer.append(buildingInfo.toString());
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeTypedList(this.f19306a);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.building.BuildingResult$a */
    public static class C3846a implements Parcelable.Creator<BuildingResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BuildingResult createFromParcel(Parcel parcel) {
            return new BuildingResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BuildingResult[] newArray(int i10) {
            return new BuildingResult[i10];
        }
    }

    public BuildingResult() {
    }
}
