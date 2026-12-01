package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.fk */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC8971fk implements Comparable {

    /* JADX INFO: renamed from: a */
    public final C9381qk f47620a;

    /* JADX INFO: renamed from: b */
    public final int f47621b;

    /* JADX INFO: renamed from: c */
    public final String f47622c;

    /* JADX INFO: renamed from: d */
    public final int f47623d;

    /* JADX INFO: renamed from: e */
    public final Object f47624e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC9119jk f47625f;

    /* JADX INFO: renamed from: g */
    public Integer f47626g;

    /* JADX INFO: renamed from: h */
    public C9083ik f47627h;

    /* JADX INFO: renamed from: i */
    public boolean f47628i;

    /* JADX INFO: renamed from: j */
    public C9268nj f47629j;

    /* JADX INFO: renamed from: k */
    public InterfaceC8897dk f47630k;

    /* JADX INFO: renamed from: l */
    public final C9454sj f47631l;

    public AbstractC8971fk(int i10, String str, InterfaceC9119jk interfaceC9119jk) {
        Uri uri;
        String host;
        this.f47620a = C9381qk.f55034c ? new C9381qk() : null;
        this.f47624e = new Object();
        int iHashCode = 0;
        this.f47628i = false;
        this.f47629j = null;
        this.f47621b = i10;
        this.f47622c = str;
        this.f47625f = interfaceC9119jk;
        this.f47631l = new C9454sj(2500, 1, 1.0f);
        if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null && (host = uri.getHost()) != null) {
            iHashCode = host.hashCode();
        }
        this.f47623d = iHashCode;
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ C9381qk m49300A() {
        return this.f47620a;
    }

    /* JADX INFO: renamed from: B */
    public final C9454sj m49301B() {
        return this.f47631l;
    }

    /* JADX INFO: renamed from: a */
    public final int m49302a() {
        return this.f47623d;
    }

    /* JADX INFO: renamed from: b */
    public final void m49303b(String str) {
        if (C9381qk.f55034c) {
            this.f47620a.m54718a(str, Thread.currentThread().getId());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m49304c(String str) {
        C9083ik c9083ik = this.f47627h;
        if (c9083ik != null) {
            c9083ik.m50747c(this);
        }
        if (C9381qk.f55034c) {
            long id2 = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new RunnableC8859ck(this, str, id2));
                return;
            }
            C9381qk c9381qk = this.f47620a;
            c9381qk.m54718a(str, id2);
            c9381qk.m54719b(toString());
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f47626g.intValue() - ((AbstractC8971fk) obj).f47626g.intValue();
    }

    /* JADX INFO: renamed from: d */
    public final void m49305d(int i10) {
        C9083ik c9083ik = this.f47627h;
        if (c9083ik != null) {
            c9083ik.m50748d(this, i10);
        }
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC8971fk m49306e(C9083ik c9083ik) {
        this.f47627h = c9083ik;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC8971fk m49307f(int i10) {
        this.f47626g = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final String m49308g() {
        return this.f47622c;
    }

    /* JADX INFO: renamed from: h */
    public final String m49309h() {
        int i10 = this.f47621b;
        String str = this.f47622c;
        if (i10 == 0) {
            return str;
        }
        String string = Integer.toString(1);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 1 + String.valueOf(str).length());
        sb2.append(string);
        sb2.append("-");
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: k */
    public final int m49310k() {
        return this.f47621b;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC8971fk m49311l(C9268nj c9268nj) {
        this.f47629j = c9268nj;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final C9268nj m49312m() {
        return this.f47629j;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m49313n() {
        synchronized (this.f47624e) {
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public Map mo49314o() throws C9230mj {
        return Collections.EMPTY_MAP;
    }

    /* JADX INFO: renamed from: q */
    public byte[] mo49315q() throws C9230mj {
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final int m49316r() {
        return this.f47631l.m55726a();
    }

    /* JADX INFO: renamed from: s */
    public final void m49317s() {
        synchronized (this.f47624e) {
            this.f47628i = true;
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m49318t() {
        boolean z10;
        synchronized (this.f47624e) {
            z10 = this.f47628i;
        }
        return z10;
    }

    public final String toString() {
        String strValueOf = String.valueOf(Integer.toHexString(this.f47623d));
        m49313n();
        Integer num = this.f47626g;
        String str = this.f47622c;
        int length = String.valueOf(str).length();
        int length2 = String.valueOf(num).length();
        String strConcat = "0x".concat(strValueOf);
        StringBuilder sb2 = new StringBuilder(length + 5 + strConcat.length() + 8 + length2);
        sb2.append("[ ] ");
        sb2.append(str);
        sb2.append(" ");
        sb2.append(strConcat);
        sb2.append(" NORMAL ");
        sb2.append(num);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public abstract C9194lk mo49319u(C8785ak c8785ak);

    /* JADX INFO: renamed from: v */
    public abstract void mo49320v(Object obj);

    /* JADX INFO: renamed from: w */
    public final void m49321w(C9306ok c9306ok) {
        InterfaceC9119jk interfaceC9119jk;
        synchronized (this.f47624e) {
            interfaceC9119jk = this.f47625f;
        }
        interfaceC9119jk.mo51385a(c9306ok);
    }

    /* JADX INFO: renamed from: x */
    public final void m49322x(InterfaceC8897dk interfaceC8897dk) {
        synchronized (this.f47624e) {
            this.f47630k = interfaceC8897dk;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m49323y(C9194lk c9194lk) {
        InterfaceC8897dk interfaceC8897dk;
        synchronized (this.f47624e) {
            interfaceC8897dk = this.f47630k;
        }
        if (interfaceC8897dk != null) {
            interfaceC8897dk.mo48256b(this, c9194lk);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m49324z() {
        InterfaceC8897dk interfaceC8897dk;
        synchronized (this.f47624e) {
            interfaceC8897dk = this.f47630k;
        }
        if (interfaceC8897dk != null) {
            interfaceC8897dk.mo48255a(this);
        }
    }
}
