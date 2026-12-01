package com.baidu.navisdk.context;

import android.content.Context;
import com.baidu.navisdk.context.support.imageloader.InterfaceC4635b;
import com.baidu.navisdk.context.support.logger.InterfaceC4637b;
import com.baidu.navisdk.context.support.taskscheduler.InterfaceC4641b;
import com.baidu.navisdk.util.common.C7263f0;
import com.baidu.navisdk.util.common.C7267h0;

/* JADX INFO: renamed from: com.baidu.navisdk.context.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4629b extends AbstractC4628a {

    /* JADX INFO: renamed from: a */
    private final Context f22122a;

    /* JADX INFO: renamed from: b */
    private C7263f0 f22123b;

    public C4629b(Context context, C7263f0 c7263f0, InterfaceC4635b interfaceC4635b, InterfaceC4641b interfaceC4641b, InterfaceC4637b interfaceC4637b) {
        this.f22122a = context.getApplicationContext();
        this.f22123b = c7263f0;
    }

    /* JADX INFO: renamed from: a */
    public static C4629b m20777a(Context context, C7263f0 c7263f0, InterfaceC4635b interfaceC4635b, InterfaceC4641b interfaceC4641b, InterfaceC4637b interfaceC4637b) {
        C7267h0.m38095a(context, "Context could not be null");
        return new C4629b(context, c7263f0, interfaceC4635b, interfaceC4641b, interfaceC4637b);
    }

    @Override // com.baidu.navisdk.context.AbstractC4628a
    /* JADX INFO: renamed from: b */
    public C7263f0 mo20775b() {
        if (this.f22123b == null) {
            this.f22123b = new C7263f0(mo20774a());
        }
        return this.f22123b;
    }

    @Override // com.baidu.navisdk.context.AbstractC4628a
    /* JADX INFO: renamed from: a */
    public void mo19471a(String... strArr) {
        C7263f0 c7263f0 = this.f22123b;
        if (c7263f0 != null) {
            c7263f0.m38079a(strArr);
        }
    }

    @Override // com.baidu.navisdk.context.AbstractC4628a
    /* JADX INFO: renamed from: a */
    public Context mo20774a() {
        return this.f22122a;
    }

    @Override // com.baidu.navisdk.context.AbstractC4628a
    /* JADX INFO: renamed from: b */
    public void mo19473b(String... strArr) {
        C7263f0 c7263f0 = this.f22123b;
        if (c7263f0 != null) {
            c7263f0.m38080b(strArr);
        }
    }
}
