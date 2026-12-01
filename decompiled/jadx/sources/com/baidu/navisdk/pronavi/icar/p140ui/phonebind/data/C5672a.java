package com.baidu.navisdk.pronavi.icar.p140ui.phonebind.data;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.phonebind.data.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5672a {

    /* JADX INFO: renamed from: a */
    private int f27386a;

    /* JADX INFO: renamed from: b */
    private int f27387b;

    /* JADX INFO: renamed from: c */
    private int f27388c;

    /* JADX INFO: renamed from: d */
    private String f27389d;

    public C5672a(int i10, int i11, int i12, String str) {
        str.getClass();
        this.f27386a = i10;
        this.f27387b = i11;
        this.f27388c = i12;
        this.f27389d = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m27657a() {
        return this.f27388c;
    }

    /* JADX INFO: renamed from: b */
    public final String m27658b() {
        return this.f27389d;
    }

    /* JADX INFO: renamed from: c */
    public final int m27659c() {
        return this.f27387b;
    }

    /* JADX INFO: renamed from: d */
    public final int m27660d() {
        return this.f27386a;
    }

    public String toString() {
        return "RGPhoneCarBindData(routeResultType=" + this.f27386a + ", refreshType=" + this.f27387b + ", curEndNodeName='" + this.f27389d + "')";
    }
}
