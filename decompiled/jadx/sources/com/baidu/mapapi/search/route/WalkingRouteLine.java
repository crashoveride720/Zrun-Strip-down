package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteLine;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.RouteStep;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WalkingRouteLine extends RouteLine<WalkingStep> implements Parcelable {
    public static final Parcelable.Creator<WalkingRouteLine> CREATOR = new C3901a();

    public WalkingRouteLine() {
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.baidu.mapapi.search.core.RouteLine
    public List<WalkingStep> getAllStep() {
        return super.getAllStep();
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.setType(RouteLine.TYPE.WALKSTEP);
        super.writeToParcel(parcel, 1);
    }

    public static class WalkingStep extends RouteStep implements Parcelable {
        public static final Parcelable.Creator<WalkingStep> CREATOR = new C3900a();

        /* JADX INFO: renamed from: e */
        private int f19620e;

        /* JADX INFO: renamed from: f */
        private RouteNode f19621f;

        /* JADX INFO: renamed from: g */
        private RouteNode f19622g;

        /* JADX INFO: renamed from: h */
        private String f19623h;

        /* JADX INFO: renamed from: i */
        private String f19624i;

        /* JADX INFO: renamed from: j */
        private String f19625j;

        /* JADX INFO: renamed from: k */
        private String f19626k;

        public WalkingStep(Parcel parcel) {
            super(parcel);
            this.f19620e = parcel.readInt();
            this.f19621f = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            this.f19622g = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            this.f19623h = parcel.readString();
            this.f19624i = parcel.readString();
            this.f19625j = parcel.readString();
            this.f19626k = parcel.readString();
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getDirection() {
            return this.f19620e;
        }

        public RouteNode getEntrance() {
            return this.f19621f;
        }

        public String getEntranceInstructions() {
            return this.f19624i;
        }

        public RouteNode getExit() {
            return this.f19622g;
        }

        public String getExitInstructions() {
            return this.f19625j;
        }

        public String getInstructions() {
            return this.f19626k;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep
        public List<LatLng> getWayPoints() {
            if (this.mWayPoints == null) {
                this.mWayPoints = CoordUtil.decodeLocationList(this.f19623h);
            }
            return this.mWayPoints;
        }

        public void setDirection(int i10) {
            this.f19620e = i10;
        }

        public void setEntrance(RouteNode routeNode) {
            this.f19621f = routeNode;
        }

        public void setEntranceInstructions(String str) {
            this.f19624i = str;
        }

        public void setExit(RouteNode routeNode) {
            this.f19622g = routeNode;
        }

        public void setExitInstructions(String str) {
            this.f19625j = str;
        }

        public void setInstructions(String str) {
            this.f19626k = str;
        }

        public void setPathString(String str) {
            this.f19623h = str;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, 1);
            parcel.writeInt(this.f19620e);
            parcel.writeParcelable(this.f19621f, 1);
            parcel.writeParcelable(this.f19622g, 1);
            parcel.writeString(this.f19623h);
            parcel.writeString(this.f19624i);
            parcel.writeString(this.f19625j);
            parcel.writeString(this.f19626k);
        }

        /* JADX INFO: renamed from: com.baidu.mapapi.search.route.WalkingRouteLine$WalkingStep$a */
        public static class C3900a implements Parcelable.Creator<WalkingStep> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public WalkingStep createFromParcel(Parcel parcel) {
                return new WalkingStep(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public WalkingStep[] newArray(int i10) {
                return new WalkingStep[i10];
            }
        }

        public WalkingStep() {
        }
    }

    public WalkingRouteLine(Parcel parcel) {
        super(parcel);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.WalkingRouteLine$a */
    public static class C3901a implements Parcelable.Creator<WalkingRouteLine> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WalkingRouteLine createFromParcel(Parcel parcel) {
            return new WalkingRouteLine(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WalkingRouteLine[] newArray(int i10) {
            return new WalkingRouteLine[i10];
        }
    }
}
