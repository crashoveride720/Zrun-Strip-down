package p330fc;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.jieli.jl_rcsp.constant.WatchConstant;
import p456ld.C15681b0;
import p456ld.C15710s;
import p640tb.C18822o1;
import p754yb.C20600s;

/* JADX INFO: renamed from: fc.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C13645h {

    /* JADX INFO: renamed from: a */
    public static final String[] f76288a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /* JADX INFO: renamed from: a */
    public static CommentFrame m72810a(int i10, C15681b0 c15681b0) {
        int iM80449n = c15681b0.m80449n();
        if (c15681b0.m80449n() == 1684108385) {
            c15681b0.m80435Q(8);
            String strM80460y = c15681b0.m80460y(iM80449n - 16);
            return new CommentFrame("und", strM80460y, strM80460y);
        }
        String strValueOf = String.valueOf(AbstractC13638a.m72715a(i10));
        C15710s.m80717i("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse comment attribute: ".concat(strValueOf) : new String("Failed to parse comment attribute: "));
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static ApicFrame m72811b(C15681b0 c15681b0) {
        String str;
        int iM80449n = c15681b0.m80449n();
        if (c15681b0.m80449n() != 1684108385) {
            C15710s.m80717i("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iM72716b = AbstractC13638a.m72716b(c15681b0.m80449n());
        if (iM72716b == 13) {
            str = "image/jpeg";
        } else {
            str = iM72716b == 14 ? "image/png" : null;
        }
        if (str == null) {
            StringBuilder sb2 = new StringBuilder(41);
            sb2.append("Unrecognized cover art flags: ");
            sb2.append(iM72716b);
            C15710s.m80717i("MetadataUtil", sb2.toString());
            return null;
        }
        c15681b0.m80435Q(4);
        int i10 = iM80449n - 16;
        byte[] bArr = new byte[i10];
        c15681b0.m80445j(bArr, 0, i10);
        return new ApicFrame(str, null, 3, bArr);
    }

    /* JADX INFO: renamed from: c */
    public static Metadata.Entry m72812c(C15681b0 c15681b0) {
        int iM80440e = c15681b0.m80440e() + c15681b0.m80449n();
        int iM80449n = c15681b0.m80449n();
        int i10 = (iM80449n >> 24) & 255;
        try {
            if (i10 == 169 || i10 == 253) {
                int i11 = 16777215 & iM80449n;
                if (i11 == 6516084) {
                    CommentFrame commentFrameM72810a = m72810a(iM80449n, c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return commentFrameM72810a;
                }
                if (i11 == 7233901 || i11 == 7631467) {
                    TextInformationFrame textInformationFrameM72817h = m72817h(iM80449n, "TIT2", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h;
                }
                if (i11 == 6516589 || i11 == 7828084) {
                    TextInformationFrame textInformationFrameM72817h2 = m72817h(iM80449n, "TCOM", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h2;
                }
                if (i11 == 6578553) {
                    TextInformationFrame textInformationFrameM72817h3 = m72817h(iM80449n, "TDRC", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h3;
                }
                if (i11 == 4280916) {
                    TextInformationFrame textInformationFrameM72817h4 = m72817h(iM80449n, "TPE1", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h4;
                }
                if (i11 == 7630703) {
                    TextInformationFrame textInformationFrameM72817h5 = m72817h(iM80449n, "TSSE", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h5;
                }
                if (i11 == 6384738) {
                    TextInformationFrame textInformationFrameM72817h6 = m72817h(iM80449n, "TALB", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h6;
                }
                if (i11 == 7108978) {
                    TextInformationFrame textInformationFrameM72817h7 = m72817h(iM80449n, "USLT", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h7;
                }
                if (i11 == 6776174) {
                    TextInformationFrame textInformationFrameM72817h8 = m72817h(iM80449n, "TCON", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h8;
                }
                if (i11 == 6779504) {
                    TextInformationFrame textInformationFrameM72817h9 = m72817h(iM80449n, "TIT1", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h9;
                }
            } else {
                if (iM80449n == 1735291493) {
                    TextInformationFrame textInformationFrameM72816g = m72816g(c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72816g;
                }
                if (iM80449n == 1684632427) {
                    TextInformationFrame textInformationFrameM72813d = m72813d(iM80449n, "TPOS", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72813d;
                }
                if (iM80449n == 1953655662) {
                    TextInformationFrame textInformationFrameM72813d2 = m72813d(iM80449n, "TRCK", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72813d2;
                }
                if (iM80449n == 1953329263) {
                    Id3Frame id3FrameM72818i = m72818i(iM80449n, "TBPM", c15681b0, true, false);
                    c15681b0.m80434P(iM80440e);
                    return id3FrameM72818i;
                }
                if (iM80449n == 1668311404) {
                    Id3Frame id3FrameM72818i2 = m72818i(iM80449n, "TCMP", c15681b0, true, true);
                    c15681b0.m80434P(iM80440e);
                    return id3FrameM72818i2;
                }
                if (iM80449n == 1668249202) {
                    ApicFrame apicFrameM72811b = m72811b(c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return apicFrameM72811b;
                }
                if (iM80449n == 1631670868) {
                    TextInformationFrame textInformationFrameM72817h10 = m72817h(iM80449n, "TPE2", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h10;
                }
                if (iM80449n == 1936682605) {
                    TextInformationFrame textInformationFrameM72817h11 = m72817h(iM80449n, "TSOT", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h11;
                }
                if (iM80449n == 1936679276) {
                    TextInformationFrame textInformationFrameM72817h12 = m72817h(iM80449n, "TSO2", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h12;
                }
                if (iM80449n == 1936679282) {
                    TextInformationFrame textInformationFrameM72817h13 = m72817h(iM80449n, "TSOA", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h13;
                }
                if (iM80449n == 1936679265) {
                    TextInformationFrame textInformationFrameM72817h14 = m72817h(iM80449n, "TSOP", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h14;
                }
                if (iM80449n == 1936679791) {
                    TextInformationFrame textInformationFrameM72817h15 = m72817h(iM80449n, "TSOC", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h15;
                }
                if (iM80449n == 1920233063) {
                    Id3Frame id3FrameM72818i3 = m72818i(iM80449n, "ITUNESADVISORY", c15681b0, false, false);
                    c15681b0.m80434P(iM80440e);
                    return id3FrameM72818i3;
                }
                if (iM80449n == 1885823344) {
                    Id3Frame id3FrameM72818i4 = m72818i(iM80449n, "ITUNESGAPLESS", c15681b0, false, true);
                    c15681b0.m80434P(iM80440e);
                    return id3FrameM72818i4;
                }
                if (iM80449n == 1936683886) {
                    TextInformationFrame textInformationFrameM72817h16 = m72817h(iM80449n, "TVSHOWSORT", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h16;
                }
                if (iM80449n == 1953919848) {
                    TextInformationFrame textInformationFrameM72817h17 = m72817h(iM80449n, "TVSHOW", c15681b0);
                    c15681b0.m80434P(iM80440e);
                    return textInformationFrameM72817h17;
                }
                if (iM80449n == 757935405) {
                    Id3Frame id3FrameM72814e = m72814e(c15681b0, iM80440e);
                    c15681b0.m80434P(iM80440e);
                    return id3FrameM72814e;
                }
            }
            String strValueOf = String.valueOf(AbstractC13638a.m72715a(iM80449n));
            C15710s.m80710b("MetadataUtil", strValueOf.length() != 0 ? "Skipped unknown metadata entry: ".concat(strValueOf) : new String("Skipped unknown metadata entry: "));
            c15681b0.m80434P(iM80440e);
            return null;
        } catch (Throwable th2) {
            c15681b0.m80434P(iM80440e);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static TextInformationFrame m72813d(int i10, String str, C15681b0 c15681b0) {
        int iM80449n = c15681b0.m80449n();
        if (c15681b0.m80449n() == 1684108385 && iM80449n >= 22) {
            c15681b0.m80435Q(10);
            int iM80428J = c15681b0.m80428J();
            if (iM80428J > 0) {
                StringBuilder sb2 = new StringBuilder(11);
                sb2.append(iM80428J);
                String string = sb2.toString();
                int iM80428J2 = c15681b0.m80428J();
                if (iM80428J2 > 0) {
                    StringBuilder sb3 = new StringBuilder(string.length() + 12);
                    sb3.append(string);
                    sb3.append(WatchConstant.FAT_FS_ROOT);
                    sb3.append(iM80428J2);
                    string = sb3.toString();
                }
                return new TextInformationFrame(str, null, string);
            }
        }
        String strValueOf = String.valueOf(AbstractC13638a.m72715a(i10));
        C15710s.m80717i("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse index/count attribute: ".concat(strValueOf) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static Id3Frame m72814e(C15681b0 c15681b0, int i10) {
        String strM80460y = null;
        String strM80460y2 = null;
        int i11 = -1;
        int i12 = -1;
        while (c15681b0.m80440e() < i10) {
            int iM80440e = c15681b0.m80440e();
            int iM80449n = c15681b0.m80449n();
            int iM80449n2 = c15681b0.m80449n();
            c15681b0.m80435Q(4);
            if (iM80449n2 == 1835360622) {
                strM80460y = c15681b0.m80460y(iM80449n - 12);
            } else if (iM80449n2 == 1851878757) {
                strM80460y2 = c15681b0.m80460y(iM80449n - 12);
            } else {
                if (iM80449n2 == 1684108385) {
                    i11 = iM80440e;
                    i12 = iM80449n;
                }
                c15681b0.m80435Q(iM80449n - 12);
            }
        }
        if (strM80460y == null || strM80460y2 == null || i11 == -1) {
            return null;
        }
        c15681b0.m80434P(i11);
        c15681b0.m80435Q(16);
        return new InternalFrame(strM80460y, strM80460y2, c15681b0.m80460y(i12 - 16));
    }

    /* JADX INFO: renamed from: f */
    public static MdtaMetadataEntry m72815f(C15681b0 c15681b0, int i10, String str) {
        while (true) {
            int iM80440e = c15681b0.m80440e();
            if (iM80440e >= i10) {
                return null;
            }
            int iM80449n = c15681b0.m80449n();
            if (c15681b0.m80449n() == 1684108385) {
                int iM80449n2 = c15681b0.m80449n();
                int iM80449n3 = c15681b0.m80449n();
                int i11 = iM80449n - 16;
                byte[] bArr = new byte[i11];
                c15681b0.m80445j(bArr, 0, i11);
                return new MdtaMetadataEntry(str, bArr, iM80449n3, iM80449n2);
            }
            c15681b0.m80434P(iM80440e + iM80449n);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0011  */
    /* JADX INFO: renamed from: g */
    public static TextInformationFrame m72816g(C15681b0 c15681b0) {
        String str;
        int iM72819j = m72819j(c15681b0);
        if (iM72819j > 0) {
            String[] strArr = f76288a;
            if (iM72819j <= strArr.length) {
                str = strArr[iM72819j - 1];
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        if (str != null) {
            return new TextInformationFrame("TCON", null, str);
        }
        C15710s.m80717i("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static TextInformationFrame m72817h(int i10, String str, C15681b0 c15681b0) {
        int iM80449n = c15681b0.m80449n();
        if (c15681b0.m80449n() == 1684108385) {
            c15681b0.m80435Q(8);
            return new TextInformationFrame(str, null, c15681b0.m80460y(iM80449n - 16));
        }
        String strValueOf = String.valueOf(AbstractC13638a.m72715a(i10));
        C15710s.m80717i("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse text attribute: ".concat(strValueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static Id3Frame m72818i(int i10, String str, C15681b0 c15681b0, boolean z10, boolean z11) {
        int iM72819j = m72819j(c15681b0);
        if (z11) {
            iM72819j = Math.min(1, iM72819j);
        }
        if (iM72819j >= 0) {
            return z10 ? new TextInformationFrame(str, null, Integer.toString(iM72819j)) : new CommentFrame("und", str, Integer.toString(iM72819j));
        }
        String strValueOf = String.valueOf(AbstractC13638a.m72715a(i10));
        C15710s.m80717i("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(strValueOf) : new String("Failed to parse uint8 attribute: "));
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static int m72819j(C15681b0 c15681b0) {
        c15681b0.m80435Q(4);
        if (c15681b0.m80449n() == 1684108385) {
            c15681b0.m80435Q(8);
            return c15681b0.m80422D();
        }
        C15710s.m80717i("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public static void m72820k(int i10, C20600s c20600s, C18822o1.b bVar) {
        if (i10 == 1 && c20600s.m97145a()) {
            bVar.m91457N(c20600s.f101362a).m91458O(c20600s.f101363b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX INFO: renamed from: l */
    public static void m72821l(int i10, Metadata metadata, Metadata metadata2, C18822o1.b bVar, Metadata... metadataArr) {
        Metadata metadata3 = new Metadata(new Metadata.Entry[0]);
        if (i10 == 1) {
            if (metadata == null) {
                metadata = metadata3;
                break;
            }
        } else {
            if (i10 != 2 || metadata2 == null) {
                metadata = metadata3;
                break;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= metadata2.length()) {
                    metadata = metadata3;
                    break;
                }
                Metadata.Entry entry = metadata2.get(i11);
                if (entry instanceof MdtaMetadataEntry) {
                    MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) entry;
                    if (MdtaMetadataEntry.KEY_ANDROID_CAPTURE_FPS.equals(mdtaMetadataEntry.key)) {
                        metadata = new Metadata(mdtaMetadataEntry);
                        break;
                    }
                }
                i11++;
            }
        }
        for (Metadata metadata4 : metadataArr) {
            metadata = metadata.copyWithAppendedEntriesFrom(metadata4);
        }
        if (metadata.length() > 0) {
            bVar.m91467X(metadata);
        }
    }
}
