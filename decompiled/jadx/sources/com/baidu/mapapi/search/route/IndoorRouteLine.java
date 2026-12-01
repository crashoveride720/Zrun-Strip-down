package com.baidu.mapapi.search.route;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteLine;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.RouteStep;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ParcelCreator"})
public class IndoorRouteLine extends RouteLine<IndoorRouteStep> {
    public static final Parcelable.Creator<IndoorRouteLine> CREATOR = new C3888a();

    public static class IndoorRouteStep extends RouteStep {

        /* JADX INFO: renamed from: e */
        private RouteNode f19549e;

        /* JADX INFO: renamed from: f */
        private RouteNode f19550f;

        /* JADX INFO: renamed from: g */
        private String f19551g;

        /* JADX INFO: renamed from: h */
        private String f19552h;

        /* JADX INFO: renamed from: i */
        private String f19553i;

        /* JADX INFO: renamed from: j */
        private List<IndoorStepNode> f19554j;

        /* JADX INFO: renamed from: k */
        private List<Double> f19555k;

        public static class IndoorStepNode {

            /* JADX INFO: renamed from: a */
            private String f19556a;

            /* JADX INFO: renamed from: b */
            private int f19557b;

            /* JADX INFO: renamed from: c */
            private LatLng f19558c;

            /* JADX INFO: renamed from: d */
            private String f19559d;

            public String getDetail() {
                return this.f19559d;
            }

            public LatLng getLocation() {
                return this.f19558c;
            }

            public String getName() {
                return this.f19556a;
            }

            public int getType() {
                return this.f19557b;
            }

            public void setDetail(String str) {
                this.f19559d = str;
            }

            public void setLocation(LatLng latLng) {
                this.f19558c = latLng;
            }

            public void setName(String str) {
                this.f19556a = str;
            }

            public void setType(int i10) {
                this.f19557b = i10;
            }
        }

        /* JADX INFO: renamed from: a */
        private List<LatLng> m17070a(List<Double> list) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10 += 2) {
                arrayList.add(new LatLng(list.get(i10).doubleValue(), list.get(i10 + 1).doubleValue()));
            }
            return arrayList;
        }

        public String getBuildingId() {
            return this.f19553i;
        }

        public RouteNode getEntrace() {
            return this.f19549e;
        }

        public RouteNode getExit() {
            return this.f19550f;
        }

        public String getFloorId() {
            return this.f19552h;
        }

        public String getInstructions() {
            return this.f19551g;
        }

        public List<IndoorStepNode> getStepNodes() {
            return this.f19554j;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep
        public List<LatLng> getWayPoints() {
            if (this.mWayPoints == null) {
                this.mWayPoints = m17070a(this.f19555k);
            }
            return this.mWayPoints;
        }

        public void setBuildingId(String str) {
            this.f19553i = str;
        }

        public void setEntrace(RouteNode routeNode) {
            this.f19549e = routeNode;
        }

        public void setExit(RouteNode routeNode) {
            this.f19550f = routeNode;
        }

        public void setFloorId(String str) {
            this.f19552h = str;
        }

        public void setInstructions(String str) {
            this.f19551g = str;
        }

        public void setPath(List<Double> list) {
            this.f19555k = list;
        }

        public void setStepNodes(List<IndoorStepNode> list) {
            this.f19554j = list;
        }
    }

    public IndoorRouteLine() {
        setType(RouteLine.TYPE.WALKSTEP);
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.baidu.mapapi.search.core.RouteLine
    public List<IndoorRouteStep> getAllStep() {
        return super.getAllStep();
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.route.IndoorRouteLine$a */
    public static class C3888a implements Parcelable.Creator<IndoorRouteLine> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IndoorRouteLine createFromParcel(Parcel parcel) {
            return new IndoorRouteLine(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IndoorRouteLine[] newArray(int i10) {
            return new IndoorRouteLine[i10];
        }
    }

    public IndoorRouteLine(Parcel parcel) {
        super(parcel);
    }
}
