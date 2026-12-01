package p748y5;

import android.util.Log;

/* JADX INFO: renamed from: y5.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20542j {

    /* JADX INFO: renamed from: a */
    public static AbstractC20542j f101179a = null;

    /* JADX INFO: renamed from: b */
    public static final int f101180b = 20;

    /* JADX INFO: renamed from: y5.j$a */
    public static class a extends AbstractC20542j {

        /* JADX INFO: renamed from: c */
        public int f101181c;

        public a(int i10) {
            super(i10);
            this.f101181c = i10;
        }

        @Override // p748y5.AbstractC20542j
        /* JADX INFO: renamed from: a */
        public void mo96939a(String str, String str2, Throwable... thArr) {
            if (this.f101181c <= 3) {
                if (thArr == null || thArr.length < 1) {
                    Log.d(str, str2);
                } else {
                    Log.d(str, str2, thArr[0]);
                }
            }
        }

        @Override // p748y5.AbstractC20542j
        /* JADX INFO: renamed from: b */
        public void mo96940b(String str, String str2, Throwable... thArr) {
            if (this.f101181c <= 6) {
                if (thArr == null || thArr.length < 1) {
                    Log.e(str, str2);
                } else {
                    Log.e(str, str2, thArr[0]);
                }
            }
        }

        @Override // p748y5.AbstractC20542j
        /* JADX INFO: renamed from: d */
        public void mo96941d(String str, String str2, Throwable... thArr) {
            if (this.f101181c <= 4) {
                if (thArr == null || thArr.length < 1) {
                    Log.i(str, str2);
                } else {
                    Log.i(str, str2, thArr[0]);
                }
            }
        }

        @Override // p748y5.AbstractC20542j
        /* JADX INFO: renamed from: g */
        public void mo96942g(String str, String str2, Throwable... thArr) {
            if (this.f101181c <= 2) {
                if (thArr == null || thArr.length < 1) {
                    Log.v(str, str2);
                } else {
                    Log.v(str, str2, thArr[0]);
                }
            }
        }

        @Override // p748y5.AbstractC20542j
        /* JADX INFO: renamed from: h */
        public void mo96943h(String str, String str2, Throwable... thArr) {
            if (this.f101181c <= 5) {
                if (thArr == null || thArr.length < 1) {
                    Log.w(str, str2);
                } else {
                    Log.w(str, str2, thArr[0]);
                }
            }
        }
    }

    public AbstractC20542j(int i10) {
    }

    /* JADX INFO: renamed from: c */
    public static synchronized AbstractC20542j m96936c() {
        try {
            if (f101179a == null) {
                f101179a = new a(3);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f101179a;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized void m96937e(AbstractC20542j abstractC20542j) {
        f101179a = abstractC20542j;
    }

    /* JADX INFO: renamed from: f */
    public static String m96938f(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        int i10 = f101180b;
        if (length >= i10) {
            sb2.append(str.substring(0, i10));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo96939a(String str, String str2, Throwable... thArr);

    /* JADX INFO: renamed from: b */
    public abstract void mo96940b(String str, String str2, Throwable... thArr);

    /* JADX INFO: renamed from: d */
    public abstract void mo96941d(String str, String str2, Throwable... thArr);

    /* JADX INFO: renamed from: g */
    public abstract void mo96942g(String str, String str2, Throwable... thArr);

    /* JADX INFO: renamed from: h */
    public abstract void mo96943h(String str, String str2, Throwable... thArr);
}
