package com.baidu.navisdk.pageframe.store;

import com.baidu.navisdk.pageframe.p135ui.C5407a;
import com.baidu.navisdk.pageframe.store.data.C5404c;

/* JADX INFO: renamed from: com.baidu.navisdk.pageframe.store.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5400c extends AbstractC5398a<C5407a> {
    @Override // com.baidu.navisdk.pageframe.store.AbstractC5398a
    /* JADX INFO: renamed from: b */
    public void mo25956b(Class<?> cls) {
        cls.getClass();
        if (C5404c.class.isAssignableFrom(cls)) {
            return;
        }
        C5401d.m25960a(cls.getCanonicalName(), " must RGViewBaseVM subclass");
    }
}
