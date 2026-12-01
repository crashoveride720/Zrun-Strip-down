package com.baidu.navisdk.ugc;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.navisdk.comapi.ugc.AbstractC4625a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.InterfaceC4736r;
import com.baidu.navisdk.ugc.eventdetails.control.C6482a;
import com.baidu.nplatform.comapi.MapItem;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6463a implements InterfaceC4736r {

    /* JADX INFO: renamed from: a */
    private b f29834a;

    /* JADX INFO: renamed from: d */
    private boolean f29837d = false;

    /* JADX INFO: renamed from: c */
    private C6482a f29836c = C6482a.m31698I();

    /* JADX INFO: renamed from: b */
    private C6482a.g f29835b = new a();

    public C6463a(b bVar) {
        this.f29834a = bVar;
    }

    /* JADX INFO: renamed from: B */
    public boolean m31496B() {
        return this.f29837d;
    }

    /* JADX INFO: renamed from: a */
    public View m31497a(Context context, String str, String str2, Bundle bundle, int i10) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!bundle.containsKey("source")) {
            bundle.putInt("source", 10);
        }
        if (!bundle.containsKey("page")) {
            bundle.putInt("page", 4);
        }
        if (!bundle.containsKey(MapParams.PanoramaKeys.EVENT_TYPE)) {
            bundle.putInt(MapParams.PanoramaKeys.EVENT_TYPE, 0);
        }
        if (!bundle.containsKey(MapItem.KEY_JAM_INDEX)) {
            bundle.putInt(MapItem.KEY_JAM_INDEX, -1);
        }
        if (this.f29836c == null) {
            this.f29836c = C6482a.m31698I();
        }
        this.f29837d = true;
        boolean z10 = bundle.getBoolean("isOrientationChange", false);
        if (!z10) {
            this.f29836c.m31759a(str, bundle, str2);
        }
        return this.f29836c.m31752a(context, this.f29835b, i10, z10);
    }

    /* JADX INFO: renamed from: c0 */
    public void m31499c0() {
        C6482a c6482a = this.f29836c;
        if (c6482a != null) {
            c6482a.m31794z();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4735q
    public void onActivityResult(int i10, int i11, Intent intent) {
        C6482a c6482a = this.f29836c;
        if (c6482a != null) {
            c6482a.m31754a(i10, i11, intent);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4735q
    public void onDestroy() {
        C6482a c6482a = this.f29836c;
        if (c6482a != null) {
            c6482a.m31793y();
        }
        this.f29837d = false;
    }

    /* JADX INFO: renamed from: p */
    public void m31500p(int i10) {
        C6482a c6482a = this.f29836c;
        if (c6482a != null) {
            c6482a.m31770d(i10);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4735q
    /* JADX INFO: renamed from: p0 */
    public boolean mo21358p0() {
        C6482a c6482a = this.f29836c;
        return c6482a != null && c6482a.m31791w();
    }

    /* JADX INFO: renamed from: y0 */
    public void m31501y0() {
        C6482a c6482a = this.f29836c;
        if (c6482a != null) {
            c6482a.m31748A();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.a$b */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract Activity mo31511a();

        /* JADX INFO: renamed from: a */
        public String m31512a(String str) {
            return C4666b.m21042d(str);
        }

        /* JADX INFO: renamed from: b */
        public abstract int mo31515b();

        /* JADX INFO: renamed from: c */
        public boolean m31516c() {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public abstract boolean mo31517d();

        /* JADX INFO: renamed from: e */
        public abstract boolean mo31518e();

        /* JADX INFO: renamed from: f */
        public abstract void mo31519f();

        /* JADX INFO: renamed from: a */
        public void mo31513a(int i10, Bundle bundle) {
        }

        /* JADX INFO: renamed from: a */
        public boolean m31514a(int i10) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.a$a */
    public class a extends C6482a.g {
        public a() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.C6482a.g
        /* JADX INFO: renamed from: a */
        public boolean mo31505a(int i10) {
            return C6463a.this.f29834a != null ? C6463a.this.f29834a.m31514a(i10) : super.mo31505a(i10);
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.C6482a.g
        /* JADX INFO: renamed from: b */
        public int mo31506b() {
            return C6463a.this.f29834a != null ? C6463a.this.f29834a.mo31515b() : super.mo31506b();
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.C6482a.g
        /* JADX INFO: renamed from: c */
        public boolean mo31507c() {
            return C6463a.this.f29834a != null ? C6463a.this.f29834a.m31516c() : super.mo31507c();
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.C6482a.g
        /* JADX INFO: renamed from: d */
        public boolean mo31508d() {
            return C6463a.this.f29834a != null ? C6463a.this.f29834a.mo31517d() : super.mo31508d();
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.C6482a.g
        /* JADX INFO: renamed from: e */
        public boolean mo31509e() {
            return C6463a.this.f29834a != null ? C6463a.this.f29834a.mo31518e() : super.mo31509e();
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.C6482a.g
        /* JADX INFO: renamed from: f */
        public void mo31510f() {
            C6463a.this.f29837d = false;
            if (C6463a.this.f29834a != null) {
                C6463a.this.f29834a.mo31519f();
            }
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.C6482a.g
        /* JADX INFO: renamed from: a */
        public String mo31503a(String str) {
            return C6463a.this.f29834a != null ? C6463a.this.f29834a.m31512a(str) : str;
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.C6482a.g
        /* JADX INFO: renamed from: a */
        public void mo31504a(int i10, Bundle bundle) {
            if (C6463a.this.f29834a != null) {
                C6463a.this.f29834a.mo31513a(i10, bundle);
            }
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.C6482a.g
        /* JADX INFO: renamed from: a */
        public Activity mo31502a() {
            if (C6463a.this.f29834a != null) {
                return C6463a.this.f29834a.mo31511a();
            }
            return null;
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4735q
    /* JADX INFO: renamed from: a */
    public boolean mo21357a(int i10) {
        C6482a c6482a = this.f29836c;
        return c6482a != null && c6482a.m31772e(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m31498a(AbstractC4625a abstractC4625a) {
        C6482a c6482a = this.f29836c;
        if (c6482a != null) {
            c6482a.m31755a(abstractC4625a);
        }
    }
}
