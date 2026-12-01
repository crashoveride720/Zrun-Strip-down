package com.kongzue.dialogx.interfaces;

import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1051r;
import androidx.lifecycle.LifecycleOwner;
import com.kongzue.dialogx.interfaces.BaseDialog;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DialogLifecycleCallback<T extends BaseDialog> implements LifecycleOwner {
    private final C1051r registry = new C1051r(this);

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC1035j getLifecycle() {
        return this.registry;
    }

    public void onDismiss(T t10) {
        try {
            AbstractC1035j.b bVarMo5294b = this.registry.mo5294b();
            AbstractC1035j.b bVar = AbstractC1035j.b.DESTROYED;
            if (bVarMo5294b != bVar) {
                this.registry.m5342n(bVar);
            }
        } catch (Exception unused) {
        }
    }

    public void onShow(T t10) {
        try {
            AbstractC1035j.b bVarMo5294b = this.registry.mo5294b();
            AbstractC1035j.b bVar = AbstractC1035j.b.CREATED;
            if (bVarMo5294b != bVar) {
                this.registry.m5342n(bVar);
            }
        } catch (Exception unused) {
        }
    }
}
