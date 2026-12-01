package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class n73 {

    /* JADX INFO: renamed from: a */
    public final m73 f53160a = new m73();

    /* JADX INFO: renamed from: b */
    public int f53161b;

    /* JADX INFO: renamed from: c */
    public int f53162c;

    /* JADX INFO: renamed from: d */
    public int f53163d;

    /* JADX INFO: renamed from: e */
    public int f53164e;

    /* JADX INFO: renamed from: f */
    public int f53165f;

    /* JADX INFO: renamed from: a */
    public final void m53295a() {
        this.f53163d++;
    }

    /* JADX INFO: renamed from: b */
    public final void m53296b() {
        this.f53164e++;
    }

    /* JADX INFO: renamed from: c */
    public final void m53297c() {
        this.f53161b++;
        this.f53160a.f52479a = true;
    }

    /* JADX INFO: renamed from: d */
    public final void m53298d() {
        this.f53162c++;
        this.f53160a.f52480b = true;
    }

    /* JADX INFO: renamed from: e */
    public final void m53299e() {
        this.f53165f++;
    }

    /* JADX INFO: renamed from: f */
    public final m73 m53300f() {
        m73 m73Var = this.f53160a;
        m73 m73VarClone = m73Var.clone();
        m73Var.f52479a = false;
        m73Var.f52480b = false;
        return m73VarClone;
    }

    /* JADX INFO: renamed from: g */
    public final String m53301g() {
        return "\n\tPool does not exist: " + this.f53163d + "\n\tNew pools created: " + this.f53161b + "\n\tPools removed: " + this.f53162c + "\n\tEntries added: " + this.f53165f + "\n\tNo entries retrieved: " + this.f53164e + "\n";
    }
}
