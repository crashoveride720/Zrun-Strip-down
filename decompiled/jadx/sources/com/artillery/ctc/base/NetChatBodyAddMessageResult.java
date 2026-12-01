package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class NetChatBodyAddMessageResult implements Parcelable {
    public static final Parcelable.Creator<NetChatBodyAddMessageResult> CREATOR = new C2676a();

    /* JADX INFO: renamed from: id */
    private final String f12176id;
    private final String thread_id;

    /* JADX INFO: renamed from: com.artillery.ctc.base.NetChatBodyAddMessageResult$a */
    public static final class C2676a implements Parcelable.Creator<NetChatBodyAddMessageResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NetChatBodyAddMessageResult createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NetChatBodyAddMessageResult(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final NetChatBodyAddMessageResult[] newArray(int i10) {
            return new NetChatBodyAddMessageResult[i10];
        }
    }

    public /* synthetic */ NetChatBodyAddMessageResult(String str, String str2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ NetChatBodyAddMessageResult copy$default(NetChatBodyAddMessageResult netChatBodyAddMessageResult, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = netChatBodyAddMessageResult.f12176id;
        }
        if ((i10 & 2) != 0) {
            str2 = netChatBodyAddMessageResult.thread_id;
        }
        return netChatBodyAddMessageResult.copy(str, str2);
    }

    public final String component1() {
        return this.f12176id;
    }

    public final String component2() {
        return this.thread_id;
    }

    public final NetChatBodyAddMessageResult copy(String str, String str2) {
        return new NetChatBodyAddMessageResult(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetChatBodyAddMessageResult)) {
            return false;
        }
        NetChatBodyAddMessageResult netChatBodyAddMessageResult = (NetChatBodyAddMessageResult) obj;
        return C15526s.m79938b(this.f12176id, netChatBodyAddMessageResult.f12176id) && C15526s.m79938b(this.thread_id, netChatBodyAddMessageResult.thread_id);
    }

    public final String getId() {
        return this.f12176id;
    }

    public final String getThread_id() {
        return this.thread_id;
    }

    public int hashCode() {
        String str = this.f12176id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.thread_id;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "NetChatBodyAddMessageResult(id=" + this.f12176id + ", thread_id=" + this.thread_id + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.f12176id);
        parcel.writeString(this.thread_id);
    }

    public NetChatBodyAddMessageResult(String str, String str2) {
        this.f12176id = str;
        this.thread_id = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NetChatBodyAddMessageResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
