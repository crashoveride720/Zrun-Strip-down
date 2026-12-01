package com.artillery.wechat.model;

import androidx.annotation.Keep;
import com.artillery.wechat.helper.AbstractC2769b;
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
public final class CheckOnlineResult {
    public static final Companion Companion = new Companion(null);
    private final Boolean data;
    private final CheckOnlineLoginInfo loginInfo;
    private final String msg;
    private final Integer ret;

    public /* synthetic */ CheckOnlineResult(int i10, Integer num, String str, Boolean bool, CheckOnlineLoginInfo checkOnlineLoginInfo, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.ret = null;
        } else {
            this.ret = num;
        }
        if ((i10 & 2) == 0) {
            this.msg = null;
        } else {
            this.msg = str;
        }
        if ((i10 & 4) == 0) {
            this.data = null;
        } else {
            this.data = bool;
        }
        if ((i10 & 8) == 0) {
            this.loginInfo = null;
        } else {
            this.loginInfo = checkOnlineLoginInfo;
        }
    }

    public static /* synthetic */ CheckOnlineResult copy$default(CheckOnlineResult checkOnlineResult, Integer num, String str, Boolean bool, CheckOnlineLoginInfo checkOnlineLoginInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = checkOnlineResult.ret;
        }
        if ((i10 & 2) != 0) {
            str = checkOnlineResult.msg;
        }
        if ((i10 & 4) != 0) {
            bool = checkOnlineResult.data;
        }
        if ((i10 & 8) != 0) {
            checkOnlineLoginInfo = checkOnlineResult.loginInfo;
        }
        return checkOnlineResult.copy(num, str, bool, checkOnlineLoginInfo);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(CheckOnlineResult checkOnlineResult, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || checkOnlineResult.ret != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16354w0.f85579a, checkOnlineResult.ret);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || checkOnlineResult.msg != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, checkOnlineResult.msg);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || checkOnlineResult.data != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16287i.f85485a, checkOnlineResult.data);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && checkOnlineResult.loginInfo == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 3, CheckOnlineLoginInfo$$serializer.INSTANCE, checkOnlineResult.loginInfo);
    }

    public final Integer component1() {
        return this.ret;
    }

    public final String component2() {
        return this.msg;
    }

    public final Boolean component3() {
        return this.data;
    }

    public final CheckOnlineLoginInfo component4() {
        return this.loginInfo;
    }

    public final CheckOnlineResult copy(Integer num, String str, Boolean bool, CheckOnlineLoginInfo checkOnlineLoginInfo) {
        return new CheckOnlineResult(num, str, bool, checkOnlineLoginInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckOnlineResult)) {
            return false;
        }
        CheckOnlineResult checkOnlineResult = (CheckOnlineResult) obj;
        return C15526s.m79938b(this.ret, checkOnlineResult.ret) && C15526s.m79938b(this.msg, checkOnlineResult.msg) && C15526s.m79938b(this.data, checkOnlineResult.data) && C15526s.m79938b(this.loginInfo, checkOnlineResult.loginInfo);
    }

    public final Boolean getData() {
        return this.data;
    }

    public final CheckOnlineLoginInfo getLoginInfo() {
        return this.loginInfo;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Integer getRet() {
        return this.ret;
    }

    public int hashCode() {
        Integer num = this.ret;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.msg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.data;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        CheckOnlineLoginInfo checkOnlineLoginInfo = this.loginInfo;
        return iHashCode3 + (checkOnlineLoginInfo != null ? checkOnlineLoginInfo.hashCode() : 0);
    }

    public final boolean isOnline() {
        return C15526s.m79938b(onlineState(), Boolean.TRUE);
    }

    public final Boolean onlineState() {
        if (AbstractC2769b.m12019a(this.msg)) {
            return Boolean.FALSE;
        }
        Integer num = this.ret;
        if (num != null && num.intValue() == 200) {
            return this.data;
        }
        return null;
    }

    public String toString() {
        return "CheckOnlineResult(ret=" + this.ret + ", msg=" + this.msg + ", data=" + this.data + ", loginInfo=" + this.loginInfo + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<CheckOnlineResult> serializer() {
            return CheckOnlineResult$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public CheckOnlineResult() {
        this((Integer) null, (String) null, (Boolean) null, (CheckOnlineLoginInfo) null, 15, (C15509j) null);
    }

    public CheckOnlineResult(Integer num, String str, Boolean bool, CheckOnlineLoginInfo checkOnlineLoginInfo) {
        this.ret = num;
        this.msg = str;
        this.data = bool;
        this.loginInfo = checkOnlineLoginInfo;
    }

    public /* synthetic */ CheckOnlineResult(Integer num, String str, Boolean bool, CheckOnlineLoginInfo checkOnlineLoginInfo, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : bool, (i10 & 8) != 0 ? null : checkOnlineLoginInfo);
    }
}
