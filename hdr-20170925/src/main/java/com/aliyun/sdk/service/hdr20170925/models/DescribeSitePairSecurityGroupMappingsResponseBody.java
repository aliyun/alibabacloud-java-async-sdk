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
 * {@link DescribeSitePairSecurityGroupMappingsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSitePairSecurityGroupMappingsResponseBody</p>
 */
public class DescribeSitePairSecurityGroupMappingsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SecurityGroupMappings")
    private SecurityGroupMappings securityGroupMappings;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeSitePairSecurityGroupMappingsResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.securityGroupMappings = builder.securityGroupMappings;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSitePairSecurityGroupMappingsResponseBody create() {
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
     * @return securityGroupMappings
     */
    public SecurityGroupMappings getSecurityGroupMappings() {
        return this.securityGroupMappings;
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
        private String requestId; 
        private SecurityGroupMappings securityGroupMappings; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeSitePairSecurityGroupMappingsResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.requestId = model.requestId;
            this.securityGroupMappings = model.securityGroupMappings;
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
         * <p>The security group mappings.</p>
         */
        public Builder securityGroupMappings(SecurityGroupMappings securityGroupMappings) {
            this.securityGroupMappings = securityGroupMappings;
            return this;
        }

        /**
         * <p>Indicates whether the call was successful. If the value is false, the gateway maps the response to an API error based on the Code and Message.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBody build() {
            return new DescribeSitePairSecurityGroupMappingsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSitePairSecurityGroupMappingsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSitePairSecurityGroupMappingsResponseBody</p>
     */
    public static class SecurityGroupMapping extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AutoSyncRule")
        private Boolean autoSyncRule;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorParams")
        private String errorParams;

        @com.aliyun.core.annotation.NameInMap("PrimaryInfrastructureId")
        private String primaryInfrastructureId;

        @com.aliyun.core.annotation.NameInMap("PrimarySecurityGroupDetail")
        private String primarySecurityGroupDetail;

        @com.aliyun.core.annotation.NameInMap("PrimarySecurityGroupId")
        private String primarySecurityGroupId;

        @com.aliyun.core.annotation.NameInMap("PrimarySecurityGroupName")
        private String primarySecurityGroupName;

        @com.aliyun.core.annotation.NameInMap("SecondaryInfrastructureId")
        private String secondaryInfrastructureId;

        @com.aliyun.core.annotation.NameInMap("SecondarySecurityGroupDetail")
        private String secondarySecurityGroupDetail;

        @com.aliyun.core.annotation.NameInMap("SecondarySecurityGroupId")
        private String secondarySecurityGroupId;

        @com.aliyun.core.annotation.NameInMap("SecondarySecurityGroupName")
        private String secondarySecurityGroupName;

        @com.aliyun.core.annotation.NameInMap("SecurityGroupMappingId")
        private String securityGroupMappingId;

        @com.aliyun.core.annotation.NameInMap("SitePairId")
        private String sitePairId;

        @com.aliyun.core.annotation.NameInMap("SiteScopeType")
        private String siteScopeType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private SecurityGroupMapping(Builder builder) {
            this.autoSyncRule = builder.autoSyncRule;
            this.createTime = builder.createTime;
            this.errorCode = builder.errorCode;
            this.errorParams = builder.errorParams;
            this.primaryInfrastructureId = builder.primaryInfrastructureId;
            this.primarySecurityGroupDetail = builder.primarySecurityGroupDetail;
            this.primarySecurityGroupId = builder.primarySecurityGroupId;
            this.primarySecurityGroupName = builder.primarySecurityGroupName;
            this.secondaryInfrastructureId = builder.secondaryInfrastructureId;
            this.secondarySecurityGroupDetail = builder.secondarySecurityGroupDetail;
            this.secondarySecurityGroupId = builder.secondarySecurityGroupId;
            this.secondarySecurityGroupName = builder.secondarySecurityGroupName;
            this.securityGroupMappingId = builder.securityGroupMappingId;
            this.sitePairId = builder.sitePairId;
            this.siteScopeType = builder.siteScopeType;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SecurityGroupMapping create() {
            return builder().build();
        }

        /**
         * @return autoSyncRule
         */
        public Boolean getAutoSyncRule() {
            return this.autoSyncRule;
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
         * @return primaryInfrastructureId
         */
        public String getPrimaryInfrastructureId() {
            return this.primaryInfrastructureId;
        }

        /**
         * @return primarySecurityGroupDetail
         */
        public String getPrimarySecurityGroupDetail() {
            return this.primarySecurityGroupDetail;
        }

        /**
         * @return primarySecurityGroupId
         */
        public String getPrimarySecurityGroupId() {
            return this.primarySecurityGroupId;
        }

        /**
         * @return primarySecurityGroupName
         */
        public String getPrimarySecurityGroupName() {
            return this.primarySecurityGroupName;
        }

        /**
         * @return secondaryInfrastructureId
         */
        public String getSecondaryInfrastructureId() {
            return this.secondaryInfrastructureId;
        }

        /**
         * @return secondarySecurityGroupDetail
         */
        public String getSecondarySecurityGroupDetail() {
            return this.secondarySecurityGroupDetail;
        }

        /**
         * @return secondarySecurityGroupId
         */
        public String getSecondarySecurityGroupId() {
            return this.secondarySecurityGroupId;
        }

        /**
         * @return secondarySecurityGroupName
         */
        public String getSecondarySecurityGroupName() {
            return this.secondarySecurityGroupName;
        }

        /**
         * @return securityGroupMappingId
         */
        public String getSecurityGroupMappingId() {
            return this.securityGroupMappingId;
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

        public static final class Builder {
            private Boolean autoSyncRule; 
            private String createTime; 
            private String errorCode; 
            private String errorParams; 
            private String primaryInfrastructureId; 
            private String primarySecurityGroupDetail; 
            private String primarySecurityGroupId; 
            private String primarySecurityGroupName; 
            private String secondaryInfrastructureId; 
            private String secondarySecurityGroupDetail; 
            private String secondarySecurityGroupId; 
            private String secondarySecurityGroupName; 
            private String securityGroupMappingId; 
            private String sitePairId; 
            private String siteScopeType; 
            private String status; 

            private Builder() {
            } 

            private Builder(SecurityGroupMapping model) {
                this.autoSyncRule = model.autoSyncRule;
                this.createTime = model.createTime;
                this.errorCode = model.errorCode;
                this.errorParams = model.errorParams;
                this.primaryInfrastructureId = model.primaryInfrastructureId;
                this.primarySecurityGroupDetail = model.primarySecurityGroupDetail;
                this.primarySecurityGroupId = model.primarySecurityGroupId;
                this.primarySecurityGroupName = model.primarySecurityGroupName;
                this.secondaryInfrastructureId = model.secondaryInfrastructureId;
                this.secondarySecurityGroupDetail = model.secondarySecurityGroupDetail;
                this.secondarySecurityGroupId = model.secondarySecurityGroupId;
                this.secondarySecurityGroupName = model.secondarySecurityGroupName;
                this.securityGroupMappingId = model.securityGroupMappingId;
                this.sitePairId = model.sitePairId;
                this.siteScopeType = model.siteScopeType;
                this.status = model.status;
            } 

            /**
             * <p>Specifies whether to automatically synchronize security group rules. If the value is true, changes to the rules at the primary site are automatically synchronized to the secondary site. Only the synchronization direction from the primary site to the secondary site is supported.</p>
             */
            public Builder autoSyncRule(Boolean autoSyncRule) {
                this.autoSyncRule = autoSyncRule;
                return this;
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
             * <p>The error code returned when the mapping is inconsistent. The value is an i18n error code key. This field is not returned by the current query operation.</p>
             * 
             * <strong>example:</strong>
             * <p>hdr.securityGroupMapping.primarySecurityGroupNotExist</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The parameters attached to the error code, in JSON string format, used to fill placeholders in the error message. This field is not returned by the current query operation.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;primarySecurityGroupName&quot;:&quot;sg-A&quot;}</p>
             */
            public Builder errorParams(String errorParams) {
                this.errorParams = errorParams;
                return this;
            }

            /**
             * <p>The ID of the primary site infrastructure. Used for non-cloud disaster recovery.</p>
             * 
             * <strong>example:</strong>
             * <p>is-000ycsaug4umgcaacgmu</p>
             */
            public Builder primaryInfrastructureId(String primaryInfrastructureId) {
                this.primaryInfrastructureId = primaryInfrastructureId;
                return this;
            }

            /**
             * <p>The details of the primary site security group.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;name&quot;:&quot;abc&quot;}</p>
             */
            public Builder primarySecurityGroupDetail(String primarySecurityGroupDetail) {
                this.primarySecurityGroupDetail = primarySecurityGroupDetail;
                return this;
            }

            /**
             * <p>The ID of the primary site security group.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-bp11lb79hvf513bp9z</p>
             */
            public Builder primarySecurityGroupId(String primarySecurityGroupId) {
                this.primarySecurityGroupId = primarySecurityGroupId;
                return this;
            }

            /**
             * <p>The name of the primary site security group.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-A</p>
             */
            public Builder primarySecurityGroupName(String primarySecurityGroupName) {
                this.primarySecurityGroupName = primarySecurityGroupName;
                return this;
            }

            /**
             * <p>The ID of the secondary site infrastructure. Used for non-cloud disaster recovery.</p>
             * 
             * <strong>example:</strong>
             * <p>is-0005jzh1nb1tnjhhjnt1</p>
             */
            public Builder secondaryInfrastructureId(String secondaryInfrastructureId) {
                this.secondaryInfrastructureId = secondaryInfrastructureId;
                return this;
            }

            /**
             * <p>The details of the secondary site security group.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;name&quot;:&quot;abc&quot;}</p>
             */
            public Builder secondarySecurityGroupDetail(String secondarySecurityGroupDetail) {
                this.secondarySecurityGroupDetail = secondarySecurityGroupDetail;
                return this;
            }

            /**
             * <p>The ID of the secondary site security group.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-j6ccwmiks6qgcem0ka</p>
             */
            public Builder secondarySecurityGroupId(String secondarySecurityGroupId) {
                this.secondarySecurityGroupId = secondarySecurityGroupId;
                return this;
            }

            /**
             * <p>The name of the secondary site security group.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-B</p>
             */
            public Builder secondarySecurityGroupName(String secondarySecurityGroupName) {
                this.secondarySecurityGroupName = secondarySecurityGroupName;
                return this;
            }

            /**
             * <p>The ID of the security group mapping.</p>
             * 
             * <strong>example:</strong>
             * <p>nm-000s6m4oayoga6446ago</p>
             */
            public Builder securityGroupMappingId(String securityGroupMappingId) {
                this.securityGroupMappingId = securityGroupMappingId;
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
             * <p>The resource mapping type. Valid values: DR: production to disaster recovery, and DRILL: production to drill.</p>
             * 
             * <strong>example:</strong>
             * <p>DR</p>
             */
            public Builder siteScopeType(String siteScopeType) {
                this.siteScopeType = siteScopeType;
                return this;
            }

            /**
             * <p>The consistency status of the mapping. Valid values: compliant: consistent, notcompliant: inconsistent, and creating: creating.</p>
             * 
             * <strong>example:</strong>
             * <p>compliant</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public SecurityGroupMapping build() {
                return new SecurityGroupMapping(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSitePairSecurityGroupMappingsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSitePairSecurityGroupMappingsResponseBody</p>
     */
    public static class SecurityGroupMappings extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SecurityGroupMapping")
        private java.util.List<SecurityGroupMapping> securityGroupMapping;

        private SecurityGroupMappings(Builder builder) {
            this.securityGroupMapping = builder.securityGroupMapping;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SecurityGroupMappings create() {
            return builder().build();
        }

        /**
         * @return securityGroupMapping
         */
        public java.util.List<SecurityGroupMapping> getSecurityGroupMapping() {
            return this.securityGroupMapping;
        }

        public static final class Builder {
            private java.util.List<SecurityGroupMapping> securityGroupMapping; 

            private Builder() {
            } 

            private Builder(SecurityGroupMappings model) {
                this.securityGroupMapping = model.securityGroupMapping;
            } 

            /**
             * <p>The list of security group mappings.</p>
             */
            public Builder securityGroupMapping(java.util.List<SecurityGroupMapping> securityGroupMapping) {
                this.securityGroupMapping = securityGroupMapping;
                return this;
            }

            public SecurityGroupMappings build() {
                return new SecurityGroupMappings(this);
            } 

        } 

    }
}
