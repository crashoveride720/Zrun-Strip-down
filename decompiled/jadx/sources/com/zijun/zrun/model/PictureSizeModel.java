package com.zijun.zrun.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes5.dex */
public final class PictureSizeModel implements Parcelable {
    public static final C12367a CREATOR = new C12367a(null);
    private final int aiDialHeight;
    private final int aiDialShrinkHeight;
    private final int aiDialShrinkWidth;
    private final int aiDialWidth;
    private final int albumHeight;
    private final int albumShrinkHeight;
    private final int albumShrinkWidth;
    private final int albumWidth;
    private final int mapHeight;
    private final int mapWidth;
    private final int photoHeight;
    private final int photoWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PictureSizeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        parcel.getClass();
    }

    public static /* synthetic */ PictureSizeModel copy$default(PictureSizeModel pictureSizeModel, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, Object obj) {
        if ((i22 & 1) != 0) {
            i10 = pictureSizeModel.albumShrinkWidth;
        }
        if ((i22 & 2) != 0) {
            i11 = pictureSizeModel.albumShrinkHeight;
        }
        if ((i22 & 4) != 0) {
            i12 = pictureSizeModel.albumWidth;
        }
        if ((i22 & 8) != 0) {
            i13 = pictureSizeModel.albumHeight;
        }
        if ((i22 & 16) != 0) {
            i14 = pictureSizeModel.aiDialWidth;
        }
        if ((i22 & 32) != 0) {
            i15 = pictureSizeModel.aiDialHeight;
        }
        if ((i22 & 64) != 0) {
            i16 = pictureSizeModel.aiDialShrinkWidth;
        }
        if ((i22 & 128) != 0) {
            i17 = pictureSizeModel.aiDialShrinkHeight;
        }
        if ((i22 & 256) != 0) {
            i18 = pictureSizeModel.mapWidth;
        }
        if ((i22 & 512) != 0) {
            i19 = pictureSizeModel.mapHeight;
        }
        if ((i22 & 1024) != 0) {
            i20 = pictureSizeModel.photoWidth;
        }
        if ((i22 & 2048) != 0) {
            i21 = pictureSizeModel.photoHeight;
        }
        int i23 = i20;
        int i24 = i21;
        int i25 = i18;
        int i26 = i19;
        int i27 = i16;
        int i28 = i17;
        int i29 = i14;
        int i30 = i15;
        return pictureSizeModel.copy(i10, i11, i12, i13, i29, i30, i27, i28, i25, i26, i23, i24);
    }

    public final int component1() {
        return this.albumShrinkWidth;
    }

    public final int component10() {
        return this.mapHeight;
    }

    public final int component11() {
        return this.photoWidth;
    }

    public final int component12() {
        return this.photoHeight;
    }

    public final int component2() {
        return this.albumShrinkHeight;
    }

    public final int component3() {
        return this.albumWidth;
    }

    public final int component4() {
        return this.albumHeight;
    }

    public final int component5() {
        return this.aiDialWidth;
    }

    public final int component6() {
        return this.aiDialHeight;
    }

    public final int component7() {
        return this.aiDialShrinkWidth;
    }

    public final int component8() {
        return this.aiDialShrinkHeight;
    }

    public final int component9() {
        return this.mapWidth;
    }

    public final PictureSizeModel copy(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21) {
        return new PictureSizeModel(i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PictureSizeModel)) {
            return false;
        }
        PictureSizeModel pictureSizeModel = (PictureSizeModel) obj;
        return this.albumShrinkWidth == pictureSizeModel.albumShrinkWidth && this.albumShrinkHeight == pictureSizeModel.albumShrinkHeight && this.albumWidth == pictureSizeModel.albumWidth && this.albumHeight == pictureSizeModel.albumHeight && this.aiDialWidth == pictureSizeModel.aiDialWidth && this.aiDialHeight == pictureSizeModel.aiDialHeight && this.aiDialShrinkWidth == pictureSizeModel.aiDialShrinkWidth && this.aiDialShrinkHeight == pictureSizeModel.aiDialShrinkHeight && this.mapWidth == pictureSizeModel.mapWidth && this.mapHeight == pictureSizeModel.mapHeight && this.photoWidth == pictureSizeModel.photoWidth && this.photoHeight == pictureSizeModel.photoHeight;
    }

    public final int getAiDialHeight() {
        return this.aiDialHeight;
    }

    public final int getAiDialShrinkHeight() {
        return this.aiDialShrinkHeight;
    }

    public final int getAiDialShrinkWidth() {
        return this.aiDialShrinkWidth;
    }

    public final int getAiDialWidth() {
        return this.aiDialWidth;
    }

    public final int getAlbumHeight() {
        return this.albumHeight;
    }

    public final int getAlbumShrinkHeight() {
        return this.albumShrinkHeight;
    }

    public final int getAlbumShrinkWidth() {
        return this.albumShrinkWidth;
    }

    public final int getAlbumWidth() {
        return this.albumWidth;
    }

    public final int getMapHeight() {
        return this.mapHeight;
    }

    public final int getMapWidth() {
        return this.mapWidth;
    }

    public final int getPhotoHeight() {
        return this.photoHeight;
    }

    public final int getPhotoWidth() {
        return this.photoWidth;
    }

    public int hashCode() {
        return (((((((((((((((((((((Integer.hashCode(this.albumShrinkWidth) * 31) + Integer.hashCode(this.albumShrinkHeight)) * 31) + Integer.hashCode(this.albumWidth)) * 31) + Integer.hashCode(this.albumHeight)) * 31) + Integer.hashCode(this.aiDialWidth)) * 31) + Integer.hashCode(this.aiDialHeight)) * 31) + Integer.hashCode(this.aiDialShrinkWidth)) * 31) + Integer.hashCode(this.aiDialShrinkHeight)) * 31) + Integer.hashCode(this.mapWidth)) * 31) + Integer.hashCode(this.mapHeight)) * 31) + Integer.hashCode(this.photoWidth)) * 31) + Integer.hashCode(this.photoHeight);
    }

    public String toString() {
        return "PictureSizeModel(albumShrinkWidth=" + this.albumShrinkWidth + ", albumShrinkHeight=" + this.albumShrinkHeight + ", albumWidth=" + this.albumWidth + ", albumHeight=" + this.albumHeight + ", aiDialWidth=" + this.aiDialWidth + ", aiDialHeight=" + this.aiDialHeight + ", aiDialShrinkWidth=" + this.aiDialShrinkWidth + ", aiDialShrinkHeight=" + this.aiDialShrinkHeight + ", mapWidth=" + this.mapWidth + ", mapHeight=" + this.mapHeight + ", photoWidth=" + this.photoWidth + ", photoHeight=" + this.photoHeight + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeInt(this.albumShrinkWidth);
        parcel.writeInt(this.albumShrinkHeight);
        parcel.writeInt(this.albumWidth);
        parcel.writeInt(this.albumHeight);
        parcel.writeInt(this.aiDialWidth);
        parcel.writeInt(this.aiDialHeight);
        parcel.writeInt(this.aiDialShrinkWidth);
        parcel.writeInt(this.aiDialShrinkHeight);
        parcel.writeInt(this.mapWidth);
        parcel.writeInt(this.mapHeight);
        parcel.writeInt(this.photoWidth);
        parcel.writeInt(this.photoHeight);
    }

    /* JADX INFO: renamed from: com.zijun.zrun.model.PictureSizeModel$a */
    public static final class C12367a implements Parcelable.Creator<PictureSizeModel> {
        public /* synthetic */ C12367a(C15509j c15509j) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PictureSizeModel createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PictureSizeModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PictureSizeModel[] newArray(int i10) {
            return new PictureSizeModel[i10];
        }

        public C12367a() {
        }
    }

    public PictureSizeModel(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21) {
        this.albumShrinkWidth = i10;
        this.albumShrinkHeight = i11;
        this.albumWidth = i12;
        this.albumHeight = i13;
        this.aiDialWidth = i14;
        this.aiDialHeight = i15;
        this.aiDialShrinkWidth = i16;
        this.aiDialShrinkHeight = i17;
        this.mapWidth = i18;
        this.mapHeight = i19;
        this.photoWidth = i20;
        this.photoHeight = i21;
    }
}
