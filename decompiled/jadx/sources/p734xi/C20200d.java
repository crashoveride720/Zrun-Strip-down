package p734xi;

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
import dj.C13122h;
import dj.C13123i;
import dj.C13126l;
import dj.C13129o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import p050cj.C2199a;
import p520oi.C16867a;
import si.C18496a;
import vi.InterfaceC19523h;

/* JADX INFO: renamed from: xi.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C20200d {

    /* JADX INFO: renamed from: c */
    public static final String f99929c = "d";

    /* JADX INFO: renamed from: d */
    public static final Uri f99930d = MediaStore.Files.getContentUri("external");

    /* JADX INFO: renamed from: e */
    public static final String[] f99931e = {String.valueOf(1), String.valueOf(3)};

    /* JADX INFO: renamed from: f */
    public static final String[] f99932f = {C11811bx.f67178d, "bucket_id", "bucket_display_name", "mime_type"};

    /* JADX INFO: renamed from: g */
    public static final String[] f99933g = {C11811bx.f67178d, "_data", "bucket_id", "bucket_display_name", "mime_type", "COUNT(*) AS count"};

    /* JADX INFO: renamed from: h */
    public static final String[] f99934h = {C11811bx.f67178d, "_data", "mime_type", "width", "height", "duration", "_size", "bucket_display_name", "_display_name", "bucket_id"};

    /* JADX INFO: renamed from: i */
    public static C20200d f99935i;

    /* JADX INFO: renamed from: a */
    public Context f99936a;

    /* JADX INFO: renamed from: b */
    public PictureSelectionConfig f99937b = PictureSelectionConfig.getInstance();

    /* JADX INFO: renamed from: xi.d$a */
    public class a extends C2199a.c<C18496a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ long f99938f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ int f99939g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ int f99940h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f99941i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC19523h f99942j;

        public a(long j10, int i10, int i11, int i12, InterfaceC19523h interfaceC19523h) {
            this.f99938f = j10;
            this.f99939g = i10;
            this.f99940h = i11;
            this.f99941i = i12;
            this.f99942j = interfaceC19523h;
        }

        /* JADX WARN: Code duplicated, block: B:103:0x0247  */
        /* JADX WARN: Code duplicated, block: B:133:0x02c6  */
        /* JADX WARN: Code duplicated, block: B:138:0x02d2  */
        /* JADX WARN: Code duplicated, block: B:38:0x0148  */
        /* JADX WARN: Code duplicated, block: B:41:0x0150 A[Catch: all -> 0x0213, Exception -> 0x0218, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0213, blocks: (B:21:0x0098, B:23:0x00a4, B:24:0x0115, B:34:0x0138, B:41:0x0150, B:44:0x015e, B:55:0x0186, B:60:0x019b, B:65:0x01b0, B:74:0x01f4, B:76:0x01fa, B:78:0x0204), top: B:144:0x0098 }] */
        /* JADX WARN: Code duplicated, block: B:43:0x015a A[Catch: all -> 0x012c, Exception -> 0x014d, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x014d, blocks: (B:36:0x0142, B:43:0x015a, B:46:0x0166, B:48:0x016c, B:50:0x0175, B:52:0x017f, B:49:0x0171, B:57:0x0190, B:62:0x01a5, B:69:0x01df), top: B:146:0x0142 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0166 A[Catch: all -> 0x012c, Exception -> 0x014d, TRY_ENTER, TryCatch #4 {Exception -> 0x014d, blocks: (B:36:0x0142, B:43:0x015a, B:46:0x0166, B:48:0x016c, B:50:0x0175, B:52:0x017f, B:49:0x0171, B:57:0x0190, B:62:0x01a5, B:69:0x01df), top: B:146:0x0142 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x016c A[Catch: all -> 0x012c, Exception -> 0x014d, TryCatch #4 {Exception -> 0x014d, blocks: (B:36:0x0142, B:43:0x015a, B:46:0x0166, B:48:0x016c, B:50:0x0175, B:52:0x017f, B:49:0x0171, B:57:0x0190, B:62:0x01a5, B:69:0x01df), top: B:146:0x0142 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0171 A[Catch: all -> 0x012c, Exception -> 0x014d, TryCatch #4 {Exception -> 0x014d, blocks: (B:36:0x0142, B:43:0x015a, B:46:0x0166, B:48:0x016c, B:50:0x0175, B:52:0x017f, B:49:0x0171, B:57:0x0190, B:62:0x01a5, B:69:0x01df), top: B:146:0x0142 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x0186 A[Catch: all -> 0x0213, Exception -> 0x0218, PHI: r2
          0x0186: PHI (r2v16 java.lang.String) = (r2v15 java.lang.String), (r2v47 java.lang.String), (r2v47 java.lang.String) binds: [B:45:0x0164, B:51:0x017d, B:53:0x0183] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0213, blocks: (B:21:0x0098, B:23:0x00a4, B:24:0x0115, B:34:0x0138, B:41:0x0150, B:44:0x015e, B:55:0x0186, B:60:0x019b, B:65:0x01b0, B:74:0x01f4, B:76:0x01fa, B:78:0x0204), top: B:144:0x0098 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0190 A[Catch: all -> 0x012c, Exception -> 0x014d, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x014d, blocks: (B:36:0x0142, B:43:0x015a, B:46:0x0166, B:48:0x016c, B:50:0x0175, B:52:0x017f, B:49:0x0171, B:57:0x0190, B:62:0x01a5, B:69:0x01df), top: B:146:0x0142 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x019b A[Catch: all -> 0x0213, Exception -> 0x0218, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0213, blocks: (B:21:0x0098, B:23:0x00a4, B:24:0x0115, B:34:0x0138, B:41:0x0150, B:44:0x015e, B:55:0x0186, B:60:0x019b, B:65:0x01b0, B:74:0x01f4, B:76:0x01fa, B:78:0x0204), top: B:144:0x0098 }] */
        /* JADX WARN: Code duplicated, block: B:68:0x01dc  */
        /* JADX WARN: Code duplicated, block: B:73:0x01f2 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:76:0x01fa A[Catch: all -> 0x0213, Exception -> 0x0218, TryCatch #5 {all -> 0x0213, blocks: (B:21:0x0098, B:23:0x00a4, B:24:0x0115, B:34:0x0138, B:41:0x0150, B:44:0x015e, B:55:0x0186, B:60:0x019b, B:65:0x01b0, B:74:0x01f4, B:76:0x01fa, B:78:0x0204), top: B:144:0x0098 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x0204 A[Catch: all -> 0x0213, Exception -> 0x0218, TRY_LEAVE, TryCatch #5 {all -> 0x0213, blocks: (B:21:0x0098, B:23:0x00a4, B:24:0x0115, B:34:0x0138, B:41:0x0150, B:44:0x015e, B:55:0x0186, B:60:0x019b, B:65:0x01b0, B:74:0x01f4, B:76:0x01fa, B:78:0x0204), top: B:144:0x0098 }] */
        /* JADX WARN: Code duplicated, block: B:87:0x021c  */
        /* JADX WARN: Code duplicated, block: B:90:0x0227 A[Catch: all -> 0x0235, Exception -> 0x0237, TryCatch #10 {Exception -> 0x0237, all -> 0x0235, blocks: (B:105:0x025e, B:112:0x0275, B:116:0x0280, B:88:0x021d, B:90:0x0227, B:104:0x0248), top: B:155:0x025e }] */
        /* JADX WARN: Code duplicated, block: B:97:0x023b  */
        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public C18496a mo9326b() throws Throwable {
            C18496a c18496a;
            Cursor cursor;
            Cursor cursorQuery;
            Cursor cursor2;
            String strM95507x;
            int i10;
            String string;
            long j10;
            long j11;
            String str;
            Cursor cursor3 = null;
            c18496a = null;
            C18496a c18496a2 = null;
            cursor3 = null;
            try {
                if (C13126l.m70567b()) {
                    try {
                        cursorQuery = C20200d.this.f99936a.getContentResolver().query(C20200d.f99930d, C20200d.f99934h, C13122h.m70507b(C20200d.this.m95515v(this.f99938f), C20200d.this.m95516w(this.f99938f), this.f99939g, (this.f99940h - 1) * this.f99941i), null);
                    } catch (Exception e10) {
                        e = e10;
                        cursor = null;
                        c18496a = null;
                        e.printStackTrace();
                        Log.i(C20200d.f99929c, "loadMedia Page Data Error: " + e.getMessage());
                        if (cursor != null) {
                            cursor.close();
                        }
                        return c18496a;
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursor3 != null) {
                            cursor3.close();
                        }
                        throw th;
                    }
                } else {
                    if (this.f99940h == -1) {
                        str = "_id DESC";
                    } else {
                        str = "_id DESC limit " + this.f99939g + " offset " + ((this.f99940h - 1) * this.f99941i);
                    }
                    cursorQuery = C20200d.this.f99936a.getContentResolver().query(C20200d.f99930d, C20200d.f99934h, C20200d.this.m95515v(this.f99938f), C20200d.this.m95516w(this.f99938f), str);
                }
                cursor = cursorQuery;
                if (cursor == null) {
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return null;
                }
                try {
                    try {
                        ArrayList arrayList = new ArrayList();
                        if (cursor.getCount() > 0) {
                            int columnIndexOrThrow = cursor.getColumnIndexOrThrow(C20200d.f99934h[0]);
                            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(C20200d.f99934h[1]);
                            int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow(C20200d.f99934h[2]);
                            int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow(C20200d.f99934h[3]);
                            int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow(C20200d.f99934h[4]);
                            int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow(C20200d.f99934h[5]);
                            int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow(C20200d.f99934h[6]);
                            int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow(C20200d.f99934h[7]);
                            int columnIndexOrThrow9 = cursor.getColumnIndexOrThrow(C20200d.f99934h[8]);
                            int columnIndexOrThrow10 = cursor.getColumnIndexOrThrow(C20200d.f99934h[9]);
                            cursor.moveToFirst();
                            while (true) {
                                long j12 = cursor.getLong(columnIndexOrThrow);
                                String string2 = cursor.getString(columnIndexOrThrow2);
                                if (C13126l.m70566a()) {
                                    try {
                                        try {
                                            strM95507x = C20200d.m95507x(j12);
                                        } catch (Exception e11) {
                                            e = e11;
                                            c18496a = c18496a2;
                                            e.printStackTrace();
                                            Log.i(C20200d.f99929c, "loadMedia Page Data Error: " + e.getMessage());
                                            if (cursor != null && !cursor.isClosed()) {
                                                cursor.close();
                                            }
                                            return c18496a;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        cursor3 = cursor;
                                        if (cursor3 != null && !cursor3.isClosed()) {
                                            cursor3.close();
                                        }
                                        throw th;
                                    }
                                } else {
                                    strM95507x = string2;
                                }
                                c18496a = c18496a2;
                                try {
                                    if (C20200d.this.f99937b.isFilterInvalidFile) {
                                        try {
                                            if (C13123i.m70550s(string2)) {
                                                string = cursor.getString(columnIndexOrThrow3);
                                                if (TextUtils.isEmpty(string)) {
                                                    string = C16867a.m84274r();
                                                }
                                                if (!string.endsWith("image/*")) {
                                                    if (C16867a.m84261e(strM95507x)) {
                                                        string = C16867a.m84257a(string2);
                                                    } else {
                                                        string = C16867a.m84257a(strM95507x);
                                                    }
                                                    if (C20200d.this.f99937b.isGif && C16867a.m84262f(string)) {
                                                        cursor2 = cursor;
                                                        i10 = columnIndexOrThrow2;
                                                    } else if (C20200d.this.f99937b.isWebp) {
                                                        int i11 = cursor.getInt(columnIndexOrThrow4);
                                                        int i12 = cursor.getInt(columnIndexOrThrow5);
                                                        j10 = cursor.getLong(columnIndexOrThrow6);
                                                        i10 = columnIndexOrThrow2;
                                                        j11 = cursor.getLong(columnIndexOrThrow7);
                                                        String string3 = cursor.getString(columnIndexOrThrow8);
                                                        String string4 = cursor.getString(columnIndexOrThrow9);
                                                        long j13 = cursor.getLong(columnIndexOrThrow10);
                                                        if (C20200d.this.f99937b.filterFileSize > LlmConfig.TEMPERATURE_MIN) {
                                                        }
                                                        if (C16867a.m84266j(string)) {
                                                            if (C20200d.this.f99937b.videoMinSecond > 0) {
                                                                cursor2 = cursor;
                                                                if (j10 >= C20200d.this.f99937b.videoMinSecond) {
                                                                }
                                                            } else {
                                                                cursor2 = cursor;
                                                            }
                                                            if (C20200d.this.f99937b.videoMaxSecond > 0) {
                                                            }
                                                        } else {
                                                            cursor2 = cursor;
                                                        }
                                                        arrayList.add(new LocalMedia(j12, strM95507x, string2, string4, string3, j10, C20200d.this.f99937b.chooseMode, string, i11, i12, j11, j13));
                                                    } else {
                                                        int i13 = cursor.getInt(columnIndexOrThrow4);
                                                        int i14 = cursor.getInt(columnIndexOrThrow5);
                                                        j10 = cursor.getLong(columnIndexOrThrow6);
                                                        i10 = columnIndexOrThrow2;
                                                        j11 = cursor.getLong(columnIndexOrThrow7);
                                                        String string5 = cursor.getString(columnIndexOrThrow8);
                                                        String string6 = cursor.getString(columnIndexOrThrow9);
                                                        long j14 = cursor.getLong(columnIndexOrThrow10);
                                                        if (C20200d.this.f99937b.filterFileSize > LlmConfig.TEMPERATURE_MIN) {
                                                        }
                                                        if (C16867a.m84266j(string)) {
                                                            if (C20200d.this.f99937b.videoMinSecond > 0) {
                                                                cursor2 = cursor;
                                                                if (j10 >= C20200d.this.f99937b.videoMinSecond) {
                                                                }
                                                            } else {
                                                                cursor2 = cursor;
                                                            }
                                                            if (C20200d.this.f99937b.videoMaxSecond > 0) {
                                                            }
                                                        } else {
                                                            cursor2 = cursor;
                                                        }
                                                        arrayList.add(new LocalMedia(j12, strM95507x, string2, string6, string5, j10, C20200d.this.f99937b.chooseMode, string, i13, i14, j11, j14));
                                                    }
                                                } else if ((C20200d.this.f99937b.isWebp || !string.startsWith(C16867a.m84276t())) && (C20200d.this.f99937b.isBmp || !string.startsWith(C16867a.m84272p()))) {
                                                    int i15 = cursor.getInt(columnIndexOrThrow4);
                                                    int i16 = cursor.getInt(columnIndexOrThrow5);
                                                    j10 = cursor.getLong(columnIndexOrThrow6);
                                                    i10 = columnIndexOrThrow2;
                                                    j11 = cursor.getLong(columnIndexOrThrow7);
                                                    String string7 = cursor.getString(columnIndexOrThrow8);
                                                    String string8 = cursor.getString(columnIndexOrThrow9);
                                                    long j15 = cursor.getLong(columnIndexOrThrow10);
                                                    if (C20200d.this.f99937b.filterFileSize > LlmConfig.TEMPERATURE_MIN || j11 <= C20200d.this.f99937b.filterFileSize * 1048576.0f) {
                                                        if (C16867a.m84266j(string)) {
                                                            if (C20200d.this.f99937b.videoMinSecond > 0) {
                                                                cursor2 = cursor;
                                                                if (j10 >= C20200d.this.f99937b.videoMinSecond) {
                                                                }
                                                            } else {
                                                                cursor2 = cursor;
                                                            }
                                                            if ((C20200d.this.f99937b.videoMaxSecond > 0 || j10 <= C20200d.this.f99937b.videoMaxSecond) && j10 != 0 && j11 > 0) {
                                                            }
                                                        } else {
                                                            cursor2 = cursor;
                                                        }
                                                        arrayList.add(new LocalMedia(j12, strM95507x, string2, string8, string7, j10, C20200d.this.f99937b.chooseMode, string, i15, i16, j11, j15));
                                                    } else {
                                                        cursor2 = cursor;
                                                    }
                                                } else {
                                                    cursor2 = cursor;
                                                    i10 = columnIndexOrThrow2;
                                                }
                                            } else {
                                                cursor2 = cursor;
                                                i10 = columnIndexOrThrow2;
                                            }
                                        } catch (Exception e12) {
                                            e = e12;
                                            e.printStackTrace();
                                            Log.i(C20200d.f99929c, "loadMedia Page Data Error: " + e.getMessage());
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            return c18496a;
                                        }
                                    } else {
                                        string = cursor.getString(columnIndexOrThrow3);
                                        if (TextUtils.isEmpty(string)) {
                                            string = C16867a.m84274r();
                                        }
                                        if (!string.endsWith("image/*")) {
                                            if (C16867a.m84261e(strM95507x)) {
                                                string = C16867a.m84257a(string2);
                                            } else {
                                                string = C16867a.m84257a(strM95507x);
                                            }
                                            if (C20200d.this.f99937b.isGif) {
                                                if (C20200d.this.f99937b.isWebp) {
                                                    int i17 = cursor.getInt(columnIndexOrThrow4);
                                                    int i18 = cursor.getInt(columnIndexOrThrow5);
                                                    j10 = cursor.getLong(columnIndexOrThrow6);
                                                    i10 = columnIndexOrThrow2;
                                                    j11 = cursor.getLong(columnIndexOrThrow7);
                                                    String string9 = cursor.getString(columnIndexOrThrow8);
                                                    String string10 = cursor.getString(columnIndexOrThrow9);
                                                    long j16 = cursor.getLong(columnIndexOrThrow10);
                                                    if (C20200d.this.f99937b.filterFileSize > LlmConfig.TEMPERATURE_MIN) {
                                                    }
                                                    if (C16867a.m84266j(string)) {
                                                        if (C20200d.this.f99937b.videoMinSecond > 0) {
                                                            cursor2 = cursor;
                                                            if (j10 >= C20200d.this.f99937b.videoMinSecond) {
                                                            }
                                                        } else {
                                                            cursor2 = cursor;
                                                        }
                                                        if (C20200d.this.f99937b.videoMaxSecond > 0) {
                                                        }
                                                    } else {
                                                        cursor2 = cursor;
                                                    }
                                                    arrayList.add(new LocalMedia(j12, strM95507x, string2, string10, string9, j10, C20200d.this.f99937b.chooseMode, string, i17, i18, j11, j16));
                                                } else {
                                                    int i19 = cursor.getInt(columnIndexOrThrow4);
                                                    int i110 = cursor.getInt(columnIndexOrThrow5);
                                                    j10 = cursor.getLong(columnIndexOrThrow6);
                                                    i10 = columnIndexOrThrow2;
                                                    j11 = cursor.getLong(columnIndexOrThrow7);
                                                    String string11 = cursor.getString(columnIndexOrThrow8);
                                                    String string12 = cursor.getString(columnIndexOrThrow9);
                                                    long j17 = cursor.getLong(columnIndexOrThrow10);
                                                    if (C20200d.this.f99937b.filterFileSize > LlmConfig.TEMPERATURE_MIN) {
                                                    }
                                                    if (C16867a.m84266j(string)) {
                                                        if (C20200d.this.f99937b.videoMinSecond > 0) {
                                                            cursor2 = cursor;
                                                            if (j10 >= C20200d.this.f99937b.videoMinSecond) {
                                                            }
                                                        } else {
                                                            cursor2 = cursor;
                                                        }
                                                        if (C20200d.this.f99937b.videoMaxSecond > 0) {
                                                        }
                                                    } else {
                                                        cursor2 = cursor;
                                                    }
                                                    arrayList.add(new LocalMedia(j12, strM95507x, string2, string12, string11, j10, C20200d.this.f99937b.chooseMode, string, i19, i110, j11, j17));
                                                }
                                            } else if (C20200d.this.f99937b.isWebp) {
                                                int i111 = cursor.getInt(columnIndexOrThrow4);
                                                int i112 = cursor.getInt(columnIndexOrThrow5);
                                                j10 = cursor.getLong(columnIndexOrThrow6);
                                                i10 = columnIndexOrThrow2;
                                                j11 = cursor.getLong(columnIndexOrThrow7);
                                                String string13 = cursor.getString(columnIndexOrThrow8);
                                                String string14 = cursor.getString(columnIndexOrThrow9);
                                                long j18 = cursor.getLong(columnIndexOrThrow10);
                                                if (C20200d.this.f99937b.filterFileSize > LlmConfig.TEMPERATURE_MIN) {
                                                }
                                                if (C16867a.m84266j(string)) {
                                                    if (C20200d.this.f99937b.videoMinSecond > 0) {
                                                        cursor2 = cursor;
                                                        if (j10 >= C20200d.this.f99937b.videoMinSecond) {
                                                        }
                                                    } else {
                                                        cursor2 = cursor;
                                                    }
                                                    if (C20200d.this.f99937b.videoMaxSecond > 0) {
                                                    }
                                                } else {
                                                    cursor2 = cursor;
                                                }
                                                arrayList.add(new LocalMedia(j12, strM95507x, string2, string14, string13, j10, C20200d.this.f99937b.chooseMode, string, i111, i112, j11, j18));
                                            } else {
                                                int i113 = cursor.getInt(columnIndexOrThrow4);
                                                int i114 = cursor.getInt(columnIndexOrThrow5);
                                                j10 = cursor.getLong(columnIndexOrThrow6);
                                                i10 = columnIndexOrThrow2;
                                                j11 = cursor.getLong(columnIndexOrThrow7);
                                                String string15 = cursor.getString(columnIndexOrThrow8);
                                                String string16 = cursor.getString(columnIndexOrThrow9);
                                                long j19 = cursor.getLong(columnIndexOrThrow10);
                                                if (C20200d.this.f99937b.filterFileSize > LlmConfig.TEMPERATURE_MIN) {
                                                }
                                                if (C16867a.m84266j(string)) {
                                                    if (C20200d.this.f99937b.videoMinSecond > 0) {
                                                        cursor2 = cursor;
                                                        if (j10 >= C20200d.this.f99937b.videoMinSecond) {
                                                        }
                                                    } else {
                                                        cursor2 = cursor;
                                                    }
                                                    if (C20200d.this.f99937b.videoMaxSecond > 0) {
                                                    }
                                                } else {
                                                    cursor2 = cursor;
                                                }
                                                arrayList.add(new LocalMedia(j12, strM95507x, string2, string16, string15, j10, C20200d.this.f99937b.chooseMode, string, i113, i114, j11, j19));
                                            }
                                        } else if (C20200d.this.f99937b.isWebp) {
                                            int i115 = cursor.getInt(columnIndexOrThrow4);
                                            int i116 = cursor.getInt(columnIndexOrThrow5);
                                            j10 = cursor.getLong(columnIndexOrThrow6);
                                            i10 = columnIndexOrThrow2;
                                            j11 = cursor.getLong(columnIndexOrThrow7);
                                            String string17 = cursor.getString(columnIndexOrThrow8);
                                            String string18 = cursor.getString(columnIndexOrThrow9);
                                            long j110 = cursor.getLong(columnIndexOrThrow10);
                                            if (C20200d.this.f99937b.filterFileSize > LlmConfig.TEMPERATURE_MIN) {
                                            }
                                            if (C16867a.m84266j(string)) {
                                                if (C20200d.this.f99937b.videoMinSecond > 0) {
                                                    cursor2 = cursor;
                                                    if (j10 >= C20200d.this.f99937b.videoMinSecond) {
                                                    }
                                                } else {
                                                    cursor2 = cursor;
                                                }
                                                if (C20200d.this.f99937b.videoMaxSecond > 0) {
                                                }
                                            } else {
                                                cursor2 = cursor;
                                            }
                                            arrayList.add(new LocalMedia(j12, strM95507x, string2, string18, string17, j10, C20200d.this.f99937b.chooseMode, string, i115, i116, j11, j110));
                                        } else {
                                            int i117 = cursor.getInt(columnIndexOrThrow4);
                                            int i118 = cursor.getInt(columnIndexOrThrow5);
                                            j10 = cursor.getLong(columnIndexOrThrow6);
                                            i10 = columnIndexOrThrow2;
                                            j11 = cursor.getLong(columnIndexOrThrow7);
                                            String string19 = cursor.getString(columnIndexOrThrow8);
                                            String string110 = cursor.getString(columnIndexOrThrow9);
                                            long j111 = cursor.getLong(columnIndexOrThrow10);
                                            if (C20200d.this.f99937b.filterFileSize > LlmConfig.TEMPERATURE_MIN) {
                                            }
                                            if (C16867a.m84266j(string)) {
                                                if (C20200d.this.f99937b.videoMinSecond > 0) {
                                                    cursor2 = cursor;
                                                    if (j10 >= C20200d.this.f99937b.videoMinSecond) {
                                                    }
                                                } else {
                                                    cursor2 = cursor;
                                                }
                                                if (C20200d.this.f99937b.videoMaxSecond > 0) {
                                                }
                                            } else {
                                                cursor2 = cursor;
                                            }
                                            arrayList.add(new LocalMedia(j12, strM95507x, string2, string110, string19, j10, C20200d.this.f99937b.chooseMode, string, i117, i118, j11, j111));
                                        }
                                    }
                                    try {
                                        if (!cursor2.moveToNext()) {
                                            break;
                                        }
                                        cursor = cursor2;
                                        c18496a2 = c18496a;
                                        columnIndexOrThrow2 = i10;
                                    } catch (Exception e13) {
                                        e = e13;
                                        cursor = cursor2;
                                        e.printStackTrace();
                                        Log.i(C20200d.f99929c, "loadMedia Page Data Error: " + e.getMessage());
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        return c18496a;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        cursor3 = cursor2;
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e14) {
                                    e = e14;
                                    e.printStackTrace();
                                    Log.i(C20200d.f99929c, "loadMedia Page Data Error: " + e.getMessage());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return c18496a;
                                }
                            }
                        } else {
                            c18496a = null;
                            cursor2 = cursor;
                        }
                        C18496a c18496a3 = new C18496a(cursor2.getCount() > 0, arrayList);
                        if (!cursor2.isClosed()) {
                            cursor2.close();
                        }
                        return c18496a3;
                    } catch (Exception e15) {
                        e = e15;
                        c18496a = c18496a2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    cursor2 = cursor;
                }
            } catch (Exception e16) {
                e = e16;
                c18496a = null;
                cursor = null;
            } catch (Throwable th6) {
                th = th6;
            }
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9329g(C18496a c18496a) {
            InterfaceC19523h interfaceC19523h = this.f99942j;
            if (interfaceC19523h == null || c18496a == null) {
                return;
            }
            interfaceC19523h.mo73027a(c18496a.f94210b, this.f99940h, c18496a.f94209a);
        }
    }

    /* JADX INFO: renamed from: xi.d$b */
    public class b extends C2199a.c<List<LocalMediaFolder>> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC19523h f99944f;

        public b(InterfaceC19523h interfaceC19523h) {
            this.f99944f = interfaceC19523h;
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public List<LocalMediaFolder> mo9326b() {
            int i10;
            Cursor cursorQuery = C20200d.this.f99936a.getContentResolver().query(C20200d.f99930d, C13126l.m70566a() ? C20200d.f99932f : C20200d.f99933g, C20200d.this.m95517y(), C20200d.this.m95518z(), "_id DESC");
            try {
                if (cursorQuery != null) {
                    try {
                        int count = cursorQuery.getCount();
                        ArrayList arrayList = new ArrayList();
                        if (count > 0) {
                            if (C13126l.m70566a()) {
                                HashMap map = new HashMap();
                                while (cursorQuery.moveToNext()) {
                                    long j10 = cursorQuery.getLong(cursorQuery.getColumnIndex("bucket_id"));
                                    Long l10 = (Long) map.get(Long.valueOf(j10));
                                    map.put(Long.valueOf(j10), l10 == null ? 1L : Long.valueOf(l10.longValue() + 1));
                                }
                                if (cursorQuery.moveToFirst()) {
                                    HashSet hashSet = new HashSet();
                                    i10 = 0;
                                    do {
                                        long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("bucket_id"));
                                        if (!hashSet.contains(Long.valueOf(j11))) {
                                            LocalMediaFolder localMediaFolder = new LocalMediaFolder();
                                            localMediaFolder.setBucketId(j11);
                                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("bucket_display_name"));
                                            Long l11 = (Long) map.get(Long.valueOf(j11));
                                            long jLongValue = l11.longValue();
                                            long j12 = cursorQuery.getLong(cursorQuery.getColumnIndex(C11811bx.f67178d));
                                            localMediaFolder.setName(string);
                                            localMediaFolder.setImageNum(C13129o.m70577a(l11));
                                            localMediaFolder.setFirstImagePath(C20200d.m95507x(j12));
                                            arrayList.add(localMediaFolder);
                                            hashSet.add(Long.valueOf(j11));
                                            i10 = (int) (((long) i10) + jLongValue);
                                        }
                                    } while (cursorQuery.moveToNext());
                                } else {
                                    i10 = 0;
                                }
                            } else {
                                cursorQuery.moveToFirst();
                                int i11 = 0;
                                do {
                                    LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
                                    long j13 = cursorQuery.getLong(cursorQuery.getColumnIndex("bucket_id"));
                                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("bucket_display_name"));
                                    int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("count"));
                                    localMediaFolder2.setBucketId(j13);
                                    localMediaFolder2.setFirstImagePath(cursorQuery.getString(cursorQuery.getColumnIndex("_data")));
                                    localMediaFolder2.setName(string2);
                                    localMediaFolder2.setImageNum(i12);
                                    arrayList.add(localMediaFolder2);
                                    i11 += i12;
                                } while (cursorQuery.moveToNext());
                                i10 = i11;
                            }
                            C20200d.this.m95512J(arrayList);
                            LocalMediaFolder localMediaFolder3 = new LocalMediaFolder();
                            localMediaFolder3.setImageNum(i10);
                            localMediaFolder3.setChecked(true);
                            localMediaFolder3.setBucketId(-1L);
                            if (cursorQuery.moveToFirst()) {
                                localMediaFolder3.setFirstImagePath(C13126l.m70566a() ? C20200d.m95504s(cursorQuery) : C20200d.m95505t(cursorQuery));
                            }
                            int i13 = C20200d.this.f99937b.chooseMode;
                            int iM84271o = C16867a.m84271o();
                            C20200d c20200d = C20200d.this;
                            localMediaFolder3.setName(i13 == iM84271o ? c20200d.f99936a.getString(R$string.picture_all_audio) : c20200d.f99936a.getString(R$string.picture_camera_roll));
                            localMediaFolder3.setOfAllType(C20200d.this.f99937b.chooseMode);
                            localMediaFolder3.setCameraFolder(true);
                            arrayList.add(0, localMediaFolder3);
                            if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return arrayList;
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        Log.i(C20200d.f99929c, "loadAllMedia Data Error: " + e10.getMessage());
                        if (cursorQuery.isClosed()) {
                            return null;
                        }
                        cursorQuery.close();
                        return null;
                    }
                }
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                return new ArrayList();
            } catch (Throwable th2) {
                if (!cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                throw th2;
            }
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9329g(List<LocalMediaFolder> list) {
            InterfaceC19523h interfaceC19523h = this.f99944f;
            if (interfaceC19523h == null || list == null) {
                return;
            }
            interfaceC19523h.mo73027a(list, 1, false);
        }
    }

    public C20200d(Context context) {
        this.f99936a = context;
    }

    /* JADX INFO: renamed from: A */
    public static String m95483A(String str, boolean z10) {
        if (C13126l.m70566a()) {
            StringBuilder sb2 = new StringBuilder("(media_type=?");
            sb2.append(z10 ? "" : " AND mime_type!='image/gif' AND mime_type!='image/*'");
            sb2.append(" OR media_type=? AND ");
            sb2.append(str);
            sb2.append(") AND _size>0");
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder("(media_type=?");
        sb3.append(z10 ? "" : " AND mime_type!='image/gif' AND mime_type!='image/*'");
        sb3.append(" OR media_type=? AND ");
        sb3.append(str);
        sb3.append(") AND _size>0) GROUP BY (bucket_id");
        return sb3.toString();
    }

    /* JADX INFO: renamed from: B */
    public static String[] m95484B(int i10, long j10) {
        return j10 == -1 ? new String[]{String.valueOf(i10)} : new String[]{String.valueOf(i10), C13129o.m70581e(Long.valueOf(j10))};
    }

    /* JADX INFO: renamed from: C */
    public static String m95485C(String str) {
        if (C13126l.m70566a()) {
            return "media_type=? AND _size>0 AND " + str;
        }
        return "(media_type=?) AND _size>0 AND " + str + ") GROUP BY (bucket_id";
    }

    /* JADX INFO: renamed from: D */
    public static String[] m95486D(int i10) {
        return new String[]{String.valueOf(i10)};
    }

    /* JADX INFO: renamed from: I */
    public static void m95487I() {
        f99935i = null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m95488a(LocalMediaFolder localMediaFolder, LocalMediaFolder localMediaFolder2) {
        if (localMediaFolder.getData() == null || localMediaFolder2.getData() == null) {
            return 0;
        }
        return Integer.compare(localMediaFolder2.getImageNum(), localMediaFolder.getImageNum());
    }

    /* JADX INFO: renamed from: s */
    public static String m95504s(Cursor cursor) {
        return m95507x(cursor.getLong(cursor.getColumnIndex(C11811bx.f67178d)));
    }

    /* JADX INFO: renamed from: t */
    public static String m95505t(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex("_data"));
    }

    /* JADX INFO: renamed from: u */
    public static C20200d m95506u(Context context) {
        if (f99935i == null) {
            synchronized (C20200d.class) {
                try {
                    if (f99935i == null) {
                        f99935i = new C20200d(context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f99935i;
    }

    /* JADX INFO: renamed from: x */
    public static String m95507x(long j10) {
        return f99930d.buildUpon().appendPath(C13129o.m70581e(Long.valueOf(j10))).build().toString();
    }

    /* JADX INFO: renamed from: E */
    public void m95508E(InterfaceC19523h<LocalMediaFolder> interfaceC19523h) {
        C2199a.m9315h(new b(interfaceC19523h));
    }

    /* JADX INFO: renamed from: F */
    public void m95509F(long j10, int i10, int i11, int i12, InterfaceC19523h<LocalMedia> interfaceC19523h) {
        C2199a.m9315h(new a(j10, i11, i10, i12, interfaceC19523h));
    }

    /* JADX INFO: renamed from: G */
    public void m95510G(long j10, int i10, int i11, InterfaceC19523h interfaceC19523h) {
        m95509F(j10, i10, i11, this.f99937b.pageSize, interfaceC19523h);
    }

    /* JADX INFO: renamed from: H */
    public void m95511H(long j10, int i10, InterfaceC19523h<LocalMedia> interfaceC19523h) {
        int i11 = this.f99937b.pageSize;
        m95509F(j10, i10, i11, i11, interfaceC19523h);
    }

    /* JADX INFO: renamed from: J */
    public final void m95512J(List<LocalMediaFolder> list) {
        Collections.sort(list, new Comparator() { // from class: xi.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C20200d.m95488a((LocalMediaFolder) obj, (LocalMediaFolder) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: q */
    public final String m95513q(long j10, long j11) {
        int i10 = this.f99937b.videoMaxSecond;
        long jMin = i10 == 0 ? Long.MAX_VALUE : i10;
        if (j10 != 0) {
            jMin = Math.min(jMin, j10);
        }
        return String.format(Locale.CHINA, "%d <%s duration and duration <= %d", Long.valueOf(Math.max(j11, this.f99937b.videoMinSecond)), Math.max(j11, (long) this.f99937b.videoMinSecond) == 0 ? "" : "=", Long.valueOf(jMin));
    }

    /* JADX INFO: renamed from: r */
    public String m95514r(long j10) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        try {
            if (C13126l.m70567b()) {
                cursorQuery = this.f99936a.getContentResolver().query(f99930d, new String[]{C11811bx.f67178d, "_data"}, C13122h.m70507b(m95515v(j10), m95516w(j10), 1, 0), null);
            } else {
                cursorQuery = this.f99936a.getContentResolver().query(f99930d, new String[]{C11811bx.f67178d, "_data"}, m95515v(j10), m95516w(j10), "_id DESC limit 1 offset 0");
            }
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        if (!cursorQuery.moveToFirst()) {
                            if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                        String strM95507x = C13126l.m70566a() ? m95507x(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(C11811bx.f67178d))) : cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        if (!cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                        return strM95507x;
                    }
                } catch (Exception e10) {
                    cursor = cursorQuery;
                    exc = e10;
                    try {
                        exc.printStackTrace();
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        cursor2 = cursor;
                        if (cursor2 != null || cursor2.isClosed()) {
                            throw th2;
                        }
                        cursor2.close();
                        throw th2;
                    }
                } catch (Throwable th4) {
                    cursor2 = cursorQuery;
                    th2 = th4;
                    if (cursor2 != null) {
                        throw th2;
                    }
                    throw th2;
                }
            }
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        } catch (Exception e11) {
            exc = e11;
            cursor = null;
        } catch (Throwable th5) {
            th2 = th5;
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final String m95515v(long j10) {
        String strM95513q = m95513q(0L, 0L);
        boolean zIsEmpty = TextUtils.isEmpty(this.f99937b.specifiedFormat);
        int i10 = this.f99937b.chooseMode;
        String str = "";
        if (i10 == 0) {
            PictureSelectionConfig pictureSelectionConfig = this.f99937b;
            if (j10 == -1) {
                StringBuilder sb2 = new StringBuilder("(media_type=?");
                sb2.append(pictureSelectionConfig.isGif ? "" : " AND mime_type!='image/gif' AND mime_type!='image/*'");
                sb2.append(" OR media_type=? AND ");
                sb2.append(strM95513q);
                sb2.append(") AND _size>0");
                return sb2.toString();
            }
            StringBuilder sb3 = new StringBuilder("(media_type=?");
            sb3.append(pictureSelectionConfig.isGif ? "" : " AND mime_type!='image/gif' AND mime_type!='image/*'");
            sb3.append(" OR media_type=? AND ");
            sb3.append(strM95513q);
            sb3.append(") AND bucket_id=? AND _size>0");
            return sb3.toString();
        }
        if (i10 != 1) {
            if (i10 != 2 && i10 != 3) {
                return null;
            }
            if (j10 == -1) {
                if (zIsEmpty) {
                    return "(media_type=? AND " + strM95513q + ") AND _size>0";
                }
                return "(media_type=? AND mime_type='" + this.f99937b.specifiedFormat + "' AND " + strM95513q + ") AND _size>0";
            }
            if (zIsEmpty) {
                return "(media_type=? AND " + strM95513q + ") AND bucket_id=? AND _size>0";
            }
            return "(media_type=? AND mime_type='" + this.f99937b.specifiedFormat + "' AND " + strM95513q + ") AND bucket_id=? AND _size>0";
        }
        if (j10 == -1) {
            PictureSelectionConfig pictureSelectionConfig2 = this.f99937b;
            if (zIsEmpty) {
                StringBuilder sb4 = new StringBuilder("(media_type=?");
                sb4.append(pictureSelectionConfig2.isGif ? "" : " AND mime_type!='image/gif' AND mime_type!='image/*'");
                sb4.append(") AND _size>0");
                return sb4.toString();
            }
            return "(media_type=? AND mime_type='" + pictureSelectionConfig2.specifiedFormat + "') AND _size>0";
        }
        PictureSelectionConfig pictureSelectionConfig3 = this.f99937b;
        if (zIsEmpty) {
            StringBuilder sb5 = new StringBuilder("(media_type=?");
            sb5.append(pictureSelectionConfig3.isGif ? "" : " AND mime_type!='image/gif' AND mime_type!='image/*'");
            sb5.append(") AND bucket_id=? AND _size>0");
            return sb5.toString();
        }
        StringBuilder sb6 = new StringBuilder("(media_type=?");
        if (!pictureSelectionConfig3.isGif) {
            str = " AND mime_type!='image/gif' AND mime_type!='image/*' AND mime_type='" + this.f99937b.specifiedFormat + "'";
        }
        sb6.append(str);
        sb6.append(") AND bucket_id=? AND _size>0");
        return sb6.toString();
    }

    /* JADX INFO: renamed from: w */
    public final String[] m95516w(long j10) {
        int i10 = this.f99937b.chooseMode;
        if (i10 == 0) {
            return j10 == -1 ? new String[]{String.valueOf(1), String.valueOf(3)} : new String[]{String.valueOf(1), String.valueOf(3), C13129o.m70581e(Long.valueOf(j10))};
        }
        if (i10 == 1) {
            return m95484B(1, j10);
        }
        if (i10 == 2) {
            return m95484B(3, j10);
        }
        if (i10 != 3) {
            return null;
        }
        return m95484B(2, j10);
    }

    /* JADX INFO: renamed from: y */
    public final String m95517y() {
        PictureSelectionConfig pictureSelectionConfig = this.f99937b;
        int i10 = pictureSelectionConfig.chooseMode;
        if (i10 == 0) {
            return m95483A(m95513q(0L, 0L), this.f99937b.isGif);
        }
        if (i10 == 1) {
            if (TextUtils.isEmpty(pictureSelectionConfig.specifiedFormat)) {
                boolean zM70566a = C13126l.m70566a();
                PictureSelectionConfig pictureSelectionConfig2 = this.f99937b;
                if (zM70566a) {
                    return pictureSelectionConfig2.isGif ? "media_type=?  AND _size>0" : "media_type=? AND mime_type!='image/gif' AND mime_type!='image/*' AND _size>0";
                }
                return pictureSelectionConfig2.isGif ? "(media_type=? ) AND _size>0) GROUP BY (bucket_id" : "(media_type=? AND mime_type!='image/gif' AND mime_type!='image/*') AND _size>0) GROUP BY (bucket_id";
            }
            boolean zM70566a2 = C13126l.m70566a();
            PictureSelectionConfig pictureSelectionConfig3 = this.f99937b;
            if (zM70566a2) {
                return "media_type=? AND mime_type='" + pictureSelectionConfig3.specifiedFormat + "' AND _size>0";
            }
            return "(media_type=? AND mime_type='" + pictureSelectionConfig3.specifiedFormat + "') AND _size>0) GROUP BY (bucket_id";
        }
        if (i10 == 2) {
            if (TextUtils.isEmpty(pictureSelectionConfig.specifiedFormat)) {
                return m95485C(m95513q(0L, 0L));
            }
            boolean zM70566a3 = C13126l.m70566a();
            PictureSelectionConfig pictureSelectionConfig4 = this.f99937b;
            if (zM70566a3) {
                return "media_type=? AND mime_type='" + pictureSelectionConfig4.specifiedFormat + "' AND _size>0";
            }
            return "(media_type=? AND mime_type='" + pictureSelectionConfig4.specifiedFormat + "') AND _size>0) GROUP BY (bucket_id";
        }
        if (i10 != 3) {
            return null;
        }
        if (TextUtils.isEmpty(pictureSelectionConfig.specifiedFormat)) {
            return m95485C(m95513q(0L, 500L));
        }
        boolean zM70566a4 = C13126l.m70566a();
        PictureSelectionConfig pictureSelectionConfig5 = this.f99937b;
        if (zM70566a4) {
            return "media_type=? AND mime_type='" + pictureSelectionConfig5.specifiedFormat + "' AND _size>0";
        }
        return "(media_type=? AND mime_type='" + pictureSelectionConfig5.specifiedFormat + "') AND _size>0) GROUP BY (bucket_id";
    }

    /* JADX INFO: renamed from: z */
    public final String[] m95518z() {
        int i10 = this.f99937b.chooseMode;
        if (i10 == 0) {
            return f99931e;
        }
        if (i10 == 1) {
            return m95486D(1);
        }
        if (i10 == 2) {
            return m95486D(3);
        }
        if (i10 != 3) {
            return null;
        }
        return m95486D(2);
    }
}
