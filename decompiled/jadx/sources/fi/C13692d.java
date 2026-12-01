package fi;

import android.content.Context;
import android.content.ContextWrapper;
import p661ui.C19086b;

/* JADX INFO: renamed from: fi.d */
/* JADX INFO: loaded from: classes2.dex */
public class C13692d extends ContextWrapper {
    public C13692d(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public static ContextWrapper m73059a(Context context, int i10) {
        C19086b.m92509d(context, i10);
        return new C13692d(context);
    }
}
