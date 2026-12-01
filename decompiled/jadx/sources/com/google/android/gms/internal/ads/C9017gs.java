package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.gs */
/* JADX INFO: loaded from: classes4.dex */
public final class C9017gs {

    /* JADX INFO: renamed from: d */
    public static final String[] f48492d = {"/aclk", "/pcs/click", "/dbm/clk"};

    /* JADX INFO: renamed from: a */
    public final String f48493a = "ad.doubleclick.net";

    /* JADX INFO: renamed from: b */
    public final String[] f48494b = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};

    /* JADX INFO: renamed from: c */
    public final InterfaceC8831bs f48495c;

    @Deprecated
    public C9017gs(InterfaceC8831bs interfaceC8831bs) {
        this.f48495c = interfaceC8831bs;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m49851a(Uri uri) {
        uri.getClass();
        try {
            String host = uri.getHost();
            String[] strArr = this.f48494b;
            for (int i10 = 0; i10 < 3; i10++) {
                if (host.endsWith(strArr[i10])) {
                    return true;
                }
            }
        } catch (NullPointerException unused) {
        }
        return false;
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public final InterfaceC8831bs m49852b() {
        return this.f48495c;
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public final void m49853c(MotionEvent motionEvent) {
        this.f48495c.mo47245e(motionEvent);
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public final Uri m49854d(Uri uri, Context context, View view, Activity activity) throws C9054hs {
        try {
            return m49856f(uri, this.f48495c.mo47246f(context, uri.getQueryParameter("ai"), view, activity));
        } catch (UnsupportedOperationException unused) {
            throw new C9054hs("Provided Uri is not in a valid state");
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m49855e(Uri uri) {
        if (m49851a(uri)) {
            String[] strArr = f48492d;
            for (int i10 = 0; i10 < 3; i10++) {
                if (uri.getPath().endsWith(strArr[i10])) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Uri m49856f(Uri uri, String str) throws C9054hs {
        try {
            if (uri == null) {
                throw null;
            }
            int i10 = 0;
            try {
                if (uri.getHost().equals(this.f48493a) && uri.getPath().contains(";")) {
                    if (uri.toString().contains("dc_ms=")) {
                        throw new C9054hs("Parameter already exists: dc_ms");
                    }
                    String string = uri.toString();
                    int iIndexOf = string.indexOf(35);
                    String strSubstring = iIndexOf == -1 ? string : string.substring(0, iIndexOf);
                    String strSubstring2 = iIndexOf == -1 ? "" : string.substring(iIndexOf);
                    String[] strArrSplit = strSubstring.split(";", -1);
                    int i11 = 1;
                    if (strArrSplit.length <= 1) {
                        StringBuilder sb2 = new StringBuilder(strSubstring.length() + 7 + String.valueOf(str).length() + 1 + strSubstring2.length());
                        sb2.append(strSubstring);
                        sb2.append(";dc_ms=");
                        sb2.append(str);
                        sb2.append(";");
                        sb2.append(strSubstring2);
                        return Uri.parse(sb2.toString());
                    }
                    int i12 = 1;
                    while (true) {
                        if (i12 >= strArrSplit.length) {
                            i12 = -1;
                            break;
                        }
                        if (strArrSplit[i12].startsWith("adurl=") || strArrSplit[i12].equals("adurl")) {
                            break;
                            break;
                        }
                        i12++;
                    }
                    StringBuilder sb3 = new StringBuilder(strArrSplit[0]);
                    if (i12 != -1) {
                        while (i11 < strArrSplit.length) {
                            sb3.append(";");
                            if (i11 == i12) {
                                sb3.append("dc_ms");
                                sb3.append("=");
                                sb3.append(str);
                                sb3.append(";");
                            }
                            sb3.append(strArrSplit[i11]);
                            i11++;
                        }
                    } else {
                        while (i11 < strArrSplit.length) {
                            sb3.append(";");
                            sb3.append(strArrSplit[i11]);
                            i11++;
                        }
                        sb3.append(";");
                        sb3.append("dc_ms");
                        sb3.append("=");
                        sb3.append(str);
                        sb3.append(";");
                    }
                    sb3.append(strSubstring2);
                    return Uri.parse(sb3.toString());
                }
            } catch (NullPointerException unused) {
            }
            if (uri.getQueryParameter("ms") != null) {
                throw new C9054hs("Query parameter already exists: ms");
            }
            String encodedQuery = uri.getEncodedQuery();
            if (encodedQuery != null && !encodedQuery.isEmpty()) {
                String[] strArrSplit2 = encodedQuery.split("&", -1);
                int i13 = 0;
                while (true) {
                    if (i13 >= strArrSplit2.length) {
                        i13 = -1;
                        break;
                    }
                    if (strArrSplit2[i13].startsWith("adurl=") || strArrSplit2[i13].equals("adurl")) {
                        break;
                        break;
                    }
                    i13++;
                }
                if (i13 == -1) {
                    return uri.buildUpon().appendQueryParameter("ms", str).build();
                }
                StringBuilder sb4 = new StringBuilder();
                while (true) {
                    int length = strArrSplit2.length;
                    if (i10 >= length) {
                        return uri.buildUpon().encodedQuery(sb4.toString()).build();
                    }
                    if (i10 == i13) {
                        sb4.append("ms");
                        sb4.append("=");
                        sb4.append(str);
                        sb4.append("&");
                    }
                    sb4.append(strArrSplit2[i10]);
                    if (i10 < length - 1) {
                        sb4.append("&");
                    }
                    i10++;
                }
            }
            return uri.buildUpon().appendQueryParameter("ms", str).build();
        } catch (UnsupportedOperationException unused2) {
            throw new C9054hs("Provided Uri is not in a valid state");
        }
    }
}
