package flix.com.vision.models;
public class VideoSource implements android.os.Parcelable, java.lang.Comparable {
    public static final android.os.Parcelable$Creator CREATOR;
    public boolean clicked;
    public boolean external_link;
    public String filename;
    public java.util.Map headers;
    public boolean isAllDebrid;
    public boolean isChecked;
    public boolean isFvDirectStream;
    public boolean isHindi;
    public boolean isHindiDirect;
    public boolean isOffCloud;
    public boolean isPremiumSupported;
    public boolean isPremiumize;
    public boolean isRealDebrid;
    public boolean isSplitted;
    public boolean isStremioAddon;
    public boolean isTorbox;
    public boolean isTorrentMagnet;
    public boolean is_embed;
    public boolean is_stream_link_set;
    public String label;
    public String language;
    public String mimeType;
    public boolean move_clock_right;
    public String originalFileName;
    public int quality;
    public boolean rd_checked;
    public String referer;
    public boolean requireMXPlayer;
    public boolean requireVLC;
    public String sizeStr;
    public String source;
    public String streamUrl;
    public boolean streamable;
    public String type;

    static VideoSource()
    {
        flix.com.vision.models.VideoSource.CREATOR = new flix.com.vision.models.VideoSource$1();
        return;
    }

    public VideoSource()
    {
        this.headers = new java.util.HashMap();
        this.quality = 0;
        this.isHindi = 0;
        this.isRealDebrid = 0;
        this.isPremiumize = 0;
        this.isStremioAddon = 0;
        this.isAllDebrid = 0;
        this.isChecked = 0;
        this.is_stream_link_set = 0;
        this.isSplitted = 0;
        this.external_link = 0;
        this.move_clock_right = 0;
        return;
    }

    private VideoSource(android.os.Parcel p3)
    {
        this.headers = new java.util.HashMap();
        String v0_2 = 0;
        this.quality = 0;
        this.isHindi = 0;
        this.isRealDebrid = 0;
        this.isPremiumize = 0;
        this.isStremioAddon = 0;
        this.isAllDebrid = 0;
        this.isChecked = 0;
        this.is_stream_link_set = 0;
        this.isSplitted = 0;
        this.external_link = 0;
        this.move_clock_right = 0;
        this.label = p3.readString();
        this.streamUrl = p3.readString();
        if (p3.readByte() != 0) {
            v0_2 = 1;
        }
        this.streamable = v0_2;
        this.source = p3.readString();
        this.sizeStr = p3.readString();
        return;
    }

    public synthetic VideoSource(android.os.Parcel p1, flix.com.vision.models.VideoSource$1 p2)
    {
        this(p1);
        return;
    }

    public boolean canRealDebrid()
    {
        int v1 = 1;
        if ((!this.isStreamango()) && ((!this.isOpenload()) && ((!this.isRapiVideo()) && (!this.isTheVideo())))) {
            v1 = 0;
        }
        return ((this.streamable ^ 1) & v1);
    }

    public int compareTo(Object p18)
    {
        int v2_0 = flix.com.vision.activities.LinksActivity.getStreamScore(this);
        int v3_0 = flix.com.vision.activities.LinksActivity.getStreamScore(((flix.com.vision.models.VideoSource) p18));
        if (v2_0 == v3_0) {
            int v2_1 = this.quality;
            int v3_1 = ((flix.com.vision.models.VideoSource) p18).quality;
            boolean v4_0 = this.label;
            if (v4_0) {
                boolean v4_1 = v4_0.toLowerCase();
                if ((!v4_1.contains("4k")) && (!v4_1.contains("2160"))) {
                    if (!v4_1.contains("1080")) {
                        if (!v4_1.contains("720")) {
                            if (!v4_1.contains("480")) {
                                if (v4_1.contains("360")) {
                                    v2_1 = 360;
                                }
                            } else {
                                v2_1 = 480;
                            }
                        } else {
                            v2_1 = 720;
                        }
                    } else {
                        v2_1 = 1080;
                    }
                } else {
                    v2_1 = 4000;
                }
            }
            boolean v1_2 = ((flix.com.vision.models.VideoSource) p18).label;
            if (v1_2) {
                boolean v1_3 = v1_2.toLowerCase();
                if ((!v1_3.contains("4k")) && (!v1_3.contains("2160"))) {
                    if (!v1_3.contains("1080")) {
                        if (!v1_3.contains("720")) {
                            if (!v1_3.contains("480")) {
                                if (v1_3.contains("360")) {
                                    v3_1 = 360;
                                }
                            } else {
                                v3_1 = 480;
                            }
                        } else {
                            v3_1 = 720;
                        }
                    } else {
                        v3_1 = 1080;
                    }
                } else {
                    v3_1 = 4000;
                }
            }
            return Integer.compare(v3_1, v2_1);
        } else {
            return Integer.compare(v3_0, v2_0);
        }
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p2)
    {
        if (p2 != 0) {
            String v0 = this.streamUrl;
            if ((v0 != null) && (v0.equals(((flix.com.vision.models.VideoSource) p2).streamUrl))) {
                return 1;
            }
        }
        return 0;
    }

