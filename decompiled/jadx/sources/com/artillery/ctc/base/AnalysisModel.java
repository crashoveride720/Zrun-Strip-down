package com.artillery.ctc.base;

import androidx.annotation.Keep;
import com.artillery.ctc.uitls.TimeUtils;
import com.baidu.p055ar.constants.HttpConstants;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p278d8.AbstractC13025b;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class AnalysisModel {
    private final String appversion;
    private final String date;
    private final String deviceId;
    private final String extra;
    private final String mac;
    private final String packName;
    private final String params;
    private final String patform;
    private final String reqUrl;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AnalysisModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, C15509j c15509j) {
        String str10;
        String str11;
        if ((i10 & 8) != 0) {
            String strM70176b = AbstractC13025b.m70176b();
            strM70176b.getClass();
            str10 = strM70176b;
        } else {
            str10 = str4;
        }
        String str12 = (i10 & 16) != 0 ? "" : str5;
        String str13 = (i10 & 32) != 0 ? "" : str6;
        String str14 = (i10 & 64) != 0 ? "overseas_2.0.015_my_6" : str7;
        String str15 = (i10 & 128) != 0 ? HttpConstants.OS_TYPE_VALUE : str8;
        if ((i10 & 256) != 0) {
            String nowString = TimeUtils.getNowString();
            nowString.getClass();
            str11 = nowString;
        } else {
            str11 = str9;
        }
        this(str, str2, str3, str10, str12, str13, str14, str15, str11);
    }

    public static /* synthetic */ AnalysisModel copy$default(AnalysisModel analysisModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = analysisModel.deviceId;
        }
        if ((i10 & 2) != 0) {
            str2 = analysisModel.mac;
        }
        if ((i10 & 4) != 0) {
            str3 = analysisModel.reqUrl;
        }
        if ((i10 & 8) != 0) {
            str4 = analysisModel.packName;
        }
        if ((i10 & 16) != 0) {
            str5 = analysisModel.params;
        }
        if ((i10 & 32) != 0) {
            str6 = analysisModel.extra;
        }
        if ((i10 & 64) != 0) {
            str7 = analysisModel.appversion;
        }
        if ((i10 & 128) != 0) {
            str8 = analysisModel.patform;
        }
        if ((i10 & 256) != 0) {
            str9 = analysisModel.date;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return analysisModel.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    public final String component1() {
        return this.deviceId;
    }

    public final String component2() {
        return this.mac;
    }

    public final String component3() {
        return this.reqUrl;
    }

    public final String component4() {
        return this.packName;
    }

    public final String component5() {
        return this.params;
    }

    public final String component6() {
        return this.extra;
    }

    public final String component7() {
        return this.appversion;
    }

    public final String component8() {
        return this.patform;
    }

    public final String component9() {
        return this.date;
    }

    public final AnalysisModel copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        return new AnalysisModel(str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnalysisModel)) {
            return false;
        }
        AnalysisModel analysisModel = (AnalysisModel) obj;
        return C15526s.m79938b(this.deviceId, analysisModel.deviceId) && C15526s.m79938b(this.mac, analysisModel.mac) && C15526s.m79938b(this.reqUrl, analysisModel.reqUrl) && C15526s.m79938b(this.packName, analysisModel.packName) && C15526s.m79938b(this.params, analysisModel.params) && C15526s.m79938b(this.extra, analysisModel.extra) && C15526s.m79938b(this.appversion, analysisModel.appversion) && C15526s.m79938b(this.patform, analysisModel.patform) && C15526s.m79938b(this.date, analysisModel.date);
    }

    public final String getAppversion() {
        return this.appversion;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getMac() {
        return this.mac;
    }

    public final String getPackName() {
        return this.packName;
    }

    public final String getParams() {
        return this.params;
    }

    public final String getPatform() {
        return this.patform;
    }

    public final String getReqUrl() {
        return this.reqUrl;
    }

    public int hashCode() {
        return (((((((((((((((this.deviceId.hashCode() * 31) + this.mac.hashCode()) * 31) + this.reqUrl.hashCode()) * 31) + this.packName.hashCode()) * 31) + this.params.hashCode()) * 31) + this.extra.hashCode()) * 31) + this.appversion.hashCode()) * 31) + this.patform.hashCode()) * 31) + this.date.hashCode();
    }

    public String toString() {
        return "AnalysisModel(deviceId=" + this.deviceId + ", mac=" + this.mac + ", reqUrl=" + this.reqUrl + ", packName=" + this.packName + ", params=" + this.params + ", extra=" + this.extra + ", appversion=" + this.appversion + ", patform=" + this.patform + ", date=" + this.date + ')';
    }

    public AnalysisModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        this.deviceId = str;
        this.mac = str2;
        this.reqUrl = str3;
        this.packName = str4;
        this.params = str5;
        this.extra = str6;
        this.appversion = str7;
        this.patform = str8;
        this.date = str9;
    }
}
