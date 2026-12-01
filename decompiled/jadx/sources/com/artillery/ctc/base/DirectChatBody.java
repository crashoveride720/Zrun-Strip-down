package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class DirectChatBody implements Parcelable {
    public static final Parcelable.Creator<DirectChatBody> CREATOR = new C2621a();
    private final String body;
    private final DirectChatHeader header;
    private final String url;

    /* JADX INFO: renamed from: com.artillery.ctc.base.DirectChatBody$a */
    public static final class C2621a implements Parcelable.Creator<DirectChatBody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DirectChatBody createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DirectChatBody(parcel.readString(), parcel.readInt() == 0 ? null : DirectChatHeader.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DirectChatBody[] newArray(int i10) {
            return new DirectChatBody[i10];
        }
    }

    public /* synthetic */ DirectChatBody(String str, DirectChatHeader directChatHeader, String str2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : directChatHeader, (i10 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ DirectChatBody copy$default(DirectChatBody directChatBody, String str, DirectChatHeader directChatHeader, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = directChatBody.body;
        }
        if ((i10 & 2) != 0) {
            directChatHeader = directChatBody.header;
        }
        if ((i10 & 4) != 0) {
            str2 = directChatBody.url;
        }
        return directChatBody.copy(str, directChatHeader, str2);
    }

    public final String component1() {
        return this.body;
    }

    public final DirectChatHeader component2() {
        return this.header;
    }

    public final String component3() {
        return this.url;
    }

    public final DirectChatBody copy(String str, DirectChatHeader directChatHeader, String str2) {
        return new DirectChatBody(str, directChatHeader, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DirectChatBody)) {
            return false;
        }
        DirectChatBody directChatBody = (DirectChatBody) obj;
        return C15526s.m79938b(this.body, directChatBody.body) && C15526s.m79938b(this.header, directChatBody.header) && C15526s.m79938b(this.url, directChatBody.url);
    }

    public final String getBody() {
        return this.body;
    }

    public final DirectChatHeader getHeader() {
        return this.header;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.body;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DirectChatHeader directChatHeader = this.header;
        int iHashCode2 = (iHashCode + (directChatHeader == null ? 0 : directChatHeader.hashCode())) * 31;
        String str2 = this.url;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DirectChatBody(body=" + this.body + ", header=" + this.header + ", url=" + this.url + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.body);
        DirectChatHeader directChatHeader = this.header;
        if (directChatHeader == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            directChatHeader.writeToParcel(parcel, i10);
        }
        parcel.writeString(this.url);
    }

    public DirectChatBody(String str, DirectChatHeader directChatHeader, String str2) {
        this.body = str;
        this.header = directChatHeader;
        this.url = str2;
    }

    public DirectChatBody() {
        this(null, null, null, 7, null);
    }
}
