package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16360x2;
import np.InterfaceC16580a0;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class QueryQRData {
    public static final Companion Companion = new Companion(null);
    private final String ExpiredTime;
    private final String QrBase64;
    private final String QrUrl;
    private final String Uuid;
    private final String appId;

    public /* synthetic */ QueryQRData(int i10, String str, String str2, String str3, String str4, String str5, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.appId = null;
        } else {
            this.appId = str;
        }
        if ((i10 & 2) == 0) {
            this.QrBase64 = null;
        } else {
            this.QrBase64 = str2;
        }
        if ((i10 & 4) == 0) {
            this.Uuid = null;
        } else {
            this.Uuid = str3;
        }
        if ((i10 & 8) == 0) {
            this.QrUrl = null;
        } else {
            this.QrUrl = str4;
        }
        if ((i10 & 16) == 0) {
            this.ExpiredTime = null;
        } else {
            this.ExpiredTime = str5;
        }
    }

    public static /* synthetic */ QueryQRData copy$default(QueryQRData queryQRData, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = queryQRData.appId;
        }
        if ((i10 & 2) != 0) {
            str2 = queryQRData.QrBase64;
        }
        if ((i10 & 4) != 0) {
            str3 = queryQRData.Uuid;
        }
        if ((i10 & 8) != 0) {
            str4 = queryQRData.QrUrl;
        }
        if ((i10 & 16) != 0) {
            str5 = queryQRData.ExpiredTime;
        }
        String str6 = str5;
        String str7 = str3;
        return queryQRData.copy(str, str2, str7, str4, str6);
    }

    @InterfaceC16580a0(names = {"qrImgBase64", "qrCode"})
    public static /* synthetic */ void getQrBase64$annotations() {
    }

    @InterfaceC16580a0(names = {"qrData"})
    public static /* synthetic */ void getQrUrl$annotations() {
    }

    @InterfaceC16580a0(names = {"uuid"})
    public static /* synthetic */ void getUuid$annotations() {
    }

    public static final /* synthetic */ void write$Self$WeChat_release(QueryQRData queryQRData, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || queryQRData.appId != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, queryQRData.appId);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || queryQRData.QrBase64 != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, queryQRData.QrBase64);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || queryQRData.Uuid != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, queryQRData.Uuid);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || queryQRData.QrUrl != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 3, C16360x2.f85588a, queryQRData.QrUrl);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 4) && queryQRData.ExpiredTime == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 4, C16360x2.f85588a, queryQRData.ExpiredTime);
    }

    public final String component1() {
        return this.appId;
    }

    public final String component2() {
        return this.QrBase64;
    }

    public final String component3() {
        return this.Uuid;
    }

    public final String component4() {
        return this.QrUrl;
    }

    public final String component5() {
        return this.ExpiredTime;
    }

    public final QueryQRData copy(String str, String str2, String str3, String str4, String str5) {
        return new QueryQRData(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryQRData)) {
            return false;
        }
        QueryQRData queryQRData = (QueryQRData) obj;
        return C15526s.m79938b(this.appId, queryQRData.appId) && C15526s.m79938b(this.QrBase64, queryQRData.QrBase64) && C15526s.m79938b(this.Uuid, queryQRData.Uuid) && C15526s.m79938b(this.QrUrl, queryQRData.QrUrl) && C15526s.m79938b(this.ExpiredTime, queryQRData.ExpiredTime);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getExpiredTime() {
        return this.ExpiredTime;
    }

    public final String getQrBase64() {
        return this.QrBase64;
    }

    public final String getQrUrl() {
        return this.QrUrl;
    }

    public final String getUuid() {
        return this.Uuid;
    }

    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.QrBase64;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.Uuid;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.QrUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ExpiredTime;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "QueryQRData(appId=" + this.appId + ", QrBase64=" + this.QrBase64 + ", Uuid=" + this.Uuid + ", QrUrl=" + this.QrUrl + ", ExpiredTime=" + this.ExpiredTime + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<QueryQRData> serializer() {
            return QueryQRData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public QueryQRData() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, 31, (C15509j) null);
    }

    public QueryQRData(String str, String str2, String str3, String str4, String str5) {
        this.appId = str;
        this.QrBase64 = str2;
        this.Uuid = str3;
        this.QrUrl = str4;
        this.ExpiredTime = str5;
    }

    public /* synthetic */ QueryQRData(String str, String str2, String str3, String str4, String str5, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5);
    }
}
