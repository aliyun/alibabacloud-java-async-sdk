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
 * {@link CreateUniRestorePlanRequest} extends {@link RequestModel}
 *
 * <p>CreateUniRestorePlanRequest</p>
 */
public class CreateUniRestorePlanRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Database")
    private String database;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceUuid")
    private String instanceUuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolicyId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long policyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResetScn")
    private String resetScn;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResetTime")
    private String resetTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RestoreInfo")
    private String restoreInfo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TimePoint")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long timePoint;

    private CreateUniRestorePlanRequest(Builder builder) {
        super(builder);
        this.database = builder.database;
        this.instanceUuid = builder.instanceUuid;
        this.policyId = builder.policyId;
        this.resetScn = builder.resetScn;
        this.resetTime = builder.resetTime;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.restoreInfo = builder.restoreInfo;
        this.timePoint = builder.timePoint;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateUniRestorePlanRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return database
     */
    public String getDatabase() {
        return this.database;
    }

    /**
     * @return instanceUuid
     */
    public String getInstanceUuid() {
        return this.instanceUuid;
    }

    /**
     * @return policyId
     */
    public Long getPolicyId() {
        return this.policyId;
    }

    /**
     * @return resetScn
     */
    public String getResetScn() {
        return this.resetScn;
    }

    /**
     * @return resetTime
     */
    public String getResetTime() {
        return this.resetTime;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return restoreInfo
     */
    public String getRestoreInfo() {
        return this.restoreInfo;
    }

    /**
     * @return timePoint
     */
    public Long getTimePoint() {
        return this.timePoint;
    }

    public static final class Builder extends Request.Builder<CreateUniRestorePlanRequest, Builder> {
        private String database; 
        private String instanceUuid; 
        private Long policyId; 
        private String resetScn; 
        private String resetTime; 
        private Long resourceDirectoryAccountId; 
        private String restoreInfo; 
        private Long timePoint; 

        private Builder() {
            super();
        } 

        private Builder(CreateUniRestorePlanRequest request) {
            super(request);
            this.database = request.database;
            this.instanceUuid = request.instanceUuid;
            this.policyId = request.policyId;
            this.resetScn = request.resetScn;
            this.resetTime = request.resetTime;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.restoreInfo = request.restoreInfo;
            this.timePoint = request.timePoint;
        } 

        /**
         * <p>The name of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>qtc</p>
         */
        public Builder database(String database) {
            this.putQueryParameter("Database", database);
            this.database = database;
            return this;
        }

        /**
         * <p>The unique identifier of the database backup client on the target server for restoration.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeUniBackupDatabase~~">DescribeUniBackupDatabase</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>ac457b30598d11ed800000163e02****</p>
         */
        public Builder instanceUuid(String instanceUuid) {
            this.putQueryParameter("InstanceUuid", instanceUuid);
            this.instanceUuid = instanceUuid;
            return this;
        }

        /**
         * <p>The ID of the database anti-ransomware backup policy.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeUniBackupPolicies~~">DescribeUniBackupPolicies</a> operation to obtain this parameter.</p>
         * </blockquote>
         * <p>Before you call this operation, complete the following steps in sequence:</p>
         * <ol>
         * <li>Install the Security Center agent on the ECS instance and deploy a MySQL, Oracle, or MSSQL database.</li>
         * <li>Call the StartDiscoverDatabaseTask operation to discover the database.</li>
         * <li>Call the CreateUniBackupPolicy operation to create a backup policy and obtain the PolicyId.</li>
         * <li>Wait for the policy to complete at least one successful backup.</li>
         * </ol>
         * <p>Dependency sequence: Database and agent preparation → Database discovery → Backup policy creation → Successful backup → Restoration plan creation.</p>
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
         * <p>The <strong>reset_scn</strong> value of the selected record in the queried restorable points in time for an Oracle database backup.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeUniRecoverableList~~">DescribeUniRecoverableList</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>925702.0</p>
         */
        public Builder resetScn(String resetScn) {
            this.putQueryParameter("ResetScn", resetScn);
            this.resetScn = resetScn;
            return this;
        }

        /**
         * <p>The <strong>reset_time</strong> value of the selected record in the queried restorable points in time for an Oracle database backup.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeUniRecoverableList~~">DescribeUniRecoverableList</a> operation to obtain this parameter. The format is YYYY-MM-DD HH:mm:ss.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2022-10-29 01:06:24</p>
         */
        public Builder resetTime(String resetTime) {
            this.putQueryParameter("ResetTime", resetTime);
            this.resetTime = resetTime;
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
         * <p>The database restoration information when the restored database type is MSSQL. The value is a JSON string that contains the following fields:</p>
         * <ul>
         * <li><strong>name</strong>: The name of the database.</li>
         * <li><strong>files</strong>: The path of the database files.<blockquote>
         * <p>You can call the <a href="~~DescribeUniRecoverableList~~">DescribeUniRecoverableList</a> operation to obtain this parameter.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;files&quot;: {&quot;qtc&quot;:&quot;F:\database\qtc.mdf&quot;,&quot;qtc_log&quot;:&quot;F:\database\qtc_0.ldf&quot;},
         * &quot;name&quot;:&quot;qtc&quot;}</p>
         */
        public Builder restoreInfo(String restoreInfo) {
            this.putQueryParameter("RestoreInfo", restoreInfo);
            this.restoreInfo = restoreInfo;
            return this;
        }

        /**
         * <p>The restoration point in time.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeRestorePlans~~">DescribeRestorePlans</a> operation to obtain this parameter. The value is a UNIX timestamp in milliseconds.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1656957664000</p>
         */
        public Builder timePoint(Long timePoint) {
            this.putQueryParameter("TimePoint", timePoint);
            this.timePoint = timePoint;
            return this;
        }

        @Override
        public CreateUniRestorePlanRequest build() {
            return new CreateUniRestorePlanRequest(this);
        } 

    } 

}
