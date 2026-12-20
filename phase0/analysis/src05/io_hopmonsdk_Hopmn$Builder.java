package io.hopmonsdk;
public class Hopmn$Builder {
    private boolean bandwidthOptEnabled;
    private String bandwidthOptEndpoint;
    private String bandwidthOptKey;
    private String category;
    private long delayMillis;
    private boolean enable3proxyLogging;
    private boolean foregroundService;
    private String getEndpoint;
    private boolean imsdkActivation;
    private boolean loggable;
    private boolean mobileForeground;
    private String privacyPolicyUrl;
    private String publisher;
    private String regEndpoint;
    private String seedServersCsv;
    private String userId;

    public Hopmn$Builder()
    {
        this.category = "888";
        this.regEndpoint = "/?regcc=1&pub={publisher}&uid={uid}&cid={cid}&ver={ver}";
        this.getEndpoint = "/?get=1&cc={country}&pub={publisher}&uid={uid}&foreground={foreground}&ver={ver}";
        this.delayMillis = 300000;
        this.foregroundService = 1;
        this.imsdkActivation = 0;
        this.bandwidthOptEnabled = 0;
        this.bandwidthOptEndpoint = "https://pubs.abnetworks.io/api";
        return;
    }

    public static synthetic boolean access$000(io.hopmonsdk.Hopmn$Builder p0)
    {
        return p0.bandwidthOptEnabled;
    }

    public static synthetic boolean access$002(io.hopmonsdk.Hopmn$Builder p0, boolean p1)
    {
        p0.bandwidthOptEnabled = p1;
        return p1;
    }

    public static synthetic String access$100(io.hopmonsdk.Hopmn$Builder p0)
    {
        return p0.bandwidthOptKey;
    }

    public static synthetic long access$1000(io.hopmonsdk.Hopmn$Builder p2)
    {
        return p2.delayMillis;
    }

    public static synthetic String access$102(io.hopmonsdk.Hopmn$Builder p0, String p1)
    {
        p0.bandwidthOptKey = p1;
        return p1;
    }

    public static synthetic boolean access$1100(io.hopmonsdk.Hopmn$Builder p0)
    {
        return p0.loggable;
    }

    public static synthetic boolean access$1200(io.hopmonsdk.Hopmn$Builder p0)
    {
        return p0.foregroundService;
    }

    public static synthetic boolean access$1300(io.hopmonsdk.Hopmn$Builder p0)
    {
        return p0.mobileForeground;
    }

    public static synthetic String access$1400(io.hopmonsdk.Hopmn$Builder p0)
    {
        return p0.seedServersCsv;
    }

    public static synthetic String access$1500(io.hopmonsdk.Hopmn$Builder p0)
    {
        return p0.privacyPolicyUrl;
    }

    public static synthetic String access$200(io.hopmonsdk.Hopmn$Builder p0)
    {
        return p0.bandwidthOptEndpoint;
    }

    public static synthetic String access$202(io.hopmonsdk.Hopmn$Builder p0, String p1)
    {
        p0.bandwidthOptEndpoint = p1;
        return p1;
    }

    public static synthetic boolean access$300(io.hopmonsdk.Hopmn$Builder p0)
    {
        return p0.imsdkActivation;
    }

    public static synthetic boolean access$302(io.hopmonsdk.Hopmn$Builder p0, boolean p1)
    {
        p0.imsdkActivation = p1;
        return p1;
    }

    public static synthetic boolean access$500(io.hopmonsdk.Hopmn$Builder p0)
    {
        return p0.enable3proxyLogging;
    }

    public static synthetic String access$600(io.hopmonsdk.Hopmn$Builder p0)
    {
        return p0.category;
    }

    public static synthetic String access$700(io.hopmonsdk.Hopmn$Builder p0)
    {
        return p0.publisher;
    }

    public static synthetic String access$800(io.hopmonsdk.Hopmn$Builder p0)
    {
        return p0.regEndpoint;
    }

    public static synthetic String access$900(io.hopmonsdk.Hopmn$Builder p0)
    {
        return p0.getEndpoint;
    }

    public io.hopmonsdk.Hopmn build(android.content.Context p2)
    {
        String v0_0 = this.publisher;
        if ((v0_0 == null) || (v0_0.trim().length() == 0)) {
            throw new IllegalArgumentException("The publisher cannot be <null> or empty, you have to specify one");
        } else {
            return io.hopmonsdk.Hopmn.a(p2, this);
        }
    }

