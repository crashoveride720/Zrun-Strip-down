package com.baidu.navisdk.util.statistic;

import android.os.Bundle;
import com.baidu.navisdk.comapi.statistics.AbstractC4593d;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.module.statistics.InterfaceC5338b;
import com.baidu.navisdk.util.statistic.datacheck.C7391a;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.p */
/* JADX INFO: loaded from: classes3.dex */
public class C7403p extends AbstractC4595f implements InterfaceC5338b {

    /* JADX INFO: renamed from: n */
    private static final String f35477n = "p";

    /* JADX INFO: renamed from: o */
    private static C7403p f35478o;

    /* JADX INFO: renamed from: j */
    private String f35479j;

    /* JADX INFO: renamed from: k */
    private boolean f35480k;

    /* JADX INFO: renamed from: l */
    private long f35481l;

    /* JADX INFO: renamed from: m */
    private Bundle f35482m;

    private C7403p(AbstractC4593d abstractC4593d) {
        super(abstractC4593d);
        this.f35482m = new Bundle();
    }

    /* JADX INFO: renamed from: n */
    public static synchronized C7403p m39021n() {
        try {
            if (f35478o == null) {
                f35478o = new C7403p(C4591b.m20535f());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f35478o;
    }

    /* JADX INFO: renamed from: a */
    public void m39022a(long j10) {
        this.f35481l = j10;
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        m20605c("sea_type", this.f35479j);
        this.f35482m.putString("sea_type", this.f35479j);
        m20605c("re_time", Long.toString(this.f35481l));
        this.f35482m.putLong("re_time", this.f35481l);
        m20605c("sea_ret", this.f35480k ? "1" : "0");
        this.f35482m.putInt("sea_ret", this.f35480k ? 1 : 0);
        C7391a.m38971a().m38972a(this);
        super.mo20600b(i10);
    }

    /* JADX INFO: renamed from: c */
    public void m39024c(boolean z10) {
        this.f35480k = z10;
    }

    /* JADX INFO: renamed from: d */
    public void m39025d(int i10) {
        if (i10 == 1) {
            this.f35479j = "1";
            return;
        }
        if (i10 == 2) {
            this.f35479j = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        } else if (i10 == 3) {
            this.f35479j = "3";
        } else {
            if (i10 != 4) {
                return;
            }
            this.f35479j = "4";
        }
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return f35477n;
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return "50001";
    }

    /* JADX INFO: renamed from: d */
    public void m39026d(boolean z10) {
        this.f35480k = z10;
    }

    /* JADX INFO: renamed from: b */
    public void m39023b(String str) {
        this.f35479j = str;
    }
}
