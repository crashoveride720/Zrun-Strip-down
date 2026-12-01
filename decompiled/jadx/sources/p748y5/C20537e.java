package p748y5;

import android.app.Notification;

/* JADX INFO: renamed from: y5.e */
/* JADX INFO: loaded from: classes.dex */
public final class C20537e {

    /* JADX INFO: renamed from: a */
    public final int f101175a;

    /* JADX INFO: renamed from: b */
    public final int f101176b;

    /* JADX INFO: renamed from: c */
    public final Notification f101177c;

    public C20537e(int i10, Notification notification, int i11) {
        this.f101175a = i10;
        this.f101177c = notification;
        this.f101176b = i11;
    }

    /* JADX INFO: renamed from: a */
    public int m96929a() {
        return this.f101176b;
    }

    /* JADX INFO: renamed from: b */
    public Notification m96930b() {
        return this.f101177c;
    }

    /* JADX INFO: renamed from: c */
    public int m96931c() {
        return this.f101175a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20537e.class != obj.getClass()) {
            return false;
        }
        C20537e c20537e = (C20537e) obj;
        if (this.f101175a == c20537e.f101175a && this.f101176b == c20537e.f101176b) {
            return this.f101177c.equals(c20537e.f101177c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f101175a * 31) + this.f101176b) * 31) + this.f101177c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f101175a + ", mForegroundServiceType=" + this.f101176b + ", mNotification=" + this.f101177c + '}';
    }
}
