package com.baidu.tts.auth;

import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.LocationConst;
import com.baidu.tts.C7997c3;
import com.baidu.tts.C8061m;
import com.baidu.tts.C8073o;
import com.baidu.tts.EnumC8123w2;
import com.baidu.tts.EnumC8131x2;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;

/* JADX INFO: loaded from: classes3.dex */
public class AuthInfo {

    /* JADX INFO: renamed from: a */
    public EnumC8123w2 f38530a;

    /* JADX INFO: renamed from: b */
    public C8073o.a f38531b;

    /* JADX INFO: renamed from: c */
    public C8061m.a f38532c;

    /* JADX INFO: renamed from: d */
    public TtsError f38533d;

    public int getLeftValidDays() {
        int i10 = this.f38532c.f39007a;
        if (i10 >= 10000) {
            return i10 - 10000;
        }
        return 0;
    }

    public TtsError getMixTtsError() {
        TtsError ttsErrorM42860a;
        TtsError onlineTtsError = getOnlineTtsError();
        TtsError offlineTtsError = getOfflineTtsError();
        if (onlineTtsError != null && offlineTtsError != null) {
            ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39390m0);
        } else if (onlineTtsError != null || offlineTtsError == null) {
            ttsErrorM42860a = onlineTtsError != null ? C7997c3.m42859a().m42860a(EnumC8131x2.f39371d) : null;
        } else {
            ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39350O);
        }
        return ttsErrorM42860a != null ? ttsErrorM42860a : this.f38533d;
    }

    public String getNotifyMessage() {
        C8061m.a aVar = this.f38532c;
        if (aVar.m42993b()) {
            return "valid official";
        }
        int i10 = aVar.f39007a;
        if (i10 >= 10000) {
            return "valid temp";
        }
        switch (i10) {
            case LBSAuthManager.CODE_NETWORK_INVALID /* -10 */:
                return "temp license expired";
            case LocationConst.TrafficStatus.TRAFFIC_ERROR_USER_PERMISSION_REJECT /* -9 */:
            default:
                return "not a valid result";
            case -8:
                return "license not exist or invalid license";
            case -7:
                return "platform unmatched";
            case -6:
                return "will expire after a month";
            case -5:
                return "official license expired";
            case -4:
                return "cuid unmatched";
            case -3:
                return "sign or appcode unmatched";
            case -2:
                return "package name unmatched";
        }
    }

    public C8061m.a getOfflineResult() {
        return this.f38532c;
    }

    public TtsError getOfflineTtsError() {
        C8061m.a aVar = this.f38532c;
        return aVar != null ? aVar.f39011e : this.f38533d;
    }

    public C8073o.a getOnlineResult() {
        return this.f38531b;
    }

    public TtsError getOnlineTtsError() {
        C8073o.a aVar = this.f38531b;
        return aVar != null ? aVar.f39052d : this.f38533d;
    }

    public EnumC8123w2 getTtsEnum() {
        return this.f38530a;
    }

    public TtsError getTtsError() {
        TtsError ttsError = this.f38533d;
        if (ttsError != null) {
            return ttsError;
        }
        int iOrdinal = this.f38530a.ordinal();
        if (iOrdinal == 0) {
            return this.f38531b.f39052d;
        }
        if (iOrdinal == 1) {
            return this.f38532c.f39011e;
        }
        if (iOrdinal != 2) {
            return null;
        }
        return getMixTtsError();
    }

    public boolean isMixSuccess() {
        return isOnlineSuccess() || isOfflineSuccess();
    }

    public boolean isOfflineSuccess() {
        C8061m.a aVar = this.f38532c;
        return aVar != null && aVar.m42993b();
    }

    public boolean isOnlineSuccess() {
        C8073o.a aVar = this.f38531b;
        return aVar != null && aVar.mo42965a();
    }

    public boolean isSuccess() {
        if (this.f38533d != null) {
            LoggerProxy.m42870d("AuthInfo", "cause=" + this.f38533d.getThrowable().getMessage());
            return false;
        }
        EnumC8123w2 enumC8123w2 = this.f38530a;
        if (enumC8123w2 == null) {
            return false;
        }
        int iOrdinal = enumC8123w2.ordinal();
        if (iOrdinal == 0) {
            return isOnlineSuccess();
        }
        if (iOrdinal == 1) {
            return isOfflineSuccess();
        }
        if (iOrdinal != 2) {
            return false;
        }
        return isMixSuccess();
    }

    public void setOfflineResult(C8061m.a aVar) {
        this.f38532c = aVar;
    }

    public void setOnlineResult(C8073o.a aVar) {
        this.f38531b = aVar;
    }

    public void setTtsEnum(EnumC8123w2 enumC8123w2) {
        this.f38530a = enumC8123w2;
    }

    public void setTtsError(TtsError ttsError) {
        this.f38533d = ttsError;
    }
}
