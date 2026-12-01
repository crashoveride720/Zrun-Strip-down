package com.baidu.navisdk.pageframe.store.data;

import android.os.Looper;
import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pageframe.store.data.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5402a {
    /* JADX INFO: renamed from: a */
    public <T> void m25961a(C1014a0<T> c1014a0, T t10) {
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
}
