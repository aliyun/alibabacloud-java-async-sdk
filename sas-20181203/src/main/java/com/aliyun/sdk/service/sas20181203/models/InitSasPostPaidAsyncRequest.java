// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link InitSasPostPaidAsyncRequest} extends {@link RequestModel}
 *
 * <p>InitSasPostPaidAsyncRequest</p>
 */
public class InitSasPostPaidAsyncRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoBind")
    private Integer autoBind;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoCloseSwitch")
    private Integer autoCloseSwitch;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Instances")
    private java.util.List<Instances> instances;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsTrial")
    private Boolean isTrial;

    private InitSasPostPaidAsyncRequest(Builder builder) {
        super(builder);
        this.autoBind = builder.autoBind;
        this.autoCloseSwitch = builder.autoCloseSwitch;
        this.instances = builder.instances;
        this.isTrial = builder.isTrial;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InitSasPostPaidAsyncRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoBind
     */
    public Integer getAutoBind() {
        return this.autoBind;
    }

    /**
     * @return autoCloseSwitch
     */
    public Integer getAutoCloseSwitch() {
        return this.autoCloseSwitch;
    }

    /**
     * @return instances
     */
    public java.util.List<Instances> getInstances() {
        return this.instances;
    }

    /**
     * @return isTrial
     */
    public Boolean getIsTrial() {
        return this.isTrial;
    }

    public static final class Builder extends Request.Builder<InitSasPostPaidAsyncRequest, Builder> {
        private Integer autoBind; 
        private Integer autoCloseSwitch; 
        private java.util.List<Instances> instances; 
        private Boolean isTrial; 

        private Builder() {
            super();
        } 

        private Builder(InitSasPostPaidAsyncRequest request) {
            super(request);
            this.autoBind = request.autoBind;
            this.autoCloseSwitch = request.autoCloseSwitch;
            this.instances = request.instances;
            this.isTrial = request.isTrial;
        } 

        /**
         * <p>The method for automatically binding protection to new assets. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Do not bind.</li>
         * <li><strong>1</strong>: Bind only for the free edition.</li>
         * <li><strong>2</strong>: Bind for both free and paid editions.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder autoBind(Integer autoBind) {
            this.putQueryParameter("AutoBind", autoBind);
            this.autoBind = autoBind;
            return this;
        }

        /**
         * <p>Specifies whether to automatically disable the service when the trial plan expires. A value of 1 indicates that the feature is enabled. A value of 0 indicates that the feature is disabled. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder autoCloseSwitch(Integer autoCloseSwitch) {
            this.putQueryParameter("AutoCloseSwitch", autoCloseSwitch);
            this.autoCloseSwitch = autoCloseSwitch;
            return this;
        }

        /**
         * <p>The list of asset instances.</p>
         */
        public Builder instances(java.util.List<Instances> instances) {
            this.putQueryParameter("Instances", instances);
            this.instances = instances;
            return this;
        }

        /**
         * <p>Specifies whether to activate the service as a trial. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Trial.</li>
         * <li><strong>false</strong>: Official activation.</li>
         * </ul>
         */
        public Builder isTrial(Boolean isTrial) {
            this.putQueryParameter("IsTrial", isTrial);
            this.isTrial = isTrial;
            return this;
        }

        @Override
        public InitSasPostPaidAsyncRequest build() {
            return new InitSasPostPaidAsyncRequest(this);
        } 

    } 

    /**
     * 
     * {@link InitSasPostPaidAsyncRequest} extends {@link TeaModel}
     *
     * <p>InitSasPostPaidAsyncRequest</p>
     */
    public static class Instances extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Cores")
        private Integer cores;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("Uuid")
        private String uuid;

        private Instances(Builder builder) {
            this.cores = builder.cores;
            this.instanceId = builder.instanceId;
            this.regionId = builder.regionId;
            this.uuid = builder.uuid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Instances create() {
            return builder().build();
        }

        /**
         * @return cores
         */
        public Integer getCores() {
            return this.cores;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return uuid
         */
        public String getUuid() {
            return this.uuid;
        }

        public static final class Builder {
            private Integer cores; 
            private String instanceId; 
            private String regionId; 
            private String uuid; 

            private Builder() {
            } 

            private Builder(Instances model) {
                this.cores = model.cores;
                this.instanceId = model.instanceId;
                this.regionId = model.regionId;
                this.uuid = model.uuid;
            } 

            /**
             * <p>The number of CPU cores of the asset.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder cores(Integer cores) {
                this.cores = cores;
                return this;
            }

            /**
             * <p>The ID of the ECS instance.</p>
             * 
             * <strong>example:</strong>
             * <p>i-bp18ifsr1tu1dx39****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The region ID of the asset instance.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The UUID of the asset instance, which is the UUID of the Server Guard agent.</p>
             * <blockquote>
             * <p>You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to retrieve this parameter.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1587bedb-fdb4-48c4-9330-****</p>
             */
            public Builder uuid(String uuid) {
                this.uuid = uuid;
                return this;
            }

            public Instances build() {
                return new Instances(this);
            } 

        } 

    }
}
