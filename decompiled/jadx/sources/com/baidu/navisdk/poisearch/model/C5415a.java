package com.baidu.navisdk.poisearch.model;

import com.baidu.navisdk.model.datastruct.C4919y;
import com.baidu.navisdk.poisearch.view.interfaces.InterfaceC5418a;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.poisearch.model.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5415a {

    /* JADX INFO: renamed from: k */
    private static C5415a f26407k;

    /* JADX INFO: renamed from: a */
    private int f26408a = 0;

    /* JADX INFO: renamed from: b */
    private boolean f26409b = false;

    /* JADX INFO: renamed from: c */
    public boolean f26410c = false;

    /* JADX INFO: renamed from: d */
    private int f26411d = -1;

    /* JADX INFO: renamed from: e */
    private String f26412e = "";

    /* JADX INFO: renamed from: f */
    private String f26413f = "";

    /* JADX INFO: renamed from: g */
    private int f26414g = -1;

    /* JADX INFO: renamed from: h */
    private int f26415h = -1;

    /* JADX INFO: renamed from: i */
    private int f26416i = -1;

    /* JADX INFO: renamed from: j */
    public C4919y f26417j;

    /* JADX INFO: renamed from: k */
    public static C5415a m26041k() {
        if (f26407k == null) {
            f26407k = new C5415a();
        }
        return f26407k;
    }

    /* JADX INFO: renamed from: a */
    public void m26046a(boolean z10) {
        this.f26409b = z10;
    }

    /* JADX INFO: renamed from: b */
    public String m26047b() {
        return this.f26412e;
    }

    /* JADX INFO: renamed from: c */
    public void m26051c(int i10) {
        this.f26411d = i10;
    }

    /* JADX INFO: renamed from: d */
    public void m26053d(int i10) {
        this.f26408a = i10;
    }

    /* JADX INFO: renamed from: e */
    public int m26054e() {
        return this.f26411d;
    }

    /* JADX INFO: renamed from: f */
    public int m26056f() {
        return this.f26408a;
    }

    /* JADX INFO: renamed from: g */
    public int m26057g() {
        return this.f26416i;
    }

    /* JADX INFO: renamed from: h */
    public boolean m26058h() {
        return this.f26409b;
    }

    /* JADX INFO: renamed from: i */
    public void m26059i() {
        LogUtil.m37974e("BNNearbySearchModel", "reset");
        this.f26409b = false;
        this.f26410c = false;
        this.f26411d = -1;
        this.f26412e = "";
        this.f26413f = "";
        this.f26416i = -1;
        this.f26414g = -1;
        this.f26415h = -1;
        this.f26417j = null;
    }

    /* JADX INFO: renamed from: j */
    public void m26060j() {
        this.f26411d = -1;
    }

    /* JADX INFO: renamed from: a */
    public void m26044a(InterfaceC5418a interfaceC5418a) {
    }

    /* JADX INFO: renamed from: b */
    public void m26049b(String str) {
        this.f26413f = str;
    }

    /* JADX INFO: renamed from: c */
    public int m26050c() {
        return this.f26414g;
    }

    /* JADX INFO: renamed from: d */
    public String m26052d() {
        return this.f26413f;
    }

    /* JADX INFO: renamed from: e */
    public void m26055e(int i10) {
        this.f26416i = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m26045a(String str) {
        this.f26412e = str;
    }

    /* JADX INFO: renamed from: b */
    public void m26048b(int i10) {
        this.f26414g = i10;
    }

    /* JADX INFO: renamed from: a */
    public int m26042a() {
        return this.f26415h;
    }

    /* JADX INFO: renamed from: a */
    public void m26043a(int i10) {
        this.f26415h = i10;
    }
}
