package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class WrapResult implements Parcelable {
    public static final Parcelable.Creator<WrapResult> CREATOR = new C2700a();
    public final int code;
    public final String data;
    public final String message;
    public final Boolean success;
    public final long timestamp;

    /* JADX INFO: renamed from: com.artillery.ctc.base.WrapResult$a */
    public static final class C2700a implements Parcelable.Creator<WrapResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WrapResult createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            parcel.getClass();
            int i10 = parcel.readInt();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new WrapResult(i10, boolValueOf, parcel.readString(), parcel.readString(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final WrapResult[] newArray(int i10) {
            return new WrapResult[i10];
        }
    }

    public WrapResult(int i10, Boolean bool, String str, String str2, long j10) {
        this.code = i10;
        this.success = bool;
        this.data = str;
        this.message = str2;
        this.timestamp = j10;
    }

    public static /* synthetic */ WrapResult copy$default(WrapResult wrapResult, int i10, Boolean bool, String str, String str2, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = wrapResult.code;
        }
        if ((i11 & 2) != 0) {
            bool = wrapResult.success;
        }
        if ((i11 & 4) != 0) {
            str = wrapResult.data;
        }
        if ((i11 & 8) != 0) {
            str2 = wrapResult.message;
        }
        if ((i11 & 16) != 0) {
            j10 = wrapResult.timestamp;
        }
        long j11 = j10;
        return wrapResult.copy(i10, bool, str, str2, j11);
    }

    public final int component1() {
        return this.code;
    }

    public final Boolean component2() {
        return this.success;
    }

    public final String component3() {
        return this.data;
    }

    public final String component4() {
        return this.message;
    }

    public final long component5() {
        return this.timestamp;
    }

    public final WrapResult copy(int i10, Boolean bool, String str, String str2, long j10) {
        return new WrapResult(i10, bool, str, str2, j10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WrapResult)) {
            return false;
        }
        WrapResult wrapResult = (WrapResult) obj;
        return this.code == wrapResult.code && C15526s.m79938b(this.success, wrapResult.success) && C15526s.m79938b(this.data, wrapResult.data) && C15526s.m79938b(this.message, wrapResult.message) && this.timestamp == wrapResult.timestamp;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.code) * 31;
        Boolean bool = this.success;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.data;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "WrapResult(code=" + this.code + ", success=" + this.success + ", data=" + this.data + ", message=" + this.message + ", timestamp=" + this.timestamp + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.os.Parcel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ?? BooleanValue;
        parcel.getClass();
        parcel.writeInt(this.code);
        Boolean bool = this.success;
        if (bool == null) {
            BooleanValue = 0;
        } else {
            parcel.writeInt(1);
            BooleanValue = bool.booleanValue();
        }
        parcel.writeInt(BooleanValue);
        parcel.writeString(this.data);
        parcel.writeString(this.message);
        parcel.writeLong(this.timestamp);
    }
}
