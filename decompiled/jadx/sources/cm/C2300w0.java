package cm;

import androidx.databinding.C0886a;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: cm.w0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2300w0 extends C0886a {

    /* JADX INFO: renamed from: a */
    public final String f10353a;

    /* JADX INFO: renamed from: b */
    public final String f10354b;

    /* JADX INFO: renamed from: c */
    public final String f10355c;

    /* JADX INFO: renamed from: d */
    public final String f10356d;

    /* JADX INFO: renamed from: e */
    public final String f10357e;

    /* JADX INFO: renamed from: f */
    public String f10358f;

    /* JADX INFO: renamed from: g */
    public boolean f10359g;

    /* JADX INFO: renamed from: h */
    public int f10360h;

    /* JADX INFO: renamed from: i */
    public boolean f10361i;

    public /* synthetic */ C2300w0(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, int i10, boolean z11, int i11, C15509j c15509j) {
        this(str, str2, str3, str4, str5, (i11 & 32) != 0 ? "00:00" : str6, (i11 & 64) != 0 ? false : z10, (i11 & 128) != 0 ? 0 : i10, (i11 & 256) != 0 ? false : z11);
    }

    /* JADX INFO: renamed from: a */
    public final String m9614a() {
        return this.f10358f;
    }

    /* JADX INFO: renamed from: b */
    public final String m9615b() {
        return this.f10355c;
    }

    /* JADX INFO: renamed from: e */
    public final String m9616e() {
        return this.f10356d;
    }

    /* JADX INFO: renamed from: f */
    public final String m9617f() {
        return this.f10357e;
    }

    /* JADX INFO: renamed from: g */
    public final String m9618g() {
        return this.f10353a;
    }

    /* JADX INFO: renamed from: h */
    public final int m9619h() {
        return this.f10360h;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m9620i() {
        return this.f10361i;
    }

    /* JADX INFO: renamed from: j */
    public final String m9621j() {
        return this.f10354b;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m9622k() {
        return this.f10359g;
    }

    /* JADX INFO: renamed from: l */
    public final void m9623l(String str) {
        str.getClass();
        if (C15526s.m79938b(this.f10358f, str)) {
            return;
        }
        this.f10358f = str;
        notifyChange();
    }

    /* JADX INFO: renamed from: m */
    public final void m9624m(boolean z10) {
        if (this.f10359g != z10) {
            this.f10359g = z10;
            notifyChange();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m9625n(int i10) {
        if (this.f10360h != i10) {
            this.f10360h = i10;
            notifyChange();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m9626o(boolean z10) {
        if (this.f10361i != z10) {
            this.f10361i = z10;
            notifyChange();
        }
    }

    public C2300w0(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, int i10, boolean z11) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.f10353a = str;
        this.f10354b = str2;
        this.f10355c = str3;
        this.f10356d = str4;
        this.f10357e = str5;
        this.f10358f = str6;
        this.f10359g = z10;
        this.f10360h = i10;
        this.f10361i = z11;
    }
}
