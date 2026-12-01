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

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class QRResult {
    public static final Companion Companion = new Companion(null);
    private final Integer code;
    private final String message;
    private final String qrBase64;
    private final String qrUrl;
    private final Boolean success;

    public /* synthetic */ QRResult(int i10, String str, String str2, Integer num, String str3, Boolean bool, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.qrBase64 = null;
        } else {
            this.qrBase64 = str;
        }
        if ((i10 & 2) == 0) {
            this.qrUrl = null;
        } else {
            this.qrUrl = str2;
        }
        if ((i10 & 4) == 0) {
            this.code = null;
        } else {
            this.code = num;
        }
        if ((i10 & 8) == 0) {
            this.message = null;
        } else {
            this.message = str3;
        }
        if ((i10 & 16) == 0) {
            this.success = null;
        } else {
            this.success = bool;
        }
    }

    public static /* synthetic */ QRResult copy$default(QRResult qRResult, String str, String str2, Integer num, String str3, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = qRResult.qrBase64;
        }
        if ((i10 & 2) != 0) {
            str2 = qRResult.qrUrl;
        }
        if ((i10 & 4) != 0) {
            num = qRResult.code;
        }
        if ((i10 & 8) != 0) {
            str3 = qRResult.message;
        }
        if ((i10 & 16) != 0) {
            bool = qRResult.success;
        }
        Boolean bool2 = bool;
        Integer num2 = num;
        return qRResult.copy(str, str2, num2, str3, bool2);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(QRResult qRResult, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || qRResult.qrBase64 != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, qRResult.qrBase64);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || qRResult.qrUrl != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, qRResult.qrUrl);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || qRResult.code != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16354w0.f85579a, qRResult.code);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || qRResult.message != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 3, C16360x2.f85588a, qRResult.message);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 4) && qRResult.success == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 4, C16287i.f85485a, qRResult.success);
    }

    public final String component1() {
        return this.qrBase64;
    }

    public final String component2() {
        return this.qrUrl;
    }

    public final Integer component3() {
        return this.code;
    }

    public final String component4() {
        return this.message;
    }

    public final Boolean component5() {
        return this.success;
    }

    public final QRResult copy(String str, String str2, Integer num, String str3, Boolean bool) {
        return new QRResult(str, str2, num, str3, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QRResult)) {
            return false;
        }
        QRResult qRResult = (QRResult) obj;
        return C15526s.m79938b(this.qrBase64, qRResult.qrBase64) && C15526s.m79938b(this.qrUrl, qRResult.qrUrl) && C15526s.m79938b(this.code, qRResult.code) && C15526s.m79938b(this.message, qRResult.message) && C15526s.m79938b(this.success, qRResult.success);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getQrBase64() {
        return this.qrBase64;
    }

    public final String getQrUrl() {
        return this.qrUrl;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        String str = this.qrBase64;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.qrUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.code;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.message;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.success;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "QRResult(qrBase64=" + this.qrBase64 + ", qrUrl=" + this.qrUrl + ", code=" + this.code + ", message=" + this.message + ", success=" + this.success + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<QRResult> serializer() {
            return QRResult$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public QRResult() {
        this((String) null, (String) null, (Integer) null, (String) null, (Boolean) null, 31, (C15509j) null);
    }

    public QRResult(String str, String str2, Integer num, String str3, Boolean bool) {
        this.qrBase64 = str;
        this.qrUrl = str2;
        this.code = num;
        this.message = str3;
        this.success = bool;
    }

    public /* synthetic */ QRResult(String str, String str2, Integer num, String str3, Boolean bool, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : bool);
    }
}
