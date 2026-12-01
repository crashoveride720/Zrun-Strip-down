package p272d2;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: renamed from: d2.f */
/* JADX INFO: loaded from: classes.dex */
public class C12950f extends AbstractC12945a {

    /* JADX INFO: renamed from: b */
    public Context f73286b;

    /* JADX INFO: renamed from: c */
    public Uri f73287c;

    public C12950f(AbstractC12945a abstractC12945a, Context context, Uri uri) {
        super(abstractC12945a);
        this.f73286b = context;
        this.f73287c = uri;
    }

    /* JADX INFO: renamed from: m */
    public static void m69862m(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                C12946b.m69853a(autoCloseable);
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static Uri m69863n(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: a */
    public AbstractC12945a mo69843a(String str) {
        Uri uriM69863n = m69863n(this.f73286b, this.f73287c, "vnd.android.document/directory", str);
        if (uriM69863n != null) {
            return new C12950f(this, this.f73286b, uriM69863n);
        }
        return null;
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: b */
    public AbstractC12945a mo69844b(String str, String str2) {
        Uri uriM69863n = m69863n(this.f73286b, this.f73287c, str, str2);
        if (uriM69863n != null) {
            return new C12950f(this, this.f73286b, uriM69863n);
        }
        return null;
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: c */
    public boolean mo69845c() {
        return C12948d.m69856b(this.f73286b, this.f73287c);
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: g */
    public String mo69847g() {
        return C12948d.m69857c(this.f73286b, this.f73287c);
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: i */
    public Uri mo69849i() {
        return this.f73287c;
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: j */
    public boolean mo69850j() {
        return C12948d.m69859e(this.f73286b, this.f73287c);
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: k */
    public boolean mo69851k() {
        return C12948d.m69860f(this.f73286b, this.f73287c);
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: l */
    public AbstractC12945a[] mo69852l() {
        ContentResolver contentResolver = this.f73286b.getContentResolver();
        Uri uri = this.f73287c;
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursorQuery.moveToNext()) {
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.f73287c, cursorQuery.getString(0)));
                }
            } catch (Exception e10) {
                Log.w("DocumentFile", "Failed query: " + e10);
            }
            m69862m(cursorQuery);
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
            AbstractC12945a[] abstractC12945aArr = new AbstractC12945a[uriArr.length];
            for (int i10 = 0; i10 < uriArr.length; i10++) {
                abstractC12945aArr[i10] = new C12950f(this, this.f73286b, uriArr[i10]);
            }
            return abstractC12945aArr;
        } catch (Throwable th2) {
            m69862m(cursorQuery);
            throw th2;
        }
    }
}
