package com.therouter;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import p583qj.C17705d;
import p583qj.C17709h;
import p583qj.C17710i;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes3.dex */
public final class InnerTheRouterContentProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        uri.getClass();
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        uri.getClass();
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        uri.getClass();
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        if (C17705d.f90423a == null) {
            C17705d.f90423a = getContext();
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
        if (!C17710i.m86354g()) {
            return true;
        }
        C17709h.m86341i(C17705d.f90423a);
        C17710i.m86351d("InnerTheRouterContentProvider", "TheRouter auto init in Application", null, 4, null);
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        uri.getClass();
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        uri.getClass();
        return 0;
    }
}
