package com.baidu.navisdk.context.business;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4324b;
import com.baidu.navisdk.apicenter.InterfaceC4325c;
import com.baidu.navisdk.apicenter.InterfaceC4329g;
import com.baidu.navisdk.context.C4631c;
import com.baidu.navisdk.context.C4632d;
import com.baidu.navisdk.context.support.service.C4639b;
import com.baidu.navisdk.context.support.service.InterfaceC4638a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;

/* JADX INFO: renamed from: com.baidu.navisdk.context.business.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4630a extends C4632d {

    /* JADX INFO: renamed from: b */
    private final Activity f22124b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4329g f22125c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC4638a f22126d;

    /* JADX INFO: renamed from: e */
    protected final String f22127e;

    /* JADX INFO: renamed from: com.baidu.navisdk.context.business.a$a */
    public class a extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f22128a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            super(str);
            this.f22128a = str2;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            TipTool.onCreateToastDialog2(C4630a.this.mo20781e(), this.f22128a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.context.business.a$b */
    public class b extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f22130a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2) {
            super(str);
            this.f22130a = str2;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            TipTool.onCreateDebugToast(C4630a.this.mo20781e(), this.f22130a);
        }
    }

    public C4630a(Activity activity, String str) {
        super(C4631c.m20787a().m20788a(activity));
        this.f22125c = new C4324b();
        this.f22126d = new C4639b();
        this.f22124b = activity;
        this.f22127e = str;
    }

    /* JADX INFO: renamed from: a */
    public void mo19470a(String str) {
        if (m20776c()) {
            TipTool.onCreateDebugToast(mo20781e(), str);
        } else {
            C7424a.m39137c(new b("BNContext-showDebugToast", str));
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo19472b(String str) {
        if (m20776c()) {
            TipTool.onCreateToastDialog2(mo20781e(), str);
        } else {
            C7424a.m39137c(new a("BNContext-showToast", str));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m20780c(String str) {
        m20782f().mo19149a(str);
    }

    @Override // com.baidu.navisdk.context.C4632d
    /* JADX INFO: renamed from: d */
    public void mo19461d() {
        super.mo19461d();
        this.f22125c.clear();
        this.f22126d.clear();
    }

    /* JADX INFO: renamed from: e */
    public Activity mo20781e() {
        return this.f22124b;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC4329g m20782f() {
        return this.f22125c;
    }

    /* JADX INFO: renamed from: g */
    public Application m20783g() {
        return this.f22124b.getApplication();
    }

    /* JADX INFO: renamed from: h */
    public String m20784h() {
        return this.f22127e;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC4638a mo20785i() {
        return this.f22126d;
    }

    /* JADX INFO: renamed from: j */
    public C4323a m20786j() {
        return C4323a.m19120a(m20782f());
    }

    /* JADX INFO: renamed from: a */
    public <T> T mo20778a(Class<T> cls) {
        return (T) mo20785i().getService(cls);
    }

    @Override // com.baidu.navisdk.context.C4632d, com.baidu.navisdk.context.AbstractC4628a
    /* JADX INFO: renamed from: a */
    public Context mo20774a() {
        Activity activity = this.f22124b;
        if (activity == null) {
            return super.mo20774a();
        }
        return activity.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public void m20779a(String str, InterfaceC4325c interfaceC4325c) {
        m20782f().mo19150a(str, interfaceC4325c);
    }
}
