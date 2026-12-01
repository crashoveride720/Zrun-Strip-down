package com.baidu.navisdk.debug;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.jieli.watchtool.tool.upgrade.OTAManager;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipOutputStream;

/* JADX INFO: renamed from: com.baidu.navisdk.debug.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4653b {

    /* JADX INFO: renamed from: p */
    private static String f22175p;

    /* JADX INFO: renamed from: q */
    private static String f22176q;

    /* JADX INFO: renamed from: r */
    private static volatile C4653b f22177r;

    /* JADX INFO: renamed from: a */
    private boolean f22178a = true;

    /* JADX INFO: renamed from: b */
    private File f22179b = null;

    /* JADX INFO: renamed from: c */
    private File f22180c = null;

    /* JADX INFO: renamed from: d */
    private File f22181d = null;

    /* JADX INFO: renamed from: e */
    private BufferedWriter f22182e = null;

    /* JADX INFO: renamed from: f */
    private File f22183f = null;

    /* JADX INFO: renamed from: g */
    private BufferedWriter f22184g = null;

    /* JADX INFO: renamed from: h */
    private boolean f22185h = true;

    /* JADX INFO: renamed from: i */
    private int f22186i = 0;

    /* JADX INFO: renamed from: j */
    private int f22187j = 0;

    /* JADX INFO: renamed from: k */
    private int f22188k = 0;

    /* JADX INFO: renamed from: l */
    private Set<String> f22189l = new HashSet();

    /* JADX INFO: renamed from: m */
    private Set<String> f22190m = new HashSet();

    /* JADX INFO: renamed from: n */
    private C4659e f22191n = new C4659e("BNCoreLogFileUtil");

    /* JADX INFO: renamed from: o */
    private C4659e.b f22192o;

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.b$b */
    public class b implements FilenameFilter {
        public b(C4653b c4653b) {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return !str.startsWith("nav_core");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.b$c */
    public class c implements FilenameFilter {
        public c(C4653b c4653b) {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return !str.startsWith("nav_all");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.b$d */
    public class d implements FilenameFilter {
        public d(C4653b c4653b) {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return !str.endsWith(OTAManager.OTA_ZIP_SUFFIX);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.b$e */
    public class e implements FilenameFilter {
        public e(C4653b c4653b) {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.endsWith(OTAManager.OTA_ZIP_SUFFIX);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.b$f */
    public class f implements FilenameFilter {
        public f(C4653b c4653b) {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.endsWith(OTAManager.OTA_ZIP_SUFFIX);
        }
    }

    private C4653b() {
        a aVar = new a();
        this.f22192o = aVar;
        this.f22191n.m20941a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m20852a(int i10, String str) {
        File file;
        boolean z10;
        BufferedWriter bufferedWriter;
        if (m20879d() == null) {
            return;
        }
        if (4 == i10) {
            if (!m20859b(this.f22183f)) {
                this.f22183f = new File(m20875b() + File.separator + "nav_all_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()));
            }
            file = this.f22183f;
        } else {
            if (!m20860c(this.f22181d)) {
                this.f22181d = new File(m20878c() + File.separator + "nav_core_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()));
            }
            file = this.f22181d;
        }
        if (file == null || file.exists()) {
            z10 = false;
        } else {
            try {
                m20864j();
                if (!file.createNewFile()) {
                    file = null;
                }
                z10 = true;
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("doAddCoreLog", e10.getLocalizedMessage());
                }
                z10 = false;
                file = null;
            }
        }
        if (file == null || !file.exists()) {
            return;
        }
        if (4 == i10) {
            if (this.f22184g == null) {
                try {
                    this.f22186i = 0;
                    this.f22184g = new BufferedWriter(new FileWriter(file));
                } catch (IOException e11) {
                    this.f22184g = null;
                    EnumC7268i enumC7268i2 = EnumC7268i.EYE_SPY;
                    if (enumC7268i2.m38117c()) {
                        enumC7268i2.m38116c("doAddCoreLog", e11.getLocalizedMessage());
                    }
                }
            }
            BufferedWriter bufferedWriter2 = this.f22184g;
            if (bufferedWriter2 != null) {
                try {
                    this.f22186i++;
                    bufferedWriter2.append((CharSequence) (C4652a.f22173a.format(new Date()) + " " + str + "\n"));
                    this.f22184g.flush();
                } catch (IOException e12) {
                    try {
                        this.f22184g.close();
                        this.f22184g = null;
                    } catch (Exception unused) {
                    }
                    EnumC7268i enumC7268i3 = EnumC7268i.EYE_SPY;
                    if (enumC7268i3.m38117c()) {
                        enumC7268i3.m38116c("doAddCoreLog", e12.getLocalizedMessage());
                    }
                }
            }
        } else {
            if (this.f22182e == null || z10) {
                try {
                    this.f22187j = 0;
                    this.f22182e = new BufferedWriter(new FileWriter(file));
                } catch (IOException e13) {
                    this.f22182e = null;
                    EnumC7268i enumC7268i4 = EnumC7268i.EYE_SPY;
                    if (enumC7268i4.m38117c()) {
                        enumC7268i4.m38116c("doAddCoreLog", e13.getLocalizedMessage());
                    }
                }
            }
            SimpleDateFormat simpleDateFormat = C4652a.f22173a;
            if (simpleDateFormat != null && (bufferedWriter = this.f22182e) != null) {
                try {
                    bufferedWriter.append((CharSequence) (simpleDateFormat.format(new Date()) + " " + str + "\n"));
                    this.f22187j = this.f22187j + 1;
                    this.f22182e.flush();
                } catch (IOException e14) {
                    try {
                        this.f22182e.close();
                        this.f22182e = null;
                    } catch (Exception unused2) {
                    }
                    EnumC7268i enumC7268i5 = EnumC7268i.EYE_SPY;
                    if (enumC7268i5.m38117c()) {
                        enumC7268i5.m38116c("doAddCoreLog", e14.getLocalizedMessage());
                    }
                }
            }
        }
        if (this.f22178a) {
            this.f22178a = false;
            this.f22191n.m20942a(305, hashCode(), 0, null, 0L);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m20861g() {
        File[] fileArrListFiles = new File(m20878c()).listFiles(new b(this));
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                try {
                    file.delete();
                } catch (Exception e10) {
                    if (EnumC7268i.EYE_SPY.m38117c()) {
                        EnumC7268i.EYE_SPY.m38115c("del core err " + e10.toString());
                    }
                }
            }
        }
        File[] fileArrListFiles2 = new File(m20875b()).listFiles(new c(this));
        if (fileArrListFiles2 != null) {
            for (File file2 : fileArrListFiles2) {
                try {
                    file2.delete();
                } catch (Exception e11) {
                    if (EnumC7268i.EYE_SPY.m38117c()) {
                        EnumC7268i.EYE_SPY.m38115c("del all err " + e11.toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private void m20862h() {
        long jCurrentTimeMillis = System.currentTimeMillis() - 259200000;
        String[] strArrM20884a = C4654c.m20884a(new File(m20878c()).list(), 0L, jCurrentTimeMillis);
        if (strArrM20884a != null) {
            for (String str : strArrM20884a) {
                new File(m20878c(), str).delete();
            }
        }
        String[] strArrM20884a2 = C4654c.m20884a(new File(m20875b()).list(), 0L, jCurrentTimeMillis);
        if (strArrM20884a2 != null) {
            for (String str2 : strArrM20884a2) {
                new File(m20875b(), str2).delete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m20863i() {
        String strM20875b = m20875b();
        if (TextUtils.isEmpty(strM20875b)) {
            return;
        }
        for (File file : new File(strM20875b).listFiles()) {
            if (this.f22183f == null || !TextUtils.equals(file.getName(), this.f22183f.getName())) {
                file.delete();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m20864j() {
        try {
            int length = new File(m20878c()).listFiles().length;
            EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("ensureFileNum CoreLog file num = " + length);
            }
            if (length > 30) {
                m20856a(m20878c());
            }
            long jM20868a = m20868a(new File(m20878c()));
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("ensureFileNum CoreLog file size = " + ((jM20868a / 1024) / 1024));
            }
            if (jM20868a > 15728640) {
                m20856a(m20878c());
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i2 = EnumC7268i.EYE_SPY;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38121e("ensureFileNum err " + e10.toString());
            }
        }
        try {
            int length2 = new File(m20875b()).listFiles().length;
            EnumC7268i enumC7268i3 = EnumC7268i.EYE_SPY;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38121e("ensureFileNum allLog file num = " + length2);
            }
            if (length2 > 30) {
                m20856a(m20875b());
            }
            long jM20868a2 = m20868a(new File(m20875b()));
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38121e("ensureFileNum allLog file size = " + ((jM20868a2 / 1024) / 1024));
            }
            if (jM20868a2 > Math.max(314572800, this.f22188k)) {
                m20856a(m20875b());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: k */
    public static C4653b m20865k() {
        if (f22177r == null) {
            synchronized (C4653b.class) {
                try {
                    if (f22177r == null) {
                        f22177r = new C4653b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f22177r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m20866l() throws Throwable {
        m20862h();
        m20861g();
        m20867m();
    }

    /* JADX INFO: renamed from: m */
    private void m20867m() throws Throwable {
        ZipOutputStream zipOutputStreamM20947a;
        File file = new File(m20865k().m20875b());
        ZipOutputStream zipOutputStream = null;
        File[] fileArrListFiles = file.exists() ? file.listFiles(new d(this)) : null;
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (name.startsWith("nav_all")) {
                File file3 = this.f22183f;
                if (file3 == null || !name.equals(file3.getName())) {
                    try {
                        zipOutputStreamM20947a = C4660f.m20947a(new File(m20875b(), file2.getName() + OTAManager.OTA_ZIP_SUFFIX));
                        try {
                            try {
                                C4660f.m20949a(file2, zipOutputStreamM20947a, file.getName());
                                file2.delete();
                                C4660f.m20948a(zipOutputStreamM20947a);
                            } catch (Exception e10) {
                                e = e10;
                                EnumC7268i enumC7268i = EnumC7268i.COMMON;
                                if (enumC7268i.m38117c()) {
                                    enumC7268i.m38115c("backupAllLogFile err" + e.toString());
                                }
                                C4660f.m20948a(zipOutputStreamM20947a);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            zipOutputStream = zipOutputStreamM20947a;
                            C4660f.m20948a(zipOutputStream);
                            throw th;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        zipOutputStreamM20947a = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            } else {
                file2.delete();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public String m20875b() {
        try {
            File file = this.f22180c;
            if (file != null && file.exists() && this.f22180c.isDirectory()) {
                return this.f22180c.getAbsolutePath();
            }
            if (!TextUtils.isEmpty(f22175p)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(f22175p);
                String str = File.separator;
                sb2.append(str);
                sb2.append("NavCoreLog");
                sb2.append(str);
                sb2.append("all");
                File file2 = new File(sb2.toString());
                this.f22180c = file2;
                if (!file2.exists()) {
                    this.f22180c.mkdirs();
                }
            }
            File file3 = this.f22180c;
            if (file3 != null) {
                return file3.getAbsolutePath();
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public String m20878c() {
        try {
            File file = this.f22179b;
            if (file != null && file.exists() && this.f22179b.isDirectory()) {
                return this.f22179b.getAbsolutePath();
            }
            if (!TextUtils.isEmpty(f22176q)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(f22176q);
                String str = File.separator;
                sb2.append(str);
                sb2.append("NavCoreLog");
                sb2.append(str);
                sb2.append("core");
                File file2 = new File(sb2.toString());
                this.f22179b = file2;
                if (!file2.exists()) {
                    this.f22179b.mkdirs();
                }
            }
            File file3 = this.f22179b;
            if (file3 != null) {
                return file3.getAbsolutePath();
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public String m20879d() {
        if (TextUtils.isEmpty(f22176q) || TextUtils.isEmpty(f22175p)) {
            return null;
        }
        return f22176q + File.separator + "NavCoreLog";
    }

    /* JADX INFO: renamed from: e */
    public File m20880e() {
        return this.f22181d;
    }

    /* JADX INFO: renamed from: f */
    public void m20881f() {
        m20857a(this.f22183f, true);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.b$a */
    public class a extends C4659e.b {
        public a() {
        }

        @Override // com.baidu.navisdk.debug.C4659e.b
        /* JADX INFO: renamed from: a */
        public void mo20851a(Message message) throws Throwable {
            if (message.arg1 != C4653b.this.hashCode()) {
                return;
            }
            switch (message.what) {
                case 304:
                    C4653b.this.m20852a(message.arg2, (String) message.obj);
                    break;
                case 305:
                    C4653b.this.m20866l();
                    break;
                case ARPMessageType.MSG_TYPE_IMU_MIRROR_DATA /* 306 */:
                    C4653b.this.m20863i();
                    break;
            }
        }

        @Override // com.baidu.navisdk.debug.C4659e.b
        /* JADX INFO: renamed from: a */
        public void mo20850a() {
            m20944a(304);
            m20944a(305);
            m20944a(ARPMessageType.MSG_TYPE_IMU_MIRROR_DATA);
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m20860c(File file) {
        if (this.f22182e != null && file != null) {
            if (this.f22187j < 10000 || file.length() < 5242880) {
                return true;
            }
            this.f22187j = 0;
            try {
                File file2 = this.f22181d;
                if (file2 != null) {
                    this.f22189l.add(file2.getPath());
                }
                this.f22182e.flush();
                this.f22182e.close();
                this.f22182e = null;
                this.f22181d = null;
            } catch (IOException e10) {
                this.f22182e = null;
                EnumC7268i enumC7268i = EnumC7268i.COMMON;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38115c("coreLogFile close err " + e10.toString());
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private boolean m20859b(File file) {
        return m20857a(file, false);
    }

    /* JADX INFO: renamed from: b */
    public String[] m20877b(File file, long j10, long j11) {
        String[] strArrM20884a = C4654c.m20884a(file.list(new f(this)), j10, j11);
        if (strArrM20884a == null) {
            return null;
        }
        int length = strArrM20884a.length;
        for (int i10 = 0; i10 < length; i10++) {
            strArrM20884a[i10] = m20875b() + File.separator + strArrM20884a[i10];
        }
        return strArrM20884a;
    }

    /* JADX INFO: renamed from: b */
    public String[] m20876b(long j10, long j11) {
        return m20874a(new File(m20878c()), j10, j11);
    }

    /* JADX INFO: renamed from: a */
    public void m20871a(EnumC7268i enumC7268i, int i10, String str) {
        if (this.f22185h) {
            int i11 = 1;
            if (i10 == 1 && enumC7268i == EnumC7268i.GPS) {
                i11 = 2;
            } else if (i10 == 1 && enumC7268i == EnumC7268i.TTS) {
                i11 = 3;
            } else if (i10 != 1 && i10 != 6) {
                i11 = 4;
            }
            this.f22191n.m20942a(304, hashCode(), i11, str, 0L);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m20857a(File file, boolean z10) {
        File file2;
        if (this.f22184g == null || file == null) {
            return false;
        }
        if (!z10 && (this.f22186i < 10000 || file.length() < 26214400)) {
            return true;
        }
        ZipOutputStream zipOutputStreamM20947a = null;
        try {
            this.f22184g.flush();
            this.f22184g.close();
            this.f22184g = null;
            this.f22183f = null;
            this.f22186i = 0;
        } catch (IOException e10) {
            this.f22184g = null;
            EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38115c("checkAllLogFile err" + e10.toString());
            }
        }
        try {
            try {
                file2 = new File(m20875b(), file.getName() + OTAManager.OTA_ZIP_SUFFIX);
                try {
                    zipOutputStreamM20947a = C4660f.m20947a(file2);
                    C4660f.m20949a(file, zipOutputStreamM20947a, file.getName());
                    EnumC7268i enumC7268i2 = EnumC7268i.EYE_SPY;
                    if (enumC7268i2.m38123e()) {
                        enumC7268i2.m38127g("checkLogAllFile zip " + file.getName());
                    }
                } catch (Exception e11) {
                    e = e11;
                    EnumC7268i enumC7268i3 = EnumC7268i.EYE_SPY;
                    if (enumC7268i3.m38117c()) {
                        enumC7268i3.m38115c("checkLogAllFile err" + e.toString());
                    }
                }
            } finally {
                C4660f.m20948a(zipOutputStreamM20947a);
            }
        } catch (Exception e12) {
            e = e12;
            file2 = null;
        }
        try {
            file.delete();
        } catch (Exception e13) {
            if (EnumC7268i.EYE_SPY.m38117c()) {
                EnumC7268i.EYE_SPY.m38115c("coreLogAllFile del err " + e13.toString());
            }
        }
        if (file2 != null && file2.exists()) {
            this.f22190m.add(file2.getPath());
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public long m20868a(File file) {
        long length;
        File[] fileArrListFiles = file.listFiles();
        long j10 = 0;
        for (int i10 = 0; i10 < fileArrListFiles.length; i10++) {
            if (fileArrListFiles[i10].isDirectory()) {
                length = m20868a(fileArrListFiles[i10]);
            } else {
                length = fileArrListFiles[i10].length();
            }
            j10 += length;
        }
        return j10;
    }

    /* JADX INFO: renamed from: a */
    private void m20856a(String str) {
        String[] list = new File(str).list(new e(this));
        if (list == null) {
            return;
        }
        Arrays.sort(list);
        int length = list.length / 3;
        for (int i10 = 0; i10 < length; i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append(list[i10]);
            new File(sb2.toString()).delete();
            EnumC7268i enumC7268i = EnumC7268i.EYE_SPY;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38112b("delOldestFile = " + str + str2 + list[i10]);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20869a() {
        this.f22191n.m20942a(ARPMessageType.MSG_TYPE_IMU_MIRROR_DATA, hashCode(), 0, null, 0L);
    }

    /* JADX INFO: renamed from: a */
    public String[] m20873a(long j10, long j11) {
        return m20877b(new File(m20875b()), j10, j11);
    }

    /* JADX INFO: renamed from: a */
    public String[] m20874a(File file, long j10, long j11) {
        String[] strArrM20884a = C4654c.m20884a(file.list(), j10, j11);
        if (strArrM20884a == null) {
            return null;
        }
        int length = strArrM20884a.length;
        for (int i10 = 0; i10 < length; i10++) {
            strArrM20884a[i10] = m20878c() + File.separator + strArrM20884a[i10];
        }
        return strArrM20884a;
    }

    /* JADX INFO: renamed from: a */
    public void m20870a(int i10) {
        this.f22188k = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m20872a(boolean z10) {
        this.f22185h = z10;
    }

    /* JADX INFO: renamed from: a */
    public static void m20853a(Context context) {
        if (TextUtils.isEmpty(f22176q) || TextUtils.isEmpty(f22175p)) {
            f22176q = context.getFilesDir().getAbsolutePath();
            try {
                f22175p = context.getExternalCacheDir().getAbsolutePath();
            } catch (Exception unused) {
                f22175p = context.getCacheDir().getAbsolutePath();
            }
        }
    }
}
