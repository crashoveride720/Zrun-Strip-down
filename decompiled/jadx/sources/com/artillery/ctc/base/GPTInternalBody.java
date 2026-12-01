package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class GPTInternalBody implements Parcelable {
    public static final Parcelable.Creator<GPTInternalBody> CREATOR = new C2623a();
    public AsrSilkyModel asr;
    public ChatRequestBody gptBody;
    public Text2AudioSilkyBody tts;

    /* JADX INFO: renamed from: com.artillery.ctc.base.GPTInternalBody$a */
    public static final class C2623a implements Parcelable.Creator<GPTInternalBody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final GPTInternalBody createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new GPTInternalBody(ChatRequestBody.CREATOR.createFromParcel(parcel), AsrSilkyModel.CREATOR.createFromParcel(parcel), Text2AudioSilkyBody.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final GPTInternalBody[] newArray(int i10) {
            return new GPTInternalBody[i10];
        }
    }

    public GPTInternalBody(ChatRequestBody chatRequestBody, AsrSilkyModel asrSilkyModel, Text2AudioSilkyBody text2AudioSilkyBody) {
        chatRequestBody.getClass();
        asrSilkyModel.getClass();
        text2AudioSilkyBody.getClass();
        this.gptBody = chatRequestBody;
        this.asr = asrSilkyModel;
        this.tts = text2AudioSilkyBody;
    }

    public static /* synthetic */ GPTInternalBody copy$default(GPTInternalBody gPTInternalBody, ChatRequestBody chatRequestBody, AsrSilkyModel asrSilkyModel, Text2AudioSilkyBody text2AudioSilkyBody, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            chatRequestBody = gPTInternalBody.gptBody;
        }
        if ((i10 & 2) != 0) {
            asrSilkyModel = gPTInternalBody.asr;
        }
        if ((i10 & 4) != 0) {
            text2AudioSilkyBody = gPTInternalBody.tts;
        }
        return gPTInternalBody.copy(chatRequestBody, asrSilkyModel, text2AudioSilkyBody);
    }

    public final ChatRequestBody component1() {
        return this.gptBody;
    }

    public final AsrSilkyModel component2() {
        return this.asr;
    }

    public final Text2AudioSilkyBody component3() {
        return this.tts;
    }

    public final GPTInternalBody copy(ChatRequestBody chatRequestBody, AsrSilkyModel asrSilkyModel, Text2AudioSilkyBody text2AudioSilkyBody) {
        chatRequestBody.getClass();
        asrSilkyModel.getClass();
        text2AudioSilkyBody.getClass();
        return new GPTInternalBody(chatRequestBody, asrSilkyModel, text2AudioSilkyBody);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GPTInternalBody)) {
            return false;
        }
        GPTInternalBody gPTInternalBody = (GPTInternalBody) obj;
        return C15526s.m79938b(this.gptBody, gPTInternalBody.gptBody) && C15526s.m79938b(this.asr, gPTInternalBody.asr) && C15526s.m79938b(this.tts, gPTInternalBody.tts);
    }

    public int hashCode() {
        return (((this.gptBody.hashCode() * 31) + this.asr.hashCode()) * 31) + this.tts.hashCode();
    }

    public String toString() {
        return "GPTInternalBody(gptBody=" + this.gptBody + ", asr=" + this.asr + ", tts=" + this.tts + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        this.gptBody.writeToParcel(parcel, i10);
        this.asr.writeToParcel(parcel, i10);
        this.tts.writeToParcel(parcel, i10);
    }
}
