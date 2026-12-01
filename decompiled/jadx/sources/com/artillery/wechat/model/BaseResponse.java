package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16354w0;
import np.AbstractC16597j;
import np.C16608s;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class BaseResponse {
    public static final Companion Companion = new Companion(null);
    private final AbstractC16597j errMsg;
    private final Integer ret;

    public /* synthetic */ BaseResponse(int i10, Integer num, AbstractC16597j abstractC16597j, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.ret = null;
        } else {
            this.ret = num;
        }
        if ((i10 & 2) == 0) {
            this.errMsg = null;
        } else {
            this.errMsg = abstractC16597j;
        }
    }

    public static /* synthetic */ BaseResponse copy$default(BaseResponse baseResponse, Integer num, AbstractC16597j abstractC16597j, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = baseResponse.ret;
        }
        if ((i10 & 2) != 0) {
            abstractC16597j = baseResponse.errMsg;
        }
        return baseResponse.copy(num, abstractC16597j);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(BaseResponse baseResponse, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || baseResponse.ret != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16354w0.f85579a, baseResponse.ret);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 1) && baseResponse.errMsg == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 1, C16608s.f86354a, baseResponse.errMsg);
    }

    public final Integer component1() {
        return this.ret;
    }

    public final AbstractC16597j component2() {
        return this.errMsg;
    }

    public final BaseResponse copy(Integer num, AbstractC16597j abstractC16597j) {
        return new BaseResponse(num, abstractC16597j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseResponse)) {
            return false;
        }
        BaseResponse baseResponse = (BaseResponse) obj;
        return C15526s.m79938b(this.ret, baseResponse.ret) && C15526s.m79938b(this.errMsg, baseResponse.errMsg);
    }

    public final AbstractC16597j getErrMsg() {
        return this.errMsg;
    }

    public final Integer getRet() {
        return this.ret;
    }

    public int hashCode() {
        Integer num = this.ret;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        AbstractC16597j abstractC16597j = this.errMsg;
        return iHashCode + (abstractC16597j != null ? abstractC16597j.hashCode() : 0);
    }

    public String toString() {
        return "BaseResponse(ret=" + this.ret + ", errMsg=" + this.errMsg + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<BaseResponse> serializer() {
            return BaseResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseResponse() {
        this((Integer) null, (AbstractC16597j) (0 == true ? 1 : 0), 3, (C15509j) (0 == true ? 1 : 0));
    }

    public BaseResponse(Integer num, AbstractC16597j abstractC16597j) {
        this.ret = num;
        this.errMsg = abstractC16597j;
    }

    public /* synthetic */ BaseResponse(Integer num, AbstractC16597j abstractC16597j, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : abstractC16597j);
    }
}
