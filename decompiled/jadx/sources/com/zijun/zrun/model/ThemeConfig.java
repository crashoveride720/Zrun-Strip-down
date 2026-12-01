package com.zijun.zrun.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes5.dex */
public final class ThemeConfig implements Parcelable {
    public static final C12369a CREATOR = new C12369a(null);
    private int bgStateValue;
    private int height;
    private int supportBgValue;
    private int width;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThemeConfig(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        parcel.getClass();
    }

    public static /* synthetic */ ThemeConfig copy$default(ThemeConfig themeConfig, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = themeConfig.width;
        }
        if ((i14 & 2) != 0) {
            i11 = themeConfig.height;
        }
        if ((i14 & 4) != 0) {
            i12 = themeConfig.supportBgValue;
        }
        if ((i14 & 8) != 0) {
            i13 = themeConfig.bgStateValue;
        }
        return themeConfig.copy(i10, i11, i12, i13);
    }

    public final int component1() {
        return this.width;
    }

    public final int component2() {
        return this.height;
    }

    public final int component3() {
        return this.supportBgValue;
    }

    public final int component4() {
        return this.bgStateValue;
    }

    public final ThemeConfig copy(int i10, int i11, int i12, int i13) {
        return new ThemeConfig(i10, i11, i12, i13);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThemeConfig)) {
            return false;
        }
        ThemeConfig themeConfig = (ThemeConfig) obj;
        return this.width == themeConfig.width && this.height == themeConfig.height && this.supportBgValue == themeConfig.supportBgValue && this.bgStateValue == themeConfig.bgStateValue;
    }

    public final int getBgStateValue() {
        return this.bgStateValue;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getSupportBgValue() {
        return this.supportBgValue;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.supportBgValue)) * 31) + Integer.hashCode(this.bgStateValue);
    }

    public final void setBgStateValue(int i10) {
        this.bgStateValue = i10;
    }

    public final void setHeight(int i10) {
        this.height = i10;
    }

    public final void setSupportBgValue(int i10) {
        this.supportBgValue = i10;
    }

    public final void setWidth(int i10) {
        this.width = i10;
    }

    public String toString() {
        return "ThemeConfig(width=" + this.width + ", height=" + this.height + ", supportBgValue=" + this.supportBgValue + ", bgStateValue=" + this.bgStateValue + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.supportBgValue);
        parcel.writeInt(this.bgStateValue);
    }

    /* JADX INFO: renamed from: com.zijun.zrun.model.ThemeConfig$a */
    public static final class C12369a implements Parcelable.Creator<ThemeConfig> {
        public /* synthetic */ C12369a(C15509j c15509j) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ThemeConfig createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ThemeConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ThemeConfig[] newArray(int i10) {
            return new ThemeConfig[i10];
        }

        public C12369a() {
        }
    }

    public ThemeConfig(int i10, int i11, int i12, int i13) {
        this.width = i10;
        this.height = i11;
        this.supportBgValue = i12;
        this.bgStateValue = i13;
    }
}
