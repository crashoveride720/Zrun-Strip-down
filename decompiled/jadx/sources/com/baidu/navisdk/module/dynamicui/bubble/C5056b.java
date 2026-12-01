package com.baidu.navisdk.module.dynamicui.bubble;

import com.baidu.navisdk.module.dynamicui.model.AbstractC5074a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.bubble.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5056b extends AbstractC5074a<C5058d> {
    /* JADX INFO: renamed from: c */
    public static C5056b m23308c(String str) {
        C5056b c5056b = new C5056b();
        c5056b.m23354b(str);
        return c5056b;
    }

    @Override // com.baidu.navisdk.module.dynamicui.model.AbstractC5074a
    /* JADX INFO: renamed from: a */
    public C5058d mo23309a(String str) {
        C5058d c5058d = new C5058d();
        c5058d.m23312a(str);
        return c5058d;
    }

    public String toString() {
        return "BRuleDynaUIDialogModel{ui='" + m23353b() + "', uiData='" + m23355c() + "', mParams=" + m23352a() + '}';
    }
}
