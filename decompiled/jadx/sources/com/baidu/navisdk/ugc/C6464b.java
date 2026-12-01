package com.baidu.navisdk.ugc;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.framework.interfaces.InterfaceC4737s;
import com.baidu.navisdk.ugc.replenishdetails.InterfaceC6551d;
import com.baidu.navisdk.ugc.report.data.datarepository.C6563e;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6585i;
import com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6580d;
import com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g;
import com.baidu.navisdk.ugc.report.p158ui.innavi.main.ViewOnClickListenerC6586j;
import com.baidu.navisdk.ugc.report.p158ui.innavi.verifyevent.C6595b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6464b implements InterfaceC4737s {

    /* JADX INFO: renamed from: a */
    private ViewOnClickListenerC6586j f29839a;

    /* JADX INFO: renamed from: b */
    private C6585i f29840b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC6580d f29841c;

    /* JADX INFO: renamed from: d */
    private b f29842d;

    /* JADX INFO: renamed from: e */
    private C6585i.i f29843e = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.b$b */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract int mo31527a();

        /* JADX INFO: renamed from: a */
        public abstract void mo31528a(String str);

        /* JADX INFO: renamed from: a */
        public abstract void mo31529a(boolean z10);

        /* JADX INFO: renamed from: b */
        public abstract ArrayList<View> mo31530b();

        /* JADX INFO: renamed from: c */
        public abstract int mo31531c();

        /* JADX INFO: renamed from: d */
        public abstract boolean mo31532d();

        /* JADX INFO: renamed from: e */
        public abstract void mo31533e();
    }

    public C6464b(Activity activity, b bVar, int i10, int i11, ViewGroup viewGroup, C6563e c6563e, boolean z10, C6563e c6563e2, InterfaceC6580d interfaceC6580d) {
        this.f29842d = bVar;
        this.f29839a = new ViewOnClickListenerC6586j(activity, i10, viewGroup, interfaceC6580d);
        C6585i c6585i = new C6585i(this.f29839a, c6563e, this.f29843e, i11, z10);
        this.f29840b = c6585i;
        this.f29841c = interfaceC6580d;
        this.f29839a.mo32711a((InterfaceC6583g) c6585i);
        this.f29840b.m33011a(c6563e2);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4737s
    /* JADX INFO: renamed from: M */
    public void mo21359M() {
        C6585i c6585i = this.f29840b;
        if (c6585i != null) {
            c6585i.m33006D();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4737s
    /* JADX INFO: renamed from: a */
    public void mo21360a(Activity activity, int i10, ViewGroup viewGroup) {
        C6585i c6585i;
        ViewOnClickListenerC6586j viewOnClickListenerC6586j = this.f29839a;
        if (viewOnClickListenerC6586j != null) {
            viewOnClickListenerC6586j.onDestroy();
        }
        ViewOnClickListenerC6586j viewOnClickListenerC6586j2 = new ViewOnClickListenerC6586j(activity, i10, viewGroup, this.f29841c);
        this.f29839a = viewOnClickListenerC6586j2;
        C6585i c6585i2 = this.f29840b;
        if (c6585i2 != null) {
            c6585i2.m33012a(viewOnClickListenerC6586j2);
        }
        this.f29839a.mo32711a((InterfaceC6583g) this.f29840b);
        if (viewGroup == null || (c6585i = this.f29840b) == null) {
            return;
        }
        c6585i.m33019n().m33036a(this.f29839a);
        this.f29840b.m33009a(i10, this.f29839a.mo32971d());
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4737s
    /* JADX INFO: renamed from: d0 */
    public boolean mo21365d0() {
        C6585i c6585i = this.f29840b;
        return c6585i != null && c6585i.m33020w();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4737s
    /* JADX INFO: renamed from: n */
    public void mo21366n() {
        C6585i c6585i = this.f29840b;
        if (c6585i != null) {
            c6585i.m33004B();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4735q
    public void onActivityResult(int i10, int i11, Intent intent) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcNaviReport", "onActivityResult: " + i10 + SystemInfoUtil.COMMA + i11);
        }
        C6585i c6585i = this.f29840b;
        if (c6585i != null) {
            c6585i.m33008a(i10, i11, intent);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4735q
    public void onDestroy() {
        C6585i c6585i = this.f29840b;
        if (c6585i != null) {
            c6585i.m33023z();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4735q
    /* JADX INFO: renamed from: p0 */
    public boolean mo21358p0() {
        C6585i c6585i = this.f29840b;
        return c6585i != null && c6585i.m33022y();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.b$a */
    public class a implements C6585i.i {
        public a() {
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6585i.i
        /* JADX INFO: renamed from: a */
        public ArrayList<View> mo31521a() {
            if (C6464b.this.f29842d != null) {
                return C6464b.this.f29842d.mo31530b();
            }
            return null;
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6585i.i
        /* JADX INFO: renamed from: b */
        public int mo31524b() {
            if (C6464b.this.f29842d != null) {
                return C6464b.this.f29842d.mo31531c();
            }
            return 0;
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6585i.i
        /* JADX INFO: renamed from: c */
        public void mo31525c() {
            if (C6464b.this.f29842d != null) {
                C6464b.this.f29842d.mo31533e();
            }
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6585i.i
        /* JADX INFO: renamed from: d */
        public boolean mo31526d() {
            if (C6464b.this.f29842d != null) {
                return C6464b.this.f29842d.mo31532d();
            }
            return false;
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6585i.i
        /* JADX INFO: renamed from: a */
        public void mo31523a(boolean z10) {
            if (C6464b.this.f29842d != null) {
                C6464b.this.f29842d.mo31529a(z10);
            }
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6585i.i
        /* JADX INFO: renamed from: a */
        public void mo31522a(String str) {
            if (C6464b.this.f29842d != null) {
                C6464b.this.f29842d.mo31528a(str);
            }
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4735q
    /* JADX INFO: renamed from: a */
    public boolean mo21357a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcNaviReport", "isActivityResult: " + i10);
        }
        C6585i c6585i = this.f29840b;
        return c6585i != null && c6585i.m33016b(i10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4737s
    /* JADX INFO: renamed from: a */
    public void mo21362a(String str, int i10, int i11, String str2, String str3) {
        if (this.f29840b != null) {
            this.f29840b.m33013a(new C6595b(str, i10, str2, i11, str3), false);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4737s
    /* JADX INFO: renamed from: a */
    public void mo21364a(boolean z10, String str, Object obj) {
        C6585i c6585i = this.f29840b;
        if (c6585i == null || !(obj instanceof C6569a)) {
            return;
        }
        c6585i.m33015a(z10, str, (C6569a) obj, false, 3);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4737s
    /* JADX INFO: renamed from: a */
    public void mo21361a(Object obj) {
        C6585i c6585i = this.f29840b;
        if (c6585i != null) {
            c6585i.m33010a((InterfaceC6551d) obj);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4737s
    /* JADX INFO: renamed from: a */
    public void mo21363a(String str, Object obj, boolean z10) {
        C6585i c6585i = this.f29840b;
        if (c6585i != null) {
            if ((obj instanceof C6569a) || (z10 && obj == null)) {
                c6585i.m33014a(str, obj, z10);
            }
        }
    }
}
