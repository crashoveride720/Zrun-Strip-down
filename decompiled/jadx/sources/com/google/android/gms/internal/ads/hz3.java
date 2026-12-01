package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class hz3 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8787am f49542a;

    /* JADX INFO: renamed from: b */
    public final long f49543b;

    /* JADX INFO: renamed from: c */
    public final long f49544c;

    /* JADX INFO: renamed from: d */
    public final String f49545d;

    public hz3(InterfaceC8787am interfaceC8787am, long j10, long j11, String str) {
        this.f49542a = interfaceC8787am;
        this.f49543b = j10;
        this.f49544c = j11;
        this.f49545d = str;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ hz3 m50498a(InterfaceC8787am interfaceC8787am, byte[] bArr, boolean z10) throws C9680yl, C8861cm {
        interfaceC8787am.mo46345k();
        interfaceC8787am.mo46342a(bArr);
        List list = (List) interfaceC8787am.mo46344c(Optional.empty());
        long jLongValue = ((Long) list.get(0)).longValue();
        long jLongValue2 = ((Long) list.get(1)).longValue();
        long jLongValue3 = ((Long) list.get(2)).longValue();
        interfaceC8787am.mo46343b(jLongValue, Optional.empty());
        String strM53070a = mq3.m53070a(C8899dm.m48274a(), false);
        int length = strM53070a.length();
        String str = true != z10 ? "" : "-s";
        StringBuilder sb2 = new StringBuilder(length + 12 + str.length());
        sb2.append("3.960507516.");
        sb2.append(strM53070a);
        sb2.append(str);
        return new hz3(interfaceC8787am, jLongValue2, jLongValue3, sb2.toString());
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String m50499b(Map map) {
        return mq3.m53070a((byte[]) this.f49542a.mo46343b(this.f49543b, Optional.of(map)), true);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m50500c(Map map) throws C9680yl, C8861cm {
        this.f49542a.mo46343b(this.f49544c, Optional.of(map));
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String m50501d() {
        return this.f49545d;
    }
}
