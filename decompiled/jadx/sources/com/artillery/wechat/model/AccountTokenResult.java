package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class AccountTokenResult {
    public static final Companion Companion = new Companion(null);
    private final String access_token;
    private final int expires_in;
    private final long expires_time;
    private final String refresh_token;
    private final String scope;
    private final String session_key;
    private final String session_secret;

    public /* synthetic */ AccountTokenResult(int i10, String str, int i11, String str2, String str3, String str4, String str5, long j10, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.refresh_token = "";
        } else {
            this.refresh_token = str;
        }
        if ((i10 & 2) == 0) {
            this.expires_in = 0;
        } else {
            this.expires_in = i11;
        }
        if ((i10 & 4) == 0) {
            this.session_key = "";
        } else {
            this.session_key = str2;
        }
        if ((i10 & 8) == 0) {
            this.access_token = "";
        } else {
            this.access_token = str3;
        }
        if ((i10 & 16) == 0) {
            this.scope = "";
        } else {
            this.scope = str4;
        }
        if ((i10 & 32) == 0) {
            this.session_secret = "";
        } else {
            this.session_secret = str5;
        }
        if ((i10 & 64) == 0) {
            this.expires_time = 0L;
        } else {
            this.expires_time = j10;
        }
    }

    public static /* synthetic */ AccountTokenResult copy$default(AccountTokenResult accountTokenResult, String str, int i10, String str2, String str3, String str4, String str5, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = accountTokenResult.refresh_token;
        }
        if ((i11 & 2) != 0) {
            i10 = accountTokenResult.expires_in;
        }
        if ((i11 & 4) != 0) {
            str2 = accountTokenResult.session_key;
        }
        if ((i11 & 8) != 0) {
            str3 = accountTokenResult.access_token;
        }
        if ((i11 & 16) != 0) {
            str4 = accountTokenResult.scope;
        }
        if ((i11 & 32) != 0) {
            str5 = accountTokenResult.session_secret;
        }
        if ((i11 & 64) != 0) {
            j10 = accountTokenResult.expires_time;
        }
        long j11 = j10;
        String str6 = str4;
        String str7 = str5;
        return accountTokenResult.copy(str, i10, str2, str3, str6, str7, j11);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(AccountTokenResult accountTokenResult, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(accountTokenResult.refresh_token, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, accountTokenResult.refresh_token);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || accountTokenResult.expires_in != 0) {
            interfaceC15833d.mo80932o(interfaceC15559f, 1, accountTokenResult.expires_in);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(accountTokenResult.session_key, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 2, accountTokenResult.session_key);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || !C15526s.m79938b(accountTokenResult.access_token, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 3, accountTokenResult.access_token);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || !C15526s.m79938b(accountTokenResult.scope, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 4, accountTokenResult.scope);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 5) || !C15526s.m79938b(accountTokenResult.session_secret, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 5, accountTokenResult.session_secret);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 6) && accountTokenResult.expires_time == 0) {
            return;
        }
        interfaceC15833d.mo80929l(interfaceC15559f, 6, accountTokenResult.expires_time);
    }

    public final String component1() {
        return this.refresh_token;
    }

    public final int component2() {
        return this.expires_in;
    }

    public final String component3() {
        return this.session_key;
    }

    public final String component4() {
        return this.access_token;
    }

    public final String component5() {
        return this.scope;
    }

    public final String component6() {
        return this.session_secret;
    }

    public final long component7() {
        return this.expires_time;
    }

    public final AccountTokenResult copy(String str, int i10, String str2, String str3, String str4, String str5, long j10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new AccountTokenResult(str, i10, str2, str3, str4, str5, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccountTokenResult)) {
            return false;
        }
        AccountTokenResult accountTokenResult = (AccountTokenResult) obj;
        return C15526s.m79938b(this.refresh_token, accountTokenResult.refresh_token) && this.expires_in == accountTokenResult.expires_in && C15526s.m79938b(this.session_key, accountTokenResult.session_key) && C15526s.m79938b(this.access_token, accountTokenResult.access_token) && C15526s.m79938b(this.scope, accountTokenResult.scope) && C15526s.m79938b(this.session_secret, accountTokenResult.session_secret) && this.expires_time == accountTokenResult.expires_time;
    }

    public final String getAccess_token() {
        return this.access_token;
    }

    public final int getExpires_in() {
        return this.expires_in;
    }

    public final long getExpires_time() {
        return this.expires_time;
    }

    public final String getRefresh_token() {
        return this.refresh_token;
    }

    public final String getScope() {
        return this.scope;
    }

    public final String getSession_key() {
        return this.session_key;
    }

    public final String getSession_secret() {
        return this.session_secret;
    }

    public int hashCode() {
        return (((((((((((this.refresh_token.hashCode() * 31) + Integer.hashCode(this.expires_in)) * 31) + this.session_key.hashCode()) * 31) + this.access_token.hashCode()) * 31) + this.scope.hashCode()) * 31) + this.session_secret.hashCode()) * 31) + Long.hashCode(this.expires_time);
    }

    public String toString() {
        return "AccountTokenResult(refresh_token=" + this.refresh_token + ", expires_in=" + this.expires_in + ", session_key=" + this.session_key + ", access_token=" + this.access_token + ", scope=" + this.scope + ", session_secret=" + this.session_secret + ", expires_time=" + this.expires_time + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<AccountTokenResult> serializer() {
            return AccountTokenResult$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public AccountTokenResult() {
        this((String) null, 0, (String) null, (String) null, (String) null, (String) null, 0L, 127, (C15509j) null);
    }

    public AccountTokenResult(String str, int i10, String str2, String str3, String str4, String str5, long j10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.refresh_token = str;
        this.expires_in = i10;
        this.session_key = str2;
        this.access_token = str3;
        this.scope = str4;
        this.session_secret = str5;
        this.expires_time = j10;
    }

    public /* synthetic */ AccountTokenResult(String str, int i10, String str2, String str3, String str4, String str5, long j10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? "" : str3, (i11 & 16) != 0 ? "" : str4, (i11 & 32) != 0 ? "" : str5, (i11 & 64) != 0 ? 0L : j10);
    }
}
