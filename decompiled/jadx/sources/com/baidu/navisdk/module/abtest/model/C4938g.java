package com.baidu.navisdk.module.abtest.model;

import android.os.Bundle;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4672a;
import com.baidu.navisdk.module.statistics.abtest.AbstractC5337a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.model.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4938g extends AbstractC4942k {
    public C4938g(AbstractC5337a abstractC5337a) {
        Bundle bundleMo21132f;
        super(abstractC5337a);
        if (abstractC5337a == null || (bundleMo21132f = abstractC5337a.mo21132f(13)) == null || !bundleMo21132f.containsKey("plan")) {
            return;
        }
        m22621a(bundleMo21132f);
    }

    /* JADX INFO: renamed from: s */
    public static C4938g m22601s() {
        InterfaceC4672a interfaceC4672aM21148a = C4678c.m21147p().m21148a();
        if (interfaceC4672aM21148a == null) {
            return null;
        }
        return (C4938g) interfaceC4672aM21148a.mo21133h(13);
    }

    /* JADX INFO: renamed from: a */
    public void m22604a(int i10, long j10) {
        m22622a(String.format("l%dt", Integer.valueOf(i10)), Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: b */
    public void m22606b(int i10, long j10) {
        m22622a(String.format("l%dcpu", Integer.valueOf(i10)), Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: c */
    public void m22609c(boolean z10) {
        m22622a("pc", Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: d */
    public void m22610d(int i10) {
        m22622a("hhl", Integer.valueOf(i10));
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "ABHeatMonitorData";
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: n */
    public int mo22592n() {
        return 13;
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: r */
    public void mo22594r() {
        super.mo22594r();
        AbstractC5337a abstractC5337a = this.f23696j;
        if (abstractC5337a != null) {
            m22621a(abstractC5337a.mo21132f(13));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22602a(float f10) {
        m22622a("bph", Float.valueOf(f10));
    }

    /* JADX INFO: renamed from: b */
    public void m22607b(long j10) {
        m22622a("real_time", Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: a */
    public void m22605a(long j10) {
        m22622a("real_dis", Long.valueOf(j10));
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: b */
    public void mo22591b(Bundle bundle) {
    }

    /* JADX INFO: renamed from: a */
    public void m22603a(int i10, float f10) {
        m22622a(String.format("l%dtp", Integer.valueOf(i10)), Float.valueOf(f10));
    }

    /* JADX INFO: renamed from: b */
    public void m22608b(String str) {
        m22624e("dynamic", str);
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k, com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        super.mo20600b(i10);
    }
}
