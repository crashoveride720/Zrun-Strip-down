package com.baidu.navisdk.module.newguide.settings.shortcut.beans;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.beans.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5155a {

    /* JADX INFO: renamed from: a */
    public int f24889a;

    /* JADX INFO: renamed from: b */
    public String f24890b;

    /* JADX INFO: renamed from: c */
    public int f24891c;

    /* JADX INFO: renamed from: d */
    public int f24892d;

    /* JADX INFO: renamed from: e */
    public int f24893e;

    /* JADX INFO: renamed from: f */
    public a f24894f;

    /* JADX INFO: renamed from: g */
    public boolean f24895g;

    /* JADX INFO: renamed from: h */
    public String f24896h;

    /* JADX INFO: renamed from: i */
    public String f24897i;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.beans.a$a */
    public static class a {
    }

    public C5155a() {
        this.f24889a = 0;
        this.f24892d = -1;
        this.f24893e = 0;
        this.f24895g = false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C5155a.class == obj.getClass() && this.f24889a == ((C5155a) obj).f24889a;
    }

    public int hashCode() {
        return this.f24889a;
    }

    public String toString() {
        return "RGShortcutFunData{id=" + this.f24889a + ", title='" + this.f24890b + "', drawableRes=" + this.f24891c + ", tipType=" + this.f24893e + ", tip=" + this.f24894f + ", position=" + this.f24892d + ", isAdded=" + this.f24895g + '}';
    }

    public C5155a(int i10) {
        this.f24892d = -1;
        this.f24893e = 0;
        this.f24895g = false;
        this.f24889a = i10;
    }
}
