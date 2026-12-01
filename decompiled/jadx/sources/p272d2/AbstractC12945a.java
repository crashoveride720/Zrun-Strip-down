package p272d2;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.io.File;

/* JADX INFO: renamed from: d2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12945a {

    /* JADX INFO: renamed from: a */
    public final AbstractC12945a f73284a;

    public AbstractC12945a(AbstractC12945a abstractC12945a) {
        this.f73284a = abstractC12945a;
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC12945a m69841e(File file) {
        return new C12949e(null, file);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC12945a m69842f(Context context, Uri uri) {
        String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
        if (DocumentsContract.isDocumentUri(context, uri)) {
            treeDocumentId = DocumentsContract.getDocumentId(uri);
        }
        return new C12950f(null, context, DocumentsContract.buildDocumentUriUsingTree(uri, treeDocumentId));
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC12945a mo69843a(String str);

    /* JADX INFO: renamed from: b */
    public abstract AbstractC12945a mo69844b(String str, String str2);

    /* JADX INFO: renamed from: c */
    public abstract boolean mo69845c();

    /* JADX INFO: renamed from: d */
    public AbstractC12945a m69846d(String str) {
        for (AbstractC12945a abstractC12945a : mo69852l()) {
            if (str.equals(abstractC12945a.mo69847g())) {
                return abstractC12945a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public abstract String mo69847g();

    /* JADX INFO: renamed from: h */
    public AbstractC12945a m69848h() {
        return this.f73284a;
    }

    /* JADX INFO: renamed from: i */
    public abstract Uri mo69849i();

    /* JADX INFO: renamed from: j */
    public abstract boolean mo69850j();

    /* JADX INFO: renamed from: k */
    public abstract boolean mo69851k();

    /* JADX INFO: renamed from: l */
    public abstract AbstractC12945a[] mo69852l();
}
