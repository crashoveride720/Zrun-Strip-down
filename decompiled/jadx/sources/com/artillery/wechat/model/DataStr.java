package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class DataStr {
    public static final Companion Companion = new Companion(null);
    private final String string;

    public /* synthetic */ DataStr(int i10, String str, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.string = null;
        } else {
            this.string = str;
        }
    }

    public static /* synthetic */ DataStr copy$default(DataStr dataStr, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dataStr.string;
        }
        return dataStr.copy(str);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(DataStr dataStr, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 0) && dataStr.string == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, dataStr.string);
    }

    public final String component1() {
        return this.string;
    }

    public final DataStr copy(String str) {
        return new DataStr(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DataStr) && C15526s.m79938b(this.string, ((DataStr) obj).string);
    }

    public final String getString() {
        return this.string;
    }

    public int hashCode() {
        String str = this.string;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String orEmpty() {
        return this.string;
    }

    public String toString() {
        return "DataStr(string=" + this.string + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<DataStr> serializer() {
            return DataStr$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DataStr() {
        this((String) null, 1, (C15509j) (0 == true ? 1 : 0));
    }

    public DataStr(String str) {
        this.string = str;
    }

    public /* synthetic */ DataStr(String str, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str);
    }
}
