package p003a2;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: a2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0066a {
    /* JADX INFO: renamed from: a */
    public static final File m272a(Context context, String str) {
        context.getClass();
        str.getClass();
        return new File(context.getApplicationContext().getFilesDir(), C15526s.m79944h("datastore/", str));
    }
}
