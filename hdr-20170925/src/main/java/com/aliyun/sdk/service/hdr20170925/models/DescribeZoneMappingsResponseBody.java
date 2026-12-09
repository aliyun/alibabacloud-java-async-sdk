// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DescribeZoneMappingsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeZoneMappingsResponseBody</p>
 */
public class DescribeZoneMappingsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("ZoneMappings")
    private ZoneMappings zoneMappings;

    private DescribeZoneMappingsResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.zoneMappings = builder.zoneMappings;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeZoneMappingsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return zoneMappings
     */
    public ZoneMappings getZoneMappings() {
        return this.zoneMappings;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private String requestId; 
        private Boolean success; 
        private ZoneMappings zoneMappings; 

        private Builder() {
        } 

        private Builder(DescribeZoneMappingsResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
            this.zoneMappings = model.zoneMappings;
        } 

        /**
         * <p>The return code. The value is 200 for a successful call, or a numeric string corresponding to the error code for a failed call.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The return message. The value is successful for a successful call, or the error description for a failed call.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID. The ID is generated and passed through by the POP gateway for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call is successful. If the value is false, the gateway maps the response to an API error based on the Code and Message values.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The zone mappings.</p>
         */
        public Builder zoneMappings(ZoneMappings zoneMappings) {
            this.zoneMappings = zoneMappings;
            return this;
        }

        public DescribeZoneMappingsResponseBody build() {
            return new DescribeZoneMappingsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeZoneMappingsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeZoneMappingsResponseBody</p>
     */
    public static class ZoneMapping extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("PrimaryInfrastructureId")
        private String primaryInfrastructureId;

        @com.aliyun.core.annotation.NameInMap("PrimaryRegionId")
        private String primaryRegionId;

        @com.aliyun.core.annotation.NameInMap("PrimaryZoneId")
        private String primaryZoneId;

        @com.aliyun.core.annotation.NameInMap("PrimaryZoneName")
        private String primaryZoneName;

        @com.aliyun.core.annotation.NameInMap("SecondaryInfrastructureId")
        private String secondaryInfrastructureId;

        @com.aliyun.core.annotation.NameInMap("SecondaryRegionId")
        private String secondaryRegionId;

        @com.aliyun.core.annotation.NameInMap("SecondaryZoneId")
        private String secondaryZoneId;

        @com.aliyun.core.annotation.NameInMap("SecondaryZoneName")
        private String secondaryZoneName;

        @com.aliyun.core.annotation.NameInMap("SitePairId")
        private String sitePairId;

        @com.aliyun.core.annotation.NameInMap("WillCreate")
        private Boolean willCreate;

        @com.aliyun.core.annotation.NameInMap("ZoneMappingId")
        private String zoneMappingId;

        private ZoneMapping(Builder builder) {
            this.createTime = builder.createTime;
            this.primaryInfrastructureId = builder.primaryInfrastructureId;
            this.primaryRegionId = builder.primaryRegionId;
            this.primaryZoneId = builder.primaryZoneId;
            this.primaryZoneName = builder.primaryZoneName;
            this.secondaryInfrastructureId = builder.secondaryInfrastructureId;
            this.secondaryRegionId = builder.secondaryRegionId;
            this.secondaryZoneId = builder.secondaryZoneId;
            this.secondaryZoneName = builder.secondaryZoneName;
            this.sitePairId = builder.sitePairId;
            this.willCreate = builder.willCreate;
            this.zoneMappingId = builder.zoneMappingId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ZoneMapping create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return primaryInfrastructureId
         */
        public String getPrimaryInfrastructureId() {
            return this.primaryInfrastructureId;
        }

        /**
         * @return primaryRegionId
         */
        public String getPrimaryRegionId() {
            return this.primaryRegionId;
        }

        /**
         * @return primaryZoneId
         */
        public String getPrimaryZoneId() {
            return this.primaryZoneId;
        }

        /**
         * @return primaryZoneName
         */
        public String getPrimaryZoneName() {
            return this.primaryZoneName;
        }

        /**
         * @return secondaryInfrastructureId
         */
        public String getSecondaryInfrastructureId() {
            return this.secondaryInfrastructureId;
        }

        /**
         * @return secondaryRegionId
         */
        public String getSecondaryRegionId() {
            return this.secondaryRegionId;
        }

        /**
         * @return secondaryZoneId
         */
        public String getSecondaryZoneId() {
            return this.secondaryZoneId;
        }

        /**
         * @return secondaryZoneName
         */
        public String getSecondaryZoneName() {
            return this.secondaryZoneName;
        }

        /**
         * @return sitePairId
         */
        public String getSitePairId() {
            return this.sitePairId;
        }

        /**
         * @return willCreate
         */
        public Boolean getWillCreate() {
            return this.willCreate;
        }

        /**
         * @return zoneMappingId
         */
        public String getZoneMappingId() {
            return this.zoneMappingId;
        }

        public static final class Builder {
            private String createTime; 
            private String primaryInfrastructureId; 
            private String primaryRegionId; 
            private String primaryZoneId; 
            private String primaryZoneName; 
            private String secondaryInfrastructureId; 
            private String secondaryRegionId; 
            private String secondaryZoneId; 
            private String secondaryZoneName; 
            private String sitePairId; 
            private Boolean willCreate; 
            private String zoneMappingId; 

            private Builder() {
            } 

            private Builder(ZoneMapping model) {
                this.createTime = model.createTime;
                this.primaryInfrastructureId = model.primaryInfrastructureId;
                this.primaryRegionId = model.primaryRegionId;
                this.primaryZoneId = model.primaryZoneId;
                this.primaryZoneName = model.primaryZoneName;
                this.secondaryInfrastructureId = model.secondaryInfrastructureId;
                this.secondaryRegionId = model.secondaryRegionId;
                this.secondaryZoneId = model.secondaryZoneId;
                this.secondaryZoneName = model.secondaryZoneName;
                this.sitePairId = model.sitePairId;
                this.willCreate = model.willCreate;
                this.zoneMappingId = model.zoneMappingId;
            } 

            /**
             * <p>The creation time in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-15T03:37:11Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The ID of the infrastructure at the production site. Used for non-cloud disaster recovery.</p>
             * 
             * <strong>example:</strong>
             * <p>is-000ycsaug4umgcaacgmu</p>
             */
            public Builder primaryInfrastructureId(String primaryInfrastructureId) {
                this.primaryInfrastructureId = primaryInfrastructureId;
                return this;
            }

            /**
             * <p>The region of the production site.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder primaryRegionId(String primaryRegionId) {
                this.primaryRegionId = primaryRegionId;
                return this;
            }

            /**
             * <p>The zone ID of the production site.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hongkong-d</p>
             */
            public Builder primaryZoneId(String primaryZoneId) {
                this.primaryZoneId = primaryZoneId;
                return this;
            }

            /**
             * <p>The zone name of the production site.</p>
             * 
             * <strong>example:</strong>
             * <p>China North 3 Zone A</p>
             */
            public Builder primaryZoneName(String primaryZoneName) {
                this.primaryZoneName = primaryZoneName;
                return this;
            }

            /**
             * <p>The ID of the infrastructure at the disaster recovery site. Used for non-cloud disaster recovery.</p>
             * 
             * <strong>example:</strong>
             * <p>is-0005jzh1nb1tnjhhjnt1</p>
             */
            public Builder secondaryInfrastructureId(String secondaryInfrastructureId) {
                this.secondaryInfrastructureId = secondaryInfrastructureId;
                return this;
            }

            /**
             * <p>The region of the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder secondaryRegionId(String secondaryRegionId) {
                this.secondaryRegionId = secondaryRegionId;
                return this;
            }

            /**
             * <p>The zone ID of the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hongkong-c</p>
             */
            public Builder secondaryZoneId(String secondaryZoneId) {
                this.secondaryZoneId = secondaryZoneId;
                return this;
            }

            /**
             * <p>The zone name of the disaster recovery site.</p>
             * 
             * <strong>example:</strong>
             * <p>Hong Kong Zone B</p>
             */
            public Builder secondaryZoneName(String secondaryZoneName) {
                this.secondaryZoneName = secondaryZoneName;
                return this;
            }

            /**
             * <p>The ID of the site pair.</p>
             * 
             * <strong>example:</strong>
             * <p>s-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder sitePairId(String sitePairId) {
                this.sitePairId = sitePairId;
                return this;
            }

            /**
             * <p>An unused reserved field. The value is always false.</p>
             */
            public Builder willCreate(Boolean willCreate) {
                this.willCreate = willCreate;
                return this;
            }

            /**
             * <p>The ID of the zone mapping.</p>
             * 
             * <strong>example:</strong>
             * <p>zm-000zdtbvh5vnhdbbdhnv</p>
             */
            public Builder zoneMappingId(String zoneMappingId) {
                this.zoneMappingId = zoneMappingId;
                return this;
            }

            public ZoneMapping build() {
                return new ZoneMapping(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeZoneMappingsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeZoneMappingsResponseBody</p>
     */
    public static class ZoneMappings extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ZoneMapping")
        private java.util.List<ZoneMapping> zoneMapping;

        private ZoneMappings(Builder builder) {
            this.zoneMapping = builder.zoneMapping;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ZoneMappings create() {
            return builder().build();
        }

        /**
         * @return zoneMapping
         */
        public java.util.List<ZoneMapping> getZoneMapping() {
            return this.zoneMapping;
        }

        public static final class Builder {
            private java.util.List<ZoneMapping> zoneMapping; 

            private Builder() {
            } 

            private Builder(ZoneMappings model) {
                this.zoneMapping = model.zoneMapping;
            } 

            /**
             * <p>The list of zone mappings.</p>
             */
            public Builder zoneMapping(java.util.List<ZoneMapping> zoneMapping) {
                this.zoneMapping = zoneMapping;
                return this;
            }

            public ZoneMappings build() {
                return new ZoneMappings(this);
            } 

        } 

    }
}
