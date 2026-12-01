package com.iflytek.sparkchain.core;

/* JADX INFO: renamed from: com.iflytek.sparkchain.core.a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10773a implements AiData {
    protected AiDataHolder<?, ?> holder;

    public void ref(AiDataHolder<?, ?> aiDataHolder) {
        this.holder = aiDataHolder;
    }

    @Override // com.iflytek.sparkchain.core.AiData
    public void syncCtrl(int i10) {
        this.holder.syncCtrl(i10);
    }

    @Override // com.iflytek.sparkchain.core.AiData
    public void syncDesc(int i10) {
        this.holder.syncDesc(i10);
    }
}
