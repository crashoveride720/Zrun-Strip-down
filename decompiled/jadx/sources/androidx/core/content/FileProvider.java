package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.baidu.p055ar.C2968b0;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;
import p402j1.C14715a;
import p490n6.C16412h0;
import p630t1.C18589c;
import retrofit2.C18128r;

/* JADX INFO: loaded from: classes.dex */
public class FileProvider extends ContentProvider {
    private static final String ATTR_NAME = "name";
    private static final String ATTR_PATH = "path";
    private static final String DISPLAYNAME_FIELD = "displayName";
    private static final String META_DATA_FILE_PROVIDER_PATHS = "android.support.FILE_PROVIDER_PATHS";
    private static final String TAG_CACHE_PATH = "cache-path";
    private static final String TAG_EXTERNAL = "external-path";
    private static final String TAG_EXTERNAL_CACHE = "external-cache-path";
    private static final String TAG_EXTERNAL_FILES = "external-files-path";
    private static final String TAG_EXTERNAL_MEDIA = "external-media-path";
    private static final String TAG_FILES_PATH = "files-path";
    private static final String TAG_ROOT_PATH = "root-path";
    private String mAuthority;
    private InterfaceC0744b mLocalPathStrategy;
    private final Object mLock;
    private final int mResourceId;
    private static final String[] COLUMNS = {"_display_name", "_size"};
    private static final File DEVICE_ROOT = new File(WatchConstant.FAT_FS_ROOT);
    private static final HashMap<String, InterfaceC0744b> sCache = new HashMap<>();

    /* JADX INFO: renamed from: androidx.core.content.FileProvider$a */
    public static class C0743a {
        /* JADX INFO: renamed from: a */
        public static File[] m3771a(Context context) {
            return context.getExternalMediaDirs();
        }
    }

    /* JADX INFO: renamed from: androidx.core.content.FileProvider$b */
    public interface InterfaceC0744b {
        /* JADX INFO: renamed from: a */
        Uri mo3772a(File file);

        /* JADX INFO: renamed from: b */
        File mo3773b(Uri uri);
    }

    /* JADX INFO: renamed from: androidx.core.content.FileProvider$c */
    public static class C0745c implements InterfaceC0744b {

        /* JADX INFO: renamed from: a */
        public final String f3682a;

        /* JADX INFO: renamed from: b */
        public final HashMap<String, File> f3683b = new HashMap<>();

        public C0745c(String str) {
            this.f3682a = str;
        }

        @Override // androidx.core.content.FileProvider.InterfaceC0744b
        /* JADX INFO: renamed from: a */
        public Uri mo3772a(File file) {
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry<String, File> entry = null;
                for (Map.Entry<String, File> entry2 : this.f3683b.entrySet()) {
                    String path = entry2.getValue().getPath();
                    if (m3775d(canonicalPath, path) && (entry == null || path.length() > entry.getValue().getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry == null) {
                    C2968b0.m13077a("Failed to find configured root that contains ", canonicalPath);
                    return null;
                }
                String path2 = entry.getValue().getPath();
                return new Uri.Builder().scheme("content").authority(this.f3682a).encodedPath(Uri.encode(entry.getKey()) + '/' + Uri.encode(path2.endsWith(WatchConstant.FAT_FS_ROOT) ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), WatchConstant.FAT_FS_ROOT)).build();
            } catch (IOException unused) {
                C2968b0.m13077a("Failed to resolve canonical path for ", file);
                return null;
            }
        }

