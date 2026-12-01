package com.baidu.navisdk.uiframe;

import android.util.SparseIntArray;
import com.baidu.navisdk.uiframe.framework.C7246a;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.uiframe.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7245a<C extends C7246a> {

    /* JADX INFO: renamed from: a */
    public UiModule<C> f34653a;

    /* JADX INFO: renamed from: b */
    public boolean f34654b;

    /* JADX INFO: renamed from: c */
    public boolean f34655c;

    /* JADX INFO: renamed from: d */
    public AbstractRunnableC7425b f34656d;

    /* JADX INFO: renamed from: e */
    public AbstractRunnableC7425b f34657e;

    /* JADX INFO: renamed from: g */
    public C7245a<C> f34659g;

    /* JADX INFO: renamed from: f */
    private final SparseIntArray f34658f = new SparseIntArray();

    /* JADX INFO: renamed from: h */
    public final Map<String, C7245a<C>> f34660h = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public int m37923a(int i10) {
        return this.f34658f.get(i10, 0);
    }

    /* JADX INFO: renamed from: b */
    public void m37925b(int i10) {
        AbstractRunnableC7425b abstractRunnableC7425b = this.f34656d;
        if (abstractRunnableC7425b != null) {
            C7424a.m39130a(abstractRunnableC7425b);
        }
        AbstractRunnableC7425b abstractRunnableC7425b2 = this.f34657e;
        if (abstractRunnableC7425b2 != null) {
            C7424a.m39130a(abstractRunnableC7425b2);
        }
        this.f34656d = null;
        this.f34657e = null;
        this.f34658f.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m37924a(int i10, int i11) {
        this.f34658f.put(i10, i11);
    }
}
