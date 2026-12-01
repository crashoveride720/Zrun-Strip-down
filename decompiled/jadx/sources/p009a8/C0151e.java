package p009a8;

import com.arthenica.ffmpegkit.FFmpegKitConfig;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: a8.e */
/* JADX INFO: loaded from: classes.dex */
public class C0151e extends AbstractC0148b implements InterfaceC0160n {

    /* JADX INFO: renamed from: o */
    public final InterfaceC0163q f621o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC0152f f622p;

    /* JADX INFO: renamed from: q */
    public final List<C0162p> f623q;

    /* JADX INFO: renamed from: r */
    public final Object f624r;

    public C0151e(String[] strArr, InterfaceC0152f interfaceC0152f, InterfaceC0155i interfaceC0155i, InterfaceC0163q interfaceC0163q, EnumC0156j enumC0156j) {
        super(strArr, interfaceC0155i, enumC0156j);
        this.f622p = interfaceC0152f;
        this.f621o = interfaceC0163q;
        this.f623q = new LinkedList();
        this.f624r = new Object();
    }

    /* JADX INFO: renamed from: r */
    public static C0151e m754r(String[] strArr, InterfaceC0152f interfaceC0152f, InterfaceC0155i interfaceC0155i, InterfaceC0163q interfaceC0163q) {
        return new C0151e(strArr, interfaceC0152f, interfaceC0155i, interfaceC0163q, FFmpegKitConfig.m10939i());
    }

    @Override // p009a8.InterfaceC0160n
    /* JADX INFO: renamed from: d */
    public boolean mo755d() {
        return true;
    }

    /* JADX INFO: renamed from: q */
    public void m756q(C0162p c0162p) {
        synchronized (this.f624r) {
            this.f623q.add(c0162p);
        }
    }

    /* JADX INFO: renamed from: s */
    public InterfaceC0152f m757s() {
        return this.f622p;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC0163q m758t() {
        return this.f621o;
    }

    public String toString() {
        return "FFmpegSession{sessionId=" + this.f606a + ", createTime=" + this.f608c + ", startTime=" + this.f609d + ", endTime=" + this.f610e + ", arguments=" + FFmpegKitConfig.m10933c(this.f611f) + ", logs=" + m745j() + ", state=" + this.f615j + ", returnCode=" + this.f616k + ", failStackTrace='" + this.f617l + "'}";
    }
}
