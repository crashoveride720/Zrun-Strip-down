package com.baidu.navisdk.adapter.struct;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BNRouteDetail implements Parcelable {
    public static final Parcelable.Creator<BNRouteDetail> CREATOR = new Parcelable.Creator<BNRouteDetail>() { // from class: com.baidu.navisdk.adapter.struct.BNRouteDetail.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BNRouteDetail createFromParcel(Parcel parcel) {
            return new BNRouteDetail(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BNRouteDetail[] newArray(int i10) {
            return new BNRouteDetail[i10];
        }
    };
    private String description;
    private int iconId;
    private int index;
    private List<RoadCondition> roadConditions;

    private BNRouteDetail(Parcel parcel) {
        this.index = parcel.readInt();
        this.iconId = parcel.readInt();
        this.description = parcel.readString();
        this.roadConditions = parcel.createTypedArrayList(RoadCondition.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDescription() {
        return this.description;
    }

    public int getIconId() {
        return this.iconId;
    }

    public int getIndex() {
        return this.index;
    }

    public List<RoadCondition> getRoadConditions() {
        return this.roadConditions;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setIconId(int i10) {
        this.iconId = i10;
    }

    public void setIndex(int i10) {
        this.index = i10;
    }

    public void setRoadConditions(List<RoadCondition> list) {
        this.roadConditions = list;
    }

    public String toString() {
        return "BNRouteDetail{index=" + this.index + ", iconId=" + this.iconId + ", description=" + this.description + ", roadConditions=" + this.roadConditions + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.index);
        parcel.writeInt(this.iconId);
        parcel.writeString(this.description);
        parcel.writeTypedList(this.roadConditions);
    }

    public static class RoadCondition implements Parcelable {
        public static final Parcelable.Creator<RoadCondition> CREATOR = new Parcelable.Creator<RoadCondition>() { // from class: com.baidu.navisdk.adapter.struct.BNRouteDetail.RoadCondition.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public RoadCondition createFromParcel(Parcel parcel) {
                return new RoadCondition(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public RoadCondition[] newArray(int i10) {
                return new RoadCondition[i10];
            }
        };
        private static final int ROAD_CONDITION_TYPE_INVALID = 0;
        private static final int ROAD_CONDITION_TYPE_OBSTRUCTION = 3;
        private static final int ROAD_CONDITION_TYPE_SLOW = 2;
        private static final int ROAD_CONDITION_TYPE_STRAIGHTWAY = 1;
        private static final int ROAD_CONDITION_TYPE_VERY_OBSTRUCTION = 4;
        public List<LatLng> points;
        public int status;

        public RoadCondition(Parcel parcel) {
            this.points = parcel.createTypedArrayList(LatLng.CREATOR);
            this.status = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("RoadCondition{status=" + this.status + ", points[");
            Iterator<LatLng> it = this.points.iterator();
            while (it.hasNext()) {
                sb2.append("{" + it.next() + "},");
            }
            if (sb2.charAt(sb2.length() - 1) == ',') {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            sb2.append("]}");
            return sb2.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeTypedList(this.points);
            parcel.writeInt(this.status);
        }

        public RoadCondition(List<LatLng> list, int i10) {
            this.points = list;
            this.status = i10;
        }
    }

    public BNRouteDetail() {
    }
}
