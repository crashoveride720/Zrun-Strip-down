package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.artillery.ctc.uitls.PathUtils;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.zijun.voicelib.asr.AsrConfig;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class AsrConfigModel implements Parcelable {
    public static final Parcelable.Creator<AsrConfigModel> CREATOR = new C2594a();
    public String accent;
    public String asrPtt;
    public String audioFormat;
    public String audioPath;
    public String cloudGrammar;
    public String engineType;
    public String language;
    public String resultType;
    public String subject;
    public String vadBos;
    public String vadEos;

    /* JADX INFO: renamed from: com.artillery.ctc.base.AsrConfigModel$a */
    public static final class C2594a implements Parcelable.Creator<AsrConfigModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AsrConfigModel createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new AsrConfigModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AsrConfigModel[] newArray(int i10) {
            return new AsrConfigModel[i10];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AsrConfigModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, C15509j c15509j) {
        str = (i10 & 1) != 0 ? null : str;
        str2 = (i10 & 2) != 0 ? null : str2;
        str3 = (i10 & 4) != 0 ? BodyData.TYPE_JSON : str3;
        str4 = (i10 & 8) != 0 ? "cloud" : str4;
        str5 = (i10 & 16) != 0 ? AsrConfig.LANGUAGE_CHINESE : str5;
        str6 = (i10 & 32) != 0 ? AsrConfig.ACCENT_MANDARIN : str6;
        str7 = (i10 & 64) != 0 ? "4000" : str7;
        str8 = (i10 & 128) != 0 ? "1000" : str8;
        str9 = (i10 & 256) != 0 ? "1" : str9;
        str10 = (i10 & 512) != 0 ? "wav" : str10;
        if ((i10 & 1024) != 0) {
            str11 = PathUtils.join(PathUtils.join(PathUtils.getInternalAppFilesPath(), "msc"), "iat.wav");
            str11.getClass();
        }
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
    }

    public static /* synthetic */ AsrConfigModel copy$default(AsrConfigModel asrConfigModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = asrConfigModel.cloudGrammar;
        }
        if ((i10 & 2) != 0) {
            str2 = asrConfigModel.subject;
        }
        if ((i10 & 4) != 0) {
            str3 = asrConfigModel.resultType;
        }
        if ((i10 & 8) != 0) {
            str4 = asrConfigModel.engineType;
        }
        if ((i10 & 16) != 0) {
            str5 = asrConfigModel.language;
        }
        if ((i10 & 32) != 0) {
            str6 = asrConfigModel.accent;
        }
        if ((i10 & 64) != 0) {
            str7 = asrConfigModel.vadBos;
        }
        if ((i10 & 128) != 0) {
            str8 = asrConfigModel.vadEos;
        }
        if ((i10 & 256) != 0) {
            str9 = asrConfigModel.asrPtt;
        }
        if ((i10 & 512) != 0) {
            str10 = asrConfigModel.audioFormat;
        }
        if ((i10 & 1024) != 0) {
            str11 = asrConfigModel.audioPath;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        String str18 = str5;
        String str19 = str3;
        return asrConfigModel.copy(str, str2, str19, str4, str18, str16, str17, str14, str15, str12, str13);
    }

    public final String component1() {
        return this.cloudGrammar;
    }

    public final String component10() {
        return this.audioFormat;
    }

    public final String component11() {
        return this.audioPath;
    }

    public final String component2() {
        return this.subject;
    }

    public final String component3() {
        return this.resultType;
    }

    public final String component4() {
        return this.engineType;
    }

    public final String component5() {
        return this.language;
    }

    public final String component6() {
        return this.accent;
    }

    public final String component7() {
        return this.vadBos;
    }

    public final String component8() {
        return this.vadEos;
    }

    public final String component9() {
        return this.asrPtt;
    }

    public final AsrConfigModel copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        str11.getClass();
        return new AsrConfigModel(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AsrConfigModel)) {
            return false;
        }
        AsrConfigModel asrConfigModel = (AsrConfigModel) obj;
        return C15526s.m79938b(this.cloudGrammar, asrConfigModel.cloudGrammar) && C15526s.m79938b(this.subject, asrConfigModel.subject) && C15526s.m79938b(this.resultType, asrConfigModel.resultType) && C15526s.m79938b(this.engineType, asrConfigModel.engineType) && C15526s.m79938b(this.language, asrConfigModel.language) && C15526s.m79938b(this.accent, asrConfigModel.accent) && C15526s.m79938b(this.vadBos, asrConfigModel.vadBos) && C15526s.m79938b(this.vadEos, asrConfigModel.vadEos) && C15526s.m79938b(this.asrPtt, asrConfigModel.asrPtt) && C15526s.m79938b(this.audioFormat, asrConfigModel.audioFormat) && C15526s.m79938b(this.audioPath, asrConfigModel.audioPath);
    }

    public int hashCode() {
        String str = this.cloudGrammar;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subject;
        return ((((((((((((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.resultType.hashCode()) * 31) + this.engineType.hashCode()) * 31) + this.language.hashCode()) * 31) + this.accent.hashCode()) * 31) + this.vadBos.hashCode()) * 31) + this.vadEos.hashCode()) * 31) + this.asrPtt.hashCode()) * 31) + this.audioFormat.hashCode()) * 31) + this.audioPath.hashCode();
    }

    public String toString() {
        return "AsrConfigModel(cloudGrammar=" + this.cloudGrammar + ", subject=" + this.subject + ", resultType=" + this.resultType + ", engineType=" + this.engineType + ", language=" + this.language + ", accent=" + this.accent + ", vadBos=" + this.vadBos + ", vadEos=" + this.vadEos + ", asrPtt=" + this.asrPtt + ", audioFormat=" + this.audioFormat + ", audioPath=" + this.audioPath + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.cloudGrammar);
        parcel.writeString(this.subject);
        parcel.writeString(this.resultType);
        parcel.writeString(this.engineType);
        parcel.writeString(this.language);
        parcel.writeString(this.accent);
        parcel.writeString(this.vadBos);
        parcel.writeString(this.vadEos);
        parcel.writeString(this.asrPtt);
        parcel.writeString(this.audioFormat);
        parcel.writeString(this.audioPath);
    }

    public AsrConfigModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        str11.getClass();
        this.cloudGrammar = str;
        this.subject = str2;
        this.resultType = str3;
        this.engineType = str4;
        this.language = str5;
        this.accent = str6;
        this.vadBos = str7;
        this.vadEos = str8;
        this.asrPtt = str9;
        this.audioFormat = str10;
        this.audioPath = str11;
    }

    public AsrConfigModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }
}
