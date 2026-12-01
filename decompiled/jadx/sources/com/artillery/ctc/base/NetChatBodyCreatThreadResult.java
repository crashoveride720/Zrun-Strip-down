package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class NetChatBodyCreatThreadResult implements Parcelable {
    public static final Parcelable.Creator<NetChatBodyCreatThreadResult> CREATOR = new C2677a();

    /* JADX INFO: renamed from: id */
    private final String f12177id;

    /* JADX INFO: renamed from: com.artillery.ctc.base.NetChatBodyCreatThreadResult$a */
    public static final class C2677a implements Parcelable.Creator<NetChatBodyCreatThreadResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NetChatBodyCreatThreadResult createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NetChatBodyCreatThreadResult(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final NetChatBodyCreatThreadResult[] newArray(int i10) {
            return new NetChatBodyCreatThreadResult[i10];
        }
    }

    public /* synthetic */ NetChatBodyCreatThreadResult(String str, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str);
    }

    public static /* synthetic */ NetChatBodyCreatThreadResult copy$default(NetChatBodyCreatThreadResult netChatBodyCreatThreadResult, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = netChatBodyCreatThreadResult.f12177id;
        }
        return netChatBodyCreatThreadResult.copy(str);
    }

    public final String component1() {
        return this.f12177id;
    }

    public final NetChatBodyCreatThreadResult copy(String str) {
        return new NetChatBodyCreatThreadResult(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NetChatBodyCreatThreadResult) && C15526s.m79938b(this.f12177id, ((NetChatBodyCreatThreadResult) obj).f12177id);
    }

    public final String getId() {
        return this.f12177id;
    }

    public int hashCode() {
        String str = this.f12177id;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "NetChatBodyCreatThreadResult(id=" + this.f12177id + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.f12177id);
    }

    public NetChatBodyCreatThreadResult(String str) {
        this.f12177id = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NetChatBodyCreatThreadResult() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
