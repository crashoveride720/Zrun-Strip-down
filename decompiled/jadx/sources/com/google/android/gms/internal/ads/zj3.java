package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;
import com.qix.library.command.CommandCode;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class zj3 extends uj3 {

    /* JADX INFO: renamed from: a */
    public String f61108a;

    /* JADX INFO: renamed from: b */
    public boolean f61109b;

    /* JADX INFO: renamed from: c */
    public boolean f61110c;

    /* JADX INFO: renamed from: d */
    public long f61111d;

    /* JADX INFO: renamed from: e */
    public long f61112e;

    /* JADX INFO: renamed from: f */
    public byte f61113f;

    @Override // com.google.android.gms.internal.ads.uj3
    /* JADX INFO: renamed from: a */
    public final uj3 mo56605a(String str) {
        if (str != null) {
            this.f61108a = str;
            return this;
        }
        C3582i.m15514a("Null clientVersion");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.uj3
    /* JADX INFO: renamed from: b */
    public final uj3 mo56606b(boolean z10) {
        this.f61109b = z10;
        this.f61113f = (byte) (this.f61113f | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.uj3
    /* JADX INFO: renamed from: c */
    public final uj3 mo56607c(boolean z10) {
        this.f61110c = true;
        this.f61113f = (byte) (this.f61113f | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.uj3
    /* JADX INFO: renamed from: d */
    public final uj3 mo56608d(boolean z10) {
        this.f61113f = (byte) (this.f61113f | 4);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.uj3
    /* JADX INFO: renamed from: e */
    public final uj3 mo56609e(long j10) {
        this.f61111d = 100L;
        this.f61113f = (byte) (this.f61113f | 8);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.uj3
    /* JADX INFO: renamed from: f */
    public final uj3 mo56610f(boolean z10) {
        this.f61113f = (byte) (this.f61113f | 16);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.uj3
    /* JADX INFO: renamed from: g */
    public final uj3 mo56611g(long j10) {
        this.f61112e = 300L;
        this.f61113f = (byte) (this.f61113f | CommandCode.COMMAND_SET_REAL_SYNCH);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.uj3
    /* JADX INFO: renamed from: h */
    public final vj3 mo56612h() {
        String str;
        if (this.f61113f == 63 && (str = this.f61108a) != null) {
            return new ak3(str, this.f61109b, this.f61110c, false, this.f61111d, false, this.f61112e, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f61108a == null) {
            sb2.append(" clientVersion");
        }
        if ((this.f61113f & 1) == 0) {
            sb2.append(" shouldGetAdvertisingId");
        }
        if ((this.f61113f & 2) == 0) {
            sb2.append(" isGooglePlayServicesAvailable");
        }
        if ((this.f61113f & 4) == 0) {
            sb2.append(" enableQuerySignalsTimeout");
        }
        if ((this.f61113f & 8) == 0) {
            sb2.append(" querySignalsTimeoutMs");
        }
        if ((this.f61113f & 16) == 0) {
            sb2.append(" enableQuerySignalsCache");
        }
        if ((this.f61113f & CommandCode.COMMAND_SET_REAL_SYNCH) == 0) {
            sb2.append(" querySignalsCacheTtlSeconds");
        }
        C18248r0.m88772a("Missing required properties:".concat(sb2.toString()));
        return null;
    }
}
