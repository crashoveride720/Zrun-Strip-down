package com.google.android.gms.internal.ads;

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
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p004a3.C0067a;

/* JADX INFO: loaded from: classes4.dex */
public final class qq5 {

    /* JADX INFO: renamed from: e */
    public static final m94 f55107e;

    /* JADX INFO: renamed from: f */
    public static final m94 f55108f;

    /* JADX INFO: renamed from: g */
    public static final qq5 f55109g;

    /* JADX INFO: renamed from: h */
    @SuppressLint({"InlinedApi"})
    public static final m94 f55110h;

    /* JADX INFO: renamed from: i */
    public static final p94 f55111i;

    /* JADX INFO: renamed from: a */
    public final SparseArray f55112a = new SparseArray();

    /* JADX INFO: renamed from: b */
    public final int f55113b;

    /* JADX INFO: renamed from: c */
    public final m94 f55114c;

    /* JADX INFO: renamed from: d */
    public final m94 f55115d;

    static {
        m94 m94VarM52736s = m94.m52736s(12);
        f55107e = m94VarM52736s;
        m94 m94VarM52735r = m94.m52735r();
        f55108f = m94VarM52735r;
        f55109g = new qq5(m94.m52736s(pq5.f54607d), m94VarM52736s, m94VarM52735r);
        f55110h = m94.m52738u(2, 5, 6);
        o94 o94Var = new o94();
        o94Var.m53767a(5, 6);
        o94Var.m53767a(17, 6);
        o94Var.m53767a(7, 6);
        o94Var.m53767a(30, 10);
        o94Var.m53767a(18, 6);
        o94Var.m53767a(6, 8);
        o94Var.m53767a(8, 8);
        o94Var.m53767a(14, 8);
        f55111i = o94Var.m53769c();
    }

