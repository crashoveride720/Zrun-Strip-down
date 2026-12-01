package com.baidu.navisdk;

import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.InterfaceC4676b;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7429d;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.l */
/* JADX INFO: loaded from: classes2.dex */
public class C4824l {

    /* JADX INFO: renamed from: c */
    private static C4824l f22766c;

    /* JADX INFO: renamed from: a */
    private Map<EnumC4863m, List<InterfaceC5396p>> f22767a = new HashMap();

    /* JADX INFO: renamed from: b */
    private AbstractHandlerC7429d f22768b = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.l$a */
    public class a extends AbstractHandlerC7429d {
        public a() {
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4497);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7429d
        public void onMessage(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.DYNA_DATA;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("DynamicData", "onMessage(), msg = " + message + "arg1 =" + message.arg1);
            }
            if (message.what == 4497) {
                EnumC4863m enumC4863mM21994a = EnumC4863m.m21994a(message.arg1);
                List<InterfaceC5396p> list = (List) C4824l.this.f22767a.get(enumC4863mM21994a);
                if (list != null) {
                    for (InterfaceC5396p interfaceC5396p : list) {
                        if (interfaceC5396p != null) {
                            interfaceC5396p.mo21729a();
                        }
                    }
                }
                C4824l.this.f22767a.put(enumC4863mM21994a, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.l$b */
    public class b implements InterfaceC5386n {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC5386n f22770a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ EnumC4863m f22771b;

        /* JADX INFO: renamed from: com.baidu.navisdk.l$b$a */
        public class a implements InterfaceC5396p {
            public a() {
            }

            @Override // com.baidu.navisdk.InterfaceC5396p
            /* JADX INFO: renamed from: a */
            public void mo21729a() {
                b bVar = b.this;
                C4824l.this.m21725a(bVar.f22771b, bVar.f22770a);
            }
        }

        public b(InterfaceC5386n interfaceC5386n, EnumC4863m enumC4863m) {
            this.f22770a = interfaceC5386n;
            this.f22771b = enumC4863m;
        }

        @Override // com.baidu.navisdk.InterfaceC5386n
        /* JADX INFO: renamed from: a */
        public void mo21728a(boolean z10, String str) {
            if (!z10) {
                C4824l.this.m21726a(this.f22771b, new a());
            } else {
                this.f22770a.mo21728a(z10, str);
                C4824l.this.m21724a(this.f22771b);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.l$c */
    public class c extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ EnumC4863m f22774a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC5386n f22775b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, EnumC4863m enumC4863m, InterfaceC5386n interfaceC5386n) {
            super(str);
            this.f22774a = enumC4863m;
            this.f22775b = interfaceC5386n;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C4824l.this.m21723c(this.f22774a, this.f22775b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.l$d */
    public class d extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC5386n f22777a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f22778b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f22779c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C4824l c4824l, String str, InterfaceC5386n interfaceC5386n, boolean z10, String str2) {
            super(str);
            this.f22777a = interfaceC5386n;
            this.f22778b = z10;
            this.f22779c = str2;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            InterfaceC5386n interfaceC5386n = this.f22777a;
            if (interfaceC5386n != null) {
                interfaceC5386n.mo21728a(this.f22778b, this.f22779c);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.l$e */
    public class e implements InterfaceC4676b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ EnumC4863m f22780a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC5396p f22781b;

        public e(EnumC4863m enumC4863m, InterfaceC5396p interfaceC5396p) {
            this.f22780a = enumC4863m;
            this.f22781b = interfaceC5396p;
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4676b
        public void initFailed(int i10) {
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4676b
        public void initStart() {
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4676b
        public void initSuccess(boolean z10) {
            C4824l.this.m21722b(this.f22780a, this.f22781b);
        }
    }

    private C4824l() {
        m21721b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m21722b(EnumC4863m enumC4863m, InterfaceC5396p interfaceC5396p) {
        EnumC7268i enumC7268i = EnumC7268i.DYNA_DATA;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("DynamicData", "updateInner(), id = " + enumC4863m + " callback = " + interfaceC5396p);
        }
        DefaultJniNavControl.sInstance.getCloudDataInterface().updateCloudConfig(enumC4863m.m21995a());
        if (interfaceC5396p != null) {
            if (this.f22767a.get(enumC4863m) != null) {
                this.f22767a.get(enumC4863m).add(interfaceC5396p);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(interfaceC5396p);
            this.f22767a.put(enumC4863m, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m21723c(EnumC4863m enumC4863m, InterfaceC5386n interfaceC5386n) {
        String strM21720b = m21720b(enumC4863m);
        EnumC7268i enumC7268i = EnumC7268i.DYNA_DATA;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("DynamicData", "readInner(), id = " + enumC4863m + " callback = " + interfaceC5386n + " path = " + strM21720b);
        }
        if (TextUtils.isEmpty(strM21720b) || !new File(strM21720b).exists()) {
            m21719a(interfaceC5386n, false, (String) null);
        } else {
            m21719a(interfaceC5386n, true, C7294v.m38317d(strM21720b));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21726a(EnumC4863m enumC4863m, InterfaceC5396p interfaceC5396p) {
        if (C5098a.m23421a()) {
            m21722b(enumC4863m, interfaceC5396p);
        } else {
            C4666b.m21016a(C4665a.m20958c().m20959a(), new e(enumC4863m, interfaceC5396p));
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4824l m21715a() {
        if (f22766c == null) {
            synchronized (C4824l.class) {
                f22766c = new C4824l();
            }
        }
        return f22766c;
    }

    /* JADX INFO: renamed from: a */
    public void m21725a(EnumC4863m enumC4863m, InterfaceC5386n interfaceC5386n) {
        C7424a.m39131a((AbstractRunnableC7425b) new c("DDataread", enumC4863m, interfaceC5386n), 10001);
    }

    /* JADX INFO: renamed from: a */
    private void m21719a(InterfaceC5386n interfaceC5386n, boolean z10, String str) {
        C7424a.m39137c(new d(this, "DDatareadInner", interfaceC5386n, z10, str));
    }

    /* JADX INFO: renamed from: a */
    public void m21724a(EnumC4863m enumC4863m) {
        m21726a(enumC4863m, (InterfaceC5396p) null);
    }

    /* JADX INFO: renamed from: b */
    public void m21727b(EnumC4863m enumC4863m, InterfaceC5386n interfaceC5386n) {
        EnumC7268i enumC7268i = EnumC7268i.DYNA_DATA;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("DynamicData", "readAndUpdate(), id = " + enumC4863m + " callback = " + interfaceC5386n);
        }
        m21725a(enumC4863m, new b(interfaceC5386n, enumC4863m));
    }

    /* JADX INFO: renamed from: b */
    private String m21720b(EnumC4863m enumC4863m) {
        if (C5098a.m23421a()) {
            String cloudFilePath = DefaultJniNavControl.sInstance.getCloudDataInterface().getCloudFilePath(enumC4863m.m21995a());
            C5395o.m25949a(enumC4863m, cloudFilePath);
            return cloudFilePath;
        }
        return C5395o.m25948a(enumC4863m);
    }

    /* JADX INFO: renamed from: b */
    private void m21721b() {
        C7439b.m39156a(this.f22768b);
    }
}
