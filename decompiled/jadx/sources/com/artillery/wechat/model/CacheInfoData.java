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
public final class CacheInfoData {
    public static final Companion Companion = new Companion(null);
    private final String DeviceName;
    private final String Deviceid_str;
    private final String headImgUrl;
    private final String nickName;

    public /* synthetic */ CacheInfoData(int i10, String str, String str2, String str3, String str4, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.DeviceName = null;
        } else {
            this.DeviceName = str;
        }
        if ((i10 & 2) == 0) {
            this.Deviceid_str = null;
        } else {
            this.Deviceid_str = str2;
        }
        if ((i10 & 4) == 0) {
            this.nickName = null;
        } else {
            this.nickName = str3;
        }
        if ((i10 & 8) == 0) {
            this.headImgUrl = null;
        } else {
            this.headImgUrl = str4;
        }
    }

    public static /* synthetic */ CacheInfoData copy$default(CacheInfoData cacheInfoData, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cacheInfoData.DeviceName;
        }
        if ((i10 & 2) != 0) {
            str2 = cacheInfoData.Deviceid_str;
        }
        if ((i10 & 4) != 0) {
            str3 = cacheInfoData.nickName;
        }
        if ((i10 & 8) != 0) {
            str4 = cacheInfoData.headImgUrl;
        }
        return cacheInfoData.copy(str, str2, str3, str4);
    }

    @InterfaceC16580a0(names = {"HeadUrl", "headUrl", "headImgUrl"})
    public static /* synthetic */ void getHeadImgUrl$annotations() {
    }

    @InterfaceC16580a0(names = {"NickName", "nickName", "nickname"})
    public static /* synthetic */ void getNickName$annotations() {
    }

    public static final /* synthetic */ void write$Self$WeChat_release(CacheInfoData cacheInfoData, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || cacheInfoData.DeviceName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, cacheInfoData.DeviceName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || cacheInfoData.Deviceid_str != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, cacheInfoData.Deviceid_str);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || cacheInfoData.nickName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, cacheInfoData.nickName);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && cacheInfoData.headImgUrl == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 3, C16360x2.f85588a, cacheInfoData.headImgUrl);
    }

    public final String component1() {
        return this.DeviceName;
    }

    public final String component2() {
        return this.Deviceid_str;
    }

    public final String component3() {
        return this.nickName;
    }

    public final String component4() {
        return this.headImgUrl;
    }

    public final CacheInfoData copy(String str, String str2, String str3, String str4) {
        return new CacheInfoData(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheInfoData)) {
            return false;
        }
        CacheInfoData cacheInfoData = (CacheInfoData) obj;
        return C15526s.m79938b(this.DeviceName, cacheInfoData.DeviceName) && C15526s.m79938b(this.Deviceid_str, cacheInfoData.Deviceid_str) && C15526s.m79938b(this.nickName, cacheInfoData.nickName) && C15526s.m79938b(this.headImgUrl, cacheInfoData.headImgUrl);
    }

    public final String getDeviceName() {
        return this.DeviceName;
    }

    public final String getDeviceid_str() {
        return this.Deviceid_str;
    }

    public final String getHeadImgUrl() {
        return this.headImgUrl;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public int hashCode() {
        String str = this.DeviceName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.Deviceid_str;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nickName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.headImgUrl;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isNickNameOrHeadUrlNotEmpty() {
        String str = this.nickName;
        if (str != null && str.length() != 0) {
            return true;
        }
        String str2 = this.headImgUrl;
        return (str2 == null || str2.length() == 0) ? false : true;
    }

    public String toString() {
        return "CacheInfoData(DeviceName=" + this.DeviceName + ", Deviceid_str=" + this.Deviceid_str + ", nickName=" + this.nickName + ", headImgUrl=" + this.headImgUrl + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<CacheInfoData> serializer() {
            return CacheInfoData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public CacheInfoData() {
        this((String) null, (String) null, (String) null, (String) null, 15, (C15509j) null);
    }

    public CacheInfoData(String str, String str2, String str3, String str4) {
        this.DeviceName = str;
        this.Deviceid_str = str2;
        this.nickName = str3;
        this.headImgUrl = str4;
    }

    public /* synthetic */ CacheInfoData(String str, String str2, String str3, String str4, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }
}
