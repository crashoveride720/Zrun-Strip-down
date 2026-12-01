package com.baidu.navisdk.p159ui.routeguide.model;

import android.os.Handler;
import android.text.TextUtils;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.e */
/* JADX INFO: loaded from: classes3.dex */
public class C6934e {

    /* JADX INFO: renamed from: g */
    private List<C6888i.k> f33598g;

    /* JADX INFO: renamed from: a */
    private C6888i f33592a = null;

    /* JADX INFO: renamed from: b */
    private String f33593b = null;

    /* JADX INFO: renamed from: c */
    private int f33594c = 0;

    /* JADX INFO: renamed from: d */
    private String f33595d = null;

    /* JADX INFO: renamed from: e */
    private String f33596e = null;

    /* JADX INFO: renamed from: f */
    private int f33597f = 0;

    /* JADX INFO: renamed from: h */
    private C6888i.l f33599h = null;

    /* JADX INFO: renamed from: i */
    private boolean f33600i = false;

    /* JADX INFO: renamed from: j */
    public Handler f33601j = null;

    /* JADX INFO: renamed from: k */
    private int f33602k = 0;

    /* JADX INFO: renamed from: l */
    private boolean f33603l = false;

    /* JADX INFO: renamed from: m */
    private boolean f33604m = false;

    /* JADX INFO: renamed from: n */
    private boolean f33605n = true;

    /* JADX INFO: renamed from: a */
    public C6934e m36499a(C6888i c6888i) {
        this.f33592a = c6888i;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C6934e m36504b(String str) {
        this.f33593b = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C6934e m36508c(String str) {
        this.f33595d = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public int m36510d() {
        return this.f33597f;
    }

    /* JADX INFO: renamed from: e */
    public String m36511e() {
        return this.f33595d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6935f) {
            C6935f c6935f = (C6935f) obj;
            if (!TextUtils.isEmpty(this.f33593b) && !TextUtils.isEmpty(c6935f.f33608b)) {
                return this.f33593b.equals(c6935f.f33608b);
            }
        }
        return super.equals(obj);
    }

    /* JADX INFO: renamed from: f */
    public int m36512f() {
        return this.f33602k;
    }

    /* JADX INFO: renamed from: g */
    public C6888i.l m36513g() {
        return this.f33599h;
    }

    /* JADX INFO: renamed from: h */
    public C6888i m36514h() {
        return this.f33592a;
    }

    /* JADX INFO: renamed from: i */
    public boolean m36515i() {
        return this.f33605n;
    }

    /* JADX INFO: renamed from: j */
    public boolean m36516j() {
        return this.f33603l;
    }

    /* JADX INFO: renamed from: k */
    public boolean m36517k() {
        return this.f33604m;
    }

    /* JADX INFO: renamed from: l */
    public boolean m36518l() {
        return this.f33600i;
    }

    /* JADX INFO: renamed from: m */
    public void m36519m() {
        this.f33592a = null;
        this.f33593b = null;
        this.f33594c = 0;
        this.f33595d = null;
        this.f33596e = null;
        this.f33597f = 0;
        this.f33602k = 0;
        this.f33600i = false;
        Handler handler = this.f33601j;
        if (handler != null) {
            handler.removeMessages(1000);
        }
        this.f33601j = null;
        this.f33598g = null;
        this.f33599h = null;
        this.f33603l = false;
        this.f33604m = false;
    }

    /* JADX INFO: renamed from: a */
    public int m36496a() {
        return this.f33594c;
    }

    /* JADX INFO: renamed from: b */
    public C6934e m36503b(int i10) {
        return this;
    }

    /* JADX INFO: renamed from: c */
    public String m36509c() {
        return this.f33596e;
    }

    /* JADX INFO: renamed from: a */
    public C6934e m36497a(int i10) {
        this.f33594c = i10;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public List<C6888i.k> m36506b() {
        return this.f33598g;
    }

    /* JADX INFO: renamed from: c */
    public C6934e m36507c(int i10) {
        this.f33602k = i10;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6934e m36500a(String str) {
        this.f33596e = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C6934e m36505b(boolean z10) {
        this.f33605n = z10;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6934e m36501a(List<C6888i.k> list) {
        this.f33598g = list;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6934e m36498a(C6888i.l lVar) {
        this.f33599h = lVar;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6934e m36502a(boolean z10) {
        this.f33603l = z10;
        return this;
    }
}
