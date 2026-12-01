package androidx.work;

import android.net.Network;
import android.net.Uri;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p431k6.InterfaceC15243a;
import p748y5.AbstractC20553u;
import p748y5.InterfaceC20538f;
import p748y5.InterfaceC20547o;

/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a */
    public UUID f5985a;

    /* JADX INFO: renamed from: b */
    public C1285b f5986b;

    /* JADX INFO: renamed from: c */
    public Set<String> f5987c;

    /* JADX INFO: renamed from: d */
    public C1283a f5988d;

    /* JADX INFO: renamed from: e */
    public int f5989e;

    /* JADX INFO: renamed from: f */
    public Executor f5990f;

    /* JADX INFO: renamed from: g */
    public InterfaceC15243a f5991g;

    /* JADX INFO: renamed from: h */
    public AbstractC20553u f5992h;

    /* JADX INFO: renamed from: i */
    public InterfaceC20547o f5993i;

    /* JADX INFO: renamed from: j */
    public InterfaceC20538f f5994j;

    /* JADX INFO: renamed from: androidx.work.WorkerParameters$a */
    public static class C1283a {

        /* JADX INFO: renamed from: a */
        public List<String> f5995a;

        /* JADX INFO: renamed from: b */
        public List<Uri> f5996b;

        /* JADX INFO: renamed from: c */
        public Network f5997c;

        public C1283a() {
            List list = Collections.EMPTY_LIST;
            this.f5995a = list;
            this.f5996b = list;
        }
    }

    public WorkerParameters(UUID uuid, C1285b c1285b, Collection<String> collection, C1283a c1283a, int i10, Executor executor, InterfaceC15243a interfaceC15243a, AbstractC20553u abstractC20553u, InterfaceC20547o interfaceC20547o, InterfaceC20538f interfaceC20538f) {
        this.f5985a = uuid;
        this.f5986b = c1285b;
        this.f5987c = new HashSet(collection);
        this.f5988d = c1283a;
        this.f5989e = i10;
        this.f5990f = executor;
        this.f5991g = interfaceC15243a;
        this.f5992h = abstractC20553u;
        this.f5993i = interfaceC20547o;
        this.f5994j = interfaceC20538f;
    }

    /* JADX INFO: renamed from: a */
    public Executor m6806a() {
        return this.f5990f;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC20538f m6807b() {
        return this.f5994j;
    }

    /* JADX INFO: renamed from: c */
    public UUID m6808c() {
        return this.f5985a;
    }

    /* JADX INFO: renamed from: d */
    public C1285b m6809d() {
        return this.f5986b;
    }

    /* JADX INFO: renamed from: e */
    public Network m6810e() {
        return this.f5988d.f5997c;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC20547o m6811f() {
        return this.f5993i;
    }

    /* JADX INFO: renamed from: g */
    public int m6812g() {
        return this.f5989e;
    }

    /* JADX INFO: renamed from: h */
    public Set<String> m6813h() {
        return this.f5987c;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC15243a m6814i() {
        return this.f5991g;
    }

    /* JADX INFO: renamed from: j */
    public List<String> m6815j() {
        return this.f5988d.f5995a;
    }

    /* JADX INFO: renamed from: k */
    public List<Uri> m6816k() {
        return this.f5988d.f5996b;
    }

    /* JADX INFO: renamed from: l */
    public AbstractC20553u m6817l() {
        return this.f5992h;
    }
}
