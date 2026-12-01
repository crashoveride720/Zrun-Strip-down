package com.baidu.mapapi.search.share;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;

/* JADX INFO: loaded from: classes2.dex */
public class ShareUrlResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<ShareUrlResult> CREATOR = new C3903a();

    /* JADX INFO: renamed from: a */
    private String f19632a;

    /* JADX INFO: renamed from: b */
    private int f19633b;

    public ShareUrlResult(Parcel parcel) {
        this.f19632a = parcel.readString();
        this.f19633b = parcel.readInt();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getUrl() {
        return this.f19632a;
    }

    public void setType(int i10) {
        this.f19633b = i10;
    }

    public void setUrl(String str) {
        this.f19632a = str;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19632a);
        parcel.writeInt(this.f19633b);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.share.ShareUrlResult$a */
    public static class C3903a implements Parcelable.Creator<ShareUrlResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareUrlResult createFromParcel(Parcel parcel) {
            return new ShareUrlResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareUrlResult[] newArray(int i10) {
            return new ShareUrlResult[i10];
        }
    }

    public ShareUrlResult() {
    }
}
