package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class si2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18466e f56455a;

    /* JADX INFO: renamed from: b */
    public final ui2 f56456b;

    /* JADX INFO: renamed from: c */
    public final nd3 f56457c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f56458d = new LinkedHashMap();

    /* JADX INFO: renamed from: e */
    public final boolean f56459e = ((Boolean) C19327a0.m93451c().m58502d(b40.f43801a8)).booleanValue();

    /* JADX INFO: renamed from: f */
    public final jf2 f56460f;

    /* JADX INFO: renamed from: g */
    public boolean f56461g;

    /* JADX INFO: renamed from: h */
    public long f56462h;

    /* JADX INFO: renamed from: i */
    public long f56463i;

    public si2(InterfaceC18466e interfaceC18466e, ui2 ui2Var, jf2 jf2Var, nd3 nd3Var) {
        this.f56455a = interfaceC18466e;
        this.f56456b = ui2Var;
        this.f56460f = jf2Var;
        this.f56457c = nd3Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m55701a() {
        this.f56463i = this.f56455a.mo89627a();
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m55702b() {
        this.f56462h = this.f56455a.mo89627a() - this.f56463i;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m55703c(List list) {
        this.f56463i = this.f56455a.mo89627a();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            z43 z43Var = (z43) it.next();
            String str = z43Var.f60785w;
            if (!TextUtils.isEmpty(str)) {
                this.f56458d.put(z43Var, new ri2(str, z43Var.f60752f0, Integer.MAX_VALUE, 0L, null));
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m55704d(z43 z43Var) {
        try {
            this.f56462h = this.f56455a.mo89627a() - this.f56463i;
            if (z43Var != null) {
                this.f56460f.m51315i(z43Var);
            }
            this.f56461g = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized InterfaceFutureC16850n m55705e(l53 l53Var, z43 z43Var, InterfaceFutureC16850n interfaceFutureC16850n, jd3 jd3Var) {
        c53 c53Var = l53Var.f51866b.f51171b;
        long jMo89627a = this.f56455a.mo89627a();
        String str = z43Var.f60785w;
        if (str != null) {
            this.f56458d.put(z43Var, new ri2(str, z43Var.f60752f0, 9, 0L, null));
            jf4.m51336s(interfaceFutureC16850n, new qi2(this, jMo89627a, c53Var, z43Var, str, jd3Var, l53Var), kq0.f51524h);
        }
        return interfaceFutureC16850n;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m55706f(z43 z43Var) {
        ri2 ri2Var = (ri2) this.f56458d.get(z43Var);
        if (ri2Var == null || this.f56461g) {
            return;
        }
        ri2Var.f55634c = 8;
    }

    /* JADX INFO: renamed from: g */
    public final synchronized String m55707g() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.f56458d.entrySet().iterator();
            while (it.hasNext()) {
                ri2 ri2Var = (ri2) ((Map.Entry) it.next()).getValue();
                if (ri2Var.f55634c != Integer.MAX_VALUE) {
                    arrayList.add(ri2Var.toString());
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return TextUtils.join(JNISearchConst.LAYER_ID_DIVIDER, arrayList);
    }

    /* JADX INFO: renamed from: h */
    public final synchronized long m55708h() {
        return this.f56462h;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC18466e m55710j() {
        return this.f56455a;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ui2 m55711k() {
        return this.f56456b;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ nd3 m55712l() {
        return this.f56457c;
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ LinkedHashMap m55713m() {
        return this.f56458d;
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean m55714n() {
        return this.f56459e;
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ jf2 m55715o() {
        return this.f56460f;
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean m55716p() {
        return this.f56461g;
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final synchronized boolean m55709i(z43 z43Var) {
        ri2 ri2Var = (ri2) this.f56458d.get(z43Var);
        if (ri2Var == null) {
            return false;
        }
        return ri2Var.f55634c == 8;
    }
}
