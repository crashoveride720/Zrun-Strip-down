package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public class ch5 implements Iterator, Closeable, InterfaceC9456sl {

    /* JADX INFO: renamed from: g */
    public static final InterfaceC9419rl f45330g = new bh5("eof ");

    /* JADX INFO: renamed from: a */
    public InterfaceC9307ol f45331a;

    /* JADX INFO: renamed from: b */
    public dh5 f45332b;

    /* JADX INFO: renamed from: c */
    public InterfaceC9419rl f45333c = null;

    /* JADX INFO: renamed from: d */
    public long f45334d = 0;

    /* JADX INFO: renamed from: e */
    public long f45335e = 0;

    /* JADX INFO: renamed from: f */
    public final List f45336f = new ArrayList();

    static {
        jh5.m51366b(ch5.class);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    /* JADX INFO: renamed from: g */
    public final List m47784g() {
        return (this.f45332b == null || this.f45333c == f45330g) ? this.f45336f : new ih5(this.f45336f, this);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        InterfaceC9419rl interfaceC9419rl = this.f45333c;
        if (interfaceC9419rl == f45330g) {
            return false;
        }
        if (interfaceC9419rl != null) {
            return true;
        }
        try {
            this.f45333c = next();
            return true;
        } catch (NoSuchElementException unused) {
            this.f45333c = f45330g;
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m47785j(dh5 dh5Var, long j10, InterfaceC9307ol interfaceC9307ol) throws IOException {
        this.f45332b = dh5Var;
        this.f45334d = dh5Var.zzc();
        dh5Var.mo48227f(dh5Var.zzc() + j10);
        this.f45335e = dh5Var.zzc();
        this.f45331a = interfaceC9307ol;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9419rl next() {
        InterfaceC9419rl interfaceC9419rlMo53505a;
        InterfaceC9419rl interfaceC9419rl = this.f45333c;
        if (interfaceC9419rl != null && interfaceC9419rl != f45330g) {
            this.f45333c = null;
            return interfaceC9419rl;
        }
        dh5 dh5Var = this.f45332b;
        if (dh5Var == null || this.f45334d >= this.f45335e) {
            this.f45333c = f45330g;
            C18109a0.m88300a();
            return null;
        }
        try {
            synchronized (dh5Var) {
                this.f45332b.mo48227f(this.f45334d);
                interfaceC9419rlMo53505a = this.f45331a.mo53505a(this.f45332b, this);
                this.f45334d = this.f45332b.zzc();
            }
            return interfaceC9419rlMo53505a;
        } catch (EOFException unused) {
            C18109a0.m88300a();
            return null;
        } catch (IOException unused2) {
            C18109a0.m88300a();
            return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("[");
        int i10 = 0;
        while (true) {
            List list = this.f45336f;
            if (i10 >= list.size()) {
                sb2.append("]");
                return sb2.toString();
            }
            if (i10 > 0) {
                sb2.append(";");
            }
            sb2.append(((InterfaceC9419rl) list.get(i10)).toString());
            i10++;
        }
    }
}
