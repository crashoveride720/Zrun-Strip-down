package com.baidu.mapapi.map;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.C4098q;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class BaiduMapOptions implements Parcelable {
    public static final Parcelable.Creator<BaiduMapOptions> CREATOR = new C3799a();

    /* JADX INFO: renamed from: a */
    MapStatus f18285a;

    /* JADX INFO: renamed from: b */
    boolean f18286b;

    /* JADX INFO: renamed from: c */
    int f18287c;

    /* JADX INFO: renamed from: d */
    boolean f18288d;

    /* JADX INFO: renamed from: e */
    boolean f18289e;

    /* JADX INFO: renamed from: f */
    boolean f18290f;

    /* JADX INFO: renamed from: g */
    boolean f18291g;

    /* JADX INFO: renamed from: h */
    boolean f18292h;

    /* JADX INFO: renamed from: i */
    boolean f18293i;

    /* JADX INFO: renamed from: j */
    LogoPosition f18294j;

    /* JADX INFO: renamed from: k */
    Point f18295k;

    /* JADX INFO: renamed from: l */
    Point f18296l;

    public BaiduMapOptions(Parcel parcel) {
        this.f18285a = new MapStatus(LlmConfig.TEMPERATURE_MIN, new LatLng(39.914935d, 116.403119d), LlmConfig.TEMPERATURE_MIN, 12.0f, null, null);
        this.f18286b = false;
        this.f18287c = 1;
        this.f18288d = true;
        this.f18289e = true;
        this.f18290f = true;
        this.f18291g = true;
        this.f18292h = true;
        this.f18293i = true;
        this.f18285a = (MapStatus) parcel.readParcelable(MapStatus.class.getClassLoader());
        this.f18286b = parcel.readByte() != 0;
        this.f18287c = parcel.readInt();
        this.f18288d = parcel.readByte() != 0;
        this.f18289e = parcel.readByte() != 0;
        this.f18290f = parcel.readByte() != 0;
        this.f18291g = parcel.readByte() != 0;
        this.f18292h = parcel.readByte() != 0;
        this.f18293i = parcel.readByte() != 0;
        this.f18295k = (Point) parcel.readParcelable(Point.class.getClassLoader());
        this.f18296l = (Point) parcel.readParcelable(Point.class.getClassLoader());
    }

    /* JADX INFO: renamed from: a */
    public C4098q m16735a() {
        return new C4098q().m17771a(this.f18285a.m16801a()).m17772a(this.f18286b).m17770a(this.f18287c).m17774c(this.f18288d).m17775d(this.f18289e).m17773b(this.f18290f).m17776e(this.f18291g);
    }

    public BaiduMapOptions compassEnabled(boolean z10) {
        this.f18286b = z10;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BaiduMapOptions logoPosition(LogoPosition logoPosition) {
        this.f18294j = logoPosition;
        return this;
    }

    public BaiduMapOptions mapStatus(MapStatus mapStatus) {
        if (mapStatus != null) {
            this.f18285a = mapStatus;
        }
        return this;
    }

    public BaiduMapOptions mapType(int i10) {
        this.f18287c = i10;
        return this;
    }

    public BaiduMapOptions overlookingGesturesEnabled(boolean z10) {
        this.f18290f = z10;
        return this;
    }

    public BaiduMapOptions rotateGesturesEnabled(boolean z10) {
        this.f18288d = z10;
        return this;
    }

    public BaiduMapOptions scaleControlEnabled(boolean z10) {
        this.f18293i = z10;
        return this;
    }

    public BaiduMapOptions scaleControlPosition(Point point) {
        this.f18295k = point;
        return this;
    }

    public BaiduMapOptions scrollGesturesEnabled(boolean z10) {
        this.f18289e = z10;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f18285a, i10);
        parcel.writeByte(this.f18286b ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f18287c);
        parcel.writeByte(this.f18288d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18289e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18290f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18291g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18292h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18293i ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f18295k, i10);
        parcel.writeParcelable(this.f18296l, i10);
    }

    public BaiduMapOptions zoomControlsEnabled(boolean z10) {
        this.f18292h = z10;
        return this;
    }

    public BaiduMapOptions zoomControlsPosition(Point point) {
        this.f18296l = point;
        return this;
    }

    public BaiduMapOptions zoomGesturesEnabled(boolean z10) {
        this.f18291g = z10;
        return this;
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.BaiduMapOptions$a */
    public static class C3799a implements Parcelable.Creator<BaiduMapOptions> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaiduMapOptions createFromParcel(Parcel parcel) {
            return new BaiduMapOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaiduMapOptions[] newArray(int i10) {
            return new BaiduMapOptions[i10];
        }
    }

    public BaiduMapOptions() {
        this.f18285a = new MapStatus(LlmConfig.TEMPERATURE_MIN, new LatLng(39.914935d, 116.403119d), LlmConfig.TEMPERATURE_MIN, 12.0f, null, null);
        this.f18286b = false;
        this.f18287c = 1;
        this.f18288d = true;
        this.f18289e = true;
        this.f18290f = true;
        this.f18291g = true;
        this.f18292h = true;
        this.f18293i = true;
    }
}
