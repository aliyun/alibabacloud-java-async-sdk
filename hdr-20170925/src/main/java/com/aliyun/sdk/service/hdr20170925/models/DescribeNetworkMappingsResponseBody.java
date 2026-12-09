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
 * {@link DescribeNetworkMappingsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeNetworkMappingsResponseBody</p>
 */
public class DescribeNetworkMappingsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("NetworkMappings")
    private NetworkMappings networkMappings;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeNetworkMappingsResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.networkMappings = builder.networkMappings;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeNetworkMappingsResponseBody create() {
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
     * @return networkMappings
     */
    public NetworkMappings getNetworkMappings() {
        return this.networkMappings;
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

    public static final class Builder {
        private String code; 
        private String message; 
        private NetworkMappings networkMappings; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeNetworkMappingsResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.networkMappings = model.networkMappings;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The return code. The value is 200 if the call is successful, or a numeric string corresponding to the error code if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The return message. The value is successful if the call is successful, or the error description if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The vSwitch mappings.</p>
         */
        public Builder networkMappings(NetworkMappings networkMappings) {
            this.networkMappings = networkMappings;
            return this;
        }

        /**
         * <p>The request ID. It is generated and passed through by the POP gateway for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call was successful. If the value is false, the gateway maps the Code and Message to an API error.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DescribeNetworkMappingsResponseBody build() {
            return new DescribeNetworkMappingsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeNetworkMappingsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeNetworkMappingsResponseBody</p>
     */
    public static class NetworkMapping extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorParams")
        private String errorParams;

        @com.aliyun.core.annotation.NameInMap("NetworkMappingId")
        private String networkMappingId;

        @com.aliyun.core.annotation.NameInMap("PrimaryInfrastructureId")
        private String primaryInfrastructureId;

        @com.aliyun.core.annotation.NameInMap("PrimaryNetworkDetail")
        private String primaryNetworkDetail;

        @com.aliyun.core.annotation.NameInMap("PrimaryNetworkId")
        private String primaryNetworkId;

        @com.aliyun.core.annotation.NameInMap("PrimaryNetworkName")
        private String primaryNetworkName;

        @com.aliyun.core.annotation.NameInMap("SecondaryInfrastructureId")
        private String secondaryInfrastructureId;

        @com.aliyun.core.annotation.NameInMap("SecondaryNetworkDetail")
        private String secondaryNetworkDetail;

        @com.aliyun.core.annotation.NameInMap("SecondaryNetworkId")
        private String secondaryNetworkId;

        @com.aliyun.core.annotation.NameInMap("SecondaryNetworkName")
        private String secondaryNetworkName;

        @com.aliyun.core.annotation.NameInMap("SitePairId")
        private String sitePairId;

        @com.aliyun.core.annotation.NameInMap("SiteScopeType")
        private String siteScopeType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("ZoneMappingId")
        private String zoneMappingId;

        private NetworkMapping(Builder builder) {
            this.createTime = builder.createTime;
            this.errorCode = builder.errorCode;
            this.errorParams = builder.errorParams;
            this.networkMappingId = builder.networkMappingId;
            this.primaryInfrastructureId = builder.primaryInfrastructureId;
            this.primaryNetworkDetail = builder.primaryNetworkDetail;
            this.primaryNetworkId = builder.primaryNetworkId;
            this.primaryNetworkName = builder.primaryNetworkName;
            this.secondaryInfrastructureId = builder.secondaryInfrastructureId;
            this.secondaryNetworkDetail = builder.secondaryNetworkDetail;
            this.secondaryNetworkId = builder.secondaryNetworkId;
            this.secondaryNetworkName = builder.secondaryNetworkName;
            this.sitePairId = builder.sitePairId;
            this.siteScopeType = builder.siteScopeType;
            this.status = builder.status;
            this.zoneMappingId = builder.zoneMappingId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NetworkMapping create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return errorParams
         */
        public String getErrorParams() {
            return this.errorParams;
        }

        /**
         * @return networkMappingId
         */
        public String getNetworkMappingId() {
            return this.networkMappingId;
        }

        /**
         * @return primaryInfrastructureId
         */
        public String getPrimaryInfrastructureId() {
            return this.primaryInfrastructureId;
        }

        /**
         * @return primaryNetworkDetail
         */
        public String getPrimaryNetworkDetail() {
            return this.primaryNetworkDetail;
        }

        /**
         * @return primaryNetworkId
         */
        public String getPrimaryNetworkId() {
            return this.primaryNetworkId;
        }

        /**
         * @return primaryNetworkName
         */
        public String getPrimaryNetworkName() {
            return this.primaryNetworkName;
        }

        /**
         * @return secondaryInfrastructureId
         */
        public String getSecondaryInfrastructureId() {
            return this.secondaryInfrastructureId;
        }

        /**
         * @return secondaryNetworkDetail
         */
        public String getSecondaryNetworkDetail() {
            return this.secondaryNetworkDetail;
        }

        /**
         * @return secondaryNetworkId
         */
        public String getSecondaryNetworkId() {
            return this.secondaryNetworkId;
        }

        /**
         * @return secondaryNetworkName
         */
        public String getSecondaryNetworkName() {
            return this.secondaryNetworkName;
        }

        /**
         * @return sitePairId
         */
        public String getSitePairId() {
            return this.sitePairId;
        }

        /**
         * @return siteScopeType
         */
        public String getSiteScopeType() {
            return this.siteScopeType;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return zoneMappingId
         */
        public String getZoneMappingId() {
            return this.zoneMappingId;
        }

        public static final class Builder {
            private String createTime; 
            private String errorCode; 
            private String errorParams; 
            private String networkMappingId; 
            private String primaryInfrastructureId; 
            private String primaryNetworkDetail; 
            private String primaryNetworkId; 
            private String primaryNetworkName; 
            private String secondaryInfrastructureId; 
            private String secondaryNetworkDetail; 
            private String secondaryNetworkId; 
            private String secondaryNetworkName; 
            private String sitePairId; 
            private String siteScopeType; 
            private String status; 
            private String zoneMappingId; 

            private Builder() {
            } 

            private Builder(NetworkMapping model) {
                this.createTime = model.createTime;
                this.errorCode = model.errorCode;
                this.errorParams = model.errorParams;
                this.networkMappingId = model.networkMappingId;
                this.primaryInfrastructureId = model.primaryInfrastructureId;
                this.primaryNetworkDetail = model.primaryNetworkDetail;
                this.primaryNetworkId = model.primaryNetworkId;
                this.primaryNetworkName = model.primaryNetworkName;
                this.secondaryInfrastructureId = model.secondaryInfrastructureId;
                this.secondaryNetworkDetail = model.secondaryNetworkDetail;
                this.secondaryNetworkId = model.secondaryNetworkId;
                this.secondaryNetworkName = model.secondaryNetworkName;
                this.sitePairId = model.sitePairId;
                this.siteScopeType = model.siteScopeType;
                this.status = model.status;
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
             * <p>The error code returned when the mapping is inconsistent, in the format of an i18n error code key. This field is not returned by the current query operation.</p>
             * 
             * <strong>example:</strong>
             * <p>hdr.networkMapping.primaryNetworkNotExist</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The parameters attached to the error code, in JSON string format, used to fill placeholders in the error message. This field is not returned by the current query operation.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;primaryNetworkName&quot;:&quot;vsw-A&quot;}</p>
             */
            public Builder errorParams(String errorParams) {
                this.errorParams = errorParams;
                return this;
            }

            /**
             * <p>The network mapping ID.</p>
             * 
             * <strong>example:</strong>
             * <p>nm-000lzfxh3rh93zxxz39h</p>
             */
            public Builder networkMappingId(String networkMappingId) {
                this.networkMappingId = networkMappingId;
                return this;
            }

            /**
             * <p>The infrastructure ID of the primary site. Used for non-cloud disaster recovery.</p>
             * 
             * <strong>example:</strong>
             * <p>is-000ycsaug4umgcaacgmu</p>
             */
            public Builder primaryInfrastructureId(String primaryInfrastructureId) {
                this.primaryInfrastructureId = primaryInfrastructureId;
                return this;
            }

            /**
             * <p>The vSwitch details of the primary site.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;name&quot;:&quot;abc&quot;}</p>
             */
            public Builder primaryNetworkDetail(String primaryNetworkDetail) {
                this.primaryNetworkDetail = primaryNetworkDetail;
                return this;
            }

            /**
             * <p>The vSwitch ID of the primary site.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-bp1fzplnv9tjfhp3nd9</p>
             */
            public Builder primaryNetworkId(String primaryNetworkId) {
                this.primaryNetworkId = primaryNetworkId;
                return this;
            }

            /**
             * <p>The vSwitch name of the primary site.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-A</p>
             */
            public Builder primaryNetworkName(String primaryNetworkName) {
                this.primaryNetworkName = primaryNetworkName;
                return this;
            }

            /**
             * <p>The infrastructure ID of the secondary site. Used for non-cloud disaster recovery.</p>
             * 
             * <strong>example:</strong>
             * <p>is-0005jzh1nb1tnjhhjnt1</p>
             */
            public Builder secondaryInfrastructureId(String secondaryInfrastructureId) {
                this.secondaryInfrastructureId = secondaryInfrastructureId;
                return this;
            }

            /**
             * <p>The vSwitch details of the secondary site.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;name&quot;:&quot;abc&quot;}</p>
             */
            public Builder secondaryNetworkDetail(String secondaryNetworkDetail) {
                this.secondaryNetworkDetail = secondaryNetworkDetail;
                return this;
            }

            /**
             * <p>The vSwitch ID of the secondary site.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-j6cqa0wy6k4uqs0eyok</p>
             */
            public Builder secondaryNetworkId(String secondaryNetworkId) {
                this.secondaryNetworkId = secondaryNetworkId;
                return this;
            }

            /**
             * <p>The vSwitch name of the secondary site.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-B</p>
             */
            public Builder secondaryNetworkName(String secondaryNetworkName) {
                this.secondaryNetworkName = secondaryNetworkName;
                return this;
            }

            /**
             * <p>The site pair ID.</p>
             * 
             * <strong>example:</strong>
             * <p>s-0007l1j3pd3vpljjlpv3</p>
             */
            public Builder sitePairId(String sitePairId) {
                this.sitePairId = sitePairId;
                return this;
            }

            /**
             * <p>The resource mapping type. Valid values:</p>
             * <ul>
             * <li>DR: Production to disaster recovery.</li>
             * <li>DRILL: Production to drill.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>DR</p>
             */
            public Builder siteScopeType(String siteScopeType) {
                this.siteScopeType = siteScopeType;
                return this;
            }

            /**
             * <p>The mapping consistency status. Valid values:</p>
             * <ul>
             * <li>compliant: Consistent.</li>
             * <li>notcompliant: Inconsistent.</li>
             * <li>creating: Creating.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>compliant</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The associated zone mapping ID.</p>
             * 
             * <strong>example:</strong>
             * <p>zm-000000000001</p>
             */
            public Builder zoneMappingId(String zoneMappingId) {
                this.zoneMappingId = zoneMappingId;
                return this;
            }

            public NetworkMapping build() {
                return new NetworkMapping(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeNetworkMappingsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeNetworkMappingsResponseBody</p>
     */
    public static class NetworkMappings extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("NetworkMapping")
        private java.util.List<NetworkMapping> networkMapping;

        private NetworkMappings(Builder builder) {
            this.networkMapping = builder.networkMapping;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NetworkMappings create() {
            return builder().build();
        }

        /**
         * @return networkMapping
         */
        public java.util.List<NetworkMapping> getNetworkMapping() {
            return this.networkMapping;
        }

        public static final class Builder {
            private java.util.List<NetworkMapping> networkMapping; 

            private Builder() {
            } 

            private Builder(NetworkMappings model) {
                this.networkMapping = model.networkMapping;
            } 

            /**
             * <p>The list of vSwitch mappings.</p>
             */
            public Builder networkMapping(java.util.List<NetworkMapping> networkMapping) {
                this.networkMapping = networkMapping;
                return this;
            }

            public NetworkMappings build() {
                return new NetworkMappings(this);
            } 

        } 

    }
}