    public io.hopmonsdk.Hopmn build(android.content.Context p3, String p4, String p5, int p6)
    {
        k5.a v0_0 = this.publisher;
        if ((v0_0 == null) || (v0_0.trim().length() == 0)) {
            throw new IllegalArgumentException("The publisher cannot be <null> or empty, you have to specify one");
        } else {
            if ((p4 == null) || (p4.trim().length() == 0)) {
                throw new IllegalArgumentException("The Appname cannot be <null> or empty, you have to specify one");
            } else {
                if ((p5 == null) || (p5.trim().length() == 0)) {
                    throw new IllegalArgumentException("The message cannot be <null> or empty, you have to specify one");
                } else {
                    if (p6 == 0) {
                        throw new IllegalArgumentException("The icon cannot be <null> or empty, you have to specify one");
                    } else {
                        k5.a v0_7 = new k5.a(p3);
                        this.withForegroundService(Boolean.TRUE);
                        v0_7.set("APPNAME", p4);
                        v0_7.set("PUBLISHER_PACKAGE", p3.getPackageName());
                        v0_7.set("ICON", p6);
                        v0_7.set("MESSAGE", p5);
                        return io.hopmonsdk.Hopmn.a(p3, this);
                    }
                }
            }
        }
    }

    public io.hopmonsdk.Hopmn$Builder enable3proxyLogging()
    {
        this.enable3proxyLogging = 1;
        return this;
    }

    public io.hopmonsdk.Hopmn$Builder loggable()
    {
        this.loggable = 1;
        return this;
    }

    public io.hopmonsdk.Hopmn$Builder withBandwidthOptReporting()
    {
        this.bandwidthOptEnabled = 1;
        return this;
    }

    public io.hopmonsdk.Hopmn$Builder withBandwidthOptReporting(String p2)
    {
        this.bandwidthOptEnabled = 1;
        this.bandwidthOptKey = p2;
        return this;
    }

    public io.hopmonsdk.Hopmn$Builder withBandwidthOptReporting(String p2, String p3)
    {
        this.bandwidthOptEnabled = 1;
        this.bandwidthOptKey = p2;
        this.bandwidthOptEndpoint = p3;
        return this;
    }

    public io.hopmonsdk.Hopmn$Builder withCategory(String p1)
    {
        this.category = p1;
        return this;
    }

    public io.hopmonsdk.Hopmn$Builder withDelayInMillis(long p1)
    {
        this.delayMillis = p1;
        return this;
    }

    public io.hopmonsdk.Hopmn$Builder withForegroundService(Boolean p3)
    {
        this.foregroundService = p3.booleanValue();
        Object[] v0_2 = new Object[1];
        v0_2[0] = Boolean.toString(p3.booleanValue());
        s5.b.d("Hopmn", "withForegroundService: %s", v0_2);
        return this;
    }

    public io.hopmonsdk.Hopmn$Builder withGetEndpoint(String p1)
    {
        this.getEndpoint = p1;
        return this;
    }

    public io.hopmonsdk.Hopmn$Builder withImsdkActivation(boolean p1)
    {
        this.imsdkActivation = p1;
        return this;
    }

    public io.hopmonsdk.Hopmn$Builder withMobileForeground(Boolean p3)
    {
        this.mobileForeground = p3.booleanValue();
        Object[] v0_2 = new Object[1];
        v0_2[0] = Boolean.toString(p3.booleanValue());
        s5.b.d("Hopmn", "withMobileForeground: %s", v0_2);
        return this;
    }

    public io.hopmonsdk.Hopmn$Builder withPrivacyPolicyUrl(String p1)
    {
        this.privacyPolicyUrl = p1;
        return this;
    }

    public io.hopmonsdk.Hopmn$Builder withPublisher(String p3)
    {
        this.publisher = p3;
        Object[] v0_1 = new Object[1];
        v0_1[0] = p3;
        s5.b.d("Hopmn", "withPublisher: %s", v0_1);
        return this;
    }

    public io.hopmonsdk.Hopmn$Builder withRegEndpoint(String p1)
    {
        this.regEndpoint = p1;
        return this;
    }

    public io.hopmonsdk.Hopmn$Builder withSeedServersCsv(String p1)
    {
        this.seedServersCsv = p1;
        return this;
    }
}
