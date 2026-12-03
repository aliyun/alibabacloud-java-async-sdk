// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_aic20230930.models;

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
 * {@link ModifyJVSInstanceRequest} extends {@link RequestModel}
 *
 * <p>ModifyJVSInstanceRequest</p>
 */
public class ModifyJVSInstanceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentVersion")
    private String agentVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApplyToAll")
    private Boolean applyToAll;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CreditConfig")
    private java.util.List<CreditConfig> creditConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DisplayConfig")
    private DisplayConfig displayConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageId")
    private String imageId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceIds")
    private java.util.List<String> instanceIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceName")
    private String instanceName;

    private ModifyJVSInstanceRequest(Builder builder) {
        super(builder);
        this.agentVersion = builder.agentVersion;
        this.applyToAll = builder.applyToAll;
        this.creditConfig = builder.creditConfig;
        this.displayConfig = builder.displayConfig;
        this.imageId = builder.imageId;
        this.instanceIds = builder.instanceIds;
        this.instanceName = builder.instanceName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyJVSInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentVersion
     */
    public String getAgentVersion() {
        return this.agentVersion;
    }

    /**
     * @return applyToAll
     */
    public Boolean getApplyToAll() {
        return this.applyToAll;
    }

    /**
     * @return creditConfig
     */
    public java.util.List<CreditConfig> getCreditConfig() {
        return this.creditConfig;
    }

    /**
     * @return displayConfig
     */
    public DisplayConfig getDisplayConfig() {
        return this.displayConfig;
    }

    /**
     * @return imageId
     */
    public String getImageId() {
        return this.imageId;
    }

    /**
     * @return instanceIds
     */
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
    }

    /**
     * @return instanceName
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    public static final class Builder extends Request.Builder<ModifyJVSInstanceRequest, Builder> {
        private String agentVersion; 
        private Boolean applyToAll; 
        private java.util.List<CreditConfig> creditConfig; 
        private DisplayConfig displayConfig; 
        private String imageId; 
        private java.util.List<String> instanceIds; 
        private String instanceName; 

        private Builder() {
            super();
        } 

        private Builder(ModifyJVSInstanceRequest request) {
            super(request);
            this.agentVersion = request.agentVersion;
            this.applyToAll = request.applyToAll;
            this.creditConfig = request.creditConfig;
            this.displayConfig = request.displayConfig;
            this.imageId = request.imageId;
            this.instanceIds = request.instanceIds;
            this.instanceName = request.instanceName;
        } 

        /**
         * <p>The target version of AI Engine, such as 2607W1. You can also set this parameter to latest to automatically resolve to the latest available version.</p>
         * 
         * <strong>example:</strong>
         * <p>latest</p>
         */
        public Builder agentVersion(String agentVersion) {
            this.putQueryParameter("AgentVersion", agentVersion);
            this.agentVersion = agentVersion;
            return this;
        }

        /**
         * <p>Specifies whether to apply the configuration to all instances.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder applyToAll(Boolean applyToAll) {
            this.putQueryParameter("ApplyToAll", applyToAll);
            this.applyToAll = applyToAll;
            return this;
        }

        /**
         * <p>The Credit limit configuration. If you submit the configuration multiple times, the subsequent configurations overwrite the previous ones.</p>
         */
        public Builder creditConfig(java.util.List<CreditConfig> creditConfig) {
            this.putQueryParameter("CreditConfig", creditConfig);
            this.creditConfig = creditConfig;
            return this;
        }

        /**
         * <p>The custom display configuration. This parameter is optional. If you do not specify this parameter, the display configuration remains unchanged. If you specify this parameter, it must contain at least one valid sub-field. Empty objects or null values are not accepted. Unspecified sub-fields retain their saved values for the node. ResolutionWidth and ResolutionHeight must be specified together. If you specify only one of them, the InvalidDisplayConfig error is returned. Valid values for Dpi range from 120 to 600. Dpi is supported only by matrix (CPS) nodes. If the target node contains an instance group (VM), specifying Dpi returns the InvalidDpi error for the entire batch. The effective time varies by node type. Modifications to an instance group (VM) take effect immediately. Modifications to a matrix (CPS) take effect after the next container creation, such as a restart or reset. This operation does not automatically restart the node.</p>
         */
        public Builder displayConfig(DisplayConfig displayConfig) {
            String displayConfigShrink = shrink(displayConfig, "DisplayConfig", "json");
            this.putQueryParameter("DisplayConfig", displayConfigShrink);
            this.displayConfig = displayConfig;
            return this;
        }

        /**
         * <p>The image ID.</p>
         * 
         * <strong>example:</strong>
         * <p>imgc-075cllfeuazh0****</p>
         */
        public Builder imageId(String imageId) {
            this.putQueryParameter("ImageId", imageId);
            this.imageId = imageId;
            return this;
        }

        /**
         * <p>The list of instance IDs.</p>
         */
        public Builder instanceIds(java.util.List<String> instanceIds) {
            this.putQueryParameter("InstanceIds", instanceIds);
            this.instanceIds = instanceIds;
            return this;
        }

        /**
         * <p>The instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>defaultInstanceName</p>
         */
        public Builder instanceName(String instanceName) {
            this.putQueryParameter("InstanceName", instanceName);
            this.instanceName = instanceName;
            return this;
        }

        @Override
        public ModifyJVSInstanceRequest build() {
            return new ModifyJVSInstanceRequest(this);
        } 

    } 

    /**
     * 
     * {@link ModifyJVSInstanceRequest} extends {@link TeaModel}
     *
     * <p>ModifyJVSInstanceRequest</p>
     */
    public static class CreditConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreditLimit")
        private Long creditLimit;

        @com.aliyun.core.annotation.NameInMap("LimitPeriod")
        private String limitPeriod;

        private CreditConfig(Builder builder) {
            this.creditLimit = builder.creditLimit;
            this.limitPeriod = builder.limitPeriod;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreditConfig create() {
            return builder().build();
        }

        /**
         * @return creditLimit
         */
        public Long getCreditLimit() {
            return this.creditLimit;
        }

        /**
         * @return limitPeriod
         */
        public String getLimitPeriod() {
            return this.limitPeriod;
        }

        public static final class Builder {
            private Long creditLimit; 
            private String limitPeriod; 

            private Builder() {
            } 

            private Builder(CreditConfig model) {
                this.creditLimit = model.creditLimit;
                this.limitPeriod = model.limitPeriod;
            } 

            /**
             * <p>The credit limit.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder creditLimit(Long creditLimit) {
                this.creditLimit = creditLimit;
                return this;
            }

            /**
             * <p>The dimension of the current credit.</p>
             * 
             * <strong>example:</strong>
             * <p>day</p>
             */
            public Builder limitPeriod(String limitPeriod) {
                this.limitPeriod = limitPeriod;
                return this;
            }

            public CreditConfig build() {
                return new CreditConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModifyJVSInstanceRequest} extends {@link TeaModel}
     *
     * <p>ModifyJVSInstanceRequest</p>
     */
    public static class DisplayConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Dpi")
        private Integer dpi;

        @com.aliyun.core.annotation.NameInMap("ResolutionHeight")
        private Integer resolutionHeight;

        @com.aliyun.core.annotation.NameInMap("ResolutionWidth")
        private Integer resolutionWidth;

        private DisplayConfig(Builder builder) {
            this.dpi = builder.dpi;
            this.resolutionHeight = builder.resolutionHeight;
            this.resolutionWidth = builder.resolutionWidth;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DisplayConfig create() {
            return builder().build();
        }

        /**
         * @return dpi
         */
        public Integer getDpi() {
            return this.dpi;
        }

        /**
         * @return resolutionHeight
         */
        public Integer getResolutionHeight() {
            return this.resolutionHeight;
        }

        /**
         * @return resolutionWidth
         */
        public Integer getResolutionWidth() {
            return this.resolutionWidth;
        }

        public static final class Builder {
            private Integer dpi; 
            private Integer resolutionHeight; 
            private Integer resolutionWidth; 

            private Builder() {
            } 

            private Builder(DisplayConfig model) {
                this.dpi = model.dpi;
                this.resolutionHeight = model.resolutionHeight;
                this.resolutionWidth = model.resolutionWidth;
            } 

            /**
             * <p>The display density in DPI. Valid values: 120 to 600. The value must be an integer. This parameter is supported only by the matrix (CPS) form. The instance group (VM) form does not support display density. If you specify this parameter for an instance group, InvalidDpi is returned for the entire batch. The display density for the instance group form is derived from the resolution. If you do not specify this parameter, the saved value of the node is retained.</p>
             * 
             * <strong>example:</strong>
             * <p>480</p>
             */
            public Builder dpi(Integer dpi) {
                this.dpi = dpi;
                return this;
            }

            /**
             * <p>The resolution height in pixels. The value must be an even number. The valid values vary by instance form: 300 to 3000 for an instance group (VM), and 480 to 2640 for a matrix (CPS). This parameter must be specified together with ResolutionWidth. If you do not specify this parameter, the saved height of the node is retained. The width and height are validated separately, and there are no restrictions on the aspect ratio or the size relationship between width and height.</p>
             * 
             * <strong>example:</strong>
             * <p>1920</p>
             */
            public Builder resolutionHeight(Integer resolutionHeight) {
                this.resolutionHeight = resolutionHeight;
                return this;
            }

            /**
             * <p>The resolution width in pixels. The value must be an even number. The valid values vary by instance form: 300 to 3000 for an instance group (VM), and 480 to 2640 for a matrix (CPS). This parameter must be specified together with ResolutionHeight. If you do not specify this parameter, the saved width of the node is retained. If the value exceeds the valid range for the corresponding form, InvalidResolution is returned. The valid range for the matrix form is determined by the server configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>1080</p>
             */
            public Builder resolutionWidth(Integer resolutionWidth) {
                this.resolutionWidth = resolutionWidth;
                return this;
            }

            public DisplayConfig build() {
                return new DisplayConfig(this);
            } 

        } 

    }
}
