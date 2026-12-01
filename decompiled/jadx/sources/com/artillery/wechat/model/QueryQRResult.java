package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16287i;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import np.InterfaceC16580a0;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class QueryQRResult {
    public static final Companion Companion = new Companion(null);
    private final Integer Code;
    private final QueryQRData Data;
    private final String Data62;
    private final String DeviceId;
    private final String Message;
    private final Boolean Success;
    private final String msg;
    private final Integer ret;

    public /* synthetic */ QueryQRResult(int i10, Integer num, Integer num2, Boolean bool, String str, String str2, QueryQRData queryQRData, String str3, String str4, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.Code = null;
        } else {
            this.Code = num;
        }
        if ((i10 & 2) == 0) {
            this.ret = null;
        } else {
            this.ret = num2;
        }
        if ((i10 & 4) == 0) {
            this.Success = null;
        } else {
            this.Success = bool;
        }
        if ((i10 & 8) == 0) {
            this.Message = null;
        } else {
            this.Message = str;
        }
        if ((i10 & 16) == 0) {
            this.msg = null;
        } else {
            this.msg = str2;
        }
        if ((i10 & 32) == 0) {
            this.Data = null;
        } else {
            this.Data = queryQRData;
        }
        if ((i10 & 64) == 0) {
            this.Data62 = null;
        } else {
            this.Data62 = str3;
        }
        if ((i10 & 128) == 0) {
            this.DeviceId = null;
        } else {
            this.DeviceId = str4;
        }
    }

    public static /* synthetic */ QueryQRResult copy$default(QueryQRResult queryQRResult, Integer num, Integer num2, Boolean bool, String str, String str2, QueryQRData queryQRData, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = queryQRResult.Code;
        }
        if ((i10 & 2) != 0) {
            num2 = queryQRResult.ret;
        }
        if ((i10 & 4) != 0) {
            bool = queryQRResult.Success;
        }
        if ((i10 & 8) != 0) {
            str = queryQRResult.Message;
        }
        if ((i10 & 16) != 0) {
            str2 = queryQRResult.msg;
        }
        if ((i10 & 32) != 0) {
            queryQRData = queryQRResult.Data;
        }
        if ((i10 & 64) != 0) {
            str3 = queryQRResult.Data62;
        }
        if ((i10 & 128) != 0) {
            str4 = queryQRResult.DeviceId;
        }
        String str5 = str3;
        String str6 = str4;
        String str7 = str2;
        QueryQRData queryQRData2 = queryQRData;
        return queryQRResult.copy(num, num2, bool, str, str7, queryQRData2, str5, str6);
    }

    @InterfaceC16580a0(names = {"data"})
    public static /* synthetic */ void getData$annotations() {
    }

    private final QueryQRData qrData() {
        return this.Data;
    }

    public static final /* synthetic */ void write$Self$WeChat_release(QueryQRResult queryQRResult, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || queryQRResult.Code != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16354w0.f85579a, queryQRResult.Code);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || queryQRResult.ret != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16354w0.f85579a, queryQRResult.ret);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || queryQRResult.Success != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16287i.f85485a, queryQRResult.Success);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || queryQRResult.Message != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 3, C16360x2.f85588a, queryQRResult.Message);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || queryQRResult.msg != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 4, C16360x2.f85588a, queryQRResult.msg);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 5) || queryQRResult.Data != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 5, QueryQRData$$serializer.INSTANCE, queryQRResult.Data);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 6) || queryQRResult.Data62 != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 6, C16360x2.f85588a, queryQRResult.Data62);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 7) && queryQRResult.DeviceId == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 7, C16360x2.f85588a, queryQRResult.DeviceId);
    }

    public final Integer component1() {
        return this.Code;
    }

    public final Integer component2() {
        return this.ret;
    }

    public final Boolean component3() {
        return this.Success;
    }

    public final String component4() {
        return this.Message;
    }

    public final String component5() {
        return this.msg;
    }

    public final QueryQRData component6() {
        return this.Data;
    }

    public final String component7() {
        return this.Data62;
    }

    public final String component8() {
        return this.DeviceId;
    }

    public final QueryQRResult copy(Integer num, Integer num2, Boolean bool, String str, String str2, QueryQRData queryQRData, String str3, String str4) {
        return new QueryQRResult(num, num2, bool, str, str2, queryQRData, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryQRResult)) {
            return false;
        }
        QueryQRResult queryQRResult = (QueryQRResult) obj;
        return C15526s.m79938b(this.Code, queryQRResult.Code) && C15526s.m79938b(this.ret, queryQRResult.ret) && C15526s.m79938b(this.Success, queryQRResult.Success) && C15526s.m79938b(this.Message, queryQRResult.Message) && C15526s.m79938b(this.msg, queryQRResult.msg) && C15526s.m79938b(this.Data, queryQRResult.Data) && C15526s.m79938b(this.Data62, queryQRResult.Data62) && C15526s.m79938b(this.DeviceId, queryQRResult.DeviceId);
    }

    public final Integer getCode() {
        return this.Code;
    }

    public final QueryQRData getData() {
        return this.Data;
    }

    public final String getData62() {
        return this.Data62;
    }

    public final String getDeviceId() {
        return this.DeviceId;
    }

    public final String getMessage() {
        return this.Message;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Integer getRet() {
        return this.ret;
    }

    public final Boolean getSuccess() {
        return this.Success;
    }

    public int hashCode() {
        Integer num = this.Code;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.ret;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.Success;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.Message;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.msg;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        QueryQRData queryQRData = this.Data;
        int iHashCode6 = (iHashCode5 + (queryQRData == null ? 0 : queryQRData.hashCode())) * 31;
        String str3 = this.Data62;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.DeviceId;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isSucceed() {
        Integer num;
        Integer num2 = this.Code;
        return (num2 != null && num2.intValue() == 1) || ((num = this.ret) != null && num.intValue() == 200);
    }

    public final String queryAppId() {
        QueryQRData queryQRDataQrData = qrData();
        String appId = queryQRDataQrData != null ? queryQRDataQrData.getAppId() : null;
        return appId == null ? "" : appId;
    }

    public final String queryBase64() {
        QueryQRData queryQRDataQrData = qrData();
        String qrBase64 = queryQRDataQrData != null ? queryQRDataQrData.getQrBase64() : null;
        return qrBase64 == null ? "" : qrBase64;
    }

    public final String queryUUID() {
        QueryQRData queryQRDataQrData = qrData();
        String uuid = queryQRDataQrData != null ? queryQRDataQrData.getUuid() : null;
        return uuid == null ? "" : uuid;
    }

    public String toString() {
        return "QueryQRResult(Code=" + this.Code + ", ret=" + this.ret + ", Success=" + this.Success + ", Message=" + this.Message + ", msg=" + this.msg + ", Data=" + this.Data + ", Data62=" + this.Data62 + ", DeviceId=" + this.DeviceId + ")";
    }

    public final QRResult transformQRResult() {
        QueryQRData queryQRDataQrData = qrData();
        String qrBase64 = queryQRDataQrData != null ? queryQRDataQrData.getQrBase64() : null;
        QueryQRData queryQRDataQrData2 = qrData();
        String qrUrl = queryQRDataQrData2 != null ? queryQRDataQrData2.getQrUrl() : null;
        Integer num = this.Code;
        if (num == null) {
            num = this.ret;
        }
        String str = this.Message;
        if (str == null) {
            str = this.msg;
        }
        return new QRResult(qrBase64, qrUrl, num, str, this.Success);
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<QueryQRResult> serializer() {
            return QueryQRResult$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public QueryQRResult() {
        this((Integer) null, (Integer) null, (Boolean) null, (String) null, (String) null, (QueryQRData) null, (String) null, (String) null, 255, (C15509j) null);
    }

    public QueryQRResult(Integer num, Integer num2, Boolean bool, String str, String str2, QueryQRData queryQRData, String str3, String str4) {
        this.Code = num;
        this.ret = num2;
        this.Success = bool;
        this.Message = str;
        this.msg = str2;
        this.Data = queryQRData;
        this.Data62 = str3;
        this.DeviceId = str4;
    }

    public /* synthetic */ QueryQRResult(Integer num, Integer num2, Boolean bool, String str, String str2, QueryQRData queryQRData, String str3, String str4, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : bool, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : queryQRData, (i10 & 64) != 0 ? null : str3, (i10 & 128) != 0 ? null : str4);
    }
}
