package com.baidu.navisdk.poisearch.model;

import com.baidu.navisdk.model.datastruct.C4913s;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.model.datastruct.destrec.C4893i;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;

/* JADX INFO: renamed from: com.baidu.navisdk.poisearch.model.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5416b {

    /* JADX INFO: renamed from: o */
    private static C5416b f26418o;

    /* JADX INFO: renamed from: a */
    private GeoPoint f26419a = null;

    /* JADX INFO: renamed from: b */
    private C4918x f26420b = null;

    /* JADX INFO: renamed from: c */
    private C4913s f26421c = null;

    /* JADX INFO: renamed from: d */
    private C4878b f26422d = null;

    /* JADX INFO: renamed from: e */
    private C5249e f26423e = null;

    /* JADX INFO: renamed from: f */
    private C4893i f26424f = null;

    /* JADX INFO: renamed from: g */
    private boolean f26425g = false;

    /* JADX INFO: renamed from: h */
    private boolean f26426h = false;

    /* JADX INFO: renamed from: i */
    private boolean f26427i = false;

    /* JADX INFO: renamed from: j */
    private boolean f26428j = false;

    /* JADX INFO: renamed from: k */
    private boolean f26429k = false;

    /* JADX INFO: renamed from: l */
    private GeoPoint f26430l = null;

    /* JADX INFO: renamed from: m */
    private String f26431m = null;

    /* JADX INFO: renamed from: n */
    private boolean f26432n = false;

    private C5416b() {
    }

    /* JADX INFO: renamed from: p */
    public static C5416b m26061p() {
        if (f26418o == null) {
            f26418o = new C5416b();
        }
        return f26418o;
    }

    /* JADX INFO: renamed from: a */
    public void m26069a(GeoPoint geoPoint, String str) {
        this.f26430l = geoPoint;
        this.f26431m = str;
    }

    /* JADX INFO: renamed from: b */
    public void m26073b(boolean z10) {
        this.f26426h = z10;
    }

    /* JADX INFO: renamed from: c */
    public void m26075c(boolean z10) {
        this.f26428j = z10;
    }

    /* JADX INFO: renamed from: d */
    public void m26077d(boolean z10) {
        this.f26429k = z10;
    }

    /* JADX INFO: renamed from: e */
    public void m26079e(boolean z10) {
        this.f26425g = z10;
    }

    /* JADX INFO: renamed from: f */
    public void m26081f(boolean z10) {
        this.f26432n = z10;
    }

    /* JADX INFO: renamed from: g */
    public String m26082g() {
        return this.f26431m;
    }

    /* JADX INFO: renamed from: h */
    public C4913s m26083h() {
        return this.f26421c;
    }

    /* JADX INFO: renamed from: i */
    public boolean m26084i() {
        return this.f26427i;
    }

    /* JADX INFO: renamed from: j */
    public boolean m26085j() {
        return this.f26426h;
    }

    /* JADX INFO: renamed from: k */
    public boolean m26086k() {
        return this.f26428j;
    }

    /* JADX INFO: renamed from: l */
    public boolean m26087l() {
        return this.f26429k;
    }

    /* JADX INFO: renamed from: m */
    public boolean m26088m() {
        return this.f26425g;
    }

    /* JADX INFO: renamed from: n */
    public boolean m26089n() {
        return this.f26432n;
    }

    /* JADX INFO: renamed from: o */
    public void m26090o() {
        LogUtil.m37974e("BNPickPointModel", "reset");
        this.f26420b = null;
        this.f26419a = null;
        this.f26425g = false;
        this.f26426h = false;
        this.f26428j = false;
        this.f26430l = null;
        this.f26432n = false;
        this.f26422d = null;
        this.f26423e = null;
        this.f26424f = null;
    }

    /* JADX INFO: renamed from: b */
    public C5249e m26072b() {
        return this.f26423e;
    }

    /* JADX INFO: renamed from: c */
    public C4878b m26074c() {
        return this.f26422d;
    }

    /* JADX INFO: renamed from: d */
    public C4893i m26076d() {
        return this.f26424f;
    }

    /* JADX INFO: renamed from: e */
    public GeoPoint m26078e() {
        return this.f26419a;
    }

    /* JADX INFO: renamed from: f */
    public GeoPoint m26080f() {
        return this.f26430l;
    }

    /* JADX INFO: renamed from: a */
    public void m26071a(boolean z10) {
        this.f26427i = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m26068a(GeoPoint geoPoint) {
        this.f26419a = geoPoint;
    }

    /* JADX INFO: renamed from: a */
    public void m26066a(C4918x c4918x) {
        this.f26420b = c4918x;
    }

    /* JADX INFO: renamed from: a */
    public C4918x m26062a() {
        return this.f26420b;
    }

    /* JADX INFO: renamed from: a */
    public void m26065a(C4913s c4913s) {
        this.f26421c = c4913s;
    }

    /* JADX INFO: renamed from: a */
    public void m26063a(C4878b c4878b) {
        this.f26422d = c4878b;
    }

    /* JADX INFO: renamed from: a */
    public void m26067a(C5249e c5249e) {
        this.f26423e = c5249e;
    }

    /* JADX INFO: renamed from: a */
    public void m26064a(C4893i c4893i) {
        this.f26424f = c4893i;
    }

    /* JADX INFO: renamed from: a */
    public void m26070a(String str) {
    }
}
