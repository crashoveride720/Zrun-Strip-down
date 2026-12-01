package com.baidu.navisdk.pageframe.store.data;

import android.os.Looper;
import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.uiframe.framework.C7246a;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pageframe.store.data.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5404c<T extends C7246a> extends AbstractC1062w0 {

    /* JADX INFO: renamed from: a */
    private T f26386a;

    /* JADX INFO: renamed from: a */
    public final <T> void m25964a(C1014a0<T> c1014a0, T t10) {
        if (c1014a0 != null) {
            if (C15526s.m79938b(Looper.getMainLooper(), Looper.myLooper())) {
                c1014a0.setValue(t10);
                return;
            } else {
                c1014a0.postValue(t10);
                return;
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(getClass().getSimpleName(), "notifyDataChange liveData == null: " + t10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo25966b() {
    }

    /* JADX INFO: renamed from: c */
    public void mo25967c() {
        this.f26386a = null;
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        super.onCleared();
        mo25967c();
    }

    /* JADX INFO: renamed from: a */
    public void mo25965a(T t10) {
        this.f26386a = t10;
    }

    /* JADX INFO: renamed from: a */
    public final T m25963a() {
        return this.f26386a;
    }
}
