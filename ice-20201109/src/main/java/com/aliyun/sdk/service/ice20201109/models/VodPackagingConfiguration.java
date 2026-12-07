// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ice20201109.models;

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
 * {@link VodPackagingConfiguration} extends {@link TeaModel}
 *
 * <p>VodPackagingConfiguration</p>
 */
public class VodPackagingConfiguration extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ConfigurationName")
    private String configurationName;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("GroupName")
    private String groupName;

    @com.aliyun.core.annotation.NameInMap("PackageConfig")
    private VodPackagingConfig packageConfig;

    @com.aliyun.core.annotation.NameInMap("Protocol")
    private String protocol;

    private VodPackagingConfiguration(Builder builder) {
        this.configurationName = builder.configurationName;
        this.createTime = builder.createTime;
        this.description = builder.description;
        this.groupName = builder.groupName;
        this.packageConfig = builder.packageConfig;
        this.protocol = builder.protocol;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static VodPackagingConfiguration create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return configurationName
     */
    public String getConfigurationName() {
        return this.configurationName;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return groupName
     */
    public String getGroupName() {
        return this.groupName;
    }

    /**
     * @return packageConfig
     */
    public VodPackagingConfig getPackageConfig() {
        return this.packageConfig;
    }

    /**
     * @return protocol
     */
    public String getProtocol() {
        return this.protocol;
    }

    public static final class Builder {
        private String configurationName; 
        private String createTime; 
        private String description; 
        private String groupName; 
        private VodPackagingConfig packageConfig; 
        private String protocol; 

        private Builder() {
        } 

        private Builder(VodPackagingConfiguration model) {
            this.configurationName = model.configurationName;
            this.createTime = model.createTime;
            this.description = model.description;
            this.groupName = model.groupName;
            this.packageConfig = model.packageConfig;
            this.protocol = model.protocol;
        } 

        /**
         * <p>The name of the packaging configuration. The name must be unique per user, can be up to 128 characters in length, and must be in the <code>[A-Za-z0-9_-]+</code> format.</p>
         * 
         * <strong>example:</strong>
         * <p>example-config</p>
         */
        public Builder configurationName(String configurationName) {
            this.configurationName = configurationName;
            return this;
        }

        /**
         * <p>The time when the configuration was created. This value is returned by the service.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-11-21T06:46:00Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The description of the packaging configuration, which specifies the protocol, segment, or business purpose.</p>
         * 
         * <strong>example:</strong>
         * <p>HLS 6-second segment course video configuration</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The name of the packaging group to which the configuration belongs. It can be up to 128 characters in length and must be in the <code>[A-Za-z0-9_-]+</code> format.</p>
         * 
         * <strong>example:</strong>
         * <p>example-group</p>
         */
        public Builder groupName(String groupName) {
            this.groupName = groupName;
            return this;
        }

        /**
         * <p>The specific packaging parameters of the <code>VodPackagingConfig</code> type.</p>
         */
        public Builder packageConfig(VodPackagingConfig packageConfig) {
            this.packageConfig = packageConfig;
            return this;
        }

        /**
         * <p>The packaging type. Valid values:</p>
         * <ul>
         * <li>HLS: HLS protocol playback format.</li>
         * <li>HLS_CMAF: CMAF playback format for the HLS protocol.</li>
         * <li>DASH: DASH protocol playback format.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>HLS</p>
         */
        public Builder protocol(String protocol) {
            this.protocol = protocol;
            return this;
        }

        public VodPackagingConfiguration build() {
            return new VodPackagingConfiguration(this);
        } 

    } 

}
