package com.ax.altpop;
public class AltConfig {
    private String activityClass;
    private String appName;
    private int bwLimit;
    private int delay;
    private boolean fg;
    private int icon;
    private boolean loggable;
    private android.app.Notification notification;
    private String notificationMessage;
    private boolean onBoot;
    private String publisher;
    private int timeOut;

    public AltConfig()
    {
        this.publisher = "";
        this.fg = 0;
        this.onBoot = 0;
        this.loggable = 0;
        this.bwLimit = 0;
        this.delay = 0;
        this.timeOut = 0;
        return;
    }

    public String getActivityClass()
    {
        return this.activityClass;
    }

    public String getAppName()
    {
        return this.appName;
    }

    public int getBWLimit()
    {
        return this.bwLimit;
    }

    public int getDelay()
    {
        return this.delay;
    }

    public boolean getFg()
    {
        return this.fg;
    }

    public int getIcon()
    {
        return this.icon;
    }

    public boolean getLoggable()
    {
        return this.loggable;
    }

    public android.app.Notification getNotification()
    {
        return this.notification;
    }

    public String getNotificationMessage()
    {
        return this.notificationMessage;
    }

    public boolean getOnBoot()
    {
        return this.onBoot;
    }

    public String getPublisher()
    {
        return this.publisher;
    }

    public int getTimeOut()
    {
        return this.timeOut;
    }

    public void setBWLimit(int p1, int p2)
    {
        this.bwLimit = p1;
        this.timeOut = p2;
        return;
    }

    public void setCustomNotification(android.app.Notification p1)
    {
        this.notification = p1;
        return;
    }

    public void setDelay(int p1)
    {
        this.delay = p1;
        return;
    }

    public void setFg(boolean p1)
    {
        this.fg = p1;
        return;
    }

    public void setLoggable(boolean p1)
    {
        this.loggable = p1;
        return;
    }

    public void setNotificationConfiguration(String p1, String p2, int p3, String p4)
    {
        this.notificationMessage = p2;
        this.icon = p3;
        this.activityClass = p4;
        this.appName = p1;
        return;
    }

    public void setOnBoot(boolean p1)
    {
        this.onBoot = p1;
        return;
    }

    public void setPublisher(String p2)
    {
        if ((android.text.TextUtils.isEmpty(p2)) || (p2.equalsIgnoreCase(S1.c.w))) {
            throw new IllegalArgumentException("Unsupported Publisher Name");
        } else {
            this.publisher = p2;
            return;
        }
    }
}
