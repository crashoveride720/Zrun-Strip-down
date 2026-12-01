package dj;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.luck.picture.lib.entity.LocalMedia;
import com.umeng.analytics.pro.C11811bx;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.io.InputStream;
import java.util.Objects;
import p050cj.C2199a;
import p383i2.C14461a;
import p520oi.C16867a;
import vi.InterfaceC19517b;

/* JADX INFO: renamed from: dj.h */
/* JADX INFO: loaded from: classes2.dex */
public class C13122h {

    /* JADX INFO: renamed from: dj.h$a */
    public class a extends C2199a.c<Integer[]> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Context f73814f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Uri f73815g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ LocalMedia f73816h;

        public a(Context context, Uri uri, LocalMedia localMedia) {
            this.f73814f = context;
            this.f73815g = uri;
            this.f73816h = localMedia;
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Integer[] mo9326b() {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(this.f73814f, this.f73815g);
            return new Integer[]{Integer.valueOf(C13129o.m70577a(mediaMetadataRetriever.extractMetadata(18))), Integer.valueOf(C13129o.m70577a(mediaMetadataRetriever.extractMetadata(19)))};
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9329g(Integer[] numArr) {
            this.f73816h.setWidth(numArr[0].intValue());
            this.f73816h.setHeight(numArr[1].intValue());
            C2199a.m9311d(this);
        }
    }

    /* JADX INFO: renamed from: dj.h$b */
    public class b extends C2199a.c<Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ LocalMedia f73817f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Context f73818g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC19517b f73819h;

        public b(LocalMedia localMedia, Context context, InterfaceC19517b interfaceC19517b) {
            this.f73817f = localMedia;
            this.f73818g = context;
            this.f73819h = interfaceC19517b;
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Integer mo9326b() throws Throwable {
            int iM70519n;
            if (C16867a.m84265i(this.f73817f.getMimeType())) {
                iM70519n = C13122h.m70513h(this.f73818g, this.f73817f.getPath());
            } else if (C16867a.m84266j(this.f73817f.getMimeType())) {
                iM70519n = C16867a.m84261e(this.f73817f.getPath()) ? C13122h.m70519n(this.f73818g, Uri.parse(this.f73817f.getPath())) : C13122h.m70520o(this.f73817f.getPath());
            } else {
                iM70519n = 0;
            }
            return Integer.valueOf(iM70519n);
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9329g(Integer num) {
            if (num.intValue() == 6 || num.intValue() == 8) {
                LocalMedia localMedia = this.f73817f;
                localMedia.setWidth(localMedia.getHeight());
                LocalMedia localMedia2 = this.f73817f;
                localMedia2.setHeight(localMedia2.getWidth());
            }
            this.f73817f.setOrientation(num.intValue());
            InterfaceC19517b interfaceC19517b = this.f73819h;
            if (interfaceC19517b != null) {
                interfaceC19517b.mo73061a(this.f73817f);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Uri m70506a(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        Uri[] uriArr = {null};
        String externalStorageState = Environment.getExternalStorageState();
        String strM70581e = C13129o.m70581e(Long.valueOf(System.currentTimeMillis()));
        ContentValues contentValues = new ContentValues(3);
        if (TextUtils.isEmpty(str) || str.lastIndexOf(".") == -1) {
            contentValues.put("_display_name", C13119e.m70502d("IMG_"));
        } else {
            contentValues.put("_display_name", str.replaceAll(str.substring(str.lastIndexOf(".")), ""));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            contentValues.put("datetaken", strM70581e);
        }
        if (TextUtils.isEmpty(str2) || str2.startsWith("video")) {
            str2 = "image/jpeg";
        }
        contentValues.put("mime_type", str2);
        if (externalStorageState.equals("mounted")) {
            if (i10 >= 29) {
                contentValues.put("relative_path", "DCIM/Camera");
            }
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Images.Media.getContentUri("external"), contentValues);
        } else {
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Images.Media.getContentUri(UMModuleRegister.INNER), contentValues);
        }
        return uriArr[0];
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m70507b(String str, String[] strArr, int i10, int i11) {
        Bundle bundle = new Bundle();
        bundle.putString("android:query-arg-sql-selection", str);
        bundle.putStringArray("android:query-arg-sql-selection-args", strArr);
        bundle.putString("android:query-arg-sql-sort-order", "_id DESC");
        if (Build.VERSION.SDK_INT >= 30) {
            bundle.putString("android:query-arg-sql-limit", i10 + " offset " + i11);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: c */
    public static Uri m70508c(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        Uri[] uriArr = {null};
        String externalStorageState = Environment.getExternalStorageState();
        String strM70581e = C13129o.m70581e(Long.valueOf(System.currentTimeMillis()));
        ContentValues contentValues = new ContentValues(3);
        if (TextUtils.isEmpty(str) || str.lastIndexOf(".") == -1) {
            contentValues.put("_display_name", C13119e.m70502d("VID_"));
        } else {
            contentValues.put("_display_name", str.replaceAll(str.substring(str.lastIndexOf(".")), ""));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            contentValues.put("datetaken", strM70581e);
        }
        if (TextUtils.isEmpty(str2) || str2.startsWith("image")) {
            str2 = "video/mp4";
        }
        contentValues.put("mime_type", str2);
        if (externalStorageState.equals("mounted")) {
            if (i10 >= 29) {
                contentValues.put("relative_path", Environment.DIRECTORY_MOVIES);
            }
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Video.Media.getContentUri("external"), contentValues);
        } else {
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Video.Media.getContentUri(UMModuleRegister.INNER), contentValues);
        }
        return uriArr[0];
    }

    /* JADX INFO: renamed from: d */
    public static long m70509d(Context context, boolean z10, String str) {
        return z10 ? m70517l(context, Uri.parse(str)) : m70518m(str);
    }

    /* JADX INFO: renamed from: e */
    public static String m70510e(Context context, Uri uri) {
        String string = "";
        try {
            Cursor cursorQuery = context.getApplicationContext().getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    cursorQuery.moveToFirst();
                    string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
                } catch (Throwable th2) {
                    try {
                        cursorQuery.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return string;
        } catch (Exception e10) {
            e10.printStackTrace();
            return string;
        }
    }

    /* JADX INFO: renamed from: f */
    public static long m70511f(Context context) {
        Cursor cursorQuery;
        Cursor cursor = null;
        try {
            try {
                String[] strArr = {C13123i.m70542k() + "%"};
                if (C13126l.m70567b()) {
                    cursorQuery = context.getApplicationContext().getContentResolver().query(MediaStore.Files.getContentUri("external"), null, m70507b("_data like ?", strArr, 1, 0), null);
                } else {
                    cursorQuery = context.getApplicationContext().getContentResolver().query(MediaStore.Files.getContentUri("external"), null, "_data like ?", strArr, "_id DESC limit 1 offset 0");
                }
                cursor = cursorQuery;
                if (cursor != null && cursor.getCount() > 0 && cursor.moveToFirst()) {
                    long j10 = cursor.getLong(cursor.getColumnIndex("bucket_id"));
                    cursor.close();
                    return j10;
                }
                if (cursor == null) {
                    return -1L;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                if (cursor == null) {
                    return -1L;
                }
            }
            cursor.close();
            return -1L;
        } catch (Throwable th2) {
            if (cursor == null) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008f  */
    /* JADX WARN: Code duplicated, block: B:35:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public static int m70512g(Context context) {
        Cursor cursorQuery;
        Cursor cursor = null;
        try {
            try {
                String[] strArr = {C13123i.m70542k() + "%"};
                if (C13126l.m70567b()) {
                    cursorQuery = context.getApplicationContext().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, m70507b("_data like ?", strArr, 1, 0), null);
                } else {
                    cursorQuery = context.getApplicationContext().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, "_data like ?", strArr, "_id DESC limit 1 offset 0");
                }
                cursor = cursorQuery;
                if (cursor == null || cursor.getCount() <= 0 || !cursor.moveToFirst()) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return -1;
                }
                int i10 = C13119e.m70499a(cursor.getLong(cursor.getColumnIndex("date_added"))) <= 1 ? cursor.getInt(cursor.getColumnIndex(C11811bx.f67178d)) : -1;
                cursor.close();
                return i10;
            } catch (Exception e10) {
                e10.printStackTrace();
                if (cursor != null) {
                    cursor.close();
                }
                return -1;
            }
        } catch (Throwable th2) {
            if (cursor != null) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
        if (cursor != null) {
            throw th2;
        }
        cursor.close();
        throw th2;
    }

    /* JADX INFO: renamed from: h */
    public static int m70513h(Context context, String str) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        C14461a c14461a = null;
        InputStream inputStream2 = null;
        try {
            try {
                if (C13126l.m70566a() && C16867a.m84261e(str)) {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(Uri.parse(str));
                    if (inputStreamOpenInputStream != null) {
                        try {
                            c14461a = new C14461a(inputStreamOpenInputStream);
                        } catch (Exception e10) {
                            e = e10;
                            inputStream2 = inputStreamOpenInputStream;
                            e.printStackTrace();
                            C13123i.m70535d(inputStream2);
                            return 0;
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream = inputStreamOpenInputStream;
                            C13123i.m70535d(inputStream);
                            throw th;
                        }
                    }
                } else {
                    c14461a = new C14461a(str);
                    inputStreamOpenInputStream = null;
                }
                int iM75640m = c14461a != null ? c14461a.m75640m("Orientation", 1) : 0;
                C13123i.m70535d(inputStreamOpenInputStream);
                return iM75640m;
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: i */
    public static int[] m70514i(Context context, Uri uri) throws Throwable {
        int i10;
        int i11;
        int i12 = 0;
        ParcelFileDescriptor parcelFileDescriptor = null;
        try {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        try {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                            int i13 = options.outWidth;
                            try {
                                i11 = options.outHeight;
                                i12 = i13;
                            } catch (Exception e10) {
                                e = e10;
                                parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                                i10 = i13;
                                e.printStackTrace();
                                C13123i.m70535d(parcelFileDescriptor);
                                i11 = 0;
                                i12 = i10;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                            i10 = 0;
                            e.printStackTrace();
                            C13123i.m70535d(parcelFileDescriptor);
                            i11 = 0;
                            i12 = i10;
                            return new int[]{i12, i11};
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                        C13123i.m70535d(parcelFileDescriptor);
                        throw th;
                    }
                } else {
                    i11 = 0;
                }
                C13123i.m70535d(parcelFileDescriptorOpenFileDescriptor);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e12) {
            e = e12;
        }
        return new int[]{i12, i11};
    }

    /* JADX INFO: renamed from: j */
    public static int[] m70515j(String str) {
        int iM75640m;
        int iM75640m2 = 0;
        try {
            C14461a c14461a = new C14461a(str);
            iM75640m = c14461a.m75640m("ImageWidth", 1);
            try {
                iM75640m2 = c14461a.m75640m("ImageLength", 1);
            } catch (Exception e10) {
                e = e10;
                e.printStackTrace();
            }
        } catch (Exception e11) {
            e = e11;
            iM75640m = 0;
        }
        return new int[]{iM75640m, iM75640m2};
    }

    /* JADX INFO: renamed from: k */
    public static int[] m70516k(Context context, String str) {
        int[] iArr = new int[2];
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getApplicationContext().getContentResolver().query(Uri.parse(str), null, null, null);
            if (cursorQuery != null) {
                cursorQuery.moveToFirst();
                iArr[0] = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("width"));
                iArr[1] = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("height"));
            }
            if (cursorQuery != null) {
                return iArr;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: l */
    public static long m70517l(Context context, Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(context, uri);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            Objects.requireNonNull(strExtractMetadata);
            return Long.parseLong(strExtractMetadata);
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    /* JADX INFO: renamed from: m */
    public static long m70518m(String str) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            Objects.requireNonNull(strExtractMetadata);
            return Long.parseLong(strExtractMetadata);
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    /* JADX INFO: renamed from: n */
    public static int m70519n(Context context, Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(context, uri);
            int iM70577a = C13129o.m70577a(mediaMetadataRetriever.extractMetadata(24));
            if (iM70577a != 90) {
                return iM70577a != 270 ? 0 : 8;
            }
            return 6;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: o */
    public static int m70520o(String str) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            int iM70577a = C13129o.m70577a(mediaMetadataRetriever.extractMetadata(24));
            if (iM70577a != 90) {
                return iM70577a != 270 ? 0 : 8;
            }
            return 6;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m70521p(Context context, Uri uri, LocalMedia localMedia) {
        C2199a.m9315h(new a(context, uri, localMedia));
    }

    /* JADX INFO: renamed from: q */
    public static int[] m70522q(String str) {
        int[] iArr = new int[2];
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            iArr[0] = C13129o.m70577a(mediaMetadataRetriever.extractMetadata(18));
            iArr[1] = C13129o.m70577a(mediaMetadataRetriever.extractMetadata(19));
            return iArr;
        } catch (Exception e10) {
            e10.printStackTrace();
            return iArr;
        }
    }

    /* JADX INFO: renamed from: r */
    public static boolean m70523r(int i10, int i11) {
        return i11 > i10 * 3;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m70524s(LocalMedia localMedia) {
        if (localMedia != null) {
            if (localMedia.getHeight() > localMedia.getWidth() * 3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static void m70525t(Context context, int i10) {
        try {
            context.getApplicationContext().getContentResolver().delete(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{Long.toString(i10)});
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m70526u(Context context, LocalMedia localMedia, boolean z10, boolean z11, InterfaceC19517b<LocalMedia> interfaceC19517b) {
        if (!C16867a.m84265i(localMedia.getMimeType()) || z10) {
            if (!C16867a.m84266j(localMedia.getMimeType()) || z11) {
                if (localMedia.getOrientation() == -1) {
                    C2199a.m9315h(new b(localMedia, context, interfaceC19517b));
                } else if (interfaceC19517b != null) {
                    interfaceC19517b.mo73061a(localMedia);
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m70527v(Context context, LocalMedia localMedia, boolean z10, boolean z11) throws Throwable {
        int iM70519n;
        if (!C16867a.m84265i(localMedia.getMimeType()) || z10) {
            if (!C16867a.m84266j(localMedia.getMimeType()) || z11) {
                if (C16867a.m84265i(localMedia.getMimeType())) {
                    iM70519n = m70513h(context, localMedia.getPath());
                } else if (C16867a.m84266j(localMedia.getMimeType())) {
                    iM70519n = C16867a.m84261e(localMedia.getPath()) ? m70519n(context, Uri.parse(localMedia.getPath())) : m70520o(localMedia.getPath());
                } else {
                    iM70519n = 0;
                }
                if (iM70519n == 6 || iM70519n == 8) {
                    localMedia.setWidth(localMedia.getHeight());
                    localMedia.setHeight(localMedia.getWidth());
                }
                localMedia.setOrientation(iM70519n);
            }
        }
    }
}
