package com.baidu.navisdk.util.p167db.provider;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.p167db.C7303a;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes3.dex */
public final class TraceProvider extends ContentProvider {

    /* JADX INFO: renamed from: a */
    private final UriMatcher f34873a;

    /* JADX INFO: renamed from: b */
    private C7303a f34874b;

    public TraceProvider() {
        UriMatcher uriMatcher = new UriMatcher(-1);
        this.f34873a = uriMatcher;
        uriMatcher.addURI(C4665a.m20958c().m20959a().getPackageName() + ".trace_provider", "trace", 1);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        uri.getClass();
        if (this.f34873a.match(uri) != 1) {
            return 0;
        }
        C7303a c7303a = this.f34874b;
        if (c7303a == null) {
            C15526s.m79949m("dbHelper");
            c7303a = null;
        }
        return c7303a.getReadableDatabase().delete("nav_trace", str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        uri.getClass();
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        uri.getClass();
        if (this.f34873a.match(uri) != 1) {
            return null;
        }
        C7303a c7303a = this.f34874b;
        if (c7303a == null) {
            C15526s.m79949m("dbHelper");
            c7303a = null;
        }
        return ContentUris.withAppendedId(uri, c7303a.getReadableDatabase().insert("nav_trace", null, contentValues));
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.f34874b = new C7303a(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        uri.getClass();
        C7303a c7303a = null;
        if (this.f34873a.match(uri) != 1) {
            return null;
        }
        C7303a c7303a2 = this.f34874b;
        if (c7303a2 == null) {
            C15526s.m79949m("dbHelper");
        } else {
            c7303a = c7303a2;
        }
        return c7303a.getReadableDatabase().query("nav_trace", strArr, str, strArr2, null, null, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        uri.getClass();
        if (this.f34873a.match(uri) != 1) {
            return 0;
        }
        C7303a c7303a = this.f34874b;
        if (c7303a == null) {
            C15526s.m79949m("dbHelper");
            c7303a = null;
        }
        return c7303a.getReadableDatabase().update("nav_trace", contentValues, str, strArr);
    }
}
