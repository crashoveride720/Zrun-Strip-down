package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.BusInfo;
import com.baidu.mapapi.search.core.CoachInfo;
import com.baidu.mapapi.search.core.PlaneInfo;
import com.baidu.mapapi.search.core.PriceInfo;
import com.baidu.mapapi.search.core.RouteLine;
import com.baidu.mapapi.search.core.RouteStep;
import com.baidu.mapapi.search.core.TrainInfo;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class MassTransitRouteLine extends RouteLine<TransitStep> implements Parcelable {
    public static final Parcelable.Creator<MassTransitRouteLine> CREATOR = new C3893a();

    /* JADX INFO: renamed from: i */
    private String f19563i;

    /* JADX INFO: renamed from: j */
    private double f19564j;

    /* JADX INFO: renamed from: k */
    private List<PriceInfo> f19565k;

    /* JADX INFO: renamed from: l */
    private List<List<TransitStep>> f19566l;

    public MassTransitRouteLine(Parcel parcel) {
        super(parcel);
        this.f19566l = null;
        int i10 = parcel.readInt();
        this.f19563i = parcel.readString();
        this.f19564j = parcel.readDouble();
        this.f19565k = parcel.createTypedArrayList(PriceInfo.CREATOR);
        if (i10 > 0) {
            this.f19566l = new ArrayList();
            for (int i11 = 0; i11 < i10; i11++) {
                this.f19566l.add(parcel.createTypedArrayList(TransitStep.CREATOR));
            }
        }
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getArriveTime() {
        return this.f19563i;
    }

    public List<List<TransitStep>> getNewSteps() {
        return this.f19566l;
    }

    public double getPrice() {
        return this.f19564j;
    }

    public List<PriceInfo> getPriceInfo() {
        return this.f19565k;
    }

    public void setArriveTime(String str) {
        this.f19563i = str;
    }

    public void setNewSteps(List<List<TransitStep>> list) {
        this.f19566l = list;
    }

    public void setPrice(double d10) {
        this.f19564j = d10;
    }

    public void setPriceInfo(List<PriceInfo> list) {
        this.f19565k = list;
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        List<List<TransitStep>> list = this.f19566l;
        parcel.writeInt(list == null ? 0 : list.size());
        parcel.writeString(this.f19563i);
        parcel.writeDouble(this.f19564j);
        parcel.writeTypedList(this.f19565k);
        Iterator<List<TransitStep>> it = this.f19566l.iterator();
        while (it.hasNext()) {
            parcel.writeTypedList(it.next());
        }
    }

    public static class TransitStep extends RouteStep implements Parcelable {
        public static final Parcelable.Creator<TransitStep> CREATOR = new C3892a();

        /* JADX INFO: renamed from: e */
        private List<TrafficCondition> f19567e;

        /* JADX INFO: renamed from: f */
        private LatLng f19568f;

        /* JADX INFO: renamed from: g */
        private LatLng f19569g;

        /* JADX INFO: renamed from: h */
        private TrainInfo f19570h;

        /* JADX INFO: renamed from: i */
        private PlaneInfo f19571i;

        /* JADX INFO: renamed from: j */
        private CoachInfo f19572j;

        /* JADX INFO: renamed from: k */
        private BusInfo f19573k;

        /* JADX INFO: renamed from: l */
        private StepVehicleInfoType f19574l;

        /* JADX INFO: renamed from: m */
        private String f19575m;

        /* JADX INFO: renamed from: n */
        private String f19576n;

        public enum StepVehicleInfoType {
            ESTEP_TRAIN(1),
            ESTEP_PLANE(2),
            ESTEP_BUS(3),
            ESTEP_DRIVING(4),
            ESTEP_WALK(5),
            ESTEP_COACH(6);


            /* JADX INFO: renamed from: a */
            private int f19577a;

            StepVehicleInfoType(int i10) {
                this.f19577a = i10;
            }

            public int getInt() {
                return this.f19577a;
            }
        }

        public TransitStep(Parcel parcel) {
            super(parcel);
            this.f19567e = parcel.createTypedArrayList(TrafficCondition.CREATOR);
            this.f19568f = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
            this.f19569g = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
            this.f19570h = (TrainInfo) parcel.readParcelable(TrainInfo.class.getClassLoader());
            this.f19571i = (PlaneInfo) parcel.readParcelable(PlaneInfo.class.getClassLoader());
            this.f19572j = (CoachInfo) parcel.readParcelable(CoachInfo.class.getClassLoader());
            this.f19573k = (BusInfo) parcel.readParcelable(BusInfo.class.getClassLoader());
            switch (parcel.readInt()) {
                case 1:
                    this.f19574l = StepVehicleInfoType.ESTEP_TRAIN;
                    break;
                case 2:
                    this.f19574l = StepVehicleInfoType.ESTEP_PLANE;
                    break;
                case 3:
                    this.f19574l = StepVehicleInfoType.ESTEP_BUS;
                    break;
                case 4:
                    this.f19574l = StepVehicleInfoType.ESTEP_DRIVING;
                    break;
                case 5:
                    this.f19574l = StepVehicleInfoType.ESTEP_WALK;
                    break;
                case 6:
                    this.f19574l = StepVehicleInfoType.ESTEP_COACH;
                    break;
            }
            this.f19575m = parcel.readString();
            this.f19576n = parcel.readString();
        }

        /* JADX INFO: renamed from: a */
        private List<LatLng> m17078a(String str) {
            String[] strArrSplit;
            ArrayList arrayList = new ArrayList();
            String[] strArrSplit2 = str.split(";");
            if (strArrSplit2 != null) {
                for (String str2 : strArrSplit2) {
                    if (str2 != null && str2 != "" && (strArrSplit = str2.split(SystemInfoUtil.COMMA)) != null && strArrSplit[1] != "" && strArrSplit[0] != "") {
                        LatLng latLng = new LatLng(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0]));
                        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                            latLng = CoordTrans.baiduToGcj(latLng);
                        }
                        arrayList.add(latLng);
                    }
                }
            }
            return arrayList;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public BusInfo getBusInfo() {
            return this.f19573k;
        }

        public CoachInfo getCoachInfo() {
            return this.f19572j;
        }

        public LatLng getEndLocation() {
            return this.f19569g;
        }

        public String getInstructions() {
            return this.f19575m;
        }

        public PlaneInfo getPlaneInfo() {
            return this.f19571i;
        }

        public LatLng getStartLocation() {
            return this.f19568f;
        }

        public List<TrafficCondition> getTrafficConditions() {
            return this.f19567e;
        }

        public TrainInfo getTrainInfo() {
            return this.f19570h;
        }

        public StepVehicleInfoType getVehileType() {
            return this.f19574l;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep
        public List<LatLng> getWayPoints() {
            if (this.mWayPoints == null) {
                this.mWayPoints = m17078a(this.f19576n);
            }
            return this.mWayPoints;
        }

        public void setBusInfo(BusInfo busInfo) {
            this.f19573k = busInfo;
        }

        public void setCoachInfo(CoachInfo coachInfo) {
            this.f19572j = coachInfo;
        }

        public void setEndLocation(LatLng latLng) {
            this.f19569g = latLng;
        }

        public void setInstructions(String str) {
            this.f19575m = str;
        }

        public void setPathString(String str) {
            this.f19576n = str;
        }

        public void setPlaneInfo(PlaneInfo planeInfo) {
            this.f19571i = planeInfo;
        }

        public void setStartLocation(LatLng latLng) {
            this.f19568f = latLng;
        }

        public void setTrafficConditions(List<TrafficCondition> list) {
            this.f19567e = list;
        }

        public void setTrainInfo(TrainInfo trainInfo) {
            this.f19570h = trainInfo;
        }

        public void setVehileType(StepVehicleInfoType stepVehicleInfoType) {
            this.f19574l = stepVehicleInfoType;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeTypedList(this.f19567e);
            parcel.writeParcelable(this.f19568f, i10);
            parcel.writeParcelable(this.f19569g, i10);
            parcel.writeParcelable(this.f19570h, i10);
            parcel.writeParcelable(this.f19571i, i10);
            parcel.writeParcelable(this.f19572j, i10);
            parcel.writeParcelable(this.f19573k, i10);
            parcel.writeInt(this.f19574l.getInt());
            parcel.writeString(this.f19575m);
            parcel.writeString(this.f19576n);
        }

        public static class TrafficCondition implements Parcelable {
            public static final Parcelable.Creator<TrafficCondition> CREATOR = new C3891a();

            /* JADX INFO: renamed from: a */
            private int f19578a;

            /* JADX INFO: renamed from: b */
            private int f19579b;

            public TrafficCondition(Parcel parcel) {
                this.f19578a = parcel.readInt();
                this.f19579b = parcel.readInt();
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public int getTrafficGeoCnt() {
                return this.f19579b;
            }

            public int getTrafficStatus() {
                return this.f19578a;
            }

            public void setTrafficGeoCnt(int i10) {
                this.f19579b = i10;
            }

            public void setTrafficStatus(int i10) {
                this.f19578a = i10;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f19578a);
                parcel.writeInt(this.f19579b);
            }

            /* JADX INFO: renamed from: com.baidu.mapapi.search.route.MassTransitRouteLine$TransitStep$TrafficCondition$a */
            public static class C3891a implements Parcelable.Creator<TrafficCondition> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public TrafficCondition createFromParcel(Parcel parcel) {
                    return new TrafficCondition(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public TrafficCondition[] newArray(int i10) {
                    return new TrafficCondition[i10];
                }
            }

            public TrafficCondition() {
            }
        }

        /* JADX INFO: renamed from: com.baidu.mapapi.search.route.MassTransitRouteLine$TransitStep$a */
        public static class C3892a implements Parcelable.Creator<TransitStep> {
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

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.MassTransitRouteLine$a */
    public static class C3893a implements Parcelable.Creator<MassTransitRouteLine> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MassTransitRouteLine createFromParcel(Parcel parcel) {
            return new MassTransitRouteLine(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MassTransitRouteLine[] newArray(int i10) {
            return new MassTransitRouteLine[i10];
        }
    }

    public MassTransitRouteLine() {
        this.f19566l = null;
    }
}
