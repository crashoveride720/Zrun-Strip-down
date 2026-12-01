package androidx.work.impl;

import android.content.Context;
import androidx.room.AbstractC1189c0;
import androidx.room.C1226v;
import java.util.concurrent.Executor;
import p362h6.InterfaceC14156b;
import p362h6.InterfaceC14159e;
import p362h6.InterfaceC14162h;
import p362h6.InterfaceC14165k;
import p362h6.InterfaceC14168n;
import p362h6.InterfaceC14171q;
import p362h6.InterfaceC14174t;
import p474m5.InterfaceC15907c;
import p474m5.InterfaceC15908d;
import p489n5.C16394j;
import p774z5.C21080h;

/* JADX INFO: loaded from: classes.dex */
public abstract class WorkDatabase extends AbstractC1189c0 {

    /* JADX INFO: renamed from: a */
    public static final long f6026a = 86400000;

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase$a */
    public class C1286a implements InterfaceC15908d.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f6027a;

        public C1286a(Context context) {
            this.f6027a = context;
        }

        @Override // p474m5.InterfaceC15908d.c
        /* JADX INFO: renamed from: a */
        public InterfaceC15908d mo6859a(InterfaceC15908d.b bVar) {
            InterfaceC15908d.b.a aVarM81348a = InterfaceC15908d.b.m81348a(this.f6027a);
            aVarM81348a.m81351c(bVar.f84392b).m81350b(bVar.f84393c).m81352d(true);
            return new C16394j().mo6859a(aVarM81348a.m81349a());
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase$b */
    public class C1287b extends AbstractC1189c0.b {
        @Override // androidx.room.AbstractC1189c0.b
        /* JADX INFO: renamed from: f */
        public void mo6463f(InterfaceC15907c interfaceC15907c) {
            super.mo6463f(interfaceC15907c);
            interfaceC15907c.mo75796v();
            try {
                interfaceC15907c.mo75800z(WorkDatabase.m6851i());
                interfaceC15907c.mo75787J();
            } finally {
                interfaceC15907c.mo75791R();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static WorkDatabase m6848e(Context context, Executor executor, boolean z10) {
        AbstractC1189c0.a aVarM6615a;
        if (z10) {
            aVarM6615a = C1226v.m6616b(context, WorkDatabase.class).m6453c();
        } else {
            aVarM6615a = C1226v.m6615a(context, WorkDatabase.class, C21080h.m98457d());
            aVarM6615a.m6456f(new C1286a(context));
        }
        return (WorkDatabase) aVarM6615a.m6457g(executor).m6451a(m6849g()).m6452b(C1289a.f6036a).m6452b(new C1289a.h(context, 2, 3)).m6452b(C1289a.f6037b).m6452b(C1289a.f6038c).m6452b(new C1289a.h(context, 5, 6)).m6452b(C1289a.f6039d).m6452b(C1289a.f6040e).m6452b(C1289a.f6041f).m6452b(new C1289a.i(context)).m6452b(new C1289a.h(context, 10, 11)).m6452b(C1289a.f6042g).m6455e().m6454d();
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC1189c0.b m6849g() {
        return new C1287b();
    }

    /* JADX INFO: renamed from: h */
    public static long m6850h() {
        return System.currentTimeMillis() - f6026a;
    }

    /* JADX INFO: renamed from: i */
    public static String m6851i() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + m6850h() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    /* JADX INFO: renamed from: f */
    public abstract InterfaceC14156b mo6852f();

    /* JADX INFO: renamed from: j */
    public abstract InterfaceC14159e mo6853j();

    /* JADX INFO: renamed from: k */
    public abstract InterfaceC14162h mo6854k();

    /* JADX INFO: renamed from: l */
    public abstract InterfaceC14165k mo6855l();

    /* JADX INFO: renamed from: m */
    public abstract InterfaceC14168n mo6856m();

    /* JADX INFO: renamed from: n */
    public abstract InterfaceC14171q mo6857n();

    /* JADX INFO: renamed from: o */
    public abstract InterfaceC14174t mo6858o();
}
