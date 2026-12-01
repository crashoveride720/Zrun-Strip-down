package com.qix.library.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class AIAudioConfigReturn implements Parcelable {
    public static final Parcelable.Creator<AIAudioConfigReturn> CREATOR = new Parcelable.Creator<AIAudioConfigReturn>() { // from class: com.qix.library.bean.AIAudioConfigReturn.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AIAudioConfigReturn createFromParcel(Parcel parcel) {
            return new AIAudioConfigReturn(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AIAudioConfigReturn[] newArray(int i10) {
            return new AIAudioConfigReturn[i10];
        }
    };
    private int PackageSize;
    private int Way;
    private int encodingType;
    private int frameCount;
    private int frameSize;
    private int sampleRate;

    public AIAudioConfigReturn(Parcel parcel) {
        this.Way = parcel.readInt();
        this.encodingType = parcel.readInt();
        this.sampleRate = parcel.readInt();
        this.frameSize = parcel.readInt();
        this.frameCount = parcel.readInt();
        this.PackageSize = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getEncodingType() {
        return this.encodingType;
    }

    public int getFrameCount() {
        return this.frameCount;
    }

    public int getFrameSize() {
        return this.frameSize;
    }

    public int getPackageSize() {
        return this.PackageSize;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public int getWay() {
        return this.Way;
    }

    public void setEncodingType(int i10) {
        this.encodingType = i10;
    }

    public void setFrameCount(int i10) {
        this.frameCount = i10;
    }

    public void setFrameSize(int i10) {
        this.frameSize = i10;
    }

    public void setPackageSize(int i10) {
        this.PackageSize = i10;
    }

    public void setSampleRate(int i10) {
        this.sampleRate = i10;
    }

    public void setWay(int i10) {
        this.Way = i10;
    }

    public String toString() {
        return "AIAudioConfigReturn{Way=" + this.Way + ", encodingType=" + this.encodingType + ", sampleRate=" + this.sampleRate + ", frameSize=" + this.frameSize + ", frameCount=" + this.frameCount + ", PackageSize=" + this.PackageSize + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.Way);
        parcel.writeInt(this.encodingType);
        parcel.writeInt(this.sampleRate);
        parcel.writeInt(this.frameSize);
        parcel.writeInt(this.frameCount);
        parcel.writeInt(this.PackageSize);
    }

    public AIAudioConfigReturn() {
    }
}
