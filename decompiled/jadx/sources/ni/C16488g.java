package ni;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.luck.picture.lib.entity.LocalMedia;
import dj.C13115a;
import dj.C13119e;
import dj.C13126l;
import dj.C13127m;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p520oi.C16867a;

/* JADX INFO: renamed from: ni.g */
/* JADX INFO: loaded from: classes2.dex */
public class C16488g implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public String f85972a;

    /* JADX INFO: renamed from: b */
    public String f85973b;

    /* JADX INFO: renamed from: c */
    public boolean f85974c;

    /* JADX INFO: renamed from: d */
    public boolean f85975d;

    /* JADX INFO: renamed from: e */
    public int f85976e;

    /* JADX INFO: renamed from: f */
    public InterfaceC16490i f85977f;

    /* JADX INFO: renamed from: g */
    public List<InterfaceC16486e> f85978g;

    /* JADX INFO: renamed from: h */
    public List<String> f85979h;

    /* JADX INFO: renamed from: i */
    public List<LocalMedia> f85980i;

    /* JADX INFO: renamed from: j */
    public int f85981j;

    /* JADX INFO: renamed from: k */
    public int f85982k;

    /* JADX INFO: renamed from: l */
    public Handler f85983l;

    /* JADX INFO: renamed from: m */
    public int f85984m;

    /* JADX INFO: renamed from: ni.g$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public Context f85985a;

        /* JADX INFO: renamed from: b */
        public String f85986b;

        /* JADX INFO: renamed from: c */
        public String f85987c;

        /* JADX INFO: renamed from: d */
        public boolean f85988d;

        /* JADX INFO: renamed from: e */
        public boolean f85989e;

        /* JADX INFO: renamed from: f */
        public int f85990f;

        /* JADX INFO: renamed from: h */
        public InterfaceC16490i f85992h;

        /* JADX INFO: renamed from: l */
        public int f85996l;

        /* JADX INFO: renamed from: g */
        public int f85991g = 100;

        /* JADX INFO: renamed from: j */
        public List<String> f85994j = new ArrayList();

        /* JADX INFO: renamed from: k */
        public List<LocalMedia> f85995k = new ArrayList();

        /* JADX INFO: renamed from: i */
        public List<InterfaceC16486e> f85993i = new ArrayList();

        /* JADX INFO: renamed from: ni.g$a$a, reason: collision with other inner class name */
        public class C21745a extends AbstractC16485d {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ LocalMedia f85997b;

            public C21745a(LocalMedia localMedia) {
                this.f85997b = localMedia;
            }

            @Override // ni.InterfaceC16486e
            /* JADX INFO: renamed from: b */
            public LocalMedia mo82825b() {
                return this.f85997b;
            }

            @Override // ni.AbstractC16485d
            /* JADX INFO: renamed from: c */
            public InputStream mo82824c() throws IOException {
                if (C16867a.m84261e(this.f85997b.getPath()) && !this.f85997b.isCut()) {
                    return !TextUtils.isEmpty(this.f85997b.getAndroidQToPath()) ? new FileInputStream(this.f85997b.getAndroidQToPath()) : a.this.f85985a.getContentResolver().openInputStream(Uri.parse(this.f85997b.getPath()));
                }
                if (C16867a.m84264h(this.f85997b.getPath())) {
                    return null;
                }
                boolean zIsCut = this.f85997b.isCut();
                LocalMedia localMedia = this.f85997b;
                return new FileInputStream(zIsCut ? localMedia.getCutPath() : localMedia.getPath());
            }

            @Override // ni.InterfaceC16486e
            public String getPath() {
                boolean zIsCut = this.f85997b.isCut();
                LocalMedia localMedia = this.f85997b;
                if (zIsCut) {
                    return localMedia.getCutPath();
                }
                boolean zIsEmpty = TextUtils.isEmpty(localMedia.getAndroidQToPath());
                LocalMedia localMedia2 = this.f85997b;
                return zIsEmpty ? localMedia2.getPath() : localMedia2.getAndroidQToPath();
            }
        }

        public a(Context context) {
            this.f85985a = context;
        }

        /* JADX INFO: renamed from: g */
        public static /* bridge */ /* synthetic */ InterfaceC16483b m82844g(a aVar) {
            aVar.getClass();
            return null;
        }

        /* JADX INFO: renamed from: k */
        public static /* bridge */ /* synthetic */ InterfaceC16491j m82848k(a aVar) {
            aVar.getClass();
            return null;
        }

        /* JADX INFO: renamed from: o */
        public final C16488g m82852o() {
            return new C16488g(this);
        }

        /* JADX INFO: renamed from: p */
        public List<File> m82853p() throws Exception {
            return m82852o().m82833f(this.f85985a);
        }

        /* JADX INFO: renamed from: q */
        public a m82854q(int i10) {
            this.f85991g = i10;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public a m82855r(boolean z10) {
            this.f85989e = z10;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public void m82856s() {
            m82852o().m82837k(this.f85985a);
        }

        /* JADX INFO: renamed from: t */
        public final a m82857t(LocalMedia localMedia) {
            this.f85993i.add(new C21745a(localMedia));
            return this;
        }

        /* JADX INFO: renamed from: u */
        public <T> a m82858u(List<LocalMedia> list) {
            this.f85995k = list;
            this.f85996l = list.size();
            Iterator<LocalMedia> it = list.iterator();
            while (it.hasNext()) {
                m82857t(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: v */
        public a m82859v(InterfaceC16490i interfaceC16490i) {
            this.f85992h = interfaceC16490i;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public a m82860w(int i10) {
            this.f85990f = i10;
            return this;
        }

        /* JADX INFO: renamed from: x */
        public a m82861x(boolean z10) {
            this.f85988d = z10;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public a m82862y(String str) {
            this.f85987c = str;
            return this;
        }

        /* JADX INFO: renamed from: z */
        public a m82863z(String str) {
            this.f85986b = str;
            return this;
        }
    }

    public C16488g(a aVar) {
        this.f85981j = -1;
        this.f85979h = aVar.f85994j;
        this.f85980i = aVar.f85995k;
        this.f85984m = aVar.f85996l;
        this.f85972a = aVar.f85986b;
        this.f85973b = aVar.f85987c;
        a.m82848k(aVar);
        this.f85978g = aVar.f85993i;
        this.f85977f = aVar.f85992h;
        this.f85976e = aVar.f85991g;
        a.m82844g(aVar);
        this.f85982k = aVar.f85990f;
        this.f85974c = aVar.f85988d;
        this.f85975d = aVar.f85989e;
        this.f85983l = new Handler(Looper.getMainLooper(), this);
    }

    /* JADX INFO: renamed from: g */
    public static File m82829g(Context context) {
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (externalFilesDir == null) {
            if (Log.isLoggable("Luban", 6)) {
                Log.e("Luban", "default disk cache dir is null");
            }
            return null;
        }
        if (externalFilesDir.mkdirs() || (externalFilesDir.exists() && externalFilesDir.isDirectory())) {
            return externalFilesDir;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static a m82830l(Context context) {
        return new a(context);
    }

    /* JADX INFO: renamed from: d */
    public final File m82831d(Context context, InterfaceC16486e interfaceC16486e) throws Exception {
        try {
            return m82832e(context, interfaceC16486e);
        } finally {
            interfaceC16486e.close();
        }
    }

    /* JADX INFO: renamed from: e */
    public final File m82832e(Context context, InterfaceC16486e interfaceC16486e) throws Exception {
        String str;
        LocalMedia localMediaMo82825b = interfaceC16486e.mo82825b();
        String realPath = (!localMediaMo82825b.isCut() || TextUtils.isEmpty(localMediaMo82825b.getCutPath())) ? localMediaMo82825b.getRealPath() : localMediaMo82825b.getCutPath();
        EnumC16482a enumC16482a = EnumC16482a.SINGLE;
        String strM82816b = enumC16482a.m82816b(localMediaMo82825b.getMimeType());
        if (TextUtils.isEmpty(strM82816b)) {
            strM82816b = enumC16482a.m82817c(interfaceC16486e);
        }
        File fileM82834h = m82834h(context, interfaceC16486e, strM82816b);
        if (TextUtils.isEmpty(this.f85973b)) {
            str = "";
        } else {
            String strM70571d = (this.f85975d || this.f85984m == 1) ? this.f85973b : C13127m.m70571d(this.f85973b);
            str = strM70571d;
            fileM82834h = m82835i(context, strM70571d);
        }
        if (fileM82834h.exists()) {
            return fileM82834h;
        }
        if (!enumC16482a.m82817c(interfaceC16486e).startsWith(".gif")) {
            return enumC16482a.m82819e(this.f85976e, realPath) ? new C16484c(interfaceC16486e, fileM82834h, this.f85974c, this.f85982k).m82820a() : new File(realPath);
        }
        if (!C13126l.m70566a()) {
            return new File(realPath);
        }
        String cutPath = localMediaMo82825b.isCut() ? localMediaMo82825b.getCutPath() : C13115a.m70485a(context, interfaceC16486e.getPath(), localMediaMo82825b.getWidth(), localMediaMo82825b.getHeight(), localMediaMo82825b.getMimeType(), str);
        if (cutPath != null) {
            return new File(cutPath);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final List<File> m82833f(Context context) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC16486e> it = this.f85978g.iterator();
        while (it.hasNext()) {
            InterfaceC16486e next = it.next();
            if (next.mo82825b() != null) {
                if (next.mo82823a() == null) {
                    arrayList.add(new File(next.mo82825b().getPath()));
                } else if (!next.mo82825b().isCompressed() || TextUtils.isEmpty(next.mo82825b().getCompressPath())) {
                    arrayList.add(C16867a.m84266j(next.mo82825b().getMimeType()) ? new File(next.mo82825b().getPath()) : m82831d(context, next));
                } else {
                    arrayList.add((next.mo82825b().isCut() || !new File(next.mo82825b().getCompressPath()).exists()) ? m82831d(context, next) : new File(next.mo82825b().getCompressPath()));
                }
                it.remove();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final File m82834h(Context context, InterfaceC16486e interfaceC16486e, String str) {
        String string;
        File fileM82829g;
        if (TextUtils.isEmpty(this.f85972a) && (fileM82829g = m82829g(context)) != null) {
            this.f85972a = fileM82829g.getAbsolutePath();
        }
        try {
            LocalMedia localMediaMo82825b = interfaceC16486e.mo82825b();
            String strM70568a = C13127m.m70568a(localMediaMo82825b.getPath(), localMediaMo82825b.getWidth(), localMediaMo82825b.getHeight());
            if (TextUtils.isEmpty(strM70568a) || localMediaMo82825b.isCut()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f85972a);
                sb2.append(WatchConstant.FAT_FS_ROOT);
                sb2.append(C13119e.m70502d("IMG_CMP_"));
                if (TextUtils.isEmpty(str)) {
                    str = ".jpg";
                }
                sb2.append(str);
                string = sb2.toString();
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.f85972a);
                sb3.append("/IMG_CMP_");
                sb3.append(strM70568a);
                if (TextUtils.isEmpty(str)) {
                    str = ".jpg";
                }
                sb3.append(str);
                string = sb3.toString();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            string = "";
        }
        return new File(string);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        InterfaceC16490i interfaceC16490i = this.f85977f;
        if (interfaceC16490i == null) {
            return false;
        }
        int i10 = message.what;
        if (i10 == 0) {
            interfaceC16490i.onSuccess((List) message.obj);
        } else if (i10 == 1) {
            interfaceC16490i.onStart();
        } else if (i10 == 2) {
            interfaceC16490i.onError((Throwable) message.obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final File m82835i(Context context, String str) {
        if (TextUtils.isEmpty(this.f85972a)) {
            this.f85972a = m82829g(context).getAbsolutePath();
        }
        return new File(this.f85972a + WatchConstant.FAT_FS_ROOT + str);
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m82836j(InterfaceC16486e interfaceC16486e, Context context) {
        String path;
        try {
            this.f85981j++;
            Handler handler = this.f85983l;
            handler.sendMessage(handler.obtainMessage(1));
            if (interfaceC16486e.mo82823a() == null || interfaceC16486e.mo82825b() == null) {
                path = interfaceC16486e.getPath();
            } else if (!interfaceC16486e.mo82825b().isCompressed() || TextUtils.isEmpty(interfaceC16486e.mo82825b().getCompressPath())) {
                path = (C16867a.m84266j(interfaceC16486e.mo82825b().getMimeType()) ? new File(interfaceC16486e.getPath()) : m82831d(context, interfaceC16486e)).getAbsolutePath();
            } else {
                path = ((interfaceC16486e.mo82825b().isCut() || !new File(interfaceC16486e.mo82825b().getCompressPath()).exists()) ? m82831d(context, interfaceC16486e) : new File(interfaceC16486e.mo82825b().getCompressPath())).getAbsolutePath();
            }
            List<LocalMedia> list = this.f85980i;
            if (list == null || list.size() <= 0) {
                Handler handler2 = this.f85983l;
                handler2.sendMessage(handler2.obtainMessage(2, new IOException()));
                return;
            }
            LocalMedia localMedia = this.f85980i.get(this.f85981j);
            boolean zM84264h = C16867a.m84264h(path);
            boolean zM84266j = C16867a.m84266j(localMedia.getMimeType());
            localMedia.setCompressed((zM84264h || zM84266j) ? false : true);
            if (zM84264h || zM84266j) {
                path = null;
            }
            localMedia.setCompressPath(path);
            localMedia.setAndroidQToPath(C13126l.m70566a() ? localMedia.getCompressPath() : null);
            if (this.f85981j == this.f85980i.size() - 1) {
                Handler handler3 = this.f85983l;
                handler3.sendMessage(handler3.obtainMessage(0, this.f85980i));
            }
        } catch (Exception e10) {
            Handler handler4 = this.f85983l;
            handler4.sendMessage(handler4.obtainMessage(2, e10));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m82837k(final Context context) {
        List<InterfaceC16486e> list = this.f85978g;
        if (list == null || this.f85979h == null || (list.size() == 0 && this.f85977f != null)) {
            this.f85977f.onError(new NullPointerException("image file cannot be null"));
        }
        Iterator<InterfaceC16486e> it = this.f85978g.iterator();
        this.f85981j = -1;
        while (it.hasNext()) {
            final InterfaceC16486e next = it.next();
            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() { // from class: ni.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f85969a.m82836j(next, context);
                }
            });
            it.remove();
        }
    }
}
