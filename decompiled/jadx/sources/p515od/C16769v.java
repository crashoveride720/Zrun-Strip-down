package p515od;

import com.google.android.gms.ads.internal.client.zzfw;

/* JADX INFO: renamed from: od.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C16769v {

    /* JADX INFO: renamed from: a */
    public final boolean f87060a;

    /* JADX INFO: renamed from: b */
    public final boolean f87061b;

    /* JADX INFO: renamed from: c */
    public final boolean f87062c;

    /* JADX INFO: renamed from: od.v$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f87063a = true;

        /* JADX INFO: renamed from: b */
        public boolean f87064b = false;

        /* JADX INFO: renamed from: c */
        public boolean f87065c = false;

        /* JADX INFO: renamed from: a */
        public C16769v m83943a() {
            return new C16769v(this, null);
        }

        /* JADX INFO: renamed from: b */
        public a m83944b(boolean z10) {
            this.f87065c = z10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m83945c(boolean z10) {
            this.f87064b = z10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m83946d(boolean z10) {
            this.f87063a = z10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean m83947e() {
            return this.f87063a;
        }

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ boolean m83948f() {
            return this.f87064b;
        }

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ boolean m83949g() {
            return this.f87065c;
        }
    }

    public /* synthetic */ C16769v(a aVar, byte[] bArr) {
        this.f87060a = aVar.m83947e();
        this.f87061b = aVar.m83948f();
        this.f87062c = aVar.m83949g();
    }

    /* JADX INFO: renamed from: a */
    public boolean m83940a() {
        return this.f87062c;
    }

    /* JADX INFO: renamed from: b */
    public boolean m83941b() {
        return this.f87061b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m83942c() {
        return this.f87060a;
    }

    public C16769v(zzfw zzfwVar) {
        this.f87060a = zzfwVar.zza;
        this.f87061b = zzfwVar.zzb;
        this.f87062c = zzfwVar.zzc;
    }
}
