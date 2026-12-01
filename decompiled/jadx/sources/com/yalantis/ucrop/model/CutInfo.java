package com.yalantis.ucrop.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class CutInfo implements Parcelable {
    public static final Parcelable.Creator<CutInfo> CREATOR = new C12160a();
    private String androidQToPath;
    private String cutPath;
    private long duration;
    private Uri httpOutUri;

    /* JADX INFO: renamed from: id */
    private long f69275id;
    private int imageHeight;
    private int imageWidth;
    private boolean isCut;
    private String mimeType;
    private int offsetX;
    private int offsetY;
    private String path;
    private String realPath;
    private float resultAspectRatio;

    /* JADX INFO: renamed from: com.yalantis.ucrop.model.CutInfo$a */
    public class C12160a implements Parcelable.Creator<CutInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CutInfo createFromParcel(Parcel parcel) {
            return new CutInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CutInfo[] newArray(int i10) {
            return new CutInfo[i10];
        }
    }

    public CutInfo(Parcel parcel) {
        this.f69275id = parcel.readLong();
        this.path = parcel.readString();
        this.cutPath = parcel.readString();
        this.androidQToPath = parcel.readString();
        this.offsetX = parcel.readInt();
        this.offsetY = parcel.readInt();
        this.imageWidth = parcel.readInt();
        this.imageHeight = parcel.readInt();
        this.isCut = parcel.readByte() != 0;
        this.mimeType = parcel.readString();
        this.resultAspectRatio = parcel.readFloat();
        this.duration = parcel.readLong();
        this.httpOutUri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.realPath = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAndroidQToPath() {
        return this.androidQToPath;
    }

    public String getCutPath() {
        return this.cutPath;
    }

    public long getDuration() {
        return this.duration;
    }

    public Uri getHttpOutUri() {
        return this.httpOutUri;
    }

    public long getId() {
        return this.f69275id;
    }

    public int getImageHeight() {
        return this.imageHeight;
    }

    public int getImageWidth() {
        return this.imageWidth;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public int getOffsetX() {
        return this.offsetX;
    }

    public int getOffsetY() {
        return this.offsetY;
    }

    public String getPath() {
        return this.path;
    }

    public String getRealPath() {
        return this.realPath;
    }

    public float getResultAspectRatio() {
        return this.resultAspectRatio;
    }

    public boolean isCut() {
        return this.isCut;
    }

    public void setAndroidQToPath(String str) {
        this.androidQToPath = str;
    }

    public void setCut(boolean z10) {
        this.isCut = z10;
    }

    public void setCutPath(String str) {
        this.cutPath = str;
    }

    public void setDuration(long j10) {
        this.duration = j10;
    }

    public void setHttpOutUri(Uri uri) {
        this.httpOutUri = uri;
    }

    public void setId(long j10) {
        this.f69275id = j10;
    }

    public void setImageHeight(int i10) {
        this.imageHeight = i10;
    }

    public void setImageWidth(int i10) {
        this.imageWidth = i10;
    }

    public void setMimeType(String str) {
        this.mimeType = str;
    }

    public void setOffsetX(int i10) {
        this.offsetX = i10;
    }

    public void setOffsetY(int i10) {
        this.offsetY = i10;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setRealPath(String str) {
        this.realPath = str;
    }

    public void setResultAspectRatio(float f10) {
        this.resultAspectRatio = f10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f69275id);
        parcel.writeString(this.path);
        parcel.writeString(this.cutPath);
        parcel.writeString(this.androidQToPath);
        parcel.writeInt(this.offsetX);
        parcel.writeInt(this.offsetY);
        parcel.writeInt(this.imageWidth);
        parcel.writeInt(this.imageHeight);
        parcel.writeByte(this.isCut ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mimeType);
        parcel.writeFloat(this.resultAspectRatio);
        parcel.writeLong(this.duration);
        parcel.writeParcelable(this.httpOutUri, i10);
        parcel.writeString(this.realPath);
    }

    public CutInfo(String str, boolean z10) {
        this.path = str;
        this.isCut = z10;
    }

    public CutInfo() {
    }
}
