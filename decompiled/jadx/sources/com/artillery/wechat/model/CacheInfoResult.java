package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16287i;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;
import p739xn.C20232n;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class CacheInfoResult {
    public static final Companion Companion = new Companion(null);
    private final Integer Code;
    private final CacheInfoData Data;
    private final String Message;
    private final Boolean Success;

    public /* synthetic */ CacheInfoResult(int i10, Integer num, Boolean bool, String str, CacheInfoData cacheInfoData, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.Code = null;
        } else {
            this.Code = num;
        }
        if ((i10 & 2) == 0) {
            this.Success = null;
        } else {
            this.Success = bool;
        }
        if ((i10 & 4) == 0) {
            this.Message = null;
        } else {
            this.Message = str;
        }
        if ((i10 & 8) == 0) {
            this.Data = null;
        } else {
            this.Data = cacheInfoData;
        }
    }

    public static /* synthetic */ CacheInfoResult copy$default(CacheInfoResult cacheInfoResult, Integer num, Boolean bool, String str, CacheInfoData cacheInfoData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = cacheInfoResult.Code;
        }
        if ((i10 & 2) != 0) {
            bool = cacheInfoResult.Success;
        }
        if ((i10 & 4) != 0) {
            str = cacheInfoResult.Message;
        }
        if ((i10 & 8) != 0) {
            cacheInfoData = cacheInfoResult.Data;
        }
        return cacheInfoResult.copy(num, bool, str, cacheInfoData);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(CacheInfoResult cacheInfoResult, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || cacheInfoResult.Code != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16354w0.f85579a, cacheInfoResult.Code);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || cacheInfoResult.Success != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16287i.f85485a, cacheInfoResult.Success);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || cacheInfoResult.Message != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, cacheInfoResult.Message);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && cacheInfoResult.Data == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 3, CacheInfoData$$serializer.INSTANCE, cacheInfoResult.Data);
    }

    public final Integer component1() {
        return this.Code;
    }

    public final Boolean component2() {
        return this.Success;
    }

    public final String component3() {
        return this.Message;
    }

    public final CacheInfoData component4() {
        return this.Data;
    }

    public final UserWxInfo converyData2UserWxUser() {
        CacheInfoData cacheInfoData = this.Data;
        String nickName = cacheInfoData != null ? cacheInfoData.getNickName() : null;
        CacheInfoData cacheInfoData2 = this.Data;
        return new UserWxInfo(cacheInfoData2 != null ? cacheInfoData2.getHeadImgUrl() : null, nickName);
    }

    public final CacheInfoResult copy(Integer num, Boolean bool, String str, CacheInfoData cacheInfoData) {
        return new CacheInfoResult(num, bool, str, cacheInfoData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheInfoResult)) {
            return false;
        }
        CacheInfoResult cacheInfoResult = (CacheInfoResult) obj;
        return C15526s.m79938b(this.Code, cacheInfoResult.Code) && C15526s.m79938b(this.Success, cacheInfoResult.Success) && C15526s.m79938b(this.Message, cacheInfoResult.Message) && C15526s.m79938b(this.Data, cacheInfoResult.Data);
    }

    public final Integer getCode() {
        return this.Code;
    }

    public final CacheInfoData getData() {
        return this.Data;
    }

    public final String getMessage() {
        return this.Message;
    }

    public final Boolean getSuccess() {
        return this.Success;
    }

    public int hashCode() {
        Integer num = this.Code;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.Success;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.Message;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        CacheInfoData cacheInfoData = this.Data;
        return iHashCode3 + (cacheInfoData != null ? cacheInfoData.hashCode() : 0);
    }

    public final boolean isNickNameOrHeadUrlNotEmptyByData() {
        CacheInfoData cacheInfoData = this.Data;
        return cacheInfoData != null && cacheInfoData.isNickNameOrHeadUrlNotEmpty();
    }

    public final C20232n<String, String> queryDeviceInfoByMap() {
        CacheInfoData cacheInfoData = this.Data;
        if (cacheInfoData == null) {
            return null;
        }
        String deviceName = cacheInfoData.getDeviceName();
        if (deviceName == null) {
            deviceName = "";
        }
        String deviceid_str = cacheInfoData.getDeviceid_str();
        return new C20232n<>(deviceName, deviceid_str != null ? deviceid_str : "");
    }

    public String toString() {
        return "CacheInfoResult(Code=" + this.Code + ", Success=" + this.Success + ", Message=" + this.Message + ", Data=" + this.Data + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<CacheInfoResult> serializer() {
            return CacheInfoResult$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public CacheInfoResult() {
        this((Integer) null, (Boolean) null, (String) null, (CacheInfoData) null, 15, (C15509j) null);
    }

    public CacheInfoResult(Integer num, Boolean bool, String str, CacheInfoData cacheInfoData) {
        this.Code = num;
        this.Success = bool;
        this.Message = str;
        this.Data = cacheInfoData;
    }

    public /* synthetic */ CacheInfoResult(Integer num, Boolean bool, String str, CacheInfoData cacheInfoData, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : cacheInfoData);
    }
}
