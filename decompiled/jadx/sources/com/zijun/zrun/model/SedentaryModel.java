package com.zijun.zrun.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes5.dex */
public final class SedentaryModel implements Parcelable {
    public static final C12368a CREATOR = new C12368a(null);
    private int endHour;
    private int endMinute;
    private int interval;
    private boolean isOpen;
    private int repeat;
    private int startHour;
    private int startMinute;

    public /* synthetic */ SedentaryModel(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, int i16, C15509j c15509j) {
        this((i16 & 1) != 0 ? false : z10, (i16 & 2) != 0 ? 0 : i10, (i16 & 4) != 0 ? 0 : i11, (i16 & 8) != 0 ? 0 : i12, (i16 & 16) != 0 ? 0 : i13, (i16 & 32) != 0 ? 0 : i14, (i16 & 64) != 0 ? 0 : i15);
    }

    public static /* synthetic */ SedentaryModel copy$default(SedentaryModel sedentaryModel, boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z10 = sedentaryModel.isOpen;
        }
        if ((i16 & 2) != 0) {
            i10 = sedentaryModel.startHour;
        }
        if ((i16 & 4) != 0) {
            i11 = sedentaryModel.startMinute;
        }
        if ((i16 & 8) != 0) {
            i12 = sedentaryModel.endHour;
        }
        if ((i16 & 16) != 0) {
            i13 = sedentaryModel.endMinute;
        }
        if ((i16 & 32) != 0) {
            i14 = sedentaryModel.interval;
        }
        if ((i16 & 64) != 0) {
            i15 = sedentaryModel.repeat;
        }
        int i17 = i14;
        int i18 = i15;
        int i19 = i13;
        int i20 = i11;
        return sedentaryModel.copy(z10, i10, i20, i12, i19, i17, i18);
    }

    public final boolean component1() {
        return this.isOpen;
    }

    public final int component2() {
        return this.startHour;
    }

    public final int component3() {
        return this.startMinute;
    }

    public final int component4() {
        return this.endHour;
    }

    public final int component5() {
        return this.endMinute;
    }

    public final int component6() {
        return this.interval;
    }

    public final int component7() {
        return this.repeat;
    }

    public final SedentaryModel copy(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15) {
        return new SedentaryModel(z10, i10, i11, i12, i13, i14, i15);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SedentaryModel)) {
            return false;
        }
        SedentaryModel sedentaryModel = (SedentaryModel) obj;
        return this.isOpen == sedentaryModel.isOpen && this.startHour == sedentaryModel.startHour && this.startMinute == sedentaryModel.startMinute && this.endHour == sedentaryModel.endHour && this.endMinute == sedentaryModel.endMinute && this.interval == sedentaryModel.interval && this.repeat == sedentaryModel.repeat;
    }

    public final int getEndHour() {
        return this.endHour;
    }

    public final int getEndMinute() {
        return this.endMinute;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final int getRepeat() {
        return this.repeat;
    }

    public final int getStartHour() {
        return this.startHour;
    }

    public final int getStartMinute() {
        return this.startMinute;
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.isOpen) * 31) + Integer.hashCode(this.startHour)) * 31) + Integer.hashCode(this.startMinute)) * 31) + Integer.hashCode(this.endHour)) * 31) + Integer.hashCode(this.endMinute)) * 31) + Integer.hashCode(this.interval)) * 31) + Integer.hashCode(this.repeat);
    }

    public final boolean isOpen() {
        return this.isOpen;
    }

    public final void setEndHour(int i10) {
        this.endHour = i10;
    }

    public final void setEndMinute(int i10) {
        this.endMinute = i10;
    }

    public final void setInterval(int i10) {
        this.interval = i10;
    }

    public final void setOpen(boolean z10) {
        this.isOpen = z10;
    }

    public final void setRepeat(int i10) {
        this.repeat = i10;
    }

    public final void setStartHour(int i10) {
        this.startHour = i10;
    }

    public final void setStartMinute(int i10) {
        this.startMinute = i10;
    }

    public String toString() {
        return "SedentaryModel(isOpen=" + this.isOpen + ", startHour=" + this.startHour + ", startMinute=" + this.startMinute + ", endHour=" + this.endHour + ", endMinute=" + this.endMinute + ", interval=" + this.interval + ", repeat=" + this.repeat + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeByte(this.isOpen ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.startHour);
        parcel.writeInt(this.startMinute);
        parcel.writeInt(this.endHour);
        parcel.writeInt(this.endMinute);
        parcel.writeInt(this.interval);
        parcel.writeInt(this.repeat);
    }

    /* JADX INFO: renamed from: com.zijun.zrun.model.SedentaryModel$a */
    public static final class C12368a implements Parcelable.Creator<SedentaryModel> {
        public /* synthetic */ C12368a(C15509j c15509j) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SedentaryModel createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SedentaryModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SedentaryModel[] newArray(int i10) {
            return new SedentaryModel[i10];
        }

        public C12368a() {
        }
    }

    public SedentaryModel(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15) {
        this.isOpen = z10;
        this.startHour = i10;
        this.startMinute = i11;
        this.endHour = i12;
        this.endMinute = i13;
        this.interval = i14;
        this.repeat = i15;
    }

    public SedentaryModel() {
        this(false, 0, 0, 0, 0, 0, 0, 127, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SedentaryModel(Parcel parcel) {
        this(parcel.readByte() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        parcel.getClass();
    }
}
