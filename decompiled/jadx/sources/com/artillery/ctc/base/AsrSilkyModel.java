package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.zijun.voicelib.asr.AsrConfig;
import java.nio.charset.Charset;
import java.util.Locale;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p687vo.C19605c;
import p687vo.C19606c0;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class AsrSilkyModel implements Parcelable {
    public static final Parcelable.Creator<AsrSilkyModel> CREATOR = new C2601a();
    public String accent;
    public String domain;
    public String dwa;
    public String encoding;
    public String format;
    public String language;
    public int ptt;
    public int vad_eos;

    /* JADX INFO: renamed from: com.artillery.ctc.base.AsrSilkyModel$a */
    public static final class C2601a implements Parcelable.Creator<AsrSilkyModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AsrSilkyModel createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new AsrSilkyModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AsrSilkyModel[] newArray(int i10) {
            return new AsrSilkyModel[i10];
        }
    }

    public /* synthetic */ AsrSilkyModel(String str, String str2, String str3, int i10, String str4, String str5, String str6, int i11, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? AsrConfig.LANGUAGE_CHINESE : str, (i12 & 2) != 0 ? AsrConfig.DOMAIN_IAT : str2, (i12 & 4) != 0 ? AsrConfig.ACCENT_MANDARIN : str3, (i12 & 8) != 0 ? 2000 : i10, (i12 & 16) != 0 ? "wpgs" : str4, (i12 & 32) != 0 ? "audio/L16;rate=16000" : str5, (i12 & 64) != 0 ? "raw" : str6, (i12 & 128) != 0 ? 0 : i11);
    }

    public static /* synthetic */ AsrSilkyModel copy$default(AsrSilkyModel asrSilkyModel, String str, String str2, String str3, int i10, String str4, String str5, String str6, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = asrSilkyModel.language;
        }
        if ((i12 & 2) != 0) {
            str2 = asrSilkyModel.domain;
        }
        if ((i12 & 4) != 0) {
            str3 = asrSilkyModel.accent;
        }
        if ((i12 & 8) != 0) {
            i10 = asrSilkyModel.vad_eos;
        }
        if ((i12 & 16) != 0) {
            str4 = asrSilkyModel.dwa;
        }
        if ((i12 & 32) != 0) {
            str5 = asrSilkyModel.format;
        }
        if ((i12 & 64) != 0) {
            str6 = asrSilkyModel.encoding;
        }
        if ((i12 & 128) != 0) {
            i11 = asrSilkyModel.ptt;
        }
        String str7 = str6;
        int i13 = i11;
        String str8 = str4;
        String str9 = str5;
        return asrSilkyModel.copy(str, str2, str3, i10, str8, str9, str7, i13);
    }

    public final String component1() {
        return this.language;
    }

    public final String component2() {
        return this.domain;
    }

    public final String component3() {
        return this.accent;
    }

    public final int component4() {
        return this.vad_eos;
    }

    public final String component5() {
        return this.dwa;
    }

    public final String component6() {
        return this.format;
    }

    public final String component7() {
        return this.encoding;
    }

    public final int component8() {
        return this.ptt;
    }

    public final AsrSilkyModel copy(String str, String str2, String str3, int i10, String str4, String str5, String str6, int i11) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        str6.getClass();
        return new AsrSilkyModel(str, str2, str3, i10, str4, str5, str6, i11);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AsrSilkyModel)) {
            return false;
        }
        AsrSilkyModel asrSilkyModel = (AsrSilkyModel) obj;
        return C15526s.m79938b(this.language, asrSilkyModel.language) && C15526s.m79938b(this.domain, asrSilkyModel.domain) && C15526s.m79938b(this.accent, asrSilkyModel.accent) && this.vad_eos == asrSilkyModel.vad_eos && C15526s.m79938b(this.dwa, asrSilkyModel.dwa) && C15526s.m79938b(this.format, asrSilkyModel.format) && C15526s.m79938b(this.encoding, asrSilkyModel.encoding) && this.ptt == asrSilkyModel.ptt;
    }

    public final String getHostUrl() {
        return isMinorLanguages() ? "https://iat-niche-api.xfyun.cn/v2/iat" : "https://iat-api.xfyun.cn/v2/iat";
    }

    public final Charset getTtsEncodingByLanguage() {
        String lowerCase = this.language.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return C15526s.m79938b(lowerCase, AsrConfig.LANGUAGE_CHINESE) ? true : C15526s.m79938b(lowerCase, AsrConfig.LANGUAGE_ENGLISH) ? C19605c.f98122b : C19605c.f98125e;
    }

    public int hashCode() {
        int iHashCode = ((((((this.language.hashCode() * 31) + this.domain.hashCode()) * 31) + this.accent.hashCode()) * 31) + Integer.hashCode(this.vad_eos)) * 31;
        String str = this.dwa;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.format.hashCode()) * 31) + this.encoding.hashCode()) * 31) + Integer.hashCode(this.ptt);
    }

    public final boolean isMinorLanguages() {
        return (C19606c0.m93815H(this.language, AsrConfig.LANGUAGE_CHINESE, true) || C19606c0.m93815H(this.language, AsrConfig.LANGUAGE_ENGLISH, true)) ? false : true;
    }

    public String toString() {
        return "AsrSilkyModel(language=" + this.language + ", domain=" + this.domain + ", accent=" + this.accent + ", vad_eos=" + this.vad_eos + ", dwa=" + this.dwa + ", format=" + this.format + ", encoding=" + this.encoding + ", ptt=" + this.ptt + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.language);
        parcel.writeString(this.domain);
        parcel.writeString(this.accent);
        parcel.writeInt(this.vad_eos);
        parcel.writeString(this.dwa);
        parcel.writeString(this.format);
        parcel.writeString(this.encoding);
        parcel.writeInt(this.ptt);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsrSilkyModel(String str) {
        this(str, null, null, 0, null, null, null, 0, 254, null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsrSilkyModel(String str, String str2) {
        this(str, str2, null, 0, null, null, null, 0, 252, null);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsrSilkyModel(String str, String str2, String str3) {
        this(str, str2, str3, 0, null, null, null, 0, 248, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsrSilkyModel(String str, String str2, String str3, int i10) {
        this(str, str2, str3, i10, null, null, null, 0, 240, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsrSilkyModel(String str, String str2, String str3, int i10, String str4) {
        this(str, str2, str3, i10, str4, null, null, 0, 224, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsrSilkyModel(String str, String str2, String str3, int i10, String str4, String str5) {
        this(str, str2, str3, i10, str4, str5, null, 0, 192, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsrSilkyModel(String str, String str2, String str3, int i10, String str4, String str5, String str6) {
        this(str, str2, str3, i10, str4, str5, str6, 0, 128, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        str6.getClass();
    }

    public AsrSilkyModel(String str, String str2, String str3, int i10, String str4, String str5, String str6, int i11) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        str6.getClass();
        this.language = str;
        this.domain = str2;
        this.accent = str3;
        this.vad_eos = i10;
        this.dwa = str4;
        this.format = str5;
        this.encoding = str6;
        this.ptt = i11;
    }

    public AsrSilkyModel() {
        this(null, null, null, 0, null, null, null, 0, 255, null);
    }
}
