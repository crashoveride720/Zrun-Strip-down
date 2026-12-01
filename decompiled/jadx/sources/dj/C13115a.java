package dj;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.InputStream;
import java.util.Objects;
import p614rp.C18219e0;
import p614rp.InterfaceC18235l;

/* JADX INFO: renamed from: dj.a */
/* JADX INFO: loaded from: classes2.dex */
public class C13115a {
    /* JADX INFO: renamed from: a */
    public static String m70485a(Context context, String str, int i10, int i11, String str2, String str3) throws Throwable {
        InterfaceC18235l interfaceC18235lM88561d;
        InterfaceC18235l interfaceC18235l = null;
        try {
            Uri uri = Uri.parse(str);
            String strM70538g = C13123i.m70538g(context, C13127m.m70568a(str, i10, i11), str2, str3);
            File file = new File(strM70538g);
            if (!file.exists()) {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                Objects.requireNonNull(inputStreamOpenInputStream);
                interfaceC18235lM88561d = C18219e0.m88561d(C18219e0.m88570m(inputStreamOpenInputStream));
                try {
                    try {
                        if (!C13123i.m70533b(interfaceC18235lM88561d, file)) {
                            if (interfaceC18235lM88561d != null && interfaceC18235lM88561d.isOpen()) {
                                C13123i.m70535d(interfaceC18235lM88561d);
                            }
                            return null;
                        }
                        if (interfaceC18235lM88561d != null && interfaceC18235lM88561d.isOpen()) {
                            C13123i.m70535d(interfaceC18235lM88561d);
                        }
                    } catch (Exception e10) {
                        e = e10;
                        e.printStackTrace();
                        if (interfaceC18235lM88561d != null && interfaceC18235lM88561d.isOpen()) {
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC18235l = interfaceC18235lM88561d;
                    if (interfaceC18235l != null && interfaceC18235l.isOpen()) {
                        C13123i.m70535d(interfaceC18235l);
                    }
                    throw th;
                }
            }
            return strM70538g;
        } catch (Exception e11) {
            e = e11;
            interfaceC18235lM88561d = null;
        } catch (Throwable th3) {
            th = th3;
            if (interfaceC18235l != null) {
                C13123i.m70535d(interfaceC18235l);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m70486b(Context context, File file, Uri uri) {
        try {
            return C13123i.m70532a(file, context.getContentResolver().openOutputStream(uri));
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }
}
