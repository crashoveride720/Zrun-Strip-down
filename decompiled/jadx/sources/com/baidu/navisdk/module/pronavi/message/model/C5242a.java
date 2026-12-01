package com.baidu.navisdk.module.pronavi.message.model;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.message.model.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5242a {

    /* JADX INFO: renamed from: a */
    private Drawable f25555a;

    /* JADX INFO: renamed from: b */
    private String f25556b;

    /* JADX INFO: renamed from: c */
    private int f25557c;

    /* JADX INFO: renamed from: d */
    private String f25558d;

    /* JADX INFO: renamed from: e */
    private Drawable f25559e;

    /* JADX INFO: renamed from: f */
    private boolean f25560f;

    /* JADX INFO: renamed from: g */
    private String f25561g;

    public C5242a(int i10, String str, Drawable drawable, Drawable drawable2) {
        this.f25560f = false;
        this.f25557c = i10;
        this.f25558d = str;
        this.f25555a = drawable;
        this.f25559e = drawable2;
    }

    /* JADX INFO: renamed from: a */
    public void m24817a(String str) {
        this.f25556b = str;
    }

    public String toString() {
        return "GuidePanelModel{turnImage=" + this.f25555a + ", remainDist=" + this.f25557c + ", routeName='" + this.f25558d + "', nextTurnImage=" + this.f25559e + ", isFuzz=" + this.f25560f + ", fuzzText='" + this.f25561g + "', turnIconName='" + this.f25556b + "'}";
    }

    public C5242a(String str) {
        this.f25557c = -1;
        this.f25560f = true;
        this.f25561g = str;
    }
}
