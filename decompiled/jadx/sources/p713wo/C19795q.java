package p713wo;

import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.platform.comapi.UIMsg;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: wo.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C19795q {

    /* JADX INFO: renamed from: h */
    public static final a f98573h = new a(null);

    /* JADX INFO: renamed from: a */
    public final int f98574a;

    /* JADX INFO: renamed from: b */
    public final int f98575b;

    /* JADX INFO: renamed from: c */
    public final int f98576c;

    /* JADX INFO: renamed from: d */
    public final int f98577d;

    /* JADX INFO: renamed from: e */
    public final int f98578e;

    /* JADX INFO: renamed from: f */
    public final int f98579f;

    /* JADX INFO: renamed from: g */
    public final int f98580g;

    public C19795q(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f98574a = i10;
        this.f98575b = i11;
        this.f98576c = i12;
        this.f98577d = i13;
        this.f98578e = i14;
        this.f98579f = i15;
        this.f98580g = i16;
    }

    /* JADX INFO: renamed from: a */
    public final int m94420a() {
        return this.f98576c;
    }

    /* JADX INFO: renamed from: b */
    public final int m94421b() {
        return this.f98577d;
    }

    /* JADX INFO: renamed from: c */
    public final int m94422c() {
        return this.f98578e;
    }

    /* JADX INFO: renamed from: d */
    public final int m94423d() {
        return this.f98575b;
    }

    /* JADX INFO: renamed from: e */
    public final int m94424e() {
        return this.f98580g;
    }

    /* JADX INFO: renamed from: f */
    public final int m94425f() {
        return this.f98579f;
    }

    /* JADX INFO: renamed from: g */
    public final int m94426g() {
        return this.f98574a;
    }

    public String toString() {
        return "UnboundLocalDateTime(" + this.f98574a + '-' + this.f98575b + '-' + this.f98576c + ' ' + this.f98577d + ':' + this.f98578e + ':' + this.f98579f + '.' + this.f98580g + ')';
    }

    /* JADX INFO: renamed from: wo.q$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C19795q m94427a(C19785g c19785g) {
            long j10;
            c19785g.getClass();
            long jM94395d = c19785g.m94395d();
            long j11 = jM94395d / 86400;
            if ((jM94395d ^ 86400) < 0 && j11 * 86400 != jM94395d) {
                j11--;
            }
            long j12 = jM94395d % 86400;
            int i10 = (int) (j12 + (86400 & (((j12 ^ 86400) & ((-j12) | j12)) >> 63)));
            long j13 = (j11 + ((long) 719528)) - ((long) 60);
            if (j13 < 0) {
                long j14 = 146097;
                long j15 = ((j13 + 1) / j14) - 1;
                j10 = ((long) UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE) * j15;
                j13 += (-j15) * j14;
            } else {
                j10 = 0;
            }
            long j16 = UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
            long j17 = ((j16 * j13) + ((long) 591)) / ((long) 146097);
            long j18 = 365;
            long j19 = 4;
            long j20 = 100;
            long j21 = j13 - ((((j18 * j17) + (j17 / j19)) - (j17 / j20)) + (j17 / j16));
            if (j21 < 0) {
                j17--;
                j21 = j13 - ((((j18 * j17) + (j17 / j19)) - (j17 / j20)) + (j17 / j16));
            }
            int i11 = (int) j21;
            int i12 = ((i11 * 5) + 2) / 153;
            int i13 = i10 / 3600;
            int i14 = i10 - (i13 * 3600);
            int i15 = i14 / 60;
            return new C19795q((int) (j17 + j10 + ((long) (i12 / 10))), ((i12 + 2) % 12) + 1, (i11 - (((i12 * ARPMessageType.MSG_TYPE_IMU_MIRROR_DATA) + 5) / 10)) + 1, i13, i15, i14 - (i15 * 60), c19785g.m94396e());
        }

        public a() {
        }
    }
}
