package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class AzureConfigData implements Parcelable {
    public static final Parcelable.Creator<AzureConfigData> CREATOR = new C2605a();
    private final String area;
    private final String azureApiKey;
    private final String endpoint;

    /* JADX INFO: renamed from: com.artillery.ctc.base.AzureConfigData$a */
    public static final class C2605a implements Parcelable.Creator<AzureConfigData> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AzureConfigData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new AzureConfigData(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AzureConfigData[] newArray(int i10) {
            return new AzureConfigData[i10];
        }
    }

    public AzureConfigData(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.azureApiKey = str;
        this.area = str2;
        this.endpoint = str3;
    }

    public static /* synthetic */ AzureConfigData copy$default(AzureConfigData azureConfigData, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = azureConfigData.azureApiKey;
        }
        if ((i10 & 2) != 0) {
            str2 = azureConfigData.area;
        }
        if ((i10 & 4) != 0) {
            str3 = azureConfigData.endpoint;
        }
        return azureConfigData.copy(str, str2, str3);
    }

    public final String component1() {
        return this.azureApiKey;
    }

    public final String component2() {
        return this.area;
    }

    public final String component3() {
        return this.endpoint;
    }

    public final AzureConfigData copy(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new AzureConfigData(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AzureConfigData)) {
            return false;
        }
        AzureConfigData azureConfigData = (AzureConfigData) obj;
        return C15526s.m79938b(this.azureApiKey, azureConfigData.azureApiKey) && C15526s.m79938b(this.area, azureConfigData.area) && C15526s.m79938b(this.endpoint, azureConfigData.endpoint);
    }

    public final String getArea() {
        return this.area;
    }

    public final String getAzureApiKey() {
        return this.azureApiKey;
    }

    public final String getEndpoint() {
        return this.endpoint;
    }

    public int hashCode() {
        return (((this.azureApiKey.hashCode() * 31) + this.area.hashCode()) * 31) + this.endpoint.hashCode();
    }

    public String toString() {
        return "AzureConfigData(azureApiKey=" + this.azureApiKey + ", area=" + this.area + ", endpoint=" + this.endpoint + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.azureApiKey);
        parcel.writeString(this.area);
        parcel.writeString(this.endpoint);
    }
}
