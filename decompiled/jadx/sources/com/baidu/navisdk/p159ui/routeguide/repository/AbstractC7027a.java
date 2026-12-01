package com.baidu.navisdk.p159ui.routeguide.repository;

import android.os.Looper;
import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.repository.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7027a {
    /* JADX INFO: renamed from: a */
    public <T> void m37435a(C1014a0<T> c1014a0, T t10) {
        if (c1014a0 != null) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                c1014a0.setValue(t10);
                return;
            } else {
                c1014a0.postValue(t10);
                return;
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBaseRepository", "notifyDataChange liveData == null: " + t10);
        }
    }
}
