package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class NetChatBody implements Parcelable {
    public static final Parcelable.Creator<NetChatBody> CREATOR = new C2675a();
    public final ChatRequestBody.Oversea param;
    public final String requestId;
    public final int type;

    /* JADX INFO: renamed from: com.artillery.ctc.base.NetChatBody$a */
    public static final class C2675a implements Parcelable.Creator<NetChatBody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NetChatBody createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NetChatBody(parcel.readString(), parcel.readInt(), ChatRequestBody.Oversea.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final NetChatBody[] newArray(int i10) {
            return new NetChatBody[i10];
        }
    }

    public /* synthetic */ NetChatBody(String str, int i10, ChatRequestBody.Oversea oversea, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? 1 : i10, oversea);
    }

    public static /* synthetic */ NetChatBody copy$default(NetChatBody netChatBody, String str, int i10, ChatRequestBody.Oversea oversea, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = netChatBody.requestId;
        }
        if ((i11 & 2) != 0) {
            i10 = netChatBody.type;
        }
        if ((i11 & 4) != 0) {
            oversea = netChatBody.param;
        }
        return netChatBody.copy(str, i10, oversea);
    }

    public final String component1() {
        return this.requestId;
    }

    public final int component2() {
        return this.type;
    }

    public final ChatRequestBody.Oversea component3() {
        return this.param;
    }

    public final NetChatBody copy(String str, int i10, ChatRequestBody.Oversea oversea) {
        oversea.getClass();
        return new NetChatBody(str, i10, oversea);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetChatBody)) {
            return false;
        }
        NetChatBody netChatBody = (NetChatBody) obj;
        return C15526s.m79938b(this.requestId, netChatBody.requestId) && this.type == netChatBody.type && C15526s.m79938b(this.param, netChatBody.param);
    }

    public int hashCode() {
        String str = this.requestId;
        return ((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + this.param.hashCode();
    }

    public String toString() {
        return "NetChatBody(requestId=" + this.requestId + ", type=" + this.type + ", param=" + this.param + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.requestId);
        parcel.writeInt(this.type);
        this.param.writeToParcel(parcel, i10);
    }

    public NetChatBody(String str, int i10, ChatRequestBody.Oversea oversea) {
        oversea.getClass();
        this.requestId = str;
        this.type = i10;
        this.param = oversea;
    }
}
