package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.x5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9627x5 implements InterfaceC8995g6 {

    /* JADX INFO: renamed from: c */
    public static final int[] f59545c = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: d */
    public static final C9590w5 f59546d = new C9590w5(new InterfaceC9552v5() { // from class: com.google.android.gms.internal.ads.u5
        @Override // com.google.android.gms.internal.ads.InterfaceC9552v5
        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Constructor mo55987k() throws IllegalAccessException, InvocationTargetException {
            int[] iArr = C9627x5.f59545c;
            if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(InterfaceC8809b6.class).getConstructor(Integer.TYPE);
            }
            return null;
        }
    });

    /* JADX INFO: renamed from: e */
    public static final C9590w5 f59547e = new C9590w5(new InterfaceC9552v5() { // from class: com.google.android.gms.internal.ads.t5
        @Override // com.google.android.gms.internal.ads.InterfaceC9552v5
        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Constructor mo55987k() {
            int[] iArr = C9627x5.f59545c;
            return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(InterfaceC8809b6.class).getConstructor(null);
        }
    });

    /* JADX INFO: renamed from: a */
    public m94 f59548a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9709zd f59549b = new C9523ud();

    /* JADX WARN: Code duplicated, block: B:118:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:14:0x0046  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.InterfaceC8995g6
    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC8809b6[] mo49625a(Uri uri, Map map) {
        ArrayList arrayList;
        int i10;
        int i11;
        try {
            arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            String str = null;
            if (list != null && !list.isEmpty()) {
                str = (String) list.get(0);
            }
            if (str != null) {
                String strM58230h = C9676yh.m58230h(str);
                switch (strM58230h.hashCode()) {
                    case -2123537834:
                        if (strM58230h.equals("audio/eac3-joc")) {
                            i10 = 0;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -1662384011:
                        if (strM58230h.equals("video/mp2p")) {
                            i10 = 10;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -1662384007:
                        if (strM58230h.equals("video/mp2t")) {
                            i10 = 11;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -1662095187:
                        if (strM58230h.equals("video/webm")) {
                            i10 = 6;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -1606874997:
                        if (strM58230h.equals("audio/amr-wb")) {
                            i10 = 3;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -1487656890:
                        if (strM58230h.equals("image/avif")) {
                            i10 = 21;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -1487464693:
                        if (strM58230h.equals("image/heic")) {
                            i10 = 20;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -1487464690:
                        if (strM58230h.equals("image/heif")) {
                            i10 = 20;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -1487394660:
                        if (strM58230h.equals("image/jpeg")) {
                            i10 = 14;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -1487018032:
                        if (strM58230h.equals("image/webp")) {
                            i10 = 18;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -1248337486:
                        if (strM58230h.equals("application/mp4")) {
                            i10 = 8;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -1079884372:
                        if (strM58230h.equals("video/x-msvideo")) {
                            i10 = 16;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -1004728940:
                        if (strM58230h.equals("text/vtt")) {
                            i10 = 13;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -879272239:
                        if (strM58230h.equals("image/bmp")) {
                            i10 = 19;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -879258763:
                        if (strM58230h.equals("image/png")) {
                            i10 = 17;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -387023398:
                        if (strM58230h.equals("audio/x-matroska")) {
                            i10 = 6;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case -43467528:
                        if (strM58230h.equals("application/webm")) {
                            i10 = 6;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 13915911:
                        if (strM58230h.equals("video/x-flv")) {
                            i10 = 5;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 187078296:
                        if (strM58230h.equals("audio/ac3")) {
                            i10 = 0;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 187078297:
                        if (strM58230h.equals("audio/ac4")) {
                            i10 = 1;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 187078669:
                        if (strM58230h.equals("audio/amr")) {
                            i10 = 3;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 187090232:
                        if (strM58230h.equals("audio/mp4")) {
                            i10 = 8;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 187091926:
                        if (strM58230h.equals("audio/ogg")) {
                            i10 = 9;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 187099443:
                        if (strM58230h.equals("audio/wav")) {
                            i10 = 12;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 1331848029:
                        if (strM58230h.equals("video/mp4")) {
                            i10 = 8;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 1503095341:
                        if (strM58230h.equals("audio/3gpp")) {
                            i10 = 3;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 1504578661:
                        if (strM58230h.equals("audio/eac3")) {
                            i10 = 0;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 1504619009:
                        if (strM58230h.equals("audio/flac")) {
                            i10 = 4;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 1504824762:
                        if (strM58230h.equals("audio/midi")) {
                            i10 = 15;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 1504831518:
                        if (strM58230h.equals("audio/mpeg")) {
                            i10 = 7;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 1505118770:
                        if (strM58230h.equals("audio/webm")) {
                            i10 = 6;
                        } else {
                            i10 = -1;
                        }
                        break;
                    case 2039520277:
                        if (strM58230h.equals("video/x-matroska")) {
                            i10 = 6;
                        } else {
                            i10 = -1;
                        }
                        break;
                    default:
                        i10 = -1;
                        break;
                }
            } else {
                i10 = -1;
            }
            if (i10 != -1) {
                m57722b(i10, arrayList);
            }
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment == null) {
                i11 = -1;
            } else if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
                i11 = 0;
            } else if (lastPathSegment.endsWith(".ac4")) {
                i11 = 1;
            } else if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
                i11 = 2;
            } else if (lastPathSegment.endsWith(".amr")) {
                i11 = 3;
            } else if (lastPathSegment.endsWith(".flac")) {
                i11 = 4;
            } else if (lastPathSegment.endsWith(".flv")) {
                i11 = 5;
            } else if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
                i11 = 15;
            } else if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
                i11 = 6;
            } else if (lastPathSegment.endsWith(".mp3")) {
                i11 = 7;
            } else if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
                i11 = 8;
            } else if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
                i11 = 9;
            } else if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
                i11 = 10;
            } else if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
                i11 = 11;
            } else if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
                i11 = 12;
            } else if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
                i11 = 13;
            } else if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
                i11 = 14;
            } else if (lastPathSegment.endsWith(".avi")) {
                i11 = 16;
            } else if (lastPathSegment.endsWith(".png")) {
                i11 = 17;
            } else if (lastPathSegment.endsWith(".webp")) {
                i11 = 18;
            } else if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
                i11 = 19;
            } else if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
                i11 = 20;
            } else if (lastPathSegment.endsWith(".avif")) {
                i11 = 21;
            } else {
                i11 = -1;
            }
            if (i11 != -1 && i11 != i10) {
                m57722b(i11, arrayList);
            }
            int[] iArr = f59545c;
            for (int i12 = 0; i12 < 21; i12++) {
                int i13 = iArr[i12];
                if (i13 != i10 && i13 != i11) {
                    m57722b(i13, arrayList);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (InterfaceC8809b6[]) arrayList.toArray(new InterfaceC8809b6[0]);
    }

    /* JADX INFO: renamed from: b */
    public final void m57722b(int i10, List list) {
        switch (i10) {
            case 0:
                list.add(new C8819bg());
                break;
            case 1:
                list.add(new C8929eg());
                break;
            case 2:
                list.add(new C9042hg(0));
                break;
            case 3:
                list.add(new C9480t7(0));
                break;
            case 4:
                InterfaceC8809b6 interfaceC8809b6M57247a = f59546d.m57247a(0);
                if (interfaceC8809b6M57247a == null) {
                    list.add(new C9144k8(0));
                } else {
                    list.add(interfaceC8809b6M57247a);
                }
                break;
            case 5:
                list.add(new C9257n8());
                break;
            case 6:
                list.add(new C9408ra(this.f59549b, 0));
                break;
            case 7:
                list.add(new C9706za(0, -9223372036854775807L));
                break;
            case 8:
                InterfaceC9709zd interfaceC9709zd = this.f59549b;
                list.add(new C8889dc(interfaceC9709zd, 704, null, null, m94.m52735r(), null));
                list.add(new C9335pc(interfaceC9709zd, 160));
                break;
            case 9:
                list.add(new C9039hd());
                break;
            case 10:
                list.add(new C9228mh());
                break;
            case 11:
                if (this.f59548a == null) {
                    this.f59548a = m94.m52735r();
                }
                list.add(new C9639xh(1, 0, this.f59549b, new k63(0L), new C9115jg(0, this.f59548a), 112800));
                break;
            case 12:
                list.add(new C9192li());
                break;
            case 14:
                list.add(new C9593w8(0));
                break;
            case 15:
                InterfaceC8809b6 interfaceC8809b6M57247a2 = f59547e.m57247a(new Object[0]);
                if (interfaceC8809b6M57247a2 != null) {
                    list.add(interfaceC8809b6M57247a2);
                }
                break;
            case 16:
                list.add(new C9629x7(0, this.f59549b));
                break;
            case 17:
                list.add(new C9411rd());
                break;
            case 18:
                list.add(new C9379qi());
                break;
            case 19:
                list.add(new C8959f8());
                break;
            case 20:
                list.add(new C9518u8(0));
                break;
            case 21:
                list.add(new C8921e8());
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8995g6
    /* JADX INFO: renamed from: k */
    public final synchronized InterfaceC8809b6[] mo49626k() {
        return mo49625a(Uri.EMPTY, new HashMap());
    }
}
