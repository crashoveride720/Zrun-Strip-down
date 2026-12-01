package com.baidu.mapapi.search.busline;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.RouteStep;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BusLineResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<BusLineResult> CREATOR = new C3847a();

    /* JADX INFO: renamed from: a */
    private String f19311a;

    /* JADX INFO: renamed from: b */
    private String f19312b;

    /* JADX INFO: renamed from: c */
    private String f19313c;

    /* JADX INFO: renamed from: d */
    private boolean f19314d;

    /* JADX INFO: renamed from: e */
    private Date f19315e;

    /* JADX INFO: renamed from: f */
    private Date f19316f;

    /* JADX INFO: renamed from: g */
    private String f19317g;

    /* JADX INFO: renamed from: h */
    private List<BusStation> f19318h;

    /* JADX INFO: renamed from: i */
    private List<BusStep> f19319i;

    /* JADX INFO: renamed from: j */
    private float f19320j;

    /* JADX INFO: renamed from: k */
    private float f19321k;

    /* JADX INFO: renamed from: l */
    private String f19322l;

    public static class BusStation extends RouteNode {
    }

    public static class BusStep extends RouteStep {
    }

    public BusLineResult(Parcel parcel) {
        this.f19311a = null;
        this.f19312b = null;
        this.f19318h = null;
        this.f19319i = null;
        this.f19322l = null;
        this.f19311a = parcel.readString();
        this.f19312b = parcel.readString();
        this.f19314d = ((Boolean) parcel.readValue(Boolean.class.getClassLoader())).booleanValue();
        this.f19315e = (Date) parcel.readValue(Date.class.getClassLoader());
        this.f19316f = (Date) parcel.readValue(Date.class.getClassLoader());
        this.f19317g = parcel.readString();
        this.f19318h = parcel.readArrayList(BusStation.class.getClassLoader());
        this.f19319i = parcel.readArrayList(RouteStep.class.getClassLoader());
        this.f19313c = parcel.readString();
        this.f19322l = parcel.readString();
        this.f19321k = parcel.readFloat();
        this.f19320j = parcel.readFloat();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getBasePrice() {
        return this.f19320j;
    }

    public String getBusCompany() {
        return this.f19311a;
    }

    public String getBusLineName() {
        return this.f19312b;
    }

    public Date getEndTime() {
        return this.f19316f;
    }

    public String getLineDirection() {
        return this.f19322l;
    }

    public float getMaxPrice() {
        return this.f19321k;
    }

    public String getRawName() {
        return this.f19313c;
    }

    public Date getStartTime() {
        return this.f19315e;
    }

    public List<BusStation> getStations() {
        return this.f19318h;
    }

    public List<BusStep> getSteps() {
        return this.f19319i;
    }

    public String getUid() {
        return this.f19317g;
    }

    public boolean isMonthTicket() {
        return this.f19314d;
    }

    public void setBasePrice(float f10) {
        this.f19320j = f10;
    }

    public void setBusCompany(String str) {
        this.f19311a = str;
    }

    public void setBusLineName(String str) {
        this.f19312b = str;
    }

    public void setEndTime(Date date) {
        this.f19316f = date;
    }

    public void setLineDirection(String str) {
        this.f19322l = str;
    }

    public void setMaxPrice(float f10) {
        this.f19321k = f10;
    }

    public void setMonthTicket(boolean z10) {
        this.f19314d = z10;
    }

    public void setRawName(String str) {
        this.f19313c = str;
    }

    public void setStartTime(Date date) {
        this.f19315e = date;
    }

    public void setStations(List<BusStation> list) {
        this.f19318h = list;
    }

    public void setSteps(List<BusStep> list) {
        this.f19319i = list;
    }

    public void setUid(String str) {
        this.f19317g = str;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19311a);
        parcel.writeString(this.f19312b);
        parcel.writeValue(Boolean.valueOf(this.f19314d));
        parcel.writeValue(this.f19315e);
        parcel.writeValue(this.f19316f);
        parcel.writeString(this.f19317g);
        parcel.writeList(this.f19318h);
        parcel.writeList(this.f19319i);
        parcel.writeString(this.f19313c);
        parcel.writeString(this.f19322l);
        parcel.writeFloat(this.f19321k);
        parcel.writeFloat(this.f19320j);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.busline.BusLineResult$a */
    public static class C3847a implements Parcelable.Creator<BusLineResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BusLineResult createFromParcel(Parcel parcel) {
            return new BusLineResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BusLineResult[] newArray(int i10) {
            return new BusLineResult[i10];
        }
    }

    public BusLineResult() {
        this.f19311a = null;
        this.f19312b = null;
        this.f19318h = null;
        this.f19319i = null;
        this.f19322l = null;
    }
}
