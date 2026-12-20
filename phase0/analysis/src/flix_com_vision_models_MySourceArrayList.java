package flix.com.vision.models;
public class MySourceArrayList extends java.util.ArrayList {
    public int addon_link_count;
    U4.h listener;
    public int premium_link_count;
    String streams;

    public MySourceArrayList(U4.h p2)
    {
        this.premium_link_count = 0;
        this.addon_link_count = 0;
        this.streams = "";
        this.listener = p2;
        return;
    }

    public declared_synchronized void add(int p4, flix.com.vision.models.VideoSource p5)
    {
        if (p5 != null) {
            if (p5.label == null) {
                p5.label = "";
            }
            String v1_12 = new StringBuilder();
            v1_12.append(this.streams);
            v1_12.append(" | ");
            v1_12.append(p5.streamUrl);
            this.streams = v1_12.toString();
            if ((p5.hasMultiSubtitles()) || (!this.contains(p5))) {
                String v1_4 = p5.streamUrl;
                if ((v1_4 != null) && (v1_4.startsWith("//"))) {
                    String v1_7 = new StringBuilder("http:");
                    v1_7.append(p5.streamUrl);
                    p5.streamUrl = v1_7.toString();
                }
                if (p5.label.toUpperCase().contains("BITPORNO")) {
                    p5.label = p5.label.replace("BITPORNO", "RAPIDVIDEO");
                }
                if (!p5.unavailable()) {
                    super.add(p4, p5);
                    if ((p5.isPremiumize) || ((p5.isRealDebrid) || (p5.isAllDebrid))) {
                        this.premium_link_count = (this.premium_link_count + 1);
                    }
                    if (p5.isStremioAddon) {
                        this.addon_link_count = (this.addon_link_count + 1);
                    }
                    U4.h v4_9 = this.listener;
                    if (v4_9 != null) {
                        v4_9.onAdded();
                    }
                    java.util.Collections.sort(this);
                    return;
                } else {
                    return;
                }
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public bridge synthetic void add(int p1, Object p2)
    {
        this.add(p1, ((flix.com.vision.models.VideoSource) p2));
        return;
    }

    public declared_synchronized boolean add(flix.com.vision.models.VideoSource p5)
    {
        if (p5 != 0) {
            if (p5.label == null) {
                p5.label = "";
            }
            if (p5.streamable) {
                int v2_0 = new StringBuilder();
                v2_0.append(this.streams);
                v2_0.append(" | ");
                v2_0.append(p5.streamUrl);
                this.streams = v2_0.toString();
            }
            if ((p5.hasMultiSubtitles()) || (!this.contains(p5))) {
                int v2_4 = p5.streamUrl;
                if ((v2_4 != 0) && (v2_4.startsWith("//"))) {
                    int v2_8 = new StringBuilder("http:");
                    v2_8.append(p5.streamUrl);
                    p5.streamUrl = v2_8.toString();
                }
                if (p5.label.toUpperCase().contains("BITPORNO")) {
                    p5.label = p5.label.replace("BITPORNO", "RAPIDVIDEO");
                }
                if (!p5.unavailable()) {
                    if (!p5.topLink()) {
                        super.add(p5);
                        if ((p5.isPremiumize) || ((p5.isRealDebrid) || (p5.isAllDebrid))) {
                            this.premium_link_count = (this.premium_link_count + 1);
                        }
                        if (p5.isStremioAddon) {
                            this.addon_link_count = (this.addon_link_count + 1);
                        }
                    } else {
                        this.add(0, p5);
                    }
                    int v5_4 = this.listener;
                    if (v5_4 != 0) {
                        v5_4.onAdded();
                    }
                    java.util.Collections.sort(this);
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public bridge synthetic boolean add(Object p1)
    {
        return this.add(((flix.com.vision.models.VideoSource) p1));
    }

    public boolean addAll(java.util.Collection p3)
    {
        int v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            flix.com.vision.models.VideoSource v0_2 = ((flix.com.vision.models.VideoSource) v3_1.next());
            if (!v0_2.topLink()) {
                this.add(v0_2);
            } else {
                this.add(0, v0_2);
            }
        }
        return 1;
    }
}
