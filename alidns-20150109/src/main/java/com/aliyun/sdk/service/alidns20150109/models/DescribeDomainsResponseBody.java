// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link DescribeDomainsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDomainsResponseBody</p>
 */
public class DescribeDomainsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Domains")
    private Domains domains;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Long pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Long pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private DescribeDomainsResponseBody(Builder builder) {
        this.domains = builder.domains;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDomainsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return domains
     */
    public Domains getDomains() {
        return this.domains;
    }

    /**
     * @return pageNumber
     */
    public Long getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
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
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Domains domains; 
        private Long pageNumber; 
        private Long pageSize; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(DescribeDomainsResponseBody model) {
            this.domains = model.domains;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * Domains.
         */
        public Builder domains(Domains domains) {
            this.domains = domains;
            return this;
        }

        /**
         * <p>The number of the current page. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The Settings for the number of entries per page in a paged query. The maximum value for paging is <strong>100</strong>. Default value: <strong>20</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder pageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The unique ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>68386699-8B9E-4D5B-BC4C-75A28F6C2A00</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of domain names in the list.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeDomainsResponseBody build() {
            return new DescribeDomainsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeDomainsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDomainsResponseBody</p>
     */
    public static class DnsServers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DnsServer")
        private java.util.List<String> dnsServer;

        private DnsServers(Builder builder) {
            this.dnsServer = builder.dnsServer;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DnsServers create() {
            return builder().build();
        }

        /**
         * @return dnsServer
         */
        public java.util.List<String> getDnsServer() {
            return this.dnsServer;
        }

        public static final class Builder {
            private java.util.List<String> dnsServer; 

            private Builder() {
            } 

            private Builder(DnsServers model) {
                this.dnsServer = model.dnsServer;
            } 

            /**
             * DnsServer.
             */
            public Builder dnsServer(java.util.List<String> dnsServer) {
                this.dnsServer = dnsServer;
                return this;
            }

            public DnsServers build() {
                return new DnsServers(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDomainsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDomainsResponseBody</p>
     */
    public static class Tag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tag(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tag create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tag model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * Key.
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * Value.
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tag build() {
                return new Tag(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDomainsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDomainsResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Tag")
        private java.util.List<Tag> tag;

        private Tags(Builder builder) {
            this.tag = builder.tag;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return tag
         */
        public java.util.List<Tag> getTag() {
            return this.tag;
        }

        public static final class Builder {
            private java.util.List<Tag> tag; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.tag = model.tag;
            } 

            /**
             * Tag.
             */
            public Builder tag(java.util.List<Tag> tag) {
                this.tag = tag;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDomainsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDomainsResponseBody</p>
     */
    public static class Domain extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AliDomain")
        private Boolean aliDomain;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("CreateTimestamp")
        private Long createTimestamp;

        @com.aliyun.core.annotation.NameInMap("DnsServers")
        private DnsServers dnsServers;

        @com.aliyun.core.annotation.NameInMap("DomainId")
        private String domainId;

        @com.aliyun.core.annotation.NameInMap("DomainLoggingSwitchStatus")
        private String domainLoggingSwitchStatus;

        @com.aliyun.core.annotation.NameInMap("DomainName")
        private String domainName;

        @com.aliyun.core.annotation.NameInMap("GroupId")
        private String groupId;

        @com.aliyun.core.annotation.NameInMap("GroupName")
        private String groupName;

        @com.aliyun.core.annotation.NameInMap("InstanceEndTime")
        private String instanceEndTime;

        @com.aliyun.core.annotation.NameInMap("InstanceExpired")
        private Boolean instanceExpired;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("PunyCode")
        private String punyCode;

        @com.aliyun.core.annotation.NameInMap("RecordCount")
        private Long recordCount;

        @com.aliyun.core.annotation.NameInMap("RegistrantEmail")
        private String registrantEmail;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("SlaveDnsStatus")
        private String slaveDnsStatus;

        @com.aliyun.core.annotation.NameInMap("Starmark")
        private Boolean starmark;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private Tags tags;

        @com.aliyun.core.annotation.NameInMap("VersionCode")
        private String versionCode;

        @com.aliyun.core.annotation.NameInMap("VersionName")
        private String versionName;

        private Domain(Builder builder) {
            this.aliDomain = builder.aliDomain;
            this.createTime = builder.createTime;
            this.createTimestamp = builder.createTimestamp;
            this.dnsServers = builder.dnsServers;
            this.domainId = builder.domainId;
            this.domainLoggingSwitchStatus = builder.domainLoggingSwitchStatus;
            this.domainName = builder.domainName;
            this.groupId = builder.groupId;
            this.groupName = builder.groupName;
            this.instanceEndTime = builder.instanceEndTime;
            this.instanceExpired = builder.instanceExpired;
            this.instanceId = builder.instanceId;
            this.punyCode = builder.punyCode;
            this.recordCount = builder.recordCount;
            this.registrantEmail = builder.registrantEmail;
            this.remark = builder.remark;
            this.resourceGroupId = builder.resourceGroupId;
            this.slaveDnsStatus = builder.slaveDnsStatus;
            this.starmark = builder.starmark;
            this.tags = builder.tags;
            this.versionCode = builder.versionCode;
            this.versionName = builder.versionName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Domain create() {
            return builder().build();
        }

        /**
         * @return aliDomain
         */
        public Boolean getAliDomain() {
            return this.aliDomain;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return createTimestamp
         */
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        /**
         * @return dnsServers
         */
        public DnsServers getDnsServers() {
            return this.dnsServers;
        }

        /**
         * @return domainId
         */
        public String getDomainId() {
            return this.domainId;
        }

        /**
         * @return domainLoggingSwitchStatus
         */
        public String getDomainLoggingSwitchStatus() {
            return this.domainLoggingSwitchStatus;
        }

        /**
         * @return domainName
         */
        public String getDomainName() {
            return this.domainName;
        }

        /**
         * @return groupId
         */
        public String getGroupId() {
            return this.groupId;
        }

        /**
         * @return groupName
         */
        public String getGroupName() {
            return this.groupName;
        }

        /**
         * @return instanceEndTime
         */
        public String getInstanceEndTime() {
            return this.instanceEndTime;
        }

        /**
         * @return instanceExpired
         */
        public Boolean getInstanceExpired() {
            return this.instanceExpired;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return punyCode
         */
        public String getPunyCode() {
            return this.punyCode;
        }

        /**
         * @return recordCount
         */
        public Long getRecordCount() {
            return this.recordCount;
        }

        /**
         * @return registrantEmail
         */
        public String getRegistrantEmail() {
            return this.registrantEmail;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        /**
         * @return resourceGroupId
         */
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        /**
         * @return slaveDnsStatus
         */
        public String getSlaveDnsStatus() {
            return this.slaveDnsStatus;
        }

        /**
         * @return starmark
         */
        public Boolean getStarmark() {
            return this.starmark;
        }

        /**
         * @return tags
         */
        public Tags getTags() {
            return this.tags;
        }

        /**
         * @return versionCode
         */
        public String getVersionCode() {
            return this.versionCode;
        }

        /**
         * @return versionName
         */
        public String getVersionName() {
            return this.versionName;
        }

        public static final class Builder {
            private Boolean aliDomain; 
            private String createTime; 
            private Long createTimestamp; 
            private DnsServers dnsServers; 
            private String domainId; 
            private String domainLoggingSwitchStatus; 
            private String domainName; 
            private String groupId; 
            private String groupName; 
            private String instanceEndTime; 
            private Boolean instanceExpired; 
            private String instanceId; 
            private String punyCode; 
            private Long recordCount; 
            private String registrantEmail; 
            private String remark; 
            private String resourceGroupId; 
            private String slaveDnsStatus; 
            private Boolean starmark; 
            private Tags tags; 
            private String versionCode; 
            private String versionName; 

            private Builder() {
            } 

            private Builder(Domain model) {
                this.aliDomain = model.aliDomain;
                this.createTime = model.createTime;
                this.createTimestamp = model.createTimestamp;
                this.dnsServers = model.dnsServers;
                this.domainId = model.domainId;
                this.domainLoggingSwitchStatus = model.domainLoggingSwitchStatus;
                this.domainName = model.domainName;
                this.groupId = model.groupId;
                this.groupName = model.groupName;
                this.instanceEndTime = model.instanceEndTime;
                this.instanceExpired = model.instanceExpired;
                this.instanceId = model.instanceId;
                this.punyCode = model.punyCode;
                this.recordCount = model.recordCount;
                this.registrantEmail = model.registrantEmail;
                this.remark = model.remark;
                this.resourceGroupId = model.resourceGroupId;
                this.slaveDnsStatus = model.slaveDnsStatus;
                this.starmark = model.starmark;
                this.tags = model.tags;
                this.versionCode = model.versionCode;
                this.versionName = model.versionName;
            } 

            /**
             * AliDomain.
             */
            public Builder aliDomain(Boolean aliDomain) {
                this.aliDomain = aliDomain;
                return this;
            }

            /**
             * CreateTime.
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * CreateTimestamp.
             */
            public Builder createTimestamp(Long createTimestamp) {
                this.createTimestamp = createTimestamp;
                return this;
            }

            /**
             * DnsServers.
             */
            public Builder dnsServers(DnsServers dnsServers) {
                this.dnsServers = dnsServers;
                return this;
            }

            /**
             * DomainId.
             */
            public Builder domainId(String domainId) {
                this.domainId = domainId;
                return this;
            }

            /**
             * DomainLoggingSwitchStatus.
             */
            public Builder domainLoggingSwitchStatus(String domainLoggingSwitchStatus) {
                this.domainLoggingSwitchStatus = domainLoggingSwitchStatus;
                return this;
            }

            /**
             * DomainName.
             */
            public Builder domainName(String domainName) {
                this.domainName = domainName;
                return this;
            }

            /**
             * GroupId.
             */
            public Builder groupId(String groupId) {
                this.groupId = groupId;
                return this;
            }

            /**
             * GroupName.
             */
            public Builder groupName(String groupName) {
                this.groupName = groupName;
                return this;
            }

            /**
             * InstanceEndTime.
             */
            public Builder instanceEndTime(String instanceEndTime) {
                this.instanceEndTime = instanceEndTime;
                return this;
            }

            /**
             * InstanceExpired.
             */
            public Builder instanceExpired(Boolean instanceExpired) {
                this.instanceExpired = instanceExpired;
                return this;
            }

            /**
             * InstanceId.
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * PunyCode.
             */
            public Builder punyCode(String punyCode) {
                this.punyCode = punyCode;
                return this;
            }

            /**
             * RecordCount.
             */
            public Builder recordCount(Long recordCount) {
                this.recordCount = recordCount;
                return this;
            }

            /**
             * RegistrantEmail.
             */
            public Builder registrantEmail(String registrantEmail) {
                this.registrantEmail = registrantEmail;
                return this;
            }

            /**
             * Remark.
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * ResourceGroupId.
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * SlaveDnsStatus.
             */
            public Builder slaveDnsStatus(String slaveDnsStatus) {
                this.slaveDnsStatus = slaveDnsStatus;
                return this;
            }

            /**
             * Starmark.
             */
            public Builder starmark(Boolean starmark) {
                this.starmark = starmark;
                return this;
            }

            /**
             * Tags.
             */
            public Builder tags(Tags tags) {
                this.tags = tags;
                return this;
            }

            /**
             * VersionCode.
             */
            public Builder versionCode(String versionCode) {
                this.versionCode = versionCode;
                return this;
            }

            /**
             * VersionName.
             */
            public Builder versionName(String versionName) {
                this.versionName = versionName;
                return this;
            }

            public Domain build() {
                return new Domain(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeDomainsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDomainsResponseBody</p>
     */
    public static class Domains extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Domain")
        private java.util.List<Domain> domain;

        private Domains(Builder builder) {
            this.domain = builder.domain;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Domains create() {
            return builder().build();
        }

        /**
         * @return domain
         */
        public java.util.List<Domain> getDomain() {
            return this.domain;
        }

        public static final class Builder {
            private java.util.List<Domain> domain; 

            private Builder() {
            } 

            private Builder(Domains model) {
                this.domain = model.domain;
            } 

            /**
             * Domain.
             */
            public Builder domain(java.util.List<Domain> domain) {
                this.domain = domain;
                return this;
            }

            public Domains build() {
                return new Domains(this);
            } 

        } 

    }
}
