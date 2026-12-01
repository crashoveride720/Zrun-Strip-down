package p734xi;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.umeng.analytics.pro.C11811bx;
import com.yalantis.ucrop.R$string;
import com.zijun.voicelib.llm.LlmConfig;
import dj.C13126l;
import dj.C13129o;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import p520oi.C16867a;

/* JADX INFO: renamed from: xi.b */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class C20198b {

    /* JADX INFO: renamed from: d */
    public static final String f99922d = "b";

    /* JADX INFO: renamed from: e */
    public static final Uri f99923e = MediaStore.Files.getContentUri("external");

    /* JADX INFO: renamed from: f */
    public static final String[] f99924f = {C11811bx.f67178d, "_data", "mime_type", "width", "height", "duration", "_size", "bucket_display_name", "_display_name", "bucket_id"};

    /* JADX INFO: renamed from: g */
    public static final String[] f99925g = {String.valueOf(1), String.valueOf(3)};

    /* JADX INFO: renamed from: a */
    public Context f99926a;

    /* JADX INFO: renamed from: b */
    public boolean f99927b = C13126l.m70566a();

    /* JADX INFO: renamed from: c */
    public PictureSelectionConfig f99928c = PictureSelectionConfig.getInstance();

    public C20198b(Context context) {
        this.f99926a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m95471a(LocalMediaFolder localMediaFolder, LocalMediaFolder localMediaFolder2) {
        if (localMediaFolder.getData() == null || localMediaFolder2.getData() == null) {
            return 0;
        }
        return Integer.compare(localMediaFolder2.getImageNum(), localMediaFolder.getImageNum());
    }

    /* JADX INFO: renamed from: g */
    public static String m95472g(String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder("(media_type=?");
        sb2.append(z10 ? "" : " AND mime_type!='image/gif'");
        sb2.append(" OR media_type=? AND ");
        sb2.append(str);
        sb2.append(") AND _size>0");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: h */
    public static String m95473h() {
        return "media_type=? AND _size>0";
    }

    /* JADX INFO: renamed from: i */
    public static String m95474i(String str) {
        return "media_type=? AND _size>0 AND " + str;
    }

    /* JADX INFO: renamed from: j */
    public static String[] m95475j(int i10) {
        return new String[]{String.valueOf(i10)};
    }

    /* JADX INFO: renamed from: b */
    public final String m95476b(long j10, long j11) {
        int i10 = this.f99928c.videoMaxSecond;
        long jMin = i10 == 0 ? Long.MAX_VALUE : i10;
        if (j10 != 0) {
            jMin = Math.min(jMin, j10);
        }
        return String.format(Locale.CHINA, "%d <%s duration and duration <= %d", Long.valueOf(Math.max(j11, this.f99928c.videoMinSecond)), Math.max(j11, (long) this.f99928c.videoMinSecond) == 0 ? "" : "=", Long.valueOf(jMin));
    }

    /* JADX INFO: renamed from: c */
    public final LocalMediaFolder m95477c(String str, String str2, List<LocalMediaFolder> list) {
        if (!this.f99928c.isFallbackVersion) {
            for (LocalMediaFolder localMediaFolder : list) {
                String name = localMediaFolder.getName();
                if (!TextUtils.isEmpty(name) && name.equals(str2)) {
                    return localMediaFolder;
                }
            }
            LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
            localMediaFolder2.setName(str2);
            localMediaFolder2.setFirstImagePath(str);
            list.add(localMediaFolder2);
            return localMediaFolder2;
        }
        File parentFile = new File(str).getParentFile();
        for (LocalMediaFolder localMediaFolder3 : list) {
            String name2 = localMediaFolder3.getName();
            if (!TextUtils.isEmpty(name2) && parentFile != null && name2.equals(parentFile.getName())) {
                return localMediaFolder3;
            }
        }
        LocalMediaFolder localMediaFolder4 = new LocalMediaFolder();
        localMediaFolder4.setName(parentFile != null ? parentFile.getName() : "");
        localMediaFolder4.setFirstImagePath(str);
        list.add(localMediaFolder4);
        return localMediaFolder4;
    }

    /* JADX INFO: renamed from: d */
    public final String m95478d(long j10) {
        return f99923e.buildUpon().appendPath(C13129o.m70581e(Long.valueOf(j10))).build().toString();
    }

    /* JADX INFO: renamed from: e */
    public final String m95479e() {
        PictureSelectionConfig pictureSelectionConfig = this.f99928c;
        int i10 = pictureSelectionConfig.chooseMode;
        if (i10 == 0) {
            return m95472g(m95476b(0L, 0L), this.f99928c.isGif);
        }
        if (i10 == 1) {
            boolean zIsEmpty = TextUtils.isEmpty(pictureSelectionConfig.specifiedFormat);
            PictureSelectionConfig pictureSelectionConfig2 = this.f99928c;
            if (zIsEmpty) {
                return pictureSelectionConfig2.isGif ? "media_type=? AND _size>0" : "media_type=? AND _size>0 AND mime_type!='image/gif'";
            }
            return "media_type=? AND _size>0 AND mime_type='" + pictureSelectionConfig2.specifiedFormat + "'";
        }
        if (i10 == 2) {
            if (TextUtils.isEmpty(pictureSelectionConfig.specifiedFormat)) {
                return m95473h();
            }
            return "media_type=? AND _size>0 AND mime_type='" + this.f99928c.specifiedFormat + "'";
        }
        if (i10 != 3) {
            return null;
        }
        if (TextUtils.isEmpty(pictureSelectionConfig.specifiedFormat)) {
            return m95474i(m95476b(0L, 500L));
        }
        return "media_type=? AND _size>0 AND mime_type='" + this.f99928c.specifiedFormat + "'";
    }

    /* JADX INFO: renamed from: f */
    public final String[] m95480f() {
        int i10 = this.f99928c.chooseMode;
        if (i10 == 0) {
            return f99925g;
        }
        if (i10 == 1) {
            return m95475j(1);
        }
        if (i10 == 2) {
            return m95475j(3);
        }
        if (i10 != 3) {
            return null;
        }
        return m95475j(2);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e5 A[Catch: all -> 0x0098, Exception -> 0x009d, PHI: r7
      0x00e5: PHI (r7v6 java.lang.String) = (r7v5 java.lang.String), (r7v9 java.lang.String), (r7v9 java.lang.String) binds: [B:21:0x00ba, B:28:0x00d1, B:30:0x00d7] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x009d, blocks: (B:8:0x0066, B:9:0x0085, B:11:0x0091, B:17:0x00a4, B:19:0x00ae, B:20:0x00b2, B:22:0x00bc, B:24:0x00c2, B:27:0x00cd, B:29:0x00d3, B:26:0x00c8, B:34:0x00e5, B:36:0x00eb, B:39:0x00f6, B:41:0x00fc, B:44:0x0107), top: B:109:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x012f A[Catch: all -> 0x0167, Exception -> 0x016a, TryCatch #1 {Exception -> 0x016a, blocks: (B:75:0x01b8, B:77:0x01be, B:79:0x01c4, B:82:0x01e4, B:84:0x01f1, B:83:0x01eb, B:46:0x0125, B:48:0x012f, B:51:0x013b, B:53:0x0141, B:55:0x014b, B:58:0x0151, B:60:0x0155, B:74:0x0171), top: B:111:0x01b8 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0141 A[Catch: all -> 0x0167, Exception -> 0x016a, TryCatch #1 {Exception -> 0x016a, blocks: (B:75:0x01b8, B:77:0x01be, B:79:0x01c4, B:82:0x01e4, B:84:0x01f1, B:83:0x01eb, B:46:0x0125, B:48:0x012f, B:51:0x013b, B:53:0x0141, B:55:0x014b, B:58:0x0151, B:60:0x0155, B:74:0x0171), top: B:111:0x01b8 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x014b A[Catch: all -> 0x0167, Exception -> 0x016a, TryCatch #1 {Exception -> 0x016a, blocks: (B:75:0x01b8, B:77:0x01be, B:79:0x01c4, B:82:0x01e4, B:84:0x01f1, B:83:0x01eb, B:46:0x0125, B:48:0x012f, B:51:0x013b, B:53:0x0141, B:55:0x014b, B:58:0x0151, B:60:0x0155, B:74:0x0171), top: B:111:0x01b8 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0151 A[Catch: all -> 0x0167, Exception -> 0x016a, TryCatch #1 {Exception -> 0x016a, blocks: (B:75:0x01b8, B:77:0x01be, B:79:0x01c4, B:82:0x01e4, B:84:0x01f1, B:83:0x01eb, B:46:0x0125, B:48:0x012f, B:51:0x013b, B:53:0x0141, B:55:0x014b, B:58:0x0151, B:60:0x0155, B:74:0x0171), top: B:111:0x01b8 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x016d  */
    /* JADX INFO: renamed from: k */
    public List<LocalMediaFolder> m95481k() throws Throwable {
        Cursor cursor;
        List<LocalMediaFolder> list;
        long j10;
        long j11;
        float f10;
        int i10;
        int i11;
        ArrayList arrayList;
        LocalMediaFolder localMediaFolder;
        int i12;
        int i13;
        ContentResolver contentResolver = this.f99926a.getContentResolver();
        Uri uri = f99923e;
        String[] strArr = f99924f;
        Cursor cursorQuery = contentResolver.query(uri, strArr, m95479e(), m95480f(), "_id DESC");
        if (cursorQuery == null) {
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            return null;
        }
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
                ArrayList arrayList3 = new ArrayList();
                if (cursorQuery.getCount() > 0) {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(strArr[0]);
                    int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow(strArr[1]);
                    int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow(strArr[2]);
                    int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow(strArr[3]);
                    int columnIndexOrThrow5 = cursorQuery.getColumnIndexOrThrow(strArr[4]);
                    int columnIndexOrThrow6 = cursorQuery.getColumnIndexOrThrow(strArr[5]);
                    int columnIndexOrThrow7 = cursorQuery.getColumnIndexOrThrow(strArr[6]);
                    list = null;
                    try {
                        int columnIndexOrThrow8 = cursorQuery.getColumnIndexOrThrow(strArr[7]);
                        int columnIndexOrThrow9 = cursorQuery.getColumnIndexOrThrow(strArr[8]);
                        int columnIndexOrThrow10 = cursorQuery.getColumnIndexOrThrow(strArr[9]);
                        cursorQuery.moveToFirst();
                        LocalMediaFolder localMediaFolder3 = localMediaFolder2;
                        ArrayList arrayList4 = arrayList3;
                        while (true) {
                            long j12 = cursorQuery.getLong(columnIndexOrThrow);
                            String string = cursorQuery.getString(columnIndexOrThrow2);
                            String strM95478d = this.f99927b ? m95478d(j12) : string;
                            String string2 = cursorQuery.getString(columnIndexOrThrow3);
                            if (TextUtils.isEmpty(string2)) {
                                string2 = C16867a.m84274r();
                            }
                            if (string2.endsWith("image/*")) {
                                string2 = C16867a.m84261e(strM95478d) ? C16867a.m84257a(string) : C16867a.m84257a(strM95478d);
                                if (!this.f99928c.isGif && C16867a.m84262f(string2)) {
                                    cursor = cursorQuery;
                                    i10 = columnIndexOrThrow8;
                                    i11 = columnIndexOrThrow10;
                                    localMediaFolder = localMediaFolder3;
                                    arrayList = arrayList4;
                                } else if (this.f99928c.isWebp) {
                                    int i14 = cursorQuery.getInt(columnIndexOrThrow4);
                                    int i15 = cursorQuery.getInt(columnIndexOrThrow5);
                                    j10 = cursorQuery.getLong(columnIndexOrThrow6);
                                    j11 = cursorQuery.getLong(columnIndexOrThrow7);
                                    String string3 = cursorQuery.getString(columnIndexOrThrow8);
                                    String string4 = cursorQuery.getString(columnIndexOrThrow9);
                                    long j13 = cursorQuery.getLong(columnIndexOrThrow10);
                                    cursor = cursorQuery;
                                    f10 = this.f99928c.filterFileSize;
                                    if (f10 > LlmConfig.TEMPERATURE_MIN) {
                                    }
                                    if (C16867a.m84266j(string2)) {
                                        PictureSelectionConfig pictureSelectionConfig = this.f99928c;
                                        i10 = columnIndexOrThrow8;
                                        i12 = pictureSelectionConfig.videoMinSecond;
                                        i11 = columnIndexOrThrow10;
                                        if (i12 <= 0) {
                                        }
                                        localMediaFolder = localMediaFolder3;
                                        arrayList = arrayList4;
                                    } else {
                                        i10 = columnIndexOrThrow8;
                                        i11 = columnIndexOrThrow10;
                                    }
                                    LocalMedia localMedia = new LocalMedia(j12, strM95478d, string, string4, string3, j10, this.f99928c.chooseMode, string2, i14, i15, j11, j13);
                                    LocalMediaFolder localMediaFolderM95477c = m95477c(strM95478d, string3, arrayList2);
                                    localMediaFolderM95477c.setBucketId(localMedia.getBucketId());
                                    localMediaFolderM95477c.getData().add(localMedia);
                                    localMediaFolderM95477c.setImageNum(localMediaFolderM95477c.getImageNum() + 1);
                                    localMediaFolderM95477c.setBucketId(localMedia.getBucketId());
                                    arrayList = arrayList4;
                                    arrayList.add(localMedia);
                                    localMediaFolder = localMediaFolder3;
                                    localMediaFolder.setImageNum(localMediaFolder3.getImageNum() + 1);
                                } else {
                                    int i16 = cursorQuery.getInt(columnIndexOrThrow4);
                                    int i17 = cursorQuery.getInt(columnIndexOrThrow5);
                                    j10 = cursorQuery.getLong(columnIndexOrThrow6);
                                    j11 = cursorQuery.getLong(columnIndexOrThrow7);
                                    String string5 = cursorQuery.getString(columnIndexOrThrow8);
                                    String string6 = cursorQuery.getString(columnIndexOrThrow9);
                                    long j14 = cursorQuery.getLong(columnIndexOrThrow10);
                                    cursor = cursorQuery;
                                    f10 = this.f99928c.filterFileSize;
                                    if (f10 > LlmConfig.TEMPERATURE_MIN) {
                                    }
                                    if (C16867a.m84266j(string2)) {
                                        PictureSelectionConfig pictureSelectionConfig2 = this.f99928c;
                                        i10 = columnIndexOrThrow8;
                                        i12 = pictureSelectionConfig2.videoMinSecond;
                                        i11 = columnIndexOrThrow10;
                                        if (i12 <= 0) {
                                        }
                                        localMediaFolder = localMediaFolder3;
                                        arrayList = arrayList4;
                                    } else {
                                        i10 = columnIndexOrThrow8;
                                        i11 = columnIndexOrThrow10;
                                    }
                                    LocalMedia localMedia2 = new LocalMedia(j12, strM95478d, string, string6, string5, j10, this.f99928c.chooseMode, string2, i16, i17, j11, j14);
                                    LocalMediaFolder localMediaFolderM95477c2 = m95477c(strM95478d, string5, arrayList2);
                                    localMediaFolderM95477c2.setBucketId(localMedia2.getBucketId());
                                    localMediaFolderM95477c2.getData().add(localMedia2);
                                    localMediaFolderM95477c2.setImageNum(localMediaFolderM95477c2.getImageNum() + 1);
                                    localMediaFolderM95477c2.setBucketId(localMedia2.getBucketId());
                                    arrayList = arrayList4;
                                    arrayList.add(localMedia2);
                                    localMediaFolder = localMediaFolder3;
                                    localMediaFolder.setImageNum(localMediaFolder3.getImageNum() + 1);
                                }
                            } else if ((this.f99928c.isWebp || !string2.startsWith(C16867a.m84276t())) && (this.f99928c.isBmp || !string2.startsWith(C16867a.m84272p()))) {
                                int i18 = cursorQuery.getInt(columnIndexOrThrow4);
                                int i19 = cursorQuery.getInt(columnIndexOrThrow5);
                                j10 = cursorQuery.getLong(columnIndexOrThrow6);
                                j11 = cursorQuery.getLong(columnIndexOrThrow7);
                                String string7 = cursorQuery.getString(columnIndexOrThrow8);
                                String string8 = cursorQuery.getString(columnIndexOrThrow9);
                                long j15 = cursorQuery.getLong(columnIndexOrThrow10);
                                cursor = cursorQuery;
                                f10 = this.f99928c.filterFileSize;
                                if (f10 > LlmConfig.TEMPERATURE_MIN || j11 <= f10 * 1048576.0f) {
                                    if (C16867a.m84266j(string2)) {
                                        PictureSelectionConfig pictureSelectionConfig3 = this.f99928c;
                                        i10 = columnIndexOrThrow8;
                                        i12 = pictureSelectionConfig3.videoMinSecond;
                                        i11 = columnIndexOrThrow10;
                                        if ((i12 <= 0 && j10 < i12) || (((i13 = pictureSelectionConfig3.videoMaxSecond) > 0 && j10 > i13) || j10 == 0 || j11 <= 0)) {
                                            localMediaFolder = localMediaFolder3;
                                            arrayList = arrayList4;
                                        }
                                    } else {
                                        i10 = columnIndexOrThrow8;
                                        i11 = columnIndexOrThrow10;
                                    }
                                    LocalMedia localMedia3 = new LocalMedia(j12, strM95478d, string, string8, string7, j10, this.f99928c.chooseMode, string2, i18, i19, j11, j15);
                                    LocalMediaFolder localMediaFolderM95477c3 = m95477c(strM95478d, string7, arrayList2);
                                    localMediaFolderM95477c3.setBucketId(localMedia3.getBucketId());
                                    localMediaFolderM95477c3.getData().add(localMedia3);
                                    localMediaFolderM95477c3.setImageNum(localMediaFolderM95477c3.getImageNum() + 1);
                                    localMediaFolderM95477c3.setBucketId(localMedia3.getBucketId());
                                    arrayList = arrayList4;
                                    arrayList.add(localMedia3);
                                    localMediaFolder = localMediaFolder3;
                                    localMediaFolder.setImageNum(localMediaFolder3.getImageNum() + 1);
                                } else {
                                    i10 = columnIndexOrThrow8;
                                    i11 = columnIndexOrThrow10;
                                    localMediaFolder = localMediaFolder3;
                                    arrayList = arrayList4;
                                }
                            } else {
                                cursor = cursorQuery;
                                i10 = columnIndexOrThrow8;
                                i11 = columnIndexOrThrow10;
                                localMediaFolder = localMediaFolder3;
                                arrayList = arrayList4;
                            }
                            try {
                                try {
                                    if (!cursor.moveToNext()) {
                                        break;
                                    }
                                    arrayList4 = arrayList;
                                    localMediaFolder3 = localMediaFolder;
                                    cursorQuery = cursor;
                                    columnIndexOrThrow8 = i10;
                                    columnIndexOrThrow10 = i11;
                                } catch (Exception e10) {
                                    e = e10;
                                    e.printStackTrace();
                                    Log.i(f99922d, "loadAllMedia Data Error: " + e.getMessage());
                                    if (!cursor.isClosed()) {
                                        cursor.close();
                                    }
                                    return list;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            th = th2;
                            if (!cursor.isClosed()) {
                                cursor.close();
                            }
                            throw th;
                        }
                        if (arrayList.size() > 0) {
                            m95482l(arrayList2);
                            arrayList2.add(0, localMediaFolder);
                            localMediaFolder.setFirstImagePath(arrayList.get(0).getPath());
                            int i20 = this.f99928c.chooseMode;
                            int iM84271o = C16867a.m84271o();
                            Context context = this.f99926a;
                            localMediaFolder.setName(i20 == iM84271o ? context.getString(R$string.picture_all_audio) : context.getString(R$string.picture_camera_roll));
                            localMediaFolder.setBucketId(-1L);
                            localMediaFolder.setOfAllType(this.f99928c.chooseMode);
                            localMediaFolder.setCameraFolder(true);
                            localMediaFolder.setData(arrayList);
                        }
                    } catch (Exception e11) {
                        e = e11;
                        cursor = cursorQuery;
                    }
                } else {
                    cursor = cursorQuery;
                }
                if (!cursor.isClosed()) {
                    cursor.close();
                }
                return arrayList2;
            } catch (Throwable th3) {
                th = th3;
                cursor = cursorQuery;
            }
        } catch (Exception e12) {
            e = e12;
            cursor = cursorQuery;
            list = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m95482l(List<LocalMediaFolder> list) {
        Collections.sort(list, new Comparator() { // from class: xi.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C20198b.m95471a((LocalMediaFolder) obj, (LocalMediaFolder) obj2);
            }
        });
    }
}
