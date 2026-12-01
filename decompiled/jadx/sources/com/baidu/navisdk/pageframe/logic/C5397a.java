package com.baidu.navisdk.pageframe.logic;

import android.app.Activity;
import com.baidu.navisdk.framework.data.C4668a;
import com.baidu.navisdk.logicframe.C4861b;
import com.baidu.navisdk.pageframe.store.C5399b;
import com.baidu.navisdk.pageframe.store.data.C5403b;

/* JADX INFO: renamed from: com.baidu.navisdk.pageframe.logic.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5397a extends C4861b {

    /* JADX INFO: renamed from: g */
    private final C5399b f26382g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5397a(Activity activity, String str, C4668a c4668a, C5399b c5399b) {
        super(activity, str, c4668a);
        activity.getClass();
        str.getClass();
        c4668a.getClass();
        c5399b.getClass();
        this.f26382g = c5399b;
    }

    /* JADX INFO: renamed from: b */
    public final <T extends C5403b> T m25951b(Class<T> cls) {
        cls.getClass();
        return (T) this.f26382g.mo25952a((Class) cls);
    }
}
