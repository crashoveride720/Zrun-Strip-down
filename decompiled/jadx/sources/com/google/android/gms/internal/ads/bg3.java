package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class bg3 {

    /* JADX INFO: renamed from: a */
    public final pg3 f44449a;

    /* JADX INFO: renamed from: b */
    public final WebView f44450b;

    /* JADX INFO: renamed from: c */
    public final List f44451c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final Map f44452d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final String f44453e;

    /* JADX INFO: renamed from: f */
    public final String f44454f;

    /* JADX INFO: renamed from: g */
    public final cg3 f44455g;

    public bg3(pg3 pg3Var, WebView webView, String str, List list, String str2, String str3, cg3 cg3Var, qg3 qg3Var) {
        this.f44449a = pg3Var;
        this.f44450b = webView;
        this.f44455g = cg3Var;
        this.f44454f = str2;
        this.f44453e = str3;
    }

    /* JADX INFO: renamed from: a */
    public static bg3 m46961a(pg3 pg3Var, WebView webView, String str, String str2) {
        if (str2 != null) {
            si3.m55721d(str2, 256, "CustomReferenceData is greater than 256 characters");
        }
        return new bg3(pg3Var, webView, null, null, str, str2, cg3.HTML, null);
    }

    /* JADX INFO: renamed from: b */
    public static bg3 m46962b(pg3 pg3Var, WebView webView, String str, String str2) {
        si3.m55721d("", 256, "CustomReferenceData is greater than 256 characters");
        return new bg3(pg3Var, webView, null, null, str, "", cg3.JAVASCRIPT, null);
    }

    /* JADX INFO: renamed from: c */
    public final pg3 m46963c() {
        return this.f44449a;
    }

    /* JADX INFO: renamed from: d */
    public final List m46964d() {
        return Collections.unmodifiableList(this.f44451c);
    }

    /* JADX INFO: renamed from: e */
    public final Map m46965e() {
        return Collections.unmodifiableMap(this.f44452d);
    }

    /* JADX INFO: renamed from: f */
    public final WebView m46966f() {
        return this.f44450b;
    }

    /* JADX INFO: renamed from: g */
    public final String m46967g() {
        return this.f44454f;
    }

    /* JADX INFO: renamed from: h */
    public final String m46968h() {
        return this.f44453e;
    }

    /* JADX INFO: renamed from: i */
    public final cg3 m46969i() {
        return this.f44455g;
    }
}
