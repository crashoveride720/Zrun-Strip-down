package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.jieli.component.utils.SystemUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import okhttp3.internal.http2.Http2Connection;
import p687vo.C19614g0;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class KeyResult implements Parcelable {
    public static final Parcelable.Creator<KeyResult> CREATOR = new C2628a();
    private final AccountTokenResult accountAiResult;
    private final AccountTokenResult accountResult;
    private final String aiClientId;
    private final String aiClientSecret;
    private final String aiSystemPrompt;

    /* JADX INFO: renamed from: ak */
    private final String f12175ak;
    private final String appKey;
    private final String appid;
    private final String azureApiKey;
    private final String azureArea;
    private final String azureEndpoint;
    private final String channel;
    private final String clientId;
    private final String clientSecret;
    private final String deviceId;
    private final String deviceUnique;
    private final String extHmData;
    private final Integer functionType;
    private final String mac;
    private final String overSeaAk;
    private final int oversea;
    private final OverseasConfigModel overseasConfig;
    private final String secretKey;
    private final String supportLangure;
    private final String ttsAppId;
    private final String ttsAppKey;
    private final String ttsAppSecret;
    private final List<LanguageResult> ttsConfig;
    private final List<LargeModel> typeList;
    private final Long wsExpriceTime;
    private final String xfAsrAPIKey;
    private final String xfAsrAPISecret;
    private final String xfAsrAppId;
    private final String xfAsrStdAPIKey;
    private final String xfAsrStdAppId;
    private final String xfTtsAPIKey;
    private final String xfTtsAPISecret;
    private final String xfTtsAppId;
    private final String xfVoiceName;
    private final Map<String, String> xfVoiceNameList;

    /* JADX INFO: renamed from: com.artillery.ctc.base.KeyResult$a */
    public static final class C2628a implements Parcelable.Creator<KeyResult> {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r32v1 */
        /* JADX WARN: Type inference failed for: r32v3, types: [java.util.Map] */
        /* JADX WARN: Type inference failed for: r32v4 */
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KeyResult createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Long l10;
            ?? r32;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            int i10 = parcel.readInt();
            String string13 = parcel.readString();
            Parcelable.Creator<AccountTokenResult> creator = AccountTokenResult.CREATOR;
            AccountTokenResult accountTokenResultCreateFromParcel = creator.createFromParcel(parcel);
            AccountTokenResult accountTokenResultCreateFromParcel2 = creator.createFromParcel(parcel);
            String string14 = parcel.readString();
            int i11 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i11);
            int i12 = 0;
            while (i12 != i11) {
                arrayList2.add(LanguageResult.CREATOR.createFromParcel(parcel));
                i12++;
                i11 = i11;
            }
            String string15 = parcel.readString();
            String string16 = parcel.readString();
            OverseasConfigModel overseasConfigModelCreateFromParcel = OverseasConfigModel.CREATOR.createFromParcel(parcel);
            String string17 = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                l10 = null;
                arrayList = null;
            } else {
                int i13 = parcel.readInt();
                arrayList = new ArrayList(i13);
                int i14 = 0;
                while (i14 != i13) {
                    arrayList.add(LargeModel.CREATOR.createFromParcel(parcel));
                    i14++;
                    i13 = i13;
                }
                l10 = null;
            }
            String string18 = parcel.readString();
            Integer num = numValueOf;
            ArrayList arrayList3 = arrayList;
            String string19 = parcel.readString();
            String string20 = parcel.readString();
            String string21 = parcel.readString();
            String string22 = parcel.readString();
            String string23 = parcel.readString();
            Long lValueOf = l10;
            String string24 = parcel.readString();
            if (parcel.readInt() == 0) {
                r32 = lValueOf;
            } else {
                int i15 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i15);
                int i16 = 0;
                while (i16 != i15) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                    i16++;
                    i15 = i15;
                }
                r32 = linkedHashMap;
            }
            if (parcel.readInt() != 0) {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new KeyResult(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, i10, string13, accountTokenResultCreateFromParcel, accountTokenResultCreateFromParcel2, string14, arrayList2, string15, string16, overseasConfigModelCreateFromParcel, string17, num, arrayList3, string18, string19, string20, string21, string22, string23, string24, r32, lValueOf, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final KeyResult[] newArray(int i10) {
            return new KeyResult[i10];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KeyResult(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i10, String str13, AccountTokenResult accountTokenResult, AccountTokenResult accountTokenResult2, String str14, List list, String str15, String str16, OverseasConfigModel overseasConfigModel, String str17, Integer num, List list2, String str18, String str19, String str20, String str21, String str22, String str23, String str24, Map map, Long l10, String str25, String str26, String str27, String str28, String str29, String str30, String str31, int i11, int i12, C15509j c15509j) {
        String str32 = (i11 & 1) != 0 ? "" : str;
        this(str32, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? "" : str5, (i11 & 32) != 0 ? "" : str6, (i11 & 64) != 0 ? "" : str7, (i11 & 128) != 0 ? "" : str8, (i11 & 256) != 0 ? "" : str9, (i11 & 512) != 0 ? "" : str10, (i11 & 1024) != 0 ? "" : str11, (i11 & 2048) != 0 ? "" : str12, (i11 & 4096) != 0 ? 0 : i10, (i11 & 8192) != 0 ? "" : str13, (i11 & 16384) != 0 ? new AccountTokenResult(null, 0, null, null, null, null, 0L, 127, null) : accountTokenResult, (i11 & 32768) != 0 ? new AccountTokenResult(null, 0, null, null, null, null, 0L, 127, null) : accountTokenResult2, (i11 & 65536) != 0 ? "zh_cn,en_us" : str14, (i11 & 131072) != 0 ? C20803r.m97725l() : list, (i11 & RouteGuideParams.EnlargeMapHideType.HIDE_FRONT) != 0 ? "" : str15, (i11 & 524288) != 0 ? "" : str16, (i11 & 1048576) != 0 ? new OverseasConfigModel(null, null, 3, null) : overseasConfigModel, (i11 & BmLocated.ALIGN_BOTTOM) != 0 ? "" : str17, (i11 & BmLocated.ALIGN_LEFT) != 0 ? null : num, (i11 & BmLocated.ALIGN_RIGHT) != 0 ? null : list2, (i11 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? null : str18, (i11 & SystemUtil.FLAG_MUTABLE) != 0 ? null : str19, (i11 & 67108864) != 0 ? null : str20, (i11 & 134217728) != 0 ? null : str21, (i11 & 268435456) != 0 ? null : str22, (i11 & 536870912) != 0 ? null : str23, (i11 & MemoryConstants.f12967GB) != 0 ? null : str24, (i11 & Integer.MIN_VALUE) != 0 ? null : map, (i12 & 1) != 0 ? null : l10, (i12 & 2) != 0 ? null : str25, (i12 & 4) != 0 ? null : str26, (i12 & 8) != 0 ? null : str27, (i12 & 16) != 0 ? null : str28, (i12 & 32) != 0 ? null : str29, (i12 & 64) != 0 ? null : str30, (i12 & 128) != 0 ? null : str31);
    }

    public final String component1() {
        return this.deviceId;
    }

    public final String component10() {
        return this.deviceUnique;
    }

    public final String component11() {
        return this.aiClientId;
    }

    public final String component12() {
        return this.aiClientSecret;
    }

    public final int component13() {
        return this.oversea;
    }

    public final String component14() {
        return this.overSeaAk;
    }

    public final AccountTokenResult component15() {
        return this.accountResult;
    }

    public final AccountTokenResult component16() {
        return this.accountAiResult;
    }

    public final String component17() {
        return this.supportLangure;
    }

    public final List<LanguageResult> component18() {
        return this.ttsConfig;
    }

    public final String component19() {
        return this.mac;
    }

    public final String component2() {
        return this.appKey;
    }

    public final String component20() {
        return this.channel;
    }

    public final OverseasConfigModel component21() {
        return this.overseasConfig;
    }

    public final String component22() {
        return this.f12175ak;
    }

    public final Integer component23() {
        return this.functionType;
    }

    public final List<LargeModel> component24() {
        return this.typeList;
    }

    public final String component25() {
        return this.xfAsrAppId;
    }

    public final String component26() {
        return this.xfAsrAPISecret;
    }

    public final String component27() {
        return this.xfAsrAPIKey;
    }

    public final String component28() {
        return this.xfTtsAppId;
    }

    public final String component29() {
        return this.xfTtsAPISecret;
    }

    public final String component3() {
        return this.secretKey;
    }

    public final String component30() {
        return this.xfTtsAPIKey;
    }

    public final String component31() {
        return this.xfVoiceName;
    }

    public final Map<String, String> component32() {
        return this.xfVoiceNameList;
    }

    public final Long component33() {
        return this.wsExpriceTime;
    }

    public final String component34() {
        return this.xfAsrStdAppId;
    }

    public final String component35() {
        return this.xfAsrStdAPIKey;
    }

    public final String component36() {
        return this.azureApiKey;
    }

    public final String component37() {
        return this.azureArea;
    }

    public final String component38() {
        return this.azureEndpoint;
    }

    public final String component39() {
        return this.aiSystemPrompt;
    }

    public final String component4() {
        return this.appid;
    }

    public final String component40() {
        return this.extHmData;
    }

    public final String component5() {
        return this.clientId;
    }

    public final String component6() {
        return this.clientSecret;
    }

    public final String component7() {
        return this.ttsAppId;
    }

    public final String component8() {
        return this.ttsAppKey;
    }

    public final String component9() {
        return this.ttsAppSecret;
    }

    public final KeyResult copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i10, String str13, AccountTokenResult accountTokenResult, AccountTokenResult accountTokenResult2, String str14, List<LanguageResult> list, String str15, String str16, OverseasConfigModel overseasConfigModel, String str17, Integer num, List<LargeModel> list2, String str18, String str19, String str20, String str21, String str22, String str23, String str24, Map<String, String> map, Long l10, String str25, String str26, String str27, String str28, String str29, String str30, String str31) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        str11.getClass();
        str12.getClass();
        str13.getClass();
        accountTokenResult.getClass();
        accountTokenResult2.getClass();
        str14.getClass();
        list.getClass();
        str15.getClass();
        str16.getClass();
        overseasConfigModel.getClass();
        str17.getClass();
        return new KeyResult(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, i10, str13, accountTokenResult, accountTokenResult2, str14, list, str15, str16, overseasConfigModel, str17, num, list2, str18, str19, str20, str21, str22, str23, str24, map, l10, str25, str26, str27, str28, str29, str30, str31);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyResult)) {
            return false;
        }
        KeyResult keyResult = (KeyResult) obj;
        return C15526s.m79938b(this.deviceId, keyResult.deviceId) && C15526s.m79938b(this.appKey, keyResult.appKey) && C15526s.m79938b(this.secretKey, keyResult.secretKey) && C15526s.m79938b(this.appid, keyResult.appid) && C15526s.m79938b(this.clientId, keyResult.clientId) && C15526s.m79938b(this.clientSecret, keyResult.clientSecret) && C15526s.m79938b(this.ttsAppId, keyResult.ttsAppId) && C15526s.m79938b(this.ttsAppKey, keyResult.ttsAppKey) && C15526s.m79938b(this.ttsAppSecret, keyResult.ttsAppSecret) && C15526s.m79938b(this.deviceUnique, keyResult.deviceUnique) && C15526s.m79938b(this.aiClientId, keyResult.aiClientId) && C15526s.m79938b(this.aiClientSecret, keyResult.aiClientSecret) && this.oversea == keyResult.oversea && C15526s.m79938b(this.overSeaAk, keyResult.overSeaAk) && C15526s.m79938b(this.accountResult, keyResult.accountResult) && C15526s.m79938b(this.accountAiResult, keyResult.accountAiResult) && C15526s.m79938b(this.supportLangure, keyResult.supportLangure) && C15526s.m79938b(this.ttsConfig, keyResult.ttsConfig) && C15526s.m79938b(this.mac, keyResult.mac) && C15526s.m79938b(this.channel, keyResult.channel) && C15526s.m79938b(this.overseasConfig, keyResult.overseasConfig) && C15526s.m79938b(this.f12175ak, keyResult.f12175ak) && C15526s.m79938b(this.functionType, keyResult.functionType) && C15526s.m79938b(this.typeList, keyResult.typeList) && C15526s.m79938b(this.xfAsrAppId, keyResult.xfAsrAppId) && C15526s.m79938b(this.xfAsrAPISecret, keyResult.xfAsrAPISecret) && C15526s.m79938b(this.xfAsrAPIKey, keyResult.xfAsrAPIKey) && C15526s.m79938b(this.xfTtsAppId, keyResult.xfTtsAppId) && C15526s.m79938b(this.xfTtsAPISecret, keyResult.xfTtsAPISecret) && C15526s.m79938b(this.xfTtsAPIKey, keyResult.xfTtsAPIKey) && C15526s.m79938b(this.xfVoiceName, keyResult.xfVoiceName) && C15526s.m79938b(this.xfVoiceNameList, keyResult.xfVoiceNameList) && C15526s.m79938b(this.wsExpriceTime, keyResult.wsExpriceTime) && C15526s.m79938b(this.xfAsrStdAppId, keyResult.xfAsrStdAppId) && C15526s.m79938b(this.xfAsrStdAPIKey, keyResult.xfAsrStdAPIKey) && C15526s.m79938b(this.azureApiKey, keyResult.azureApiKey) && C15526s.m79938b(this.azureArea, keyResult.azureArea) && C15526s.m79938b(this.azureEndpoint, keyResult.azureEndpoint) && C15526s.m79938b(this.aiSystemPrompt, keyResult.aiSystemPrompt) && C15526s.m79938b(this.extHmData, keyResult.extHmData);
    }

    public final AccountTokenResult getAccountAiResult() {
        return this.accountAiResult;
    }

    public final AccountTokenResult getAccountResult() {
        return this.accountResult;
    }

    public final String getAiClientId() {
        return this.aiClientId;
    }

    public final String getAiClientSecret() {
        return this.aiClientSecret;
    }

    public final String getAiSystemPrompt() {
        return this.aiSystemPrompt;
    }

    public final String getAk() {
        return this.f12175ak;
    }

    public final String getAppKey() {
        return this.appKey;
    }

    public final String getAppid() {
        return this.appid;
    }

    public final String getAzureApiKey() {
        return this.azureApiKey;
    }

    public final String getAzureArea() {
        return this.azureArea;
    }

    public final OverseasConfigModel getAzureConfig() {
        return new OverseasConfigModel(this.overSeaAk, this.deviceId);
    }

    public final String getAzureEndpoint() {
        return this.azureEndpoint;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getClientSecret() {
        return this.clientSecret;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceUnique() {
        return this.deviceUnique;
    }

    public final String getExtHmData() {
        return this.extHmData;
    }

    public final Integer getFunctionType() {
        return this.functionType;
    }

    public final List<String> getLanguage() {
        return C19614g0.m93879P0(this.supportLangure, new String[]{SystemInfoUtil.COMMA}, false, 0, 6, null);
    }

    public final String getMac() {
        return this.mac;
    }

    public final String getOverSeaAk() {
        return this.overSeaAk;
    }

    public final int getOversea() {
        return this.oversea;
    }

    public final OverseasConfigModel getOverseasConfig() {
        return this.overseasConfig;
    }

    public final String getSecretKey() {
        return this.secretKey;
    }

    public final String getSupportLangure() {
        return this.supportLangure;
    }

    public final String getTtsAppId() {
        return this.ttsAppId;
    }

    public final String getTtsAppKey() {
        return this.ttsAppKey;
    }

    public final String getTtsAppSecret() {
        return this.ttsAppSecret;
    }

    public final List<LanguageResult> getTtsConfig() {
        return this.ttsConfig;
    }

    public final List<LargeModel> getTypeList() {
        return this.typeList;
    }

    public final Long getWsExpriceTime() {
        return this.wsExpriceTime;
    }

    public final String getXfAsrAPIKey() {
        return this.xfAsrAPIKey;
    }

    public final String getXfAsrAPISecret() {
        return this.xfAsrAPISecret;
    }

    public final String getXfAsrAppId() {
        return this.xfAsrAppId;
    }

    public final String getXfAsrStdAPIKey() {
        return this.xfAsrStdAPIKey;
    }

    public final String getXfAsrStdAppId() {
        return this.xfAsrStdAppId;
    }

    public final String getXfTtsAPIKey() {
        return this.xfTtsAPIKey;
    }

    public final String getXfTtsAPISecret() {
        return this.xfTtsAPISecret;
    }

    public final String getXfTtsAppId() {
        return this.xfTtsAppId;
    }

    public final String getXfVoiceName() {
        return this.xfVoiceName;
    }

    public final Map<String, String> getXfVoiceNameList() {
        return this.xfVoiceNameList;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((((this.deviceId.hashCode() * 31) + this.appKey.hashCode()) * 31) + this.secretKey.hashCode()) * 31) + this.appid.hashCode()) * 31) + this.clientId.hashCode()) * 31) + this.clientSecret.hashCode()) * 31) + this.ttsAppId.hashCode()) * 31) + this.ttsAppKey.hashCode()) * 31) + this.ttsAppSecret.hashCode()) * 31) + this.deviceUnique.hashCode()) * 31) + this.aiClientId.hashCode()) * 31) + this.aiClientSecret.hashCode()) * 31) + Integer.hashCode(this.oversea)) * 31) + this.overSeaAk.hashCode()) * 31) + this.accountResult.hashCode()) * 31) + this.accountAiResult.hashCode()) * 31) + this.supportLangure.hashCode()) * 31) + this.ttsConfig.hashCode()) * 31) + this.mac.hashCode()) * 31) + this.channel.hashCode()) * 31) + this.overseasConfig.hashCode()) * 31) + this.f12175ak.hashCode()) * 31;
        Integer num = this.functionType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<LargeModel> list = this.typeList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.xfAsrAppId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.xfAsrAPISecret;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.xfAsrAPIKey;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.xfTtsAppId;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.xfTtsAPISecret;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.xfTtsAPIKey;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.xfVoiceName;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, String> map = this.xfVoiceNameList;
        int iHashCode11 = (iHashCode10 + (map == null ? 0 : map.hashCode())) * 31;
        Long l10 = this.wsExpriceTime;
        int iHashCode12 = (iHashCode11 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str8 = this.xfAsrStdAppId;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.xfAsrStdAPIKey;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.azureApiKey;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.azureArea;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.azureEndpoint;
        int iHashCode17 = (iHashCode16 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.aiSystemPrompt;
        int iHashCode18 = (iHashCode17 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.extHmData;
        return iHashCode18 + (str14 != null ? str14.hashCode() : 0);
    }

    public final boolean isOversea() {
        return this.oversea == 1;
    }

    public final boolean isSt() {
        Integer num = this.functionType;
        return num != null && num.intValue() == 2;
    }

    public String toString() {
        return "KeyResult(deviceId=" + this.deviceId + ", appKey=" + this.appKey + ", secretKey=" + this.secretKey + ", appid=" + this.appid + ", clientId=" + this.clientId + ", clientSecret=" + this.clientSecret + ", ttsAppId=" + this.ttsAppId + ", ttsAppKey=" + this.ttsAppKey + ", ttsAppSecret=" + this.ttsAppSecret + ", deviceUnique=" + this.deviceUnique + ", aiClientId=" + this.aiClientId + ", aiClientSecret=" + this.aiClientSecret + ", oversea=" + this.oversea + ", overSeaAk=" + this.overSeaAk + ", accountResult=" + this.accountResult + ", accountAiResult=" + this.accountAiResult + ", supportLangure=" + this.supportLangure + ", ttsConfig=" + this.ttsConfig + ", mac=" + this.mac + ", channel=" + this.channel + ", overseasConfig=" + this.overseasConfig + ", ak=" + this.f12175ak + ", functionType=" + this.functionType + ", typeList=" + this.typeList + ", xfAsrAppId=" + this.xfAsrAppId + ", xfAsrAPISecret=" + this.xfAsrAPISecret + ", xfAsrAPIKey=" + this.xfAsrAPIKey + ", xfTtsAppId=" + this.xfTtsAppId + ", xfTtsAPISecret=" + this.xfTtsAPISecret + ", xfTtsAPIKey=" + this.xfTtsAPIKey + ", xfVoiceName=" + this.xfVoiceName + ", xfVoiceNameList=" + this.xfVoiceNameList + ", wsExpriceTime=" + this.wsExpriceTime + ", xfAsrStdAppId=" + this.xfAsrStdAppId + ", xfAsrStdAPIKey=" + this.xfAsrStdAPIKey + ", azureApiKey=" + this.azureApiKey + ", azureArea=" + this.azureArea + ", azureEndpoint=" + this.azureEndpoint + ", aiSystemPrompt=" + this.aiSystemPrompt + ", extHmData=" + this.extHmData + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.deviceId);
        parcel.writeString(this.appKey);
        parcel.writeString(this.secretKey);
        parcel.writeString(this.appid);
        parcel.writeString(this.clientId);
        parcel.writeString(this.clientSecret);
        parcel.writeString(this.ttsAppId);
        parcel.writeString(this.ttsAppKey);
        parcel.writeString(this.ttsAppSecret);
        parcel.writeString(this.deviceUnique);
        parcel.writeString(this.aiClientId);
        parcel.writeString(this.aiClientSecret);
        parcel.writeInt(this.oversea);
        parcel.writeString(this.overSeaAk);
        this.accountResult.writeToParcel(parcel, i10);
        this.accountAiResult.writeToParcel(parcel, i10);
        parcel.writeString(this.supportLangure);
        List<LanguageResult> list = this.ttsConfig;
        parcel.writeInt(list.size());
        Iterator<LanguageResult> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, i10);
        }
        parcel.writeString(this.mac);
        parcel.writeString(this.channel);
        this.overseasConfig.writeToParcel(parcel, i10);
        parcel.writeString(this.f12175ak);
        Integer num = this.functionType;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        List<LargeModel> list2 = this.typeList;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            Iterator<LargeModel> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(parcel, i10);
            }
        }
        parcel.writeString(this.xfAsrAppId);
        parcel.writeString(this.xfAsrAPISecret);
        parcel.writeString(this.xfAsrAPIKey);
        parcel.writeString(this.xfTtsAppId);
        parcel.writeString(this.xfTtsAPISecret);
        parcel.writeString(this.xfTtsAPIKey);
        parcel.writeString(this.xfVoiceName);
        Map<String, String> map = this.xfVoiceNameList;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeString(entry.getValue());
            }
        }
        Long l10 = this.wsExpriceTime;
        if (l10 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l10.longValue());
        }
        parcel.writeString(this.xfAsrStdAppId);
        parcel.writeString(this.xfAsrStdAPIKey);
        parcel.writeString(this.azureApiKey);
        parcel.writeString(this.azureArea);
        parcel.writeString(this.azureEndpoint);
        parcel.writeString(this.aiSystemPrompt);
        parcel.writeString(this.extHmData);
    }

    public KeyResult(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i10, String str13, AccountTokenResult accountTokenResult, AccountTokenResult accountTokenResult2, String str14, List<LanguageResult> list, String str15, String str16, OverseasConfigModel overseasConfigModel, String str17, Integer num, List<LargeModel> list2, String str18, String str19, String str20, String str21, String str22, String str23, String str24, Map<String, String> map, Long l10, String str25, String str26, String str27, String str28, String str29, String str30, String str31) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        str11.getClass();
        str12.getClass();
        str13.getClass();
        accountTokenResult.getClass();
        accountTokenResult2.getClass();
        str14.getClass();
        list.getClass();
        str15.getClass();
        str16.getClass();
        overseasConfigModel.getClass();
        str17.getClass();
        this.deviceId = str;
        this.appKey = str2;
        this.secretKey = str3;
        this.appid = str4;
        this.clientId = str5;
        this.clientSecret = str6;
        this.ttsAppId = str7;
        this.ttsAppKey = str8;
        this.ttsAppSecret = str9;
        this.deviceUnique = str10;
        this.aiClientId = str11;
        this.aiClientSecret = str12;
        this.oversea = i10;
        this.overSeaAk = str13;
        this.accountResult = accountTokenResult;
        this.accountAiResult = accountTokenResult2;
        this.supportLangure = str14;
        this.ttsConfig = list;
        this.mac = str15;
        this.channel = str16;
        this.overseasConfig = overseasConfigModel;
        this.f12175ak = str17;
        this.functionType = num;
        this.typeList = list2;
        this.xfAsrAppId = str18;
        this.xfAsrAPISecret = str19;
        this.xfAsrAPIKey = str20;
        this.xfTtsAppId = str21;
        this.xfTtsAPISecret = str22;
        this.xfTtsAPIKey = str23;
        this.xfVoiceName = str24;
        this.xfVoiceNameList = map;
        this.wsExpriceTime = l10;
        this.xfAsrStdAppId = str25;
        this.xfAsrStdAPIKey = str26;
        this.azureApiKey = str27;
        this.azureArea = str28;
        this.azureEndpoint = str29;
        this.aiSystemPrompt = str30;
        this.extHmData = str31;
    }

    public KeyResult() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 255, null);
    }
}
