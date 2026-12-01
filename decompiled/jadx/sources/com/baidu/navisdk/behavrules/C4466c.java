package com.baidu.navisdk.behavrules;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.scene.C4500b;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;
import com.baidu.navisdk.behavrules.util.C4506b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4466c {

    /* JADX INFO: renamed from: b */
    private static C4466c f21556b;

    /* JADX INFO: renamed from: a */
    private List<C4500b> f21557a = new ArrayList();

    private C4466c() {
    }

    /* JADX INFO: renamed from: c */
    public static C4466c m19769c() {
        if (f21556b == null) {
            f21556b = new C4466c();
        }
        return f21556b;
    }

    /* JADX INFO: renamed from: a */
    public void m19772a(int i10) {
        C4506b.m19883b("BRuleManager", "enterPage = " + i10);
        List<C4500b> list = this.f21557a;
        if (list != null) {
            Iterator<C4500b> it = list.iterator();
            while (it.hasNext()) {
                it.next().m19843a(i10);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public List<InterfaceC4501c> m19774b() {
        ArrayList arrayList = new ArrayList();
        Iterator<C4500b> it = this.f21557a.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().m19847e());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public void m19775b(C4500b c4500b) {
        this.f21557a.remove(c4500b);
    }

    /* JADX INFO: renamed from: a */
    public C4500b m19770a(String str) {
        for (C4500b c4500b : this.f21557a) {
            if (TextUtils.equals(c4500b.f21627a, str)) {
                return c4500b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public List<C4500b> m19771a() {
        return this.f21557a;
    }

    /* JADX INFO: renamed from: a */
    public void m19773a(C4500b c4500b) {
        this.f21557a.add(c4500b);
    }
}
