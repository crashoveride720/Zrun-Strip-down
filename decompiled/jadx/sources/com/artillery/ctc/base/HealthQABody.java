package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class HealthQABody implements Parcelable, BaseCat {
    public static final Parcelable.Creator<HealthQABody> CREATOR = new C2627a();
    public String deviceId;
    public Map<String, String> info;
    public String query;
    public String tid;
    public int type;

    /* JADX INFO: renamed from: com.artillery.ctc.base.HealthQABody$a */
    public static final class C2627a implements Parcelable.Creator<HealthQABody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HealthQABody createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i10 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
            for (int i11 = 0; i11 != i10; i11++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            return new HealthQABody(string, string2, linkedHashMap, parcel.readInt(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HealthQABody[] newArray(int i10) {
            return new HealthQABody[i10];
        }
    }

    public HealthQABody(String str, String str2, Map<String, String> map, int i10, String str3) {
        str.getClass();
        str2.getClass();
        map.getClass();
        str3.getClass();
        this.deviceId = str;
        this.query = str2;
        this.info = map;
        this.type = i10;
        this.tid = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HealthQABody copy$default(HealthQABody healthQABody, String str, String str2, Map map, int i10, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = healthQABody.deviceId;
        }
        if ((i11 & 2) != 0) {
            str2 = healthQABody.query;
        }
        if ((i11 & 4) != 0) {
            map = healthQABody.info;
        }
        if ((i11 & 8) != 0) {
            i10 = healthQABody.type;
        }
        if ((i11 & 16) != 0) {
            str3 = healthQABody.tid;
        }
        String str4 = str3;
        Map map2 = map;
        return healthQABody.copy(str, str2, map2, i10, str4);
    }

    public final String component1() {
        return this.deviceId;
    }

    public final String component2() {
        return this.query;
    }

    public final Map<String, String> component3() {
        return this.info;
    }

    public final int component4() {
        return this.type;
    }

    public final String component5() {
        return this.tid;
    }

    public final HealthQABody copy(String str, String str2, Map<String, String> map, int i10, String str3) {
        str.getClass();
        str2.getClass();
        map.getClass();
        str3.getClass();
        return new HealthQABody(str, str2, map, i10, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HealthQABody)) {
            return false;
        }
        HealthQABody healthQABody = (HealthQABody) obj;
        return C15526s.m79938b(this.deviceId, healthQABody.deviceId) && C15526s.m79938b(this.query, healthQABody.query) && C15526s.m79938b(this.info, healthQABody.info) && this.type == healthQABody.type && C15526s.m79938b(this.tid, healthQABody.tid);
    }

    @Override // com.artillery.ctc.base.BaseCat
    public int getCatType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((this.deviceId.hashCode() * 31) + this.query.hashCode()) * 31) + this.info.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + this.tid.hashCode();
    }

    public String toString() {
        return "HealthQABody(deviceId=" + this.deviceId + ", query=" + this.query + ", info=" + this.info + ", type=" + this.type + ", tid=" + this.tid + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.deviceId);
        parcel.writeString(this.query);
        Map<String, String> map = this.info;
        parcel.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
        parcel.writeInt(this.type);
        parcel.writeString(this.tid);
    }

    public /* synthetic */ HealthQABody(String str, String str2, Map map, int i10, String str3, int i11, C15509j c15509j) {
        this(str, str2, map, (i11 & 8) != 0 ? 4 : i10, (i11 & 16) != 0 ? "" : str3);
    }
}
