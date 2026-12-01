package com.artillery.wechat.model;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16354w0;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC14683j
final class LoginCheckDetailData {
    public static final Companion Companion = new Companion(null);
    private final Integer status;
    private final LoginCheckStatusInfo statusInfo;

    public /* synthetic */ LoginCheckDetailData(int i10, Integer num, LoginCheckStatusInfo loginCheckStatusInfo, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.status = null;
        } else {
            this.status = num;
        }
        if ((i10 & 2) == 0) {
            this.statusInfo = null;
        } else {
            this.statusInfo = loginCheckStatusInfo;
        }
    }

    public static /* synthetic */ LoginCheckDetailData copy$default(LoginCheckDetailData loginCheckDetailData, Integer num, LoginCheckStatusInfo loginCheckStatusInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = loginCheckDetailData.status;
        }
        if ((i10 & 2) != 0) {
            loginCheckStatusInfo = loginCheckDetailData.statusInfo;
        }
        return loginCheckDetailData.copy(num, loginCheckStatusInfo);
    }

    public static /* synthetic */ void getStatusInfo$annotations() {
    }

    public static final /* synthetic */ void write$Self$WeChat_release(LoginCheckDetailData loginCheckDetailData, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || loginCheckDetailData.status != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16354w0.f85579a, loginCheckDetailData.status);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 1) && loginCheckDetailData.statusInfo == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 1, LoginCheckStatusInfo$$serializer.INSTANCE, loginCheckDetailData.statusInfo);
    }

    public final Integer component1() {
        return this.status;
    }

    public final LoginCheckStatusInfo component2() {
        return this.statusInfo;
    }

    public final LoginCheckDetailData copy(Integer num, LoginCheckStatusInfo loginCheckStatusInfo) {
        return new LoginCheckDetailData(num, loginCheckStatusInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginCheckDetailData)) {
            return false;
        }
        LoginCheckDetailData loginCheckDetailData = (LoginCheckDetailData) obj;
        return C15526s.m79938b(this.status, loginCheckDetailData.status) && C15526s.m79938b(this.statusInfo, loginCheckDetailData.statusInfo);
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final LoginCheckStatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        LoginCheckStatusInfo loginCheckStatusInfo = this.statusInfo;
        return iHashCode + (loginCheckStatusInfo != null ? loginCheckStatusInfo.hashCode() : 0);
    }

    public String toString() {
        return "LoginCheckDetailData(status=" + this.status + ", statusInfo=" + this.statusInfo + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<LoginCheckDetailData> serializer() {
            return LoginCheckDetailData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LoginCheckDetailData() {
        this((Integer) null, (LoginCheckStatusInfo) (0 == true ? 1 : 0), 3, (C15509j) (0 == true ? 1 : 0));
    }

    public LoginCheckDetailData(Integer num, LoginCheckStatusInfo loginCheckStatusInfo) {
        this.status = num;
        this.statusInfo = loginCheckStatusInfo;
    }

    public /* synthetic */ LoginCheckDetailData(Integer num, LoginCheckStatusInfo loginCheckStatusInfo, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : loginCheckStatusInfo);
    }
}
