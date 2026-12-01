package p009a8;

/* JADX INFO: renamed from: a8.p */
/* JADX INFO: loaded from: classes.dex */
public class C0162p {

    /* JADX INFO: renamed from: a */
    public long f657a;

    /* JADX INFO: renamed from: b */
    public int f658b;

    /* JADX INFO: renamed from: c */
    public float f659c;

    /* JADX INFO: renamed from: d */
    public float f660d;

    /* JADX INFO: renamed from: e */
    public long f661e;

    /* JADX INFO: renamed from: f */
    public double f662f;

    /* JADX INFO: renamed from: g */
    public double f663g;

    /* JADX INFO: renamed from: h */
    public double f664h;

    public C0162p(long j10, int i10, float f10, float f11, long j11, double d10, double d11, double d12) {
        this.f657a = j10;
        this.f658b = i10;
        this.f659c = f10;
        this.f660d = f11;
        this.f661e = j11;
        this.f662f = d10;
        this.f663g = d11;
        this.f664h = d12;
    }

    /* JADX INFO: renamed from: a */
    public double m785a() {
        return this.f662f;
    }

    public String toString() {
        return "Statistics{sessionId=" + this.f657a + ", videoFrameNumber=" + this.f658b + ", videoFps=" + this.f659c + ", videoQuality=" + this.f660d + ", size=" + this.f661e + ", time=" + this.f662f + ", bitrate=" + this.f663g + ", speed=" + this.f664h + '}';
    }
}
