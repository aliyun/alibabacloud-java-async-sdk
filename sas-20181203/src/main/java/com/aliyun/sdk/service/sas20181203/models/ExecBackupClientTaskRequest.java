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
 * {@link ExecBackupClientTaskRequest} extends {@link RequestModel}
 *
 * <p>ExecBackupClientTaskRequest</p>
 */
public class ExecBackupClientTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExecType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String execType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolicyId")
    private Long policyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UuidList")
    private java.util.List<String> uuidList;

    private ExecBackupClientTaskRequest(Builder builder) {
        super(builder);
        this.execType = builder.execType;
        this.policyId = builder.policyId;
        this.uuidList = builder.uuidList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExecBackupClientTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return execType
     */
    public String getExecType() {
        return this.execType;
    }

    /**
     * @return policyId
     */
    public Long getPolicyId() {
        return this.policyId;
    }

    /**
     * @return uuidList
     */
    public java.util.List<String> getUuidList() {
        return this.uuidList;
    }

    public static final class Builder extends Request.Builder<ExecBackupClientTaskRequest, Builder> {
        private String execType; 
        private Long policyId; 
        private java.util.List<String> uuidList; 

        private Builder() {
            super();
        } 

        private Builder(ExecBackupClientTaskRequest request) {
            super(request);
            this.execType = request.execType;
            this.policyId = request.policyId;
            this.uuidList = request.uuidList;
        } 

        /**
         * <p>The execution type. Valid values:</p>
         * <ul>
         * <li><strong>ExecuteBackupPlan</strong>: Executes a backup.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ExecuteBackupPlan</p>
         */
        public Builder execType(String execType) {
            this.putQueryParameter("ExecType", execType);
            this.execType = execType;
            return this;
        }

        /**
         * <p>The ID of the policy for which you want to execute the task.</p>
         * <blockquote>
         * <p>Call the <a href="~~DescribeBackupPolicies~~">DescribeBackupPolicies</a> operation to obtain this parameter.</p>
         * </blockquote>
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
         * <p>The list of UUIDs of the servers on which you want to execute the task.</p>
         * <blockquote>
         * <p>Call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to obtain this parameter.</p>
         * </blockquote>
         */
        public Builder uuidList(java.util.List<String> uuidList) {
            this.putQueryParameter("UuidList", uuidList);
            this.uuidList = uuidList;
            return this;
        }

        @Override
        public ExecBackupClientTaskRequest build() {
            return new ExecBackupClientTaskRequest(this);
        } 

    } 

}
