package com.baidu.navisdk.p159ui.routeguide.asr.instruction;

import com.baidu.navisdk.asr.AbstractC4334a;
import com.baidu.navisdk.pronavi.data.p138vm.C5568o;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6742a extends AbstractC4334a {

    /* JADX INFO: renamed from: a */
    private WeakReference<C5978b> f31932a;

    public AbstractC6742a(C5978b c5978b) {
        this.f31932a = new WeakReference<>(c5978b);
    }

    /* JADX INFO: renamed from: a */
    public C5978b m33935a() {
        return this.f31932a.get();
    }

    /* JADX INFO: renamed from: b */
    public boolean m33936b() {
        C5568o c5568o;
        C5978b c5978b = this.f31932a.get();
        return (c5978b == null || (c5568o = (C5568o) c5978b.mo25969c(C5568o.class)) == null || !c5568o.m27128f()) ? false : true;
    }
}
