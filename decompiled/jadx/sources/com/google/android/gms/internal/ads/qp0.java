package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class qp0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18466e f55088a;

    /* JADX INFO: renamed from: b */
    public final bq0 f55089b;

    /* JADX INFO: renamed from: e */
    public final String f55092e;

    /* JADX INFO: renamed from: f */
    public final String f55093f;

    /* JADX INFO: renamed from: d */
    public final Object f55091d = new Object();

    /* JADX INFO: renamed from: g */
    public long f55094g = -1;

    /* JADX INFO: renamed from: h */
    public long f55095h = -1;

    /* JADX INFO: renamed from: i */
    public long f55096i = 0;

    /* JADX INFO: renamed from: j */
    public long f55097j = -1;

    /* JADX INFO: renamed from: k */
    public long f55098k = -1;

    /* JADX INFO: renamed from: c */
    public final LinkedList f55090c = new LinkedList();

    public qp0(InterfaceC18466e interfaceC18466e, bq0 bq0Var, String str, String str2) {
        this.f55088a = interfaceC18466e;
        this.f55089b = bq0Var;
        this.f55092e = str;
        this.f55093f = str2;
    }

    /* JADX INFO: renamed from: a */
    public final void m54768a(zzm zzmVar) {
        synchronized (this.f55091d) {
            long jMo89627a = this.f55088a.mo89627a();
            this.f55097j = jMo89627a;
            this.f55089b.m47204e(zzmVar, jMo89627a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m54769b() {
        synchronized (this.f55091d) {
            this.f55089b.m47205f();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m54770c() {
        synchronized (this.f55091d) {
            this.f55089b.m47206g();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m54771d(long j10) {
        synchronized (this.f55091d) {
            try {
                this.f55098k = j10;
                if (j10 != -1) {
                    this.f55089b.m47200a(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m54772e() {
        synchronized (this.f55091d) {
            try {
                if (this.f55098k != -1 && this.f55094g == -1) {
                    this.f55094g = this.f55088a.mo89627a();
                    this.f55089b.m47200a(this);
                }
                this.f55089b.m47203d();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m54773f() {
        synchronized (this.f55091d) {
            try {
                if (this.f55098k != -1) {
                    pp0 pp0Var = new pp0(this);
                    pp0Var.m54346c();
                    this.f55090c.add(pp0Var);
                    this.f55096i++;
                    bq0 bq0Var = this.f55089b;
                    bq0Var.m47202c();
                    bq0Var.m47200a(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m54774g() {
        synchronized (this.f55091d) {
            try {
                if (this.f55098k != -1) {
                    LinkedList linkedList = this.f55090c;
                    if (!linkedList.isEmpty()) {
                        pp0 pp0Var = (pp0) linkedList.getLast();
                        if (pp0Var.m54344a() == -1) {
                            pp0Var.m54345b();
                            this.f55089b.m47200a(this);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m54775h(boolean z10) {
        synchronized (this.f55091d) {
            try {
                if (this.f55098k != -1) {
                    this.f55095h = this.f55088a.mo89627a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final Bundle m54776i() {
        Bundle bundle;
        synchronized (this.f55091d) {
            try {
                bundle = new Bundle();
                bundle.putString("seq_num", this.f55092e);
                bundle.putString("slotid", this.f55093f);
                bundle.putBoolean("ismediation", false);
                bundle.putLong("treq", this.f55097j);
                bundle.putLong("tresponse", this.f55098k);
                bundle.putLong("timp", this.f55094g);
                bundle.putLong("tload", this.f55095h);
                bundle.putLong("pcc", this.f55096i);
                bundle.putLong("tfetch", -1L);
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                Iterator it = this.f55090c.iterator();
                while (it.hasNext()) {
                    arrayList.add(((pp0) it.next()).m54347d());
                }
                bundle.putParcelableArrayList("tclick", arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: j */
    public final String m54777j() {
        return this.f55092e;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC18466e m54778k() {
        return this.f55088a;
    }
}
