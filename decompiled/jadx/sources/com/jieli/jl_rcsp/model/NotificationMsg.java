package com.jieli.jl_rcsp.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public class NotificationMsg implements Parcelable {
    public static final Parcelable.Creator<NotificationMsg> CREATOR = new Parcelable.Creator<NotificationMsg>() { // from class: com.jieli.jl_rcsp.model.NotificationMsg.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NotificationMsg createFromParcel(Parcel parcel) {
            return new NotificationMsg(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NotificationMsg[] newArray(int i10) {
            return new NotificationMsg[i10];
        }
    };
    public static final int OP_PUSH = 0;
    public static final int OP_REMOVE = 1;
    private String appName;
    private String content;
    private int flag;

    /* JADX INFO: renamed from: op */
    private int f65077op;
    private long time;
    private String title;

    public NotificationMsg(Parcel parcel) {
        this.appName = parcel.readString();
        this.title = parcel.readString();
        this.content = parcel.readString();
        this.time = parcel.readLong();
        this.flag = parcel.readInt();
        this.f65077op = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getContent() {
        return this.content;
    }

    public int getFlag() {
        return this.flag;
    }

    public int getOp() {
        return this.f65077op;
    }

    public long getTime() {
        return this.time;
    }

    public String getTitle() {
        return this.title;
    }

    public NotificationMsg setAppName(String str) {
        this.appName = str;
        return this;
    }

    public NotificationMsg setContent(String str) {
        this.content = str;
        return this;
    }

    public NotificationMsg setFlag(int i10) {
        this.flag = i10;
        return this;
    }

    public NotificationMsg setOp(int i10) {
        this.f65077op = i10;
        return this;
    }

    public NotificationMsg setTime(long j10) {
        this.time = j10;
        return this;
    }

    public NotificationMsg setTitle(String str) {
        this.title = str;
        return this;
    }

    public String toString() {
        return "NotificationMsg{appName='" + this.appName + "', title='" + this.title + "', content='" + this.content + "', time='" + this.time + "', flag=" + this.flag + ", op=" + this.f65077op + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.appName);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeLong(this.time);
        parcel.writeInt(this.flag);
        parcel.writeInt(this.f65077op);
    }

    public NotificationMsg() {
    }
}
