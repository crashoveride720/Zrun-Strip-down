package com.baidu.navisdk.behavrules.condition;

import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.condition.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4472f extends AbstractC4467a implements InterfaceC4479m {

    /* JADX INFO: renamed from: c */
    private boolean f21576c;

    public AbstractC4472f(InterfaceC4501c interfaceC4501c) {
        super(interfaceC4501c);
        this.f21576c = false;
    }

    @Override // com.baidu.navisdk.behavrules.life.InterfaceC4498a
    /* JADX INFO: renamed from: a */
    public void mo19788a() {
        if (this.f21576c) {
            mo19779p();
            this.f21576c = false;
        }
    }

    @Override // com.baidu.navisdk.behavrules.life.InterfaceC4498a
    /* JADX INFO: renamed from: c */
    public void mo19789c() {
        if (this.f21576c) {
            return;
        }
        mo19778o();
        this.f21576c = true;
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo19778o();

    /* JADX INFO: renamed from: p */
    public abstract void mo19779p();
}
