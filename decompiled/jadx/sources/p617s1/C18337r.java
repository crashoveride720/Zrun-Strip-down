package p617s1;

import java.util.Locale;
import p614rp.C18246q0;

/* JADX INFO: renamed from: s1.r */
/* JADX INFO: loaded from: classes.dex */
public final class C18337r {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC18336q f93581a = new e(null, false);

    /* JADX INFO: renamed from: b */
    public static final InterfaceC18336q f93582b = new e(null, true);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC18336q f93583c;

    /* JADX INFO: renamed from: d */
    public static final InterfaceC18336q f93584d;

    /* JADX INFO: renamed from: e */
    public static final InterfaceC18336q f93585e;

    /* JADX INFO: renamed from: f */
    public static final InterfaceC18336q f93586f;

    /* JADX INFO: renamed from: s1.r$a */
    public static class a implements c {

        /* JADX INFO: renamed from: b */
        public static final a f93587b = new a(true);

        /* JADX INFO: renamed from: a */
        public final boolean f93588a;

        public a(boolean z10) {
            this.f93588a = z10;
        }

        @Override // p617s1.C18337r.c
        /* JADX INFO: renamed from: a */
        public int mo88997a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z10 = false;
            while (i10 < i12) {
                int iM88995a = C18337r.m88995a(Character.getDirectionality(charSequence.charAt(i10)));
                if (iM88995a != 0) {
                    if (iM88995a != 1) {
                        continue;
                    } else if (!this.f93588a) {
                        return 1;
                    }
                    i10++;
                    z10 = z10;
                } else if (this.f93588a) {
                    return 0;
                }
                z10 = true;
                i10++;
                z10 = z10;
            }
            if (z10) {
                return this.f93588a ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: renamed from: s1.r$b */
    public static class b implements c {

        /* JADX INFO: renamed from: a */
        public static final b f93589a = new b();

        @Override // p617s1.C18337r.c
        /* JADX INFO: renamed from: a */
        public int mo88997a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int iM88996b = 2;
            while (i10 < i12 && iM88996b == 2) {
                iM88996b = C18337r.m88996b(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return iM88996b;
        }
    }

    /* JADX INFO: renamed from: s1.r$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        int mo88997a(CharSequence charSequence, int i10, int i11);
    }

    /* JADX INFO: renamed from: s1.r$d */
    public static abstract class d implements InterfaceC18336q {

        /* JADX INFO: renamed from: a */
        public final c f93590a;

        public d(c cVar) {
            this.f93590a = cVar;
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo88998a();

        /* JADX INFO: renamed from: b */
        public final boolean m88999b(CharSequence charSequence, int i10, int i11) {
            int iMo88997a = this.f93590a.mo88997a(charSequence, i10, i11);
            if (iMo88997a == 0) {
                return true;
            }
            if (iMo88997a != 1) {
                return mo88998a();
            }
            return false;
        }

        @Override // p617s1.InterfaceC18336q
        public boolean isRtl(CharSequence charSequence, int i10, int i11) {
            if (charSequence != null && i10 >= 0 && i11 >= 0 && charSequence.length() - i11 >= i10) {
                return this.f93590a == null ? mo88998a() : m88999b(charSequence, i10, i11);
            }
            C18246q0.m88765a();
            return false;
        }
    }

    /* JADX INFO: renamed from: s1.r$e */
    public static class e extends d {

        /* JADX INFO: renamed from: b */
        public final boolean f93591b;

        public e(c cVar, boolean z10) {
            super(cVar);
            this.f93591b = z10;
        }

        @Override // p617s1.C18337r.d
        /* JADX INFO: renamed from: a */
        public boolean mo88998a() {
            return this.f93591b;
        }
    }

    /* JADX INFO: renamed from: s1.r$f */
    public static class f extends d {

        /* JADX INFO: renamed from: b */
        public static final f f93592b = new f();

        public f() {
            super(null);
        }

        @Override // p617s1.C18337r.d
        /* JADX INFO: renamed from: a */
        public boolean mo88998a() {
            return C18338s.m89000a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f93589a;
        f93583c = new e(bVar, false);
        f93584d = new e(bVar, true);
        f93585e = new e(a.f93587b, false);
        f93586f = f.f93592b;
    }

    /* JADX INFO: renamed from: a */
    public static int m88995a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    public static int m88996b(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
