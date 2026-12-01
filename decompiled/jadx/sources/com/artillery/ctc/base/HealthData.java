package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class HealthData implements Parcelable {
    public static final Parcelable.Creator<HealthData> CREATOR = new C2625a();
    public List<Data> runningData;

    @Keep
    public static final class Data implements Parcelable {
        public static final Parcelable.Creator<Data> CREATOR = new C2624a();
        public String avgHeartRate;
        public String distance;
        public String maxHeartRate;
        public String minHeartRate;
        public String speed;
        public String steps;

        /* JADX INFO: renamed from: com.artillery.ctc.base.HealthData$Data$a */
        public static final class C2624a implements Parcelable.Creator<Data> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Data createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Data(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Data[] newArray(int i10) {
                return new Data[i10];
            }
        }

        public Data(String str, String str2, String str3, String str4, String str5, String str6) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            str5.getClass();
            str6.getClass();
            this.distance = str;
            this.speed = str2;
            this.steps = str3;
            this.maxHeartRate = str4;
            this.minHeartRate = str5;
            this.avgHeartRate = str6;
        }

        public static /* synthetic */ Data copy$default(Data data, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = data.distance;
            }
            if ((i10 & 2) != 0) {
                str2 = data.speed;
            }
            if ((i10 & 4) != 0) {
                str3 = data.steps;
            }
            if ((i10 & 8) != 0) {
                str4 = data.maxHeartRate;
            }
            if ((i10 & 16) != 0) {
                str5 = data.minHeartRate;
            }
            if ((i10 & 32) != 0) {
                str6 = data.avgHeartRate;
            }
            String str7 = str5;
            String str8 = str6;
            return data.copy(str, str2, str3, str4, str7, str8);
        }

        public final String component1() {
            return this.distance;
        }

        public final String component2() {
            return this.speed;
        }

        public final String component3() {
            return this.steps;
        }

        public final String component4() {
            return this.maxHeartRate;
        }

        public final String component5() {
            return this.minHeartRate;
        }

        public final String component6() {
            return this.avgHeartRate;
        }

        public final Data copy(String str, String str2, String str3, String str4, String str5, String str6) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            str5.getClass();
            str6.getClass();
            return new Data(str, str2, str3, str4, str5, str6);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C15526s.m79938b(this.distance, data.distance) && C15526s.m79938b(this.speed, data.speed) && C15526s.m79938b(this.steps, data.steps) && C15526s.m79938b(this.maxHeartRate, data.maxHeartRate) && C15526s.m79938b(this.minHeartRate, data.minHeartRate) && C15526s.m79938b(this.avgHeartRate, data.avgHeartRate);
        }

        public int hashCode() {
            return (((((((((this.distance.hashCode() * 31) + this.speed.hashCode()) * 31) + this.steps.hashCode()) * 31) + this.maxHeartRate.hashCode()) * 31) + this.minHeartRate.hashCode()) * 31) + this.avgHeartRate.hashCode();
        }

        public String toString() {
            return "Data(distance=" + this.distance + ", speed=" + this.speed + ", steps=" + this.steps + ", maxHeartRate=" + this.maxHeartRate + ", minHeartRate=" + this.minHeartRate + ", avgHeartRate=" + this.avgHeartRate + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeString(this.distance);
            parcel.writeString(this.speed);
            parcel.writeString(this.steps);
            parcel.writeString(this.maxHeartRate);
            parcel.writeString(this.minHeartRate);
            parcel.writeString(this.avgHeartRate);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.HealthData$a */
    public static final class C2625a implements Parcelable.Creator<HealthData> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HealthData createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 != i10; i11++) {
                arrayList.add(Data.CREATOR.createFromParcel(parcel));
            }
            return new HealthData(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HealthData[] newArray(int i10) {
            return new HealthData[i10];
        }
    }

    public HealthData(List<Data> list) {
        list.getClass();
        this.runningData = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HealthData copy$default(HealthData healthData, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = healthData.runningData;
        }
        return healthData.copy(list);
    }

    public final List<Data> component1() {
        return this.runningData;
    }

    public final HealthData copy(List<Data> list) {
        list.getClass();
        return new HealthData(list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HealthData) && C15526s.m79938b(this.runningData, ((HealthData) obj).runningData);
    }

    public int hashCode() {
        return this.runningData.hashCode();
    }

    public String toString() {
        return "HealthData(runningData=" + this.runningData + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        List<Data> list = this.runningData;
        parcel.writeInt(list.size());
        Iterator<Data> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, i10);
        }
    }
}
