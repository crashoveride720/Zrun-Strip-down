package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Msg implements Parcelable {
    public static final Parcelable.Creator<Msg> CREATOR = new C2674a();
    public String content;
    public String role;

    /* JADX INFO: renamed from: com.artillery.ctc.base.Msg$a */
    public static final class C2674a implements Parcelable.Creator<Msg> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Msg createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Msg(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Msg[] newArray(int i10) {
            return new Msg[i10];
        }
    }

    public Msg(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.role = str;
        this.content = str2;
    }

    public static /* synthetic */ Msg copy$default(Msg msg, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = msg.role;
        }
        if ((i10 & 2) != 0) {
            str2 = msg.content;
        }
        return msg.copy(str, str2);
    }

    public final String component1() {
        return this.role;
    }

    public final String component2() {
        return this.content;
    }

    public final Msg copy(String str, String str2) {
        str.getClass();
        str2.getClass();
        return new Msg(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Msg)) {
            return false;
        }
        Msg msg = (Msg) obj;
        return C15526s.m79938b(this.role, msg.role) && C15526s.m79938b(this.content, msg.content);
    }

    public int hashCode() {
        return (this.role.hashCode() * 31) + this.content.hashCode();
    }

    public String toString() {
        return "Msg(role=" + this.role + ", content=" + this.content + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.role);
        parcel.writeString(this.content);
    }
}
