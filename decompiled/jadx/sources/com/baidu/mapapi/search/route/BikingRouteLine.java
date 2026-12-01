package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteLine;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.RouteStep;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BikingRouteLine extends RouteLine<BikingStep> implements Parcelable {
    public static final Parcelable.Creator<BikingRouteLine> CREATOR = new C3883a();

    public BikingRouteLine() {
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.baidu.mapapi.search.core.RouteLine
    public List<BikingStep> getAllStep() {
        return super.getAllStep();
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.setType(RouteLine.TYPE.BIKINGSTEP);
        super.writeToParcel(parcel, 1);
    }

    public static class BikingStep extends RouteStep implements Parcelable {
        public static final Parcelable.Creator<BikingStep> CREATOR = new C3882a();

        /* JADX INFO: renamed from: e */
        private int f19508e;

        /* JADX INFO: renamed from: f */
        private RouteNode f19509f;

        /* JADX INFO: renamed from: g */
        private RouteNode f19510g;

        /* JADX INFO: renamed from: h */
        private String f19511h;

        /* JADX INFO: renamed from: i */
        private String f19512i;

        /* JADX INFO: renamed from: j */
        private String f19513j;

        /* JADX INFO: renamed from: k */
        private String f19514k;

        /* JADX INFO: renamed from: l */
        private String f19515l;

        /* JADX INFO: renamed from: m */
        private String f19516m;

        /* JADX INFO: renamed from: n */
        private int f19517n;

        public BikingStep(Parcel parcel) {
            super(parcel);
            this.f19508e = parcel.readInt();
            this.f19509f = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            this.f19510g = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            this.f19511h = parcel.readString();
            this.f19512i = parcel.readString();
            this.f19513j = parcel.readString();
            this.f19514k = parcel.readString();
            this.f19515l = parcel.readString();
        }

        /* JADX INFO: renamed from: a */
        private List<LatLng> m17055a(String str) {
            if (str != null && str.length() != 0) {
                ArrayList arrayList = new ArrayList();
                String[] strArrSplit = str.split(";");
                if (strArrSplit != null && strArrSplit.length != 0) {
                    for (String str2 : strArrSplit) {
                        String[] strArrSplit2 = str2.split(SystemInfoUtil.COMMA);
                        if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                            LatLng latLng = new LatLng(Double.valueOf(strArrSplit2[1]).doubleValue(), Double.valueOf(strArrSplit2[0]).doubleValue());
                            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                                latLng = CoordTrans.baiduToGcj(latLng);
                            }
                            arrayList.add(latLng);
                        }
                    }
                    return arrayList;
                }
            }
            return null;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getDirection() {
            return this.f19508e;
        }

        public RouteNode getEntrance() {
            return this.f19509f;
        }

        public String getEntranceInstructions() {
            return this.f19512i;
        }

        public RouteNode getExit() {
            return this.f19510g;
        }

        public String getExitInstructions() {
            return this.f19513j;
        }

        public String getInstructions() {
            return this.f19514k;
        }

        public String getRestrictionsInfo() {
            return this.f19516m;
        }

        public int getRestrictionsStatus() {
            return this.f19517n;
        }

        public String getTurnType() {
            return this.f19515l;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep
        public List<LatLng> getWayPoints() {
            if (this.mWayPoints == null) {
                this.mWayPoints = m17055a(this.f19511h);
            }
            return this.mWayPoints;
        }

        public void setDirection(int i10) {
            this.f19508e = i10;
        }

        public void setEntrance(RouteNode routeNode) {
            this.f19509f = routeNode;
        }

        public void setEntranceInstructions(String str) {
            this.f19512i = str;
        }

        public void setExit(RouteNode routeNode) {
            this.f19510g = routeNode;
        }

        public void setExitInstructions(String str) {
            this.f19513j = str;
        }

        public void setInstructions(String str) {
            this.f19514k = str;
        }

        public void setPathString(String str) {
            this.f19511h = str;
        }

        public void setRestrictionsInfo(String str) {
            this.f19516m = str;
        }

        public void setRestrictionsStatus(int i10) {
            this.f19517n = i10;
        }

        public void setTurnType(String str) {
            this.f19515l = str;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, 1);
            parcel.writeInt(this.f19508e);
            parcel.writeParcelable(this.f19509f, 1);
            parcel.writeParcelable(this.f19510g, 1);
            parcel.writeString(this.f19511h);
            parcel.writeString(this.f19512i);
            parcel.writeString(this.f19513j);
            parcel.writeString(this.f19514k);
            parcel.writeString(this.f19515l);
        }

        /* JADX INFO: renamed from: com.baidu.mapapi.search.route.BikingRouteLine$BikingStep$a */
        public static class C3882a implements Parcelable.Creator<BikingStep> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public BikingStep createFromParcel(Parcel parcel) {
                return new BikingStep(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public BikingStep[] newArray(int i10) {
                return new BikingStep[i10];
            }
        }

        public BikingStep() {
        }
    }

    public BikingRouteLine(Parcel parcel) {
        super(parcel);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.BikingRouteLine$a */
    public static class C3883a implements Parcelable.Creator<BikingRouteLine> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BikingRouteLine createFromParcel(Parcel parcel) {
            return new BikingRouteLine(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BikingRouteLine[] newArray(int i10) {
            return new BikingRouteLine[i10];
        }
    }
}
