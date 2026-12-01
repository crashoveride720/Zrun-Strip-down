package p679vb;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import com.umeng.analytics.pro.C11759a0;
import p456ld.C15703m0;

/* JADX INFO: renamed from: vb.t */
/* JADX INFO: loaded from: classes3.dex */
public final class C19315t {

    /* JADX INFO: renamed from: a */
    public final a f97594a;

    /* JADX INFO: renamed from: b */
    public int f97595b;

    /* JADX INFO: renamed from: c */
    public long f97596c;

    /* JADX INFO: renamed from: d */
    public long f97597d;

    /* JADX INFO: renamed from: e */
    public long f97598e;

    /* JADX INFO: renamed from: f */
    public long f97599f;

    /* JADX INFO: renamed from: vb.t$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final AudioTrack f97600a;

        /* JADX INFO: renamed from: b */
        public final AudioTimestamp f97601b = new AudioTimestamp();

        /* JADX INFO: renamed from: c */
        public long f97602c;

        /* JADX INFO: renamed from: d */
        public long f97603d;

        /* JADX INFO: renamed from: e */
        public long f97604e;

        public a(AudioTrack audioTrack) {
            this.f97600a = audioTrack;
        }

        /* JADX INFO: renamed from: a */
        public long m93334a() {
            return this.f97604e;
        }

        /* JADX INFO: renamed from: b */
        public long m93335b() {
            return this.f97601b.nanoTime / 1000;
        }

        /* JADX INFO: renamed from: c */
        public boolean m93336c() {
            boolean timestamp = this.f97600a.getTimestamp(this.f97601b);
            if (timestamp) {
                long j10 = this.f97601b.framePosition;
                if (this.f97603d > j10) {
                    this.f97602c++;
                }
                this.f97603d = j10;
                this.f97604e = j10 + (this.f97602c << 32);
            }
            return timestamp;
        }
    }

    public C19315t(AudioTrack audioTrack) {
        if (C15703m0.f83822a >= 19) {
            this.f97594a = new a(audioTrack);
            m93332g();
        } else {
            this.f97594a = null;
            m93333h(3);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m93326a() {
        if (this.f97595b == 4) {
            m93332g();
        }
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: b */
    public long m93327b() {
        a aVar = this.f97594a;
        if (aVar != null) {
            return aVar.m93334a();
        }
        return -1L;
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: c */
    public long m93328c() {
        a aVar = this.f97594a;
        if (aVar != null) {
            return aVar.m93335b();
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: d */
    public boolean m93329d() {
        return this.f97595b == 2;
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: e */
    public boolean m93330e(long j10) {
        a aVar = this.f97594a;
        if (aVar == null || j10 - this.f97598e < this.f97597d) {
            return false;
        }
        this.f97598e = j10;
        boolean zM93336c = aVar.m93336c();
        int i10 = this.f97595b;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            C11759a0.m64510a();
                            return false;
                        }
                    } else if (zM93336c) {
                        m93332g();
                        return zM93336c;
                    }
                } else if (!zM93336c) {
                    m93332g();
                    return zM93336c;
                }
            } else {
                if (!zM93336c) {
                    m93332g();
                    return zM93336c;
                }
                if (this.f97594a.m93334a() > this.f97599f) {
                    m93333h(2);
                    return zM93336c;
                }
            }
        } else {
            if (zM93336c) {
                if (this.f97594a.m93335b() < this.f97596c) {
                    return false;
                }
                this.f97599f = this.f97594a.m93334a();
                m93333h(1);
                return zM93336c;
            }
            if (j10 - this.f97596c > 500000) {
                m93333h(3);
            }
        }
        return zM93336c;
    }

    /* JADX INFO: renamed from: f */
    public void m93331f() {
        m93333h(4);
    }

    /* JADX INFO: renamed from: g */
    public void m93332g() {
        if (this.f97594a != null) {
            m93333h(0);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m93333h(int i10) {
        this.f97595b = i10;
        if (i10 == 0) {
            this.f97598e = 0L;
            this.f97599f = -1L;
            this.f97596c = System.nanoTime() / 1000;
            this.f97597d = 10000L;
            return;
        }
        if (i10 == 1) {
            this.f97597d = 10000L;
            return;
        }
        if (i10 == 2 || i10 == 3) {
            this.f97597d = 10000000L;
        } else if (i10 == 4) {
            this.f97597d = 500000L;
        } else {
            C11759a0.m64510a();
        }
    }
}
