package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class k23 {

    /* JADX INFO: renamed from: a */
    public final j73 f51096a;

    /* JADX INFO: renamed from: b */
    public final yd1 f51097b;

    /* JADX INFO: renamed from: c */
    public final Executor f51098c;

    /* JADX INFO: renamed from: d */
    public i23 f51099d;

    public k23(j73 j73Var, yd1 yd1Var, Executor executor) {
        this.f51096a = j73Var;
        this.f51097b = yd1Var;
        this.f51098c = executor;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m51591a() {
        InterfaceFutureC16850n interfaceFutureC16850nM51318a;
        i23 i23Var = this.f51099d;
        if (i23Var != null) {
            return jf4.m51318a(i23Var);
        }
        if (((Boolean) l60.f51869a.m53280e()).booleanValue()) {
            ze4 ze4VarM58686C = ze4.m58686C(this.f51097b.mo48457k().m53330e(this.f51096a.mo51124i()));
            h23 h23Var = new h23(this);
            Executor executor = this.f51098c;
            interfaceFutureC16850nM51318a = (ze4) jf4.m51324g((ze4) jf4.m51328k(ze4VarM58686C, h23Var, executor), y92.class, new f23(this), executor);
        } else {
            i23 i23Var2 = new i23(null, m51592b(), null);
            this.f51099d = i23Var2;
            interfaceFutureC16850nM51318a = jf4.m51318a(i23Var2);
        }
        return jf4.m51328k(interfaceFutureC16850nM51318a, new x54() { // from class: com.google.android.gms.internal.ads.j23
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return (i23) obj;
            }
        }, this.f51098c);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ i23 m51593c() {
        return this.f51099d;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m51594d(i23 i23Var) {
        this.f51099d = i23Var;
    }

    @Deprecated
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final t73 m51592b() {
        t53 t53VarMo48458p = this.f51097b.mo48458p();
        return this.f51096a.mo51120a(t53VarMo48458p.f56827d, t53VarMo48458p.f56830g, t53VarMo48458p.f56834k);
    }
}
