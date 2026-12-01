package com.google.android.gms.internal.ads;

import android.media.AudioDescriptor;
import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import android.os.Build;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.jieli.component.utils.SystemUtil;
import com.p259uc.crashsdk.export.LogType;
import com.qix.library.command.CommandCode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.function.Function;
import p004a3.C0067a;

/* JADX INFO: loaded from: classes4.dex */
public final class xu5 {

    /* JADX INFO: renamed from: a */
    public static final m94 f59902a = m94.m52736s(12);

    /* JADX WARN: Code duplicated, block: B:117:0x017d  */
    /* JADX WARN: Code duplicated, block: B:127:0x019a A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static m94 m57990a(AudioDeviceInfo audioDeviceInfo) {
        int type;
        m94 m94VarM57991b;
        m94 m94VarM52735r;
        int speakerLayoutChannelMask;
        if (!nu5.m53623a(audioDeviceInfo.getType())) {
            if (audioDeviceInfo.getType() == 1) {
                return m94.m52736s(4);
            }
            if (audioDeviceInfo.getType() == 2) {
                if (Build.VERSION.SDK_INT >= 36 && (speakerLayoutChannelMask = audioDeviceInfo.getSpeakerLayoutChannelMask()) != 0 && speakerLayoutChannelMask != 1) {
                    return m94.m52736s(Integer.valueOf(speakerLayoutChannelMask));
                }
                t82.m56035c("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                return f59902a;
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31 && audioDeviceInfo.getType() == 10) {
                m94 m94VarM57991b2 = m57991b(audioDeviceInfo);
                if (!m94VarM57991b2.isEmpty()) {
                    return m94VarM57991b2;
                }
                m94 m94VarM47905a = cr5.m47905a(audioDeviceInfo.getAudioDescriptors());
                if (!m94VarM47905a.isEmpty()) {
                    return m94VarM47905a;
                }
            } else if (i10 >= 31) {
                int type2 = audioDeviceInfo.getType();
                if (i10 >= 31 && type2 == 29) {
                    m94 m94VarM57991b3 = m57991b(audioDeviceInfo);
                    if (!m94VarM57991b3.isEmpty()) {
                        return m94VarM57991b3;
                    }
                    List audioDescriptors = audioDeviceInfo.getAudioDescriptors();
                    if (i10 >= 34) {
                        if (i10 < 34 || audioDescriptors == null) {
                            m94VarM52735r = m94.m52735r();
                        } else {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = audioDescriptors.iterator();
                            while (it.hasNext()) {
                                AudioDescriptor audioDescriptorM58780a = zq5.m58780a(it.next());
                                if (audioDescriptorM58780a.getStandard() == 2) {
                                    byte[] descriptor = audioDescriptorM58780a.getDescriptor();
                                    int length = descriptor.length;
                                    if (length != 3) {
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 21);
                                        sb2.append("Invalid SADB length: ");
                                        sb2.append(length);
                                        t82.m56035c("AudioDescriptorUtil", sb2.toString());
                                    } else {
                                        int i11 = 0;
                                        if (Build.VERSION.SDK_INT >= 34) {
                                            byte b10 = descriptor[0];
                                            i11 = 1 == (b10 & 1) ? 12 : 0;
                                            if ((b10 & 2) != 0) {
                                                i11 |= 32;
                                            }
                                            if ((b10 & 4) != 0) {
                                                i11 |= 16;
                                            }
                                            if ((b10 & 8) != 0) {
                                                i11 |= 192;
                                            }
                                            if ((b10 & 16) != 0) {
                                                i11 |= 1024;
                                            }
                                            if ((b10 & CommandCode.COMMAND_SET_REAL_SYNCH) != 0) {
                                                i11 |= LogType.UNEXP_OTHER;
                                            }
                                            if ((b10 & 128) != 0) {
                                                i11 |= 201326592;
                                            }
                                            byte b11 = descriptor[1];
                                            if ((b11 & 1) != 0) {
                                                i11 |= 81920;
                                            }
                                            if ((b11 & 2) != 0) {
                                                i11 |= 8192;
                                            }
                                            if ((b11 & 4) != 0) {
                                                i11 |= 32768;
                                            }
                                            if ((b11 & 8) != 0) {
                                                i11 |= BmLocated.HALF_LEFT_BOTTOM;
                                            }
                                            if ((b11 & 16) != 0) {
                                                i11 |= SystemUtil.FLAG_MUTABLE;
                                            }
                                            if ((b11 & CommandCode.COMMAND_SET_REAL_SYNCH) != 0) {
                                                i11 |= RouteGuideParams.EnlargeMapHideType.HIDE_FRONT;
                                            }
                                            if ((b11 & CommandCode.COMMAND_SET_NOTIFY) != 0) {
                                                i11 |= BmLocated.HALF_LEFT_BOTTOM;
                                            }
                                            if ((b11 & 128) != 0) {
                                                i11 |= 3145728;
                                            }
                                            byte b12 = descriptor[2];
                                            if ((b12 & 1) != 0) {
                                                i11 |= 655360;
                                            }
                                            if ((b12 & 2) != 0) {
                                                i11 = 8388608 | i11;
                                            }
                                            if ((b12 & 4) != 0) {
                                                i11 |= 20971520;
                                            }
                                        }
                                        arrayList.add(Integer.valueOf(i11));
                                    }
                                }
                            }
                            arrayList.sort(new Comparator() { // from class: com.google.android.gms.internal.ads.xq5
                                @Override // java.util.Comparator
                                public final /* synthetic */ int compare(Object obj, Object obj2) {
                                    return Integer.bitCount(((Integer) obj2).intValue()) - Integer.bitCount(((Integer) obj).intValue());
                                }
                            });
                            m94VarM52735r = m94.m52742y(arrayList);
                        }
                        if (!m94VarM52735r.isEmpty()) {
                            return m94VarM52735r;
                        }
                    }
                    m94 m94VarM47905a2 = cr5.m47905a(audioDescriptors);
                    if (!m94VarM47905a2.isEmpty()) {
                        return m94VarM47905a2;
                    }
                } else if (i10 >= 31 && ((type = audioDeviceInfo.getType()) == 11 || type == 12 || (i10 >= 31 && type == 22))) {
                    m94VarM57991b = m57991b(audioDeviceInfo);
                    if (!m94VarM57991b.isEmpty()) {
                        return m94VarM57991b;
                    }
                }
            } else if (i10 >= 31) {
                m94VarM57991b = m57991b(audioDeviceInfo);
                if (!m94VarM57991b.isEmpty()) {
                    return m94VarM57991b;
                }
            }
        }
        return f59902a;
    }

    /* JADX INFO: renamed from: b */
    public static m94 m57991b(AudioDeviceInfo audioDeviceInfo) {
        List audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator.comparing(new Function() { // from class: com.google.android.gms.internal.ads.tu5
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return new Integer(Integer.bitCount(((Integer) obj).intValue()));
            }
        }).reversed());
        Iterator it = audioProfiles.iterator();
        while (it.hasNext()) {
            AudioProfile audioProfileM273a = C0067a.m273a(it.next());
            if (audioProfileM273a.getEncapsulationType() != 1 && m93.m52710e(audioProfileM273a.getFormat())) {
                for (int i10 : audioProfileM273a.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i10));
                }
            }
        }
        return m94.m52742y(treeSet);
    }
}
