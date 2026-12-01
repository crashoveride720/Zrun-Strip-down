package com.baidu.platform.comapi.wnplatform.model;

import android.os.Bundle;
import com.baidu.platform.comapi.walknavi.AbstractC7698a;
import com.baidu.platform.comapi.wnplatform.p210e.InterfaceC7800a;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.model.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7834c extends AbstractC7698a {

    /* JADX INFO: renamed from: a */
    private C7839g f38171a;

    /* JADX INFO: renamed from: b */
    private C7835d f38172b = null;

    /* JADX INFO: renamed from: c */
    private C7833b f38173c = null;

    /* JADX INFO: renamed from: d */
    private C7841i f38174d = null;

    /* JADX INFO: renamed from: a */
    public boolean m42185a(InterfaceC7800a interfaceC7800a) {
        if (interfaceC7800a == null) {
            return false;
        }
        return m42189d().m42223a(interfaceC7800a);
    }

    /* JADX INFO: renamed from: b */
    public C7833b m42186b() {
        if (this.f38173c == null) {
            this.f38173c = new C7833b();
        }
        return this.f38173c;
    }

    /* JADX INFO: renamed from: c */
    public C7835d m42187c() {
        if (this.f38172b == null) {
            this.f38172b = new C7835d();
        }
        return this.f38172b;
    }

    /* JADX INFO: renamed from: d */
    public C7839g m42189d() {
        if (this.f38171a == null) {
            this.f38171a = new C7839g();
        }
        return this.f38171a;
    }

    /* JADX INFO: renamed from: e */
    public C7841i m42190e() {
        if (this.f38174d == null) {
            this.f38174d = new C7841i();
        }
        return this.f38174d;
    }

    /* JADX INFO: renamed from: g */
    public boolean m42191g(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return m42187c().m42193a(bundle);
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        this.f38171a = null;
    }

    /* JADX INFO: renamed from: a */
    public void m42184a(Bundle[] bundleArr) {
        if (bundleArr == null) {
            return;
        }
        m42190e().m42231a(bundleArr);
    }

    /* JADX INFO: renamed from: a */
    public void m42183a(Bundle bundle, int i10) {
        if (bundle == null) {
            return;
        }
        m42189d().m42222a(bundle, i10);
    }

    /* JADX INFO: renamed from: c */
    public void m42188c(int i10) {
        m42186b().m42182a(i10);
    }
}
