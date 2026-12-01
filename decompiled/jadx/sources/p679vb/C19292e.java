package p679vb;

import android.media.AudioAttributes;
import android.os.Bundle;
import p456ld.C15703m0;
import p640tb.InterfaceC18790i;

/* JADX INFO: renamed from: vb.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C19292e implements InterfaceC18790i {

    /* JADX INFO: renamed from: g */
    public static final C19292e f97464g = new d().m93204a();

    /* JADX INFO: renamed from: h */
    public static final InterfaceC18790i.a<C19292e> f97465h = new InterfaceC18790i.a() { // from class: vb.d
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C19292e.m93199a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f97466a;

    /* JADX INFO: renamed from: b */
    public final int f97467b;

    /* JADX INFO: renamed from: c */
    public final int f97468c;

    /* JADX INFO: renamed from: d */
    public final int f97469d;

    /* JADX INFO: renamed from: e */
    public final int f97470e;

    /* JADX INFO: renamed from: f */
    public AudioAttributes f97471f;

    /* JADX INFO: renamed from: vb.e$b */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static void m93202a(AudioAttributes.Builder builder, int i10) {
            builder.setAllowedCapturePolicy(i10);
        }
    }

    /* JADX INFO: renamed from: vb.e$c */
    public static final class c {
        /* JADX INFO: renamed from: a */
        public static void m93203a(AudioAttributes.Builder builder, int i10) {
            try {
                builder.getClass().getMethod("setSpatializationBehavior", Integer.TYPE).invoke(builder, Integer.valueOf(i10));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vb.e$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public int f97472a = 0;

        /* JADX INFO: renamed from: b */
        public int f97473b = 0;

        /* JADX INFO: renamed from: c */
        public int f97474c = 1;

        /* JADX INFO: renamed from: d */
        public int f97475d = 1;

        /* JADX INFO: renamed from: e */
        public int f97476e = 0;

        /* JADX INFO: renamed from: a */
        public C19292e m93204a() {
            return new C19292e(this.f97472a, this.f97473b, this.f97474c, this.f97475d, this.f97476e);
        }

        /* JADX INFO: renamed from: b */
        public d m93205b(int i10) {
            this.f97475d = i10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public d m93206c(int i10) {
            this.f97472a = i10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public d m93207d(int i10) {
            this.f97473b = i10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public d m93208e(int i10) {
            this.f97476e = i10;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public d m93209f(int i10) {
            this.f97474c = i10;
            return this;
        }
    }

    public C19292e(int i10, int i11, int i12, int i13, int i14) {
        this.f97466a = i10;
        this.f97467b = i11;
        this.f97468c = i12;
        this.f97469d = i13;
        this.f97470e = i14;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C19292e m93199a(Bundle bundle) {
        d dVar = new d();
        if (bundle.containsKey(m93200c(0))) {
            dVar.m93206c(bundle.getInt(m93200c(0)));
        }
        if (bundle.containsKey(m93200c(1))) {
            dVar.m93207d(bundle.getInt(m93200c(1)));
        }
        if (bundle.containsKey(m93200c(2))) {
            dVar.m93209f(bundle.getInt(m93200c(2)));
        }
        if (bundle.containsKey(m93200c(3))) {
            dVar.m93205b(bundle.getInt(m93200c(3)));
        }
        if (bundle.containsKey(m93200c(4))) {
            dVar.m93208e(bundle.getInt(m93200c(4)));
        }
        return dVar.m93204a();
    }

    /* JADX INFO: renamed from: c */
    private static String m93200c(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: b */
    public AudioAttributes m93201b() {
        if (this.f97471f == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f97466a).setFlags(this.f97467b).setUsage(this.f97468c);
            int i10 = C15703m0.f83822a;
            if (i10 >= 29) {
                b.m93202a(usage, this.f97469d);
            }
            if (i10 >= 32) {
                c.m93203a(usage, this.f97470e);
            }
            this.f97471f = usage.build();
        }
        return this.f97471f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C19292e.class == obj.getClass()) {
            C19292e c19292e = (C19292e) obj;
            if (this.f97466a == c19292e.f97466a && this.f97467b == c19292e.f97467b && this.f97468c == c19292e.f97468c && this.f97469d == c19292e.f97469d && this.f97470e == c19292e.f97470e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f97466a) * 31) + this.f97467b) * 31) + this.f97468c) * 31) + this.f97469d) * 31) + this.f97470e;
    }
}
