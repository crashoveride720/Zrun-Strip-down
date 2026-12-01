package com.baidu.navisdk.context;

import android.content.Context;
import com.baidu.navisdk.util.common.C7263f0;

/* JADX INFO: renamed from: com.baidu.navisdk.context.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4632d extends AbstractC4628a {

    /* JADX INFO: renamed from: a */
    protected AbstractC4628a f22134a;

    public C4632d(AbstractC4628a abstractC4628a) {
        this.f22134a = abstractC4628a;
    }

    @Override // com.baidu.navisdk.context.AbstractC4628a
    /* JADX INFO: renamed from: a */
    public Context mo20774a() {
        AbstractC4628a abstractC4628a = this.f22134a;
        if (abstractC4628a == null) {
            return null;
        }
        return abstractC4628a.mo20774a();
    }

    @Override // com.baidu.navisdk.context.AbstractC4628a
    /* JADX INFO: renamed from: b */
    public C7263f0 mo20775b() {
        AbstractC4628a abstractC4628a = this.f22134a;
        if (abstractC4628a == null) {
            return null;
        }
        return abstractC4628a.mo20775b();
    }

    /* JADX INFO: renamed from: d */
    public void mo19461d() {
        this.f22134a = null;
    }

    @Override // com.baidu.navisdk.context.AbstractC4628a
    /* JADX INFO: renamed from: a */
    public void mo19471a(String... strArr) {
        AbstractC4628a abstractC4628a = this.f22134a;
        if (abstractC4628a == null) {
            return;
        }
        abstractC4628a.mo19471a(strArr);
    }

    @Override // com.baidu.navisdk.context.AbstractC4628a
    /* JADX INFO: renamed from: b */
    public void mo19473b(String... strArr) {
        AbstractC4628a abstractC4628a = this.f22134a;
        if (abstractC4628a == null) {
            return;
        }
        abstractC4628a.mo19473b(strArr);
    }
}
