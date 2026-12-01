package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class NetChatUsageItem implements Parcelable {
    public static final Parcelable.Creator<NetChatUsageItem> CREATOR = new C2681a();
    private final long completion_tokens;
    private final long prompt_tokens;
    private final long total_tokens;

    /* JADX INFO: renamed from: com.artillery.ctc.base.NetChatUsageItem$a */
    public static final class C2681a implements Parcelable.Creator<NetChatUsageItem> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NetChatUsageItem createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NetChatUsageItem(parcel.readLong(), parcel.readLong(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final NetChatUsageItem[] newArray(int i10) {
            return new NetChatUsageItem[i10];
        }
    }

    public NetChatUsageItem(long j10, long j11, long j12) {
        this.completion_tokens = j10;
        this.prompt_tokens = j11;
        this.total_tokens = j12;
    }

    public static /* synthetic */ NetChatUsageItem copy$default(NetChatUsageItem netChatUsageItem, long j10, long j11, long j12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = netChatUsageItem.completion_tokens;
        }
        long j13 = j10;
        if ((i10 & 2) != 0) {
            j11 = netChatUsageItem.prompt_tokens;
        }
        long j14 = j11;
        if ((i10 & 4) != 0) {
            j12 = netChatUsageItem.total_tokens;
        }
        return netChatUsageItem.copy(j13, j14, j12);
    }

    public final long component1() {
        return this.completion_tokens;
    }

    public final long component2() {
        return this.prompt_tokens;
    }

    public final long component3() {
        return this.total_tokens;
    }

    public final NetChatUsageItem copy(long j10, long j11, long j12) {
        return new NetChatUsageItem(j10, j11, j12);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetChatUsageItem)) {
            return false;
        }
        NetChatUsageItem netChatUsageItem = (NetChatUsageItem) obj;
        return this.completion_tokens == netChatUsageItem.completion_tokens && this.prompt_tokens == netChatUsageItem.prompt_tokens && this.total_tokens == netChatUsageItem.total_tokens;
    }

    public final long getCompletion_tokens() {
        return this.completion_tokens;
    }

    public final long getPrompt_tokens() {
        return this.prompt_tokens;
    }

    public final long getTotal_tokens() {
        return this.total_tokens;
    }

    public int hashCode() {
        return (((Long.hashCode(this.completion_tokens) * 31) + Long.hashCode(this.prompt_tokens)) * 31) + Long.hashCode(this.total_tokens);
    }

    public String toString() {
        return "NetChatUsageItem(completion_tokens=" + this.completion_tokens + ", prompt_tokens=" + this.prompt_tokens + ", total_tokens=" + this.total_tokens + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeLong(this.completion_tokens);
        parcel.writeLong(this.prompt_tokens);
        parcel.writeLong(this.total_tokens);
    }
}
