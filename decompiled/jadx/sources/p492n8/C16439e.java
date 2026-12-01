package p492n8;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.C8212a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import p555p8.InterfaceC17417b;

/* JADX INFO: renamed from: n8.e */
/* JADX INFO: loaded from: classes3.dex */
public class C16439e {

    /* JADX INFO: renamed from: f */
    public static final C16435a f85838f = new C16435a();

    /* JADX INFO: renamed from: a */
    public final C16435a f85839a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16438d f85840b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC17417b f85841c;

    /* JADX INFO: renamed from: d */
    public final ContentResolver f85842d;

    /* JADX INFO: renamed from: e */
    public final List<ImageHeaderParser> f85843e;

    public C16439e(List<ImageHeaderParser> list, C16435a c16435a, InterfaceC16438d interfaceC16438d, InterfaceC17417b interfaceC17417b, ContentResolver contentResolver) {
        this.f85839a = c16435a;
        this.f85840b = interfaceC16438d;
        this.f85841c = interfaceC17417b;
        this.f85842d = contentResolver;
        this.f85843e = list;
    }

    /* JADX INFO: renamed from: a */
    public int m82703a(Uri uri) {
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                inputStreamOpenInputStream = this.f85842d.openInputStream(uri);
                return C8212a.m43667b(this.f85843e, inputStreamOpenInputStream, this.f85841c);
            } finally {
                if (0 != 0) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                    }
                }
            }
        } catch (IOException | NullPointerException e10) {
            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e10);
            }
            if (inputStreamOpenInputStream == null) {
                return -1;
            }
            try {
                inputStreamOpenInputStream.close();
                return -1;
            } catch (IOException unused2) {
                return -1;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0049  */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x001d: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:11:0x001d */
    /* JADX INFO: renamed from: b */
    public final String m82704b(Uri uri) throws Throwable {
        Cursor cursorMo82702a;
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            try {
                cursorMo82702a = this.f85840b.mo82702a(uri);
                if (cursorMo82702a != null) {
                    try {
                        if (cursorMo82702a.moveToFirst()) {
                            String string = cursorMo82702a.getString(0);
                            cursorMo82702a.close();
                            return string;
                        }
                    } catch (SecurityException e10) {
                        e = e10;
                        if (Log.isLoggable("ThumbStreamOpener", 3)) {
                            Log.d("ThumbStreamOpener", "Failed to query for thumbnail for Uri: " + uri, e);
                        }
                        if (cursorMo82702a != null) {
                            cursorMo82702a.close();
                        }
                        return null;
                    }
                }
                if (cursorMo82702a != null) {
                    cursorMo82702a.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SecurityException e11) {
            e = e11;
            cursorMo82702a = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m82705c(File file) {
        return this.f85839a.m82689a(file) && 0 < this.f85839a.m82691c(file);
    }

    /* JADX INFO: renamed from: d */
    public InputStream m82706d(Uri uri) throws Throwable {
        String strM82704b = m82704b(uri);
        if (TextUtils.isEmpty(strM82704b)) {
            return null;
        }
        File fileM82690b = this.f85839a.m82690b(strM82704b);
        if (!m82705c(fileM82690b)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileM82690b);
        try {
            return this.f85842d.openInputStream(uriFromFile);
        } catch (NullPointerException e10) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e10));
        }
    }

    public C16439e(List<ImageHeaderParser> list, InterfaceC16438d interfaceC16438d, InterfaceC17417b interfaceC17417b, ContentResolver contentResolver) {
        this(list, f85838f, interfaceC16438d, interfaceC17417b, contentResolver);
    }
}
