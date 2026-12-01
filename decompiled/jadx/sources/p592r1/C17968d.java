package p592r1;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;
import com.baidu.platform.comapi.UIMsg;
import com.umeng.analytics.pro.C11811bx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import p426k1.C15179e;
import p596r5.C17995a;
import p743y0.C20373k;

/* JADX INFO: renamed from: r1.d */
/* JADX INFO: loaded from: classes.dex */
public class C17968d {

    /* JADX INFO: renamed from: a */
    public static final C20373k<c, ProviderInfo> f92199a = new C20373k<>(2);

    /* JADX INFO: renamed from: b */
    public static final Comparator<byte[]> f92200b = new Comparator() { // from class: r1.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C17968d.m87583a((byte[]) obj, (byte[]) obj2);
        }
    };

    /* JADX INFO: renamed from: r1.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        static a m87590a(Context context, Uri uri) {
            return new b(context, uri);
        }

        /* JADX INFO: renamed from: b */
        Cursor mo87591b(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        void close();
    }

    /* JADX INFO: renamed from: r1.d$b */
    public static class b implements a {

        /* JADX INFO: renamed from: a */
        public final ContentProviderClient f92201a;

        public b(Context context, Uri uri) {
            this.f92201a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // p592r1.C17968d.a
        /* JADX INFO: renamed from: b */
        public Cursor mo87591b(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f92201a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e10) {
                Log.w("FontsProvider", "Unable to query the content provider", e10);
                return null;
            }
        }

        @Override // p592r1.C17968d.a
        public void close() {
            ContentProviderClient contentProviderClient = this.f92201a;
            if (contentProviderClient != null) {
                contentProviderClient.close();
            }
        }
    }

    /* JADX INFO: renamed from: r1.d$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public String f92202a;

        /* JADX INFO: renamed from: b */
        public String f92203b;

        /* JADX INFO: renamed from: c */
        public List<List<byte[]>> f92204c;

        public c(String str, String str2, List<List<byte[]>> list) {
            this.f92202a = str;
            this.f92203b = str2;
            this.f92204c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Objects.equals(this.f92202a, cVar.f92202a) && Objects.equals(this.f92203b, cVar.f92203b) && Objects.equals(this.f92204c, cVar.f92204c);
        }

        public int hashCode() {
            return Objects.hash(this.f92202a, this.f92203b, this.f92204c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m87583a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            byte b11 = bArr2[i10];
            if (b10 != b11) {
                return b10 - b11;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static List<byte[]> m87584b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m87585c(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static List<List<byte[]>> m87586d(C17969e c17969e, Resources resources) {
        return c17969e.m87593b() != null ? c17969e.m87593b() : C15179e.m78370c(resources, c17969e.m87594c());
    }

    /* JADX INFO: renamed from: e */
    public static C17971g.a m87587e(Context context, List<C17969e> list, CancellationSignal cancellationSignal) throws PackageManager.NameNotFoundException {
        C17995a.m87751a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10++) {
                C17969e c17969e = list.get(i10);
                ProviderInfo providerInfoM87588f = m87588f(context.getPackageManager(), c17969e, context.getResources());
                if (providerInfoM87588f == null) {
                    return C17971g.a.m87613b(1, null);
                }
                arrayList.add(m87589g(context, c17969e, providerInfoM87588f.authority, cancellationSignal));
            }
            return C17971g.a.m87612a(0, arrayList);
        } finally {
            C17995a.m87752b();
        }
    }

    /* JADX INFO: renamed from: f */
    public static ProviderInfo m87588f(PackageManager packageManager, C17969e c17969e, Resources resources) throws PackageManager.NameNotFoundException {
        C17995a.m87751a("FontProvider.getProvider");
        try {
            List<List<byte[]>> listM87586d = m87586d(c17969e, resources);
            c cVar = new c(c17969e.m87596e(), c17969e.m87597f(), listM87586d);
            ProviderInfo providerInfoM96035d = f92199a.m96035d(cVar);
            if (providerInfoM96035d != null) {
                C17995a.m87752b();
                return providerInfoM96035d;
            }
            String strM87596e = c17969e.m87596e();
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strM87596e, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + strM87596e);
            }
            if (!providerInfoResolveContentProvider.packageName.equals(c17969e.m87597f())) {
                throw new PackageManager.NameNotFoundException("Found content provider " + strM87596e + ", but package was not " + c17969e.m87597f());
            }
            List<byte[]> listM87584b = m87584b(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
            Collections.sort(listM87584b, f92200b);
            for (int i10 = 0; i10 < listM87586d.size(); i10++) {
                ArrayList arrayList = new ArrayList(listM87586d.get(i10));
                Collections.sort(arrayList, f92200b);
                if (m87585c(listM87584b, arrayList)) {
                    f92199a.m96036e(cVar, providerInfoResolveContentProvider);
                    C17995a.m87752b();
                    return providerInfoResolveContentProvider;
                }
            }
            C17995a.m87752b();
            return null;
        } catch (Throwable th2) {
            C17995a.m87752b();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [r1.d$a] */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX INFO: renamed from: g */
    public static C17971g.b[] m87589g(Context context, C17969e c17969e, String str, CancellationSignal cancellationSignal) {
        ?? r16;
        a aVar;
        boolean z10;
        C17995a.m87751a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
            Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            a aVarM87590a = a.m87590a(context, uriBuild);
            Cursor cursorMo87591b = null;
            try {
                String[] strArr = {C11811bx.f67178d, "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                C17995a.m87751a("ContentQueryWrapper.query");
                try {
                    try {
                        cursorMo87591b = aVarM87590a.mo87591b(uriBuild, strArr, "query = ?", new String[]{c17969e.m87598g()}, null, cancellationSignal);
                        C17995a.m87752b();
                        if (cursorMo87591b == null || cursorMo87591b.getCount() <= 0) {
                            aVar = aVarM87590a;
                        } else {
                            int columnIndex = cursorMo87591b.getColumnIndex("result_code");
                            ArrayList arrayList2 = new ArrayList();
                            int columnIndex2 = cursorMo87591b.getColumnIndex(C11811bx.f67178d);
                            int columnIndex3 = cursorMo87591b.getColumnIndex("file_id");
                            int columnIndex4 = cursorMo87591b.getColumnIndex("font_ttc_index");
                            int columnIndex5 = cursorMo87591b.getColumnIndex("font_weight");
                            int columnIndex6 = cursorMo87591b.getColumnIndex("font_italic");
                            while (cursorMo87591b.moveToNext()) {
                                int i10 = columnIndex != -1 ? cursorMo87591b.getInt(columnIndex) : 0;
                                int i11 = columnIndex4 != -1 ? cursorMo87591b.getInt(columnIndex4) : 0;
                                Uri uriWithAppendedId = columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorMo87591b.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorMo87591b.getLong(columnIndex3));
                                int i12 = columnIndex5 != -1 ? cursorMo87591b.getInt(columnIndex5) : UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
                                if (columnIndex6 != -1) {
                                    z10 = true;
                                    if (cursorMo87591b.getInt(columnIndex6) != 1) {
                                        z10 = false;
                                    }
                                } else {
                                    z10 = false;
                                }
                                arrayList2.add(C17971g.b.m87618a(uriWithAppendedId, i11, i12, z10, i10));
                                aVarM87590a = aVarM87590a;
                            }
                            aVar = aVarM87590a;
                            arrayList = arrayList2;
                        }
                        if (cursorMo87591b != null) {
                            cursorMo87591b.close();
                        }
                        aVar.close();
                        return (C17971g.b[]) arrayList.toArray(new C17971g.b[0]);
                    } finally {
                        C17995a.m87752b();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r16 = context;
                    if (cursorMo87591b != null) {
                        cursorMo87591b.close();
                    }
                    r16.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                r16 = aVarM87590a;
            }
        } catch (Throwable th4) {
            C17995a.m87752b();
            throw th4;
        }
    }
}
