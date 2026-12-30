// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.milvus20231012.models;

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
 * {@link UpdateInstanceRequest} extends {@link RequestModel}
 *
 * <p>UpdateInstanceRequest</p>
 */
public class UpdateInstanceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("autoBackup")
    private Boolean autoBackup;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("autoPay")
    private Boolean autoPay;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("components")
    private java.util.List<Components> components;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("configuration")
    private String configuration;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ha")
    private Boolean ha;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("instanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("instanceName")
    private String instanceName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("resizePreviewId")
    private String resizePreviewId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    private UpdateInstanceRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.autoBackup = builder.autoBackup;
        this.autoPay = builder.autoPay;
        this.components = builder.components;
        this.configuration = builder.configuration;
        this.ha = builder.ha;
        this.instanceId = builder.instanceId;
        this.instanceName = builder.instanceName;
        this.resizePreviewId = builder.resizePreviewId;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return autoBackup
     */
    public Boolean getAutoBackup() {
        return this.autoBackup;
    }

    /**
     * @return autoPay
     */
    public Boolean getAutoPay() {
        return this.autoPay;
    }

    /**
     * @return components
     */
    public java.util.List<Components> getComponents() {
        return this.components;
    }

    /**
     * @return configuration
     */
    public String getConfiguration() {
        return this.configuration;
    }

    /**
     * @return ha
     */
    public Boolean getHa() {
        return this.ha;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return instanceName
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    /**
     * @return resizePreviewId
     */
    public String getResizePreviewId() {
        return this.resizePreviewId;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<UpdateInstanceRequest, Builder> {
        private String regionId; 
        private Boolean autoBackup; 
        private Boolean autoPay; 
        private java.util.List<Components> components; 
        private String configuration; 
        private Boolean ha; 
        private String instanceId; 
        private String instanceName; 
        private String resizePreviewId; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(UpdateInstanceRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.autoBackup = request.autoBackup;
            this.autoPay = request.autoPay;
            this.components = request.components;
            this.configuration = request.configuration;
            this.ha = request.ha;
            this.instanceId = request.instanceId;
            this.instanceName = request.instanceName;
            this.resizePreviewId = request.resizePreviewId;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic backup.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder autoBackup(Boolean autoBackup) {
            this.putBodyParameter("autoBackup", autoBackup);
            this.autoBackup = autoBackup;
            return this;
        }

        /**
         * <p>Specifies whether automatic payment is enabled for the order.</p>
         */
        public Builder autoPay(Boolean autoPay) {
            this.putBodyParameter("autoPay", autoPay);
            this.autoPay = autoPay;
            return this;
        }

        /**
         * <p>The component information.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;type&quot;:&quot;standalone_pro&quot;,&quot;replica&quot;:1,&quot;cuNum&quot;:8,&quot;cuType&quot;:&quot;general&quot;}]</p>
         */
        public Builder components(java.util.List<Components> components) {
            this.putBodyParameter("components", components);
            this.components = components;
            return this;
        }

        /**
         * <p>The configuration information.</p>
         * 
         * <strong>example:</strong>
         * <p>rootCoord:\n  maxDatabaseNum: 64</p>
         */
        public Builder configuration(String configuration) {
            this.putBodyParameter("configuration", configuration);
            this.configuration = configuration;
            return this;
        }

        /**
         * <p>Specifies whether to enable high availability.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder ha(Boolean ha) {
            this.putBodyParameter("ha", ha);
            this.ha = ha;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c-xxxx</p>
         */
        public Builder instanceId(String instanceId) {
            this.putBodyParameter("instanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>milvus-test</p>
         */
        public Builder instanceName(String instanceName) {
            this.putBodyParameter("instanceName", instanceName);
            this.instanceName = instanceName;
            return this;
        }

        /**
         * <p>Specify the preview ID returned by the QueryPrice operation for an automatic price query. If the configuration changes or the preview expires, you must query the price again.</p>
         * 
         * <strong>example:</strong>
         * <p>68ae2188-35ca-44a5-8a08-1caecf789d31</p>
         */
        public Builder resizePreviewId(String resizePreviewId) {
            this.putBodyParameter("resizePreviewId", resizePreviewId);
            this.resizePreviewId = resizePreviewId;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request. The value is generated by the client and must be unique across different requests. The token can contain up to 64 ASCII characters.</p>
         * 
         * <strong>example:</strong>
         * <p>7f3a2c18-6c47-4eb7-a6bb-8432a394a620</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public UpdateInstanceRequest build() {
            return new UpdateInstanceRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateInstanceRequest} extends {@link TeaModel}
     *
     * <p>UpdateInstanceRequest</p>
     */
    public static class DataDisk extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("performanceLevel")
        private String performanceLevel;

        @com.aliyun.core.annotation.NameInMap("size")
        private Integer size;

        @com.aliyun.core.annotation.NameInMap("storageClass")
        private String storageClass;

        private DataDisk(Builder builder) {
            this.enabled = builder.enabled;
            this.performanceLevel = builder.performanceLevel;
            this.size = builder.size;
            this.storageClass = builder.storageClass;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataDisk create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return performanceLevel
         */
        public String getPerformanceLevel() {
            return this.performanceLevel;
        }

        /**
         * @return size
         */
        public Integer getSize() {
            return this.size;
        }

        /**
         * @return storageClass
         */
        public String getStorageClass() {
            return this.storageClass;
        }

        public static final class Builder {
            private Boolean enabled; 
            private String performanceLevel; 
            private Integer size; 
            private String storageClass; 

            private Builder() {
            } 

            private Builder(DataDisk model) {
                this.enabled = model.enabled;
                this.performanceLevel = model.performanceLevel;
                this.size = model.size;
                this.storageClass = model.storageClass;
            } 

            /**
             * <p>Specifies whether to enable the data disk for QueryNode.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The performance level of the ESSD. Valid values: PL0, PL1, PL2, and PL3. If StorageClass is not specified, this field is used.</p>
             * 
             * <strong>example:</strong>
             * <p>PL1</p>
             */
            public Builder performanceLevel(String performanceLevel) {
                this.performanceLevel = performanceLevel;
                return this;
            }

            /**
             * <p>The size of the data disk. Unit: GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder size(Integer size) {
                this.size = size;
                return this;
            }

            /**
             * <p>The StorageClass of the data disk. Valid values: alicloud-disk-essd-pl0, alicloud-disk-essd-pl1, alicloud-disk-essd-pl2, and alicloud-disk-essd-pl3.</p>
             * 
             * <strong>example:</strong>
             * <p>alicloud-disk-essd-pl1</p>
             */
            public Builder storageClass(String storageClass) {
                this.storageClass = storageClass;
                return this;
            }

            public DataDisk build() {
                return new DataDisk(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateInstanceRequest} extends {@link TeaModel}
     *
     * <p>UpdateInstanceRequest</p>
     */
    public static class Components extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cuNum")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer cuNum;

        @com.aliyun.core.annotation.NameInMap("cuType")
        private String cuType;

        @com.aliyun.core.annotation.NameInMap("dataDisk")
        private DataDisk dataDisk;

        @com.aliyun.core.annotation.NameInMap("payType")
        private String payType;

        @com.aliyun.core.annotation.NameInMap("replica")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer replica;

        @com.aliyun.core.annotation.NameInMap("type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private Components(Builder builder) {
            this.cuNum = builder.cuNum;
            this.cuType = builder.cuType;
            this.dataDisk = builder.dataDisk;
            this.payType = builder.payType;
            this.replica = builder.replica;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Components create() {
            return builder().build();
        }

        /**
         * @return cuNum
         */
        public Integer getCuNum() {
            return this.cuNum;
        }

        /**
         * @return cuType
         */
        public String getCuType() {
            return this.cuType;
        }

        /**
         * @return dataDisk
         */
        public DataDisk getDataDisk() {
            return this.dataDisk;
        }

        /**
         * @return payType
         */
        public String getPayType() {
            return this.payType;
        }

        /**
         * @return replica
         */
        public Integer getReplica() {
            return this.replica;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Integer cuNum; 
            private String cuType; 
            private DataDisk dataDisk; 
            private String payType; 
            private Integer replica; 
            private String type; 

            private Builder() {
            } 

            private Builder(Components model) {
                this.cuNum = model.cuNum;
                this.cuType = model.cuType;
                this.dataDisk = model.dataDisk;
                this.payType = model.payType;
                this.replica = model.replica;
                this.type = model.type;
            } 

            /**
             * <p>The number of compute units (CUs).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder cuNum(Integer cuNum) {
                this.cuNum = cuNum;
                return this;
            }

            /**
             * <p>The CU type. A value of general indicates a 1:4 ratio, and a value of ram indicates a 1:8 ratio.</p>
             * 
             * <strong>example:</strong>
             * <p>general</p>
             */
            public Builder cuType(String cuType) {
                this.cuType = cuType;
                return this;
            }

            /**
             * <p>The data disk configuration for QueryNode. This parameter is supported only when type is set to query.</p>
             */
            public Builder dataDisk(DataDisk dataDisk) {
                this.dataDisk = dataDisk;
                return this;
            }

            /**
             * <p>The billing method of the component.</p>
             * 
             * <strong>example:</strong>
             * <p>postPaid</p>
             */
            public Builder payType(String payType) {
                this.payType = payType;
                return this;
            }

            /**
             * <p>The number of replicas.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder replica(Integer replica) {
                this.replica = replica;
                return this;
            }

            /**
             * <p>The component type.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>standalone</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Components build() {
                return new Components(this);
            } 

        } 

    }
}
