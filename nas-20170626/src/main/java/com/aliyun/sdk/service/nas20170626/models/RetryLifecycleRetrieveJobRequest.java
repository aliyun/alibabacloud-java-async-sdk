// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.nas20170626.models;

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
 * {@link RetryLifecycleRetrieveJobRequest} extends {@link RequestModel}
 *
 * <p>RetryLifecycleRetrieveJobRequest</p>
 */
public class RetryLifecycleRetrieveJobRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileSystemId")
    private String fileSystemId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobId;

    private RetryLifecycleRetrieveJobRequest(Builder builder) {
        super(builder);
        this.fileSystemId = builder.fileSystemId;
        this.jobId = builder.jobId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RetryLifecycleRetrieveJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fileSystemId
     */
    public String getFileSystemId() {
        return this.fileSystemId;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    public static final class Builder extends Request.Builder<RetryLifecycleRetrieveJobRequest, Builder> {
        private String fileSystemId; 
        private String jobId; 

        private Builder() {
            super();
        } 

        private Builder(RetryLifecycleRetrieveJobRequest request) {
            super(request);
            this.fileSystemId = request.fileSystemId;
            this.jobId = request.jobId;
        } 

        /**
         * <p>The ID of the file system.</p>
         * 
         * <strong>example:</strong>
         * <p>bmcpfs-xxxx</p>
         */
        public Builder fileSystemId(String fileSystemId) {
            this.putQueryParameter("FileSystemId", fileSystemId);
            this.fileSystemId = fileSystemId;
            return this;
        }

        /**
         * <p>The ID of the data retrieval task.</p>
         * <p><strong>Scenarios</strong></p>
         * <p>You can call this operation to retry a data retrieval task when the task enters the <code>failed</code> state. Common causes for a task to enter the <code>failed</code> state include:</p>
         * <ul>
         * <li>Backend errors occur during data retrieval from the Infrequent Access (IA) or Archive storage class.</li>
         * <li>The data retrieval request times out.</li>
         * <li>Temporary faults in the storage layer or network exceptions.</li>
         * </ul>
         * <p><strong>Before you begin</strong></p>
         * <p>Before calling this operation, call <a href="https://www.alibabacloud.com/help/en/nas/developer-reference/api-nas-2017-06-26-listlifecycleretrievejobs">ListLifecycleRetrieveJobs</a> to query the task list, confirm that the target task is in the <code>failed</code> state, and obtain the JobId of the task to retry.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>lrj-nfstest-ia-160****853-hshvw</p>
         */
        public Builder jobId(String jobId) {
            this.putQueryParameter("JobId", jobId);
            this.jobId = jobId;
            return this;
        }

        @Override
        public RetryLifecycleRetrieveJobRequest build() {
            return new RetryLifecycleRetrieveJobRequest(this);
        } 

    } 

}
