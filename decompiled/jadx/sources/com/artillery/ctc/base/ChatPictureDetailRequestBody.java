package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ChatPictureDetailRequestBody implements Parcelable {
    public static final Parcelable.Creator<ChatPictureDetailRequestBody> CREATOR = new C2609a();
    public String jobId;

    /* JADX INFO: renamed from: com.artillery.ctc.base.ChatPictureDetailRequestBody$a */
    public static final class C2609a implements Parcelable.Creator<ChatPictureDetailRequestBody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChatPictureDetailRequestBody createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ChatPictureDetailRequestBody(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatPictureDetailRequestBody[] newArray(int i10) {
            return new ChatPictureDetailRequestBody[i10];
        }
    }

    public ChatPictureDetailRequestBody(String str) {
        str.getClass();
        this.jobId = str;
    }

    public static /* synthetic */ ChatPictureDetailRequestBody copy$default(ChatPictureDetailRequestBody chatPictureDetailRequestBody, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = chatPictureDetailRequestBody.jobId;
        }
        return chatPictureDetailRequestBody.copy(str);
    }

    public final String component1() {
        return this.jobId;
    }

    public final ChatPictureDetailRequestBody copy(String str) {
        str.getClass();
        return new ChatPictureDetailRequestBody(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChatPictureDetailRequestBody) && C15526s.m79938b(this.jobId, ((ChatPictureDetailRequestBody) obj).jobId);
    }

    public int hashCode() {
        return this.jobId.hashCode();
    }

    public String toString() {
        return "ChatPictureDetailRequestBody(jobId=" + this.jobId + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.jobId);
    }
}
