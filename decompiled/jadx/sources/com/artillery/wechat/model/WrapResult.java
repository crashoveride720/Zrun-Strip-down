package com.artillery.wechat.model;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16265d2;
import mp.C16287i;
import mp.C16340s2;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC14683j
public final class WrapResult {
    public static final Companion Companion = new Companion(null);
    public final int code;
    public final String data;
    public final String message;
    public final Boolean success;
    public final long timestamp;

    public /* synthetic */ WrapResult(int i10, int i11, Boolean bool, String str, String str2, long j10, C16340s2 c16340s2) {
        if (31 != (i10 & 31)) {
            C16265d2.m82246a(i10, 31, WrapResult$$serializer.INSTANCE.getDescriptor());
        }
        this.code = i11;
        this.success = bool;
        this.data = str;
        this.message = str2;
        this.timestamp = j10;
    }

    public static /* synthetic */ WrapResult copy$default(WrapResult wrapResult, int i10, Boolean bool, String str, String str2, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = wrapResult.code;
        }
        if ((i11 & 2) != 0) {
            bool = wrapResult.success;
        }
        if ((i11 & 4) != 0) {
            str = wrapResult.data;
        }
        if ((i11 & 8) != 0) {
            str2 = wrapResult.message;
        }
        if ((i11 & 16) != 0) {
            j10 = wrapResult.timestamp;
        }
        long j11 = j10;
        return wrapResult.copy(i10, bool, str, str2, j11);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(WrapResult wrapResult, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        interfaceC15833d.mo80932o(interfaceC15559f, 0, wrapResult.code);
        interfaceC15833d.mo80914B(interfaceC15559f, 1, C16287i.f85485a, wrapResult.success);
        C16360x2 c16360x2 = C16360x2.f85588a;
        interfaceC15833d.mo80914B(interfaceC15559f, 2, c16360x2, wrapResult.data);
        interfaceC15833d.mo80914B(interfaceC15559f, 3, c16360x2, wrapResult.message);
        interfaceC15833d.mo80929l(interfaceC15559f, 4, wrapResult.timestamp);
    }

    public final int component1() {
        return this.code;
    }

    public final Boolean component2() {
        return this.success;
    }

    public final String component3() {
        return this.data;
    }

    public final String component4() {
        return this.message;
    }

    public final long component5() {
        return this.timestamp;
    }

    public final WrapResult copy(int i10, Boolean bool, String str, String str2, long j10) {
        return new WrapResult(i10, bool, str, str2, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WrapResult)) {
            return false;
        }
        WrapResult wrapResult = (WrapResult) obj;
        return this.code == wrapResult.code && C15526s.m79938b(this.success, wrapResult.success) && C15526s.m79938b(this.data, wrapResult.data) && C15526s.m79938b(this.message, wrapResult.message) && this.timestamp == wrapResult.timestamp;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.code) * 31;
        Boolean bool = this.success;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.data;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "WrapResult(code=" + this.code + ", success=" + this.success + ", data=" + this.data + ", message=" + this.message + ", timestamp=" + this.timestamp + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<WrapResult> serializer() {
            return WrapResult$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public WrapResult(int i10, Boolean bool, String str, String str2, long j10) {
        this.code = i10;
        this.success = bool;
        this.data = str;
        this.message = str2;
        this.timestamp = j10;
    }
}
