package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class LargeModel implements Parcelable {
    public static final Parcelable.Creator<LargeModel> CREATOR = new C2673a();
    public final String icon;
    public final String name;
    public final String type;

    /* JADX INFO: renamed from: com.artillery.ctc.base.LargeModel$a */
    public static final class C2673a implements Parcelable.Creator<LargeModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LargeModel createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new LargeModel(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LargeModel[] newArray(int i10) {
            return new LargeModel[i10];
        }
    }

    public /* synthetic */ LargeModel(String str, String str2, String str3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ LargeModel copy$default(LargeModel largeModel, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = largeModel.icon;
        }
        if ((i10 & 2) != 0) {
            str2 = largeModel.type;
        }
        if ((i10 & 4) != 0) {
            str3 = largeModel.name;
        }
        return largeModel.copy(str, str2, str3);
    }

    public final String component1() {
        return this.icon;
    }

    public final String component2() {
        return this.type;
    }

    public final String component3() {
        return this.name;
    }

    public final LargeModel copy(String str, String str2, String str3) {
        return new LargeModel(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LargeModel)) {
            return false;
        }
        LargeModel largeModel = (LargeModel) obj;
        return C15526s.m79938b(this.icon, largeModel.icon) && C15526s.m79938b(this.type, largeModel.type) && C15526s.m79938b(this.name, largeModel.name);
    }

    public int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "LargeModel(icon=" + this.icon + ", type=" + this.type + ", name=" + this.name + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.icon);
        parcel.writeString(this.type);
        parcel.writeString(this.name);
    }

    public LargeModel(String str, String str2, String str3) {
        this.icon = str;
        this.type = str2;
        this.name = str3;
    }

    public LargeModel() {
        this(null, null, null, 7, null);
    }
}
