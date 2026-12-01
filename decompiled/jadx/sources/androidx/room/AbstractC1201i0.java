package androidx.room;

import p451l5.InterfaceC15633b;

/* JADX INFO: renamed from: androidx.room.i0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1201i0 implements InterfaceC1203j0 {

    /* JADX INFO: renamed from: a */
    public final int f5590a;

    /* JADX INFO: renamed from: b */
    public final String f5591b;

    /* JADX INFO: renamed from: c */
    public final String f5592c;

    /* JADX INFO: renamed from: androidx.room.i0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final boolean f5593a;

        /* JADX INFO: renamed from: b */
        public final String f5594b;

        public a(boolean z10, String str) {
            this.f5593a = z10;
            this.f5594b = str;
        }
    }

    public AbstractC1201i0(int i10, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f5590a = i10;
        this.f5591b = str;
        this.f5592c = str2;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo6508a(InterfaceC15633b interfaceC15633b);

    /* JADX INFO: renamed from: b */
    public abstract void mo6509b(InterfaceC15633b interfaceC15633b);

    /* JADX INFO: renamed from: c */
    public final String m6510c() {
        return this.f5591b;
    }

    /* JADX INFO: renamed from: d */
    public final String m6511d() {
        return this.f5592c;
    }

    /* JADX INFO: renamed from: e */
    public final int m6512e() {
        return this.f5590a;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo6513f(InterfaceC15633b interfaceC15633b);

    /* JADX INFO: renamed from: g */
    public abstract void mo6514g(InterfaceC15633b interfaceC15633b);

    /* JADX INFO: renamed from: h */
    public abstract void mo6515h(InterfaceC15633b interfaceC15633b);

    /* JADX INFO: renamed from: i */
    public abstract void mo6516i(InterfaceC15633b interfaceC15633b);

    /* JADX INFO: renamed from: j */
    public abstract a mo6517j(InterfaceC15633b interfaceC15633b);
}
