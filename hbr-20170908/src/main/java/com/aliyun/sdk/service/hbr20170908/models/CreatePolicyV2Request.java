// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hbr20170908.models;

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
 * {@link CreatePolicyV2Request} extends {@link RequestModel}
 *
 * <p>CreatePolicyV2Request</p>
 */
public class CreatePolicyV2Request extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PolicyDescription")
    private String policyDescription;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PolicyName")
    private String policyName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PolicyType")
    private String policyType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Rules")
    private java.util.List<Rules> rules;

    private CreatePolicyV2Request(Builder builder) {
        super(builder);
        this.policyDescription = builder.policyDescription;
        this.policyName = builder.policyName;
        this.policyType = builder.policyType;
        this.rules = builder.rules;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreatePolicyV2Request create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return policyDescription
     */
    public String getPolicyDescription() {
        return this.policyDescription;
    }

    /**
     * @return policyName
     */
    public String getPolicyName() {
        return this.policyName;
    }

    /**
     * @return policyType
     */
    public String getPolicyType() {
        return this.policyType;
    }

    /**
     * @return rules
     */
    public java.util.List<Rules> getRules() {
        return this.rules;
    }

    public static final class Builder extends Request.Builder<CreatePolicyV2Request, Builder> {
        private String policyDescription; 
        private String policyName; 
        private String policyType; 
        private java.util.List<Rules> rules; 

        private Builder() {
            super();
        } 

        private Builder(CreatePolicyV2Request request) {
            super(request);
            this.policyDescription = request.policyDescription;
            this.policyName = request.policyName;
            this.policyType = request.policyType;
            this.rules = request.rules;
        } 

        /**
         * <p>The policy description.</p>
         * 
         * <strong>example:</strong>
         * <p>Back up once every day at 10:00 AM, and perform cross-region backup to Shanghai.</p>
         */
        public Builder policyDescription(String policyDescription) {
            this.putBodyParameter("PolicyDescription", policyDescription);
            this.policyDescription = policyDescription;
            return this;
        }

        /**
         * <p>The policy name.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily local backup + cross-region backup</p>
         */
        public Builder policyName(String policyName) {
            this.putBodyParameter("PolicyName", policyName);
            this.policyName = policyName;
            return this;
        }

        /**
         * <p>The policy type. Valid values:</p>
         * <ul>
         * <li><strong>STANDARD</strong>: general backup policy that supports backing up data sources other than ECS instances.</li>
         * <li><strong>UDM_ECS_ONLY</strong>: ECS instance backup policy that supports backing up only ECS instances.</li>
         * </ul>
         * <p>If you do not specify the policy type, Cloud Backup automatically sets the policy type based on whether a backup vault is specified in the policy rules:</p>
         * <ul>
         * <li>If a backup vault is specified in the policy rules: <strong>STANDARD</strong>.</li>
         * <li>If no backup vault is specified in the policy rules: <strong>UDM_ECS_ONLY</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        public Builder policyType(String policyType) {
            this.putBodyParameter("PolicyType", policyType);
            this.policyType = policyType;
            return this;
        }

        /**
         * <p>The list of policy rules.</p>
         */
        public Builder rules(java.util.List<Rules> rules) {
            String rulesShrink = shrink(rules, "Rules", "json");
            this.putBodyParameter("Rules", rulesShrink);
            this.rules = rules;
            return this;
        }

        @Override
        public CreatePolicyV2Request build() {
            return new CreatePolicyV2Request(this);
        } 

    } 

    /**
     * 
     * {@link CreatePolicyV2Request} extends {@link TeaModel}
     *
     * <p>CreatePolicyV2Request</p>
     */
    public static class Accounts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CrossAccountRoleName")
        private String crossAccountRoleName;

        @com.aliyun.core.annotation.NameInMap("CrossAccountType")
        private String crossAccountType;

        @com.aliyun.core.annotation.NameInMap("CrossAccountUserId")
        private Long crossAccountUserId;

        private Accounts(Builder builder) {
            this.crossAccountRoleName = builder.crossAccountRoleName;
            this.crossAccountType = builder.crossAccountType;
            this.crossAccountUserId = builder.crossAccountUserId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Accounts create() {
            return builder().build();
        }

        /**
         * @return crossAccountRoleName
         */
        public String getCrossAccountRoleName() {
            return this.crossAccountRoleName;
        }

        /**
         * @return crossAccountType
         */
        public String getCrossAccountType() {
            return this.crossAccountType;
        }

        /**
         * @return crossAccountUserId
         */
        public Long getCrossAccountUserId() {
            return this.crossAccountUserId;
        }

        public static final class Builder {
            private String crossAccountRoleName; 
            private String crossAccountType; 
            private Long crossAccountUserId; 

            private Builder() {
            } 

            private Builder(Accounts model) {
                this.crossAccountRoleName = model.crossAccountRoleName;
                this.crossAccountType = model.crossAccountType;
                this.crossAccountUserId = model.crossAccountUserId;
            } 

            /**
             * <p>The name of the RAM role created in the account that owns the resources to be backed up.</p>
             * 
             * <strong>example:</strong>
             * <p>hbrcrossrole</p>
             */
            public Builder crossAccountRoleName(String crossAccountRoleName) {
                this.crossAccountRoleName = crossAccountRoleName;
                return this;
            }

            /**
             * <p>The account association type, which is used to distinguish between the current account and cross-account.</p>
             * 
             * <strong>example:</strong>
             * <p>CROSS_ACCOUNT_BY_RD</p>
             */
            public Builder crossAccountType(String crossAccountType) {
                this.crossAccountType = crossAccountType;
                return this;
            }

            /**
             * <p>The Alibaba Cloud account ID of the account that owns the resources to be backed up.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123456</p>
             */
            public Builder crossAccountUserId(Long crossAccountUserId) {
                this.crossAccountUserId = crossAccountUserId;
                return this;
            }

            public Accounts build() {
                return new Accounts(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreatePolicyV2Request} extends {@link TeaModel}
     *
     * <p>CreatePolicyV2Request</p>
     */
    public static class DataSourceFilters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccountScope")
        private String accountScope;

        @com.aliyun.core.annotation.NameInMap("Accounts")
        private java.util.List<Accounts> accounts;

        @com.aliyun.core.annotation.NameInMap("DataSourceIds")
        @Deprecated
        private java.util.List<String> dataSourceIds;

        @com.aliyun.core.annotation.NameInMap("SourceType")
        private String sourceType;

        private DataSourceFilters(Builder builder) {
            this.accountScope = builder.accountScope;
            this.accounts = builder.accounts;
            this.dataSourceIds = builder.dataSourceIds;
            this.sourceType = builder.sourceType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataSourceFilters create() {
            return builder().build();
        }

        /**
         * @return accountScope
         */
        public String getAccountScope() {
            return this.accountScope;
        }

        /**
         * @return accounts
         */
        public java.util.List<Accounts> getAccounts() {
            return this.accounts;
        }

        /**
         * @return dataSourceIds
         */
        public java.util.List<String> getDataSourceIds() {
            return this.dataSourceIds;
        }

        /**
         * @return sourceType
         */
        public String getSourceType() {
            return this.sourceType;
        }

        public static final class Builder {
            private String accountScope; 
            private java.util.List<Accounts> accounts; 
            private java.util.List<String> dataSourceIds; 
            private String sourceType; 

            private Builder() {
            } 

            private Builder(DataSourceFilters model) {
                this.accountScope = model.accountScope;
                this.accounts = model.accounts;
                this.dataSourceIds = model.dataSourceIds;
                this.sourceType = model.sourceType;
            } 

            /**
             * <p>The account scope to which the policy applies.</p>
             * 
             * <strong>example:</strong>
             * <p>SPECIFIED_ACCOUNT</p>
             */
            public Builder accountScope(String accountScope) {
                this.accountScope = accountScope;
                return this;
            }

            /**
             * <p>The list of account information in the data source filtering conditions.</p>
             */
            public Builder accounts(java.util.List<Accounts> accounts) {
                this.accounts = accounts;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong></p>
             */
            public Builder dataSourceIds(java.util.List<String> dataSourceIds) {
                this.dataSourceIds = dataSourceIds;
                return this;
            }

            /**
             * <p>The data source type. Valid values:</p>
             * <ul>
             * <li><strong>UDM_ECS</strong>: ECS instance backup, supported only when <strong>PolicyType</strong> is set to <strong>UDM_ECS_ONLY</strong>.</li>
             * <li><strong>OSS</strong>: OSS backup, supported only when <strong>PolicyType</strong> is set to <strong>STANDARD</strong>.</li>
             * <li><strong>NAS</strong>: NAS backup, supported only when <strong>PolicyType</strong> is set to <strong>STANDARD</strong>.</li>
             * <li><strong>ECS_FILE</strong>: ECS File Backup Standard Edition, supported only when <strong>PolicyType</strong> is set to <strong>STANDARD</strong>.</li>
             * <li><strong>OTS</strong>: Tablestore backup, supported only when <strong>PolicyType</strong> is set to <strong>STANDARD</strong>.</li>
             * <li><strong>CPFS</strong>: agentless CPFS backup, supported only when <strong>PolicyType</strong> is set to <strong>STANDARD</strong>.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>UDM_ECS</p>
             */
            public Builder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            public DataSourceFilters build() {
                return new DataSourceFilters(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreatePolicyV2Request} extends {@link TeaModel}
     *
     * <p>CreatePolicyV2Request</p>
     */
    public static class RetentionRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AdvancedRetentionType")
        private String advancedRetentionType;

        @com.aliyun.core.annotation.NameInMap("Retention")
        private Long retention;

        @com.aliyun.core.annotation.NameInMap("WhichSnapshot")
        private Long whichSnapshot;

        private RetentionRules(Builder builder) {
            this.advancedRetentionType = builder.advancedRetentionType;
            this.retention = builder.retention;
            this.whichSnapshot = builder.whichSnapshot;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RetentionRules create() {
            return builder().build();
        }

        /**
         * @return advancedRetentionType
         */
        public String getAdvancedRetentionType() {
            return this.advancedRetentionType;
        }

        /**
         * @return retention
         */
        public Long getRetention() {
            return this.retention;
        }

        /**
         * @return whichSnapshot
         */
        public Long getWhichSnapshot() {
            return this.whichSnapshot;
        }

        public static final class Builder {
            private String advancedRetentionType; 
            private Long retention; 
            private Long whichSnapshot; 

            private Builder() {
            } 

            private Builder(RetentionRules model) {
                this.advancedRetentionType = model.advancedRetentionType;
                this.retention = model.retention;
                this.whichSnapshot = model.whichSnapshot;
            } 

            /**
             * <p>The type of the special retention rule. Valid values:</p>
             * <ul>
             * <li><strong>DAILY</strong>: daily backup.</li>
             * <li><strong>WEEKLY</strong>: weekly backup.</li>
             * <li><strong>MONTHLY</strong>: monthly backup.</li>
             * <li><strong>YEARLY</strong>: yearly backup.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>YEARLY</p>
             */
            public Builder advancedRetentionType(String advancedRetentionType) {
                this.advancedRetentionType = advancedRetentionType;
                return this;
            }

            /**
             * <p>The special retention period of the backup. Minimum value: 1. Unit: days.</p>
             * 
             * <strong>example:</strong>
             * <p>730</p>
             */
            public Builder retention(Long retention) {
                this.retention = retention;
                return this;
            }

            /**
             * <p>The sequence number of the backup to which the rule applies. Currently, only the first backup is supported. Set the value to 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder whichSnapshot(Long whichSnapshot) {
                this.whichSnapshot = whichSnapshot;
                return this;
            }

            public RetentionRules build() {
                return new RetentionRules(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreatePolicyV2Request} extends {@link TeaModel}
     *
     * <p>CreatePolicyV2Request</p>
     */
    public static class TagFilters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private TagFilters(Builder builder) {
            this.key = builder.key;
            this.operator = builder.operator;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TagFilters create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String operator; 
            private String value; 

            private Builder() {
            } 

            private Builder(TagFilters model) {
                this.key = model.key;
                this.operator = model.operator;
                this.value = model.value;
            } 

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>env</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag matching rule. Valid values:</p>
             * <ul>
             * <li><strong>EQUAL</strong>: matches the tag key and tag value.</li>
             * <li><strong>NOT</strong>: matches the tag key but not the tag value.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>EQUAL</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>The tag value. An empty value indicates any value.</p>
             * 
             * <strong>example:</strong>
             * <p>prod</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public TagFilters build() {
                return new TagFilters(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreatePolicyV2Request} extends {@link TeaModel}
     *
     * <p>CreatePolicyV2Request</p>
     */
    public static class Rules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ArchiveDays")
        private Long archiveDays;

        @com.aliyun.core.annotation.NameInMap("BackupType")
        private String backupType;

        @com.aliyun.core.annotation.NameInMap("DataSourceFilters")
        private java.util.List<DataSourceFilters> dataSourceFilters;

        @com.aliyun.core.annotation.NameInMap("Immutable")
        private Boolean immutable;

        @com.aliyun.core.annotation.NameInMap("KeepLatestSnapshots")
        private Long keepLatestSnapshots;

        @com.aliyun.core.annotation.NameInMap("ReplicationRegionId")
        private String replicationRegionId;

        @com.aliyun.core.annotation.NameInMap("Retention")
        private Long retention;

        @com.aliyun.core.annotation.NameInMap("RetentionRules")
        private java.util.List<RetentionRules> retentionRules;

        @com.aliyun.core.annotation.NameInMap("RuleType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String ruleType;

        @com.aliyun.core.annotation.NameInMap("Schedule")
        private String schedule;

        @com.aliyun.core.annotation.NameInMap("TagFilters")
        private java.util.List<TagFilters> tagFilters;

        @com.aliyun.core.annotation.NameInMap("VaultId")
        private String vaultId;

        private Rules(Builder builder) {
            this.archiveDays = builder.archiveDays;
            this.backupType = builder.backupType;
            this.dataSourceFilters = builder.dataSourceFilters;
            this.immutable = builder.immutable;
            this.keepLatestSnapshots = builder.keepLatestSnapshots;
            this.replicationRegionId = builder.replicationRegionId;
            this.retention = builder.retention;
            this.retentionRules = builder.retentionRules;
            this.ruleType = builder.ruleType;
            this.schedule = builder.schedule;
            this.tagFilters = builder.tagFilters;
            this.vaultId = builder.vaultId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Rules create() {
            return builder().build();
        }

        /**
         * @return archiveDays
         */
        public Long getArchiveDays() {
            return this.archiveDays;
        }

        /**
         * @return backupType
         */
        public String getBackupType() {
            return this.backupType;
        }

        /**
         * @return dataSourceFilters
         */
        public java.util.List<DataSourceFilters> getDataSourceFilters() {
            return this.dataSourceFilters;
        }

        /**
         * @return immutable
         */
        public Boolean getImmutable() {
            return this.immutable;
        }

        /**
         * @return keepLatestSnapshots
         */
        public Long getKeepLatestSnapshots() {
            return this.keepLatestSnapshots;
        }

        /**
         * @return replicationRegionId
         */
        public String getReplicationRegionId() {
            return this.replicationRegionId;
        }

        /**
         * @return retention
         */
        public Long getRetention() {
            return this.retention;
        }

        /**
         * @return retentionRules
         */
        public java.util.List<RetentionRules> getRetentionRules() {
            return this.retentionRules;
        }

        /**
         * @return ruleType
         */
        public String getRuleType() {
            return this.ruleType;
        }

        /**
         * @return schedule
         */
        public String getSchedule() {
            return this.schedule;
        }

        /**
         * @return tagFilters
         */
        public java.util.List<TagFilters> getTagFilters() {
            return this.tagFilters;
        }

        /**
         * @return vaultId
         */
        public String getVaultId() {
            return this.vaultId;
        }

        public static final class Builder {
            private Long archiveDays; 
            private String backupType; 
            private java.util.List<DataSourceFilters> dataSourceFilters; 
            private Boolean immutable; 
            private Long keepLatestSnapshots; 
            private String replicationRegionId; 
            private Long retention; 
            private java.util.List<RetentionRules> retentionRules; 
            private String ruleType; 
            private String schedule; 
            private java.util.List<TagFilters> tagFilters; 
            private String vaultId; 

            private Builder() {
            } 

            private Builder(Rules model) {
                this.archiveDays = model.archiveDays;
                this.backupType = model.backupType;
                this.dataSourceFilters = model.dataSourceFilters;
                this.immutable = model.immutable;
                this.keepLatestSnapshots = model.keepLatestSnapshots;
                this.replicationRegionId = model.replicationRegionId;
                this.retention = model.retention;
                this.retentionRules = model.retentionRules;
                this.ruleType = model.ruleType;
                this.schedule = model.schedule;
                this.tagFilters = model.tagFilters;
                this.vaultId = model.vaultId;
            } 

            /**
             * <p>The number of days after a backup is completed before it is automatically transitioned to the archive tier. This parameter is required only when <strong>RuleType</strong> is set to <strong>TRANSITION</strong>. The backup must be retained in the standard tier for at least 30 days and in the archive tier for at least 60 days after the transition. Unit: days.</p>
             * 
             * <strong>example:</strong>
             * <p>90</p>
             */
            public Builder archiveDays(Long archiveDays) {
                this.archiveDays = archiveDays;
                return this;
            }

            /**
             * <p>The backup type. This parameter is required only when <strong>RuleType</strong> is set to <strong>BACKUP</strong>. A value of <strong>COMPLETE</strong> indicates a full backup.</p>
             * 
             * <strong>example:</strong>
             * <p>COMPLETE</p>
             */
            public Builder backupType(String backupType) {
                this.backupType = backupType;
                return this;
            }

            /**
             * <p>The data source filtering rules. This parameter is required only when <strong>RuleType</strong> is set to <strong>TAG</strong>.</p>
             */
            public Builder dataSourceFilters(java.util.List<DataSourceFilters> dataSourceFilters) {
                this.dataSourceFilters = dataSourceFilters;
                return this;
            }

            /**
             * <p>Specifies whether to enable backup locking. This parameter is required only when <strong>PolicyType</strong> is set to <strong>UDM_ECS_ONLY</strong> and <strong>RuleType</strong> is set to <strong>SECURITY</strong>.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder immutable(Boolean immutable) {
                this.immutable = immutable;
                return this;
            }

            /**
             * <p>Specifies whether to retain at least one backup version. Valid values:</p>
             * <ul>
             * <li>0: do not retain.</li>
             * <li>1: retain.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder keepLatestSnapshots(Long keepLatestSnapshots) {
                this.keepLatestSnapshots = keepLatestSnapshots;
                return this;
            }

            /**
             * <p>The ID of the destination region for replication. This parameter is required only when <strong>RuleType</strong> is set to <strong>REPLICATION</strong>.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder replicationRegionId(String replicationRegionId) {
                this.replicationRegionId = replicationRegionId;
                return this;
            }

            /**
             * <p>The retention period. This parameter is required only when <strong>RuleType</strong> is set to <strong>BACKUP</strong>, <strong>TRANSITION</strong>, or <strong>REPLICATION</strong>.</p>
             * <ul>
             * <li>If <strong>RuleType</strong> is set to <strong>BACKUP</strong>: the retention period of the backup. The priority is lower than the Retention parameter of the rule where <strong>RuleType</strong> is set to <strong>TRANSITION</strong>. Minimum value: 1. Maximum value: 364635. Unit: days.</li>
             * <li>If <strong>RuleType</strong> is set to <strong>TRANSITION</strong>: the retention period of the backup. Minimum value: 1. Maximum value: 364635. Unit: days.</li>
             * <li>If <strong>RuleType</strong> is set to <strong>REPLICATION</strong>: the retention period for cross-region backup. Minimum value: 1. Maximum value: 364635. Unit: days.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>7</p>
             */
            public Builder retention(Long retention) {
                this.retention = retention;
                return this;
            }

            /**
             * <p>The special retention rules. This parameter is required only when <strong>RuleType</strong> is set to <strong>TRANSITION</strong>.</p>
             */
            public Builder retentionRules(java.util.List<RetentionRules> retentionRules) {
                this.retentionRules = retentionRules;
                return this;
            }

            /**
             * <p>The rule type. Each policy must contain at least one <strong>BACKUP</strong> rule and exactly one <strong>TRANSITION</strong> rule. Valid values:</p>
             * <ul>
             * <li><strong>BACKUP</strong>: backup rule.</li>
             * <li><strong>TRANSITION</strong>: lifecycle rule.</li>
             * <li><strong>REPLICATION</strong>: replication rule.</li>
             * <li><strong>TAG</strong>: tag-based resource association rule.</li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>BACKUP</p>
             */
            public Builder ruleType(String ruleType) {
                this.ruleType = ruleType;
                return this;
            }

            /**
             * <p>The backup schedule. This parameter is required only when <strong>RuleType</strong> is set to <strong>BACKUP</strong>. Valid formats:</p>
             * <ul>
             * <li><p><code>I|{startTime}|{interval}</code>: executes a backup job at an interval of {interval} starting from {startTime}. For example, <code>I|1631685600|P1D</code> indicates that a backup is performed every day starting from 14:00:00 on September 15, 2021.</p>
             * <ul>
             * <li>startTime: the start time of the backup. The value is a UNIX timestamp in seconds.</li>
             * <li>interval: the ISO 8601 time interval. For example, <code>PT1H</code> indicates an interval of one hour, and <code>P1D</code> indicates an interval of one day.</li>
             * </ul>
             * </li>
             * <li><p><code>C|{startTime}|{crontab}</code>: executes a backup job based on the {crontab} expression starting from {startTime}. For example, <code>C|1631685600|0 0 2 ? * 3,5,7</code> indicates that a backup is performed at 02:00:00 every Tuesday, Thursday, and Saturday starting from 14:00:00 on September 15, 2021.</p>
             * <ul>
             * <li>startTime: the start time of the backup. The value is a UNIX timestamp in seconds.</li>
             * <li>crontab: the crontab expression. For example, <code>0 0 2 ? * 3,5,7</code> indicates 02:00:00 every Tuesday, Thursday, and Saturday.</li>
             * </ul>
             * </li>
             * </ul>
             * <p>Missed backup jobs are not compensated. If the previous backup job is not completed, the next backup job is not triggered.</p>
             * 
             * <strong>example:</strong>
             * <p>I|1648647166|P1D</p>
             */
            public Builder schedule(String schedule) {
                this.schedule = schedule;
                return this;
            }

            /**
             * <p>The resource tag filtering rules. This parameter is required only when <strong>RuleType</strong> is set to <strong>TAG</strong>.</p>
             */
            public Builder tagFilters(java.util.List<TagFilters> tagFilters) {
                this.tagFilters = tagFilters;
                return this;
            }

            /**
             * <p>The ID of the backup vault. This parameter is required only when <strong>RuleType</strong> is set to <strong>BACKUP</strong>.</p>
             * 
             * <strong>example:</strong>
             * <p>v-0001************aseg</p>
             */
            public Builder vaultId(String vaultId) {
                this.vaultId = vaultId;
                return this;
            }

            public Rules build() {
                return new Rules(this);
            } 

        } 

    }
}