        @Override // androidx.core.content.FileProvider.InterfaceC0744b
        /* JADX INFO: renamed from: b */
        public File mo3773b(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = this.f3683b.get(strDecode);
            if (file == null) {
                C2968b0.m13077a("Unable to find configured root for ", uri);
                return null;
            }
            File file2 = new File(file, strDecode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (m3775d(canonicalFile.getPath(), file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                C2968b0.m13077a("Failed to resolve canonical path for ", file2);
                return null;
            }
        }

        /* JADX INFO: renamed from: c */
        public void m3774c(String str, File file) {
            if (TextUtils.isEmpty(str)) {
                C16412h0.m82600a("Name must not be empty");
                return;
            }
            try {
                this.f3683b.put(str, file.getCanonicalFile());
            } catch (IOException e10) {
                C18128r.m88358a("Failed to resolve canonical path for ", file, e10);
            }
        }

        /* JADX INFO: renamed from: d */
        public final boolean m3775d(String str, String str2) {
            String strRemoveTrailingSlash = FileProvider.removeTrailingSlash(str);
            String strRemoveTrailingSlash2 = FileProvider.removeTrailingSlash(str2);
            if (strRemoveTrailingSlash.equals(strRemoveTrailingSlash2)) {
                return true;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strRemoveTrailingSlash2);
            sb2.append('/');
            return strRemoveTrailingSlash.startsWith(sb2.toString());
        }
    }

    public FileProvider(int i10) {
        this.mLock = new Object();
        this.mResourceId = i10;
    }

    private static File buildPath(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    private static String[] copyOf(String[] strArr, int i10) {
        String[] strArr2 = new String[i10];
        System.arraycopy(strArr, 0, strArr2, 0, i10);
        return strArr2;
    }

    public static XmlResourceParser getFileProviderPathsMetaData(Context context, String str, ProviderInfo providerInfo, int i10) {
        if (providerInfo == null) {
            C2968b0.m13077a("Couldn't find meta-data for provider with authority ", str);
            return null;
        }
        if (providerInfo.metaData == null && i10 != 0) {
            Bundle bundle = new Bundle(1);
            providerInfo.metaData = bundle;
            bundle.putInt(META_DATA_FILE_PROVIDER_PATHS, i10);
        }
        XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfo.loadXmlMetaData(context.getPackageManager(), META_DATA_FILE_PROVIDER_PATHS);
        if (xmlResourceParserLoadXmlMetaData != null) {
            return xmlResourceParserLoadXmlMetaData;
        }
        C16412h0.m82600a("Missing android.support.FILE_PROVIDER_PATHS meta-data");
        return null;
    }

    private InterfaceC0744b getLocalPathStrategy() {
        InterfaceC0744b interfaceC0744b;
        synchronized (this.mLock) {
            try {
                C18589c.m89996d(this.mAuthority, "mAuthority is null. Did you override attachInfo and did not call super.attachInfo()?");
                if (this.mLocalPathStrategy == null) {
                    this.mLocalPathStrategy = getPathStrategy(getContext(), this.mAuthority, this.mResourceId);
                }
                interfaceC0744b = this.mLocalPathStrategy;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC0744b;
    }

    private static InterfaceC0744b getPathStrategy(Context context, String str, int i10) {
        InterfaceC0744b pathStrategy;
        HashMap<String, InterfaceC0744b> map = sCache;
        synchronized (map) {
            try {
                pathStrategy = map.get(str);
                if (pathStrategy == null) {
                    try {
                        try {
                            pathStrategy = parsePathStrategy(context, str, i10);
                            map.put(str, pathStrategy);
                        } catch (IOException e10) {
                            throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e10);
                        }
                    } catch (XmlPullParserException e11) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e11);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return pathStrategy;
    }

    @SuppressLint({"StreamFiles"})
    public static Uri getUriForFile(Context context, String str, File file, String str2) {
        return getUriForFile(context, str, file).buildUpon().appendQueryParameter(DISPLAYNAME_FIELD, str2).build();
    }

    private static int modeToMode(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if ("w".equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if ("rw".equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        C2968b0.m13077a("Invalid mode: ", str);
        return 0;
    }

    private static InterfaceC0744b parsePathStrategy(Context context, String str, int i10) throws XmlPullParserException, IOException {
        C0745c c0745c = new C0745c(str);
        XmlResourceParser fileProviderPathsMetaData = getFileProviderPathsMetaData(context, str, context.getPackageManager().resolveContentProvider(str, 128), i10);
        while (true) {
            int next = fileProviderPathsMetaData.next();
            if (next == 1) {
                return c0745c;
            }
            if (next == 2) {
                String name = fileProviderPathsMetaData.getName();
                File externalStorageDirectory = null;
                String attributeValue = fileProviderPathsMetaData.getAttributeValue(null, "name");
                String attributeValue2 = fileProviderPathsMetaData.getAttributeValue(null, ATTR_PATH);
                if (TAG_ROOT_PATH.equals(name)) {
                    externalStorageDirectory = DEVICE_ROOT;
                } else if (TAG_FILES_PATH.equals(name)) {
                    externalStorageDirectory = context.getFilesDir();
                } else if (TAG_CACHE_PATH.equals(name)) {
                    externalStorageDirectory = context.getCacheDir();
                } else if (TAG_EXTERNAL.equals(name)) {
                    externalStorageDirectory = Environment.getExternalStorageDirectory();
                } else if (TAG_EXTERNAL_FILES.equals(name)) {
                    File[] fileArrM76425f = C14715a.m76425f(context, null);
                    if (fileArrM76425f.length > 0) {
                        externalStorageDirectory = fileArrM76425f[0];
                    }
                } else if (TAG_EXTERNAL_CACHE.equals(name)) {
                    File[] fileArrM76424e = C14715a.m76424e(context);
                    if (fileArrM76424e.length > 0) {
                        externalStorageDirectory = fileArrM76424e[0];
                    }
                } else if (TAG_EXTERNAL_MEDIA.equals(name)) {
                    File[] fileArrM3771a = C0743a.m3771a(context);
                    if (fileArrM3771a.length > 0) {
                        externalStorageDirectory = fileArrM3771a[0];
                    }
                }
                if (externalStorageDirectory != null) {
                    c0745c.m3774c(attributeValue, buildPath(externalStorageDirectory, attributeValue2));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String removeTrailingSlash(String str) {
        return (str.length() <= 0 || str.charAt(str.length() + (-1)) != '/') ? str : str.substring(0, str.length() - 1);
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        String str = providerInfo.authority.split(";")[0];
        synchronized (this.mLock) {
            this.mAuthority = str;
        }
        HashMap<String, InterfaceC0744b> map = sCache;
        synchronized (map) {
            map.remove(str);
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return getLocalPathStrategy().mo3773b(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        File fileMo3773b = getLocalPathStrategy().mo3773b(uri);
        int iLastIndexOf = fileMo3773b.getName().lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileMo3773b.getName().substring(iLastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public String getTypeAnonymous(Uri uri) {
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    @SuppressLint({"UnknownNullness"})
    public ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        return ParcelFileDescriptor.open(getLocalPathStrategy().mo3773b(uri), modeToMode(str));
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i10;
        File fileMo3773b = getLocalPathStrategy().mo3773b(uri);
        String queryParameter = uri.getQueryParameter(DISPLAYNAME_FIELD);
        if (strArr == null) {
            strArr = COLUMNS;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i11 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i11] = "_display_name";
                i10 = i11 + 1;
                objArr[i11] = queryParameter == null ? fileMo3773b.getName() : queryParameter;
            } else {
                if ("_size".equals(str3)) {
                    strArr3[i11] = "_size";
                    i10 = i11 + 1;
                    objArr[i11] = Long.valueOf(fileMo3773b.length());
                }
            }
            i11 = i10;
        }
        String[] strArrCopyOf = copyOf(strArr3, i11);
        Object[] objArrCopyOf = copyOf(objArr, i11);
        MatrixCursor matrixCursor = new MatrixCursor(strArrCopyOf, 1);
        matrixCursor.addRow(objArrCopyOf);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    private static Object[] copyOf(Object[] objArr, int i10) {
        Object[] objArr2 = new Object[i10];
        System.arraycopy(objArr, 0, objArr2, 0, i10);
        return objArr2;
    }

    public FileProvider() {
        this(0);
    }

    public static Uri getUriForFile(Context context, String str, File file) {
        return getPathStrategy(context, str, 0).mo3772a(file);
    }
}
