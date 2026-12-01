package p641te;

import android.content.Context;

/* JADX INFO: renamed from: te.c */
/* JADX INFO: loaded from: classes3.dex */
public class C18881c {

    /* JADX INFO: renamed from: b */
    public static final C18881c f95980b = new C18881c();

    /* JADX INFO: renamed from: a */
    public C18880b f95981a = null;

    /* JADX INFO: renamed from: a */
    public static C18880b m91789a(Context context) {
        return f95980b.m91790b(context);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C18880b m91790b(Context context) {
        try {
            if (this.f95981a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f95981a = new C18880b(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f95981a;
    }
}
