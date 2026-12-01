package p658ue;

import android.content.Context;
import android.os.IBinder;
import com.google.android.gms.common.C8660h;
import com.google.android.gms.common.internal.C8690k;

/* JADX INFO: renamed from: ue.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC19073c<T> {

    /* JADX INFO: renamed from: a */
    public final String f96731a;

    /* JADX INFO: renamed from: b */
    public Object f96732b;

    public AbstractC19073c(String str) {
        this.f96731a = str;
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo46295a(IBinder iBinder);

    /* JADX INFO: renamed from: b */
    public final T m92464b(Context context) throws a {
        if (this.f96732b == null) {
            C8690k.m45797i(context);
            Context contextM45673c = C8660h.m45673c(context);
            if (contextM45673c == null) {
                throw new a("Could not get remote context.");
            }
            try {
                this.f96732b = mo46295a((IBinder) contextM45673c.getClassLoader().loadClass(this.f96731a).newInstance());
            } catch (ClassNotFoundException e10) {
                throw new a("Could not load creator class.", e10);
            } catch (IllegalAccessException e11) {
                throw new a("Could not access creator.", e11);
            } catch (InstantiationException e12) {
                throw new a("Could not instantiate creator.", e12);
            }
        }
        return (T) this.f96732b;
    }

    /* JADX INFO: renamed from: ue.c$a */
    public static class a extends Exception {
        public a(String str) {
            super(str);
        }

        public a(String str, Throwable th2) {
            super(str, th2);
        }
    }
}
