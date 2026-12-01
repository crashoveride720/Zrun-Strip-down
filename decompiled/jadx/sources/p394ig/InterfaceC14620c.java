package p394ig;

import android.app.Activity;
import androidx.annotation.RecentlyNonNull;

/* JADX INFO: renamed from: ig.c */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC14620c {

    /* JADX INFO: renamed from: ig.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo71952a(@RecentlyNonNull C14622e c14622e);
    }

    /* JADX INFO: renamed from: ig.c$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo71951a();
    }

    /* JADX INFO: renamed from: ig.c$c */
    public enum c {
        UNKNOWN,
        NOT_REQUIRED,
        REQUIRED
    }

    /* JADX INFO: renamed from: a */
    int mo58929a();

    /* JADX INFO: renamed from: b */
    void mo58930b(@RecentlyNonNull Activity activity, @RecentlyNonNull C14621d c14621d, @RecentlyNonNull b bVar, @RecentlyNonNull a aVar);

    /* JADX INFO: renamed from: c */
    boolean mo58931c();
}
