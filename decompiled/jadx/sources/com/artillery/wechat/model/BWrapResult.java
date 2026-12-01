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
public final class BWrapResult {
    public static final Companion Companion = new Companion(null);
    private final Integer Code;
    private final String Message;
    private final Boolean Success;

    public /* synthetic */ BWrapResult(int i10, Integer num, Boolean bool, String str, C16340s2 c16340s2) {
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
    }

    public static /* synthetic */ BWrapResult copy$default(BWrapResult bWrapResult, Integer num, Boolean bool, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = bWrapResult.Code;
        }
        if ((i10 & 2) != 0) {
            bool = bWrapResult.Success;
        }
        if ((i10 & 4) != 0) {
            str = bWrapResult.Message;
        }
        return bWrapResult.copy(num, bool, str);
    }

    public static /* synthetic */ boolean isSucceed$default(BWrapResult bWrapResult, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return bWrapResult.isSucceed(i10);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(BWrapResult bWrapResult, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || bWrapResult.Code != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16354w0.f85579a, bWrapResult.Code);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || bWrapResult.Success != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16287i.f85485a, bWrapResult.Success);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 2) && bWrapResult.Message == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, bWrapResult.Message);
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

    public final BWrapResult copy(Integer num, Boolean bool, String str) {
        return new BWrapResult(num, bool, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BWrapResult)) {
            return false;
        }
        BWrapResult bWrapResult = (BWrapResult) obj;
        return C15526s.m79938b(this.Code, bWrapResult.Code) && C15526s.m79938b(this.Success, bWrapResult.Success) && C15526s.m79938b(this.Message, bWrapResult.Message);
    }

    public final Integer getCode() {
        return this.Code;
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
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final boolean isSucceed(int i10) {
        Integer num = this.Code;
        return num != null && num.intValue() == i10;
    }

    public String toString() {
        return "BWrapResult(Code=" + this.Code + ", Success=" + this.Success + ", Message=" + this.Message + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<BWrapResult> serializer() {
            return BWrapResult$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public BWrapResult() {
        this((Integer) null, (Boolean) null, (String) null, 7, (C15509j) null);
    }

    public BWrapResult(Integer num, Boolean bool, String str) {
        this.Code = num;
        this.Success = bool;
        this.Message = str;
    }

    public /* synthetic */ BWrapResult(Integer num, Boolean bool, String str, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : str);
    }
}