    public boolean hasMultiRes()
    {
        int v0_0 = this.label;
        if ((v0_0 == 0) || (!v0_0.toLowerCase().contains("2embed"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasMultiSubtitles()
    {
        int v0_0 = this.streamUrl;
        if ((v0_0 == 0) || (!v0_0.contains("2embed"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasSubtitles()
    {
        int v0_0 = this.label;
        if ((v0_0 == 0) || (!v0_0.toLowerCase().contains("dood"))) {
            int v0_9 = this.label;
            if ((v0_9 == 0) || (!v0_9.toLowerCase().contains("sbembed"))) {
                int v0_3 = this.label;
                if ((v0_3 == 0) || (!v0_3.toLowerCase().contains("vidnext"))) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public boolean isDebrid()
    {
        if ((!this.isRealDebrid) && ((!this.isPremiumize) && (!this.isAllDebrid))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isDoodlink()
    {
        boolean v0_0 = this.streamUrl;
        if ((!v0_0) || ((!v0_0.contains("d0000d")) && ((!this.streamUrl.contains("d0o0d")) && ((!this.streamUrl.contains("dood")) && ((!this.streamUrl.contains("dooo")) && ((!this.streamUrl.contains("dsvplay")) && ((!this.streamUrl.contains("ds2video")) && (!this.streamUrl.contains("myvidplay"))))))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isFileMoonlink()
    {
        int v0_0 = this.streamUrl;
        if ((v0_0 == 0) || (!v0_0.contains("filemoon"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isOpenload()
    {
        int v0_0 = this.streamUrl;
        if (((v0_0 == 0) || ((!v0_0.contains("openload")) && (!this.streamUrl.contains("oload.")))) || (this.streamUrl.contains("stream"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isRapiVideo()
    {
        int v0_0 = this.streamUrl;
        if ((v0_0 == 0) || ((!v0_0.contains("rapidvideo")) && (!this.streamUrl.contains("bitporno")))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isSplitable()
    {
        if ((this.streamUrl == null) || (!this.isHindiDirect)) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isStreamango()
    {
        int v0_0 = this.streamUrl;
        if ((v0_0 == 0) || (!v0_0.contains("streamango"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isTheVideo()
    {
        if (this.streamUrl != null) {
            int v0_3 = this.label;
            if ((v0_3 != 0) && (v0_3.toLowerCase().contains("thevideo"))) {
                return 1;
            }
        }
        return 0;
    }

    public String toString()
    {
        return this.label;
    }

    public boolean topLink()
    {
        int v0 = 0;
        try {
            if ((!this.streamable) && ((!this.isRealDebrid) && ((!this.hasSubtitles()) && (!this.hasMultiSubtitles())))) {
                boolean v1_1 = this.streamUrl;
                if (((!v1_1) || (!v1_1.toLowerCase().contains("flixvision"))) && (!this.isHindi)) {
                    boolean v1_5 = this.label;
                    if ((!v1_5) || (!v1_5.toUpperCase().contains("FILESTREAM"))) {
                        return 0;
                    }
                }
            }
        } catch (Exception) {
            return v0;
        }
        v0 = 1;
        return v0;
    }

    public boolean unavailable()
    {
        if (this.label != null) {
            if ((!this.isOpenload()) && ((!this.label.toLowerCase().contains("hydrax")) && ((!this.label.toLowerCase().contains("hqq")) && ((!this.label.toLowerCase().contains("supervideo")) && ((!this.label.toLowerCase().contains("2embed")) && (!this.label.toLowerCase().contains("unlimitedfiles"))))))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return this.isOpenload();
        }
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        p1.writeString(this.label);
        p1.writeString(this.streamUrl);
        p1.writeByte(((byte) this.streamable));
        p1.writeString(this.source);
        p1.writeString(this.sizeStr);
        return;
    }
}
