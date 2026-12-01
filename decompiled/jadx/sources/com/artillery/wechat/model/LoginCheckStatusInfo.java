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
final class LoginCheckStatusInfo {
    public static final Companion Companion = new Companion(null);
    private final Integer status;

    public /* synthetic */ LoginCheckStatusInfo(int i10, Integer num, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.status = null;
        } else {
            this.status = num;
        }
    }

    public static /* synthetic */ LoginCheckStatusInfo copy$default(LoginCheckStatusInfo loginCheckStatusInfo, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = loginCheckStatusInfo.status;
        }
        return loginCheckStatusInfo.copy(num);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(LoginCheckStatusInfo loginCheckStatusInfo, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 0) && loginCheckStatusInfo.status == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 0, C16354w0.f85579a, loginCheckStatusInfo.status);
    }

    public final Integer component1() {
        return this.status;
    }

    public final LoginCheckStatusInfo copy(Integer num) {
        return new LoginCheckStatusInfo(num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LoginCheckStatusInfo) && C15526s.m79938b(this.status, ((LoginCheckStatusInfo) obj).status);
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        Integer num = this.status;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        return "LoginCheckStatusInfo(status=" + this.status + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<LoginCheckStatusInfo> serializer() {
            return LoginCheckStatusInfo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LoginCheckStatusInfo() {
        this((Integer) null, 1, (C15509j) (0 == true ? 1 : 0));
    }

    public LoginCheckStatusInfo(Integer num) {
        this.status = num;
    }

    public /* synthetic */ LoginCheckStatusInfo(Integer num, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : num);
    }
}
