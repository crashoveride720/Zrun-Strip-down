package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class AiGcBody implements Parcelable {
    public static final Parcelable.Creator<AiGcBody> CREATOR = new C2593a();
    public AsrSilkyModel asr;
    public ChatPictureRequestBody picture;

    /* JADX INFO: renamed from: com.artillery.ctc.base.AiGcBody$a */
    public static final class C2593a implements Parcelable.Creator<AiGcBody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AiGcBody createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new AiGcBody(ChatPictureRequestBody.CREATOR.createFromParcel(parcel), AsrSilkyModel.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AiGcBody[] newArray(int i10) {
            return new AiGcBody[i10];
        }
    }

    public AiGcBody(ChatPictureRequestBody chatPictureRequestBody, AsrSilkyModel asrSilkyModel) {
        chatPictureRequestBody.getClass();
        asrSilkyModel.getClass();
        this.picture = chatPictureRequestBody;
        this.asr = asrSilkyModel;
    }

    public static /* synthetic */ AiGcBody copy$default(AiGcBody aiGcBody, ChatPictureRequestBody chatPictureRequestBody, AsrSilkyModel asrSilkyModel, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            chatPictureRequestBody = aiGcBody.picture;
        }
        if ((i10 & 2) != 0) {
            asrSilkyModel = aiGcBody.asr;
        }
        return aiGcBody.copy(chatPictureRequestBody, asrSilkyModel);
    }

    public final ChatPictureRequestBody component1() {
        return this.picture;
    }

    public final AsrSilkyModel component2() {
        return this.asr;
    }

    public final AiGcBody copy(ChatPictureRequestBody chatPictureRequestBody, AsrSilkyModel asrSilkyModel) {
        chatPictureRequestBody.getClass();
        asrSilkyModel.getClass();
        return new AiGcBody(chatPictureRequestBody, asrSilkyModel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiGcBody)) {
            return false;
        }
        AiGcBody aiGcBody = (AiGcBody) obj;
        return C15526s.m79938b(this.picture, aiGcBody.picture) && C15526s.m79938b(this.asr, aiGcBody.asr);
    }

    public int hashCode() {
        return (this.picture.hashCode() * 31) + this.asr.hashCode();
    }

    public String toString() {
        return "AiGcBody(picture=" + this.picture + ", asr=" + this.asr + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        this.picture.writeToParcel(parcel, i10);
        this.asr.writeToParcel(parcel, i10);
    }
}
