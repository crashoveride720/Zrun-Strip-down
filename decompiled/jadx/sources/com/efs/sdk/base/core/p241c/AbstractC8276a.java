package com.efs.sdk.base.core.p241c;

import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p241c.p242a.AbstractC8277a;
import com.efs.sdk.base.core.util.Log;

/* JADX INFO: renamed from: com.efs.sdk.base.core.c.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8276a {

    /* JADX INFO: renamed from: a */
    private AbstractC8277a f40106a;

    /* JADX INFO: renamed from: a */
    public abstract AbstractC8277a mo43945a();

    /* JADX INFO: renamed from: a */
    public final void m43946a(LogDto logDto) {
        try {
            if (this.f40106a == null) {
                synchronized (this) {
                    try {
                        if (this.f40106a == null) {
                            AbstractC8277a abstractC8277aMo43945a = mo43945a();
                            this.f40106a = abstractC8277aMo43945a;
                            if (abstractC8277aMo43945a == null) {
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.f40106a.mo43947a(logDto);
        } catch (Throwable th3) {
            Log.m44026e("efs.processor", "log handle error", th3);
        }
    }
}
