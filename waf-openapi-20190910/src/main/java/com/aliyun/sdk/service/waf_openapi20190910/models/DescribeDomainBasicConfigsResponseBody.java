// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20190910.models;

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
 * {@link DescribeDomainBasicConfigsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDomainBasicConfigsResponseBody</p>
 */
public class DescribeDomainBasicConfigsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DomainConfigs")
    private java.util.List<DomainConfigs> domainConfigs;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeDomainBasicConfigsResponseBody(Builder builder) {
        this.domainConfigs = builder.domainConfigs;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDomainBasicConfigsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return domainConfigs
     */
    public java.util.List<DomainConfigs> getDomainConfigs() {
        return this.domainConfigs;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<DomainConfigs> domainConfigs; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeDomainBasicConfigsResponseBody model) {
            this.domainConfigs = model.domainConfigs;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of domain configuration details.</p>
         */
        public Builder domainConfigs(java.util.List<DomainConfigs> domainConfigs) {
            this.domainConfigs = domainConfigs;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>D7861F61-5B61-46CE-A47C-6B19160D5EB0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of queried domain configurations.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeDomainBasicConfigsResponseBody build() {
            return new DescribeDomainBasicConfigsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeDomainBasicConfigsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDomainBasicConfigsResponseBody</p>
     */
    public static class DomainConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessType")
        private String accessType;

        @com.aliyun.core.annotation.NameInMap("AclStatus")
        private Integer aclStatus;

        @com.aliyun.core.annotation.NameInMap("CcMode")
        private Integer ccMode;

        @com.aliyun.core.annotation.NameInMap("CcStatus")
        private Integer ccStatus;

        @com.aliyun.core.annotation.NameInMap("Domain")
        private String domain;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("Version")
        private Long version;

        @com.aliyun.core.annotation.NameInMap("WafMode")
        private Integer wafMode;

        @com.aliyun.core.annotation.NameInMap("WafStatus")
        private Integer wafStatus;

        private DomainConfigs(Builder builder) {
            this.accessType = builder.accessType;
            this.aclStatus = builder.aclStatus;
            this.ccMode = builder.ccMode;
            this.ccStatus = builder.ccStatus;
            this.domain = builder.domain;
            this.owner = builder.owner;
            this.status = builder.status;
            this.version = builder.version;
            this.wafMode = builder.wafMode;
            this.wafStatus = builder.wafStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DomainConfigs create() {
            return builder().build();
        }

        /**
         * @return accessType
         */
        public String getAccessType() {
            return this.accessType;
        }

        /**
         * @return aclStatus
         */
        public Integer getAclStatus() {
            return this.aclStatus;
        }

        /**
         * @return ccMode
         */
        public Integer getCcMode() {
            return this.ccMode;
        }

        /**
         * @return ccStatus
         */
        public Integer getCcStatus() {
            return this.ccStatus;
        }

        /**
         * @return domain
         */
        public String getDomain() {
            return this.domain;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return version
         */
        public Long getVersion() {
            return this.version;
        }

        /**
         * @return wafMode
         */
        public Integer getWafMode() {
            return this.wafMode;
        }

        /**
         * @return wafStatus
         */
        public Integer getWafStatus() {
            return this.wafStatus;
        }

        public static final class Builder {
            private String accessType; 
            private Integer aclStatus; 
            private Integer ccMode; 
            private Integer ccStatus; 
            private String domain; 
            private String owner; 
            private Integer status; 
            private Long version; 
            private Integer wafMode; 
            private Integer wafStatus; 

            private Builder() {
            } 

            private Builder(DomainConfigs model) {
                this.accessType = model.accessType;
                this.aclStatus = model.aclStatus;
                this.ccMode = model.ccMode;
                this.ccStatus = model.ccStatus;
                this.domain = model.domain;
                this.owner = model.owner;
                this.status = model.status;
                this.version = model.version;
                this.wafMode = model.wafMode;
                this.wafStatus = model.wafStatus;
            } 

            /**
             * <p>The access mode of the domain name. Valid values:</p>
             * <ul>
             * <li><strong>waf-cloud-dns</strong>: CNAME access.</li>
             * <li><strong>waf-cloud-native</strong>: transparent access.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>waf-cloud-dns</p>
             */
            public Builder accessType(String accessType) {
                this.accessType = accessType;
                return this;
            }

            /**
             * <p>The status of the custom mitigation policy feature. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: disabled.</li>
             * <li><strong>1</strong>: enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder aclStatus(Integer aclStatus) {
                this.aclStatus = aclStatus;
                return this;
            }

            /**
             * <p>The mode of the HTTP flood protection feature. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: <strong>Protection</strong> mode.</li>
             * <li><strong>1</strong>: <strong>Protection-Emergency</strong> mode.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder ccMode(Integer ccMode) {
                this.ccMode = ccMode;
                return this;
            }

            /**
             * <p>The status of the HTTP flood protection feature. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: disabled.</li>
             * <li><strong>1</strong>: enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder ccStatus(Integer ccStatus) {
                this.ccStatus = ccStatus;
                return this;
            }

            /**
             * <p>The domain name.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://www.aliyundoc.com">www.aliyundoc.com</a></p>
             */
            public Builder domain(String domain) {
                this.domain = domain;
                return this;
            }

            /**
             * <p>The source of the domain configuration. The value is fixed as <strong>WAF</strong>, which indicates that the domain is added through the Web Application Firewall (WAF) service.</p>
             * 
             * <strong>example:</strong>
             * <p>WAF</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The status of the domain configuration. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: invalid (deleted).</li>
             * <li><strong>1</strong>: valid (created).</li>
             * <li><strong>10</strong>: creating.</li>
             * <li><strong>11</strong>: creation failed.</li>
             * <li><strong>20</strong>: deleting.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The version number of the current configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder version(Long version) {
                this.version = version;
                return this;
            }

            /**
             * <p>The mode of the rule protection engine feature. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: <strong>Block</strong> mode.</li>
             * <li><strong>1</strong>: <strong>Alert</strong> mode.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder wafMode(Integer wafMode) {
                this.wafMode = wafMode;
                return this;
            }

            /**
             * <p>The status of the rule protection engine feature. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: disabled.</li>
             * <li><strong>1</strong>: enabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder wafStatus(Integer wafStatus) {
                this.wafStatus = wafStatus;
                return this;
            }

            public DomainConfigs build() {
                return new DomainConfigs(this);
            } 

        } 

    }
}
