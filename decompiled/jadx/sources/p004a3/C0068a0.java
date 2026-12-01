package p004a3;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import com.umeng.analytics.pro.C11759a0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: a3.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0068a0 {

    /* JADX INFO: renamed from: a */
    public final a f190a;

    /* JADX INFO: renamed from: b */
    public final int f191b;

    /* JADX INFO: renamed from: c */
    public final C0071b0.a f192c;

    /* JADX INFO: renamed from: d */
    public int f193d;

    /* JADX INFO: renamed from: e */
    public long f194e;

    /* JADX INFO: renamed from: f */
    public long f195f;

    /* JADX INFO: renamed from: g */
    public long f196g;

    /* JADX INFO: renamed from: h */
    public long f197h;

    /* JADX INFO: renamed from: i */
    public long f198i;

    /* JADX INFO: renamed from: a3.a0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final AudioTrack f199a;

        /* JADX INFO: renamed from: b */
        public final AudioTimestamp f200b = new AudioTimestamp();

        /* JADX INFO: renamed from: c */
        public long f201c;

        /* JADX INFO: renamed from: d */
        public long f202d;

        /* JADX INFO: renamed from: e */
        public long f203e;

        /* JADX INFO: renamed from: f */
        public boolean f204f;

        /* JADX INFO: renamed from: g */
        public long f205g;

        public a(AudioTrack audioTrack) {
            this.f199a = audioTrack;
        }

        /* JADX INFO: renamed from: a */
        public void m285a() {
            this.f204f = true;
        }

        /* JADX INFO: renamed from: b */
        public long m286b() {
            return this.f203e;
        }

        /* JADX INFO: renamed from: c */
        public long m287c() {
            return this.f200b.nanoTime / 1000;
        }

        /* JADX INFO: renamed from: d */
        public boolean m288d() {
            boolean timestamp = this.f199a.getTimestamp(this.f200b);
            if (timestamp) {
                long j10 = this.f200b.framePosition;
                long j11 = this.f202d;
                if (j11 > j10) {
                    if (this.f204f) {
                        this.f205g += j11;
                        this.f204f = false;
                    } else {
                        this.f201c++;
                    }
                }
                this.f202d = j10;
                this.f203e = j10 + this.f205g + (this.f201c << 32);
            }
            return timestamp;
        }
    }

    public C0068a0(AudioTrack audioTrack, C0071b0.a aVar) {
        this.f190a = new a(audioTrack);
        this.f191b = audioTrack.getSampleRate();
        this.f192c = aVar;
        m283j();
    }

    /* JADX INFO: renamed from: a */
    public final void m274a(long j10, float f10, long j11) {
        long jM287c = this.f190a.m287c();
        long jM275b = m275b(j10, f10);
        if (Math.abs(jM287c - j10) > 5000000) {
            this.f192c.mo325e(this.f190a.m286b(), jM287c, j10, j11);
            m284k(4);
        } else if (Math.abs(jM275b - j11) > 5000000) {
            this.f192c.mo324d(this.f190a.m286b(), jM287c, j10, j11);
            m284k(4);
        } else if (this.f193d == 4) {
            m283j();
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m275b(long j10, float f10) {
        return m276c(this.f190a.m286b(), this.f190a.m287c(), j10, f10);
    }

    /* JADX INFO: renamed from: c */
    public final long m276c(long j10, long j11, long j12, float f10) {
        return C18643w0.m90391U0(j10, this.f191b) + C18643w0.m90403a0(j12 - j11, f10);
    }

    /* JADX INFO: renamed from: d */
    public void m277d() {
        this.f190a.m285a();
    }

    /* JADX INFO: renamed from: e */
    public long m278e(long j10, float f10) {
        return m275b(j10, f10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m279f() {
        return this.f193d == 2;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m280g(long j10, float f10) {
        long jM286b = this.f190a.m286b();
        long j11 = this.f197h;
        if (jM286b <= j11) {
            return false;
        }
        return Math.abs(m275b(j10, f10) - m276c(j11, this.f198i, j10, f10)) < 1000;
    }

    /* JADX INFO: renamed from: h */
    public boolean m281h() {
        int i10 = this.f193d;
        return i10 == 0 || i10 == 1;
    }

    /* JADX INFO: renamed from: i */
    public void m282i(long j10, float f10, long j11) {
        if (j10 - this.f196g < this.f195f) {
            return;
        }
        this.f196g = j10;
        boolean zM288d = this.f190a.m288d();
        if (zM288d) {
            m274a(j10, f10, j11);
        }
        int i10 = this.f193d;
        if (i10 == 0) {
            if (!zM288d) {
                if (j10 - this.f194e > 500000) {
                    m284k(3);
                    return;
                }
                return;
            } else {
                if (this.f190a.m287c() >= this.f194e) {
                    this.f197h = this.f190a.m286b();
                    this.f198i = this.f190a.m287c();
                    m284k(1);
                    return;
                }
                return;
            }
        }
        if (i10 == 1) {
            if (!zM288d) {
                m283j();
                return;
            }
            if (m280g(j10, f10)) {
                m284k(2);
                return;
            } else if (j10 - this.f194e > 2000000) {
                m284k(3);
                return;
            } else {
                this.f197h = this.f190a.m286b();
                this.f198i = this.f190a.m287c();
                return;
            }
        }
        if (i10 == 2) {
            if (zM288d) {
                return;
            }
            m283j();
        } else if (i10 != 3) {
            if (i10 == 4) {
                return;
            }
            C11759a0.m64510a();
        } else if (zM288d) {
            m283j();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m283j() {
        m284k(0);
    }

    /* JADX INFO: renamed from: k */
    public final void m284k(int i10) {
        this.f193d = i10;
        if (i10 == 0) {
            this.f196g = 0L;
            this.f197h = -1L;
            this.f198i = -9223372036854775807L;
            this.f194e = System.nanoTime() / 1000;
            this.f195f = 10000L;
            return;
        }
        if (i10 == 1) {
            this.f195f = 10000L;
            return;
        }
        if (i10 == 2 || i10 == 3) {
            this.f195f = 10000000L;
        } else if (i10 == 4) {
            this.f195f = 500000L;
        } else {
            C11759a0.m64510a();
        }
    }
}
