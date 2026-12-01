package com.baidu.navisdk.pronavi.mapshow.strategy;

import com.baidu.navisdk.pronavi.mapshow.p148i.InterfaceC5884a;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.mapshow.strategy.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5886a implements InterfaceC5884a {

    /* JADX INFO: renamed from: a */
    private int f28027a;

    /* JADX INFO: renamed from: b */
    private int f28028b;

    public AbstractC5886a(int i10, int i11) {
        this.f28027a = i10;
        this.f28028b = i11;
    }

    @Override // com.baidu.navisdk.pronavi.mapshow.p148i.InterfaceC5884a
    /* JADX INFO: renamed from: a */
    public void mo28626a(int i10, int i11) {
        this.f28027a = i10;
        this.f28028b = i11;
    }

    /* JADX INFO: renamed from: b */
    public final int m28627b() {
        return this.f28028b;
    }

    /* JADX INFO: renamed from: c */
    public final int m28628c() {
        return this.f28027a;
    }
}
