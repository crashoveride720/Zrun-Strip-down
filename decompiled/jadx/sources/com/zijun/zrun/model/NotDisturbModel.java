package com.zijun.zrun.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes5.dex */
public final class NotDisturbModel implements Parcelable {
    public static final C12366a CREATOR = new C12366a(null);
    private int endHour;
    private int endMinute;
    private boolean isOpen;
    private int startHour;
    private int startMinute;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NotDisturbModel(Parcel parcel) {
        this(parcel.readByte() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        parcel.getClass();
    }

    public static /* synthetic */ NotDisturbModel copy$default(NotDisturbModel notDisturbModel, boolean z10, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z10 = notDisturbModel.isOpen;
        }
        if ((i14 & 2) != 0) {
            i10 = notDisturbModel.startHour;
        }
        if ((i14 & 4) != 0) {
            i11 = notDisturbModel.startMinute;
        }
        if ((i14 & 8) != 0) {
            i12 = notDisturbModel.endHour;
        }
        if ((i14 & 16) != 0) {
            i13 = notDisturbModel.endMinute;
        }
        int i15 = i13;
        int i16 = i11;
        return notDisturbModel.copy(z10, i10, i16, i12, i15);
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

    public final NotDisturbModel copy(boolean z10, int i10, int i11, int i12, int i13) {
        return new NotDisturbModel(z10, i10, i11, i12, i13);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotDisturbModel)) {
            return false;
        }
        NotDisturbModel notDisturbModel = (NotDisturbModel) obj;
        return this.isOpen == notDisturbModel.isOpen && this.startHour == notDisturbModel.startHour && this.startMinute == notDisturbModel.startMinute && this.endHour == notDisturbModel.endHour && this.endMinute == notDisturbModel.endMinute;
    }

    public final int getEndHour() {
        return this.endHour;
    }

    public final int getEndMinute() {
        return this.endMinute;
    }

    public final int getStartHour() {
        return this.startHour;
    }

    public final int getStartMinute() {
        return this.startMinute;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.isOpen) * 31) + Integer.hashCode(this.startHour)) * 31) + Integer.hashCode(this.startMinute)) * 31) + Integer.hashCode(this.endHour)) * 31) + Integer.hashCode(this.endMinute);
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

    public final void setOpen(boolean z10) {
        this.isOpen = z10;
    }

    public final void setStartHour(int i10) {
        this.startHour = i10;
    }

    public final void setStartMinute(int i10) {
        this.startMinute = i10;
    }

    public String toString() {
        return "NotDisturbModel(isOpen=" + this.isOpen + ", startHour=" + this.startHour + ", startMinute=" + this.startMinute + ", endHour=" + this.endHour + ", endMinute=" + this.endMinute + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeByte(this.isOpen ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.startHour);
        parcel.writeInt(this.startMinute);
        parcel.writeInt(this.endHour);
        parcel.writeInt(this.endMinute);
    }

    /* JADX INFO: renamed from: com.zijun.zrun.model.NotDisturbModel$a */
    public static final class C12366a implements Parcelable.Creator<NotDisturbModel> {
        public /* synthetic */ C12366a(C15509j c15509j) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NotDisturbModel createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NotDisturbModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public NotDisturbModel[] newArray(int i10) {
            return new NotDisturbModel[i10];
        }

        public C12366a() {
        }
    }

    public NotDisturbModel(boolean z10, int i10, int i11, int i12, int i13) {
        this.isOpen = z10;
        this.startHour = i10;
        this.startMinute = i11;
        this.endHour = i12;
        this.endMinute = i13;
    }
}
