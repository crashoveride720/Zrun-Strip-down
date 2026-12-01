package com.artillery.wechat.model;

import androidx.annotation.Keep;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class ProxyResult {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: ak */
    private final String f13547ak;
    private final String asrMode;
    private final String deviceId;
    private final String deviceName;
    private final String frpClientName;
    private final String frpDnsHost;
    private final String frpPluginPasswd;
    private final String frpPluginUser;
    private final String frpProxyIp;
    private final Integer frpRemotePort;
    private final String frpServerHost;
    private final Integer frpServerPort;
    private final String frpServerToken;
    private final String ttsAppId;
    private final String ttsAppKey;
    private final String ttsAppSecret;
    private final String wechatLoginType;
    private final String wechatLoginUrl;
    private final String wechatProxyHost;
    private final String wechatProxyPassword;
    private final String wechatProxyUser;
    private final Integer wechatUserRemote;
    private final String wxPrefixUrl;

    public /* synthetic */ ProxyResult(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Integer num, String str12, Integer num2, String str13, String str14, String str15, String str16, String str17, Integer num3, String str18, String str19, String str20, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) == 0 ? str5 : "", (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & 512) != 0 ? null : str10, (i10 & 1024) != 0 ? null : str11, (i10 & 2048) != 0 ? null : num, (i10 & 4096) != 0 ? null : str12, (i10 & 8192) != 0 ? null : num2, (i10 & 16384) != 0 ? null : str13, (i10 & 32768) != 0 ? null : str14, (i10 & 65536) != 0 ? null : str15, (i10 & 131072) != 0 ? null : str16, (i10 & RouteGuideParams.EnlargeMapHideType.HIDE_FRONT) != 0 ? null : str17, (i10 & 524288) != 0 ? null : num3, (i10 & 1048576) != 0 ? null : str18, (i10 & BmLocated.ALIGN_BOTTOM) != 0 ? null : str19, (i10 & BmLocated.ALIGN_LEFT) != 0 ? null : str20);
    }

    public static /* synthetic */ ProxyResult copy$default(ProxyResult proxyResult, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Integer num, String str12, Integer num2, String str13, String str14, String str15, String str16, String str17, Integer num3, String str18, String str19, String str20, int i10, Object obj) {
        String str21;
        String str22;
        String str23 = (i10 & 1) != 0 ? proxyResult.f13547ak : str;
        String str24 = (i10 & 2) != 0 ? proxyResult.deviceId : str2;
        String str25 = (i10 & 4) != 0 ? proxyResult.ttsAppId : str3;
        String str26 = (i10 & 8) != 0 ? proxyResult.ttsAppKey : str4;
        String str27 = (i10 & 16) != 0 ? proxyResult.ttsAppSecret : str5;
        String str28 = (i10 & 32) != 0 ? proxyResult.frpDnsHost : str6;
        String str29 = (i10 & 64) != 0 ? proxyResult.deviceName : str7;
        String str30 = (i10 & 128) != 0 ? proxyResult.frpClientName : str8;
        String str31 = (i10 & 256) != 0 ? proxyResult.frpPluginPasswd : str9;
        String str32 = (i10 & 512) != 0 ? proxyResult.frpPluginUser : str10;
        String str33 = (i10 & 1024) != 0 ? proxyResult.frpProxyIp : str11;
        Integer num4 = (i10 & 2048) != 0 ? proxyResult.frpRemotePort : num;
        String str34 = (i10 & 4096) != 0 ? proxyResult.frpServerHost : str12;
        Integer num5 = (i10 & 8192) != 0 ? proxyResult.frpServerPort : num2;
        String str35 = str23;
        String str36 = (i10 & 16384) != 0 ? proxyResult.frpServerToken : str13;
        String str37 = (i10 & 32768) != 0 ? proxyResult.wxPrefixUrl : str14;
        String str38 = (i10 & 65536) != 0 ? proxyResult.wechatProxyHost : str15;
        String str39 = (i10 & 131072) != 0 ? proxyResult.wechatProxyPassword : str16;
        String str40 = (i10 & RouteGuideParams.EnlargeMapHideType.HIDE_FRONT) != 0 ? proxyResult.wechatProxyUser : str17;
        Integer num6 = (i10 & 524288) != 0 ? proxyResult.wechatUserRemote : num3;
        String str41 = (i10 & 1048576) != 0 ? proxyResult.wechatLoginUrl : str18;
        String str42 = (i10 & BmLocated.ALIGN_BOTTOM) != 0 ? proxyResult.wechatLoginType : str19;
        if ((i10 & BmLocated.ALIGN_LEFT) != 0) {
            str22 = str42;
            str21 = proxyResult.asrMode;
        } else {
            str21 = str20;
            str22 = str42;
        }
        return proxyResult.copy(str35, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, num4, str34, num5, str36, str37, str38, str39, str40, num6, str41, str22, str21);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(ProxyResult proxyResult, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || proxyResult.f13547ak != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, proxyResult.f13547ak);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || proxyResult.deviceId != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, proxyResult.deviceId);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || proxyResult.ttsAppId != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, proxyResult.ttsAppId);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || !C15526s.m79938b(proxyResult.ttsAppKey, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 3, proxyResult.ttsAppKey);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || !C15526s.m79938b(proxyResult.ttsAppSecret, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 4, proxyResult.ttsAppSecret);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 5) || proxyResult.frpDnsHost != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 5, C16360x2.f85588a, proxyResult.frpDnsHost);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 6) || proxyResult.deviceName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 6, C16360x2.f85588a, proxyResult.deviceName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 7) || proxyResult.frpClientName != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 7, C16360x2.f85588a, proxyResult.frpClientName);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 8) || proxyResult.frpPluginPasswd != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 8, C16360x2.f85588a, proxyResult.frpPluginPasswd);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 9) || proxyResult.frpPluginUser != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 9, C16360x2.f85588a, proxyResult.frpPluginUser);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 10) || proxyResult.frpProxyIp != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 10, C16360x2.f85588a, proxyResult.frpProxyIp);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 11) || proxyResult.frpRemotePort != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 11, C16354w0.f85579a, proxyResult.frpRemotePort);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 12) || proxyResult.frpServerHost != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 12, C16360x2.f85588a, proxyResult.frpServerHost);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 13) || proxyResult.frpServerPort != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 13, C16354w0.f85579a, proxyResult.frpServerPort);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 14) || proxyResult.frpServerToken != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 14, C16360x2.f85588a, proxyResult.frpServerToken);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 15) || proxyResult.wxPrefixUrl != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 15, C16360x2.f85588a, proxyResult.wxPrefixUrl);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 16) || proxyResult.wechatProxyHost != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 16, C16360x2.f85588a, proxyResult.wechatProxyHost);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 17) || proxyResult.wechatProxyPassword != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 17, C16360x2.f85588a, proxyResult.wechatProxyPassword);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 18) || proxyResult.wechatProxyUser != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 18, C16360x2.f85588a, proxyResult.wechatProxyUser);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 19) || proxyResult.wechatUserRemote != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 19, C16354w0.f85579a, proxyResult.wechatUserRemote);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 20) || proxyResult.wechatLoginUrl != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 20, C16360x2.f85588a, proxyResult.wechatLoginUrl);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 21) || proxyResult.wechatLoginType != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 21, C16360x2.f85588a, proxyResult.wechatLoginType);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 22) && proxyResult.asrMode == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 22, C16360x2.f85588a, proxyResult.asrMode);
    }

    public final String component1() {
        return this.f13547ak;
    }

    public final String component10() {
        return this.frpPluginUser;
    }

    public final String component11() {
        return this.frpProxyIp;
    }

    public final Integer component12() {
        return this.frpRemotePort;
    }

    public final String component13() {
        return this.frpServerHost;
    }

    public final Integer component14() {
        return this.frpServerPort;
    }

    public final String component15() {
        return this.frpServerToken;
    }

    public final String component16() {
        return this.wxPrefixUrl;
    }

    public final String component17() {
        return this.wechatProxyHost;
    }

    public final String component18() {
        return this.wechatProxyPassword;
    }

    public final String component19() {
        return this.wechatProxyUser;
    }

    public final String component2() {
        return this.deviceId;
    }

    public final Integer component20() {
        return this.wechatUserRemote;
    }

    public final String component21() {
        return this.wechatLoginUrl;
    }

    public final String component22() {
        return this.wechatLoginType;
    }

    public final String component23() {
        return this.asrMode;
    }

    public final String component3() {
        return this.ttsAppId;
    }

    public final String component4() {
        return this.ttsAppKey;
    }

    public final String component5() {
        return this.ttsAppSecret;
    }

    public final String component6() {
        return this.frpDnsHost;
    }

    public final String component7() {
        return this.deviceName;
    }

    public final String component8() {
        return this.frpClientName;
    }

    public final String component9() {
        return this.frpPluginPasswd;
    }

    public final ProxyResult copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Integer num, String str12, Integer num2, String str13, String str14, String str15, String str16, String str17, Integer num3, String str18, String str19, String str20) {
        str4.getClass();
        str5.getClass();
        return new ProxyResult(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, num, str12, num2, str13, str14, str15, str16, str17, num3, str18, str19, str20);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProxyResult)) {
            return false;
        }
        ProxyResult proxyResult = (ProxyResult) obj;
        return C15526s.m79938b(this.f13547ak, proxyResult.f13547ak) && C15526s.m79938b(this.deviceId, proxyResult.deviceId) && C15526s.m79938b(this.ttsAppId, proxyResult.ttsAppId) && C15526s.m79938b(this.ttsAppKey, proxyResult.ttsAppKey) && C15526s.m79938b(this.ttsAppSecret, proxyResult.ttsAppSecret) && C15526s.m79938b(this.frpDnsHost, proxyResult.frpDnsHost) && C15526s.m79938b(this.deviceName, proxyResult.deviceName) && C15526s.m79938b(this.frpClientName, proxyResult.frpClientName) && C15526s.m79938b(this.frpPluginPasswd, proxyResult.frpPluginPasswd) && C15526s.m79938b(this.frpPluginUser, proxyResult.frpPluginUser) && C15526s.m79938b(this.frpProxyIp, proxyResult.frpProxyIp) && C15526s.m79938b(this.frpRemotePort, proxyResult.frpRemotePort) && C15526s.m79938b(this.frpServerHost, proxyResult.frpServerHost) && C15526s.m79938b(this.frpServerPort, proxyResult.frpServerPort) && C15526s.m79938b(this.frpServerToken, proxyResult.frpServerToken) && C15526s.m79938b(this.wxPrefixUrl, proxyResult.wxPrefixUrl) && C15526s.m79938b(this.wechatProxyHost, proxyResult.wechatProxyHost) && C15526s.m79938b(this.wechatProxyPassword, proxyResult.wechatProxyPassword) && C15526s.m79938b(this.wechatProxyUser, proxyResult.wechatProxyUser) && C15526s.m79938b(this.wechatUserRemote, proxyResult.wechatUserRemote) && C15526s.m79938b(this.wechatLoginUrl, proxyResult.wechatLoginUrl) && C15526s.m79938b(this.wechatLoginType, proxyResult.wechatLoginType) && C15526s.m79938b(this.asrMode, proxyResult.asrMode);
    }

    public final String getAk() {
        return this.f13547ak;
    }

    public final String getAsrMode() {
        return this.asrMode;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final String getFrpClientName() {
        return this.frpClientName;
    }

    public final String getFrpDnsHost() {
        return this.frpDnsHost;
    }

    public final String getFrpPluginPasswd() {
        return this.frpPluginPasswd;
    }

    public final String getFrpPluginUser() {
        return this.frpPluginUser;
    }

    public final String getFrpProxyIp() {
        return this.frpProxyIp;
    }

    public final Integer getFrpRemotePort() {
        return this.frpRemotePort;
    }

    public final String getFrpServerHost() {
        return this.frpServerHost;
    }

    public final Integer getFrpServerPort() {
        return this.frpServerPort;
    }

    public final String getFrpServerToken() {
        return this.frpServerToken;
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

    public final String getWechatLoginType() {
        return this.wechatLoginType;
    }

    public final String getWechatLoginUrl() {
        return this.wechatLoginUrl;
    }

    public final String getWechatProxyHost() {
        return this.wechatProxyHost;
    }

    public final String getWechatProxyPassword() {
        return this.wechatProxyPassword;
    }

    public final String getWechatProxyUser() {
        return this.wechatProxyUser;
    }

    public final Integer getWechatUserRemote() {
        return this.wechatUserRemote;
    }

    public final String getWxPrefixUrl() {
        return this.wxPrefixUrl;
    }

    public int hashCode() {
        String str = this.f13547ak;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deviceId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ttsAppId;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.ttsAppKey.hashCode()) * 31) + this.ttsAppSecret.hashCode()) * 31;
        String str4 = this.frpDnsHost;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.frpClientName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.frpPluginPasswd;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.frpPluginUser;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.frpProxyIp;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.frpRemotePort;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str10 = this.frpServerHost;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num2 = this.frpServerPort;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str11 = this.frpServerToken;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.wxPrefixUrl;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.wechatProxyHost;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.wechatProxyPassword;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.wechatProxyUser;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Integer num3 = this.wechatUserRemote;
        int iHashCode18 = (iHashCode17 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str16 = this.wechatLoginUrl;
        int iHashCode19 = (iHashCode18 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.wechatLoginType;
        int iHashCode20 = (iHashCode19 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.asrMode;
        return iHashCode20 + (str18 != null ? str18.hashCode() : 0);
    }

    public String toString() {
        return "ProxyResult(ak=" + this.f13547ak + ", deviceId=" + this.deviceId + ", ttsAppId=" + this.ttsAppId + ", ttsAppKey=" + this.ttsAppKey + ", ttsAppSecret=" + this.ttsAppSecret + ", frpDnsHost=" + this.frpDnsHost + ", deviceName=" + this.deviceName + ", frpClientName=" + this.frpClientName + ", frpPluginPasswd=" + this.frpPluginPasswd + ", frpPluginUser=" + this.frpPluginUser + ", frpProxyIp=" + this.frpProxyIp + ", frpRemotePort=" + this.frpRemotePort + ", frpServerHost=" + this.frpServerHost + ", frpServerPort=" + this.frpServerPort + ", frpServerToken=" + this.frpServerToken + ", wxPrefixUrl=" + this.wxPrefixUrl + ", wechatProxyHost=" + this.wechatProxyHost + ", wechatProxyPassword=" + this.wechatProxyPassword + ", wechatProxyUser=" + this.wechatProxyUser + ", wechatUserRemote=" + this.wechatUserRemote + ", wechatLoginUrl=" + this.wechatLoginUrl + ", wechatLoginType=" + this.wechatLoginType + ", asrMode=" + this.asrMode + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<ProxyResult> serializer() {
            return ProxyResult$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ ProxyResult(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Integer num, String str12, Integer num2, String str13, String str14, String str15, String str16, String str17, Integer num3, String str18, String str19, String str20, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.f13547ak = null;
        } else {
            this.f13547ak = str;
        }
        if ((i10 & 2) == 0) {
            this.deviceId = null;
        } else {
            this.deviceId = str2;
        }
        if ((i10 & 4) == 0) {
            this.ttsAppId = null;
        } else {
            this.ttsAppId = str3;
        }
        if ((i10 & 8) == 0) {
            this.ttsAppKey = "";
        } else {
            this.ttsAppKey = str4;
        }
        if ((i10 & 16) == 0) {
            this.ttsAppSecret = "";
        } else {
            this.ttsAppSecret = str5;
        }
        if ((i10 & 32) == 0) {
            this.frpDnsHost = null;
        } else {
            this.frpDnsHost = str6;
        }
        if ((i10 & 64) == 0) {
            this.deviceName = null;
        } else {
            this.deviceName = str7;
        }
        if ((i10 & 128) == 0) {
            this.frpClientName = null;
        } else {
            this.frpClientName = str8;
        }
        if ((i10 & 256) == 0) {
            this.frpPluginPasswd = null;
        } else {
            this.frpPluginPasswd = str9;
        }
        if ((i10 & 512) == 0) {
            this.frpPluginUser = null;
        } else {
            this.frpPluginUser = str10;
        }
        if ((i10 & 1024) == 0) {
            this.frpProxyIp = null;
        } else {
            this.frpProxyIp = str11;
        }
        if ((i10 & 2048) == 0) {
            this.frpRemotePort = null;
        } else {
            this.frpRemotePort = num;
        }
        if ((i10 & 4096) == 0) {
            this.frpServerHost = null;
        } else {
            this.frpServerHost = str12;
        }
        if ((i10 & 8192) == 0) {
            this.frpServerPort = null;
        } else {
            this.frpServerPort = num2;
        }
        if ((i10 & 16384) == 0) {
            this.frpServerToken = null;
        } else {
            this.frpServerToken = str13;
        }
        if ((32768 & i10) == 0) {
            this.wxPrefixUrl = null;
        } else {
            this.wxPrefixUrl = str14;
        }
        if ((65536 & i10) == 0) {
            this.wechatProxyHost = null;
        } else {
            this.wechatProxyHost = str15;
        }
        if ((131072 & i10) == 0) {
            this.wechatProxyPassword = null;
        } else {
            this.wechatProxyPassword = str16;
        }
        if ((262144 & i10) == 0) {
            this.wechatProxyUser = null;
        } else {
            this.wechatProxyUser = str17;
        }
        if ((524288 & i10) == 0) {
            this.wechatUserRemote = null;
        } else {
            this.wechatUserRemote = num3;
        }
        if ((1048576 & i10) == 0) {
            this.wechatLoginUrl = null;
        } else {
            this.wechatLoginUrl = str18;
        }
        if ((2097152 & i10) == 0) {
            this.wechatLoginType = null;
        } else {
            this.wechatLoginType = str19;
        }
        if ((i10 & BmLocated.ALIGN_LEFT) == 0) {
            this.asrMode = null;
        } else {
            this.asrMode = str20;
        }
    }

    public ProxyResult(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Integer num, String str12, Integer num2, String str13, String str14, String str15, String str16, String str17, Integer num3, String str18, String str19, String str20) {
        str4.getClass();
        str5.getClass();
        this.f13547ak = str;
        this.deviceId = str2;
        this.ttsAppId = str3;
        this.ttsAppKey = str4;
        this.ttsAppSecret = str5;
        this.frpDnsHost = str6;
        this.deviceName = str7;
        this.frpClientName = str8;
        this.frpPluginPasswd = str9;
        this.frpPluginUser = str10;
        this.frpProxyIp = str11;
        this.frpRemotePort = num;
        this.frpServerHost = str12;
        this.frpServerPort = num2;
        this.frpServerToken = str13;
        this.wxPrefixUrl = str14;
        this.wechatProxyHost = str15;
        this.wechatProxyPassword = str16;
        this.wechatProxyUser = str17;
        this.wechatUserRemote = num3;
        this.wechatLoginUrl = str18;
        this.wechatLoginType = str19;
        this.asrMode = str20;
    }

    public ProxyResult() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, 8388607, (C15509j) null);
    }
}
