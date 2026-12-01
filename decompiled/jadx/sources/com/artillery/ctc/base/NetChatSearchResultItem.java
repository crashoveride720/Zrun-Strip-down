package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class NetChatSearchResultItem implements Parcelable {
    public static final Parcelable.Creator<NetChatSearchResultItem> CREATOR = new C2680a();
    private final Delta delta;

    /* JADX INFO: renamed from: id */
    private final String f12178id;
    private final String object;
    private final String status;
    private final NetChatUsageItem usage;

    /* JADX INFO: renamed from: com.artillery.ctc.base.NetChatSearchResultItem$a */
    public static final class C2680a implements Parcelable.Creator<NetChatSearchResultItem> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NetChatSearchResultItem createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NetChatSearchResultItem(Delta.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : NetChatUsageItem.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final NetChatSearchResultItem[] newArray(int i10) {
            return new NetChatSearchResultItem[i10];
        }
    }

    public NetChatSearchResultItem(Delta delta, String str, String str2, String str3, NetChatUsageItem netChatUsageItem) {
        delta.getClass();
        str.getClass();
        str2.getClass();
        this.delta = delta;
        this.f12178id = str;
        this.object = str2;
        this.status = str3;
        this.usage = netChatUsageItem;
    }

    public static /* synthetic */ NetChatSearchResultItem copy$default(NetChatSearchResultItem netChatSearchResultItem, Delta delta, String str, String str2, String str3, NetChatUsageItem netChatUsageItem, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            delta = netChatSearchResultItem.delta;
        }
        if ((i10 & 2) != 0) {
            str = netChatSearchResultItem.f12178id;
        }
        if ((i10 & 4) != 0) {
            str2 = netChatSearchResultItem.object;
        }
        if ((i10 & 8) != 0) {
            str3 = netChatSearchResultItem.status;
        }
        if ((i10 & 16) != 0) {
            netChatUsageItem = netChatSearchResultItem.usage;
        }
        NetChatUsageItem netChatUsageItem2 = netChatUsageItem;
        String str4 = str2;
        return netChatSearchResultItem.copy(delta, str, str4, str3, netChatUsageItem2);
    }

    public final Delta component1() {
        return this.delta;
    }

    public final String component2() {
        return this.f12178id;
    }

    public final String component3() {
        return this.object;
    }

    public final String component4() {
        return this.status;
    }

    public final NetChatUsageItem component5() {
        return this.usage;
    }

    public final NetChatSearchResultItem copy(Delta delta, String str, String str2, String str3, NetChatUsageItem netChatUsageItem) {
        delta.getClass();
        str.getClass();
        str2.getClass();
        return new NetChatSearchResultItem(delta, str, str2, str3, netChatUsageItem);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetChatSearchResultItem)) {
            return false;
        }
        NetChatSearchResultItem netChatSearchResultItem = (NetChatSearchResultItem) obj;
        return C15526s.m79938b(this.delta, netChatSearchResultItem.delta) && C15526s.m79938b(this.f12178id, netChatSearchResultItem.f12178id) && C15526s.m79938b(this.object, netChatSearchResultItem.object) && C15526s.m79938b(this.status, netChatSearchResultItem.status) && C15526s.m79938b(this.usage, netChatSearchResultItem.usage);
    }

    public final Delta getDelta() {
        return this.delta;
    }

    public final String getId() {
        return this.f12178id;
    }

    public final String getObject() {
        return this.object;
    }

    public final String getStatus() {
        return this.status;
    }

    public final NetChatUsageItem getUsage() {
        return this.usage;
    }

    public int hashCode() {
        int iHashCode = ((((this.delta.hashCode() * 31) + this.f12178id.hashCode()) * 31) + this.object.hashCode()) * 31;
        String str = this.status;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        NetChatUsageItem netChatUsageItem = this.usage;
        return iHashCode2 + (netChatUsageItem != null ? netChatUsageItem.hashCode() : 0);
    }

    public String toString() {
        return "NetChatSearchResultItem(delta=" + this.delta + ", id=" + this.f12178id + ", object=" + this.object + ", status=" + this.status + ", usage=" + this.usage + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        this.delta.writeToParcel(parcel, i10);
        parcel.writeString(this.f12178id);
        parcel.writeString(this.object);
        parcel.writeString(this.status);
        NetChatUsageItem netChatUsageItem = this.usage;
        if (netChatUsageItem == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            netChatUsageItem.writeToParcel(parcel, i10);
        }
    }

    public /* synthetic */ NetChatSearchResultItem(Delta delta, String str, String str2, String str3, NetChatUsageItem netChatUsageItem, int i10, C15509j c15509j) {
        this(delta, str, str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : netChatUsageItem);
    }
}
