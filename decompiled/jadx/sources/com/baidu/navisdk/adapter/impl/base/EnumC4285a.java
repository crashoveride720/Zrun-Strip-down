package com.baidu.navisdk.adapter.impl.base;

import android.os.Bundle;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.base.a */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC4285a {
    INSTANCE;


    /* JADX INFO: renamed from: a */
    private a f21075a;

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.base.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo18869a(int i10, int i11, int i12, Bundle bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m18867a(int i10, int i11, int i12, Bundle bundle) {
        a aVar = this.f21075a;
        if (aVar != null) {
            aVar.mo18869a(i10, i11, i12, bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18868a(a aVar) {
        this.f21075a = aVar;
    }
}
