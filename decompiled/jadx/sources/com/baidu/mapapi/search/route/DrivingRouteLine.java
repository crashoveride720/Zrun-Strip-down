package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteLine;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.RouteStep;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DrivingRouteLine extends RouteLine<DrivingStep> implements Parcelable {
    public static final Parcelable.Creator<DrivingRouteLine> CREATOR = new C3886a();

    /* JADX INFO: renamed from: i */
    private boolean f19522i;

    /* JADX INFO: renamed from: j */
    private List<RouteNode> f19523j;

    /* JADX INFO: renamed from: k */
    private int f19524k;

    /* JADX INFO: renamed from: l */
    private int f19525l;

    /* JADX INFO: renamed from: m */
    private int f19526m;

    public DrivingRouteLine(Parcel parcel) {
        super(parcel);
        this.f19522i = parcel.readByte() != 0;
        ArrayList arrayList = new ArrayList();
        this.f19523j = arrayList;
        parcel.readList(arrayList, RouteNode.class.getClassLoader());
        this.f19524k = parcel.readInt();
        this.f19525l = parcel.readInt();
        this.f19526m = parcel.readInt();
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCongestionDistance() {
        return this.f19524k;
    }

    public int getLightNum() {
        return this.f19525l;
    }

    public int getToll() {
        return this.f19526m;
    }

    public List<RouteNode> getWayPoints() {
        return this.f19523j;
    }

    @Deprecated
    public boolean isSupportTraffic() {
        return this.f19522i;
    }

    public void setCongestionDistance(int i10) {
        this.f19524k = i10;
    }

    public void setLightNum(int i10) {
        this.f19525l = i10;
    }

    public void setSupportTraffic(boolean z10) {
        this.f19522i = z10;
    }

    public void setToll(int i10) {
        this.f19526m = i10;
    }

    public void setWayPoints(List<RouteNode> list) {
        this.f19523j = list;
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.setType(RouteLine.TYPE.DRIVESTEP);
        super.writeToParcel(parcel, i10);
        parcel.writeByte(this.f19522i ? (byte) 1 : (byte) 0);
        parcel.writeList(this.f19523j);
        parcel.writeInt(this.f19524k);
        parcel.writeInt(this.f19525l);
        parcel.writeInt(this.f19526m);
    }

    public static class DrivingStep extends RouteStep implements Parcelable {
        public static final Parcelable.Creator<DrivingStep> CREATOR = new C3885a();

        /* JADX INFO: renamed from: e */
        private int f19527e;

        /* JADX INFO: renamed from: f */
        private RouteNode f19528f;

        /* JADX INFO: renamed from: g */
        private RouteNode f19529g;

        /* JADX INFO: renamed from: h */
        private String f19530h;

        /* JADX INFO: renamed from: i */
        private String f19531i;

        /* JADX INFO: renamed from: j */
        private String f19532j;

        /* JADX INFO: renamed from: k */
        private String f19533k;

        /* JADX INFO: renamed from: l */
        private int f19534l;

        /* JADX INFO: renamed from: m */
        List<LatLng> f19535m;

        /* JADX INFO: renamed from: n */
        int[] f19536n;

        /* JADX INFO: renamed from: o */
        private int f19537o;

        /* JADX INFO: renamed from: p */
        private String f19538p;

        public DrivingStep(Parcel parcel) {
            super(parcel);
            this.f19527e = parcel.readInt();
            this.f19528f = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            this.f19529g = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            this.f19530h = parcel.readString();
            this.f19531i = parcel.readString();
            this.f19532j = parcel.readString();
            this.f19533k = parcel.readString();
            this.f19534l = parcel.readInt();
            this.f19535m = parcel.createTypedArrayList(LatLng.CREATOR);
            this.f19536n = parcel.createIntArray();
            this.f19537o = parcel.readInt();
            this.f19538p = parcel.readString();
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getDirection() {
            return this.f19527e;
        }

        public RouteNode getEntrance() {
            return this.f19528f;
        }

        public String getEntranceInstructions() {
            return this.f19531i;
        }

        public RouteNode getExit() {
            return this.f19529g;
        }

        public String getExitInstructions() {
            return this.f19532j;
        }

        public String getInstructions() {
            return this.f19533k;
        }

        public int getNumTurns() {
            return this.f19534l;
        }

        public int getRoadLevel() {
            return this.f19537o;
        }

        public String getRoadName() {
            return this.f19538p;
        }

        public int[] getTrafficList() {
            return this.f19536n;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep
        public List<LatLng> getWayPoints() {
            if (this.mWayPoints == null) {
                this.mWayPoints = CoordUtil.decodeLocationList(this.f19530h);
            }
            return this.f19535m;
        }

        public void setDirection(int i10) {
            this.f19527e = i10;
        }

        public void setEntrance(RouteNode routeNode) {
            this.f19528f = routeNode;
        }

        public void setEntranceInstructions(String str) {
            this.f19531i = str;
        }

        public void setExit(RouteNode routeNode) {
            this.f19529g = routeNode;
        }

        public void setExitInstructions(String str) {
            this.f19532j = str;
        }

        public void setInstructions(String str) {
            this.f19533k = str;
        }

        public void setNumTurns(int i10) {
            this.f19534l = i10;
        }

        public void setPathList(List<LatLng> list) {
            this.f19535m = list;
        }

        public void setPathString(String str) {
            this.f19530h = str;
        }

        public void setRoadLevel(int i10) {
            this.f19537o = i10;
        }

        public void setRoadName(String str) {
            this.f19538p = str;
        }

        public void setTrafficList(int[] iArr) {
            this.f19536n = iArr;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f19527e);
            parcel.writeParcelable(this.f19528f, 1);
            parcel.writeParcelable(this.f19529g, 1);
            parcel.writeString(this.f19530h);
            parcel.writeString(this.f19531i);
            parcel.writeString(this.f19532j);
            parcel.writeString(this.f19533k);
            parcel.writeInt(this.f19534l);
            parcel.writeTypedList(this.f19535m);
            parcel.writeIntArray(this.f19536n);
            parcel.writeInt(this.f19537o);
            parcel.writeString(this.f19538p);
        }

        /* JADX INFO: renamed from: com.baidu.mapapi.search.route.DrivingRouteLine$DrivingStep$a */
        public static class C3885a implements Parcelable.Creator<DrivingStep> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public DrivingStep createFromParcel(Parcel parcel) {
                return new DrivingStep(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public DrivingStep[] newArray(int i10) {
                return new DrivingStep[i10];
            }
        }

        public DrivingStep() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.DrivingRouteLine$a */
    public static class C3886a implements Parcelable.Creator<DrivingRouteLine> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrivingRouteLine createFromParcel(Parcel parcel) {
            return new DrivingRouteLine(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrivingRouteLine[] newArray(int i10) {
            return new DrivingRouteLine[i10];
        }
    }

    public DrivingRouteLine() {
    }
}
