package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class NetChatBodyResult implements Parcelable {
    public static final Parcelable.Creator<NetChatBodyResult> CREATOR = new C2678a();
    private final Integer code;
    private final String data;
    private final String message;
    private final Boolean success;
    private final Long timestamp;

    /* JADX INFO: renamed from: com.artillery.ctc.base.NetChatBodyResult$a */
    public static final class C2678a implements Parcelable.Creator<NetChatBodyResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NetChatBodyResult createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            parcel.getClass();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string = parcel.readString();
            Long lValueOf = null;
            Boolean bool = boolValueOf;
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new NetChatBodyResult(numValueOf, bool, string, string2, lValueOf);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final NetChatBodyResult[] newArray(int i10) {
            return new NetChatBodyResult[i10];
        }
    }

    public /* synthetic */ NetChatBodyResult(Integer num, Boolean bool, String str, String str2, Long l10, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : l10);
    }

    public static /* synthetic */ NetChatBodyResult copy$default(NetChatBodyResult netChatBodyResult, Integer num, Boolean bool, String str, String str2, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = netChatBodyResult.code;
        }
        if ((i10 & 2) != 0) {
            bool = netChatBodyResult.success;
        }
        if ((i10 & 4) != 0) {
            str = netChatBodyResult.data;
        }
        if ((i10 & 8) != 0) {
            str2 = netChatBodyResult.message;
        }
        if ((i10 & 16) != 0) {
            l10 = netChatBodyResult.timestamp;
        }
        Long l11 = l10;
        String str3 = str;
        return netChatBodyResult.copy(num, bool, str3, str2, l11);
    }

    public final Integer component1() {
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

    public final Long component5() {
        return this.timestamp;
    }

    public final NetChatBodyResult copy(Integer num, Boolean bool, String str, String str2, Long l10) {
        return new NetChatBodyResult(num, bool, str, str2, l10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetChatBodyResult)) {
            return false;
        }
        NetChatBodyResult netChatBodyResult = (NetChatBodyResult) obj;
        return C15526s.m79938b(this.code, netChatBodyResult.code) && C15526s.m79938b(this.success, netChatBodyResult.success) && C15526s.m79938b(this.data, netChatBodyResult.data) && C15526s.m79938b(this.message, netChatBodyResult.message) && C15526s.m79938b(this.timestamp, netChatBodyResult.timestamp);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final String getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        Integer num = this.code;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.success;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.data;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l10 = this.timestamp;
        return iHashCode4 + (l10 != null ? l10.hashCode() : 0);
    }

    public String toString() {
        return "NetChatBodyResult(code=" + this.code + ", success=" + this.success + ", data=" + this.data + ", message=" + this.message + ", timestamp=" + this.timestamp + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        Integer num = this.code;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Boolean bool = this.success;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.data);
        parcel.writeString(this.message);
        Long l10 = this.timestamp;
        if (l10 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l10.longValue());
        }
    }

    public NetChatBodyResult(Integer num, Boolean bool, String str, String str2, Long l10) {
        this.code = num;
        this.success = bool;
        this.data = str;
        this.message = str2;
        this.timestamp = l10;
    }

    public NetChatBodyResult() {
        this(null, null, null, null, null, 31, null);
    }
}
