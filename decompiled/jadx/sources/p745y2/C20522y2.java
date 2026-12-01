package p745y2;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Objects;
import p631t2.C18598a;

/* JADX INFO: renamed from: y2.y2 */
/* JADX INFO: loaded from: classes.dex */
public final class C20522y2 {

    /* JADX INFO: renamed from: a */
    public final long f101118a;

    /* JADX INFO: renamed from: b */
    public final float f101119b;

    /* JADX INFO: renamed from: c */
    public final long f101120c;

    public C20522y2(b bVar) {
        this.f101118a = bVar.f101121a;
        this.f101119b = bVar.f101122b;
        this.f101120c = bVar.f101123c;
    }

    /* JADX INFO: renamed from: a */
    public b m96840a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20522y2)) {
            return false;
        }
        C20522y2 c20522y2 = (C20522y2) obj;
        return this.f101118a == c20522y2.f101118a && this.f101119b == c20522y2.f101119b && this.f101120c == c20522y2.f101120c;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.f101118a), Float.valueOf(this.f101119b), Long.valueOf(this.f101120c));
    }

    /* JADX INFO: renamed from: y2.y2$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public long f101121a;

        /* JADX INFO: renamed from: b */
        public float f101122b;

        /* JADX INFO: renamed from: c */
        public long f101123c;

        public b() {
            this.f101121a = -9223372036854775807L;
            this.f101122b = -3.4028235E38f;
            this.f101123c = -9223372036854775807L;
        }

        /* JADX INFO: renamed from: d */
        public C20522y2 m96844d() {
            return new C20522y2(this);
        }

        /* JADX INFO: renamed from: e */
        public b m96845e(long j10) {
            C18598a.m90012a(j10 >= 0 || j10 == -9223372036854775807L);
            this.f101123c = j10;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m96846f(long j10) {
            this.f101121a = j10;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m96847g(float f10) {
            C18598a.m90012a(f10 > LlmConfig.TEMPERATURE_MIN || f10 == -3.4028235E38f);
            this.f101122b = f10;
            return this;
        }

        public b(C20522y2 c20522y2) {
            this.f101121a = c20522y2.f101118a;
            this.f101122b = c20522y2.f101119b;
            this.f101123c = c20522y2.f101120c;
        }
    }
}
