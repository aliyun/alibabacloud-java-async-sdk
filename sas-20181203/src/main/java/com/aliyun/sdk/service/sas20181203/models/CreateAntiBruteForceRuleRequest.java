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
 * {@link CreateAntiBruteForceRuleRequest} extends {@link RequestModel}
 *
 * <p>CreateAntiBruteForceRuleRequest</p>
 */
public class CreateAntiBruteForceRuleRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DefaultRule")
    private Boolean defaultRule;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FailCount")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer failCount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ForbiddenTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer forbiddenTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProtocolType")
    private ProtocolType protocolType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIp")
    private String sourceIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Span")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer span;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UuidList")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> uuidList;

    private CreateAntiBruteForceRuleRequest(Builder builder) {
        super(builder);
        this.defaultRule = builder.defaultRule;
        this.failCount = builder.failCount;
        this.forbiddenTime = builder.forbiddenTime;
        this.name = builder.name;
        this.protocolType = builder.protocolType;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.sourceIp = builder.sourceIp;
        this.span = builder.span;
        this.uuidList = builder.uuidList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAntiBruteForceRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return defaultRule
     */
    public Boolean getDefaultRule() {
        return this.defaultRule;
    }

    /**
     * @return failCount
     */
    public Integer getFailCount() {
        return this.failCount;
    }

    /**
     * @return forbiddenTime
     */
    public Integer getForbiddenTime() {
        return this.forbiddenTime;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return protocolType
     */
    public ProtocolType getProtocolType() {
        return this.protocolType;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return sourceIp
     */
    public String getSourceIp() {
        return this.sourceIp;
    }

    /**
     * @return span
     */
    public Integer getSpan() {
        return this.span;
    }

    /**
     * @return uuidList
     */
    public java.util.List<String> getUuidList() {
        return this.uuidList;
    }

    public static final class Builder extends Request.Builder<CreateAntiBruteForceRuleRequest, Builder> {
        private Boolean defaultRule; 
        private Integer failCount; 
        private Integer forbiddenTime; 
        private String name; 
        private ProtocolType protocolType; 
        private Long resourceDirectoryAccountId; 
        private Long resourceOwnerId; 
        private String sourceIp; 
        private Integer span; 
        private java.util.List<String> uuidList; 

        private Builder() {
            super();
        } 

        private Builder(CreateAntiBruteForceRuleRequest request) {
            super(request);
            this.defaultRule = request.defaultRule;
            this.failCount = request.failCount;
            this.forbiddenTime = request.forbiddenTime;
            this.name = request.name;
            this.protocolType = request.protocolType;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.resourceOwnerId = request.resourceOwnerId;
            this.sourceIp = request.sourceIp;
            this.span = request.span;
            this.uuidList = request.uuidList;
        } 

        /**
         * <p>Specifies whether the anti-brute-force rule is set as the default rule. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * <blockquote>
         * <p>If an asset is not covered by other rules, the default rule is applied.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder defaultRule(Boolean defaultRule) {
            this.putQueryParameter("DefaultRule", defaultRule);
            this.defaultRule = defaultRule;
            return this;
        }

        /**
         * <p>Specifies the threshold for the number of account logon failures. Unit: times. Valid values: 2, 3, 4, 5, 10, 50, 80, and 100.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder failCount(Integer failCount) {
            this.putQueryParameter("FailCount", failCount);
            this.failCount = failCount;
            return this;
        }

        /**
         * <p>Specifies the duration for which an account is prohibited from logging on, in minutes. Valid values:</p>
         * <ul>
         * <li><strong>5</strong>: 5 minutes</li>
         * <li><strong>15</strong>: 15 minutes</li>
         * <li><strong>30</strong>: 30 minutes</li>
         * <li><strong>60</strong>: 1 hour</li>
         * <li><strong>120</strong>: 2 hours</li>
         * <li><strong>360</strong>: 6 hours</li>
         * <li><strong>720</strong>: 12 hours</li>
         * <li><strong>1440</strong>: 24 hours</li>
         * <li><strong>10080</strong>: 7 days</li>
         * <li><strong>52560000</strong>: Permanent (100 years)</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder forbiddenTime(Integer forbiddenTime) {
            this.putQueryParameter("ForbiddenTime", forbiddenTime);
            this.forbiddenTime = forbiddenTime;
            return this;
        }

        /**
         * <p>The name of the anti-brute-force rule.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>TestAntiBruteForceRule</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The protocol types supported for interception by the anti-brute-force rule.</p>
         */
        public Builder protocolType(ProtocolType protocolType) {
            String protocolTypeShrink = shrink(protocolType, "ProtocolType", "json");
            this.putQueryParameter("ProtocolType", protocolTypeShrink);
            this.protocolType = protocolType;
            return this;
        }

        /**
         * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>The source IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.XX.XX</p>
         */
        public Builder sourceIp(String sourceIp) {
            this.putQueryParameter("SourceIp", sourceIp);
            this.sourceIp = sourceIp;
            return this;
        }

        /**
         * <p>Specifies the time threshold for failed account logons, in minutes. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: 1 minute</li>
         * <li><strong>2</strong>: 2 minutes</li>
         * <li><strong>5</strong>: 5 minutes</li>
         * <li><strong>10</strong>: 10 minutes</li>
         * <li><strong>15</strong>: 15 minutes</li>
         * </ul>
         * <blockquote>
         * <p>The Span, FailCount, and ForbiddenTime parameters combine to form an anti-brute-force rule. This rule specifies that if the number of failed account logons exceeds the specified threshold within the specified time span, the account is prohibited from logging on for the specified duration.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder span(Integer span) {
            this.putQueryParameter("Span", span);
            this.span = span;
            return this;
        }

        /**
         * <p>The array of UUIDs of the servers to which the anti-brute-force rule applies.</p>
         * <p>This parameter is required.</p>
         */
        public Builder uuidList(java.util.List<String> uuidList) {
            this.putQueryParameter("UuidList", uuidList);
            this.uuidList = uuidList;
            return this;
        }

        @Override
        public CreateAntiBruteForceRuleRequest build() {
            return new CreateAntiBruteForceRuleRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateAntiBruteForceRuleRequest} extends {@link TeaModel}
     *
     * <p>CreateAntiBruteForceRuleRequest</p>
     */
    public static class ProtocolType extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Rdp")
        private String rdp;

        @com.aliyun.core.annotation.NameInMap("SqlServer")
        private String sqlServer;

        @com.aliyun.core.annotation.NameInMap("Ssh")
        private String ssh;

        private ProtocolType(Builder builder) {
            this.rdp = builder.rdp;
            this.sqlServer = builder.sqlServer;
            this.ssh = builder.ssh;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProtocolType create() {
            return builder().build();
        }

        /**
         * @return rdp
         */
        public String getRdp() {
            return this.rdp;
        }

        /**
         * @return sqlServer
         */
        public String getSqlServer() {
            return this.sqlServer;
        }

        /**
         * @return ssh
         */
        public String getSsh() {
            return this.ssh;
        }

        public static final class Builder {
            private String rdp; 
            private String sqlServer; 
            private String ssh; 

            private Builder() {
            } 

            private Builder(ProtocolType model) {
                this.rdp = model.rdp;
                this.sqlServer = model.sqlServer;
                this.ssh = model.ssh;
            } 

            /**
             * <p>Specifies whether to enable the RDP interception method. Default value: on. Valid values:</p>
             * <ul>
             * <li><strong>on</strong>: Enabled.</li>
             * <li><strong>off</strong>: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>on</p>
             */
            public Builder rdp(String rdp) {
                this.rdp = rdp;
                return this;
            }

            /**
             * <p>Specifies whether to enable the SQL Server interception method. Default value: off. Valid values:</p>
             * <ul>
             * <li><strong>on</strong>: Enabled.</li>
             * <li><strong>off</strong>: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>off</p>
             */
            public Builder sqlServer(String sqlServer) {
                this.sqlServer = sqlServer;
                return this;
            }

            /**
             * <p>Specifies whether to enable the SSH interception method. Default value: on. Valid values:</p>
             * <ul>
             * <li><strong>on</strong>: Enabled.</li>
             * <li><strong>off</strong>: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>on</p>
             */
            public Builder ssh(String ssh) {
                this.ssh = ssh;
                return this;
            }

            public ProtocolType build() {
                return new ProtocolType(this);
            } 

        } 

    }
}
