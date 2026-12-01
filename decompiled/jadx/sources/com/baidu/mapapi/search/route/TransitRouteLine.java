package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteLine;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.RouteStep;
import com.baidu.mapapi.search.core.TaxiInfo;
import com.baidu.mapapi.search.core.VehicleInfo;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class TransitRouteLine extends RouteLine<TransitStep> implements Parcelable {
    public static final Parcelable.Creator<TransitRouteLine> CREATOR = new C3898a();

    /* JADX INFO: renamed from: i */
    private TaxiInfo f19608i;

    public TransitRouteLine(Parcel parcel) {
        super(parcel);
        this.f19608i = (TaxiInfo) parcel.readParcelable(TaxiInfo.class.getClassLoader());
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Deprecated
    public TaxiInfo getTaxitInfo() {
        return this.f19608i;
    }

    public void setTaxitInfo(TaxiInfo taxiInfo) {
        this.f19608i = taxiInfo;
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.setType(RouteLine.TYPE.TRANSITSTEP);
        super.writeToParcel(parcel, i10);
        parcel.writeParcelable(this.f19608i, 1);
    }

    public static class TransitStep extends RouteStep implements Parcelable {
        public static final Parcelable.Creator<TransitStep> CREATOR = new C3897a();

        /* JADX INFO: renamed from: e */
        private VehicleInfo f19609e;

        /* JADX INFO: renamed from: f */
        private RouteNode f19610f;

        /* JADX INFO: renamed from: g */
        private RouteNode f19611g;

        /* JADX INFO: renamed from: h */
        private TransitRouteStepType f19612h;

        /* JADX INFO: renamed from: i */
        private String f19613i;

        /* JADX INFO: renamed from: j */
        private String f19614j;

        public enum TransitRouteStepType {
            BUSLINE,
            SUBWAY,
            WAKLING
        }

        public TransitStep(Parcel parcel) {
            super(parcel);
            this.f19609e = (VehicleInfo) parcel.readParcelable(VehicleInfo.class.getClassLoader());
            this.f19610f = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            this.f19611g = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            int i10 = parcel.readInt();
            this.f19612h = i10 == -1 ? null : TransitRouteStepType.values()[i10];
            this.f19613i = parcel.readString();
            this.f19614j = parcel.readString();
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public RouteNode getEntrance() {
            return this.f19610f;
        }

        public RouteNode getExit() {
            return this.f19611g;
        }

        public String getInstructions() {
            return this.f19613i;
        }

        public TransitRouteStepType getStepType() {
            return this.f19612h;
        }

        public VehicleInfo getVehicleInfo() {
            return this.f19609e;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep
        public List<LatLng> getWayPoints() {
            if (this.mWayPoints == null) {
                this.mWayPoints = CoordUtil.decodeLocationList(this.f19614j);
            }
            return this.mWayPoints;
        }

        public void setEntrace(RouteNode routeNode) {
            this.f19610f = routeNode;
        }

        public void setExit(RouteNode routeNode) {
            this.f19611g = routeNode;
        }

        public void setInstructions(String str) {
            this.f19613i = str;
        }

        public void setPathString(String str) {
            this.f19614j = str;
        }

        public void setStepType(TransitRouteStepType transitRouteStepType) {
            this.f19612h = transitRouteStepType;
        }

        public void setVehicleInfo(VehicleInfo vehicleInfo) {
            this.f19609e = vehicleInfo;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f19609e, 1);
            parcel.writeParcelable(this.f19610f, 1);
            parcel.writeParcelable(this.f19611g, 1);
            TransitRouteStepType transitRouteStepType = this.f19612h;
            parcel.writeInt(transitRouteStepType == null ? -1 : transitRouteStepType.ordinal());
            parcel.writeString(this.f19613i);
            parcel.writeString(this.f19614j);
        }

        /* JADX INFO: renamed from: com.baidu.mapapi.search.route.TransitRouteLine$TransitStep$a */
        public static class C3897a implements Parcelable.Creator<TransitStep> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public TransitStep createFromParcel(Parcel parcel) {
                return new TransitStep(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public TransitStep[] newArray(int i10) {
                return new TransitStep[i10];
            }
        }

        public TransitStep() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.TransitRouteLine$a */
    public static class C3898a implements Parcelable.Creator<TransitRouteLine> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitRouteLine createFromParcel(Parcel parcel) {
            return new TransitRouteLine(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitRouteLine[] newArray(int i10) {
            return new TransitRouteLine[i10];
        }
    }

    public TransitRouteLine() {
    }
}
