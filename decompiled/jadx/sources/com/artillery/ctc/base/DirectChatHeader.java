package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class DirectChatHeader implements Parcelable {
    public static final Parcelable.Creator<DirectChatHeader> CREATOR = new C2622a();

    /* JADX INFO: renamed from: api-key, reason: not valid java name */
    private final String f103414apikey;

    /* JADX INFO: renamed from: content-type, reason: not valid java name */
    private final String f103415contenttype;

    /* JADX INFO: renamed from: com.artillery.ctc.base.DirectChatHeader$a */
    public static final class C2622a implements Parcelable.Creator<DirectChatHeader> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DirectChatHeader createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DirectChatHeader(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DirectChatHeader[] newArray(int i10) {
            return new DirectChatHeader[i10];
        }
    }

    public /* synthetic */ DirectChatHeader(String str, String str2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ DirectChatHeader copy$default(DirectChatHeader directChatHeader, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = directChatHeader.f103414apikey;
        }
        if ((i10 & 2) != 0) {
            str2 = directChatHeader.f103415contenttype;
        }
        return directChatHeader.copy(str, str2);
    }

    public final String component1() {
        return this.f103414apikey;
    }

    public final String component2() {
        return this.f103415contenttype;
    }

    public final DirectChatHeader copy(String str, String str2) {
        return new DirectChatHeader(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DirectChatHeader)) {
            return false;
        }
        DirectChatHeader directChatHeader = (DirectChatHeader) obj;
        return C15526s.m79938b(this.f103414apikey, directChatHeader.f103414apikey) && C15526s.m79938b(this.f103415contenttype, directChatHeader.f103415contenttype);
    }

    /* JADX INFO: renamed from: getApi-key, reason: not valid java name */
    public final String m99602getApikey() {
        return this.f103414apikey;
    }

    /* JADX INFO: renamed from: getContent-type, reason: not valid java name */
    public final String m99603getContenttype() {
        return this.f103415contenttype;
    }

    public int hashCode() {
        String str = this.f103414apikey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f103415contenttype;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DirectChatHeader(api-key=" + this.f103414apikey + ", content-type=" + this.f103415contenttype + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.f103414apikey);
        parcel.writeString(this.f103415contenttype);
    }

    public DirectChatHeader(String str, String str2) {
        this.f103414apikey = str;
        this.f103415contenttype = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DirectChatHeader() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
