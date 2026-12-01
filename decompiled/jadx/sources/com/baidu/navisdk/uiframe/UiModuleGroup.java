package com.baidu.navisdk.uiframe;

import android.content.Intent;
import android.view.View;
import androidx.lifecycle.AbstractC1035j;
import com.baidu.navisdk.uiframe.framework.C7246a;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class UiModuleGroup<C extends C7246a> extends UiModule<C> {

    /* JADX INFO: renamed from: q */
    protected final Map<String, UiModule<C>> f34652q;

    public UiModuleGroup(C c10, View view) {
        super(c10);
        this.f34652q = new LinkedHashMap();
        this.f34646k = view;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo30873a(int i10, int i11, Intent intent) {
        for (UiModule<C> uiModule : this.f34652q.values()) {
            if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                uiModule.mo30873a(i10, i11, intent);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public <M extends UiModule<C>> M m37921c(String str) {
        return this.f34652q.get(str);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        this.f34652q.clear();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: t */
    public boolean mo30203t() {
        for (UiModule<C> uiModule : this.f34652q.values()) {
            if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED) && uiModule.mo30203t()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public Map<String, UiModule<C>> m37922w() {
        return this.f34652q;
    }

    public UiModuleGroup(C c10) {
        this(c10, null);
    }

    /* JADX INFO: renamed from: a */
    public void m37920a(UiModule<C> uiModule) {
        if (uiModule == null) {
            return;
        }
        this.f34652q.put(uiModule.mo19430m(), uiModule);
    }
}
