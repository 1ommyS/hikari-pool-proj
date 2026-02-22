package com.indistudia.config;

public class DbConfig {
    public String url;
    public String user;
    public String password;
    public HikariConfig hikar;

    public DbConfig(String url, String user, String password, HikariConfig hikar) {
        this.url = url;
        this.user = user;
        this.password = password;
        this.hikar = hikar;
    }

    public DbConfig() {
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public HikariConfig getHikar() {
        return hikar;
    }

    public void setHikar(HikariConfig hikar) {
        this.hikar = hikar;
    }

    public class HikariConfig {
        public String poolName;
        public Integer maximumPoolSize;
        public Integer minimumIdle;
        public Integer connectionTimeout;
        public Integer idleTimeout;
        public Integer leakDetectionThreshold;

        public HikariConfig(String poolName, Integer maximumPoolSize, Integer minimumIdle, Integer connectionTimeout, Integer idleTimeout, Integer leakDetectionThreshold) {
            this.poolName = poolName;
            this.maximumPoolSize = maximumPoolSize;
            this.minimumIdle = minimumIdle;
            this.connectionTimeout = connectionTimeout;
            this.idleTimeout = idleTimeout;
            this.leakDetectionThreshold = leakDetectionThreshold;
        }

        public HikariConfig() {
        }

        public String getPoolName() {
            return poolName;
        }

        public void setPoolName(String poolName) {
            this.poolName = poolName;
        }

        public Integer getMaximumPoolSize() {
            return maximumPoolSize;
        }

        public void setMaximumPoolSize(Integer maximumPoolSize) {
            this.maximumPoolSize = maximumPoolSize;
        }

        public Integer getMinimumIdle() {
            return minimumIdle;
        }

        public void setMinimumIdle(Integer minimumIdle) {
            this.minimumIdle = minimumIdle;
        }

        public Integer getConnectionTimeout() {
            return connectionTimeout;
        }

        public void setConnectionTimeout(Integer connectionTimeout) {
            this.connectionTimeout = connectionTimeout;
        }

        public Integer getIdleTimeout() {
            return idleTimeout;
        }

        public void setIdleTimeout(Integer idleTimeout) {
            this.idleTimeout = idleTimeout;
        }

        public Integer getLeakDetectionThreshold() {
            return leakDetectionThreshold;
        }

        public void setLeakDetectionThreshold(Integer leakDetectionThreshold) {
            this.leakDetectionThreshold = leakDetectionThreshold;
        }
    }


}
