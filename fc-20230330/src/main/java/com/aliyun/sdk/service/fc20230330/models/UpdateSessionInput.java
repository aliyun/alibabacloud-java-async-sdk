// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.fc20230330.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link UpdateSessionInput} extends {@link TeaModel}
 *
 * <p>UpdateSessionInput</p>
 */
public class UpdateSessionInput extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("allowInternetAccess")
    private Boolean allowInternetAccess;

    @com.aliyun.core.annotation.NameInMap("autoPauseFileSystemOnly")
    private Boolean autoPauseFileSystemOnly;

    @com.aliyun.core.annotation.NameInMap("disableSessionIdReuse")
    private Boolean disableSessionIdReuse;

    @com.aliyun.core.annotation.NameInMap("enableAutoPause")
    private Boolean enableAutoPause;

    @com.aliyun.core.annotation.NameInMap("enableAutoResume")
    private Boolean enableAutoResume;

    @com.aliyun.core.annotation.NameInMap("juiceFsConfig")
    private JuiceFsConfig juiceFsConfig;

    @com.aliyun.core.annotation.NameInMap("nasConfig")
    private NASConfig nasConfig;

    @com.aliyun.core.annotation.NameInMap("network")
    private UpdateSessionNetworkConfig network;

    @com.aliyun.core.annotation.NameInMap("ossMountConfig")
    private OSSMountConfig ossMountConfig;

    @com.aliyun.core.annotation.NameInMap("pausedExpirationSeconds")
    private Long pausedExpirationSeconds;

    @com.aliyun.core.annotation.NameInMap("polarFsConfig")
    private PolarFsConfig polarFsConfig;

    @com.aliyun.core.annotation.NameInMap("sessionIdleTimeoutInSeconds")
    private Long sessionIdleTimeoutInSeconds;

    @com.aliyun.core.annotation.NameInMap("sessionTTLInSeconds")
    private Long sessionTTLInSeconds;

    @com.aliyun.core.annotation.NameInMap("snapshotExpirationSeconds")
    private Long snapshotExpirationSeconds;

    private UpdateSessionInput(Builder builder) {
        this.allowInternetAccess = builder.allowInternetAccess;
        this.autoPauseFileSystemOnly = builder.autoPauseFileSystemOnly;
        this.disableSessionIdReuse = builder.disableSessionIdReuse;
        this.enableAutoPause = builder.enableAutoPause;
        this.enableAutoResume = builder.enableAutoResume;
        this.juiceFsConfig = builder.juiceFsConfig;
        this.nasConfig = builder.nasConfig;
        this.network = builder.network;
        this.ossMountConfig = builder.ossMountConfig;
        this.pausedExpirationSeconds = builder.pausedExpirationSeconds;
        this.polarFsConfig = builder.polarFsConfig;
        this.sessionIdleTimeoutInSeconds = builder.sessionIdleTimeoutInSeconds;
        this.sessionTTLInSeconds = builder.sessionTTLInSeconds;
        this.snapshotExpirationSeconds = builder.snapshotExpirationSeconds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSessionInput create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return allowInternetAccess
     */
    public Boolean getAllowInternetAccess() {
        return this.allowInternetAccess;
    }

    /**
     * @return autoPauseFileSystemOnly
     */
    public Boolean getAutoPauseFileSystemOnly() {
        return this.autoPauseFileSystemOnly;
    }

    /**
     * @return disableSessionIdReuse
     */
    public Boolean getDisableSessionIdReuse() {
        return this.disableSessionIdReuse;
    }

    /**
     * @return enableAutoPause
     */
    public Boolean getEnableAutoPause() {
        return this.enableAutoPause;
    }

    /**
     * @return enableAutoResume
     */
    public Boolean getEnableAutoResume() {
        return this.enableAutoResume;
    }

    /**
     * @return juiceFsConfig
     */
    public JuiceFsConfig getJuiceFsConfig() {
        return this.juiceFsConfig;
    }

    /**
     * @return nasConfig
     */
    public NASConfig getNasConfig() {
        return this.nasConfig;
    }

    /**
     * @return network
     */
    public UpdateSessionNetworkConfig getNetwork() {
        return this.network;
    }

    /**
     * @return ossMountConfig
     */
    public OSSMountConfig getOssMountConfig() {
        return this.ossMountConfig;
    }

    /**
     * @return pausedExpirationSeconds
     */
    public Long getPausedExpirationSeconds() {
        return this.pausedExpirationSeconds;
    }

    /**
     * @return polarFsConfig
     */
    public PolarFsConfig getPolarFsConfig() {
        return this.polarFsConfig;
    }

    /**
     * @return sessionIdleTimeoutInSeconds
     */
    public Long getSessionIdleTimeoutInSeconds() {
        return this.sessionIdleTimeoutInSeconds;
    }

    /**
     * @return sessionTTLInSeconds
     */
    public Long getSessionTTLInSeconds() {
        return this.sessionTTLInSeconds;
    }

    /**
     * @return snapshotExpirationSeconds
     */
    public Long getSnapshotExpirationSeconds() {
        return this.snapshotExpirationSeconds;
    }

    public static final class Builder {
        private Boolean allowInternetAccess; 
        private Boolean autoPauseFileSystemOnly; 
        private Boolean disableSessionIdReuse; 
        private Boolean enableAutoPause; 
        private Boolean enableAutoResume; 
        private JuiceFsConfig juiceFsConfig; 
        private NASConfig nasConfig; 
        private UpdateSessionNetworkConfig network; 
        private OSSMountConfig ossMountConfig; 
        private Long pausedExpirationSeconds; 
        private PolarFsConfig polarFsConfig; 
        private Long sessionIdleTimeoutInSeconds; 
        private Long sessionTTLInSeconds; 
        private Long snapshotExpirationSeconds; 

        private Builder() {
        } 

        private Builder(UpdateSessionInput model) {
            this.allowInternetAccess = model.allowInternetAccess;
            this.autoPauseFileSystemOnly = model.autoPauseFileSystemOnly;
            this.disableSessionIdReuse = model.disableSessionIdReuse;
            this.enableAutoPause = model.enableAutoPause;
            this.enableAutoResume = model.enableAutoResume;
            this.juiceFsConfig = model.juiceFsConfig;
            this.nasConfig = model.nasConfig;
            this.network = model.network;
            this.ossMountConfig = model.ossMountConfig;
            this.pausedExpirationSeconds = model.pausedExpirationSeconds;
            this.polarFsConfig = model.polarFsConfig;
            this.sessionIdleTimeoutInSeconds = model.sessionIdleTimeoutInSeconds;
            this.sessionTTLInSeconds = model.sessionTTLInSeconds;
            this.snapshotExpirationSeconds = model.snapshotExpirationSeconds;
        } 

        /**
         * <p>Specifies whether to allow the session to access the Internet.</p>
         */
        public Builder allowInternetAccess(Boolean allowInternetAccess) {
            this.allowInternetAccess = allowInternetAccess;
            return this;
        }

        /**
         * <p>The auto-pause file system only.</p>
         */
        public Builder autoPauseFileSystemOnly(Boolean autoPauseFileSystemOnly) {
            this.autoPauseFileSystemOnly = autoPauseFileSystemOnly;
            return this;
        }

        /**
         * <p>Default value: false. Indicates that after a session ID expires, you can continue to send requests with the same session ID, and the system treats it as a new session and binds it to a new instance. When set to true, the session ID cannot be reused after the session expires.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder disableSessionIdReuse(Boolean disableSessionIdReuse) {
            this.disableSessionIdReuse = disableSessionIdReuse;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic session pause.</p>
         */
        public Builder enableAutoPause(Boolean enableAutoPause) {
            this.enableAutoPause = enableAutoPause;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic session resume.</p>
         */
        public Builder enableAutoResume(Boolean enableAutoResume) {
            this.enableAutoResume = enableAutoResume;
            return this;
        }

        /**
         * <p>The JuiceFS mount configuration.</p>
         */
        public Builder juiceFsConfig(JuiceFsConfig juiceFsConfig) {
            this.juiceFsConfig = juiceFsConfig;
            return this;
        }

        /**
         * <p>The session NAS mount point configuration.</p>
         */
        public Builder nasConfig(NASConfig nasConfig) {
            this.nasConfig = nasConfig;
            return this;
        }

        /**
         * <p>The session network configuration to be updated.</p>
         */
        public Builder network(UpdateSessionNetworkConfig network) {
            this.network = network;
            return this;
        }

        /**
         * <p>The session OSS mount point configuration.</p>
         */
        public Builder ossMountConfig(OSSMountConfig ossMountConfig) {
            this.ossMountConfig = ossMountConfig;
            return this;
        }

        /**
         * <p>The deep sleep retention duration in seconds. The minimum value is 600, and the upper limit is determined by the plan configuration. If not specified, the original value is retained. The update takes effect on the next successful pause. Modification is not allowed in the paused state.</p>
         * 
         * <strong>example:</strong>
         * <p>86400</p>
         */
        public Builder pausedExpirationSeconds(Long pausedExpirationSeconds) {
            this.pausedExpirationSeconds = pausedExpirationSeconds;
            return this;
        }

        /**
         * <p>The session PolarFS mount point configuration.</p>
         */
        public Builder polarFsConfig(PolarFsConfig polarFsConfig) {
            this.polarFsConfig = polarFsConfig;
            return this;
        }

        /**
         * <p>The session idle timeout.</p>
         * 
         * <strong>example:</strong>
         * <p>1800</p>
         */
        public Builder sessionIdleTimeoutInSeconds(Long sessionIdleTimeoutInSeconds) {
            this.sessionIdleTimeoutInSeconds = sessionIdleTimeoutInSeconds;
            return this;
        }

        /**
         * <p>The session lifecycle.</p>
         * 
         * <strong>example:</strong>
         * <p>21600</p>
         */
        public Builder sessionTTLInSeconds(Long sessionTTLInSeconds) {
            this.sessionTTLInSeconds = sessionTTLInSeconds;
            return this;
        }

        /**
         * <p>The retention duration for subsequently created user snapshots in seconds. The minimum value is 600, and the upper limit is determined by the plan configuration. If not specified, the original value is retained. This only affects snapshots created after the update, and the expiration time of existing snapshots remains unchanged.</p>
         * 
         * <strong>example:</strong>
         * <p>86400</p>
         */
        public Builder snapshotExpirationSeconds(Long snapshotExpirationSeconds) {
            this.snapshotExpirationSeconds = snapshotExpirationSeconds;
            return this;
        }

        public UpdateSessionInput build() {
            return new UpdateSessionInput(this);
        } 

    } 

}
