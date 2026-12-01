package p421jl;

import android.os.Handler;
import android.os.Looper;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.zijun.zrun.MyApp;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import jo.C15108l;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p467lq.C15836a;
import p739xn.C20221e0;
import p765yn.C20792l;

/* JADX INFO: renamed from: jl.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C14992l {

    /* JADX INFO: renamed from: a */
    public static final C14992l f81294a = new C14992l();

    /* JADX INFO: renamed from: b */
    public static final HashMap<Long, a> f81295b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public static final Handler f81296c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static void m77512a(long j10) {
        C14992l c14992l = f81294a;
        synchronized (c14992l) {
            try {
                HashMap<Long, a> map = f81295b;
                a aVar = map.get(Long.valueOf(j10));
                if (aVar != null) {
                    if (System.currentTimeMillis() - aVar.m77526g() >= 10000) {
                        C15836a.f84054a.m80962q("ChatImageUploadReceiver").mo80959n("watchdog: 会话超时作废 imageId=" + j10 + ", 已收 " + aVar.m77528i() + WatchConstant.FAT_FS_ROOT + aVar.m77524e(), new Object[0]);
                        map.remove(Long.valueOf(j10));
                    } else {
                        c14992l.m77519h(j10);
                    }
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m77513b(a aVar) {
        byte[] bArrM77520a = aVar.m77520a();
        int iM77514c = m77514c(bArrM77520a);
        if (iM77514c != aVar.m77523d()) {
            C15836a.f84054a.m80962q("ChatImageUploadReceiver").mo80954b("completeSession: CRC 校验失败 imageId=" + aVar.m77525f() + ", 期望 0x" + Integer.toHexString(aVar.m77523d()) + ", 实算 0x" + Integer.toHexString(iM77514c), new Object[0]);
            return;
        }
        String strM77518g = m77518g(aVar.m77525f(), bArrM77520a);
        if (strM77518g == null) {
            C15836a.f84054a.m80962q("ChatImageUploadReceiver").mo80954b("completeSession: 落盘失败 imageId=" + aVar.m77525f(), new Object[0]);
            return;
        }
        C15836a.f84054a.m80962q("ChatImageUploadReceiver").mo80956h("completeSession: 接收完成 imageId=" + aVar.m77525f() + ", " + aVar.m77524e() + "B -> " + strM77518g, new Object[0]);
        C15020q2.m77609Z0().m77757j3(aVar.m77521b(), aVar.m77522c(), aVar.m77527h(), strM77518g);
    }

    /* JADX INFO: renamed from: c */
    public final int m77514c(byte[] bArr) {
        int i10 = 65535;
        for (byte b10 : bArr) {
            int i11 = (((i10 << 8) | (i10 >>> 8)) & 65535) ^ (b10 & 255);
            int i12 = i11 ^ ((i11 & 255) >>> 4);
            int i13 = i12 ^ ((i12 << 12) & 65535);
            i10 = i13 ^ (((i13 & 255) << 5) & 65535);
        }
        return i10 & 65535;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m77515d(int i10, long j10, long j11, byte[] bArr) {
        bArr.getClass();
        HashMap<Long, a> map = f81295b;
        a aVar = map.get(Long.valueOf(j10));
        if (aVar == null) {
            C15836a.f84054a.m80962q("ChatImageUploadReceiver").mo80959n("onDataBlock: 无会话 imageId=" + j10 + "（已超时/未建），忽略本块", new Object[0]);
            return;
        }
        aVar.m77529j(System.currentTimeMillis());
        if (j11 < aVar.m77528i()) {
            C15836a.f84054a.m80962q("ChatImageUploadReceiver").mo80953a("onDataBlock: 重复块幂等 imageId=" + j10 + ", offset=" + j11 + " < 已收 " + aVar.m77528i(), new Object[0]);
            C14969h.m77470d(i10, true, j10, j11);
            return;
        }
        if (j11 > aVar.m77528i()) {
            C15836a.f84054a.m80962q("ChatImageUploadReceiver").mo80959n("onDataBlock: 偏移空洞 imageId=" + j10 + ", 期望 " + aVar.m77528i() + ", 实到 " + j11, new Object[0]);
            C14969h.m77470d(i10, false, j10, aVar.m77528i());
            return;
        }
        long jM77528i = aVar.m77528i() + ((long) bArr.length);
        if (jM77528i <= aVar.m77524e()) {
            C20792l.m97621h(bArr, aVar.m77520a(), (int) aVar.m77528i(), 0, 0, 12, null);
            aVar.m77530k(jM77528i);
            C14969h.m77470d(i10, true, j10, j11);
            if (aVar.m77528i() >= aVar.m77524e()) {
                map.remove(Long.valueOf(j10));
                m77513b(aVar);
            } else {
                m77519h(j10);
            }
            return;
        }
        C15836a.f84054a.m80962q("ChatImageUploadReceiver").mo80954b("onDataBlock: 数据越界 imageId=" + j10 + ", end=" + jM77528i + " > size=" + aVar.m77524e(), new Object[0]);
        map.remove(Long.valueOf(j10));
        C14969h.m77470d(i10, false, j10, aVar.m77528i());
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m77516e(int i10, String str, long j10, long j11, long j12, long j13, int i11) {
        str.getClass();
        if (j12 <= 0 || j12 > 5242880) {
            C15836a.f84054a.m80962q("ChatImageUploadReceiver").mo80959n("onSendRequest: 非法文件大小 " + j12 + ", 拒绝 imageId=" + j11, new Object[0]);
            C14969h.m77472f(i10, false, j11, 0L);
            return;
        }
        HashMap<Long, a> map = f81295b;
        a aVar = map.get(Long.valueOf(j11));
        if (aVar != null) {
            C15836a.f84054a.m80962q("ChatImageUploadReceiver").mo80953a("onSendRequest: 断点续传 imageId=" + j11 + ", 已收 " + aVar.m77528i() + WatchConstant.FAT_FS_ROOT + aVar.m77524e(), new Object[0]);
            aVar.m77529j(System.currentTimeMillis());
            C14969h.m77472f(i10, true, j11, aVar.m77528i());
            return;
        }
        map.put(Long.valueOf(j11), new a(i10, str, j10, j11, j12, i11, new byte[(int) j12], 0L, 0L, 384, null));
        C15836a.f84054a.m80962q("ChatImageUploadReceiver").mo80953a("onSendRequest: 新建会话 imageId=" + j11 + ", contactId=" + str + ", size=" + j12, new Object[0]);
        C14969h.m77472f(i10, true, j11, j13);
        m77519h(j11);
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m77517f() {
        HashMap<Long, a> map = f81295b;
        if (!map.isEmpty()) {
            C15836a.f84054a.m80962q("ChatImageUploadReceiver").mo80953a("reset: 清理 " + map.size() + " 个未完成会话", new Object[0]);
            map.clear();
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m77518g(long j10, byte[] bArr) {
        try {
            File file = new File(MyApp.f69527f.m66896a().getCacheDir(), "chat_image");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "upload_" + j10 + ".jpg");
            C15108l.m78123o(file2, bArr);
            return file2.getAbsolutePath();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("ChatImageUploadReceiver").mo80955c(e10, "saveToCache error", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m77519h(final long j10) {
        f81296c.postDelayed(new Runnable() { // from class: jl.k
            @Override // java.lang.Runnable
            public final void run() {
                C14992l.m77512a(j10);
            }
        }, 10000L);
    }

    /* JADX INFO: renamed from: jl.l$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f81297a;

        /* JADX INFO: renamed from: b */
        public final String f81298b;

        /* JADX INFO: renamed from: c */
        public final long f81299c;

        /* JADX INFO: renamed from: d */
        public final long f81300d;

        /* JADX INFO: renamed from: e */
        public final long f81301e;

        /* JADX INFO: renamed from: f */
        public final int f81302f;

        /* JADX INFO: renamed from: g */
        public final byte[] f81303g;

        /* JADX INFO: renamed from: h */
        public long f81304h;

        /* JADX INFO: renamed from: i */
        public long f81305i;

        public /* synthetic */ a(int i10, String str, long j10, long j11, long j12, int i11, byte[] bArr, long j13, long j14, int i12, C15509j c15509j) {
            this(i10, str, j10, j11, j12, i11, bArr, (i12 & 128) != 0 ? 0L : j13, (i12 & 256) != 0 ? System.currentTimeMillis() : j14);
        }

        /* JADX INFO: renamed from: a */
        public final byte[] m77520a() {
            return this.f81303g;
        }

        /* JADX INFO: renamed from: b */
        public final int m77521b() {
            return this.f81297a;
        }

        /* JADX INFO: renamed from: c */
        public final String m77522c() {
            return this.f81298b;
        }

        /* JADX INFO: renamed from: d */
        public final int m77523d() {
            return this.f81302f;
        }

        /* JADX INFO: renamed from: e */
        public final long m77524e() {
            return this.f81301e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f81297a == aVar.f81297a && C15526s.m79938b(this.f81298b, aVar.f81298b) && this.f81299c == aVar.f81299c && this.f81300d == aVar.f81300d && this.f81301e == aVar.f81301e && this.f81302f == aVar.f81302f && C15526s.m79938b(this.f81303g, aVar.f81303g) && this.f81304h == aVar.f81304h && this.f81305i == aVar.f81305i;
        }

        /* JADX INFO: renamed from: f */
        public final long m77525f() {
            return this.f81300d;
        }

        /* JADX INFO: renamed from: g */
        public final long m77526g() {
            return this.f81305i;
        }

        /* JADX INFO: renamed from: h */
        public final long m77527h() {
            return this.f81299c;
        }

        public int hashCode() {
            return (((((((((((((((Integer.hashCode(this.f81297a) * 31) + this.f81298b.hashCode()) * 31) + Long.hashCode(this.f81299c)) * 31) + Long.hashCode(this.f81300d)) * 31) + Long.hashCode(this.f81301e)) * 31) + Integer.hashCode(this.f81302f)) * 31) + Arrays.hashCode(this.f81303g)) * 31) + Long.hashCode(this.f81304h)) * 31) + Long.hashCode(this.f81305i);
        }

        /* JADX INFO: renamed from: i */
        public final long m77528i() {
            return this.f81304h;
        }

        /* JADX INFO: renamed from: j */
        public final void m77529j(long j10) {
            this.f81305i = j10;
        }

        /* JADX INFO: renamed from: k */
        public final void m77530k(long j10) {
            this.f81304h = j10;
        }

        public String toString() {
            return "Session(chatAppType=" + this.f81297a + ", contactId=" + this.f81298b + ", msgSerNum=" + this.f81299c + ", imageId=" + this.f81300d + ", fileSize=" + this.f81301e + ", crc16=" + this.f81302f + ", buffer=" + Arrays.toString(this.f81303g) + ", received=" + this.f81304h + ", lastBlockAt=" + this.f81305i + ")";
        }

        public a(int i10, String str, long j10, long j11, long j12, int i11, byte[] bArr, long j13, long j14) {
            str.getClass();
            bArr.getClass();
            this.f81297a = i10;
            this.f81298b = str;
            this.f81299c = j10;
            this.f81300d = j11;
            this.f81301e = j12;
            this.f81302f = i11;
            this.f81303g = bArr;
            this.f81304h = j13;
            this.f81305i = j14;
        }
    }
}
