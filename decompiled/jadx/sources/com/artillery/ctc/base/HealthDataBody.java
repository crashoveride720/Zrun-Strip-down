package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class HealthDataBody implements Parcelable, BaseCat {
    public static final Parcelable.Creator<HealthDataBody> CREATOR = new C2626a();
    public String analyseType;
    public HealthData data;
    public String deviceId;
    public String tid;
    public int type;

    /* JADX INFO: renamed from: com.artillery.ctc.base.HealthDataBody$a */
    public static final class C2626a implements Parcelable.Creator<HealthDataBody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HealthDataBody createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new HealthDataBody(parcel.readInt(), parcel.readString(), parcel.readString(), HealthData.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HealthDataBody[] newArray(int i10) {
            return new HealthDataBody[i10];
        }
    }

    public HealthDataBody(int i10, String str, String str2, HealthData healthData, String str3) {
        str.getClass();
        str2.getClass();
        healthData.getClass();
        str3.getClass();
        this.type = i10;
        this.deviceId = str;
        this.analyseType = str2;
        this.data = healthData;
        this.tid = str3;
    }

    public static /* synthetic */ HealthDataBody copy$default(HealthDataBody healthDataBody, int i10, String str, String str2, HealthData healthData, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = healthDataBody.type;
        }
        if ((i11 & 2) != 0) {
            str = healthDataBody.deviceId;
        }
        if ((i11 & 4) != 0) {
            str2 = healthDataBody.analyseType;
        }
        if ((i11 & 8) != 0) {
            healthData = healthDataBody.data;
        }
        if ((i11 & 16) != 0) {
            str3 = healthDataBody.tid;
        }
        String str4 = str3;
        String str5 = str2;
        return healthDataBody.copy(i10, str, str5, healthData, str4);
    }

    public final int component1() {
        return this.type;
    }

    public final String component2() {
        return this.deviceId;
    }

    public final String component3() {
        return this.analyseType;
    }

    public final HealthData component4() {
        return this.data;
    }

    public final String component5() {
        return this.tid;
    }

    public final HealthDataBody copy(int i10, String str, String str2, HealthData healthData, String str3) {
        str.getClass();
        str2.getClass();
        healthData.getClass();
        str3.getClass();
        return new HealthDataBody(i10, str, str2, healthData, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HealthDataBody)) {
            return false;
        }
        HealthDataBody healthDataBody = (HealthDataBody) obj;
        return this.type == healthDataBody.type && C15526s.m79938b(this.deviceId, healthDataBody.deviceId) && C15526s.m79938b(this.analyseType, healthDataBody.analyseType) && C15526s.m79938b(this.data, healthDataBody.data) && C15526s.m79938b(this.tid, healthDataBody.tid);
    }

    @Override // com.artillery.ctc.base.BaseCat
    public int getCatType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.type) * 31) + this.deviceId.hashCode()) * 31) + this.analyseType.hashCode()) * 31) + this.data.hashCode()) * 31) + this.tid.hashCode();
    }

    public String toString() {
        return "HealthDataBody(type=" + this.type + ", deviceId=" + this.deviceId + ", analyseType=" + this.analyseType + ", data=" + this.data + ", tid=" + this.tid + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeInt(this.type);
        parcel.writeString(this.deviceId);
        parcel.writeString(this.analyseType);
        this.data.writeToParcel(parcel, i10);
        parcel.writeString(this.tid);
    }

    public /* synthetic */ HealthDataBody(int i10, String str, String str2, HealthData healthData, String str3, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 3 : i10, str, str2, healthData, (i11 & 16) != 0 ? "" : str3);
    }
}
