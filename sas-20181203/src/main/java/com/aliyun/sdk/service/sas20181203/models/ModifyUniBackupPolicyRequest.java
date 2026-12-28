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
 * {@link ModifyUniBackupPolicyRequest} extends {@link RequestModel}
 *
 * <p>ModifyUniBackupPolicyRequest</p>
 */
public class ModifyUniBackupPolicyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccountName")
    private String accountName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccountPassword")
    private String accountPassword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FullPlan")
    private java.util.Map<String, ?> fullPlan;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncPlan")
    private java.util.Map<String, ?> incPlan;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolicyId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long policyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolicyName")
    private String policyName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolicyStatus")
    private String policyStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Retention")
    private Integer retention;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SpeedLimiter")
    private Long speedLimiter;

    private ModifyUniBackupPolicyRequest(Builder builder) {
        super(builder);
        this.accountName = builder.accountName;
        this.accountPassword = builder.accountPassword;
        this.fullPlan = builder.fullPlan;
        this.incPlan = builder.incPlan;
        this.policyId = builder.policyId;
        this.policyName = builder.policyName;
        this.policyStatus = builder.policyStatus;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.retention = builder.retention;
        this.speedLimiter = builder.speedLimiter;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyUniBackupPolicyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountName
     */
    public String getAccountName() {
        return this.accountName;
    }

    /**
     * @return accountPassword
     */
    public String getAccountPassword() {
        return this.accountPassword;
    }

    /**
     * @return fullPlan
     */
    public java.util.Map<String, ?> getFullPlan() {
        return this.fullPlan;
    }

    /**
     * @return incPlan
     */
    public java.util.Map<String, ?> getIncPlan() {
        return this.incPlan;
    }

    /**
     * @return policyId
     */
    public Long getPolicyId() {
        return this.policyId;
    }

    /**
     * @return policyName
     */
    public String getPolicyName() {
        return this.policyName;
    }

    /**
     * @return policyStatus
     */
    public String getPolicyStatus() {
        return this.policyStatus;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return retention
     */
    public Integer getRetention() {
        return this.retention;
    }

    /**
     * @return speedLimiter
     */
    public Long getSpeedLimiter() {
        return this.speedLimiter;
    }

    public static final class Builder extends Request.Builder<ModifyUniBackupPolicyRequest, Builder> {
        private String accountName; 
        private String accountPassword; 
        private java.util.Map<String, ?> fullPlan; 
        private java.util.Map<String, ?> incPlan; 
        private Long policyId; 
        private String policyName; 
        private String policyStatus; 
        private Long resourceDirectoryAccountId; 
        private Integer retention; 
        private Long speedLimiter; 

        private Builder() {
            super();
        } 

        private Builder(ModifyUniBackupPolicyRequest request) {
            super(request);
            this.accountName = request.accountName;
            this.accountPassword = request.accountPassword;
            this.fullPlan = request.fullPlan;
            this.incPlan = request.incPlan;
            this.policyId = request.policyId;
            this.policyName = request.policyName;
            this.policyStatus = request.policyStatus;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.retention = request.retention;
            this.speedLimiter = request.speedLimiter;
        } 

        /**
         * <p>The name of the database account.</p>
         * 
         * <strong>example:</strong>
         * <p>sa</p>
         */
        public Builder accountName(String accountName) {
            this.putQueryParameter("AccountName", accountName);
            this.accountName = accountName;
            return this;
        }

        /**
         * <p>The password of the database account.</p>
         * 
         * <strong>example:</strong>
         * <p>Sa@****</p>
         */
        public Builder accountPassword(String accountPassword) {
            this.putQueryParameter("AccountPassword", accountPassword);
            this.accountPassword = accountPassword;
            return this;
        }

        /**
         * <p>The full backup policy. The value is in JSON format and contains the following fields:</p>
         * <ul>
         * <li><strong>start</strong>: the backup start time.</li>
         * <li><strong>interval</strong>: the interval.</li>
         * <li><strong>type</strong>: the unit of the interval.</li>
         * <li><strong>days</strong>: the days of the week when the backup is performed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;days&quot;:[4],&quot;interval&quot;:1,&quot;planType&quot;:&quot;weekly&quot;,&quot;startTime&quot;:&quot;22:00:00&quot;}</p>
         */
        public Builder fullPlan(java.util.Map<String, ?> fullPlan) {
            String fullPlanShrink = shrink(fullPlan, "FullPlan", "json");
            this.putQueryParameter("FullPlan", fullPlanShrink);
            this.fullPlan = fullPlan;
            return this;
        }

        /**
         * <p>The incremental backup policy. The value is in JSON format and contains the following fields:</p>
         * <ul>
         * <li><strong>start</strong>: the backup start time.</li>
         * <li><strong>interval</strong>: the interval.</li>
         * <li><strong>type</strong>: the unit of the interval.</li>
         * <li><strong>days</strong>: the days of the week when the backup is performed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;interval&quot;:1,&quot;planType&quot;:&quot;daily&quot;,&quot;startTime&quot;:&quot;23:30:00&quot;}</p>
         */
        public Builder incPlan(java.util.Map<String, ?> incPlan) {
            String incPlanShrink = shrink(incPlan, "IncPlan", "json");
            this.putQueryParameter("IncPlan", incPlanShrink);
            this.incPlan = incPlan;
            return this;
        }

        /**
         * <p>The ID of the database anti-ransomware backup policy.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeUniBackupPolicies~~">DescribeUniBackupPolicies</a> operation to obtain this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        public Builder policyId(Long policyId) {
            this.putQueryParameter("PolicyId", policyId);
            this.policyId = policyId;
            return this;
        }

        /**
         * <p>The name of the database anti-ransomware backup policy.</p>
         * 
         * <strong>example:</strong>
         * <p>databak</p>
         */
        public Builder policyName(String policyName) {
            this.putQueryParameter("PolicyName", policyName);
            this.policyName = policyName;
            return this;
        }

        /**
         * <p>The status of the policy. Valid values:</p>
         * <ul>
         * <li><strong>enabled</strong>: The policy is enabled.</li>
         * <li><strong>disabled</strong>: The policy is disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        public Builder policyStatus(String policyStatus) {
            this.putQueryParameter("PolicyStatus", policyStatus);
            this.policyStatus = policyStatus;
            return this;
        }

        /**
         * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder.</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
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
         * <p>The retention period of backup snapshots, in days.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder retention(Integer retention) {
            this.putQueryParameter("Retention", retention);
            this.retention = retention;
            return this;
        }

        /**
         * <p>The network bandwidth throttling for backups. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1048576</p>
         */
        public Builder speedLimiter(Long speedLimiter) {
            this.putQueryParameter("SpeedLimiter", speedLimiter);
            this.speedLimiter = speedLimiter;
            return this;
        }

        @Override
        public ModifyUniBackupPolicyRequest build() {
            return new ModifyUniBackupPolicyRequest(this);
        } 

    } 

}
