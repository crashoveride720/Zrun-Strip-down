package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class AzureConfigResult implements Parcelable {
    public static final Parcelable.Creator<AzureConfigResult> CREATOR = new C2606a();
    private final String message;
    private final AzureConfigData rows;
    private final String status;

    /* JADX INFO: renamed from: com.artillery.ctc.base.AzureConfigResult$a */
    public static final class C2606a implements Parcelable.Creator<AzureConfigResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AzureConfigResult createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new AzureConfigResult(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : AzureConfigData.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AzureConfigResult[] newArray(int i10) {
            return new AzureConfigResult[i10];
        }
    }

    public AzureConfigResult(String str, String str2, AzureConfigData azureConfigData) {
        str.getClass();
        this.status = str;
        this.message = str2;
        this.rows = azureConfigData;
    }

    public static /* synthetic */ AzureConfigResult copy$default(AzureConfigResult azureConfigResult, String str, String str2, AzureConfigData azureConfigData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = azureConfigResult.status;
        }
        if ((i10 & 2) != 0) {
            str2 = azureConfigResult.message;
        }
        if ((i10 & 4) != 0) {
            azureConfigData = azureConfigResult.rows;
        }
        return azureConfigResult.copy(str, str2, azureConfigData);
    }

    public final String component1() {
        return this.status;
    }

    public final String component2() {
        return this.message;
    }

    public final AzureConfigData component3() {
        return this.rows;
    }

    public final AzureConfigResult copy(String str, String str2, AzureConfigData azureConfigData) {
        str.getClass();
        return new AzureConfigResult(str, str2, azureConfigData);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AzureConfigResult)) {
            return false;
        }
        AzureConfigResult azureConfigResult = (AzureConfigResult) obj;
        return C15526s.m79938b(this.status, azureConfigResult.status) && C15526s.m79938b(this.message, azureConfigResult.message) && C15526s.m79938b(this.rows, azureConfigResult.rows);
    }

    public final String getMessage() {
        return this.message;
    }

    public final AzureConfigData getRows() {
        return this.rows;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AzureConfigData azureConfigData = this.rows;
        return iHashCode2 + (azureConfigData != null ? azureConfigData.hashCode() : 0);
    }

    public String toString() {
        return "AzureConfigResult(status=" + this.status + ", message=" + this.message + ", rows=" + this.rows + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.status);
        parcel.writeString(this.message);
        AzureConfigData azureConfigData = this.rows;
        if (azureConfigData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            azureConfigData.writeToParcel(parcel, i10);
        }
    }
}
