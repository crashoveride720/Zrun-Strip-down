package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class StParModel implements Parcelable {
    public static final Parcelable.Creator<StParModel> CREATOR = new C2687a();
    public int channel;
    public int flag;
    public int from;
    public String gender;
    public boolean isRollback;
    public int sampleRate;
    public int sampleSizeInBits;

    /* JADX INFO: renamed from: to */
    public int f12184to;

    /* JADX INFO: renamed from: com.artillery.ctc.base.StParModel$a */
    public static final class C2687a implements Parcelable.Creator<StParModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final StParModel createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new StParModel(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final StParModel[] newArray(int i10) {
            return new StParModel[i10];
        }
    }

    public /* synthetic */ StParModel(int i10, int i11, int i12, int i13, int i14, int i15, String str, boolean z10, int i16, C15509j c15509j) {
        this(i10, i11, (i16 & 4) != 0 ? 2 : i12, (i16 & 8) != 0 ? 16000 : i13, (i16 & 16) != 0 ? 1 : i14, (i16 & 32) != 0 ? 2 : i15, (i16 & 64) != 0 ? "female" : str, (i16 & 128) != 0 ? true : z10);
    }

    public static /* synthetic */ StParModel copy$default(StParModel stParModel, int i10, int i11, int i12, int i13, int i14, int i15, String str, boolean z10, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i10 = stParModel.from;
        }
        if ((i16 & 2) != 0) {
            i11 = stParModel.f12184to;
        }
        if ((i16 & 4) != 0) {
            i12 = stParModel.flag;
        }
        if ((i16 & 8) != 0) {
            i13 = stParModel.sampleRate;
        }
        if ((i16 & 16) != 0) {
            i14 = stParModel.channel;
        }
        if ((i16 & 32) != 0) {
            i15 = stParModel.sampleSizeInBits;
        }
        if ((i16 & 64) != 0) {
            str = stParModel.gender;
        }
        if ((i16 & 128) != 0) {
            z10 = stParModel.isRollback;
        }
        String str2 = str;
        boolean z11 = z10;
        int i17 = i14;
        int i18 = i15;
        return stParModel.copy(i10, i11, i12, i13, i17, i18, str2, z11);
    }

    public final int component1() {
        return this.from;
    }

    public final int component2() {
        return this.f12184to;
    }

    public final int component3() {
        return this.flag;
    }

    public final int component4() {
        return this.sampleRate;
    }

    public final int component5() {
        return this.channel;
    }

    public final int component6() {
        return this.sampleSizeInBits;
    }

    public final String component7() {
        return this.gender;
    }

    public final boolean component8() {
        return this.isRollback;
    }

    public final StParModel copy(int i10, int i11, int i12, int i13, int i14, int i15, String str, boolean z10) {
        str.getClass();
        return new StParModel(i10, i11, i12, i13, i14, i15, str, z10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StParModel)) {
            return false;
        }
        StParModel stParModel = (StParModel) obj;
        return this.from == stParModel.from && this.f12184to == stParModel.f12184to && this.flag == stParModel.flag && this.sampleRate == stParModel.sampleRate && this.channel == stParModel.channel && this.sampleSizeInBits == stParModel.sampleSizeInBits && C15526s.m79938b(this.gender, stParModel.gender) && this.isRollback == stParModel.isRollback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    public int hashCode() {
        int iHashCode = ((((((((((((Integer.hashCode(this.from) * 31) + Integer.hashCode(this.f12184to)) * 31) + Integer.hashCode(this.flag)) * 31) + Integer.hashCode(this.sampleRate)) * 31) + Integer.hashCode(this.channel)) * 31) + Integer.hashCode(this.sampleSizeInBits)) * 31) + this.gender.hashCode()) * 31;
        boolean z10 = this.isRollback;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode + r10;
    }

    public String toString() {
        return "StParModel(from=" + this.from + ", to=" + this.f12184to + ", flag=" + this.flag + ", sampleRate=" + this.sampleRate + ", channel=" + this.channel + ", sampleSizeInBits=" + this.sampleSizeInBits + ", gender=" + this.gender + ", isRollback=" + this.isRollback + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeInt(this.from);
        parcel.writeInt(this.f12184to);
        parcel.writeInt(this.flag);
        parcel.writeInt(this.sampleRate);
        parcel.writeInt(this.channel);
        parcel.writeInt(this.sampleSizeInBits);
        parcel.writeString(this.gender);
        parcel.writeInt(this.isRollback ? 1 : 0);
    }

    public StParModel(int i10, int i11, int i12, int i13, int i14, int i15, String str, boolean z10) {
        str.getClass();
        this.from = i10;
        this.f12184to = i11;
        this.flag = i12;
        this.sampleRate = i13;
        this.channel = i14;
        this.sampleSizeInBits = i15;
        this.gender = str;
        this.isRollback = z10;
    }
}
