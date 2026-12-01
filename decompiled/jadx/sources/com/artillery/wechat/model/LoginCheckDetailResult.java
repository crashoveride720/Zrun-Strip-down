package com.artillery.wechat.model;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC14683j
final class LoginCheckDetailResult {
    public static final Companion Companion = new Companion(null);
    private final LoginCheckDetailData data;

    public /* synthetic */ LoginCheckDetailResult(int i10, LoginCheckDetailData loginCheckDetailData, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.data = null;
        } else {
            this.data = loginCheckDetailData;
        }
    }

    public static /* synthetic */ LoginCheckDetailResult copy$default(LoginCheckDetailResult loginCheckDetailResult, LoginCheckDetailData loginCheckDetailData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            loginCheckDetailData = loginCheckDetailResult.data;
        }
        return loginCheckDetailResult.copy(loginCheckDetailData);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(LoginCheckDetailResult loginCheckDetailResult, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 0) && loginCheckDetailResult.data == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 0, LoginCheckDetailData$$serializer.INSTANCE, loginCheckDetailResult.data);
    }

    public final LoginCheckDetailData component1() {
        return this.data;
    }

    public final LoginCheckDetailResult copy(LoginCheckDetailData loginCheckDetailData) {
        return new LoginCheckDetailResult(loginCheckDetailData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LoginCheckDetailResult) && C15526s.m79938b(this.data, ((LoginCheckDetailResult) obj).data);
    }

    public final LoginCheckDetailData getData() {
        return this.data;
    }

    public int hashCode() {
        LoginCheckDetailData loginCheckDetailData = this.data;
        if (loginCheckDetailData == null) {
            return 0;
        }
        return loginCheckDetailData.hashCode();
    }

    public String toString() {
        return "LoginCheckDetailResult(data=" + this.data + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<LoginCheckDetailResult> serializer() {
            return LoginCheckDetailResult$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LoginCheckDetailResult() {
        this((LoginCheckDetailData) null, 1, (C15509j) (0 == true ? 1 : 0));
    }

    public LoginCheckDetailResult(LoginCheckDetailData loginCheckDetailData) {
        this.data = loginCheckDetailData;
    }

    public /* synthetic */ LoginCheckDetailResult(LoginCheckDetailData loginCheckDetailData, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : loginCheckDetailData);
    }
}
