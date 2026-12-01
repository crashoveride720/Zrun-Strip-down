package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.RouteStep;
import com.baidu.mapapi.search.route.BikingRouteLine;
import com.baidu.mapapi.search.route.DrivingRouteLine;
import com.baidu.mapapi.search.route.TransitRouteLine;
import com.baidu.mapapi.search.route.WalkingRouteLine;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RouteLine<T extends RouteStep> implements Parcelable {

    /* JADX INFO: renamed from: a */
    private RouteNode f19380a;

    /* JADX INFO: renamed from: b */
    private RouteNode f19381b;

    /* JADX INFO: renamed from: c */
    private String f19382c;

    /* JADX INFO: renamed from: d */
    private List<T> f19383d;

    /* JADX INFO: renamed from: e */
    private int f19384e;

    /* JADX INFO: renamed from: f */
    private int f19385f;

    /* JADX INFO: renamed from: g */
    private C3867a f19386g;

    /* JADX INFO: renamed from: h */
    TYPE f19387h;

    public RouteLine(Parcel parcel) {
        int i10 = parcel.readInt();
        this.f19380a = (RouteNode) parcel.readValue(RouteNode.class.getClassLoader());
        this.f19381b = (RouteNode) parcel.readValue(RouteNode.class.getClassLoader());
        this.f19382c = parcel.readString();
        if (i10 == 0) {
            this.f19383d = parcel.createTypedArrayList(DrivingRouteLine.DrivingStep.CREATOR);
        } else if (i10 == 1) {
            this.f19383d = parcel.createTypedArrayList(TransitRouteLine.TransitStep.CREATOR);
        } else if (i10 == 2) {
            this.f19383d = parcel.createTypedArrayList(WalkingRouteLine.WalkingStep.CREATOR);
        } else if (i10 == 3) {
            this.f19383d = parcel.createTypedArrayList(BikingRouteLine.BikingStep.CREATOR);
        }
        this.f19384e = parcel.readInt();
        this.f19385f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<T> getAllStep() {
        return this.f19383d;
    }

    public int getDistance() {
        return this.f19384e;
    }

    public int getDuration() {
        return this.f19385f;
    }

    public C3867a getLegLinked() {
        return this.f19386g;
    }

    public RouteNode getStarting() {
        return this.f19380a;
    }

    public RouteNode getTerminal() {
        return this.f19381b;
    }

    public String getTitle() {
        return this.f19382c;
    }

    public TYPE getType() {
        return this.f19387h;
    }

    public void setDistance(int i10) {
        this.f19384e = i10;
    }

    public void setDuration(int i10) {
        this.f19385f = i10;
    }

    public void setLegLinked(C3867a c3867a) {
        this.f19386g = c3867a;
    }

    public void setStarting(RouteNode routeNode) {
        this.f19380a = routeNode;
    }

    public void setSteps(List<T> list) {
        this.f19383d = list;
    }

    public void setTerminal(RouteNode routeNode) {
        this.f19381b = routeNode;
    }

    public void setTitle(String str) {
        this.f19382c = str;
    }

    public void setType(TYPE type) {
        this.f19387h = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        TYPE type = this.f19387h;
        if (type != null) {
            parcel.writeInt(type.m17008a());
        } else {
            parcel.writeInt(10);
        }
        parcel.writeValue(this.f19380a);
        parcel.writeValue(this.f19381b);
        parcel.writeString(this.f19382c);
        if (this.f19387h != null) {
            parcel.writeTypedList(this.f19383d);
        }
        parcel.writeInt(this.f19384e);
        parcel.writeInt(this.f19385f);
    }

    public enum TYPE {
        DRIVESTEP(0),
        TRANSITSTEP(1),
        WALKSTEP(2),
        BIKINGSTEP(3);


        /* JADX INFO: renamed from: b */
        private int f19389b;

        TYPE(int i10) {
            this.f19389b = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public int m17008a() {
            return this.f19389b;
        }
    }

    public RouteLine() {
    }
}
