package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class OverseasConfigModel implements Parcelable {
    public static final Parcelable.Creator<OverseasConfigModel> CREATOR = new C2683a();

    /* JADX INFO: renamed from: ak */
    private final String f12180ak;

    /* JADX INFO: renamed from: sn */
    private final String f12181sn;

    /* JADX INFO: renamed from: com.artillery.ctc.base.OverseasConfigModel$a */
    public static final class C2683a implements Parcelable.Creator<OverseasConfigModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OverseasConfigModel createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OverseasConfigModel(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final OverseasConfigModel[] newArray(int i10) {
            return new OverseasConfigModel[i10];
        }
    }

    public /* synthetic */ OverseasConfigModel(String str, String str2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2);
    }

    public static /* synthetic */ OverseasConfigModel copy$default(OverseasConfigModel overseasConfigModel, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = overseasConfigModel.f12180ak;
        }
        if ((i10 & 2) != 0) {
            str2 = overseasConfigModel.f12181sn;
        }
        return overseasConfigModel.copy(str, str2);
    }

    public final String component1() {
        return this.f12180ak;
    }

    public final String component2() {
        return this.f12181sn;
    }

    public final OverseasConfigModel copy(String str, String str2) {
        str.getClass();
        str2.getClass();
        return new OverseasConfigModel(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OverseasConfigModel)) {
            return false;
        }
        OverseasConfigModel overseasConfigModel = (OverseasConfigModel) obj;
        return C15526s.m79938b(this.f12180ak, overseasConfigModel.f12180ak) && C15526s.m79938b(this.f12181sn, overseasConfigModel.f12181sn);
    }

    public final String getAk() {
        return this.f12180ak;
    }

    public final String getSn() {
        return this.f12181sn;
    }

    public int hashCode() {
        return (this.f12180ak.hashCode() * 31) + this.f12181sn.hashCode();
    }

    public final boolean isEmpty() {
        return this.f12180ak.length() == 0 || this.f12181sn.length() == 0;
    }

    public String toString() {
        return "OverseasConfigModel(ak=" + this.f12180ak + ", sn=" + this.f12181sn + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.f12180ak);
        parcel.writeString(this.f12181sn);
    }

    public OverseasConfigModel(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f12180ak = str;
        this.f12181sn = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OverseasConfigModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
