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
 * {@link CreateSessionInput} extends {@link TeaModel}
 *
 * <p>CreateSessionInput</p>
 */
public class CreateSessionInput extends TeaModel {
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
    private CreateSessionNetworkConfig network;

    @com.aliyun.core.annotation.NameInMap("ossMountConfig")
    private OSSMountConfig ossMountConfig;

    @com.aliyun.core.annotation.NameInMap("pausedExpirationSeconds")
    private Long pausedExpirationSeconds;

    @com.aliyun.core.annotation.NameInMap("polarFsConfig")
    private PolarFsConfig polarFsConfig;

    @com.aliyun.core.annotation.NameInMap("sessionId")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String sessionId;

    @com.aliyun.core.annotation.NameInMap("sessionIdleTimeoutInSeconds")
    private Long sessionIdleTimeoutInSeconds;

    @com.aliyun.core.annotation.NameInMap("sessionTTLInSeconds")
    private Long sessionTTLInSeconds;

    @com.aliyun.core.annotation.NameInMap("snapshotExpirationSeconds")
    private Long snapshotExpirationSeconds;

    @com.aliyun.core.annotation.NameInMap("snapshotId")
    private String snapshotId;

    private CreateSessionInput(Builder builder) {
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
        this.sessionId = builder.sessionId;
        this.sessionIdleTimeoutInSeconds = builder.sessionIdleTimeoutInSeconds;
        this.sessionTTLInSeconds = builder.sessionTTLInSeconds;
        this.snapshotExpirationSeconds = builder.snapshotExpirationSeconds;
        this.snapshotId = builder.snapshotId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSessionInput create() {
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
    public CreateSessionNetworkConfig getNetwork() {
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
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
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

    /**
     * @return snapshotId
     */
    public String getSnapshotId() {
        return this.snapshotId;
    }

    public static final class Builder {
        private Boolean allowInternetAccess; 
        private Boolean autoPauseFileSystemOnly; 
        private Boolean disableSessionIdReuse; 
        private Boolean enableAutoPause; 
        private Boolean enableAutoResume; 
        private JuiceFsConfig juiceFsConfig; 
        private NASConfig nasConfig; 
        private CreateSessionNetworkConfig network; 
        private OSSMountConfig ossMountConfig; 
        private Long pausedExpirationSeconds; 
        private PolarFsConfig polarFsConfig; 
        private String sessionId; 
        private Long sessionIdleTimeoutInSeconds; 
        private Long sessionTTLInSeconds; 
        private Long snapshotExpirationSeconds; 
        private String snapshotId; 

        private Builder() {
        } 

        private Builder(CreateSessionInput model) {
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
            this.sessionId = model.sessionId;
            this.sessionIdleTimeoutInSeconds = model.sessionIdleTimeoutInSeconds;
            this.sessionTTLInSeconds = model.sessionTTLInSeconds;
            this.snapshotExpirationSeconds = model.snapshotExpirationSeconds;
            this.snapshotId = model.snapshotId;
        } 

        /**
         * <p>Specifies whether to allow the session to access the Internet.</p>
         */
        public Builder allowInternetAccess(Boolean allowInternetAccess) {
            this.allowInternetAccess = allowInternetAccess;
            return this;
        }

        /**
         * <p>Specifies whether to save only the file system during auto-pause.</p>
         */
        public Builder autoPauseFileSystemOnly(Boolean autoPauseFileSystemOnly) {
            this.autoPauseFileSystemOnly = autoPauseFileSystemOnly;
            return this;
        }

        /**
         * <p>Specifies whether to disable session ID reuse. Default value: false. A value of false indicates that after a session expires, you can continue to send requests with the same session ID. The system treats the request as a new session and binds it to a new instance. A value of true indicates that the session ID cannot be reused after the session expires.</p>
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
         * <p>The NAS configuration. If configured, the instance associated with the session can access the specified NAS resources.</p>
         */
        public Builder nasConfig(NASConfig nasConfig) {
            this.nasConfig = nasConfig;
            return this;
        }

        /**
         * <p>The network configuration used when creating the session.</p>
         */
        public Builder network(CreateSessionNetworkConfig network) {
            this.network = network;
            return this;
        }

        /**
         * <p>The OSS configuration. If configured, the instance associated with the session can access the specified OSS resources.</p>
         */
        public Builder ossMountConfig(OSSMountConfig ossMountConfig) {
            this.ossMountConfig = ossMountConfig;
            return this;
        }

        /**
         * <p>The deep hibernation retention period, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>86400</p>
         */
        public Builder pausedExpirationSeconds(Long pausedExpirationSeconds) {
            this.pausedExpirationSeconds = pausedExpirationSeconds;
            return this;
        }

        /**
         * <p>The PolarFS configuration. If configured, the instance associated with the session can access the specified PolarFS resources.</p>
         */
        public Builder polarFsConfig(PolarFsConfig polarFsConfig) {
            this.polarFsConfig = polarFsConfig;
            return this;
        }

        /**
         * <p>The custom session ID. If you do not specify this parameter, the server generates a session ID. If you specify this parameter, the specified value is used as the session ID. This parameter applies only to the HEADER_FIELD affinity mode. Format requirements: The length is limited to 0 to 64 characters. The first character must be <strong>a-zA-Z0-9_</strong>, and subsequent characters can be <strong>a-zA-Z0-9_-</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>custom-test-session-id</p>
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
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
         * <p>The session TTL.</p>
         * 
         * <strong>example:</strong>
         * <p>21600</p>
         */
        public Builder sessionTTLInSeconds(Long sessionTTLInSeconds) {
            this.sessionTTLInSeconds = sessionTTLInSeconds;
            return this;
        }

        /**
         * <p>The user snapshot retention period, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>604800</p>
         */
        public Builder snapshotExpirationSeconds(Long snapshotExpirationSeconds) {
            this.snapshotExpirationSeconds = snapshotExpirationSeconds;
            return this;
        }

        /**
         * <p>The snapshot ID, which is generated by the server as a standard UUID string.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        public Builder snapshotId(String snapshotId) {
            this.snapshotId = snapshotId;
            return this;
        }

        public CreateSessionInput build() {
            return new CreateSessionInput(this);
        } 

    } 

}
