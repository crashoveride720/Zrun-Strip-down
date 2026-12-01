package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class NetChatBodyTokenResult implements Parcelable {
    public static final Parcelable.Creator<NetChatBodyTokenResult> CREATOR = new C2679a();
    private final String access_token;
    private final Long expires_in;
    private final Long expires_on;
    private final Long ext_expires_in;
    private final Long not_before;
    private final String resource;
    private final String token_type;

    /* JADX INFO: renamed from: com.artillery.ctc.base.NetChatBodyTokenResult$a */
    public static final class C2679a implements Parcelable.Creator<NetChatBodyTokenResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NetChatBodyTokenResult createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NetChatBodyTokenResult(parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null, parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final NetChatBodyTokenResult[] newArray(int i10) {
            return new NetChatBodyTokenResult[i10];
        }
    }

    public /* synthetic */ NetChatBodyTokenResult(String str, Long l10, Long l11, Long l12, Long l13, String str2, String str3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? null : l11, (i10 & 8) != 0 ? null : l12, (i10 & 16) != 0 ? null : l13, (i10 & 32) != 0 ? null : str2, (i10 & 64) != 0 ? null : str3);
    }

    public static /* synthetic */ NetChatBodyTokenResult copy$default(NetChatBodyTokenResult netChatBodyTokenResult, String str, Long l10, Long l11, Long l12, Long l13, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = netChatBodyTokenResult.token_type;
        }
        if ((i10 & 2) != 0) {
            l10 = netChatBodyTokenResult.expires_in;
        }
        if ((i10 & 4) != 0) {
            l11 = netChatBodyTokenResult.ext_expires_in;
        }
        if ((i10 & 8) != 0) {
            l12 = netChatBodyTokenResult.expires_on;
        }
        if ((i10 & 16) != 0) {
            l13 = netChatBodyTokenResult.not_before;
        }
        if ((i10 & 32) != 0) {
            str2 = netChatBodyTokenResult.resource;
        }
        if ((i10 & 64) != 0) {
            str3 = netChatBodyTokenResult.access_token;
        }
        String str4 = str2;
        String str5 = str3;
        Long l14 = l13;
        Long l15 = l11;
        return netChatBodyTokenResult.copy(str, l10, l15, l12, l14, str4, str5);
    }

    public final String component1() {
        return this.token_type;
    }

    public final Long component2() {
        return this.expires_in;
    }

    public final Long component3() {
        return this.ext_expires_in;
    }

    public final Long component4() {
        return this.expires_on;
    }

    public final Long component5() {
        return this.not_before;
    }

    public final String component6() {
        return this.resource;
    }

    public final String component7() {
        return this.access_token;
    }

    public final NetChatBodyTokenResult copy(String str, Long l10, Long l11, Long l12, Long l13, String str2, String str3) {
        return new NetChatBodyTokenResult(str, l10, l11, l12, l13, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetChatBodyTokenResult)) {
            return false;
        }
        NetChatBodyTokenResult netChatBodyTokenResult = (NetChatBodyTokenResult) obj;
        return C15526s.m79938b(this.token_type, netChatBodyTokenResult.token_type) && C15526s.m79938b(this.expires_in, netChatBodyTokenResult.expires_in) && C15526s.m79938b(this.ext_expires_in, netChatBodyTokenResult.ext_expires_in) && C15526s.m79938b(this.expires_on, netChatBodyTokenResult.expires_on) && C15526s.m79938b(this.not_before, netChatBodyTokenResult.not_before) && C15526s.m79938b(this.resource, netChatBodyTokenResult.resource) && C15526s.m79938b(this.access_token, netChatBodyTokenResult.access_token);
    }

    public final String getAccess_token() {
        return this.access_token;
    }

    public final Long getExpires_in() {
        return this.expires_in;
    }

    public final Long getExpires_on() {
        return this.expires_on;
    }

    public final Long getExt_expires_in() {
        return this.ext_expires_in;
    }

    public final Long getNot_before() {
        return this.not_before;
    }

    public final String getResource() {
        return this.resource;
    }

    public final String getToken_type() {
        return this.token_type;
    }

    public int hashCode() {
        String str = this.token_type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.expires_in;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.ext_expires_in;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.expires_on;
        int iHashCode4 = (iHashCode3 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.not_before;
        int iHashCode5 = (iHashCode4 + (l13 == null ? 0 : l13.hashCode())) * 31;
        String str2 = this.resource;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.access_token;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "NetChatBodyTokenResult(token_type=" + this.token_type + ", expires_in=" + this.expires_in + ", ext_expires_in=" + this.ext_expires_in + ", expires_on=" + this.expires_on + ", not_before=" + this.not_before + ", resource=" + this.resource + ", access_token=" + this.access_token + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.token_type);
        Long l10 = this.expires_in;
        if (l10 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l10.longValue());
        }
        Long l11 = this.ext_expires_in;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        Long l12 = this.expires_on;
        if (l12 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l12.longValue());
        }
        Long l13 = this.not_before;
        if (l13 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l13.longValue());
        }
        parcel.writeString(this.resource);
        parcel.writeString(this.access_token);
    }

    public NetChatBodyTokenResult(String str, Long l10, Long l11, Long l12, Long l13, String str2, String str3) {
        this.token_type = str;
        this.expires_in = l10;
        this.ext_expires_in = l11;
        this.expires_on = l12;
        this.not_before = l13;
        this.resource = str2;
        this.access_token = str3;
    }

    public NetChatBodyTokenResult() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
