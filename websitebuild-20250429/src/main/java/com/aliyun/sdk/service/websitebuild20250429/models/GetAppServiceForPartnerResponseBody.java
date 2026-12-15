// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link GetAppServiceForPartnerResponseBody} extends {@link TeaModel}
 *
 * <p>GetAppServiceForPartnerResponseBody</p>
 */
public class GetAppServiceForPartnerResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Module")
    private Module module;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetAppServiceForPartnerResponseBody(Builder builder) {
        this.module = builder.module;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAppServiceForPartnerResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return module
     */
    public Module getModule() {
        return this.module;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Module module; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetAppServiceForPartnerResponseBody model) {
            this.module = model.module;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details of the queried original design service order, including the business ID, status, and delivery flow association.</p>
         */
        public Builder module(Module module) {
            this.module = module;
            return this;
        }

        /**
         * <p>The unique identifier of the OpenAPI request, used for log troubleshooting and debugging.</p>
         * 
         * <strong>example:</strong>
         * <p>4F795B1E-6214-4B2F-8D98-308C1CD0A6DA</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAppServiceForPartnerResponseBody build() {
            return new GetAppServiceForPartnerResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAppServiceForPartnerResponseBody} extends {@link TeaModel}
     *
     * <p>GetAppServiceForPartnerResponseBody</p>
     */
    public static class Profile extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DesignDeliveryVersion")
        private String designDeliveryVersion;

        @com.aliyun.core.annotation.NameInMap("DesignType")
        private String designType;

        @com.aliyun.core.annotation.NameInMap("ServiceSpec")
        private String serviceSpec;

        private Profile(Builder builder) {
            this.designDeliveryVersion = builder.designDeliveryVersion;
            this.designType = builder.designType;
            this.serviceSpec = builder.serviceSpec;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Profile create() {
            return builder().build();
        }

        /**
         * @return designDeliveryVersion
         */
        public String getDesignDeliveryVersion() {
            return this.designDeliveryVersion;
        }

        /**
         * @return designType
         */
        public String getDesignType() {
            return this.designType;
        }

        /**
         * @return serviceSpec
         */
        public String getServiceSpec() {
            return this.serviceSpec;
        }

        public static final class Builder {
            private String designDeliveryVersion; 
            private String designType; 
            private String serviceSpec; 

            private Builder() {
            } 

            private Builder(Profile model) {
                this.designDeliveryVersion = model.designDeliveryVersion;
                this.designType = model.designType;
                this.serviceSpec = model.serviceSpec;
            } 

            /**
             * <p>The design delivery version recorded when this design service was purchased, which allows partners to identify the delivery rules for the order.</p>
             * 
             * <strong>example:</strong>
             * <p>V2.0</p>
             */
            public Builder designDeliveryVersion(String designDeliveryVersion) {
                this.designDeliveryVersion = designDeliveryVersion;
                return this;
            }

            /**
             * <p>The design type code recorded in the original service order.</p>
             * 
             * <strong>example:</strong>
             * <p>home</p>
             */
            public Builder designType(String designType) {
                this.designType = designType;
                return this;
            }

            /**
             * <p>The service specification code recorded in the original service order.</p>
             * 
             * <strong>example:</strong>
             * <p>basic</p>
             */
            public Builder serviceSpec(String serviceSpec) {
                this.serviceSpec = serviceSpec;
                return this;
            }

            public Profile build() {
                return new Profile(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAppServiceForPartnerResponseBody} extends {@link TeaModel}
     *
     * <p>GetAppServiceForPartnerResponseBody</p>
     */
    public static class Module extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizId")
        private String bizId;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private String endTime;

        @com.aliyun.core.annotation.NameInMap("EspBizId")
        private String espBizId;

        @com.aliyun.core.annotation.NameInMap("InstanceBizId")
        private String instanceBizId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Profile")
        private Profile profile;

        @com.aliyun.core.annotation.NameInMap("Slug")
        private String slug;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private String startTime;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private Module(Builder builder) {
            this.bizId = builder.bizId;
            this.endTime = builder.endTime;
            this.espBizId = builder.espBizId;
            this.instanceBizId = builder.instanceBizId;
            this.name = builder.name;
            this.profile = builder.profile;
            this.slug = builder.slug;
            this.startTime = builder.startTime;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Module create() {
            return builder().build();
        }

        /**
         * @return bizId
         */
        public String getBizId() {
            return this.bizId;
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        /**
         * @return espBizId
         */
        public String getEspBizId() {
            return this.espBizId;
        }

        /**
         * @return instanceBizId
         */
        public String getInstanceBizId() {
            return this.instanceBizId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return profile
         */
        public Profile getProfile() {
            return this.profile;
        }

        /**
         * @return slug
         */
        public String getSlug() {
            return this.slug;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String bizId; 
            private String endTime; 
            private String espBizId; 
            private String instanceBizId; 
            private String name; 
            private Profile profile; 
            private String slug; 
            private String startTime; 
            private String status; 

            private Builder() {
            } 

            private Builder(Module model) {
                this.bizId = model.bizId;
                this.endTime = model.endTime;
                this.espBizId = model.espBizId;
                this.instanceBizId = model.instanceBizId;
                this.name = model.name;
                this.profile = model.profile;
                this.slug = model.slug;
                this.startTime = model.startTime;
                this.status = model.status;
            } 

            /**
             * <p>The ID of the original design service order generated by Wanxiaozhi.</p>
             * 
             * <strong>example:</strong>
             * <p>WD20261218000000000001</p>
             */
            public Builder bizId(String bizId) {
                this.bizId = bizId;
                return this;
            }

            /**
             * <p>The expiration time of the original design service order. The format is yyyy-MM-dd HH:mm:ss. The string does not contain a time zone offset.</p>
             * 
             * <strong>example:</strong>
             * <p>2027-01-18 09:00:00</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The ESP service production business ID of the original design service.</p>
             * 
             * <strong>example:</strong>
             * <p>P20261218000000000001</p>
             */
            public Builder espBizId(String espBizId) {
                this.espBizId = espBizId;
                return this;
            }

            /**
             * <p>The ID of the website instance bound to the original design service order.</p>
             * 
             * <strong>example:</strong>
             * <p>WS20261218000000000001</p>
             */
            public Builder instanceBizId(String instanceBizId) {
                this.instanceBizId = instanceBizId;
                return this;
            }

            /**
             * <p>The service name recorded in the original service order.</p>
             * 
             * <strong>example:</strong>
             * <p>Website design service</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The design type, specifications, and delivery version written to the original service order when the order was placed.</p>
             */
            public Builder profile(Profile profile) {
                this.profile = profile;
                return this;
            }

            /**
             * <p>The ID of the delivery flow saved by Wanxiaozhi. This value may be empty if the synchronization is not completed.</p>
             * 
             * <strong>example:</strong>
             * <p>flow-design-7291</p>
             */
            public Builder slug(String slug) {
                this.slug = slug;
                return this;
            }

            /**
             * <p>The effective period of the original design service order. The format is yyyy-MM-dd HH:mm:ss. The character string does not contain a time zone offset.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 09:00:00</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The status of the original design service order. Valid values:</p>
             * <ul>
             * <li>in_service: The service is in progress.</li>
             * <li>finished: The service is completed.</li>
             * <li>expired: The service has expired.</li>
             * <li>released: The service is released.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>in_service</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Module build() {
                return new Module(this);
            } 

        } 

    }
}
