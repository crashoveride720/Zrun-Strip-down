package com.baidu.navisdk.module.dynamicui.dialog;

import com.baidu.navisdk.module.dynamicui.model.AbstractC5074a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.dialog.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5062b extends AbstractC5074a<C5064d> {
    /* JADX INFO: renamed from: c */
    public static C5062b m23316c(String str) {
        C5062b c5062b = new C5062b();
        c5062b.m23354b(str);
        return c5062b;
    }

    @Override // com.baidu.navisdk.module.dynamicui.model.AbstractC5074a
    /* JADX INFO: renamed from: a */
    public C5064d mo23309a(String str) {
        C5064d c5064d = new C5064d();
        c5064d.m23318a(str);
        return c5064d;
    }

    public String toString() {
        return "BRuleDynaUIDialogModel{ui='" + m23353b() + "', uiData='" + m23355c() + "', params=" + m23352a() + '}';
    }
}
