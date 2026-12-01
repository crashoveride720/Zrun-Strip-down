package p004a3;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.C1072a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kg.AbstractC15348b0;
import kg.AbstractC15357e0;
import kg.AbstractC15379l1;
import kg.AbstractC15407z;
import ng.C16475f;
import p567q2.C17549a0;
import p567q2.C17550b;
import p593r2.C17976d;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: a3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0079e {

    /* JADX INFO: renamed from: c */
    public static final C0079e f263c = new C0079e(AbstractC15407z.m79720D(e.f268d));

    /* JADX INFO: renamed from: d */
    @SuppressLint({"InlinedApi"})
    public static final AbstractC15407z<Integer> f264d = AbstractC15407z.m79722F(2, 5, 6);

    /* JADX INFO: renamed from: e */
    public static final AbstractC15348b0<Integer, Integer> f265e = new AbstractC15348b0.a().mo79352f(5, 6).mo79352f(17, 6).mo79352f(7, 6).mo79352f(30, 10).mo79352f(18, 6).mo79352f(6, 8).mo79352f(8, 8).mo79352f(14, 8).mo79349c();

    /* JADX INFO: renamed from: a */
    public final SparseArray<e> f266a;

    /* JADX INFO: renamed from: b */
    public final int f267b;

    /* JADX INFO: renamed from: a3.e$b */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static AbstractC15357e0<Integer> m370a() {
            AbstractC15357e0.a aVarM79456j = new AbstractC15357e0.a().m79456j(8, 7);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                aVarM79456j.m79456j(26, 27);
            }
            if (i10 >= 33) {
                aVarM79456j.mo79454a(30);
            }
            return aVarM79456j.m79459m();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m371b(AudioManager audioManager, C0090j c0090j) {
            AudioDeviceInfo[] devices = c0090j == null ? ((AudioManager) C18598a.m90016e(audioManager)).getDevices(2) : new AudioDeviceInfo[]{c0090j.f296a};
            AbstractC15357e0<Integer> abstractC15357e0M370a = m370a();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (abstractC15357e0M370a.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a3.e$c */
    public static final class c {
        /* JADX INFO: renamed from: a */
        public static AbstractC15407z<Integer> m372a(C17550b c17550b) {
            AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
            AbstractC15379l1<Integer> it = C0079e.f265e.keySet().iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                int iIntValue = next.intValue();
                if (Build.VERSION.SDK_INT >= C18643w0.m90366I(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), c17550b.m85629a().f89418a)) {
                    aVarM79731s.mo79454a(next);
                }
            }
            aVarM79731s.mo79454a(2);
            return aVarM79731s.m79747m();
        }

        /* JADX INFO: renamed from: b */
        public static int m373b(int i10, int i11, C17550b c17550b) {
            for (int i12 = 10; i12 > 0; i12--) {
                int iM90370K = C18643w0.m90370K(i12);
                if (iM90370K != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i10).setSampleRate(i11).setChannelMask(iM90370K).build(), c17550b.m85629a().f89418a)) {
                    return i12;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: a3.e$d */
    public static final class d {
        /* JADX INFO: renamed from: a */
        public static C0079e m374a(AudioManager audioManager, C17550b c17550b) {
            return new C0079e(C0079e.m361c(audioManager.getDirectProfilesForAttributes(c17550b.m85629a().f89418a)));
        }

        /* JADX INFO: renamed from: b */
        public static C0090j m375b(AudioManager audioManager, C17550b c17550b) {
            List audioDevicesForAttributes = ((AudioManager) C18598a.m90016e(audioManager)).getAudioDevicesForAttributes(c17550b.m85629a().f89418a);
            if (audioDevicesForAttributes.isEmpty()) {
                return null;
            }
            return new C0090j((AudioDeviceInfo) audioDevicesForAttributes.get(0));
        }
    }

    public C0079e(List<e> list) {
        this.f266a = new SparseArray<>();
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = list.get(i10);
            this.f266a.put(eVar.f269a, eVar);
        }
        int iMax = 0;
        for (int i11 = 0; i11 < this.f266a.size(); i11++) {
            iMax = Math.max(iMax, this.f266a.valueAt(i11).f270b);
        }
        this.f267b = iMax;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m360b() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: c */
    public static AbstractC15407z<e> m361c(List<AudioProfile> list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(C16475f.m82780c(12)));
        for (int i10 = 0; i10 < list.size(); i10++) {
            AudioProfile audioProfileM273a = C0067a.m273a(list.get(i10));
            if (audioProfileM273a.getEncapsulationType() != 1) {
                int format = audioProfileM273a.getFormat();
                if (C18643w0.m90457x0(format) || f265e.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) C18598a.m90016e((Set) map.get(Integer.valueOf(format)))).addAll(C16475f.m82780c(audioProfileM273a.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(C16475f.m82780c(audioProfileM273a.getChannelMasks())));
                    }
                }
            }
        }
        AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
        for (Map.Entry entry : map.entrySet()) {
            aVarM79731s.mo79454a(new e(((Integer) entry.getKey()).intValue(), (Set<Integer>) entry.getValue()));
        }
        return aVarM79731s.m79747m();
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC15407z<e> m362d(int[] iArr, int i10) {
        AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i11 : iArr) {
            aVarM79731s.mo79454a(new e(i11, i10));
        }
        return aVarM79731s.m79747m();
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: e */
    public static C0079e m363e(Context context, Intent intent, C17550b c17550b, C0090j c0090j) {
        AudioManager audioManagerM87642c = C17976d.m87642c(context);
        if (c0090j == null) {
            c0090j = Build.VERSION.SDK_INT >= 33 ? d.m375b(audioManagerM87642c, c17550b) : null;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 && (C18643w0.m90355C0(context) || C18643w0.m90451u0(context))) {
            return d.m374a(audioManagerM87642c, c17550b);
        }
        if (b.m371b(audioManagerM87642c, c0090j)) {
            return f263c;
        }
        AbstractC15357e0.a aVar = new AbstractC15357e0.a();
        aVar.mo79454a(2);
        if (i10 >= 29 && (C18643w0.m90355C0(context) || C18643w0.m90451u0(context))) {
            aVar.m79457k(c.m372a(c17550b));
            return new C0079e(m362d(C16475f.m82791n(aVar.m79459m()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z10 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z10 || m360b()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            aVar.m79457k(f264d);
        }
        if (intent == null || z10 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new C0079e(m362d(C16475f.m82791n(aVar.m79459m()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            aVar.m79457k(C16475f.m82780c(intArrayExtra));
        }
        return new C0079e(m362d(C16475f.m82791n(aVar.m79459m()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    @SuppressLint({"UnprotectedReceiver"})
    /* JADX INFO: renamed from: f */
    public static C0079e m364f(Context context, C17550b c17550b, C0090j c0090j) {
        return m363e(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c17550b, c0090j);
    }

    /* JADX INFO: renamed from: g */
    public static int m365g(int i10) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 <= 28) {
            if (i10 == 7) {
                i10 = 8;
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                i10 = 6;
            }
        }
        if (i11 <= 26 && "fugu".equals(Build.DEVICE) && i10 == 1) {
            i10 = 2;
        }
        return C18643w0.m90370K(i10);
    }

    /* JADX INFO: renamed from: i */
    public static Uri m366i() {
        if (m360b()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0079e)) {
            return false;
        }
        C0079e c0079e = (C0079e) obj;
        return C18643w0.m90444r(this.f266a, c0079e.f266a) && this.f267b == c0079e.f267b;
    }

    /* JADX INFO: renamed from: h */
    public Pair<Integer, Integer> m367h(C1072a c1072a, C17550b c17550b) {
        int iM85616e = C17549a0.m85616e((String) C18598a.m90016e(c1072a.f4704o), c1072a.f4700k);
        if (!f265e.containsKey(Integer.valueOf(iM85616e))) {
            return null;
        }
        if (iM85616e == 18 && !m369k(18)) {
            iM85616e = 6;
        } else if ((iM85616e == 8 && !m369k(8)) || (iM85616e == 30 && !m369k(30))) {
            iM85616e = 7;
        }
        if (!m369k(iM85616e)) {
            return null;
        }
        e eVar = (e) C18598a.m90016e(this.f266a.get(iM85616e));
        int iM377b = c1072a.f4679G;
        if (iM377b == -1 || iM85616e == 18) {
            int i10 = c1072a.f4680H;
            if (i10 == -1) {
                i10 = 48000;
            }
            iM377b = eVar.m377b(i10, c17550b);
        } else if (!c1072a.f4704o.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (!eVar.m378c(iM377b)) {
                return null;
            }
        } else if (iM377b > 10) {
            return null;
        }
        int iM365g = m365g(iM377b);
        if (iM365g == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iM85616e), Integer.valueOf(iM365g));
    }

    public int hashCode() {
        return this.f267b + (C18643w0.m90446s(this.f266a) * 31);
    }

    /* JADX INFO: renamed from: j */
    public boolean m368j(C1072a c1072a, C17550b c17550b) {
        return m367h(c1072a, c17550b) != null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m369k(int i10) {
        return C18643w0.m90440p(this.f266a, i10);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f267b + ", audioProfiles=" + this.f266a + "]";
    }

    /* JADX INFO: renamed from: a3.e$e */
    public static final class e {

        /* JADX INFO: renamed from: d */
        public static final e f268d;

        /* JADX INFO: renamed from: a */
        public final int f269a;

        /* JADX INFO: renamed from: b */
        public final int f270b;

        /* JADX INFO: renamed from: c */
        public final AbstractC15357e0<Integer> f271c;

        static {
            f268d = Build.VERSION.SDK_INT >= 33 ? new e(2, m376a(10)) : new e(2, 10);
        }

        public e(int i10, Set<Integer> set) {
            this.f269a = i10;
            AbstractC15357e0<Integer> abstractC15357e0M79450u = AbstractC15357e0.m79450u(set);
            this.f271c = abstractC15357e0M79450u;
            AbstractC15379l1<Integer> it = abstractC15357e0M79450u.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(it.next().intValue()));
            }
            this.f270b = iMax;
        }

        /* JADX INFO: renamed from: a */
        public static AbstractC15357e0<Integer> m376a(int i10) {
            AbstractC15357e0.a aVar = new AbstractC15357e0.a();
            for (int i11 = 1; i11 <= i10; i11++) {
                aVar.mo79454a(Integer.valueOf(C18643w0.m90370K(i11)));
            }
            return aVar.m79459m();
        }

        /* JADX INFO: renamed from: b */
        public int m377b(int i10, C17550b c17550b) {
            if (this.f271c != null) {
                return this.f270b;
            }
            return Build.VERSION.SDK_INT >= 29 ? c.m373b(this.f269a, i10, c17550b) : ((Integer) C18598a.m90016e(C0079e.f265e.getOrDefault(Integer.valueOf(this.f269a), 0))).intValue();
        }

        /* JADX INFO: renamed from: c */
        public boolean m378c(int i10) {
            if (this.f271c == null) {
                return i10 <= this.f270b;
            }
            int iM90370K = C18643w0.m90370K(i10);
            if (iM90370K == 0) {
                return false;
            }
            return this.f271c.contains(Integer.valueOf(iM90370K));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f269a == eVar.f269a && this.f270b == eVar.f270b && Objects.equals(this.f271c, eVar.f271c);
        }

        public int hashCode() {
            int i10 = ((this.f269a * 31) + this.f270b) * 31;
            AbstractC15357e0<Integer> abstractC15357e0 = this.f271c;
            return i10 + (abstractC15357e0 == null ? 0 : abstractC15357e0.hashCode());
        }

        public String toString() {
            return "AudioProfile[format=" + this.f269a + ", maxChannelCount=" + this.f270b + ", channelMasks=" + this.f271c + "]";
        }

        public e(int i10, int i11) {
            this.f269a = i10;
            this.f270b = i11;
            this.f271c = null;
        }
    }
}
