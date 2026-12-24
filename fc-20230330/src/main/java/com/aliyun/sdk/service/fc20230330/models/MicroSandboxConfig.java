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
 * {@link MicroSandboxConfig} extends {@link TeaModel}
 *
 * <p>MicroSandboxConfig</p>
 */
public class MicroSandboxConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("acrInstanceId")
    private String acrInstanceId;

    @com.aliyun.core.annotation.NameInMap("image")
    private String image;

    @com.aliyun.core.annotation.NameInMap("osType")
    private String osType;

    @com.aliyun.core.annotation.NameInMap("readyCommand")
    private String readyCommand;

    @com.aliyun.core.annotation.NameInMap("registryConfig")
    private RegistryConfig registryConfig;

    @com.aliyun.core.annotation.NameInMap("startCommand")
    private String startCommand;

    @com.aliyun.core.annotation.NameInMap("steps")
    private java.util.List<Step> steps;

    private MicroSandboxConfig(Builder builder) {
        this.acrInstanceId = builder.acrInstanceId;
        this.image = builder.image;
        this.osType = builder.osType;
        this.readyCommand = builder.readyCommand;
        this.registryConfig = builder.registryConfig;
        this.startCommand = builder.startCommand;
        this.steps = builder.steps;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MicroSandboxConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return acrInstanceId
     */
    public String getAcrInstanceId() {
        return this.acrInstanceId;
    }

    /**
     * @return image
     */
    public String getImage() {
        return this.image;
    }

    /**
     * @return osType
     */
    public String getOsType() {
        return this.osType;
    }

    /**
     * @return readyCommand
     */
    public String getReadyCommand() {
        return this.readyCommand;
    }

    /**
     * @return registryConfig
     */
    public RegistryConfig getRegistryConfig() {
        return this.registryConfig;
    }

    /**
     * @return startCommand
     */
    public String getStartCommand() {
        return this.startCommand;
    }

    /**
     * @return steps
     */
    public java.util.List<Step> getSteps() {
        return this.steps;
    }

    public static final class Builder {
        private String acrInstanceId; 
        private String image; 
        private String osType; 
        private String readyCommand; 
        private RegistryConfig registryConfig; 
        private String startCommand; 
        private java.util.List<Step> steps; 

        private Builder() {
        } 

        private Builder(MicroSandboxConfig model) {
            this.acrInstanceId = model.acrInstanceId;
            this.image = model.image;
            this.osType = model.osType;
            this.readyCommand = model.readyCommand;
            this.registryConfig = model.registryConfig;
            this.startCommand = model.startCommand;
            this.steps = model.steps;
        } 

        /**
         * <p>The ID of the ACR Enterprise Edition image repository instance. It is used in pair with the MicroSandbox image. This parameter is optional. If it is not provided, the server resolves it on demand.</p>
         * 
         * <strong>example:</strong>
         * <p>cri-xxxxxxxxxx</p>
         */
        public Builder acrInstanceId(String acrInstanceId) {
            this.acrInstanceId = acrInstanceId;
            return this;
        }

        /**
         * <p>The image address.</p>
         * 
         * <strong>example:</strong>
         * <p>fc-e2b-registry.cn-hangzhou.cr.aliyuncs.com/runtime/base:v0.0.53</p>
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * <p>The operating system type.</p>
         * 
         * <strong>example:</strong>
         * <p>linux-amd64</p>
         */
        public Builder osType(String osType) {
            this.osType = osType;
            return this;
        }

        /**
         * <p>The ready command.</p>
         * 
         * <strong>example:</strong>
         * <p>curl -fs <a href="http://127.0.0.1:8080/health">http://127.0.0.1:8080/health</a></p>
         */
        public Builder readyCommand(String readyCommand) {
            this.readyCommand = readyCommand;
            return this;
        }

        /**
         * <p>The image repository configuration.</p>
         */
        public Builder registryConfig(RegistryConfig registryConfig) {
            this.registryConfig = registryConfig;
            return this;
        }

        /**
         * <p>The start command.</p>
         * 
         * <strong>example:</strong>
         * <p>/usr/local/bin/start-service</p>
         */
        public Builder startCommand(String startCommand) {
            this.startCommand = startCommand;
            return this;
        }

        /**
         * <p>The build steps.</p>
         */
        public Builder steps(java.util.List<Step> steps) {
            this.steps = steps;
            return this;
        }

        public MicroSandboxConfig build() {
            return new MicroSandboxConfig(this);
        } 

    } 

}