    public qq5(List list, List list2, List list3) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            pq5 pq5Var = (pq5) list.get(i10);
            this.f55112a.put(pq5Var.f54608a, pq5Var);
        }
        int iMax = 0;
        for (int i11 = 0; i11 < this.f55112a.size(); i11++) {
            iMax = Math.max(iMax, ((pq5) this.f55112a.valueAt(i11)).f54609b);
        }
        this.f55113b = iMax;
        this.f55114c = m94.m52742y(list2);
        this.f55115d = m94.m52742y(list3);
    }

    @SuppressLint({"UnprotectedReceiver"})
    /* JADX INFO: renamed from: a */
    public static qq5 m54797a(Context context, ja1 ja1Var, AudioDeviceInfo audioDeviceInfo, List list) {
        return m54798b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), ja1Var, audioDeviceInfo, list);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: b */
    public static qq5 m54798b(Context context, Intent intent, ja1 ja1Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager audioManagerM55291a = rs0.m55291a(context);
        if (audioDeviceInfo == null) {
            if (Build.VERSION.SDK_INT >= 33) {
                List audioDevicesForAttributes = audioManagerM55291a.getAudioDevicesForAttributes(ja1Var.m51205a());
                if (audioDevicesForAttributes.isEmpty()) {
                    audioDeviceInfo = null;
                } else {
                    audioDeviceInfo = (AudioDeviceInfo) audioDevicesForAttributes.get(0);
                }
            } else {
                audioDeviceInfo = null;
            }
        }
        m94 m94VarM57990a = audioDeviceInfo != null ? xu5.m57990a(audioDeviceInfo) : f55107e;
        if (Build.VERSION.SDK_INT >= 33 && (m93.m52723r(context) || m93.m52724s(context))) {
            List directProfilesForAttributes = audioManagerM55291a.getDirectProfilesForAttributes(ja1Var.m51205a());
            HashMap map = new HashMap();
            map.put(2, new HashSet(fd4.m49200f(12)));
            for (int i10 = 0; i10 < directProfilesForAttributes.size(); i10++) {
                AudioProfile audioProfileM273a = C0067a.m273a(directProfilesForAttributes.get(i10));
                if (audioProfileM273a.getEncapsulationType() != 1) {
                    int format = audioProfileM273a.getFormat();
                    if (m93.m52710e(format) || f55111i.containsKey(Integer.valueOf(format))) {
                        Integer numValueOf = Integer.valueOf(format);
                        if (map.containsKey(numValueOf)) {
                            Set set = (Set) map.get(numValueOf);
                            set.getClass();
                            set.addAll(fd4.m49200f(audioProfileM273a.getChannelMasks()));
                        } else {
                            map.put(numValueOf, new HashSet(fd4.m49200f(audioProfileM273a.getChannelMasks())));
                        }
                    }
                }
            }
            dc4 dc4Var = m94.f52503b;
            i94 i94Var = new i94();
            for (Map.Entry entry : map.entrySet()) {
                i94Var.m50653g(new pq5(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
            }
            return new qq5(i94Var.m50656j(), m94VarM57990a, list);
        }
        AudioDeviceInfo[] devices = audioDeviceInfo == null ? audioManagerM55291a.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo};
        for (AudioDeviceInfo audioDeviceInfo2 : devices) {
            if (nu5.m53623a(audioDeviceInfo2.getType())) {
                return new qq5(m94.m52736s(pq5.f54607d), m94VarM57990a, list);
            }
        }
        v94 v94Var = new v94();
        v94Var.m56890g(2);
        if (Build.VERSION.SDK_INT >= 29 && (m93.m52723r(context) || m93.m52724s(context))) {
            dc4 dc4Var2 = m94.f52503b;
            i94 i94Var2 = new i94();
            cc4 it = f55111i.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= m93.m52713h(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), ja1Var.m51205a())) {
                    i94Var2.m50653g(num);
                }
            }
            i94Var2.m50653g(2);
            v94Var.m56891h(i94Var2.m50656j());
            return new qq5(m54801h(fd4.m49199e(v94Var.m56892i()), 10), m94VarM57990a, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z10 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z10 || m54800g()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            v94Var.m56891h(f55110h);
        }
        if (intent == null || z10 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new qq5(m54801h(fd4.m49199e(v94Var.m56892i()), 10), m94VarM57990a, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            v94Var.m56891h(fd4.m49200f(intArrayExtra));
        }
        return new qq5(m54801h(fd4.m49199e(v94Var.m56892i()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)), m94VarM57990a, list);
    }

    /* JADX INFO: renamed from: c */
    public static Uri m54799c() {
        if (m54800g()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m54800g() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    /* JADX INFO: renamed from: h */
    public static m94 m54801h(int[] iArr, int i10) {
        dc4 dc4Var = m94.f52503b;
        i94 i94Var = new i94();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i11 : iArr) {
            i94Var.m50653g(new pq5(i11, i10));
        }
        return i94Var.m50656j();
    }

    /* JADX INFO: renamed from: d */
    public final m94 m54802d() {
        return this.f55114c;
    }

    /* JADX INFO: renamed from: e */
    public final m94 m54803e() {
        return this.f55115d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qq5)) {
            return false;
        }
        qq5 qq5Var = (qq5) obj;
        SparseArray sparseArray = this.f55112a;
        SparseArray sparseArray2 = qq5Var.f55112a;
        String str = m93.f52494a;
        if (Build.VERSION.SDK_INT < 31) {
            int size = sparseArray.size();
            if (size == sparseArray2.size()) {
                for (int i10 = 0; i10 < size; i10++) {
                    if (Objects.equals(sparseArray.valueAt(i10), sparseArray2.get(sparseArray.keyAt(i10)))) {
                    }
                }
                if (this.f55113b != qq5Var.f55113b) {
                }
            }
        } else if (sparseArray.contentEquals(sparseArray2)) {
            if (this.f55113b != qq5Var.f55113b && Objects.equals(this.f55114c, qq5Var.f55114c) && Objects.equals(this.f55115d, qq5Var.f55115d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a A[PHI: r1
      0x003a: PHI (r1v3 int) = (r1v2 int), (r1v7 int) binds: [B:11:0x002c, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX INFO: renamed from: f */
    public final Pair m54804f(lv5 lv5Var, ja1 ja1Var) {
        int iM54365a;
        String str = lv5Var.f52281p;
        str.getClass();
        int iM58229g = C9676yh.m58229g(str, lv5Var.f52276k);
        if (!f55111i.containsKey(Integer.valueOf(iM58229g))) {
            return null;
        }
        int i10 = 8;
        if (iM58229g != 18) {
            if (iM58229g != 8) {
                if (iM58229g == 30 && !m93.m52680A(this.f55112a, 30)) {
                    iM58229g = 7;
                }
            } else if (m93.m52680A(this.f55112a, 8)) {
                iM58229g = 8;
                if (iM58229g == 30) {
                    iM58229g = 7;
                }
            } else {
                iM58229g = 7;
            }
        } else if (m93.m52680A(this.f55112a, 18)) {
            iM58229g = 18;
            if (iM58229g != 8) {
                if (iM58229g == 30) {
                    iM58229g = 7;
                }
            } else if (m93.m52680A(this.f55112a, 8)) {
                iM58229g = 8;
                if (iM58229g == 30) {
                    iM58229g = 7;
                }
            } else {
                iM58229g = 7;
            }
        } else {
            iM58229g = 6;
        }
        SparseArray sparseArray = this.f55112a;
        if (!m93.m52680A(sparseArray, iM58229g)) {
            return null;
        }
        pq5 pq5Var = (pq5) sparseArray.get(iM58229g);
        pq5Var.getClass();
        int i11 = lv5Var.f52256I;
        if (i11 == -1 || iM58229g == 18) {
            int i12 = lv5Var.f52258K;
            if (i12 == -1) {
                i12 = 48000;
            }
            iM54365a = pq5Var.m54365a(i12, ja1Var);
        } else {
            if (!str.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                if (!pq5Var.m54366b(i11, lv5Var)) {
                    return null;
                }
            } else if (i11 > 10) {
                return null;
            }
            iM54365a = i11;
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 > 28) {
            i10 = iM54365a;
        } else if (iM54365a != 7) {
            if (iM54365a == 3 || iM54365a == 4 || iM54365a == 5) {
                i10 = 6;
            } else {
                i10 = iM54365a;
            }
        }
        HashSet hashSet = C9371qa.f54885a;
        if (i13 <= 26 && "fugu".equals(Build.DEVICE) && i10 == 1) {
            i10 = 2;
        }
        int iM52712g = lv5Var.f52257J;
        if (iM52712g == -1 || i11 != i10) {
            iM52712g = m93.m52712g(i10);
        }
        if (iM52712g != 0) {
            return Pair.create(Integer.valueOf(iM58229g), Integer.valueOf(iM52712g));
        }
        return null;
    }

    public final int hashCode() {
        int iContentHashCode;
        String str = m93.f52494a;
        int i10 = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.f55112a;
        if (i10 >= 31) {
            iContentHashCode = sparseArray.contentHashCode();
        } else {
            int iKeyAt = 17;
            for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i11)) * 31) + Objects.hashCode(sparseArray.valueAt(i11));
            }
            iContentHashCode = iKeyAt;
        }
        return (((((this.f55113b * 31) + iContentHashCode) * 31) + Objects.hashCode(this.f55114c)) * 31) + Objects.hashCode(this.f55115d);
    }

    public final String toString() {
        m94 m94Var = this.f55115d;
        m94 m94Var2 = this.f55114c;
        String string = this.f55112a.toString();
        String strValueOf = String.valueOf(m94Var2);
        String strValueOf2 = String.valueOf(m94Var);
        int i10 = this.f55113b;
        int length = String.valueOf(i10).length();
        int length2 = string.length();
        StringBuilder sb2 = new StringBuilder(length + 50 + length2 + 28 + strValueOf.length() + 26 + strValueOf2.length() + 1);
        sb2.append("AudioCapabilities[maxChannelCount=");
        sb2.append(i10);
        sb2.append(", audioProfiles=");
        sb2.append(string);
        sb2.append(", speakerLayoutChannelMasks=");
        sb2.append(strValueOf);
        sb2.append(", spatializerChannelMasks=");
        sb2.append(strValueOf2);
        sb2.append("]");
        return sb2.toString();
    }
}
