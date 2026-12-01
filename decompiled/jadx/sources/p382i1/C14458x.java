package p382i1;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: i1.x */
/* JADX INFO: loaded from: classes.dex */
public final class C14458x {

    /* JADX INFO: renamed from: a */
    public final String f79397a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f79398b;

    /* JADX INFO: renamed from: c */
    public final CharSequence[] f79399c;

    /* JADX INFO: renamed from: d */
    public final boolean f79400d;

    /* JADX INFO: renamed from: e */
    public final int f79401e;

    /* JADX INFO: renamed from: f */
    public final Bundle f79402f;

    /* JADX INFO: renamed from: g */
    public final Set<String> f79403g;

    /* JADX INFO: renamed from: i1.x$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static RemoteInput m75572a(C14458x c14458x) {
            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(c14458x.m75570i()).setLabel(c14458x.m75569h()).setChoices(c14458x.m75566e()).setAllowFreeFormInput(c14458x.m75564c()).addExtras(c14458x.m75568g());
            Set<String> setM75565d = c14458x.m75565d();
            if (setM75565d != null) {
                Iterator<String> it = setM75565d.iterator();
                while (it.hasNext()) {
                    b.m75573a(builderAddExtras, it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                c.m75574a(builderAddExtras, c14458x.m75567f());
            }
            return builderAddExtras.build();
        }
    }

    /* JADX INFO: renamed from: i1.x$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static RemoteInput.Builder m75573a(RemoteInput.Builder builder, String str, boolean z10) {
            return builder.setAllowDataType(str, z10);
        }
    }

    /* JADX INFO: renamed from: i1.x$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static RemoteInput.Builder m75574a(RemoteInput.Builder builder, int i10) {
            return builder.setEditChoicesBeforeSending(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static RemoteInput m75562a(C14458x c14458x) {
        return a.m75572a(c14458x);
    }

    /* JADX INFO: renamed from: b */
    public static RemoteInput[] m75563b(C14458x[] c14458xArr) {
        if (c14458xArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[c14458xArr.length];
        for (int i10 = 0; i10 < c14458xArr.length; i10++) {
            remoteInputArr[i10] = m75562a(c14458xArr[i10]);
        }
        return remoteInputArr;
    }

    /* JADX INFO: renamed from: c */
    public boolean m75564c() {
        return this.f79400d;
    }

    /* JADX INFO: renamed from: d */
    public Set<String> m75565d() {
        return this.f79403g;
    }

    /* JADX INFO: renamed from: e */
    public CharSequence[] m75566e() {
        return this.f79399c;
    }

    /* JADX INFO: renamed from: f */
    public int m75567f() {
        return this.f79401e;
    }

    /* JADX INFO: renamed from: g */
    public Bundle m75568g() {
        return this.f79402f;
    }

    /* JADX INFO: renamed from: h */
    public CharSequence m75569h() {
        return this.f79398b;
    }

    /* JADX INFO: renamed from: i */
    public String m75570i() {
        return this.f79397a;
    }

    /* JADX INFO: renamed from: j */
    public boolean m75571j() {
        if (m75564c()) {
            return false;
        }
        return ((m75566e() != null && m75566e().length != 0) || m75565d() == null || m75565d().isEmpty()) ? false : true;
    }
}
