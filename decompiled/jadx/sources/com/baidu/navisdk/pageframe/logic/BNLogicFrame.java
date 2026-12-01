package com.baidu.navisdk.pageframe.logic;

import com.baidu.navisdk.logicframe.LogicFrame;
import com.baidu.navisdk.pageframe.logic.C5397a;
import com.baidu.navisdk.pageframe.store.data.C5403b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BNLogicFrame<C extends C5397a> extends LogicFrame<C> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNLogicFrame(C c10) {
        super(c10);
        c10.getClass();
        mo19468t();
        mo19469u();
    }

    /* JADX INFO: renamed from: a */
    public final <T extends C5403b> T m25950a(Class<T> cls) {
        cls.getClass();
        return (T) m21129l().m25951b(cls);
    }

    /* JADX INFO: renamed from: t */
    public abstract void mo19468t();

    /* JADX INFO: renamed from: u */
    public abstract void mo19469u();
}
