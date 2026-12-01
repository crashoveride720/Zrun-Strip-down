package dm;

import fo.C13782b;
import fo.InterfaceC13781a;

/* JADX INFO: renamed from: dm.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13169c {

    /* JADX INFO: renamed from: a */
    public b f74206a = b.IDLE;

    /* JADX INFO: renamed from: b */
    public boolean f74207b;

    /* JADX INFO: renamed from: c */
    public boolean f74208c;

    /* JADX INFO: renamed from: d */
    public String f74209d;

    /* JADX INFO: renamed from: e */
    public boolean f74210e;

    /* JADX INFO: renamed from: dm.c$a */
    public enum a {
        NONE,
        REQUEST_PICTURE_SIZE,
        CAPTURE_SNAPSHOT,
        SEND_FILE;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f74216f = C13782b.m73170a(m70784a());
    }

    /* JADX INFO: renamed from: dm.c$b */
    public enum b {
        IDLE,
        WAITING_PICTURE_SIZE,
        READY_TO_CAPTURE,
        READY_TO_SEND,
        SENDING;


        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ InterfaceC13781a f74223g = C13782b.m73170a(m70785a());
    }

    /* JADX INFO: renamed from: a */
    public final b m70777a() {
        return this.f74206a;
    }

    /* JADX INFO: renamed from: b */
    public final a m70778b(byte b10) {
        String str;
        if (b10 != -36) {
            return a.NONE;
        }
        if (this.f74206a == b.READY_TO_SEND && (str = this.f74209d) != null && str.length() != 0) {
            this.f74206a = b.SENDING;
            return a.SEND_FILE;
        }
        if (this.f74206a == b.READY_TO_CAPTURE) {
            this.f74210e = true;
        }
        return a.NONE;
    }

    /* JADX INFO: renamed from: c */
    public final a m70779c(int i10) {
        if (i10 == 1 && this.f74206a != b.SENDING) {
            this.f74207b = true;
            if (this.f74208c) {
                this.f74206a = b.READY_TO_CAPTURE;
                return a.CAPTURE_SNAPSHOT;
            }
            this.f74206a = b.WAITING_PICTURE_SIZE;
            return a.REQUEST_PICTURE_SIZE;
        }
        return a.NONE;
    }

    /* JADX INFO: renamed from: d */
    public final a m70780d() {
        this.f74208c = true;
        if (!this.f74207b) {
            return a.NONE;
        }
        this.f74206a = b.READY_TO_CAPTURE;
        return a.CAPTURE_SNAPSHOT;
    }

    /* JADX INFO: renamed from: e */
    public final void m70781e(boolean z10) {
        this.f74206a = b.IDLE;
        this.f74207b = false;
        this.f74210e = false;
        if (z10) {
            return;
        }
        this.f74209d = null;
    }

    /* JADX INFO: renamed from: f */
    public final a m70782f(String str) {
        this.f74209d = str;
        if (str == null || str.length() == 0) {
            this.f74206a = b.IDLE;
            this.f74210e = false;
            return a.NONE;
        }
        if (!this.f74210e) {
            this.f74206a = b.READY_TO_SEND;
            return a.NONE;
        }
        this.f74206a = b.SENDING;
        this.f74210e = false;
        return a.SEND_FILE;
    }

    /* JADX INFO: renamed from: g */
    public final void m70783g() {
        this.f74206a = b.IDLE;
        this.f74207b = false;
        this.f74210e = false;
        this.f74209d = null;
    }
}
